package com.hex.wanshiwu.v2.nidongde.p358kh.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KHHeJiCategoryResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.model.KHHeJiCategory */
/* loaded from: classes2.dex */
public final class KHHeJiCategory {
    @NotNull
    public final String channelGroupName;
    @NotNull
    public final String channelIdStrings;
    @NotNull
    public final String image;

    public KHHeJiCategory(@NotNull String channelIdStrings, @NotNull String image, @NotNull String channelGroupName) {
        Intrinsics.m3923c(channelIdStrings, "channelIdStrings");
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(channelGroupName, "channelGroupName");
        this.channelIdStrings = channelIdStrings;
        this.image = image;
        this.channelGroupName = channelGroupName;
    }

    public static /* synthetic */ KHHeJiCategory copy$default(KHHeJiCategory kHHeJiCategory, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kHHeJiCategory.channelIdStrings;
        }
        if ((i & 2) != 0) {
            str2 = kHHeJiCategory.image;
        }
        if ((i & 4) != 0) {
            str3 = kHHeJiCategory.channelGroupName;
        }
        return kHHeJiCategory.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.channelIdStrings;
    }

    @NotNull
    public final String component2() {
        return this.image;
    }

    @NotNull
    public final String component3() {
        return this.channelGroupName;
    }

    @NotNull
    public final KHHeJiCategory copy(@NotNull String channelIdStrings, @NotNull String image, @NotNull String channelGroupName) {
        Intrinsics.m3923c(channelIdStrings, "channelIdStrings");
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(channelGroupName, "channelGroupName");
        return new KHHeJiCategory(channelIdStrings, image, channelGroupName);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHHeJiCategory)) {
            return false;
        }
        KHHeJiCategory kHHeJiCategory = (KHHeJiCategory) obj;
        return Intrinsics.m3933a((Object) this.channelIdStrings, (Object) kHHeJiCategory.channelIdStrings) && Intrinsics.m3933a((Object) this.image, (Object) kHHeJiCategory.image) && Intrinsics.m3933a((Object) this.channelGroupName, (Object) kHHeJiCategory.channelGroupName);
    }

    @NotNull
    public final String getChannelGroupName() {
        return this.channelGroupName;
    }

    @NotNull
    public final String getChannelIdStrings() {
        return this.channelIdStrings;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    public int hashCode() {
        return (((this.channelIdStrings.hashCode() * 31) + this.image.hashCode()) * 31) + this.channelGroupName.hashCode();
    }

    @NotNull
    public String toString() {
        return "KHHeJiCategory(channelIdStrings=" + this.channelIdStrings + ", image=" + this.image + ", channelGroupName=" + this.channelGroupName + ')';
    }
}
