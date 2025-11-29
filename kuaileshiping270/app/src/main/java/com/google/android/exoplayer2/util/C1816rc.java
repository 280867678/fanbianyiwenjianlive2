package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1889tc;

/* renamed from: com.google.android.exoplayer2.util.rc */
/* loaded from: classes6.dex */
public final class C1816rc implements AbstractC1889tc {
    public int OooOOO0 = 0;

    @Override // com.google.android.exoplayer2.util.AbstractC1889tc
    public final AbstractC1889tc.OooO00o OooO00o(AbstractC1499ig igVar) {
        if (igVar.mo938a().equals(EnumC1430gg.FLUSH_FRAME)) {
            return new AbstractC1889tc.OooO00o(AbstractC1889tc.OooO0O0.DO_NOT_DROP, new C1817rd(new C1853sd(this.OooOOO0)));
        }
        if (!igVar.mo938a().equals(EnumC1430gg.ANALYTICS_ERROR)) {
            return AbstractC1889tc.OooO00o;
        }
        if (EnumC1323dh.UNCAUGHT_EXCEPTION_ID.OooO0Oo.equals(((C1496id) igVar.mo961f()).OooO0OO)) {
            return AbstractC1889tc.OooO00o;
        }
        int i = this.OooOOO0;
        this.OooOOO0 = i + 1;
        if (i >= 50) {
            return AbstractC1889tc.OooO0oO;
        }
        return AbstractC1889tc.OooO00o;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1889tc
    /* renamed from: a */
    public final void mo945a() {
        this.OooOOO0 = 0;
    }
}
