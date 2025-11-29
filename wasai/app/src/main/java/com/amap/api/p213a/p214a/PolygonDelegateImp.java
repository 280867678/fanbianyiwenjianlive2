package com.amap.api.p213a.p214a;

import android.graphics.Color;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.os.RemoteException;
import com.amap.api.maps.model.BaseHoleOptions;
import com.amap.api.maps.model.CircleHoleOptions;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.amap.api.maps.model.PolygonHoleOptions;
import com.amap.api.p213a.p214a.GlShaderManager;
import com.autonavi.amap.mapcore.FPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.MapConfig;
import com.autonavi.amap.mapcore.Rectangle;
import com.autonavi.amap.mapcore.interfaces.IOverlay;
import com.autonavi.p231ae.gmap.GLMapState;
import com.tencent.imsdk.TIMImageElem;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

/* renamed from: com.amap.api.a.a.ct */
/* loaded from: classes.dex */
public class PolygonDelegateImp implements IPolygonDelegate {

    /* renamed from: C */
    private static double f9009C = 1.0E10d;

    /* renamed from: v */
    private static float f9010v = 4.0075016E7f;

    /* renamed from: w */
    private static int f9011w = 256;

    /* renamed from: x */
    private static int f9012x = 20;

    /* renamed from: A */
    private FloatBuffer f9013A;

    /* renamed from: B */
    private FloatBuffer f9014B;

    /* renamed from: b */
    private IAMapDelegate f9016b;

    /* renamed from: e */
    private String f9019e;

    /* renamed from: f */
    private float f9020f;

    /* renamed from: g */
    private int f9021g;

    /* renamed from: h */
    private int f9022h;

    /* renamed from: i */
    private List<LatLng> f9023i;

    /* renamed from: l */
    private List<BaseHoleOptions> f9026l;

    /* renamed from: m */
    private FloatBuffer f9027m;

    /* renamed from: n */
    private FloatBuffer f9028n;

    /* renamed from: u */
    private GlShaderManager.C2016e f9035u;

    /* renamed from: y */
    private int f9036y;

    /* renamed from: z */
    private int f9037z;

    /* renamed from: c */
    private float f9017c = 0.0f;

    /* renamed from: d */
    private boolean f9018d = true;

    /* renamed from: j */
    private List<IPoint> f9024j = new Vector();

    /* renamed from: k */
    private List<BaseHoleOptions> f9025k = new Vector();

    /* renamed from: o */
    private int f9029o = 0;

    /* renamed from: p */
    private int f9030p = 0;

    /* renamed from: q */
    private boolean f9031q = false;

    /* renamed from: r */
    private float f9032r = 0.0f;

    /* renamed from: s */
    private Object f9033s = new Object();

    /* renamed from: a */
    Rect f9015a = null;

