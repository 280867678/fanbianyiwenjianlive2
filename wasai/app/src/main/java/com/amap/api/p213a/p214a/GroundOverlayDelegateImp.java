package com.amap.api.p213a.p214a;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.os.RemoteException;
import android.util.Log;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.amap.api.p213a.p214a.GlShaderManager;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.interfaces.IOverlay;
import com.autonavi.p231ae.gmap.GLMapState;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.a.a.ca */
/* loaded from: classes.dex */
public class GroundOverlayDelegateImp implements IGroundOverlayDelegate {

    /* renamed from: a */
    float[] f8853a;

    /* renamed from: b */
    GlShaderManager.C2014c f8854b;

    /* renamed from: c */
    private IAMapDelegate f8855c;

    /* renamed from: d */
    private BitmapDescriptor f8856d;

    /* renamed from: e */
    private LatLng f8857e;

    /* renamed from: f */
    private float f8858f;

    /* renamed from: g */
    private float f8859g;

    /* renamed from: h */
    private LatLngBounds f8860h;

    /* renamed from: i */
    private float f8861i;

    /* renamed from: j */
    private float f8862j;

    /* renamed from: k */
    private boolean f8863k;

    /* renamed from: l */
    private float f8864l;

    /* renamed from: m */
    private float f8865m;

    /* renamed from: n */
    private float f8866n;

    /* renamed from: o */
    private float f8867o;

    /* renamed from: p */
    private String f8868p;

    /* renamed from: q */
    private FloatBuffer f8869q;

    /* renamed from: r */
    private FloatBuffer f8870r;

    /* renamed from: s */
    private int f8871s;

    /* renamed from: t */
    private boolean f8872t;

    /* renamed from: u */
    private boolean f8873u;

    /* renamed from: v */
    private List<OverlayTextureItem> f8874v;

