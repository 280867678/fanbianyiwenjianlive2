package com.qq.ssw.v2.nidongde.lsj.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LSJTravelerResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJTravelerResponse */
/* loaded from: classes.dex */
public final class LSJTravelerResponse {
    private final LSJUserInfo data;

    public LSJTravelerResponse(LSJUserInfo lSJUserInfo) {
        C5964j.m2153e(lSJUserInfo, "data");
        this.data = lSJUserInfo;
    }

    public static /* synthetic */ LSJTravelerResponse copy$default(LSJTravelerResponse lSJTravelerResponse, LSJUserInfo lSJUserInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            lSJUserInfo = lSJTravelerResponse.data;
        }
        return lSJTravelerResponse.copy(lSJUserInfo);
    }

    public final LSJUserInfo component1() {
        return this.data;
    }

    public final LSJTravelerResponse copy(LSJUserInfo lSJUserInfo) {
        C5964j.m2153e(lSJUserInfo, "data");
        return new LSJTravelerResponse(lSJUserInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LSJTravelerResponse) && C5964j.m2157a(this.data, ((LSJTravelerResponse) obj).data);
    }

    public final LSJUserInfo getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LSJTravelerResponse(data=");
        T.append(this.data);
        T.append(')');
        return T.toString();
    }
}
