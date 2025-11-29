package com.basics.frame.bean;

/* loaded from: classes.dex */
public class BaseEntity<T> {
    private int code;
    private T data;
    private String msg;
    private int newcode;
    private String newdata;

    public int getCode() {
        return this.code;
    }

    public T getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getNewcode() {
        return this.newcode;
    }

    public String getNewdata() {
        return this.newdata;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setData(T t) {
        this.data = t;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setNewcode(int i) {
        this.newcode = i;
    }

    public void setNewdata(String str) {
        this.newdata = str;
    }

    public String toString() {
        return "BaseEntity{code=" + this.code + ", msg='" + this.msg + "', newcode='" + this.newcode + "', newdata='" + this.newdata + "', data=" + this.data + '}';
    }
}
