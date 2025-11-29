package com.p042a.p043a.p044a;

@AbstractC2142n
/* renamed from: com.a.a.a.ad */
/* loaded from: classes2.dex */
public interface AbstractC2052ad {
    /* renamed from: a */
    boolean mo68417a(long j);

    /* renamed from: com.a.a.a.ad$a */
    /* loaded from: classes2.dex */
    public static class C2053a {
        private C2053a() {
        }

        /* renamed from: a */
        public static AbstractC2052ad m68422a(final AbstractC2052ad adVar, final AbstractC2052ad adVar2) {
            return new AbstractC2052ad() { // from class: com.a.a.a.ad.a.1
                @Override // com.p042a.p043a.p044a.AbstractC2052ad
                /* renamed from: a */
                public boolean mo68417a(long j) {
                    return AbstractC2052ad.this.mo68417a(j) && adVar2.mo68417a(j);
                }
            };
        }

        /* renamed from: b */
        public static AbstractC2052ad m68419b(final AbstractC2052ad adVar, final AbstractC2052ad adVar2) {
            return new AbstractC2052ad() { // from class: com.a.a.a.ad.a.2
                @Override // com.p042a.p043a.p044a.AbstractC2052ad
                /* renamed from: a */
                public boolean mo68417a(long j) {
                    return AbstractC2052ad.this.mo68417a(j) || adVar2.mo68417a(j);
                }
            };
        }

        /* renamed from: c */
        public static AbstractC2052ad m68418c(final AbstractC2052ad adVar, final AbstractC2052ad adVar2) {
            return new AbstractC2052ad() { // from class: com.a.a.a.ad.a.3
                @Override // com.p042a.p043a.p044a.AbstractC2052ad
                /* renamed from: a */
                public boolean mo68417a(long j) {
                    return adVar2.mo68417a(j) ^ AbstractC2052ad.this.mo68417a(j);
                }
            };
        }

        /* renamed from: a */
        public static AbstractC2052ad m68423a(final AbstractC2052ad adVar) {
            return new AbstractC2052ad() { // from class: com.a.a.a.ad.a.4
                @Override // com.p042a.p043a.p044a.AbstractC2052ad
                /* renamed from: a */
                public boolean mo68417a(long j) {
                    return !AbstractC2052ad.this.mo68417a(j);
                }
            };
        }

        /* renamed from: a */
        public static AbstractC2052ad m68421a(AbstractC2093az<Throwable> azVar) {
            return m68420a(azVar, false);
        }

        /* renamed from: a */
        public static AbstractC2052ad m68420a(final AbstractC2093az<Throwable> azVar, final boolean z) {
            return new AbstractC2052ad() { // from class: com.a.a.a.ad.a.5
                @Override // com.p042a.p043a.p044a.AbstractC2052ad
                /* renamed from: a */
                public boolean mo68417a(long j) {
                    try {
                        return AbstractC2093az.this.m68386a(j);
                    } catch (Throwable unused) {
                        return z;
                    }
                }
            };
        }
    }
}
