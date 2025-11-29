package com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response;

import tencent.p583s1.outline;

/* compiled from: TianMeiUserInfoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiUserInfoResponse */
/* loaded from: classes.dex */
public final class TianMeiUserInfoResponse {

    /* renamed from: id */
    private final int f2972id;

    public TianMeiUserInfoResponse(int i) {
        this.f2972id = i;
    }

    public static /* synthetic */ TianMeiUserInfoResponse copy$default(TianMeiUserInfoResponse tianMeiUserInfoResponse, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = tianMeiUserInfoResponse.f2972id;
        }
        return tianMeiUserInfoResponse.copy(i);
    }

    public final int component1() {
        return this.f2972id;
    }

    public final TianMeiUserInfoResponse copy(int i) {
        return new TianMeiUserInfoResponse(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TianMeiUserInfoResponse) && this.f2972id == ((TianMeiUserInfoResponse) obj).f2972id;
    }

    public final int getId() {
        return this.f2972id;
    }

    public int hashCode() {
        return Integer.hashCode(this.f2972id);
    }

    public String toString() {
        return outline.m3658H(outline.m3646T("TianMeiUserInfoResponse(id="), this.f2972id, ')');
    }
}
