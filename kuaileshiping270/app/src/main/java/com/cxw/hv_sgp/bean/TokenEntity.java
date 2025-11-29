package com.cxw.hv_sgp.bean;

import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class TokenEntity {
    public final String userToken;

    public TokenEntity(String str) {
        C1907tw.OooO0o0(str, "userToken");
        this.userToken = str;
    }

    public static /* synthetic */ TokenEntity copy$default(TokenEntity tokenEntity, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tokenEntity.userToken;
        }
        return tokenEntity.copy(str);
    }

    public final String component1() {
        return this.userToken;
    }

    public final TokenEntity copy(String str) {
        C1907tw.OooO0o0(str, "userToken");
        return new TokenEntity(str);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof TokenEntity) && C1907tw.OooO00o(this.userToken, ((TokenEntity) obj).userToken);
        }
        return true;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public int hashCode() {
        String str = this.userToken;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "TokenEntity(userToken=" + this.userToken + ")";
    }
}
