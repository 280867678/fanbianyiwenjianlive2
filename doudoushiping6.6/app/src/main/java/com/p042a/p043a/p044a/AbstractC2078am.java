package com.p042a.p043a.p044a;

@AbstractC2142n
/* renamed from: com.a.a.a.am */
/* loaded from: classes2.dex */
public interface AbstractC2078am<T> {
    /* renamed from: b */
    T mo68267b();

    /* renamed from: com.a.a.a.am$a */
    /* loaded from: classes2.dex */
    public static class C2079a {
        private C2079a() {
        }

        /* renamed from: a */
        public static <T> AbstractC2078am<T> m68400a(AbstractC2100bc<? extends T, Throwable> bcVar) {
            return m68399a(bcVar, null);
        }

        /* renamed from: a */
        public static <T> AbstractC2078am<T> m68399a(final AbstractC2100bc<? extends T, Throwable> bcVar, final T t) {
            return new AbstractC2078am<T>() { // from class: com.a.a.a.am.a.1
                @Override // com.p042a.p043a.p044a.AbstractC2078am
                /* renamed from: b */
                public T mo68267b() {
                    try {
                        return (T) AbstractC2100bc.this.m68381a();
                    } catch (Throwable unused) {
                        return (T) t;
                    }
                }
            };
        }
    }
}
