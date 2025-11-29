package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.location.Location;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.amap.api.maps.AMap;
import com.amap.api.maps.CameraUpdate;
import com.amap.api.maps.CustomRenderer;
import com.amap.api.maps.InfoWindowAnimationManager;
import com.amap.api.maps.LocationSource;
import com.amap.api.maps.MapsInitializer;
import com.amap.api.maps.Projection;
import com.amap.api.maps.UiSettings;
import com.amap.api.maps.model.AMapCameraInfo;
import com.amap.api.maps.model.AMapGestureListener;
import com.amap.api.maps.model.Arc;
import com.amap.api.maps.model.ArcOptions;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BuildingOverlay;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.Circle;
import com.amap.api.maps.model.CircleOptions;
import com.amap.api.maps.model.CrossOverlay;
import com.amap.api.maps.model.CrossOverlayOptions;
import com.amap.api.maps.model.GL3DModel;
import com.amap.api.maps.model.GL3DModelOptions;
import com.amap.api.maps.model.GroundOverlay;
import com.amap.api.maps.model.GroundOverlayOptions;
import com.amap.api.maps.model.IndoorBuildingInfo;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.maps.model.MultiPointOverlay;
import com.amap.api.maps.model.MultiPointOverlayOptions;
import com.amap.api.maps.model.MyLocationStyle;
import com.amap.api.maps.model.MyTrafficStyle;
import com.amap.api.maps.model.NavigateArrow;
import com.amap.api.maps.model.NavigateArrowOptions;
import com.amap.api.maps.model.Poi;
import com.amap.api.maps.model.Polygon;
import com.amap.api.maps.model.PolygonOptions;
import com.amap.api.maps.model.Polyline;
import com.amap.api.maps.model.PolylineOptions;
import com.amap.api.maps.model.RouteOverlay;
import com.amap.api.maps.model.Text;
import com.amap.api.maps.model.TextOptions;
import com.amap.api.maps.model.TileOverlay;
import com.amap.api.maps.model.TileOverlayOptions;
import com.amap.api.maps.model.animation.Animation;
import com.amap.api.maps.model.particle.ParticleOverlay;
import com.amap.api.maps.model.particle.ParticleOverlayOptions;
import com.amap.api.p213a.p214a.CustomStyleTextureTask;
import com.amap.api.p213a.p214a.IndoorFloorSwitchView;
import com.autonavi.amap.mapcore.AMapNativeRenderer;
import com.autonavi.amap.mapcore.AbstractCameraUpdateMessage;
import com.autonavi.amap.mapcore.AeUtil;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.amap.mapcore.FPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.MapConfig;
import com.autonavi.amap.mapcore.Rectangle;
import com.autonavi.amap.mapcore.VirtualEarthProjection;
import com.autonavi.amap.mapcore.animation.GLAlphaAnimation;
import com.autonavi.amap.mapcore.interfaces.IAMapListener;
import com.autonavi.amap.mapcore.interfaces.IMarkerAction;
import com.autonavi.amap.mapcore.interfaces.IMultiPointOverlay;
import com.autonavi.amap.mapcore.message.AbstractGestureMapMessage;
import com.autonavi.amap.mapcore.tools.GLConvertUtil;
import com.autonavi.p231ae.gmap.GLMapEngine;
import com.autonavi.p231ae.gmap.GLMapRender;
import com.autonavi.p231ae.gmap.GLMapState;
import com.autonavi.p231ae.gmap.gesture.EAMapPlatformGestureInfo;
import com.autonavi.p231ae.gmap.glinterface.MapLabelItem;
import com.autonavi.p231ae.gmap.gloverlay.BaseMapOverlay;
import com.autonavi.p231ae.gmap.gloverlay.CrossVectorOverlay;
import com.autonavi.p231ae.gmap.gloverlay.GLOverlayBundle;
import com.autonavi.p231ae.gmap.gloverlay.GLTextureProperty;
import com.autonavi.p231ae.gmap.listener.AMapWidgetListener;
import com.autonavi.p231ae.gmap.style.StyleItem;
import com.p416ut.device.AidConstants;
import com.tencent.imsdk.BaseConstants;
import com.tencent.imsdk.TIMImageElem;
import io.agora.rtc.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* renamed from: com.amap.api.a.a.ab */
/* loaded from: classes.dex */
public class AMapDelegateImp implements CustomStyleTextureTask.AbstractC2020a, IAMapDelegate, IAMapListener {

    /* renamed from: A */
    private AMap.OnPOIClickListener f8367A;

    /* renamed from: B */
    private AMap.OnMapLongClickListener f8368B;

    /* renamed from: C */
    private AMap.OnInfoWindowClickListener f8369C;

    /* renamed from: D */
    private AMap.OnIndoorBuildingActiveListener f8370D;

    /* renamed from: E */
    private AMap.OnMyLocationChangeListener f8371E;

    /* renamed from: I */
    private AMapGestureListener f8375I;

    /* renamed from: J */
    private InfoWindowDelegate f8376J;

    /* renamed from: K */
    private PopupOverlay f8377K;

    /* renamed from: L */
    private UiSettings f8378L;

    /* renamed from: P */
    private final IGLSurfaceView f8382P;

    /* renamed from: Q */
    private MapOverlayViewGroup f8383Q;

    /* renamed from: R */
    private final TileOverlayView f8384R;

    /* renamed from: U */
    private int f8387U;

    /* renamed from: W */
    private Gl3dModelManager f8389W;

    /* renamed from: X */
    private AMapWidgetListener f8390X;

    /* renamed from: aA */
    private CustomStyleTask f8394aA;

    /* renamed from: aB */
    private CustomStyleTextureTask f8395aB;

    /* renamed from: aC */
    private AMapMessageHandler f8396aC;

    /* renamed from: aT */
    private int f8413aT;

    /* renamed from: aU */
    private int f8414aU;

    /* renamed from: aW */
    private GlShaderManager f8416aW;

    /* renamed from: ab */
    private MyLocationOverlay f8421ab;

    /* renamed from: ac */
    private LocationSource f8422ac;

    /* renamed from: ap */
    private Thread f8435ap;

    /* renamed from: aq */
    private Thread f8436aq;

    /* renamed from: av */
    private CustomRenderer f8441av;

    /* renamed from: b */
    protected final MapOverlayImageView f8446b;

    /* renamed from: d */
    protected IndoorBuilding f8462d;

    /* renamed from: e */
    protected Context f8463e;

    /* renamed from: f */
    protected GLMapEngine f8464f;

    /* renamed from: g */
    public int f8465g;

    /* renamed from: h */
    public int f8466h;

    /* renamed from: t */
    private AMap.OnMarkerClickListener f8478t;

    /* renamed from: u */
    private AMap.OnPolylineClickListener f8479u;

    /* renamed from: v */
    private AMap.OnMarkerDragListener f8480v;

    /* renamed from: w */
    private AMap.OnMapLoadedListener f8481w;

    /* renamed from: x */
    private AMap.OnCameraChangeListener f8482x;

    /* renamed from: y */
    private AMap.OnMapClickListener f8483y;

    /* renamed from: z */
    private AMap.OnMapTouchListener f8484z;

    /* renamed from: G */
    private AMap.onMapPrintScreenListener f8373G = null;

    /* renamed from: H */
    private AMap.OnMapScreenShotListener f8374H = null;

    /* renamed from: a */
    protected boolean f8393a = false;

    /* renamed from: O */
    private boolean f8381O = false;

    /* renamed from: T */
    private boolean f8386T = false;

    /* renamed from: V */
    private boolean f8388V = false;

    /* renamed from: Y */
    private boolean f8391Y = false;

    /* renamed from: c */
    protected MapConfig f8461c = new MapConfig(true);

    /* renamed from: Z */
    private boolean f8392Z = false;

    /* renamed from: aa */
    private boolean f8420aa = false;

    /* renamed from: ad */
    private boolean f8423ad = false;

    /* renamed from: ae */
    private Marker f8424ae = null;

    /* renamed from: af */
    private BaseOverlayImp f8425af = null;

    /* renamed from: ag */
    private boolean f8426ag = false;

    /* renamed from: ah */
    private boolean f8427ah = false;

    /* renamed from: ai */
    private boolean f8428ai = false;

    /* renamed from: aj */
    private boolean f8429aj = false;

    /* renamed from: ak */
    private boolean f8430ak = false;

    /* renamed from: al */
    private boolean f8431al = true;

    /* renamed from: am */
    private Rect f8432am = new Rect();

    /* renamed from: an */
    private int f8433an = 1;

    /* renamed from: ao */
    private MyTrafficStyle f8434ao = null;

    /* renamed from: ar */
    private boolean f8437ar = false;

    /* renamed from: as */
    private boolean f8438as = false;

    /* renamed from: at */
    private boolean f8439at = false;

    /* renamed from: au */
    private int f8440au = 0;

    /* renamed from: ax */
    private int f8443ax = -1;

    /* renamed from: ay */
    private int f8444ay = -1;

    /* renamed from: az */
    private List<OverlayTextureItem> f8445az = new ArrayList();

    /* renamed from: aF */
    private boolean f8399aF = false;

    /* renamed from: aG */
    private float f8400aG = 0.0f;

    /* renamed from: aH */
    private float f8401aH = 1.0f;

    /* renamed from: aI */
    private float f8402aI = 1.0f;

    /* renamed from: aJ */
    private boolean f8403aJ = true;

    /* renamed from: aK */
    private boolean f8404aK = false;

    /* renamed from: aL */
    private boolean f8405aL = false;

    /* renamed from: aM */
    private int f8406aM = 0;

    /* renamed from: aN */
    private volatile boolean f8407aN = false;

    /* renamed from: aO */
    private volatile boolean f8408aO = false;

    /* renamed from: aP */
    private boolean f8409aP = false;

    /* renamed from: aQ */
    private boolean f8410aQ = false;

    /* renamed from: aR */
    private Lock f8411aR = new ReentrantLock();

    /* renamed from: aS */
    private int f8412aS = 0;

    /* renamed from: i */
    protected final Handler f8467i = new Handler(Looper.getMainLooper()) { // from class: com.amap.api.a.a.ab.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            CompassView i;
            if (message != null && !AMapDelegateImp.this.f8388V) {
                try {
                    int i2 = message.what;
                    if (i2 != 2) {
                        boolean z = true;
                        switch (i2) {
                            case 10:
                                CameraPosition cameraPosition = (CameraPosition) message.obj;
                                if (cameraPosition != null && AMapDelegateImp.this.f8482x != null) {
                                    AMapDelegateImp.this.f8482x.onCameraChange(cameraPosition);
                                    return;
                                }
                                return;
                            case 11:
                                CameraPosition cameraPosition2 = AMapDelegateImp.this.getCameraPosition();
                                if (!(cameraPosition2 == null || AMapDelegateImp.this.f8383Q == null)) {
                                    AMapDelegateImp.this.f8383Q.m15239a(cameraPosition2);
                                }
                                AMapDelegateImp.this.m16284a(cameraPosition2);
                                if (AMapDelegateImp.this.f8405aL) {
                                    AMapDelegateImp.this.f8405aL = false;
                                    if (AMapDelegateImp.this.f8384R != null) {
                                        AMapDelegateImp.this.f8384R.m14795b(false);
                                    }
                                    AMapDelegateImp.this.m16250g(true);
                                }
                                if (AMapDelegateImp.this.f8429aj) {
                                    AMapDelegateImp.this.mo13897j();
                                    AMapDelegateImp.this.f8429aj = false;
                                }
                                AMapDelegateImp.this.m16278a(true, cameraPosition2);
                                return;
                            case 12:
                                if (AMapDelegateImp.this.f8383Q != null) {
                                    AMapDelegateImp.this.f8383Q.m15251a(AMapDelegateImp.this.mo13905g());
                                    return;
                                }
                                return;
                            case 13:
                                if (AMapDelegateImp.this.f8383Q != null && (i = AMapDelegateImp.this.f8383Q.m15215i()) != null) {
                                    i.m15288b();
                                    return;
                                }
                                return;
                            case 14:
                                if (AMapDelegateImp.this.f8484z != null) {
                                    AMapDelegateImp.this.f8484z.onTouch((MotionEvent) message.obj);
                                    return;
                                }
                                return;
                            case 15:
                                Bitmap bitmap = (Bitmap) message.obj;
                                int i3 = message.arg1;
                                if (bitmap == null || AMapDelegateImp.this.f8383Q == null) {
                                    if (AMapDelegateImp.this.f8373G != null) {
                                        AMapDelegateImp.this.f8373G.onMapPrint(null);
                                    }
                                    if (AMapDelegateImp.this.f8374H != null) {
                                        AMapDelegateImp.this.f8374H.onMapScreenShot(null);
                                        AMapDelegateImp.this.f8374H.onMapScreenShot(null, i3);
                                    }
                                } else {
                                    Canvas canvas = new Canvas(bitmap);
                                    WaterMarkerView j = AMapDelegateImp.this.f8383Q.m15214j();
                                    if (j != null) {
                                        j.onDraw(canvas);
                                    }
                                    AMapDelegateImp.this.f8383Q.m15247a(canvas);
                                    if (AMapDelegateImp.this.f8373G != null) {
                                        AMapDelegateImp.this.f8373G.onMapPrint(new BitmapDrawable(AMapDelegateImp.this.f8463e.getResources(), bitmap));
                                    }
                                    if (AMapDelegateImp.this.f8374H != null) {
                                        AMapDelegateImp.this.f8374H.onMapScreenShot(bitmap);
                                        AMapDelegateImp.this.f8374H.onMapScreenShot(bitmap, i3);
                                    }
                                }
                                AMapDelegateImp.this.f8373G = null;
                                AMapDelegateImp.this.f8374H = null;
                                return;
                            case 16:
                                if (AMapDelegateImp.this.f8481w != null) {
                                    AMapDelegateImp.this.f8481w.onMapLoaded();
                                    return;
                                }
                                return;
                            case 17:
                                if (AMapDelegateImp.this.f8464f.isInMapAnimation(1) && AMapDelegateImp.this.f8384R != null) {
                                    AMapDelegateImp.this.f8384R.m14795b(false);
                                }
                                if (AMapDelegateImp.this.f8384R != null) {
                                    TileOverlayView hVar = AMapDelegateImp.this.f8384R;
                                    if (message.arg1 == 0) {
                                        z = false;
                                    }
                                    hVar.m14798a(z);
                                    return;
                                }
                                return;
                            case 18:
                                if (AMapDelegateImp.this.f8376J != null && AMapDelegateImp.this.f8420aa) {
                                    AMapDelegateImp.this.f8376J.m13725c();
                                    return;
                                }
                                return;
                            case 19:
                                if (AMapDelegateImp.this.f8483y != null) {
                                    DPoint obtain = DPoint.obtain();
                                    AMapDelegateImp.this.mo13924b(message.arg1, message.arg2, obtain);
                                    AMapDelegateImp.this.f8483y.onMapClick(new LatLng(obtain.f12348y, obtain.f12347x));
                                    obtain.recycle();
                                    return;
                                }
                                return;
                            case 20:
                                AMapDelegateImp.this.f8367A.onPOIClick((Poi) message.obj);
                                return;
                            default:
                                return;
                        }
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Key验证失败：[");
                        if (message.obj != null) {
                            sb.append(message.obj);
                        } else {
                            sb.append(AuthConfigManager.f9814b);
                        }
                        sb.append("]");
                        Log.w("amapsdk", sb.toString());
                    }
                } catch (Throwable th) {
                    SDKLogHandler.m14807c(th, "AMapDelegateImp", "handleMessage");
                    th.printStackTrace();
                }
            }
        }
    };

