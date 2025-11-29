package com.p042a.p043a.p044a;

@AbstractC2142n
/* renamed from: com.a.a.a.ab */
/* loaded from: classes2.dex */
public interface AbstractC2045ab {
    /* renamed from: a */
    void mo68234a(long j);

    /* renamed from: com.a.a.a.ab$a */
    /* loaded from: classes2.dex */
    public static class C2046a {
        private C2046a() {
        }

        /* renamed from: a */
        public static AbstractC2045ab m68429a(final AbstractC2045ab abVar, final AbstractC2045ab abVar2) {
            return new AbstractC2045ab() { // from class: com.a.a.a.ab.a.1
                @Override // com.p042a.p043a.p044a.AbstractC2045ab
                /* renamed from: a */
                public void mo68234a(long j) {
                    AbstractC2045ab.this.mo68234a(j);
                    abVar2.mo68234a(j);
                }
            };
        }

        /* renamed from: a */
        public static AbstractC2045ab m68428a(AbstractC2091ax<Throwable> axVar) {
            return m68427a(axVar, (AbstractC2045ab) null);
        }

        /* renamed from: a */
        public static AbstractC2045ab m68427a(final AbstractC2091ax<Throwable> axVar, final AbstractC2045ab abVar) {
            return new AbstractC2045ab() { // from class: com.a.a.a.ab.a.2
                @Override // com.p042a.p043a.p044a.AbstractC2045ab
                /* renamed from: a */
                public void mo68234a(long j) {
                    try {
                        AbstractC2091ax.this.m68388a(j);
                    } catch (Throwable unused) {
                        AbstractC2045ab abVar2 = abVar;
                        if (abVar2 != null) {
                            abVar2.mo68234a(j);
                        }
                    }
                }
            };
        }
    }
}
