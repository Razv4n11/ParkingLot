package com.parking.parkinglot.ejb;

import jakarta.ejb.Stateful;
import jakarta.enterprise.context.SessionScoped;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Stateful
@SessionScoped
public class InvoiceBean implements Serializable {

    private Set<Long> userids = new HashSet<>();

    public Set<Long> getUserIds() {
        return userids;
    }

    public void setUserIds(Set<Long> userids) {
        this.userids = userids;
    }
}