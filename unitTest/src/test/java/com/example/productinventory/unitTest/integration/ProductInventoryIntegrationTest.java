package com.example.productinventory.unitTest.integration;

import com.example.productinventory.unitTest.model.Product;
import com.example.productinventory.unitTest.repository.InMemoryProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ProductInventoryIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private InMemoryProductRepository repository;

    @BeforeEach
    void setUp() {
        // Ensure a known product exists before each test
        Product product = new Product(null, "INT-SKU-001", "Integration Product", 20, 200.0);
        repository.save(product);
    }

    @Test
    void getProduct_existingSku_returnsOk() throws Exception {
        mockMvc.perform(get("/products/INT-SKU-001"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.sku", is("INT-SKU-001")))
                .andExpect(jsonPath("$.name", is("Integration Product")));
    }

    @Test
    void getProduct_missingSku_returnsNotFound() throws Exception {
        mockMvc.perform(get("/products/NON_EXISTING"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status", is(404)))
                .andExpect(jsonPath("$.message").exists());
    }

    @Test
    void restockProduct_existingSku_updatesQuantity() throws Exception {
        mockMvc.perform(post("/products/INT-SKU-001/restock")
                        .param("quantity", "5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.quantity", is(25)));
    }

    @Test
    void restockProduct_missingSku_returnsNotFound() throws Exception {
        mockMvc.perform(post("/products/NOPE/restock")
                        .param("quantity", "5"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status", is(404)));
    }
}