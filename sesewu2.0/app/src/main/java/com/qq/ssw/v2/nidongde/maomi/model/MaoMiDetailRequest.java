package com.qq.ssw.v2.nidongde.maomi.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MaoMiDetailRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.maomi.model.MaoMiDetailRequest */
/* loaded from: classes.dex */
public final class MaoMiDetailRequest {

    /* renamed from: id */
    private final String f2879id;

    public MaoMiDetailRequest(String str) {
        C5964j.m2153e(str, "id");
        this.f2879id = str;
    }

    public static /* synthetic */ MaoMiDetailRequest copy$default(MaoMiDetailRequest maoMiDetailRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = maoMiDetailRequest.f2879id;
        }
        return maoMiDetailRequest.copy(str);
    }

    public final String component1() {
        return this.f2879id;
    }

    public final MaoMiDetailRequest copy(String str) {
        C5964j.m2153e(str, "id");
        return new MaoMiDetailRequest(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MaoMiDetailRequest) && C5964j.m2157a(this.f2879id, ((MaoMiDetailRequest) obj).f2879id);
    }

    public final String getId() {
        return this.f2879id;
    }

    public int hashCode() {
        return this.f2879id.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("MaoMiDetailRequest(id="), this.f2879id, ')');
    }
}
