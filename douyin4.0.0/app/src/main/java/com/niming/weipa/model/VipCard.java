package com.niming.weipa.model;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class VipCard implements Serializable {
    @JSONField(name = "daily_until")
    private int dailyUntil;
    private int display;

    /* renamed from: id */
    private String f29344id;
    private String key;
    private int level;
    @JSONField(name = "price_current")
    private String priceCurrent;
    @JSONField(name = "price_original")
    private String priceOriginal;
    private String remark;
    private int sort;
    private int status;
    private String title;
    @JSONField(name = "view_count_daily")
    private int viewCountDaily;

    public String getId() {
        return this.f29344id;
    }

    public void setId(String str) {
        this.f29344id = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public String getRemark() {
        return this.remark;
    }

    public void setRemark(String str) {
        this.remark = str;
    }

    public int getDailyUntil() {
        return this.dailyUntil;
    }

    public void setDailyUntil(int i) {
        this.dailyUntil = i;
    }

    public int getViewCountDaily() {
        return this.viewCountDaily;
    }

    public void setViewCountDaily(int i) {
        this.viewCountDaily = i;
    }

    public String getPriceOriginal() {
        return this.priceOriginal;
    }

    public void setPriceOriginal(String str) {
        this.priceOriginal = str;
    }

    public String getPriceCurrent() {
        return this.priceCurrent;
    }

    public void setPriceCurrent(String str) {
        this.priceCurrent = str;
    }

    public int getLevel() {
        return this.level;
    }

    public void setLevel(int i) {
        this.level = i;
    }

    public int getSort() {
        return this.sort;
    }

    public void setSort(int i) {
        this.sort = i;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public int getDisplay() {
        return this.display;
    }

    public void setDisplay(int i) {
        this.display = i;
    }
}
