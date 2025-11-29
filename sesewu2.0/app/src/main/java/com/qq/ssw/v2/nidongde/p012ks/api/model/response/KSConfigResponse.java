package com.qq.ssw.v2.nidongde.p012ks.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KSConfigResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ks.api.model.response.KSConfigResponse */
/* loaded from: classes.dex */
public final class KSConfigResponse {
    private final String apk_ver;
    private final String domain_name;
    private final KSPlayerCfg player_cfg;

    public KSConfigResponse(String str, String str2, KSPlayerCfg kSPlayerCfg) {
        C5964j.m2153e(str, "apk_ver");
        C5964j.m2153e(str2, "domain_name");
        C5964j.m2153e(kSPlayerCfg, "player_cfg");
        this.apk_ver = str;
        this.domain_name = str2;
        this.player_cfg = kSPlayerCfg;
    }

    public static /* synthetic */ KSConfigResponse copy$default(KSConfigResponse kSConfigResponse, String str, String str2, KSPlayerCfg kSPlayerCfg, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kSConfigResponse.apk_ver;
        }
        if ((i & 2) != 0) {
            str2 = kSConfigResponse.domain_name;
        }
        if ((i & 4) != 0) {
            kSPlayerCfg = kSConfigResponse.player_cfg;
        }
        return kSConfigResponse.copy(str, str2, kSPlayerCfg);
    }

    public final String component1() {
        return this.apk_ver;
    }

    public final String component2() {
        return this.domain_name;
    }

    public final KSPlayerCfg component3() {
        return this.player_cfg;
    }

    public final KSConfigResponse copy(String str, String str2, KSPlayerCfg kSPlayerCfg) {
        C5964j.m2153e(str, "apk_ver");
        C5964j.m2153e(str2, "domain_name");
        C5964j.m2153e(kSPlayerCfg, "player_cfg");
        return new KSConfigResponse(str, str2, kSPlayerCfg);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KSConfigResponse)) {
            return false;
        }
        KSConfigResponse kSConfigResponse = (KSConfigResponse) obj;
        return C5964j.m2157a(this.apk_ver, kSConfigResponse.apk_ver) && C5964j.m2157a(this.domain_name, kSConfigResponse.domain_name) && C5964j.m2157a(this.player_cfg, kSConfigResponse.player_cfg);
    }

    public final String getApk_ver() {
        return this.apk_ver;
    }

    public final String getDomain_name() {
        return this.domain_name;
    }

    public final KSPlayerCfg getPlayer_cfg() {
        return this.player_cfg;
    }

    public int hashCode() {
        return this.player_cfg.hashCode() + outline.m3647S(this.domain_name, this.apk_ver.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KSConfigResponse(apk_ver=");
        T.append(this.apk_ver);
        T.append(", domain_name=");
        T.append(this.domain_name);
        T.append(", player_cfg=");
        T.append(this.player_cfg);
        T.append(')');
        return T.toString();
    }
}
