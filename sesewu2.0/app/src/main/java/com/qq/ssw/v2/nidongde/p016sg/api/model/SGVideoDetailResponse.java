package com.qq.ssw.v2.nidongde.p016sg.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: SGVideoDetail.kt */
/* renamed from: com.qq.ssw.v2.nidongde.sg.api.model.SGVideoDetailResponse */
/* loaded from: classes.dex */
public final class SGVideoDetailResponse {
    private final SGVideoDetail rescont;

    public SGVideoDetailResponse(SGVideoDetail sGVideoDetail) {
        C5964j.m2153e(sGVideoDetail, "rescont");
        this.rescont = sGVideoDetail;
    }

    public static /* synthetic */ SGVideoDetailResponse copy$default(SGVideoDetailResponse sGVideoDetailResponse, SGVideoDetail sGVideoDetail, int i, Object obj) {
        if ((i & 1) != 0) {
            sGVideoDetail = sGVideoDetailResponse.rescont;
        }
        return sGVideoDetailResponse.copy(sGVideoDetail);
    }

    public final SGVideoDetail component1() {
        return this.rescont;
    }

    public final SGVideoDetailResponse copy(SGVideoDetail sGVideoDetail) {
        C5964j.m2153e(sGVideoDetail, "rescont");
        return new SGVideoDetailResponse(sGVideoDetail);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SGVideoDetailResponse) && C5964j.m2157a(this.rescont, ((SGVideoDetailResponse) obj).rescont);
    }

    public final SGVideoDetail getRescont() {
        return this.rescont;
    }

    public int hashCode() {
        return this.rescont.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("SGVideoDetailResponse(rescont=");
        T.append(this.rescont);
        T.append(')');
        return T.toString();
    }
}
