package p054c;

import java.io.IOException;

/* renamed from: c.y */
/* loaded from: classes.dex */
public enum Protocol {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2");
    

    /* renamed from: e */
    private final String f5176e;

    Protocol(String str) {
        this.f5176e = str;
    }

    /* renamed from: a */
    public static Protocol m20907a(String str) throws IOException {
        if (str.equals(HTTP_1_0.f5176e)) {
            return HTTP_1_0;
        }
        if (str.equals(HTTP_1_1.f5176e)) {
            return HTTP_1_1;
        }
        if (str.equals(HTTP_2.f5176e)) {
            return HTTP_2;
        }
        if (str.equals(SPDY_3.f5176e)) {
            return SPDY_3;
        }
        throw new IOException("Unexpected protocol: " + str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f5176e;
    }
}
