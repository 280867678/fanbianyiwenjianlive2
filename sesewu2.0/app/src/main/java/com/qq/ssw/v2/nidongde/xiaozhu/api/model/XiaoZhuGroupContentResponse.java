package com.qq.ssw.v2.nidongde.xiaozhu.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiaoZhuGroupContentResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuGroupContentResponse */
/* loaded from: classes.dex */
public final class XiaoZhuGroupContentResponse {
    private final int lower;
    private final int total;
    private final int upper;
    private final List<XiaoZhuVideo> videos;

    public XiaoZhuGroupContentResponse(List<XiaoZhuVideo> list, int i, int i2, int i3) {
        C5964j.m2153e(list, "videos");
        this.videos = list;
        this.lower = i;
        this.upper = i2;
        this.total = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiaoZhuGroupContentResponse copy$default(XiaoZhuGroupContentResponse xiaoZhuGroupContentResponse, List list, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            list = xiaoZhuGroupContentResponse.videos;
        }
        if ((i4 & 2) != 0) {
            i = xiaoZhuGroupContentResponse.lower;
        }
        if ((i4 & 4) != 0) {
            i2 = xiaoZhuGroupContentResponse.upper;
        }
        if ((i4 & 8) != 0) {
            i3 = xiaoZhuGroupContentResponse.total;
        }
        return xiaoZhuGroupContentResponse.copy(list, i, i2, i3);
    }

    public final List<XiaoZhuVideo> component1() {
        return this.videos;
    }

    public final int component2() {
        return this.lower;
    }

    public final int component3() {
        return this.upper;
    }

    public final int component4() {
        return this.total;
    }

    public final XiaoZhuGroupContentResponse copy(List<XiaoZhuVideo> list, int i, int i2, int i3) {
        C5964j.m2153e(list, "videos");
        return new XiaoZhuGroupContentResponse(list, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiaoZhuGroupContentResponse)) {
            return false;
        }
        XiaoZhuGroupContentResponse xiaoZhuGroupContentResponse = (XiaoZhuGroupContentResponse) obj;
        return C5964j.m2157a(this.videos, xiaoZhuGroupContentResponse.videos) && this.lower == xiaoZhuGroupContentResponse.lower && this.upper == xiaoZhuGroupContentResponse.upper && this.total == xiaoZhuGroupContentResponse.total;
    }

    public final int getLower() {
        return this.lower;
    }

    public final int getTotal() {
        return this.total;
    }

    public final int getUpper() {
        return this.upper;
    }

    public final List<XiaoZhuVideo> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        return Integer.hashCode(this.total) + outline.m3637b(this.upper, outline.m3637b(this.lower, this.videos.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XiaoZhuGroupContentResponse(videos=");
        T.append(this.videos);
        T.append(", lower=");
        T.append(this.lower);
        T.append(", upper=");
        T.append(this.upper);
        T.append(", total=");
        return outline.m3658H(T, this.total, ')');
    }
}
