package com.p042a.p043a.p044a;

import com.p042a.p043a.C2363i;

@AbstractC2142n
/* renamed from: com.a.a.a.d */
/* loaded from: classes2.dex */
public interface AbstractC2111d<T> {
    /* renamed from: a */
    void mo61113a(T t);

    /* renamed from: com.a.a.a.d$a */
    /* loaded from: classes2.dex */
    public static class C2112a {
        private C2112a() {
        }

        /* renamed from: a */
        public static <T> AbstractC2111d<T> m68374a(final AbstractC2111d<? super T> dVar, final AbstractC2111d<? super T> dVar2) {
            return new AbstractC2111d<T>() { // from class: com.a.a.a.d.a.1
                @Override // com.p042a.p043a.p044a.AbstractC2111d
                /* renamed from: a */
                public void mo61113a(T t) {
                    AbstractC2111d.this.mo61113a(t);
                    dVar2.mo61113a(t);
                }
            };
        }

        /* renamed from: a */
        public static <T> AbstractC2111d<T> m68376a(AbstractC2081an<? super T, Throwable> anVar) {
            return m68375a(anVar, (AbstractC2111d) null);
        }

        /* renamed from: a */
        public static <T> AbstractC2111d<T> m68375a(final AbstractC2081an<? super T, Throwable> anVar, final AbstractC2111d<? super T> dVar) {
            return new AbstractC2111d<T>() { // from class: com.a.a.a.d.a.2
                @Override // com.p042a.p043a.p044a.AbstractC2111d
                /* renamed from: a */
                public void mo61113a(T t) {
                    C2363i.m67994b(AbstractC2081an.this);
                    try {
                        AbstractC2081an.this.m68398a(t);
                    } catch (Throwable unused) {
                        AbstractC2111d dVar2 = dVar;
                        if (dVar2 != null) {
                            dVar2.mo61113a(t);
                        }
                    }
                }
            };
        }
    }
}
