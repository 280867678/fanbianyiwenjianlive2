package p451h;

import java.io.IOException;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: h.b0 */
/* loaded from: classes2.dex */
public enum EnumC7641b0 {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");
    
    public static final C7642a Companion = new C7642a(null);
    private final String protocol;

    /* renamed from: h.b0$a */
    /* loaded from: classes2.dex */
    public static final class C7642a {
        private C7642a() {
        }

        public /* synthetic */ C7642a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final EnumC7641b0 m1816a(String str) {
            C7603l.m1980e(str, "protocol");
            EnumC7641b0 enumC7641b0 = EnumC7641b0.HTTP_1_0;
            if (!C7603l.m1984a(str, enumC7641b0.protocol)) {
                enumC7641b0 = EnumC7641b0.HTTP_1_1;
                if (!C7603l.m1984a(str, enumC7641b0.protocol)) {
                    enumC7641b0 = EnumC7641b0.H2_PRIOR_KNOWLEDGE;
                    if (!C7603l.m1984a(str, enumC7641b0.protocol)) {
                        enumC7641b0 = EnumC7641b0.HTTP_2;
                        if (!C7603l.m1984a(str, enumC7641b0.protocol)) {
                            enumC7641b0 = EnumC7641b0.SPDY_3;
                            if (!C7603l.m1984a(str, enumC7641b0.protocol)) {
                                enumC7641b0 = EnumC7641b0.QUIC;
                                if (!C7603l.m1984a(str, enumC7641b0.protocol)) {
                                    throw new IOException("Unexpected protocol: " + str);
                                }
                            }
                        }
                    }
                }
            }
            return enumC7641b0;
        }
    }

    EnumC7641b0(String str) {
        this.protocol = str;
    }

    public static final EnumC7641b0 get(String str) {
        return Companion.m1816a(str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.protocol;
    }
}
