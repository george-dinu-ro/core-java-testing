package com.company.order.bo;

import com.company.order.bo.exception.BOException;
import com.company.order.dao.OrderDao;
import com.company.order.dto.Order;

import java.sql.SQLException;

public class OrderBOImpl implements OrderBO {

    private OrderDao orderDao;

    public OrderDao getOrderDao() {
        return orderDao;
    }

    public void setOrderDao(OrderDao orderDao) {
        this.orderDao = orderDao;
    }

    @Override
    public boolean placeOrder(Order order) throws BOException {
        try {
            var result = orderDao.create(order);

            if (result == 0) {
                return false;
            }

        } catch (SQLException e) {
            throw new BOException(e);
        }

        return true;
    }

    @Override
    public boolean cancelOrder(int id) throws BOException {
        try {
            var order = orderDao.read(id);
            order.setStatus("cancelled");

            var result = orderDao.update(order);

            if (result == 0) {
                return false;
            }

        } catch (SQLException e) {
            throw new BOException(e);
        }

        return true;
    }

    @Override
    public boolean deleteOrder(int id) throws BOException {
        try {
            var result = orderDao.delete(id);

            if (result == 0) {
                return false;
            }

        } catch (SQLException e) {
            throw new BOException(e);
        }

        return true;
    }

}
