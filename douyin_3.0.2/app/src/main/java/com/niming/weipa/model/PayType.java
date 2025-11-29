package com.niming.weipa.model;

import com.alibaba.fastjson.annotation.JSONField;
import com.lzy.okgo.cache.CacheEntity;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class PayType implements Serializable {
    public static final String TYPE_DAICONG = "5";
    public static final String TYPE_WX = "2";
    public static final String TYPE_YSF = "3";
    public static final String TYPE_YUER = "4";
    public static final String TYPE_ZFB = "1";

    /* renamed from: id */
    private String f27047id;
    @JSONField(name = CacheEntity.KEY)
    private String payType;
    private boolean selected;
    private boolean status;
    private String title;

    public String getId() {
        return this.f27047id;
    }

    public void setId(String str) {
        this.f27047id = str;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public boolean isStatus() {
        return this.status;
    }

    public void setStatus(boolean z) {
        this.status = z;
    }

    public String getPayType() {
        return this.payType;
    }

    public void setPayType(String str) {
        this.payType = str;
    }
}
