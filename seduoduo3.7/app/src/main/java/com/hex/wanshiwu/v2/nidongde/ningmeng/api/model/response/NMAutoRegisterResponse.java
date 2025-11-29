package com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NMAutoRegisterResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NMAutoRegisterResponse */
/* loaded from: classes2.dex */
public final class NMAutoRegisterResponse {
    @NotNull
    public final String token;

    public NMAutoRegisterResponse(@NotNull String token) {
        Intrinsics.m3923c(token, "token");
        this.token = token;
    }

    public static /* synthetic */ NMAutoRegisterResponse copy$default(NMAutoRegisterResponse nMAutoRegisterResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = nMAutoRegisterResponse.token;
        }
        return nMAutoRegisterResponse.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.token;
    }

    @NotNull
    public final NMAutoRegisterResponse copy(@NotNull String token) {
        Intrinsics.m3923c(token, "token");
        return new NMAutoRegisterResponse(token);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NMAutoRegisterResponse) && Intrinsics.m3933a((Object) this.token, (Object) ((NMAutoRegisterResponse) obj).token);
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
        return "NMAutoRegisterResponse(token=" + this.token + ')';
    }
}
