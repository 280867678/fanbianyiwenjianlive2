package com.p042a.p043a.p044a;

import com.p042a.p043a.C2363i;

@AbstractC2142n
/* renamed from: com.a.a.a.o */
/* loaded from: classes2.dex */
public interface AbstractC2143o<T, U, R> {
    /* renamed from: a */
    R mo68349a(int i, T t, U u);

    /* renamed from: com.a.a.a.o$a */
    /* loaded from: classes2.dex */
    public static class C2144a {
        private C2144a() {
        }

        /* renamed from: a */
        public static <T, U, R> AbstractC2143o<T, U, R> m68350a(final AbstractC2094b<? super T, ? super U, ? extends R> bVar) {
            C2363i.m67994b(bVar);
            return new AbstractC2143o<T, U, R>() { // from class: com.a.a.a.o.a.1
                @Override // com.p042a.p043a.p044a.AbstractC2143o
                /* renamed from: a */
                public R mo68349a(int i, T t, U u) {
                    return (R) AbstractC2094b.this.mo68377a(t, u);
                }
            };
        }
    }
}
