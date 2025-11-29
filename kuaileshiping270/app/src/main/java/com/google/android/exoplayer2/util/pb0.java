package com.google.android.exoplayer2.util;

import java.io.IOException;

/* loaded from: classes6.dex */
public final class pb0 implements ra0<c60, Character> {
    public static final pb0 OooO00o = new pb0();

    /* renamed from: OooO0O0 */
    public Character OooO00o(c60 c60Var) throws IOException {
        String OooOOOo = c60Var.OooOOOo();
        if (OooOOOo.length() == 1) {
            return Character.valueOf(OooOOOo.charAt(0));
        }
        throw new IOException("Expected body of length 1 for Character conversion but was " + OooOOOo.length());
    }
}
