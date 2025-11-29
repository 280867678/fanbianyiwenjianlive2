package p446h;

import java.io.IOException;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: h.b0 */
/* loaded from: classes2.dex */
public enum EnumC7298b0 {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");
    
    public static final C7299a Companion = new C7299a(null);
    private final String protocol;

    /* renamed from: h.b0$a */
    /* loaded from: classes2.dex */
    public static final class C7299a {
        private C7299a() {
        }

        public /* synthetic */ C7299a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final EnumC7298b0 m1702a(String str) {
            C7261l.m1863e(str, "protocol");
            EnumC7298b0 enumC7298b0 = EnumC7298b0.HTTP_1_0;
            if (!C7261l.m1867a(str, enumC7298b0.protocol)) {
                enumC7298b0 = EnumC7298b0.HTTP_1_1;
                if (!C7261l.m1867a(str, enumC7298b0.protocol)) {
                    enumC7298b0 = EnumC7298b0.H2_PRIOR_KNOWLEDGE;
                    if (!C7261l.m1867a(str, enumC7298b0.protocol)) {
                        enumC7298b0 = EnumC7298b0.HTTP_2;
                        if (!C7261l.m1867a(str, enumC7298b0.protocol)) {
                            enumC7298b0 = EnumC7298b0.SPDY_3;
                            if (!C7261l.m1867a(str, enumC7298b0.protocol)) {
                                enumC7298b0 = EnumC7298b0.QUIC;
                                if (!C7261l.m1867a(str, enumC7298b0.protocol)) {
                                    throw new IOException("Unexpected protocol: " + str);
                                }
                            }
                        }
                    }
                }
            }
            return enumC7298b0;
        }
    }

    EnumC7298b0(String str) {
        this.protocol = str;
    }

    public static final EnumC7298b0 get(String str) {
        return Companion.m1702a(str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.protocol;
    }
}
