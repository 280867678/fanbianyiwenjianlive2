package com.amap.api.p213a.p214a;

import android.opengl.GLES20;
import android.os.RemoteException;
import android.util.Log;
import com.amap.api.maps.AMapUtils;
import com.amap.api.maps.model.BaseHoleOptions;
import com.amap.api.maps.model.CircleHoleOptions;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.PolygonHoleOptions;
import com.amap.api.p213a.p214a.GlShaderManager;
import com.autonavi.amap.mapcore.FPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.MapConfig;
import com.autonavi.amap.mapcore.interfaces.IOverlay;
import com.autonavi.p231ae.gmap.GLMapState;
import com.tencent.imsdk.TIMImageElem;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.amap.api.a.a.by */
/* loaded from: classes.dex */
public class CircleDelegateImp implements ICircleDelegate {

    /* renamed from: i */
    private String f8800i;

    /* renamed from: j */
    private IAMapDelegate f8801j;

    /* renamed from: k */
    private FloatBuffer f8802k;

    /* renamed from: p */
    private List<BaseHoleOptions> f8807p;

    /* renamed from: q */
    private List<BaseHoleOptions> f8808q;

    /* renamed from: r */
    private int f8809r;

    /* renamed from: s */
    private int f8810s;

    /* renamed from: t */
    private FloatBuffer f8811t;

    /* renamed from: u */
    private FloatBuffer f8812u;

    /* renamed from: x */
    private GlShaderManager.C2016e f8814x;

    /* renamed from: v */
    private static Object f8789v = new Object();

    /* renamed from: y */
    private static float f8790y = 4.0075016E7f;

    /* renamed from: z */
    private static int f8791z = 256;

    /* renamed from: A */
    private static int f8787A = 20;

    /* renamed from: B */
    private static double f8788B = 1.0E10d;

    /* renamed from: b */
    private LatLng f8793b = null;

    /* renamed from: c */
    private double f8794c = 0.0d;

    /* renamed from: d */
    private float f8795d = 10.0f;

    /* renamed from: e */
    private int f8796e = -16777216;

    /* renamed from: f */
    private int f8797f = 0;

    /* renamed from: g */
    private float f8798g = 0.0f;

    /* renamed from: h */
    private boolean f8799h = true;

    /* renamed from: l */
    private int f8803l = 0;

    /* renamed from: m */
    private boolean f8804m = false;

    /* renamed from: n */
    private IPoint f8805n = IPoint.obtain();

    /* renamed from: o */
    private FPoint f8806o = FPoint.obtain();

    /* renamed from: w */
    private int f8813w = -1;

    /* renamed from: a */
    float f8792a = 0.0f;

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

