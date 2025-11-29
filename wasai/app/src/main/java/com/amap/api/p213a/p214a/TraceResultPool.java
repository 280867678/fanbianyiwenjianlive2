package com.amap.api.p213a.p214a;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.maps.model.LatLng;
import com.amap.api.trace.LBSTraceClient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.amap.api.a.a.fw */
/* loaded from: classes.dex */
public class TraceResultPool {

    /* renamed from: b */
    private static volatile TraceResultPool f9779b;

    /* renamed from: a */
    private Map<String, C2087a> f9780a;

    public TraceResultPool() {
        this.f9780a = null;
        this.f9780a = Collections.synchronizedMap(new HashMap());
    }

    /* renamed from: a */
    public static TraceResultPool m15079a() {
        if (f9779b == null) {
            synchronized (TraceResultPool.class) {
                if (f9779b == null) {
                    f9779b = new TraceResultPool();
                }
            }
        }
        return f9779b;
    }

    /* renamed from: a */
    public synchronized void m15075a(String str, int i, List<LatLng> list) {
        if (this.f9780a != null) {
            this.f9780a.get(str).m15074a().put(Integer.valueOf(i), list);
        }
    }

    /* renamed from: a */
    public synchronized void m15076a(String str, int i, int i2, int i3) {
        if (this.f9780a != null) {
            this.f9780a.put(str, new C2087a(i, i2, i3, new HashMap(16)));
        }
    }

    /* renamed from: a */
    public synchronized C2087a m15077a(String str) {
        if (this.f9780a == null) {
            return null;
        }
        return this.f9780a.get(str);
    }

    /* renamed from: a */
    public void m15078a(Handler handler, int i, String str) {
        Message obtainMessage = handler.obtainMessage();
        obtainMessage.obj = str;
        obtainMessage.what = 102;
        Bundle bundle = new Bundle();
        bundle.putInt("lineID", i);
        obtainMessage.setData(bundle);
        handler.sendMessage(obtainMessage);
    }

    /* compiled from: TraceResultPool.java */
    /* renamed from: com.amap.api.a.a.fw$a */
    /* loaded from: classes.dex */
    class C2087a {

        /* renamed from: b */
        private int f9782b;

        /* renamed from: c */
        private int f9783c;

        /* renamed from: e */
        private int f9785e;

        /* renamed from: g */
        private HashMap<Integer, List<LatLng>> f9787g;

        /* renamed from: d */
        private int f9784d = 0;

        /* renamed from: f */
        private int f9786f = 0;

        /* renamed from: h */
        private List<LatLng> f9788h = new ArrayList();

        public C2087a(int i, int i2, int i3, HashMap<Integer, List<LatLng>> hashMap) {
            this.f9782b = 0;
            this.f9783c = 0;
            this.f9785e = 0;
            this.f9782b = i2;
            this.f9787g = hashMap;
            this.f9783c = i;
            this.f9785e = i3;
        }

        /* renamed from: a */
        public HashMap<Integer, List<LatLng>> m15074a() {
            return this.f9787g;
        }

        /* renamed from: a */
        public void m15073a(Handler handler) {
            List<LatLng> list;
            for (int i = this.f9784d; i <= this.f9782b && (list = this.f9787g.get(Integer.valueOf(i))) != null; i++) {
                this.f9788h.addAll(list);
                m15072a(handler, list);
            }
            if (this.f9784d == this.f9782b + 1) {
                m15071b(handler);
            }
        }

        /* renamed from: a */
        private void m15072a(Handler handler, List<LatLng> list) {
            Message obtainMessage = handler.obtainMessage();
            obtainMessage.obj = list;
            obtainMessage.what = 100;
            obtainMessage.arg1 = this.f9784d;
            Bundle bundle = new Bundle();
            bundle.putInt("lineID", this.f9783c);
            obtainMessage.setData(bundle);
            handler.sendMessage(obtainMessage);
            this.f9784d++;
            this.f9786f++;
        }

        /* renamed from: b */
        private void m15071b(Handler handler) {
            if (this.f9786f > 0) {
                int a = CoreUtil.m15102a(this.f9788h);
                Message obtainMessage = handler.obtainMessage();
                obtainMessage.obj = this.f9788h;
                obtainMessage.what = 101;
                obtainMessage.arg1 = a;
                obtainMessage.arg2 = this.f9785e;
                Bundle bundle = new Bundle();
                bundle.putInt("lineID", this.f9783c);
                obtainMessage.setData(bundle);
                handler.sendMessage(obtainMessage);
                return;
            }
            TraceResultPool.this.m15078a(handler, this.f9783c, LBSTraceClient.MIN_GRASP_POINT_ERROR);
        }
    }
}
