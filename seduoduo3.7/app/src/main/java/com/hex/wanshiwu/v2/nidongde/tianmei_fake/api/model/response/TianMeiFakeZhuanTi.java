package com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TianMeiFakeZhuanTiResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeZhuanTi */
/* loaded from: classes2.dex */
public final class TianMeiFakeZhuanTi {
    @NotNull
    public final String h_image;

    /* renamed from: id */
    public final int f31375id;
    @NotNull
    public final String name;

    public TianMeiFakeZhuanTi(int i, @NotNull String name, @NotNull String h_image) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(h_image, "h_image");
        this.f31375id = i;
        this.name = name;
        this.h_image = h_image;
    }

    public static /* synthetic */ TianMeiFakeZhuanTi copy$default(TianMeiFakeZhuanTi tianMeiFakeZhuanTi, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = tianMeiFakeZhuanTi.f31375id;
        }
        if ((i2 & 2) != 0) {
            str = tianMeiFakeZhuanTi.name;
        }
        if ((i2 & 4) != 0) {
            str2 = tianMeiFakeZhuanTi.h_image;
        }
        return tianMeiFakeZhuanTi.copy(i, str, str2);
    }

    public final int component1() {
        return this.f31375id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.h_image;
    }

    @NotNull
    public final TianMeiFakeZhuanTi copy(int i, @NotNull String name, @NotNull String h_image) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(h_image, "h_image");
        return new TianMeiFakeZhuanTi(i, name, h_image);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TianMeiFakeZhuanTi)) {
            return false;
        }
        TianMeiFakeZhuanTi tianMeiFakeZhuanTi = (TianMeiFakeZhuanTi) obj;
        return this.f31375id == tianMeiFakeZhuanTi.f31375id && Intrinsics.m3933a((Object) this.name, (Object) tianMeiFakeZhuanTi.name) && Intrinsics.m3933a((Object) this.h_image, (Object) tianMeiFakeZhuanTi.h_image);
    }

    @NotNull
    public final String getH_image() {
        return this.h_image;
    }

    public final int getId() {
        return this.f31375id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31375id).hashCode();
        return (((hashCode * 31) + this.name.hashCode()) * 31) + this.h_image.hashCode();
    }

    @NotNull
    public String toString() {
        return "TianMeiFakeZhuanTi(id=" + this.f31375id + ", name=" + this.name + ", h_image=" + this.h_image + ')';
    }
}
