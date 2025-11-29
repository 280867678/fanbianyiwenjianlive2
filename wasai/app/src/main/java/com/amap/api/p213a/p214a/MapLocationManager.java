package com.amap.api.p213a.p214a;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.autonavi.amap.mapcore.Inner_3dMap_location;
import com.autonavi.amap.mapcore.Inner_3dMap_locationListener;
import com.autonavi.amap.mapcore.Inner_3dMap_locationManagerBase;
import com.autonavi.amap.mapcore.Inner_3dMap_locationOption;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.amap.api.a.a.kj */
/* loaded from: classes.dex */
public class MapLocationManager implements Inner_3dMap_locationManagerBase {

    /* renamed from: a */
    Context f10419a;

    /* renamed from: b */
    ArrayList<Inner_3dMap_locationListener> f10420b = new ArrayList<>();

    /* renamed from: c */
    Object f10421c = new Object();

    /* renamed from: d */
    Handler f10422d = null;

    /* renamed from: e */
    HandlerThreadC2176a f10423e = null;

    /* renamed from: f */
    Handler f10424f = null;

    /* renamed from: g */
    Inner_3dMap_locationOption f10425g = new Inner_3dMap_locationOption();

    /* renamed from: h */
    MapLocationService f10426h = null;

    /* renamed from: i */
    Inner_3dMap_locationOption.Inner_3dMap_Enum_LocationMode f10427i = Inner_3dMap_locationOption.Inner_3dMap_Enum_LocationMode.Hight_Accuracy;

    /* renamed from: j */
    boolean f10428j = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MapLocationManager.java */
    /* renamed from: com.amap.api.a.a.kj$a */
    /* loaded from: classes.dex */
    public static class HandlerThreadC2176a extends HandlerThread {

        /* renamed from: a */
        MapLocationManager f10429a;

        public HandlerThreadC2176a(String str, MapLocationManager kjVar) {
            super(str);
            this.f10429a = kjVar;
        }

        @Override // android.os.HandlerThread
        protected final void onLooperPrepared() {
            try {
                this.f10429a.f10426h = new MapLocationService(this.f10429a.f10419a, this.f10429a.f10422d);
                super.onLooperPrepared();
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable unused) {
            }
        }
    }

    public MapLocationManager(Context context) {
        this.f10419a = null;
        if (context != null) {
            this.f10419a = context.getApplicationContext();
            m14279e();
            return;
        }
        throw new IllegalArgumentException("Context参数不能为null");
    }

    /* renamed from: a */
    private Handler m14287a(Looper looper) {
        Handler handler;
        synchronized (this.f10421c) {
            this.f10424f = new MapLocationManagerActionHandler(looper, this);
            handler = this.f10424f;
        }
        return handler;
    }

    /* renamed from: a */
    private void m14289a(int i) {
        synchronized (this.f10421c) {
            if (this.f10424f != null) {
                this.f10424f.removeMessages(i);
            }
        }
    }

    /* renamed from: a */
    private void m14288a(int i, Object obj, long j) {
        synchronized (this.f10421c) {
            if (this.f10424f != null) {
                Message obtain = Message.obtain();
                obtain.what = i;
                obtain.obj = obj;
                this.f10424f.sendMessageDelayed(obtain, j);
            }
        }
    }

    /* renamed from: e */
    private void m14279e() {
        try {
            this.f10422d = Looper.myLooper() == null ? new MapLocationManagerResultHandler(this.f10419a.getMainLooper(), this) : new MapLocationManagerResultHandler(this);
        } catch (Throwable th) {
            C2184lb.m14130a(th, "MapLocationManager", "initResultHandler");
        }
        try {
            this.f10423e = new HandlerThreadC2176a("locaitonClientActionThread", this);
            this.f10423e.setPriority(5);
            this.f10423e.start();
            this.f10424f = m14287a(this.f10423e.getLooper());
        } catch (Throwable th2) {
            C2184lb.m14130a(th2, "MapLocationManager", "initActionThreadAndActionHandler");
        }
    }

