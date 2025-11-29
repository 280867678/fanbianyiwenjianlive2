package com.qq.ssw.v2.nidongde.bale.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: BLFirstCategoryContent.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bale.api.model.BLFirstCategoryContent */
/* loaded from: classes.dex */
public final class BLFirstCategoryContent {

    /* renamed from: id */
    private final int f2711id;
    private final boolean isAd;
    private final List<BLVideo> list;
    private final String name;

    public BLFirstCategoryContent(boolean z, String str, int i, List<BLVideo> list) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(list, "list");
        this.isAd = z;
        this.name = str;
        this.f2711id = i;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BLFirstCategoryContent copy$default(BLFirstCategoryContent bLFirstCategoryContent, boolean z, String str, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = bLFirstCategoryContent.isAd;
        }
        if ((i2 & 2) != 0) {
            str = bLFirstCategoryContent.name;
        }
        if ((i2 & 4) != 0) {
            i = bLFirstCategoryContent.f2711id;
        }
        if ((i2 & 8) != 0) {
            list = bLFirstCategoryContent.list;
        }
        return bLFirstCategoryContent.copy(z, str, i, list);
    }

    public final boolean component1() {
        return this.isAd;
    }

    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.f2711id;
    }

    public final List<BLVideo> component4() {
        return this.list;
    }

    public final BLFirstCategoryContent copy(boolean z, String str, int i, List<BLVideo> list) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(list, "list");
        return new BLFirstCategoryContent(z, str, i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BLFirstCategoryContent)) {
            return false;
        }
        BLFirstCategoryContent bLFirstCategoryContent = (BLFirstCategoryContent) obj;
        return this.isAd == bLFirstCategoryContent.isAd && C5964j.m2157a(this.name, bLFirstCategoryContent.name) && this.f2711id == bLFirstCategoryContent.f2711id && C5964j.m2157a(this.list, bLFirstCategoryContent.list);
    }

    public final int getId() {
        return this.f2711id;
    }

    public final List<BLVideo> getList() {
        return this.list;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        boolean z = this.isAd;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return this.list.hashCode() + outline.m3637b(this.f2711id, outline.m3647S(this.name, i * 31, 31), 31);
    }

    public final boolean isAd() {
        return this.isAd;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("BLFirstCategoryContent(isAd=");
        T.append(this.isAd);
        T.append(", name=");
        T.append(this.name);
        T.append(", id=");
        T.append(this.f2711id);
        T.append(", list=");
        return outline.m3651O(T, this.list, ')');
    }
}
