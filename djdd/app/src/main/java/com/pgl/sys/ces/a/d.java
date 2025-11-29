package com.pgl.sys.ces.a;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static int f5531a;

    /* renamed from: b  reason: collision with root package name */
    public static int f5532b;

    /* renamed from: c  reason: collision with root package name */
    public static int f5533c;

    /* renamed from: d  reason: collision with root package name */
    private static int f5534d;

    /* renamed from: e  reason: collision with root package name */
    private static int f5535e;

    /* renamed from: f  reason: collision with root package name */
    private static int f5536f;

    public static String a(Context context) {
        try {
            b(context);
            c(context);
            d(context);
        } catch (Throwable unused) {
        }
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(f5533c);
        String intern = m4593("葄餟댕\uffc1葂").intern();
        sb.append(intern);
        sb.append(f5531a);
        sb.append(m4593("萵").intern());
        sb.append(f5532b);
        sb.append(intern);
        return sb.toString();
    }

    private static void b(Context context) {
        int height;
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService(m4593("葨饊덚ﾛ葰饔").intern())).getDefaultDisplay();
            Point point = new Point();
            if (Build.VERSION.SDK_INT >= 17) {
                defaultDisplay.getRealSize(point);
                f5531a = point.x;
            } else if (Build.VERSION.SDK_INT >= 13) {
                defaultDisplay.getSize(point);
                f5531a = point.x;
            } else {
                f5531a = defaultDisplay.getWidth();
                height = defaultDisplay.getHeight();
                f5532b = height;
            }
            height = point.y;
            f5532b = height;
        } catch (Throwable unused) {
        }
    }

    private static void c(Context context) {
        if (context != null) {
            try {
                new DisplayMetrics();
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                f5534d = (int) displayMetrics.density;
                f5533c = displayMetrics.densityDpi;
            } catch (Throwable unused) {
            }
        }
    }

    private static void d(Context context) {
        try {
            new DisplayMetrics();
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            f5535e = (int) displayMetrics.xdpi;
            f5536f = (int) displayMetrics.ydpi;
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ًًٌٍٍََُُُِّْْٖٖٕٟٕٟٟٟٜ٘ٚٞٚٗٓٝٗٚٝٙٙٛٗٔٙٚ  reason: not valid java name and contains not printable characters */
    private static String m4593(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 33823));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 39203));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 45876));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍٍََََُِّّّْْْٕٕٕٜٟٕٜٕٟٚٗٗٞ٘ٔ٘٘ٙ٘ٚٗ  reason: not valid java name and contains not printable characters */
    private static int m4594(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-26608516);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
