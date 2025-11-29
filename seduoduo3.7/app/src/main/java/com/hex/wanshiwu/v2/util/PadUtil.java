package com.hex.wanshiwu.v2.util;

import android.content.Context;

/* renamed from: com.hex.wanshiwu.v2.util.PadUtil */
/* loaded from: classes2.dex */
public class PadUtil {
    /* renamed from: a */
    public static boolean m8918a(Context context) {
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
    }
}
