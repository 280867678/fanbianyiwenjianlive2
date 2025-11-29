package com.p042a.p043a.p044a;

import com.p042a.p043a.C2363i;

@AbstractC2142n
/* renamed from: com.a.a.a.p */
/* loaded from: classes2.dex */
public interface AbstractC2146p<T> {
    /* renamed from: a */
    void mo68346a(int i, T t);

    /* renamed from: com.a.a.a.p$a */
    /* loaded from: classes2.dex */
    public static class C2147a {
        private C2147a() {
        }

        /* renamed from: a */
        public static <T> AbstractC2146p<T> m68348a(final AbstractC2111d<? super T> dVar) {
            C2363i.m67994b(dVar);
            return new AbstractC2146p<T>() { // from class: com.a.a.a.p.a.1
                @Override // com.p042a.p043a.p044a.AbstractC2146p
                /* renamed from: a */
                public void mo68346a(int i, T t) {
                    AbstractC2111d.this.mo61113a(t);
                }
            };
        }

        /* renamed from: a */
        public static <T> AbstractC2146p<T> m68347a(final AbstractC2157t tVar, final AbstractC2111d<? super T> dVar) {
            return new AbstractC2146p<T>() { // from class: com.a.a.a.p.a.2
                @Override // com.p042a.p043a.p044a.AbstractC2146p
                /* renamed from: a */
                public void mo68346a(int i, T t) {
                    AbstractC2157t tVar2 = AbstractC2157t.this;
                    if (tVar2 != null) {
                        tVar2.mo68241a(i);
                    }
                    AbstractC2111d dVar2 = dVar;
                    if (dVar2 != null) {
                        dVar2.mo61113a(t);
                    }
                }
            };
        }
    }
}
