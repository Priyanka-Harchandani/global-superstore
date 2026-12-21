
package com.ltp.globalsuperstore;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class StoreIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldAddItemAndDisplayItInInventory() throws Exception {

        mockMvc.perform(post("/submitItem")
                .param("category", "Furniture")
                .param("name", "Office Chair")
                .param("price", "1500")
                .param("discount", "100")
                .param("date", "2026-12-20"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/inventory"));

        mockMvc.perform(get("/inventory"))
                .andExpect(status().isOk())
                .andExpect(view().name("inventory"))
                .andExpect(model().attributeExists("items"))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Office Chair")));
    }
}
