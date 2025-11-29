package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.C1831rs;

/* renamed from: com.google.android.exoplayer2.util.pz */
/* loaded from: classes5.dex */
public final class C1767pz {
    public static final <T> Object OooO00o(Object obj, AbstractC1476hu<? super T> huVar) {
        if (obj instanceof C1622lz) {
            C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
            Throwable th = ((C1622lz) obj).OooO00o;
            if (c00.OooO0Oo() && (huVar instanceof AbstractC1905tu)) {
                th = l30.OooOO0(th, (AbstractC1905tu) huVar);
            }
            Object OooO00o = C1868ss.OooO00o(th);
            C1831rs.OooO00o(OooO00o);
            return OooO00o;
        }
        C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
        C1831rs.OooO00o(obj);
        return obj;
    }

    public static final <T> Object OooO0O0(Object obj, AbstractC2015wv<? super Throwable, C2122zs> wvVar) {
        Throwable OooO0O0 = C1831rs.OooO0O0(obj);
        if (OooO0O0 == null) {
            return wvVar != null ? new C1658mz(obj, wvVar) : obj;
        }
        return new C1622lz(OooO0O0, false, 2, null);
    }

    public static final <T> Object OooO0OO(Object obj, AbstractC1230az<?> azVar) {
        Throwable OooO0O0 = C1831rs.OooO0O0(obj);
        if (OooO0O0 != null) {
            if (c00.OooO0Oo() && (azVar instanceof AbstractC1905tu)) {
                OooO0O0 = l30.OooOO0(OooO0O0, (AbstractC1905tu) azVar);
            }
            obj = new C1622lz(OooO0O0, false, 2, null);
        }
        return obj;
    }

    public static /* synthetic */ Object OooO0Oo(Object obj, AbstractC2015wv wvVar, int i, Object obj2) {
        if ((i & 1) != 0) {
            wvVar = null;
        }
        return OooO0O0(obj, wvVar);
    }
}
