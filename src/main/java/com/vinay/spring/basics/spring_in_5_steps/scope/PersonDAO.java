package com.vinay.spring.basics.spring_in_5_steps.scope;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PersonDAO {
    public JdbcConnection getJdbConnection() {
        return jdbConnection;
    }

    public void setJdbConnection(JdbcConnection jdbConnection) {
        this.jdbConnection = jdbConnection;
    }

    @Autowired
    JdbcConnection jdbConnection;
}
