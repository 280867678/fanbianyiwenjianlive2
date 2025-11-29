package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public final class b30 {
    public static final Object OooO00o = new m30("CONDITION_FALSE");

    public static final Object OooO00o() {
        return OooO00o;
    }

    public static final c30 OooO0O0(Object obj) {
        c30 c30Var;
        j30 j30Var = (j30) (!(obj instanceof j30) ? null : obj);
        if (j30Var != null && (c30Var = j30Var.OooO00o) != null) {
            return c30Var;
        }
        if (obj != null) {
            return (c30) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }
}
