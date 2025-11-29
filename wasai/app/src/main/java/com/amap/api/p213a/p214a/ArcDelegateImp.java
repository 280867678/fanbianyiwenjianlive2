package com.amap.api.p213a.p214a;

import android.graphics.Color;
import android.os.RemoteException;
import android.util.Log;
import com.amap.api.maps.model.LatLng;
import com.autonavi.amap.mapcore.AMapNativeRenderer;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.amap.mapcore.FPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.MapConfig;
import com.autonavi.amap.mapcore.interfaces.IOverlay;
import com.autonavi.p231ae.gmap.GLMapState;

/* renamed from: com.amap.api.a.a.bw */
/* loaded from: classes.dex */
public class ArcDelegateImp implements IArcDelegate {

    /* renamed from: a */
    float f8758a;

    /* renamed from: b */
    float f8759b;

    /* renamed from: c */
    float f8760c;

    /* renamed from: d */
    float f8761d;

    /* renamed from: e */
    private LatLng f8762e;

    /* renamed from: f */
    private LatLng f8763f;

    /* renamed from: g */
    private LatLng f8764g;

    /* renamed from: l */
    private String f8769l;

    /* renamed from: m */
    private IAMapDelegate f8770m;

    /* renamed from: n */
    private float[] f8771n;

    /* renamed from: h */
    private float f8765h = 10.0f;

    /* renamed from: i */
    private int f8766i = -16777216;

    /* renamed from: j */
    private float f8767j = 0.0f;

    /* renamed from: k */
    private boolean f8768k = true;

    /* renamed from: o */
    private int f8772o = 0;

    /* renamed from: p */
    private boolean f8773p = false;

    /* renamed from: q */
    private double f8774q = 0.0d;

    /* renamed from: r */
    private double f8775r = 0.0d;

