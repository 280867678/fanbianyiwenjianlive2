package com.qq.ssw.v2.nidongde.p010kh.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KHCommonRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kh.api.model.KHCommonRequest */
/* loaded from: classes.dex */
public final class KHCommonRequest {

    /* renamed from: ct */
    private final String f2769ct;
    private final String key;

    public KHCommonRequest(String str, String str2) {
        C5964j.m2153e(str, "ct");
        C5964j.m2153e(str2, "key");
        this.f2769ct = str;
        this.key = str2;
    }

    public static /* synthetic */ KHCommonRequest copy$default(KHCommonRequest kHCommonRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kHCommonRequest.f2769ct;
        }
        if ((i & 2) != 0) {
            str2 = kHCommonRequest.key;
        }
        return kHCommonRequest.copy(str, str2);
    }

    public final String component1() {
        return this.f2769ct;
    }

    public final String component2() {
        return this.key;
    }

    public final KHCommonRequest copy(String str, String str2) {
        C5964j.m2153e(str, "ct");
        C5964j.m2153e(str2, "key");
        return new KHCommonRequest(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHCommonRequest)) {
            return false;
        }
        KHCommonRequest kHCommonRequest = (KHCommonRequest) obj;
        return C5964j.m2157a(this.f2769ct, kHCommonRequest.f2769ct) && C5964j.m2157a(this.key, kHCommonRequest.key);
    }

    public final String getCt() {
        return this.f2769ct;
    }

    public final String getKey() {
        return this.key;
    }

    public int hashCode() {
        return this.key.hashCode() + (this.f2769ct.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KHCommonRequest(ct=");
        T.append(this.f2769ct);
        T.append(", key=");
        return outline.m3654L(T, this.key, ')');
    }
}