    /* renamed from: w */
    private GlOverlayLayer f8875w;

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: a */
    public boolean mo15766a() {
        return true;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isAboveMaskLayer() {
        return false;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setAboveMaskLayer(boolean z) {
    }

    public GroundOverlayDelegateImp(IAMapDelegate lmVar, GlOverlayLayer lkVar) {
        this(lmVar);
        this.f8875w = lkVar;
    }

    private GroundOverlayDelegateImp(IAMapDelegate lmVar) {
        this.f8863k = true;
        this.f8864l = 0.0f;
        this.f8865m = 1.0f;
        this.f8866n = 0.5f;
        this.f8867o = 0.5f;
        this.f8869q = null;
        this.f8872t = false;
        this.f8873u = false;
        this.f8874v = new ArrayList();
        this.f8853a = null;
        this.f8855c = lmVar;
        try {
            this.f8868p = getId();
        } catch (RemoteException e) {
            SDKLogHandler.m14807c(e, "GroundOverlayDelegateImp", "create");
            e.printStackTrace();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void remove() throws RemoteException {
        this.f8855c.mo13932a(getId());
        this.f8855c.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public String getId() throws RemoteException {
        if (this.f8868p == null) {
            this.f8868p = this.f8855c.mo13912d("GroundOverlay");
        }
        return this.f8868p;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setZIndex(float f) throws RemoteException {
        this.f8862j = f;
        this.f8855c.mo13907f();
        this.f8855c.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public float getZIndex() throws RemoteException {
        return this.f8862j;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setVisible(boolean z) throws RemoteException {
        this.f8863k = z;
        this.f8855c.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isVisible() throws RemoteException {
        return this.f8863k;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean equalsRemote(IOverlay iOverlay) throws RemoteException {
        return equals(iOverlay) || iOverlay.getId().equals(getId());
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public int hashCodeRemote() throws RemoteException {
        return super.hashCode();
    }

    /* renamed from: b */
    public boolean m15897b() throws RemoteException {
        synchronized (this) {
            if (this.f8853a != null) {
                return false;
            }
            this.f8873u = false;
            if (this.f8857e == null) {
                m15895e();
                return true;
            } else if (this.f8860h == null) {
                m15896d();
                return true;
            } else {
                m15894f();
                return true;
            }
        }
    }

    /* renamed from: d */
    private void m15896d() {
        LatLng latLng = this.f8857e;
        if (latLng != null) {
            double cos = this.f8858f / ((Math.cos(latLng.latitude * 0.01745329251994329d) * 6371000.79d) * 0.01745329251994329d);
            double d = this.f8859g / 111194.94043265979d;
            try {
                this.f8860h = new LatLngBounds(new LatLng(this.f8857e.latitude - ((1.0f - this.f8867o) * d), this.f8857e.longitude - (this.f8866n * cos)), new LatLng(this.f8857e.latitude + (this.f8867o * d), this.f8857e.longitude + ((1.0f - this.f8866n) * cos)));
            } catch (Throwable th) {
                th.printStackTrace();
            }
            m15894f();
        }
    }

    /* renamed from: e */
    private synchronized void m15895e() {
        if (this.f8860h != null) {
            LatLng latLng = this.f8860h.southwest;
            LatLng latLng2 = this.f8860h.northeast;
            this.f8857e = new LatLng(latLng.latitude + ((1.0f - this.f8867o) * (latLng2.latitude - latLng.latitude)), latLng.longitude + (this.f8866n * (latLng2.longitude - latLng.longitude)));
            this.f8858f = (float) (Math.cos(this.f8857e.latitude * 0.01745329251994329d) * 6371000.79d * (latLng2.longitude - latLng.longitude) * 0.01745329251994329d);
            this.f8859g = (float) ((latLng2.latitude - latLng.latitude) * 6371000.79d * 0.01745329251994329d);
            m15894f();
        }
    }

    /* renamed from: f */
    private synchronized void m15894f() {
        if (this.f8860h != null) {
            this.f8853a = new float[16];
            IPoint obtain = IPoint.obtain();
            IPoint obtain2 = IPoint.obtain();
            IPoint obtain3 = IPoint.obtain();
            IPoint obtain4 = IPoint.obtain();
            GLMapState.lonlat2Geo(this.f8860h.southwest.longitude, this.f8860h.southwest.latitude, obtain);
            GLMapState.lonlat2Geo(this.f8860h.northeast.longitude, this.f8860h.southwest.latitude, obtain2);
            GLMapState.lonlat2Geo(this.f8860h.northeast.longitude, this.f8860h.northeast.latitude, obtain3);
            GLMapState.lonlat2Geo(this.f8860h.southwest.longitude, this.f8860h.northeast.latitude, obtain4);
            if (this.f8861i != 0.0f) {
                double d = obtain2.x - obtain.x;
                double d2 = obtain2.y - obtain3.y;
                DPoint obtain5 = DPoint.obtain();
                obtain5.f12347x = obtain.x + (this.f8866n * d);
                obtain5.f12348y = obtain.y - ((1.0f - this.f8867o) * d2);
                m15899a(obtain5, 0.0d, 0.0d, d, d2, obtain);
                m15899a(obtain5, d, 0.0d, d, d2, obtain2);
                m15899a(obtain5, d, d2, d, d2, obtain3);
                m15899a(obtain5, 0.0d, d2, d, d2, obtain4);
                obtain5.recycle();
            }
            this.f8853a[0] = obtain.x / 10000;
            this.f8853a[1] = obtain.y / 10000;
            this.f8853a[2] = obtain.x % 10000;
            this.f8853a[3] = obtain.y % 10000;
            this.f8853a[4] = obtain2.x / 10000;
            this.f8853a[5] = obtain2.y / 10000;
            this.f8853a[6] = obtain2.x % 10000;
            this.f8853a[7] = obtain2.y % 10000;
            this.f8853a[8] = obtain3.x / 10000;
            this.f8853a[9] = obtain3.y / 10000;
            this.f8853a[10] = obtain3.x % 10000;
            this.f8853a[11] = obtain3.y % 10000;
            this.f8853a[12] = obtain4.x / 10000;
            this.f8853a[13] = obtain4.y / 10000;
            this.f8853a[14] = obtain4.x % 10000;
            this.f8853a[15] = obtain4.y % 10000;
            if (this.f8869q == null) {
                this.f8869q = C2044en.m15400a(this.f8853a);
            } else {
                this.f8869q = C2044en.m15399a(this.f8853a, this.f8869q);
            }
            obtain4.recycle();
            obtain.recycle();
            obtain2.recycle();
            obtain3.recycle();
        }
    }

    /* renamed from: a */
    private void m15899a(DPoint dPoint, double d, double d2, double d3, double d4, IPoint iPoint) {
        double d5 = d - (d3 * this.f8866n);
        double d6 = (d4 * (1.0f - this.f8867o)) - d2;
        double d7 = (-this.f8861i) * 0.01745329251994329d;
        iPoint.x = (int) (dPoint.f12347x + (Math.cos(d7) * d5) + (Math.sin(d7) * d6));
        iPoint.y = (int) (dPoint.f12348y + ((d6 * Math.cos(d7)) - (d5 * Math.sin(d7))));
    }

    /* renamed from: g */
    private void m15893g() {
        BitmapDescriptor bitmapDescriptor = this.f8856d;
        if (bitmapDescriptor != null || (bitmapDescriptor != null && bitmapDescriptor.getBitmap() != null)) {
            int width = this.f8856d.getWidth();
            int height = this.f8856d.getHeight();
            int height2 = this.f8856d.getBitmap().getHeight();
            float width2 = width / this.f8856d.getBitmap().getWidth();
            float f = height / height2;
            this.f8870r = C2044en.m15400a(new float[]{0.0f, f, width2, f, width2, 0.0f, 0.0f, 0.0f});
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0019 A[Catch: all -> 0x0053, DONT_GENERATE, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x000b, B:9:0x000f, B:15:0x0019, B:17:0x001b), top: B:42:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x001b A[Catch: all -> 0x0053, DONT_GENERATE, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x000b, B:9:0x000f, B:15:0x0019, B:17:0x001b), top: B:42:0x0001 }] */
    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo15758a(com.autonavi.amap.mapcore.MapConfig r4) throws android.os.RemoteException {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r4 = r3.f8863k     // Catch: all -> 0x0053
            r0 = 0
            r1 = 1
            if (r4 == 0) goto L_0x0016
            com.amap.api.maps.model.LatLng r4 = r3.f8857e     // Catch: all -> 0x0053
            if (r4 != 0) goto L_0x000f
            com.amap.api.maps.model.LatLngBounds r4 = r3.f8860h     // Catch: all -> 0x0053
            if (r4 == 0) goto L_0x0016
        L_0x000f:
            com.amap.api.maps.model.BitmapDescriptor r4 = r3.f8856d     // Catch: all -> 0x0053
            if (r4 != 0) goto L_0x0014
            goto L_0x0016
        L_0x0014:
            r4 = 0
            goto L_0x0017
        L_0x0016:
            r4 = 1
        L_0x0017:
            if (r4 == 0) goto L_0x001b
            monitor-exit(r3)     // Catch: all -> 0x0053
            return
        L_0x001b:
            monitor-exit(r3)     // Catch: all -> 0x0053
            r3.m15897b()
            boolean r4 = r3.f8872t
            if (r4 != 0) goto L_0x0034
            int r4 = android.os.Build.VERSION.SDK_INT
            r2 = 12
            if (r4 < r2) goto L_0x002a
            r0 = 1
        L_0x002a:
            com.amap.api.maps.model.BitmapDescriptor r4 = r3.f8856d
            int r4 = r3.m15898a(r0, r4)
            r3.f8871s = r4
            r3.f8872t = r1
        L_0x0034:
            float r4 = r3.f8858f
            r0 = 0
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 != 0) goto L_0x0042
            float r4 = r3.f8859g
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 != 0) goto L_0x0042
            return
        L_0x0042:
            monitor-enter(r3)
            int r4 = r3.f8871s     // Catch: all -> 0x0050
            java.nio.FloatBuffer r0 = r3.f8869q     // Catch: all -> 0x0050
            java.nio.FloatBuffer r2 = r3.f8870r     // Catch: all -> 0x0050
            r3.m15901a(r4, r0, r2)     // Catch: all -> 0x0050
            monitor-exit(r3)     // Catch: all -> 0x0050
            r3.f8873u = r1
            return
        L_0x0050:
            r4 = move-exception
            monitor-exit(r3)     // Catch: all -> 0x0050
            throw r4
        L_0x0053:
            r4 = move-exception
            monitor-exit(r3)     // Catch: all -> 0x0053
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.GroundOverlayDelegateImp.mo15758a(com.autonavi.amap.mapcore.MapConfig):void");
    }

    /* renamed from: h */
    private void m15892h() {
        GlOverlayLayer lkVar;
        List<OverlayTextureItem> list = this.f8874v;
        if (list != null) {
            for (OverlayTextureItem dVar : list) {
                if (!(dVar == null || (lkVar = this.f8875w) == null)) {
                    lkVar.m13986a(dVar);
                }
            }
            this.f8874v.clear();
        }
    }

    /* renamed from: a */
    private void m15900a(OverlayTextureItem dVar) {
        if (dVar != null) {
            this.f8874v.add(dVar);
            dVar.m15655g();
        }
    }

    /* renamed from: a */
    private int m15898a(boolean z, BitmapDescriptor bitmapDescriptor) {
        OverlayTextureItem dVar;
        m15892h();
        if (z) {
            dVar = this.f8875w.m13983a(bitmapDescriptor);
            if (dVar != null) {
                int f = dVar.m15656f();
                m15900a(dVar);
                return f;
            }
        } else {
            dVar = null;
        }
        int i = 0;
        if (dVar == null) {
            dVar = new OverlayTextureItem(bitmapDescriptor, 0);
        }
        Bitmap bitmap = bitmapDescriptor.getBitmap();
        if (bitmap != null && !bitmap.isRecycled()) {
            i = m15891i();
            dVar.m15664a(i);
            if (z) {
                this.f8855c.mo13941a(dVar);
            }
            m15900a(dVar);
            C2044en.m15390b(i, bitmap, true);
        }
        return i;
    }

    /* renamed from: i */
    private int m15891i() {
        int[] iArr = {0};
        GLES20.glGenTextures(1, iArr, 0);
        return iArr[0];
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void destroy() {
        Bitmap bitmap;
        try {
            remove();
            if (this.f8874v != null && this.f8874v.size() > 0) {
                for (int i = 0; i < this.f8874v.size(); i++) {
                    OverlayTextureItem dVar = this.f8874v.get(i);
                    if (dVar != null) {
                        if (this.f8875w != null) {
                            this.f8875w.m13986a(dVar);
                        }
                        if (this.f8855c != null) {
                            this.f8855c.mo13916c(dVar.m15652j());
                        }
                    }
                }
                this.f8874v.clear();
            }
            if (!(this.f8856d == null || (bitmap = this.f8856d.getBitmap()) == null)) {
                bitmap.recycle();
                this.f8856d = null;
            }
            if (this.f8870r != null) {
                this.f8870r.clear();
                this.f8870r = null;
            }
            synchronized (this) {
                if (this.f8869q != null) {
                    this.f8869q.clear();
                    this.f8869q = null;
                }
                this.f8860h = null;
            }
            this.f8857e = null;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "GroundOverlayDelegateImp", "destroy");
            th.printStackTrace();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public void setPosition(LatLng latLng) throws RemoteException {
        this.f8857e = latLng;
        m15896d();
        this.f8855c.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public LatLng getPosition() throws RemoteException {
        return this.f8857e;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public void setDimensions(float f) throws RemoteException {
        if (f <= 0.0f) {
            Log.w("GroundOverlayDelegateImp", "Width must be non-negative");
        }
        if (!this.f8872t || this.f8858f == f) {
            this.f8858f = f;
            this.f8859g = f;
        } else {
            this.f8858f = f;
            this.f8859g = f;
            m15896d();
        }
        this.f8855c.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public void setDimensions(float f, float f2) throws RemoteException {
        if (f <= 0.0f || f2 <= 0.0f) {
            Log.w("GroundOverlayDelegateImp", "Width and Height must be non-negative");
        }
        if (!this.f8872t || this.f8858f == f || this.f8859g == f2) {
            this.f8858f = f;
            this.f8859g = f2;
        } else {
            this.f8858f = f;
            this.f8859g = f2;
            m15896d();
        }
        this.f8855c.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public float getWidth() throws RemoteException {
        return this.f8858f;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public float getHeight() throws RemoteException {
        return this.f8859g;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public void setPositionFromBounds(LatLngBounds latLngBounds) throws RemoteException {
        if (latLngBounds != null) {
            this.f8860h = latLngBounds;
            m15895e();
            this.f8855c.setRunLowFrame(false);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public LatLngBounds getBounds() throws RemoteException {
        return this.f8860h;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public void setBearing(float f) throws RemoteException {
        float f2 = ((f % 360.0f) + 360.0f) % 360.0f;
        if (Math.abs(this.f8861i - f2) > 1.0E-7d) {
            this.f8861i = f2;
            m15894f();
        }
        this.f8855c.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public float getBearing() throws RemoteException {
        return this.f8861i;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public void setTransparency(float f) throws RemoteException {
        this.f8864l = (float) Math.min(1.0d, Math.max(0.0d, f));
        this.f8865m = 1.0f - f;
        this.f8855c.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public float getTransparency() throws RemoteException {
        return this.f8864l;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IGroundOverlay
    public void setImage(BitmapDescriptor bitmapDescriptor) throws RemoteException {
        if (bitmapDescriptor != null && bitmapDescriptor.getBitmap() != null && !bitmapDescriptor.getBitmap().isRecycled()) {
            this.f8856d = bitmapDescriptor;
            m15893g();
            if (this.f8872t) {
                this.f8872t = false;
            }
            this.f8855c.setRunLowFrame(false);
        }
    }

    /* renamed from: a */
    public void m15902a(float f, float f2) throws RemoteException {
        this.f8866n = f;
        this.f8867o = f2;
        this.f8855c.setRunLowFrame(false);
    }

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: c */
    public boolean mo15752c() {
        return this.f8873u;
    }

    /* renamed from: j */
    private void m15890j() {
        IAMapDelegate lmVar = this.f8855c;
        if (lmVar != null) {
            this.f8854b = (GlShaderManager.C2014c) lmVar.mo13884u(2);
        }
    }

    /* renamed from: a */
    private void m15901a(int i, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        if (floatBuffer != null && floatBuffer2 != null) {
            GlShaderManager.C2014c cVar = this.f8854b;
            if (cVar == null || cVar.m15678c()) {
                m15890j();
            }
            this.f8854b.m15685a();
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(1, 771);
            float f = this.f8865m;
            GLES20.glBlendColor(f * 1.0f, f * 1.0f, f * 1.0f, f);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
            GLES20.glEnableVertexAttribArray(this.f8854b.f9234b);
            GLES20.glVertexAttribPointer(this.f8854b.f9234b, 4, 5126, false, 16, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(this.f8854b.f9235c);
            GLES20.glVertexAttribPointer(this.f8854b.f9235c, 2, 5126, false, 8, (Buffer) floatBuffer2);
            GLES20.glUniform4f(this.f8854b.f9236g, this.f8855c.getMapConfig().getSX() / 10000, this.f8855c.getMapConfig().getSY() / 10000, this.f8855c.getMapConfig().getSX() % 10000, this.f8855c.getMapConfig().getSY() % 10000);
            int i2 = this.f8854b.f9237h;
            float f2 = this.f8865m;
            GLES20.glUniform4f(i2, f2 * 1.0f, f2 * 1.0f, 1.0f * f2, f2);
            GLES20.glUniformMatrix4fv(this.f8854b.f9233a, 1, false, this.f8855c.mo13881w(), 0);
            GLES20.glDrawArrays(6, 0, 4);
            GLES20.glBindTexture(3553, 0);
            GLES20.glDisableVertexAttribArray(this.f8854b.f9234b);
            GLES20.glDisableVertexAttribArray(this.f8854b.f9235c);
            GLES20.glDisable(3042);
            GLES20.glUseProgram(0);
        }
    }
}
