package com.amap.api.p213a.p214a;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.amap.api.maps.CoordinateConverter;
import com.amap.api.maps.LocationSource;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.MyLocationStyle;
import com.amap.api.trace.LBSTraceBase;
import com.amap.api.trace.LBSTraceClient;
import com.amap.api.trace.TraceListener;
import com.amap.api.trace.TraceLocation;
import com.amap.api.trace.TraceStatusListener;
import com.tencent.imsdk.BaseConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.amap.api.a.a.fv */
/* loaded from: classes.dex */
public class TraceManager implements LocationSource.OnLocationChangedListener, LBSTraceBase {

    /* renamed from: s */
    private static final TimeUnit f9748s = TimeUnit.SECONDS;

    /* renamed from: b */
    private Context f9750b;

    /* renamed from: c */
    private CoordinateConverter f9751c;

    /* renamed from: h */
    private TraceStatusListener f9756h;

    /* renamed from: i */
    private AMapLocationSource f9757i;

    /* renamed from: f */
    private long f9754f = 2000;

    /* renamed from: g */
    private int f9755g = 5;

    /* renamed from: j */
    private List<TraceLocation> f9758j = new ArrayList();

    /* renamed from: k */
    private int f9759k = 0;

    /* renamed from: l */
    private int f9760l = 0;

    /* renamed from: m */
    private long f9761m = 0;

    /* renamed from: o */
    private TraceLocation f9763o = null;

    /* renamed from: p */
    private List<LatLng> f9764p = new ArrayList();

    /* renamed from: q */
    private List<LatLng> f9765q = new ArrayList();

    /* renamed from: r */
    private List<LatLng> f9766r = new ArrayList();

    /* renamed from: a */
    int f9749a = Runtime.getRuntime().availableProcessors();

    /* renamed from: t */
    private BlockingQueue<Runnable> f9767t = new LinkedBlockingQueue();

    /* renamed from: u */
    private BlockingQueue<Runnable> f9768u = new LinkedBlockingQueue();

    /* renamed from: n */
    private HandlerC2086c f9762n = new HandlerC2086c(Looper.getMainLooper());

    /* renamed from: d */
    private ExecutorService f9752d = new ThreadPoolExecutor(1, this.f9749a * 2, 1, f9748s, this.f9767t, new NamedThreadFactory("AMapTraceManagerProcess"), new ThreadPoolExecutor.AbortPolicy());

    /* renamed from: e */
    private ExecutorService f9753e = new ThreadPoolExecutor(1, this.f9749a * 2, 1, f9748s, this.f9768u, new NamedThreadFactory("AMapTraceManagerRequest"), new ThreadPoolExecutor.AbortPolicy());

    public TraceManager(Context context) {
        this.f9750b = context.getApplicationContext();
        this.f9751c = new CoordinateConverter(this.f9750b);
        HttpsDecisionUtil.m14963a().m14962a(this.f9750b);
    }