    public CircleDelegateImp(IAMapDelegate lmVar) {
        this.f8801j = lmVar;
        try {
            this.f8800i = getId();
        } catch (RemoteException e) {
            SDKLogHandler.m14807c(e, "CircleDelegateImp", "create");
            e.printStackTrace();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void remove() throws RemoteException {
        this.f8801j.mo13932a(getId());
        this.f8801j.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public String getId() throws RemoteException {
        if (this.f8800i == null) {
            this.f8800i = this.f8801j.mo13912d("Circle");
        }
        return this.f8800i;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setZIndex(float f) throws RemoteException {
        this.f8798g = f;
        this.f8801j.mo13907f();
        this.f8801j.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public float getZIndex() throws RemoteException {
        return this.f8798g;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setVisible(boolean z) throws RemoteException {
        this.f8799h = z;
        this.f8801j.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isVisible() throws RemoteException {
        return this.f8799h;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean equalsRemote(IOverlay iOverlay) throws RemoteException {
        return equals(iOverlay) || iOverlay.getId().equals(getId());
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ICircle
    public int getDottedLineType() {
        return this.f8813w;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ICircle
    public void setDottedLineType(int i) {
        this.f8813w = i;
    }

    /* renamed from: b */
    public boolean m15919b() throws RemoteException {
        double d;
        synchronized (f8789v) {
            int i = 0;
            this.f8804m = false;
            if (this.f8793b != null) {
                float[] fArr = new float[1086];
                double b = m15918b(this.f8793b.latitude) * this.f8794c;
                this.f8801j.mo13919c();
                this.f8806o.x = this.f8805n.x - this.f8801j.getMapConfig().getSX();
                this.f8806o.y = this.f8805n.y - this.f8801j.getMapConfig().getSY();
                fArr[0] = this.f8806o.x;
                fArr[1] = this.f8806o.y;
                fArr[2] = 0.0f;
                while (i < 361) {
                    double d2 = this.f8805n.x;
                    int cos = (int) (this.f8805n.y + (Math.cos((i * 3.141592653589793d) / 180.0d) * b));
                    this.f8806o.x = ((int) (d2 + (Math.sin(d) * b))) - this.f8801j.getMapConfig().getSX();
                    this.f8806o.y = cos - this.f8801j.getMapConfig().getSY();
                    i++;
                    int i2 = i * 3;
                    fArr[i2] = this.f8806o.x;
                    fArr[i2 + 1] = this.f8806o.y;
                    fArr[i2 + 2] = 0.0f;
                }
                this.f8803l = fArr.length / 3;
                this.f8802k = C2044en.m15400a(fArr);
            }
        }
        return true;
    }

    /* renamed from: e */
    private void m15915e() {
        IAMapDelegate lmVar = this.f8801j;
        if (lmVar != null) {
            this.f8814x = (GlShaderManager.C2016e) lmVar.mo13884u(3);
        }
    }

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: a */
    public void mo15758a(MapConfig mapConfig) throws RemoteException {
        if (this.f8793b != null && this.f8794c > 0.0d && this.f8799h) {
            m15919b();
            m15914f();
            if (this.f8802k != null && this.f8803l > 0) {
                GlShaderManager.C2016e eVar = this.f8814x;
                if (eVar == null || eVar.m15678c()) {
                    m15915e();
                }
                this.f8792a = this.f8801j.getMapConfig().getMapPerPixelUnitLength();
                GlesUtility.m15551a(this.f8814x, this.f8797f, this.f8796e, this.f8802k, this.f8795d, this.f8803l, this.f8801j.mo13881w(), this.f8792a, this.f8801j.mo13906f(this.f8813w));
            }
            m15913g();
            this.f8804m = true;
        }
    }

    /* renamed from: d */
    void m15916d() {
        this.f8803l = 0;
        FloatBuffer floatBuffer = this.f8802k;
        if (floatBuffer != null) {
            floatBuffer.clear();
        }
        this.f8801j.setRunLowFrame(false);
        setHoleOptions(this.f8808q);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ICircle
    public void setCenter(LatLng latLng) throws RemoteException {
        synchronized (f8789v) {
            if (latLng != null) {
                this.f8793b = latLng;
                GLMapState.lonlat2Geo(latLng.longitude, latLng.latitude, this.f8805n);
                m15916d();
            }
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ICircle
    public LatLng getCenter() throws RemoteException {
        return this.f8793b;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ICircle
    public void setRadius(double d) throws RemoteException {
        this.f8794c = d;
        m15916d();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ICircle
    public double getRadius() throws RemoteException {
        return this.f8794c;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ICircle
    public void setStrokeWidth(float f) throws RemoteException {
        this.f8795d = f;
        this.f8801j.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ICircle
    public float getStrokeWidth() throws RemoteException {
        return this.f8795d;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ICircle
    public void setStrokeColor(int i) throws RemoteException {
        this.f8796e = i;
        this.f8801j.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ICircle
    public int getStrokeColor() throws RemoteException {
        return this.f8796e;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ICircle
    public void setFillColor(int i) throws RemoteException {
        this.f8797f = i;
        this.f8801j.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ICircle
    public int getFillColor() throws RemoteException {
        return this.f8797f;
    }

    /* renamed from: a */
    private float m15925a(double d) {
        return (float) ((Math.cos((d * 3.141592653589793d) / 180.0d) * f8790y) / (f8791z << f8787A));
    }

    /* renamed from: b */
    private double m15918b(double d) {
        return 1.0d / m15925a(d);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void destroy() {
        try {
            this.f8793b = null;
            if (this.f8802k != null) {
                this.f8802k.clear();
                this.f8802k = null;
            }
            if (this.f8811t != null) {
                this.f8811t.clear();
                this.f8811t = null;
            }
            if (this.f8812u != null) {
                this.f8812u.clear();
                this.f8812u = null;
            }
            if (this.f8807p != null) {
                this.f8807p.clear();
            }
            if (this.f8808q != null) {
                this.f8808q.clear();
            }
            this.f8807p = null;
            this.f8808q = null;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "CircleDelegateImp", "destroy");
            th.printStackTrace();
            Log.d("destroy erro", "CircleDelegateImp destroy");
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ICircle
    public boolean contains(LatLng latLng) throws RemoteException {
        List<BaseHoleOptions> list = this.f8807p;
        if (list != null && list.size() > 0) {
            for (BaseHoleOptions baseHoleOptions : this.f8807p) {
                if (C2044en.m15424a(baseHoleOptions, latLng)) {
                    return false;
                }
            }
        }
        return this.f8794c >= ((double) AMapUtils.calculateLineDistance(this.f8793b, latLng));
    }

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: c */
    public boolean mo15752c() {
        return this.f8804m;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ICircle
    public void setHoleOptions(List<BaseHoleOptions> list) {
        try {
            this.f8808q = list;
            if (this.f8807p == null) {
                this.f8807p = new ArrayList();
            } else {
                this.f8807p.clear();
            }
            if (list != null) {
                for (int i = 0; i < list.size(); i++) {
                    BaseHoleOptions baseHoleOptions = list.get(i);
                    if (baseHoleOptions instanceof PolygonHoleOptions) {
                        PolygonHoleOptions polygonHoleOptions = (PolygonHoleOptions) baseHoleOptions;
                        if (m15923a(polygonHoleOptions) && !C2044en.m15404a(this.f8807p, polygonHoleOptions)) {
                            this.f8807p.add(polygonHoleOptions);
                        }
                    } else if (baseHoleOptions instanceof CircleHoleOptions) {
                        CircleHoleOptions circleHoleOptions = (CircleHoleOptions) baseHoleOptions;
                        if (m15917b(circleHoleOptions) && !C2044en.m15405a(this.f8807p, circleHoleOptions)) {
                            this.f8807p.add(circleHoleOptions);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "PolygonDelegateImp", "setHoleOptions");
            th.printStackTrace();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ICircle
    public List<BaseHoleOptions> getHoleOptions() throws RemoteException {
        return this.f8807p;
    }

    /* renamed from: a */
    private boolean m15923a(PolygonHoleOptions polygonHoleOptions) {
        boolean z = true;
        try {
            List<LatLng> points = polygonHoleOptions.getPoints();
            for (int i = 0; i < points.size() && (z = contains(points.get(i))); i++) {
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "CircleDelegateImp", "isPolygonInCircle");
            th.printStackTrace();
        }
        return z;
    }

    /* renamed from: b */
    private boolean m15917b(CircleHoleOptions circleHoleOptions) {
        try {
            return ((double) AMapUtils.calculateLineDistance(circleHoleOptions.getCenter(), getCenter())) <= getRadius() - circleHoleOptions.getRadius();
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "CircleDelegateImp", "isCircleInCircle");
            th.printStackTrace();
            return true;
        }
    }

    /* renamed from: f */
    private void m15914f() throws RemoteException {
        MapConfig mapConfig = this.f8801j.getMapConfig();
        List<BaseHoleOptions> list = this.f8807p;
        if (list != null && list.size() > 0) {
            GLES20.glClearStencil(0);
            GLES20.glStencilMask(TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
            GLES20.glClear(1024);
            GLES20.glFlush();
            GLES20.glEnable(2960);
            GLES20.glColorMask(false, false, false, false);
            GLES20.glStencilFunc(512, 1, TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
            GLES20.glStencilOp(7681, 7680, 7680);
            for (int i = 0; i < this.f8807p.size(); i++) {
                BaseHoleOptions baseHoleOptions = this.f8807p.get(i);
                boolean z = baseHoleOptions instanceof PolygonHoleOptions;
                if (z) {
                    m15921a(m15922a(((PolygonHoleOptions) baseHoleOptions).getPoints()), mapConfig.getSX(), mapConfig.getSY());
                } else if (baseHoleOptions instanceof CircleHoleOptions) {
                    this.f8801j.mo13907f();
                    m15924a((CircleHoleOptions) baseHoleOptions);
                }
                if (this.f8811t != null && this.f8809r > 0) {
                    GlShaderManager.C2016e eVar = this.f8814x;
                    if (eVar == null || eVar.m15678c()) {
                        m15915e();
                    }
                    if (z) {
                        GlesUtility.m15549a(this.f8814x, -1, this.f8797f, this.f8811t, getStrokeWidth(), this.f8812u, this.f8809r, this.f8810s, this.f8801j.mo13881w());
                    } else if (baseHoleOptions instanceof CircleHoleOptions) {
                        GlesUtility.m15551a(this.f8814x, -1, -1, this.f8811t, 10.0f, this.f8809r, this.f8801j.mo13881w(), 0.0f, 0);
                    }
                }
            }
            GLES20.glColorMask(true, true, true, true);
            GLES20.glStencilFunc(517, 1, TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
            GLES20.glStencilMask(0);
        }
    }

    /* renamed from: g */
    private void m15913g() throws RemoteException {
        GLES20.glClearStencil(0);
        GLES20.glClear(1024);
        GLES20.glDisable(2960);
        MapConfig mapConfig = this.f8801j.getMapConfig();
        List<BaseHoleOptions> list = this.f8807p;
        if (list != null && list.size() > 0) {
            for (int i = 0; i < this.f8807p.size(); i++) {
                BaseHoleOptions baseHoleOptions = this.f8807p.get(i);
                boolean z = baseHoleOptions instanceof PolygonHoleOptions;
                if (z) {
                    m15921a(m15922a(((PolygonHoleOptions) baseHoleOptions).getPoints()), mapConfig.getSX(), mapConfig.getSY());
                } else if (baseHoleOptions instanceof CircleHoleOptions) {
                    this.f8801j.mo13907f();
                    m15924a((CircleHoleOptions) baseHoleOptions);
                }
                if (this.f8811t != null && this.f8809r > 0) {
                    GlShaderManager.C2016e eVar = this.f8814x;
                    if (eVar == null || eVar.m15678c()) {
                        m15915e();
                    }
                    if (z) {
                        GlesUtility.m15544b(this.f8814x, 0, this.f8796e, this.f8811t, this.f8795d, this.f8812u, this.f8809r, this.f8810s, this.f8801j.mo13881w());
                    } else if (baseHoleOptions instanceof CircleHoleOptions) {
                        GlesUtility.m15545b(this.f8814x, 0, this.f8796e, this.f8811t, this.f8795d, this.f8809r, this.f8801j.mo13881w(), this.f8792a, -1);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    static IPoint[] m15920a(IPoint[] iPointArr) {
        int length = iPointArr.length;
        double[] dArr = new double[length * 2];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            dArr[i2] = iPointArr[i].x * f8788B;
            dArr[i2 + 1] = iPointArr[i].y * f8788B;
        }
        ShortArray a = new EarClippingTriangulator().m15560a(dArr);
        int i3 = a.f9439b;
        IPoint[] iPointArr2 = new IPoint[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            iPointArr2[i4] = new IPoint();
            iPointArr2[i4].x = (int) (dArr[a.m15459a(i4) * 2] / f8788B);
            iPointArr2[i4].y = (int) (dArr[(a.m15459a(i4) * 2) + 1] / f8788B);
        }
        return iPointArr2;
    }

    /* renamed from: a */
    private void m15921a(List<IPoint> list, int i, int i2) throws RemoteException {
        if (list.size() >= 2) {
            float[] fArr = new float[list.size() * 3];
            IPoint[] iPointArr = new IPoint[list.size()];
            int i3 = 0;
            for (IPoint iPoint : list) {
                int i4 = i3 * 3;
                fArr[i4] = iPoint.x - i;
                fArr[i4 + 1] = iPoint.y - i2;
                fArr[i4 + 2] = 0.0f;
                iPointArr[i3] = iPoint;
                i3++;
            }
            IPoint[] a = m15920a(iPointArr);
            if (a.length == 0) {
                if (f8788B == 1.0E10d) {
                    f8788B = 1.0E8d;
                } else {
                    f8788B = 1.0E10d;
                }
                a = m15920a(iPointArr);
            }
            float[] fArr2 = new float[a.length * 3];
            int i5 = 0;
            for (IPoint iPoint2 : a) {
                int i6 = i5 * 3;
                fArr2[i6] = iPoint2.x - i;
                fArr2[i6 + 1] = iPoint2.y - i2;
                fArr2[i6 + 2] = 0.0f;
                i5++;
            }
            this.f8809r = iPointArr.length;
            this.f8810s = a.length;
            this.f8811t = C2044en.m15400a(fArr);
            this.f8812u = C2044en.m15400a(fArr2);
        }
    }

    /* renamed from: a */
    private List<IPoint> m15922a(List<LatLng> list) throws RemoteException {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            LatLng latLng = null;
            for (LatLng latLng2 : list) {
                if (!latLng2.equals(latLng)) {
                    IPoint obtain = IPoint.obtain();
                    this.f8801j.mo13954a(latLng2.latitude, latLng2.longitude, obtain);
                    arrayList.add(obtain);
                    latLng = latLng2;
                }
            }
            int size = arrayList.size();
            if (size > 1) {
                IPoint iPoint = (IPoint) arrayList.get(0);
                int i = size - 1;
                IPoint iPoint2 = (IPoint) arrayList.get(i);
                if (iPoint.x == iPoint2.x && iPoint.y == iPoint2.y) {
                    arrayList.remove(i);
                }
            }
        }
        if (C2044en.m15406a(arrayList, 0, arrayList.size())) {
            Collections.reverse(arrayList);
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m15924a(CircleHoleOptions circleHoleOptions) throws RemoteException {
        if (circleHoleOptions.getCenter() != null) {
            IPoint obtain = IPoint.obtain();
            FPoint obtain2 = FPoint.obtain();
            GLMapState.lonlat2Geo(circleHoleOptions.getCenter().longitude, circleHoleOptions.getCenter().latitude, obtain);
            float[] fArr = new float[1086];
            double b = m15918b(circleHoleOptions.getCenter().latitude) * circleHoleOptions.getRadius();
            obtain2.x = obtain.x - this.f8801j.getMapConfig().getSX();
            obtain2.y = obtain.y - this.f8801j.getMapConfig().getSY();
            int i = 0;
            fArr[0] = obtain2.x;
            fArr[1] = obtain2.y;
            fArr[2] = 0.0f;
            while (i < 361) {
                double d = (i * 3.141592653589793d) / 180.0d;
                double d2 = obtain.x;
                double d3 = obtain.y;
                obtain2.x = ((int) (d2 + (Math.sin(d) * b))) - this.f8801j.getMapConfig().getSX();
                obtain2.y = ((int) (d3 + (Math.cos(d) * b))) - this.f8801j.getMapConfig().getSY();
                i++;
                int i2 = i * 3;
                fArr[i2] = obtain2.x;
                fArr[i2 + 1] = obtain2.y;
                fArr[i2 + 2] = 0.0f;
            }
            this.f8809r = fArr.length / 3;
            this.f8811t = C2044en.m15400a(fArr);
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
