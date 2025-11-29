package com.google.android.exoplayer2.util;

import java.util.HashSet;
import java.util.Set;

/* loaded from: classes3.dex */
public class oO0OO00 implements o00O0000 {
    public static final Set<String> OooO00o = new HashSet();

    @Override // com.google.android.exoplayer2.util.o00O0000
    public void OooO00o(String str, Throwable th) {
        boolean z = o000OO0O.OooO00o;
    }

    @Override // com.google.android.exoplayer2.util.o00O0000
    public void OooO0O0(String str) {
        OooO0o0(str, null);
    }

    @Override // com.google.android.exoplayer2.util.o00O0000
    public void OooO0OO(String str, Throwable th) {
        if (!OooO00o.contains(str)) {
            OooO00o.add(str);
        }
    }

    @Override // com.google.android.exoplayer2.util.o00O0000
    public void OooO0Oo(String str) {
        OooO0OO(str, null);
    }

    public void OooO0o0(String str, Throwable th) {
        boolean z = o000OO0O.OooO00o;
    }
}