    /* renamed from: s */
    private double f8776s = 0.0d;

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: a */
    public boolean mo15766a() {
        return true;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public int hashCodeRemote() throws RemoteException {
        return 0;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isAboveMaskLayer() {
        return false;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setAboveMaskLayer(boolean z) {
    }

    public ArcDelegateImp(IAMapDelegate lmVar) {
        this.f8770m = lmVar;
        try {
            this.f8769l = getId();
        } catch (RemoteException e) {
            SDKLogHandler.m14807c(e, "ArcDelegateImp", "create");
            e.printStackTrace();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void remove() throws RemoteException {
        this.f8770m.mo13932a(getId());
        this.f8770m.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public String getId() throws RemoteException {
        if (this.f8769l == null) {
            this.f8769l = this.f8770m.mo13912d("Arc");
        }
        return this.f8769l;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setZIndex(float f) throws RemoteException {
        this.f8767j = f;
        this.f8770m.mo13907f();
        this.f8770m.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public float getZIndex() throws RemoteException {
        return this.f8767j;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setVisible(boolean z) throws RemoteException {
        this.f8768k = z;
        this.f8770m.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isVisible() throws RemoteException {
        return this.f8768k;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean equalsRemote(IOverlay iOverlay) throws RemoteException {
        return equals(iOverlay) || iOverlay.getId().equals(getId());
    }

    /* renamed from: b */
    public boolean m15932b() throws RemoteException {
        int i;
        FPoint[] fPointArr;
        if (this.f8762e == null || this.f8763f == null || this.f8764g == null || !this.f8768k) {
            return false;
        }
        try {
            this.f8773p = false;
            GLMapState c = this.f8770m.mo13919c();
            if (!m15929d()) {
                this.f8771n = new float[r0.length * 3];
                FPoint obtain = FPoint.obtain();
                this.f8770m.mo13955a(this.f8762e.latitude, this.f8762e.longitude, obtain);
                FPoint obtain2 = FPoint.obtain();
                this.f8770m.mo13955a(this.f8763f.latitude, this.f8763f.longitude, obtain2);
                FPoint obtain3 = FPoint.obtain();
                this.f8770m.mo13955a(this.f8764g.latitude, this.f8764g.longitude, obtain3);
                FPoint[] fPointArr2 = {obtain, obtain2, obtain3};
                for (int i2 = 0; i2 < 3; i2++) {
                    int i3 = i2 * 3;
                    this.f8771n[i3] = fPointArr2[i2].x;
                    this.f8771n[i3 + 1] = fPointArr2[i2].y;
                    this.f8771n[i3 + 2] = 0.0f;
                }
                this.f8772o = fPointArr2.length;
                return true;
            }
            DPoint e = m15928e();
            int abs = (int) ((Math.abs(this.f8776s - this.f8775r) * 180.0d) / 3.141592653589793d);
            double d = (this.f8776s - this.f8775r) / abs;
            FPoint[] fPointArr3 = new FPoint[abs + 1];
            this.f8771n = new float[fPointArr3.length * 3];
            int i4 = 0;
            while (i4 <= abs) {
                if (i4 == abs) {
                    FPoint obtain4 = FPoint.obtain();
                    this.f8770m.mo13955a(this.f8764g.latitude, this.f8764g.longitude, obtain4);
                    fPointArr3[i4] = obtain4;
                    fPointArr = fPointArr3;
                    i = i4;
                } else {
                    fPointArr = fPointArr3;
                    i = i4;
                    fPointArr[i] = m15933a(c, (i4 * d) + this.f8775r, e.f12347x, e.f12348y);
                }
                fPointArr[i] = m15933a(c, (i * d) + this.f8775r, e.f12347x, e.f12348y);
                int i5 = i * 3;
                this.f8771n[i5] = fPointArr[i].x;
                this.f8771n[i5 + 1] = fPointArr[i].y;
                this.f8771n[i5 + 2] = 0.0f;
                i4 = i + 1;
                fPointArr3 = fPointArr;
            }
            e.recycle();
            this.f8772o = fPointArr3.length;
            return true;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "ArcDelegateImp", "calMapFPoint");
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    private FPoint m15933a(GLMapState gLMapState, double d, double d2, double d3) {
        int cos = (int) (d2 + (Math.cos(d) * this.f8774q));
        int i = (int) (d3 + ((-Math.sin(d)) * this.f8774q));
        FPoint obtain = FPoint.obtain();
        MapConfig mapConfig = this.f8770m.getMapConfig();
        if (mapConfig != null) {
            obtain.x = cos - mapConfig.getSX();
            obtain.y = i - mapConfig.getSY();
        }
        return obtain;
    }

    /* renamed from: d */
    private boolean m15929d() {
        return Math.abs((((this.f8762e.latitude - this.f8763f.latitude) * (this.f8763f.longitude - this.f8764g.longitude)) * Math.pow(10.0d, 6.0d)) - (((this.f8762e.longitude - this.f8763f.longitude) * (this.f8763f.latitude - this.f8764g.latitude)) * Math.pow(10.0d, 6.0d))) >= 1.0E-6d;
    }

    /* renamed from: e */
    private DPoint m15928e() {
        IPoint obtain = IPoint.obtain();
        this.f8770m.mo13954a(this.f8762e.latitude, this.f8762e.longitude, obtain);
        IPoint obtain2 = IPoint.obtain();
        this.f8770m.mo13954a(this.f8763f.latitude, this.f8763f.longitude, obtain2);
        IPoint obtain3 = IPoint.obtain();
        this.f8770m.mo13954a(this.f8764g.latitude, this.f8764g.longitude, obtain3);
        double d = obtain.x;
        double d2 = obtain.y;
        double d3 = obtain2.x;
        double d4 = obtain2.y;
        double d5 = obtain3.x;
        double d6 = obtain3.y;
        double d7 = d6 - d2;
        double d8 = d4 * d4;
        double d9 = d2 * d2;
        double d10 = d3 * d3;
        double d11 = d * d;
        double d12 = d4 - d2;
        double d13 = d6 * d6;
        double d14 = d5 * d5;
        double d15 = d3 - d;
        double d16 = d5 - d;
        double d17 = (((((d8 - d9) + d10) - d11) * d7) + ((((d9 - d13) + d11) - d14) * d12)) / (((d15 * 2.0d) * d7) - ((d16 * 2.0d) * d12));
        double d18 = (((((d10 - d11) + d8) - d9) * d16) + ((((d11 - d14) + d9) - d13) * d15)) / (((d12 * 2.0d) * d16) - ((d7 * 2.0d) * d15));
        double d19 = d - d17;
        double d20 = d2 - d18;
        this.f8774q = Math.sqrt((d19 * d19) + (d20 * d20));
        this.f8775r = m15935a(d17, d18, d, d2);
        double a = m15935a(d17, d18, d3, d4);
        this.f8776s = m15935a(d17, d18, d5, d6);
        double d21 = this.f8775r;
        double d22 = this.f8776s;
        if (d21 < d22) {
            if (a <= d21 || a >= d22) {
                this.f8776s -= 6.283185307179586d;
            }
        } else if (a <= d22 || a >= d21) {
            this.f8776s += 6.283185307179586d;
        }
        obtain.recycle();
        obtain2.recycle();
        obtain3.recycle();
        return DPoint.obtain(d17, d18);
    }

    /* renamed from: a */
    private double m15935a(double d, double d2, double d3, double d4) {
        double d5 = (d2 - d4) / this.f8774q;
        if (Math.abs(d5) > 1.0d) {
            d5 = Math.signum(d5);
        }
        double asin = Math.asin(d5);
        return asin >= 0.0d ? d3 < d ? 3.141592653589793d - Math.abs(asin) : asin : d3 < d ? 3.141592653589793d - asin : asin + 6.283185307179586d;
    }

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: a */
    public void mo15758a(MapConfig mapConfig) throws RemoteException {
        if (this.f8762e != null && this.f8763f != null && this.f8764g != null && this.f8768k) {
            m15932b();
            if (this.f8771n != null && this.f8772o > 0) {
                float mapLenWithWin = this.f8770m.mo13919c().getMapLenWithWin((int) this.f8765h);
                this.f8770m.mo13919c().getMapLenWithWin(1);
                float[] fArr = this.f8771n;
                AMapNativeRenderer.nativeDrawLineByTextureID(fArr, fArr.length, mapLenWithWin, this.f8770m.mo13914d(), this.f8759b, this.f8760c, this.f8761d, this.f8758a, 0.0f, false, true, false, this.f8770m.mo13881w(), 3, 0);
            }
            this.f8773p = true;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IArc
    public void setStrokeWidth(float f) throws RemoteException {
        this.f8765h = f;
        this.f8770m.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IArc
    public float getStrokeWidth() throws RemoteException {
        return this.f8765h;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IArc
    public void setStrokeColor(int i) throws RemoteException {
        this.f8766i = i;
        this.f8758a = Color.alpha(i) / 255.0f;
        this.f8759b = Color.red(i) / 255.0f;
        this.f8760c = Color.green(i) / 255.0f;
        this.f8761d = Color.blue(i) / 255.0f;
        this.f8770m.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IArc
    public int getStrokeColor() throws RemoteException {
        return this.f8766i;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void destroy() {
        try {
            this.f8762e = null;
            this.f8763f = null;
            this.f8764g = null;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "ArcDelegateImp", "destroy");
            th.printStackTrace();
            Log.d("destroy erro", "ArcDelegateImp destroy");
        }
    }

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: c */
    public boolean mo15752c() {
        return this.f8773p;
    }

    /* renamed from: a */
    public void m15934a(LatLng latLng) {
        this.f8762e = latLng;
    }

    /* renamed from: b */
    public void m15931b(LatLng latLng) {
        this.f8763f = latLng;
    }

    /* renamed from: c */
    public void m15930c(LatLng latLng) {
        this.f8764g = latLng;
    }
}
