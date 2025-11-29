package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import com.amap.api.maps.MapsInitializer;
import com.amap.api.maps.model.BasePointOverlay;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.GL3DModel;
import com.amap.api.maps.model.Marker;
import com.autonavi.amap.mapcore.FPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.MapConfig;
import com.autonavi.p231ae.gmap.GLMapState;
import com.autonavi.p231ae.gmap.listener.AMapWidgetListener;

/* renamed from: com.amap.api.a.a.fa */
/* loaded from: classes.dex */
public class MapOverlayViewGroup extends ViewGroup implements IInfoWindowAction {

    /* renamed from: a */
    InfoWindowDelegate f9545a;

    /* renamed from: b */
    private IAMapDelegate f9546b;

    /* renamed from: c */
    private Context f9547c;

    /* renamed from: d */
    private WaterMarkerView f9548d;

    /* renamed from: e */
    private LocationView f9549e;

    /* renamed from: f */
    private CompassView f9550f;

    /* renamed from: g */
    private ScaleView f9551g;

    /* renamed from: h */
    private BlankView f9552h;

    /* renamed from: i */
    private IndoorFloorSwitchView f9553i;

    /* renamed from: j */
    private ZoomControllerView f9554j;

    /* renamed from: k */
    private View f9555k;

    /* renamed from: l */
    private BaseOverlayImp f9556l;

    /* renamed from: m */
    private Drawable f9557m = null;

    /* renamed from: n */
    private boolean f9558n = true;

    /* renamed from: o */
    private View f9559o;

    /* renamed from: p */
    private boolean f9560p;

    /* renamed from: m */
    public void m15211m() {
    }

