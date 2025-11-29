package com.blmvl.blvl.bean;

import com.comod.baselib.list.BaseListViewAdapter;

/* loaded from: classes.dex */
public class MyTicketBean extends BaseListViewAdapter.C0890c {
    public int expired_at;
    public String expired_str;

    /* renamed from: id */
    public int f1045id;
    public String name;
    public int status;
    public String status_str;

    public int getExpired_at() {
        return this.expired_at;
    }

    public String getExpired_str() {
        return this.expired_str;
    }

    public int getId() {
        return this.f1045id;
    }

    public String getName() {
        return this.name;
    }

    public int getStatus() {
        return this.status;
    }

    public String getStatus_str() {
        return this.status_str;
    }

    public void setExpired_at(int i) {
        this.expired_at = i;
    }

    public void setExpired_str(String str) {
        this.expired_str = str;
    }

    public void setId(int i) {
        this.f1045id = i;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setStatus_str(String str) {
        this.status_str = str;
    }
}
