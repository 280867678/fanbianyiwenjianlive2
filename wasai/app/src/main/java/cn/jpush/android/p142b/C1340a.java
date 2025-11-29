package cn.jpush.android.p142b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import cn.jpush.android.cache.C1352a;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p141ad.C1333i;
import cn.jpush.android.p155o.C1396b;
import cn.jpush.android.p155o.C1398d;
import com.p416ut.device.AidConstants;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.jpush.android.b.a */
/* loaded from: classes.dex */
public class C1340a extends AbstractC1345c {

    /* renamed from: b */
    private long f6565b;

    /* renamed from: c */
    private LocationManager f6566c;

    /* renamed from: d */
    private Handler f6567d;

    /* renamed from: e */
    private long f6568e;

    /* renamed from: g */
    private String f6570g;

    /* renamed from: f */
    private long f6569f = 20000;

    /* renamed from: h */
    private boolean f6571h = false;
    @SuppressLint({"MissingPermission"})

    /* renamed from: i */
    private LocationListener f6572i = new LocationListener() { // from class: cn.jpush.android.b.a.1
        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            C1340a.this.f6566c.removeUpdates(this);
            C1340a.this.f6573j.set(false);
            C1340a.this.m18545a(location);
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
        }
    };

    /* renamed from: j */
    private final AtomicBoolean f6573j = new AtomicBoolean();

    public C1340a(Context context) {
        super(context);
        this.f6568e = 900000L;
        this.f6566c = (LocationManager) context.getSystemService("location");
        this.f6568e = C1352a.m18474c(context, 900000L);
        this.f6565b = C1352a.m18474c(context, -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m18545a(Location location) {
        Logger.m18397dd("CustomGeofenAction", "current location:" + location);
        Handler handler = this.f6567d;
        if (handler != null && handler.hasMessages(1001)) {
            this.f6567d.removeMessages(1001);
        }
        if (location != null && C1398d.m18275a().m18260c() > 0) {
            double longitude = location.getLongitude();
            double latitude = location.getLatitude();
            LinkedHashMap<String, C1344b> b = C1398d.m18275a().m18264b();
            Iterator<Map.Entry<String, C1344b>> it2 = b.entrySet().iterator();
            boolean z = false;
            while (it2.hasNext()) {
                C1344b value = it2.next().getValue();
                if (value.f6581e * 1000 <= System.currentTimeMillis()) {
                    Logger.m18397dd("CustomGeofenAction", "Out of date geofence " + value.f6577a);
                    it2.remove();
                    C1398d.m18275a().m18271a(value);
                } else {
                    double a = C1333i.m18581a(longitude, latitude, value.f6582f, value.f6583g);
                    Logger.m18397dd("CustomGeofenAction", value.f6577a + " distance to center:" + a);
                    String str = a <= ((double) value.f6578b) ? "in" : "out";
                    if (Math.abs(a - value.f6578b) < 1000.0d) {
                        z = true;
                    }
                    Logger.m18398d("CustomGeofenAction", "lastStatus:" + value.f6584h + ",currentStatus:" + str);
                    if (!str.equals(value.f6584h)) {
                        if (value.f6584h != null && str.equals(value.f6579c) && m18531e(value)) {
                            m18534d(value);
                            m18513c(value);
                            if (!value.f6580d) {
                                Logger.m18397dd("CustomGeofenAction", "No repeat geofence " + value.f6577a);
                                b.remove(value.f6577a);
                                C1398d.m18275a().m18271a(value);
                            }
                        }
                        value.f6584h = str;
                        C1398d.m18275a().m18266a(value.f6577a, value.m18525a(), false);
                    }
                }
            }
            if (this.f6565b == -1) {
                long j = z ? 180000 : 900000;
                if (this.f6568e != j) {
                    this.f6568e = j;
                    Logger.m18397dd("CustomGeofenAction", "need update scan peroid to:" + this.f6568e);
                    m18540b(j);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m18540b(long j) {
        Logger.m18397dd("CustomGeofenAction", "Scan geofence after " + j + "ms");
        Handler handler = this.f6567d;
        if (handler != null) {
            if (handler.hasMessages(AidConstants.EVENT_REQUEST_STARTED)) {
                this.f6567d.removeMessages(AidConstants.EVENT_REQUEST_STARTED);
            }
            this.f6567d.sendEmptyMessageDelayed(AidConstants.EVENT_REQUEST_STARTED, j);
        }
    }

    /* renamed from: c */
    private void m18538c() {
        try {
            HandlerThread handlerThread = new HandlerThread("jg_cgf_thread") { // from class: cn.jpush.android.b.a.2
                @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        super.run();
                    } catch (RuntimeException e) {
                        Logger.m18396e("CustomGeofenAction", "handler thread run e:" + e + "  t=" + Thread.currentThread().getName() + "_" + Thread.currentThread().getId());
                    }
                }
            };
            handlerThread.start();
            this.f6567d = new Handler(handlerThread.getLooper()) { // from class: cn.jpush.android.b.a.3
                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                @Override // android.os.Handler
                @SuppressLint({"MissingPermission"})
                public void handleMessage(Message message) {
                    String str;
                    String str2;
                    switch (message.what) {
                        case AidConstants.EVENT_REQUEST_STARTED /* 1000 */:
                            Logger.m18398d("CustomGeofenAction", "period task tid " + Thread.currentThread().getId());
                            C1340a aVar = C1340a.this;
                            aVar.m18540b(aVar.f6568e);
                            break;
                        case 1001:
                            C1340a.this.m18536d();
                            try {
                                if (C1340a.this.f6570g == null || !C1340a.this.f6570g.equals("gps")) {
                                    str = "CustomGeofenAction";
                                    str2 = "Network provider time out!";
                                } else {
                                    Logger.m18397dd("CustomGeofenAction", "GPS provider time out!");
                                    C1340a.this.f6570g = "network";
                                    if (C1340a.this.f6566c.isProviderEnabled(C1340a.this.f6570g)) {
                                        C1340a.this.f6566c.requestLocationUpdates(C1340a.this.f6570g, 2000L, 0.0f, C1340a.this.f6572i);
                                        C1340a.this.f6567d.sendEmptyMessageDelayed(1001, C1340a.this.f6569f / 2);
                                        return;
                                    }
                                    str = "CustomGeofenAction";
                                    str2 = "Network provider is disabled";
                                }
                                Logger.m18397dd(str, str2);
                            } catch (Throwable th) {
                                Logger.m18397dd("CustomGeofenAction", "request location error#" + th);
                            }
                            C1340a.this.f6573j.set(false);
                            return;
                        case 1002:
                            break;
                        default:
                            return;
                    }
                    C1340a.this.m18533e();
                }
            };
        } catch (Throwable th) {
            Logger.m18387ww("CustomGeofenAction", "init geofence handler failed:" + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    /* renamed from: d */
    public void m18536d() {
        String str;
        String str2;
        try {
            if (this.f6572i == null) {
                str = "CustomGeofenAction";
                str2 = "Location listener is null , do nothing!";
            } else if (this.f6566c != null) {
                this.f6566c.removeUpdates(this.f6572i);
            } else {
                str = "CustomGeofenAction";
                str2 = "locationManager is null , do nothing!";
            }
            Logger.m18388w(str, str2);
        } catch (Throwable th) {
            Logger.m18388w("CustomGeofenAction", "remove location listener failed  e:" + th.getMessage());
        }
    }

    /* renamed from: d */
    private void m18534d(C1344b bVar) {
        long currentTimeMillis = System.currentTimeMillis();
        bVar.f6591o = currentTimeMillis;
        Date date = new Date(currentTimeMillis);
        String format = C1333i.m18576a("yyyy-DDD").format(date);
        if (format.equals(bVar.f6594r)) {
            bVar.f6595s++;
        } else {
            bVar.f6594r = format;
            bVar.f6595s = 1;
        }
        String format2 = C1333i.m18576a("yyyy-ww").format(date);
        if (format2.equals(bVar.f6592p)) {
            bVar.f6593q++;
            return;
        }
        bVar.f6592p = format2;
        bVar.f6593q = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m18533e() {
        Logger.m18398d("CustomGeofenAction", "try locate...");
        if (!C1396b.m18278b(this.f6597a, this.f6566c)) {
            Logger.m18397dd("CustomGeofenAction", "No enabled provider");
            return;
        }
        Logger.m18398d("CustomGeofenAction", "sdk int:" + Build.VERSION.SDK_INT + ",targetSdkVersion:" + this.f6597a.getApplicationInfo().targetSdkVersion);
        if (C1398d.m18275a().m18260c() <= 0) {
            mo18520a();
        } else if (this.f6573j.get()) {
            Logger.m18398d("CustomGeofenAction", "isLocating...");
        } else {
            m18530f();
        }
    }

    /* renamed from: e */
    private boolean m18531e(C1344b bVar) {
        if (bVar.f6591o <= 0) {
            return true;
        }
        if (!bVar.f6580d) {
            Logger.m18398d("CustomGeofenAction", "can't repeat geofence");
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (bVar.f6590n <= 0 || bVar.f6591o <= 0 || currentTimeMillis >= bVar.f6591o + (bVar.f6590n * AidConstants.EVENT_REQUEST_STARTED)) {
            if (bVar.f6589m > 0 && !TextUtils.isEmpty(bVar.f6594r)) {
                if (bVar.f6594r.equals(C1333i.m18576a("yyyy-DDD").format(new Date(currentTimeMillis))) && bVar.f6595s >= bVar.f6589m) {
                    Logger.m18398d("CustomGeofenAction", "today already repeat enough:" + bVar.f6595s + "/" + bVar.f6589m);
                    return false;
                }
            }
            if (bVar.f6588l > 0 && !TextUtils.isEmpty(bVar.f6592p)) {
                if (bVar.f6592p.equals(C1333i.m18576a("yyyy-ww").format(new Date(currentTimeMillis))) && bVar.f6593q >= bVar.f6588l) {
                    Logger.m18398d("CustomGeofenAction", "this week already repeat enough:" + bVar.f6593q + "/" + bVar.f6588l);
                    return false;
                }
            }
            return true;
        }
        Logger.m18398d("CustomGeofenAction", "in " + bVar.f6590n + "s, can't repeat geofence");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0085 A[Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9, TryCatch #2 {SecurityException -> 0x00c9, Throwable -> 0x00b1, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x0014, B:8:0x001a, B:10:0x0021, B:12:0x0033, B:13:0x0037, B:15:0x0046, B:18:0x0055, B:19:0x0058, B:22:0x0065, B:24:0x0085, B:26:0x008d, B:27:0x00a9), top: B:32:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008d A[Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9, TryCatch #2 {SecurityException -> 0x00c9, Throwable -> 0x00b1, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x0014, B:8:0x001a, B:10:0x0021, B:12:0x0033, B:13:0x0037, B:15:0x0046, B:18:0x0055, B:19:0x0058, B:22:0x0065, B:24:0x0085, B:26:0x008d, B:27:0x00a9), top: B:32:0x0000 }] */
    @android.annotation.SuppressLint({"MissingPermission"})
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m18530f() {
        /*
            r8 = this;
            android.location.LocationManager r0 = r8.f6566c     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            if (r0 == 0) goto L_0x00a9
            android.content.Context r0 = r8.f6597a     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            android.location.LocationManager r1 = r8.f6566c     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            android.location.Location r0 = cn.jpush.android.p155o.C1396b.m18279a(r0, r1)     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            long r1 = java.lang.System.currentTimeMillis()     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            r3 = 0
            if (r0 == 0) goto L_0x0019
            long r5 = r0.getTime()     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            goto L_0x001a
        L_0x0019:
            r5 = r3
        L_0x001a:
            long r1 = r1 - r5
            r5 = 30000(0x7530, double:1.4822E-319)
            int r7 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r7 >= 0) goto L_0x0046
            java.lang.String r1 = "CustomGeofenAction"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            r2.<init>()     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            java.lang.String r5 = "need not restart gpslocation,the time with last:"
            r2.append(r5)     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            long r5 = java.lang.System.currentTimeMillis()     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            if (r0 == 0) goto L_0x0037
            long r3 = r0.getTime()     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
        L_0x0037:
            long r5 = r5 - r3
            r2.append(r5)     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            java.lang.String r2 = r2.toString()     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            cn.jpush.android.helper.Logger.m18397dd(r1, r2)     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            r8.m18545a(r0)     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            return
        L_0x0046:
            r0 = 0
            r8.f6570g = r0     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            android.location.LocationManager r0 = r8.f6566c     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            java.lang.String r1 = "gps"
            boolean r0 = r0.isProviderEnabled(r1)     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            if (r0 == 0) goto L_0x0058
            java.lang.String r0 = "gps"
        L_0x0055:
            r8.f6570g = r0     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            goto L_0x0065
        L_0x0058:
            android.location.LocationManager r0 = r8.f6566c     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            java.lang.String r1 = "network"
            boolean r0 = r0.isProviderEnabled(r1)     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            if (r0 == 0) goto L_0x0065
            java.lang.String r0 = "network"
            goto L_0x0055
        L_0x0065:
            java.lang.String r0 = "CustomGeofenAction"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            r1.<init>()     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            java.lang.String r2 = "provider "
            r1.append(r2)     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            java.lang.String r2 = r8.f6570g     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            r1.append(r2)     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            java.lang.String r1 = r1.toString()     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            cn.jpush.android.helper.Logger.m18398d(r0, r1)     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            java.lang.String r0 = r8.f6570g     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            if (r0 == 0) goto L_0x008d
            java.lang.String r0 = "CustomGeofenAction"
            java.lang.String r1 = "not gps nor network provider,stop scan geofence"
            cn.jpush.android.helper.Logger.m18397dd(r0, r1)     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            return
        L_0x008d:
            java.util.concurrent.atomic.AtomicBoolean r0 = r8.f6573j     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            r1 = 1
            r0.set(r1)     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            android.location.LocationManager r2 = r8.f6566c     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            java.lang.String r3 = r8.f6570g     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            r4 = 2000(0x7d0, double:9.88E-321)
            r6 = 0
            android.location.LocationListener r7 = r8.f6572i     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            r2.requestLocationUpdates(r3, r4, r6, r7)     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            android.os.Handler r0 = r8.f6567d     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            r1 = 1001(0x3e9, float:1.403E-42)
            long r2 = r8.f6569f     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            r0.sendEmptyMessageDelayed(r1, r2)     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            goto L_0x00d0
        L_0x00a9:
            java.lang.String r0 = "CustomGeofenAction"
            java.lang.String r1 = "locationManager is null"
            cn.jpush.android.helper.Logger.m18387ww(r0, r1)     // Catch: Throwable -> 0x00b1, SecurityException -> 0x00c9
            goto L_0x00d0
        L_0x00b1:
            r0 = move-exception
            java.lang.String r1 = "CustomGeofenAction"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "The provider is illegal argument!"
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            cn.jpush.android.helper.Logger.m18387ww(r1, r0)
            goto L_0x00d0
        L_0x00c9:
            java.lang.String r0 = "CustomGeofenAction"
            java.lang.String r1 = "No suitable permission when get last known location!"
            cn.jpush.android.helper.Logger.m18387ww(r0, r1)
        L_0x00d0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p142b.C1340a.m18530f():void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jpush.android.p142b.AbstractC1345c
    /* renamed from: a */
    public synchronized void mo18520a() {
        Logger.m18397dd("CustomGeofenAction", "geofence size:" + C1398d.m18275a().m18260c());
        Logger.m18397dd("CustomGeofenAction", "stop listen geofence");
        if (this.f6571h) {
            if (this.f6567d != null) {
                this.f6567d.removeMessages(AidConstants.EVENT_REQUEST_STARTED);
            }
            this.f6571h = false;
        }
    }

    @Override // cn.jpush.android.p142b.AbstractC1345c
    /* renamed from: a */
    public void mo18519a(long j) {
        Logger.m18397dd("CustomGeofenAction", "Set geofence interval " + j);
        this.f6568e = j;
        this.f6565b = j;
        C1352a.m18479b(this.f6597a, j);
    }

    @Override // cn.jpush.android.p142b.AbstractC1345c
    /* renamed from: a */
    protected void mo18517a(C1344b bVar) {
        Handler handler;
        Logger.m18397dd("CustomGeofenAction", "Geofence create success, id=" + bVar.f6577a);
        if (this.f6571h && (handler = this.f6567d) != null) {
            handler.sendEmptyMessage(1002);
        }
    }

    @Override // cn.jpush.android.p142b.AbstractC1345c
    /* renamed from: a */
    protected void mo18516a(C1344b bVar, C1344b bVar2) {
        Handler handler;
        Logger.m18397dd("CustomGeofenAction", "Geofence update success, id=" + bVar.f6577a);
        if (this.f6571h && (handler = this.f6567d) != null) {
            handler.sendEmptyMessage(1002);
        }
    }

    @Override // cn.jpush.android.p142b.AbstractC1345c
    /* renamed from: b */
    public synchronized void mo18515b() {
        Logger.m18397dd("CustomGeofenAction", "start listen geofence");
        if (!C1352a.m18451n(this.f6597a)) {
            Logger.m18387ww("CustomGeofenAction", "lbs is disable!");
        } else if (this.f6571h) {
            Logger.m18391ii("CustomGeofenAction", "geofence is running!");
        } else if (C1398d.m18275a().m18260c() == 0) {
            Logger.m18397dd("CustomGeofenAction", "No geofence,not need listen");
        } else {
            if (this.f6567d == null) {
                m18538c();
            }
            m18540b(0L);
            this.f6571h = true;
        }
    }

    @Override // cn.jpush.android.p142b.AbstractC1345c
    /* renamed from: b */
    protected void mo18514b(C1344b bVar) {
        Logger.m18397dd("CustomGeofenAction", "Geofence delete success, id=" + bVar.f6577a);
    }
}
