package cn.jiguang.a.a.b;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Message;
import cn.jiguang.d.a.a;
import cn.jiguang.d.a.d;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class c {
    private LocationManager a;
    private e b;
    private f d;
    private String c = "";
    private final LocationListener e = new d(this);

    public c(Context context, f fVar) {
        this.a = (LocationManager) context.getSystemService("location");
        this.d = fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Location location, String str, boolean z) {
        JSONObject f;
        if (location != null) {
            try {
                double latitude = location.getLatitude();
                double longitude = location.getLongitude();
                if (e.a(latitude, longitude)) {
                    this.b = new e(latitude, longitude, location.getAltitude(), location.getBearing(), location.getAccuracy(), str, a.a(location.getTime()), z);
                    if (this.b != null && (f = this.b.f()) != null) {
                        d.b(f.toString());
                        return;
                    }
                    return;
                }
                a("latitude(" + latitude + ") or longitude(" + longitude + ") is invalid");
            } catch (Exception e) {
                a("update exception" + e.getMessage());
            }
        } else {
            a("update location is null");
        }
    }

    private void a(String str) {
        this.b = new e(str);
    }

    private boolean c() {
        try {
            if (this.a == null) {
                return false;
            }
            if (!this.a.isProviderEnabled("gps") && !this.a.isProviderEnabled("network")) {
                if (!this.a.isProviderEnabled("passive")) {
                    return false;
                }
            }
            return true;
        } catch (IllegalArgumentException | SecurityException | Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        e();
        f fVar = this.d;
        if (fVar != null) {
            Handler handler = fVar.b;
            if (handler != null) {
                if (handler.hasMessages(1004)) {
                    this.d.b.removeMessages(1004);
                }
                if (this.d.b.hasMessages(1003)) {
                    this.d.b.removeMessages(1003);
                }
                if (this.d.b.hasMessages(1001)) {
                    this.d.b.removeMessages(1001);
                }
                if (this.d.b.hasMessages(1005)) {
                    this.d.b.removeMessages(1005);
                }
            }
            this.d.b();
            return;
        }
        cn.jiguang.e.c.c("GpsInfoManager", "cellLocationManager is null,please check it");
    }

    private void e() {
        try {
            if (this.e != null && this.a != null) {
                this.a.removeUpdates(this.e);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final e a() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006a A[Catch: Exception -> 0x00b7, SecurityException -> 0x00bb, TryCatch #2 {SecurityException -> 0x00bb, Exception -> 0x00b7, blocks: (B:12:0x0026, B:14:0x002a, B:17:0x0044, B:20:0x004c, B:23:0x0054, B:34:0x006a, B:36:0x0071, B:38:0x007b, B:39:0x007f, B:41:0x0086, B:42:0x008a, B:44:0x0094, B:45:0x0098, B:46:0x009e, B:48:0x00a6, B:49:0x00ab), top: B:55:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b A[Catch: Exception -> 0x00b7, SecurityException -> 0x00bb, TryCatch #2 {SecurityException -> 0x00bb, Exception -> 0x00b7, blocks: (B:12:0x0026, B:14:0x002a, B:17:0x0044, B:20:0x004c, B:23:0x0054, B:34:0x006a, B:36:0x0071, B:38:0x007b, B:39:0x007f, B:41:0x0086, B:42:0x008a, B:44:0x0094, B:45:0x0098, B:46:0x009e, B:48:0x00a6, B:49:0x00ab), top: B:55:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008a A[Catch: Exception -> 0x00b7, SecurityException -> 0x00bb, TryCatch #2 {SecurityException -> 0x00bb, Exception -> 0x00b7, blocks: (B:12:0x0026, B:14:0x002a, B:17:0x0044, B:20:0x004c, B:23:0x0054, B:34:0x006a, B:36:0x0071, B:38:0x007b, B:39:0x007f, B:41:0x0086, B:42:0x008a, B:44:0x0094, B:45:0x0098, B:46:0x009e, B:48:0x00a6, B:49:0x00ab), top: B:55:0x0026 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Context context) {
        long currentTimeMillis;
        f fVar;
        String str;
        if (this.d.a) {
            str = "skip gps collect";
        } else if (!cn.jiguang.g.a.a(context, "android.permission.ACCESS_FINE_LOCATION")) {
            str = "no permission";
        } else if (c()) {
            try {
                if (this.a != null) {
                    Location lastKnownLocation = this.a.getLastKnownLocation("gps");
                    Location lastKnownLocation2 = this.a.getLastKnownLocation("network");
                    Location lastKnownLocation3 = this.a.getLastKnownLocation("passive");
                    long j = 0;
                    long time = lastKnownLocation == null ? 0L : lastKnownLocation.getTime();
                    long time2 = lastKnownLocation2 == null ? 0L : lastKnownLocation2.getTime();
                    long time3 = lastKnownLocation3 == null ? 0L : lastKnownLocation3.getTime();
                    if (time > time2) {
                        if (time > time3) {
                            a(lastKnownLocation, lastKnownLocation == null ? lastKnownLocation.getProvider() : "", true);
                            currentTimeMillis = System.currentTimeMillis();
                            if (lastKnownLocation != null) {
                                j = lastKnownLocation.getTime();
                            }
                            if (currentTimeMillis - j >= 30000) {
                                if (this.a.isProviderEnabled("network")) {
                                    this.c = "network";
                                    fVar = this.d;
                                } else if (this.a.isProviderEnabled("gps")) {
                                    this.c = "gps";
                                    fVar = this.d;
                                } else {
                                    this.c = "network";
                                    this.d.b.sendEmptyMessage(1004);
                                    return;
                                }
                                fVar.b.sendEmptyMessage(1003);
                                return;
                            }
                        }
                        lastKnownLocation = lastKnownLocation3;
                        a(lastKnownLocation, lastKnownLocation == null ? lastKnownLocation.getProvider() : "", true);
                        currentTimeMillis = System.currentTimeMillis();
                        if (lastKnownLocation != null) {
                        }
                        if (currentTimeMillis - j >= 30000) {
                        }
                    } else {
                        if (time2 > time3) {
                            lastKnownLocation = lastKnownLocation2;
                            a(lastKnownLocation, lastKnownLocation == null ? lastKnownLocation.getProvider() : "", true);
                            currentTimeMillis = System.currentTimeMillis();
                            if (lastKnownLocation != null) {
                            }
                            if (currentTimeMillis - j >= 30000) {
                            }
                        }
                        lastKnownLocation = lastKnownLocation3;
                        a(lastKnownLocation, lastKnownLocation == null ? lastKnownLocation.getProvider() : "", true);
                        currentTimeMillis = System.currentTimeMillis();
                        if (lastKnownLocation != null) {
                        }
                        if (currentTimeMillis - j >= 30000) {
                        }
                    }
                }
                d();
                return;
            } catch (SecurityException unused) {
                d();
                return;
            } catch (Exception unused2) {
                d();
                return;
            }
        } else {
            a("no enabled provider");
            this.d.b();
            return;
        }
        a(str);
        this.d.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void a(Message message) {
        int i = 1001;
        switch (message.what) {
            case 1001:
                try {
                    if (this.c == null || !this.c.equals("network")) {
                        d();
                        return;
                    }
                    this.c = "gps";
                    e();
                    this.a.requestLocationUpdates(this.c, 2000L, 0.0f, this.e);
                    this.d.b.sendEmptyMessageDelayed(1001, 10000L);
                    return;
                } catch (Throwable unused) {
                    d();
                    return;
                }
            case 1002:
            default:
                return;
            case 1003:
                break;
            case 1004:
                i = 1005;
                break;
            case 1005:
                d();
                return;
        }
        try {
            this.a.requestLocationUpdates(this.c, 2000L, 0.0f, this.e);
            this.d.b.sendEmptyMessageDelayed(i, 20000L);
        } catch (SecurityException unused2) {
            d();
        } catch (Throwable unused3) {
            d();
        }
    }

    public final void b() {
        this.b = null;
    }
}
