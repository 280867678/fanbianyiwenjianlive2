package com.google.android.exoplayer2.util;

import java.util.Random;

/* renamed from: com.google.android.exoplayer2.util.bx */
/* loaded from: classes5.dex */
public final class C1265bx extends AbstractC1228ax {
    public final OooO00o OooO0o = new OooO00o();

    /* renamed from: com.google.android.exoplayer2.util.bx$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o extends ThreadLocal<Random> {
        /* renamed from: OooO00o */
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1228ax
    public Random OooO0o0() {
        Random random = this.OooO0o.get();
        C1907tw.OooO0Oo(random, "implStorage.get()");
        return random;
    }
}
