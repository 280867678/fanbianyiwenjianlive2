package com.app.hubert.guide.p094b;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.view.Display;
import android.view.KeyCharacterMap;
import android.view.ViewConfiguration;

/* renamed from: com.app.hubert.guide.b.b */
/* loaded from: classes2.dex */
public class C3207b {
    private C3207b() {
        throw new AssertionError();
    }

    /* renamed from: a */
    public static int m61399a(Context context, int i) {
        return (int) (i * context.getResources().getDisplayMetrics().density);
    }

    /* renamed from: a */
    public static int m61400a(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: b */
    public static int m61397b(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    /* renamed from: c */
    public static int m61396c(Context context) {
        int a = m61399a(context, 20);
        C3206a.m61407c("common statusBar height:" + a);
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            a = context.getResources().getDimensionPixelSize(identifier);
            C3206a.m61407c("real statusBar height:" + a);
        }
        C3206a.m61407c("finally statusBar height:" + a);
        return a;
    }

    /* renamed from: a */
    public static boolean m61401a(Activity activity) {
        if (Build.VERSION.SDK_INT >= 17) {
            Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
            Point point = new Point();
            Point point2 = new Point();
            defaultDisplay.getSize(point);
            defaultDisplay.getRealSize(point2);
            return point2.y != point.y;
        }
        return !ViewConfiguration.get(activity).hasPermanentMenuKey() && !KeyCharacterMap.deviceHasKey(4);
    }

    /* renamed from: b */
    public static int m61398b(Activity activity) {
        int i = 0;
        if (!m61401a(activity)) {
            return 0;
        }
        Resources resources = activity.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            i = resources.getDimensionPixelSize(identifier);
        }
        C3206a.m61407c("NavigationBar的高度:" + i);
        return i;
    }
}
