package com.amap.api.p213a.p214a;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Build;
import android.os.RemoteException;
import android.util.Log;
import android.view.animation.AnimationUtils;
import com.amap.api.maps.AMapException;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.maps.model.animation.Animation;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.amap.mapcore.FPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.animation.GLAnimation;
import com.autonavi.amap.mapcore.animation.GLAnimationSet;
import com.autonavi.amap.mapcore.animation.GLTransformation;
import com.autonavi.amap.mapcore.animation.GLTranslateAnimation;
import com.autonavi.amap.mapcore.interfaces.IAnimation;
import com.autonavi.amap.mapcore.interfaces.IMarkerAction;
import com.autonavi.amap.mapcore.interfaces.IOverlayImage;
import com.autonavi.p231ae.gmap.GLMapState;
import com.p416ut.device.AidConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.amap.api.a.a.cp */
/* loaded from: classes.dex */
public class MarkerDelegateImp extends BaseOverlayImp implements IMarkerDelegate, IAnimation, IMarkerAction {

    /* renamed from: g */
    private static int f8880g;

    /* renamed from: L */
    private float f8892L;

    /* renamed from: M */
    private float f8893M;

    /* renamed from: P */
    private OverlayTextureItem f8896P;

    /* renamed from: S */
    private String f8899S;

    /* renamed from: T */
    private LatLng f8900T;

    /* renamed from: U */
    private LatLng f8901U;

    /* renamed from: V */
    private String f8902V;

    /* renamed from: W */
    private String f8903W;

    /* renamed from: a */
    float[] f8907a;

    /* renamed from: ab */
    private MapOverlayImageView f8909ab;

    /* renamed from: ac */
    private Object f8910ac;

    /* renamed from: al */
    private int f8919al;

    /* renamed from: am */
    private int f8920am;

    /* renamed from: b */
    float[] f8926b;

    /* renamed from: d */
    GLAnimation f8928d;

    /* renamed from: e */
    GLAnimation f8929e;

    /* renamed from: r */
    private int f8941r;

    /* renamed from: s */
    private int f8942s;

    /* renamed from: z */
    private MarkerOptions f8949z;

    /* renamed from: h */
    private boolean f8931h = false;

    /* renamed from: i */
    private boolean f8932i = false;

    /* renamed from: j */
    private boolean f8933j = false;

    /* renamed from: k */
    private float f8934k = 0.0f;

    /* renamed from: l */
    private float f8935l = 0.0f;

    /* renamed from: m */
    private boolean f8936m = false;

    /* renamed from: n */
    private int f8937n = 0;

    /* renamed from: o */
    private int f8938o = 0;

    /* renamed from: p */
    private int f8939p = 0;

    /* renamed from: q */
    private int f8940q = 0;

    /* renamed from: t */
    private FPoint f8943t = FPoint.obtain();

