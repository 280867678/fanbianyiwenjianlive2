package com.p042a.p043a.p044a;

@AbstractC2142n
/* renamed from: com.a.a.a.u */
/* loaded from: classes2.dex */
public interface AbstractC2161u<R> {
    /* renamed from: b */
    R mo67813b(int i);

    /* renamed from: com.a.a.a.u$a */
    /* loaded from: classes2.dex */
    public static class C2162a {
        private C2162a() {
        }

        /* renamed from: a */
        public static <R> AbstractC2161u<R> m68339a(AbstractC2088au<? extends R, Throwable> auVar) {
            return m68338a(auVar, null);
        }

        /* renamed from: a */
        public static <R> AbstractC2161u<R> m68338a(final AbstractC2088au<? extends R, Throwable> auVar, final R r) {
            return new AbstractC2161u<R>() { // from class: com.a.a.a.u.a.1
                @Override // com.p042a.p043a.p044a.AbstractC2161u
                /* renamed from: b */
                public R mo67813b(int i) {
                    try {
                        return (R) AbstractC2088au.this.m68391a(i);
                    } catch (Throwable unused) {
                        return (R) r;
                    }
                }
            };
        }
    }
}
