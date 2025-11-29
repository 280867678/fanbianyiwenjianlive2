package com.hex.wanshiwu.v2.nidongde.engine.loufeng.model.detail;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Share.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.loufeng.model.detail.Share */
/* loaded from: classes2.dex */
public final class Share {
    @NotNull
    public final String data;
    @NotNull
    public final String url;

    public Share(@NotNull String data, @NotNull String url) {
        Intrinsics.m3923c(data, "data");
        Intrinsics.m3923c(url, "url");
        this.data = data;
        this.url = url;
    }

    public static /* synthetic */ Share copy$default(Share share, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = share.data;
        }
        if ((i & 2) != 0) {
            str2 = share.url;
        }
        return share.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.data;
    }

    @NotNull
    public final String component2() {
        return this.url;
    }

    @NotNull
    public final Share copy(@NotNull String data, @NotNull String url) {
        Intrinsics.m3923c(data, "data");
        Intrinsics.m3923c(url, "url");
        return new Share(data, url);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Share)) {
            return false;
        }
        Share share = (Share) obj;
        return Intrinsics.m3933a((Object) this.data, (Object) share.data) && Intrinsics.m3933a((Object) this.url, (Object) share.url);
    }

    @NotNull
    public final String getData() {
        return this.data;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (this.data.hashCode() * 31) + this.url.hashCode();
    }

    @NotNull
    public String toString() {
        return "Share(data=" + this.data + ", url=" + this.url + ')';
    }
}
