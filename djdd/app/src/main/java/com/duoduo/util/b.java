package com.duoduo.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.duoduo.dj.App;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.util.List;

/* compiled from: AppInfo.java */
/* loaded from: classes.dex */
public final class b {
    public static final String APP_NAME = "DJDD";
    public static boolean BUILD_IN;
    public static String CLIENT_AREA;
    public static String CLIENT_IP;
    public static boolean COVER_INSTALL;
    public static boolean HAS_COPYRIGHT;
    public static String INSTALL_SOURCE;
    public static int INSTALL_VERSION_CODE;
    public static int INTERNAL_VERSION;
    public static boolean IS_DEBUG;
    public static boolean IS_FORGROUND;
    public static boolean IS_FORMAL;
    public static int START_TIMES;
    public static String UMENG_CHANNEL;
    public static int VERSION_CODE;
    public static String VERSION_NAME;
    public static String VERSION_RELEASE;

    /* renamed from: a  reason: collision with root package name */
    private static boolean f4785a;
    public static long START_TIME = System.currentTimeMillis();
    public static String SVN_INFO = "";
    public static String PACK_TIME = "";
    public static int USER_SEX = 0;

    private b() {
    }

    private static int a() {
        return f0.a(m3893("ᔿዏ䃀ﾊᔿዚ䃭ﾠᔿዚ䃧").intern(), 0);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
    private static int b() {
        Context origApplicationContext = StubApp.getOrigApplicationContext(App.e().getApplicationContext());
        try {
            return origApplicationContext.getPackageManager().getPackageInfo(origApplicationContext.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
    private static String c() {
        Context origApplicationContext = StubApp.getOrigApplicationContext(App.e().getApplicationContext());
        try {
            return origApplicationContext.getPackageManager().getPackageInfo(origApplicationContext.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return m3893("ᕼኑ䂯\uffd1ᕼኑ䂯").intern();
        }
    }

    public static void d() {
        VERSION_CODE = b();
        VERSION_NAME = c();
        g();
        BUILD_IN = f();
        HAS_COPYRIGHT = true;
        CLIENT_IP = "";
        CLIENT_AREA = "";
        IS_FORGROUND = true;
        VERSION_RELEASE = Build.VERSION.RELEASE;
        USER_SEX = a();
        String intern = m3893("ᔊዖ䃭ﾌᔸዶ䃱ﾌᔸዞ䃳ﾓᔚዚ䃭ﾌᔥዐ䃱").intern();
        INSTALL_VERSION_CODE = f0.a(intern, 0);
        if (INSTALL_VERSION_CODE == 0) {
            int i2 = VERSION_CODE;
            INSTALL_VERSION_CODE = i2;
            f0.b(intern, i2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
    private static void e() {
        Context origApplicationContext = StubApp.getOrigApplicationContext(App.e().getApplicationContext());
        String packageName = origApplicationContext.getPackageName();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) origApplicationContext.getSystemService(m3893("ᔭዜ䃫ﾖᔺዖ䃫ﾆ").intern())).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            u.a(false);
            return;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.processName.equals(packageName)) {
                boolean z = true;
                if (!f4785a && runningAppProcessInfo.importance != 100) {
                    z = false;
                }
                if (v.lockScreenVisible) {
                    z = false;
                }
                if (IS_FORGROUND != z) {
                    IS_FORGROUND = z;
                    return;
                }
                return;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
    private static boolean f() {
        PackageInfo packageInfo;
        Context origApplicationContext = StubApp.getOrigApplicationContext(App.e().getApplicationContext());
        try {
            packageInfo = origApplicationContext.getPackageManager().getPackageInfo(origApplicationContext.getPackageName(), 0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if ((packageInfo.applicationInfo.flags & 1) == 0) {
            if ((packageInfo.applicationInfo.flags & e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE) == 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
    private static void g() {
        String intern;
        Context origApplicationContext = StubApp.getOrigApplicationContext(App.e().getApplicationContext());
        boolean z = false;
        try {
            ApplicationInfo applicationInfo = origApplicationContext.getPackageManager().getApplicationInfo(origApplicationContext.getPackageName(), e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE);
            if (applicationInfo != null) {
                UMENG_CHANNEL = applicationInfo.metaData.getString(m3893("ᔙዲ䃚ﾱᔋዠ䃜ﾷᔍዱ䃑ﾺᔀ").intern());
                if (UMENG_CHANNEL == null) {
                    UMENG_CHANNEL = applicationInfo.metaData.getInt(intern, -1) + "";
                }
            }
            if ((applicationInfo.flags & 2) != 0) {
                z = true;
            }
            IS_DEBUG = z;
            StringBuilder sb = new StringBuilder();
            sb.append(UMENG_CHANNEL);
            String intern2 = m3893("ᔓ").intern();
            sb.append(intern2);
            INSTALL_SOURCE = sb.toString();
            String string = applicationInfo.metaData.getString(m3893("ᔿው䃼").intern());
            if (!TextUtils.isEmpty(string)) {
                INSTALL_SOURCE += VERSION_NAME + intern2 + string;
            } else {
                INSTALL_SOURCE += VERSION_NAME;
            }
            INSTALL_SOURCE += m3893("ᕢዞ䃯ﾔ").intern();
            INTERNAL_VERSION = applicationInfo.metaData.getInt(m3893("ᔥዑ䃫ﾚᔾዑ䃾ﾓᔺዚ䃭").intern());
            IS_FORMAL = applicationInfo.metaData.getBoolean(m3893("ᔪዐ䃭ﾒᔭዓ䃯ﾞᔯዔ䃾ﾘᔩ").intern());
            SVN_INFO = applicationInfo.metaData.getString(m3893("ᔿዉ䃱ﾖᔢዙ䃰").intern());
            PACK_TIME = applicationInfo.metaData.getString(m3893("ᔼዞ䃼ﾔᔸዖ䃲ﾚ").intern());
        } catch (PackageManager.NameNotFoundException unused) {
            u.a(false);
        }
    }

    /* renamed from: ٌٍََََِِّْْْٖٖٖٕٜٜٕٟٕٖٜٚٝٔٔٚٚٚٚٓٞٗٗٛٝٙٚ٘  reason: not valid java name and contains not printable characters */
    private static String m3893(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 5452));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 4799));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 16543));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍّّّّْٕٕٕٟٕٕٕٕٟٜٞٞٗٛ٘ٓٓٗٞٝٛٙ٘ٙٚٙٙٝٞٓ  reason: not valid java name and contains not printable characters */
    private static int m3894(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 425844808;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static void a(int i2) {
        USER_SEX = i2;
        f0.b(m3893("ᔿዏ䃀ﾊᔿዚ䃭ﾠᔿዚ䃧").intern(), i2);
    }

    public static void a(Activity activity, boolean z) {
        f4785a = z;
        e();
    }
}
