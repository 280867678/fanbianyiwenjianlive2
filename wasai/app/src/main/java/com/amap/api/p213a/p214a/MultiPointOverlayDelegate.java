package com.amap.api.p213a.p214a;

import android.graphics.Rect;
import android.opengl.Matrix;
import android.os.RemoteException;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.MultiPointItem;
import com.amap.api.maps.model.MultiPointOverlayOptions;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.MapConfig;
import com.autonavi.amap.mapcore.MapProjection;
import com.autonavi.amap.mapcore.interfaces.IMultiPointOverlay;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.amap.api.a.a.ad */
/* loaded from: classes.dex */
public class MultiPointOverlayDelegate implements IMultiPointOverlay {

    /* renamed from: E */
    private static int f8565E;

    /* renamed from: B */
    private String f8567B;

    /* renamed from: h */
    List<MultiPointItem> f8580h;

    /* renamed from: m */
    IPoint f8585m;

    /* renamed from: n */
    MultiPointOverlayManagerLayer f8586n;

    /* renamed from: a */
    BitmapDescriptor f8573a = BitmapDescriptorFactory.defaultMarker();

    /* renamed from: b */
    BitmapDescriptor f8574b = null;

    /* renamed from: c */
    float f8575c = 0.0f;

    /* renamed from: d */
    float f8576d = 0.0f;

    /* renamed from: e */
    float f8577e = 0.0f;

    /* renamed from: f */
    float f8578f = 0.5f;

    /* renamed from: g */
    float f8579g = 0.5f;

    /* renamed from: i */
    QuadTree2 f8581i = null;

    /* renamed from: j */
    IBounds f8582j = null;

    /* renamed from: k */
    IBounds f8583k = new IBounds(0, 1, 0, 1);

    /* renamed from: l */
    List<MultiPointItem> f8584l = new ArrayList();

    /* renamed from: C */
    private float[] f8568C = {-0.5f, -0.5f, 0.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 0.5f, 0.0f, 0.0f, 1.0f, 1.0f, 0.5f, -0.5f, 0.0f, 0.0f, 1.0f, 0.0f};

    /* renamed from: D */
    private boolean f8569D = true;

    /* renamed from: o */
    List<FakeInstanceMultiPoint> f8587o = new ArrayList();

    /* renamed from: F */
    private ExecutorService f8570F = null;

    /* renamed from: G */
    private List<String> f8571G = new ArrayList();

    /* renamed from: H */
    private float[] f8572H = new float[FakeInstanceMultiPoint.f8355a * 3];

    /* renamed from: p */
    float[] f8588p = new float[16];

    /* renamed from: q */
    float[] f8589q = new float[4];

    /* renamed from: r */
    float[] f8590r = new float[4];

    /* renamed from: s */
    Rect f8591s = new Rect();

    /* renamed from: t */
    IBounds f8592t = null;

    /* renamed from: u */
    IBounds f8593u = null;

    /* renamed from: v */
    int f8594v = 0;

    /* renamed from: w */
    int f8595w = 0;

    /* renamed from: x */
    float[] f8596x = new float[12];

    /* renamed from: y */
    String f8597y = "precision highp float;\nattribute vec3 aVertex;//顶点数组,三维坐标\nuniform mat4 aMVPMatrix;//mvp矩阵\nvoid main(){\n  gl_Position = aMVPMatrix * vec4(aVertex, 1.0);\n}";

    /* renamed from: z */
    String f8598z = "//有颜色 没有纹理\nprecision highp float;\nvoid main(){\n  gl_FragColor = vec4(0,0,1,1.0);\n}";

    /* renamed from: A */
    int f8566A = -1;

    public MultiPointOverlayDelegate(MultiPointOverlayOptions multiPointOverlayOptions, MultiPointOverlayManagerLayer aeVar) {
        this.f8586n = aeVar;
        m16207a(multiPointOverlayOptions);
        FakeInstanceMultiPoint aaVar = new FakeInstanceMultiPoint(m16210a(), this);
        aaVar.m16322a(aeVar.m16201a());
        aaVar.m16321a(this.f8574b);
        this.f8587o.add(aaVar);
    }

    /* renamed from: a */
    private float[] m16210a() {
        float[] fArr = this.f8568C;
        if (fArr == null) {
            return null;
        }
        float[] fArr2 = (float[]) fArr.clone();
        float f = this.f8578f - 0.5f;
        float f2 = this.f8579g - 0.5f;
        fArr2[0] = fArr2[0] + f;
        fArr2[1] = fArr2[1] - f2;
        fArr2[6] = fArr2[6] + f;
        fArr2[7] = fArr2[7] - f2;
        fArr2[12] = fArr2[12] + f;
        fArr2[13] = fArr2[13] - f2;
        fArr2[18] = fArr2[18] + f;
        fArr2[19] = fArr2[19] - f2;
        return fArr2;
    }

