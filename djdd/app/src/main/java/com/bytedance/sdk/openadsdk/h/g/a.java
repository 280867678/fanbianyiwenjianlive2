package com.bytedance.sdk.openadsdk.h.g;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;

/* compiled from: FileHelper.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    static Context f3296a;

    public static void a(Context context) {
        if (context != null) {
            f3296a = context;
            return;
        }
        throw new NullPointerException();
    }

    public static File b(Context context) {
        File externalCacheDir = context.getExternalCacheDir();
        return externalCacheDir == null ? context.getCacheDir() : externalCacheDir;
    }

    public static boolean c() {
        try {
            String externalStorageState = Environment.getExternalStorageState();
            if (!m2234("䊾툨䡇ﾑ䊧툢䡖").intern().equals(externalStorageState)) {
                if (!m2234("䊾툨䡇ﾑ䊧툢䡖ﾠ䊡툨").intern().equals(externalStorageState)) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return c.a().b();
        }
    }

    public static boolean d() {
        try {
            return m2234("䊾툨䡇ﾑ䊧툢䡖").intern().equals(Environment.getExternalStorageState());
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: ًٍٍٍَََُِِِّّْٕٕٕٟٕٕٖٟٚٗٝ٘ٚٓٓٚٓٚٝٗٗٞٚ٘ٚٓ  reason: not valid java name and contains not printable characters */
    private static int m2233(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1167136877;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٌٌٍَََِِِّّّْْٜٟٟٖٜٝ٘ٙٔ٘ٚٚٗٗٗٚٗٓٝٞ٘ٓ  reason: not valid java name and contains not printable characters */
    private static String m2234(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 17107));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 53831));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 18482));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Deprecated
    public static File a() {
        return b(f3296a);
    }

    public static File b() {
        if (!c() || !d()) {
            return null;
        }
        File file = new File(a(), m2234("䊥툮䡖ﾚ䊼").intern());
        a(file);
        return file;
    }

    public static File a(File file, String str) {
        if (!c() || !d() || TextUtils.isEmpty(str)) {
            return null;
        }
        if (file == null) {
            file = a();
        }
        File file2 = new File(file, str);
        a(file2);
        return file2;
    }

    public static void a(File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
    }
}
