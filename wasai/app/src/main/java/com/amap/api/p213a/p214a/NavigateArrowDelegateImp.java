package com.amap.api.p213a.p214a;

import android.graphics.Color;
import android.graphics.Rect;
import android.os.RemoteException;
import android.util.Log;
import com.amap.api.maps.model.LatLng;
import com.autonavi.amap.mapcore.AMapNativeRenderer;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.MapConfig;
import com.autonavi.amap.mapcore.Rectangle;
import com.autonavi.amap.mapcore.interfaces.IOverlay;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

/* renamed from: com.amap.api.a.a.cr */
/* loaded from: classes.dex */
public class NavigateArrowDelegateImp implements INavigateArrowDelegate {

    /* renamed from: a */
    float f8971a;

    /* renamed from: b */
    float f8972b;

    /* renamed from: c */
    float f8973c;

    /* renamed from: d */
    float f8974d;

    /* renamed from: f */
    float[] f8976f;

    /* renamed from: h */
    private IAMapDelegate f8978h;

    /* renamed from: n */
    private String f8984n;

    /* renamed from: i */
    private float f8979i = 10.0f;

    /* renamed from: j */
    private int f8980j = -16777216;

    /* renamed from: k */
    private int f8981k = -16777216;

    /* renamed from: l */
    private float f8982l = 0.0f;

    /* renamed from: m */
    private boolean f8983m = true;

    /* renamed from: o */
    private List<IPoint> f8985o = new Vector();

    /* renamed from: p */
    private int f8986p = 0;

    /* renamed from: q */
    private boolean f8987q = false;

    /* renamed from: r */
    private Object f8988r = new Object();

    /* renamed from: e */
    Rect f8975e = null;

