package com.hex.wanshiwu.v2.nidongde.maomi.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MMVideoCollectionItem.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.model.MMVideoCollectionItem */
/* loaded from: classes2.dex */
public final class MMVideoCollectionItem {

    /* renamed from: id */
    public final int f31001id;
    @NotNull
    public final String image;
    public final float rate;
    public final int video_id;
    @NotNull
    public final String video_name;

    public MMVideoCollectionItem(int i, int i2, @NotNull String image, @NotNull String video_name, float f) {
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(video_name, "video_name");
        this.f31001id = i;
        this.video_id = i2;
        this.image = image;
        this.video_name = video_name;
        this.rate = f;
    }

    public static /* synthetic */ MMVideoCollectionItem copy$default(MMVideoCollectionItem mMVideoCollectionItem, int i, int i2, String str, String str2, float f, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = mMVideoCollectionItem.f31001id;
        }
        if ((i3 & 2) != 0) {
            i2 = mMVideoCollectionItem.video_id;
        }
        int i4 = i2;
        if ((i3 & 4) != 0) {
            str = mMVideoCollectionItem.image;
        }
        String str3 = str;
        if ((i3 & 8) != 0) {
            str2 = mMVideoCollectionItem.video_name;
        }
        String str4 = str2;
        if ((i3 & 16) != 0) {
            f = mMVideoCollectionItem.rate;
        }
        return mMVideoCollectionItem.copy(i, i4, str3, str4, f);
    }

    public final int component1() {
        return this.f31001id;
    }

    public final int component2() {
        return this.video_id;
    }

    @NotNull
    public final String component3() {
        return this.image;
    }

    @NotNull
    public final String component4() {
        return this.video_name;
    }

    public final float component5() {
        return this.rate;
    }

    @NotNull
    public final MMVideoCollectionItem copy(int i, int i2, @NotNull String image, @NotNull String video_name, float f) {
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(video_name, "video_name");
        return new MMVideoCollectionItem(i, i2, image, video_name, f);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MMVideoCollectionItem)) {
            return false;
        }
        MMVideoCollectionItem mMVideoCollectionItem = (MMVideoCollectionItem) obj;
        return this.f31001id == mMVideoCollectionItem.f31001id && this.video_id == mMVideoCollectionItem.video_id && Intrinsics.m3933a((Object) this.image, (Object) mMVideoCollectionItem.image) && Intrinsics.m3933a((Object) this.video_name, (Object) mMVideoCollectionItem.video_name) && Intrinsics.m3933a(Float.valueOf(this.rate), Float.valueOf(mMVideoCollectionItem.rate));
    }

    public final int getId() {
        return this.f31001id;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    public final float getRate() {
        return this.rate;
    }

    public final int getVideo_id() {
        return this.video_id;
    }

    @NotNull
    public final String getVideo_name() {
        return this.video_name;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        hashCode = Integer.valueOf(this.f31001id).hashCode();
        hashCode2 = Integer.valueOf(this.video_id).hashCode();
        hashCode3 = Float.valueOf(this.rate).hashCode();
        return (((((((hashCode * 31) + hashCode2) * 31) + this.image.hashCode()) * 31) + this.video_name.hashCode()) * 31) + hashCode3;
    }

    @NotNull
    public String toString() {
        return "MMVideoCollectionItem(id=" + this.f31001id + ", video_id=" + this.video_id + ", image=" + this.image + ", video_name=" + this.video_name + ", rate=" + this.rate + ')';
    }
}
