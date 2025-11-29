package com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: TianMeiFakeVideoDetailResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeVideoDetailResponse */
/* loaded from: classes.dex */
public final class TianMeiFakeVideoDetailResponse {
    private final TianMeiFakeVideo video;

    public TianMeiFakeVideoDetailResponse(TianMeiFakeVideo tianMeiFakeVideo) {
        C5964j.m2153e(tianMeiFakeVideo, "video");
        this.video = tianMeiFakeVideo;
    }

    public static /* synthetic */ TianMeiFakeVideoDetailResponse copy$default(TianMeiFakeVideoDetailResponse tianMeiFakeVideoDetailResponse, TianMeiFakeVideo tianMeiFakeVideo, int i, Object obj) {
        if ((i & 1) != 0) {
            tianMeiFakeVideo = tianMeiFakeVideoDetailResponse.video;
        }
        return tianMeiFakeVideoDetailResponse.copy(tianMeiFakeVideo);
    }

    public final TianMeiFakeVideo component1() {
        return this.video;
    }

    public final TianMeiFakeVideoDetailResponse copy(TianMeiFakeVideo tianMeiFakeVideo) {
        C5964j.m2153e(tianMeiFakeVideo, "video");
        return new TianMeiFakeVideoDetailResponse(tianMeiFakeVideo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TianMeiFakeVideoDetailResponse) && C5964j.m2157a(this.video, ((TianMeiFakeVideoDetailResponse) obj).video);
    }

    public final TianMeiFakeVideo getVideo() {
        return this.video;
    }

    public int hashCode() {
        return this.video.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("TianMeiFakeVideoDetailResponse(video=");
        T.append(this.video);
        T.append(')');
        return T.toString();
    }
}
