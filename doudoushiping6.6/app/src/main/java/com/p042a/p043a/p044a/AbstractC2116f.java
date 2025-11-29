package com.p042a.p043a.p044a;

@AbstractC2142n
/* renamed from: com.a.a.a.f */
/* loaded from: classes2.dex */
public interface AbstractC2116f {
    /* renamed from: a */
    void mo68247a(double d);

    /* renamed from: com.a.a.a.f$a */
    /* loaded from: classes2.dex */
    public static class C2117a {
        private C2117a() {
        }

        /* renamed from: a */
        public static AbstractC2116f m68371a(final AbstractC2116f fVar, final AbstractC2116f fVar2) {
            return new AbstractC2116f() { // from class: com.a.a.a.f.a.1
                @Override // com.p042a.p043a.p044a.AbstractC2116f
                /* renamed from: a */
                public void mo68247a(double d) {
                    AbstractC2116f.this.mo68247a(d);
                    fVar2.mo68247a(d);
                }
            };
        }

        /* renamed from: a */
        public static AbstractC2116f m68373a(AbstractC2082ao<Throwable> aoVar) {
            return m68372a(aoVar, (AbstractC2116f) null);
        }

        /* renamed from: a */
        public static AbstractC2116f m68372a(final AbstractC2082ao<Throwable> aoVar, final AbstractC2116f fVar) {
            return new AbstractC2116f() { // from class: com.a.a.a.f.a.2
                @Override // com.p042a.p043a.p044a.AbstractC2116f
                /* renamed from: a */
                public void mo68247a(double d) {
                    try {
                        AbstractC2082ao.this.m68397a(d);
                    } catch (Throwable unused) {
                        AbstractC2116f fVar2 = fVar;
                        if (fVar2 != null) {
                            fVar2.mo68247a(d);
                        }
                    }
                }
            };
        }
    }
}
