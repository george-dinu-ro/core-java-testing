package com.company.order.bo;

import com.company.order.bo.exception.BOException;
import com.company.order.dao.OrderDao;
import com.company.order.dto.Order;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderBOImplTest {

    private static final int ZERO = 0;

    private static final int ONE = 1;

    private Order order;

    @Mock
    private OrderDao orderDao;

    @InjectMocks
    private OrderBOImpl orderBo;

    @BeforeEach
    void setUp() {
        this.order = new Order();
    }

    @AfterEach
    void tearDown() {
        this.order = null;
    }

    @Test
    void whenPlaceOrderShouldCreateAnOrder() throws SQLException, BOException {
        when(orderDao
                .create(any(Order.class)))
                .thenReturn(ONE);

        var actual = orderBo.placeOrder(order);

        assertTrue(actual);

        verify(orderDao)
                .create(any(Order.class));
    }

    @Test
    void whenPlaceOrderShouldNotCreateAnOrder() throws SQLException, BOException {
        when(orderDao
                .create(any(Order.class)))
                .thenReturn(ZERO);

        var actual = orderBo.placeOrder(order);

        assertFalse(actual);

        verify(orderDao)
                .create(any(Order.class));
    }

    @Test
    void whenPlaceOrderShouldThrowBOException() throws SQLException {
        when(orderDao
                .create(any(Order.class)))
                .thenThrow(SQLException.class);

        var exception = assertThrows(
                BOException.class,
                () -> orderBo.placeOrder(order));

        assertEquals(SQLException.class, exception.getCause().getClass());

        verify(orderDao)
                .create(any(Order.class));
    }

    @Test
    void whenCancelOrderShouldCancelTheOrder() throws SQLException, BOException {
        when(orderDao
                .read(anyInt()))
                .thenReturn(this.order);

        when(orderDao
                .update(any(Order.class)))
                .thenReturn(ONE);

        var actual = orderBo.cancelOrder(anyInt());

        assertTrue(actual);

        verify(orderDao)
                .read(anyInt());

        verify(orderDao)
                .update(any(Order.class));
    }

    @Test
    void whenCancelOrderShouldNotCancelTheOrder() throws SQLException, BOException {
        when(orderDao
                .read(anyInt()))
                .thenReturn(this.order);

        when(orderDao
                .update(any(Order.class)))
                .thenReturn(ZERO);

        var actual = orderBo.cancelOrder(anyInt());

        assertFalse(actual);

        verify(orderDao)
                .read(anyInt());

        verify(orderDao)
                .update(any(Order.class));
    }

    @Test
    void whenCancelOrderShouldThrowBOExceptionOnRead() throws SQLException {
        when(orderDao
                .read(anyInt()))
                .thenThrow(SQLException.class);

        var exception = assertThrows(
                BOException.class,
                () -> orderBo.cancelOrder(anyInt()));

        assertEquals(SQLException.class, exception.getCause().getClass());

        verify(orderDao)
                .read(anyInt());

        verify(orderDao, never())
                .update(any(Order.class));
    }

    @Test
    void whenCancelOrderShouldThrowBOExceptionOnUpdate() throws SQLException {
        when(orderDao
                .read(anyInt()))
                .thenReturn(this.order);

        when(orderDao
                .update(any(Order.class)))
                .thenThrow(SQLException.class);

        var exception = assertThrows(
                BOException.class,
                () -> orderBo.cancelOrder(anyInt()));

        assertEquals(SQLException.class, exception.getCause().getClass());

        verify(orderDao)
                .read(anyInt());

        verify(orderDao)
                .update(any(Order.class));
    }

    @Test
    void whenDeleteOrderShouldDeleteTheOrder() throws SQLException, BOException {
        when(orderDao
                .delete(anyInt()))
                .thenReturn(ONE);

        var actual = orderBo.deleteOrder(anyInt());

        assertTrue(actual);

        verify(orderDao)
                .delete(anyInt());
    }

    @Test
    void whenDeleteOrderShouldNotDeleteTheOrder() throws SQLException, BOException {
        when(orderDao
                .delete(anyInt()))
                .thenReturn(ZERO);

        var actual = orderBo.deleteOrder(anyInt());

        assertFalse(actual);

        verify(orderDao)
                .delete(anyInt());
    }

    @Test
    void whenDeleteOrderShouldThrowBOException() throws SQLException {
        when(orderDao
                .delete(anyInt()))
                .thenThrow(SQLException.class);

        var exception = assertThrows(
                BOException.class,
                () -> orderBo.deleteOrder(anyInt()));

        assertEquals(SQLException.class, exception.getCause().getClass());

        verify(orderDao)
                .delete(anyInt());
    }

}