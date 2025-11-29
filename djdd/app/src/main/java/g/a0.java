package g;

import java.io.IOException;

/* compiled from: Protocol.java */
/* loaded from: classes.dex */
public enum a0 {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");
    

    /* renamed from: a  reason: collision with root package name */
    private final String f11729a;

    a0(String str) {
        this.f11729a = str;
    }

    public static a0 a(String str) throws IOException {
        if (str.equals(HTTP_1_0.f11729a)) {
            return HTTP_1_0;
        }
        if (str.equals(HTTP_1_1.f11729a)) {
            return HTTP_1_1;
        }
        if (str.equals(H2_PRIOR_KNOWLEDGE.f11729a)) {
            return H2_PRIOR_KNOWLEDGE;
        }
        if (str.equals(HTTP_2.f11729a)) {
            return HTTP_2;
        }
        if (str.equals(SPDY_3.f11729a)) {
            return SPDY_3;
        }
        if (str.equals(QUIC.f11729a)) {
            return QUIC;
        }
        throw new IOException("Unexpected protocol: " + str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f11729a;
    }
}
