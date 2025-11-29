package com.qq.ssw.v2.nidongde.smt.api.modle.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: SMTPlayerConfigResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTPlayerConfigResponse */
/* loaded from: classes.dex */
public final class SMTPlayerConfigResponse {
    private final SMTPlayerConfig player_cfg;

    public SMTPlayerConfigResponse(SMTPlayerConfig sMTPlayerConfig) {
        C5964j.m2153e(sMTPlayerConfig, "player_cfg");
        this.player_cfg = sMTPlayerConfig;
    }

    public static /* synthetic */ SMTPlayerConfigResponse copy$default(SMTPlayerConfigResponse sMTPlayerConfigResponse, SMTPlayerConfig sMTPlayerConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            sMTPlayerConfig = sMTPlayerConfigResponse.player_cfg;
        }
        return sMTPlayerConfigResponse.copy(sMTPlayerConfig);
    }

    public final SMTPlayerConfig component1() {
        return this.player_cfg;
    }

    public final SMTPlayerConfigResponse copy(SMTPlayerConfig sMTPlayerConfig) {
        C5964j.m2153e(sMTPlayerConfig, "player_cfg");
        return new SMTPlayerConfigResponse(sMTPlayerConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SMTPlayerConfigResponse) && C5964j.m2157a(this.player_cfg, ((SMTPlayerConfigResponse) obj).player_cfg);
    }

    public final SMTPlayerConfig getPlayer_cfg() {
        return this.player_cfg;
    }

    public int hashCode() {
        return this.player_cfg.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("SMTPlayerConfigResponse(player_cfg=");
        T.append(this.player_cfg);
        T.append(')');
        return T.toString();
    }
}
