package com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FGToken.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGToken */
/* loaded from: classes2.dex */
public final class FGToken {
    @NotNull
    public final FGPlayerConfig player_cfg;
    @NotNull
    public final String token;

    public FGToken(@NotNull String token, @NotNull FGPlayerConfig player_cfg) {
        Intrinsics.m3923c(token, "token");
        Intrinsics.m3923c(player_cfg, "player_cfg");
        this.token = token;
        this.player_cfg = player_cfg;
    }

    public static /* synthetic */ FGToken copy$default(FGToken fGToken, String str, FGPlayerConfig fGPlayerConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fGToken.token;
        }
        if ((i & 2) != 0) {
            fGPlayerConfig = fGToken.player_cfg;
        }
        return fGToken.copy(str, fGPlayerConfig);
    }

    @NotNull
    public final String component1() {
        return this.token;
    }

    @NotNull
    public final FGPlayerConfig component2() {
        return this.player_cfg;
    }

    @NotNull
    public final FGToken copy(@NotNull String token, @NotNull FGPlayerConfig player_cfg) {
        Intrinsics.m3923c(token, "token");
        Intrinsics.m3923c(player_cfg, "player_cfg");
        return new FGToken(token, player_cfg);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FGToken)) {
            return false;
        }
        FGToken fGToken = (FGToken) obj;
        return Intrinsics.m3933a((Object) this.token, (Object) fGToken.token) && Intrinsics.m3933a(this.player_cfg, fGToken.player_cfg);
    }

    @NotNull
    public final FGPlayerConfig getPlayer_cfg() {
        return this.player_cfg;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return (this.token.hashCode() * 31) + this.player_cfg.hashCode();
    }

    @NotNull
    public String toString() {
        return "FGToken(token=" + this.token + ", player_cfg=" + this.player_cfg + ')';
    }
}
