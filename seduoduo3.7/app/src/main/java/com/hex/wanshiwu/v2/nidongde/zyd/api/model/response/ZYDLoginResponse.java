package com.hex.wanshiwu.v2.nidongde.zyd.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZYDLoginResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDLoginResponse */
/* loaded from: classes2.dex */
public final class ZYDLoginResponse {
    @NotNull
    public final String token;

    public ZYDLoginResponse(@NotNull String token) {
        Intrinsics.m3923c(token, "token");
        this.token = token;
    }

    public static /* synthetic */ ZYDLoginResponse copy$default(ZYDLoginResponse zYDLoginResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zYDLoginResponse.token;
        }
        return zYDLoginResponse.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.token;
    }

    @NotNull
    public final ZYDLoginResponse copy(@NotNull String token) {
        Intrinsics.m3923c(token, "token");
        return new ZYDLoginResponse(token);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZYDLoginResponse) && Intrinsics.m3933a((Object) this.token, (Object) ((ZYDLoginResponse) obj).token);
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return this.token.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZYDLoginResponse(token=" + this.token + ')';
    }
}
