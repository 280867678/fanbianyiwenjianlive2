package com.qq.ssw.v2.nidongde.zyd.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ZYDVideoDetail.kt */
/* renamed from: com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDVideoDetail */
/* loaded from: classes.dex */
public final class ZYDVideoDetail {
    private final ZYDVideo info;

    public ZYDVideoDetail(ZYDVideo zYDVideo) {
        C5964j.m2153e(zYDVideo, "info");
        this.info = zYDVideo;
    }

    public static /* synthetic */ ZYDVideoDetail copy$default(ZYDVideoDetail zYDVideoDetail, ZYDVideo zYDVideo, int i, Object obj) {
        if ((i & 1) != 0) {
            zYDVideo = zYDVideoDetail.info;
        }
        return zYDVideoDetail.copy(zYDVideo);
    }

    public final ZYDVideo component1() {
        return this.info;
    }

    public final ZYDVideoDetail copy(ZYDVideo zYDVideo) {
        C5964j.m2153e(zYDVideo, "info");
        return new ZYDVideoDetail(zYDVideo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZYDVideoDetail) && C5964j.m2157a(this.info, ((ZYDVideoDetail) obj).info);
    }

    public final ZYDVideo getInfo() {
        return this.info;
    }

    public int hashCode() {
        return this.info.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ZYDVideoDetail(info=");
        T.append(this.info);
        T.append(')');
        return T.toString();
    }
}
