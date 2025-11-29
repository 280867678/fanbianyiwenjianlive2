package com.hex.wanshiwu.v2.nidongde.p358kh.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KHSearchedVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.model.KHSearchedVideo */
/* loaded from: classes2.dex */
public final class KHSearchedVideo {
    @NotNull
    public final String productCover;
    @NotNull
    public final String productId;
    @NotNull
    public final String productTitle;
    @NotNull
    public final String times;
    public final int visits;

    public KHSearchedVideo(@NotNull String productId, @NotNull String productTitle, @NotNull String productCover, int i, @NotNull String times) {
        Intrinsics.m3923c(productId, "productId");
        Intrinsics.m3923c(productTitle, "productTitle");
        Intrinsics.m3923c(productCover, "productCover");
        Intrinsics.m3923c(times, "times");
        this.productId = productId;
        this.productTitle = productTitle;
        this.productCover = productCover;
        this.visits = i;
        this.times = times;
    }

    public static /* synthetic */ KHSearchedVideo copy$default(KHSearchedVideo kHSearchedVideo, String str, String str2, String str3, int i, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = kHSearchedVideo.productId;
        }
        if ((i2 & 2) != 0) {
            str2 = kHSearchedVideo.productTitle;
        }
        String str5 = str2;
        if ((i2 & 4) != 0) {
            str3 = kHSearchedVideo.productCover;
        }
        String str6 = str3;
        if ((i2 & 8) != 0) {
            i = kHSearchedVideo.visits;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            str4 = kHSearchedVideo.times;
        }
        return kHSearchedVideo.copy(str, str5, str6, i3, str4);
    }

    @NotNull
    public final String component1() {
        return this.productId;
    }

    @NotNull
    public final String component2() {
        return this.productTitle;
    }

    @NotNull
    public final String component3() {
        return this.productCover;
    }

    public final int component4() {
        return this.visits;
    }

    @NotNull
    public final String component5() {
        return this.times;
    }

    @NotNull
    public final KHSearchedVideo copy(@NotNull String productId, @NotNull String productTitle, @NotNull String productCover, int i, @NotNull String times) {
        Intrinsics.m3923c(productId, "productId");
        Intrinsics.m3923c(productTitle, "productTitle");
        Intrinsics.m3923c(productCover, "productCover");
        Intrinsics.m3923c(times, "times");
        return new KHSearchedVideo(productId, productTitle, productCover, i, times);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHSearchedVideo)) {
            return false;
        }
        KHSearchedVideo kHSearchedVideo = (KHSearchedVideo) obj;
        return Intrinsics.m3933a((Object) this.productId, (Object) kHSearchedVideo.productId) && Intrinsics.m3933a((Object) this.productTitle, (Object) kHSearchedVideo.productTitle) && Intrinsics.m3933a((Object) this.productCover, (Object) kHSearchedVideo.productCover) && this.visits == kHSearchedVideo.visits && Intrinsics.m3933a((Object) this.times, (Object) kHSearchedVideo.times);
    }

    @NotNull
    public final String getProductCover() {
        return this.productCover;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final String getProductTitle() {
        return this.productTitle;
    }

    @NotNull
    public final String getTimes() {
        return this.times;
    }

    public final int getVisits() {
        return this.visits;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.visits).hashCode();
        return (((((((this.productId.hashCode() * 31) + this.productTitle.hashCode()) * 31) + this.productCover.hashCode()) * 31) + hashCode) * 31) + this.times.hashCode();
    }

    @NotNull
    public String toString() {
        return "KHSearchedVideo(productId=" + this.productId + ", productTitle=" + this.productTitle + ", productCover=" + this.productCover + ", visits=" + this.visits + ", times=" + this.times + ')';
    }
}
