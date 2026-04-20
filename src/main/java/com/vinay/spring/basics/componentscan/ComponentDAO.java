package com.vinay.spring.basics.componentscan;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ComponentDAO {
    public ComponentJdbcConnection getJdbConnection() {
        return jdbConnection;
    }

    public void setJdbConnection(ComponentJdbcConnection jdbConnection) {
        this.jdbConnection = jdbConnection;
    }

    @Autowired
    ComponentJdbcConnection jdbConnection;
}
