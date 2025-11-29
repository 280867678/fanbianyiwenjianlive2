package com.hex.wanshiwu.v2.nidongde.maomi.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MMVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.model.MMVideo */
/* loaded from: classes2.dex */
public final class MMVideo {
    public final int cate_id;

    /* renamed from: id */
    public final int f31000id;
    @NotNull
    public final String image;
    @NotNull
    public final String name;
    public final float rate;
    @NotNull
    public final String ximage;

    public MMVideo(int i, int i2, @NotNull String image, @NotNull String name, float f, @NotNull String ximage) {
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(ximage, "ximage");
        this.cate_id = i;
        this.f31000id = i2;
        this.image = image;
        this.name = name;
        this.rate = f;
        this.ximage = ximage;
    }

    public static /* synthetic */ MMVideo copy$default(MMVideo mMVideo, int i, int i2, String str, String str2, float f, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = mMVideo.cate_id;
        }
        if ((i3 & 2) != 0) {
            i2 = mMVideo.f31000id;
        }
        int i4 = i2;
        if ((i3 & 4) != 0) {
            str = mMVideo.image;
        }
        String str4 = str;
        if ((i3 & 8) != 0) {
            str2 = mMVideo.name;
        }
        String str5 = str2;
        if ((i3 & 16) != 0) {
            f = mMVideo.rate;
        }
        float f2 = f;
        if ((i3 & 32) != 0) {
            str3 = mMVideo.ximage;
        }
        return mMVideo.copy(i, i4, str4, str5, f2, str3);
    }

    public final int component1() {
        return this.cate_id;
    }

    public final int component2() {
        return this.f31000id;
    }

    @NotNull
    public final String component3() {
        return this.image;
    }

    @NotNull
    public final String component4() {
        return this.name;
    }

    public final float component5() {
        return this.rate;
    }

    @NotNull
    public final String component6() {
        return this.ximage;
    }

    @NotNull
    public final MMVideo copy(int i, int i2, @NotNull String image, @NotNull String name, float f, @NotNull String ximage) {
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(ximage, "ximage");
        return new MMVideo(i, i2, image, name, f, ximage);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MMVideo)) {
            return false;
        }
        MMVideo mMVideo = (MMVideo) obj;
        return this.cate_id == mMVideo.cate_id && this.f31000id == mMVideo.f31000id && Intrinsics.m3933a((Object) this.image, (Object) mMVideo.image) && Intrinsics.m3933a((Object) this.name, (Object) mMVideo.name) && Intrinsics.m3933a(Float.valueOf(this.rate), Float.valueOf(mMVideo.rate)) && Intrinsics.m3933a((Object) this.ximage, (Object) mMVideo.ximage);
    }

    public final int getCate_id() {
        return this.cate_id;
    }

    public final int getId() {
        return this.f31000id;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final float getRate() {
        return this.rate;
    }

    @NotNull
    public final String getXimage() {
        return this.ximage;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        hashCode = Integer.valueOf(this.cate_id).hashCode();
        hashCode2 = Integer.valueOf(this.f31000id).hashCode();
        hashCode3 = Float.valueOf(this.rate).hashCode();
        return (((((((((hashCode * 31) + hashCode2) * 31) + this.image.hashCode()) * 31) + this.name.hashCode()) * 31) + hashCode3) * 31) + this.ximage.hashCode();
    }

    @NotNull
    public String toString() {
        return "MMVideo(cate_id=" + this.cate_id + ", id=" + this.f31000id + ", image=" + this.image + ", name=" + this.name + ", rate=" + this.rate + ", ximage=" + this.ximage + ')';
    }
}
