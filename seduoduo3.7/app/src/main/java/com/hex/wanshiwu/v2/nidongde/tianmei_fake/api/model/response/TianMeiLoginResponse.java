package com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TianMeiLoginResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiLoginResponse */
/* loaded from: classes2.dex */
public final class TianMeiLoginResponse {
    @NotNull
    public final String token;

    public TianMeiLoginResponse(@NotNull String token) {
        Intrinsics.m3923c(token, "token");
        this.token = token;
    }

    public static /* synthetic */ TianMeiLoginResponse copy$default(TianMeiLoginResponse tianMeiLoginResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tianMeiLoginResponse.token;
        }
        return tianMeiLoginResponse.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.token;
    }

    @NotNull
    public final TianMeiLoginResponse copy(@NotNull String token) {
        Intrinsics.m3923c(token, "token");
        return new TianMeiLoginResponse(token);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TianMeiLoginResponse) && Intrinsics.m3933a((Object) this.token, (Object) ((TianMeiLoginResponse) obj).token);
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
        return "TianMeiLoginResponse(token=" + this.token + ')';
    }
}
