package com.qq.ssw.v2.nidongde.ningmeng.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: NingMengChannel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengChannel */
/* loaded from: classes.dex */
public final class NingMengChannel {

    /* renamed from: id */
    private final int f2899id;
    private final String name;
    private final int sort;

    public NingMengChannel(int i, String str, int i2) {
        C5964j.m2153e(str, "name");
        this.f2899id = i;
        this.name = str;
        this.sort = i2;
    }

    public static /* synthetic */ NingMengChannel copy$default(NingMengChannel ningMengChannel, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = ningMengChannel.f2899id;
        }
        if ((i3 & 2) != 0) {
            str = ningMengChannel.name;
        }
        if ((i3 & 4) != 0) {
            i2 = ningMengChannel.sort;
        }
        return ningMengChannel.copy(i, str, i2);
    }

    public final int component1() {
        return this.f2899id;
    }

    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.sort;
    }

    public final NingMengChannel copy(int i, String str, int i2) {
        C5964j.m2153e(str, "name");
        return new NingMengChannel(i, str, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NingMengChannel)) {
            return false;
        }
        NingMengChannel ningMengChannel = (NingMengChannel) obj;
        return this.f2899id == ningMengChannel.f2899id && C5964j.m2157a(this.name, ningMengChannel.name) && this.sort == ningMengChannel.sort;
    }

    public final int getId() {
        return this.f2899id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getSort() {
        return this.sort;
    }

    public int hashCode() {
        return Integer.hashCode(this.sort) + outline.m3647S(this.name, Integer.hashCode(this.f2899id) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("NingMengChannel(id=");
        T.append(this.f2899id);
        T.append(", name=");
        T.append(this.name);
        T.append(", sort=");
        return outline.m3658H(T, this.sort, ')');
    }
}
