package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.lang.reflect.Method;

/* compiled from: VisibilityChecker.java */
/* loaded from: classes.dex */
public class aa {
    private static boolean a(View view, int i2) {
        if (view == null || view.getVisibility() != 0 || view.getParent() == null) {
            return false;
        }
        Rect rect = new Rect();
        if (!view.getGlobalVisibleRect(rect)) {
            return false;
        }
        long height = rect.height() * rect.width();
        long height2 = view.getHeight() * view.getWidth();
        return height2 > 0 && height * 100 >= ((long) i2) * height2;
    }

    private static boolean b(View view, int i2) {
        return view.getWidth() >= c(view, i2) && view.getHeight() >= d(view, i2);
    }

    private static int c(View view, int i2) {
        if (i2 != 3) {
            return 20;
        }
        double b2 = ag.b(StubApp.getOrigApplicationContext(view.getContext().getApplicationContext()));
        Double.isNaN(b2);
        return (int) (b2 * 0.7d);
    }

    private static int d(View view, int i2) {
        if (i2 == 3) {
            return ag.c(StubApp.getOrigApplicationContext(view.getContext().getApplicationContext())) / 2;
        }
        return 20;
    }

    /* renamed from: ًًًًًٍَُُُْْٟٕٖٜٟٟٝٓٗٛٗٗٗٔٗٔ٘ٗ٘٘٘ٔ٘ٙ٘ٞٚ٘  reason: not valid java name and contains not printable characters */
    private static int m1251(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-308329895);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍٍٍٍٍُّّْٟٖٕٖٕٕٖٟٟٕٚٔٝٙٗٙٙٗٝٔٞٞٚٙٞٛٗ  reason: not valid java name and contains not printable characters */
    private static String m1252(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 62882));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 19396));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 8432));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    private static int b(View view, int i2, int i3) throws Throwable {
        if (!a(view.getContext())) {
            return 4;
        }
        if (!a(view)) {
            return 1;
        }
        if (!b(view, i3)) {
            return 6;
        }
        return !a(view, i2) ? 3 : 0;
    }

    private static boolean a(Context context) throws Throwable {
        PowerManager powerManager = (PowerManager) context.getSystemService(m1252("\uf5d2䮫₇ﾚ\uf5d0").intern());
        Method method = powerManager != null ? powerManager.getClass().getMethod(m1252("\uf5cb䮷₣ﾜ\uf5d0䮡ₕﾑ\uf5ed䮪").intern(), new Class[0]) : null;
        return ((Boolean) (method != null ? method.invoke(powerManager, new Object[0]) : false)).booleanValue();
    }

    private static boolean a(View view) {
        return view != null && view.isShown();
    }

    public static boolean a(View view, int i2, int i3) {
        try {
            return b(view, i2, i3) == 0;
        } catch (Throwable unused) {
            return false;
        }
    }
}
