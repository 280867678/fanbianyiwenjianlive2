package com.hex.wanshiwu.v2.nidongde.lutube.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LTHostsResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTDomain */
/* loaded from: classes2.dex */
public final class LTDomain {
    @NotNull
    public final String mode;
    @NotNull
    public final String url;

    public LTDomain(@NotNull String url, @NotNull String mode) {
        Intrinsics.m3923c(url, "url");
        Intrinsics.m3923c(mode, "mode");
        this.url = url;
        this.mode = mode;
    }

    public static /* synthetic */ LTDomain copy$default(LTDomain lTDomain, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lTDomain.url;
        }
        if ((i & 2) != 0) {
            str2 = lTDomain.mode;
        }
        return lTDomain.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.url;
    }

    @NotNull
    public final String component2() {
        return this.mode;
    }

    @NotNull
    public final LTDomain copy(@NotNull String url, @NotNull String mode) {
        Intrinsics.m3923c(url, "url");
        Intrinsics.m3923c(mode, "mode");
        return new LTDomain(url, mode);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LTDomain)) {
            return false;
        }
        LTDomain lTDomain = (LTDomain) obj;
        return Intrinsics.m3933a((Object) this.url, (Object) lTDomain.url) && Intrinsics.m3933a((Object) this.mode, (Object) lTDomain.mode);
    }

    @NotNull
    public final String getMode() {
        return this.mode;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (this.url.hashCode() * 31) + this.mode.hashCode();
    }

    @NotNull
    public String toString() {
        return "LTDomain(url=" + this.url + ", mode=" + this.mode + ')';
    }
}
