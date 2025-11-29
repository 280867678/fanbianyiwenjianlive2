package com.qq.ssw.v2.nidongde.daxiaojie.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: DXJVideoDetailResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJVideoDetailResponse */
/* loaded from: classes.dex */
public final class DXJVideoDetailResponse {
    private final DXJVideoDetail data;

    public DXJVideoDetailResponse(DXJVideoDetail dXJVideoDetail) {
        C5964j.m2153e(dXJVideoDetail, "data");
        this.data = dXJVideoDetail;
    }

    public static /* synthetic */ DXJVideoDetailResponse copy$default(DXJVideoDetailResponse dXJVideoDetailResponse, DXJVideoDetail dXJVideoDetail, int i, Object obj) {
        if ((i & 1) != 0) {
            dXJVideoDetail = dXJVideoDetailResponse.data;
        }
        return dXJVideoDetailResponse.copy(dXJVideoDetail);
    }

    public final DXJVideoDetail component1() {
        return this.data;
    }

    public final DXJVideoDetailResponse copy(DXJVideoDetail dXJVideoDetail) {
        C5964j.m2153e(dXJVideoDetail, "data");
        return new DXJVideoDetailResponse(dXJVideoDetail);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DXJVideoDetailResponse) && C5964j.m2157a(this.data, ((DXJVideoDetailResponse) obj).data);
    }

    public final DXJVideoDetail getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("DXJVideoDetailResponse(data=");
        T.append(this.data);
        T.append(')');
        return T.toString();
    }
}
