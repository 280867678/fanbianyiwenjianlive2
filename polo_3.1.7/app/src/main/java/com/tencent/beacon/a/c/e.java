package com.tencent.beacon.a.c;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.support.v4.media.session.MediaSessionCompat;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.tencent.beacon.a.e.b;
import com.tencent.beacon.a.e.c;
import com.tencent.beacon.a.e.d;
import com.tencent.beacon.base.net.c.e;
import com.tencent.qmsp.sdk.base.IVendorCallback;
import com.tencent.qmsp.sdk.u.U;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.NetworkInterface;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Locale;

/* compiled from: DeviceInfo.java */
/* loaded from: classes2.dex */
public class e implements e.a {

    /* renamed from: a  reason: collision with root package name */
    public static e f5949a = new e();

    /* renamed from: c  reason: collision with root package name */
    public String f5951c = "";

    /* renamed from: d  reason: collision with root package name */
    public String f5952d = "";

    /* renamed from: e  reason: collision with root package name */
    public String f5953e = "";

    /* renamed from: f  reason: collision with root package name */
    public String f5954f = "";

    /* renamed from: g  reason: collision with root package name */
    public String f5955g = "";

    /* renamed from: h  reason: collision with root package name */
    public String f5956h = "";

    /* renamed from: i  reason: collision with root package name */
    public String f5957i = "";
    public String j = "";
    public String k = "";
    public String l = "";
    public String m = "";

    /* renamed from: b  reason: collision with root package name */
    public final Context f5950b = c.d().c();

    /* compiled from: DeviceInfo.java */
    /* loaded from: classes2.dex */
    public class a implements IVendorCallback {
        public a() {
        }

        @Override // com.tencent.qmsp.sdk.base.IVendorCallback
        public void onResult(boolean z, String str, String str2) {
            c.a("getOAID: isEnable: %s, aaid: %s, oaid: %s", Boolean.valueOf(z), str, str2);
            e.this.m = str2;
        }
    }

    public e() {
        com.tencent.beacon.base.net.c.e.a(this.f5950b, this);
        B();
        A();
    }

    private void A() {
        try {
            U.init_o(this.f5950b, b.a(com.tencent.beacon.c.a.a().a("storageOAID"), true), c.a());
            U.getOAID(new a());
            this.m = U.getOAIDSync(this.f5950b);
        } catch (Throwable th) {
            c.a(th);
        }
    }

    private void B() {
        this.l = C();
    }

