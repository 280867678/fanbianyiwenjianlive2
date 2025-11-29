package com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiongMaoFetchTokenResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoFetchTokenResponse */
/* loaded from: classes2.dex */
public final class XiongMaoFetchTokenResponse {
    @NotNull
    public final String token;

    public XiongMaoFetchTokenResponse(@NotNull String token) {
        Intrinsics.m3923c(token, "token");
        this.token = token;
    }

    public static /* synthetic */ XiongMaoFetchTokenResponse copy$default(XiongMaoFetchTokenResponse xiongMaoFetchTokenResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xiongMaoFetchTokenResponse.token;
        }
        return xiongMaoFetchTokenResponse.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.token;
    }

    @NotNull
    public final XiongMaoFetchTokenResponse copy(@NotNull String token) {
        Intrinsics.m3923c(token, "token");
        return new XiongMaoFetchTokenResponse(token);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiongMaoFetchTokenResponse) && Intrinsics.m3933a((Object) this.token, (Object) ((XiongMaoFetchTokenResponse) obj).token);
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
        return "XiongMaoFetchTokenResponse(token=" + this.token + ')';
    }
}
