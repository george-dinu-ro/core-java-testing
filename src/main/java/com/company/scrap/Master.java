package com.company.scrap;

public class Master {

    private final Slave slave;

    public Master(Slave slave) {
        this.slave = slave;
    }

    public int a() {
        try {
            slave.b();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return 1;
    }

}
