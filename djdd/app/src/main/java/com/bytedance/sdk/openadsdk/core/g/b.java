package com.bytedance.sdk.openadsdk.core.g;

import a.b.a.g0;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: PermissionActivityCompat.java */
/* loaded from: classes.dex */
public class b {
    public static void a(@g0 Activity activity, @g0 String[] strArr, int i2) {
        if (Build.VERSION.SDK_INT >= 23) {
            activity.requestPermissions(strArr, i2);
        }
    }

    /* renamed from: ٌٌٌٍٍٍَُُُُِِِِِٜٕٕٖٟٖٟٜٚٔٔٛٞٚٗٗٝٔٞٛٙٛٗ٘  reason: not valid java name and contains not printable characters */
    private static int m1359(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1654768067);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًًٌٍََُُُُُِِّّْٕٟٟٖٕٛٔ٘ٓٝٞٗٝٛٗٓٞٙٞٚٝ  reason: not valid java name and contains not printable characters */
    private static String m1360(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 36220));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 11993));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 14959));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static int a(@g0 Context context, @g0 String str) {
        if (str != null) {
            try {
                return context.checkPermission(str, Process.myPid(), Process.myUid());
            } catch (Throwable th) {
                th.printStackTrace();
                return Build.VERSION.SDK_INT >= 23 ? -1 : 0;
            }
        } else {
            throw new IllegalArgumentException(m1360("贌⺼㨝ﾒ贕⺪㨜ﾖ贓⺷㩏ﾖ贏\u2ef9㨁ﾊ贐⺵").intern());
        }
    }
}
