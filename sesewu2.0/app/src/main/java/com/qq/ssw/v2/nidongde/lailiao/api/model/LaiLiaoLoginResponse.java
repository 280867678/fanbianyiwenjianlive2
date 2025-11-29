package com.qq.ssw.v2.nidongde.lailiao.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LaiLiaoLoginResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoLoginResponse */
/* loaded from: classes.dex */
public final class LaiLiaoLoginResponse {

    /* renamed from: id */
    private final String f2818id;
    private final String token;

    public LaiLiaoLoginResponse(String str, String str2) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "token");
        this.f2818id = str;
        this.token = str2;
    }

    public static /* synthetic */ LaiLiaoLoginResponse copy$default(LaiLiaoLoginResponse laiLiaoLoginResponse, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = laiLiaoLoginResponse.f2818id;
        }
        if ((i & 2) != 0) {
            str2 = laiLiaoLoginResponse.token;
        }
        return laiLiaoLoginResponse.copy(str, str2);
    }

    public final String component1() {
        return this.f2818id;
    }

    public final String component2() {
        return this.token;
    }

    public final LaiLiaoLoginResponse copy(String str, String str2) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "token");
        return new LaiLiaoLoginResponse(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LaiLiaoLoginResponse)) {
            return false;
        }
        LaiLiaoLoginResponse laiLiaoLoginResponse = (LaiLiaoLoginResponse) obj;
        return C5964j.m2157a(this.f2818id, laiLiaoLoginResponse.f2818id) && C5964j.m2157a(this.token, laiLiaoLoginResponse.token);
    }

    public final String getId() {
        return this.f2818id;
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return this.token.hashCode() + (this.f2818id.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LaiLiaoLoginResponse(id=");
        T.append(this.f2818id);
        T.append(", token=");
        return outline.m3654L(T, this.token, ')');
    }
}
