package com.amap.api.trace;

import com.amap.api.maps.AMap;
import com.amap.api.maps.CameraUpdateFactory;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.amap.api.maps.model.Polyline;
import com.amap.api.maps.model.PolylineOptions;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class TraceOverlay {
    public static final int TRACE_STATUS_FAILURE = 3;
    public static final int TRACE_STATUS_FINISH = 2;
    public static final int TRACE_STATUS_PREPARE = 4;
    public static final int TRACE_STATUS_PROCESSING = 1;

    /* renamed from: a */
    private Polyline f12336a;

    /* renamed from: b */
    private PolylineOptions f12337b;

    /* renamed from: c */
    private AMap f12338c;

    /* renamed from: d */
    private List<LatLng> f12339d;

    /* renamed from: e */
    private int f12340e;

    /* renamed from: f */
    private int f12341f;

    /* renamed from: g */
    private int f12342g;

    public TraceOverlay(AMap aMap, List<LatLng> list) {
        this.f12339d = new ArrayList();
        this.f12340e = 4;
        this.f12338c = aMap;
        m12653a();
        this.f12339d = list;
        this.f12337b.addAll(list);
        this.f12336a = aMap.addPolyline(this.f12337b);
    }

    public TraceOverlay(AMap aMap) {
        this.f12339d = new ArrayList();
        this.f12340e = 4;
        this.f12338c = aMap;
        m12653a();
    }

    public void add(List<LatLng> list) {
        if (list != null && list.size() != 0) {
            this.f12339d.addAll(list);
            m12653a();
            if (this.f12336a == null) {
                this.f12336a = this.f12338c.addPolyline(this.f12337b);
            }
            Polyline polyline = this.f12336a;
            if (polyline != null) {
                polyline.setPoints(this.f12339d);
            }
        }
    }

    public void remove() {
        Polyline polyline = this.f12336a;
        if (polyline != null) {
            polyline.remove();
        }
    }

    public void setProperCamera(List<LatLng> list) {
        LatLngBounds.Builder builder = LatLngBounds.builder();
        if (list != null && list.size() != 0) {
            for (LatLng latLng : list) {
                builder.include(latLng);
            }
            try {
                this.f12338c.moveCamera(CameraUpdateFactory.newLatLngBounds(builder.build(), 20));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public void zoopToSpan() {
        setProperCamera(this.f12337b.getPoints());
    }

    /* renamed from: a */
    private PolylineOptions m12653a() {
        if (this.f12337b == null) {
            this.f12337b = new PolylineOptions();
            this.f12337b.setCustomTexture(BitmapDescriptorFactory.fromAsset("tracelinetexture.png"));
            this.f12337b.width(40.0f);
        }
        return this.f12337b;
    }

    public int getTraceStatus() {
        return this.f12340e;
    }

    public void setTraceStatus(int i) {
        this.f12340e = i;
    }

    public int getDistance() {
        return this.f12341f;
    }

    public void setDistance(int i) {
        this.f12341f = i;
    }

    public int getWaitTime() {
        return this.f12342g;
    }

    public void setWaitTime(int i) {
        this.f12342g = i;
    }
}
