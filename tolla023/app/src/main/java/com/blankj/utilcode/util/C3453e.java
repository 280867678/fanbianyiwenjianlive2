package com.blankj.utilcode.util;

import android.content.res.Resources;

/* renamed from: com.blankj.utilcode.util.e */
/* loaded from: classes.dex */
public final class C3453e {
    /* renamed from: a */
    public static int m15298a() {
        Resources resources = C3438a0.m15386a().getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier != 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: b */
    public static int m15297b() {
        Resources resources = C3438a0.m15386a().getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
    }
}
