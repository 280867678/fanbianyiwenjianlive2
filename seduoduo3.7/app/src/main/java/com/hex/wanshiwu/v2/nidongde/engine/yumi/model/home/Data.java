package com.hex.wanshiwu.v2.nidongde.engine.yumi.model.home;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.yumi.model.home.Data */
/* loaded from: classes2.dex */
public class Data {
    @SerializedName("action")
    public String mAction;
    @SerializedName("areas")
    public List<Area> mAreas;
    @SerializedName("categories")
    public List<Category> mCategories;
    @SerializedName("definitions")
    public List<Definition> mDefinitions;
    @SerializedName("durations")
    public List<Duration> mDurations;
    @SerializedName("freetypes")
    public List<Freetype> mFreetypes;
    @SerializedName("langvoices")
    public List<Langvoice> mLangvoices;
    @SerializedName("mosaics")
    public List<Mosaic> mMosaics;
    @SerializedName("now")
    public Long mNow;
    @SerializedName("orders")
    public List<Order> mOrders;
    @SerializedName("pageinfo")
    public Pageinfo mPageinfo;
    @SerializedName("params")
    public Object mParams;
    @SerializedName("sample_params")
    public Object mSampleParams;
    @SerializedName("vodrows")
    public List<Vodrow> mVodrows;
    @SerializedName("years")
    public List<Year> mYears;

    public String getAction() {
        return this.mAction;
    }

    public List<Area> getAreas() {
        return this.mAreas;
    }

    public List<Category> getCategories() {
        return this.mCategories;
    }

    public List<Definition> getDefinitions() {
        return this.mDefinitions;
    }

    public List<Duration> getDurations() {
        return this.mDurations;
    }

    public List<Freetype> getFreetypes() {
        return this.mFreetypes;
    }

    public List<Langvoice> getLangvoices() {
        return this.mLangvoices;
    }

    public List<Mosaic> getMosaics() {
        return this.mMosaics;
    }

    public Long getNow() {
        return this.mNow;
    }

    public List<Order> getOrders() {
        return this.mOrders;
    }

    public Pageinfo getPageinfo() {
        return this.mPageinfo;
    }

    public Object getParams() {
        return this.mParams;
    }

    public Object getSampleParams() {
        return this.mSampleParams;
    }

    public List<Vodrow> getVodrows() {
        return this.mVodrows;
    }

    public List<Year> getYears() {
        return this.mYears;
    }

    public void setAction(String str) {
        this.mAction = str;
    }

    public void setAreas(List<Area> list) {
        this.mAreas = list;
    }

    public void setCategories(List<Category> list) {
        this.mCategories = list;
    }

    public void setDefinitions(List<Definition> list) {
        this.mDefinitions = list;
    }

    public void setDurations(List<Duration> list) {
        this.mDurations = list;
    }

    public void setFreetypes(List<Freetype> list) {
        this.mFreetypes = list;
    }

    public void setLangvoices(List<Langvoice> list) {
        this.mLangvoices = list;
    }

    public void setMosaics(List<Mosaic> list) {
        this.mMosaics = list;
    }

    public void setNow(Long l) {
        this.mNow = l;
    }

    public void setOrders(List<Order> list) {
        this.mOrders = list;
    }

    public void setPageinfo(Pageinfo pageinfo) {
        this.mPageinfo = pageinfo;
    }

    public void setParams(Object obj) {
        this.mParams = obj;
    }

    public void setSampleParams(Object obj) {
        this.mSampleParams = obj;
    }

    public void setVodrows(List<Vodrow> list) {
        this.mVodrows = list;
    }

    public void setYears(List<Year> list) {
        this.mYears = list;
    }
}
