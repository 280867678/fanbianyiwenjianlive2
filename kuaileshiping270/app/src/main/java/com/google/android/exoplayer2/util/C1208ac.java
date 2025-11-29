package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.ac */
/* loaded from: classes6.dex */
public final class C1208ac {
    public static C1208ac OooO0Oo;
    public C1461hc OooO00o = new C1461hc();
    public C1676ng OooO0O0;
    public AbstractC1534jg OooO0OO;

    public C1208ac() {
        AbstractC1534jg jgVar;
        int OooO00o = C1887ta.OooO00o();
        if (OooO00o == 0 || OooO00o == 2) {
            jgVar = C1887ta.OooO0OO() ? new C2069yb() : new C2032xb();
        } else {
            jgVar = null;
        }
        this.OooO0OO = jgVar;
        this.OooO0O0 = new C1676ng(this.OooO0OO);
    }

    public static synchronized C1208ac OooO00o() {
        C1208ac acVar;
        synchronized (C1208ac.class) {
            if (OooO0Oo == null) {
                OooO0Oo = new C1208ac();
            }
            acVar = OooO0Oo;
        }
        return acVar;
    }

    public final void OooO0O0(AbstractC1499ig igVar) {
        if (igVar != null) {
            this.OooO00o.OooO00o(igVar);
        } else {
            C1779qa.OooO0OO(5, "StreamingManager", "sendFrameToStreaming failed -- message is null");
        }
    }
}
