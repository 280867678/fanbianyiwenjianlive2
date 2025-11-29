package com.google.android.exoplayer2.util;

import java.util.logging.Level;

/* renamed from: com.google.android.exoplayer2.util.vo */
/* loaded from: classes6.dex */
public class C1972vo implements AbstractC2008wo {
    @Override // com.google.android.exoplayer2.util.AbstractC2008wo
    public void OooO00o(Level level, String str) {
        if (level != Level.SEVERE && level != Level.WARNING && level != Level.INFO && level != Level.CONFIG) {
            Level level2 = Level.OFF;
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2008wo
    public void OooO0O0(Level level, String str, Throwable th) {
        if (level != Level.SEVERE && level != Level.WARNING && level != Level.INFO && level != Level.CONFIG) {
            Level level2 = Level.OFF;
        }
    }
}
