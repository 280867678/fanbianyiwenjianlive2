package com.p042a.p043a.p044a;

@AbstractC2142n
/* renamed from: com.a.a.a.h */
/* loaded from: classes2.dex */
public interface AbstractC2123h {
    /* renamed from: a */
    boolean mo68361a(double d);

    /* renamed from: com.a.a.a.h$a */
    /* loaded from: classes2.dex */
    public static class C2124a {
        private C2124a() {
        }

        /* renamed from: a */
        public static AbstractC2123h m68364a(final AbstractC2123h hVar, final AbstractC2123h hVar2) {
            return new AbstractC2123h() { // from class: com.a.a.a.h.a.1
                @Override // com.p042a.p043a.p044a.AbstractC2123h
                /* renamed from: a */
                public boolean mo68361a(double d) {
                    return AbstractC2123h.this.mo68361a(d) && hVar2.mo68361a(d);
                }
            };
        }

        /* renamed from: b */
        public static AbstractC2123h m68363b(final AbstractC2123h hVar, final AbstractC2123h hVar2) {
            return new AbstractC2123h() { // from class: com.a.a.a.h.a.2
                @Override // com.p042a.p043a.p044a.AbstractC2123h
                /* renamed from: a */
                public boolean mo68361a(double d) {
                    return AbstractC2123h.this.mo68361a(d) || hVar2.mo68361a(d);
                }
            };
        }

        /* renamed from: c */
        public static AbstractC2123h m68362c(final AbstractC2123h hVar, final AbstractC2123h hVar2) {
            return new AbstractC2123h() { // from class: com.a.a.a.h.a.3
                @Override // com.p042a.p043a.p044a.AbstractC2123h
                /* renamed from: a */
                public boolean mo68361a(double d) {
                    return hVar2.mo68361a(d) ^ AbstractC2123h.this.mo68361a(d);
                }
            };
        }

        /* renamed from: a */
        public static AbstractC2123h m68365a(final AbstractC2123h hVar) {
            return new AbstractC2123h() { // from class: com.a.a.a.h.a.4
                @Override // com.p042a.p043a.p044a.AbstractC2123h
                /* renamed from: a */
                public boolean mo68361a(double d) {
                    return !AbstractC2123h.this.mo68361a(d);
                }
            };
        }

        /* renamed from: a */
        public static AbstractC2123h m68367a(AbstractC2084aq<Throwable> aqVar) {
            return m68366a(aqVar, false);
        }

        /* renamed from: a */
        public static AbstractC2123h m68366a(final AbstractC2084aq<Throwable> aqVar, final boolean z) {
            return new AbstractC2123h() { // from class: com.a.a.a.h.a.5
                @Override // com.p042a.p043a.p044a.AbstractC2123h
                /* renamed from: a */
                public boolean mo68361a(double d) {
                    try {
                        return AbstractC2084aq.this.m68395a(d);
                    } catch (Throwable unused) {
                        return z;
                    }
                }
            };
        }
    }
}
