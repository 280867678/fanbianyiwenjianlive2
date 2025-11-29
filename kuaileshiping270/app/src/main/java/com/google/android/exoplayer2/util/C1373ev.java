package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.ev */
/* loaded from: classes5.dex */
public class C1373ev extends C1263bv {
    @Override // com.google.android.exoplayer2.util.C1263bv
    public void OooO00o(Throwable th, Throwable th2) {
        C1907tw.OooO0o0(th, "cause");
        C1907tw.OooO0o0(th2, "exception");
        th.addSuppressed(th2);
    }
}
