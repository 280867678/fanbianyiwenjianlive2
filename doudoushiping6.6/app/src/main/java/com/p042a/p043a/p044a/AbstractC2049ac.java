package com.p042a.p043a.p044a;

@AbstractC2142n
/* renamed from: com.a.a.a.ac */
/* loaded from: classes2.dex */
public interface AbstractC2049ac<R> {
    /* renamed from: a */
    R mo68424a(long j);

    /* renamed from: com.a.a.a.ac$a */
    /* loaded from: classes2.dex */
    public static class C2050a {
        private C2050a() {
        }

        /* renamed from: a */
        public static <R> AbstractC2049ac<R> m68426a(AbstractC2092ay<? extends R, Throwable> ayVar) {
            return m68425a(ayVar, null);
        }

        /* renamed from: a */
        public static <R> AbstractC2049ac<R> m68425a(final AbstractC2092ay<? extends R, Throwable> ayVar, final R r) {
            return new AbstractC2049ac<R>() { // from class: com.a.a.a.ac.a.1
                @Override // com.p042a.p043a.p044a.AbstractC2049ac
                /* renamed from: a */
                public R mo68424a(long j) {
                    try {
                        return (R) AbstractC2092ay.this.m68387a(j);
                    } catch (Throwable unused) {
                        return (R) r;
                    }
                }
            };
        }
    }
}
