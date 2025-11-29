package com.p042a.p043a.p044a;

import com.p042a.p043a.C2363i;

@AbstractC2142n
/* renamed from: com.a.a.a.r */
/* loaded from: classes2.dex */
public interface AbstractC2153r<T> {
    /* renamed from: a */
    boolean mo68343a(int i, T t);

    /* renamed from: com.a.a.a.r$a */
    /* loaded from: classes2.dex */
    public static class C2154a {
        private C2154a() {
        }

        /* renamed from: a */
        public static <T> AbstractC2153r<T> m68344a(final AbstractC2070al<? super T> alVar) {
            C2363i.m67994b(alVar);
            return new AbstractC2153r<T>() { // from class: com.a.a.a.r.a.1
                @Override // com.p042a.p043a.p044a.AbstractC2153r
                /* renamed from: a */
                public boolean mo68343a(int i, T t) {
                    return AbstractC2070al.this.mo61213a(t);
                }
            };
        }
    }
}
