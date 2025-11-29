package com.one.cucumber.entity.main;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class HttpResult<T> implements Serializable {
    public int code;
    public int count;
    public T data;
    public String msg;
    public int pageCount;
    public int pageNo;
    public int pageSize;
    public int todayNewMov;
}
