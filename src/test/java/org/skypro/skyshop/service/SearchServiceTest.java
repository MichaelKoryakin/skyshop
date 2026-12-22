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
package org.skypro.skyshop.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.product.Product;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SearchServiceTest {
    @Mock
    StorageService storageService;

    @InjectMocks
    SearchService searchService;

    @Test
    void search_noObjects_returnsEmptySet() {
        when(storageService.getProducts()).thenReturn(Collections.emptyList());
        Set result = searchService.search("test");
        assertTrue(result.isEmpty());
        assertEquals(0, result.size());
    }

    @Test
    void search_objectsButNoMatch_returnsEmptySet() {
        Product product = mock(Product.class);
        when(product.getName()).thenReturn("Book");
        when(storageService.getProducts()).thenReturn(List.of(product));
        Set result = searchService.search("Phone");
        assertTrue(result.isEmpty());
        assertEquals(0, result.size());
    }

    @Test
    void search_objectMatch_returnsObject() {
        Product product = mock(Product.class);
        when(product.getName()).thenReturn("Book");
        when(storageService.getProducts()).thenReturn(List.of(product));
        Set result = searchService.search("Book");
        assertEquals(1, result.size());
        assertTrue(result.contains(product));
    }
}
