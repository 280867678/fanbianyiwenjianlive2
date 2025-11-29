package com.amap.api.p213a.p214a;

import android.opengl.GLES20;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.amap.api.maps.model.ArcOptions;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.CircleOptions;
import com.amap.api.maps.model.GroundOverlayOptions;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.NavigateArrowOptions;
import com.amap.api.maps.model.PolygonOptions;
import com.amap.api.maps.model.PolylineOptions;
import com.amap.api.maps.model.particle.ParticleOverlayOptions;
import com.autonavi.amap.mapcore.MapConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

/* renamed from: com.amap.api.a.a.lk */
/* loaded from: classes.dex */
public class GlOverlayLayer {

    /* renamed from: a */
    IAMapDelegate f10800a;

    /* renamed from: c */
    private GlShaderManager f10802c;

    /* renamed from: d */
    private int f10803d = 0;

    /* renamed from: e */
    private List<IOverlayDelegate> f10804e = new Vector(500);

    /* renamed from: f */
    private List<OverlayTextureItem> f10805f = new ArrayList();

    /* renamed from: g */
    private int[] f10806g = new int[1];

    /* renamed from: h */
    private Handler f10807h = new Handler(Looper.getMainLooper());

    /* renamed from: i */
    private Runnable f10808i = new Runnable() { // from class: com.amap.api.a.a.lk.1
        @Override // java.lang.Runnable
        public synchronized void run() {
            try {
                synchronized (GlOverlayLayer.this) {
                    if (GlOverlayLayer.this.f10804e != null && GlOverlayLayer.this.f10804e.size() > 0) {
                        Collections.sort(GlOverlayLayer.this.f10804e, GlOverlayLayer.this.f10801b);
                    }
                }
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "MapOverlayImageView", "changeOverlayIndex");
            }
        }
    };

    /* renamed from: b */
    C2209a f10801b = new C2209a();

    /* renamed from: a */
    public synchronized String m13975a(String str) {
        this.f10803d++;
        return str + this.f10803d;
    }

    /* renamed from: a */
    public IBuildingDelegate m13989a() throws RemoteException {
        BuildingOverlayDelegateImp bxVar = new BuildingOverlayDelegateImp(this);
        bxVar.m15927a(this.f10802c);
        m13988a(bxVar);
        return bxVar;
    }

    /* renamed from: b */
    public GlShaderManager m13972b() {
        return this.f10802c;
    }

    /* compiled from: GlOverlayLayer.java */
    /* renamed from: com.amap.api.a.a.lk$a */
    /* loaded from: classes.dex */
    static class C2209a implements Serializable, Comparator<Object> {
        C2209a() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            IOverlayDelegate ciVar = (IOverlayDelegate) obj;
            IOverlayDelegate ciVar2 = (IOverlayDelegate) obj2;
            if (ciVar == null || ciVar2 == null) {
                return 0;
            }
            try {
                if (ciVar.getZIndex() > ciVar2.getZIndex()) {
                    return 1;
                }
                return ciVar.getZIndex() < ciVar2.getZIndex() ? -1 : 0;
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "GlOverlayLayer", "compare");
                th.printStackTrace();
                return 0;
            }
        }
    }

    public GlOverlayLayer(IAMapDelegate lmVar) {
        this.f10800a = lmVar;
    }

    /* renamed from: a */
    public void m13987a(GlShaderManager czVar) {
        this.f10802c = czVar;
    }

    /* renamed from: b */
    public synchronized void m13971b(String str) {
        if (str != null) {
            try {
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "GlOverlayLayer", "clear");
                th.printStackTrace();
                Log.d("amapApi", "GlOverlayLayer clear erro" + th.getMessage());
            }
            if (str.trim().length() != 0) {
                IOverlayDelegate ciVar = null;
                Iterator<IOverlayDelegate> it2 = this.f10804e.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    IOverlayDelegate next = it2.next();
                    if (str.equals(next.getId())) {
                        ciVar = next;
                        break;
                    }
                }
                this.f10804e.clear();
                if (ciVar != null) {
                    this.f10804e.add(ciVar);
                }
            }
        }
        this.f10804e.clear();
        m13970c();
    }

    /* renamed from: c */
    public synchronized void m13970c() {
        this.f10803d = 0;
    }

    /* renamed from: d */
    public synchronized void m13968d() {
        try {
            for (IOverlayDelegate ciVar : this.f10804e) {
                ciVar.destroy();
            }
            m13971b(null);
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "GlOverlayLayer", "destory");
            th.printStackTrace();
            Log.d("amapApi", "GlOverlayLayer destory erro" + th.getMessage());
        }
    }

    /* renamed from: c */
    synchronized IOverlayDelegate m13969c(String str) throws RemoteException {
        for (IOverlayDelegate ciVar : this.f10804e) {
            if (ciVar != null && ciVar.getId().equals(str)) {
                return ciVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    public synchronized IPolylineDelegate m13977a(PolylineOptions polylineOptions) throws RemoteException {
        if (polylineOptions == null) {
            return null;
        }
        PolylineDelegateImp cuVar = new PolylineDelegateImp(this, polylineOptions);
        if (this.f10802c != null) {
            cuVar.m15799a(this.f10802c);
        }
        m13988a(cuVar);
        return cuVar;
    }

    /* renamed from: a */
    public synchronized INavigateArrowDelegate m13979a(NavigateArrowOptions navigateArrowOptions) throws RemoteException {
        if (navigateArrowOptions == null) {
            return null;
        }
        NavigateArrowDelegateImp crVar = new NavigateArrowDelegateImp(this.f10800a);
        crVar.setTopColor(navigateArrowOptions.getTopColor());
        crVar.setPoints(navigateArrowOptions.getPoints());
        crVar.setVisible(navigateArrowOptions.isVisible());
        crVar.setWidth(navigateArrowOptions.getWidth());
        crVar.setZIndex(navigateArrowOptions.getZIndex());
        m13988a(crVar);
        return crVar;
    }

    /* renamed from: a */
    public synchronized IPolygonDelegate m13978a(PolygonOptions polygonOptions) throws RemoteException {
        if (polygonOptions == null) {
            return null;
        }
        PolygonDelegateImp ctVar = new PolygonDelegateImp(this.f10800a);
        ctVar.setFillColor(polygonOptions.getFillColor());
        ctVar.setPoints(polygonOptions.getPoints());
        ctVar.setHoleOptions(polygonOptions.getHoleOptions());
        ctVar.setVisible(polygonOptions.isVisible());
        ctVar.setStrokeWidth(polygonOptions.getStrokeWidth());
        ctVar.setZIndex(polygonOptions.getZIndex());
        ctVar.setStrokeColor(polygonOptions.getStrokeColor());
        m13988a(ctVar);
        return ctVar;
    }

    /* renamed from: a */
    public synchronized ICircleDelegate m13982a(CircleOptions circleOptions) throws RemoteException {
        if (circleOptions == null) {
            return null;
        }
        CircleDelegateImp byVar = new CircleDelegateImp(this.f10800a);
        byVar.setFillColor(circleOptions.getFillColor());
        byVar.setCenter(circleOptions.getCenter());
        byVar.setVisible(circleOptions.isVisible());
        byVar.setHoleOptions(circleOptions.getHoleOptions());
        byVar.setStrokeWidth(circleOptions.getStrokeWidth());
        byVar.setZIndex(circleOptions.getZIndex());
        byVar.setStrokeColor(circleOptions.getStrokeColor());
        byVar.setRadius(circleOptions.getRadius());
        byVar.setDottedLineType(circleOptions.getStrokeDottedLineType());
        m13988a(byVar);
        return byVar;
    }

    /* renamed from: a */
    public synchronized IArcDelegate m13984a(ArcOptions arcOptions) throws RemoteException {
        if (arcOptions == null) {
            return null;
        }
        ArcDelegateImp bwVar = new ArcDelegateImp(this.f10800a);
        bwVar.setStrokeColor(arcOptions.getStrokeColor());
        bwVar.m15934a(arcOptions.getStart());
        bwVar.m15931b(arcOptions.getPassed());
        bwVar.m15930c(arcOptions.getEnd());
        bwVar.setVisible(arcOptions.isVisible());
        bwVar.setStrokeWidth(arcOptions.getStrokeWidth());
        bwVar.setZIndex(arcOptions.getZIndex());
        m13988a(bwVar);
        return bwVar;
    }

    /* renamed from: a */
    public synchronized IGroundOverlayDelegate m13981a(GroundOverlayOptions groundOverlayOptions) throws RemoteException {
        if (groundOverlayOptions == null) {
            return null;
        }
        GroundOverlayDelegateImp caVar = new GroundOverlayDelegateImp(this.f10800a, this);
        caVar.m15902a(groundOverlayOptions.getAnchorU(), groundOverlayOptions.getAnchorV());
        caVar.setDimensions(groundOverlayOptions.getWidth(), groundOverlayOptions.getHeight());
        caVar.setImage(groundOverlayOptions.getImage());
        caVar.setPosition(groundOverlayOptions.getLocation());
        caVar.setPositionFromBounds(groundOverlayOptions.getBounds());
        caVar.setBearing(groundOverlayOptions.getBearing());
        caVar.setTransparency(groundOverlayOptions.getTransparency());
        caVar.setVisible(groundOverlayOptions.isVisible());
        caVar.setZIndex(groundOverlayOptions.getZIndex());
        m13988a(caVar);
        return caVar;
    }

    /* renamed from: a */
    public synchronized IParticleLatyer m13976a(ParticleOverlayOptions particleOverlayOptions) throws RemoteException {
        if (particleOverlayOptions == null) {
            return null;
        }
        ParticleLayerDelegateImp csVar = new ParticleLayerDelegateImp(this);
        csVar.m15830a(particleOverlayOptions);
        m13988a(csVar);
        return csVar;
    }

    /* renamed from: a */
    private void m13988a(IOverlayDelegate ciVar) throws RemoteException {
        this.f10804e.add(ciVar);
        m13966e();
    }

    /* renamed from: d */
    public synchronized boolean m13967d(String str) throws RemoteException {
        IOverlayDelegate c = m13969c(str);
        if (c == null) {
            return false;
        }
        return this.f10804e.remove(c);
    }

    /* renamed from: e */
    public synchronized void m13966e() {
        this.f10807h.removeCallbacks(this.f10808i);
        this.f10807h.postDelayed(this.f10808i, 10L);
    }

    /* renamed from: a */
    public synchronized void m13973a(boolean z, int i) {
        MapConfig mapConfig;
        try {
            m13965f();
            mapConfig = this.f10800a.getMapConfig();
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "GlOverlayLayer", "draw");
        }
        if (mapConfig != null) {
            int size = this.f10804e.size();
            for (IOverlayDelegate ciVar : this.f10804e) {
                if (ciVar.isVisible()) {
                    if (size > 20) {
                        if (ciVar.mo15766a()) {
                            if (z) {
                                if (ciVar.getZIndex() <= i) {
                                    ciVar.mo15758a(mapConfig);
                                }
                            } else if (ciVar.getZIndex() > i) {
                                ciVar.mo15758a(mapConfig);
                            }
                        }
                    } else if (z) {
                        if (ciVar.getZIndex() <= i) {
                            ciVar.mo15758a(mapConfig);
                        }
                    } else if (ciVar.getZIndex() > i) {
                        ciVar.mo15758a(mapConfig);
                    }
                }
            }
        }
    }

    /* renamed from: f */
    public void m13965f() {
        synchronized (this.f10805f) {
            for (int i = 0; i < this.f10805f.size(); i++) {
                OverlayTextureItem dVar = this.f10805f.get(i);
                if (dVar != null) {
                    dVar.m15654h();
                    if (dVar.m15653i() <= 0) {
                        this.f10806g[0] = dVar.m15656f();
                        GLES20.glDeleteTextures(1, this.f10806g, 0);
                        if (this.f10800a != null) {
                            this.f10800a.mo13916c(dVar.m15652j());
                        }
                    }
                }
            }
            this.f10805f.clear();
        }
    }

    /* renamed from: a */
    public void m13986a(OverlayTextureItem dVar) {
        synchronized (this.f10805f) {
            if (dVar != null) {
                this.f10805f.add(dVar);
            }
        }
    }

    /* renamed from: a */
    public OverlayTextureItem m13983a(BitmapDescriptor bitmapDescriptor) {
        IAMapDelegate lmVar = this.f10800a;
        if (lmVar != null) {
            return lmVar.mo13938a(bitmapDescriptor, true);
        }
        return null;
    }

    /* renamed from: a */
    public synchronized IOverlayDelegate m13980a(LatLng latLng) {
        for (IOverlayDelegate ciVar : this.f10804e) {
            if (ciVar != null && ciVar.mo15752c() && (ciVar instanceof IPolylineDelegate) && ((IPolylineDelegate) ciVar).mo15797a(latLng)) {
                return ciVar;
            }
        }
        return null;
    }

    /* renamed from: g */
    public IAMapDelegate m13964g() {
        return this.f10800a;
    }

    /* renamed from: h */
    public float[] m13963h() {
        IAMapDelegate lmVar = this.f10800a;
        if (lmVar != null) {
            return lmVar.mo13881w();
        }
        return new float[16];
    }

    /* renamed from: a */
    public void m13974a(boolean z) {
        IAMapDelegate lmVar = this.f10800a;
        if (lmVar != null) {
            lmVar.setRunLowFrame(z);
        }
    }
}
