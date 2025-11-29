package com.hex.wanshiwu.v2.nidongde.zyd.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZYDIP.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDIP */
/* loaded from: classes2.dex */
public final class ZYDIP {
    @NotNull

    /* renamed from: ip */
    public final String f32184ip;

    public ZYDIP(@NotNull String ip) {
        Intrinsics.m3923c(ip, "ip");
        this.f32184ip = ip;
    }

    public static /* synthetic */ ZYDIP copy$default(ZYDIP zydip, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zydip.f32184ip;
        }
        return zydip.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.f32184ip;
    }

    @NotNull
    public final ZYDIP copy(@NotNull String ip) {
        Intrinsics.m3923c(ip, "ip");
        return new ZYDIP(ip);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZYDIP) && Intrinsics.m3933a((Object) this.f32184ip, (Object) ((ZYDIP) obj).f32184ip);
    }

    @NotNull
    public final String getIp() {
        return this.f32184ip;
    }

    public int hashCode() {
        return this.f32184ip.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZYDIP(ip=" + this.f32184ip + ')';
    }
}
