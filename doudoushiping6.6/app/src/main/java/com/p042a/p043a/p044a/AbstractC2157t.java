package com.p042a.p043a.p044a;

@AbstractC2142n
/* renamed from: com.a.a.a.t */
/* loaded from: classes2.dex */
public interface AbstractC2157t {
    /* renamed from: a */
    void mo68241a(int i);

    /* renamed from: com.a.a.a.t$a */
    /* loaded from: classes2.dex */
    public static class C2158a {
        private C2158a() {
        }

        /* renamed from: a */
        public static AbstractC2157t m68340a(final AbstractC2157t tVar, final AbstractC2157t tVar2) {
            return new AbstractC2157t() { // from class: com.a.a.a.t.a.1
                @Override // com.p042a.p043a.p044a.AbstractC2157t
                /* renamed from: a */
                public void mo68241a(int i) {
                    AbstractC2157t.this.mo68241a(i);
                    tVar2.mo68241a(i);
                }
            };
        }

        /* renamed from: a */
        public static AbstractC2157t m68342a(AbstractC2087at<Throwable> atVar) {
            return m68341a(atVar, (AbstractC2157t) null);
        }

        /* renamed from: a */
        public static AbstractC2157t m68341a(final AbstractC2087at<Throwable> atVar, final AbstractC2157t tVar) {
            return new AbstractC2157t() { // from class: com.a.a.a.t.a.2
                @Override // com.p042a.p043a.p044a.AbstractC2157t
                /* renamed from: a */
                public void mo68241a(int i) {
                    try {
                        AbstractC2087at.this.m68392a(i);
                    } catch (Throwable unused) {
                        AbstractC2157t tVar2 = tVar;
                        if (tVar2 != null) {
                            tVar2.mo68241a(i);
                        }
                    }
                }
            };
        }
    }
}
