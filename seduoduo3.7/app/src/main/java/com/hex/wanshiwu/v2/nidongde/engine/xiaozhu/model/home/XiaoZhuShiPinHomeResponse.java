package com.hex.wanshiwu.v2.nidongde.engine.xiaozhu.model.home;

import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.xiaozhu.model.home.XiaoZhuShiPinHomeResponse */
/* loaded from: classes2.dex */
public class XiaoZhuShiPinHomeResponse {
    public long lower;
    public long total;
    public long upper;
    public List<Video> videos;

    public long getLower() {
        return this.lower;
    }

    public long getTotal() {
        return this.total;
    }

    public long getUpper() {
        return this.upper;
    }

    public List<Video> getVideos() {
        return this.videos;
    }

    public void setLower(long j) {
        this.lower = j;
    }

    public void setTotal(long j) {
        this.total = j;
    }

    public void setUpper(long j) {
        this.upper = j;
    }

    public void setVideos(List<Video> list) {
        this.videos = list;
    }
}