    /* renamed from: t */
    private float f9034t = 0.0f;

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isAboveMaskLayer() {
        return false;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setAboveMaskLayer(boolean z) {
    }

    public PolygonDelegateImp(IAMapDelegate lmVar) {
        this.f9016b = lmVar;
        try {
            this.f9019e = getId();
        } catch (RemoteException e) {
            SDKLogHandler.m14807c(e, "PolygonDelegateImp", "create");
            e.printStackTrace();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void remove() throws RemoteException {
        this.f9016b.mo13932a(getId());
        this.f9016b.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public String getId() throws RemoteException {
        if (this.f9019e == null) {
            this.f9019e = this.f9016b.mo13912d("Polygon");
        }
        return this.f9019e;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolygon
    public void setPoints(List<LatLng> list) throws RemoteException {
        synchronized (this.f9033s) {
            this.f9023i = list;
            m15813a(list);
            this.f9016b.setRunLowFrame(false);
            setHoleOptions(this.f9026l);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolygon
    public List<LatLng> getPoints() throws RemoteException {
        return this.f9023i;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setZIndex(float f) throws RemoteException {
        this.f9017c = f;
        this.f9016b.mo13907f();
        this.f9016b.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public float getZIndex() throws RemoteException {
        return this.f9017c;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setVisible(boolean z) throws RemoteException {
        this.f9018d = z;
        this.f9016b.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isVisible() throws RemoteException {
        return this.f9018d;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean equalsRemote(IOverlay iOverlay) throws RemoteException {
        return equals(iOverlay) || iOverlay.getId().equals(getId());
    }

    /* renamed from: a */
    private void m15813a(List<LatLng> list) throws RemoteException {
        LatLngBounds.Builder builder = LatLngBounds.builder();
        if (this.f9015a == null) {
            this.f9015a = new Rect();
        }
        C2044en.m15429a(this.f9015a);
        this.f9024j.clear();
        if (list != null) {
            Object obj = null;
            for (LatLng latLng : list) {
                if (!latLng.equals(obj)) {
                    IPoint obtain = IPoint.obtain();
                    this.f9016b.mo13954a(latLng.latitude, latLng.longitude, obtain);
                    this.f9024j.add(obtain);
                    C2044en.m15387b(this.f9015a, obtain.x, obtain.y);
                    builder.include(latLng);
                    obj = latLng;
                }
            }
            int size = this.f9024j.size();
            if (size > 1) {
                IPoint iPoint = this.f9024j.get(0);
                int i = size - 1;
                IPoint iPoint2 = this.f9024j.get(i);
                if (iPoint.x == iPoint2.x && iPoint.y == iPoint2.y) {
                    this.f9024j.remove(i);
                }
            }
        }
        this.f9015a.sort();
        FloatBuffer floatBuffer = this.f9027m;
        if (floatBuffer != null) {
            floatBuffer.clear();
        }
        FloatBuffer floatBuffer2 = this.f9028n;
        if (floatBuffer2 != null) {
            floatBuffer2.clear();
        }
        List<IPoint> list2 = this.f9024j;
        if (C2044en.m15406a(list2, 0, list2.size())) {
            Collections.reverse(this.f9024j);
        }
        this.f9029o = 0;
        this.f9030p = 0;
        this.f9016b.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public int hashCodeRemote() throws RemoteException {
        return super.hashCode();
    }

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: a */
    public boolean mo15766a() {
        return this.f9016b.getMapConfig().getGeoRectangle().isOverlap(this.f9015a);
    }

    /* renamed from: b */
    private void m15810b() {
        IAMapDelegate lmVar = this.f9016b;
        if (lmVar != null) {
            this.f9035u = (GlShaderManager.C2016e) lmVar.mo13884u(3);
        }
    }

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: a */
    public void mo15758a(MapConfig mapConfig) throws RemoteException {
        List<IPoint> list = this.f9024j;
        if (list != null && list.size() != 0) {
            Rectangle geoRectangle = mapConfig.getGeoRectangle();
            IPoint[] clipRect = geoRectangle.getClipRect();
            List<IPoint> list2 = this.f9024j;
            if (m15814a(geoRectangle)) {
                synchronized (this.f9033s) {
                    list2 = C2044en.m15397a(clipRect, this.f9024j, true);
                }
            }
            m15805d();
            if (list2.size() > 2) {
                m15806b(list2, mapConfig.getSX(), mapConfig.getSY());
                if (this.f9027m != null && this.f9028n != null && this.f9029o > 0 && this.f9030p > 0) {
                    GlShaderManager.C2016e eVar = this.f9035u;
                    if (eVar == null || eVar.m15678c()) {
                        m15810b();
                    }
                    GlesUtility.m15549a(this.f9035u, this.f9021g, this.f9022h, this.f9027m, this.f9020f, this.f9028n, this.f9029o, this.f9030p, this.f9016b.mo13881w());
                }
            }
            m15804e();
            this.f9031q = true;
        }
    }

    /* renamed from: d */
    private void m15805d() throws RemoteException {
        MapConfig mapConfig = this.f9016b.getMapConfig();
        List<BaseHoleOptions> list = this.f9025k;
        if (list != null && list.size() > 0) {
            GLES20.glClearStencil(0);
            GLES20.glStencilMask(TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
            GLES20.glClear(1024);
            GLES20.glFlush();
            GLES20.glEnable(2960);
            GLES20.glColorMask(false, false, false, false);
            GLES20.glStencilFunc(512, 1, TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
            GLES20.glStencilOp(7681, 7680, 7680);
            for (int i = 0; i < this.f9025k.size(); i++) {
                BaseHoleOptions baseHoleOptions = this.f9025k.get(i);
                boolean z = baseHoleOptions instanceof PolygonHoleOptions;
                if (z) {
                    m15812a(m15807b(((PolygonHoleOptions) baseHoleOptions).getPoints()), mapConfig.getSX(), mapConfig.getSY());
                } else if (baseHoleOptions instanceof CircleHoleOptions) {
                    this.f9016b.mo13907f();
                    m15817a((CircleHoleOptions) baseHoleOptions);
                }
                if (this.f9013A != null && this.f9036y > 0) {
                    GlShaderManager.C2016e eVar = this.f9035u;
                    if (eVar == null || eVar.m15678c()) {
                        m15810b();
                    }
                    if (z) {
                        GlesUtility.m15549a(this.f9035u, -1, this.f9022h, this.f9013A, this.f9020f, this.f9014B, this.f9036y, this.f9037z, this.f9016b.mo13881w());
                    } else if (baseHoleOptions instanceof CircleHoleOptions) {
                        GlesUtility.m15551a(this.f9035u, Color.argb(200, 80, 1, 1), Color.argb(200, 1, 1, 1), this.f9013A, 5.0f, this.f9036y, this.f9016b.mo13881w(), 0.0f, 0);
                    }
                }
            }
            GLES20.glColorMask(true, true, true, true);
            GLES20.glStencilFunc(517, 1, TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
            GLES20.glStencilMask(0);
        }
    }

    /* renamed from: e */
    private void m15804e() throws RemoteException {
        GLES20.glClearStencil(0);
        GLES20.glClear(1024);
        GLES20.glDisable(2960);
        MapConfig mapConfig = this.f9016b.getMapConfig();
        List<BaseHoleOptions> list = this.f9025k;
        if (list != null && list.size() > 0) {
            for (int i = 0; i < this.f9025k.size(); i++) {
                BaseHoleOptions baseHoleOptions = this.f9025k.get(i);
                boolean z = baseHoleOptions instanceof PolygonHoleOptions;
                if (z) {
                    m15812a(m15807b(((PolygonHoleOptions) baseHoleOptions).getPoints()), mapConfig.getSX(), mapConfig.getSY());
                } else if (baseHoleOptions instanceof CircleHoleOptions) {
                    this.f9016b.mo13907f();
                    m15817a((CircleHoleOptions) baseHoleOptions);
                }
                if (this.f9013A != null && this.f9036y > 0) {
                    GlShaderManager.C2016e eVar = this.f9035u;
                    if (eVar == null || eVar.m15678c()) {
                        m15810b();
                    }
                    if (z) {
                        GlesUtility.m15544b(this.f9035u, 0, this.f9022h, this.f9013A, this.f9020f, this.f9014B, this.f9036y, this.f9037z, this.f9016b.mo13881w());
                    } else if (baseHoleOptions instanceof CircleHoleOptions) {
                        GlesUtility.m15545b(this.f9035u, 0, this.f9022h, this.f9013A, this.f9020f, this.f9036y, this.f9016b.mo13881w(), 1.0f, -1);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private float m15818a(double d) {
        return (float) ((Math.cos((d * 3.141592653589793d) / 180.0d) * f9010v) / (f9011w << f9012x));
    }

    /* renamed from: b */
    private double m15809b(double d) {
        return 1.0d / m15818a(d);
    }

    /* renamed from: a */
    public void m15817a(CircleHoleOptions circleHoleOptions) throws RemoteException {
        if (circleHoleOptions.getCenter() != null) {
            IPoint obtain = IPoint.obtain();
            FPoint obtain2 = FPoint.obtain();
            GLMapState.lonlat2Geo(circleHoleOptions.getCenter().longitude, circleHoleOptions.getCenter().latitude, obtain);
            float[] fArr = new float[1086];
            double b = m15809b(circleHoleOptions.getCenter().latitude) * circleHoleOptions.getRadius();
            int sx = this.f9016b.getMapConfig().getSX();
            int sy = this.f9016b.getMapConfig().getSY();
            obtain2.x = obtain.x - sx;
            obtain2.y = obtain.y - sy;
            int i = 0;
            fArr[0] = obtain2.x;
            fArr[1] = obtain2.y;
            fArr[2] = 0.0f;
            while (i < 361) {
                double d = (i * 3.141592653589793d) / 180.0d;
                int sin = (int) (obtain.x + (Math.sin(d) * b));
                int cos = (int) (obtain.y + (Math.cos(d) * b));
                obtain2.x = sin - sx;
                obtain2.y = cos - sy;
                obtain2.x = sin - this.f9016b.getMapConfig().getSX();
                obtain2.y = cos - this.f9016b.getMapConfig().getSY();
                i++;
                int i2 = i * 3;
                fArr[i2] = obtain2.x;
                fArr[i2 + 1] = obtain2.y;
                fArr[i2 + 2] = 0.0f;
            }
            this.f9036y = fArr.length / 3;
            this.f9013A = C2044en.m15400a(fArr);
            obtain.recycle();
            obtain2.recycle();
        }
    }

    /* renamed from: a */
    private void m15812a(List<IPoint> list, int i, int i2) throws RemoteException {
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
            IPoint[] a = m15811a(iPointArr);
            if (a.length == 0) {
                if (f9009C == 1.0E10d) {
                    f9009C = 1.0E8d;
                } else {
                    f9009C = 1.0E10d;
                }
                a = m15811a(iPointArr);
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
            this.f9036y = iPointArr.length;
            this.f9037z = a.length;
            this.f9013A = C2044en.m15400a(fArr);
            this.f9014B = C2044en.m15400a(fArr2);
        }
    }

    /* renamed from: a */
    private boolean m15814a(Rectangle rectangle) {
        this.f9034t = this.f9016b.mo13905g();
        m15803f();
        if (this.f9034t <= 10 || rectangle == null) {
            return false;
        }
        try {
            return !rectangle.contains(this.f9015a);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    private void m15806b(List<IPoint> list, int i, int i2) throws RemoteException {
        int i3;
        m15803f();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        if (size >= 2) {
            IPoint iPoint = list.get(0);
            arrayList.add(iPoint);
            IPoint iPoint2 = iPoint;
            int i4 = 1;
            while (true) {
                i3 = size - 1;
                if (i4 >= i3) {
                    break;
                }
                IPoint iPoint3 = list.get(i4);
                if (m15815a(iPoint2, iPoint3)) {
                    arrayList.add(iPoint3);
                    iPoint2 = iPoint3;
                }
                i4++;
            }
            arrayList.add(list.get(i3));
            float[] fArr = new float[arrayList.size() * 3];
            IPoint[] iPointArr = new IPoint[arrayList.size()];
            Iterator it2 = arrayList.iterator();
            int i5 = 0;
            while (it2.hasNext()) {
                IPoint iPoint4 = (IPoint) it2.next();
                int i6 = i5 * 3;
                fArr[i6] = iPoint4.x - i;
                fArr[i6 + 1] = iPoint4.y - i2;
                fArr[i6 + 2] = 0.0f;
                iPointArr[i5] = iPoint4;
                i5++;
            }
            IPoint[] a = m15811a(iPointArr);
            if (a.length == 0) {
                if (f9009C == 1.0E10d) {
                    f9009C = 1.0E8d;
                } else {
                    f9009C = 1.0E10d;
                }
                a = m15811a(iPointArr);
            }
            float[] fArr2 = new float[a.length * 3];
            int i7 = 0;
            for (IPoint iPoint5 : a) {
                int i8 = i7 * 3;
                fArr2[i8] = iPoint5.x - i;
                fArr2[i8 + 1] = iPoint5.y - i2;
                fArr2[i8 + 2] = 0.0f;
                i7++;
            }
            this.f9029o = iPointArr.length;
            this.f9030p = a.length;
            this.f9027m = C2044en.m15400a(fArr);
            this.f9028n = C2044en.m15400a(fArr2);
        }
    }

    /* renamed from: b */
    private List<IPoint> m15807b(List<LatLng> list) throws RemoteException {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            LatLng latLng = null;
            for (LatLng latLng2 : list) {
                if (!latLng2.equals(latLng)) {
                    IPoint obtain = IPoint.obtain();
                    this.f9016b.mo13954a(latLng2.latitude, latLng2.longitude, obtain);
                    arrayList.add(obtain);
                    C2044en.m15387b(this.f9015a, obtain.x, obtain.y);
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
    private boolean m15815a(IPoint iPoint, IPoint iPoint2) {
        return ((float) (iPoint2.x - iPoint.x)) >= this.f9032r || ((float) (iPoint2.x - iPoint.x)) <= (-this.f9032r) || ((float) (iPoint2.y - iPoint.y)) >= this.f9032r || ((float) (iPoint2.y - iPoint.y)) <= (-this.f9032r);
    }

    /* renamed from: f */
    private void m15803f() {
        float g = this.f9016b.mo13905g();
        if (this.f9024j.size() <= 5000) {
            this.f9032r = this.f9016b.mo13919c().getMapLenWithWin(2);
        } else if (g <= 12) {
            float f = (this.f9020f / 2.0f) + (g / 2.0f);
            float f2 = 200.0f;
            if (f <= 200.0f) {
                f2 = f;
            }
            this.f9032r = this.f9016b.mo13919c().getMapLenWithWin((int) f2);
        } else {
            this.f9032r = this.f9016b.mo13919c().getMapLenWithWin(10);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolygon
    public void setStrokeWidth(float f) throws RemoteException {
        this.f9020f = f;
        this.f9016b.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolygon
    public float getStrokeWidth() throws RemoteException {
        return this.f9020f;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolygon
    public void setFillColor(int i) throws RemoteException {
        this.f9021g = i;
        this.f9016b.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolygon
    public int getFillColor() throws RemoteException {
        return this.f9021g;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolygon
    public void setStrokeColor(int i) throws RemoteException {
        this.f9022h = i;
        this.f9016b.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolygon
    public int getStrokeColor() throws RemoteException {
        return this.f9022h;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolygon
    public void setHoleOptions(List<BaseHoleOptions> list) {
        try {
            this.f9026l = list;
            if (this.f9025k == null) {
                this.f9025k = new ArrayList();
            } else {
                this.f9025k.clear();
            }
            if (list != null) {
                for (int i = 0; i < list.size(); i++) {
                    BaseHoleOptions baseHoleOptions = list.get(i);
                    if (baseHoleOptions instanceof PolygonHoleOptions) {
                        PolygonHoleOptions polygonHoleOptions = (PolygonHoleOptions) baseHoleOptions;
                        if (m15816a(polygonHoleOptions) && !C2044en.m15404a(this.f9025k, polygonHoleOptions)) {
                            this.f9025k.add(polygonHoleOptions);
                        }
                    } else if (baseHoleOptions instanceof CircleHoleOptions) {
                        CircleHoleOptions circleHoleOptions = (CircleHoleOptions) baseHoleOptions;
                        if (m15808b(circleHoleOptions) && !C2044en.m15405a(this.f9025k, circleHoleOptions)) {
                            this.f9025k.add(circleHoleOptions);
                        }
                    }
                }
            } else {
                this.f9025k.clear();
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "PolygonDelegateImp", "setHoleOptions");
            th.printStackTrace();
        }
        this.f9016b.setRunLowFrame(false);
    }

    /* renamed from: b */
    private boolean m15808b(CircleHoleOptions circleHoleOptions) {
        try {
            if (!C2044en.m15383b(getPoints(), circleHoleOptions)) {
                return contains(circleHoleOptions.getCenter());
            }
            return false;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "PolygonDelegateImp", "isCircleInPolygon");
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    private boolean m15816a(PolygonHoleOptions polygonHoleOptions) {
        boolean z = true;
        try {
            List<LatLng> points = polygonHoleOptions.getPoints();
            for (int i = 0; i < points.size() && (z = C2044en.m15421a(points.get(i), getPoints())); i++) {
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "PolygonDelegateImp", "isPolygonInPolygon");
            th.printStackTrace();
        }
        return z;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolygon
    public List<BaseHoleOptions> getHoleOptions() {
        return this.f9025k;
    }

    /* renamed from: a */
    static IPoint[] m15811a(IPoint[] iPointArr) {
        int length = iPointArr.length;
        double[] dArr = new double[length * 2];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            dArr[i2] = iPointArr[i].x * f9009C;
            dArr[i2 + 1] = iPointArr[i].y * f9009C;
        }
        ShortArray a = new EarClippingTriangulator().m15560a(dArr);
        int i3 = a.f9439b;
        IPoint[] iPointArr2 = new IPoint[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            iPointArr2[i4] = new IPoint();
            iPointArr2[i4].x = (int) (dArr[a.m15459a(i4) * 2] / f9009C);
            iPointArr2[i4].y = (int) (dArr[(a.m15459a(i4) * 2) + 1] / f9009C);
        }
        return iPointArr2;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void destroy() {
        try {
            if (this.f9027m != null) {
                this.f9027m.clear();
                this.f9027m = null;
            }
            if (this.f9028n != null) {
                this.f9028n = null;
            }
            if (this.f9013A != null) {
                this.f9013A.clear();
                this.f9013A = null;
            }
            if (this.f9014B != null) {
                this.f9014B.clear();
                this.f9014B = null;
            }
            if (this.f9025k != null) {
                this.f9025k.clear();
            }
            if (this.f9026l != null) {
                this.f9026l.clear();
            }
            this.f9025k = null;
            this.f9026l = null;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "PolygonDelegateImp", "destroy");
            th.printStackTrace();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IPolygon
    public boolean contains(LatLng latLng) throws RemoteException {
        if (latLng == null) {
            return false;
        }
        try {
            if (this.f9025k != null && this.f9025k.size() > 0) {
                for (BaseHoleOptions baseHoleOptions : this.f9025k) {
                    if (C2044en.m15424a(baseHoleOptions, latLng)) {
                        return false;
                    }
                }
            }
            return C2044en.m15421a(latLng, getPoints());
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "PolygonDelegateImp", "contains");
            th.printStackTrace();
            return false;
        }
    }

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: c */
    public boolean mo15752c() {
        return this.f9031q;
    }
}
