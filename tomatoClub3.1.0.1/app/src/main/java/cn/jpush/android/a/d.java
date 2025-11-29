package cn.jpush.android.a;

import android.annotation.SuppressLint;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import cn.jpush.android.e.g;

/* loaded from: classes.dex */
final class d extends Handler {
    final /* synthetic */ a a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a aVar, Looper looper) {
        super(looper);
        this.a = aVar;
    }

    @Override // android.os.Handler
    @SuppressLint({"MissingPermission"})
    public final void handleMessage(Message message) {
        long j;
        String str;
        String str2;
        LocationManager locationManager;
        String str3;
        LocationManager locationManager2;
        String str4;
        LocationListener locationListener;
        Handler handler;
        long j2;
        int i = message.what;
        if (i == 1000) {
            a aVar = this.a;
            j = aVar.g;
            aVar.b(j);
            a.c(this.a);
        } else if (i == 1001) {
            a.d(this.a);
            try {
                str = this.a.i;
                if (str != null) {
                    str2 = this.a.i;
                    if (str2.equals("gps")) {
                        g.a("CustomGeofenAction", "GPS provider time out!");
                        this.a.i = "network";
                        locationManager = this.a.e;
                        str3 = this.a.i;
                        if (!locationManager.isProviderEnabled(str3)) {
                            g.a("CustomGeofenAction", "Network provider is disabled");
                            return;
                        }
                        locationManager2 = this.a.e;
                        str4 = this.a.i;
                        locationListener = this.a.l;
                        locationManager2.requestLocationUpdates(str4, 2000L, 0.0f, locationListener);
                        handler = this.a.f;
                        j2 = this.a.h;
                        handler.sendEmptyMessageDelayed(1001, j2 / 2);
                        return;
                    }
                }
                g.a("CustomGeofenAction", "Network provider time out!");
            } catch (Throwable th) {
                g.a("CustomGeofenAction", "request location error#" + th);
            }
        }
    }
}
