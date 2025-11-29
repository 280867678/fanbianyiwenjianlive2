package com.qq.ssw.v2.nidongde.shanque.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ShanQueVideoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.shanque.api.model.ShanQueVideoResponse */
/* loaded from: classes.dex */
public final class ShanQueVideoResponse {
    private final ShanQueData data;

    public ShanQueVideoResponse(ShanQueData shanQueData) {
        C5964j.m2153e(shanQueData, "data");
        this.data = shanQueData;
    }

    public static /* synthetic */ ShanQueVideoResponse copy$default(ShanQueVideoResponse shanQueVideoResponse, ShanQueData shanQueData, int i, Object obj) {
        if ((i & 1) != 0) {
            shanQueData = shanQueVideoResponse.data;
        }
        return shanQueVideoResponse.copy(shanQueData);
    }

    public final ShanQueData component1() {
        return this.data;
    }

    public final ShanQueVideoResponse copy(ShanQueData shanQueData) {
        C5964j.m2153e(shanQueData, "data");
        return new ShanQueVideoResponse(shanQueData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ShanQueVideoResponse) && C5964j.m2157a(this.data, ((ShanQueVideoResponse) obj).data);
    }

    public final ShanQueData getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ShanQueVideoResponse(data=");
        T.append(this.data);
        T.append(')');
        return T.toString();
    }
}
