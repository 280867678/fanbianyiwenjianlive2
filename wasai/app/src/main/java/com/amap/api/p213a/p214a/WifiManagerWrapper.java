package com.amap.api.p213a.p214a;

import android.content.ContentResolver;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;

/* renamed from: com.amap.api.a.a.kv */
/* loaded from: classes.dex */
public final class WifiManagerWrapper {

    /* renamed from: c */
    static long f10520c;

    /* renamed from: d */
    static long f10521d;

    /* renamed from: e */
    static long f10522e;

    /* renamed from: f */
    static long f10523f;

    /* renamed from: g */
    static long f10524g;

    /* renamed from: a */
    WifiManager f10525a;

    /* renamed from: h */
    Context f10527h;

    /* renamed from: b */
    ArrayList<ScanResult> f10526b = new ArrayList<>();

    /* renamed from: i */
    boolean f10528i = false;

    /* renamed from: j */
    StringBuilder f10529j = null;

    /* renamed from: k */
    boolean f10530k = true;

    /* renamed from: l */
    boolean f10531l = true;

    /* renamed from: m */
    boolean f10532m = true;

    /* renamed from: s */
    private volatile WifiInfo f10538s = null;

    /* renamed from: n */
    String f10533n = null;

    /* renamed from: o */
    TreeMap<Integer, ScanResult> f10534o = null;

    /* renamed from: p */
    public boolean f10535p = true;

    /* renamed from: q */
    ConnectivityManager f10536q = null;

    /* renamed from: r */
    volatile boolean f10537r = false;

    public WifiManagerWrapper(Context context, WifiManager wifiManager) {
        this.f10525a = wifiManager;
        this.f10527h = context;
    }

    /* renamed from: a */
    private static boolean m14182a(int i) {
        int i2 = 20;
        try {
            i2 = WifiManager.calculateSignalLevel(i, 20);
        } catch (ArithmeticException e) {
            C2184lb.m14130a(e, "Aps", "wifiSigFine");
        }
        return i2 > 0;
    }

    /* renamed from: a */
    public static boolean m14180a(WifiInfo wifiInfo) {
        return wifiInfo != null && !TextUtils.isEmpty(wifiInfo.getSSID()) && C2187le.m14101a(wifiInfo.getBSSID());
    }

    /* renamed from: i */
    public static String m14169i() {
        return String.valueOf(C2187le.m14097b() - f10523f);
    }

    /* renamed from: j */
    private List<ScanResult> m14168j() {
        WifiManager wifiManager = this.f10525a;
        if (wifiManager != null) {
            try {
                List<ScanResult> scanResults = wifiManager.getScanResults();
                this.f10533n = null;
                return scanResults;
            } catch (SecurityException e) {
                this.f10533n = e.getMessage();
            } catch (Throwable th) {
                this.f10533n = null;
                C2184lb.m14130a(th, "WifiManagerWrapper", "getScanResults");
            }
        }
        return null;
    }

    /* renamed from: k */
    private WifiInfo m14167k() {
        try {
            if (this.f10525a != null) {
                return this.f10525a.getConnectionInfo();
            }
            return null;
        } catch (Throwable th) {
            C2184lb.m14130a(th, "WifiManagerWrapper", "getConnectionInfo");
            return null;
        }
    }

    /* renamed from: l */
    private int m14166l() {
        WifiManager wifiManager = this.f10525a;
        if (wifiManager != null) {
            return wifiManager.getWifiState();
        }
        return 4;
    }

    /* renamed from: m */
    private boolean m14165m() {
        if (C2187le.m14097b() - f10520c < 4900) {
            return false;
        }
        if ((m14164n() && C2187le.m14097b() - f10520c < 9900) || this.f10525a == null) {
            return false;
        }
        f10520c = C2187le.m14097b();
        return this.f10525a.startScan();
    }

    /* renamed from: n */
    private boolean m14164n() {
        if (this.f10536q == null) {
            this.f10536q = (ConnectivityManager) C2187le.m14104a(this.f10527h, "connectivity");
        }
        return m14181a(this.f10536q);
    }

    /* renamed from: o */
    private boolean m14163o() {
        if (this.f10525a == null) {
            return false;
        }
        return C2187le.m14088c(this.f10527h);
    }

    /* renamed from: p */
    private void m14162p() {
        String str;
        ArrayList<ScanResult> arrayList = this.f10526b;
        if (!(arrayList == null || arrayList.isEmpty())) {
            if (C2187le.m14097b() - f10523f > JConstants.HOUR) {
                m14178b();
            }
            if (this.f10534o == null) {
                this.f10534o = new TreeMap<>(Collections.reverseOrder());
            }
            this.f10534o.clear();
            int size = this.f10526b.size();
            for (int i = 0; i < size; i++) {
                ScanResult scanResult = this.f10526b.get(i);
                if (C2187le.m14101a(scanResult != null ? scanResult.BSSID : "") && (size <= 20 || m14182a(scanResult.level))) {
                    if (!TextUtils.isEmpty(scanResult.SSID)) {
                        if (!"<unknown ssid>".equals(scanResult.SSID)) {
                            str = String.valueOf(i);
                        }
                        this.f10534o.put(Integer.valueOf((scanResult.level * 25) + i), scanResult);
                    } else {
                        str = "unkwn";
                    }
                    scanResult.SSID = str;
                    this.f10534o.put(Integer.valueOf((scanResult.level * 25) + i), scanResult);
                }
            }
            this.f10526b.clear();
            for (ScanResult scanResult2 : this.f10534o.values()) {
                this.f10526b.add(scanResult2);
            }
            this.f10534o.clear();
        }
    }

