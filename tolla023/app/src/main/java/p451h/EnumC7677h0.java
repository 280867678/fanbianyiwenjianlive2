package p451h;

import com.arialyy.aria.core.ProtocolType;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: h.h0 */
/* loaded from: classes2.dex */
public enum EnumC7677h0 {
    TLS_1_3("TLSv1.3"),
    TLS_1_2(ProtocolType.TLSv1_2),
    TLS_1_1(ProtocolType.TLSv1_1),
    TLS_1_0(ProtocolType.TLSv1),
    SSL_3_0(ProtocolType.SSLv3);
    
    public static final C7678a Companion = new C7678a(null);
    private final String javaName;

    /* renamed from: h.h0$a */
    /* loaded from: classes2.dex */
    public static final class C7678a {
        private C7678a() {
        }

        public /* synthetic */ C7678a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final EnumC7677h0 m1663a(String str) {
            C7603l.m1980e(str, "javaName");
            int hashCode = str.hashCode();
            if (hashCode != 79201641) {
                if (hashCode != 79923350) {
                    switch (hashCode) {
                        case -503070503:
                            if (str.equals(ProtocolType.TLSv1_1)) {
                                return EnumC7677h0.TLS_1_1;
                            }
                            break;
                        case -503070502:
                            if (str.equals(ProtocolType.TLSv1_2)) {
                                return EnumC7677h0.TLS_1_2;
                            }
                            break;
                        case -503070501:
                            if (str.equals("TLSv1.3")) {
                                return EnumC7677h0.TLS_1_3;
                            }
                            break;
                    }
                } else if (str.equals(ProtocolType.TLSv1)) {
                    return EnumC7677h0.TLS_1_0;
                }
            } else if (str.equals(ProtocolType.SSLv3)) {
                return EnumC7677h0.SSL_3_0;
            }
            throw new IllegalArgumentException("Unexpected TLS version: " + str);
        }
    }

    EnumC7677h0(String str) {
        this.javaName = str;
    }

    public static final EnumC7677h0 forJavaName(String str) {
        return Companion.m1663a(str);
    }

    /* renamed from: -deprecated_javaName  reason: not valid java name */
    public final String m27695deprecated_javaName() {
        return this.javaName;
    }

    public final String javaName() {
        return this.javaName;
    }
}
