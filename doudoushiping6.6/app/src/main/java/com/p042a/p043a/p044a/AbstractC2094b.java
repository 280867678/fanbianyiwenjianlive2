package com.p042a.p043a.p044a;

import com.p042a.p043a.C2363i;

@AbstractC2142n
/* renamed from: com.a.a.a.b */
/* loaded from: classes2.dex */
public interface AbstractC2094b<T, U, R> {
    /* renamed from: a */
    R mo68377a(T t, U u);

    /* renamed from: com.a.a.a.b$a */
    /* loaded from: classes2.dex */
    public static class C2095a {
        private C2095a() {
        }

        /* renamed from: a */
        public static <T, U, R, V> AbstractC2094b<T, U, V> m68384a(final AbstractC2094b<? super T, ? super U, ? extends R> bVar, final AbstractC2138m<? super R, ? extends V> mVar) {
            return new AbstractC2094b<T, U, V>() { // from class: com.a.a.a.b.a.1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v2, types: [V, java.lang.Object] */
                @Override // com.p042a.p043a.p044a.AbstractC2094b
                /* renamed from: a */
                public V mo68377a(T t, U u) {
                    return AbstractC2138m.this.mo61126a(bVar.mo68377a(t, u));
                }
            };
        }

        /* renamed from: a */
        public static <T, U, R> AbstractC2094b<U, T, R> m68385a(final AbstractC2094b<? super T, ? super U, ? extends R> bVar) {
            C2363i.m67994b(bVar);
            return new AbstractC2094b<U, T, R>() { // from class: com.a.a.a.b.a.2
                @Override // com.p042a.p043a.p044a.AbstractC2094b
                /* renamed from: a */
                public R mo68377a(U u, T t) {
                    return (R) AbstractC2094b.this.mo68377a(t, u);
                }
            };
        }
    }
}
