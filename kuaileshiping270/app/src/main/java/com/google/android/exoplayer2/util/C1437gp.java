package com.google.android.exoplayer2.util;

import android.content.Context;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;

/* renamed from: com.google.android.exoplayer2.util.gp */
/* loaded from: classes3.dex */
public class C1437gp {
    public static C1402fp OooO00o(FragmentActivity fragmentActivity) {
        return new C1402fp(fragmentActivity);
    }

    public static boolean OooO0O0(Context context, String str) {
        return ContextCompat.checkSelfPermission(context, str) == 0;
    }
}
