package com.hex.wanshiwu.v2.nidongde.riye.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RiYeVideoDetail.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeVideoURL */
/* loaded from: classes2.dex */
public final class RiYeVideoURL {
    @NotNull
    public final String url;

    public RiYeVideoURL(@NotNull String url) {
        Intrinsics.m3923c(url, "url");
        this.url = url;
    }

    public static /* synthetic */ RiYeVideoURL copy$default(RiYeVideoURL riYeVideoURL, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = riYeVideoURL.url;
        }
        return riYeVideoURL.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.url;
    }

    @NotNull
    public final RiYeVideoURL copy(@NotNull String url) {
        Intrinsics.m3923c(url, "url");
        return new RiYeVideoURL(url);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RiYeVideoURL) && Intrinsics.m3933a((Object) this.url, (Object) ((RiYeVideoURL) obj).url);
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
        return "RiYeVideoURL(url=" + this.url + ')';
    }
}
