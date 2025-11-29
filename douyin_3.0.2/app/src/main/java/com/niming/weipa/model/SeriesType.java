package com.niming.weipa.model;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class SeriesType implements Serializable {
    @JSONField(name = "cover_filename")
    private String cover;

    /* renamed from: id */
    private String f27051id;
    private String intro;
    @JSONField(name = "key_id")
    private String keyId;
    @JSONField(name = "keys_cover")
    private String keysCover;
    @JSONField(name = "keys_title")
    private String keysTitle;
    private String page;
    private String recommend;
    @JSONField(name = "updated_at")
    private long updatedAt;
    @JSONField(name = "view_key_title")
    private String viewKeyTitle;

    public String getId() {
        return this.f27051id;
    }

    public void setId(String str) {
        this.f27051id = str;
    }

    public String getKeyId() {
        return this.keyId;
    }

    public void setKeyId(String str) {
        this.keyId = str;
    }

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public String getPage() {
        return this.page;
    }

    public void setPage(String str) {
        this.page = str;
    }

    public String getKeysTitle() {
        return this.keysTitle;
    }

    public void setKeysTitle(String str) {
        this.keysTitle = str;
    }

    public String getKeysCover() {
        return this.keysCover;
    }

    public void setKeysCover(String str) {
        this.keysCover = str;
    }

    public String getViewKeyTitle() {
        return this.viewKeyTitle;
    }

    public void setViewKeyTitle(String str) {
        this.viewKeyTitle = str;
    }

    public String getIntro() {
        return this.intro;
    }

    public void setIntro(String str) {
        this.intro = str;
    }

    public String getRecommend() {
        return this.recommend;
    }

    public void setRecommend(String str) {
        this.recommend = str;
    }

    public long getUpdatedAt() {
        return this.updatedAt;
    }

    public void setUpdatedAt(long j) {
        this.updatedAt = j;
    }
}
