package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1582ku;

/* loaded from: classes5.dex */
public final class q30 {
    public static final m30 OooO00o = new m30("ZERO");
    public static final AbstractC1227aw<Object, AbstractC1582ku.OooO0O0, Object> OooO0O0 = OooO00o.OooO0Oo;
    public static final AbstractC1227aw<u10<?>, AbstractC1582ku.OooO0O0, u10<?>> OooO0OO = OooO0O0.OooO0Oo;
    public static final AbstractC1227aw<t30, AbstractC1582ku.OooO0O0, t30> OooO0Oo = OooO0o.OooO0Oo;
    public static final AbstractC1227aw<t30, AbstractC1582ku.OooO0O0, t30> OooO0o0 = OooO0OO.OooO0Oo;

    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1227aw<Object, AbstractC1582ku.OooO0O0, Object> {
        public static final OooO00o OooO0Oo = new OooO00o();

        public OooO00o() {
            super(2);
        }

        /* renamed from: OooO0O0 */
        public final Object invoke(Object obj, AbstractC1582ku.OooO0O0 oooO0O0) {
            if (!(oooO0O0 instanceof u10)) {
                return obj;
            }
            if (!(obj instanceof Integer)) {
                obj = null;
            }
            Integer num = (Integer) obj;
            int intValue = num != null ? num.intValue() : 1;
            return intValue == 0 ? oooO0O0 : Integer.valueOf(intValue + 1);
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1227aw<u10<?>, AbstractC1582ku.OooO0O0, u10<?>> {
        public static final OooO0O0 OooO0Oo = new OooO0O0();

        public OooO0O0() {
            super(2);
        }

        /* renamed from: OooO0O0 */
        public final u10<?> invoke(u10<?> u10Var, AbstractC1582ku.OooO0O0 oooO0O0) {
            if (u10Var != null) {
                return u10Var;
            }
            if (!(oooO0O0 instanceof u10)) {
                oooO0O0 = null;
            }
            return (u10) oooO0O0;
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1227aw<t30, AbstractC1582ku.OooO0O0, t30> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(2);
        }

        public final t30 OooO0O0(t30 t30Var, AbstractC1582ku.OooO0O0 oooO0O0) {
            if (oooO0O0 instanceof u10) {
                ((u10) oooO0O0).OooOO0(t30Var.OooO0O0(), t30Var.OooO0Oo());
            }
            return t30Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1227aw
        public /* bridge */ /* synthetic */ t30 invoke(t30 t30Var, AbstractC1582ku.OooO0O0 oooO0O0) {
            t30 t30Var2 = t30Var;
            OooO0O0(t30Var2, oooO0O0);
            return t30Var2;
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1227aw<t30, AbstractC1582ku.OooO0O0, t30> {
        public static final OooO0o OooO0Oo = new OooO0o();

        public OooO0o() {
            super(2);
        }

        public final t30 OooO0O0(t30 t30Var, AbstractC1582ku.OooO0O0 oooO0O0) {
            if (oooO0O0 instanceof u10) {
                t30Var.OooO00o(((u10) oooO0O0).OooOOO(t30Var.OooO0O0()));
            }
            return t30Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1227aw
        public /* bridge */ /* synthetic */ t30 invoke(t30 t30Var, AbstractC1582ku.OooO0O0 oooO0O0) {
            t30 t30Var2 = t30Var;
            OooO0O0(t30Var2, oooO0O0);
            return t30Var2;
        }
    }

    public static final void OooO00o(AbstractC1582ku kuVar, Object obj) {
        if (obj != OooO00o) {
            if (obj instanceof t30) {
                ((t30) obj).OooO0OO();
                kuVar.fold(obj, OooO0o0);
                return;
            }
            Object fold = kuVar.fold(null, OooO0OO);
            if (fold != null) {
                ((u10) fold).OooOO0(kuVar, obj);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        }
    }

    public static final Object OooO0O0(AbstractC1582ku kuVar) {
        Object fold = kuVar.fold(0, OooO0O0);
        C1907tw.OooO0OO(fold);
        return fold;
    }

    public static final Object OooO0OO(AbstractC1582ku kuVar, Object obj) {
        if (obj == null) {
            obj = OooO0O0(kuVar);
        }
        if (obj == 0) {
            return OooO00o;
        }
        if (obj instanceof Integer) {
            return kuVar.fold(new t30(kuVar, ((Number) obj).intValue()), OooO0Oo);
        }
        if (obj != null) {
            return ((u10) obj).OooOOO(kuVar);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
    }
}
