package com.niming.weipa.model;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* renamed from: com.niming.weipa.model.Ad */
/* loaded from: classes2.dex */
public class C5259Ad implements Serializable {
    @JSONField(name = "ad_type")
    private String ad_type;
    @JSONField(name = "comment_count")
    private int comment_count;
    @JSONField(name = "cover_path")
    private String cover_path;

    /* renamed from: id */
    private String f29275id;
    @JSONField(name = "play_url_m3u8")
    private String play_url_m3u8;
    @JSONField(name = "play_url_mp4")
    private String play_url_mp4;
    private boolean recommend;
    @JSONField(name = "recommend_count")
    private int recommend_count;
    @JSONField(name = "redirect_url")
    private String redirect_url;
    private String remark;
    private String title;

    public String getId() {
        return this.f29275id;
    }

    public void setId(String str) {
        this.f29275id = str;
    }

    public String getAdType() {
        return this.ad_type;
    }

    public void setAdType(String str) {
        this.ad_type = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getRemark() {
        return this.remark;
    }

    public void setRemark(String str) {
        this.remark = str;
    }

    public String getCoverPath() {
        return this.cover_path;
    }

    public void setCoverPath(String str) {
        this.cover_path = str;
    }

    public int getRecommendCount() {
        return this.recommend_count;
    }

    public void setRecommendCount(int i) {
        this.recommend_count = i;
    }

    public int getCommentCount() {
        return this.comment_count;
    }

    public void setCommentCount(int i) {
        this.comment_count = i;
    }

    public boolean isRecommend() {
        return this.recommend;
    }

    public void setRecommend(boolean z) {
        this.recommend = z;
    }

    public String getPlayUrlMp4() {
        return this.play_url_mp4;
    }

    public void setPlayUrlMp4(String str) {
        this.play_url_mp4 = str;
    }

    public String getPlayUrlM3u8() {
        return this.play_url_m3u8;
    }

    public void setPlayUrlM3u8(String str) {
        this.play_url_m3u8 = str;
    }

    public String getRedirectUrl() {
        return this.redirect_url;
    }

    public void setRedirectUrl(String str) {
        this.redirect_url = str;
    }
}
