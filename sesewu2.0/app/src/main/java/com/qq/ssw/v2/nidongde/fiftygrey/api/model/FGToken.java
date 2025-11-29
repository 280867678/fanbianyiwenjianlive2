package com.qq.ssw.v2.nidongde.fiftygrey.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: FGToken.kt */
/* renamed from: com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGToken */
/* loaded from: classes.dex */
public final class FGToken {
    private final FGPlayerConfig player_cfg;
    private final String token;

    public FGToken(String str, FGPlayerConfig fGPlayerConfig) {
        C5964j.m2153e(str, "token");
        C5964j.m2153e(fGPlayerConfig, "player_cfg");
        this.token = str;
        this.player_cfg = fGPlayerConfig;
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

    public final String component1() {
        return this.token;
    }

    public final FGPlayerConfig component2() {
        return this.player_cfg;
    }

    public final FGToken copy(String str, FGPlayerConfig fGPlayerConfig) {
        C5964j.m2153e(str, "token");
        C5964j.m2153e(fGPlayerConfig, "player_cfg");
        return new FGToken(str, fGPlayerConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FGToken)) {
            return false;
        }
        FGToken fGToken = (FGToken) obj;
        return C5964j.m2157a(this.token, fGToken.token) && C5964j.m2157a(this.player_cfg, fGToken.player_cfg);
    }

    public final FGPlayerConfig getPlayer_cfg() {
        return this.player_cfg;
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return this.player_cfg.hashCode() + (this.token.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("FGToken(token=");
        T.append(this.token);
        T.append(", player_cfg=");
        T.append(this.player_cfg);
        T.append(')');
        return T.toString();
    }
}
