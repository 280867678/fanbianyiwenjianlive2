package com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YTLoginResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response.YTLoginResponse */
/* loaded from: classes2.dex */
public final class YTLoginResponse {
    @NotNull
    public final String token;

    public YTLoginResponse(@NotNull String token) {
        Intrinsics.m3923c(token, "token");
        this.token = token;
    }

    public static /* synthetic */ YTLoginResponse copy$default(YTLoginResponse yTLoginResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = yTLoginResponse.token;
        }
        return yTLoginResponse.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.token;
    }

    @NotNull
    public final YTLoginResponse copy(@NotNull String token) {
        Intrinsics.m3923c(token, "token");
        return new YTLoginResponse(token);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YTLoginResponse) && Intrinsics.m3933a((Object) this.token, (Object) ((YTLoginResponse) obj).token);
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
        return "YTLoginResponse(token=" + this.token + ')';
    }
}
