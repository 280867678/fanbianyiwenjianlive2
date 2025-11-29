package com.niming.weipa.model;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class SeriesType implements Serializable {
    @JSONField(name = "cover_filename")
    private String cover;
    private String id;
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

    public String getCover() {
        return this.cover;
    }

    public String getId() {
        return this.id;
    }

    public String getIntro() {
        return this.intro;
    }

    public String getKeyId() {
        return this.keyId;
    }

    public String getKeysCover() {
        return this.keysCover;
    }

    public String getKeysTitle() {
        return this.keysTitle;
    }

    public String getPage() {
        return this.page;
    }

    public String getRecommend() {
        return this.recommend;
    }

    public long getUpdatedAt() {
        return this.updatedAt;
    }

    public String getViewKeyTitle() {
        return this.viewKeyTitle;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setIntro(String str) {
        this.intro = str;
    }

    public void setKeyId(String str) {
        this.keyId = str;
    }

    public void setKeysCover(String str) {
        this.keysCover = str;
    }

    public void setKeysTitle(String str) {
        this.keysTitle = str;
    }

    public void setPage(String str) {
        this.page = str;
    }

    public void setRecommend(String str) {
        this.recommend = str;
    }

    public void setUpdatedAt(long j) {
        this.updatedAt = j;
    }

    public void setViewKeyTitle(String str) {
        this.viewKeyTitle = str;
    }
}
