
package com.ltp.globalsuperstore;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StoreRepositoryTest {

    private StoreRepository storeRepository;

    @BeforeEach
    void setUp() {
        storeRepository = new StoreRepository();
    }

    @Test
    void shouldAddItemSuccessfully() {
        Item item = new Item();
        item.setName("Office Chair");

        storeRepository.addItem(item);

        assertEquals(1, storeRepository.getItems().size());
        assertEquals("Office Chair", storeRepository.getItem(0).getName());
    }

    @Test
    void shouldRetrieveItemByIndex() {
        Item item = new Item();
        item.setName("Office Chair");

        storeRepository.addItem(item);

        Item result = storeRepository.getItem(0);

        assertSame(item, result);
    }

    @Test
    void shouldUpdateItemAtGivenIndex() {
        Item original = new Item();
        original.setName("Office Chair");

        storeRepository.addItem(original);

        Item updated = new Item();
        updated.setName("Gaming Chair");

        storeRepository.updateItem(updated, 0);

        assertEquals(1, storeRepository.getItems().size());
        assertEquals("Gaming Chair", storeRepository.getItem(0).getName());
    }

    @Test
    void shouldReturnAllItems() {
        Item first = new Item();
        first.setName("Office Chair");

        Item second = new Item();
        second.setName("Office Table");

        storeRepository.addItem(first);
        storeRepository.addItem(second);

        assertEquals(2, storeRepository.getItems().size());
        assertSame(first, storeRepository.getItems().get(0));
        assertSame(second, storeRepository.getItems().get(1));
    }

    @Test
    void shouldReturnEmptyListWhenNoItemsExist() {
        assertNotNull(storeRepository.getItems());
        assertTrue(storeRepository.getItems().isEmpty());
    }
}


/*
Test	                                Expected behavior
shouldAddItemSuccessfully	            Adds an item to inventory.
shouldRetrieveItemByIndex	            Returns the correct object at an index.
shouldUpdateItemAtGivenIndex	        Replaces the item at the specified index.
shouldReturnAllItems	                Returns all items in insertion order.
shouldReturnEmptyListWhenNoItemsExist	Returns an empty list initially.
 */