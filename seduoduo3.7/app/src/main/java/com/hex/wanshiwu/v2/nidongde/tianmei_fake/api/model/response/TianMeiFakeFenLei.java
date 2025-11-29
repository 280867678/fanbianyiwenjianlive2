package com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TianMeiFakeFenLeiResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeFenLei */
/* loaded from: classes2.dex */
public final class TianMeiFakeFenLei {

    /* renamed from: id */
    public final int f31373id;
    @NotNull
    public final String image;
    @NotNull
    public final String name;

    public TianMeiFakeFenLei(int i, @NotNull String name, @NotNull String image) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(image, "image");
        this.f31373id = i;
        this.name = name;
        this.image = image;
    }

    public static /* synthetic */ TianMeiFakeFenLei copy$default(TianMeiFakeFenLei tianMeiFakeFenLei, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = tianMeiFakeFenLei.f31373id;
        }
        if ((i2 & 2) != 0) {
            str = tianMeiFakeFenLei.name;
        }
        if ((i2 & 4) != 0) {
            str2 = tianMeiFakeFenLei.image;
        }
        return tianMeiFakeFenLei.copy(i, str, str2);
    }

    public final int component1() {
        return this.f31373id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.image;
    }

    @NotNull
    public final TianMeiFakeFenLei copy(int i, @NotNull String name, @NotNull String image) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(image, "image");
        return new TianMeiFakeFenLei(i, name, image);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TianMeiFakeFenLei)) {
            return false;
        }
        TianMeiFakeFenLei tianMeiFakeFenLei = (TianMeiFakeFenLei) obj;
        return this.f31373id == tianMeiFakeFenLei.f31373id && Intrinsics.m3933a((Object) this.name, (Object) tianMeiFakeFenLei.name) && Intrinsics.m3933a((Object) this.image, (Object) tianMeiFakeFenLei.image);
    }

    public final int getId() {
        return this.f31373id;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31373id).hashCode();
        return (((hashCode * 31) + this.name.hashCode()) * 31) + this.image.hashCode();
    }

    @NotNull
    public String toString() {
        return "TianMeiFakeFenLei(id=" + this.f31373id + ", name=" + this.name + ", image=" + this.image + ')';
    }
}
