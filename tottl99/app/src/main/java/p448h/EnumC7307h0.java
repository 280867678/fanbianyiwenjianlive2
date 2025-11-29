package p448h;

import com.arialyy.aria.core.ProtocolType;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: h.h0 */
/* loaded from: classes2.dex */
public enum EnumC7307h0 {
    TLS_1_3("TLSv1.3"),
    TLS_1_2(ProtocolType.TLSv1_2),
    TLS_1_1(ProtocolType.TLSv1_1),
    TLS_1_0(ProtocolType.TLSv1),
    SSL_3_0(ProtocolType.SSLv3);
    
    public static final C7308a Companion = new C7308a(null);
    private final String javaName;

    /* renamed from: h.h0$a */
    /* loaded from: classes2.dex */
    public static final class C7308a {
        private C7308a() {
        }

        public /* synthetic */ C7308a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final EnumC7307h0 mo25325a(String str) {
            C7234l.m30617e(str, "javaName");
            int hashCode = str.hashCode();
            if (hashCode != 79201641) {
                if (hashCode != 79923350) {
                    switch (hashCode) {
                        case -503070503:
                            if (str.equals(ProtocolType.TLSv1_1)) {
                                return EnumC7307h0.TLS_1_1;
                            }
                            break;
                        case -503070502:
                            if (str.equals(ProtocolType.TLSv1_2)) {
                                return EnumC7307h0.TLS_1_2;
                            }
                            break;
                        case -503070501:
                            if (str.equals("TLSv1.3")) {
                                return EnumC7307h0.TLS_1_3;
                            }
                            break;
                    }
                } else if (str.equals(ProtocolType.TLSv1)) {
                    return EnumC7307h0.TLS_1_0;
                }
            } else if (str.equals(ProtocolType.SSLv3)) {
                return EnumC7307h0.SSL_3_0;
            }
            throw new IllegalArgumentException("Unexpected TLS version: " + str);
        }
    }

    EnumC7307h0(String str) {
        this.javaName = str;
    }

    public static final EnumC7307h0 forJavaName(String str) {
        return Companion.mo25325a(str);
    }

    /* renamed from: -deprecated_javaName */
    public final String m32893deprecated_javaName() {
        return this.javaName;
    }

    public final String javaName() {
        return this.javaName;
    }
}
