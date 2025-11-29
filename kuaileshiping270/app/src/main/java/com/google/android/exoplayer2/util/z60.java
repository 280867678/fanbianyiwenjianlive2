package com.google.android.exoplayer2.util;

import java.io.IOException;

/* loaded from: classes5.dex */
public final class z60 extends RuntimeException {
    public IOException OooO0Oo;
    public IOException OooO0o0;

    public z60(IOException iOException) {
        super(iOException);
        this.OooO0Oo = iOException;
        this.OooO0o0 = iOException;
    }

    public void OooO00o(IOException iOException) {
        j60.OooO00o(this.OooO0Oo, iOException);
        this.OooO0o0 = iOException;
    }

    public IOException OooO0O0() {
        return this.OooO0Oo;
    }

    public IOException OooO0OO() {
        return this.OooO0o0;
    }
}
