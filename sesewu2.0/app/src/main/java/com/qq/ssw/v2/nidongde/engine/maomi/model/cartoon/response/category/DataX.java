package com.qq.ssw.v2.nidongde.engine.maomi.model.cartoon.response.category;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: DataX.kt */
/* renamed from: com.qq.ssw.v2.nidongde.engine.maomi.model.cartoon.response.category.DataX */
/* loaded from: classes.dex */
public final class DataX {
    private final int browses;

    /* renamed from: id */
    private final int f2741id;
    private final String image;
    private final boolean is_praise;
    private final int liked;
    private final String name;
    private final int praises;

    public DataX(int i, int i2, String str, boolean z, int i3, String str2, int i4) {
        C5964j.m2153e(str, "image");
        C5964j.m2153e(str2, "name");
        this.browses = i;
        this.f2741id = i2;
        this.image = str;
        this.is_praise = z;
        this.liked = i3;
        this.name = str2;
        this.praises = i4;
    }

    public static /* synthetic */ DataX copy$default(DataX dataX, int i, int i2, String str, boolean z, int i3, String str2, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = dataX.browses;
        }
        if ((i5 & 2) != 0) {
            i2 = dataX.f2741id;
        }
        int i6 = i2;
        if ((i5 & 4) != 0) {
            str = dataX.image;
        }
        String str3 = str;
        if ((i5 & 8) != 0) {
            z = dataX.is_praise;
        }
        boolean z2 = z;
        if ((i5 & 16) != 0) {
            i3 = dataX.liked;
        }
        int i7 = i3;
        if ((i5 & 32) != 0) {
            str2 = dataX.name;
        }
        String str4 = str2;
        if ((i5 & 64) != 0) {
            i4 = dataX.praises;
        }
        return dataX.copy(i, i6, str3, z2, i7, str4, i4);
    }

    public final int component1() {
        return this.browses;
    }

    public final int component2() {
        return this.f2741id;
    }

    public final String component3() {
        return this.image;
    }

    public final boolean component4() {
        return this.is_praise;
    }

    public final int component5() {
        return this.liked;
    }

    public final String component6() {
        return this.name;
    }

    public final int component7() {
        return this.praises;
    }

    public final DataX copy(int i, int i2, String str, boolean z, int i3, String str2, int i4) {
        C5964j.m2153e(str, "image");
        C5964j.m2153e(str2, "name");
        return new DataX(i, i2, str, z, i3, str2, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataX)) {
            return false;
        }
        DataX dataX = (DataX) obj;
        return this.browses == dataX.browses && this.f2741id == dataX.f2741id && C5964j.m2157a(this.image, dataX.image) && this.is_praise == dataX.is_praise && this.liked == dataX.liked && C5964j.m2157a(this.name, dataX.name) && this.praises == dataX.praises;
    }

    public final int getBrowses() {
        return this.browses;
    }

    public final int getId() {
        return this.f2741id;
    }

    public final String getImage() {
        return this.image;
    }

    public final int getLiked() {
        return this.liked;
    }

    public final String getName() {
        return this.name;
    }

    public final int getPraises() {
        return this.praises;
    }

    public int hashCode() {
        int S = outline.m3647S(this.image, outline.m3637b(this.f2741id, Integer.hashCode(this.browses) * 31, 31), 31);
        boolean z = this.is_praise;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return Integer.hashCode(this.praises) + outline.m3647S(this.name, outline.m3637b(this.liked, (S + i) * 31, 31), 31);
    }

    public final boolean is_praise() {
        return this.is_praise;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("DataX(browses=");
        T.append(this.browses);
        T.append(", id=");
        T.append(this.f2741id);
        T.append(", image=");
        T.append(this.image);
        T.append(", is_praise=");
        T.append(this.is_praise);
        T.append(", liked=");
        T.append(this.liked);
        T.append(", name=");
        T.append(this.name);
        T.append(", praises=");
        return outline.m3658H(T, this.praises, ')');
    }
}
