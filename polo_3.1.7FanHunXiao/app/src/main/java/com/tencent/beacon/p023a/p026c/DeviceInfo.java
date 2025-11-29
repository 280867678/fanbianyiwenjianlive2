package com.tencent.beacon.p023a.p026c;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.support.p001v4.media.session.MediaSessionCompat;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.tencent.beacon.base.net.p033c.NetworkStateReceiver;
import com.tencent.beacon.p023a.p028e.CoreUtils;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.beacon.p023a.p028e.RootUtil;
import com.tencent.beacon.p034c.BeaconStrategy;
import com.tencent.beacon.p034c.DefaultStrategy;
import com.tencent.qmsp.sdk.base.IVendorCallback;
import com.tencent.qmsp.sdk.p057u.C3633U;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.NetworkInterface;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Locale;

/* renamed from: com.tencent.beacon.a.c.e */
/* loaded from: classes2.dex */
public class DeviceInfo implements NetworkStateReceiver.AbstractC3291a {

    /* renamed from: a */
    public static DeviceInfo f9853a = new DeviceInfo();

    /* renamed from: c */
    public String f9855c = "";

    /* renamed from: d */
    public String f9856d = "";

    /* renamed from: e */
    public String f9857e = "";

    /* renamed from: f */
    public String f9858f = "";

    /* renamed from: g */
    public String f9859g = "";

    /* renamed from: h */
    public String f9860h = "";

    /* renamed from: i */
    public String f9861i = "";

    /* renamed from: j */
    public String f9862j = "";

    /* renamed from: k */
    public String f9863k = "";

    /* renamed from: l */
    public String f9864l = "";

    /* renamed from: m */
    public String f9865m = "";

    /* renamed from: b */
    public final Context f9854b = BeaconInfo.m13006d().m13008c();

    /* compiled from: DeviceInfo.java */
    /* renamed from: com.tencent.beacon.a.c.e$a */
    /* loaded from: classes2.dex */
    public class C3269a implements IVendorCallback {
        public C3269a() {
        }

        @Override // com.tencent.qmsp.sdk.base.IVendorCallback
        public void onResult(boolean z, String str, String str2) {
            ELog.m12909a("getOAID: isEnable: %s, aaid: %s, oaid: %s", Boolean.valueOf(z), str, str2);
            DeviceInfo.this.f9865m = str2;
        }
    }

    public DeviceInfo() {
        NetworkStateReceiver.m12770a(this.f9854b, this);
        m12997B();
        m12998A();
    }

    /* renamed from: A */
    private void m12998A() {
        try {
            C3633U.init_o(this.f9854b, CoreUtils.m12930a(BeaconStrategy.m12751a().mo12729a("storageOAID"), true), ELog.m12912a());
            C3633U.getOAID(new C3269a());
            this.f9865m = C3633U.getOAIDSync(this.f9854b);
        } catch (Throwable th) {
            ELog.m12908a(th);
        }
    }

    /* renamed from: B */
    private void m12997B() {
        this.f9864l = m12996C();
    }