    private String C() {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        TelephonyManager telephonyManager;
        String str = "unknown";
        try {
            connectivityManager = (ConnectivityManager) this.f5950b.getSystemService("connectivity");
        } catch (Exception e2) {
            c.a(e2);
        }
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return str;
        }
        if (activeNetworkInfo.getType() != 1) {
            if (activeNetworkInfo.getType() == 0 && (telephonyManager = (TelephonyManager) this.f5950b.getSystemService("phone")) != null) {
                switch (telephonyManager.getNetworkType()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        str = "2G";
                        break;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        str = "3G";
                        break;
                    case 13:
                        str = "4G";
                        break;
                    default:
                        StringBuilder sb = new StringBuilder();
                        sb.append("unknown_");
                        sb.append(telephonyManager.getNetworkType());
                        str = sb.toString();
                        break;
                }
            }
        } else {
            str = "wifi";
        }
        c.a("[DeviceInfo] NetWork Type:" + str, new Object[0]);
        return str;
    }

    public static synchronized e k() {
        e eVar;
        synchronized (e.class) {
            eVar = f5949a;
        }
        return eVar;
    }

    @Override // com.tencent.beacon.base.net.c.e.a
    public void b() {
        B();
    }

    public String c() {
        if (!com.tencent.beacon.c.b.a().g()) {
            c.a("[DeviceInfo] current collect allMacAddress be refused! isCollectMAC: %s", false);
            return this.f5956h;
        } else if (!TextUtils.isEmpty(this.f5956h)) {
            return this.f5956h;
        } else {
            try {
                Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                if (networkInterfaces != null) {
                    StringBuilder sb = new StringBuilder();
                    while (networkInterfaces.hasMoreElements()) {
                        NetworkInterface nextElement = networkInterfaces.nextElement();
                        byte[] hardwareAddress = nextElement.getHardwareAddress();
                        if (!(hardwareAddress == null || hardwareAddress.length == 0)) {
                            sb.append(nextElement.getName());
                            sb.append(":");
                            sb.append((CharSequence) a(hardwareAddress));
                            sb.append(",");
                        }
                    }
                    this.f5956h = sb.toString();
                }
            } catch (Throwable th) {
                c.a(th);
            }
            c.a("[DeviceInfo] Mac Address:" + this.f5956h, new Object[0]);
            return this.f5956h;
        }
    }

    public String d() {
        if (!TextUtils.isEmpty(this.f5951c)) {
            return this.f5951c;
        }
        if (!com.tencent.beacon.c.b.a().d()) {
            c.a("[DeviceInfo] current collect androidId be refused! isAndroidId: %s", false);
            return this.f5951c;
        }
        this.f5951c = Settings.Secure.getString(this.f5950b.getContentResolver(), "android_id");
        String str = this.f5951c;
        if (str != null) {
            this.f5951c = str.toLowerCase();
        } else {
            this.f5951c = "";
        }
        c.d("[DeviceInfo] Android ID:" + this.f5951c, new Object[0]);
        return this.f5951c;
    }

    public int e() {
        BufferedReader bufferedReader;
        Throwable th;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(new String[]{"/system/bin/cat", "/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq"}).getInputStream(), Charset.forName("UTF-8")));
            try {
                String readLine = bufferedReader.readLine();
                int parseInt = readLine != null ? Integer.parseInt(readLine.trim()) / 1000 : 0;
                b.a(bufferedReader);
                return parseInt;
            } catch (Throwable th2) {
                th = th2;
                try {
                    c.a(th);
                    b.a(bufferedReader);
                    return 0;
                } catch (Throwable th3) {
                    b.a(bufferedReader);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
        r0 = r1.substring(r1.indexOf(":") + 1).trim();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String f() {
        /*
            r7 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "/system/bin/cat"
            java.lang.String r2 = "/proc/cpuinfo"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r2 = 0
            r3 = 1
            java.lang.Runtime r4 = java.lang.Runtime.getRuntime()     // Catch: all -> 0x004f
            java.lang.Process r1 = r4.exec(r1)     // Catch: all -> 0x004f
            java.io.InputStream r1 = r1.getInputStream()     // Catch: all -> 0x004f
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: all -> 0x004f
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch: all -> 0x004f
            java.lang.String r6 = "UTF-8"
            java.nio.charset.Charset r6 = java.nio.charset.Charset.forName(r6)     // Catch: all -> 0x004f
            r5.<init>(r1, r6)     // Catch: all -> 0x004f
            r4.<init>(r5)     // Catch: all -> 0x004f
        L_0x0028:
            java.lang.String r1 = r4.readLine()     // Catch: all -> 0x004d
            if (r1 == 0) goto L_0x0045
            java.lang.String r5 = "Processor"
            boolean r5 = r1.contains(r5)     // Catch: all -> 0x004d
            if (r5 == 0) goto L_0x0028
            java.lang.String r5 = ":"
            int r5 = r1.indexOf(r5)     // Catch: all -> 0x004d
            int r5 = r5 + r3
            java.lang.String r1 = r1.substring(r5)     // Catch: all -> 0x004d
            java.lang.String r0 = r1.trim()     // Catch: all -> 0x004d
        L_0x0045:
            java.io.Closeable[] r1 = new java.io.Closeable[r3]
            r1[r2] = r4
            com.tencent.beacon.a.e.b.a(r1)
            goto L_0x005b
        L_0x004d:
            r1 = move-exception
            goto L_0x0051
        L_0x004f:
            r1 = move-exception
            r4 = 0
        L_0x0051:
            com.tencent.beacon.a.e.c.a(r1)     // Catch: all -> 0x005c
            java.io.Closeable[] r1 = new java.io.Closeable[r3]
            r1[r2] = r4
            com.tencent.beacon.a.e.b.a(r1)
        L_0x005b:
            return r0
        L_0x005c:
            r0 = move-exception
            java.io.Closeable[] r1 = new java.io.Closeable[r3]
            r1[r2] = r4
            com.tencent.beacon.a.e.b.a(r1)
            goto L_0x0066
        L_0x0065:
            throw r0
        L_0x0066:
            goto L_0x0065
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.beacon.a.c.e.f():java.lang.String");
    }

    public DisplayMetrics g() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) this.f5950b.getSystemService("window");
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        return displayMetrics;
    }

    public String h() {
        TelephonyManager telephonyManager;
        if (!com.tencent.beacon.c.b.a().f()) {
            c.a("[DeviceInfo] current collect imei be refused! isCollect Imei: %s", false);
            return this.f5953e;
        } else if (this.f5950b == null) {
            c.b("[DeviceInfo] getImei but context is null!", new Object[0]);
            return this.f5953e;
        } else if (!TextUtils.isEmpty(this.f5953e)) {
            return this.f5953e;
        } else {
            if (b.e(this.f5950b) && (telephonyManager = (TelephonyManager) this.f5950b.getSystemService("phone")) != null) {
                try {
                    this.f5953e = telephonyManager.getDeviceId();
                    if (this.f5953e != null) {
                        this.f5953e = this.f5953e.toLowerCase();
                    } else {
                        this.f5953e = "";
                    }
                } catch (Throwable th) {
                    c.d("[DeviceInfo] getDeviceId error!", new Object[0]);
                    c.a(th);
                }
            }
            c.d("[DeviceInfo] IMEI:" + this.f5953e, new Object[0]);
            return this.f5953e;
        }
    }

    public String i() {
        if (!com.tencent.beacon.c.b.a().f()) {
            c.a("[core] current collect imei2 be refused! isCollectImei2: %s", false);
        } else if (Build.VERSION.SDK_INT < 26) {
            return h();
        } else {
            try {
                if (b.e(this.f5950b)) {
                    return ((TelephonyManager) this.f5950b.getSystemService("phone")).getImei(1);
                }
            } catch (Throwable unused) {
                c.b("[core] getImei error!", new Object[0]);
            }
        }
        return "";
    }

    public String j() {
        TelephonyManager telephonyManager;
        if (!com.tencent.beacon.c.b.a().f()) {
            c.a("[DeviceInfo] current collect imei be refused! isCollectImei: %s", false);
            return this.f5954f;
        } else if (this.f5950b == null) {
            c.b("[DeviceInfo] getImsi but context == null!", new Object[0]);
            return this.f5954f;
        } else if (!TextUtils.isEmpty(this.f5954f)) {
            return this.f5954f;
        } else {
            if (b.e(this.f5950b) && (telephonyManager = (TelephonyManager) this.f5950b.getSystemService("phone")) != null) {
                try {
                    this.f5954f = telephonyManager.getSubscriberId();
                    if (this.f5954f != null) {
                        this.f5954f = this.f5954f.toLowerCase();
                    } else {
                        this.f5954f = "";
                    }
                } catch (Throwable th) {
                    c.d("[DeviceInfo] getSubscriberId error!", new Object[0]);
                    c.a(th);
                }
            }
            c.a("[DeviceInfo] imsi:" + this.f5954f, new Object[0]);
            return this.f5954f;
        }
    }

    public boolean l() {
        return d.d();
    }

    public String m() {
        return Locale.getDefault().getLanguage();
    }

    public String n() {
        Enumeration<NetworkInterface> networkInterfaces;
        if (!com.tencent.beacon.c.b.a().g()) {
            c.a("[DeviceInfo] current collect mac be refused! isCollectMAC: %s", false);
            return this.f5955g;
        } else if (!TextUtils.isEmpty(this.f5955g)) {
            return this.f5955g;
        } else {
            try {
                if (Integer.valueOf(Build.VERSION.SDK).intValue() < 23) {
                    WifiManager wifiManager = (WifiManager) this.f5950b.getSystemService("wifi");
                    if (wifiManager != null) {
                        WifiInfo connectionInfo = wifiManager.getConnectionInfo();
                        if (!(this.f5955g == null || connectionInfo == null)) {
                            this.f5955g = connectionInfo.getMacAddress();
                            this.f5955g = this.f5955g.toLowerCase();
                        }
                    }
                } else {
                    String[] strArr = {"/sys/class/net/wlan0/address", "/sys/devices/virtual/net/wlan0/address"};
                    int length = strArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        this.f5955g = b.e(strArr[i2]).trim();
                        if (this.f5955g.length() > 0) {
                            this.f5955g = this.f5955g.toLowerCase();
                            break;
                        }
                        i2++;
                    }
                    if ("".equals(this.f5955g) && (networkInterfaces = NetworkInterface.getNetworkInterfaces()) != null) {
                        while (true) {
                            if (!networkInterfaces.hasMoreElements()) {
                                break;
                            }
                            NetworkInterface nextElement = networkInterfaces.nextElement();
                            byte[] hardwareAddress = nextElement.getHardwareAddress();
                            if (!(!"wlan0".equals(nextElement.getName()) || hardwareAddress == null || hardwareAddress.length == 0)) {
                                this.f5955g = a(hardwareAddress).toString();
                                break;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                c.a(th);
            }
            c.a("[DeviceInfo] Mac Address:" + this.f5955g, new Object[0]);
            return this.f5955g;
        }
    }

    public String o() {
        return Build.MANUFACTURER;
    }

    public String p() {
        String str = "";
        if (!com.tencent.beacon.c.b.a().f()) {
            c.a("[core] current collect meid be refused! isCollectMeid: %s", false);
            return str;
        } else if (Build.VERSION.SDK_INT < 26) {
            return h();
        } else {
            try {
                if (!b.e(this.f5950b)) {
                    return str;
                }
                String meid = ((TelephonyManager) this.f5950b.getSystemService("phone")).getMeid();
                if (meid == null) {
                    return str;
                }
                try {
                    return meid.toLowerCase();
                } catch (Throwable unused) {
                    str = meid;
                    c.b("[core] getImei error!", new Object[0]);
                    return str;
                }
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:42|11|12|49|13|56|14|(3:53|15|16)|22|51|23|59|24|25|31|32) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.io.BufferedReader] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String q() {
        /*
            r10 = this;
            java.lang.String r0 = "getNandInfo error"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r2 = 0
            r3 = 1
            r4 = 0
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: all -> 0x002a, Exception -> 0x002e
            java.io.FileReader r6 = new java.io.FileReader     // Catch: all -> 0x002a, Exception -> 0x002e
            java.io.File r7 = new java.io.File     // Catch: all -> 0x002a, Exception -> 0x002e
            java.lang.String r8 = "/sys/block/mmcblk0/device/type"
            r7.<init>(r8)     // Catch: all -> 0x002a, Exception -> 0x002e
            r6.<init>(r7)     // Catch: all -> 0x002a, Exception -> 0x002e
            r5.<init>(r6)     // Catch: all -> 0x002a, Exception -> 0x002e
            java.lang.String r6 = r5.readLine()     // Catch: Exception -> 0x002f, all -> 0x00d0
            r1.append(r6)     // Catch: Exception -> 0x002f, all -> 0x00d0
            java.io.Closeable[] r6 = new java.io.Closeable[r3]
            r6[r4] = r5
            com.tencent.beacon.a.e.b.a(r6)
            goto L_0x003b
        L_0x002a:
            r0 = move-exception
            r5 = r2
            goto L_0x00d1
        L_0x002e:
            r5 = r2
        L_0x002f:
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch: all -> 0x00d0
            com.tencent.beacon.a.e.c.b(r0, r6)     // Catch: all -> 0x00d0
            java.io.Closeable[] r6 = new java.io.Closeable[r3]
            r6[r4] = r5
            com.tencent.beacon.a.e.b.a(r6)
        L_0x003b:
            java.lang.String r5 = ","
            r1.append(r5)
            java.lang.String r6 = "/sys/block/mmcblk0/device/name"
            java.io.BufferedReader r7 = new java.io.BufferedReader     // Catch: all -> 0x0060, Exception -> 0x0063
            java.io.FileReader r8 = new java.io.FileReader     // Catch: all -> 0x0060, Exception -> 0x0063
            java.io.File r9 = new java.io.File     // Catch: all -> 0x0060, Exception -> 0x0063
            r9.<init>(r6)     // Catch: all -> 0x0060, Exception -> 0x0063
            r8.<init>(r9)     // Catch: all -> 0x0060, Exception -> 0x0063
            r7.<init>(r8)     // Catch: all -> 0x0060, Exception -> 0x0063
            java.lang.String r6 = r7.readLine()     // Catch: Exception -> 0x0064, all -> 0x00c7
            r1.append(r6)     // Catch: Exception -> 0x0064, all -> 0x00c7
            java.io.Closeable[] r6 = new java.io.Closeable[r3]
            r6[r4] = r7
            com.tencent.beacon.a.e.b.a(r6)
            goto L_0x0070
        L_0x0060:
            r0 = move-exception
            r7 = r2
            goto L_0x00c8
        L_0x0063:
            r7 = r2
        L_0x0064:
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch: all -> 0x00c7
            com.tencent.beacon.a.e.c.b(r0, r6)     // Catch: all -> 0x00c7
            java.io.Closeable[] r6 = new java.io.Closeable[r3]
            r6[r4] = r7
            com.tencent.beacon.a.e.b.a(r6)
        L_0x0070:
            r1.append(r5)
            java.lang.String r5 = "/sys/block/mmcblk0/device/cid"
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch: Exception -> 0x0097, all -> 0x00be
            java.io.FileReader r7 = new java.io.FileReader     // Catch: Exception -> 0x0097, all -> 0x00be
            java.io.File r8 = new java.io.File     // Catch: Exception -> 0x0097, all -> 0x00be
            r8.<init>(r5)     // Catch: Exception -> 0x0097, all -> 0x00be
            r7.<init>(r8)     // Catch: Exception -> 0x0097, all -> 0x00be
            r6.<init>(r7)     // Catch: Exception -> 0x0097, all -> 0x00be
            java.lang.String r2 = r6.readLine()     // Catch: all -> 0x0093, Exception -> 0x0096
            r1.append(r2)     // Catch: all -> 0x0093, Exception -> 0x0096
            java.io.Closeable[] r0 = new java.io.Closeable[r3]
            r0[r4] = r6
            com.tencent.beacon.a.e.b.a(r0)
            goto L_0x00a3
        L_0x0093:
            r0 = move-exception
            r2 = r6
            goto L_0x00bf
        L_0x0096:
            r2 = r6
        L_0x0097:
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch: all -> 0x00be
            com.tencent.beacon.a.e.c.b(r0, r5)     // Catch: all -> 0x00be
            java.io.Closeable[] r0 = new java.io.Closeable[r3]
            r0[r4] = r2
            com.tencent.beacon.a.e.b.a(r0)
        L_0x00a3:
            java.lang.String r0 = r1.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "[DeviceInfo] Nand Info:"
            r1.append(r2)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.Object[] r2 = new java.lang.Object[r4]
            com.tencent.beacon.a.e.c.a(r1, r2)
            return r0
        L_0x00be:
            r0 = move-exception
        L_0x00bf:
            java.io.Closeable[] r1 = new java.io.Closeable[r3]
            r1[r4] = r2
            com.tencent.beacon.a.e.b.a(r1)
            throw r0
        L_0x00c7:
            r0 = move-exception
        L_0x00c8:
            java.io.Closeable[] r1 = new java.io.Closeable[r3]
            r1[r4] = r7
            com.tencent.beacon.a.e.b.a(r1)
            throw r0
        L_0x00d0:
            r0 = move-exception
        L_0x00d1:
            java.io.Closeable[] r1 = new java.io.Closeable[r3]
            r1[r4] = r5
            com.tencent.beacon.a.e.b.a(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.beacon.a.c.e.q():java.lang.String");
    }

    public String r() {
        return this.l;
    }

    public String s() {
        return this.m;
    }

    public String t() {
        if (!TextUtils.isEmpty(this.f5952d)) {
            return this.f5952d;
        }
        this.f5952d = "Android " + Build.VERSION.RELEASE + ",level " + Build.VERSION.SDK;
        c.a("[DeviceInfo] os version: %s", this.f5952d);
        return this.f5952d;
    }

    public String u() {
        DisplayMetrics g2 = g();
        if (g2 == null) {
            return "";
        }
        return g2.widthPixels + "*" + g2.heightPixels;
    }

    public String v() {
        ArrayList<String> a2 = b.a(new String[]{"/system/bin/sh", "-c", "getprop ro.build.fingerprint"});
        return (a2 == null || a2.size() <= 0) ? "" : a2.get(0);
    }

    public int w() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) this.f5950b.getSystemService("window");
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            double d2 = displayMetrics.density;
            Double.isNaN(d2);
            if (d2 - 0.75d <= 1.0E-6d) {
                return 120;
            }
            Double.isNaN(d2);
            if (d2 - 1.5d <= 1.0E-6d) {
                return 240;
            }
            Double.isNaN(d2);
            if (d2 - 2.0d <= 1.0E-6d) {
                return MediaSessionCompat.MAX_BITMAP_SIZE_IN_DP;
            }
            Double.isNaN(d2);
            if (d2 - 3.0d <= 1.0E-6d) {
                return 480;
            }
        }
        return 160;
    }

    public String x() {
        Context context = this.f5950b;
        String str = "";
        if (context == null) {
            c.b("[core] getWifiSSID but context == null!", new Object[0]);
            return str;
        }
        try {
            WifiInfo connectionInfo = ((WifiManager) context.getSystemService("wifi")).getConnectionInfo();
            if (connectionInfo.getBSSID() != null) {
                str = connectionInfo.getBSSID();
            }
        } catch (Throwable th) {
            c.a(th);
            c.b("getWifiSSID error!", new Object[0]);
        }
        c.a("[core] Wifi SSID:" + str, new Object[0]);
        return str;
    }

    public String y() {
        WifiInfo connectionInfo;
        if (!com.tencent.beacon.c.b.a().g()) {
            c.a("[DeviceInfo] current collect mac be refused! isCollectMAC: %s", false);
            return this.f5957i;
        } else if (!TextUtils.isEmpty(this.f5957i)) {
            return this.f5957i;
        } else {
            WifiManager wifiManager = (WifiManager) this.f5950b.getSystemService("wifi");
            if (!(wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null)) {
                this.f5957i = connectionInfo.getBSSID();
            }
            c.a("[DeviceInfo] Wifi BSSID:" + this.f5957i, new Object[0]);
            return this.f5957i;
        }
    }

    public String z() {
        WifiInfo connectionInfo;
        if (!com.tencent.beacon.c.b.a().g()) {
            c.a("[DeviceInfo] current collect mac be refused! isCollectMAC: %s", false);
            return this.j;
        } else if (!TextUtils.isEmpty(this.j)) {
            return this.j;
        } else {
            WifiManager wifiManager = (WifiManager) this.f5950b.getApplicationContext().getSystemService("wifi");
            if (!(wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null || connectionInfo.getBSSID() == null)) {
                this.j = connectionInfo.getSSID();
            }
            c.a("[DeviceInfo] Wifi SSID:" + this.j, new Object[0]);
            return this.j;
        }
    }

    private StringBuilder a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        int length = bArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            sb.append(String.format("%02X:", Byte.valueOf(bArr[i2])));
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb;
    }

    public String a(Context context) {
        try {
            if (Integer.parseInt(Build.VERSION.SDK) < 9) {
                c.b("[audit] Api level < 9;return null!", new Object[0]);
                return "";
            }
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            StringBuilder sb = new StringBuilder();
            sb.append("[audit] get app_last_updated_time:");
            sb.append(String.valueOf(packageInfo.lastUpdateTime));
            c.a(sb.toString(), new Object[0]);
            return String.valueOf(packageInfo.lastUpdateTime);
        } catch (PackageManager.NameNotFoundException e2) {
            c.a(e2);
            c.b("[audit] get app_last_updated_time failed!", new Object[0]);
            return "";
        }
    }

    @Override // com.tencent.beacon.base.net.c.e.a
    public void a() {
        B();
    }
}
