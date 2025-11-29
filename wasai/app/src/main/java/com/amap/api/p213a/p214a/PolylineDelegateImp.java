package com.amap.api.p213a.p214a;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.os.Build;
import android.os.RemoteException;
import android.util.Log;
import com.amap.api.maps.AMapUtils;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.amap.api.maps.model.PolylineOptions;
import com.autonavi.amap.mapcore.AMapNativePolyline;
import com.autonavi.amap.mapcore.AMapNativeRenderer;
import com.autonavi.amap.mapcore.FPoint;
import com.autonavi.amap.mapcore.FPoint3;
import com.autonavi.amap.mapcore.FPointBounds;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.MapConfig;
import com.autonavi.amap.mapcore.Rectangle;
import com.autonavi.amap.mapcore.interfaces.IOverlay;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.amap.api.a.a.cu */
/* loaded from: classes.dex */
public class PolylineDelegateImp implements IPolylineDelegate {

    /* renamed from: J */
    private float f9047J;

    /* renamed from: K */
    private float f9048K;

    /* renamed from: L */
    private float f9049L;

    /* renamed from: M */
    private float f9050M;

    /* renamed from: P */
    private float[] f9053P;

    /* renamed from: Q */
    private int[] f9054Q;

    /* renamed from: R */
    private int[] f9055R;

    /* renamed from: U */
    private PolylineOptions f9058U;

    /* renamed from: Y */
    private GlShaderManager f9062Y;

    /* renamed from: e */
    private GlOverlayLayer f9071e;

    /* renamed from: f */
    private String f9072f;

    /* renamed from: p */
    private FloatBuffer f9082p;

    /* renamed from: g */
    private List<IPoint> f9073g = new ArrayList();

    /* renamed from: h */
    private List<FPoint> f9074h = new ArrayList();

    /* renamed from: i */
    private List<LatLng> f9075i = new ArrayList();

    /* renamed from: j */
    private List<BitmapDescriptor> f9076j = new ArrayList();

    /* renamed from: k */
    private List<OverlayTextureItem> f9077k = new ArrayList();

    /* renamed from: l */
    private List<Integer> f9078l = new ArrayList();

    /* renamed from: m */
    private List<Integer> f9079m = new ArrayList();

    /* renamed from: n */
    private List<Integer> f9080n = new ArrayList();

    /* renamed from: o */
    private List<Integer> f9081o = new ArrayList();

    /* renamed from: q */
    private BitmapDescriptor f9083q = null;

    /* renamed from: r */
    private Object f9084r = new Object();

    /* renamed from: s */
    private boolean f9085s = true;

    /* renamed from: t */
    private boolean f9086t = true;

    /* renamed from: u */
    private boolean f9087u = false;

    /* renamed from: v */
    private boolean f9088v = false;

    /* renamed from: w */
    private boolean f9089w = false;

    /* renamed from: x */
    private boolean f9090x = true;

    /* renamed from: y */
    private boolean f9091y = false;

    /* renamed from: z */
    private boolean f9092z = false;

    /* renamed from: A */
    private boolean f9038A = true;

    /* renamed from: B */
    private int f9039B = 0;

    /* renamed from: C */
    private int f9040C = 0;

    /* renamed from: D */
    private int f9041D = -16777216;

    /* renamed from: E */
    private int f9042E = 0;

    /* renamed from: F */
    private int f9043F = 0;

    /* renamed from: G */
    private float f9044G = 10.0f;

    /* renamed from: H */
    private float f9045H = 0.0f;

    /* renamed from: I */
    private float f9046I = 0.0f;

    /* renamed from: N */
    private float f9051N = 1.0f;

    /* renamed from: O */
    private float f9052O = 0.0f;

    /* renamed from: S */
    private boolean f9056S = false;

    /* renamed from: T */
    private FPointBounds f9057T = null;

    /* renamed from: a */
    Rect f9064a = null;

    /* renamed from: V */
    private int f9059V = 0;

    /* renamed from: W */
    private PolylineOptions.LineJoinType f9060W = PolylineOptions.LineJoinType.LineJoinBevel;

    /* renamed from: X */
    private PolylineOptions.LineCapType f9061X = PolylineOptions.LineCapType.LineCapRound;

    /* renamed from: Z */
    private long f9063Z = 0;

    /* renamed from: aa */
    private boolean f9065aa = false;

    /* renamed from: ab */
    private float f9066ab = -1.0f;

    /* renamed from: ac */
    private List<IPoint> f9067ac = new ArrayList();

    /* renamed from: b */
    int f9068b = 0;

    /* renamed from: c */
    ArrayList<FPoint> f9069c = new ArrayList<>();

    /* renamed from: d */
    long f9070d = 0;

