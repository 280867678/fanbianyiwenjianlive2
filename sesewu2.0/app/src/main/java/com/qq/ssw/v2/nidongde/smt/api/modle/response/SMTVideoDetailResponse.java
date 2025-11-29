package com.qq.ssw.v2.nidongde.smt.api.modle.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: SMTVideoDetailResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTVideoDetailResponse */
/* loaded from: classes.dex */
public final class SMTVideoDetailResponse {
    private final SMTVideo detail;

    public SMTVideoDetailResponse(SMTVideo sMTVideo) {
        C5964j.m2153e(sMTVideo, "detail");
        this.detail = sMTVideo;
    }

    public static /* synthetic */ SMTVideoDetailResponse copy$default(SMTVideoDetailResponse sMTVideoDetailResponse, SMTVideo sMTVideo, int i, Object obj) {
        if ((i & 1) != 0) {
            sMTVideo = sMTVideoDetailResponse.detail;
        }
        return sMTVideoDetailResponse.copy(sMTVideo);
    }

    public final SMTVideo component1() {
        return this.detail;
    }

    public final SMTVideoDetailResponse copy(SMTVideo sMTVideo) {
        C5964j.m2153e(sMTVideo, "detail");
        return new SMTVideoDetailResponse(sMTVideo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SMTVideoDetailResponse) && C5964j.m2157a(this.detail, ((SMTVideoDetailResponse) obj).detail);
    }

    public final SMTVideo getDetail() {
        return this.detail;
    }

    public int hashCode() {
        return this.detail.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("SMTVideoDetailResponse(detail=");
        T.append(this.detail);
        T.append(')');
        return T.toString();
    }
}
