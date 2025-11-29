package com.p042a.p043a.p044a;

@AbstractC2142n
/* renamed from: com.a.a.a.al */
/* loaded from: classes2.dex */
public interface AbstractC2070al<T> {
    /* renamed from: a */
    boolean mo61213a(T t);

    /* renamed from: com.a.a.a.al$a */
    /* loaded from: classes2.dex */
    public static class C2071a {
        private C2071a() {
        }

        /* renamed from: a */
        public static <T> AbstractC2070al<T> m68405a(final AbstractC2070al<? super T> alVar, final AbstractC2070al<? super T> alVar2) {
            return new AbstractC2070al<T>() { // from class: com.a.a.a.al.a.1
                @Override // com.p042a.p043a.p044a.AbstractC2070al
                /* renamed from: a */
                public boolean mo61213a(T t) {
                    return AbstractC2070al.this.mo61213a(t) && alVar2.mo61213a(t);
                }
            };
        }

        /* renamed from: b */
        public static <T> AbstractC2070al<T> m68402b(final AbstractC2070al<? super T> alVar, final AbstractC2070al<? super T> alVar2) {
            return new AbstractC2070al<T>() { // from class: com.a.a.a.al.a.2
                @Override // com.p042a.p043a.p044a.AbstractC2070al
                /* renamed from: a */
                public boolean mo61213a(T t) {
                    return AbstractC2070al.this.mo61213a(t) || alVar2.mo61213a(t);
                }
            };
        }

        /* renamed from: c */
        public static <T> AbstractC2070al<T> m68401c(final AbstractC2070al<? super T> alVar, final AbstractC2070al<? super T> alVar2) {
            return new AbstractC2070al<T>() { // from class: com.a.a.a.al.a.3
                @Override // com.p042a.p043a.p044a.AbstractC2070al
                /* renamed from: a */
                public boolean mo61213a(T t) {
                    return alVar2.mo61213a(t) ^ AbstractC2070al.this.mo61213a(t);
                }
            };
        }

        /* renamed from: a */
        public static <T> AbstractC2070al<T> m68406a(final AbstractC2070al<? super T> alVar) {
            return new AbstractC2070al<T>() { // from class: com.a.a.a.al.a.4
                @Override // com.p042a.p043a.p044a.AbstractC2070al
                /* renamed from: a */
                public boolean mo61213a(T t) {
                    return !AbstractC2070al.this.mo61213a(t);
                }
            };
        }

        /* renamed from: a */
        public static <T> AbstractC2070al<T> m68407a() {
            return new AbstractC2070al<T>() { // from class: com.a.a.a.al.a.5
                @Override // com.p042a.p043a.p044a.AbstractC2070al
                /* renamed from: a */
                public boolean mo61213a(T t) {
                    return t != null;
                }
            };
        }

        /* renamed from: a */
        public static <T> AbstractC2070al<T> m68404a(AbstractC2099bb<? super T, Throwable> bbVar) {
            return m68403a((AbstractC2099bb) bbVar, false);
        }

        /* renamed from: a */
        public static <T> AbstractC2070al<T> m68403a(final AbstractC2099bb<? super T, Throwable> bbVar, final boolean z) {
            return new AbstractC2070al<T>() { // from class: com.a.a.a.al.a.6
                @Override // com.p042a.p043a.p044a.AbstractC2070al
                /* renamed from: a */
                public boolean mo61213a(T t) {
                    try {
                        return AbstractC2099bb.this.m68382a(t);
                    } catch (Throwable unused) {
                        return z;
                    }
                }
            };
        }
    }
}
