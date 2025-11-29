package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.category;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DataX.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.category.DataX */
/* loaded from: classes2.dex */
public final class DataX {
    public final int browses;

    /* renamed from: id */
    public final int f29632id;
    @NotNull
    public final String image;
    public final boolean is_praise;
    public final int liked;
    @NotNull
    public final String name;
    public final int praises;

    public DataX(int i, int i2, @NotNull String image, boolean z, int i3, @NotNull String name, int i4) {
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(name, "name");
        this.browses = i;
        this.f29632id = i2;
        this.image = image;
        this.is_praise = z;
        this.liked = i3;
        this.name = name;
        this.praises = i4;
    }

    public static /* synthetic */ DataX copy$default(DataX dataX, int i, int i2, String str, boolean z, int i3, String str2, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = dataX.browses;
        }
        if ((i5 & 2) != 0) {
            i2 = dataX.f29632id;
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
        return this.f29632id;
    }

    @NotNull
    public final String component3() {
        return this.image;
    }

    public final boolean component4() {
        return this.is_praise;
    }

    public final int component5() {
        return this.liked;
    }

    @NotNull
    public final String component6() {
        return this.name;
    }

    public final int component7() {
        return this.praises;
    }

    @NotNull
    public final DataX copy(int i, int i2, @NotNull String image, boolean z, int i3, @NotNull String name, int i4) {
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(name, "name");
        return new DataX(i, i2, image, z, i3, name, i4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataX)) {
            return false;
        }
        DataX dataX = (DataX) obj;
        return this.browses == dataX.browses && this.f29632id == dataX.f29632id && Intrinsics.m3933a((Object) this.image, (Object) dataX.image) && this.is_praise == dataX.is_praise && this.liked == dataX.liked && Intrinsics.m3933a((Object) this.name, (Object) dataX.name) && this.praises == dataX.praises;
    }

    public final int getBrowses() {
        return this.browses;
    }

    public final int getId() {
        return this.f29632id;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    public final int getLiked() {
        return this.liked;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getPraises() {
        return this.praises;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        hashCode = Integer.valueOf(this.browses).hashCode();
        hashCode2 = Integer.valueOf(this.f29632id).hashCode();
        int hashCode5 = ((((hashCode * 31) + hashCode2) * 31) + this.image.hashCode()) * 31;
        boolean z = this.is_praise;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        hashCode3 = Integer.valueOf(this.liked).hashCode();
        hashCode4 = Integer.valueOf(this.praises).hashCode();
        return ((((((hashCode5 + i) * 31) + hashCode3) * 31) + this.name.hashCode()) * 31) + hashCode4;
    }

    public final boolean is_praise() {
        return this.is_praise;
    }

    @NotNull
    public String toString() {
        return "DataX(browses=" + this.browses + ", id=" + this.f29632id + ", image=" + this.image + ", is_praise=" + this.is_praise + ", liked=" + this.liked + ", name=" + this.name + ", praises=" + this.praises + ')';
    }
}
