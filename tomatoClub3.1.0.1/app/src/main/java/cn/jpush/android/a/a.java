package cn.jpush.android.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Handler;
import android.text.TextUtils;
import cn.jiguang.api.MultiSpHelper;
import cn.jpush.android.data.b;
import cn.jpush.android.e.e;
import cn.jpush.android.e.g;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class a extends e {
    private static volatile Object j = new Object();
    private long d;
    private LocationManager e;
    private Handler f;
    private long g;
    private String i;
    private long h = 20000;
    private boolean k = false;
    @SuppressLint({"MissingPermission"})
    private LocationListener l = new b(this);

    public a(Context context) {
        super(context);
        this.g = 900000L;
        this.e = (LocationManager) context.getSystemService("location");
        this.g = MultiSpHelper.getLong(context, "geofence_interval", 900000L);
        this.d = MultiSpHelper.getLong(context, "geofence_interval", -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Location location) {
        boolean z;
        g.a("CustomGeofenAction", "current location:" + location);
        Handler handler = this.f;
        if (handler != null && handler.hasMessages(1001)) {
            this.f.removeMessages(1001);
        }
        if (location != null) {
            double longitude = location.getLongitude();
            double latitude = location.getLatitude();
            boolean z2 = false;
            Iterator<Map.Entry<String, cn.jpush.android.data.a>> it2 = this.b.entrySet().iterator();
            while (it2.hasNext()) {
                cn.jpush.android.data.a value = it2.next().getValue();
                if (value.P * 1000 <= System.currentTimeMillis()) {
                    g.a("CustomGeofenAction", "Out of date geofence " + value.K);
                    it2.remove();
                } else {
                    double d = latitude;
                    latitude = latitude;
                    double a = e.a(longitude, d, value.Q, value.R);
                    g.a("CustomGeofenAction", value.K + " distance to center:" + a);
                    String str = a <= ((double) value.L) ? "in" : "out";
                    if (Math.abs(a - value.L) < 1000.0d) {
                        z2 = true;
                    }
                    if (!str.equals(value.S)) {
                        if (value.S != null && str.equals(value.M) && !str.equals(value.S) && ((z = value.N) || (!z && !value.O))) {
                            value.O = true;
                            b(value);
                            if (!value.N) {
                                g.a("CustomGeofenAction", "No repeat geofence " + value.K);
                                this.b.remove(value.K);
                                c();
                                c(value);
                            }
                        }
                        value.S = str;
                    }
                }
            }
            if (this.d == -1) {
                this.g = z2 ? 180000L : 900000L;
            }
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j2) {
        g.a("CustomGeofenAction", "Scan geofence after " + j2 + "ms");
        Handler handler = this.f;
        if (handler != null) {
            if (handler.hasMessages(1000)) {
                this.f.removeMessages(1000);
            }
            this.f.sendEmptyMessageDelayed(1000, j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076 A[Catch: all -> 0x00e5, SecurityException -> 0x00f8, TryCatch #2 {SecurityException -> 0x00f8, all -> 0x00e5, blocks: (B:14:0x002e, B:16:0x0032, B:19:0x004c, B:22:0x0054, B:25:0x005c, B:35:0x0070, B:37:0x0076, B:39:0x007c, B:41:0x0083, B:43:0x0090, B:44:0x0094, B:46:0x00a3, B:48:0x00ae, B:49:0x00b1, B:51:0x00b9, B:52:0x00bb, B:54:0x00c3, B:56:0x00c9, B:57:0x00df), top: B:64:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0083 A[Catch: all -> 0x00e5, SecurityException -> 0x00f8, TryCatch #2 {SecurityException -> 0x00f8, all -> 0x00e5, blocks: (B:14:0x002e, B:16:0x0032, B:19:0x004c, B:22:0x0054, B:25:0x005c, B:35:0x0070, B:37:0x0076, B:39:0x007c, B:41:0x0083, B:43:0x0090, B:44:0x0094, B:46:0x00a3, B:48:0x00ae, B:49:0x00b1, B:51:0x00b9, B:52:0x00bb, B:54:0x00c3, B:56:0x00c9, B:57:0x00df), top: B:64:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a3 A[Catch: all -> 0x00e5, SecurityException -> 0x00f8, TryCatch #2 {SecurityException -> 0x00f8, all -> 0x00e5, blocks: (B:14:0x002e, B:16:0x0032, B:19:0x004c, B:22:0x0054, B:25:0x005c, B:35:0x0070, B:37:0x0076, B:39:0x007c, B:41:0x0083, B:43:0x0090, B:44:0x0094, B:46:0x00a3, B:48:0x00ae, B:49:0x00b1, B:51:0x00b9, B:52:0x00bb, B:54:0x00c3, B:56:0x00c9, B:57:0x00df), top: B:64:0x002e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void c(a aVar) {
        if (!cn.jpush.android.e.a.b(aVar.a, "android.permission.ACCESS_FINE_LOCATION")) {
            g.a("CustomGeofenAction", "No location permission!");
        } else if (!aVar.d()) {
            g.a("CustomGeofenAction", "No enabled provider");
        } else if (aVar.b.size() <= 0) {
            aVar.a();
        } else {
            try {
                if (aVar.e != null) {
                    Location lastKnownLocation = aVar.e.getLastKnownLocation("gps");
                    Location lastKnownLocation2 = aVar.e.getLastKnownLocation("network");
                    Location lastKnownLocation3 = aVar.e.getLastKnownLocation("passive");
                    long j2 = 0;
                    long time = lastKnownLocation == null ? 0L : lastKnownLocation.getTime();
                    long time2 = lastKnownLocation2 == null ? 0L : lastKnownLocation2.getTime();
                    long time3 = lastKnownLocation3 == null ? 0L : lastKnownLocation3.getTime();
                    if (time > time2) {
                        if (time > time3) {
                            if (System.currentTimeMillis() - (lastKnownLocation == null ? lastKnownLocation.getTime() : 0L) >= 30000) {
                                StringBuilder sb = new StringBuilder("need not restart gpslocation,the time with last:");
                                long currentTimeMillis = System.currentTimeMillis();
                                if (lastKnownLocation != null) {
                                    j2 = lastKnownLocation.getTime();
                                }
                                sb.append(currentTimeMillis - j2);
                                g.a("CustomGeofenAction", sb.toString());
                                aVar.a(lastKnownLocation);
                                return;
                            }
                            aVar.i = null;
                            if (aVar.e.isProviderEnabled("gps")) {
                                aVar.i = "gps";
                            } else if (aVar.e.isProviderEnabled("network")) {
                                aVar.i = "network";
                            }
                            if (TextUtils.isEmpty(aVar.i)) {
                                g.a("CustomGeofenAction", "not gps nor network provider,stop scan geofence");
                                return;
                            }
                            aVar.e.requestLocationUpdates(aVar.i, 2000L, 0.0f, aVar.l);
                            aVar.f.sendEmptyMessageDelayed(1001, aVar.h);
                            return;
                        }
                        lastKnownLocation = lastKnownLocation3;
                        if (System.currentTimeMillis() - (lastKnownLocation == null ? lastKnownLocation.getTime() : 0L) >= 30000) {
                        }
                    } else {
                        if (time2 > time3) {
                            lastKnownLocation = lastKnownLocation2;
                            if (System.currentTimeMillis() - (lastKnownLocation == null ? lastKnownLocation.getTime() : 0L) >= 30000) {
                            }
                        }
                        lastKnownLocation = lastKnownLocation3;
                        if (System.currentTimeMillis() - (lastKnownLocation == null ? lastKnownLocation.getTime() : 0L) >= 30000) {
                        }
                    }
                } else {
                    g.c("CustomGeofenAction", "locationManager is null");
                }
            } catch (SecurityException unused) {
                g.c("CustomGeofenAction", "No suitable permission when get last known location!");
            } catch (Throwable th) {
                g.c("CustomGeofenAction", "The provider is illegal argument!" + th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void d(a aVar) {
        try {
            if (aVar.l != null && aVar.e != null) {
                aVar.e.removeUpdates(aVar.l);
            }
        } catch (Throwable unused) {
        }
    }

    private boolean d() {
        String str;
        try {
            if (this.e == null) {
                return false;
            }
            if (this.e.isProviderEnabled("gps") || this.e.isProviderEnabled("network")) {
                return true;
            }
            return this.e.isProviderEnabled("passive");
        } catch (IllegalArgumentException unused) {
            str = "The provider [gps] is illegal argument!";
            g.c("CustomGeofenAction", str);
            return false;
        } catch (SecurityException unused2) {
            str = "No suitable permission is present when get GPS_PROVIDER!";
            g.c("CustomGeofenAction", str);
            return false;
        } catch (Throwable th) {
            str = "Check GPS enable failed:" + th;
            g.c("CustomGeofenAction", str);
            return false;
        }
    }

    @Override // cn.jpush.android.a.e
    protected final synchronized void a() {
        g.a("CustomGeofenAction", "geofence size:" + this.b.size());
        g.a("CustomGeofenAction", "stop listen geofence");
        if (this.k) {
            if (this.f != null) {
                this.f.removeMessages(1000);
            }
            this.k = false;
        }
    }

    @Override // cn.jpush.android.a.e
    public final void a(long j2) {
        g.a("CustomGeofenAction", "Set geofence interval " + j2);
        this.g = j2;
        this.d = j2;
        MultiSpHelper.commitLong(this.a, "geofence_interval", j2);
    }

    @Override // cn.jpush.android.a.e
    protected final void a(b bVar) {
        g.a("CustomGeofenAction", "Geofence create success " + bVar.K);
        b(0L);
    }

    @Override // cn.jpush.android.a.e
    public final synchronized void b() {
        g.a("CustomGeofenAction", "start listen geofence");
        if (this.k) {
            g.b("CustomGeofenAction", "geofence is running!");
        } else if (this.b.size() == 0) {
            g.a("CustomGeofenAction", "No geofence,not need listen");
        } else {
            if (this.f == null) {
                c cVar = new c(this, "CustomGeofenAction");
                cVar.start();
                this.f = new d(this, cVar.getLooper());
            }
            this.f.sendEmptyMessage(1000);
            this.k = true;
        }
    }

    @Override // cn.jpush.android.a.e
    protected final void b(b bVar) {
        g.a("CustomGeofenAction", "Geofence update success " + bVar.K);
        b(0L);
    }

    @Override // cn.jpush.android.a.e
    protected final void c(b bVar) {
        g.a("CustomGeofenAction", "Geofence delete success " + bVar.K);
    }
}
