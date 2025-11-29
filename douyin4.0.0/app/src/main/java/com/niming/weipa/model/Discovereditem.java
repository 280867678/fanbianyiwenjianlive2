package com.niming.weipa.model;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class Discovereditem implements Serializable {
    @JSONField(name = "cover_filename")
    private String coverFilename;

    /* renamed from: id */
    private String f29290id;
    private String intro;
    @JSONField(name = "key_id")
    private String keyId;
    @JSONField(name = "keys_cover")
    private String keysCover;
    @JSONField(name = "keys_title")
    private String keysTitle;
    private String page;
    @JSONField(name = "relation_keys")
    private List<HotWord> relationKeys;
    @JSONField(name = "updated_at")
    private long updatedAt;
    @JSONField(name = "video_lists")
    private List<VideoInfo> videoInfos;
    @JSONField(name = "view_key_title")
    private String viewKeyTitle;

    public String getId() {
        return this.f29290id;
    }

    public void setId(String str) {
        this.f29290id = str;
    }

    public String getKeyId() {
        return this.keyId;
    }

    public void setKeyId(String str) {
        this.keyId = str;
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

    public String getPage() {
        return this.page;
    }

    public void setPage(String str) {
        this.page = str;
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

    public String getCoverFilename() {
        return this.coverFilename;
    }

    public void setCoverFilename(String str) {
        this.coverFilename = str;
    }

    public long getUpdatedAt() {
        return this.updatedAt;
    }

    public void setUpdatedAt(long j) {
        this.updatedAt = j;
    }

    public List<VideoInfo> getVideoInfos() {
        return this.videoInfos;
    }

    public void setVideoInfos(List<VideoInfo> list) {
        this.videoInfos = list;
    }

    public List<HotWord> getRelationKeys() {
        return this.relationKeys;
    }

    public void setRelationKeys(List<HotWord> list) {
        this.relationKeys = list;
    }
}