    /* renamed from: g */
    int f8977g = 0;

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isAboveMaskLayer() {
        return false;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setAboveMaskLayer(boolean z) {
    }

    public NavigateArrowDelegateImp(IAMapDelegate lmVar) {
        this.f8978h = lmVar;
        try {
            this.f8984n = getId();
        } catch (RemoteException e) {
            SDKLogHandler.m14807c(e, "NavigateArrowDelegateImp", "create");
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    void m15841a(List<LatLng> list) throws RemoteException {
        synchronized (this.f8988r) {
            this.f8985o.clear();
            if (this.f8975e == null) {
                this.f8975e = new Rect();
            }
            C2044en.m15429a(this.f8975e);
            if (list != null) {
                LatLng latLng = null;
                for (LatLng latLng2 : list) {
                    if (latLng2 != null && !latLng2.equals(latLng)) {
                        IPoint obtain = IPoint.obtain();
                        this.f8978h.mo13954a(latLng2.latitude, latLng2.longitude, obtain);
                        this.f8985o.add(obtain);
                        C2044en.m15387b(this.f8975e, obtain.x, obtain.y);
                        latLng = latLng2;
                    }
                }
            }
            this.f8986p = 0;
            this.f8975e.sort();
        }
        this.f8978h.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void remove() throws RemoteException {
        this.f8978h.mo13932a(getId());
        this.f8978h.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public String getId() throws RemoteException {
        if (this.f8984n == null) {
            this.f8984n = this.f8978h.mo13912d("NavigateArrow");
        }
        return this.f8984n;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.INavigateArrow
    public void setPoints(List<LatLng> list) throws RemoteException {
        m15841a(list);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.INavigateArrow
    public List<LatLng> getPoints() throws RemoteException {
        return m15840b();
    }

    /* renamed from: b */
    private List<LatLng> m15840b() throws RemoteException {
        ArrayList arrayList;
        if (this.f8985o == null) {
            return null;
        }
        synchronized (this.f8988r) {
            arrayList = new ArrayList();
            for (IPoint iPoint : this.f8985o) {
                if (iPoint != null) {
                    DPoint obtain = DPoint.obtain();
                    this.f8978h.mo13948a(iPoint.x, iPoint.y, obtain);
                    arrayList.add(new LatLng(obtain.f12348y, obtain.f12347x));
                    obtain.recycle();
                }
            }
        }
        return arrayList;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.INavigateArrow
    public void setWidth(float f) throws RemoteException {
        this.f8979i = f;
        this.f8978h.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.INavigateArrow
    public float getWidth() throws RemoteException {
        return this.f8979i;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.INavigateArrow
    public void setTopColor(int i) throws RemoteException {
        this.f8980j = i;
        this.f8971a = Color.alpha(i) / 255.0f;
        this.f8972b = Color.red(i) / 255.0f;
        this.f8973c = Color.green(i) / 255.0f;
        this.f8974d = Color.blue(i) / 255.0f;
        this.f8978h.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.INavigateArrow
    public int getTopColor() throws RemoteException {
        return this.f8980j;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.INavigateArrow
    public void setSideColor(int i) throws RemoteException {
        this.f8981k = i;
        this.f8978h.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.INavigateArrow
    public int getSideColor() throws RemoteException {
        return this.f8981k;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setZIndex(float f) throws RemoteException {
        this.f8982l = f;
        this.f8978h.mo13907f();
        this.f8978h.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public float getZIndex() throws RemoteException {
        return this.f8982l;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setVisible(boolean z) throws RemoteException {
        this.f8983m = z;
        this.f8978h.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isVisible() throws RemoteException {
        return this.f8983m;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean equalsRemote(IOverlay iOverlay) throws RemoteException {
        return equals(iOverlay) || iOverlay.getId().equals(getId());
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public int hashCodeRemote() throws RemoteException {
        return super.hashCode();
    }

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: a */
    public boolean mo15766a() {
        Rectangle geoRectangle;
        return (this.f8975e == null || (geoRectangle = this.f8978h.getMapConfig().getGeoRectangle()) == null || !geoRectangle.isOverlap(this.f8975e)) ? false : true;
    }

    /* renamed from: b */
    public boolean m15839b(MapConfig mapConfig) throws RemoteException {
        synchronized (this.f8988r) {
            int sx = mapConfig.getSX();
            int sy = mapConfig.getSY();
            int i = 0;
            this.f8987q = false;
            int size = this.f8985o.size();
            if (this.f8976f == null || this.f8976f.length < size * 3) {
                this.f8976f = new float[size * 3];
            }
            this.f8977g = size * 3;
            for (IPoint iPoint : this.f8985o) {
                int i2 = i * 3;
                this.f8976f[i2] = iPoint.x - sx;
                this.f8976f[i2 + 1] = iPoint.y - sy;
                this.f8976f[i2 + 2] = 0.0f;
                i++;
            }
            this.f8986p = this.f8985o.size();
        }
        return true;
    }

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: a */
    public void mo15758a(MapConfig mapConfig) throws RemoteException {
        List<IPoint> list = this.f8985o;
        if (list != null && list.size() != 0 && this.f8979i > 0.0f) {
            m15839b(this.f8978h.getMapConfig());
            if (this.f8976f != null && this.f8986p > 0) {
                AMapNativeRenderer.nativeDrawLineByTextureID(this.f8976f, this.f8977g, this.f8978h.mo13919c().getMapLenWithWin((int) this.f8979i), this.f8978h.mo13914d(), this.f8972b, this.f8973c, this.f8974d, this.f8971a, 0.0f, false, true, true, this.f8978h.mo13881w(), 2, 0);
            }
            this.f8987q = true;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void destroy() {
        try {
            if (this.f8976f != null) {
                this.f8976f = null;
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "NavigateArrowDelegateImp", "destroy");
            th.printStackTrace();
            Log.d("destroy erro", "NavigateArrowDelegateImp destroy");
        }
    }

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: c */
    public boolean mo15752c() {
        return this.f8987q;
    }
}
