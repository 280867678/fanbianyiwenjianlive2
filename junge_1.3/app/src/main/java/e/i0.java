package e;

import d.j.b.c;
import d.j.b.d;

/* loaded from: classes.dex */
public enum i0 {
    TLS_1_3("TLSv1.3"),
    TLS_1_2("TLSv1.2"),
    TLS_1_1("TLSv1.1"),
    TLS_1_0("TLSv1"),
    SSL_3_0("SSLv3");
    
    public static final a i = new a(null);

    /* renamed from: b  reason: collision with root package name */
    public final String f3027b;

    /* loaded from: classes.dex */
    public static final class a {
        public a(c cVar) {
        }

        public final i0 a(String str) {
            d.d(str, "javaName");
            int hashCode = str.hashCode();
            if (hashCode != 79201641) {
                if (hashCode != 79923350) {
                    switch (hashCode) {
                        case -503070503:
                            if (str.equals("TLSv1.1")) {
                                return i0.TLS_1_1;
                            }
                            break;
                        case -503070502:
                            if (str.equals("TLSv1.2")) {
                                return i0.TLS_1_2;
                            }
                            break;
                        case -503070501:
                            if (str.equals("TLSv1.3")) {
                                return i0.TLS_1_3;
                            }
                            break;
                    }
                } else if (str.equals("TLSv1")) {
                    return i0.TLS_1_0;
                }
            } else if (str.equals("SSLv3")) {
                return i0.SSL_3_0;
            }
            throw new IllegalArgumentException(b.a.a.a.a.e("Unexpected TLS version: ", str));
        }
    }

    i0(String str) {
        this.f3027b = str;
    }
}
