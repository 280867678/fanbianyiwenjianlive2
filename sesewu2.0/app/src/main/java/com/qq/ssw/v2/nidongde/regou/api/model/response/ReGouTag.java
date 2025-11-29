package com.qq.ssw.v2.nidongde.regou.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ReGouDSPVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouTag */
/* loaded from: classes.dex */
public final class ReGouTag {

    /* renamed from: id */
    private final int f2926id;
    private final String name;

    public ReGouTag(int i, String str) {
        C5964j.m2153e(str, "name");
        this.f2926id = i;
        this.name = str;
    }

    public static /* synthetic */ ReGouTag copy$default(ReGouTag reGouTag, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = reGouTag.f2926id;
        }
        if ((i2 & 2) != 0) {
            str = reGouTag.name;
        }
        return reGouTag.copy(i, str);
    }

    public final int component1() {
        return this.f2926id;
    }

    public final String component2() {
        return this.name;
    }

    public final ReGouTag copy(int i, String str) {
        C5964j.m2153e(str, "name");
        return new ReGouTag(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReGouTag)) {
            return false;
        }
        ReGouTag reGouTag = (ReGouTag) obj;
        return this.f2926id == reGouTag.f2926id && C5964j.m2157a(this.name, reGouTag.name);
    }

    public final int getId() {
        return this.f2926id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode() + (Integer.hashCode(this.f2926id) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ReGouTag(id=");
        T.append(this.f2926id);
        T.append(", name=");
        return outline.m3654L(T, this.name, ')');
    }
}
