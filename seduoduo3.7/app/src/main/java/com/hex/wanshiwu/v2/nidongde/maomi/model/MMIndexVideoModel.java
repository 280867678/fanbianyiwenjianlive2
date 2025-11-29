package com.hex.wanshiwu.v2.nidongde.maomi.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MMIndexVideoModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.model.MMIndexVideoModel */
/* loaded from: classes2.dex */
public final class MMIndexVideoModel {
    @NotNull
    public final String describe;

    /* renamed from: id */
    public final int f30999id;
    @NotNull
    public final String image;
    @NotNull
    public final String name;
    @NotNull
    public final List<MMVideo> videos;

    public MMIndexVideoModel(@NotNull String describe, int i, @NotNull String image, @NotNull String name, @NotNull List<MMVideo> videos) {
        Intrinsics.m3923c(describe, "describe");
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(videos, "videos");
        this.describe = describe;
        this.f30999id = i;
        this.image = image;
        this.name = name;
        this.videos = videos;
    }

    public static /* synthetic */ MMIndexVideoModel copy$default(MMIndexVideoModel mMIndexVideoModel, String str, int i, String str2, String str3, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mMIndexVideoModel.describe;
        }
        if ((i2 & 2) != 0) {
            i = mMIndexVideoModel.f30999id;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str2 = mMIndexVideoModel.image;
        }
        String str4 = str2;
        if ((i2 & 8) != 0) {
            str3 = mMIndexVideoModel.name;
        }
        String str5 = str3;
        List<MMVideo> list2 = list;
        if ((i2 & 16) != 0) {
            list2 = mMIndexVideoModel.videos;
        }
        return mMIndexVideoModel.copy(str, i3, str4, str5, list2);
    }

    @NotNull
    public final String component1() {
        return this.describe;
    }

    public final int component2() {
        return this.f30999id;
    }

    @NotNull
    public final String component3() {
        return this.image;
    }

    @NotNull
    public final String component4() {
        return this.name;
    }

    @NotNull
    public final List<MMVideo> component5() {
        return this.videos;
    }

    @NotNull
    public final MMIndexVideoModel copy(@NotNull String describe, int i, @NotNull String image, @NotNull String name, @NotNull List<MMVideo> videos) {
        Intrinsics.m3923c(describe, "describe");
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(videos, "videos");
        return new MMIndexVideoModel(describe, i, image, name, videos);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MMIndexVideoModel)) {
            return false;
        }
        MMIndexVideoModel mMIndexVideoModel = (MMIndexVideoModel) obj;
        return Intrinsics.m3933a((Object) this.describe, (Object) mMIndexVideoModel.describe) && this.f30999id == mMIndexVideoModel.f30999id && Intrinsics.m3933a((Object) this.image, (Object) mMIndexVideoModel.image) && Intrinsics.m3933a((Object) this.name, (Object) mMIndexVideoModel.name) && Intrinsics.m3933a(this.videos, mMIndexVideoModel.videos);
    }

    @NotNull
    public final String getDescribe() {
        return this.describe;
    }

    public final int getId() {
        return this.f30999id;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<MMVideo> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f30999id).hashCode();
        return (((((((this.describe.hashCode() * 31) + hashCode) * 31) + this.image.hashCode()) * 31) + this.name.hashCode()) * 31) + this.videos.hashCode();
    }

    @NotNull
    public String toString() {
        return "MMIndexVideoModel(describe=" + this.describe + ", id=" + this.f30999id + ", image=" + this.image + ", name=" + this.name + ", videos=" + this.videos + ')';
    }
}
