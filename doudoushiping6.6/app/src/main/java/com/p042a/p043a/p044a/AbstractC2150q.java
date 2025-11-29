package com.p042a.p043a.p044a;

import com.p042a.p043a.C2363i;

@AbstractC2142n
/* renamed from: com.a.a.a.q */
/* loaded from: classes2.dex */
public interface AbstractC2150q<T, R> {
    /* renamed from: b */
    R mo67816b(int i, T t);

    /* renamed from: com.a.a.a.q$a */
    /* loaded from: classes2.dex */
    public static class C2151a {
        private C2151a() {
        }

        /* renamed from: a */
        public static <T, R> AbstractC2150q<T, R> m68345a(final AbstractC2138m<? super T, ? extends R> mVar) {
            C2363i.m67994b(mVar);
            return new AbstractC2150q<T, R>() { // from class: com.a.a.a.q.a.1
                @Override // com.p042a.p043a.p044a.AbstractC2150q
                /* renamed from: b */
                public R mo67816b(int i, T t) {
                    return (R) AbstractC2138m.this.mo61126a(t);
                }
            };
        }
    }
}
