package com.qq.ssw.v2.nidongde.migu.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MiGuUserInfo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.migu.api.model.MiGuUserInfo */
/* loaded from: classes.dex */
public final class MiGuUserInfo {

    /* renamed from: id */
    private final String f2891id;

    public MiGuUserInfo(String str) {
        C5964j.m2153e(str, "id");
        this.f2891id = str;
    }

    public static /* synthetic */ MiGuUserInfo copy$default(MiGuUserInfo miGuUserInfo, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = miGuUserInfo.f2891id;
        }
        return miGuUserInfo.copy(str);
    }

    public final String component1() {
        return this.f2891id;
    }

    public final MiGuUserInfo copy(String str) {
        C5964j.m2153e(str, "id");
        return new MiGuUserInfo(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MiGuUserInfo) && C5964j.m2157a(this.f2891id, ((MiGuUserInfo) obj).f2891id);
    }

    public final String getId() {
        return this.f2891id;
    }

    public int hashCode() {
        return this.f2891id.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("MiGuUserInfo(id="), this.f2891id, ')');
    }
}