    /* renamed from: u */
    private float[] f8944u = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};

    /* renamed from: v */
    private float f8945v = 0.0f;

    /* renamed from: w */
    private float f8946w = 1.0f;

    /* renamed from: x */
    private float f8947x = 1.0f;

    /* renamed from: y */
    private float f8948y = 1.0f;

    /* renamed from: A */
    private boolean f8881A = false;

    /* renamed from: B */
    private boolean f8882B = true;

    /* renamed from: C */
    private int f8883C = 5;

    /* renamed from: D */
    private boolean f8884D = true;

    /* renamed from: E */
    private boolean f8885E = true;

    /* renamed from: F */
    private boolean f8886F = false;

    /* renamed from: G */
    private boolean f8887G = false;

    /* renamed from: H */
    private boolean f8888H = false;

    /* renamed from: I */
    private boolean f8889I = true;

    /* renamed from: J */
    private FPoint f8890J = FPoint.obtain();

    /* renamed from: K */
    private Point f8891K = new Point();

    /* renamed from: N */
    private int f8894N = 0;

    /* renamed from: O */
    private int f8895O = 0;

    /* renamed from: Q */
    private OverlayTextureItem[] f8897Q = null;

    /* renamed from: c */
    Rect f8927c = new Rect(0, 0, 0, 0);

    /* renamed from: R */
    private boolean f8898R = false;

    /* renamed from: X */
    private float f8904X = 0.5f;

    /* renamed from: Y */
    private float f8905Y = 1.0f;

    /* renamed from: Z */
    private boolean f8906Z = false;

    /* renamed from: aa */
    private boolean f8908aa = true;

    /* renamed from: ad */
    private boolean f8911ad = false;

    /* renamed from: ae */
    private List<BitmapDescriptor> f8912ae = new CopyOnWriteArrayList();

    /* renamed from: af */
    private boolean f8913af = false;

    /* renamed from: ag */
    private boolean f8914ag = false;

    /* renamed from: ah */
    private boolean f8915ah = true;

    /* renamed from: ai */
    private int f8916ai = 0;

    /* renamed from: aj */
    private int f8917aj = 20;

    /* renamed from: ak */
    private boolean f8918ak = false;

    /* renamed from: an */
    private long f8921an = 0;

    /* renamed from: f */
    Object f8930f = new Object();

    /* renamed from: ao */
    private float f8922ao = Float.MAX_VALUE;

    /* renamed from: ap */
    private float f8923ap = Float.MIN_VALUE;

    /* renamed from: aq */
    private float f8924aq = Float.MIN_VALUE;

    /* renamed from: ar */
    private float f8925ar = Float.MAX_VALUE;

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker
    public IMarkerAction getIMarkerAction() {
        return this;
    }

    /* renamed from: q */
    public IAnimation m15872q() {
        return this;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public void setRotateAngleNotUpdate(float f) {
    }

    /* renamed from: a */
    private static String m15880a(String str) {
        f8880g++;
        return str + f8880g;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setRotateAngle(float f) {
        this.f8949z.rotateAngle(f);
        this.f8935l = f;
        this.f8934k = (((-f) % 360.0f) + 360.0f) % 360.0f;
        this.f8933j = true;
        m15871r();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void destroy(boolean z) {
        try {
            this.f8898R = true;
            if (z) {
                remove();
            }
            if (this.f8909ab != null) {
                for (int i = 0; this.f8897Q != null && i < this.f8897Q.length; i++) {
                    OverlayTextureItem dVar = this.f8897Q[i];
                    if (dVar != null) {
                        this.f8909ab.m13855a(dVar);
                        this.f8909ab.m13842d().mo13916c(dVar.m15652j());
                    }
                }
            }
            for (int i2 = 0; this.f8912ae != null && i2 < this.f8912ae.size(); i2++) {
                this.f8912ae.get(i2).recycle();
            }
            this.f8900T = null;
            this.f8910ac = null;
            this.f8897Q = null;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "MarkerDelegateImp", "destroy");
            th.printStackTrace();
            Log.d("destroy erro", "MarkerDelegateImp destroy");
        }
    }

    /* renamed from: m */
    synchronized void m15876m() {
        if (this.f8912ae != null) {
            this.f8912ae.clear();
        }
    }

    /* renamed from: a */
    public synchronized void m15879a(ArrayList<BitmapDescriptor> arrayList) {
        m15876m();
        if (arrayList != null) {
            Iterator<BitmapDescriptor> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                BitmapDescriptor next = it2.next();
                if (next != null) {
                    this.f8912ae.add(next);
                }
            }
        }
        if (this.f8912ae.size() > 0) {
            this.f8894N = this.f8912ae.get(0).getWidth();
            this.f8895O = this.f8912ae.get(0).getHeight();
        } else {
            this.f8912ae.add(BitmapDescriptorFactory.defaultMarker());
            this.f8894N = this.f8912ae.get(0).getWidth();
            this.f8895O = this.f8912ae.get(0).getHeight();
        }
    }

    public MarkerDelegateImp(MarkerOptions markerOptions, MapOverlayImageView lsVar) {
        this.f8909ab = lsVar;
        setMarkerOptions(markerOptions);
    }

    /* renamed from: n */
    public int m15875n() {
        try {
            return this.f8894N;
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* renamed from: o */
    public int m15874o() {
        try {
            return this.f8895O;
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.amap.api.p213a.p214a.InfoWindowCalculate
    /* renamed from: l */
    public Rect mo13866l() {
        if (this.f8944u == null) {
            this.f8927c.set(0, 0, 0, 0);
            return this.f8927c;
        }
        try {
            GLMapState c = this.f8909ab.m13842d().mo13919c();
            if (c == null) {
                return new Rect(0, 0, 0, 0);
            }
            int n = m15875n();
            int o = m15874o();
            FPoint obtain = FPoint.obtain();
            if (this.f8918ak) {
                obtain.x = this.f8919al;
                obtain.y = this.f8920am;
            } else {
                c.p20ToScreenPoint(this.f8941r, this.f8942s, obtain);
            }
            Matrix.setIdentityM(this.f8907a, 0);
            Matrix.rotateM(this.f8907a, 0, -this.f8934k, 0.0f, 0.0f, 1.0f);
            if (this.f8936m) {
                Matrix.rotateM(this.f8907a, 0, this.f8909ab.m13842d().getMapConfig().getSC(), 1.0f, 0.0f, 0.0f);
                Matrix.rotateM(this.f8907a, 0, this.f8909ab.m13842d().getMapConfig().getSR(), 0.0f, 0.0f, 1.0f);
            }
            float[] fArr = new float[4];
            float f = -n;
            this.f8926b[0] = this.f8904X * f;
            float f2 = o;
            this.f8926b[1] = this.f8905Y * f2;
            this.f8926b[2] = 0.0f;
            this.f8926b[3] = 1.0f;
            Matrix.multiplyMV(fArr, 0, this.f8907a, 0, this.f8926b, 0);
            this.f8927c.set((int) (obtain.x + fArr[0]), (int) (obtain.y - fArr[1]), (int) (obtain.x + fArr[0]), (int) (obtain.y - fArr[1]));
            float f3 = n;
            this.f8926b[0] = (1.0f - this.f8904X) * f3;
            this.f8926b[1] = f2 * this.f8905Y;
            this.f8926b[2] = 0.0f;
            this.f8926b[3] = 1.0f;
            Matrix.multiplyMV(fArr, 0, this.f8907a, 0, this.f8926b, 0);
            this.f8927c.union((int) (obtain.x + fArr[0]), (int) (obtain.y - fArr[1]));
            this.f8926b[0] = f3 * (1.0f - this.f8904X);
            float f4 = -o;
            this.f8926b[1] = (1.0f - this.f8905Y) * f4;
            this.f8926b[2] = 0.0f;
            this.f8926b[3] = 1.0f;
            Matrix.multiplyMV(fArr, 0, this.f8907a, 0, this.f8926b, 0);
            this.f8927c.union((int) (obtain.x + fArr[0]), (int) (obtain.y - fArr[1]));
            this.f8926b[0] = f * this.f8904X;
            this.f8926b[1] = f4 * (1.0f - this.f8905Y);
            this.f8926b[2] = 0.0f;
            this.f8926b[3] = 1.0f;
            Matrix.multiplyMV(fArr, 0, this.f8907a, 0, this.f8926b, 0);
            this.f8927c.union((int) (obtain.x + fArr[0]), (int) (obtain.y - fArr[1]));
            this.f8939p = (int) (this.f8927c.centerX() - obtain.x);
            this.f8940q = (int) (this.f8927c.top - obtain.y);
            obtain.recycle();
            return this.f8927c;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "MarkerDelegateImp", "getRect");
            th.printStackTrace();
            return new Rect(0, 0, 0, 0);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public boolean remove() {
        m15871r();
        this.f8908aa = false;
        MapOverlayImageView lsVar = this.f8909ab;
        if (lsVar != null) {
            return lsVar.m13856a((IOverlayImageDelegate) this);
        }
        return false;
    }

    /* renamed from: r */
    private void m15871r() {
        if (this.f8909ab.m13842d() != null) {
            this.f8909ab.m13842d().setRunLowFrame(false);
        }
    }

    @Override // com.amap.api.p213a.p214a.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public LatLng getPosition() {
        if (!this.f8918ak || this.f8943t == null) {
            return this.f8900T;
        }
        DPoint obtain = DPoint.obtain();
        IPoint obtain2 = IPoint.obtain();
        m15873p();
        this.f8909ab.m13842d().mo13953a(this.f8943t.x, this.f8943t.y, obtain2);
        GLMapState.geo2LonLat(obtain2.x, obtain2.y, obtain);
        LatLng latLng = new LatLng(obtain.f12348y, obtain.f12347x);
        obtain2.recycle();
        obtain.recycle();
        return latLng;
    }

    @Override // com.amap.api.p213a.p214a.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public String getId() {
        if (this.f8899S == null) {
            this.f8899S = m15880a("Marker");
        }
        return this.f8899S;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setPosition(LatLng latLng) {
        if (latLng == null) {
            SDKLogHandler.m14807c(new AMapException("非法坐标值 latlng is null"), "setPosition", "Marker");
            return;
        }
        this.f8900T = latLng;
        IPoint obtain = IPoint.obtain();
        if (this.f8913af) {
            try {
                double[] a = C2173ke.m14307a(latLng.longitude, latLng.latitude);
                this.f8901U = new LatLng(a[1], a[0]);
                GLMapState.lonlat2Geo(a[0], a[1], obtain);
            } catch (Throwable unused) {
                this.f8901U = latLng;
            }
        } else {
            GLMapState.lonlat2Geo(latLng.longitude, latLng.latitude, obtain);
        }
        this.f8941r = obtain.x;
        this.f8942s = obtain.y;
        this.f8918ak = false;
        m15873p();
        m15871r();
        this.f8933j = true;
        obtain.recycle();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker, com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public void setTitle(String str) {
        this.f8902V = str;
        m15871r();
        this.f8949z.title(str);
        InfoCollectUtils.m15539a().m15536a(this.f8900T, this.f8902V, this.f8903W);
    }

    @Override // com.amap.api.p213a.p214a.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public String getTitle() {
        return this.f8902V;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker, com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public void setSnippet(String str) {
        this.f8903W = str;
        m15871r();
        this.f8949z.snippet(str);
    }

    @Override // com.amap.api.p213a.p214a.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public String getSnippet() {
        return this.f8903W;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker
    public void setDraggable(boolean z) {
        this.f8906Z = z;
        this.f8949z.draggable(z);
        m15871r();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker
    public synchronized void setIcons(ArrayList<BitmapDescriptor> arrayList) {
        if (arrayList != null) {
            try {
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "MarkerDelegateImp", "setIcons");
                th.printStackTrace();
            }
            if (this.f8912ae != null) {
                m15879a(arrayList);
                this.f8914ag = false;
                this.f8931h = false;
                this.f8886F = false;
                m15871r();
                this.f8933j = true;
            }
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker
    public synchronized ArrayList<BitmapDescriptor> getIcons() {
        if (this.f8912ae == null || this.f8912ae.size() <= 0) {
            return null;
        }
        ArrayList<BitmapDescriptor> arrayList = new ArrayList<>();
        for (BitmapDescriptor bitmapDescriptor : this.f8912ae) {
            arrayList.add(bitmapDescriptor);
        }
        return arrayList;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker
    public void setIcon(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor != null) {
            try {
                if (this.f8912ae != null) {
                    synchronized (this) {
                        this.f8912ae.clear();
                        this.f8912ae.add(bitmapDescriptor);
                        this.f8886F = false;
                        this.f8914ag = false;
                        this.f8931h = false;
                        m15871r();
                        this.f8933j = true;
                        this.f8894N = bitmapDescriptor.getWidth();
                        this.f8895O = bitmapDescriptor.getHeight();
                    }
                }
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "MarkerDelegateImp", "setIcon");
                th.printStackTrace();
            }
        }
    }

    /* renamed from: s */
    private void m15870s() {
        try {
            this.f8944u[4] = this.f8896P.m15663b();
            this.f8944u[5] = this.f8896P.m15659d();
            this.f8944u[13] = this.f8896P.m15661c();
            this.f8944u[14] = this.f8896P.m15659d();
            this.f8944u[22] = this.f8896P.m15661c();
            this.f8944u[23] = this.f8896P.m15666a();
            this.f8944u[31] = this.f8896P.m15663b();
            this.f8944u[32] = this.f8896P.m15666a();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.p213a.p214a.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IMarker
    public boolean isDraggable() {
        return this.f8906Z;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker
    public boolean isRemoved() {
        try {
            return !this.f8909ab.m13843c(this);
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker
    public void showInfoWindow() {
        if (this.f8908aa && isInfoWindowEnable()) {
            this.f8909ab.m13854a((BaseOverlayImp) this);
            m15871r();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker
    public void hideInfoWindow() {
        if (isInfoWindowShown()) {
            this.f8909ab.m13846b(this);
            m15871r();
            this.f8932i = false;
        }
        this.f8933j = false;
    }

    @Override // com.amap.api.p213a.p214a.InfoWindowCalculate
    /* renamed from: a */
    public void mo13875a(boolean z) {
        this.f8932i = z;
        this.f8933j = true;
    }

    @Override // com.amap.api.p213a.p214a.IOverlayImageDelegate, com.autonavi.amap.mapcore.interfaces.IMarker
    public boolean isInfoWindowShown() {
        return this.f8932i;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setVisible(boolean z) {
        if (this.f8908aa != z) {
            this.f8949z.visible(z);
            this.f8908aa = z;
            if (!z) {
                this.f8888H = false;
                if (isInfoWindowShown()) {
                    this.f8909ab.m13846b(this);
                }
            }
            m15871r();
        }
    }

    @Override // com.amap.api.p213a.p214a.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public boolean isVisible() {
        return this.f8908aa;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setAnchor(float f, float f2) {
        if (this.f8904X != f || this.f8905Y != f2) {
            this.f8949z.anchor(f, f2);
            this.f8904X = f;
            this.f8905Y = f2;
            this.f8933j = true;
            m15871r();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public float getAnchorU() {
        return this.f8904X;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public float getAnchorV() {
        return this.f8905Y;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public boolean equalsRemote(IOverlayImage iOverlayImage) throws RemoteException {
        return equals(iOverlayImage) || iOverlayImage.getId().equals(getId());
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public int hashCodeRemote() {
        return super.hashCode();
    }

    /* renamed from: p */
    public boolean m15873p() {
        try {
            if (!(this.f8909ab == null || this.f8909ab.m13842d() == null || this.f8909ab.m13842d().mo13919c() == null)) {
                if (this.f8943t == null) {
                    this.f8943t = FPoint.obtain();
                }
                if (this.f8918ak) {
                    IPoint obtain = IPoint.obtain();
                    this.f8909ab.m13842d().mo13946a(this.f8919al, this.f8920am, obtain);
                    this.f8941r = obtain.x;
                    this.f8942s = obtain.y;
                    obtain.recycle();
                    this.f8909ab.m13842d().mo13947a(this.f8941r, this.f8942s, this.f8943t);
                    return true;
                }
                this.f8909ab.m13842d().mo13947a(this.f8941r, this.f8942s, this.f8943t);
                return true;
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    private void m15882a(IAMapDelegate lmVar, float f, int i, int i2) throws RemoteException {
        float f2 = ((int) (this.f8946w * i)) * f;
        float f3 = ((int) (this.f8947x * i2)) * f;
        float f4 = this.f8943t.x;
        float f5 = this.f8943t.y;
        float sc = lmVar.getMapConfig().getSC();
        float f6 = this.f8934k;
        if (this.f8936m) {
            f6 -= lmVar.getMapConfig().getSR();
            sc = 0.0f;
        }
        float f7 = this.f8948y;
        if (f7 < 0.0f) {
            f7 = 0.0f;
        }
        if (f7 > 1.0f) {
            f7 = 1.0f;
        }
        float[] fArr = this.f8944u;
        float f8 = this.f8904X;
        fArr[0] = f4 - (f2 * f8);
        float f9 = this.f8905Y;
        fArr[1] = ((1.0f - f9) * f3) + f5;
        fArr[2] = f4;
        fArr[3] = f5;
        fArr[6] = f6;
        fArr[7] = sc;
        fArr[8] = f7;
        fArr[9] = ((1.0f - f8) * f2) + f4;
        fArr[10] = ((1.0f - f9) * f3) + f5;
        fArr[11] = f4;
        fArr[12] = f5;
        fArr[15] = f6;
        fArr[16] = sc;
        fArr[17] = f7;
        fArr[18] = ((1.0f - f8) * f2) + f4;
        fArr[19] = f5 - (f3 * f9);
        fArr[20] = f4;
        fArr[21] = f5;
        fArr[24] = f6;
        fArr[25] = sc;
        fArr[26] = f7;
        fArr[27] = f4 - (f2 * f8);
        fArr[28] = f5 - (f3 * f9);
        fArr[29] = f4;
        fArr[30] = f5;
        fArr[33] = f6;
        fArr[34] = sc;
        fArr[35] = f7;
        List<BitmapDescriptor> list = this.f8912ae;
        if (list != null && list.size() > 0) {
            this.f8916ai++;
            if (this.f8916ai >= this.f8917aj * this.f8912ae.size()) {
                this.f8916ai = 0;
            }
            if (this.f8917aj == 0) {
                this.f8917aj = 1;
            }
            this.f8896P = this.f8897Q[this.f8916ai / this.f8917aj];
            if (!this.f8915ah) {
                m15871r();
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.IOverlayImageDelegate
    /* renamed from: a */
    public void mo15722a(IAMapDelegate lmVar, float[] fArr, int i, float f) {
        if (!(this.f8898R || (this.f8900T == null && !this.f8918ak) || this.f8912ae == null)) {
            try {
                if (!this.f8931h) {
                    this.f8921an = System.currentTimeMillis();
                    this.f8931h = true;
                }
                if (this.f8918ak && this.f8885E) {
                    IPoint obtain = IPoint.obtain();
                    lmVar.mo13946a(this.f8919al, this.f8920am, obtain);
                    this.f8941r = obtain.x;
                    this.f8942s = obtain.y;
                    obtain.recycle();
                }
                this.f8943t.x = this.f8941r - lmVar.getMapConfig().getSX();
                if (this.f8943t.x > 1.34217728E8f) {
                    this.f8943t.x -= 2.68435456E8f;
                } else if (this.f8943t.x < -1.34217728E8f) {
                    this.f8943t.x += 2.68435456E8f;
                }
                this.f8943t.y = this.f8942s - lmVar.getMapConfig().getSY();
                int n = m15875n();
                int o = m15874o();
                m15869t();
                m15882a(lmVar, f, n, o);
                if (!this.f8886F || !this.f8915ah) {
                    m15870s();
                    this.f8886F = true;
                }
                m15878a(fArr, i);
                if (this.f8933j && isInfoWindowShown()) {
                    this.f8909ab.m13842d().mo13897j();
                    if (System.currentTimeMillis() - this.f8921an > ((long) AidConstants.EVENT_REQUEST_STARTED)) {
                        this.f8933j = false;
                    }
                }
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "MarkerDelegateImp", "drawMarker");
            }
        }
    }

    /* renamed from: a */
    private void m15878a(float[] fArr, int i) {
        OverlayTextureItem[] dVarArr = this.f8897Q;
        if (dVarArr != null && dVarArr.length > 0) {
            float[] fArr2 = this.f8944u;
            System.arraycopy(fArr2, 0, fArr, i, fArr2.length);
        }
    }

    @Override // com.amap.api.p213a.p214a.IOverlayImageDelegate
    /* renamed from: a */
    public void mo15723a(IAMapDelegate lmVar) {
        int i;
        OverlayTextureItem dVar;
        Bitmap bitmap;
        OverlayTextureItem[] dVarArr;
        if (!this.f8914ag) {
            synchronized (this) {
                try {
                    if (this.f8897Q != null) {
                        for (OverlayTextureItem dVar2 : this.f8897Q) {
                            if (dVar2 != null) {
                                this.f8909ab.m13855a(dVar2);
                            }
                        }
                    }
                    this.f8897Q = null;
                    if (this.f8912ae != null) {
                        this.f8897Q = new OverlayTextureItem[this.f8912ae.size()];
                        boolean z = Build.VERSION.SDK_INT >= 12;
                        int i2 = 0;
                        for (BitmapDescriptor bitmapDescriptor : this.f8912ae) {
                            if (z) {
                                dVar = lmVar.mo13939a(bitmapDescriptor);
                                i = dVar != null ? dVar.m15656f() : 0;
                            } else {
                                dVar = null;
                                i = 0;
                            }
                            if (dVar == null) {
                                dVar = new OverlayTextureItem(bitmapDescriptor, i);
                            }
                            if (i == 0 && (bitmap = bitmapDescriptor.getBitmap()) != null && !bitmap.isRecycled()) {
                                this.f8894N = bitmap.getWidth();
                                this.f8895O = bitmap.getHeight();
                                int e = this.f8909ab.m13842d().mo13910e();
                                if (e == 0) {
                                    int u = m15868u();
                                    dVar.m15664a(u);
                                    if (z) {
                                        lmVar.mo13941a(dVar);
                                    }
                                    C2044en.m15390b(u, bitmap, false);
                                } else {
                                    if (this.f8909ab.m13859a(bitmap, dVar)) {
                                        C2044en.m15436a(e, bitmap, (int) (dVar.m15663b() * 512.0f), (int) (dVar.m15666a() * 1024.0f));
                                        dVar.m15664a(e);
                                    } else {
                                        int u2 = m15868u();
                                        C2044en.m15390b(u2, bitmap, false);
                                        dVar.m15664a(u2);
                                    }
                                    if (z) {
                                        lmVar.mo13941a(dVar);
                                    }
                                }
                            }
                            dVar.m15655g();
                            this.f8897Q[i2] = dVar;
                            i2++;
                        }
                        if (this.f8912ae.size() == 1) {
                            this.f8915ah = true;
                        } else {
                            this.f8915ah = false;
                        }
                        this.f8886F = false;
                        this.f8914ag = true;
                    }
                    m15873p();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: t */
    private void m15869t() {
        GLAnimation gLAnimation;
        if (this.f8889I || (gLAnimation = this.f8928d) == null || gLAnimation.hasEnded()) {
            this.f8946w = 1.0f;
            this.f8947x = 1.0f;
            this.f8889I = true;
            List<BitmapDescriptor> list = this.f8912ae;
            if (list != null && list.size() == 1) {
                this.f8915ah = true;
                return;
            }
            return;
        }
        m15871r();
        synchronized (this.f8930f) {
            GLTransformation gLTransformation = new GLTransformation();
            this.f8928d.getTransformation(AnimationUtils.currentAnimationTimeMillis(), gLTransformation);
            if (!Double.isNaN(gLTransformation.scaleX) && !Double.isNaN(gLTransformation.scaleY)) {
                this.f8946w = (float) gLTransformation.scaleX;
                this.f8947x = (float) gLTransformation.scaleY;
            }
            if (!Double.isNaN(gLTransformation.rotate)) {
                setRotateAngle((float) gLTransformation.rotate);
            }
            if (!Double.isNaN(gLTransformation.f12354x) && !Double.isNaN(gLTransformation.f12355y)) {
                double d = gLTransformation.f12354x;
                double d2 = gLTransformation.f12355y;
                if (this.f8918ak) {
                    IPoint obtain = IPoint.obtain();
                    this.f8909ab.m13842d().mo13946a((int) d, (int) d2, obtain);
                    m15883a(obtain.x, obtain.y);
                    obtain.recycle();
                    this.f8918ak = true;
                } else {
                    m15883a((int) d, (int) d2);
                }
            }
            if (!Double.isNaN(gLTransformation.alpha)) {
                this.f8948y = (float) gLTransformation.alpha;
            }
        }
        this.f8933j = true;
        this.f8915ah = false;
    }

    /* renamed from: u */
    private int m15868u() {
        int[] iArr = {0};
        GLES20.glGenTextures(1, iArr, 0);
        return iArr[0];
    }

    @Override // com.amap.api.p213a.p214a.IOverlayImageDelegate
    /* renamed from: a */
    public boolean mo15725a() {
        return this.f8915ah;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker
    public void setPeriod(int i) {
        if (i <= 1) {
            this.f8917aj = 1;
        } else {
            this.f8917aj = i;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setObject(Object obj) {
        this.f8910ac = obj;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public Object getObject() {
        return this.f8910ac;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker
    public void setPerspective(boolean z) {
        this.f8911ad = z;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker
    public boolean isPerspective() {
        return this.f8911ad;
    }

    @Override // com.amap.api.p213a.p214a.IOverlayImageDelegate
    /* renamed from: d */
    public int mo15715d() {
        try {
            if (this.f8912ae != null && this.f8912ae.size() > 0) {
                return this.f8896P.m15656f();
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker
    public int getPeriod() {
        return this.f8917aj;
    }

    @Override // com.amap.api.p213a.p214a.InfoWindowCalculate
    /* renamed from: c */
    public LatLng mo13873c() {
        try {
            if (!this.f8918ak) {
                return this.f8913af ? this.f8901U : this.f8900T;
            }
            DPoint obtain = DPoint.obtain();
            this.f8909ab.m13842d().mo13924b(this.f8919al, this.f8920am, obtain);
            LatLng latLng = new LatLng(obtain.f12348y, obtain.f12348y);
            obtain.recycle();
            return latLng;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "MarkerDelegateImp", "getRealPosition");
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker
    public void set2Top() {
        this.f8909ab.m13857a((IMarkerDelegate) this);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker
    public void setFlat(boolean z) throws RemoteException {
        this.f8936m = z;
        m15871r();
        this.f8949z.setFlat(z);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker
    public boolean isFlat() {
        return this.f8936m;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public float getRotateAngle() {
        m15871r();
        return this.f8935l;
    }

    @Override // com.amap.api.p213a.p214a.InfoWindowCalculate
    /* renamed from: f */
    public int mo13872f() {
        return this.f8937n;
    }

    @Override // com.amap.api.p213a.p214a.InfoWindowCalculate
    /* renamed from: g */
    public int mo13871g() {
        return this.f8938o;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker
    public void setPositionByPixels(int i, int i2) {
        this.f8919al = i;
        this.f8920am = i2;
        this.f8918ak = true;
        m15873p();
        m15871r();
        this.f8933j = true;
    }

    @Override // com.amap.api.p213a.p214a.InfoWindowCalculate
    /* renamed from: h */
    public int mo13870h() {
        return this.f8939p;
    }

    @Override // com.amap.api.p213a.p214a.InfoWindowCalculate
    /* renamed from: i */
    public int mo13869i() {
        return this.f8940q;
    }

    @Override // com.amap.api.p213a.p214a.InfoWindowCalculate
    /* renamed from: b */
    public FPoint mo13874b() {
        return this.f8943t;
    }

    @Override // com.amap.api.p213a.p214a.InfoWindowCalculate
    /* renamed from: j */
    public boolean mo13868j() {
        return this.f8918ak;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setZIndex(float f) {
        this.f8945v = f;
        this.f8949z.zIndex(f);
        if (this.f8888H) {
            this.f8888H = false;
            this.f8909ab.m13863a();
        }
        this.f8909ab.m13838g();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public float getZIndex() {
        return this.f8945v;
    }

    @Override // com.amap.api.p213a.p214a.InfoWindowCalculate
    /* renamed from: k */
    public boolean mo13867k() {
        if (this.f8918ak) {
            return true;
        }
        if (this.f8943t == null) {
            return false;
        }
        if (!this.f8889I) {
            return true;
        }
        Point point = this.f8891K;
        point.x = this.f8941r;
        point.y = this.f8942s;
        if (this.f8909ab.m13842d().getMapConfig().getGeoRectangle().contains(this.f8941r, this.f8942s)) {
            return true;
        }
        m15867v();
        this.f8890J.x = this.f8943t.x;
        this.f8890J.y = this.f8943t.y;
        FPoint[] mapRect = this.f8909ab.m13842d().getMapConfig().getMapRect();
        m15877a(mapRect);
        return C2044en.m15415a(this.f8890J, mapRect);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker
    public void setGeoPoint(IPoint iPoint) {
        this.f8918ak = false;
        m15883a(iPoint.x, iPoint.y);
    }

    /* renamed from: a */
    private void m15883a(int i, int i2) {
        this.f8941r = i;
        this.f8942s = i2;
        DPoint obtain = DPoint.obtain();
        GLMapState.geo2LonLat(this.f8941r, this.f8942s, obtain);
        this.f8900T = new LatLng(obtain.f12348y, obtain.f12347x, false);
        MapOverlayImageView lsVar = this.f8909ab;
        if (!(lsVar == null || lsVar.m13842d() == null)) {
            this.f8943t.x = this.f8941r - this.f8909ab.m13842d().getMapConfig().getSX();
            this.f8943t.y = this.f8942s - this.f8909ab.m13842d().getMapConfig().getSY();
        }
        obtain.recycle();
        m15871r();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker
    public IPoint getGeoPoint() {
        IPoint obtain = IPoint.obtain();
        if (this.f8918ak) {
            this.f8909ab.m13842d().mo13946a(this.f8919al, this.f8920am, obtain);
            return obtain;
        }
        obtain.set(this.f8941r, this.f8942s);
        return obtain;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker
    public void setAnimation(Animation animation) {
        IAnimation q = m15872q();
        if (q != null) {
            q.setAnimation(animation == null ? null : animation.glAnimation);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAnimation
    public void setAnimation(GLAnimation gLAnimation) {
        if (gLAnimation != null) {
            this.f8929e = gLAnimation;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker, com.autonavi.amap.mapcore.interfaces.IAnimation
    public boolean startAnimation() {
        if (this.f8929e != null) {
            synchronized (this.f8930f) {
                if (this.f8929e instanceof GLAnimationSet) {
                    GLAnimationSet gLAnimationSet = (GLAnimationSet) this.f8929e;
                    for (GLAnimation gLAnimation : gLAnimationSet.getAnimations()) {
                        m15881a(gLAnimation);
                        gLAnimation.setDuration(gLAnimationSet.getDuration());
                    }
                } else {
                    m15881a(this.f8929e);
                }
                this.f8889I = false;
                this.f8928d = this.f8929e;
                this.f8928d.start();
            }
            m15871r();
        }
        return false;
    }

    /* renamed from: a */
    private void m15881a(GLAnimation gLAnimation) {
        if (gLAnimation instanceof GLTranslateAnimation) {
            if (this.f8918ak) {
                this.f8900T = getPosition();
                setPosition(this.f8900T);
                this.f8918ak = true;
            }
            if (this.f8918ak) {
                GLTranslateAnimation gLTranslateAnimation = (GLTranslateAnimation) gLAnimation;
                gLTranslateAnimation.mFromXDelta = this.f8919al;
                gLTranslateAnimation.mFromYDelta = this.f8920am;
                IPoint obtain = IPoint.obtain();
                this.f8909ab.m13842d().mo13926b(gLTranslateAnimation.mToYDelta, gLTranslateAnimation.mToXDelta, obtain);
                gLTranslateAnimation.mToXDelta = obtain.x;
                gLTranslateAnimation.mToYDelta = obtain.y;
                obtain.recycle();
                return;
            }
            GLTranslateAnimation gLTranslateAnimation2 = (GLTranslateAnimation) gLAnimation;
            gLTranslateAnimation2.mFromXDelta = this.f8941r;
            gLTranslateAnimation2.mFromYDelta = this.f8942s;
            IPoint obtain2 = IPoint.obtain();
            GLMapState.lonlat2Geo(gLTranslateAnimation2.mToXDelta, gLTranslateAnimation2.mToYDelta, obtain2);
            gLTranslateAnimation2.mToXDelta = obtain2.x;
            gLTranslateAnimation2.mToYDelta = obtain2.y;
            obtain2.recycle();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker, com.autonavi.amap.mapcore.interfaces.IAnimation
    public void setAnimationListener(Animation.AnimationListener animationListener) {
        GLAnimation gLAnimation = this.f8929e;
        if (gLAnimation != null) {
            gLAnimation.setAnimationListener(animationListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public float getAlpha() {
        return this.f8948y;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public void setAlpha(float f) {
        this.f8948y = f;
        this.f8949z.alpha(f);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public int getDisplayLevel() {
        return this.f8883C;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public MarkerOptions getOptions() {
        return this.f8949z;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public void setMarkerOptions(MarkerOptions markerOptions) {
        if (markerOptions != null) {
            this.f8949z = markerOptions;
            this.f8900T = this.f8949z.getPosition();
            IPoint obtain = IPoint.obtain();
            this.f8913af = this.f8949z.isGps();
            if (this.f8949z.getPosition() != null) {
                if (this.f8913af) {
                    try {
                        double[] a = C2173ke.m14307a(this.f8949z.getPosition().longitude, this.f8949z.getPosition().latitude);
                        this.f8901U = new LatLng(a[1], a[0]);
                        GLMapState.lonlat2Geo(a[0], a[1], obtain);
                    } catch (Throwable th) {
                        SDKLogHandler.m14807c(th, "MarkerDelegateImp", "create");
                        this.f8901U = this.f8949z.getPosition();
                    }
                } else {
                    GLMapState.lonlat2Geo(this.f8900T.longitude, this.f8900T.latitude, obtain);
                }
            }
            this.f8941r = obtain.x;
            this.f8942s = obtain.y;
            this.f8904X = this.f8949z.getAnchorU();
            this.f8905Y = this.f8949z.getAnchorV();
            this.f8937n = this.f8949z.getInfoWindowOffsetX();
            this.f8938o = this.f8949z.getInfoWindowOffsetY();
            this.f8917aj = this.f8949z.getPeriod();
            this.f8945v = this.f8949z.getZIndex();
            this.f8887G = this.f8949z.isBelowMaskLayer();
            m15873p();
            m15879a(this.f8949z.getIcons());
            this.f8908aa = this.f8949z.isVisible();
            this.f8903W = this.f8949z.getSnippet();
            this.f8902V = this.f8949z.getTitle();
            this.f8906Z = this.f8949z.isDraggable();
            this.f8899S = getId();
            this.f8911ad = this.f8949z.isPerspective();
            this.f8936m = this.f8949z.isFlat();
            this.f8887G = this.f8949z.isBelowMaskLayer();
            this.f8948y = this.f8949z.getAlpha();
            setRotateAngle(this.f8949z.getRotateAngle());
            this.f8883C = this.f8949z.getDisplayLevel();
            this.f8881A = this.f8949z.isInfoWindowAutoOverturn();
            this.f8882B = this.f8949z.isInfoWindowEnable();
            this.f8907a = new float[16];
            this.f8926b = new float[4];
            obtain.recycle();
            InfoCollectUtils.m15539a().m15536a(this.f8900T, this.f8902V, this.f8903W);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public boolean isClickable() {
        return this.f8884D;
    }

    @Override // com.amap.api.p213a.p214a.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public boolean isInfoWindowAutoOverturn() {
        return this.f8881A;
    }

    @Override // com.amap.api.p213a.p214a.InfoWindowCalculate
    public boolean isInfoWindowEnable() {
        return this.f8882B;
    }

    @Override // com.amap.api.p213a.p214a.IOverlayImageDelegate
    /* renamed from: b */
    public void mo15717b(boolean z) {
        this.f8888H = z;
    }

    @Override // com.amap.api.p213a.p214a.IOverlayImageDelegate
    /* renamed from: e */
    public boolean mo15714e() {
        return this.f8888H;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public void setInfoWindowEnable(boolean z) {
        this.f8882B = z;
        if (!z) {
            hideInfoWindow();
        }
        this.f8949z.infoWindowEnable(z);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public void setAutoOverturnInfoWindow(boolean z) {
        this.f8881A = z;
        this.f8949z.autoOverturnInfoWindow(z);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public void setClickable(boolean z) {
        this.f8884D = z;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public void setDisplayLevel(int i) {
        this.f8883C = i;
        this.f8949z.displayLevel(i);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public void setFixingPointEnable(boolean z) {
        this.f8885E = z;
        if (!z) {
            boolean z2 = this.f8918ak;
            this.f8900T = getPosition();
            setPosition(this.f8900T);
            if (z2) {
                this.f8918ak = true;
            }
        } else if (this.f8918ak && this.f8900T != null) {
            FPoint obtain = FPoint.obtain();
            this.f8909ab.m13842d().mo13919c().p20ToScreenPoint(this.f8941r, this.f8942s, obtain);
            this.f8919al = (int) obtain.x;
            this.f8920am = (int) obtain.y;
            obtain.recycle();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public void setPositionNotUpdate(LatLng latLng) {
        setPosition(latLng);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMarker
    public void setBelowMaskLayer(boolean z) {
        this.f8887G = z;
    }

    /* renamed from: a */
    private void m15877a(FPoint[] fPointArr) {
        if (fPointArr != null) {
            m15867v();
            if (this.f8892L > 0.0f && this.f8893M > 0.0f && fPointArr.length == 4) {
                this.f8922ao = Math.min(fPointArr[0].x, fPointArr[1].x);
                this.f8922ao = Math.min(this.f8922ao, fPointArr[2].x);
                this.f8922ao = Math.min(this.f8922ao, fPointArr[3].x);
                this.f8923ap = Math.max(fPointArr[0].x, fPointArr[1].x);
                this.f8923ap = Math.max(this.f8923ap, fPointArr[2].x);
                this.f8923ap = Math.max(this.f8923ap, fPointArr[3].x);
                this.f8925ar = Math.min(fPointArr[0].y, fPointArr[1].y);
                this.f8925ar = Math.min(this.f8925ar, fPointArr[2].y);
                this.f8925ar = Math.min(this.f8925ar, fPointArr[3].y);
                this.f8924aq = Math.max(fPointArr[0].y, fPointArr[1].y);
                this.f8924aq = Math.max(this.f8924aq, fPointArr[2].y);
                this.f8924aq = Math.max(this.f8924aq, fPointArr[3].y);
                float f = 2;
                if (this.f8943t.x < (this.f8922ao + this.f8923ap) / f) {
                    this.f8890J.x = this.f8943t.x + (this.f8892L / 2.0f);
                } else {
                    this.f8890J.x = this.f8943t.x - (this.f8892L / 2.0f);
                }
                if (this.f8943t.y < (this.f8925ar + this.f8924aq) / f) {
                    this.f8890J.y = this.f8943t.y;
                    return;
                }
                this.f8890J.y = this.f8943t.y - this.f8893M;
            }
        }
    }

    /* renamed from: v */
    private void m15867v() {
        if (this.f8909ab.m13842d() != null && this.f8909ab.m13842d().getMapConfig() != null) {
            this.f8892L = this.f8909ab.m13842d().getMapConfig().getMapPerPixelUnitLength() * m15875n();
            this.f8893M = this.f8909ab.m13842d().getMapConfig().getMapPerPixelUnitLength() * m15874o();
        }
    }
}
