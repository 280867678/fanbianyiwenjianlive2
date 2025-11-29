package cn.jiguang.p082ao;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import cn.jiguang.p083ap.C0956b;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.C1232d;

@SuppressLint({"MissingPermission"})
/* renamed from: cn.jiguang.ao.c */
/* loaded from: classes.dex */
class C0950c {

    /* renamed from: e */
    private static final Object f5282e = new Object();

    /* renamed from: h */
    private static C0950c f5283h = null;

    /* renamed from: a */
    protected Handler f5284a;

    /* renamed from: b */
    private Context f5285b;

    /* renamed from: c */
    private LocationManager f5286c;

    /* renamed from: d */
    private C0956b f5287d;

    /* renamed from: f */
    private boolean f5288f;

    /* renamed from: g */
    private String f5289g;

    /* renamed from: i */
    private LocationListener f5290i = new LocationListener() { // from class: cn.jiguang.ao.c.1
        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            try {
                C0972a.m20678b("JLocationGps", "onLocationChanged:" + location + ",provider:" + C0950c.this.f5289g);
                C0950c.this.m20784a(location);
                C0950c.this.m20768h();
            } catch (Throwable th) {
                C0972a.m20675e("JLocationGps", "onLocationChanged failed:" + th.getMessage());
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            C0972a.m20678b("JLocationGps", "onProviderDisabled:" + str);
            C0950c.this.m20768h();
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
            C0972a.m20678b("JLocationGps", "onProviderEnabled:" + str);
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
            C0972a.m20678b("JLocationGps", "onStatusChanged status:" + i);
            if (i == 0) {
                C0950c.this.m20768h();
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jiguang.ao.c$a */
    /* loaded from: classes.dex */
    public class HandlerC0952a extends Handler {
        public HandlerC0952a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String str;
            String str2;
            int i = 1001;
            switch (message.what) {
                case 1001:
                    try {
                        if (C0950c.this.f5289g == null || !C0950c.this.f5289g.equals("network")) {
                            C0972a.m20675e("JLocationGps", "get " + C0950c.this.f5289g + " time out ");
                            C0950c.this.m20768h();
                        } else {
                            C0972a.m20675e("JLocationGps", "get gps with network time out ");
                            C0950c.this.f5289g = "gps";
                            C0950c.this.m20769g();
                            C0950c.this.f5286c.requestLocationUpdates(C0950c.this.f5289g, 2000L, 0.0f, C0950c.this.f5290i);
                            C0972a.m20678b("JLocationGps", "request " + C0950c.this.f5289g + " location");
                            C0950c.this.f5284a.sendEmptyMessageDelayed(1001, 10000L);
                        }
                        return;
                    } catch (Throwable th) {
                        C0972a.m20675e("JLocationGps", "when location time out " + th.getMessage());
                        break;
                    }
                case 1002:
                default:
                    return;
                case 1003:
                    try {
                        C0950c.this.f5286c.requestLocationUpdates(C0950c.this.f5289g, 2000L, 0.0f, C0950c.this.f5290i);
                        C0972a.m20678b("JLocationGps", "request " + C0950c.this.f5289g + " location");
                        C0950c.this.f5284a.sendEmptyMessageDelayed(i, 20000L);
                        return;
                    } catch (SecurityException unused) {
                        str = "JLocationGps";
                        str2 = "No suitable permission when get last known location!";
                        break;
                    } catch (Throwable unused2) {
                        str = "JLocationGps";
                        str2 = "The provider is illegal argument!";
                        break;
                    }
                case 1004:
                    C0972a.m20678b("JLocationGps", "LOAD_GPS_ACTION_REQUEST_ONLY_NETWORK");
                    i = 1005;
                    C0950c.this.f5286c.requestLocationUpdates(C0950c.this.f5289g, 2000L, 0.0f, C0950c.this.f5290i);
                    C0972a.m20678b("JLocationGps", "request " + C0950c.this.f5289g + " location");
                    C0950c.this.f5284a.sendEmptyMessageDelayed(i, 20000L);
                    return;
                case 1005:
                    str = "JLocationGps";
                    str2 = "get only network " + C0950c.this.f5289g + " time out ";
                    C0972a.m20675e(str, str2);
                    C0950c.this.m20768h();
                    return;
            }
        }
    }

    private C0950c(Context context) {
        this.f5285b = context;
        this.f5286c = (LocationManager) context.getSystemService("location");
    }

    /* renamed from: a */
    public static C0950c m20785a(Context context) {
        if (f5283h == null) {
            synchronized (f5282e) {
                if (f5283h == null) {
                    f5283h = new C0950c(context);
                }
            }
        }
        return f5283h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m20784a(Location location) {
        if (location != null) {
            C0972a.m20678b("JLocationGps", "updateGpsInfo location time:" + location.getTime());
            if (this.f5287d == null) {
                this.f5287d = new C0956b();
            }
            this.f5287d.f5304a = C1232d.m19129a(this.f5285b, location.getTime());
            this.f5287d.f5305b = location.getProvider();
            this.f5287d.f5306c = location.getLatitude();
            this.f5287d.f5307d = location.getLongitude();
            this.f5287d.f5309f = location.getBearing();
            this.f5287d.f5310g = location.getAccuracy();
            return;
        }
        this.f5287d = null;
    }

    /* renamed from: a */
    private boolean m20783a(Location location, Location location2) {
        if (location == null) {
            return false;
        }
        if (location2 == null) {
            return true;
        }
        long time = location.getTime() - location2.getTime();
        boolean z = time > 120000;
        boolean z2 = time < -120000;
        boolean z3 = time > 0;
        if (z) {
            return true;
        }
        if (z2) {
            return false;
        }
        int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z4 = accuracy > 0;
        boolean z5 = accuracy < 0;
        boolean z6 = accuracy > 200;
        boolean a = m20779a(location.getProvider(), location2.getProvider());
        if (z5) {
            return true;
        }
        if (!z3 || z4) {
            return z3 && !z6 && a;
        }
        return true;
    }

    /* renamed from: a */
    private boolean m20779a(String str, String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }

    /* renamed from: f */
    private void m20770f() {
        try {
            if (this.f5284a == null) {
                HandlerThread handlerThread = new HandlerThread("jg_lcn_thread");
                handlerThread.start();
                this.f5284a = new HandlerC0952a(handlerThread.getLooper());
            }
        } catch (Throwable th) {
            C0972a.m20673g("JLocationGps", "start load loc-info failed - error:" + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m20769g() {
        String str;
        String str2;
        try {
            if (this.f5290i == null) {
                str = "JLocationGps";
                str2 = "Location listener is null , do nothing!";
            } else if (this.f5286c != null) {
                this.f5286c.removeUpdates(this.f5290i);
            } else {
                str = "JLocationGps";
                str2 = "locationManager is null , do nothing!";
            }
            C0972a.m20675e(str, str2);
        } catch (Throwable th) {
            C0972a.m20675e("JLocationGps", "remove location listener failed  e:" + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m20768h() {
        C0972a.m20678b("JLocationGps", "gps will done");
        this.f5288f = true;
        m20769g();
        Handler handler = this.f5284a;
        if (handler != null) {
            if (handler.hasMessages(1004)) {
                this.f5284a.removeMessages(1004);
            }
            if (this.f5284a.hasMessages(1003)) {
                this.f5284a.removeMessages(1003);
            }
            if (this.f5284a.hasMessages(1001)) {
                this.f5284a.removeMessages(1001);
            }
            if (this.f5284a.hasMessages(1005)) {
                this.f5284a.removeMessages(1005);
            }
            try {
                this.f5284a.getLooper().quit();
            } catch (Throwable th) {
                try {
                    C0972a.m20673g("JLocationGps", "quit handler failed:" + th.getMessage());
                } finally {
                    this.f5284a = null;
                }
            }
            return;
        }
        C0972a.m20674f("JLocationGps", "cellLocationManager is null,please check it");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C0956b m20786a() {
        return this.f5287d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m20778b() {
        return this.f5288f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m20776c() {
        Handler handler;
        String str;
        String str2;
        String str3;
        this.f5288f = false;
        this.f5287d = null;
        if (this.f5286c == null) {
            str2 = "JLocationGps";
            str3 = "get locationManager failed";
        } else {
            m20770f();
            if (this.f5284a == null) {
                str2 = "JLocationGps";
                str3 = " mAsyncHandler is empty";
            } else {
                int i = 1003;
                if (this.f5286c.isProviderEnabled("network")) {
                    str = "network";
                } else if (this.f5286c.isProviderEnabled("gps")) {
                    str = "gps";
                } else {
                    this.f5289g = "network";
                    handler = this.f5284a;
                    i = 1004;
                    handler.sendEmptyMessage(i);
                    return;
                }
                this.f5289g = str;
                handler = this.f5284a;
                handler.sendEmptyMessage(i);
                return;
            }
        }
        C0972a.m20675e(str2, str3);
        this.f5288f = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030 A[Catch: Throwable -> 0x0069, TryCatch #0 {Throwable -> 0x0069, blocks: (B:2:0x0000, B:4:0x001e, B:7:0x0025, B:12:0x0030, B:14:0x003f), top: B:19:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public cn.jiguang.p083ap.C0956b m20774d() {
        /*
            r6 = this;
            android.location.LocationManager r0 = r6.f5286c     // Catch: Throwable -> 0x0069
            java.lang.String r1 = "gps"
            android.location.Location r0 = r0.getLastKnownLocation(r1)     // Catch: Throwable -> 0x0069
            android.location.LocationManager r1 = r6.f5286c     // Catch: Throwable -> 0x0069
            java.lang.String r2 = "network"
            android.location.Location r1 = r1.getLastKnownLocation(r2)     // Catch: Throwable -> 0x0069
            android.location.LocationManager r2 = r6.f5286c     // Catch: Throwable -> 0x0069
            java.lang.String r3 = "passive"
            android.location.Location r2 = r2.getLastKnownLocation(r3)     // Catch: Throwable -> 0x0069
            boolean r3 = r6.m20783a(r0, r1)     // Catch: Throwable -> 0x0069
            if (r3 == 0) goto L_0x0025
            boolean r1 = r6.m20783a(r0, r2)     // Catch: Throwable -> 0x0069
            if (r1 == 0) goto L_0x002d
            goto L_0x002e
        L_0x0025:
            boolean r0 = r6.m20783a(r1, r2)     // Catch: Throwable -> 0x0069
            if (r0 == 0) goto L_0x002d
            r0 = r1
            goto L_0x002e
        L_0x002d:
            r0 = r2
        L_0x002e:
            if (r0 == 0) goto L_0x0084
            long r1 = java.lang.System.currentTimeMillis()     // Catch: Throwable -> 0x0069
            long r3 = r0.getTime()     // Catch: Throwable -> 0x0069
            long r1 = r1 - r3
            r3 = 30000(0x7530, double:1.4822E-319)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 >= 0) goto L_0x0084
            r6.m20784a(r0)     // Catch: Throwable -> 0x0069
            java.lang.String r0 = "JLocationGps"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: Throwable -> 0x0069
            r1.<init>()     // Catch: Throwable -> 0x0069
            java.lang.String r2 = "bestLocation:"
            r1.append(r2)     // Catch: Throwable -> 0x0069
            cn.jiguang.ap.b r2 = r6.f5287d     // Catch: Throwable -> 0x0069
            r1.append(r2)     // Catch: Throwable -> 0x0069
            java.lang.String r2 = ",curTime:"
            r1.append(r2)     // Catch: Throwable -> 0x0069
            long r2 = java.lang.System.currentTimeMillis()     // Catch: Throwable -> 0x0069
            r1.append(r2)     // Catch: Throwable -> 0x0069
            java.lang.String r1 = r1.toString()     // Catch: Throwable -> 0x0069
            cn.jiguang.p085ar.C0972a.m20678b(r0, r1)     // Catch: Throwable -> 0x0069
            cn.jiguang.ap.b r0 = r6.f5287d     // Catch: Throwable -> 0x0069
            return r0
        L_0x0069:
            r0 = move-exception
            java.lang.String r1 = "JLocationGps"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "loadLastGpsInfo failed: "
            r2.append(r3)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            cn.jiguang.p085ar.C0972a.m20675e(r1, r0)
        L_0x0084:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p082ao.C0950c.m20774d():cn.jiguang.ap.b");
    }

    /* renamed from: e */
    public boolean m20772e() {
        String str;
        String str2;
        try {
            if (this.f5286c == null) {
                return false;
            }
            if (!this.f5286c.isProviderEnabled("gps") && !this.f5286c.isProviderEnabled("network")) {
                if (!this.f5286c.isProviderEnabled("passive")) {
                    return false;
                }
            }
            return true;
        } catch (IllegalArgumentException unused) {
            str = "JLocationGps";
            str2 = "The provider [gps] is illegal argument!";
            C0972a.m20675e(str, str2);
            return false;
        } catch (SecurityException unused2) {
            str = "JLocationGps";
            str2 = "No suitable permission is present when get GPS_PROVIDER!";
            C0972a.m20675e(str, str2);
            return false;
        } catch (Exception unused3) {
            str = "JLocationGps";
            str2 = "The ILocationManager is null!";
            C0972a.m20675e(str, str2);
            return false;
        }
    }
}
