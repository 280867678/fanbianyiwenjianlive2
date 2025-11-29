package com.google.android.exoplayer2.util;

import java.io.IOException;

/* loaded from: classes6.dex */
public final class b80 extends IOException {
    public final p70 OooO0Oo;

    public b80(p70 p70Var) {
        super("stream was reset: " + p70Var);
        this.OooO0Oo = p70Var;
    }
}
