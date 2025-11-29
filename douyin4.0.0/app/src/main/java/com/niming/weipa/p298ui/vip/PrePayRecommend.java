package com.niming.weipa.p298ui.vip;

import java.io.Serializable;

/* renamed from: com.niming.weipa.ui.vip.PrePayRecommend */
/* loaded from: classes2.dex */
public class PrePayRecommend implements Serializable {
    private String color;
    private Object created_at;
    private int daily_until;
    private int display;

    /* renamed from: id */
    private int f32245id;
    private boolean isSelected;
    private String key;
    private int level;
    private String price_current;
    private String price_original;
    private String remark;
    private int sort;
    private int status;
    private String title;
    private String updated_at;
    private int view_count_daily;

    public String getColor() {
        return this.color;
    }

    public void setColor(String str) {
        this.color = str;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }

    public int getId() {
        return this.f32245id;
    }

    public void setId(int i) {
        this.f32245id = i;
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

    public int getDaily_until() {
        return this.daily_until;
    }

    public void setDaily_until(int i) {
        this.daily_until = i;
    }

    public int getView_count_daily() {
        return this.view_count_daily;
    }

    public void setView_count_daily(int i) {
        this.view_count_daily = i;
    }

    public String getPrice_original() {
        return this.price_original;
    }

    public void setPrice_original(String str) {
        this.price_original = str;
    }

    public String getPrice_current() {
        return this.price_current;
    }

    public void setPrice_current(String str) {
        this.price_current = str;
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

    public Object getCreated_at() {
        return this.created_at;
    }

    public void setCreated_at(Object obj) {
        this.created_at = obj;
    }

    public String getUpdated_at() {
        return this.updated_at;
    }

    public void setUpdated_at(String str) {
        this.updated_at = str;
    }
}
