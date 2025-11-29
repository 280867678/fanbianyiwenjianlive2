package com.ss.android.socialbase.appdownloader;

import android.content.Context;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: ResourceUtils.java */
/* loaded from: classes.dex */
public class k {
    public static int a(Context context, String str) {
        try {
            return context.getResources().getIdentifier(str, m4958("⤰\ueb48燣ﾐ⤩\ueb5d").intern(), context.getPackageName());
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static int b(Context context, String str) {
        try {
            return context.getResources().getIdentifier(str, m4958("⤯\ueb5d燨ﾖ⤲\ueb4e").intern(), context.getPackageName());
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static int c(Context context, String str) {
        try {
            return context.getResources().getIdentifier(str, m4958("⤯\ueb5d燣ﾓ⤹").intern(), context.getPackageName());
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static int d(Context context, String str) {
        try {
            return context.getResources().getIdentifier(str, m4958("⤵\ueb4d").intern(), context.getPackageName());
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static int e(Context context, String str) {
        try {
            return context.getResources().getIdentifier(str, m4958("⤿\ueb46燶ﾐ⤮").intern(), context.getPackageName());
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* renamed from: ٌٍٍُُِِِّٕٜٜٖٕٖٖٟٟٜٗٗٓٞٛٛٝٙٙٔٞٔٙٛٙٞٗٙ٘ٚٝ  reason: not valid java name and contains not printable characters */
    private static String m4958(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 10588));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 60201));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 29082));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍٍٍَُُِِّّّّّْٟٖٜٟٖٗ٘ٙٗٓٚٝٛٔٔٞٔٞٓٙٞ  reason: not valid java name and contains not printable characters */
    private static int m4959(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1733239506);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static int a(Context context, String str, String str2) {
        try {
            return context.getResources().getIdentifier(str, m4958("⤸\ueb5b燻ﾈ⤽\ueb4b燶ﾚ").intern(), str2);
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static int b(Context context, String str, String str2) {
        try {
            return context.getResources().getIdentifier(str, m4958("⤽\ueb5d燮ﾍ").intern(), str2);
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }
}