    /* renamed from: a */
    public void m15788a(boolean z) {
        this.f9038A = z;
        this.f9071e.m13964g().setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolyline
    public void setGeodesic(boolean z) throws RemoteException {
        this.f9087u = z;
        this.f9071e.m13964g().setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolyline
    public boolean isGeodesic() {
        return this.f9087u;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolyline
    public void setDottedLine(boolean z) {
        int i = this.f9039B;
        if (i == 2 || i == 0) {
            this.f9088v = z;
            if (z && this.f9086t) {
                this.f9039B = 2;
            } else if (!z && this.f9086t) {
                this.f9039B = 0;
            }
            this.f9071e.m13964g().setRunLowFrame(false);
        }
    }

    /* renamed from: a */
    public void m15800a(int i) {
        this.f9043F = i;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolyline
    public boolean isDottedLine() {
        return this.f9088v;
    }

    public PolylineDelegateImp(GlOverlayLayer lkVar, PolylineOptions polylineOptions) {
        this.f9071e = lkVar;
        setOptions(polylineOptions);
        try {
            this.f9072f = getId();
        } catch (RemoteException e) {
            SDKLogHandler.m14807c(e, "PolylineDelegateImp", "create");
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    void m15790a(List<LatLng> list) throws RemoteException {
        boolean z;
        ArrayList arrayList = new ArrayList();
        LatLngBounds.Builder builder = LatLngBounds.builder();
        if (list != null) {
            LatLng latLng = null;
            z = false;
            for (LatLng latLng2 : list) {
                if (!this.f9087u) {
                    IPoint obtain = IPoint.obtain();
                    this.f9071e.m13964g().mo13954a(latLng2.latitude, latLng2.longitude, obtain);
                    arrayList.add(obtain);
                    builder.include(latLng2);
                } else if (latLng != null) {
                    if (Math.abs(latLng2.longitude - latLng.longitude) < 0.01d) {
                        IPoint obtain2 = IPoint.obtain();
                        this.f9071e.m13964g().mo13954a(latLng.latitude, latLng.longitude, obtain2);
                        arrayList.add(obtain2);
                        builder.include(latLng);
                        IPoint obtain3 = IPoint.obtain();
                        this.f9071e.m13964g().mo13954a(latLng2.latitude, latLng2.longitude, obtain3);
                        arrayList.add(obtain3);
                        builder.include(latLng2);
                    } else {
                        m15796a(latLng, latLng2, arrayList, builder);
                    }
                }
                if (latLng2 != null) {
                    if (!z && latLng2.longitude < -180.0d) {
                        this.f9065aa = true;
                        z = true;
                    }
                    if (!this.f9065aa && latLng2.longitude > 180.0d) {
                        this.f9065aa = true;
                    }
                }
                latLng = latLng2;
            }
        } else {
            z = false;
        }
        this.f9073g = arrayList;
        this.f9042E = 0;
        if (this.f9064a == null) {
            this.f9064a = new Rect();
        }
        C2044en.m15429a(this.f9064a);
        for (IPoint iPoint : this.f9073g) {
            if (z) {
                iPoint.x += 268435456;
            }
            C2044en.m15387b(this.f9064a, iPoint.x, iPoint.y);
        }
        this.f9064a.sort();
        this.f9071e.m13964g().setRunLowFrame(false);
    }

    /* renamed from: a */
    IPoint m15791a(IPoint iPoint, IPoint iPoint2, IPoint iPoint3, double d, int i) {
        IPoint obtain = IPoint.obtain();
        double d2 = iPoint2.x - iPoint.x;
        double d3 = iPoint2.y - iPoint.y;
        obtain.y = (int) (((i * d) / Math.sqrt(((d3 * d3) / (d2 * d2)) + 1.0d)) + iPoint3.y);
        obtain.x = (int) ((((iPoint3.y - obtain.y) * d3) / d2) + iPoint3.x);
        return obtain;
    }

    /* renamed from: a */
    void m15789a(List<IPoint> list, List<IPoint> list2, double d) {
        float f;
        if (list.size() == 3) {
            int i = 10;
            int i2 = 0;
            int i3 = 0;
            while (i3 <= i) {
                float f2 = i3;
                float f3 = f2 / 10.0f;
                IPoint obtain = IPoint.obtain();
                double d2 = 1.0d - f3;
                double d3 = d2 * d2;
                double d4 = 2.0f * f3 * d2;
                double d5 = (list.get(i2).x * d3) + (list.get(1).x * d4 * d) + (list.get(2).x * f);
                double d6 = (list.get(i2).y * d3) + (list.get(1).y * d4 * d) + (list.get(2).y * f);
                double d7 = d3 + (d4 * d) + (f3 * f3);
                obtain.x = (int) (d5 / d7);
                obtain.y = (int) (d6 / d7);
                list2.add(obtain);
                i3 = (int) (f2 + 1.0f);
                i = 10;
                i2 = 0;
            }
        }
    }

    /* renamed from: a */
    void m15796a(LatLng latLng, LatLng latLng2, List<IPoint> list, LatLngBounds.Builder builder) {
        double abs = (Math.abs(latLng.longitude - latLng2.longitude) * 3.141592653589793d) / 180.0d;
        LatLng latLng3 = new LatLng((latLng2.latitude + latLng.latitude) / 2.0d, (latLng2.longitude + latLng.longitude) / 2.0d, false);
        builder.include(latLng).include(latLng3).include(latLng2);
        int i = latLng3.latitude > 0.0d ? -1 : 1;
        IPoint obtain = IPoint.obtain();
        this.f9071e.m13964g().mo13954a(latLng.latitude, latLng.longitude, obtain);
        IPoint obtain2 = IPoint.obtain();
        this.f9071e.m13964g().mo13954a(latLng2.latitude, latLng2.longitude, obtain2);
        IPoint obtain3 = IPoint.obtain();
        this.f9071e.m13964g().mo13954a(latLng3.latitude, latLng3.longitude, obtain3);
        double d = abs * 0.5d;
        double cos = Math.cos(d);
        IPoint a = m15791a(obtain, obtain2, obtain3, Math.hypot(obtain.x - obtain2.x, obtain.y - obtain2.y) * 0.5d * Math.tan(d), i);
        ArrayList arrayList = new ArrayList();
        arrayList.add(obtain);
        arrayList.add(a);
        arrayList.add(obtain2);
        m15789a(arrayList, list, cos);
        obtain.recycle();
        a.recycle();
        obtain2.recycle();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void remove() throws RemoteException {
        this.f9071e.m13967d(getId());
        setVisible(false);
        this.f9071e.m13964g().setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public String getId() throws RemoteException {
        if (this.f9072f == null) {
            this.f9072f = this.f9071e.m13975a("Polyline");
        }
        return this.f9072f;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolyline
    public void setPoints(List<LatLng> list) throws RemoteException {
        try {
            this.f9075i = list;
            synchronized (this.f9084r) {
                m15790a(list);
            }
            this.f9090x = true;
            this.f9071e.m13964g().setRunLowFrame(false);
            this.f9058U.setPoints(list);
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "PolylineDelegateImp", "setPoints");
            this.f9073g.clear();
            th.printStackTrace();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolyline
    public List<LatLng> getPoints() throws RemoteException {
        return this.f9075i;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolyline
    public void setWidth(float f) throws RemoteException {
        this.f9044G = f;
        this.f9071e.m13964g().setRunLowFrame(false);
        this.f9058U.width(f);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolyline
    public float getWidth() throws RemoteException {
        return this.f9044G;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolyline
    public void setColor(int i) {
        int i2 = this.f9039B;
        if (i2 == 0 || i2 == 2) {
            this.f9041D = i;
            this.f9047J = Color.alpha(i) / 255.0f;
            this.f9048K = Color.red(i) / 255.0f;
            this.f9049L = Color.green(i) / 255.0f;
            this.f9050M = Color.blue(i) / 255.0f;
            if (this.f9086t) {
                if (this.f9088v) {
                    this.f9039B = 2;
                } else {
                    this.f9039B = 0;
                }
            }
            this.f9071e.m13964g().setRunLowFrame(false);
        }
        this.f9058U.color(i);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolyline
    public int getColor() throws RemoteException {
        return this.f9041D;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setZIndex(float f) throws RemoteException {
        this.f9045H = f;
        this.f9071e.m13966e();
        this.f9071e.m13964g().setRunLowFrame(false);
        PolylineOptions polylineOptions = this.f9058U;
        if (polylineOptions != null) {
            polylineOptions.zIndex(f);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public float getZIndex() throws RemoteException {
        return this.f9045H;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setVisible(boolean z) throws RemoteException {
        this.f9085s = z;
        this.f9071e.m13964g().setRunLowFrame(false);
        PolylineOptions polylineOptions = this.f9058U;
        if (polylineOptions != null) {
            polylineOptions.visible(z);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isVisible() throws RemoteException {
        return this.f9085s;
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
        if (this.f9065aa) {
            return true;
        }
        Rectangle geoRectangle = this.f9071e.m13964g().getMapConfig().getGeoRectangle();
        Rect rect = this.f9064a;
        return rect == null || geoRectangle == null || geoRectangle.isOverlap(rect);
    }

    /* renamed from: b */
    public boolean m15785b() throws RemoteException {
        if (this.f9066ab != -1.0f) {
            m15781b(this.f9067ac);
            return true;
        }
        m15781b(this.f9073g);
        return true;
    }

    /* renamed from: b */
    public boolean m15781b(List<IPoint> list) {
        synchronized (this.f9084r) {
            FPointBounds.Builder builder = new FPointBounds.Builder();
            this.f9074h.clear();
            int i = 0;
            this.f9092z = false;
            this.f9053P = new float[list.size() * 3];
            this.f9068b = this.f9053P.length;
            for (IPoint iPoint : list) {
                FPoint3 fPoint3 = new FPoint3();
                this.f9071e.m13964g().mo13947a(iPoint.x, iPoint.y, (FPoint) fPoint3);
                int i2 = i * 3;
                this.f9053P[i2] = fPoint3.x;
                this.f9053P[i2 + 1] = fPoint3.y;
                this.f9053P[i2 + 2] = 0.0f;
                if (this.f9078l != null) {
                    synchronized (this.f9078l) {
                        if (this.f9078l != null && this.f9078l.size() > i) {
                            fPoint3.setColorIndex(this.f9078l.get(i).intValue());
                        } else if (this.f9079m != null && this.f9079m.size() > i) {
                            fPoint3.setColorIndex(this.f9079m.get(i).intValue());
                        }
                    }
                }
                this.f9074h.add(fPoint3);
                builder.include(fPoint3);
                i++;
            }
            this.f9057T = builder.build();
            if (!this.f9038A) {
                this.f9082p = C2044en.m15400a(this.f9053P);
            }
            this.f9042E = list.size();
            m15774e();
        }
        return true;
    }

    /* renamed from: e */
    private void m15774e() {
        float mapPerPixelUnitLength = this.f9071e.m13964g().getMapConfig().getMapPerPixelUnitLength();
        if (this.f9042E > 5000) {
            float f = this.f9046I;
            if (f <= 12) {
                float f2 = (this.f9044G / 2.0f) + (f / 2.0f);
                if (f2 > 200.0f) {
                    f2 = 200.0f;
                }
                this.f9052O = mapPerPixelUnitLength * f2;
                return;
            }
            this.f9052O = mapPerPixelUnitLength * 10.0f;
            return;
        }
        this.f9052O = mapPerPixelUnitLength * 2.0f;
    }

    /* renamed from: e */
    private void m15772e(List<FPoint> list) throws RemoteException {
        int i;
        this.f9069c.clear();
        int size = list.size();
        if (size >= 2) {
            int i2 = 0;
            FPoint fPoint = list.get(0);
            this.f9069c.add(fPoint);
            FPoint fPoint2 = fPoint;
            int i3 = 1;
            while (true) {
                i = size - 1;
                if (i3 >= i) {
                    break;
                }
                FPoint fPoint3 = list.get(i3);
                if (i3 == 1 || m15793a(fPoint2, fPoint3)) {
                    this.f9069c.add(fPoint3);
                    fPoint2 = fPoint3;
                } else {
                    ArrayList<FPoint> arrayList = this.f9069c;
                    arrayList.set(arrayList.size() - 1, fPoint3);
                }
                i3++;
            }
            this.f9069c.add(list.get(i));
            int size2 = this.f9069c.size() * 3;
            this.f9068b = size2;
            float[] fArr = this.f9053P;
            if (fArr == null || fArr.length < this.f9068b) {
                this.f9053P = new float[size2];
            }
            int i4 = this.f9039B;
            if (i4 == 5 || i4 == 3 || i4 == 4) {
                int[] iArr = new int[this.f9069c.size()];
                ArrayList arrayList2 = new ArrayList();
                int i5 = 0;
                int i6 = 0;
                for (int i7 = 0; i7 < size2 / 3; i7++) {
                    FPoint3 fPoint32 = (FPoint3) this.f9069c.get(i7);
                    int i8 = i7 * 3;
                    this.f9053P[i8] = fPoint32.x;
                    this.f9053P[i8 + 1] = fPoint32.y;
                    this.f9053P[i8 + 2] = 0.0f;
                    i5 = fPoint32.colorIndex;
                    if (i7 == 0) {
                        arrayList2.add(Integer.valueOf(i5));
                    } else if (i5 != i5) {
                        if (i5 == -1) {
                            i5 = i5;
                        }
                        arrayList2.add(Integer.valueOf(i5));
                    }
                    iArr[i6] = i7;
                    i6++;
                }
                this.f9054Q = new int[arrayList2.size()];
                int[] iArr2 = this.f9054Q;
                System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
                this.f9080n = arrayList2;
                this.f9081o = arrayList2;
                return;
            }
            Iterator<FPoint> it2 = this.f9069c.iterator();
            while (it2.hasNext()) {
                FPoint next = it2.next();
                int i9 = i2 * 3;
                this.f9053P[i9] = next.x;
                this.f9053P[i9 + 1] = next.y;
                this.f9053P[i9 + 2] = 0.0f;
                i2++;
            }
        }
    }

    /* renamed from: a */
    private boolean m15793a(FPoint fPoint, FPoint fPoint2) {
        return ((fPoint instanceof FPoint3) && (fPoint2 instanceof FPoint3) && ((FPoint3) fPoint).colorIndex != ((FPoint3) fPoint2).colorIndex) || Math.abs(fPoint2.x - fPoint.x) >= this.f9052O || Math.abs(fPoint2.y - fPoint.y) >= this.f9052O;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolyline
    public void setCustomTexture(BitmapDescriptor bitmapDescriptor) {
        long nanoTime = System.nanoTime();
        if (nanoTime - this.f9070d >= 16) {
            this.f9070d = nanoTime;
            if (bitmapDescriptor != null) {
                synchronized (this) {
                    if (!bitmapDescriptor.equals(this.f9083q)) {
                        this.f9086t = false;
                        this.f9089w = false;
                        this.f9039B = 1;
                        this.f9083q = bitmapDescriptor;
                        this.f9071e.m13964g().setRunLowFrame(false);
                        if (this.f9058U != null) {
                            this.f9058U.setCustomTexture(bitmapDescriptor);
                        }
                    }
                }
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: a */
    public void mo15758a(MapConfig mapConfig) throws RemoteException {
        List<IPoint> list;
        int i;
        GlShaderManager czVar;
        if (this.f9063Z == 0) {
            this.f9063Z = AMapNativePolyline.nativeCreate();
            long j = this.f9063Z;
            if (!(j == 0 || (czVar = this.f9062Y) == null)) {
                AMapNativePolyline.nativeSetGLShaderManager(j, czVar.m15675a());
            }
        }
        if (this.f9066ab != -1.0f) {
            list = this.f9067ac;
        } else {
            list = this.f9073g;
        }
        if (!(list == null || list.size() == 0 || this.f9044G <= 0.0f || this.f9071e.m13964g() == null)) {
            synchronized (this.f9084r) {
                int sx = mapConfig.getSX();
                int sy = mapConfig.getSY();
                int beyond180Mode = mapConfig.getGeoRectangle().getBeyond180Mode();
                int size = this.f9074h.size();
                int size2 = list.size();
                if (size == size2) {
                    for (int i2 = 0; i2 < size2; i2++) {
                        IPoint iPoint = list.get(i2);
                        FPoint fPoint = this.f9074h.get(i2);
                        fPoint.x = iPoint.x - sx;
                        fPoint.y = iPoint.y - sy;
                        if (this.f9065aa && (beyond180Mode < 0 || mapConfig.getSX() < 134217728)) {
                            fPoint.x -= 2.68435456E8f;
                        }
                    }
                } else {
                    this.f9074h.clear();
                    int i3 = 0;
                    for (int i4 = 0; i4 < size2; i4++) {
                        IPoint iPoint2 = list.get(i4);
                        FPoint3 fPoint3 = new FPoint3();
                        if (this.f9078l != null) {
                            synchronized (this.f9078l) {
                                if (this.f9078l != null && this.f9078l.size() > i3) {
                                    fPoint3.setColorIndex(this.f9078l.get(i3).intValue());
                                }
                            }
                        }
                        fPoint3.x = iPoint2.x - sx;
                        fPoint3.y = iPoint2.y - sy;
                        if (this.f9065aa && (beyond180Mode < 0 || mapConfig.getSX() < 134217728)) {
                            fPoint3.x -= 2.68435456E8f;
                        }
                        this.f9074h.add(fPoint3);
                        i3++;
                    }
                }
            }
            if (this.f9090x) {
                m15785b();
                this.f9090x = false;
            } else if (this.f9091y) {
                synchronized (this.f9084r) {
                    int size3 = this.f9074h.size();
                    synchronized (this.f9078l) {
                        int size4 = this.f9078l.size();
                        for (i = 0; i < size3; i++) {
                            if (size4 > i) {
                                ((FPoint3) this.f9074h.get(i)).setColorIndex(this.f9078l.get(i).intValue());
                            }
                        }
                    }
                }
            }
            if (this.f9053P != null && this.f9042E > 0) {
                m15782b(this.f9071e.m13964g().getMapConfig());
            }
            this.f9092z = true;
        }
    }

    /* renamed from: b */
    private void m15782b(MapConfig mapConfig) {
        float mapLenWithWin = this.f9071e.m13964g().mo13919c().getMapLenWithWin((int) this.f9044G);
        switch (this.f9039B) {
            case 0:
                m15770f(mapLenWithWin, mapConfig);
                return;
            case 1:
                if (this.f9038A) {
                    m15776d(mapLenWithWin, mapConfig);
                    return;
                } else {
                    m15770f(mapLenWithWin, mapConfig);
                    return;
                }
            case 2:
                if (this.f9043F == -1) {
                    m15770f(mapLenWithWin, mapConfig);
                    return;
                } else {
                    m15773e(mapLenWithWin, mapConfig);
                    return;
                }
            case 3:
                m15779c(mapLenWithWin, mapConfig);
                return;
            case 4:
                m15784b(mapLenWithWin, mapConfig);
                return;
            case 5:
                if (this.f9038A) {
                    m15801a(mapLenWithWin, mapConfig);
                    return;
                } else {
                    m15779c(mapLenWithWin, mapConfig);
                    return;
                }
            default:
                return;
        }
    }

    /* renamed from: a */
    private void m15801a(float f, MapConfig mapConfig) {
        List<FPoint> list;
        int[] iArr;
        boolean z = false;
        if (!this.f9089w) {
            try {
                if (this.f9076j != null) {
                    this.f9055R = new int[this.f9076j.size()];
                    boolean z2 = Build.VERSION.SDK_INT >= 12;
                    m15771f();
                    int i = 0;
                    for (BitmapDescriptor bitmapDescriptor : this.f9076j) {
                        this.f9055R[i] = m15787a(z2, bitmapDescriptor, false);
                        i++;
                    }
                    this.f9089w = true;
                }
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "MarkerDelegateImp", "loadtexture");
                return;
            }
        }
        FPoint[] clipMapRect = mapConfig.getGeoRectangle().getClipMapRect();
        try {
            List<FPoint> list2 = this.f9074h;
            if (m15786a(clipMapRect)) {
                synchronized (this.f9084r) {
                    list = C2044en.m15381b(clipMapRect, this.f9074h, false);
                }
            } else {
                list = list2;
            }
            if (list.size() >= 2) {
                m15772e(list);
                synchronized (this.f9080n) {
                    iArr = new int[this.f9080n.size()];
                    for (int i2 = 0; i2 < iArr.length; i2++) {
                        int intValue = this.f9080n.get(i2).intValue();
                        if (intValue < 0) {
                            intValue = 0;
                        }
                        iArr[i2] = this.f9055R[intValue];
                    }
                }
                if (this.f9054Q != null) {
                    z = true;
                }
                if (true && z) {
                    AMapNativeRenderer.nativeDrawLineByMultiTextureID(this.f9053P, this.f9068b, f, iArr, iArr.length, this.f9054Q, this.f9054Q.length, 1.0f - this.f9051N, this.f9071e.m13963h(), this.f9061X.getTypeValue(), this.f9060W.getTypeValue());
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: f */
    private void m15771f() {
        GlOverlayLayer lkVar;
        List<OverlayTextureItem> list = this.f9077k;
        if (list != null) {
            for (OverlayTextureItem dVar : list) {
                if (!(dVar == null || (lkVar = this.f9071e) == null)) {
                    lkVar.m13986a(dVar);
                }
            }
            this.f9077k.clear();
        }
    }

    /* renamed from: a */
    private void m15798a(OverlayTextureItem dVar) {
        if (dVar != null) {
            this.f9077k.add(dVar);
            dVar.m15655g();
        }
    }

    /* renamed from: a */
    private int m15787a(boolean z, BitmapDescriptor bitmapDescriptor, boolean z2) {
        if (z2) {
            m15771f();
        }
        int i = 0;
        OverlayTextureItem dVar = null;
        if (!z || (dVar = this.f9071e.m13983a(bitmapDescriptor)) == null) {
            if (dVar == null) {
                dVar = new OverlayTextureItem(bitmapDescriptor, 0);
            }
            Bitmap bitmap = bitmapDescriptor.getBitmap();
            if (bitmap != null && !bitmap.isRecycled()) {
                i = m15768g();
                if (z) {
                    dVar.m15664a(i);
                    this.f9071e.m13964g().mo13941a(dVar);
                }
                m15798a(dVar);
                C2044en.m15390b(i, bitmap, true);
            }
            return i;
        }
        int f = dVar.m15656f();
        m15798a(dVar);
        return f;
    }

    /* renamed from: b */
    private void m15784b(float f, MapConfig mapConfig) {
        List<FPoint> list;
        int[] iArr = new int[this.f9079m.size()];
        boolean z = false;
        for (int i = 0; i < this.f9079m.size(); i++) {
            iArr[i] = this.f9079m.get(i).intValue();
        }
        FPoint[] clipMapRect = mapConfig.getGeoRectangle().getClipMapRect();
        try {
            List<FPoint> list2 = this.f9074h;
            if (m15786a(clipMapRect)) {
                synchronized (this.f9084r) {
                    list = C2044en.m15381b(clipMapRect, this.f9074h, false);
                }
            } else {
                list = list2;
            }
            if (list.size() >= 2) {
                m15772e(list);
                int[] iArr2 = new int[this.f9081o.size()];
                for (int i2 = 0; i2 < iArr2.length; i2++) {
                    iArr2[i2] = this.f9081o.get(i2).intValue();
                }
                if (this.f9054Q != null) {
                    z = true;
                }
                if (true && z) {
                    AMapNativeRenderer.nativeDrawGradientColorLine(this.f9053P, this.f9068b, f, iArr2, iArr2.length, this.f9054Q, this.f9054Q.length, this.f9071e.m13964g().mo13914d(), this.f9071e.m13963h(), this.f9061X.getTypeValue(), this.f9060W.getTypeValue());
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: c */
    private void m15779c(float f, MapConfig mapConfig) {
        List<FPoint> list;
        int[] iArr = new int[this.f9079m.size()];
        boolean z = false;
        for (int i = 0; i < this.f9079m.size(); i++) {
            iArr[i] = this.f9079m.get(i).intValue();
        }
        FPoint[] clipMapRect = mapConfig.getGeoRectangle().getClipMapRect();
        try {
            List<FPoint> list2 = this.f9074h;
            if (m15786a(clipMapRect)) {
                synchronized (this.f9084r) {
                    list = C2044en.m15381b(clipMapRect, this.f9074h, false);
                }
            } else {
                list = list2;
            }
            if (list.size() >= 2) {
                m15772e(list);
                int[] iArr2 = new int[this.f9081o.size()];
                for (int i2 = 0; i2 < iArr2.length; i2++) {
                    iArr2[i2] = this.f9081o.get(i2).intValue();
                }
                if (this.f9054Q != null) {
                    z = true;
                }
                if (true && z) {
                    AMapNativeRenderer.nativeDrawLineByMultiColor(this.f9053P, this.f9068b, f, this.f9071e.m13964g().mo13914d(), iArr2, iArr2.length, this.f9054Q, this.f9054Q.length, this.f9071e.m13963h(), this.f9061X.getTypeValue(), this.f9060W.getTypeValue());
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: d */
    private void m15776d(float f, MapConfig mapConfig) {
        List<FPoint> list;
        if (!this.f9089w) {
            synchronized (this) {
                try {
                    if (this.f9083q != null) {
                        this.f9040C = m15787a(Build.VERSION.SDK_INT >= 12, this.f9083q, true);
                        this.f9089w = true;
                    }
                } finally {
                }
            }
        }
        try {
            if (mapConfig.getChangeRatio() == 1.0d && this.f9053P != null) {
                this.f9059V++;
                if (this.f9059V > 2) {
                    AMapNativeRenderer.nativeDrawLineByTextureID(this.f9053P, this.f9068b, f, this.f9040C, this.f9048K, this.f9049L, this.f9050M, this.f9047J, 1.0f - this.f9051N, false, false, false, this.f9071e.m13963h(), this.f9061X.getTypeValue(), this.f9060W.getTypeValue());
                    return;
                }
            }
            this.f9059V = 0;
            FPoint[] clipMapRect = mapConfig.getGeoRectangle().getClipMapRect();
            List<FPoint> list2 = this.f9074h;
            if (m15786a(clipMapRect)) {
                synchronized (this.f9084r) {
                    list = C2044en.m15398a(clipMapRect, this.f9074h, false);
                }
            } else {
                list = list2;
            }
            if (list.size() >= 2) {
                m15772e(list);
                AMapNativeRenderer.nativeDrawLineByTextureID(this.f9053P, this.f9068b, f, this.f9040C, this.f9048K, this.f9049L, this.f9050M, this.f9047J, 1.0f - this.f9051N, false, false, false, this.f9071e.m13963h(), this.f9061X.getTypeValue(), this.f9060W.getTypeValue());
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: e */
    private void m15773e(float f, MapConfig mapConfig) {
        if (!this.f9089w) {
            synchronized (this) {
                try {
                    if (this.f9083q != null) {
                        this.f9040C = m15787a(Build.VERSION.SDK_INT >= 12, this.f9083q, true);
                        this.f9089w = true;
                    }
                } finally {
                }
            }
        }
        try {
            List<FPoint> list = this.f9074h;
            if (this.f9071e.m13964g() != null) {
                if (mapConfig.getChangeRatio() == 1.0d && this.f9053P != null) {
                    this.f9059V++;
                    if (this.f9059V > 2) {
                        AMapNativeRenderer.nativeDrawLineByTextureID(this.f9053P, this.f9068b, f, this.f9071e.m13964g().mo13906f(this.f9043F), this.f9048K, this.f9049L, this.f9050M, this.f9047J, 0.0f, true, true, false, this.f9071e.m13963h(), this.f9061X.getTypeValue(), this.f9060W.getTypeValue());
                        return;
                    }
                }
                this.f9059V = 0;
                FPoint[] clipMapRect = mapConfig.getGeoRectangle().getClipMapRect();
                if (m15786a(clipMapRect)) {
                    synchronized (this.f9084r) {
                        list = C2044en.m15398a(clipMapRect, this.f9074h, false);
                    }
                }
                if (list.size() >= 2) {
                    m15772e(list);
                    AMapNativeRenderer.nativeDrawLineByTextureID(this.f9053P, this.f9068b, f, this.f9071e.m13964g().mo13906f(this.f9043F), this.f9048K, this.f9049L, this.f9050M, this.f9047J, 0.0f, true, true, false, this.f9071e.m13963h(), this.f9061X.getTypeValue(), this.f9060W.getTypeValue());
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: f */
    private void m15770f(float f, MapConfig mapConfig) {
        try {
            List<FPoint> list = this.f9074h;
            if (this.f9071e.m13964g() != null) {
                if (mapConfig.getChangeRatio() == 1.0d && this.f9053P != null) {
                    this.f9059V++;
                    if (this.f9059V > 2) {
                        if (this.f9063Z == 0 || this.f9062Y == null) {
                            AMapNativeRenderer.nativeDrawLineByTextureID(this.f9053P, this.f9068b, f, this.f9071e.m13964g().mo13914d(), this.f9048K, this.f9049L, this.f9050M, this.f9047J, 0.0f, false, true, false, this.f9071e.m13963h(), this.f9061X.getTypeValue(), this.f9060W.getTypeValue());
                            return;
                        } else {
                            AMapNativePolyline.nativeDrawLineByTextureID(this.f9063Z, this.f9053P, this.f9068b, f, this.f9071e.m13964g().mo13914d(), this.f9048K, this.f9049L, this.f9050M, this.f9047J, 0.0f, false, true, false, this.f9071e.m13963h(), this.f9061X.getTypeValue(), this.f9060W.getTypeValue());
                            return;
                        }
                    }
                }
                this.f9059V = 0;
                FPoint[] clipMapRect = mapConfig.getGeoRectangle().getClipMapRect();
                if (m15786a(clipMapRect)) {
                    synchronized (this.f9084r) {
                        list = C2044en.m15398a(clipMapRect, this.f9074h, false);
                    }
                }
                if (list.size() >= 2) {
                    m15772e(list);
                    if (this.f9063Z == 0 || this.f9062Y == null) {
                        AMapNativeRenderer.nativeDrawLineByTextureID(this.f9053P, this.f9068b, f, this.f9071e.m13964g().mo13914d(), this.f9048K, this.f9049L, this.f9050M, this.f9047J, 0.0f, false, true, false, this.f9071e.m13963h(), this.f9061X.getTypeValue(), this.f9060W.getTypeValue());
                    } else {
                        AMapNativePolyline.nativeDrawLineByTextureID(this.f9063Z, this.f9053P, this.f9068b, f, this.f9071e.m13964g().mo13914d(), this.f9048K, this.f9049L, this.f9050M, this.f9047J, 0.0f, false, true, false, this.f9071e.m13963h(), this.f9061X.getTypeValue(), this.f9060W.getTypeValue());
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: g */
    private int m15768g() {
        int[] iArr = {0};
        GLES20.glGenTextures(1, iArr, 0);
        return iArr[0];
    }

    /* renamed from: a */
    private boolean m15786a(FPoint[] fPointArr) {
        this.f9046I = this.f9071e.m13964g().mo13905g();
        m15774e();
        if (this.f9046I <= (this.f9073g.size() > 10000 ? 7 : 3)) {
            return false;
        }
        try {
            if (this.f9071e.m13964g() == null) {
                return false;
            }
            if (C2044en.m15415a(this.f9057T.northeast, fPointArr)) {
                return !C2044en.m15415a(this.f9057T.southwest, fPointArr);
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void destroy() {
        try {
            remove();
            if (this.f9077k != null && this.f9077k.size() > 0) {
                for (int i = 0; i < this.f9077k.size(); i++) {
                    OverlayTextureItem dVar = this.f9077k.get(i);
                    if (dVar != null) {
                        this.f9071e.m13986a(dVar);
                        this.f9071e.m13964g().mo13916c(dVar.m15652j());
                    }
                }
                this.f9077k.clear();
            }
            if (this.f9053P != null) {
                this.f9053P = null;
            }
            if (this.f9082p != null) {
                this.f9082p.clear();
                this.f9082p = null;
            }
            if (this.f9076j != null && this.f9076j.size() > 0) {
                for (BitmapDescriptor bitmapDescriptor : this.f9076j) {
                    bitmapDescriptor.recycle();
                }
            }
            synchronized (this) {
                if (this.f9083q != null) {
                    this.f9083q.recycle();
                }
            }
            if (this.f9079m != null) {
                this.f9079m.clear();
                this.f9079m = null;
            }
            if (this.f9078l != null) {
                synchronized (this.f9078l) {
                    this.f9078l.clear();
                    this.f9078l = null;
                }
            }
            if (this.f9075i != null) {
                this.f9075i.clear();
                this.f9075i = null;
            }
            this.f9058U = null;
            if (this.f9063Z != 0) {
                AMapNativePolyline.nativeDestroy(this.f9063Z);
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "PolylineDelegateImp", "destroy");
            th.printStackTrace();
            Log.d("destroy erro", "PolylineDelegateImp destroy");
        }
    }

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: c */
    public boolean mo15752c() {
        return this.f9092z;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolyline
    public LatLng getNearestLatLng(LatLng latLng) {
        List<LatLng> list;
        if (latLng == null || (list = this.f9075i) == null || list.size() == 0) {
            return null;
        }
        int i = 0;
        float f = 0.0f;
        for (int i2 = 0; i2 < this.f9075i.size(); i2++) {
            try {
                if (i2 == 0) {
                    f = AMapUtils.calculateLineDistance(latLng, this.f9075i.get(i2));
                } else {
                    float calculateLineDistance = AMapUtils.calculateLineDistance(latLng, this.f9075i.get(i2));
                    if (f > calculateLineDistance) {
                        i = i2;
                        f = calculateLineDistance;
                    }
                }
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "PolylineDelegateImp", "getNearestLatLng");
                th.printStackTrace();
                return null;
            }
        }
        return this.f9075i.get(i);
    }

    @Override // com.amap.api.p213a.p214a.IPolylineDelegate
    /* renamed from: a */
    public boolean mo15797a(LatLng latLng) {
        float[] fArr = this.f9053P;
        float[] fArr2 = new float[fArr.length];
        System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
        if (fArr2.length / 3 < 2) {
            return false;
        }
        try {
            ArrayList<FPoint> h = m15767h();
            if (h != null) {
                if (h.size() >= 1) {
                    double mapLenWithWin = this.f9071e.m13964g().mo13919c().getMapLenWithWin(((int) this.f9044G) / 4);
                    double mapLenWithWin2 = this.f9071e.m13964g().mo13919c().getMapLenWithWin(5);
                    FPoint b = m15783b(latLng);
                    FPoint fPoint = null;
                    int i = 0;
                    while (i < h.size() - 1) {
                        if (i == 0) {
                            fPoint = h.get(i);
                        }
                        i++;
                        FPoint fPoint2 = h.get(i);
                        if ((mapLenWithWin2 + mapLenWithWin) - m15792a(b, fPoint, fPoint2) >= 0.0d) {
                            h.clear();
                            return true;
                        }
                        fPoint = fPoint2;
                    }
                    h.clear();
                    return false;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: h */
    private ArrayList<FPoint> m15767h() {
        ArrayList<FPoint> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            float[] fArr = this.f9053P;
            if (i >= fArr.length) {
                return arrayList;
            }
            float f = fArr[i];
            int i2 = i + 1;
            arrayList.add(FPoint.obtain(f, fArr[i2]));
            i = i2 + 1 + 1;
        }
    }

    /* renamed from: a */
    private double m15792a(FPoint fPoint, FPoint fPoint2, FPoint fPoint3) {
        return m15802a(fPoint.x, fPoint.y, fPoint2.x, fPoint2.y, fPoint3.x, fPoint3.y);
    }

    /* renamed from: b */
    private FPoint m15783b(LatLng latLng) {
        IPoint obtain = IPoint.obtain();
        this.f9071e.m13964g().mo13954a(latLng.latitude, latLng.longitude, obtain);
        FPoint obtain2 = FPoint.obtain();
        this.f9071e.m13964g().mo13947a(obtain.x, obtain.y, obtain2);
        obtain.recycle();
        return obtain2;
    }

    /* renamed from: a */
    private double m15802a(double d, double d2, double d3, double d4, double d5, double d6) {
        double d7 = d5 - d3;
        double d8 = d - d3;
        double d9 = d6 - d4;
        double d10 = d2 - d4;
        double d11 = (d7 * d8) + (d9 * d10);
        if (d11 <= 0.0d) {
            return Math.sqrt((d8 * d8) + (d10 * d10));
        }
        double d12 = (d7 * d7) + (d9 * d9);
        if (d11 >= d12) {
            double d13 = d - d5;
            double d14 = d2 - d6;
            return Math.sqrt((d13 * d13) + (d14 * d14));
        }
        double d15 = d11 / d12;
        double d16 = d - (d3 + (d7 * d15));
        double d17 = (d4 + (d9 * d15)) - d2;
        return Math.sqrt((d16 * d16) + (d17 * d17));
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolyline
    public void setTransparency(float f) {
        this.f9051N = (float) Math.min(1.0d, Math.max(0.0d, f));
        this.f9071e.m13964g().setRunLowFrame(false);
    }

    /* renamed from: c */
    public void m15778c(List<BitmapDescriptor> list) {
        if (list != null && list.size() != 0) {
            if (list.size() > 1) {
                this.f9086t = false;
                this.f9039B = 5;
                this.f9076j = list;
                this.f9071e.m13964g().setRunLowFrame(false);
                return;
            }
            setCustomTexture(list.get(0));
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolyline
    public void setCustemTextureIndex(List<Integer> list) {
        if (list != null && list.size() != 0) {
            try {
                synchronized (this.f9078l) {
                    this.f9078l.clear();
                    this.f9078l.addAll(list);
                    this.f9080n = m15769f(list);
                    this.f9091y = true;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: d */
    public void m15775d(List<Integer> list) {
        if (list != null && list.size() != 0) {
            this.f9079m = list;
            if (list.size() > 1) {
                this.f9086t = false;
                this.f9081o = m15769f(list);
                this.f9039B = 3;
                this.f9071e.m13964g().setRunLowFrame(false);
                return;
            }
            setColor(list.get(0).intValue());
        }
    }

    /* renamed from: b */
    public void m15780b(boolean z) {
        List<Integer> list;
        if (z && (list = this.f9079m) != null && list.size() > 1) {
            this.f9039B = 4;
            this.f9071e.m13964g().setRunLowFrame(false);
        }
    }

    /* renamed from: f */
    private List<Integer> m15769f(List<Integer> list) {
        int[] iArr = new int[list.size()];
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            int intValue = list.get(i3).intValue();
            if (i3 == 0) {
                arrayList.add(Integer.valueOf(intValue));
            } else if (intValue != i) {
                arrayList.add(Integer.valueOf(intValue));
            }
            iArr[i2] = i3;
            i2++;
            i = intValue;
        }
        this.f9054Q = new int[arrayList.size()];
        int[] iArr2 = this.f9054Q;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
        return arrayList;
    }

    /* renamed from: d */
    public void m15777d() {
        this.f9089w = false;
        this.f9040C = 0;
        int[] iArr = this.f9055R;
        if (iArr != null) {
            Arrays.fill(iArr, 0);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setAboveMaskLayer(boolean z) {
        this.f9056S = z;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isAboveMaskLayer() {
        return this.f9056S;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolyline
    public void setOptions(PolylineOptions polylineOptions) {
        if (polylineOptions != null) {
            this.f9058U = polylineOptions;
            try {
                setColor(polylineOptions.getColor());
                setGeodesic(polylineOptions.isGeodesic());
                setDottedLine(polylineOptions.isDottedLine());
                m15800a(polylineOptions.getDottedLineType());
                setAboveMaskLayer(polylineOptions.isAboveMaskLayer());
                setVisible(polylineOptions.isVisible());
                setWidth(polylineOptions.getWidth());
                setZIndex(polylineOptions.getZIndex());
                m15788a(polylineOptions.isUseTexture());
                setTransparency(polylineOptions.getTransparency());
                m15795a(polylineOptions.getLineCapType());
                m15794a(polylineOptions.getLineJoinType());
                if (polylineOptions.getColorValues() != null) {
                    m15775d(polylineOptions.getColorValues());
                    m15780b(polylineOptions.isUseGradient());
                }
                if (polylineOptions.getCustomTexture() != null) {
                    setCustomTexture(polylineOptions.getCustomTexture());
                    m15777d();
                }
                if (polylineOptions.getCustomTextureList() != null) {
                    m15778c(polylineOptions.getCustomTextureList());
                    setCustemTextureIndex(polylineOptions.getCustomTextureIndex());
                    m15777d();
                }
                setPoints(polylineOptions.getPoints());
                setShownRatio(polylineOptions.getShownRatio());
            } catch (RemoteException e) {
                SDKLogHandler.m14807c(e, "PolylineDelegateImp", "setOptions");
                e.printStackTrace();
            }
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolyline
    public PolylineOptions getOptions() {
        return this.f9058U;
    }

    /* renamed from: a */
    public void m15794a(PolylineOptions.LineJoinType lineJoinType) {
        this.f9060W = lineJoinType;
    }

    /* renamed from: a */
    public void m15795a(PolylineOptions.LineCapType lineCapType) {
        this.f9061X = lineCapType;
    }

    /* renamed from: a */
    public void m15799a(GlShaderManager czVar) {
        this.f9062Y = czVar;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolyline
    public void setShownRatio(float f) {
        int size;
        this.f9066ab = f;
        synchronized (this.f9084r) {
            int size2 = this.f9073g.size();
            if (size2 >= 2) {
                float f2 = this.f9066ab;
                if (f2 < 0.0f) {
                    f2 = 0.0f;
                } else if (f2 >= size2) {
                    f2 = size2 - 1;
                }
                if (this.f9087u) {
                    if (this.f9075i.size() >= 2) {
                        f2 = (f2 / (size - 1)) * (size2 - 1);
                    } else {
                        return;
                    }
                }
                this.f9067ac.clear();
                int floor = (int) Math.floor(f2);
                IPoint iPoint = null;
                int i = 0;
                while (true) {
                    if (i >= size2) {
                        break;
                    }
                    IPoint iPoint2 = this.f9073g.get(i);
                    if (i > floor) {
                        float f3 = f2 - floor;
                        if (f != 0.0f && iPoint != null) {
                            IPoint iPoint3 = new IPoint();
                            iPoint3.x = (int) (iPoint.x + ((iPoint2.x - iPoint.x) * f3));
                            iPoint3.y = (int) (iPoint.y + ((iPoint2.y - iPoint.y) * f3));
                            this.f9067ac.add(iPoint3);
                        }
                    } else {
                        this.f9067ac.add(iPoint2);
                        i++;
                        iPoint = iPoint2;
                    }
                }
                this.f9090x = true;
                this.f9071e.m13964g().setRunLowFrame(false);
                this.f9058U.setShownRatio(f);
            }
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolyline
    public float getShownRatio() {
        return this.f9066ab;
    }
}
