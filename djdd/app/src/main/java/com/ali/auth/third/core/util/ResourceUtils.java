package com.ali.auth.third.core.util;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.trace.SDKLogger;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class ResourceUtils {
    public static final String TAG = "ResourceUtils";

    public static float getDimen(Context context, String str) {
        Resources resources = KernelContext.resources;
        String intern = m226("〰\u089e碑ﾚ〺").intern();
        if (resources == null) {
            resources = context.getResources();
        }
        return resources.getDimension(getIdentifier(context, intern, str));
    }

    public static int getIdentifier(Context context, String str, String str2) {
        String packageName = !TextUtils.isEmpty(KernelContext.packageName) ? KernelContext.packageName : context.getPackageName();
        SDKLogger.i(m226("〦\u0892突ﾐ〡\u0885海ﾚ〧").intern(), m226("〦\u0892突ﾐ〡\u0885海ﾚ〧\u08d7福\uffdf").intern() + KernelContext.resources + m226("ぴ\u0887漢ﾜ〿\u0896敏ﾚ〚\u0896碑ﾚぴ\u08ca暴").intern() + KernelContext.packageName);
        Resources resources = KernelContext.resources;
        return resources != null ? resources.getIdentifier(str2, str, packageName) : context.getResources().getIdentifier(str2, str, packageName);
    }

    public static int getIdentifier(String str, String str2) {
        return getIdentifier(KernelContext.getApplicationContext(), str, str2);
    }

    public static int getRDrawable(Context context, String str) {
        return getIdentifier(context, m226("〰\u0885漢ﾈ〵\u0895琢ﾚ").intern(), str);
    }

    public static int getRId(Context context, String str) {
        return getIdentifier(context, m226("〽\u0893").intern(), str);
    }

    public static int getRLayout(Context context, String str) {
        return getIdentifier(context, m226("〸\u0896著ﾐ〡\u0883").intern(), str);
    }

    public static int getRLayout(String str) {
        return getIdentifier(KernelContext.getApplicationContext(), m226("〸\u0896著ﾐ〡\u0883").intern(), str);
    }

    public static String getString(Context context, String str) {
        Resources resources = KernelContext.resources;
        String intern = m226("〧\u0883穀ﾖ〺\u0890").intern();
        if (resources == null) {
            resources = context.getResources();
        }
        return resources.getString(getIdentifier(context, intern, str));
    }

    public static String getString(String str) {
        return getString(KernelContext.getApplicationContext(), str);
    }

    /* renamed from: ًٌٍٍٍَّْْْْٟٜٕٖٜٖٕٔٛ٘ٙٚ٘ٗٝٛٛٗٛٙٙٗ٘ٗٙٚٔٔ٘  reason: not valid java name and contains not printable characters */
    private static String m226(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 12372));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 2295));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 64038));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٍَََََُُِِّْٟٟٕٖٖٜٕٛٝٔٞٔٓٗٓٔٙٛٚٙٚٞٞٓ  reason: not valid java name and contains not printable characters */
    private static int m227(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1220211958;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
