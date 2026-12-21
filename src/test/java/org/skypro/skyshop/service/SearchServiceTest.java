package org.skypro.skyshop.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SearchServiceTest {
    private SearchService searchService;
    private Searchable mockProduct;

    @BeforeEach
    void setUp() {
        searchService = new SearchService();
        mockProduct = mock(Searchable.class);
    }

    @Test
    void search_noObjects_returnsEmptySet() {
        Set result = searchService.search("test");
        assertTrue(result.isEmpty());
    }

    @Test
    void search_objectsButNoMatch_returnsEmptySet() {
        when(mockProduct.getSearchTerm()).thenReturn("Java");
        when(mockProduct.getName()).thenReturn("Книга по Java");
        searchService.add(mockProduct);
        Set result = searchService.search("Python");
        assertTrue(result.isEmpty());
    }

    @Test
    void search_objectMatch_returnsObject() {
        when(mockProduct.getSearchTerm()).thenReturn("Java, книга");
        when(mockProduct.getName()).thenReturn("Книга по Java");
        searchService.add(mockProduct);
        Set result = searchService.search("Java");
        assertEquals(1, result.size());
        assertTrue(result.contains(mockProduct));
    }
}
