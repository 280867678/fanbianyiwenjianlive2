package com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.model.response.home;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.model.response.home.WoWoSheQuHomeResponse */
/* loaded from: classes2.dex */
public class WoWoSheQuHomeResponse {
    @SerializedName("classifyList")
    public List<ClassifyList> mClassifyList;
    @SerializedName("current")
    public Long mCurrent;
    @SerializedName("data")
    public List<Datum> mData;
    @SerializedName("httpCode")
    public Long mHttpCode;
    @SerializedName("iTotalDisplayRecords")
    public Long mITotalDisplayRecords;
    @SerializedName("iTotalRecords")
    public Long mITotalRecords;
    @SerializedName("msg")
    public String mMsg;
    @SerializedName("pages")
    public Long mPages;
    @SerializedName("retCode")
    public String mRetCode;
    @SerializedName("retMsg")
    public String mRetMsg;
    @SerializedName("size")
    public Long mSize;
    @SerializedName("timestamp")
    public Long mTimestamp;
    @SerializedName("total")
    public Long mTotal;

    public List<ClassifyList> getClassifyList() {
        return this.mClassifyList;
    }

    public Long getCurrent() {
        return this.mCurrent;
    }

    public List<Datum> getData() {
        return this.mData;
    }

    public Long getHttpCode() {
        return this.mHttpCode;
    }

    public Long getITotalDisplayRecords() {
        return this.mITotalDisplayRecords;
    }

    public Long getITotalRecords() {
        return this.mITotalRecords;
    }

    public String getMsg() {
        return this.mMsg;
    }

    public Long getPages() {
        return this.mPages;
    }

    public String getRetCode() {
        return this.mRetCode;
    }

    public String getRetMsg() {
        return this.mRetMsg;
    }

    public Long getSize() {
        return this.mSize;
    }

    public Long getTimestamp() {
        return this.mTimestamp;
    }

    public Long getTotal() {
        return this.mTotal;
    }

    public void setClassifyList(List<ClassifyList> list) {
        this.mClassifyList = list;
    }

    public void setCurrent(Long l) {
        this.mCurrent = l;
    }

    public void setData(List<Datum> list) {
        this.mData = list;
    }

    public void setHttpCode(Long l) {
        this.mHttpCode = l;
    }

    public void setITotalDisplayRecords(Long l) {
        this.mITotalDisplayRecords = l;
    }

    public void setITotalRecords(Long l) {
        this.mITotalRecords = l;
    }

    public void setMsg(String str) {
        this.mMsg = str;
    }

    public void setPages(Long l) {
        this.mPages = l;
    }

    public void setRetCode(String str) {
        this.mRetCode = str;
    }

    public void setRetMsg(String str) {
        this.mRetMsg = str;
    }

    public void setSize(Long l) {
        this.mSize = l;
    }

    public void setTimestamp(Long l) {
        this.mTimestamp = l;
    }

    public void setTotal(Long l) {
        this.mTotal = l;
    }
}
