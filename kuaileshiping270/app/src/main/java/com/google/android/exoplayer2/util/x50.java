package com.google.android.exoplayer2.util;

import java.io.IOException;

/* loaded from: classes5.dex */
public enum x50 {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");
    
    public final String OooO0Oo;

    x50(String str) {
        this.OooO0Oo = str;
    }

    public static x50 OooO00o(String str) throws IOException {
        x50 x50Var = QUIC;
        x50 x50Var2 = SPDY_3;
        x50 x50Var3 = HTTP_2;
        x50 x50Var4 = H2_PRIOR_KNOWLEDGE;
        x50 x50Var5 = HTTP_1_1;
        x50 x50Var6 = HTTP_1_0;
        if (str.equals(x50Var6.OooO0Oo)) {
            return x50Var6;
        }
        if (str.equals(x50Var5.OooO0Oo)) {
            return x50Var5;
        }
        if (str.equals(x50Var4.OooO0Oo)) {
            return x50Var4;
        }
        if (str.equals(x50Var3.OooO0Oo)) {
            return x50Var3;
        }
        if (str.equals(x50Var2.OooO0Oo)) {
            return x50Var2;
        }
        if (str.equals(x50Var.OooO0Oo)) {
            return x50Var;
        }
        throw new IOException("Unexpected protocol: " + str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.OooO0Oo;
    }
}
