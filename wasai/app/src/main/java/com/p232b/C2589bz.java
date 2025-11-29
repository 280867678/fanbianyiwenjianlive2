package com.p232b;

import android.content.ContentResolver;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;

/* compiled from: WifiManagerWrapper.java */
/* renamed from: com.b.bz */
/* loaded from: classes.dex */
public final class C2589bz {

    /* renamed from: c */
    static long f12724c;

    /* renamed from: d */
    static long f12725d;

    /* renamed from: e */
    static long f12726e;

    /* renamed from: f */
    static long f12727f;

    /* renamed from: g */
    static long f12728g;

    /* renamed from: a */
    WifiManager f12729a;

    /* renamed from: h */
    Context f12731h;

    /* renamed from: b */
    ArrayList<ScanResult> f12730b = new ArrayList<>();

    /* renamed from: i */
    boolean f12732i = false;

    /* renamed from: j */
    StringBuilder f12733j = null;

    /* renamed from: k */
    boolean f12734k = true;

    /* renamed from: l */
    boolean f12735l = true;

    /* renamed from: m */
    boolean f12736m = true;

    /* renamed from: s */
    private volatile WifiInfo f12742s = null;

    /* renamed from: n */
    String f12737n = null;

    /* renamed from: o */
    TreeMap<Integer, ScanResult> f12738o = null;

    /* renamed from: p */
    public boolean f12739p = true;

    /* renamed from: q */
    ConnectivityManager f12740q = null;

    /* renamed from: r */
    volatile boolean f12741r = false;

    public C2589bz(Context context, WifiManager wifiManager) {
        this.f12729a = wifiManager;
        this.f12731h = context;
    }

    /* renamed from: a */
    private static boolean m12291a(int i) {
        int i2 = 20;
        try {
            i2 = WifiManager.calculateSignalLevel(i, 20);
        } catch (ArithmeticException e) {
            C2607cm.m12093a(e, "Aps", "wifiSigFine");
        }
        return i2 > 0;
    }

    /* renamed from: a */
    public static boolean m12289a(WifiInfo wifiInfo) {
        return wifiInfo != null && !TextUtils.isEmpty(wifiInfo.getSSID()) && C2613cu.m11994a(wifiInfo.getBSSID());
    }

    /* renamed from: k */
    public static String m12276k() {
        return String.valueOf(C2613cu.m11989b() - f12727f);
    }

    /* renamed from: m */
    private List<ScanResult> m12274m() {
        WifiManager wifiManager = this.f12729a;
        if (wifiManager != null) {
            try {
                List<ScanResult> scanResults = wifiManager.getScanResults();
                this.f12737n = null;
                return scanResults;
            } catch (SecurityException e) {
                this.f12737n = e.getMessage();
            } catch (Throwable th) {
                this.f12737n = null;
                C2607cm.m12093a(th, "WifiManagerWrapper", "getScanResults");
            }
        }
        return null;
    }

    /* renamed from: n */
    private WifiInfo m12273n() {
        try {
            if (this.f12729a != null) {
                return this.f12729a.getConnectionInfo();
            }
            return null;
        } catch (Throwable th) {
            C2607cm.m12093a(th, "WifiManagerWrapper", "getConnectionInfo");
            return null;
        }
    }