    /* renamed from: aZ */
    private AbstractRunnableC1979a f8419aZ = new AbstractRunnableC1979a() { // from class: com.amap.api.a.a.ab.3
        @Override // com.amap.api.p213a.p214a.AMapDelegateImp.AbstractRunnableC1979a, java.lang.Runnable
        public void run() {
            super.run();
            try {
                AMapDelegateImp.this.setTrafficEnabled(this.f8545c);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    };

    /* renamed from: ba */
    private AbstractRunnableC1979a f8447ba = new AbstractRunnableC1979a() { // from class: com.amap.api.a.a.ab.14
        @Override // com.amap.api.p213a.p214a.AMapDelegateImp.AbstractRunnableC1979a, java.lang.Runnable
        public void run() {
            super.run();
            try {
                AMapDelegateImp.this.setCenterToPixel(AMapDelegateImp.this.f8413aT, AMapDelegateImp.this.f8414aU);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    };

    /* renamed from: bb */
    private AbstractRunnableC1979a f8448bb = new AbstractRunnableC1979a() { // from class: com.amap.api.a.a.ab.21
        @Override // com.amap.api.p213a.p214a.AMapDelegateImp.AbstractRunnableC1979a, java.lang.Runnable
        public void run() {
            super.run();
            AMapDelegateImp.this.m16273b(this.f8549g, this.f8546d, this.f8547e, this.f8548f);
        }
    };

    /* renamed from: bc */
    private AbstractRunnableC1979a f8449bc = new AbstractRunnableC1979a() { // from class: com.amap.api.a.a.ab.22
        @Override // com.amap.api.p213a.p214a.AMapDelegateImp.AbstractRunnableC1979a, java.lang.Runnable
        public void run() {
            super.run();
            AMapDelegateImp.this.setMapCustomEnable(this.f8545c);
        }
    };

    /* renamed from: bd */
    private AbstractRunnableC1979a f8450bd = new AbstractRunnableC1979a() { // from class: com.amap.api.a.a.ab.24
        @Override // com.amap.api.p213a.p214a.AMapDelegateImp.AbstractRunnableC1979a, java.lang.Runnable
        public void run() {
            super.run();
            AMapDelegateImp.this.m16295a(this.f8549g, this.f8545c);
        }
    };

    /* renamed from: be */
    private AbstractRunnableC1979a f8451be = new AbstractRunnableC1979a() { // from class: com.amap.api.a.a.ab.25
        @Override // com.amap.api.p213a.p214a.AMapDelegateImp.AbstractRunnableC1979a, java.lang.Runnable
        public void run() {
            super.run();
            try {
                AMapDelegateImp.this.setMapTextEnable(this.f8545c);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    };

    /* renamed from: bf */
    private AbstractRunnableC1979a f8452bf = new AbstractRunnableC1979a() { // from class: com.amap.api.a.a.ab.26
        @Override // com.amap.api.p213a.p214a.AMapDelegateImp.AbstractRunnableC1979a, java.lang.Runnable
        public void run() {
            super.run();
            AMapDelegateImp.this.m16271b(this.f8549g, this.f8545c);
        }
    };

    /* renamed from: bg */
    private AbstractRunnableC1979a f8453bg = new AbstractRunnableC1979a() { // from class: com.amap.api.a.a.ab.27
        @Override // com.amap.api.p213a.p214a.AMapDelegateImp.AbstractRunnableC1979a, java.lang.Runnable
        public void run() {
            super.run();
            try {
                AMapDelegateImp.this.setIndoorEnabled(this.f8545c);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    };

    /* renamed from: bh */
    private Runnable f8454bh = new Runnable() { // from class: com.amap.api.a.a.ab.12
        @Override // java.lang.Runnable
        public void run() {
            WaterMarkerView j;
            if (AMapDelegateImp.this.f8383Q != null && (j = AMapDelegateImp.this.f8383Q.m15214j()) != null) {
                j.m15191d();
            }
        }
    };

    /* renamed from: bi */
    private AbstractRunnableC1979a f8455bi = new AbstractRunnableC1979a() { // from class: com.amap.api.a.a.ab.23
        @Override // com.amap.api.p213a.p214a.AMapDelegateImp.AbstractRunnableC1979a, java.lang.Runnable
        public void run() {
            super.run();
            AMapDelegateImp.this.m16264c(this.f8549g, this.f8545c);
        }
    };

    /* renamed from: bj */
    private AbstractRunnableC1979a f8456bj = new AbstractRunnableC1979a() { // from class: com.amap.api.a.a.ab.28
        @Override // com.amap.api.p213a.p214a.AMapDelegateImp.AbstractRunnableC1979a, java.lang.Runnable
        public void run() {
            super.run();
            try {
                AMapDelegateImp.this.setMyTrafficStyle(AMapDelegateImp.this.f8434ao);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    };

    /* renamed from: bk */
    private EAMapPlatformGestureInfo f8457bk = new EAMapPlatformGestureInfo();

    /* renamed from: j */
    Point f8468j = new Point();

    /* renamed from: k */
    Rect f8469k = new Rect();

    /* renamed from: bl */
    private long f8458bl = 0;

    /* renamed from: l */
    protected String f8470l = null;

    /* renamed from: bm */
    private IndoorBuilding f8459bm = null;

    /* renamed from: m */
    float[] f8471m = new float[16];

    /* renamed from: n */
    float[] f8472n = new float[16];

    /* renamed from: o */
    float[] f8473o = new float[16];

    /* renamed from: bn */
    private IPoint[] f8460bn = null;

    /* renamed from: p */
    float[] f8474p = new float[12];

    /* renamed from: q */
    String f8475q = "precision highp float;\nattribute vec3 aVertex;//顶点数组,三维坐标\nuniform mat4 aMVPMatrix;//mvp矩阵\nvoid main(){\n  gl_Position = aMVPMatrix * vec4(aVertex, 1.0);\n}";

    /* renamed from: r */
    String f8476r = "//有颜色 没有纹理\nprecision highp float;\nvoid main(){\n  gl_FragColor = vec4(1.0,0,0,1.0);\n}";

    /* renamed from: s */
    int f8477s = -1;

    /* renamed from: aE */
    private GlMapGestureDetector f8398aE = new GlMapGestureDetector(this);

    /* renamed from: aD */
    private GLMapRender f8397aD = new GLMapRender(this);

    /* renamed from: N */
    private final UiSettingsDelegateImp f8380N = new UiSettingsDelegateImp(this);

    /* renamed from: aV */
    private C1980b f8415aV = new C1980b();

    /* renamed from: S */
    private final GlOverlayLayer f8385S = new GlOverlayLayer(this);

    /* renamed from: M */
    private IProjectionDelegate f8379M = new ProjectionDelegateImp(this);

    /* renamed from: F */
    private AMapOnLocationChangedListener f8372F = new AMapOnLocationChangedListener(this);

    /* renamed from: aw */
    private final MaskLayer f8442aw = new MaskLayer();

    /* renamed from: aY */
    private MultiPointOverlayManagerLayer f8418aY = new MultiPointOverlayManagerLayer(this);

    /* renamed from: aX */
    private GlOverlayTextureManager f8417aX = new GlOverlayTextureManager();

    /* renamed from: y */
    private void m16220y(int i) {
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public int mo13933a(IMarkerAction iMarkerAction, Rect rect) {
        return 0;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public RouteOverlay addNaviRouteOverlay() {
        return null;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: d */
    public boolean mo13913d(int i) {
        return false;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public AMapCameraInfo getCamerInfo() {
        return null;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void reloadMap() {
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setZOrderOnTop(boolean z) throws RemoteException {
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public void mo13935a(AMapWidgetListener aMapWidgetListener) {
        this.f8390X = aMapWidgetListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m16284a(CameraPosition cameraPosition) {
        if (this.f8461c.getMapLanguage().equals(AMap.ENGLISH)) {
            boolean b = m16266b(cameraPosition);
            if (b != this.f8431al) {
                this.f8431al = b;
                m16271b(1, this.f8431al);
            }
        } else if (!this.f8431al) {
            this.f8431al = true;
            m16271b(1, this.f8431al);
        }
    }

    /* renamed from: b */
    private boolean m16266b(CameraPosition cameraPosition) {
        if (cameraPosition.zoom < 7.0f) {
            return false;
        }
        if (cameraPosition.isAbroad) {
            return true;
        }
        MapConfig mapConfig = this.f8461c;
        if (mapConfig == null) {
            return false;
        }
        try {
            return !RegionUtil.m15469a(mapConfig.getGeoRectangle().getClipRect());
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setVisibilityEx(int i) {
        IGLSurfaceView lnVar = this.f8382P;
        if (lnVar != null) {
            try {
                lnVar.setVisibility(i);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void onActivityPause() {
        this.f8391Y = true;
        m16239p(this.f8387U);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void onActivityResume() {
        this.f8391Y = false;
        int i = this.f8387U;
        if (i == 0) {
            i = this.f8464f.getEngineIDWithType(0);
        }
        m16237q(i);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void queueEvent(Runnable runnable) {
        try {
            this.f8382P.queueEvent(runnable);
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "AMapdelegateImp", "queueEvent");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AMapDelegateImp.java */
    /* renamed from: com.amap.api.a.a.ab$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractRunnableC1979a implements Runnable {

        /* renamed from: b */
        boolean f8544b;

        /* renamed from: c */
        boolean f8545c;

        /* renamed from: d */
        int f8546d;

        /* renamed from: e */
        int f8547e;

        /* renamed from: f */
        int f8548f;

        /* renamed from: g */
        int f8549g;

        private AbstractRunnableC1979a() {
            this.f8544b = false;
            this.f8545c = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8544b = false;
        }
    }

    public AMapDelegateImp(IGLSurfaceView lnVar, Context context, AttributeSet attributeSet) {
        this.f8377K = null;
        this.f8463e = context;
        this.f8396aC = new AMapMessageHandler(context, this, lnVar);
        SDKLogHandler.m14819a(this.f8463e);
        InfoCollectUtils.m15539a().m15537a(this.f8463e);
        ConfigableConst.f10686b = AppInfo.m15056c(context);
        AndroidAssets.m15580a(this.f8463e);
        this.f8464f = new GLMapEngine(this.f8463e, this);
        this.f8382P = lnVar;
        lnVar.setRenderer(this.f8397aD);
        this.f8383Q = new MapOverlayViewGroup(this.f8463e, this);
        this.f8383Q.m15218g().m15282a(new C1983c());
        this.f8384R = new TileOverlayView(this.f8463e, this);
        this.f8446b = new MapOverlayImageView(this.f8463e, this);
        this.f8389W = new Gl3dModelManager(this.f8463e, this);
        this.f8382P.setRenderMode(0);
        this.f8397aD.setRenderFps(15.0f);
        this.f8464f.setMapListener(this);
        this.f8377K = new PopupOverlay(this, context);
        this.f8376J = new InfoWindowDelegate(this.f8463e);
        this.f8376J.m13741a(this.f8383Q);
        this.f8376J.m13730b(this.f8377K);
        this.f8435ap = new AuthTask(this.f8463e, this);
        this.f8422ac = new AMapLocationSource(this.f8463e);
        this.f8394aA = new CustomStyleTask(this.f8463e, this);
        this.f8395aB = new CustomStyleTextureTask(this.f8463e);
        this.f8395aB.m15640a(this);
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public GLMapEngine mo13956a() {
        return this.f8464f;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public void mo13950a(int i, int i2) {
        if (this.f8412aS == 0 || i2 != 5) {
            this.f8412aS = i2;
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public float mo13952a(int i) {
        MapConfig mapConfig = this.f8461c;
        if (mapConfig != null) {
            return mapConfig.getSZ();
        }
        return 0.0f;
    }

    /* renamed from: b */
    public float m16275b(int i) {
        if (this.f8461c != null) {
            return getMapConfig().getSZ();
        }
        return 0.0f;
    }

    /* renamed from: a */
    public boolean m16303a(int i, int i2, int i3) {
        AbstractCameraUpdateMessage abstractCameraUpdateMessage;
        if (!this.f8407aN || ((int) m16275b(i)) >= this.f8461c.getMaxZoomLevel()) {
            return false;
        }
        try {
            if (this.f8392Z) {
                abstractCameraUpdateMessage = CameraUpdateFactoryDelegate.m13829a(1.0f, (Point) null);
            } else if (!this.f8380N.isZoomInByScreenCenter()) {
                this.f8468j.x = i2;
                this.f8468j.y = i3;
                abstractCameraUpdateMessage = CameraUpdateFactoryDelegate.m13829a(1.0f, this.f8468j);
            } else {
                abstractCameraUpdateMessage = CameraUpdateFactoryDelegate.m13829a(1.0f, (Point) null);
            }
            mo13922b(abstractCameraUpdateMessage);
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "AMapDelegateImp", "onDoubleTap");
            th.printStackTrace();
        }
        resetRenderTime();
        return true;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: c */
    public void mo13918c(int i) {
        if (this.f8407aN && ((int) m16275b(i)) > this.f8461c.getMinZoomLevel()) {
            try {
                mo13922b(CameraUpdateFactoryDelegate.m13821b());
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "AMapDelegateImp", "onDoubleTap");
                th.printStackTrace();
            }
            resetRenderTime();
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: e */
    public boolean mo13909e(int i) {
        return m16265c(i, 7);
    }

    /* renamed from: w */
    private void m16224w(final int i) {
        if (this.f8407aN) {
            this.f8398aE.m14015a();
            this.f8399aF = true;
            this.f8404aK = true;
            try {
                stopAnimation();
            } catch (RemoteException unused) {
            }
            queueEvent(new Runnable() { // from class: com.amap.api.a.a.ab.29
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AMapDelegateImp.this.f8464f.clearAllMessages(i);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        }
    }

    /* renamed from: x */
    private void m16222x(int i) {
        Marker marker;
        this.f8399aF = true;
        this.f8404aK = false;
        if (this.f8427ah) {
            this.f8427ah = false;
        }
        if (this.f8426ag) {
            this.f8426ag = false;
        }
        if (this.f8428ai) {
            this.f8428ai = false;
        }
        this.f8423ad = false;
        AMap.OnMarkerDragListener onMarkerDragListener = this.f8480v;
        if (!(onMarkerDragListener == null || (marker = this.f8424ae) == null)) {
            try {
                onMarkerDragListener.onMarkerDragEnd(marker);
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "AMapDelegateImp", "OnMarkerDragListener.onMarkerDragEnd");
                th.printStackTrace();
            }
            this.f8424ae = null;
        }
        this.f8382P.postDelayed(new Runnable() { // from class: com.amap.api.a.a.ab.30
            @Override // java.lang.Runnable
            public void run() {
                AMapDelegateImp.this.f8406aM = 1;
            }
        }, 300L);
    }

    /* renamed from: a */
    private void m16294a(MotionEvent motionEvent) throws RemoteException {
        if (this.f8423ad && this.f8424ae != null && this.f8425af != null) {
            int x = (int) motionEvent.getX();
            int y = (int) (motionEvent.getY() - 60.0f);
            LatLng c = this.f8425af.mo13873c();
            if (c != null) {
                LatLng position = this.f8425af.getPosition();
                DPoint obtain = DPoint.obtain();
                mo13924b(x, y, obtain);
                LatLng latLng = new LatLng((position.latitude + obtain.f12348y) - c.latitude, (position.longitude + obtain.f12347x) - c.longitude);
                obtain.recycle();
                this.f8424ae.setPosition(latLng);
                AMap.OnMarkerDragListener onMarkerDragListener = this.f8480v;
                if (onMarkerDragListener != null) {
                    onMarkerDragListener.onMarkerDrag(this.f8424ae);
                }
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: b */
    public void mo13927b() {
        TileOverlayView hVar = this.f8384R;
        if (hVar != null) {
            hVar.m14789h();
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: c */
    public GLMapState mo13919c() {
        GLMapEngine gLMapEngine = this.f8464f;
        if (gLMapEngine != null) {
            return gLMapEngine.getMapState(1);
        }
        return null;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: d */
    public int mo13914d() {
        GlOverlayTextureManager llVar = this.f8417aX;
        if (llVar != null) {
            return llVar.m13962a();
        }
        return 0;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: f */
    public int mo13906f(int i) {
        GlOverlayTextureManager llVar = this.f8417aX;
        if (llVar != null) {
            return llVar.m13961a(i);
        }
        return 0;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: e */
    public int mo13910e() {
        GlOverlayTextureManager llVar = this.f8417aX;
        if (llVar != null) {
            return llVar.m13959b();
        }
        return 0;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public void mo13942a(Location location) throws RemoteException {
        if (location != null) {
            try {
                if (this.f8386T && this.f8422ac != null) {
                    if (this.f8421ab == null) {
                        this.f8421ab = new MyLocationOverlay(this, this.f8463e);
                    }
                    if (!(location.getLongitude() == 0.0d || location.getLatitude() == 0.0d)) {
                        this.f8421ab.m15862a(location);
                    }
                    if (this.f8371E != null) {
                        this.f8371E.onMyLocationChange(location);
                    }
                    resetRenderTime();
                    return;
                }
                if (this.f8421ab != null) {
                    this.f8421ab.m15857b();
                }
                this.f8421ab = null;
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "AMapDelegateImp", "showMyLocationOverlay");
                th.printStackTrace();
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public boolean mo13932a(String str) throws RemoteException {
        resetRenderTime();
        return this.f8385S.m13967d(str);
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: b */
    public boolean mo13921b(String str) {
        try {
            this.f8389W.m14019a(str);
            return false;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "AMapDelegateImp", "removeGLModel");
            th.printStackTrace();
            return false;
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: f */
    public void mo13907f() {
        this.f8385S.m13966e();
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public void mo13954a(double d, double d2, IPoint iPoint) {
        Point latLongToPixels = VirtualEarthProjection.latLongToPixels(d, d2, 20);
        iPoint.x = latLongToPixels.x;
        iPoint.y = latLongToPixels.y;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public void mo13947a(int i, int i2, FPoint fPoint) {
        fPoint.x = i - this.f8461c.getSX();
        fPoint.y = i2 - this.f8461c.getSY();
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public void mo13948a(int i, int i2, DPoint dPoint) {
        DPoint pixelsToLatLong = VirtualEarthProjection.pixelsToLatLong(i, i2, 20);
        dPoint.f12347x = pixelsToLatLong.f12347x;
        dPoint.f12348y = pixelsToLatLong.f12348y;
        pixelsToLatLong.recycle();
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: g */
    public float mo13905g() {
        return m16275b(this.f8387U);
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: h */
    public IUiSettingsDelegate mo13903h() {
        return this.f8380N;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public void mo13940a(BaseOverlayImp klVar) throws RemoteException {
        InfoWindowDelegate yVar;
        if (klVar != null && (yVar = this.f8376J) != null) {
            try {
                yVar.m13742a(klVar);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: i */
    public void mo13900i() {
        InfoWindowDelegate yVar = this.f8376J;
        if (yVar != null) {
            yVar.m13719e();
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public void mo13955a(double d, double d2, FPoint fPoint) {
        IPoint obtain = IPoint.obtain();
        mo13954a(d, d2, obtain);
        mo13947a(obtain.x, obtain.y, fPoint);
        obtain.recycle();
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: b */
    public void mo13924b(int i, int i2, DPoint dPoint) {
        GLMapEngine gLMapEngine;
        GLMapState mapState;
        if (this.f8407aN && (gLMapEngine = this.f8464f) != null && (mapState = gLMapEngine.getMapState(1)) != null) {
            IPoint obtain = IPoint.obtain();
            mapState.screenToP20Point(i, i2, obtain);
            DPoint pixelsToLatLong = VirtualEarthProjection.pixelsToLatLong(obtain.x, obtain.y, 20);
            dPoint.f12347x = pixelsToLatLong.f12347x;
            dPoint.f12348y = pixelsToLatLong.f12348y;
            obtain.recycle();
            pixelsToLatLong.recycle();
        }
    }

    /* renamed from: a */
    protected void m16282a(GLMapState gLMapState, int i, int i2, DPoint dPoint) {
        if (this.f8407aN && this.f8464f != null) {
            Point point = new Point();
            gLMapState.screenToP20Point(i, i2, point);
            DPoint pixelsToLatLong = VirtualEarthProjection.pixelsToLatLong(point.x, point.y, 20);
            dPoint.f12347x = pixelsToLatLong.f12347x;
            dPoint.f12348y = pixelsToLatLong.f12348y;
            pixelsToLatLong.recycle();
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: b */
    public void mo13926b(double d, double d2, IPoint iPoint) {
        if (this.f8407aN && this.f8464f != null) {
            try {
                Point latLongToPixels = VirtualEarthProjection.latLongToPixels(d, d2, 20);
                FPoint obtain = FPoint.obtain();
                m16272b(latLongToPixels.x, latLongToPixels.y, obtain);
                float f = obtain.x;
                float f2 = (float) BaseConstants.ERR_SVR_SSO_VCODE;
                if (f == f2 && obtain.y == f2) {
                    GLMapState newMapState = this.f8464f.getNewMapState(1);
                    newMapState.setCameraDegree(0.0f);
                    newMapState.recalculate();
                    newMapState.p20ToScreenPoint(latLongToPixels.x, latLongToPixels.y, obtain);
                    newMapState.recycle();
                }
                iPoint.x = (int) obtain.x;
                iPoint.y = (int) obtain.y;
                obtain.recycle();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public void mo13946a(int i, int i2, IPoint iPoint) {
        GLMapEngine gLMapEngine;
        GLMapState mapState;
        if (this.f8407aN && (gLMapEngine = this.f8464f) != null && (mapState = gLMapEngine.getMapState(1)) != null) {
            mapState.screenToP20Point(i, i2, iPoint);
        }
    }

    /* renamed from: b */
    public void m16272b(int i, int i2, FPoint fPoint) {
        GLMapEngine gLMapEngine;
        GLMapState mapState;
        if (this.f8407aN && (gLMapEngine = this.f8464f) != null && (mapState = gLMapEngine.getMapState(1)) != null) {
            mapState.p20ToScreenPoint(i, i2, fPoint);
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: j */
    public void mo13897j() {
        if (this.f8407aN) {
            this.f8467i.sendEmptyMessage(18);
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public void mo13930a(boolean z) {
        MapOverlayViewGroup faVar;
        if (!this.f8388V && (faVar = this.f8383Q) != null) {
            faVar.m15233b(z);
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: b */
    public void mo13920b(boolean z) {
        MapOverlayViewGroup faVar;
        if (!this.f8388V && (faVar = this.f8383Q) != null) {
            faVar.m15237a(z);
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: c */
    public void mo13915c(boolean z) {
        MapOverlayViewGroup faVar;
        if (!this.f8388V && (faVar = this.f8383Q) != null) {
            faVar.m15229c(z);
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: d */
    public void mo13911d(boolean z) {
        MapOverlayViewGroup faVar;
        if (!this.f8388V && (faVar = this.f8383Q) != null) {
            faVar.m15225d(z);
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: e */
    public void mo13908e(boolean z) {
        MapOverlayViewGroup faVar;
        if (!this.f8388V && (faVar = this.f8383Q) != null) {
            faVar.m15221e(z);
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: g */
    public void mo13904g(int i) {
        MapOverlayViewGroup faVar;
        if (!this.f8388V && (faVar = this.f8383Q) != null) {
            faVar.m15250a(i);
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public LatLngBounds mo13937a(LatLng latLng, float f, float f2, float f3) {
        int mapWidth = getMapWidth();
        int mapHeight = getMapHeight();
        if (mapWidth <= 0 || mapHeight <= 0 || this.f8388V) {
            return null;
        }
        float a = C2044en.m15412a(this.f8461c, f);
        GLMapState gLMapState = new GLMapState(1, this.f8464f.getNativeInstance());
        if (latLng != null) {
            IPoint obtain = IPoint.obtain();
            mo13954a(latLng.latitude, latLng.longitude, obtain);
            gLMapState.setCameraDegree(60.0f);
            gLMapState.setMapAngle(0.0f);
            gLMapState.setMapGeoCenter(obtain.x, obtain.y);
            gLMapState.setMapZoomer(a);
            gLMapState.recalculate();
            obtain.recycle();
        }
        DPoint obtain2 = DPoint.obtain();
        m16282a(gLMapState, 0, 0, obtain2);
        LatLng latLng2 = new LatLng(obtain2.f12348y, obtain2.f12347x, false);
        m16282a(gLMapState, mapWidth, mapHeight, obtain2);
        LatLng latLng3 = new LatLng(obtain2.f12348y, obtain2.f12347x, false);
        obtain2.recycle();
        gLMapState.recycle();
        return LatLngBounds.builder().include(latLng3).include(latLng2).build();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f8391Y || !this.f8407aN || !this.f8403aJ) {
            return false;
        }
        EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f8457bk;
        eAMapPlatformGestureInfo.mGestureState = 3;
        eAMapPlatformGestureInfo.mGestureType = 8;
        eAMapPlatformGestureInfo.mLocation = new float[]{motionEvent.getX(), motionEvent.getY()};
        int a = mo13936a(this.f8457bk);
        m16235r();
        switch (motionEvent.getAction() & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN) {
            case 0:
                m16232s();
                m16224w(a);
                break;
            case 1:
                m16222x(a);
                break;
        }
        if (motionEvent.getAction() != 2 || !this.f8423ad) {
            if (this.f8399aF) {
                try {
                    this.f8398aE.m14014a(motionEvent);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            if (this.f8484z != null) {
                this.f8467i.removeMessages(14);
                Message obtainMessage = this.f8467i.obtainMessage();
                obtainMessage.what = 14;
                obtainMessage.obj = MotionEvent.obtain(motionEvent);
                obtainMessage.sendToTarget();
            }
            return true;
        }
        try {
            m16294a(motionEvent);
        } catch (Throwable th2) {
            SDKLogHandler.m14807c(th2, "AMapDelegateImp", "onDragMarker");
            th2.printStackTrace();
        }
        return true;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public void mo13949a(int i, int i2, PointF pointF) {
        if (this.f8407aN && !this.f8391Y && this.f8464f != null) {
            IPoint obtain = IPoint.obtain();
            mo13946a(i, i2, obtain);
            pointF.x = obtain.x - this.f8461c.getSX();
            pointF.y = obtain.y - this.f8461c.getSY();
            obtain.recycle();
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public void mo13953a(float f, float f2, IPoint iPoint) {
        iPoint.x = (int) (f + this.f8461c.getSX());
        iPoint.y = (int) (f2 + this.f8461c.getSY());
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: h */
    public float mo13902h(int i) {
        GLMapEngine gLMapEngine;
        if (!this.f8407aN || this.f8391Y || (gLMapEngine = this.f8464f) == null) {
            return 0.0f;
        }
        return gLMapEngine.getMapState(1).getGLUnitWithWin(i);
    }

    /* renamed from: f */
    public CameraPosition m16253f(boolean z) {
        LatLng latLng;
        try {
            if (this.f8461c == null) {
                return null;
            }
            if (!this.f8407aN || this.f8391Y || this.f8464f == null) {
                DPoint obtain = DPoint.obtain();
                mo13948a(this.f8461c.getSX(), this.f8461c.getSY(), obtain);
                LatLng latLng2 = new LatLng(obtain.f12348y, obtain.f12347x);
                obtain.recycle();
                return CameraPosition.builder().target(latLng2).bearing(this.f8461c.getSR()).tilt(this.f8461c.getSC()).zoom(this.f8461c.getSZ()).build();
            }
            if (z) {
                DPoint obtain2 = DPoint.obtain();
                mo13924b(this.f8461c.getAnchorX(), this.f8461c.getAnchorY(), obtain2);
                latLng = new LatLng(obtain2.f12348y, obtain2.f12347x, false);
                obtain2.recycle();
            } else {
                latLng = m16218z();
            }
            return CameraPosition.builder().target(latLng).bearing(this.f8461c.getSR()).tilt(this.f8461c.getSC()).zoom(this.f8461c.getSZ()).build();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: z */
    private LatLng m16218z() {
        MapConfig mapConfig = this.f8461c;
        if (mapConfig == null) {
            return null;
        }
        DPoint pixelsToLatLong = VirtualEarthProjection.pixelsToLatLong(mapConfig.getSX(), this.f8461c.getSY(), 20);
        LatLng latLng = new LatLng(pixelsToLatLong.f12348y, pixelsToLatLong.f12347x, false);
        pixelsToLatLong.recycle();
        return latLng;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: k */
    public boolean mo13895k() {
        return this.f8392Z;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: l */
    public Point mo13893l() {
        MapOverlayViewGroup faVar = this.f8383Q;
        if (faVar != null) {
            return faVar.m15232c();
        }
        return new Point();
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: m */
    public View mo13891m() {
        IGLSurfaceView lnVar = this.f8382P;
        if (lnVar instanceof View) {
            return (View) lnVar;
        }
        return null;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: n */
    public boolean mo13890n() {
        IndoorBuilding wVar;
        if (mo13905g() < 17 || (wVar = this.f8462d) == null || wVar.f10923g == null) {
            return false;
        }
        FPoint obtain = FPoint.obtain();
        m16272b(this.f8462d.f10923g.x, this.f8462d.f10923g.y, obtain);
        return this.f8432am.contains((int) obtain.x, (int) obtain.y);
    }

    /* renamed from: A */
    private synchronized void m16312A() {
        synchronized (this.f8445az) {
            int size = this.f8445az.size();
            for (int i = 0; i < size; i++) {
                this.f8445az.get(i).m15657e().recycle();
            }
            this.f8445az.clear();
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public void mo13941a(OverlayTextureItem dVar) {
        if (dVar != null && dVar.m15656f() != 0) {
            synchronized (this.f8445az) {
                this.f8445az.add(dVar);
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: c */
    public void mo13916c(String str) {
        synchronized (this.f8445az) {
            int size = this.f8445az.size();
            int i = -1;
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                } else if (this.f8445az.get(i2).m15652j().equals(str)) {
                    i = i2;
                    break;
                } else {
                    i2++;
                }
            }
            if (i >= 0) {
                this.f8445az.remove(i);
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public OverlayTextureItem mo13939a(BitmapDescriptor bitmapDescriptor) {
        return mo13938a(bitmapDescriptor, false);
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public OverlayTextureItem mo13938a(BitmapDescriptor bitmapDescriptor, boolean z) {
        if (bitmapDescriptor == null || bitmapDescriptor.getBitmap() == null || bitmapDescriptor.getBitmap().isRecycled()) {
            return null;
        }
        synchronized (this.f8445az) {
            for (int i = 0; i < this.f8445az.size(); i++) {
                OverlayTextureItem dVar = this.f8445az.get(i);
                if ((!z || dVar.m15656f() != mo13910e()) && dVar.m15657e().equals(bitmapDescriptor)) {
                    return dVar;
                }
            }
            return null;
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: i */
    public void mo13899i(int i) {
        MapOverlayViewGroup faVar = this.f8383Q;
        if (faVar != null) {
            faVar.m15236b(i);
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: j */
    public void mo13896j(int i) {
        MapOverlayViewGroup faVar = this.f8383Q;
        if (faVar != null) {
            faVar.m15231c(i);
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: k */
    public void mo13894k(int i) {
        MapOverlayViewGroup faVar = this.f8383Q;
        if (faVar != null) {
            faVar.m15227d(i);
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: l */
    public float mo13892l(int i) {
        MapOverlayViewGroup faVar = this.f8383Q;
        if (faVar != null) {
            return faVar.m15223e(i);
        }
        return 0.0f;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public void mo13951a(int i, float f) {
        MapOverlayViewGroup faVar = this.f8383Q;
        if (faVar != null) {
            faVar.m15249a(i, f);
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: o */
    public int mo13888o() {
        return this.f8443ax;
    }

    /* renamed from: a */
    public void m16280a(Runnable runnable) {
        IGLSurfaceView lnVar = this.f8382P;
        if (lnVar != null) {
            lnVar.post(runnable);
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public void mo13945a(int i, MotionEvent motionEvent) {
        try {
            this.f8426ag = false;
            m16244m(i);
            this.f8425af = this.f8446b.m13858a(motionEvent);
            if (this.f8425af != null && this.f8425af.isDraggable()) {
                this.f8424ae = new Marker((MarkerDelegateImp) this.f8425af);
                LatLng position = this.f8424ae.getPosition();
                LatLng c = this.f8425af.mo13873c();
                if (!(position == null || c == null)) {
                    IPoint obtain = IPoint.obtain();
                    mo13926b(c.latitude, c.longitude, obtain);
                    obtain.y -= 60;
                    DPoint obtain2 = DPoint.obtain();
                    mo13924b(obtain.x, obtain.y, obtain2);
                    this.f8424ae.setPosition(new LatLng((position.latitude + obtain2.f12348y) - c.latitude, (position.longitude + obtain2.f12347x) - c.longitude));
                    this.f8446b.m13857a((IMarkerDelegate) ((MarkerDelegateImp) this.f8425af));
                    if (this.f8480v != null) {
                        this.f8480v.onMarkerDragStart(this.f8424ae);
                    }
                    this.f8423ad = true;
                    obtain.recycle();
                    obtain2.recycle();
                }
            } else if (this.f8368B != null) {
                DPoint obtain3 = DPoint.obtain();
                mo13924b((int) motionEvent.getX(), (int) motionEvent.getY(), obtain3);
                this.f8368B.onMapLongClick(new LatLng(obtain3.f12348y, obtain3.f12347x));
                this.f8427ah = true;
                obtain3.recycle();
            }
            this.f8397aD.resetTickCount(30);
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "AMapDelegateImp", "onLongPress");
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: b */
    public boolean mo13923b(int i, MotionEvent motionEvent) {
        if (!this.f8407aN) {
            return false;
        }
        m16303a(i, (int) motionEvent.getX(), (int) motionEvent.getY());
        return false;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: c */
    public boolean mo13917c(int i, MotionEvent motionEvent) {
        if (!this.f8407aN) {
            return false;
        }
        try {
            if (m16252g(motionEvent) || m16257e(motionEvent) || m16255f(motionEvent) || m16259d(motionEvent)) {
                return true;
            }
            m16270b(motionEvent);
            return true;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "AMapDelegateImp", "onSingleTapUp");
            th.printStackTrace();
            return true;
        }
    }

    /* renamed from: b */
    private void m16270b(final MotionEvent motionEvent) {
        queueEvent(new Runnable() { // from class: com.amap.api.a.a.ab.31
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Message obtain = Message.obtain();
                    Poi b = AMapDelegateImp.this.m16274b((int) motionEvent.getX(), (int) motionEvent.getY(), 25);
                    if (AMapDelegateImp.this.f8367A == null) {
                        AMapDelegateImp.this.m16263c(motionEvent);
                    } else if (b != null) {
                        obtain.what = 20;
                        obtain.obj = b;
                        AMapDelegateImp.this.f8467i.sendMessage(obtain);
                    } else {
                        AMapDelegateImp.this.m16263c(motionEvent);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m16263c(final MotionEvent motionEvent) {
        this.f8467i.post(new Runnable() { // from class: com.amap.api.a.a.ab.32
            @Override // java.lang.Runnable
            public void run() {
                Message obtain = Message.obtain();
                obtain.what = 19;
                obtain.arg1 = (int) motionEvent.getX();
                obtain.arg2 = (int) motionEvent.getY();
                AMapDelegateImp.this.f8467i.sendMessage(obtain);
            }
        });
    }

    /* renamed from: d */
    private boolean m16259d(MotionEvent motionEvent) {
        if (this.f8479u != null) {
            DPoint obtain = DPoint.obtain();
            mo13924b((int) motionEvent.getX(), (int) motionEvent.getY(), obtain);
            LatLng latLng = new LatLng(obtain.f12348y, obtain.f12347x);
            obtain.recycle();
            IOverlayDelegate a = this.f8385S.m13980a(latLng);
            if (a != null) {
                this.f8479u.onPolylineClick(new Polyline((IPolylineDelegate) a));
                return false;
            }
        }
        return false;
    }

    /* renamed from: e */
    private boolean m16257e(MotionEvent motionEvent) throws RemoteException {
        LatLng c;
        if (!this.f8446b.m13847b(motionEvent)) {
            return false;
        }
        BaseOverlayImp e = this.f8446b.m13840e();
        boolean z = true;
        if (e == null) {
            return true;
        }
        try {
            Marker marker = new Marker((MarkerDelegateImp) e);
            this.f8446b.m13857a((IMarkerDelegate) ((MarkerDelegateImp) e));
            if (this.f8478t != null) {
                boolean onMarkerClick = this.f8478t.onMarkerClick(marker);
                if (!onMarkerClick && this.f8446b.m13837h() > 0) {
                    z = onMarkerClick;
                }
                return true;
            }
            mo13940a((MarkerDelegateImp) e);
            if (!e.mo13868j() && (c = e.mo13873c()) != null) {
                IPoint obtain = IPoint.obtain();
                mo13954a(c.latitude, c.longitude, obtain);
                mo13934a(CameraUpdateFactoryDelegate.m13828a(obtain));
            }
            return z;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "AMapDelegateImp", "onMarkerTap");
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: f */
    private boolean m16255f(MotionEvent motionEvent) {
        if (this.f8418aY == null) {
            return false;
        }
        IPoint obtain = IPoint.obtain();
        if (this.f8464f != null) {
            mo13946a((int) motionEvent.getX(), (int) motionEvent.getY(), obtain);
        }
        boolean a = this.f8418aY.m16197a(obtain);
        obtain.recycle();
        return a;
    }

    /* renamed from: g */
    private boolean m16252g(MotionEvent motionEvent) throws RemoteException {
        InfoWindowDelegate yVar = this.f8376J;
        if (yVar == null || !yVar.m13743a(motionEvent)) {
            return false;
        }
        if (this.f8369C != null) {
            BaseOverlayImp e = this.f8446b.m13840e();
            if (!e.isVisible() && e.isInfoWindowEnable()) {
                return true;
            }
            this.f8369C.onInfoWindowClick(new Marker((MarkerDelegateImp) e));
        }
        return true;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void drawFrame(GL10 gl10) {
        if (!this.f8388V && this.f8464f != null) {
            m16298a(1, gl10);
            this.f8464f.renderAMap();
            this.f8464f.pushRendererState();
            CustomRenderer customRenderer = this.f8441av;
            if (customRenderer != null) {
                customRenderer.onDrawFrame(gl10);
            }
            m16279a(gl10);
            m16308C();
            if (!this.f8409aP) {
                this.f8409aP = true;
            }
            this.f8464f.popRendererState();
            AMapMessageHandler efVar = this.f8396aC;
            if (efVar != null) {
                efVar.m15472a(new MsgCell(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED));
            }
        }
    }

    /* renamed from: a */
    private void m16298a(int i, GL10 gl10) {
        int i2 = this.f8444ay;
        if (i2 != -1) {
            this.f8397aD.setRenderFps(i2);
            resetRenderTime();
        } else if (this.f8464f.isInMapAction(i) || this.f8404aK) {
            this.f8397aD.setRenderFps(40.0f);
        } else if (this.f8464f.isInMapAnimation(i)) {
            this.f8397aD.setRenderFps(30.0f);
            this.f8397aD.resetTickCount(15);
        } else {
            this.f8397aD.setRenderFps(15.0f);
        }
        if (this.f8461c.isWorldMapEnable() != MapsInitializer.isLoadWorldGridMap()) {
            m16250g(true);
            this.f8461c.setWorldMapEnable(MapsInitializer.isLoadWorldGridMap());
        }
    }

    /* renamed from: a */
    private void m16279a(GL10 gl10) {
        if (this.f8430ak) {
            boolean canStopMapRender = this.f8464f.canStopMapRender(1);
            Message obtainMessage = this.f8467i.obtainMessage(15, C2044en.m15439a(0, 0, getMapWidth(), getMapHeight()));
            obtainMessage.arg1 = canStopMapRender ? 1 : 0;
            obtainMessage.sendToTarget();
            this.f8430ak = false;
        }
    }

    /* renamed from: p */
    public void m16240p() {
        boolean z = false;
        if (this.f8461c.getMapRect() == null || this.f8439at) {
            m16310B();
            this.f8439at = false;
        }
        this.f8464f.getCurTileIDs(1, this.f8461c.getCurTileIds());
        GLMapState mapState = this.f8464f.getMapState(1);
        if (mapState != null) {
            mapState.getViewMatrix(this.f8461c.getViewMatrix());
            mapState.getProjectionMatrix(this.f8461c.getProjectionMatrix());
            this.f8461c.updateFinalMatrix();
            Point mapGeoCenter = mapState.getMapGeoCenter();
            this.f8461c.setSX(mapGeoCenter.x);
            this.f8461c.setSY(mapGeoCenter.y);
            this.f8461c.setSZ(mapState.getMapZoomer());
            this.f8461c.setSC(mapState.getCameraDegree());
            this.f8461c.setSR(mapState.getMapAngle());
            if (this.f8461c.isMapStateChange()) {
                this.f8461c.setSkyHeight(mapState.getSkyHeight());
                DPoint pixelsToLatLong = VirtualEarthProjection.pixelsToLatLong(mapGeoCenter.x, mapGeoCenter.y, 20);
                CameraPosition cameraPosition = new CameraPosition(new LatLng(pixelsToLatLong.f12348y, pixelsToLatLong.f12347x, false), this.f8461c.getSZ(), this.f8461c.getSC(), this.f8461c.getSR());
                pixelsToLatLong.recycle();
                Message obtainMessage = this.f8467i.obtainMessage();
                obtainMessage.what = 10;
                obtainMessage.obj = cameraPosition;
                this.f8467i.sendMessage(obtainMessage);
                this.f8405aL = true;
                mo13897j();
                m16310B();
                try {
                    if (this.f8380N.isZoomControlsEnabled() && this.f8461c.isNeedUpdateZoomControllerState()) {
                        this.f8390X.invalidateZoomController(this.f8461c.getSZ());
                    }
                    if (this.f8461c.getChangeGridRatio() != 1.0d) {
                        m16250g(true);
                    }
                    if (this.f8380N.isCompassEnabled() && (this.f8461c.isTiltChanged() || this.f8461c.isBearingChanged())) {
                        z = true;
                    }
                    if (z) {
                        this.f8390X.invalidateCompassView();
                    }
                    if (this.f8380N.isScaleControlsEnabled()) {
                        this.f8390X.invalidateScaleView();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } else if (!this.f8404aK && this.f8464f.getAnimateionsCount() == 0 && this.f8464f.getStateMessageCount() == 0) {
                onChangeFinish();
            }
        }
    }

    /* renamed from: B */
    private void m16310B() {
        try {
            this.f8461c.setMapRect(C2044en.m15425a((IAMapDelegate) this, true));
            GLMapState mapState = this.f8464f.getMapState(1);
            if (mapState != null) {
                mapState.getPixel20Bound(this.f8469k, getMapWidth(), getMapHeight());
                this.f8461c.getGeoRectangle().updateRect(this.f8469k, this.f8461c.getSX(), this.f8461c.getSY());
                this.f8461c.setMapPerPixelUnitLength(mapState.getGLUnitWithWin(1));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: C */
    private void m16308C() {
        long j = this.f8458bl;
        if (j < 2) {
            this.f8458bl = j + 1;
            return;
        }
        final BlankView f = this.f8383Q.m15220f();
        if (f != null && f.getVisibility() != 8) {
            if (!this.f8420aa) {
                this.f8467i.sendEmptyMessage(16);
                this.f8420aa = true;
                m16250g(true);
            }
            this.f8467i.post(new Runnable() { // from class: com.amap.api.a.a.ab.33
                @Override // java.lang.Runnable
                public void run() {
                    if (!AMapDelegateImp.this.f8391Y) {
                        try {
                            if (AMapDelegateImp.this.f8462d != null) {
                                AMapDelegateImp.this.setIndoorBuildingInfo(AMapDelegateImp.this.f8462d);
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        f.m15291a(false);
                    }
                }
            });
        }
    }

    /* renamed from: g */
    void m16250g(boolean z) {
        this.f8467i.obtainMessage(17, z ? 1 : 0, 0).sendToTarget();
    }

    /* renamed from: m */
    public void m16244m(final int i) {
        queueEvent(new Runnable() { // from class: com.amap.api.a.a.ab.2
            @Override // java.lang.Runnable
            public void run() {
                if (AMapDelegateImp.this.f8407aN && AMapDelegateImp.this.f8464f != null) {
                    AMapDelegateImp.this.f8464f.setHighlightSubwayEnable(i, false);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public Poi m16274b(int i, int i2, int i3) {
        if (!this.f8407aN) {
            return null;
        }
        try {
            ArrayList<MapLabelItem> a = m16302a(1, i, i2, i3);
            MapLabelItem mapLabelItem = (a == null || a.size() <= 0) ? null : a.get(0);
            if (mapLabelItem == null) {
                return null;
            }
            DPoint pixelsToLatLong = VirtualEarthProjection.pixelsToLatLong(mapLabelItem.pixel20X, mapLabelItem.pixel20Y, 20);
            Poi poi = new Poi(mapLabelItem.name, new LatLng(pixelsToLatLong.f12348y, pixelsToLatLong.f12347x, false), mapLabelItem.poiid);
            pixelsToLatLong.recycle();
            return poi;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public ArrayList<MapLabelItem> m16302a(int i, int i2, int i3, int i4) {
        int i5;
        if (!this.f8407aN) {
            return null;
        }
        ArrayList<MapLabelItem> arrayList = new ArrayList<>();
        byte[] labelBuffer = this.f8464f.getLabelBuffer(i, i2, i3, i4);
        if (labelBuffer == null) {
            return null;
        }
        int i6 = GLConvertUtil.getInt(labelBuffer, 0) >= 1 ? 1 : 0;
        int i7 = 0;
        int i8 = 4;
        while (i7 < i6) {
            MapLabelItem mapLabelItem = new MapLabelItem();
            int i9 = GLConvertUtil.getInt(labelBuffer, i8);
            int i10 = i8 + 4;
            int i11 = GLConvertUtil.getInt(labelBuffer, i10);
            int i12 = i10 + 4;
            mapLabelItem.f12345x = i9;
            mapLabelItem.f12346y = this.f8382P.getHeight() - i11;
            mapLabelItem.pixel20X = GLConvertUtil.getInt(labelBuffer, i12);
            int i13 = i12 + 4;
            mapLabelItem.pixel20Y = GLConvertUtil.getInt(labelBuffer, i13);
            int i14 = i13 + 4;
            mapLabelItem.pixel20Z = GLConvertUtil.getInt(labelBuffer, i14);
            int i15 = i14 + 4;
            mapLabelItem.type = GLConvertUtil.getInt(labelBuffer, i15);
            int i16 = i15 + 4;
            mapLabelItem.mSublayerId = GLConvertUtil.getInt(labelBuffer, i16);
            int i17 = i16 + 4;
            mapLabelItem.timeStamp = GLConvertUtil.getInt(labelBuffer, i17);
            int i18 = i17 + 4;
            mapLabelItem.mIsFouces = labelBuffer[i18] != 0;
            int i19 = i18 + 1;
            if (labelBuffer[i19] == 0) {
                mapLabelItem.poiid = null;
            } else {
                String str = "";
                for (int i20 = 0; i20 < 20; i20++) {
                    if (labelBuffer[i20 + i19] == 0) {
                        break;
                    }
                    str = str + ((char) labelBuffer[i5]);
                }
                mapLabelItem.poiid = str;
            }
            int i21 = i19 + 20;
            int i22 = i21 + 1;
            byte b = labelBuffer[i21];
            StringBuffer stringBuffer = new StringBuffer();
            for (int i23 = 0; i23 < b; i23++) {
                stringBuffer.append((char) GLConvertUtil.getShort(labelBuffer, i22));
                i22 += 2;
            }
            mapLabelItem.name = stringBuffer.toString();
            arrayList.add(mapLabelItem);
            i7++;
            i8 = i22;
        }
        return arrayList;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: n */
    public float mo13889n(int i) {
        MapConfig mapConfig = this.f8461c;
        if (mapConfig != null) {
            return mapConfig.getSR();
        }
        return 0.0f;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public void mo13944a(int i, IPoint iPoint) {
        MapConfig mapConfig = this.f8461c;
        if (mapConfig != null) {
            iPoint.x = mapConfig.getSX();
            iPoint.y = this.f8461c.getSY();
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: o */
    public float mo13887o(int i) {
        MapConfig mapConfig = this.f8461c;
        if (mapConfig != null) {
            return mapConfig.getSC();
        }
        return 0.0f;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public void mo13943a(int i, AbstractGestureMapMessage abstractGestureMapMessage) {
        if (this.f8407aN && this.f8464f != null) {
            try {
                abstractGestureMapMessage.isUseAnchor = this.f8392Z;
                abstractGestureMapMessage.anchorX = this.f8461c.getAnchorX();
                abstractGestureMapMessage.anchorY = this.f8461c.getAnchorY();
                this.f8464f.addGestureMessage(i, abstractGestureMapMessage, this.f8380N.isGestureScaleByMapCenter(), this.f8461c.getAnchorX(), this.f8461c.getAnchorY());
            } catch (RemoteException unused) {
            }
        }
    }

    /* renamed from: p */
    public void m16239p(int i) {
        GLMapRender gLMapRender = this.f8397aD;
        if (gLMapRender != null) {
            gLMapRender.renderPause();
        }
        m16231s(i);
    }

    /* renamed from: q */
    public void m16237q(int i) {
        m16231s(i);
        GLMapRender gLMapRender = this.f8397aD;
        if (gLMapRender != null) {
            gLMapRender.renderResume();
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: q */
    public void mo13886q() {
        GLMapRender gLMapRender = this.f8397aD;
        if (gLMapRender != null) {
            gLMapRender.resetTickCount(30);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void resetRenderTime() {
        GLMapRender gLMapRender = this.f8397aD;
        if (gLMapRender != null) {
            gLMapRender.resetTickCount(2);
        }
    }

    /* renamed from: r */
    public void m16235r() {
        GLMapRender gLMapRender = this.f8397aD;
        if (gLMapRender != null) {
            gLMapRender.resetTickCount(2);
        }
    }

    /* renamed from: s */
    public void m16232s() {
        GLMapRender gLMapRender;
        if (this.f8407aN && (gLMapRender = this.f8397aD) != null && !gLMapRender.isRenderPause()) {
            requestRender();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void requestRender() {
        GLMapRender gLMapRender = this.f8397aD;
        if (gLMapRender != null && !gLMapRender.isRenderPause()) {
            this.f8382P.requestRender();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public int getRenderMode() {
        return this.f8382P.getRenderMode();
    }

    /* renamed from: D */
    private void m16307D() {
        if (!this.f8437ar) {
            try {
                this.f8435ap.setName("AuthThread");
                this.f8435ap.start();
                this.f8437ar = true;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: E */
    private void m16306E() {
        if (!this.f8438as) {
            try {
                if (this.f8436aq == null) {
                    this.f8436aq = new AuthProTask(this.f8463e, this);
                }
                this.f8436aq.setName("AuthProThread");
                this.f8436aq.start();
                this.f8438as = true;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: t */
    public float mo13885t() {
        return this.f8401aH;
    }

    /* renamed from: b */
    public synchronized void m16273b(int i, int i2, int i3, int i4) {
        m16300a(i, i2, i3, i4, false, false, (StyleItem[]) null);
    }

    /* renamed from: a */
    public synchronized void m16300a(final int i, final int i2, final int i3, final int i4, final boolean z, final boolean z2, final StyleItem[] styleItemArr) {
        if (!this.f8408aO || !this.f8407aN || !this.f8393a) {
            this.f8448bb.f8549g = i;
            this.f8448bb.f8546d = i2;
            this.f8448bb.f8547e = i3;
            this.f8448bb.f8548f = i4;
            this.f8448bb.f8544b = true;
        } else {
            m16234r(i3);
            queueEvent(new Runnable() { // from class: com.amap.api.a.a.ab.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AMapDelegateImp.this.f8464f.setMapModeAndStyle(i, i2, i3, i4, z, z2, styleItemArr);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        }
    }

    /* renamed from: r */
    protected void m16234r(int i) {
        MapOverlayViewGroup faVar = this.f8383Q;
        if (faVar == null) {
            return;
        }
        if (i == 0) {
            if (faVar.m15228d()) {
                this.f8383Q.m15217g(false);
                this.f8383Q.m15224e();
            }
        } else if (!faVar.m15228d()) {
            this.f8383Q.m15217g(true);
            this.f8383Q.m15224e();
        }
    }

    /* renamed from: s */
    public void m16231s(final int i) {
        queueEvent(new Runnable() { // from class: com.amap.api.a.a.ab.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AMapDelegateImp.this.f8464f.clearAllMessages(i);
                    AMapDelegateImp.this.f8464f.clearAnimations(i, true);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }

    /* renamed from: a */
    public void m16295a(final int i, final boolean z) {
        if (!this.f8407aN || !this.f8408aO) {
            AbstractRunnableC1979a aVar = this.f8450bd;
            aVar.f8545c = z;
            aVar.f8544b = true;
            aVar.f8549g = i;
            return;
        }
        resetRenderTime();
        queueEvent(new Runnable() { // from class: com.amap.api.a.a.ab.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AMapDelegateImp.this.f8464f.setBuildingEnable(i, z);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }

    /* renamed from: b */
    public void m16271b(final int i, final boolean z) {
        if (!this.f8407aN || !this.f8408aO) {
            AbstractRunnableC1979a aVar = this.f8452bf;
            aVar.f8545c = z;
            aVar.f8544b = true;
            aVar.f8549g = i;
            return;
        }
        resetRenderTime();
        queueEvent(new Runnable() { // from class: com.amap.api.a.a.ab.7
            @Override // java.lang.Runnable
            public void run() {
                if (AMapDelegateImp.this.f8464f != null) {
                    if (z) {
                        AMapDelegateImp.this.f8464f.setAllContentEnable(i, true);
                    } else {
                        AMapDelegateImp.this.f8464f.setAllContentEnable(i, false);
                    }
                    AMapDelegateImp.this.f8464f.setSimple3DEnable(i, false);
                }
            }
        });
    }

    /* renamed from: c */
    public void m16264c(final int i, final boolean z) {
        if (!this.f8407aN || !this.f8408aO) {
            AbstractRunnableC1979a aVar = this.f8455bi;
            aVar.f8545c = z;
            aVar.f8544b = true;
            aVar.f8549g = i;
            return;
        }
        resetRenderTime();
        queueEvent(new Runnable() { // from class: com.amap.api.a.a.ab.8
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (z) {
                        AMapDelegateImp.this.f8464f.setBuildingTextureEnable(i, true);
                    } else {
                        AMapDelegateImp.this.f8464f.setBuildingTextureEnable(i, false);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }

    /* renamed from: a */
    public synchronized void m16296a(int i, GL10 gl10, EGLConfig eGLConfig) {
        if (this.f8433an == 3) {
            this.f8383Q.m15220f().m15292a(BlankView.f9497b);
        } else {
            this.f8383Q.m15220f().m15292a(BlankView.f9496a);
        }
        this.f8408aO = false;
        this.f8465g = this.f8382P.getWidth();
        this.f8466h = this.f8382P.getHeight();
        this.f8410aQ = false;
        AeUtil.loadLib(this.f8463e);
        this.f8464f.createAMapInstance(AeUtil.initResource(this.f8463e));
        m16220y(i);
        this.f8416aW = new GlShaderManager();
        this.f8385S.m13987a(this.f8416aW);
        this.f8407aN = true;
        this.f8470l = gl10.glGetString(7937);
        GLMapState mapState = this.f8464f.getMapState(1);
        if (!(mapState == null || mapState.getNativeInstance() == 0)) {
            mapState.setMapGeoCenter(this.f8461c.getSX(), this.f8461c.getSY());
            mapState.setMapAngle(this.f8461c.getSR());
            mapState.setMapZoomer(this.f8461c.getSZ());
            mapState.setCameraDegree(this.f8461c.getSC());
        }
        this.f8417aX.m13960a(this.f8463e);
        m16307D();
        if (this.f8441av != null) {
            this.f8441av.onSurfaceCreated(gl10, eGLConfig);
        }
        m16227u();
    }

    /* renamed from: u */
    protected void m16227u() {
        AMapNativeRenderer.nativeDrawLineInit();
    }

    /* renamed from: a */
    public void m16297a(int i, GL10 gl10, int i2, int i3) {
        this.f8410aQ = false;
        if (!this.f8407aN) {
            m16296a(i, gl10, (EGLConfig) null);
        }
        this.f8465g = i2;
        this.f8466h = i3;
        this.f8439at = true;
        this.f8432am = new Rect(0, 0, i2, i3);
        this.f8387U = m16299a(i, new Rect(0, 0, this.f8465g, this.f8466h), this.f8465g, this.f8466h);
        if (!this.f8408aO) {
            MapConfig mapConfig = this.f8461c;
            if (mapConfig != null) {
                mapConfig.setMapZoomScale(this.f8401aH);
                this.f8461c.setMapWidth(i2);
                this.f8461c.setMapHeight(i3);
            }
            this.f8464f.setIndoorEnable(this.f8387U, false);
            this.f8464f.setSimple3DEnable(this.f8387U, false);
        }
        AMapMessageHandler efVar = this.f8396aC;
        if (efVar != null) {
            efVar.m15472a(new MsgCell(Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED));
        }
        synchronized (this) {
            this.f8408aO = true;
        }
        if (!this.f8392Z) {
            this.f8461c.setAnchorX(i2 >> 1);
            this.f8461c.setAnchorY(i3 >> 1);
        } else {
            this.f8461c.setAnchorX(Math.max(1, Math.min(this.f8413aT, i2 - 1)));
            this.f8461c.setAnchorY(Math.max(1, Math.min(this.f8414aU, i3 - 1)));
        }
        this.f8464f.setProjectionCenter(this.f8387U, this.f8461c.getAnchorX(), this.f8461c.getAnchorY());
        this.f8393a = true;
        if (this.f8452bf.f8544b) {
            this.f8452bf.run();
        }
        if (this.f8448bb.f8544b) {
            this.f8448bb.run();
        }
        if (this.f8449bc.f8544b) {
            this.f8449bc.run();
        }
        if (this.f8419aZ.f8544b) {
            this.f8419aZ.run();
        }
        if (this.f8450bd.f8544b) {
            this.f8450bd.run();
        }
        if (this.f8455bi.f8544b) {
            this.f8455bi.run();
        }
        if (this.f8451be.f8544b) {
            this.f8451be.run();
        }
        if (this.f8453bg.f8544b) {
            this.f8453bg.run();
        }
        if (this.f8447ba.f8544b) {
            this.f8447ba.run();
        }
        if (this.f8456bj.f8544b) {
            this.f8456bj.run();
        }
        CustomRenderer customRenderer = this.f8441av;
        if (customRenderer != null) {
            customRenderer.onSurfaceChanged(gl10, i2, i3);
        }
        Handler handler = this.f8467i;
        if (handler != null) {
            handler.post(this.f8454bh);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void destroySurface(int i) {
        this.f8411aR.lock();
        try {
            if (this.f8407aN) {
                this.f8464f.destroyAMapEngine();
            }
            this.f8407aN = false;
            this.f8408aO = false;
            this.f8410aQ = false;
        } catch (Throwable unused) {
        }
        this.f8411aR.unlock();
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: v */
    public Context mo13883v() {
        return this.f8463e;
    }

    /* renamed from: a */
    public int m16299a(int i, Rect rect, int i2, int i3) {
        GLMapEngine gLMapEngine = this.f8464f;
        if (gLMapEngine == null || i < 0 || rect == null) {
            return 0;
        }
        int engineIDWithType = gLMapEngine.getEngineIDWithType(i);
        if (!this.f8464f.isEngineCreated(engineIDWithType)) {
            int i4 = this.f8463e.getResources().getDisplayMetrics().densityDpi;
            float f = this.f8463e.getResources().getDisplayMetrics().density;
            this.f8401aH = GLMapState.calMapZoomScalefactor(i2, i3, i4);
            GLMapEngine.MapViewInitParam mapViewInitParam = new GLMapEngine.MapViewInitParam();
            mapViewInitParam.engineId = engineIDWithType;
            mapViewInitParam.f12343x = rect.left;
            mapViewInitParam.f12344y = rect.top;
            mapViewInitParam.width = rect.width();
            mapViewInitParam.height = rect.height();
            mapViewInitParam.screenWidth = i2;
            mapViewInitParam.screenHeight = i3;
            mapViewInitParam.screenScale = f;
            mapViewInitParam.textScale = this.f8402aI * f;
            mapViewInitParam.mapZoomScale = this.f8401aH;
            this.f8464f.createAMapEngineWithFrame(mapViewInitParam);
            GLMapState mapState = this.f8464f.getMapState(engineIDWithType);
            mapState.setMapZoomer(this.f8461c.getSZ());
            mapState.setCameraDegree(this.f8461c.getSC());
            mapState.setMapAngle(this.f8461c.getSR());
            mapState.setMapGeoCenter(this.f8461c.getSX(), this.f8461c.getSY());
            this.f8464f.setMapState(engineIDWithType, mapState);
            this.f8464f.setOvelayBundle(engineIDWithType, new GLOverlayBundle<>(engineIDWithType, this));
            return engineIDWithType;
        }
        m16301a(engineIDWithType, rect.left, rect.top, rect.width(), rect.height(), i2, i3);
        return engineIDWithType;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public int mo13936a(EAMapPlatformGestureInfo eAMapPlatformGestureInfo) {
        GLMapEngine gLMapEngine = this.f8464f;
        if (gLMapEngine != null) {
            return gLMapEngine.getEngineIDWithGestureInfo(eAMapPlatformGestureInfo);
        }
        return 1;
    }

    /* renamed from: a */
    public void m16301a(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        GLMapEngine gLMapEngine = this.f8464f;
        if (gLMapEngine != null) {
            gLMapEngine.setServiceViewRect(i, i2, i3, i4, i5, i6, i7);
        }
    }

    /* renamed from: c */
    private boolean m16265c(int i, int i2) {
        GLMapEngine gLMapEngine = this.f8464f;
        if (gLMapEngine != null) {
            return gLMapEngine.getSrvViewStateBoolValue(i, i2);
        }
        return false;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public CameraPosition getCameraPosition() throws RemoteException {
        return m16253f(this.f8392Z);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public float getMaxZoomLevel() {
        MapConfig mapConfig = this.f8461c;
        if (mapConfig != null) {
            return mapConfig.getMaxZoomLevel();
        }
        return 20.0f;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public float getMinZoomLevel() {
        MapConfig mapConfig = this.f8461c;
        if (mapConfig != null) {
            return mapConfig.getMinZoomLevel();
        }
        return 3.0f;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void moveCamera(CameraUpdate cameraUpdate) throws RemoteException {
        if (cameraUpdate != null) {
            mo13934a(cameraUpdate.getCameraUpdateFactoryDelegate());
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public void mo13934a(AbstractCameraUpdateMessage abstractCameraUpdateMessage) throws RemoteException {
        GLMapEngine gLMapEngine = this.f8464f;
        if (gLMapEngine != null && !this.f8388V) {
            if (this.f8391Y && gLMapEngine.getStateMessageCount() > 0) {
                AbstractCameraUpdateMessage c = CameraUpdateFactoryDelegate.m13818c();
                c.nowType = AbstractCameraUpdateMessage.Type.changeGeoCenterZoomTiltBearing;
                c.geoPoint = new Point(this.f8461c.getSX(), this.f8461c.getSY());
                c.zoom = this.f8461c.getSZ();
                c.bearing = this.f8461c.getSR();
                c.tilt = this.f8461c.getSC();
                this.f8464f.addMessage(abstractCameraUpdateMessage, false);
                while (this.f8464f.getStateMessageCount() > 0) {
                    AbstractCameraUpdateMessage stateMessage = this.f8464f.getStateMessage();
                    if (stateMessage != null) {
                        stateMessage.mergeCameraUpdateDelegate(c);
                    }
                }
                abstractCameraUpdateMessage = c;
            }
            resetRenderTime();
            this.f8464f.clearAnimations(1, false);
            abstractCameraUpdateMessage.isChangeFinished = true;
            m16260c(abstractCameraUpdateMessage);
            this.f8464f.addMessage(abstractCameraUpdateMessage, false);
        }
    }

    /* renamed from: c */
    private void m16260c(AbstractCameraUpdateMessage abstractCameraUpdateMessage) {
        boolean z = this.f8392Z;
        abstractCameraUpdateMessage.isUseAnchor = z;
        if (z) {
            abstractCameraUpdateMessage.anchorX = this.f8461c.getAnchorX();
            abstractCameraUpdateMessage.anchorY = this.f8461c.getAnchorY();
        }
        if (abstractCameraUpdateMessage.width == 0) {
            abstractCameraUpdateMessage.width = getMapWidth();
        }
        if (abstractCameraUpdateMessage.height == 0) {
            abstractCameraUpdateMessage.height = getMapHeight();
        }
        abstractCameraUpdateMessage.mapConfig = this.f8461c;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void animateCamera(CameraUpdate cameraUpdate) throws RemoteException {
        if (cameraUpdate != null) {
            mo13922b(cameraUpdate.getCameraUpdateFactoryDelegate());
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: b */
    public void mo13922b(AbstractCameraUpdateMessage abstractCameraUpdateMessage) throws RemoteException {
        m16281a(abstractCameraUpdateMessage, 250L, (AMap.CancelableCallback) null);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void animateCameraWithCallback(CameraUpdate cameraUpdate, AMap.CancelableCallback cancelableCallback) throws RemoteException {
        if (cameraUpdate != null) {
            animateCameraWithDurationAndCallback(cameraUpdate, 250L, cancelableCallback);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void animateCameraWithDurationAndCallback(CameraUpdate cameraUpdate, long j, AMap.CancelableCallback cancelableCallback) {
        if (cameraUpdate != null) {
            m16281a(cameraUpdate.getCameraUpdateFactoryDelegate(), j, cancelableCallback);
        }
    }

    /* renamed from: a */
    public void m16281a(AbstractCameraUpdateMessage abstractCameraUpdateMessage, long j, AMap.CancelableCallback cancelableCallback) {
        if (abstractCameraUpdateMessage != null && !this.f8388V && this.f8464f != null) {
            abstractCameraUpdateMessage.mCallback = cancelableCallback;
            abstractCameraUpdateMessage.mDuration = j;
            if (this.f8391Y || getMapHeight() == 0 || getMapWidth() == 0) {
                try {
                    mo13934a(abstractCameraUpdateMessage);
                    if (abstractCameraUpdateMessage.mCallback != null) {
                        abstractCameraUpdateMessage.mCallback.onFinish();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } else {
                try {
                    this.f8464f.interruptAnimation();
                    resetRenderTime();
                    m16260c(abstractCameraUpdateMessage);
                    this.f8464f.addMessage(abstractCameraUpdateMessage, true);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void stopAnimation() throws RemoteException {
        GLMapEngine gLMapEngine = this.f8464f;
        if (gLMapEngine != null) {
            gLMapEngine.interruptAnimation();
        }
        resetRenderTime();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public Polyline addPolyline(PolylineOptions polylineOptions) throws RemoteException {
        resetRenderTime();
        IPolylineDelegate a = this.f8385S.m13977a(polylineOptions);
        if (a != null) {
            return new Polyline(a);
        }
        return null;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public BuildingOverlay addBuildingOverlay() {
        try {
            IBuildingDelegate a = this.f8385S.m13989a();
            if (a != null) {
                return new BuildingOverlay(a);
            }
            return null;
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public GL3DModel addGLModel(GL3DModelOptions gL3DModelOptions) {
        return this.f8389W.m14020a(gL3DModelOptions);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public ParticleOverlay addParticleOverlay(ParticleOverlayOptions particleOverlayOptions) {
        try {
            IParticleLatyer a = this.f8385S.m13976a(particleOverlayOptions);
            if (a != null) {
                return new ParticleOverlay(a);
            }
            return null;
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public NavigateArrow addNavigateArrow(NavigateArrowOptions navigateArrowOptions) throws RemoteException {
        resetRenderTime();
        INavigateArrowDelegate a = this.f8385S.m13979a(navigateArrowOptions);
        if (a != null) {
            return new NavigateArrow(a);
        }
        return null;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public Polygon addPolygon(PolygonOptions polygonOptions) throws RemoteException {
        resetRenderTime();
        IPolygonDelegate a = this.f8385S.m13978a(polygonOptions);
        if (a != null) {
            return new Polygon(a);
        }
        return null;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public Circle addCircle(CircleOptions circleOptions) throws RemoteException {
        resetRenderTime();
        ICircleDelegate a = this.f8385S.m13982a(circleOptions);
        if (a != null) {
            return new Circle(a);
        }
        return null;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public Arc addArc(ArcOptions arcOptions) throws RemoteException {
        resetRenderTime();
        IArcDelegate a = this.f8385S.m13984a(arcOptions);
        if (a != null) {
            return new Arc(a);
        }
        return null;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public GroundOverlay addGroundOverlay(GroundOverlayOptions groundOverlayOptions) throws RemoteException {
        resetRenderTime();
        IGroundOverlayDelegate a = this.f8385S.m13981a(groundOverlayOptions);
        if (a != null) {
            return new GroundOverlay(a);
        }
        return null;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public MultiPointOverlay addMultiPointOverlay(MultiPointOverlayOptions multiPointOverlayOptions) throws RemoteException {
        resetRenderTime();
        IMultiPointOverlay a = this.f8418aY.m16198a(multiPointOverlayOptions);
        if (a != null) {
            return new MultiPointOverlay(a);
        }
        return null;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public Marker addMarker(MarkerOptions markerOptions) throws RemoteException {
        resetRenderTime();
        return this.f8446b.m13852a(markerOptions);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public Text addText(TextOptions textOptions) throws RemoteException {
        resetRenderTime();
        return this.f8446b.m13851a(textOptions);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public ArrayList<Marker> addMarkers(ArrayList<MarkerOptions> arrayList, boolean z) throws RemoteException {
        resetRenderTime();
        return this.f8446b.m13849a(arrayList, z);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public TileOverlay addTileOverlay(TileOverlayOptions tileOverlayOptions) throws RemoteException {
        return this.f8384R.m14800a(tileOverlayOptions);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void clear() throws RemoteException {
        try {
            clear(false);
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "AMapDelegateImp", "clear");
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0035 A[Catch: Throwable -> 0x0047, TryCatch #0 {Throwable -> 0x0047, blocks: (B:2:0x0000, B:5:0x000a, B:6:0x0017, B:8:0x001d, B:10:0x0035, B:11:0x003a, B:13:0x003e, B:14:0x0043), top: B:18:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003e A[Catch: Throwable -> 0x0047, TryCatch #0 {Throwable -> 0x0047, blocks: (B:2:0x0000, B:5:0x000a, B:6:0x0017, B:8:0x001d, B:10:0x0035, B:11:0x003a, B:13:0x003e, B:14:0x0043), top: B:18:0x0000 }] */
    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void clear(boolean r3) throws android.os.RemoteException {
        /*
            r2 = this;
            r2.mo13900i()     // Catch: Throwable -> 0x0047
            com.amap.api.a.a.cq r0 = r2.f8421ab     // Catch: Throwable -> 0x0047
            r1 = 0
            if (r0 == 0) goto L_0x001c
            if (r3 == 0) goto L_0x0017
            com.amap.api.a.a.cq r3 = r2.f8421ab     // Catch: Throwable -> 0x0047
            java.lang.String r1 = r3.m15854c()     // Catch: Throwable -> 0x0047
            com.amap.api.a.a.cq r3 = r2.f8421ab     // Catch: Throwable -> 0x0047
            java.lang.String r3 = r3.m15851d()     // Catch: Throwable -> 0x0047
            goto L_0x001d
        L_0x0017:
            com.amap.api.a.a.cq r3 = r2.f8421ab     // Catch: Throwable -> 0x0047
            r3.m15849e()     // Catch: Throwable -> 0x0047
        L_0x001c:
            r3 = r1
        L_0x001d:
            com.amap.api.a.a.lk r0 = r2.f8385S     // Catch: Throwable -> 0x0047
            r0.m13971b(r3)     // Catch: Throwable -> 0x0047
            com.amap.api.a.a.h r3 = r2.f8384R     // Catch: Throwable -> 0x0047
            r3.m14794c()     // Catch: Throwable -> 0x0047
            com.amap.api.a.a.ls r3 = r2.f8446b     // Catch: Throwable -> 0x0047
            r3.m13850a(r1)     // Catch: Throwable -> 0x0047
            com.amap.api.a.a.lh r3 = r2.f8389W     // Catch: Throwable -> 0x0047
            r3.m14018b()     // Catch: Throwable -> 0x0047
            com.amap.api.a.a.fa r3 = r2.f8383Q     // Catch: Throwable -> 0x0047
            if (r3 == 0) goto L_0x003a
            com.amap.api.a.a.fa r3 = r2.f8383Q     // Catch: Throwable -> 0x0047
            r3.m15211m()     // Catch: Throwable -> 0x0047
        L_0x003a:
            com.amap.api.a.a.ae r3 = r2.f8418aY     // Catch: Throwable -> 0x0047
            if (r3 == 0) goto L_0x0043
            com.amap.api.a.a.ae r3 = r2.f8418aY     // Catch: Throwable -> 0x0047
            r3.m16193c()     // Catch: Throwable -> 0x0047
        L_0x0043:
            r2.resetRenderTime()     // Catch: Throwable -> 0x0047
            goto L_0x0052
        L_0x0047:
            r3 = move-exception
            java.lang.String r0 = "AMapDelegateImp"
            java.lang.String r1 = "clear"
            com.amap.api.p213a.p214a.SDKLogHandler.m14807c(r3, r0, r1)
            r3.printStackTrace()
        L_0x0052:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.AMapDelegateImp.clear(boolean):void");
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public int getMapType() throws RemoteException {
        return this.f8433an;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMapType(int i) throws RemoteException {
        MapConfig mapConfig;
        if (i != this.f8433an || ((mapConfig = this.f8461c) != null && mapConfig.isCustomStyleEnable())) {
            AMapMessageHandler efVar = this.f8396aC;
            if (efVar != null) {
                efVar.m15472a(new MsgCell(1, Integer.valueOf(i)));
            }
            this.f8433an = i;
        }
    }

    /* renamed from: t */
    public void m16229t(int i) {
        int i2;
        int i3;
        int i4;
        this.f8433an = i;
        if (i == 1) {
            i4 = 0;
            i3 = 0;
            i2 = 0;
        } else if (i == 2) {
            i4 = 1;
            i3 = 0;
            i2 = 0;
        } else if (i == 3) {
            i4 = 0;
            i3 = 1;
            i2 = 4;
        } else if (i == 4) {
            i4 = 0;
            i3 = 0;
            i2 = 4;
        } else if (i == 5) {
            i4 = 2;
            i3 = 0;
            i2 = 5;
        } else {
            try {
                this.f8433an = 1;
                i4 = 0;
                i3 = 0;
                i2 = 0;
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "AMapDelegateImp", "setMaptype");
                th.printStackTrace();
                return;
            }
        }
        this.f8461c.setMapStyleMode(i4);
        this.f8461c.setMapStyleTime(i3);
        this.f8461c.setMapStyleState(i2);
        if (this.f8461c.isCustomStyleEnable()) {
            m16300a(1, i4, i3, i2, true, false, (StyleItem[]) null);
            this.f8461c.setCustomStyleEnable(false);
            this.f8380N.setLogoEnable(true);
        } else {
            if (this.f8461c.getMapLanguage().equals(AMap.ENGLISH)) {
                setMapLanguage("zh_cn");
            }
            m16273b(1, i4, i3, i2);
        }
        resetRenderTime();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public boolean isTrafficEnabled() throws RemoteException {
        return this.f8461c.isTrafficEnabled();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setTrafficEnabled(final boolean z) throws RemoteException {
        if (!this.f8407aN || this.f8388V) {
            AbstractRunnableC1979a aVar = this.f8419aZ;
            aVar.f8545c = z;
            aVar.f8544b = true;
            aVar.f8549g = 1;
            return;
        }
        queueEvent(new Runnable() { // from class: com.amap.api.a.a.ab.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (AMapDelegateImp.this.f8461c.isTrafficEnabled() != z) {
                        AMapDelegateImp.this.f8461c.setTrafficEnabled(z);
                        AMapDelegateImp.this.f8397aD.setTrafficMode(z);
                        boolean z2 = z;
                        AMapDelegateImp.this.f8464f.setTrafficEnable(1, z);
                        AMapDelegateImp.this.resetRenderTime();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public boolean isIndoorEnabled() throws RemoteException {
        return this.f8461c.isIndoorEnable();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setIndoorEnabled(final boolean z) throws RemoteException {
        if (!this.f8407aN || this.f8388V) {
            AbstractRunnableC1979a aVar = this.f8453bg;
            aVar.f8545c = z;
            aVar.f8544b = true;
            aVar.f8549g = 1;
            return;
        }
        this.f8461c.setIndoorEnable(z);
        resetRenderTime();
        if (z) {
            GLMapEngine gLMapEngine = this.f8464f;
            if (gLMapEngine != null) {
                gLMapEngine.setIndoorEnable(1, true);
            }
        } else {
            GLMapEngine gLMapEngine2 = this.f8464f;
            if (gLMapEngine2 != null) {
                gLMapEngine2.setIndoorEnable(1, false);
            }
            MapConfig mapConfig = this.f8461c;
            mapConfig.maxZoomLevel = mapConfig.isSetLimitZoomLevel() ? this.f8461c.getMaxZoomLevel() : 20.0f;
            if (this.f8380N.isZoomControlsEnabled()) {
                this.f8390X.invalidateZoomController(this.f8461c.getSZ());
            }
        }
        if (this.f8380N.isIndoorSwitchEnabled()) {
            this.f8467i.post(new Runnable() { // from class: com.amap.api.a.a.ab.10
                @Override // java.lang.Runnable
                public void run() {
                    if (z) {
                        AMapDelegateImp.this.mo13920b(true);
                    } else if (AMapDelegateImp.this.f8383Q != null && AMapDelegateImp.this.f8383Q.m15218g() != null) {
                        AMapDelegateImp.this.f8383Q.m15218g().m15278a(false);
                    }
                }
            });
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void set3DBuildingEnabled(boolean z) throws RemoteException {
        m16239p(1);
        m16295a(1, z);
        m16237q(1);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public boolean isMyLocationEnabled() throws RemoteException {
        return this.f8386T;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMyLocationEnabled(boolean z) throws RemoteException {
        if (!this.f8388V) {
            try {
                if (this.f8383Q != null) {
                    LocationView h = this.f8383Q.m15216h();
                    if (this.f8422ac == null) {
                        h.m15252a(false);
                    } else if (z) {
                        this.f8422ac.activate(this.f8372F);
                        h.m15252a(true);
                        if (this.f8421ab == null) {
                            this.f8421ab = new MyLocationOverlay(this, this.f8463e);
                        }
                    } else {
                        if (this.f8421ab != null) {
                            this.f8421ab.m15857b();
                            this.f8421ab = null;
                        }
                        this.f8422ac.deactivate();
                    }
                }
                if (!z) {
                    this.f8380N.setMyLocationButtonEnabled(z);
                }
                this.f8386T = z;
                resetRenderTime();
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "AMapDelegateImp", "setMyLocationEnabled");
                th.printStackTrace();
            }
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setLoadOfflineData(final boolean z) throws RemoteException {
        queueEvent(new Runnable() { // from class: com.amap.api.a.a.ab.11
            @Override // java.lang.Runnable
            public void run() {
                if (AMapDelegateImp.this.f8464f != null) {
                    AMapDelegateImp.this.f8464f.setOfflineDataEnable(1, z);
                }
            }
        });
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMyLocationStyle(MyLocationStyle myLocationStyle) throws RemoteException {
        if (!this.f8388V) {
            if (this.f8421ab == null) {
                this.f8421ab = new MyLocationOverlay(this, this.f8463e);
            }
            if (this.f8421ab != null) {
                long interval = myLocationStyle.getInterval();
                long j = (long) AidConstants.EVENT_REQUEST_STARTED;
                if (interval < j) {
                    myLocationStyle.interval(j);
                }
                LocationSource locationSource = this.f8422ac;
                if (locationSource != null && (locationSource instanceof AMapLocationSource)) {
                    ((AMapLocationSource) locationSource).m13716a(myLocationStyle.getInterval());
                    ((AMapLocationSource) this.f8422ac).m13717a(myLocationStyle.getMyLocationType());
                }
                this.f8421ab.m15859a(myLocationStyle);
            }
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMyLocationType(int i) throws RemoteException {
        MyLocationOverlay cqVar = this.f8421ab;
        if (cqVar != null && cqVar.m15866a() != null) {
            this.f8421ab.m15866a().myLocationType(i);
            setMyLocationStyle(this.f8421ab.m15866a());
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public List<Marker> getMapScreenMarkers() throws RemoteException {
        if (!C2044en.m15391b(getMapWidth(), getMapHeight())) {
            return new ArrayList();
        }
        return this.f8446b.m13839f();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMapTextEnable(final boolean z) throws RemoteException {
        if (!this.f8407aN || !this.f8408aO) {
            AbstractRunnableC1979a aVar = this.f8451be;
            aVar.f8545c = z;
            aVar.f8544b = true;
            aVar.f8549g = 1;
            return;
        }
        resetRenderTime();
        queueEvent(new Runnable() { // from class: com.amap.api.a.a.ab.13
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AMapDelegateImp.this.f8464f.setLabelEnable(1, z);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMyTrafficStyle(MyTrafficStyle myTrafficStyle) throws RemoteException {
        if (!this.f8388V) {
            this.f8434ao = myTrafficStyle;
            if (!this.f8407aN || !this.f8408aO || myTrafficStyle == null) {
                AbstractRunnableC1979a aVar = this.f8456bj;
                aVar.f8545c = false;
                aVar.f8544b = true;
                aVar.f8549g = 1;
                return;
            }
            resetRenderTime();
            queueEvent(new Runnable() { // from class: com.amap.api.a.a.ab.15
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AMapDelegateImp.this.f8464f.setTrafficStyle(1, AMapDelegateImp.this.f8434ao.getSmoothColor(), AMapDelegateImp.this.f8434ao.getSlowColor(), AMapDelegateImp.this.f8434ao.getCongestedColor(), AMapDelegateImp.this.f8434ao.getSeriousCongestedColor());
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public Location getMyLocation() throws RemoteException {
        if (this.f8422ac != null) {
            return this.f8372F.f9637a;
        }
        return null;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setLocationSource(LocationSource locationSource) throws RemoteException {
        try {
            if (!this.f8388V) {
                if (this.f8422ac != null && (this.f8422ac instanceof AMapLocationSource)) {
                    this.f8422ac.deactivate();
                }
                this.f8422ac = locationSource;
                if (locationSource != null) {
                    this.f8383Q.m15216h().m15252a(true);
                } else {
                    this.f8383Q.m15216h().m15252a(false);
                }
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "AMapDelegateImp", "setLocationSource");
            th.printStackTrace();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMyLocationRotateAngle(float f) throws RemoteException {
        MyLocationOverlay cqVar = this.f8421ab;
        if (cqVar != null) {
            cqVar.m15865a(f);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public UiSettings getAMapUiSettings() throws RemoteException {
        if (this.f8378L == null) {
            this.f8378L = new UiSettings(this.f8380N);
        }
        return this.f8378L;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public Projection getAMapProjection() throws RemoteException {
        return new Projection(this.f8379M);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnMapClickListener(AMap.OnMapClickListener onMapClickListener) throws RemoteException {
        this.f8483y = onMapClickListener;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnMapTouchListener(AMap.OnMapTouchListener onMapTouchListener) throws RemoteException {
        this.f8484z = onMapTouchListener;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnPOIClickListener(AMap.OnPOIClickListener onPOIClickListener) throws RemoteException {
        this.f8367A = onPOIClickListener;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnMapLongClickListener(AMap.OnMapLongClickListener onMapLongClickListener) throws RemoteException {
        this.f8368B = onMapLongClickListener;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnMarkerClickListener(AMap.OnMarkerClickListener onMarkerClickListener) throws RemoteException {
        this.f8478t = onMarkerClickListener;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnPolylineClickListener(AMap.OnPolylineClickListener onPolylineClickListener) throws RemoteException {
        this.f8479u = onPolylineClickListener;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnMarkerDragListener(AMap.OnMarkerDragListener onMarkerDragListener) throws RemoteException {
        this.f8480v = onMarkerDragListener;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnMaploadedListener(AMap.OnMapLoadedListener onMapLoadedListener) throws RemoteException {
        this.f8481w = onMapLoadedListener;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnCameraChangeListener(AMap.OnCameraChangeListener onCameraChangeListener) throws RemoteException {
        this.f8482x = onCameraChangeListener;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnInfoWindowClickListener(AMap.OnInfoWindowClickListener onInfoWindowClickListener) throws RemoteException {
        this.f8369C = onInfoWindowClickListener;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnIndoorBuildingActiveListener(AMap.OnIndoorBuildingActiveListener onIndoorBuildingActiveListener) throws RemoteException {
        this.f8370D = onIndoorBuildingActiveListener;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnMyLocationChangeListener(AMap.OnMyLocationChangeListener onMyLocationChangeListener) {
        this.f8371E = onMyLocationChangeListener;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setInfoWindowAdapter(AMap.InfoWindowAdapter infoWindowAdapter) throws RemoteException {
        InfoWindowDelegate yVar;
        if (!this.f8388V && (yVar = this.f8376J) != null) {
            yVar.m13735a(infoWindowAdapter);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setInfoWindowAdapter(AMap.CommonInfoWindowAdapter commonInfoWindowAdapter) throws RemoteException {
        InfoWindowDelegate yVar;
        if (!this.f8388V && (yVar = this.f8376J) != null) {
            yVar.m13736a(commonInfoWindowAdapter);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnMultiPointClickListener(AMap.OnMultiPointClickListener onMultiPointClickListener) {
        MultiPointOverlayManagerLayer aeVar = this.f8418aY;
        if (aeVar != null) {
            aeVar.m16199a(onMultiPointClickListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public String getMapContentApprovalNumber() {
        MapConfig mapConfig = this.f8461c;
        if (mapConfig == null || mapConfig.isCustomStyleEnable()) {
            return null;
        }
        String a = PreferenceTools.m15482a(this.f8463e, "approval_number", "mc", "");
        return !TextUtils.isEmpty(a) ? a : "GS（2017）3426号 | GS（2017）2550号";
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public String getSatelliteImageApprovalNumber() {
        String a = PreferenceTools.m15482a(this.f8463e, "approval_number", "si", "");
        return !TextUtils.isEmpty(a) ? a : "GS（2018）984号";
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMapLanguage(String str) {
        MapConfig mapConfig;
        if (!TextUtils.isEmpty(str) && (mapConfig = this.f8461c) != null && !mapConfig.isCustomStyleEnable() && !this.f8461c.getMapLanguage().equals(str)) {
            if (!str.equals(AMap.ENGLISH)) {
                this.f8461c.setMapLanguage("zh_cn");
                this.f8440au = 0;
            } else {
                if (this.f8433an != 1) {
                    try {
                        setMapType(1);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                this.f8461c.setMapLanguage(AMap.ENGLISH);
                this.f8440au = BaseConstants.ERR_SVR_SSO_VCODE;
            }
            try {
                m16284a(getCameraPosition());
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            this.f8384R.m14799a(this.f8461c.getMapLanguage());
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void getMapPrintScreen(AMap.onMapPrintScreenListener onmapprintscreenlistener) {
        this.f8373G = onmapprintscreenlistener;
        this.f8430ak = true;
        resetRenderTime();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void getMapScreenShot(AMap.OnMapScreenShotListener onMapScreenShotListener) {
        this.f8374H = onMapScreenShotListener;
        this.f8430ak = true;
        resetRenderTime();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public float getScalePerPixel() throws RemoteException {
        try {
            return ((float) ((((Math.cos((getCameraPosition().target.latitude * 3.141592653589793d) / 180.0d) * 2.0d) * 3.141592653589793d) * 6378137.0d) / (Math.pow(2.0d, mo13905g()) * 256.0d))) * mo13885t();
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "AMapDelegateImp", "getScalePerPixel");
            th.printStackTrace();
            return 0.0f;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setRunLowFrame(boolean z) {
        if (!z) {
            m16232s();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void removecache() throws RemoteException {
        removecache(null);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void removecache(AMap.OnCacheRemoveListener onCacheRemoveListener) throws RemoteException {
        if (this.f8467i != null && this.f8464f != null) {
            try {
                RunnableC1984d dVar = new RunnableC1984d(this.f8463e, onCacheRemoveListener);
                this.f8467i.removeCallbacks(dVar);
                this.f8467i.post(dVar);
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "AMapDelegateImp", "removecache");
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AMapDelegateImp.java */
    /* renamed from: com.amap.api.a.a.ab$d */
    /* loaded from: classes.dex */
    public class RunnableC1984d implements Runnable {

        /* renamed from: b */
        private Context f8557b;

        /* renamed from: c */
        private AMap.OnCacheRemoveListener f8558c;

        public RunnableC1984d(Context context, AMap.OnCacheRemoveListener onCacheRemoveListener) {
            this.f8557b = context;
            this.f8558c = onCacheRemoveListener;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
            if (com.amap.api.p213a.p214a.C2044en.m15375e(r2) != false) goto L_0x0046;
         */
        /* JADX WARN: Removed duplicated region for block: B:18:0x003e A[Catch: Throwable -> 0x0038, TRY_LEAVE, TryCatch #4 {Throwable -> 0x0038, blocks: (B:11:0x0028, B:18:0x003e), top: B:55:0x0028 }] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x004e A[Catch: Throwable -> 0x0069, TRY_LEAVE, TryCatch #3 {Throwable -> 0x0069, blocks: (B:3:0x0002, B:5:0x001b, B:21:0x0046, B:23:0x004e), top: B:48:0x0002 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0082 -> B:39:0x0085). Please submit an issue!!! */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r6 = this;
                r0 = 0
                r1 = 1
                android.content.Context r2 = r6.f8557b     // Catch: Throwable -> 0x0069
                android.content.Context r2 = r2.getApplicationContext()     // Catch: Throwable -> 0x0069
                java.lang.String r3 = com.amap.api.p213a.p214a.C2044en.m15379c(r2)     // Catch: Throwable -> 0x0069
                java.lang.String r4 = com.amap.api.p213a.p214a.C2044en.m15434a(r2)     // Catch: Throwable -> 0x0069
                java.io.File r5 = new java.io.File     // Catch: Throwable -> 0x0069
                r5.<init>(r3)     // Catch: Throwable -> 0x0069
                boolean r3 = r5.exists()     // Catch: Throwable -> 0x0069
                if (r3 == 0) goto L_0x0025
                boolean r3 = com.autonavi.amap.mapcore.FileUtil.deleteFile(r5)     // Catch: Throwable -> 0x0069
                if (r3 == 0) goto L_0x0023
                r3 = 1
                goto L_0x0026
            L_0x0023:
                r3 = 0
                goto L_0x0026
            L_0x0025:
                r3 = 1
            L_0x0026:
                if (r3 == 0) goto L_0x003b
                java.io.File r5 = new java.io.File     // Catch: Throwable -> 0x0038
                r5.<init>(r4)     // Catch: Throwable -> 0x0038
                boolean r3 = com.autonavi.amap.mapcore.FileUtil.deleteFile(r5)     // Catch: Throwable -> 0x0038
                if (r3 == 0) goto L_0x003b
                r3 = 1
                goto L_0x003c
            L_0x0035:
                r0 = move-exception
                r1 = r3
                goto L_0x0086
            L_0x0038:
                r2 = move-exception
                r1 = r3
                goto L_0x006a
            L_0x003b:
                r3 = 0
            L_0x003c:
                if (r3 == 0) goto L_0x0045
                boolean r2 = com.amap.api.p213a.p214a.C2044en.m15375e(r2)     // Catch: Throwable -> 0x0038
                if (r2 == 0) goto L_0x0045
                goto L_0x0046
            L_0x0045:
                r1 = 0
            L_0x0046:
                com.amap.api.a.a.ab r2 = com.amap.api.p213a.p214a.AMapDelegateImp.this     // Catch: Throwable -> 0x0069
                com.amap.api.a.a.h r2 = com.amap.api.p213a.p214a.AMapDelegateImp.m16248i(r2)     // Catch: Throwable -> 0x0069
                if (r2 == 0) goto L_0x0057
                com.amap.api.a.a.ab r2 = com.amap.api.p213a.p214a.AMapDelegateImp.this     // Catch: Throwable -> 0x0069
                com.amap.api.a.a.h r2 = com.amap.api.p213a.p214a.AMapDelegateImp.m16248i(r2)     // Catch: Throwable -> 0x0069
                r2.m14789h()     // Catch: Throwable -> 0x0069
            L_0x0057:
                com.amap.api.a.a.ab r0 = com.amap.api.p213a.p214a.AMapDelegateImp.this     // Catch: Throwable -> 0x0081
                com.autonavi.ae.gmap.GLMapEngine r0 = r0.f8464f     // Catch: Throwable -> 0x0081
                if (r0 == 0) goto L_0x0085
                com.amap.api.maps.AMap$OnCacheRemoveListener r0 = r6.f8558c     // Catch: Throwable -> 0x0081
                if (r0 == 0) goto L_0x0085
                com.amap.api.maps.AMap$OnCacheRemoveListener r0 = r6.f8558c     // Catch: Throwable -> 0x0081
                r0.onRemoveCacheFinish(r1)     // Catch: Throwable -> 0x0081
                goto L_0x0085
            L_0x0067:
                r0 = move-exception
                goto L_0x0086
            L_0x0069:
                r2 = move-exception
            L_0x006a:
                java.lang.String r3 = "AMapDelegateImp"
                java.lang.String r4 = "RemoveCacheRunnable"
                com.amap.api.p213a.p214a.SDKLogHandler.m14807c(r2, r3, r4)     // Catch: all -> 0x0067
                com.amap.api.a.a.ab r1 = com.amap.api.p213a.p214a.AMapDelegateImp.this     // Catch: Throwable -> 0x0081
                com.autonavi.ae.gmap.GLMapEngine r1 = r1.f8464f     // Catch: Throwable -> 0x0081
                if (r1 == 0) goto L_0x0085
                com.amap.api.maps.AMap$OnCacheRemoveListener r1 = r6.f8558c     // Catch: Throwable -> 0x0081
                if (r1 == 0) goto L_0x0085
                com.amap.api.maps.AMap$OnCacheRemoveListener r1 = r6.f8558c     // Catch: Throwable -> 0x0081
                r1.onRemoveCacheFinish(r0)     // Catch: Throwable -> 0x0081
                goto L_0x0085
            L_0x0081:
                r0 = move-exception
                r0.printStackTrace()
            L_0x0085:
                return
            L_0x0086:
                com.amap.api.a.a.ab r2 = com.amap.api.p213a.p214a.AMapDelegateImp.this     // Catch: Throwable -> 0x0096
                com.autonavi.ae.gmap.GLMapEngine r2 = r2.f8464f     // Catch: Throwable -> 0x0096
                if (r2 == 0) goto L_0x009a
                com.amap.api.maps.AMap$OnCacheRemoveListener r2 = r6.f8558c     // Catch: Throwable -> 0x0096
                if (r2 == 0) goto L_0x009a
                com.amap.api.maps.AMap$OnCacheRemoveListener r2 = r6.f8558c     // Catch: Throwable -> 0x0096
                r2.onRemoveCacheFinish(r1)     // Catch: Throwable -> 0x0096
                goto L_0x009a
            L_0x0096:
                r1 = move-exception
                r1.printStackTrace()
            L_0x009a:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.AMapDelegateImp.RunnableC1984d.run():void");
        }

        public boolean equals(Object obj) {
            return obj instanceof RunnableC1984d;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setCustomRenderer(CustomRenderer customRenderer) throws RemoteException {
        this.f8441av = customRenderer;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setCenterToPixel(int i, int i2) throws RemoteException {
        this.f8392Z = true;
        this.f8413aT = i;
        this.f8414aU = i2;
        if (this.f8408aO && this.f8407aN) {
            if (this.f8461c.getAnchorX() != this.f8413aT || this.f8461c.getAnchorY() != this.f8414aU) {
                this.f8461c.setAnchorX(this.f8413aT);
                this.f8461c.setAnchorY(this.f8414aU);
                queueEvent(new Runnable() { // from class: com.amap.api.a.a.ab.16
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AMapDelegateImp.this.f8461c.setAnchorX(Math.max(0, Math.min(AMapDelegateImp.this.f8413aT, AMapDelegateImp.this.f8465g)));
                            AMapDelegateImp.this.f8461c.setAnchorY(Math.max(0, Math.min(AMapDelegateImp.this.f8414aU, AMapDelegateImp.this.f8466h)));
                            AMapDelegateImp.this.f8464f.setProjectionCenter(1, AMapDelegateImp.this.f8461c.getAnchorX(), AMapDelegateImp.this.f8461c.getAnchorY());
                            AMapDelegateImp.this.f8439at = true;
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                });
            }
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMapTextZIndex(int i) throws RemoteException {
        this.f8440au = i;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public int getMapTextZIndex() throws RemoteException {
        return this.f8440au;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setRenderFps(int i) {
        try {
            this.f8444ay = Math.max(10, Math.min(i, 40));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setIndoorBuildingInfo(IndoorBuildingInfo indoorBuildingInfo) throws RemoteException {
        if (!this.f8388V && indoorBuildingInfo != null && indoorBuildingInfo.activeFloorName != null && indoorBuildingInfo.poiid != null) {
            this.f8462d = (IndoorBuilding) indoorBuildingInfo;
            resetRenderTime();
            queueEvent(new Runnable() { // from class: com.amap.api.a.a.ab.17
                @Override // java.lang.Runnable
                public void run() {
                    if (AMapDelegateImp.this.f8464f != null) {
                        AMapDelegateImp.this.f8464f.setIndoorBuildingToBeActive(1, AMapDelegateImp.this.f8462d.activeFloorName, AMapDelegateImp.this.f8462d.activeFloorIndex, AMapDelegateImp.this.f8462d.poiid);
                    }
                }
            });
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setAMapGestureListener(AMapGestureListener aMapGestureListener) {
        GlMapGestureDetector liVar = this.f8398aE;
        if (liVar != null) {
            this.f8375I = aMapGestureListener;
            liVar.m14011a(aMapGestureListener);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public float getZoomToSpanLevel(LatLng latLng, LatLng latLng2) {
        MapConfig mapConfig = getMapConfig();
        if (latLng == null || latLng2 == null || !this.f8407aN || this.f8388V) {
            return mapConfig.getSZ();
        }
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        builder.include(latLng);
        builder.include(latLng2);
        GLMapState gLMapState = new GLMapState(1, this.f8464f.getNativeInstance());
        Pair<Float, IPoint> a = C2044en.m15410a(mapConfig, 0, 0, 0, 0, builder.build(), getMapWidth(), getMapHeight());
        gLMapState.recycle();
        if (a != null) {
            return ((Float) a.first).floatValue();
        }
        return gLMapState.getMapZoomer();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public Pair<Float, LatLng> calculateZoomToSpanLevel(int i, int i2, int i3, int i4, LatLng latLng, LatLng latLng2) {
        if (latLng != null && latLng2 != null && i == i2 && i2 == i3 && i3 == i4 && latLng.latitude == latLng2.latitude && latLng.longitude == latLng2.longitude) {
            return new Pair<>(Float.valueOf(getMaxZoomLevel()), latLng);
        }
        MapConfig mapConfig = getMapConfig();
        if (latLng == null || latLng2 == null || !this.f8407aN || this.f8388V) {
            DPoint obtain = DPoint.obtain();
            GLMapState.geo2LonLat(mapConfig.getSX(), mapConfig.getSY(), obtain);
            Pair<Float, LatLng> pair = new Pair<>(Float.valueOf(mapConfig.getSZ()), new LatLng(obtain.f12348y, obtain.f12347x));
            obtain.recycle();
            return pair;
        }
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        builder.include(latLng);
        builder.include(latLng2);
        GLMapState gLMapState = new GLMapState(1, this.f8464f.getNativeInstance());
        Pair<Float, IPoint> a = C2044en.m15410a(mapConfig, i, i2, i3, i4, builder.build(), getMapWidth(), getMapHeight());
        gLMapState.recycle();
        if (a == null) {
            return null;
        }
        DPoint obtain2 = DPoint.obtain();
        GLMapState.geo2LonLat(((IPoint) a.second).x, ((IPoint) a.second).y, obtain2);
        Pair<Float, LatLng> pair2 = new Pair<>(a.first, new LatLng(obtain2.f12348y, obtain2.f12347x));
        obtain2.recycle();
        return pair2;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public InfoWindowAnimationManager getInfoWindowAnimationManager() {
        return new InfoWindowAnimationManager(this.f8377K);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMaskLayerParams(int i, int i2, int i3, int i4, final int i5, long j) {
        GLAlphaAnimation gLAlphaAnimation;
        try {
            if (this.f8442aw != null) {
                float f = i4 / 255.0f;
                if (i5 == -1) {
                    gLAlphaAnimation = new GLAlphaAnimation(f, 0.0f);
                    gLAlphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.amap.api.a.a.ab.18
                        @Override // com.amap.api.maps.model.animation.Animation.AnimationListener
                        public void onAnimationStart() {
                        }

                        @Override // com.amap.api.maps.model.animation.Animation.AnimationListener
                        public void onAnimationEnd() {
                            AMapDelegateImp.this.f8467i.post(new Runnable() { // from class: com.amap.api.a.a.ab.18.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    AMapDelegateImp.this.f8443ax = i5;
                                    if (AMapDelegateImp.this.f8383Q != null) {
                                        AMapDelegateImp.this.f8383Q.m15214j().setVisibility(0);
                                    }
                                }
                            });
                        }
                    });
                } else {
                    this.f8443ax = i5;
                    gLAlphaAnimation = new GLAlphaAnimation(0.0f, f);
                    if (f > 0.2f) {
                        if (this.f8383Q != null) {
                            this.f8383Q.m15214j().setVisibility(4);
                        }
                    } else if (this.f8383Q != null) {
                        this.f8383Q.m15214j().setVisibility(0);
                    }
                }
                gLAlphaAnimation.setInterpolator(new LinearInterpolator());
                gLAlphaAnimation.setDuration(j);
                this.f8442aw.m16017a(i, i2, i3, i4);
                this.f8442aw.m16016a(gLAlphaAnimation);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMaxZoomLevel(float f) {
        this.f8461c.setMaxZoomLevel(f);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMinZoomLevel(float f) {
        this.f8461c.setMinZoomLevel(f);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void resetMinMaxZoomPreference() {
        this.f8461c.resetMinMaxZoomPreference();
        try {
            if (this.f8380N.isZoomControlsEnabled() && this.f8461c.isNeedUpdateZoomControllerState()) {
                this.f8390X.invalidateZoomController(this.f8461c.getSZ());
            }
        } catch (RemoteException unused) {
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMapStatusLimits(LatLngBounds latLngBounds) {
        try {
            this.f8461c.setLimitLatLngBounds(latLngBounds);
            m16305F();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    private boolean m16283a(LatLngBounds latLngBounds) {
        return (latLngBounds == null || latLngBounds.northeast == null || latLngBounds.southwest == null) ? false : true;
    }

    /* renamed from: F */
    private void m16305F() {
        try {
            LatLngBounds limitLatLngBounds = this.f8461c.getLimitLatLngBounds();
            if (this.f8464f != null && m16283a(limitLatLngBounds)) {
                GLMapState gLMapState = new GLMapState(1, this.f8464f.getNativeInstance());
                IPoint obtain = IPoint.obtain();
                GLMapState.lonlat2Geo(limitLatLngBounds.northeast.longitude, limitLatLngBounds.northeast.latitude, obtain);
                IPoint obtain2 = IPoint.obtain();
                GLMapState.lonlat2Geo(limitLatLngBounds.southwest.longitude, limitLatLngBounds.southwest.latitude, obtain2);
                this.f8461c.setLimitIPoints(new IPoint[]{obtain, obtain2});
                gLMapState.recycle();
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f8461c.setLimitIPoints(null);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public Handler getMainHandler() {
        return this.f8467i;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void onChangeFinish() {
        Message obtainMessage = this.f8467i.obtainMessage();
        obtainMessage.what = 11;
        this.f8467i.sendMessage(obtainMessage);
    }

    /* renamed from: a */
    protected void m16278a(boolean z, CameraPosition cameraPosition) {
        MapConfig mapConfig = this.f8461c;
        if (mapConfig != null && mapConfig.getChangedCounter() != 0) {
            try {
                if (!this.f8404aK && this.f8464f.getAnimateionsCount() == 0 && this.f8464f.getStateMessageCount() == 0) {
                    this.f8461c.resetChangedCounter();
                    if (this.f8375I != null) {
                        this.f8375I.onMapStable();
                    }
                    if (this.f8482x != null && this.f8382P.isEnabled()) {
                        if (cameraPosition == null) {
                            cameraPosition = getCameraPosition();
                        }
                        this.f8482x.onCameraChangeFinish(cameraPosition);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setZoomScaleParam(float f) {
        this.f8401aH = f;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void onFling() {
        TileOverlayView hVar = this.f8384R;
        if (hVar != null) {
            hVar.m14795b(true);
        }
        this.f8429aj = true;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public int getMapWidth() {
        return this.f8465g;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public int getMapHeight() {
        return this.f8466h;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public float getCameraAngle() {
        return mo13887o(this.f8387U);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public float getSkyHeight() {
        return this.f8461c.getSkyHeight();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public boolean isMaploaded() {
        return this.f8420aa;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public MapConfig getMapConfig() {
        return this.f8461c;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public View getView() throws RemoteException {
        return this.f8383Q;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void onIndoorBuildingActivity(int i, byte[] bArr) {
        IndoorBuilding wVar;
        if (bArr != null) {
            try {
                wVar = new IndoorBuilding();
                byte b = bArr[0];
                wVar.f10917a = new String(bArr, 1, b, "utf-8");
                int i2 = 1 + b;
                int i3 = i2 + 1;
                byte b2 = bArr[i2];
                wVar.f10918b = new String(bArr, i3, b2, "utf-8");
                int i4 = i3 + b2;
                int i5 = i4 + 1;
                byte b3 = bArr[i4];
                wVar.activeFloorName = new String(bArr, i5, b3, "utf-8");
                int i6 = i5 + b3;
                wVar.activeFloorIndex = GLConvertUtil.getInt(bArr, i6);
                int i7 = i6 + 4;
                int i8 = i7 + 1;
                byte b4 = bArr[i7];
                wVar.poiid = new String(bArr, i8, b4, "utf-8");
                int i9 = i8 + b4;
                int i10 = i9 + 1;
                byte b5 = bArr[i9];
                wVar.f10924h = new String(bArr, i10, b5, "utf-8");
                int i11 = i10 + b5;
                wVar.f10919c = GLConvertUtil.getInt(bArr, i11);
                int i12 = i11 + 4;
                wVar.floor_indexs = new int[wVar.f10919c];
                wVar.floor_names = new String[wVar.f10919c];
                wVar.f10920d = new String[wVar.f10919c];
                for (int i13 = 0; i13 < wVar.f10919c; i13++) {
                    wVar.floor_indexs[i13] = GLConvertUtil.getInt(bArr, i12);
                    int i14 = i12 + 4;
                    int i15 = i14 + 1;
                    byte b6 = bArr[i14];
                    if (b6 > 0) {
                        wVar.floor_names[i13] = new String(bArr, i15, b6, "utf-8");
                        i15 += b6;
                    }
                    i12 = i15 + 1;
                    byte b7 = bArr[i15];
                    if (b7 > 0) {
                        wVar.f10920d[i13] = new String(bArr, i12, b7, "utf-8");
                        i12 += b7;
                    }
                }
                wVar.f10921e = GLConvertUtil.getInt(bArr, i12);
                int i16 = i12 + 4;
                if (wVar.f10921e > 0) {
                    wVar.f10922f = new int[wVar.f10921e];
                    for (int i17 = 0; i17 < wVar.f10921e; i17++) {
                        wVar.f10922f[i17] = GLConvertUtil.getInt(bArr, i16);
                        i16 += 4;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        } else {
            wVar = null;
        }
        this.f8459bm = wVar;
        m16280a(new Runnable() { // from class: com.amap.api.a.a.ab.19
            @Override // java.lang.Runnable
            public void run() {
                if (AMapDelegateImp.this.f8415aV != null) {
                    AMapDelegateImp.this.f8415aV.m16216a(AMapDelegateImp.this.f8459bm);
                }
            }
        });
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void destroy() {
        this.f8388V = true;
        try {
            if (this.f8396aC != null) {
                this.f8396aC.m15473a();
            }
            if (this.f8418aY != null) {
                this.f8418aY.m16194b();
            }
            if (this.f8422ac != null) {
                this.f8422ac.deactivate();
            }
            this.f8422ac = null;
            this.f8415aV = null;
            if (this.f8397aD != null) {
                this.f8397aD.renderPause();
            }
            if (this.f8417aX != null) {
                this.f8417aX.m13957d();
            }
            if (this.f8398aE != null) {
                this.f8398aE.m14011a((AMapGestureListener) null);
                this.f8398aE.m14010b();
                this.f8398aE = null;
            }
            if (this.f8385S != null) {
                this.f8385S.m13968d();
            }
            if (this.f8446b != null) {
                this.f8446b.m13835j();
            }
            if (this.f8384R != null) {
                this.f8384R.m14791f();
            }
            m16312A();
            if (this.f8435ap != null) {
                this.f8435ap.interrupt();
                this.f8435ap = null;
            }
            if (this.f8436aq != null) {
                this.f8436aq.interrupt();
                this.f8436aq = null;
            }
            if (this.f8394aA != null) {
                this.f8394aA.m15648a();
                this.f8394aA = null;
            }
            if (this.f8395aB != null) {
                this.f8395aB.m15640a((CustomStyleTextureTask.AbstractC2020a) null);
                this.f8395aB.m15642a();
                this.f8395aB = null;
            }
            InfoCollectUtils.m15533b();
            if (this.f8464f != null) {
                this.f8464f.setMapListener(null);
                this.f8464f.releaseNetworkState();
                queueEvent(new Runnable() { // from class: com.amap.api.a.a.ab.20
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (AMapDelegateImp.this.f8417aX != null) {
                                AMapDelegateImp.this.f8417aX.m13958c();
                            }
                            if (AMapDelegateImp.this.f8416aW != null) {
                                AMapDelegateImp.this.f8416aW.m15673b();
                                AMapDelegateImp.this.f8416aW = null;
                            }
                            if (AMapDelegateImp.this.f8464f != null) {
                                AMapDelegateImp.this.f8464f.destroyAMapEngine();
                                AMapDelegateImp.this.f8464f = null;
                            }
                            AMapDelegateImp.this.f8389W.m14016d();
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                });
                int i = 0;
                while (this.f8464f != null) {
                    i++;
                    if (i >= 20) {
                        break;
                    }
                    try {
                        Thread.sleep(50L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
            if (this.f8389W != null) {
                this.f8389W.m14017c();
            }
            if (this.f8376J != null) {
                this.f8376J.m13731b();
            }
            if (this.f8382P != null) {
                try {
                    this.f8382P.mo13876b();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (this.f8383Q != null) {
                this.f8383Q.m15212l();
                this.f8383Q = null;
            }
            if (this.f8421ab != null) {
                this.f8421ab.m15857b();
                this.f8421ab = null;
            }
            this.f8422ac = null;
            m16304G();
            this.f8434ao = null;
            SDKLogHandler.m14811b();
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "AMapDelegateImp", "destroy");
            th.printStackTrace();
        }
    }

    /* renamed from: G */
    private void m16304G() {
        this.f8371E = null;
        this.f8478t = null;
        this.f8479u = null;
        this.f8480v = null;
        this.f8481w = null;
        this.f8482x = null;
        this.f8483y = null;
        this.f8484z = null;
        this.f8367A = null;
        this.f8368B = null;
        this.f8369C = null;
        this.f8370D = null;
        this.f8372F = null;
        this.f8373G = null;
        this.f8374H = null;
    }

    /* compiled from: AMapDelegateImp.java */
    /* renamed from: com.amap.api.a.a.ab$c */
    /* loaded from: classes.dex */
    private class C1983c implements IndoorFloorSwitchView.AbstractC2061a {
        private C1983c() {
        }

        @Override // com.amap.api.p213a.p214a.IndoorFloorSwitchView.AbstractC2061a
        /* renamed from: a */
        public void mo15254a(int i) {
            if (AMapDelegateImp.this.f8462d != null) {
                AMapDelegateImp.this.f8462d.activeFloorIndex = AMapDelegateImp.this.f8462d.floor_indexs[i];
                AMapDelegateImp.this.f8462d.activeFloorName = AMapDelegateImp.this.f8462d.floor_names[i];
                try {
                    AMapDelegateImp.this.setIndoorBuildingInfo(AMapDelegateImp.this.f8462d);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* compiled from: AMapDelegateImp.java */
    /* renamed from: com.amap.api.a.a.ab$b */
    /* loaded from: classes.dex */
    class C1980b {
        C1980b() {
        }

        /* renamed from: a */
        public void m16216a(IndoorBuilding wVar) {
            if (AMapDelegateImp.this.f8461c != null && AMapDelegateImp.this.f8461c.isIndoorEnable()) {
                final IndoorFloorSwitchView g = AMapDelegateImp.this.f8383Q.m15218g();
                float f = 20.0f;
                if (wVar == null) {
                    try {
                        if (AMapDelegateImp.this.f8370D != null) {
                            AMapDelegateImp.this.f8370D.OnIndoorBuilding(wVar);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    if (AMapDelegateImp.this.f8462d != null) {
                        AMapDelegateImp.this.f8462d.f10923g = null;
                    }
                    if (g.m15270d()) {
                        AMapDelegateImp.this.f8467i.post(new Runnable() { // from class: com.amap.api.a.a.ab.b.1
                            @Override // java.lang.Runnable
                            public void run() {
                                g.m15278a(false);
                            }
                        });
                    }
                    AMapDelegateImp.this.f8461c.maxZoomLevel = AMapDelegateImp.this.f8461c.isSetLimitZoomLevel() ? AMapDelegateImp.this.f8461c.getMaxZoomLevel() : 20.0f;
                    try {
                        if (AMapDelegateImp.this.f8380N.isZoomControlsEnabled()) {
                            AMapDelegateImp.this.f8390X.invalidateZoomController(AMapDelegateImp.this.f8461c.getSZ());
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
                if (wVar == null || AMapDelegateImp.this.f8462d == null || !AMapDelegateImp.this.f8462d.poiid.equals(wVar.poiid) || !g.m15270d()) {
                    if (wVar != null && (AMapDelegateImp.this.f8462d == null || !AMapDelegateImp.this.f8462d.poiid.equals(wVar.poiid) || AMapDelegateImp.this.f8462d.f10923g == null)) {
                        AMapDelegateImp abVar = AMapDelegateImp.this;
                        abVar.f8462d = wVar;
                        if (abVar.f8461c != null) {
                            AMapDelegateImp.this.f8462d.f10923g = AMapDelegateImp.this.f8461c.getMapGeoCenter();
                        }
                    }
                    try {
                        if (AMapDelegateImp.this.f8370D != null) {
                            AMapDelegateImp.this.f8370D.OnIndoorBuilding(wVar);
                        }
                        MapConfig mapConfig = AMapDelegateImp.this.f8461c;
                        if (AMapDelegateImp.this.f8461c.isSetLimitZoomLevel()) {
                            f = AMapDelegateImp.this.f8461c.getMaxZoomLevel();
                        }
                        mapConfig.maxZoomLevel = f;
                        if (AMapDelegateImp.this.f8380N.isZoomControlsEnabled()) {
                            AMapDelegateImp.this.f8390X.invalidateZoomController(AMapDelegateImp.this.f8461c.getSZ());
                        }
                        if (AMapDelegateImp.this.f8380N.isIndoorSwitchEnabled()) {
                            if (!g.m15270d()) {
                                AMapDelegateImp.this.f8380N.setIndoorSwitchEnabled(true);
                            }
                            AMapDelegateImp.this.f8467i.post(new Runnable() { // from class: com.amap.api.a.a.ab.b.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        g.m15277a(AMapDelegateImp.this.f8462d.floor_names);
                                        g.m15279a(AMapDelegateImp.this.f8462d.activeFloorName);
                                        if (!g.m15270d()) {
                                            g.m15278a(true);
                                        }
                                    } catch (Throwable th3) {
                                        th3.printStackTrace();
                                    }
                                }
                            });
                        } else if (!AMapDelegateImp.this.f8380N.isIndoorSwitchEnabled() && g.m15270d()) {
                            AMapDelegateImp.this.f8380N.setIndoorSwitchEnabled(false);
                        }
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                    }
                }
            }
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMapListener
    public void beforeDrawLabel(int i, GLMapState gLMapState) {
        m16240p();
        GLMapEngine gLMapEngine = this.f8464f;
        if (gLMapEngine != null) {
            gLMapEngine.pushRendererState();
        }
        this.f8385S.m13973a(true, this.f8440au);
        GLMapEngine gLMapEngine2 = this.f8464f;
        if (gLMapEngine2 != null) {
            gLMapEngine2.popRendererState();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMapListener
    public void afterDrawLabel(int i, GLMapState gLMapState) {
        m16240p();
        GLMapEngine gLMapEngine = this.f8464f;
        if (gLMapEngine != null) {
            gLMapEngine.pushRendererState();
        }
        this.f8384R.m14797b();
        this.f8385S.m13973a(false, this.f8440au);
        MultiPointOverlayManagerLayer aeVar = this.f8418aY;
        if (aeVar != null) {
            aeVar.m16196a(this.f8461c, getViewMatrix(), getProjectionMatrix());
        }
        MapOverlayImageView lsVar = this.f8446b;
        if (lsVar != null) {
            lsVar.m13848b();
        }
        Gl3dModelManager lhVar = this.f8389W;
        if (lhVar != null) {
            lhVar.m14022a();
        }
        PopupOverlay cvVar = this.f8377K;
        if (cvVar != null) {
            cvVar.m15756b(getMapWidth(), getMapHeight());
        }
        GLMapEngine gLMapEngine2 = this.f8464f;
        if (gLMapEngine2 != null) {
            gLMapEngine2.popRendererState();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMapListener
    public void afterDrawFrame(int i, GLMapState gLMapState) {
        float mapZoomer = gLMapState.getMapZoomer();
        GLMapEngine gLMapEngine = this.f8464f;
        if (!(gLMapEngine != null && (gLMapEngine.isInMapAction(i) || this.f8464f.isInMapAnimation(i)))) {
            int i2 = this.f8444ay;
            if (i2 != -1) {
                this.f8397aD.setRenderFps(i2);
            } else {
                this.f8397aD.setRenderFps(15.0f);
            }
            if (this.f8406aM == 1) {
                this.f8406aM = 0;
            }
            if (this.f8400aG != mapZoomer) {
                this.f8400aG = mapZoomer;
            }
        }
        if (!this.f8410aQ) {
            this.f8410aQ = true;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMapListener
    public void afterAnimation() {
        mo13897j();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public long createGLOverlay(int i) {
        GLMapEngine gLMapEngine = this.f8464f;
        if (gLMapEngine != null) {
            return gLMapEngine.createOverlay(1, i);
        }
        return 0L;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public long getGlOverlayMgrPtr() {
        GLMapEngine gLMapEngine = this.f8464f;
        if (gLMapEngine != null) {
            return gLMapEngine.getGlOverlayMgrPtr(1);
        }
        return 0L;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public CrossOverlay addCrossVector(CrossOverlayOptions crossOverlayOptions) {
        if (crossOverlayOptions == null || crossOverlayOptions.getRes() == null) {
            return null;
        }
        CrossVectorOverlay crossVectorOverlay = new CrossVectorOverlay(1, mo13883v(), this);
        if (crossOverlayOptions != null) {
            crossVectorOverlay.setAttribute(crossOverlayOptions.getAttribute());
        }
        GLMapEngine gLMapEngine = this.f8464f;
        if (gLMapEngine != null) {
            gLMapEngine.getOverlayBundle(1).addOverlay(crossVectorOverlay);
            crossVectorOverlay.resumeMarker(crossOverlayOptions.getRes());
        }
        return new CrossOverlay(crossOverlayOptions, crossVectorOverlay);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void addOverlayTexture(int i, GLTextureProperty gLTextureProperty) {
        GLOverlayBundle overlayBundle;
        GLMapEngine gLMapEngine = this.f8464f;
        if (gLMapEngine != null && (overlayBundle = gLMapEngine.getOverlayBundle(i)) != null && gLTextureProperty != null && gLTextureProperty.mBitmap != null) {
            this.f8464f.addOverlayTexture(i, gLTextureProperty);
            overlayBundle.addOverlayTextureItem(gLTextureProperty.mId, gLTextureProperty.mAnchor, gLTextureProperty.mXRatio, gLTextureProperty.mYRatio, gLTextureProperty.mBitmap.getWidth(), gLTextureProperty.mBitmap.getHeight());
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setCustomMapStylePath(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.f8461c.getCustomStylePath())) {
            this.f8461c.setCustomStylePath(str);
            this.f8381O = true;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setCustomMapStyleID(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.f8461c.getCustomStyleID())) {
            this.f8461c.setCustomStyleID(str);
            this.f8381O = true;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setCustomTextureResourcePath(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f8461c.setCustomTextureResourcePath(str);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public MyLocationStyle getMyLocationStyle() throws RemoteException {
        MyLocationOverlay cqVar = this.f8421ab;
        if (cqVar != null) {
            return cqVar.m15866a();
        }
        return null;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public void mo13929a(boolean z, boolean z2) {
        if (!this.f8407aN || this.f8388V) {
            AbstractRunnableC1979a aVar = this.f8449bc;
            aVar.f8544b = true;
            aVar.f8545c = z;
            return;
        }
        boolean z3 = z2 ? z2 : false;
        if (!TextUtils.isEmpty(this.f8461c.getCustomStylePath()) || !TextUtils.isEmpty(this.f8461c.getCustomStyleID())) {
            if (z) {
                try {
                    if (this.f8461c.isProFunctionAuthEnable() && !TextUtils.isEmpty(this.f8461c.getCustomStyleID()) && this.f8394aA != null) {
                        this.f8394aA.m15647a(this.f8461c.getCustomStyleID());
                        this.f8394aA.m15646b();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                    return;
                }
            }
            if (z2 || this.f8381O || (this.f8461c.isCustomStyleEnable() ^ z)) {
                m16277a(z, (byte[]) null, z3);
            }
            this.f8381O = false;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMapCustomEnable(boolean z) {
        if (z) {
            m16306E();
        }
        mo13929a(z, false);
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public void mo13928a(boolean z, byte[] bArr) {
        m16277a(z, bArr, false);
    }

    /* renamed from: a */
    public void m16277a(boolean z, byte[] bArr, boolean z2) {
        StyleParserResult dkVar;
        this.f8461c.setCustomStyleEnable(z);
        if (this.f8461c.isHideLogoEnable()) {
            this.f8380N.setLogoEnable(!z);
        }
        boolean z3 = false;
        if (z) {
            m16264c(1, true);
            StyleParser djVar = new StyleParser(this.f8463e);
            MyTrafficStyle myTrafficStyle = this.f8434ao;
            if (!(myTrafficStyle == null || myTrafficStyle.getTrafficRoadBackgroundColor() == -1)) {
                djVar.m15622a(this.f8434ao.getTrafficRoadBackgroundColor());
            }
            if (this.f8461c.isProFunctionAuthEnable() && !TextUtils.isEmpty(this.f8461c.getCustomTextureResourcePath())) {
                z3 = true;
            }
            StyleItem[] styleItemArr = null;
            if (bArr != null) {
                dkVar = djVar.m15606a(bArr, z3);
                if (!(dkVar == null || (styleItemArr = dkVar.m15599c()) == null)) {
                    this.f8461c.setUseProFunction(true);
                }
            } else {
                dkVar = null;
            }
            if (styleItemArr == null && (dkVar = djVar.m15615a(this.f8461c.getCustomStylePath(), z3)) != null) {
                styleItemArr = dkVar.m15599c();
            }
            if (djVar.m15623a() != 0) {
                this.f8461c.setCustomBackgroundColor(djVar.m15623a());
            }
            if (dkVar == null || dkVar.m15598d() == null) {
                m16276a(styleItemArr, z2);
            } else if (this.f8395aB != null) {
                this.f8395aB.m15638a((String) dkVar.m15598d());
                this.f8395aB.m15639a(dkVar);
                this.f8395aB.m15636b();
            }
        } else {
            m16264c(1, false);
            m16300a(1, this.f8461c.getMapStyleMode(), this.f8461c.getMapStyleTime(), this.f8461c.getMapStyleState(), true, false, (StyleItem[]) null);
        }
    }

    @Override // com.amap.api.p213a.p214a.CustomStyleTextureTask.AbstractC2020a
    /* renamed from: a */
    public void mo15635a(String str, StyleParserResult dkVar) {
        setCustomTextureResourcePath(str);
        if (this.f8461c.isCustomStyleEnable() && dkVar != null) {
            m16276a(dkVar.m15599c(), false);
        }
    }

    /* renamed from: a */
    protected void m16276a(StyleItem[] styleItemArr, boolean z) {
        if (z || (styleItemArr != null && styleItemArr.length > 0)) {
            m16300a(1, 0, 0, 0, true, true, styleItemArr);
            StatisticsUtil.m15453a(this.f8463e, true);
            return;
        }
        StatisticsUtil.m15453a(this.f8463e, false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void removeGLOverlay(BaseMapOverlay baseMapOverlay) {
        GLMapEngine gLMapEngine = this.f8464f;
        if (gLMapEngine != null) {
            gLMapEngine.getOverlayBundle(1).removeOverlay(baseMapOverlay);
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: w */
    public float[] mo13881w() {
        MapConfig mapConfig = this.f8461c;
        if (mapConfig != null) {
            return mapConfig.getMvpMatrix();
        }
        return this.f8471m;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: d */
    public String mo13912d(String str) {
        GlOverlayLayer lkVar = this.f8385S;
        if (lkVar != null) {
            return lkVar.m13975a(str);
        }
        return null;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: h */
    public void mo13901h(boolean z) {
        if (!this.f8388V) {
            this.f8383Q.m15219f(z);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public float[] getViewMatrix() {
        MapConfig mapConfig = this.f8461c;
        if (mapConfig != null) {
            return mapConfig.getViewMatrix();
        }
        return this.f8472n;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public float[] getProjectionMatrix() {
        MapConfig mapConfig = this.f8461c;
        if (mapConfig != null) {
            return mapConfig.getProjectionMatrix();
        }
        return this.f8473o;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void changeSurface(GL10 gl10, int i, int i2) {
        try {
            m16297a(1, gl10, i, i2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void createSurface(GL10 gl10, EGLConfig eGLConfig) {
        try {
            m16296a(1, gl10, eGLConfig);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void renderSurface(GL10 gl10) {
        drawFrame(gl10);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public boolean canStopMapRender() {
        GLMapEngine gLMapEngine = this.f8464f;
        if (gLMapEngine != null) {
            gLMapEngine.canStopMapRender(1);
        }
        return true;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void getLatLngRect(DPoint[] dPointArr) {
        try {
            Rectangle geoRectangle = this.f8461c.getGeoRectangle();
            if (geoRectangle != null) {
                IPoint[] clipRect = geoRectangle.getClipRect();
                for (int i = 0; i < 4; i++) {
                    GLMapState.geo2LonLat(clipRect[i].x, clipRect[i].y, dPointArr[i]);
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void checkMapState(GLMapState gLMapState) {
        IPoint[] iPointArr;
        MapConfig mapConfig = this.f8461c;
        if (mapConfig != null && !this.f8388V) {
            LatLngBounds limitLatLngBounds = mapConfig.getLimitLatLngBounds();
            try {
                if (limitLatLngBounds != null) {
                    IPoint[] limitIPoints = this.f8461c.getLimitIPoints();
                    if (limitIPoints == null) {
                        IPoint obtain = IPoint.obtain();
                        GLMapState.lonlat2Geo(limitLatLngBounds.northeast.longitude, limitLatLngBounds.northeast.latitude, obtain);
                        IPoint obtain2 = IPoint.obtain();
                        GLMapState.lonlat2Geo(limitLatLngBounds.southwest.longitude, limitLatLngBounds.southwest.latitude, obtain2);
                        iPointArr = new IPoint[]{obtain, obtain2};
                        this.f8461c.setLimitIPoints(iPointArr);
                    } else {
                        iPointArr = limitIPoints;
                    }
                    float b = C2044en.m15385b(this.f8461c, iPointArr[0].x, iPointArr[0].y, iPointArr[1].x, iPointArr[1].y, getMapWidth(), getMapHeight());
                    float mapZoomer = gLMapState.getMapZoomer();
                    if (this.f8461c.isSetLimitZoomLevel()) {
                        float maxZoomLevel = this.f8461c.getMaxZoomLevel();
                        float minZoomLevel = this.f8461c.getMinZoomLevel();
                        if (b < maxZoomLevel && b > minZoomLevel) {
                            b = Math.max(b, Math.min(mapZoomer, maxZoomLevel));
                        }
                    } else if (b <= 0.0f || mapZoomer >= b) {
                        b = mapZoomer;
                    }
                    gLMapState.setMapZoomer(b);
                    IPoint obtain3 = IPoint.obtain();
                    gLMapState.getMapGeoCenter(obtain3);
                    int i = obtain3.x;
                    int i2 = obtain3.y;
                    int[] a = C2044en.m15438a(iPointArr[0].x, iPointArr[0].y, iPointArr[1].x, iPointArr[1].y, this.f8461c, gLMapState, i, i2);
                    if (a != null && a.length == 2) {
                        i = a[0];
                        i2 = a[1];
                    }
                    gLMapState.setMapGeoCenter(i, i2);
                    obtain3.recycle();
                } else if (this.f8461c.isSetLimitZoomLevel()) {
                    gLMapState.setMapZoomer(Math.max(this.f8461c.getMinZoomLevel(), Math.min(gLMapState.getMapZoomer(), this.f8461c.getMaxZoomLevel())));
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setRenderMode(int i) {
        IGLSurfaceView lnVar = this.f8382P;
        if (lnVar != null) {
            lnVar.setRenderMode(i);
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: u */
    public GlShader mo13884u(int i) {
        GlShaderManager czVar = this.f8416aW;
        if (czVar == null) {
            return null;
        }
        return czVar.m15674a(i);
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: x */
    public GlShaderManager mo13880x() {
        return this.f8416aW;
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: b */
    public void mo13925b(int i, int i2) {
        MapConfig mapConfig = this.f8461c;
        if (mapConfig != null) {
            this.f8465g = i;
            this.f8466h = i2;
            mapConfig.setMapWidth(i);
            this.f8461c.setMapHeight(i2);
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: i */
    public void mo13898i(boolean z) {
        MapConfig mapConfig = this.f8461c;
        if (mapConfig != null) {
            mapConfig.setHideLogoEnble(z);
            if (this.f8461c.isCustomStyleEnable()) {
                this.f8380N.setLogoEnable(!z);
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: a */
    public void mo13931a(String str, boolean z, int i) {
        MapOverlayViewGroup faVar = this.f8383Q;
        if (faVar != null) {
            faVar.m15238a(str, z, i);
        }
        UiSettingsDelegateImp iVar = this.f8380N;
        if (iVar != null) {
            iVar.requestRefreshLogo();
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: y */
    public void mo13879y() {
        MapOverlayViewGroup faVar = this.f8383Q;
        if (faVar != null) {
            faVar.m15224e();
        }
    }

    @Override // com.amap.api.p213a.p214a.IAMapDelegate
    /* renamed from: v */
    public float mo13882v(int i) {
        GLMapState gLMapState = new GLMapState(1, this.f8464f.getNativeInstance());
        gLMapState.setMapZoomer(i);
        gLMapState.recalculate();
        float gLUnitWithWin = gLMapState.getGLUnitWithWin(1);
        gLMapState.recycle();
        return gLUnitWithWin;
    }
}
