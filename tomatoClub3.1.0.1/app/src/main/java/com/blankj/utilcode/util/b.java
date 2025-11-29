package com.blankj.utilcode.util;

import android.content.res.Resources;

/* compiled from: ConvertUtils.java */
/* loaded from: classes.dex */
public final class b {
    public static int a(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }
}
