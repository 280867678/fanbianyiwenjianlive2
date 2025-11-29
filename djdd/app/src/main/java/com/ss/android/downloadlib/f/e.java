package com.ss.android.downloadlib.f;

import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import com.ss.android.downloadlib.b;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: PermissionUtils.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static Map<String, a> f5736a = Collections.synchronizedMap(new HashMap());

    /* compiled from: PermissionUtils.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًًًٌٌٌٌََََُّّّْْٟٖٜٕٕٛٔ٘ٔٞٓٗٙٗٞٝٗٝٓٚٞ  reason: not valid java name and contains not printable characters */
        private static String m4852(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 47955));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 13438));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 11544));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍٍَََُُُِِِّْٕٟٖٕٖٟٜٓٓٙٙٚٝٞ٘ٛٝٗٓٔٔٗٓ  reason: not valid java name and contains not printable characters */
        private static int m4853(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2097826496;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a();

        void a(String str);
    }

    public static void a(String[] strArr, a aVar) {
        if (strArr != null && strArr.length > 0) {
            String valueOf = String.valueOf(System.currentTimeMillis());
            a(valueOf, aVar);
            TTDelegateActivity.a(valueOf, strArr);
        }
    }

    public static boolean b(String str) {
        return b.r.f().a(b.r.a(), str);
    }

    private static a c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return f5736a.remove(str);
    }

    /* renamed from: ٍَََُُُُِّّّْْٖٜٖٖٖٜٟٖٟٕٜٕٚٚٔٙٚ٘ٝ٘ٗٝٔ٘ٛٗ  reason: not valid java name and contains not printable characters */
    private static int m4850(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 73941389;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ََََُِِِّّّْْْٕٕٜٖٖٖٕٜٕٛٚٝٞٗٚٛٞٗٝٗٚٗٛٛٔٚ  reason: not valid java name and contains not printable characters */
    private static String m4851(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 52044));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 2459));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 14430));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static void a(String str) {
        a c2;
        if (!TextUtils.isEmpty(str) && (c2 = c(str)) != null) {
            c2.a();
        }
    }

    public static void a(String str, String str2) {
        a c2;
        if (!TextUtils.isEmpty(str) && (c2 = c(str)) != null) {
            c2.a(str2);
        }
    }

    private static void a(String str, a aVar) {
        if (!TextUtils.isEmpty(str) && aVar != null) {
            f5736a.put(str, aVar);
        }
    }
}
