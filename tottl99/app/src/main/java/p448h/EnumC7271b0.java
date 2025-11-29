package p448h;

import java.io.IOException;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: h.b0 */
/* loaded from: classes2.dex */
public enum EnumC7271b0 {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");
    
    public static final C7272a Companion = new C7272a(null);
    private final String protocol;

    /* renamed from: h.b0$a */
    /* loaded from: classes2.dex */
    public static final class C7272a {
        private C7272a() {
        }

        public /* synthetic */ C7272a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final EnumC7271b0 mo25155a(String str) {
            C7234l.m30617e(str, "protocol");
            EnumC7271b0 enumC7271b0 = EnumC7271b0.HTTP_1_0;
            if (!C7234l.m30613a(str, enumC7271b0.protocol)) {
                enumC7271b0 = EnumC7271b0.HTTP_1_1;
                if (!C7234l.m30613a(str, enumC7271b0.protocol)) {
                    enumC7271b0 = EnumC7271b0.H2_PRIOR_KNOWLEDGE;
                    if (!C7234l.m30613a(str, enumC7271b0.protocol)) {
                        enumC7271b0 = EnumC7271b0.HTTP_2;
                        if (!C7234l.m30613a(str, enumC7271b0.protocol)) {
                            enumC7271b0 = EnumC7271b0.SPDY_3;
                            if (!C7234l.m30613a(str, enumC7271b0.protocol)) {
                                enumC7271b0 = EnumC7271b0.QUIC;
                                if (!C7234l.m30613a(str, enumC7271b0.protocol)) {
                                    throw new IOException("Unexpected protocol: " + str);
                                }
                            }
                        }
                    }
                }
            }
            return enumC7271b0;
        }
    }

    EnumC7271b0(String str) {
        this.protocol = str;
    }

    public static final EnumC7271b0 get(String str) {
        return Companion.mo25155a(str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.protocol;
    }
}