    /* renamed from: q */
    private void m14161q() {
        if (m14158t()) {
            long b = C2187le.m14097b();
            if (b - f10521d >= 10000) {
                this.f10526b.clear();
                f10524g = f10523f;
            }
            m14160r();
            if (b - f10521d >= 10000) {
                for (int i = 20; i > 0 && f10523f == f10524g; i--) {
                    try {
                        Thread.sleep(150L);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    /* renamed from: r */
    private void m14160r() {
        if (m14158t()) {
            try {
                if (m14165m()) {
                    f10522e = C2187le.m14097b();
                }
            } catch (Throwable th) {
                C2184lb.m14130a(th, "WifiManager", "wifiScan");
            }
        }
    }

    /* renamed from: s */
    private void m14159s() {
        if (f10524g != f10523f) {
            List<ScanResult> list = null;
            try {
                list = m14168j();
            } catch (Throwable th) {
                C2184lb.m14130a(th, "WifiManager", "updateScanResult");
            }
            f10524g = f10523f;
            if (list != null) {
                this.f10526b.clear();
                this.f10526b.addAll(list);
                return;
            }
            this.f10526b.clear();
        }
    }

    /* renamed from: t */
    private boolean m14158t() {
        this.f10535p = m14163o();
        if (!this.f10535p || !this.f10530k) {
            return false;
        }
        if (f10522e != 0) {
            if (C2187le.m14097b() - f10522e < 4900 || C2187le.m14097b() - f10523f < 1500) {
                return false;
            }
            int i = ((C2187le.m14097b() - f10523f) > 4900L ? 1 : ((C2187le.m14097b() - f10523f) == 4900L ? 0 : -1));
        }
        return true;
    }

    /* renamed from: a */
    public final ArrayList<ScanResult> m14183a() {
        if (this.f10526b == null) {
            return null;
        }
        ArrayList<ScanResult> arrayList = new ArrayList<>();
        if (!this.f10526b.isEmpty()) {
            arrayList.addAll(this.f10526b);
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m14179a(boolean z) {
        Context context = this.f10527h;
        if (AuthUtil.m14133a() && this.f10532m && this.f10525a != null && context != null && z && C2187le.m14089c() > 17) {
            ContentResolver contentResolver = context.getContentResolver();
            try {
                if (((Integer) Reflect.m14123a("android.provider.Settings$Global", "getInt", new Object[]{contentResolver, "wifi_scan_always_enabled"}, new Class[]{ContentResolver.class, String.class})).intValue() == 0) {
                    Reflect.m14123a("android.provider.Settings$Global", "putInt", new Object[]{contentResolver, "wifi_scan_always_enabled", 1}, new Class[]{ContentResolver.class, String.class, Integer.TYPE});
                }
            } catch (Throwable th) {
                C2184lb.m14130a(th, "WifiManagerWrapper", "enableWifiAlwaysScan");
            }
        }
    }

    /* renamed from: a */
    public final boolean m14181a(ConnectivityManager connectivityManager) {
        WifiManager wifiManager = this.f10525a;
        if (wifiManager == null) {
            return false;
        }
        try {
            if (C2187le.m14103a(connectivityManager.getActiveNetworkInfo()) == 1) {
                return m14180a(wifiManager.getConnectionInfo());
            }
            return false;
        } catch (Throwable th) {
            C2184lb.m14130a(th, "WifiManagerWrapper", "wifiAccess");
            return false;
        }
    }

    /* renamed from: b */
    public final void m14178b() {
        this.f10538s = null;
        this.f10526b.clear();
    }

    /* renamed from: b */
    public final void m14177b(boolean z) {
        if (z) {
            m14161q();
        } else {
            m14160r();
        }
        if (this.f10537r) {
            this.f10537r = false;
            m14178b();
        }
        m14159s();
        if (C2187le.m14097b() - f10523f > 20000) {
            this.f10526b.clear();
        }
        f10521d = C2187le.m14097b();
        if (this.f10526b.isEmpty()) {
            f10523f = C2187le.m14097b();
            List<ScanResult> j = m14168j();
            if (j != null) {
                this.f10526b.addAll(j);
            }
        }
        m14162p();
    }

    /* renamed from: c */
    public final void m14176c() {
        if (this.f10525a != null && C2187le.m14097b() - f10523f > 4900) {
            f10523f = C2187le.m14097b();
        }
    }

    /* renamed from: c */
    public final void m14175c(boolean z) {
        this.f10530k = z;
        this.f10531l = true;
        this.f10532m = true;
    }

    /* renamed from: d */
    public final void m14174d() {
        int i;
        if (this.f10525a != null) {
            try {
                i = m14166l();
            } catch (Throwable th) {
                C2184lb.m14130a(th, "Aps", "onReceive part");
                i = 4;
            }
            if (this.f10526b == null) {
                this.f10526b = new ArrayList<>();
            }
            if (i != 4) {
                switch (i) {
                    case 0:
                    case 1:
                        break;
                    default:
                        return;
                }
            }
            this.f10537r = true;
        }
    }

    /* renamed from: e */
    public final boolean m14173e() {
        return this.f10535p;
    }

    /* renamed from: f */
    public final WifiInfo m14172f() {
        this.f10538s = m14167k();
        return this.f10538s;
    }

    /* renamed from: g */
    public final boolean m14171g() {
        return this.f10528i;
    }

    /* renamed from: h */
    public final void m14170h() {
        m14178b();
        this.f10526b.clear();
    }
}
