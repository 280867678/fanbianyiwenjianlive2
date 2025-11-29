package com.p042a.p043a.p044a;

@AbstractC2142n
/* renamed from: com.a.a.a.w */
/* loaded from: classes2.dex */
public interface AbstractC2171w {
    /* renamed from: a */
    int mo67904a();

    /* renamed from: com.a.a.a.w$a */
    /* loaded from: classes2.dex */
    public static class C2172a {
        private C2172a() {
        }

        /* renamed from: a */
        public static AbstractC2171w m68330a(AbstractC2090aw<Throwable> awVar) {
            return m68329a(awVar, 0);
        }

        /* renamed from: a */
        public static AbstractC2171w m68329a(final AbstractC2090aw<Throwable> awVar, final int i) {
            return new AbstractC2171w() { // from class: com.a.a.a.w.a.1
                @Override // com.p042a.p043a.p044a.AbstractC2171w
                /* renamed from: a */
                public int mo67904a() {
                    try {
                        return AbstractC2090aw.this.m68389a();
                    } catch (Throwable unused) {
                        return i;
                    }
                }
            };
        }
    }
}
