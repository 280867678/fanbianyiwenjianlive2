package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public final class y30 extends z30 {
    public static final AbstractC1875sz OooO;
    public static final y30 OooOO0;

    static {
        int OooO0Oo;
        y30 y30Var = new y30();
        OooOO0 = y30Var;
        OooO0Oo = p30.OooO0Oo("kotlinx.coroutines.io.parallelism", C1550jx.OooO00o(64, n30.OooO00o()), 0, 0, 12, null);
        OooO = new b40(y30Var, OooO0Oo, "Dispatchers.IO", 1);
    }

    public y30() {
        super(0, 0, null, 7, null);
    }

    public final AbstractC1875sz OooOOo() {
        return OooO;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1875sz
    public String toString() {
        return "Dispatchers.Default";
    }
}
