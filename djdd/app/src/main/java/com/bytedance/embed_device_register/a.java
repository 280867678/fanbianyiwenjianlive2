package com.bytedance.embed_device_register;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final AtomicBoolean f1227a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    private static String f1228b = "";

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(SharedPreferences sharedPreferences) {
        if (f1227a.compareAndSet(false, true)) {
            String intern = m529("ᮕ\uf284칉ﾛ").intern();
            f1228b = sharedPreferences.getString(intern, "");
            if (TextUtils.isEmpty(f1228b)) {
                f1228b = UUID.randomUUID().toString();
                sharedPreferences.edit().putString(intern, f1228b).apply();
            }
        }
        return f1228b;
    }

    /* renamed from: ًًًٌٍٍَُُِِِّّْْٖٕٖٜٖٟٟٟٕٚٛٗ٘٘ٓٗٙٝٙٔٓٗٔٝ  reason: not valid java name and contains not printable characters */
    private static String m529(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 7158));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 62176));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 52768));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًٌٌٌٌََُِّّٟٜٕٟٕٟٜٕٕٞٚٙٝٗٔٝٚٓٔٞٗٓٞٚٞ  reason: not valid java name and contains not printable characters */
    private static int m530(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-304495405);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