    @Override // com.amap.api.trace.LBSTraceBase
    public void queryProcessedTrace(int i, List<TraceLocation> list, int i2, TraceListener traceListener) {
        try {
            this.f9752d.execute(new RunnableC2084a(i, list, i2, traceListener));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.trace.LBSTraceBase
    public void setLocationInterval(long j) {
        this.f9754f = j;
    }

    @Override // com.amap.api.trace.LBSTraceBase
    public void setTraceStatusInterval(int i) {
        this.f9755g = Math.max(i, 2);
    }

    @Override // com.amap.api.trace.LBSTraceBase
    public void startTrace(TraceStatusListener traceStatusListener) {
        if (this.f9750b == null) {
            Log.w("LBSTraceClient", "Context need to be initialized");
            return;
        }
        this.f9761m = System.currentTimeMillis();
        this.f9756h = traceStatusListener;
        if (this.f9757i == null) {
            this.f9757i = new AMapLocationSource(this.f9750b);
            this.f9757i.m13716a(this.f9754f);
            this.f9757i.activate(this);
        }
    }

    @Override // com.amap.api.maps.LocationSource.OnLocationChangedListener
    public void onLocationChanged(Location location) {
        Bundle extras;
        if (this.f9756h != null) {
            try {
                if (System.currentTimeMillis() - this.f9761m >= BaseConstants.DEFAULT_MSG_TIMEOUT && this.f9756h != null) {
                    this.f9756h.onTraceStatus(null, null, LBSTraceClient.LOCATE_TIMEOUT_ERROR);
                }
                this.f9761m = System.currentTimeMillis();
                int i = location.getExtras().getInt(MyLocationStyle.ERROR_CODE);
                if (i != 0) {
                    Log.w("LBSTraceClient", "Locate failed [errorCode:\"" + i + "\"  errorInfo:" + extras.getString(MyLocationStyle.ERROR_INFO) + "\"]");
                    return;
                }
                synchronized (this.f9758j) {
                    TraceLocation traceLocation = new TraceLocation(location.getLatitude(), location.getLongitude(), location.getSpeed(), location.getBearing(), location.getTime());
                    if (!m15096a(this.f9763o, traceLocation)) {
                        this.f9758j.add(traceLocation);
                        this.f9763o = traceLocation;
                        this.f9759k++;
                        if (this.f9759k == this.f9755g) {
                            this.f9760l += this.f9759k;
                            m15099a();
                            this.f9759k = 0;
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private boolean m15096a(TraceLocation traceLocation, TraceLocation traceLocation2) {
        return traceLocation != null && traceLocation2 != null && traceLocation.getLatitude() == traceLocation2.getLatitude() && traceLocation.getLongitude() == traceLocation2.getLongitude();
    }

    /* renamed from: a */
    private void m15099a() {
        int size = this.f9758j.size();
        int i = this.f9755g;
        if (size >= i) {
            if (size <= 50) {
                ArrayList arrayList = new ArrayList(this.f9758j);
                queryProcessedTrace(0, arrayList, 1, new C2085b(arrayList));
                return;
            }
            int i2 = size - 50;
            if (i2 >= 0) {
                m15095a(new ArrayList(this.f9758j.subList(i2 - i, i2)));
                ArrayList arrayList2 = new ArrayList(this.f9758j.subList(i2, size));
                queryProcessedTrace(i2, arrayList2, 1, new C2085b(arrayList2));
            }
        }
    }

    /* renamed from: a */
    private void m15095a(List<TraceLocation> list) {
        synchronized (this.f9766r) {
            if (list != null) {
                if (list.size() >= 1) {
                    if (this.f9766r.size() >= 1) {
                        LatLng latLng = null;
                        double d = 0.0d;
                        TraceLocation traceLocation = null;
                        double d2 = 0.0d;
                        for (TraceLocation traceLocation2 : list) {
                            if (traceLocation2 != null) {
                                if (traceLocation != null) {
                                    double a = m15098a(traceLocation.getLatitude(), traceLocation.getLongitude(), traceLocation2.getLatitude(), traceLocation2.getLongitude());
                                    if (a <= 100.0d) {
                                        d2 += a;
                                    }
                                }
                                traceLocation = traceLocation2;
                            }
                        }
                        Iterator<LatLng> it2 = this.f9766r.iterator();
                        while (it2.hasNext()) {
                            LatLng next = it2.next();
                            if (next == null) {
                                it2.remove();
                            } else {
                                if (latLng != null) {
                                    d += m15098a(latLng.latitude, latLng.longitude, next.latitude, next.longitude);
                                    if (d >= d2) {
                                        break;
                                    }
                                    this.f9764p.add(next);
                                    it2.remove();
                                } else {
                                    this.f9764p.add(next);
                                    it2.remove();
                                }
                                latLng = next;
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private double m15098a(double d, double d2, double d3, double d4) {
        double d5 = d > d3 ? d - d3 : d3 - d;
        double d6 = d2 > d4 ? d2 - d4 : d4 - d2;
        return Math.sqrt((d5 * d5) + (d6 * d6));
    }

    @Override // com.amap.api.trace.LBSTraceBase
    public void stopTrace() {
        m15094b();
        m15092c();
    }

    /* renamed from: b */
    private void m15094b() {
        AMapLocationSource zVar = this.f9757i;
        if (zVar != null) {
            zVar.deactivate();
            this.f9757i = null;
        }
    }

    /* renamed from: c */
    private void m15092c() {
        this.f9767t.clear();
        this.f9768u.clear();
        List<TraceLocation> list = this.f9758j;
        if (list != null) {
            synchronized (list) {
                if (this.f9758j != null) {
                    this.f9758j.clear();
                }
                this.f9760l = 0;
                this.f9759k = 0;
                this.f9761m = 0L;
                this.f9763o = null;
            }
        }
    }

    @Override // com.amap.api.trace.LBSTraceBase
    public void destroy() {
        try {
            stopTrace();
            if (this.f9752d != null && !this.f9752d.isShutdown()) {
                this.f9752d.shutdownNow();
                this.f9752d = null;
            }
            if (this.f9753e != null && !this.f9753e.isShutdown()) {
                this.f9753e.shutdownNow();
                this.f9753e = null;
            }
            this.f9758j = null;
            this.f9756h = null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f9750b = null;
        this.f9751c = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TraceManager.java */
    /* renamed from: com.amap.api.a.a.fv$b */
    /* loaded from: classes.dex */
    public class C2085b implements TraceListener {

        /* renamed from: b */
        private final List<TraceLocation> f9777b;

        @Override // com.amap.api.trace.TraceListener
        public void onTraceProcessing(int i, int i2, List<LatLng> list) {
        }

        public C2085b(List<TraceLocation> list) {
            this.f9777b = list;
        }

        @Override // com.amap.api.trace.TraceListener
        public void onRequestFailed(int i, String str) {
            ArrayList arrayList = new ArrayList();
            if (TraceManager.this.f9766r != null) {
                arrayList.addAll(TraceManager.this.f9766r);
            }
            List<TraceLocation> list = this.f9777b;
            if (list != null) {
                int size = list.size();
                if (this.f9777b.size() > TraceManager.this.f9755g) {
                    for (int i2 = size - TraceManager.this.f9755g; i2 < size; i2++) {
                        TraceLocation traceLocation = this.f9777b.get(i2);
                        if (traceLocation != null) {
                            arrayList.add(new LatLng(traceLocation.getLatitude(), traceLocation.getLongitude()));
                        }
                    }
                }
            }
            m15081a(i, arrayList);
        }

        @Override // com.amap.api.trace.TraceListener
        public void onFinished(int i, List<LatLng> list, int i2, int i3) {
            m15081a(i, list);
        }

        /* renamed from: a */
        private void m15081a(int i, List<LatLng> list) {
            try {
                synchronized (TraceManager.this.f9766r) {
                    TraceManager.this.f9766r.clear();
                    TraceManager.this.f9766r.addAll(list);
                }
                TraceManager.this.f9765q.clear();
                if (i == 0) {
                    TraceManager.this.f9765q.addAll(TraceManager.this.f9766r);
                } else {
                    TraceManager.this.f9765q.addAll(TraceManager.this.f9764p);
                    TraceManager.this.f9765q.addAll(TraceManager.this.f9766r);
                }
                TraceManager.this.f9756h.onTraceStatus(TraceManager.this.f9758j, TraceManager.this.f9765q, LBSTraceClient.TRACE_SUCCESS);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TraceManager.java */
    /* renamed from: com.amap.api.a.a.fv$a */
    /* loaded from: classes.dex */
    public class RunnableC2084a implements Runnable {

        /* renamed from: c */
        private int f9771c;

        /* renamed from: d */
        private int f9772d;

        /* renamed from: e */
        private List<TraceLocation> f9773e;

        /* renamed from: g */
        private TraceListener f9775g;

        /* renamed from: b */
        private List<TraceLocation> f9770b = new ArrayList();

        /* renamed from: f */
        private String f9774f = RandomUtil.m15480a();

        public RunnableC2084a(int i, List<TraceLocation> list, int i2, TraceListener traceListener) {
            this.f9771c = i2;
            this.f9772d = i;
            this.f9773e = list;
            this.f9775g = traceListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                TraceManager.this.f9762n.m15080a(this.f9775g);
                int a = m15083a();
                if (this.f9773e != null && this.f9773e.size() >= 2) {
                    for (TraceLocation traceLocation : this.f9773e) {
                        TraceLocation copy = traceLocation.copy();
                        if (copy != null && copy.getLatitude() > 0.0d && copy.getLongitude() > 0.0d) {
                            this.f9770b.add(copy);
                        }
                    }
                    int size = (this.f9770b.size() - 2) / 500;
                    TraceResultPool.m15079a().m15076a(this.f9774f, this.f9772d, size, a);
                    int i = 500;
                    int i2 = 0;
                    while (i2 <= size) {
                        if (i2 == size) {
                            i = this.f9770b.size();
                        }
                        ArrayList arrayList = new ArrayList();
                        for (int i3 = 0; i3 < i; i3++) {
                            TraceLocation remove = this.f9770b.remove(0);
                            if (remove != null) {
                                if (this.f9771c != 1) {
                                    if (this.f9771c == 3) {
                                        TraceManager.this.f9751c.from(CoordinateConverter.CoordType.BAIDU);
                                    } else if (this.f9771c == 2) {
                                        TraceManager.this.f9751c.from(CoordinateConverter.CoordType.GPS);
                                    }
                                    TraceManager.this.f9751c.coord(new LatLng(remove.getLatitude(), remove.getLongitude()));
                                    LatLng convert = TraceManager.this.f9751c.convert();
                                    if (convert != null) {
                                        remove.setLatitude(convert.latitude);
                                        remove.setLongitude(convert.longitude);
                                    }
                                }
                                arrayList.add(remove);
                            }
                        }
                        if (arrayList.size() >= 2 && arrayList.size() <= 500) {
                            TraceManager.this.f9753e.execute(new TraceHandlerAbstract(TraceManager.this.f9750b, TraceManager.this.f9762n, arrayList, this.f9771c, this.f9774f, this.f9772d, i2));
                            i2++;
                            try {
                                Thread.sleep(50L);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                            i = i;
                        }
                        i = i;
                    }
                    return;
                }
                TraceResultPool.m15079a().m15078a(TraceManager.this.f9762n, this.f9772d, LBSTraceClient.MIN_GRASP_POINT_ERROR);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        /* renamed from: a */
        private int m15083a() {
            List<TraceLocation> list = this.f9773e;
            int i = 0;
            if (list == null || list.size() == 0) {
                return 0;
            }
            ArrayList arrayList = new ArrayList();
            for (TraceLocation traceLocation : this.f9773e) {
                if (traceLocation != null) {
                    if (traceLocation.getSpeed() < 0.01d) {
                        arrayList.add(traceLocation);
                    } else {
                        i += m15082a(arrayList);
                        arrayList.clear();
                    }
                }
            }
            return i;
        }

        /* renamed from: a */
        private int m15082a(List<TraceLocation> list) {
            int size = list.size();
            if (size <= 1) {
                return 0;
            }
            TraceLocation traceLocation = list.get(0);
            TraceLocation traceLocation2 = list.get(size - 1);
            if (traceLocation == null || traceLocation2 == null || traceLocation == null || traceLocation2 == null) {
                return 0;
            }
            return (int) ((traceLocation2.getTime() - traceLocation.getTime()) / 1000);
        }
    }

    /* compiled from: TraceManager.java */
    /* renamed from: com.amap.api.a.a.fv$c */
    /* loaded from: classes.dex */
    static class HandlerC2086c extends Handler {

        /* renamed from: a */
        private TraceListener f9778a;

        public HandlerC2086c(Looper looper) {
            super(looper);
        }

        /* renamed from: a */
        public void m15080a(TraceListener traceListener) {
            this.f9778a = traceListener;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bundle data;
            try {
                if (this.f9778a != null && (data = message.getData()) != null) {
                    int i = data.getInt("lineID");
                    switch (message.what) {
                        case 100:
                            this.f9778a.onTraceProcessing(i, message.arg1, (List) message.obj);
                            break;
                        case 101:
                            this.f9778a.onFinished(i, (List) message.obj, message.arg1, message.arg2);
                            break;
                        case 102:
                            this.f9778a.onRequestFailed(i, (String) message.obj);
                            break;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
