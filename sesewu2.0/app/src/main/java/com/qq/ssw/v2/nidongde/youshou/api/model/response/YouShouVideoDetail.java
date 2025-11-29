package com.qq.ssw.v2.nidongde.youshou.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YouShouVideoDetail.kt */
/* renamed from: com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouVideoDetail */
/* loaded from: classes.dex */
public final class YouShouVideoDetail {
    private final YouShouVideoDetailContent video;

    public YouShouVideoDetail(YouShouVideoDetailContent youShouVideoDetailContent) {
        C5964j.m2153e(youShouVideoDetailContent, "video");
        this.video = youShouVideoDetailContent;
    }

    public static /* synthetic */ YouShouVideoDetail copy$default(YouShouVideoDetail youShouVideoDetail, YouShouVideoDetailContent youShouVideoDetailContent, int i, Object obj) {
        if ((i & 1) != 0) {
            youShouVideoDetailContent = youShouVideoDetail.video;
        }
        return youShouVideoDetail.copy(youShouVideoDetailContent);
    }

    public final YouShouVideoDetailContent component1() {
        return this.video;
    }

    public final YouShouVideoDetail copy(YouShouVideoDetailContent youShouVideoDetailContent) {
        C5964j.m2153e(youShouVideoDetailContent, "video");
        return new YouShouVideoDetail(youShouVideoDetailContent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YouShouVideoDetail) && C5964j.m2157a(this.video, ((YouShouVideoDetail) obj).video);
    }

    public final YouShouVideoDetailContent getVideo() {
        return this.video;
    }

    public int hashCode() {
        return this.video.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YouShouVideoDetail(video=");
        T.append(this.video);
        T.append(')');
        return T.toString();
    }
}
