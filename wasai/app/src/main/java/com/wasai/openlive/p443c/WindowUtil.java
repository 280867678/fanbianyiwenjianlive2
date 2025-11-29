package com.wasai.openlive.p443c;

import android.content.Context;

/* renamed from: com.wasai.openlive.c.d */
/* loaded from: classes2.dex */
public class WindowUtil {
    /* renamed from: a */
    public static int m3266a(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        return identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : identifier;
    }
}
