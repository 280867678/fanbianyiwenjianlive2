package com.duoduo.util;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.duoduo.dj.App;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: DisplayUtil.java */
/* loaded from: classes.dex */
public class j {
    public static float a(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    public static int b(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService(m3950("ÿ韌㴦ﾛç韒").intern())).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static int c(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService(m3950("ÿ韌㴦ﾛç韒").intern())).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    public static int d(Activity activity) {
        return b((Context) activity) - a(activity);
    }

    public static int e(Activity activity) {
        return activity.getWindow().findViewById(16908290).getWidth();
    }

    /* renamed from: ٌٌٌٍٍٍٍَُِِّْْْٜٕٕٖٟٜٞٚٛٛٛٞٞ٘ٔٓٓ٘ٝٚٓٛٓٗٗ  reason: not valid java name and contains not printable characters */
    private static int m3949(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2145470732;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍََُُُِِّْٕٜٟٜٟٕٝٝٓٔٚٙٝٙٓٙٓٙٗٓٙٛٓٚٙٝ  reason: not valid java name and contains not printable characters */
    private static String m3950(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 136));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 38821));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 15688));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static int a(Activity activity) {
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        return rect.top;
    }

    public static int b(Activity activity) {
        return (b((Context) activity) - c(activity)) - a(activity);
    }

    public static int c(Activity activity) {
        return activity.getWindow().findViewById(16908290).getHeight();
    }

    public static int a(float f2, Context context) {
        return (int) ((f2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    public static int a(float f2) {
        return a(f2, App.d());
    }

    public static int b(float f2, Context context) {
        return (int) ((f2 / context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
