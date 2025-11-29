package com.hex.wanshiwu.v2.nidongde.riye.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RiYeZhuanTiResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeZhuanTi */
/* loaded from: classes2.dex */
public final class RiYeZhuanTi {

    /* renamed from: id */
    public final int f31180id;
    @NotNull
    public final String pic;
    @NotNull
    public final String title;

    public RiYeZhuanTi(int i, @NotNull String pic, @NotNull String title) {
        Intrinsics.m3923c(pic, "pic");
        Intrinsics.m3923c(title, "title");
        this.f31180id = i;
        this.pic = pic;
        this.title = title;
    }

    public static /* synthetic */ RiYeZhuanTi copy$default(RiYeZhuanTi riYeZhuanTi, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = riYeZhuanTi.f31180id;
        }
        if ((i2 & 2) != 0) {
            str = riYeZhuanTi.pic;
        }
        if ((i2 & 4) != 0) {
            str2 = riYeZhuanTi.title;
        }
        return riYeZhuanTi.copy(i, str, str2);
    }

    public final int component1() {
        return this.f31180id;
    }

    @NotNull
    public final String component2() {
        return this.pic;
    }

    @NotNull
    public final String component3() {
        return this.title;
    }

    @NotNull
    public final RiYeZhuanTi copy(int i, @NotNull String pic, @NotNull String title) {
        Intrinsics.m3923c(pic, "pic");
        Intrinsics.m3923c(title, "title");
        return new RiYeZhuanTi(i, pic, title);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RiYeZhuanTi)) {
            return false;
        }
        RiYeZhuanTi riYeZhuanTi = (RiYeZhuanTi) obj;
        return this.f31180id == riYeZhuanTi.f31180id && Intrinsics.m3933a((Object) this.pic, (Object) riYeZhuanTi.pic) && Intrinsics.m3933a((Object) this.title, (Object) riYeZhuanTi.title);
    }

    public final int getId() {
        return this.f31180id;
    }

    @NotNull
    public final String getPic() {
        return this.pic;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31180id).hashCode();
        return (((hashCode * 31) + this.pic.hashCode()) * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "RiYeZhuanTi(id=" + this.f31180id + ", pic=" + this.pic + ", title=" + this.title + ')';
    }
}
