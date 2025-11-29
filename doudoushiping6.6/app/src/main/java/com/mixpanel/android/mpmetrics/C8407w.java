package com.mixpanel.android.mpmetrics;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.mixpanel.android.util.C8435f;
import io.reactivex.annotations.AbstractC17760g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.mixpanel.android.mpmetrics.w */
/* loaded from: classes3.dex */
public class C8407w {

    /* renamed from: h */
    private static C8407w f27154h = null;

    /* renamed from: i */
    private static final Object f27155i = new Object();

    /* renamed from: j */
    private static final String f27156j = "MixpanelAPI.SysInfo";

    /* renamed from: a */
    private final Context f27157a;

    /* renamed from: b */
    private final Boolean f27158b;

    /* renamed from: c */
    private final Boolean f27159c;

    /* renamed from: d */
    private final DisplayMetrics f27160d;

    /* renamed from: e */
    private final String f27161e;

    /* renamed from: f */
    private final Integer f27162f;

    /* renamed from: g */
    private final String f27163g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C8407w m42488a(Context context) {
        synchronized (f27155i) {
            if (f27154h == null) {
                f27154h = new C8407w(context.getApplicationContext());
            }
        }
        return f27154h;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private C8407w(android.content.Context r10) {
        /*
            r9 = this;
            java.lang.String r0 = "System version appeared to support PackageManager.hasSystemFeature, but we were unable to call it."
            java.lang.String r1 = "MixpanelAPI.SysInfo"
            r9.<init>()
            r9.f27157a = r10
            android.content.Context r2 = r9.f27157a
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            r3 = 0
            r4 = 0
            android.content.Context r5 = r9.f27157a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L24
            java.lang.String r5 = r5.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L24
            android.content.pm.PackageInfo r5 = r2.getPackageInfo(r5, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L24
            java.lang.String r6 = r5.versionName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L24
            int r5 = r5.versionCode     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L25
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L25
            goto L2b
        L24:
            r6 = r4
        L25:
            java.lang.String r5 = "System information constructed with a context that apparently doesn't exist."
            com.mixpanel.android.util.C8435f.m42387d(r1, r5)
            r5 = r4
        L2b:
            android.content.pm.ApplicationInfo r7 = r10.getApplicationInfo()
            int r8 = r7.labelRes
            r9.f27161e = r6
            r9.f27162f = r5
            if (r8 != 0) goto L45
            java.lang.CharSequence r10 = r7.nonLocalizedLabel
            if (r10 != 0) goto L3e
            java.lang.String r10 = "Misc"
            goto L49
        L3e:
            java.lang.CharSequence r10 = r7.nonLocalizedLabel
            java.lang.String r10 = r10.toString()
            goto L49
        L45:
            java.lang.String r10 = r10.getString(r8)
        L49:
            r9.f27163g = r10
            java.lang.Class r10 = r2.getClass()
            r5 = 1
            java.lang.String r6 = "hasSystemFeature"
            java.lang.Class[] r7 = new java.lang.Class[r5]     // Catch: java.lang.NoSuchMethodException -> L5d
            java.lang.Class<java.lang.String> r8 = java.lang.String.class
            r7[r3] = r8     // Catch: java.lang.NoSuchMethodException -> L5d
            java.lang.reflect.Method r10 = r10.getMethod(r6, r7)     // Catch: java.lang.NoSuchMethodException -> L5d
            goto L5e
        L5d:
            r10 = r4
        L5e:
            if (r10 == 0) goto L84
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch: java.lang.IllegalAccessException -> L7a java.lang.reflect.InvocationTargetException -> L7f
            java.lang.String r7 = "android.hardware.nfc"
            r6[r3] = r7     // Catch: java.lang.IllegalAccessException -> L7a java.lang.reflect.InvocationTargetException -> L7f
            java.lang.Object r6 = r10.invoke(r2, r6)     // Catch: java.lang.IllegalAccessException -> L7a java.lang.reflect.InvocationTargetException -> L7f
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.lang.IllegalAccessException -> L7a java.lang.reflect.InvocationTargetException -> L7f
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.IllegalAccessException -> L7b java.lang.reflect.InvocationTargetException -> L80
            java.lang.String r7 = "android.hardware.telephony"
            r5[r3] = r7     // Catch: java.lang.IllegalAccessException -> L7b java.lang.reflect.InvocationTargetException -> L80
            java.lang.Object r10 = r10.invoke(r2, r5)     // Catch: java.lang.IllegalAccessException -> L7b java.lang.reflect.InvocationTargetException -> L80
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.IllegalAccessException -> L7b java.lang.reflect.InvocationTargetException -> L80
            r4 = r10
            goto L85
        L7a:
            r6 = r4
        L7b:
            com.mixpanel.android.util.C8435f.m42387d(r1, r0)
            goto L85
        L7f:
            r6 = r4
        L80:
            com.mixpanel.android.util.C8435f.m42387d(r1, r0)
            goto L85
        L84:
            r6 = r4
        L85:
            r9.f27158b = r6
            r9.f27159c = r4
            android.util.DisplayMetrics r10 = new android.util.DisplayMetrics
            r10.<init>()
            r9.f27160d = r10
            android.content.Context r10 = r9.f27157a
            java.lang.String r0 = "window"
            java.lang.Object r10 = r10.getSystemService(r0)
            android.view.WindowManager r10 = (android.view.WindowManager) r10
            android.view.Display r10 = r10.getDefaultDisplay()
            android.util.DisplayMetrics r0 = r9.f27160d
            r10.getMetrics(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mixpanel.android.mpmetrics.C8407w.<init>(android.content.Context):void");
    }

    /* renamed from: a */
    public String m42489a() {
        return this.f27161e;
    }

    /* renamed from: b */
    public Integer m42487b() {
        return this.f27162f;
    }

    /* renamed from: c */
    public String m42485c() {
        return this.f27163g;
    }

    /* renamed from: d */
    public boolean m42484d() {
        return this.f27158b.booleanValue();
    }

    /* renamed from: e */
    public boolean m42483e() {
        return this.f27159c.booleanValue();
    }

    /* renamed from: f */
    public DisplayMetrics m42482f() {
        return this.f27160d;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: b */
    public String m42486b(Context context) {
        int i;
        PackageManager packageManager = context.getPackageManager();
        String packageName = context.getPackageName();
        if (!(packageManager == null || packageName == null)) {
            if (packageManager.checkPermission("android.permission.READ_PHONE_STATE", packageName) != 0) {
                C8435f.m42387d(f27156j, "Permission READ_PHONE_STATE not granted. Property $radio will not be available.");
                return null;
            }
            TelephonyManager telephonyManager = (TelephonyManager) this.f27157a.getSystemService("phone");
            if (telephonyManager != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    i = telephonyManager.getDataNetworkType();
                } else {
                    i = telephonyManager.getNetworkType();
                }
                switch (i) {
                    case 0:
                        return "Unknown";
                    case 1:
                        return "GPRS";
                    case 2:
                        return "EDGE";
                    case 3:
                        return "UMTS";
                    case 4:
                        return "CDMA";
                    case 5:
                        return "EVDO rev. 0";
                    case 6:
                        return "EVDO rev. A";
                    case 7:
                        return "1xRTT";
                    case 8:
                        return "HSDPA";
                    case 9:
                        return "HSUPA";
                    case 10:
                        return "HSPA";
                    case 11:
                        return "iDen";
                    case 12:
                        return "EVDO rev. B";
                    case 13:
                        return "LTE";
                    case 14:
                        return "eHRPD";
                    case 15:
                        return "HSPA+";
                    default:
                        return null;
                }
            }
        }
        return null;
    }

    /* renamed from: g */
    public String m42481g() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f27157a.getSystemService("phone");
        if (telephonyManager != null) {
            return telephonyManager.getNetworkOperatorName();
        }
        return null;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: h */
    public Boolean m42480h() {
        if (this.f27157a.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0) {
            return null;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f27157a.getSystemService("connectivity")).getActiveNetworkInfo();
        boolean z = true;
        if (activeNetworkInfo == null || activeNetworkInfo.getType() != 1 || !activeNetworkInfo.isConnected()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: i */
    public Boolean m42479i() {
        BluetoothAdapter defaultAdapter;
        try {
            if (this.f27157a.getPackageManager().checkPermission("android.permission.BLUETOOTH", this.f27157a.getPackageName()) != 0 || (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) == null) {
                return null;
            }
            return Boolean.valueOf(defaultAdapter.isEnabled());
        } catch (NoClassDefFoundError | SecurityException unused) {
            return null;
        }
    }

    /* renamed from: j */
    public String m42478j() {
        return (Build.VERSION.SDK_INT < 18 || !this.f27157a.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le")) ? this.f27157a.getPackageManager().hasSystemFeature("android.hardware.bluetooth") ? "classic" : AbstractC17760g.f56392a : "ble";
    }
}
