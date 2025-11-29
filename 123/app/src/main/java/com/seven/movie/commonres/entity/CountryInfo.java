package com.seven.movie.commonres.entity;

import java.util.List;

/* loaded from: classes10.dex */
public class CountryInfo {
    private int code;
    private List<CountryEntity> data;
    private String enumCode;
    private String msg;
    private boolean success;

    public String getEnumCode() {
        return this.enumCode;
    }

    public void setEnumCode(String str) {
        this.enumCode = str;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public boolean isSuccess() {
        return this.success;
    }

    public void setSuccess(boolean z) {
        this.success = z;
    }

    public List<CountryEntity> getData() {
        return this.data;
    }

    public void setData(List<CountryEntity> list) {
        this.data = list;
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int i) {
        this.code = i;
    }
}