    public MapOverlayViewGroup(Context context, IAMapDelegate lmVar) {
        super(context);
        try {
            this.f9546b = lmVar;
            this.f9547c = context;
            setBackgroundColor(-1);
            m15248a(context);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m15248a(Context context) {
        this.f9548d = new WaterMarkerView(context, this.f9546b);
        this.f9551g = new ScaleView(context, this.f9546b);
        this.f9552h = new BlankView(context);
        this.f9553i = new IndoorFloorSwitchView(context);
        this.f9554j = new ZoomControllerView(context, this.f9546b);
        this.f9549e = new LocationView(context, this.f9546b);
        this.f9550f = new CompassView(context, this.f9546b);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        int i = 0;
        if (this.f9546b.mo13891m() != null) {
            addView(this.f9546b.mo13891m(), 0, layoutParams);
            i = 1;
        }
        addView(this.f9552h, i, layoutParams);
        addView(this.f9548d, layoutParams);
        addView(this.f9551g, layoutParams);
        addView(this.f9553i, new ViewGroup.LayoutParams(-2, -2));
        addView(this.f9554j, new C2068a(-2, -2, new FPoint(0.0f, 0.0f), 0, 0, 83));
        addView(this.f9549e, new C2068a(-2, -2, FPoint.obtain(0.0f, 0.0f), 0, 0, 83));
        addView(this.f9550f, new C2068a(-2, -2, FPoint.obtain(0.0f, 0.0f), 0, 0, 51));
        this.f9550f.setVisibility(8);
        this.f9546b.mo13935a(new AMapWidgetListener() { // from class: com.amap.api.a.a.fa.1
            @Override // com.autonavi.p231ae.gmap.listener.AMapWidgetListener
            public void setFrontViewVisibility(boolean z) {
            }

            @Override // com.autonavi.p231ae.gmap.listener.AMapWidgetListener
            public void invalidateScaleView() {
                if (MapOverlayViewGroup.this.f9551g != null) {
                    MapOverlayViewGroup.this.f9551g.post(new Runnable() { // from class: com.amap.api.a.a.fa.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            MapOverlayViewGroup.this.f9551g.m15205b();
                        }
                    });
                }
            }

            @Override // com.autonavi.p231ae.gmap.listener.AMapWidgetListener
            public void invalidateCompassView() {
                if (MapOverlayViewGroup.this.f9550f != null) {
                    MapOverlayViewGroup.this.f9550f.post(new Runnable() { // from class: com.amap.api.a.a.fa.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            MapOverlayViewGroup.this.f9550f.m15288b();
                        }
                    });
                }
            }

            @Override // com.autonavi.p231ae.gmap.listener.AMapWidgetListener
            public void invalidateZoomController(final float f) {
                if (MapOverlayViewGroup.this.f9554j != null) {
                    MapOverlayViewGroup.this.f9554j.post(new Runnable() { // from class: com.amap.api.a.a.fa.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            MapOverlayViewGroup.this.f9554j.m15184a(f);
                        }
                    });
                }
            }
        });
        try {
            if (!this.f9546b.mo13903h().isMyLocationButtonEnabled()) {
                this.f9549e.setVisibility(8);
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "AMapDelegateImpGLSurfaceView", "locationView gone");
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m15237a(boolean z) {
        if (this.f9553i != null && z && this.f9546b.mo13890n()) {
            this.f9553i.m15278a(true);
        }
    }

    /* renamed from: b */
    public void m15233b(boolean z) {
        ZoomControllerView fdVar = this.f9554j;
        if (fdVar != null) {
            fdVar.m15181a(z);
        }
    }

    /* renamed from: c */
    public void m15229c(boolean z) {
        LocationView ezVar = this.f9549e;
        if (ezVar != null) {
            if (z) {
                ezVar.setVisibility(0);
            } else {
                ezVar.setVisibility(8);
            }
        }
    }

    /* renamed from: d */
    public void m15225d(boolean z) {
        CompassView exVar = this.f9550f;
        if (exVar != null) {
            exVar.m15289a(z);
        }
    }

    /* renamed from: e */
    public void m15221e(boolean z) {
        ScaleView fbVar = this.f9551g;
        if (fbVar != null) {
            fbVar.m15206a(z);
        }
    }

    /* renamed from: f */
    public void m15219f(boolean z) {
        WaterMarkerView fcVar = this.f9548d;
        if (fcVar != null) {
            fcVar.setVisibility(z ? 0 : 8);
        }
    }

    /* renamed from: a */
    public void m15238a(String str, boolean z, int i) {
        if (this.f9548d != null && !TextUtils.isEmpty(str)) {
            this.f9548d.m15200a(str, i);
            this.f9548d.m15195b(z);
        }
    }

    /* renamed from: a */
    public void m15251a(float f) {
        ZoomControllerView fdVar = this.f9554j;
        if (fdVar != null) {
            fdVar.m15184a(f);
        }
    }

    /* renamed from: a */
    public void m15250a(int i) {
        ZoomControllerView fdVar = this.f9554j;
        if (fdVar != null) {
            fdVar.m15183a(i);
        }
    }

    /* renamed from: b */
    public void m15236b(int i) {
        WaterMarkerView fcVar = this.f9548d;
        if (fcVar != null) {
            fcVar.m15203a(i);
            this.f9548d.postInvalidate();
            m15210n();
        }
    }

    /* renamed from: n */
    private void m15210n() {
        ScaleView fbVar = this.f9551g;
        if (fbVar != null && fbVar.getVisibility() == 0) {
            this.f9551g.postInvalidate();
        }
    }

    /* renamed from: c */
    public void m15231c(int i) {
        WaterMarkerView fcVar = this.f9548d;
        if (fcVar != null) {
            fcVar.m15197b(i);
            m15210n();
        }
    }

    /* renamed from: d */
    public void m15227d(int i) {
        WaterMarkerView fcVar = this.f9548d;
        if (fcVar != null) {
            fcVar.m15193c(i);
            m15210n();
        }
    }

    /* renamed from: e */
    public float m15223e(int i) {
        if (this.f9548d == null) {
            return 0.0f;
        }
        m15210n();
        return this.f9548d.m15190d(i);
    }

    /* renamed from: a */
    public void m15249a(int i, float f) {
        WaterMarkerView fcVar = this.f9548d;
        if (fcVar != null) {
            fcVar.m15202a(i, f);
            m15210n();
        }
    }

    @Override // com.amap.api.p213a.p214a.IInfoWindowAction
    /* renamed from: a */
    public void mo13747a(InfoWindowDelegate yVar) {
        this.f9545a = yVar;
    }

    /* renamed from: c */
    public Point m15232c() {
        WaterMarkerView fcVar = this.f9548d;
        if (fcVar == null) {
            return null;
        }
        return fcVar.m15194c();
    }

    /* renamed from: g */
    public void m15217g(boolean z) {
        WaterMarkerView fcVar = this.f9548d;
        if (fcVar == null || !z) {
            WaterMarkerView fcVar2 = this.f9548d;
            if (fcVar2 != null) {
                fcVar2.m15199a(false);
                return;
            }
            return;
        }
        fcVar.m15199a(true);
    }

    /* renamed from: d */
    public boolean m15228d() {
        WaterMarkerView fcVar = this.f9548d;
        if (fcVar != null) {
            return fcVar.m15189e();
        }
        return false;
    }

    /* renamed from: e */
    public void m15224e() {
        WaterMarkerView fcVar = this.f9548d;
        if (fcVar != null) {
            fcVar.m15191d();
        }
    }

    /* renamed from: f */
    public BlankView m15220f() {
        return this.f9552h;
    }

    /* renamed from: g */
    public IndoorFloorSwitchView m15218g() {
        return this.f9553i;
    }

    /* renamed from: h */
    public LocationView m15216h() {
        return this.f9549e;
    }

    /* renamed from: i */
    public CompassView m15215i() {
        return this.f9550f;
    }

    /* renamed from: j */
    public WaterMarkerView m15214j() {
        return this.f9548d;
    }

    /* renamed from: a */
    public void m15239a(CameraPosition cameraPosition) {
        if (this.f9546b.mo13903h().isLogoEnable()) {
            if (MapsInitializer.isLoadWorldGridMap() && cameraPosition.zoom >= 7.0f && !RegionUtil.m15471a(cameraPosition.target.latitude, cameraPosition.target.longitude)) {
                this.f9548d.setVisibility(8);
            } else if (this.f9546b.mo13888o() == -1) {
                this.f9548d.setVisibility(0);
            }
        }
    }

    /* renamed from: k */
    public void m15213k() {
        ZoomControllerView fdVar = this.f9554j;
        if (fdVar != null) {
            fdVar.m15185a();
        }
        ScaleView fbVar = this.f9551g;
        if (fbVar != null) {
            fbVar.m15209a();
        }
        WaterMarkerView fcVar = this.f9548d;
        if (fcVar != null) {
            fcVar.m15204a();
        }
        LocationView ezVar = this.f9549e;
        if (ezVar != null) {
            ezVar.m15253a();
        }
        CompassView exVar = this.f9550f;
        if (exVar != null) {
            exVar.m15290a();
        }
        IndoorFloorSwitchView eyVar = this.f9553i;
        if (eyVar != null) {
            eyVar.m15276b();
        }
    }

    /* compiled from: MapOverlayViewGroup.java */
    /* renamed from: com.amap.api.a.a.fa$a */
    /* loaded from: classes.dex */
    public static class C2068a extends ViewGroup.LayoutParams {

        /* renamed from: a */
        public FPoint f9567a;

        /* renamed from: b */
        public int f9568b;

        /* renamed from: c */
        public int f9569c;

        /* renamed from: d */
        public int f9570d;

        public C2068a(int i, int i2, FPoint fPoint, int i3, int i4, int i5) {
            super(i, i2);
            this.f9567a = null;
            this.f9568b = 0;
            this.f9569c = 0;
            this.f9570d = 51;
            this.f9567a = fPoint;
            this.f9568b = i3;
            this.f9569c = i4;
            this.f9570d = i5;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        try {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt != null) {
                    if (childAt.getLayoutParams() instanceof C2068a) {
                        m15242a(childAt, (C2068a) childAt.getLayoutParams());
                    } else {
                        m15243a(childAt, childAt.getLayoutParams());
                    }
                }
            }
            this.f9548d.m15191d();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m15243a(View view, ViewGroup.LayoutParams layoutParams) {
        int[] iArr = new int[2];
        m15244a(view, layoutParams.width, layoutParams.height, iArr);
        if (view instanceof IndoorFloorSwitchView) {
            m15245a(view, iArr[0], iArr[1], 20, (this.f9546b.mo13893l().y - 80) - iArr[1], 51);
        } else {
            m15245a(view, iArr[0], iArr[1], 0, 0, 51);
        }
    }

    /* renamed from: a */
    private void m15242a(View view, C2068a aVar) {
        int[] iArr = new int[2];
        m15244a(view, aVar.width, aVar.height, iArr);
        if (view instanceof ZoomControllerView) {
            m15245a(view, iArr[0], iArr[1], getWidth() - iArr[0], getHeight(), aVar.f9570d);
        } else if (view instanceof LocationView) {
            m15245a(view, iArr[0], iArr[1], getWidth() - iArr[0], iArr[1], aVar.f9570d);
        } else if (view instanceof CompassView) {
            m15245a(view, iArr[0], iArr[1], 0, 0, aVar.f9570d);
        } else if (aVar.f9567a != null) {
            IPoint obtain = IPoint.obtain();
            MapConfig mapConfig = this.f9546b.getMapConfig();
            GLMapState c = this.f9546b.mo13919c();
            if (!(mapConfig == null || c == null)) {
                FPoint obtain2 = FPoint.obtain();
                c.p20ToScreenPoint(mapConfig.getSX() + ((int) aVar.f9567a.x), mapConfig.getSY() + ((int) aVar.f9567a.y), obtain2);
                obtain.x = (int) obtain2.x;
                obtain.y = (int) obtain2.y;
                obtain2.recycle();
            }
            obtain.x += aVar.f9568b;
            obtain.y += aVar.f9569c;
            m15245a(view, iArr[0], iArr[1], obtain.x, obtain.y, aVar.f9570d);
            obtain.recycle();
        }
    }

    @Override // com.amap.api.p213a.p214a.IInfoWindowAction
    /* renamed from: a */
    public void mo13748a(BaseOverlayImp klVar) {
        if (klVar != null) {
            try {
                if ((this.f9545a == null || !this.f9545a.m13744a() || klVar.getTitle() != null || klVar.getSnippet() != null) && klVar.isInfoWindowEnable()) {
                    if (this.f9556l != null && !this.f9556l.getId().equals(klVar.getId())) {
                        mo13745c_();
                    }
                    if (this.f9545a != null) {
                        this.f9556l = klVar;
                        klVar.mo13875a(true);
                        this.f9560p = true;
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: b */
    private View m15234b(BaseOverlayImp klVar) throws RemoteException {
        Throwable th;
        View view;
        Throwable th2;
        View view2;
        View view3 = null;
        if (klVar instanceof MarkerDelegateImp) {
            Marker marker = new Marker((MarkerDelegateImp) klVar);
            try {
                if (this.f9557m == null) {
                    this.f9557m = NinePatchTool.m15493a(this.f9547c, "infowindow_bg.9.png");
                }
            } catch (Throwable th3) {
                SDKLogHandler.m14807c(th3, "MapOverlayViewGroup", "showInfoWindow decodeDrawableFromAsset");
                th3.printStackTrace();
            }
            try {
                if (this.f9560p) {
                    view2 = this.f9545a.m13734a((BasePointOverlay) marker);
                    if (view2 == null) {
                        try {
                            view2 = this.f9545a.m13727b((BasePointOverlay) marker);
                        } catch (Throwable th4) {
                            th2 = th4;
                            SDKLogHandler.m14807c(th2, "MapOverlayViewGroup", "getInfoWindow or getInfoContents");
                            th2.printStackTrace();
                            return view3;
                        }
                    }
                    this.f9559o = view2;
                    this.f9560p = false;
                } else {
                    view2 = this.f9559o;
                }
                if (view2 != null) {
                    view3 = view2;
                } else if (!this.f9545a.m13744a()) {
                    return null;
                } else {
                    view3 = this.f9545a.m13734a((BasePointOverlay) marker);
                }
                if (view3 != null && view3.getBackground() == null) {
                    view3.setBackground(this.f9557m);
                }
            } catch (Throwable th5) {
                th2 = th5;
            }
        } else {
            try {
                if (this.f9557m == null) {
                    this.f9557m = NinePatchTool.m15493a(this.f9547c, "infowindow_bg.9.png");
                }
            } catch (Throwable th6) {
                SDKLogHandler.m14807c(th6, "MapOverlayViewGroup", "showInfoWindow decodeDrawableFromAsset");
                th6.printStackTrace();
            }
            try {
                GL3DModel gL3DModel = new GL3DModel((Gl3DModelImp) klVar);
                if (this.f9560p) {
                    view = this.f9545a.m13734a(gL3DModel);
                    if (view == null) {
                        try {
                            view = this.f9545a.m13727b(gL3DModel);
                        } catch (Throwable th7) {
                            th = th7;
                            SDKLogHandler.m14807c(th, "MapOverlayViewGroup", "getInfoWindow or getInfoContents");
                            th.printStackTrace();
                            return view3;
                        }
                    }
                    this.f9559o = view;
                    this.f9560p = false;
                } else {
                    view = this.f9559o;
                }
                if (view != null) {
                    view3 = view;
                } else if (!this.f9545a.m13744a()) {
                    return null;
                } else {
                    view3 = this.f9545a.m13734a(gL3DModel);
                }
                if (view3.getBackground() == null) {
                    view3.setBackground(this.f9557m);
                }
                return view3;
            } catch (Throwable th8) {
                th = th8;
            }
        }
        return view3;
    }

    @Override // com.amap.api.p213a.p214a.IInfoWindowAction
    /* renamed from: b */
    public void mo13746b() {
        try {
            if (this.f9556l == null || !this.f9556l.mo13867k()) {
                if (this.f9555k != null && this.f9555k.getVisibility() == 0) {
                    this.f9555k.setVisibility(8);
                }
            } else if (this.f9558n) {
                int h = this.f9556l.mo13870h() + this.f9556l.mo13872f();
                int i = this.f9556l.mo13869i() + this.f9556l.mo13871g() + 2;
                View b = m15234b(this.f9556l);
                if (b != null) {
                    m15246a(b, h, i);
                    if (this.f9555k != null) {
                        C2068a aVar = (C2068a) this.f9555k.getLayoutParams();
                        if (aVar != null) {
                            aVar.f9567a = this.f9556l.mo13874b();
                            aVar.f9568b = h;
                            aVar.f9569c = i;
                        }
                        onLayout(false, 0, 0, 0, 0);
                        if (this.f9545a.m13744a()) {
                            this.f9545a.m13732a(this.f9556l.getTitle(), this.f9556l.getSnippet());
                        }
                        if (this.f9555k.getVisibility() == 8) {
                            this.f9555k.setVisibility(0);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "MapOverlayViewGroup", "redrawInfoWindow");
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m15246a(View view, int i, int i2) throws RemoteException {
        int i3;
        int i4;
        if (view != null) {
            View view2 = this.f9555k;
            if (view2 != null) {
                if (view != view2) {
                    view2.clearFocus();
                    removeView(this.f9555k);
                } else {
                    return;
                }
            }
            this.f9555k = view;
            ViewGroup.LayoutParams layoutParams = this.f9555k.getLayoutParams();
            this.f9555k.setDrawingCacheEnabled(true);
            this.f9555k.setDrawingCacheQuality(0);
            this.f9556l.mo13866l();
            if (layoutParams != null) {
                int i5 = layoutParams.width;
                i3 = layoutParams.height;
                i4 = i5;
            } else {
                i4 = -2;
                i3 = -2;
            }
            addView(this.f9555k, new C2068a(i4, i3, this.f9556l.mo13874b(), i, i2, 81));
        }
    }

    @Override // com.amap.api.p213a.p214a.IInfoWindowAction
    /* renamed from: c_ */
    public void mo13745c_() {
        IAMapDelegate lmVar = this.f9546b;
        if (lmVar != null && lmVar.getMainHandler() != null) {
            this.f9546b.getMainHandler().post(new Runnable() { // from class: com.amap.api.a.a.fa.2
                @Override // java.lang.Runnable
                public void run() {
                    if (MapOverlayViewGroup.this.f9555k != null) {
                        MapOverlayViewGroup.this.f9555k.clearFocus();
                        MapOverlayViewGroup faVar = MapOverlayViewGroup.this;
                        faVar.removeView(faVar.f9555k);
                        C2044en.m15427a(MapOverlayViewGroup.this.f9555k.getBackground());
                        C2044en.m15427a(MapOverlayViewGroup.this.f9557m);
                        MapOverlayViewGroup.this.f9555k = null;
                    }
                }
            });
            BaseOverlayImp klVar = this.f9556l;
            if (klVar != null) {
                klVar.mo13875a(false);
            }
            this.f9556l = null;
        }
    }

    /* renamed from: a */
    private void m15244a(View view, int i, int i2, int[] iArr) {
        View view2;
        if ((view instanceof ListView) && (view2 = (View) view.getParent()) != null) {
            iArr[0] = view2.getWidth();
            iArr[1] = view2.getHeight();
        }
        if (i <= 0 || i2 <= 0) {
            view.measure(0, 0);
        }
        if (i == -2) {
            iArr[0] = view.getMeasuredWidth();
        } else if (i == -1) {
            iArr[0] = getMeasuredWidth();
        } else {
            iArr[0] = i;
        }
        if (i2 == -2) {
            iArr[1] = view.getMeasuredHeight();
        } else if (i2 == -1) {
            iArr[1] = getMeasuredHeight();
        } else {
            iArr[1] = i2;
        }
    }

    /* renamed from: a */
    private void m15245a(View view, int i, int i2, int i3, int i4, int i5) {
        int i6 = i5 & 7;
        int i7 = i5 & 112;
        if (i6 == 5) {
            i3 -= i;
        } else if (i6 == 1) {
            i3 -= i / 2;
        }
        if (i7 == 80) {
            i4 -= i2;
        } else if (i7 == 17) {
            i4 -= i2 / 2;
        } else if (i7 == 16) {
            i4 = (i4 / 2) - (i2 / 2);
        }
        view.layout(i3, i4, i3 + i, i4 + i2);
        if (view instanceof IGLSurfaceView) {
            this.f9546b.mo13925b(i, i2);
        }
    }

    /* renamed from: l */
    public void m15212l() {
        mo13745c_();
        C2044en.m15427a(this.f9557m);
        m15213k();
        removeAllViews();
        this.f9559o = null;
    }

    @Override // com.amap.api.p213a.p214a.IInfoWindowAction
    /* renamed from: a */
    public boolean mo13749a(MotionEvent motionEvent) {
        View view = this.f9555k;
        return (view == null || this.f9556l == null || !C2044en.m15428a(new Rect(view.getLeft(), this.f9555k.getTop(), this.f9555k.getRight(), this.f9555k.getBottom()), (int) motionEvent.getX(), (int) motionEvent.getY())) ? false : true;
    }

    /* renamed from: a */
    public void m15247a(Canvas canvas) {
        Bitmap drawingCache;
        View view = this.f9555k;
        if (view != null && this.f9556l != null && (drawingCache = view.getDrawingCache(true)) != null) {
            canvas.drawBitmap(drawingCache, this.f9555k.getLeft(), this.f9555k.getTop(), new Paint());
        }
    }
}
