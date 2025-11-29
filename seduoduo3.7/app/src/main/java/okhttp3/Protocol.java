package okhttp3;

import java.io.IOException;

/* loaded from: classes3.dex */
public enum Protocol {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");
    

    /* renamed from: h */
    public final String f41618h;

    Protocol(String str) {
        this.f41618h = str;
    }

    /* renamed from: a */
    public static Protocol m3179a(String str) throws IOException {
        if (str.equals(HTTP_1_0.f41618h)) {
            return HTTP_1_0;
        }
        if (str.equals(HTTP_1_1.f41618h)) {
            return HTTP_1_1;
        }
        if (str.equals(H2_PRIOR_KNOWLEDGE.f41618h)) {
            return H2_PRIOR_KNOWLEDGE;
        }
        if (str.equals(HTTP_2.f41618h)) {
            return HTTP_2;
        }
        if (str.equals(SPDY_3.f41618h)) {
            return SPDY_3;
        }
        if (str.equals(QUIC.f41618h)) {
            return QUIC;
        }
        throw new IOException("Unexpected protocol: " + str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f41618h;
    }
}
