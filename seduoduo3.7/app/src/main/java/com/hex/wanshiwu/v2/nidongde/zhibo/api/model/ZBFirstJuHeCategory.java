package com.hex.wanshiwu.v2.nidongde.zhibo.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZBFirstJuHeCategoriesResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zhibo.api.model.ZBFirstJuHeCategory */
/* loaded from: classes2.dex */
public final class ZBFirstJuHeCategory {
    @NotNull
    public final String Number;
    @NotNull
    public final String address;
    @NotNull
    public final String title;
    @NotNull
    public final String xinimg;

    public ZBFirstJuHeCategory(@NotNull String address, @NotNull String xinimg, @NotNull String Number, @NotNull String title) {
        Intrinsics.m3923c(address, "address");
        Intrinsics.m3923c(xinimg, "xinimg");
        Intrinsics.m3923c(Number, "Number");
        Intrinsics.m3923c(title, "title");
        this.address = address;
        this.xinimg = xinimg;
        this.Number = Number;
        this.title = title;
    }

    public static /* synthetic */ ZBFirstJuHeCategory copy$default(ZBFirstJuHeCategory zBFirstJuHeCategory, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zBFirstJuHeCategory.address;
        }
        if ((i & 2) != 0) {
            str2 = zBFirstJuHeCategory.xinimg;
        }
        if ((i & 4) != 0) {
            str3 = zBFirstJuHeCategory.Number;
        }
        if ((i & 8) != 0) {
            str4 = zBFirstJuHeCategory.title;
        }
        return zBFirstJuHeCategory.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return this.address;
    }

    @NotNull
    public final String component2() {
        return this.xinimg;
    }

    @NotNull
    public final String component3() {
        return this.Number;
    }

    @NotNull
    public final String component4() {
        return this.title;
    }

    @NotNull
    public final ZBFirstJuHeCategory copy(@NotNull String address, @NotNull String xinimg, @NotNull String Number, @NotNull String title) {
        Intrinsics.m3923c(address, "address");
        Intrinsics.m3923c(xinimg, "xinimg");
        Intrinsics.m3923c(Number, "Number");
        Intrinsics.m3923c(title, "title");
        return new ZBFirstJuHeCategory(address, xinimg, Number, title);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZBFirstJuHeCategory)) {
            return false;
        }
        ZBFirstJuHeCategory zBFirstJuHeCategory = (ZBFirstJuHeCategory) obj;
        return Intrinsics.m3933a((Object) this.address, (Object) zBFirstJuHeCategory.address) && Intrinsics.m3933a((Object) this.xinimg, (Object) zBFirstJuHeCategory.xinimg) && Intrinsics.m3933a((Object) this.Number, (Object) zBFirstJuHeCategory.Number) && Intrinsics.m3933a((Object) this.title, (Object) zBFirstJuHeCategory.title);
    }

    @NotNull
    public final String getAddress() {
        return this.address;
    }

    @NotNull
    public final String getNumber() {
        return this.Number;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getXinimg() {
        return this.xinimg;
    }

    public int hashCode() {
        return (((((this.address.hashCode() * 31) + this.xinimg.hashCode()) * 31) + this.Number.hashCode()) * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZBFirstJuHeCategory(address=" + this.address + ", xinimg=" + this.xinimg + ", Number=" + this.Number + ", title=" + this.title + ')';
    }
}
