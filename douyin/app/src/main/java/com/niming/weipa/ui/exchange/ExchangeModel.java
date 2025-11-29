package com.niming.weipa.ui.exchange;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class ExchangeModel implements Serializable {
    private String code;
    private Object created_at;
    private int id;
    private int is_exchange;
    private String remark;
    private int status;
    private String title;
    private int type;
    private String updated_at;
    private int vip_day;

    public String getCode() {
        return this.code;
    }

    public Object getCreated_at() {
        return this.created_at;
    }

    public int getId() {
        return this.id;
    }

    public int getIs_exchange() {
        return this.is_exchange;
    }

    public String getRemark() {
        return this.remark;
    }

    public int getStatus() {
        return this.status;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public String getUpdated_at() {
        return this.updated_at;
    }

    public int getVip_day() {
        return this.vip_day;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setCreated_at(Object obj) {
        this.created_at = obj;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setIs_exchange(int i) {
        this.is_exchange = i;
    }

    public void setRemark(String str) {
        this.remark = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUpdated_at(String str) {
        this.updated_at = str;
    }

    public void setVip_day(int i) {
        this.vip_day = i;
    }
}
