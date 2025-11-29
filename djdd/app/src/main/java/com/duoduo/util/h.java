package com.duoduo.util;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.duoduo.dj.App;
import com.duoduo.util.v0.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Random;

/* compiled from: DeviceUtils.java */
/* loaded from: classes.dex */
public class h {
    public static String BRAND = null;
    public static String CLIENT_NET_IP = null;
    public static float DENSITY = 0.0f;
    public static int DENSITY_DPI = 0;
    public static String DEVICE_ID = null;
    public static int DP_HEIGHT = 0;
    public static int DP_WIDTH = 0;
    public static int HEIGHT = 0;
    public static String MODEL_NAME = null;
    public static String OS_VERSION = null;
    public static int WIDTH = 0;

    /* renamed from: a  reason: collision with root package name */
    private static final String f4819a = "DeviceUtils";

    /* renamed from: b  reason: collision with root package name */
    private static boolean f4820b = false;

    /* renamed from: c  reason: collision with root package name */
    private static final String f4821c = "ThisDeviceID";

    public static void a(Activity activity) {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            WIDTH = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
            HEIGHT = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
            DENSITY = displayMetrics.density;
            DENSITY_DPI = displayMetrics.densityDpi;
            DP_WIDTH = (int) ((WIDTH / DENSITY) + 0.5f);
            DP_HEIGHT = (int) ((HEIGHT / DENSITY) + 0.5f);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        a.a(m3941("ꇩ삘ይﾖꇎ삘ዎﾋꇄ삑የ").intern(), m3941("ꇞ삞ዩﾚꇈ삓ኻﾈꇄ삙ዯﾗꆗ").intern() + WIDTH + m3941("ꆍ삕ዾﾖꇊ삕ዯￅ").intern() + HEIGHT + m3941("ꆍ삙ዾﾑꇞ삔ዯﾆꆗ").intern() + DENSITY + m3941("ꆍ삙ዾﾑꇞ삔ዯﾆꇉ삍ዲￅ").intern() + DENSITY_DPI);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
    public static String b() {
        TelephonyManager telephonyManager = (TelephonyManager) App.d().getSystemService(m3941("ꇝ삕ዴﾑꇈ").intern());
        if (telephonyManager != null) {
            return telephonyManager.getSubscriberId();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.content.Context, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.app.Application, com.duoduo.dj.App] */
    public static String c() {
        if (Build.VERSION.SDK_INT >= 29) {
            return Settings.System.getString(App.d().getContentResolver(), m3941("ꇌ삓ዿﾍꇂ삔ዿﾠꇄ삙").intern());
        }
        if (d0.a((Context) App.d(), m3941("ꇌ삓ዿﾍꇂ삔ዿ\uffd1ꇝ삘ዩﾒꇄ삎የﾖꇂ삓ኵﾭꇨ삼ዟﾠꇽ삵ዔﾱꇨ삢ወﾫꇬ삩ዞ").intern())) {
            return ((TelephonyManager) App.d().getSystemService(m3941("ꇝ삕ዴﾑꇈ").intern())).getDeviceId();
        }
        return null;
    }

    public static boolean d() {
        if (f4820b) {
            return true;
        }
        try {
            e();
            OS_VERSION = Build.VERSION.RELEASE;
            MODEL_NAME = Build.MODEL;
            BRAND = Build.BRAND;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        f4820b = true;
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [android.content.Context, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.app.Application, com.duoduo.dj.App] */
    public static void e() {
        if (k0.e(DEVICE_ID)) {
            try {
                if (d0.a((Context) App.d(), m3941("ꇌ삓ዿﾍꇂ삔ዿ\uffd1ꇝ삘ዩﾒꇄ삎የﾖꇂ삓ኵﾭꇨ삼ዟﾠꇽ삵ዔﾱꇨ삢ወﾫꇬ삩ዞ").intern())) {
                    String deviceId = ((TelephonyManager) App.d().getSystemService(m3941("ꇝ삕ዴﾑꇈ").intern())).getDeviceId();
                    if (deviceId == null || deviceId.matches(m3941("ꇳ삦ካﾢꆇ샙").intern())) {
                        deviceId = l();
                    }
                    DEVICE_ID = deviceId;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (DEVICE_ID == null) {
                DEVICE_ID = a();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
    public static boolean f() {
        TelephonyManager telephonyManager = (TelephonyManager) App.d().getSystemService(m3941("ꇝ삕ዴﾑꇈ").intern());
        if (telephonyManager == null) {
            return false;
        }
        String simOperator = telephonyManager.getSimOperator();
        return m3941("ꆙ샋ካￏꆞ").intern().equals(simOperator) || m3941("ꆙ샋ካￏꆘ").intern().equals(simOperator) || m3941("ꆙ샋ካￎꆜ").intern().equals(simOperator);
    }

    public static boolean g() {
        String lowerCase = Build.BRAND.toLowerCase();
        return lowerCase.contains(m3941("ꇅ삈ዺﾈꇈ삔").intern()) || lowerCase.contains(m3941("ꇅ삒ድﾐꇟ").intern());
    }

    public static boolean h() {
        return Build.BRAND.toLowerCase().contains(m3941("ꇂ삍ያﾐ").intern());
    }

    public static boolean i() {
        return Build.BRAND.toLowerCase().contains(m3941("ꇛ삔ይﾐ").intern());
    }

    public static boolean j() {
        String lowerCase = Build.BRAND.toLowerCase();
        return lowerCase.contains(m3941("ꇕ삔ዺﾐꇀ삔").intern()) || lowerCase.contains(m3941("ꇟ삘ዿﾒꇄ").intern());
    }

    private static String k() {
        Random random = new Random(System.currentTimeMillis());
        StringBuilder sb = new StringBuilder();
        int nextInt = random.nextInt(5);
        if (nextInt == 0) {
            nextInt = 1;
        }
        int i2 = nextInt * 10000;
        sb.append(random.nextInt(i2) + i2);
        int nextInt2 = (random.nextInt(5) + 5) * 100000;
        sb.append(random.nextInt(nextInt2) + nextInt2);
        return sb.toString();
    }

    private static String l() {
        String b2 = f0.b(m3941("ꇹ삕ዲﾌꇩ삘ይﾖꇎ삘ዒﾻ").intern());
        if (b2 != null) {
            return b2;
        }
        String k2 = k();
        a(k2);
        return k2;
    }

    /* renamed from: ًٌٍٍٍٍِِّّٟٟٟٜٟٕٟٖٖٟٟٛٝٙٙٚٚ٘ٝٞٗٚٗٛٞٔٓ٘٘ٙ  reason: not valid java name and contains not printable characters */
    private static String m3941(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 41389));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49405));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4763));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍٍَََُُِِْٖٕٕٜٟٖٕٓٝٙٚٔٓٔٔٙٚٞٚٔٗٓٞٞٞٙ  reason: not valid java name and contains not printable characters */
    private static int m3942(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2022100173;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    private static void a(String str) {
        f0.b(m3941("ꇹ삕ዲﾌꇩ삘ይﾖꇎ삘ዒﾻ").intern(), str);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
    public static String a() {
        return Settings.System.getString(App.d().getContentResolver(), m3941("ꇌ삓ዿﾍꇂ삔ዿﾠꇄ삙").intern());
    }
}
