package com.qq.ssw.v2.nidongde.wowo.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: WoWoDetailResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wowo.api.model.WoWoDetailResponse */
/* loaded from: classes.dex */
public final class WoWoDetailResponse {
    private final WoWoDetailData data;

    public WoWoDetailResponse(WoWoDetailData woWoDetailData) {
        C5964j.m2153e(woWoDetailData, "data");
        this.data = woWoDetailData;
    }

    public static /* synthetic */ WoWoDetailResponse copy$default(WoWoDetailResponse woWoDetailResponse, WoWoDetailData woWoDetailData, int i, Object obj) {
        if ((i & 1) != 0) {
            woWoDetailData = woWoDetailResponse.data;
        }
        return woWoDetailResponse.copy(woWoDetailData);
    }

    public final WoWoDetailData component1() {
        return this.data;
    }

    public final WoWoDetailResponse copy(WoWoDetailData woWoDetailData) {
        C5964j.m2153e(woWoDetailData, "data");
        return new WoWoDetailResponse(woWoDetailData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WoWoDetailResponse) && C5964j.m2157a(this.data, ((WoWoDetailResponse) obj).data);
    }

    public final WoWoDetailData getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("WoWoDetailResponse(data=");
        T.append(this.data);
        T.append(')');
        return T.toString();
    }
}