    /* renamed from: f */
    private void m14278f() {
        synchronized (this.f10421c) {
            if (this.f10424f != null) {
                this.f10424f.removeCallbacksAndMessages(null);
            }
            this.f10424f = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m14290a() {
        try {
            if (!this.f10428j) {
                this.f10428j = true;
                m14288a(1005, null, 0L);
            }
        } catch (Throwable th) {
            C2184lb.m14130a(th, "MapLocationManager", "doStartLocation");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m14286a(Inner_3dMap_location inner_3dMap_location) {
        try {
            if (this.f10428j) {
                if (!"GPS".equalsIgnoreCase(inner_3dMap_location.getProvider())) {
                    inner_3dMap_location.setProvider("lbs");
                }
                inner_3dMap_location.setAltitude(C2187le.m14096b(inner_3dMap_location.getAltitude()));
                inner_3dMap_location.setBearing(C2187le.m14109a(inner_3dMap_location.getBearing()));
                inner_3dMap_location.setSpeed(C2187le.m14109a(inner_3dMap_location.getSpeed()));
                Iterator<Inner_3dMap_locationListener> it2 = this.f10420b.iterator();
                while (it2.hasNext()) {
                    try {
                        it2.next().onLocationChanged(inner_3dMap_location);
                    } catch (Throwable unused) {
                    }
                }
            }
            if (this.f10425g.isOnceLocation()) {
                m14281c();
            }
        } catch (Throwable th) {
            C2184lb.m14130a(th, "MapLocationManager", "callBackLocation");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m14285a(Inner_3dMap_locationListener inner_3dMap_locationListener) {
        try {
            if (inner_3dMap_locationListener != null) {
                if (this.f10420b == null) {
                    this.f10420b = new ArrayList<>();
                }
                if (!this.f10420b.contains(inner_3dMap_locationListener)) {
                    this.f10420b.add(inner_3dMap_locationListener);
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("listener参数不能为null");
        } catch (Throwable th) {
            C2184lb.m14130a(th, "MapLocationManager", "doSetLocationListener");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m14284a(Inner_3dMap_locationOption inner_3dMap_locationOption) {
        this.f10425g = inner_3dMap_locationOption;
        if (this.f10425g == null) {
            this.f10425g = new Inner_3dMap_locationOption();
        }
        MapLocationService koVar = this.f10426h;
        if (koVar != null) {
            koVar.m14265a(this.f10425g);
        }
        if (this.f10428j && !this.f10427i.equals(inner_3dMap_locationOption.getLocationMode())) {
            m14281c();
            m14290a();
        }
        this.f10427i = this.f10425g.getLocationMode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m14283b() {
        long j = 1000;
        try {
            if (this.f10426h != null) {
                this.f10426h.m14267a();
            }
        } catch (Throwable th) {
            try {
                C2184lb.m14130a(th, "MapLocationManager", "doGetLocation");
                if (!this.f10425g.isOnceLocation()) {
                    if (this.f10425g.getInterval() >= 1000) {
                        j = this.f10425g.getInterval();
                    }
                    m14288a(1005, null, j);
                }
            } finally {
                if (!this.f10425g.isOnceLocation()) {
                    if (this.f10425g.getInterval() >= 1000) {
                        j = this.f10425g.getInterval();
                    }
                    m14288a(1005, null, j);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m14282b(Inner_3dMap_locationListener inner_3dMap_locationListener) {
        if (inner_3dMap_locationListener != null) {
            try {
                if (!this.f10420b.isEmpty() && this.f10420b.contains(inner_3dMap_locationListener)) {
                    this.f10420b.remove(inner_3dMap_locationListener);
                }
            } catch (Throwable th) {
                C2184lb.m14130a(th, "MapLocationManager", "doUnregisterListener");
                return;
            }
        }
        if (this.f10420b.isEmpty()) {
            m14281c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final void m14281c() {
        try {
            this.f10428j = false;
            m14289a(1004);
            m14289a(1005);
            if (this.f10426h != null) {
                this.f10426h.m14263c();
            }
        } catch (Throwable th) {
            C2184lb.m14130a(th, "MapLocationManager", "doStopLocation");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final void m14280d() {
        m14281c();
        MapLocationService koVar = this.f10426h;
        if (koVar != null) {
            koVar.m14262d();
        }
        ArrayList<Inner_3dMap_locationListener> arrayList = this.f10420b;
        if (arrayList != null) {
            arrayList.clear();
            this.f10420b = null;
        }
        m14278f();
        if (this.f10423e != null) {
            if (Build.VERSION.SDK_INT >= 18) {
                try {
                    Reflect.m14126a(this.f10423e, HandlerThread.class, "quitSafely", new Object[0]);
                } catch (Throwable unused) {
                }
            }
            this.f10423e.quit();
        }
        this.f10423e = null;
        Handler handler = this.f10422d;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f10422d = null;
        }
    }

    @Override // com.autonavi.amap.mapcore.Inner_3dMap_locationManagerBase
    public void destroy() {
        try {
            m14288a(1007, null, 0L);
        } catch (Throwable th) {
            C2184lb.m14130a(th, "MapLocationManager", "stopLocation");
        }
    }

    @Override // com.autonavi.amap.mapcore.Inner_3dMap_locationManagerBase
    public void setLocationListener(Inner_3dMap_locationListener inner_3dMap_locationListener) {
        try {
            m14288a(1002, inner_3dMap_locationListener, 0L);
        } catch (Throwable th) {
            C2184lb.m14130a(th, "MapLocationManager", "setLocationListener");
        }
    }

    @Override // com.autonavi.amap.mapcore.Inner_3dMap_locationManagerBase
    public void setLocationOption(Inner_3dMap_locationOption inner_3dMap_locationOption) {
        try {
            m14288a(1001, inner_3dMap_locationOption, 0L);
        } catch (Throwable th) {
            C2184lb.m14130a(th, "LocationClientManager", "setLocationOption");
        }
    }

    @Override // com.autonavi.amap.mapcore.Inner_3dMap_locationManagerBase
    public void startLocation() {
        try {
            m14288a(1004, null, 0L);
        } catch (Throwable th) {
            C2184lb.m14130a(th, "MapLocationManager", "startLocation");
        }
    }

    @Override // com.autonavi.amap.mapcore.Inner_3dMap_locationManagerBase
    public void stopLocation() {
        try {
            m14288a(1006, null, 0L);
        } catch (Throwable th) {
            C2184lb.m14130a(th, "MapLocationManager", "stopLocation");
        }
    }

    @Override // com.autonavi.amap.mapcore.Inner_3dMap_locationManagerBase
    public void unRegisterLocationListener(Inner_3dMap_locationListener inner_3dMap_locationListener) {
        try {
            m14288a(1003, inner_3dMap_locationListener, 0L);
        } catch (Throwable th) {
            C2184lb.m14130a(th, "MapLocationManager", "stopLocation");
        }
    }
}
