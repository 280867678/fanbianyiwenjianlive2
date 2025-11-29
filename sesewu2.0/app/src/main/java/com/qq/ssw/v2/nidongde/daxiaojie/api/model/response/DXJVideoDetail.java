package com.qq.ssw.v2.nidongde.daxiaojie.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: DXJVideoDetailResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJVideoDetail */
/* loaded from: classes.dex */
public final class DXJVideoDetail {
    private final List<DXJVideo> likevideos;
    private final DXJVideo videoinfo;

    /* renamed from: xl */
    private final DXJVideoXL f2735xl;

    public DXJVideoDetail(DXJVideo dXJVideo, List<DXJVideo> list, DXJVideoXL dXJVideoXL) {
        C5964j.m2153e(dXJVideo, "videoinfo");
        C5964j.m2153e(list, "likevideos");
        C5964j.m2153e(dXJVideoXL, "xl");
        this.videoinfo = dXJVideo;
        this.likevideos = list;
        this.f2735xl = dXJVideoXL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DXJVideoDetail copy$default(DXJVideoDetail dXJVideoDetail, DXJVideo dXJVideo, List list, DXJVideoXL dXJVideoXL, int i, Object obj) {
        if ((i & 1) != 0) {
            dXJVideo = dXJVideoDetail.videoinfo;
        }
        if ((i & 2) != 0) {
            list = dXJVideoDetail.likevideos;
        }
        if ((i & 4) != 0) {
            dXJVideoXL = dXJVideoDetail.f2735xl;
        }
        return dXJVideoDetail.copy(dXJVideo, list, dXJVideoXL);
    }

    public final DXJVideo component1() {
        return this.videoinfo;
    }

    public final List<DXJVideo> component2() {
        return this.likevideos;
    }

    public final DXJVideoXL component3() {
        return this.f2735xl;
    }

    public final DXJVideoDetail copy(DXJVideo dXJVideo, List<DXJVideo> list, DXJVideoXL dXJVideoXL) {
        C5964j.m2153e(dXJVideo, "videoinfo");
        C5964j.m2153e(list, "likevideos");
        C5964j.m2153e(dXJVideoXL, "xl");
        return new DXJVideoDetail(dXJVideo, list, dXJVideoXL);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DXJVideoDetail)) {
            return false;
        }
        DXJVideoDetail dXJVideoDetail = (DXJVideoDetail) obj;
        return C5964j.m2157a(this.videoinfo, dXJVideoDetail.videoinfo) && C5964j.m2157a(this.likevideos, dXJVideoDetail.likevideos) && C5964j.m2157a(this.f2735xl, dXJVideoDetail.f2735xl);
    }

    public final List<DXJVideo> getLikevideos() {
        return this.likevideos;
    }

    public final DXJVideo getVideoinfo() {
        return this.videoinfo;
    }

    public final DXJVideoXL getXl() {
        return this.f2735xl;
    }

    public int hashCode() {
        return this.f2735xl.hashCode() + outline.m3632d0(this.likevideos, this.videoinfo.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("DXJVideoDetail(videoinfo=");
        T.append(this.videoinfo);
        T.append(", likevideos=");
        T.append(this.likevideos);
        T.append(", xl=");
        T.append(this.f2735xl);
        T.append(')');
        return T.toString();
    }
}
