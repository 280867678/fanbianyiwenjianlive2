package com.p042a.p043a.p044a;

@AbstractC2142n
/* renamed from: com.a.a.a.a */
/* loaded from: classes2.dex */
public interface AbstractC2041a<T, U> {
    /* renamed from: a */
    void mo68263a(T t, U u);

    /* renamed from: com.a.a.a.a$a */
    /* loaded from: classes2.dex */
    public static class C2042a {
        private C2042a() {
        }

        /* renamed from: a */
        public static <T, U> AbstractC2041a<T, U> m68430a(final AbstractC2041a<? super T, ? super U> aVar, final AbstractC2041a<? super T, ? super U> aVar2) {
            return new AbstractC2041a<T, U>() { // from class: com.a.a.a.a.a.1
                @Override // com.p042a.p043a.p044a.AbstractC2041a
                /* renamed from: a */
                public void mo68263a(T t, U u) {
                    AbstractC2041a.this.mo68263a(t, u);
                    aVar2.mo68263a(t, u);
                }
            };
        }
    }
}
