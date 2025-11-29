package com.qq.ssw.v2.nidongde.migu.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MiGuLoginInfo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.migu.api.model.MiGuLoginInfo */
/* loaded from: classes.dex */
public final class MiGuLoginInfo {

    /* renamed from: id */
    private final String f2890id;
    private final String token;

    public MiGuLoginInfo(String str, String str2) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "token");
        this.f2890id = str;
        this.token = str2;
    }

    public static /* synthetic */ MiGuLoginInfo copy$default(MiGuLoginInfo miGuLoginInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = miGuLoginInfo.f2890id;
        }
        if ((i & 2) != 0) {
            str2 = miGuLoginInfo.token;
        }
        return miGuLoginInfo.copy(str, str2);
    }

    public final String component1() {
        return this.f2890id;
    }

    public final String component2() {
        return this.token;
    }

    public final MiGuLoginInfo copy(String str, String str2) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "token");
        return new MiGuLoginInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiGuLoginInfo)) {
            return false;
        }
        MiGuLoginInfo miGuLoginInfo = (MiGuLoginInfo) obj;
        return C5964j.m2157a(this.f2890id, miGuLoginInfo.f2890id) && C5964j.m2157a(this.token, miGuLoginInfo.token);
    }

    public final String getId() {
        return this.f2890id;
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return this.token.hashCode() + (this.f2890id.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MiGuLoginInfo(id=");
        T.append(this.f2890id);
        T.append(", token=");
        return outline.m3654L(T, this.token, ')');
    }
}
