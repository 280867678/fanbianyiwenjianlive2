package com.gg.ssp.ggs.entity;

public class SspResponse {
    private int code;
    private String message;
    private SspEntity sspEntity;

    public int getCode() {
        return this.code;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public String getMessage() {
        String str = this.message;
        return str == null ? "" : str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public SspEntity getSspEntity() {
        return this.sspEntity;
    }

    public void setSspEntity(SspEntity sspEntity2) {
        this.sspEntity = sspEntity2;
    }

    public boolean isSuccess() {
        return getCode() == 0 && getSspEntity() != null;
    }
}