    /* renamed from: o */
    private List<WifiConfiguration> m12272o() {
        WifiManager wifiManager = this.f12729a;
        if (wifiManager != null) {
            return wifiManager.getConfiguredNetworks();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005f A[Catch: Throwable -> 0x0066, TRY_LEAVE, TryCatch #0 {Throwable -> 0x0066, blocks: (B:4:0x0006, B:6:0x0013, B:8:0x0017, B:9:0x0023, B:11:0x002b, B:13:0x0038, B:15:0x003e, B:17:0x004b, B:19:0x004f, B:22:0x005f), top: B:27:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m12271p() {
        /*
            r5 = this;
            boolean r0 = r5.m12270q()
            if (r0 == 0) goto L_0x006e
            long r0 = com.p232b.C2613cu.m11989b()     // Catch: Throwable -> 0x0066
            long r2 = com.p232b.C2589bz.f12724c     // Catch: Throwable -> 0x0066
            long r0 = r0 - r2
            r2 = 4900(0x1324, double:2.421E-320)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto L_0x005c
            android.net.ConnectivityManager r0 = r5.f12740q     // Catch: Throwable -> 0x0066
            if (r0 != 0) goto L_0x0023
            android.content.Context r0 = r5.f12731h     // Catch: Throwable -> 0x0066
            java.lang.String r1 = "connectivity"
            java.lang.Object r0 = com.p232b.C2613cu.m12003a(r0, r1)     // Catch: Throwable -> 0x0066
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0     // Catch: Throwable -> 0x0066
            r5.f12740q = r0     // Catch: Throwable -> 0x0066
        L_0x0023:
            android.net.ConnectivityManager r0 = r5.f12740q     // Catch: Throwable -> 0x0066
            boolean r0 = r5.m12290a(r0)     // Catch: Throwable -> 0x0066
            if (r0 == 0) goto L_0x0038
            long r0 = com.p232b.C2613cu.m11989b()     // Catch: Throwable -> 0x0066
            long r2 = com.p232b.C2589bz.f12724c     // Catch: Throwable -> 0x0066
            long r0 = r0 - r2
            r2 = 9900(0x26ac, double:4.8912E-320)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto L_0x005c
        L_0x0038:
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: Throwable -> 0x0066
            r1 = 28
            if (r0 < r1) goto L_0x004b
            long r0 = com.p232b.C2613cu.m11989b()     // Catch: Throwable -> 0x0066
            long r2 = com.p232b.C2589bz.f12724c     // Catch: Throwable -> 0x0066
            long r0 = r0 - r2
            r2 = 31000(0x7918, double:1.5316E-319)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto L_0x005c
        L_0x004b:
            android.net.wifi.WifiManager r0 = r5.f12729a     // Catch: Throwable -> 0x0066
            if (r0 == 0) goto L_0x005c
            long r0 = com.p232b.C2613cu.m11989b()     // Catch: Throwable -> 0x0066
            com.p232b.C2589bz.f12724c = r0     // Catch: Throwable -> 0x0066
            android.net.wifi.WifiManager r0 = r5.f12729a     // Catch: Throwable -> 0x0066
            boolean r0 = r0.startScan()     // Catch: Throwable -> 0x0066
            goto L_0x005d
        L_0x005c:
            r0 = 0
        L_0x005d:
            if (r0 == 0) goto L_0x0065
            long r0 = com.p232b.C2613cu.m11989b()     // Catch: Throwable -> 0x0066
            com.p232b.C2589bz.f12726e = r0     // Catch: Throwable -> 0x0066
        L_0x0065:
            return
        L_0x0066:
            r0 = move-exception
            java.lang.String r1 = "WifiManager"
            java.lang.String r2 = "wifiScan"
            com.p232b.C2607cm.m12093a(r0, r1, r2)
        L_0x006e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2589bz.m12271p():void");
    }

    /* renamed from: q */
    private boolean m12270q() {
        this.f12739p = this.f12729a == null ? false : C2613cu.m11961g(this.f12731h);
        if (!this.f12739p || !this.f12734k) {
            return false;
        }
        if (f12726e != 0) {
            if (C2613cu.m11989b() - f12726e < 4900 || C2613cu.m11989b() - f12727f < 1500) {
                return false;
            }
            int i = ((C2613cu.m11989b() - f12727f) > 4900L ? 1 : ((C2613cu.m11989b() - f12727f) == 4900L ? 0 : -1));
        }
        return true;
    }

    /* renamed from: a */
    public final String m12292a() {
        return this.f12737n;
    }

    /* renamed from: a */
    public final void m12288a(boolean z) {
        Context context = this.f12731h;
        if (C2605cl.m12147H() && this.f12736m && this.f12729a != null && context != null && z && C2613cu.m11978c() > 17) {
            ContentResolver contentResolver = context.getContentResolver();
            try {
                if (((Integer) C2609cp.m12064a("android.provider.Settings$Global", "getInt", new Object[]{contentResolver, "wifi_scan_always_enabled"}, new Class[]{ContentResolver.class, String.class})).intValue() == 0) {
                    C2609cp.m12064a("android.provider.Settings$Global", "putInt", new Object[]{contentResolver, "wifi_scan_always_enabled", 1}, new Class[]{ContentResolver.class, String.class, Integer.TYPE});
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "WifiManagerWrapper", "enableWifiAlwaysScan");
            }
        }
    }

    /* renamed from: a */
    public final void m12287a(boolean z, boolean z2, boolean z3) {
        this.f12734k = z;
        this.f12735l = z2;
        this.f12736m = z3;
    }

    /* renamed from: a */
    public final boolean m12290a(ConnectivityManager connectivityManager) {
        WifiManager wifiManager = this.f12729a;
        if (wifiManager == null) {
            return false;
        }
        try {
            if (C2613cu.m12000a(connectivityManager.getActiveNetworkInfo()) == 1) {
                return m12289a(wifiManager.getConnectionInfo());
            }
            return false;
        } catch (Throwable th) {
            C2607cm.m12093a(th, "WifiManagerWrapper", "wifiAccess");
            return false;
        }
    }

    /* renamed from: b */
    public final ArrayList<ScanResult> m12286b() {
        if (this.f12730b == null) {
            return null;
        }
        ArrayList<ScanResult> arrayList = new ArrayList<>();
        if (!this.f12730b.isEmpty()) {
            arrayList.addAll(this.f12730b);
        }
        return arrayList;
    }

    /* renamed from: b */
    public final void m12285b(boolean z) {
        String str;
        if (!z) {
            m12271p();
        } else if (m12270q()) {
            long b = C2613cu.m11989b();
            if (b - f12725d >= 10000) {
                this.f12730b.clear();
                f12728g = f12727f;
            }
            m12271p();
            if (b - f12725d >= 10000) {
                for (int i = 20; i > 0 && f12727f == f12728g; i--) {
                    try {
                        Thread.sleep(150L);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        if (this.f12741r) {
            this.f12741r = false;
            m12284c();
        }
        if (f12728g != f12727f) {
            List<ScanResult> list = null;
            try {
                list = m12274m();
            } catch (Throwable th) {
                C2607cm.m12093a(th, "WifiManager", "updateScanResult");
            }
            f12728g = f12727f;
            if (list != null) {
                this.f12730b.clear();
                this.f12730b.addAll(list);
            } else {
                this.f12730b.clear();
            }
        }
        if (C2613cu.m11989b() - f12727f > 20000) {
            this.f12730b.clear();
        }
        f12725d = C2613cu.m11989b();
        if (this.f12730b.isEmpty()) {
            f12727f = C2613cu.m11989b();
            List<ScanResult> m = m12274m();
            if (m != null) {
                this.f12730b.addAll(m);
            }
        }
        ArrayList<ScanResult> arrayList = this.f12730b;
        if (!(arrayList == null || arrayList.isEmpty())) {
            if (C2613cu.m11989b() - f12727f > JConstants.HOUR) {
                m12284c();
            }
            if (this.f12738o == null) {
                this.f12738o = new TreeMap<>(Collections.reverseOrder());
            }
            this.f12738o.clear();
            int size = this.f12730b.size();
            for (int i2 = 0; i2 < size; i2++) {
                ScanResult scanResult = this.f12730b.get(i2);
                if (C2613cu.m11994a(scanResult != null ? scanResult.BSSID : "") && (size <= 20 || m12291a(scanResult.level))) {
                    if (!TextUtils.isEmpty(scanResult.SSID)) {
                        if (!"<unknown ssid>".equals(scanResult.SSID)) {
                            str = String.valueOf(i2);
                        }
                        this.f12738o.put(Integer.valueOf((scanResult.level * 25) + i2), scanResult);
                    } else {
                        str = "unkwn";
                    }
                    scanResult.SSID = str;
                    this.f12738o.put(Integer.valueOf((scanResult.level * 25) + i2), scanResult);
                }
            }
            this.f12730b.clear();
            for (ScanResult scanResult2 : this.f12738o.values()) {
                this.f12730b.add(scanResult2);
            }
            this.f12738o.clear();
        }
    }

    /* renamed from: c */
    public final void m12284c() {
        this.f12742s = null;
        this.f12730b.clear();
    }

    /* renamed from: d */
    public final void m12283d() {
        if (this.f12729a != null && C2613cu.m11989b() - f12727f > 4900) {
            f12727f = C2613cu.m11989b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0023  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m12282e() {
        /*
            r4 = this;
            android.net.wifi.WifiManager r0 = r4.f12729a
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            r1 = 4
            if (r0 == 0) goto L_0x0015
            int r0 = r0.getWifiState()     // Catch: Throwable -> 0x000d
            goto L_0x0016
        L_0x000d:
            r0 = move-exception
            java.lang.String r2 = "Aps"
            java.lang.String r3 = "onReceive part"
            com.p232b.C2607cm.m12093a(r0, r2, r3)
        L_0x0015:
            r0 = 4
        L_0x0016:
            java.util.ArrayList<android.net.wifi.ScanResult> r2 = r4.f12730b
            if (r2 != 0) goto L_0x0021
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r4.f12730b = r2
        L_0x0021:
            if (r0 == r1) goto L_0x0027
            switch(r0) {
                case 0: goto L_0x0027;
                case 1: goto L_0x0027;
                default: goto L_0x0026;
            }
        L_0x0026:
            goto L_0x002a
        L_0x0027:
            r0 = 1
            r4.f12741r = r0
        L_0x002a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2589bz.m12282e():void");
    }

    /* renamed from: f */
    public final boolean m12281f() {
        return this.f12739p;
    }

    /* renamed from: g */
    public final WifiInfo m12280g() {
        this.f12742s = m12273n();
        return this.f12742s;
    }

    /* renamed from: h */
    public final boolean m12279h() {
        return this.f12732i;
    }

    /* renamed from: i */
    public final String m12278i() {
        StringBuilder sb = this.f12733j;
        int i = 0;
        if (sb == null) {
            this.f12733j = new StringBuilder(700);
        } else {
            sb.delete(0, sb.length());
        }
        this.f12732i = false;
        String str = "";
        this.f12742s = m12280g();
        if (m12289a(this.f12742s)) {
            str = this.f12742s.getBSSID();
        }
        int size = this.f12730b.size();
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            String str2 = this.f12730b.get(i2).BSSID;
            if (!this.f12735l && !"<unknown ssid>".equals(this.f12730b.get(i2).SSID)) {
                z = true;
            }
            String str3 = "nb";
            if (str.equals(str2)) {
                str3 = "access";
                z2 = true;
            }
            this.f12733j.append(String.format(Locale.US, "#%s,%s", str2, str3));
        }
        if (this.f12730b.size() == 0) {
            z = true;
        }
        try {
            if (!this.f12735l && !z) {
                List<WifiConfiguration> o = m12272o();
                int i3 = 0;
                while (o != null) {
                    try {
                        if (i >= o.size()) {
                            break;
                        }
                        if (this.f12733j.toString().contains(o.get(i).BSSID)) {
                            i3 = 1;
                        }
                        i++;
                    } catch (Throwable unused) {
                    }
                }
                i = i3;
            }
        } catch (Throwable unused2) {
        }
        if (!this.f12735l && !z && i == 0) {
            this.f12732i = true;
        }
        if (!z2 && !TextUtils.isEmpty(str)) {
            StringBuilder sb2 = this.f12733j;
            sb2.append("#");
            sb2.append(str);
            this.f12733j.append(",access");
        }
        return this.f12733j.toString();
    }

    /* renamed from: j */
    public final void m12277j() {
        m12284c();
        this.f12730b.clear();
    }

    /* renamed from: l */
    public final boolean m12275l() {
        try {
            List<WifiConfiguration> o = m12272o();
            if (o != null) {
                return !o.isEmpty();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }
}
