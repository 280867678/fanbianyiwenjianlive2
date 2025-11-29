package com.hex.wanshiwu.v2.nidongde.zhibo.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZBActorModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zhibo.api.model.ZBActorModel */
/* loaded from: classes2.dex */
public final class ZBActorModel {
    @NotNull
    public final String address;
    @NotNull
    public final String img;
    @NotNull
    public final String title;

    public ZBActorModel(@NotNull String address, @NotNull String img, @NotNull String title) {
        Intrinsics.m3923c(address, "address");
        Intrinsics.m3923c(img, "img");
        Intrinsics.m3923c(title, "title");
        this.address = address;
        this.img = img;
        this.title = title;
    }

    public static /* synthetic */ ZBActorModel copy$default(ZBActorModel zBActorModel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zBActorModel.address;
        }
        if ((i & 2) != 0) {
            str2 = zBActorModel.img;
        }
        if ((i & 4) != 0) {
            str3 = zBActorModel.title;
        }
        return zBActorModel.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.address;
    }

    @NotNull
    public final String component2() {
        return this.img;
    }

    @NotNull
    public final String component3() {
        return this.title;
    }

    @NotNull
    public final ZBActorModel copy(@NotNull String address, @NotNull String img, @NotNull String title) {
        Intrinsics.m3923c(address, "address");
        Intrinsics.m3923c(img, "img");
        Intrinsics.m3923c(title, "title");
        return new ZBActorModel(address, img, title);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZBActorModel)) {
            return false;
        }
        ZBActorModel zBActorModel = (ZBActorModel) obj;
        return Intrinsics.m3933a((Object) this.address, (Object) zBActorModel.address) && Intrinsics.m3933a((Object) this.img, (Object) zBActorModel.img) && Intrinsics.m3933a((Object) this.title, (Object) zBActorModel.title);
    }

    @NotNull
    public final String getAddress() {
        return this.address;
    }

    @NotNull
    public final String getImg() {
        return this.img;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((this.address.hashCode() * 31) + this.img.hashCode()) * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZBActorModel(address=" + this.address + ", img=" + this.img + ", title=" + this.title + ')';
    }
}
