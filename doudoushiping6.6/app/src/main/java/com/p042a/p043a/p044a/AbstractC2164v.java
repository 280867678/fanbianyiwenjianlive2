package com.p042a.p043a.p044a;

@AbstractC2142n
/* renamed from: com.a.a.a.v */
/* loaded from: classes2.dex */
public interface AbstractC2164v {
    /* renamed from: a */
    boolean mo68331a(int i);

    /* renamed from: com.a.a.a.v$a */
    /* loaded from: classes2.dex */
    public static class C2165a {
        private C2165a() {
        }

        /* renamed from: a */
        public static AbstractC2164v m68334a(final AbstractC2164v vVar, final AbstractC2164v vVar2) {
            return new AbstractC2164v() { // from class: com.a.a.a.v.a.1
                @Override // com.p042a.p043a.p044a.AbstractC2164v
                /* renamed from: a */
                public boolean mo68331a(int i) {
                    return AbstractC2164v.this.mo68331a(i) && vVar2.mo68331a(i);
                }
            };
        }

        /* renamed from: b */
        public static AbstractC2164v m68333b(final AbstractC2164v vVar, final AbstractC2164v vVar2) {
            return new AbstractC2164v() { // from class: com.a.a.a.v.a.2
                @Override // com.p042a.p043a.p044a.AbstractC2164v
                /* renamed from: a */
                public boolean mo68331a(int i) {
                    return AbstractC2164v.this.mo68331a(i) || vVar2.mo68331a(i);
                }
            };
        }

        /* renamed from: c */
        public static AbstractC2164v m68332c(final AbstractC2164v vVar, final AbstractC2164v vVar2) {
            return new AbstractC2164v() { // from class: com.a.a.a.v.a.3
                @Override // com.p042a.p043a.p044a.AbstractC2164v
                /* renamed from: a */
                public boolean mo68331a(int i) {
                    return vVar2.mo68331a(i) ^ AbstractC2164v.this.mo68331a(i);
                }
            };
        }

        /* renamed from: a */
        public static AbstractC2164v m68335a(final AbstractC2164v vVar) {
            return new AbstractC2164v() { // from class: com.a.a.a.v.a.4
                @Override // com.p042a.p043a.p044a.AbstractC2164v
                /* renamed from: a */
                public boolean mo68331a(int i) {
                    return !AbstractC2164v.this.mo68331a(i);
                }
            };
        }

        /* renamed from: a */
        public static AbstractC2164v m68337a(AbstractC2089av<Throwable> avVar) {
            return m68336a(avVar, false);
        }

        /* renamed from: a */
        public static AbstractC2164v m68336a(final AbstractC2089av<Throwable> avVar, final boolean z) {
            return new AbstractC2164v() { // from class: com.a.a.a.v.a.5
                @Override // com.p042a.p043a.p044a.AbstractC2164v
                /* renamed from: a */
                public boolean mo68331a(int i) {
                    try {
                        return AbstractC2089av.this.m68390a(i);
                    } catch (Throwable unused) {
                        return z;
                    }
                }
            };
        }
    }
}
