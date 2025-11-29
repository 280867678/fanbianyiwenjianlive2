package com.qq.ssw.v2.nidongde.p012ks.api.model.request;

import tencent.p474og.KSSignUtil;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: KSRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ks.api.model.request.KSRequest */
/* loaded from: classes.dex */
public final class KSRequest {
    private final String data;
    private final boolean isSMT;
    private final long timestamp;

    public KSRequest(String str, long j, boolean z) {
        C5964j.m2153e(str, "data");
        this.data = str;
        this.timestamp = j;
        this.isSMT = z;
    }

    public static /* synthetic */ KSRequest copy$default(KSRequest kSRequest, String str, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kSRequest.data;
        }
        if ((i & 2) != 0) {
            j = kSRequest.timestamp;
        }
        if ((i & 4) != 0) {
            z = kSRequest.isSMT;
        }
        return kSRequest.copy(str, j, z);
    }

    public final String component1() {
        return this.data;
    }

    public final long component2() {
        return this.timestamp;
    }

    public final boolean component3() {
        return this.isSMT;
    }

    public final KSRequest copy(String str, long j, boolean z) {
        C5964j.m2153e(str, "data");
        return new KSRequest(str, j, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KSRequest)) {
            return false;
        }
        KSRequest kSRequest = (KSRequest) obj;
        return C5964j.m2157a(this.data, kSRequest.data) && this.timestamp == kSRequest.timestamp && this.isSMT == kSRequest.isSMT;
    }

    public final String getData() {
        return this.data;
    }

    public final String getSign() {
        String str = this.data;
        long j = this.timestamp;
        String b = KSSignUtil.m5326b(KSSignUtil.m5327a("_ver=v1&data=" + str + "&timestamp=" + j + "b0b6786a6fbdc35326f0d4407b92b980"));
        C5964j.m2154d(b, "sign(data, timestamp)");
        return b;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int hashCode = (Long.hashCode(this.timestamp) + (this.data.hashCode() * 31)) * 31;
        boolean z = this.isSMT;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return hashCode + i;
    }

    public final boolean isSMT() {
        return this.isSMT;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KSRequest(data=");
        T.append(this.data);
        T.append(", timestamp=");
        T.append(this.timestamp);
        T.append(", isSMT=");
        T.append(this.isSMT);
        T.append(')');
        return T.toString();
    }

    public /* synthetic */ KSRequest(String str, long j, boolean z, int i, DefaultConstructorMarker fVar) {
        this(str, (i & 2) != 0 ? System.currentTimeMillis() : j, (i & 4) != 0 ? false : z);
    }
}
