package com.hex.wanshiwu.v2.nidongde.engine.xiaozhu.model.search;

import com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuVideo;
import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.xiaozhu.model.search.XiaoZhuShiPinSearchResponse */
/* loaded from: classes2.dex */
public class XiaoZhuShiPinSearchResponse {
    public long lower;
    public long total;
    public long upper;
    public List<XiaoZhuVideo> videos;

    public long getLower() {
        return this.lower;
    }

    public long getTotal() {
        return this.total;
    }

    public long getUpper() {
        return this.upper;
    }

    public List<XiaoZhuVideo> getVideos() {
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

    public void setVideos(List<XiaoZhuVideo> list) {
        this.videos = list;
    }
}
