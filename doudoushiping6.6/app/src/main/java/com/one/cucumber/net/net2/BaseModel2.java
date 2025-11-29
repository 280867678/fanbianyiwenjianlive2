package com.one.cucumber.net.net2;

import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class BaseModel2<T> implements Serializable {
    public int code;
    public int count;
    public String data;
    public ArrayList<T> dataList;
    public String msg;
    public int pageCount;
    public int pageNo;
    public int pageSize;
    public String result;
    public String url;

    public String toString() {
        return "BaseModel2{result='" + this.result + "', code=" + this.code + ", msg='" + this.msg + "', data='" + this.data + "', pageNo=" + this.pageNo + ", pageSize=" + this.pageSize + ", count=" + this.count + ", pageCount=" + this.pageCount + ", url='" + this.url + "', obj=" + this.dataList + '}';
    }
}
