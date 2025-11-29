package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.wq */
/* loaded from: classes3.dex */
public class C2010wq {
    public static final C2010wq OooOOO;
    public static final C2010wq[] OooOOOO;
    public final int OooO00o;
    public final boolean OooO0O0;
    public static final C2010wq OooO0OO = new C2010wq(0, false);
    public static final C2010wq OooO0Oo = new C2010wq(1, true);
    public static final C2010wq OooO0o0 = new C2010wq(2, false);
    public static final C2010wq OooO0o = new C2010wq(3, true);
    public static final C2010wq OooO0oO = new C2010wq(4, false);
    public static final C2010wq OooO0oo = new C2010wq(5, true);
    public static final C2010wq OooO = new C2010wq(6, false);
    public static final C2010wq OooOO0 = new C2010wq(7, true);
    public static final C2010wq OooOO0O = new C2010wq(8, false);
    public static final C2010wq OooOO0o = new C2010wq(9, true);
    public static final C2010wq OooOOO0 = new C2010wq(10, false);

    static {
        C2010wq wqVar = new C2010wq(10, true);
        OooOOO = wqVar;
        OooOOOO = new C2010wq[]{OooO0OO, OooO0Oo, OooO0o0, OooO0o, OooO0oO, OooO0oo, OooO, OooOO0, OooOO0O, OooOO0o, OooOOO0, wqVar};
    }

    public C2010wq(int i, boolean z) {
        this.OooO00o = i;
        this.OooO0O0 = z;
    }

    public boolean OooO00o(C2010wq wqVar) {
        return this.OooO00o < wqVar.OooO00o || ((!this.OooO0O0 || OooOO0o == this) && this.OooO00o == wqVar.OooO00o);
    }

    public C2010wq OooO0O0() {
        return !this.OooO0O0 ? OooOOOO[this.OooO00o + 1] : this;
    }
}
