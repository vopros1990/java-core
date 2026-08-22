package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class DataAggregatorTest {

    private final ProductService service = Mockito.mock(ProductService.class);

    private final DataAggregator dataAggregator = new DataAggregator(service);

    @Test
    @DisplayName("Fetch correct product info by it's name")
    public void givenProductName_whenAggregateProductInfo_thenCorrectProductInfo() {

        String productName = "Ноутбук";

        when(service.fetchDescription(productName)).thenReturn("Описание товара <Ноутбук>");
        when(service.fetchPrice(productName)).thenReturn(150.0);
        when(service.fetchRating(productName)).thenReturn(4.0);

        ProductInfo actual = dataAggregator.aggregateProductInfo(productName);

        ProductInfo expected = new ProductInfo(
                "Ноутбук",
                150.0,
                "Описание товара <Ноутбук>",
                4.0
        );

        assertEquals(expected, actual);
        assertEquals(expected.getName(), actual.getName());
        assertEquals(expected.getDescription(), actual.getDescription());
        assertEquals(expected.getPrice(), actual.getPrice());
        assertEquals(expected.getRating(), actual.getRating());

    }

    @Test
    @DisplayName("Fetch default product info when fetch complete with exception")
    public void givenExceptionThrown_whenAggregateProductInfo_thenDefaultProductInfo() {

        String productName = "Ноутбук";

        when(service.fetchDescription(productName)).thenThrow(new RuntimeException());
        when(service.fetchPrice(productName)).thenThrow(new RuntimeException());
        when(service.fetchRating(productName)).thenThrow(new RuntimeException());

        ProductInfo actual = dataAggregator.aggregateProductInfo(productName);

        ProductInfo expected = new ProductInfo(
                "Ноутбук",
                0.0,
                "Нет данных",
                0.0
        );

        assertEquals(expected, actual);
        assertEquals(expected.getName(), actual.getName());
        assertEquals(expected.getDescription(), actual.getDescription());
        assertEquals(expected.getPrice(), actual.getPrice());
        assertEquals(expected.getRating(), actual.getRating());

    }

}
