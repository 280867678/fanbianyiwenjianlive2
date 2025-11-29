package com.p042a.p043a.p044a;

@AbstractC2142n
/* renamed from: com.a.a.a.i */
/* loaded from: classes2.dex */
public interface AbstractC2130i {
    /* renamed from: a */
    double mo67902a();

    /* renamed from: com.a.a.a.i$a */
    /* loaded from: classes2.dex */
    public static class C2131a {
        private C2131a() {
        }

        /* renamed from: a */
        public static AbstractC2130i m68360a(AbstractC2085ar<Throwable> arVar) {
            return m68359a(arVar, 0.0d);
        }

        /* renamed from: a */
        public static AbstractC2130i m68359a(final AbstractC2085ar<Throwable> arVar, final double d) {
            return new AbstractC2130i() { // from class: com.a.a.a.i.a.1
                @Override // com.p042a.p043a.p044a.AbstractC2130i
                /* renamed from: a */
                public double mo67902a() {
                    try {
                        return AbstractC2085ar.this.m68394a();
                    } catch (Throwable unused) {
                        return d;
                    }
                }
            };
        }
    }
}
