package com.amap.api.p213a.p214a;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.autonavi.amap.mapcore.Inner_3dMap_location;
import com.autonavi.amap.mapcore.Inner_3dMap_locationOption;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.amap.api.a.a.ko */
/* loaded from: classes.dex */
public final class MapLocationService {

    /* renamed from: m */
    private static int f10443m = 200;

    /* renamed from: n */
    private static boolean f10444n = true;

    /* renamed from: a */
    Context f10445a;

    /* renamed from: f */
    Handler f10450f;

    /* renamed from: i */
    Inner_3dMap_locationOption f10453i;

    /* renamed from: b */
    MapGpsLocation f10446b = null;

    /* renamed from: c */
    MapNetLocation f10447c = null;

    /* renamed from: d */
    HandlerThreadC2178b f10448d = null;

    /* renamed from: e */
    Handler f10449e = null;

    /* renamed from: g */
    boolean f10451g = false;

    /* renamed from: h */
    boolean f10452h = false;

    /* renamed from: j */
    final int f10454j = 500;

    /* renamed from: k */
    final int f10455k = 30;

    /* renamed from: o */
    private JSONArray f10457o = null;

    /* renamed from: l */
    Object f10456l = new Object();

    /* compiled from: MapLocationService.java */
    /* renamed from: com.amap.api.a.a.ko$a */
    /* loaded from: classes.dex */
    public class HandlerC2177a extends Handler {
        public HandlerC2177a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what == 1) {
                MapLocationService.this.m14264b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MapLocationService.java */
    /* renamed from: com.amap.api.a.a.ko$b */
    /* loaded from: classes.dex */
    public static class HandlerThreadC2178b extends HandlerThread {
        public HandlerThreadC2178b(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread
        protected final void onLooperPrepared() {
            super.onLooperPrepared();
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable unused) {
            }
        }
    }

    public MapLocationService(Context context, Handler handler) {
        this.f10445a = null;
        this.f10450f = null;
        this.f10453i = null;
        try {
            if (context != null) {
                this.f10445a = context.getApplicationContext();
                this.f10450f = handler;
                this.f10453i = new Inner_3dMap_locationOption();
                m14260f();
                m14261e();
                return;
            }
            throw new IllegalArgumentException("Context参数不能为null");
        } catch (Throwable th) {
            C2184lb.m14130a(th, "LocationService", "<init>");
        }
    }

    /* renamed from: a */
    private void m14266a(Inner_3dMap_location inner_3dMap_location) {
        try {
            if (f10444n && inner_3dMap_location != null && inner_3dMap_location.getErrorCode() == 0 && inner_3dMap_location.getLocationType() == 1) {
                if (this.f10457o == null) {
                    this.f10457o = new JSONArray();
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("lon", inner_3dMap_location.getLongitude());
                jSONObject.put("lat", inner_3dMap_location.getLatitude());
                jSONObject.put("type", 0);
                jSONObject.put("timestamp", C2187le.m14111a());
                this.f10457o = this.f10457o.put(jSONObject);
                if (this.f10457o.length() >= f10443m) {
                    m14258h();
                }
            }
        } catch (Throwable th) {
            C2184lb.m14130a(th, "LocationService", "recordOfflineLocLog");
        }
    }

    /* renamed from: e */
    private void m14261e() {
        this.f10448d = new HandlerThreadC2178b("locServiceAction");
        this.f10448d.setPriority(5);
        this.f10448d.start();
        this.f10449e = new HandlerC2177a(this.f10448d.getLooper());
    }

    /* renamed from: f */
    private void m14260f() {
        try {
            if (this.f10453i == null) {
                this.f10453i = new Inner_3dMap_locationOption();
            }
            if (!this.f10452h) {
                this.f10446b = new MapGpsLocation(this.f10445a);
                this.f10447c = new MapNetLocation(this.f10445a);
                this.f10447c.m14250a(this.f10453i);
                m14259g();
                this.f10452h = true;
            }
        } catch (Throwable th) {
            C2184lb.m14130a(th, "LocationService", "init");
        }
    }

    /* renamed from: g */
    private void m14259g() {
        try {
            f10444n = C2185ld.m14115b(this.f10445a, "maploc", "ue");
            int a = C2185ld.m14118a(this.f10445a, "maploc", "opn");
            f10443m = a;
            if (a > 500) {
                f10443m = 500;
            }
            if (f10443m < 30) {
                f10443m = 30;
            }
        } catch (Throwable th) {
            C2184lb.m14130a(th, "LocationService", "getSPConfig");
        }
    }

    /* renamed from: h */
    private synchronized void m14258h() {
        try {
            if (this.f10457o != null && this.f10457o.length() > 0) {
                OfflineLocManager.m14364a(new OfflineLocEntity(this.f10445a, C2184lb.m14129b(), this.f10457o.toString()), this.f10445a);
                this.f10457o = null;
            }
        } catch (Throwable th) {
            C2184lb.m14130a(th, "LocationService", "writeOfflineLog");
        }
    }

    /* renamed from: i */
    private void m14257i() {
        synchronized (this.f10456l) {
            if (this.f10449e != null) {
                this.f10449e.removeCallbacksAndMessages(null);
            }
            this.f10449e = null;
        }
    }

    /* renamed from: j */
    private void m14256j() {
        synchronized (this.f10456l) {
            if (this.f10449e != null) {
                this.f10449e.removeMessages(1);
            }
        }
    }

    /* renamed from: a */
    public final void m14267a() {
        try {
            m14260f();
            if (!this.f10453i.getLocationMode().equals(Inner_3dMap_locationOption.Inner_3dMap_Enum_LocationMode.Battery_Saving) && !this.f10451g) {
                this.f10451g = true;
                this.f10446b.m14303a();
            }
            if (this.f10449e != null) {
                this.f10449e.sendEmptyMessage(1);
            }
        } catch (Throwable th) {
            C2184lb.m14130a(th, "LocationService", "getLocation");
        }
    }

    /* renamed from: a */
    public final void m14265a(Inner_3dMap_locationOption inner_3dMap_locationOption) {
        this.f10453i = inner_3dMap_locationOption;
        if (this.f10453i == null) {
            this.f10453i = new Inner_3dMap_locationOption();
        }
        MapNetLocation kpVar = this.f10447c;
        if (kpVar != null) {
            kpVar.m14250a(inner_3dMap_locationOption);
        }
    }

    /* renamed from: b */
    final void m14264b() {
        Inner_3dMap_location inner_3dMap_location = null;
        try {
            if (this.f10453i.getLocationMode().equals(Inner_3dMap_locationOption.Inner_3dMap_Enum_LocationMode.Battery_Saving) && this.f10451g) {
                this.f10446b.m14302b();
                this.f10451g = false;
            }
            if (this.f10446b.m14301c()) {
                inner_3dMap_location = this.f10446b.m14300d();
            } else if (!this.f10453i.getLocationMode().equals(Inner_3dMap_locationOption.Inner_3dMap_Enum_LocationMode.Device_Sensors)) {
                inner_3dMap_location = this.f10447c.m14255a();
            }
            if (!(this.f10450f == null || inner_3dMap_location == null)) {
                Message obtain = Message.obtain();
                obtain.obj = inner_3dMap_location;
                obtain.what = 1;
                this.f10450f.sendMessage(obtain);
            }
            m14266a(inner_3dMap_location);
        } catch (Throwable th) {
            C2184lb.m14130a(th, "LocationService", "doGetLocation");
        }
    }

    /* renamed from: c */
    public final void m14263c() {
        this.f10451g = false;
        try {
            m14256j();
            if (this.f10446b != null) {
                this.f10446b.m14302b();
            }
        } catch (Throwable th) {
            C2184lb.m14130a(th, "LocationService", "stopLocation");
        }
    }

    /* renamed from: d */
    public final void m14262d() {
        try {
            m14263c();
            m14257i();
            if (this.f10448d != null) {
                if (Build.VERSION.SDK_INT >= 18) {
                    Reflect.m14126a(this.f10448d, HandlerThread.class, "quitSafely", new Object[0]);
                } else {
                    this.f10448d.quit();
                }
            }
            this.f10448d = null;
            this.f10447c.m14249b();
            this.f10451g = false;
            this.f10452h = false;
            m14258h();
        } catch (Throwable th) {
            C2184lb.m14130a(th, "LocationService", "destroy");
        }
    }
}