    /* renamed from: C */
    private String m12996C() {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        TelephonyManager telephonyManager;
        String str = "unknown";
        try {
            connectivityManager = (ConnectivityManager) this.f9854b.getSystemService("connectivity");
        } catch (Exception e) {
            ELog.m12908a(e);
        }
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return str;
        }
        if (activeNetworkInfo.getType() != 1) {
            if (activeNetworkInfo.getType() == 0 && (telephonyManager = (TelephonyManager) this.f9854b.getSystemService("phone")) != null) {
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
        ELog.m12909a("[DeviceInfo] NetWork Type:" + str, new Object[0]);
        return str;
    }

    /* renamed from: k */
    public static synchronized DeviceInfo m12984k() {
        DeviceInfo eVar;
        synchronized (DeviceInfo.class) {
            eVar = f9853a;
        }
        return eVar;
    }

    @Override // com.tencent.beacon.base.net.p033c.NetworkStateReceiver.AbstractC3291a
    /* renamed from: b */
    public void mo12524b() {
        m12997B();
    }

    /* renamed from: c */
    public String m12992c() {
        if (!DefaultStrategy.m12744a().m12732g()) {
            ELog.m12909a("[DeviceInfo] current collect allMacAddress be refused! isCollectMAC: %s", false);
            return this.f9860h;
        } else if (!TextUtils.isEmpty(this.f9860h)) {
            return this.f9860h;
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
                            sb.append((CharSequence) m12993a(hardwareAddress));
                            sb.append(",");
                        }
                    }
                    this.f9860h = sb.toString();
                }
            } catch (Throwable th) {
                ELog.m12908a(th);
            }
            ELog.m12909a("[DeviceInfo] Mac Address:" + this.f9860h, new Object[0]);
            return this.f9860h;
        }
    }

    /* renamed from: d */
    public String m12991d() {
        if (!TextUtils.isEmpty(this.f9855c)) {
            return this.f9855c;
        }
        if (!DefaultStrategy.m12744a().m12735d()) {
            ELog.m12909a("[DeviceInfo] current collect androidId be refused! isAndroidId: %s", false);
            return this.f9855c;
        }
        this.f9855c = Settings.Secure.getString(this.f9854b.getContentResolver(), "android_id");
        String str = this.f9855c;
        if (str != null) {
            this.f9855c = str.toLowerCase();
        } else {
            this.f9855c = "";
        }
        ELog.m12899d("[DeviceInfo] Android ID:" + this.f9855c, new Object[0]);
        return this.f9855c;
    }

    /* renamed from: e */
    public int m12990e() {
        BufferedReader bufferedReader;
        Throwable th;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(new String[]{"/system/bin/cat", "/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq"}).getInputStream(), Charset.forName("UTF-8")));
            try {
                String readLine = bufferedReader.readLine();
                int parseInt = readLine != null ? Integer.parseInt(readLine.trim()) / 1000 : 0;
                CoreUtils.m12923a(bufferedReader);
                return parseInt;
            } catch (Throwable th2) {
                th = th2;
                try {
                    ELog.m12908a(th);
                    CoreUtils.m12923a(bufferedReader);
                    return 0;
                } catch (Throwable th3) {
                    CoreUtils.m12923a(bufferedReader);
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
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m12989f() {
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
            com.tencent.beacon.p023a.p028e.CoreUtils.m12923a(r1)
            goto L_0x005b
        L_0x004d:
            r1 = move-exception
            goto L_0x0051
        L_0x004f:
            r1 = move-exception
            r4 = 0
        L_0x0051:
            com.tencent.beacon.p023a.p028e.ELog.m12908a(r1)     // Catch: all -> 0x005c
            java.io.Closeable[] r1 = new java.io.Closeable[r3]
            r1[r2] = r4
            com.tencent.beacon.p023a.p028e.CoreUtils.m12923a(r1)
        L_0x005b:
            return r0
        L_0x005c:
            r0 = move-exception
            java.io.Closeable[] r1 = new java.io.Closeable[r3]
            r1[r2] = r4
            com.tencent.beacon.p023a.p028e.CoreUtils.m12923a(r1)
            goto L_0x0066
        L_0x0065:
            throw r0
        L_0x0066:
            goto L_0x0065
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.beacon.p023a.p026c.DeviceInfo.m12989f():java.lang.String");
    }

    /* renamed from: g */
    public DisplayMetrics m12988g() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) this.f9854b.getSystemService("window");
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        return displayMetrics;
    }

    /* renamed from: h */
    public String m12987h() {
        TelephonyManager telephonyManager;
        if (!DefaultStrategy.m12744a().m12733f()) {
            ELog.m12909a("[DeviceInfo] current collect imei be refused! isCollect Imei: %s", false);
            return this.f9857e;
        } else if (this.f9854b == null) {
            ELog.m12904b("[DeviceInfo] getImei but context is null!", new Object[0]);
            return this.f9857e;
        } else if (!TextUtils.isEmpty(this.f9857e)) {
            return this.f9857e;
        } else {
            if (AppInfo.m13021e(this.f9854b) && (telephonyManager = (TelephonyManager) this.f9854b.getSystemService("phone")) != null) {
                try {
                    this.f9857e = telephonyManager.getDeviceId();
                    if (this.f9857e != null) {
                        this.f9857e = this.f9857e.toLowerCase();
                    } else {
                        this.f9857e = "";
                    }
                } catch (Throwable th) {
                    ELog.m12899d("[DeviceInfo] getDeviceId error!", new Object[0]);
                    ELog.m12908a(th);
                }
            }
            ELog.m12899d("[DeviceInfo] IMEI:" + this.f9857e, new Object[0]);
            return this.f9857e;
        }
    }

    /* renamed from: i */
    public String m12986i() {
        if (!DefaultStrategy.m12744a().m12733f()) {
            ELog.m12909a("[core] current collect imei2 be refused! isCollectImei2: %s", false);
        } else if (Build.VERSION.SDK_INT < 26) {
            return m12987h();
        } else {
            try {
                if (AppInfo.m13021e(this.f9854b)) {
                    return ((TelephonyManager) this.f9854b.getSystemService("phone")).getImei(1);
                }
            } catch (Throwable unused) {
                ELog.m12904b("[core] getImei error!", new Object[0]);
            }
        }
        return "";
    }

    /* renamed from: j */
    public String m12985j() {
        TelephonyManager telephonyManager;
        if (!DefaultStrategy.m12744a().m12733f()) {
            ELog.m12909a("[DeviceInfo] current collect imei be refused! isCollectImei: %s", false);
            return this.f9858f;
        } else if (this.f9854b == null) {
            ELog.m12904b("[DeviceInfo] getImsi but context == null!", new Object[0]);
            return this.f9858f;
        } else if (!TextUtils.isEmpty(this.f9858f)) {
            return this.f9858f;
        } else {
            if (AppInfo.m13021e(this.f9854b) && (telephonyManager = (TelephonyManager) this.f9854b.getSystemService("phone")) != null) {
                try {
                    this.f9858f = telephonyManager.getSubscriberId();
                    if (this.f9858f != null) {
                        this.f9858f = this.f9858f.toLowerCase();
                    } else {
                        this.f9858f = "";
                    }
                } catch (Throwable th) {
                    ELog.m12899d("[DeviceInfo] getSubscriberId error!", new Object[0]);
                    ELog.m12908a(th);
                }
            }
            ELog.m12909a("[DeviceInfo] imsi:" + this.f9858f, new Object[0]);
            return this.f9858f;
        }
    }

    /* renamed from: l */
    public boolean m12983l() {
        return RootUtil.m12893d();
    }

    /* renamed from: m */
    public String m12982m() {
        return Locale.getDefault().getLanguage();
    }

    /* renamed from: n */
    public String m12981n() {
        Enumeration<NetworkInterface> networkInterfaces;
        if (!DefaultStrategy.m12744a().m12732g()) {
            ELog.m12909a("[DeviceInfo] current collect mac be refused! isCollectMAC: %s", false);
            return this.f9859g;
        } else if (!TextUtils.isEmpty(this.f9859g)) {
            return this.f9859g;
        } else {
            try {
                if (Integer.valueOf(Build.VERSION.SDK).intValue() < 23) {
                    WifiManager wifiManager = (WifiManager) this.f9854b.getSystemService("wifi");
                    if (wifiManager != null) {
                        WifiInfo connectionInfo = wifiManager.getConnectionInfo();
                        if (!(this.f9859g == null || connectionInfo == null)) {
                            this.f9859g = connectionInfo.getMacAddress();
                            this.f9859g = this.f9859g.toLowerCase();
                        }
                    }
                } else {
                    String[] strArr = {"/sys/class/net/wlan0/address", "/sys/devices/virtual/net/wlan0/address"};
                    int length = strArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        this.f9859g = CoreUtils.m12913e(strArr[i]).trim();
                        if (this.f9859g.length() > 0) {
                            this.f9859g = this.f9859g.toLowerCase();
                            break;
                        }
                        i++;
                    }
                    if ("".equals(this.f9859g) && (networkInterfaces = NetworkInterface.getNetworkInterfaces()) != null) {
                        while (true) {
                            if (!networkInterfaces.hasMoreElements()) {
                                break;
                            }
                            NetworkInterface nextElement = networkInterfaces.nextElement();
                            byte[] hardwareAddress = nextElement.getHardwareAddress();
                            if (!(!"wlan0".equals(nextElement.getName()) || hardwareAddress == null || hardwareAddress.length == 0)) {
                                this.f9859g = m12993a(hardwareAddress).toString();
                                break;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                ELog.m12908a(th);
            }
            ELog.m12909a("[DeviceInfo] Mac Address:" + this.f9859g, new Object[0]);
            return this.f9859g;
        }
    }

    /* renamed from: o */
    public String m12980o() {
        return Build.MANUFACTURER;
    }

    /* renamed from: p */
    public String m12979p() {
        String str = "";
        if (!DefaultStrategy.m12744a().m12733f()) {
            ELog.m12909a("[core] current collect meid be refused! isCollectMeid: %s", false);
            return str;
        } else if (Build.VERSION.SDK_INT < 26) {
            return m12987h();
        } else {
            try {
                if (!AppInfo.m13021e(this.f9854b)) {
                    return str;
                }
                String meid = ((TelephonyManager) this.f9854b.getSystemService("phone")).getMeid();
                if (meid == null) {
                    return str;
                }
                try {
                    return meid.toLowerCase();
                } catch (Throwable unused) {
                    str = meid;
                    ELog.m12904b("[core] getImei error!", new Object[0]);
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
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m12978q() {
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
            com.tencent.beacon.p023a.p028e.CoreUtils.m12923a(r6)
            goto L_0x003b
        L_0x002a:
            r0 = move-exception
            r5 = r2
            goto L_0x00d1
        L_0x002e:
            r5 = r2
        L_0x002f:
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch: all -> 0x00d0
            com.tencent.beacon.p023a.p028e.ELog.m12904b(r0, r6)     // Catch: all -> 0x00d0
            java.io.Closeable[] r6 = new java.io.Closeable[r3]
            r6[r4] = r5
            com.tencent.beacon.p023a.p028e.CoreUtils.m12923a(r6)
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
            com.tencent.beacon.p023a.p028e.CoreUtils.m12923a(r6)
            goto L_0x0070
        L_0x0060:
            r0 = move-exception
            r7 = r2
            goto L_0x00c8
        L_0x0063:
            r7 = r2
        L_0x0064:
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch: all -> 0x00c7
            com.tencent.beacon.p023a.p028e.ELog.m12904b(r0, r6)     // Catch: all -> 0x00c7
            java.io.Closeable[] r6 = new java.io.Closeable[r3]
            r6[r4] = r7
            com.tencent.beacon.p023a.p028e.CoreUtils.m12923a(r6)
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
            com.tencent.beacon.p023a.p028e.CoreUtils.m12923a(r0)
            goto L_0x00a3
        L_0x0093:
            r0 = move-exception
            r2 = r6
            goto L_0x00bf
        L_0x0096:
            r2 = r6
        L_0x0097:
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch: all -> 0x00be
            com.tencent.beacon.p023a.p028e.ELog.m12904b(r0, r5)     // Catch: all -> 0x00be
            java.io.Closeable[] r0 = new java.io.Closeable[r3]
            r0[r4] = r2
            com.tencent.beacon.p023a.p028e.CoreUtils.m12923a(r0)
        L_0x00a3:
            java.lang.String r0 = r1.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "[DeviceInfo] Nand Info:"
            r1.append(r2)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.Object[] r2 = new java.lang.Object[r4]
            com.tencent.beacon.p023a.p028e.ELog.m12909a(r1, r2)
            return r0
        L_0x00be:
            r0 = move-exception
        L_0x00bf:
            java.io.Closeable[] r1 = new java.io.Closeable[r3]
            r1[r4] = r2
            com.tencent.beacon.p023a.p028e.CoreUtils.m12923a(r1)
            throw r0
        L_0x00c7:
            r0 = move-exception
        L_0x00c8:
            java.io.Closeable[] r1 = new java.io.Closeable[r3]
            r1[r4] = r7
            com.tencent.beacon.p023a.p028e.CoreUtils.m12923a(r1)
            throw r0
        L_0x00d0:
            r0 = move-exception
        L_0x00d1:
            java.io.Closeable[] r1 = new java.io.Closeable[r3]
            r1[r4] = r5
            com.tencent.beacon.p023a.p028e.CoreUtils.m12923a(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.beacon.p023a.p026c.DeviceInfo.m12978q():java.lang.String");
    }

    /* renamed from: r */
    public String m12977r() {
        return this.f9864l;
    }

    /* renamed from: s */
    public String m12976s() {
        return this.f9865m;
    }

    /* renamed from: t */
    public String m12975t() {
        if (!TextUtils.isEmpty(this.f9856d)) {
            return this.f9856d;
        }
        this.f9856d = "Android " + Build.VERSION.RELEASE + ",level " + Build.VERSION.SDK;
        ELog.m12909a("[DeviceInfo] os version: %s", this.f9856d);
        return this.f9856d;
    }

    /* renamed from: u */
    public String m12974u() {
        DisplayMetrics g = m12988g();
        if (g == null) {
            return "";
        }
        return g.widthPixels + "*" + g.heightPixels;
    }

    /* renamed from: v */
    public String m12973v() {
        ArrayList<String> a = CoreUtils.m12922a(new String[]{"/system/bin/sh", "-c", "getprop ro.build.fingerprint"});
        return (a == null || a.size() <= 0) ? "" : a.get(0);
    }

    /* renamed from: w */
    public int m12972w() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) this.f9854b.getSystemService("window");
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            double d = displayMetrics.density;
            Double.isNaN(d);
            if (d - 0.75d <= 1.0E-6d) {
                return 120;
            }
            Double.isNaN(d);
            if (d - 1.5d <= 1.0E-6d) {
                return 240;
            }
            Double.isNaN(d);
            if (d - 2.0d <= 1.0E-6d) {
                return MediaSessionCompat.MAX_BITMAP_SIZE_IN_DP;
            }
            Double.isNaN(d);
            if (d - 3.0d <= 1.0E-6d) {
                return 480;
            }
        }
        return 160;
    }

    /* renamed from: x */
    public String m12971x() {
        Context context = this.f9854b;
        String str = "";
        if (context == null) {
            ELog.m12904b("[core] getWifiSSID but context == null!", new Object[0]);
            return str;
        }
        try {
            WifiInfo connectionInfo = ((WifiManager) context.getSystemService("wifi")).getConnectionInfo();
            if (connectionInfo.getBSSID() != null) {
                str = connectionInfo.getBSSID();
            }
        } catch (Throwable th) {
            ELog.m12908a(th);
            ELog.m12904b("getWifiSSID error!", new Object[0]);
        }
        ELog.m12909a("[core] Wifi SSID:" + str, new Object[0]);
        return str;
    }

    /* renamed from: y */
    public String m12970y() {
        WifiInfo connectionInfo;
        if (!DefaultStrategy.m12744a().m12732g()) {
            ELog.m12909a("[DeviceInfo] current collect mac be refused! isCollectMAC: %s", false);
            return this.f9861i;
        } else if (!TextUtils.isEmpty(this.f9861i)) {
            return this.f9861i;
        } else {
            WifiManager wifiManager = (WifiManager) this.f9854b.getSystemService("wifi");
            if (!(wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null)) {
                this.f9861i = connectionInfo.getBSSID();
            }
            ELog.m12909a("[DeviceInfo] Wifi BSSID:" + this.f9861i, new Object[0]);
            return this.f9861i;
        }
    }

    /* renamed from: z */
    public String m12969z() {
        WifiInfo connectionInfo;
        if (!DefaultStrategy.m12744a().m12732g()) {
            ELog.m12909a("[DeviceInfo] current collect mac be refused! isCollectMAC: %s", false);
            return this.f9862j;
        } else if (!TextUtils.isEmpty(this.f9862j)) {
            return this.f9862j;
        } else {
            WifiManager wifiManager = (WifiManager) this.f9854b.getApplicationContext().getSystemService("wifi");
            if (!(wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null || connectionInfo.getBSSID() == null)) {
                this.f9862j = connectionInfo.getSSID();
            }
            ELog.m12909a("[DeviceInfo] Wifi SSID:" + this.f9862j, new Object[0]);
            return this.f9862j;
        }
    }

    /* renamed from: a */
    private StringBuilder m12993a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(String.format("%02X:", Byte.valueOf(bArr[i])));
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb;
    }

    /* renamed from: a */
    public String m12995a(Context context) {
        try {
            if (Integer.parseInt(Build.VERSION.SDK) < 9) {
                ELog.m12904b("[audit] Api level < 9;return null!", new Object[0]);
                return "";
            }
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            StringBuilder sb = new StringBuilder();
            sb.append("[audit] get app_last_updated_time:");
            sb.append(String.valueOf(packageInfo.lastUpdateTime));
            ELog.m12909a(sb.toString(), new Object[0]);
            return String.valueOf(packageInfo.lastUpdateTime);
        } catch (PackageManager.NameNotFoundException e) {
            ELog.m12908a(e);
            ELog.m12904b("[audit] get app_last_updated_time failed!", new Object[0]);
            return "";
        }
    }

    @Override // com.tencent.beacon.base.net.p033c.NetworkStateReceiver.AbstractC3291a
    /* renamed from: a */
    public void mo12529a() {
        m12997B();
    }
}
