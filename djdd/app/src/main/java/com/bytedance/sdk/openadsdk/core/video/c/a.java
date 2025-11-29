package com.bytedance.sdk.openadsdk.core.video.c;

import android.os.Build;
import android.view.View;
import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: MediaHelper.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final int f2478a = Build.VERSION.SDK_INT;

    public static int a(long j2, long j3) {
        int i2;
        if (j3 > 0) {
            double d2 = j2;
            Double.isNaN(d2);
            double d3 = j3;
            Double.isNaN(d3);
            i2 = (int) (((d2 * 1.0d) / d3) * 100.0d);
        } else {
            i2 = 0;
        }
        return Math.min(Math.max(0, i2), 100);
    }

    /* renamed from: ٌٌٌََُّّّْٜٖٜٕٜٖٟٖٔٚٓٔٛ٘ٛٞٚٝٙٛٓٚٔٗٔٚٞٙٛٙ  reason: not valid java name and contains not printable characters */
    private static int m1597(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1725247554);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍََُُُُِْْْْٕٟٜٖٟ٘ٗٚٛٓٛٚٙٛٙٗٗٗٔٝٞٗٓٞ  reason: not valid java name and contains not printable characters */
    private static String m1598(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 851));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 250));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 9804));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static String a(long j2) {
        StringBuilder sb = new StringBuilder();
        long j3 = j2 / t.T_MS_MINUTE;
        long j4 = ((j2 % t.T_MS_HOUR) % t.T_MS_MINUTE) / 1000;
        if (j3 >= 10) {
            sb.append(j3);
        } else if (j3 > 0) {
            sb.append(0);
            sb.append(j3);
        } else {
            sb.append(0);
            sb.append(0);
        }
        sb.append(m1598("ͩ").intern());
        if (j4 >= 10) {
            sb.append(j4);
        } else if (j4 > 0) {
            sb.append(0);
            sb.append(j4);
        } else {
            sb.append(0);
            sb.append(0);
        }
        return sb.toString();
    }

    public static void a(View view, boolean z) {
        if (view != null) {
            if (z) {
                view.setSystemUiVisibility(0);
                return;
            }
            int i2 = f2478a;
            if (i2 >= 19) {
                view.setSystemUiVisibility(3846);
            } else if (i2 >= 16) {
                view.setSystemUiVisibility(5);
            } else {
                view.setSystemUiVisibility(1);
            }
        }
    }
}
