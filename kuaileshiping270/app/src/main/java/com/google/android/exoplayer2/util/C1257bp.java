package com.google.android.exoplayer2.util;

import android.content.res.Resources;

/* renamed from: com.google.android.exoplayer2.util.bp */
/* loaded from: classes6.dex */
public final class C1257bp {
    public static final int OooO00o(int i) {
        Resources system = Resources.getSystem();
        C1907tw.OooO0O0(system, "Resources.getSystem()");
        return (int) (i / system.getDisplayMetrics().density);
    }

    public static final int OooO0O0(int i) {
        Resources system = Resources.getSystem();
        C1907tw.OooO0O0(system, "Resources.getSystem()");
        return (int) (i * system.getDisplayMetrics().density);
    }
}
