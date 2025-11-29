package com.lingrui.app.base;

import com.google.gson.JsonElement;

/* loaded from: classes6.dex */
public class BaseBean {
    private Integer code;
    private JsonElement data;
    private Integer limit;
    private String msg;
    private String page;
    private String pagecount;
    private Integer total;

    public Integer getCode() {
        return this.code;
    }

    public void setCode(Integer num) {
        this.code = num;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public String getPage() {
        return this.page;
    }

    public void setPage(String str) {
        this.page = str;
    }

    public String getPagecount() {
        return this.pagecount;
    }

    public void setPagecount(String str) {
        this.pagecount = str;
    }

    public Integer getLimit() {
        return this.limit;
    }

    public void setLimit(Integer num) {
        this.limit = num;
    }

    public Integer getTotal() {
        return this.total;
    }

    public void setTotal(Integer num) {
        this.total = num;
    }

    public JsonElement getData() {
        return this.data;
    }

    public void setData(JsonElement jsonElement) {
        this.data = jsonElement;
    }

    public String toString() {
        return "BaseBean{code=" + this.code + ", msg='" + this.msg + "', page='" + this.page + "', pagecount='" + this.pagecount + "', limit=" + this.limit + ", total=" + this.total + ", data=" + this.data + '}';
    }
}
