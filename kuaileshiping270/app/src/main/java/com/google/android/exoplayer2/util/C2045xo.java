package com.google.android.exoplayer2.util;

import java.util.logging.Level;

/* renamed from: com.google.android.exoplayer2.util.xo */
/* loaded from: classes6.dex */
public class C2045xo implements AbstractC2008wo {
    public AbstractC2008wo OooO00o;
    public boolean OooO0O0 = true;

    public C2045xo(AbstractC2008wo woVar) {
        this.OooO00o = woVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2008wo
    public void OooO00o(Level level, String str) {
        if (this.OooO0O0) {
            this.OooO00o.OooO00o(level, str);
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2008wo
    public void OooO0O0(Level level, String str, Throwable th) {
        if (this.OooO0O0) {
            this.OooO00o.OooO0O0(level, str, th);
        }
    }
}
