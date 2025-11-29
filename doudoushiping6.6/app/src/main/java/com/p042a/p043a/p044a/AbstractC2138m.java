package com.p042a.p043a.p044a;

@AbstractC2142n
/* renamed from: com.a.a.a.m */
/* loaded from: classes2.dex */
public interface AbstractC2138m<T, R> {
    /* renamed from: a */
    R mo61126a(T t);

    /* renamed from: com.a.a.a.m$a */
    /* loaded from: classes2.dex */
    public static class C2139a {
        private C2139a() {
        }

        /* renamed from: a */
        public static <V, T, R> AbstractC2138m<V, R> m68352a(AbstractC2138m<? super T, ? extends R> mVar, AbstractC2138m<? super V, ? extends T> mVar2) {
            return m68351b(mVar2, mVar);
        }

        /* renamed from: b */
        public static <T, R, V> AbstractC2138m<T, V> m68351b(final AbstractC2138m<? super T, ? extends R> mVar, final AbstractC2138m<? super R, ? extends V> mVar2) {
            return new AbstractC2138m<T, V>() { // from class: com.a.a.a.m.a.1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v2, types: [V, java.lang.Object] */
                @Override // com.p042a.p043a.p044a.AbstractC2138m
                /* renamed from: a */
                public V mo61126a(T t) {
                    return AbstractC2138m.this.mo61126a(mVar.mo61126a(t));
                }
            };
        }

        /* renamed from: a */
        public static <T, R> AbstractC2138m<T, R> m68354a(AbstractC2086as<? super T, ? extends R, Throwable> asVar) {
            return m68353a(asVar, (Object) null);
        }

        /* renamed from: a */
        public static <T, R> AbstractC2138m<T, R> m68353a(final AbstractC2086as<? super T, ? extends R, Throwable> asVar, final R r) {
            return new AbstractC2138m<T, R>() { // from class: com.a.a.a.m.a.2
                @Override // com.p042a.p043a.p044a.AbstractC2138m
                /* renamed from: a */
                public R mo61126a(T t) {
                    try {
                        return (R) AbstractC2086as.this.m68393a(t);
                    } catch (Throwable unused) {
                        return (R) r;
                    }
                }
            };
        }
    }
}
