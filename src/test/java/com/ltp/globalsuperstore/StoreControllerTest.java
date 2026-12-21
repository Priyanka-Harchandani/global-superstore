
package com.ltp.globalsuperstore;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Collections;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(StoreController.class)
class StoreControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StoreService storeService;

    @Test
    void shouldLoadItemForm() throws Exception {
        Item item = new Item();

        when(storeService.getItemfromId(null)).thenReturn(item);

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("form"))
                .andExpect(model().attributeExists("item"));
    }

    @Test
    void shouldLoadInventoryPage() throws Exception {
        when(storeService.getItems()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/inventory"))
                .andExpect(status().isOk())
                .andExpect(view().name("inventory"))
                .andExpect(model().attributeExists("items"));
    }

    @Test
    void shouldSubmitValidItemSuccessfully() throws Exception {
        when(storeService.handleSubmit(any(Item.class)))
                .thenReturn(Constants.SUCCESS_STATUS);

        mockMvc.perform(post("/submitItem")
                .param("category", "Furniture")
                .param("name", "Office Chair")
                .param("price", "1500")
                .param("discount", "100")
                .param("date", "2026-12-20"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/inventory"))
                .andExpect(flash().attribute(
                        "status", Constants.SUCCESS_STATUS));

        verify(storeService, times(1)).handleSubmit(any(Item.class));
    }

    @Test
    void shouldRejectBlankItemName() throws Exception {
        mockMvc.perform(post("/submitItem")
                .param("category", "Furniture")
                .param("name", "")
                .param("price", "1500")
                .param("discount", "100")
                .param("date", "2026-12-20"))
                .andExpect(status().isOk())
                .andExpect(view().name("form"))
                .andExpect(model().attributeHasFieldErrors("item", "name"));

        verify(storeService, never()).handleSubmit(any(Item.class));
    }

    @Test
    void shouldRejectNegativePrice() throws Exception {
        mockMvc.perform(post("/submitItem")
                .param("category", "Furniture")
                .param("name", "Office Chair")
                .param("price", "-100")
                .param("discount", "50")
                .param("date", "2026-12-20"))
                .andExpect(status().isOk())
                .andExpect(view().name("form"))
                .andExpect(model().attributeHasFieldErrors("item", "price"));

        verify(storeService, never()).handleSubmit(any(Item.class));
    }

    @Test
    void shouldRejectMissingPrice() throws Exception {
        mockMvc.perform(post("/submitItem")
                .param("category", "Furniture")
                .param("name", "Office Chair")
                .param("discount", "100")
                .param("date", "2026-12-20"))
                .andExpect(status().isOk())
                .andExpect(view().name("form"))
                .andExpect(model().attributeHasFieldErrors("item", "price"));

        verify(storeService, never()).handleSubmit(any(Item.class));
    }

    @Test
    void shouldRejectPriceLessThanDiscount() throws Exception {
        mockMvc.perform(post("/submitItem")
                .param("category", "Furniture")
                .param("name", "Office Chair")
                .param("price", "100")
                .param("discount", "200")
                .param("date", "2026-12-20"))
                .andExpect(status().isOk())
                .andExpect(view().name("form"))
                .andExpect(model().attributeHasFieldErrors("item", "price"));

        verify(storeService, never()).handleSubmit(any(Item.class));
    }

    @Test
    void shouldRejectFutureOrderDate() throws Exception {
        mockMvc.perform(post("/submitItem")
                .param("category", "Furniture")
                .param("name", "Office Chair")
                .param("price", "1500")
                .param("discount", "100")
                .param("date", "2027-01-01"))
                .andExpect(status().isOk())
                .andExpect(view().name("form"))
                .andExpect(model().attributeHasFieldErrors("item", "date"));

        verify(storeService, never()).handleSubmit(any(Item.class));
    }
}
