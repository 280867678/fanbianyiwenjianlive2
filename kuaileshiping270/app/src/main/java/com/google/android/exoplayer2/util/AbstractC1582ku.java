package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.ku */
/* loaded from: classes5.dex */
public interface AbstractC1582ku {

    /* renamed from: com.google.android.exoplayer2.util.ku$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o {

        /* renamed from: com.google.android.exoplayer2.util.ku$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C3027OooO00o extends AbstractC1943uw implements AbstractC1227aw<AbstractC1582ku, OooO0O0, AbstractC1582ku> {
            public static final C3027OooO00o OooO0Oo = new C3027OooO00o();

            public C3027OooO00o() {
                super(2);
            }

            /* renamed from: OooO0O0 */
            public final AbstractC1582ku invoke(AbstractC1582ku kuVar, OooO0O0 oooO0O0) {
                C1907tw.OooO0o0(kuVar, "acc");
                C1907tw.OooO0o0(oooO0O0, "element");
                AbstractC1582ku minusKey = kuVar.minusKey(oooO0O0.getKey());
                if (minusKey == C1617lu.OooO0Oo) {
                    return oooO0O0;
                }
                AbstractC1511iu iuVar = (AbstractC1511iu) minusKey.get(AbstractC1511iu.OooO00o);
                if (iuVar == null) {
                    return new C1442gu(minusKey, oooO0O0);
                }
                AbstractC1582ku minusKey2 = minusKey.minusKey(AbstractC1511iu.OooO00o);
                return minusKey2 == C1617lu.OooO0Oo ? new C1442gu(oooO0O0, iuVar) : new C1442gu(new C1442gu(minusKey2, oooO0O0), iuVar);
            }
        }

        public static AbstractC1582ku OooO00o(AbstractC1582ku kuVar, AbstractC1582ku kuVar2) {
            C1907tw.OooO0o0(kuVar2, "context");
            return kuVar2 == C1617lu.OooO0Oo ? kuVar : (AbstractC1582ku) kuVar2.fold(kuVar, C3027OooO00o.OooO0Oo);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.ku$OooO0O0 */
    /* loaded from: classes5.dex */
    public interface OooO0O0 extends AbstractC1582ku {

        /* renamed from: com.google.android.exoplayer2.util.ku$OooO0O0$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o {
            public static <R> R OooO00o(OooO0O0 oooO0O0, R r, AbstractC1227aw<? super R, ? super OooO0O0, ? extends R> awVar) {
                C1907tw.OooO0o0(awVar, "operation");
                return awVar.invoke(r, oooO0O0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static <E extends OooO0O0> E OooO0O0(OooO0O0 oooO0O0, OooO0OO<E> oooO0OO) {
                C1907tw.OooO0o0(oooO0OO, "key");
                if (!C1907tw.OooO00o(oooO0O0.getKey(), oooO0OO)) {
                    return null;
                }
                if (oooO0O0 != 0) {
                    return oooO0O0;
                }
                throw new NullPointerException("null cannot be cast to non-null type E");
            }

            public static AbstractC1582ku OooO0OO(OooO0O0 oooO0O0, OooO0OO<?> oooO0OO) {
                C1907tw.OooO0o0(oooO0OO, "key");
                return C1907tw.OooO00o(oooO0O0.getKey(), oooO0OO) ? C1617lu.OooO0Oo : oooO0O0;
            }

            public static AbstractC1582ku OooO0Oo(OooO0O0 oooO0O0, AbstractC1582ku kuVar) {
                C1907tw.OooO0o0(kuVar, "context");
                return OooO00o.OooO00o(oooO0O0, kuVar);
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1582ku
        <E extends OooO0O0> E get(OooO0OO<E> oooO0OO);

        OooO0OO<?> getKey();
    }

    /* renamed from: com.google.android.exoplayer2.util.ku$OooO0OO */
    /* loaded from: classes5.dex */
    public interface OooO0OO<E extends OooO0O0> {
    }

    <R> R fold(R r, AbstractC1227aw<? super R, ? super OooO0O0, ? extends R> awVar);

    <E extends OooO0O0> E get(OooO0OO<E> oooO0OO);

    AbstractC1582ku minusKey(OooO0OO<?> oooO0OO);

    AbstractC1582ku plus(AbstractC1582ku kuVar);
}
