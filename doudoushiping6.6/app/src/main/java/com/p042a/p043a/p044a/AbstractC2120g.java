package com.p042a.p043a.p044a;

@AbstractC2142n
/* renamed from: com.a.a.a.g */
/* loaded from: classes2.dex */
public interface AbstractC2120g<R> {
    /* renamed from: a */
    R mo68368a(double d);

    /* renamed from: com.a.a.a.g$a */
    /* loaded from: classes2.dex */
    public static class C2121a {
        private C2121a() {
        }

        /* renamed from: a */
        public static <R> AbstractC2120g<R> m68370a(AbstractC2083ap<? extends R, Throwable> apVar) {
            return m68369a(apVar, null);
        }

        /* renamed from: a */
        public static <R> AbstractC2120g<R> m68369a(final AbstractC2083ap<? extends R, Throwable> apVar, final R r) {
            return new AbstractC2120g<R>() { // from class: com.a.a.a.g.a.1
                @Override // com.p042a.p043a.p044a.AbstractC2120g
                /* renamed from: a */
                public R mo68368a(double d) {
                    try {
                        return (R) AbstractC2083ap.this.m68396a(d);
                    } catch (Throwable unused) {
                        return (R) r;
                    }
                }
            };
        }
    }
}
