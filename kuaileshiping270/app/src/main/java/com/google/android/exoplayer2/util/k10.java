package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public final class k10 {
    public static final m30 OooO00o = new m30("COMPLETING_ALREADY");
    public static final m30 OooO0O0 = new m30("COMPLETING_WAITING_CHILDREN");
    public static final m30 OooO0OO = new m30("COMPLETING_RETRY");
    public static final m30 OooO0Oo = new m30("TOO_LATE_TO_CANCEL");
    public static final m30 OooO0o0 = new m30("SEALED");
    public static final p00 OooO0o = new p00(false);
    public static final p00 OooO0oO = new p00(true);

    public static final Object OooO0oO(Object obj) {
        return obj instanceof x00 ? new y00((x00) obj) : obj;
    }

    public static final Object OooO0oo(Object obj) {
        x00 x00Var;
        y00 y00Var = (y00) (!(obj instanceof y00) ? null : obj);
        return (y00Var == null || (x00Var = y00Var.OooO00o) == null) ? obj : x00Var;
    }
}
