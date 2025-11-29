package com.hex.wanshiwu.v2.nidongde.engine.yumi.model.detail;

import com.google.gson.annotations.SerializedName;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.yumi.model.detail.Data */
/* loaded from: classes2.dex */
public class Data {
    @SerializedName("httpurl")
    public String mHttpurl;
    @SerializedName("httpurl_1080p")
    public Object mHttpurl1080P;
    @SerializedName("httpurl_2k")
    public Object mHttpurl2K;
    @SerializedName("httpurl_480p")
    public String mHttpurl480P;
    @SerializedName("httpurl_4k")
    public Object mHttpurl4K;
    @SerializedName("httpurl_720p")
    public String mHttpurl720P;
    @SerializedName("httpurl_preview")
    public Object mHttpurlPreview;
    @SerializedName("iscai")
    public Long mIscai;
    @SerializedName("isfavorite")
    public Long mIsfavorite;
    @SerializedName("iszan")
    public Long mIszan;
    @SerializedName("taskdone")
    public Long mTaskdone;

    public String getHttpurl() {
        return this.mHttpurl;
    }

    public Object getHttpurl1080P() {
        return this.mHttpurl1080P;
    }

    public Object getHttpurl2K() {
        return this.mHttpurl2K;
    }

    public String getHttpurl480P() {
        return this.mHttpurl480P;
    }

    public Object getHttpurl4K() {
        return this.mHttpurl4K;
    }

    public String getHttpurl720P() {
        return this.mHttpurl720P;
    }

    public Object getHttpurlPreview() {
        return this.mHttpurlPreview;
    }

    public Long getIscai() {
        return this.mIscai;
    }

    public Long getIsfavorite() {
        return this.mIsfavorite;
    }

    public Long getIszan() {
        return this.mIszan;
    }

    public Long getTaskdone() {
        return this.mTaskdone;
    }

    public void setHttpurl(String str) {
        this.mHttpurl = str;
    }

    public void setHttpurl1080P(Object obj) {
        this.mHttpurl1080P = obj;
    }

    public void setHttpurl2K(Object obj) {
        this.mHttpurl2K = obj;
    }

    public void setHttpurl480P(String str) {
        this.mHttpurl480P = str;
    }

    public void setHttpurl4K(Object obj) {
        this.mHttpurl4K = obj;
    }

    public void setHttpurl720P(String str) {
        this.mHttpurl720P = str;
    }

    public void setHttpurlPreview(Object obj) {
        this.mHttpurlPreview = obj;
    }

    public void setIscai(Long l) {
        this.mIscai = l;
    }

    public void setIsfavorite(Long l) {
        this.mIsfavorite = l;
    }

    public void setIszan(Long l) {
        this.mIszan = l;
    }

    public void setTaskdone(Long l) {
        this.mTaskdone = l;
    }
}
