package com.niming.weipa.model;

/* loaded from: classes2.dex */
public class CodeInfoModel {
    private String code;
    private String created_at;
    private int day;

    /* renamed from: id */
    private int f27026id;
    private int is_exchange;
    private int limit;
    private String remark;
    private int status;
    private String title;
    private int type;
    private String updated_at;

    public int getId() {
        return this.f27026id;
    }

    public void setId(int i) {
        this.f27026id = i;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getRemark() {
        return this.remark;
    }

    public void setRemark(String str) {
        this.remark = str;
    }

    public int getDay() {
        return this.day;
    }

    public void setDay(int i) {
        this.day = i;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getLimit() {
        return this.limit;
    }

    public void setLimit(int i) {
        this.limit = i;
    }

    public String getCreated_at() {
        return this.created_at;
    }

    public void setCreated_at(String str) {
        this.created_at = str;
    }

    public String getUpdated_at() {
        return this.updated_at;
    }

    public void setUpdated_at(String str) {
        this.updated_at = str;
    }

    public int getIs_exchange() {
        return this.is_exchange;
    }

    public void setIs_exchange(int i) {
        this.is_exchange = i;
    }
}
