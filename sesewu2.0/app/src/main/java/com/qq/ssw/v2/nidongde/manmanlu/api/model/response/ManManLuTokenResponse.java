package com.qq.ssw.v2.nidongde.manmanlu.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ManManLuTokenResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuTokenResponse */
/* loaded from: classes.dex */
public final class ManManLuTokenResponse {
    private final String token;
    private final String universal_id;

    public ManManLuTokenResponse(String str, String str2) {
        C5964j.m2153e(str, "token");
        C5964j.m2153e(str2, "universal_id");
        this.token = str;
        this.universal_id = str2;
    }

    public static /* synthetic */ ManManLuTokenResponse copy$default(ManManLuTokenResponse manManLuTokenResponse, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = manManLuTokenResponse.token;
        }
        if ((i & 2) != 0) {
            str2 = manManLuTokenResponse.universal_id;
        }
        return manManLuTokenResponse.copy(str, str2);
    }

    public final String component1() {
        return this.token;
    }

    public final String component2() {
        return this.universal_id;
    }

    public final ManManLuTokenResponse copy(String str, String str2) {
        C5964j.m2153e(str, "token");
        C5964j.m2153e(str2, "universal_id");
        return new ManManLuTokenResponse(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManManLuTokenResponse)) {
            return false;
        }
        ManManLuTokenResponse manManLuTokenResponse = (ManManLuTokenResponse) obj;
        return C5964j.m2157a(this.token, manManLuTokenResponse.token) && C5964j.m2157a(this.universal_id, manManLuTokenResponse.universal_id);
    }

    public final String getToken() {
        return this.token;
    }

    public final String getUniversal_id() {
        return this.universal_id;
    }

    public int hashCode() {
        return this.universal_id.hashCode() + (this.token.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ManManLuTokenResponse(token=");
        T.append(this.token);
        T.append(", universal_id=");
        return outline.m3654L(T, this.universal_id, ')');
    }
}
