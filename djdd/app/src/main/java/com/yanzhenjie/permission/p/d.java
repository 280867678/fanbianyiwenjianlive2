package com.yanzhenjie.permission.p;

import a.b.a.l0;
import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;

/* compiled from: Source.java */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: f  reason: collision with root package name */
    private static final int f6221f = 4;

    /* renamed from: g  reason: collision with root package name */
    private static final String f6222g = "checkOpNoThrow";

    /* renamed from: h  reason: collision with root package name */
    private static final String f6223h = "OP_REQUEST_INSTALL_PACKAGES";

    /* renamed from: i  reason: collision with root package name */
    private static final String f6224i = "OP_SYSTEM_ALERT_WINDOW";

    /* renamed from: j  reason: collision with root package name */
    private static final String f6225j = "OP_POST_NOTIFICATION";

    /* renamed from: k  reason: collision with root package name */
    private static final String f6226k = "OP_ACCESS_NOTIFICATIONS";
    private static final String l = "OP_WRITE_SETTINGS";

    /* renamed from: a  reason: collision with root package name */
    private int f6227a;

    /* renamed from: b  reason: collision with root package name */
    private String f6228b;

    /* renamed from: c  reason: collision with root package name */
    private PackageManager f6229c;

    /* renamed from: d  reason: collision with root package name */
    private AppOpsManager f6230d;

    /* renamed from: e  reason: collision with root package name */
    private NotificationManager f6231e;

    @l0(api = 19)
    private AppOpsManager h() {
        if (this.f6230d == null) {
            this.f6230d = (AppOpsManager) f().getSystemService(m5599("峸緕怗ﾐ峩緖").intern());
        }
        return this.f6230d;
    }

    private NotificationManager i() {
        if (this.f6231e == null) {
            this.f6231e = (NotificationManager) f().getSystemService(m5599("峷緊怓ﾖ峿緌怄ﾞ峭緌怈ﾑ").intern());
        }
        return this.f6231e;
    }

    private PackageManager j() {
        if (this.f6229c == null) {
            this.f6229c = f().getPackageManager();
        }
        return this.f6229c;
    }

    private int k() {
        if (this.f6227a < 14) {
            this.f6227a = f().getApplicationInfo().targetSdkVersion;
        }
        return this.f6227a;
    }

    /* renamed from: ًٌٌٌٌٌٍََُُُِّّٜٖٜٕ٘ٝٞٚٝٞٝ٘٘٘ٚٝٛٔٗٞ٘ٝٞٙٗ  reason: not valid java name and contains not printable characters */
    private static int m5598(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-18728429);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٍٍٍُُِِِِْٖٕٜٟٖٙٔٔٗٓٗٓ٘ٚ٘ٛ٘ٗٓ٘ٔٗٙٞٙ  reason: not valid java name and contains not printable characters */
    private static String m5599(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 23705));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 32165));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 24679));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public abstract void a(Intent intent);

    public abstract void a(Intent intent, int i2);

    public final boolean a() {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        Context f2 = f();
        if (k() >= 23) {
            return Settings.canDrawOverlays(f2);
        }
        return b(m5599("峖緵怸ﾬ峀緶怳ﾺ峔緺怦ﾳ峜緷怳ﾠ峎緬怩ﾻ峖緲").intern());
    }

    public abstract boolean a(String str);

    @l0(api = 18)
    public final boolean b() {
        if (Build.VERSION.SDK_INT >= 19) {
            return b(m5599("峖緵怸ﾾ峚緦怢ﾬ峊緺怩ﾰ峍緬怡ﾶ峚緤怳ﾶ峖緫怴").intern());
        }
        String string = Settings.Secure.getString(f().getContentResolver(), m5599("峼緋怆ﾝ峵緀怃ﾠ峷緊怓ﾖ峿緌怄ﾞ峭緌怈ﾑ峆緉怎ﾌ峭緀怉ﾚ峫緖").intern());
        return string != null && string.contains(g());
    }

    public final boolean c() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            return i().areNotificationsEnabled();
        }
        if (i2 >= 19) {
            return b(m5599("峖緵怸ﾯ峖緶怳ﾠ峗緪怳ﾶ峟緬怤ﾾ峍緬怨ﾱ").intern());
        }
        return true;
    }

    public final boolean d() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 23 || i2 < 26) {
            return true;
        }
        if (k() < 26) {
            return b(m5599("峖緵怸ﾭ峜練怲ﾺ峊緱怸ﾶ峗緶怳ﾾ峕緩怸ﾯ峘緦怬ﾾ峞締怴").intern());
        }
        return j().canRequestPackageInstalls();
    }

    public final boolean e() {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        Context f2 = f();
        if (k() >= 23) {
            return Settings.System.canWrite(f2);
        }
        return b(m5599("峖緵怸ﾨ峋緬怳ﾺ峆緶怢ﾫ峍緬怩ﾸ峊").intern());
    }

    public abstract Context f();

    public String g() {
        if (this.f6228b == null) {
            this.f6228b = StubApp.getOrigApplicationContext(f().getApplicationContext()).getPackageName();
        }
        return this.f6228b;
    }

    @l0(api = 19)
    private boolean b(String str) {
        try {
            int intValue = ((Integer) AppOpsManager.class.getMethod(m5599("峺緍怂ﾜ峲緪怗ﾱ島緱怏ﾍ島緒").intern(), Integer.TYPE, Integer.TYPE, String.class).invoke(h(), Integer.valueOf(((Integer) AppOpsManager.class.getDeclaredField(str).get(Integer.class)).intValue()), Integer.valueOf(f().getApplicationInfo().uid), g())).intValue();
            return intValue == 0 || intValue == 4;
        } catch (Throwable unused) {
            return true;
        }
    }
}
