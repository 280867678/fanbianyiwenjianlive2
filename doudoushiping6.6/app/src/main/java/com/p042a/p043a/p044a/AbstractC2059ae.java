package com.p042a.p043a.p044a;

@AbstractC2142n
/* renamed from: com.a.a.a.ae */
/* loaded from: classes2.dex */
public interface AbstractC2059ae {
    /* renamed from: a */
    long mo67903a();

    /* renamed from: com.a.a.a.ae$a */
    /* loaded from: classes2.dex */
    public static class C2060a {
        private C2060a() {
        }

        /* renamed from: a */
        public static AbstractC2059ae m68416a(AbstractC2098ba<Throwable> baVar) {
            return m68415a(baVar, 0L);
        }

        /* renamed from: a */
        public static AbstractC2059ae m68415a(final AbstractC2098ba<Throwable> baVar, final long j) {
            return new AbstractC2059ae() { // from class: com.a.a.a.ae.a.1
                @Override // com.p042a.p043a.p044a.AbstractC2059ae
                /* renamed from: a */
                public long mo67903a() {
                    try {
                        return AbstractC2098ba.this.m68383a();
                    } catch (Throwable unused) {
                        return j;
                    }
                }
            };
        }
    }
}
