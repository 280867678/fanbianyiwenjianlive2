package com.gg.ssp.ggs.entity;

public class SspError {
    private int code;
    private String msg;

    public SspError(int i, String str) {
        this.code = i;
        this.msg = str;
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public String getMsg() {
        String str = this.msg;
        return str == null ? "" : str;
    }

    public void setMsg(String str) {
        this.msg = str;
    }
}
