package com.ltp.globalsuperstore;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class StoreServiceTest {

    private StoreService storeService;
    private StoreRepository storeRepository;

    @BeforeEach
    void setUp() {
        storeRepository = new StoreRepository();
        storeService = new StoreService(storeRepository);
    }

    @Test
    void shouldAddNewItemSuccessfully() {
        Item item = new Item();
        item.setName("Office Chair");

        String status = storeService.handleSubmit(item);

        assertEquals(Constants.SUCCESS_STATUS, status);
        assertEquals(1, storeService.getItems().size());
        assertEquals("Office Chair", storeService.getItems().get(0).getName());
    }

    @Test
    void shouldUpdateExistingItemWithinFiveDays() {
        Item originalItem = new Item();
        originalItem.setName("Office Chair");
        originalItem.setDate(toDate("2026-12-10"));

        storeService.handleSubmit(originalItem);

        Item updatedItem = new Item();
        updatedItem.setId(originalItem.getId());
        updatedItem.setName("Updated Office Chair");
        updatedItem.setDate(toDate("2026-12-15"));

        String status = storeService.handleSubmit(updatedItem);

        assertEquals(Constants.SUCCESS_STATUS, status);
        assertEquals(1, storeService.getItems().size());
        assertEquals("Updated Office Chair", storeService.getItem(0).getName());
    }

    @Test
    void shouldRejectUpdateBeyondFiveDays() {
        Item originalItem = new Item();
        originalItem.setName("Office Chair");
        originalItem.setDate(toDate("2026-12-10"));

        storeService.handleSubmit(originalItem);

        Item updatedItem = new Item();
        updatedItem.setId(originalItem.getId());
        updatedItem.setName("Updated Office Chair");
        updatedItem.setDate(toDate("2026-12-16"));

        String status = storeService.handleSubmit(updatedItem);

        assertEquals(Constants.FAILED_STATUS, status);
        assertEquals(1, storeService.getItems().size());
        assertEquals("Office Chair", storeService.getItem(0).getName());
    }

    @Test
    void shouldReturnItemWhenIdExists() {
        Item item = new Item();
        item.setName("Office Chair");

        storeService.addItem(item);

        Item result = storeService.getItemfromId(item.getId());

        assertEquals("Office Chair", result.getName());
        assertEquals(item.getId(), result.getId());
    }

    @Test
    void shouldReturnEmptyItemWhenIdDoesNotExist() {
        Item result = storeService.getItemfromId("non-existing-id");

        assertNotNull(result);
        assertNotNull(result.getId());
        assertNull(result.getName());
    }

    @Test
    void shouldReturnCorrectIndexForExistingItem() {
        Item first = new Item();
        first.setName("Office Chair");

        Item second = new Item();
        second.setName("Office Table");

        storeService.addItem(first);
        storeService.addItem(second);

        assertEquals(0, storeService.getIndexFromId(first.getId()));
        assertEquals(1, storeService.getIndexFromId(second.getId()));
    }

    @Test
    void shouldReturnNotFoundForNonExistingId() {
        int index = storeService.getIndexFromId("invalid-id");

        assertEquals(Constants.NOT_FOUND, index);
    }

    @Test
    void shouldReturnItemAtGivenIndex() {
        Item item = new Item();
        item.setName("Office Chair");

        storeService.addItem(item);

        Item result = storeService.getItem(0);

        assertEquals(item.getId(), result.getId());
        assertEquals("Office Chair", result.getName());
    }

    @Test
    void shouldUpdateItemAtGivenIndex() {
        Item original = new Item();
        original.setName("Office Chair");

        storeService.addItem(original);

        Item updated = new Item();
        updated.setId(original.getId());
        updated.setName("Gaming Chair");

        storeService.updateItem(updated, 0);

        assertEquals(1, storeService.getItems().size());
        assertEquals("Gaming Chair", storeService.getItem(0).getName());
        assertEquals(original.getId(), storeService.getItem(0).getId());
    }

    @Test
    void shouldReturnAllItems() {
        Item first = new Item();
        first.setName("Office Chair");

        Item second = new Item();
        second.setName("Office Table");

        storeService.addItem(first);
        storeService.addItem(second);

        assertEquals(2, storeService.getItems().size());
        assertTrue(storeService.getItems().contains(first));
        assertTrue(storeService.getItems().contains(second));
    }

    @Test
    void shouldAllowDateDifferenceOfExactlyFiveDays() {
        Date oldDate = toDate("2026-12-10");
        Date newDate = toDate("2026-12-15");

        assertTrue(storeService.within5Days(newDate, oldDate));
    }

    @Test
    void shouldRejectDateDifferenceGreaterThanFiveDays() {
        Date oldDate = toDate("2026-12-10");
        Date newDate = toDate("2026-12-16");

        assertFalse(storeService.within5Days(newDate, oldDate));
    }

    @Test
    void shouldAllowDateDifferenceOfFiveDaysInReverseOrder() {
        Date oldDate = toDate("2026-12-15");
        Date newDate = toDate("2026-12-10");

        assertTrue(storeService.within5Days(newDate, oldDate));
    }

    private Date toDate(String date) {
        return Date.from(
            LocalDate.parse(date)
                .atStartOfDay(ZoneId.systemDefault())
                .toInstant()
        );
    }


}