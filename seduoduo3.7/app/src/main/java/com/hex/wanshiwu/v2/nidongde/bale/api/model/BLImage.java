package com.hex.wanshiwu.v2.nidongde.bale.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BLVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.bale.api.model.BLImage */
/* loaded from: classes2.dex */
public final class BLImage {
    @NotNull
    public final String url;

    public BLImage(@NotNull String url) {
        Intrinsics.m3923c(url, "url");
        this.url = url;
    }

    public static /* synthetic */ BLImage copy$default(BLImage bLImage, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bLImage.url;
        }
        return bLImage.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.url;
    }

    @NotNull
    public final BLImage copy(@NotNull String url) {
        Intrinsics.m3923c(url, "url");
        return new BLImage(url);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BLImage) && Intrinsics.m3933a((Object) this.url, (Object) ((BLImage) obj).url);
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.url.hashCode();
    }

    @NotNull
    public String toString() {
        return "BLImage(url=" + this.url + ')';
    }
}
