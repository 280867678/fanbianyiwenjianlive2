package com.blankj.utilcode.util;

import android.graphics.Point;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;

/* renamed from: com.blankj.utilcode.util.u */
/* loaded from: classes.dex */
public final class C3422u {
    /* renamed from: a */
    public static int m14220a() {
        WindowManager windowManager = (WindowManager) C3365a0.m14476a().getSystemService("window");
        if (windowManager == null) {
            return -1;
        }
        Point point = new Point();
        windowManager.getDefaultDisplay().getSize(point);
        return point.x;
    }

    /* renamed from: b */
    public static int m14219b() {
        WindowManager windowManager = (WindowManager) C3365a0.m14476a().getSystemService("window");
        if (windowManager == null) {
            return -1;
        }
        Point point = new Point();
        int i = Build.VERSION.SDK_INT;
        Display defaultDisplay = windowManager.getDefaultDisplay();
        if (i >= 17) {
            defaultDisplay.getRealSize(point);
        } else {
            defaultDisplay.getSize(point);
        }
        return point.x;
    }
}