    /* renamed from: a */
    private static String m16205a(String str) {
        f8565E++;
        return str + f8565E;
    }

    /* renamed from: a */
    private void m16207a(MultiPointOverlayOptions multiPointOverlayOptions) {
        if (multiPointOverlayOptions != null) {
            if (multiPointOverlayOptions.getIcon() == null || multiPointOverlayOptions.getIcon().getBitmap() == null || multiPointOverlayOptions.getIcon().getBitmap().isRecycled()) {
                this.f8574b = this.f8573a;
            } else {
                this.f8574b = multiPointOverlayOptions.getIcon();
            }
            this.f8578f = multiPointOverlayOptions.getAnchorU();
            this.f8579g = multiPointOverlayOptions.getAnchorV();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMultiPointOverlay
    public void addItems(List<MultiPointItem> list) {
        IBounds b;
        if (list != null) {
            try {
                if (list.size() != 0) {
                    synchronized (this) {
                        if (this.f8580h == null) {
                            this.f8580h = new ArrayList();
                        }
                        this.f8580h.clear();
                        this.f8580h.addAll(list);
                        int size = this.f8580h.size();
                        for (int i = 0; i < size; i++) {
                            if (this.f8580h != null) {
                                MultiPointItem multiPointItem = this.f8580h.get(i);
                                if (!(multiPointItem == null || multiPointItem.getLatLng() == null || multiPointItem.getIPoint() != null)) {
                                    IPoint iPoint = new IPoint();
                                    MapProjection.lonlat2Geo(multiPointItem.getLatLng().longitude, multiPointItem.getLatLng().latitude, iPoint);
                                    multiPointItem.setIPoint(iPoint);
                                }
                            } else {
                                return;
                            }
                        }
                        if (this.f8581i == null && (b = m16204b()) != null) {
                            this.f8581i = new QuadTree2(b);
                        }
                        if (this.f8580h != null) {
                            int size2 = this.f8580h.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                MultiPointItem multiPointItem2 = this.f8580h.get(i2);
                                if (!(multiPointItem2 == null || multiPointItem2.getIPoint() == null || this.f8581i == null)) {
                                    this.f8581i.m16186a(multiPointItem2);
                                }
                            }
                        }
                        m16202d();
                    }
                }
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "MultiPointOverlayDelegate", "addItems");
            }
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMultiPointOverlay
    public void addItem(MultiPointItem multiPointItem) {
        m16202d();
    }

    /* renamed from: b */
    private IBounds m16204b() {
        List<MultiPointItem> list = this.f8580h;
        if (list == null || list.size() == 0) {
            return null;
        }
        Iterator<MultiPointItem> it2 = this.f8580h.iterator();
        MultiPointItem next = it2.next();
        int i = next.getIPoint().x;
        int i2 = next.getIPoint().x;
        int i3 = next.getIPoint().y;
        int i4 = next.getIPoint().y;
        while (it2.hasNext()) {
            MultiPointItem next2 = it2.next();
            int i5 = next2.getIPoint().x;
            int i6 = next2.getIPoint().y;
            if (i5 < i) {
                i = i5;
            }
            if (i5 > i2) {
                i2 = i5;
            }
            if (i6 < i3) {
                i3 = i6;
            }
            if (i6 > i4) {
                i4 = i6;
            }
        }
        return new IBounds(i, i2, i3, i4);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMultiPointOverlay
    public void draw(MapConfig mapConfig, float[] fArr, float[] fArr2) {
        int i;
        try {
            if (this.f8569D) {
                m16203c();
                if (!(this.f8587o.size() < 1 || this.f8581i == null || mapConfig == null)) {
                    float sr = mapConfig.getSR();
                    float sc = mapConfig.getSC();
                    if (mapConfig.getChangeRatio() != 1.0d || this.f8584l.size() == 0) {
                        synchronized (this.f8584l) {
                            m16206a(mapConfig);
                            this.f8584l.clear();
                            this.f8575c = mapConfig.getMapPerPixelUnitLength();
                            this.f8576d = this.f8575c * this.f8574b.getWidth();
                            this.f8577e = this.f8575c * this.f8574b.getHeight();
                            m16209a(this.f8576d, this.f8577e, sr, sc);
                            this.f8581i.m16188a(this.f8582j, this.f8584l, this.f8576d * this.f8577e * 16.0f);
                        }
                    }
                    if (this.f8585m == null) {
                        this.f8585m = new IPoint();
                    }
                    if (!(this.f8585m == null || mapConfig == null)) {
                        this.f8585m.x = mapConfig.getSX();
                        this.f8585m.y = mapConfig.getSY();
                    }
                    FakeInstanceMultiPoint aaVar = this.f8587o.get(0);
                    synchronized (this.f8584l) {
                        i = 0;
                        for (MultiPointItem multiPointItem : this.f8584l) {
                            IPoint iPoint = multiPointItem.getIPoint();
                            if (iPoint != null) {
                                int i2 = iPoint.x - this.f8585m.x;
                                int i3 = iPoint.y - this.f8585m.y;
                                if (aaVar != null && aaVar.m16317b()) {
                                    if (!aaVar.m16315d() && this.f8586n != null) {
                                        aaVar.m16322a(this.f8586n.m16201a());
                                    }
                                    int i4 = i * 3;
                                    this.f8572H[i4 + 0] = i2;
                                    this.f8572H[i4 + 1] = i3;
                                    this.f8572H[i4 + 2] = 0.0f;
                                    i++;
                                    if (i >= FakeInstanceMultiPoint.f8355a) {
                                        aaVar.m16318a(fArr, fArr2, this.f8572H, this.f8576d, this.f8577e, sr, sc, i);
                                        i = 0;
                                    }
                                }
                            }
                        }
                    }
                    if (i > 0) {
                        aaVar.m16318a(fArr, fArr2, this.f8572H, this.f8576d, this.f8577e, sr, sc, i);
                    }
                }
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "MultiPointOverlayDelegate", "draw");
        }
    }

    /* renamed from: c */
    private void m16203c() {
        if (this.f8570F == null) {
            this.f8570F = new ThreadPoolExecutor(1, 2, 1, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("MultiPointOverlay"), new ThreadPoolExecutor.AbortPolicy());
        }
        for (final FakeInstanceMultiPoint aaVar : this.f8587o) {
            if (aaVar != null && !aaVar.m16317b()) {
                final String str = aaVar.hashCode() + "";
                if (!this.f8571G.contains(str)) {
                    this.f8571G.add(str);
                    this.f8570F.execute(new Runnable() { // from class: com.amap.api.a.a.ad.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (!aaVar.m16317b()) {
                                aaVar.m16324a();
                                MultiPointOverlayDelegate.this.f8571G.remove(str);
                            }
                        }
                    });
                }
            }
        }
    }

    /* renamed from: a */
    private void m16206a(MapConfig mapConfig) {
        if (mapConfig != null) {
            Rect rect = mapConfig.getGeoRectangle().getRect();
            IBounds acVar = this.f8582j;
            if (acVar == null) {
                this.f8582j = new IBounds(rect.left, rect.right, rect.top, rect.bottom);
            } else {
                acVar.m16214a(rect.left, rect.right, rect.top, rect.bottom);
            }
        }
    }

    /* renamed from: a */
    private void m16209a(float f, float f2, float f3, float f4) {
        if (this.f8583k == null) {
            this.f8583k = new IBounds(0, 1, 0, 1);
        }
        this.f8591s.set(0, 0, 0, 0);
        IPoint iPoint = new IPoint();
        float f5 = this.f8578f;
        float f6 = this.f8579g;
        Matrix.setIdentityM(this.f8588p, 0);
        Matrix.rotateM(this.f8588p, 0, -f3, 0.0f, 0.0f, 1.0f);
        float[] fArr = this.f8590r;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        float[] fArr2 = this.f8589q;
        float f7 = (-f) * f5;
        fArr2[0] = f7;
        float f8 = f2 * f6;
        fArr2[1] = f8;
        fArr2[2] = 0.0f;
        fArr2[3] = 1.0f;
        Matrix.multiplyMV(fArr, 0, this.f8588p, 0, fArr2, 0);
        this.f8591s.set((int) (iPoint.x + this.f8590r[0]), (int) (iPoint.y - this.f8590r[1]), (int) (iPoint.x + this.f8590r[0]), (int) (iPoint.y - this.f8590r[1]));
        float[] fArr3 = this.f8589q;
        float f9 = f * (1.0f - f5);
        fArr3[0] = f9;
        fArr3[1] = f8;
        fArr3[2] = 0.0f;
        fArr3[3] = 1.0f;
        Matrix.multiplyMV(this.f8590r, 0, this.f8588p, 0, fArr3, 0);
        this.f8591s.union((int) (iPoint.x + this.f8590r[0]), (int) (iPoint.y - this.f8590r[1]));
        float[] fArr4 = this.f8589q;
        fArr4[0] = f9;
        float f10 = (-f2) * (1.0f - f6);
        fArr4[1] = f10;
        fArr4[2] = 0.0f;
        fArr4[3] = 1.0f;
        Matrix.multiplyMV(this.f8590r, 0, this.f8588p, 0, fArr4, 0);
        this.f8591s.union((int) (iPoint.x + this.f8590r[0]), (int) (iPoint.y - this.f8590r[1]));
        float[] fArr5 = this.f8589q;
        fArr5[0] = f7;
        fArr5[1] = f10;
        fArr5[2] = 0.0f;
        fArr5[3] = 1.0f;
        Matrix.multiplyMV(this.f8590r, 0, this.f8588p, 0, fArr5, 0);
        this.f8591s.union((int) (iPoint.x + this.f8590r[0]), (int) (iPoint.y - this.f8590r[1]));
        this.f8583k.m16214a(this.f8591s.left, this.f8591s.right, this.f8591s.top, this.f8591s.bottom);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMultiPointOverlay
    public MultiPointItem onClick(IPoint iPoint) {
        if (!this.f8569D || this.f8581i == null) {
            return null;
        }
        if (this.f8592t == null) {
            this.f8592t = new IBounds(0, 1, 0, 1);
        }
        int i = (int) (this.f8575c * 8.0f);
        this.f8592t.m16214a(iPoint.x - i, iPoint.x + i, iPoint.y - i, iPoint.y + i);
        synchronized (this.f8584l) {
            for (int size = this.f8584l.size() - 1; size >= 0; size--) {
                MultiPointItem multiPointItem = this.f8584l.get(size);
                IPoint iPoint2 = multiPointItem.getIPoint();
                if (iPoint2 != null) {
                    if (this.f8583k == null) {
                        return null;
                    }
                    if (this.f8593u == null) {
                        this.f8593u = new IBounds(0, 1, 0, 1);
                    }
                    this.f8593u.m16214a(iPoint2.x + this.f8583k.f8559a, iPoint2.x + this.f8583k.f8561c, iPoint2.y + this.f8583k.f8560b, iPoint2.y + this.f8583k.f8562d);
                    if (this.f8593u.m16213a(this.f8592t)) {
                        return multiPointItem;
                    }
                }
            }
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMultiPointOverlay
    public void setAnchor(float f, float f2) {
        this.f8578f = f;
        this.f8579g = f2;
        m16202d();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMultiPointOverlay
    public String getId() throws RemoteException {
        if (this.f8567B == null) {
            this.f8567B = m16205a("MultiPointOverlay");
        }
        return this.f8567B;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMultiPointOverlay
    public void remove(boolean z) {
        MultiPointOverlayManagerLayer aeVar;
        this.f8569D = false;
        this.f8594v = 0;
        this.f8595w = 0;
        BitmapDescriptor bitmapDescriptor = this.f8573a;
        if (bitmapDescriptor != null) {
            bitmapDescriptor.recycle();
        }
        synchronized (this) {
            if (this.f8580h != null) {
                this.f8580h.clear();
                this.f8580h = null;
            }
        }
        QuadTree2 afVar = this.f8581i;
        if (afVar != null) {
            afVar.m16191a();
            this.f8581i = null;
        }
        List<MultiPointItem> list = this.f8584l;
        if (list != null) {
            list.clear();
        }
        ExecutorService executorService = this.f8570F;
        if (executorService != null) {
            executorService.shutdownNow();
            this.f8570F = null;
        }
        List<String> list2 = this.f8571G;
        if (list2 != null) {
            list2.clear();
        }
        List<FakeInstanceMultiPoint> list3 = this.f8587o;
        if (list3 != null) {
            for (FakeInstanceMultiPoint aaVar : list3) {
                if (aaVar != null) {
                    aaVar.m16316c();
                }
            }
            this.f8587o.clear();
        }
        if (z && (aeVar = this.f8586n) != null) {
            aeVar.m16200a(this);
            this.f8586n.m16192d();
        }
        this.f8586n = null;
        this.f8568C = null;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMultiPointOverlay
    public void setVisible(boolean z) {
        if (this.f8569D != z) {
            m16202d();
        }
        this.f8569D = z;
    }

    /* renamed from: d */
    private void m16202d() {
        MultiPointOverlayManagerLayer aeVar = this.f8586n;
        if (aeVar != null) {
            aeVar.m16192d();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMultiPointOverlay
    public void destroy(boolean z) {
        remove(z);
        BitmapDescriptor bitmapDescriptor = this.f8574b;
        if (bitmapDescriptor != null) {
            bitmapDescriptor.recycle();
        }
    }
}
