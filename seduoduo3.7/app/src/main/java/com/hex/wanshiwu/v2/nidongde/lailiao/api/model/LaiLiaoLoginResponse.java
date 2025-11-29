package com.hex.wanshiwu.v2.nidongde.lailiao.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LaiLiaoLoginResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.api.model.LaiLiaoLoginResponse */
/* loaded from: classes2.dex */
public final class LaiLiaoLoginResponse {
    @NotNull

    /* renamed from: id */
    public final String f30362id;
    @NotNull
    public final String token;

    public LaiLiaoLoginResponse(@NotNull String id, @NotNull String token) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(token, "token");
        this.f30362id = id;
        this.token = token;
    }

    public static /* synthetic */ LaiLiaoLoginResponse copy$default(LaiLiaoLoginResponse laiLiaoLoginResponse, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = laiLiaoLoginResponse.f30362id;
        }
        if ((i & 2) != 0) {
            str2 = laiLiaoLoginResponse.token;
        }
        return laiLiaoLoginResponse.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.f30362id;
    }

    @NotNull
    public final String component2() {
        return this.token;
    }

    @NotNull
    public final LaiLiaoLoginResponse copy(@NotNull String id, @NotNull String token) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(token, "token");
        return new LaiLiaoLoginResponse(id, token);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LaiLiaoLoginResponse)) {
            return false;
        }
        LaiLiaoLoginResponse laiLiaoLoginResponse = (LaiLiaoLoginResponse) obj;
        return Intrinsics.m3933a((Object) this.f30362id, (Object) laiLiaoLoginResponse.f30362id) && Intrinsics.m3933a((Object) this.token, (Object) laiLiaoLoginResponse.token);
    }

    @NotNull
    public final String getId() {
        return this.f30362id;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return (this.f30362id.hashCode() * 31) + this.token.hashCode();
    }

    @NotNull
    public String toString() {
        return "LaiLiaoLoginResponse(id=" + this.f30362id + ", token=" + this.token + ')';
    }
}
