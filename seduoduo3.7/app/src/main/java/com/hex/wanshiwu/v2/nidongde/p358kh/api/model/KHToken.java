package com.hex.wanshiwu.v2.nidongde.p358kh.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KHToken.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.model.KHToken */
/* loaded from: classes2.dex */
public final class KHToken {
    @NotNull
    public final String flag;
    @NotNull

    /* renamed from: id */
    public final String f30011id;
    @NotNull
    public final String token;

    public KHToken(@NotNull String id, @NotNull String token, @NotNull String flag) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(token, "token");
        Intrinsics.m3923c(flag, "flag");
        this.f30011id = id;
        this.token = token;
        this.flag = flag;
    }

    public static /* synthetic */ KHToken copy$default(KHToken kHToken, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kHToken.f30011id;
        }
        if ((i & 2) != 0) {
            str2 = kHToken.token;
        }
        if ((i & 4) != 0) {
            str3 = kHToken.flag;
        }
        return kHToken.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.f30011id;
    }

    @NotNull
    public final String component2() {
        return this.token;
    }

    @NotNull
    public final String component3() {
        return this.flag;
    }

    @NotNull
    public final KHToken copy(@NotNull String id, @NotNull String token, @NotNull String flag) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(token, "token");
        Intrinsics.m3923c(flag, "flag");
        return new KHToken(id, token, flag);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHToken)) {
            return false;
        }
        KHToken kHToken = (KHToken) obj;
        return Intrinsics.m3933a((Object) this.f30011id, (Object) kHToken.f30011id) && Intrinsics.m3933a((Object) this.token, (Object) kHToken.token) && Intrinsics.m3933a((Object) this.flag, (Object) kHToken.flag);
    }

    @NotNull
    public final String getFlag() {
        return this.flag;
    }

    @NotNull
    public final String getId() {
        return this.f30011id;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return (((this.f30011id.hashCode() * 31) + this.token.hashCode()) * 31) + this.flag.hashCode();
    }

    @NotNull
    public String toString() {
        return "KHToken(id=" + this.f30011id + ", token=" + this.token + ", flag=" + this.flag + ')';
    }
}
