package com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.response.detail;

import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.response.detail.Data */
/* loaded from: classes2.dex */
public class Data {
    public List<AdPage> adPage;
    public List<Recommend> recommend;
    public VideoInfo video_info;

    public List<AdPage> getAdPage() {
        return this.adPage;
    }

    public List<Recommend> getRecommend() {
        return this.recommend;
    }

    public VideoInfo getVideoInfo() {
        return this.video_info;
    }

    public void setAdPage(List<AdPage> list) {
        this.adPage = list;
    }

    public void setRecommend(List<Recommend> list) {
        this.recommend = list;
    }

    public void setVideoInfo(VideoInfo videoInfo) {
        this.video_info = videoInfo;
    }
}
