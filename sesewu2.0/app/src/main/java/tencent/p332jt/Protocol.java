package tencent.p332jt;

import java.io.IOException;
import tencent.p583s1.outline;

/* renamed from: tencent.jt.b0 */
/* loaded from: classes.dex */
public enum Protocol {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");
    
    private final String protocol;

    Protocol(String str) {
        this.protocol = str;
    }

    /* renamed from: a */
    public static Protocol m7669a(String str) {
        Protocol b0Var = HTTP_1_0;
        if (str.equals(b0Var.protocol)) {
            return b0Var;
        }
        Protocol b0Var2 = HTTP_1_1;
        if (str.equals(b0Var2.protocol)) {
            return b0Var2;
        }
        Protocol b0Var3 = H2_PRIOR_KNOWLEDGE;
        if (str.equals(b0Var3.protocol)) {
            return b0Var3;
        }
        Protocol b0Var4 = HTTP_2;
        if (str.equals(b0Var4.protocol)) {
            return b0Var4;
        }
        Protocol b0Var5 = SPDY_3;
        if (str.equals(b0Var5.protocol)) {
            return b0Var5;
        }
        Protocol b0Var6 = QUIC;
        if (str.equals(b0Var6.protocol)) {
            return b0Var6;
        }
        throw new IOException(outline.m3662D("Unexpected protocol: ", str));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.protocol;
    }
}
