package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.amap.api.maps.model.AMapGestureListener;
import com.amap.api.maps.utils.SpatialRelationUtil;
import com.amap.api.p213a.p214a.HoverGestureDetectorAbstract;
import com.amap.api.p213a.p214a.MoveGestureDetector;
import com.amap.api.p213a.p214a.ScaleRotateGestureDetector;
import com.amap.api.p213a.p214a.ZoomOutGestureDetectorAbstract;
import com.autonavi.amap.mapcore.message.HoverGestureMapMessage;
import com.autonavi.amap.mapcore.message.MoveGestureMapMessage;
import com.autonavi.amap.mapcore.message.RotateGestureMapMessage;
import com.autonavi.amap.mapcore.message.ScaleGestureMapMessage;
import com.autonavi.p231ae.gmap.gesture.EAMapPlatformGestureInfo;
import com.tencent.imsdk.TIMImageElem;

/* renamed from: com.amap.api.a.a.li */
/* loaded from: classes.dex */
public class GlMapGestureDetector {

    /* renamed from: a */
    IAMapDelegate f10753a;

    /* renamed from: b */
    Context f10754b;

    /* renamed from: c */
    GestureDetector f10755c;

    /* renamed from: d */
    public AMapGestureListener f10756d;

    /* renamed from: e */
    private ScaleRotateGestureDetector f10757e;

    /* renamed from: f */
    private MoveGestureDetector f10758f;

    /* renamed from: g */
    private HoverGestureDetectorAbstract f10759g;

    /* renamed from: h */
    private ZoomOutGestureDetectorAbstract f10760h;

    /* renamed from: i */
    private boolean f10761i = false;

    /* renamed from: j */
    private int f10762j = 0;

    /* renamed from: k */
    private int f10763k = 0;

    /* renamed from: l */
    private int f10764l = 0;

    /* renamed from: m */
    private int f10765m = 0;

    /* renamed from: n */
    private int f10766n = 0;

    /* renamed from: o */
    private boolean f10767o = false;

    /* renamed from: p */
    private boolean f10768p = false;

    /* renamed from: q */
    private boolean f10769q = true;

    /* renamed from: r */
    private Handler f10770r = new Handler(Looper.getMainLooper());

    /* renamed from: g */
    static /* synthetic */ int m14002g(GlMapGestureDetector liVar) {
        int i = liVar.f10763k;
        liVar.f10763k = i + 1;
        return i;
    }

    /* renamed from: h */
    static /* synthetic */ int m14001h(GlMapGestureDetector liVar) {
        int i = liVar.f10764l;
        liVar.f10764l = i + 1;
        return i;
    }

    /* renamed from: l */
    static /* synthetic */ int m13997l(GlMapGestureDetector liVar) {
        int i = liVar.f10762j;
        liVar.f10762j = i + 1;
        return i;
    }

    /* renamed from: m */
    static /* synthetic */ int m13996m(GlMapGestureDetector liVar) {
        int i = liVar.f10765m;
        liVar.f10765m = i + 1;
        return i;
    }

    /* renamed from: a */
    public void m14011a(AMapGestureListener aMapGestureListener) {
        this.f10756d = aMapGestureListener;
    }

    /* renamed from: a */
    public void m14015a() {
        this.f10762j = 0;
        this.f10764l = 0;
        this.f10763k = 0;
        this.f10765m = 0;
        this.f10766n = 0;
    }

    public GlMapGestureDetector(IAMapDelegate lmVar) {
        this.f10754b = lmVar.mo13883v();
        this.f10753a = lmVar;
        GestureDetector$OnDoubleTapListenerC2203a aVar = new GestureDetector$OnDoubleTapListenerC2203a();
        this.f10755c = new GestureDetector(this.f10754b, aVar, this.f10770r);
        this.f10755c.setOnDoubleTapListener(aVar);
        this.f10757e = new ScaleRotateGestureDetector(this.f10754b, new C2206d());
        this.f10758f = new MoveGestureDetector(this.f10754b, new C2205c());
        this.f10759g = new HoverGestureDetectorAbstract(this.f10754b, new C2204b());
        this.f10760h = new ZoomOutGestureDetectorAbstract(this.f10754b, new C2207e());
    }

    /* renamed from: a */
    public boolean m14014a(MotionEvent motionEvent) {
        if (this.f10766n < motionEvent.getPointerCount()) {
            this.f10766n = motionEvent.getPointerCount();
        }
        if ((motionEvent.getAction() & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN) == 0) {
            this.f10768p = false;
            this.f10769q = false;
        }
        if (motionEvent.getAction() == 6 && motionEvent.getPointerCount() > 0) {
            this.f10768p = true;
        }
        if (this.f10767o && this.f10766n >= 2) {
            this.f10767o = false;
        }
        try {
            if (this.f10756d != null) {
                if (motionEvent.getAction() == 0) {
                    this.f10756d.onDown(motionEvent.getX(), motionEvent.getY());
                } else if (motionEvent.getAction() == 1) {
                    this.f10756d.onUp(motionEvent.getX(), motionEvent.getY());
                }
            }
            this.f10755c.onTouchEvent(motionEvent);
            boolean c = this.f10759g.m13791c(motionEvent);
            if (this.f10761i && this.f10765m > 0) {
                return c;
            }
            this.f10760h.m13791c(motionEvent);
            if (this.f10767o) {
                return c;
            }
            this.f10757e.m13780a(motionEvent);
            return this.f10758f.m13791c(motionEvent);
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public void m14010b() {
        Handler handler = this.f10770r;
        if (handler != null) {
            handler.removeCallbacks(null);
            this.f10770r = null;
        }
    }

    /* compiled from: GlMapGestureDetector.java */
    /* renamed from: com.amap.api.a.a.li$a */
    /* loaded from: classes.dex */
    private class GestureDetector$OnDoubleTapListenerC2203a implements GestureDetector.OnDoubleTapListener, GestureDetector.OnGestureListener {

        /* renamed from: a */
        float f10771a;

        /* renamed from: b */
        long f10772b;

        /* renamed from: d */
        private int f10774d;

        /* renamed from: e */
        private EAMapPlatformGestureInfo f10775e;

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return false;
        }

        private GestureDetector$OnDoubleTapListenerC2203a() {
            this.f10774d = 0;
            this.f10771a = 0.0f;
            this.f10775e = new EAMapPlatformGestureInfo();
            this.f10772b = 0L;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            GlMapGestureDetector.this.f10767o = false;
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (GlMapGestureDetector.this.f10756d != null) {
                GlMapGestureDetector.this.f10756d.onFling(f, f2);
            }
            try {
                if (GlMapGestureDetector.this.f10753a.mo13903h().isScrollGesturesEnabled() && GlMapGestureDetector.this.f10765m <= 0 && GlMapGestureDetector.this.f10763k <= 0 && GlMapGestureDetector.this.f10764l == 0 && !GlMapGestureDetector.this.f10769q) {
                    EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f10775e;
                    eAMapPlatformGestureInfo.mGestureState = 3;
                    eAMapPlatformGestureInfo.mGestureType = 3;
                    eAMapPlatformGestureInfo.mLocation = new float[]{motionEvent2.getX(), motionEvent2.getY()};
                    int a = GlMapGestureDetector.this.f10753a.mo13936a(this.f10775e);
                    GlMapGestureDetector.this.f10753a.onFling();
                    GlMapGestureDetector.this.f10753a.mo13956a().startMapSlidAnim(a, new Point((int) motionEvent2.getX(), (int) motionEvent2.getY()), f, f2);
                }
                return true;
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "GLMapGestrureDetector", "onFling");
                th.printStackTrace();
                return true;
            }
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (GlMapGestureDetector.this.f10766n == 1) {
                EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f10775e;
                eAMapPlatformGestureInfo.mGestureState = 3;
                eAMapPlatformGestureInfo.mGestureType = 7;
                eAMapPlatformGestureInfo.mLocation = new float[]{motionEvent.getX(), motionEvent.getY()};
                GlMapGestureDetector.this.f10753a.mo13945a(GlMapGestureDetector.this.f10753a.mo13936a(this.f10775e), motionEvent);
                if (GlMapGestureDetector.this.f10756d != null) {
                    GlMapGestureDetector.this.f10756d.onLongPress(motionEvent.getX(), motionEvent.getY());
                }
            }
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (GlMapGestureDetector.this.f10756d == null) {
                return false;
            }
            GlMapGestureDetector.this.f10756d.onScroll(f, f2);
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
            try {
                this.f10775e.mGestureState = 3;
                this.f10775e.mGestureType = 7;
                this.f10775e.mLocation = new float[]{motionEvent.getX(), motionEvent.getY()};
                GlMapGestureDetector.this.f10753a.mo13956a().clearAnimations(GlMapGestureDetector.this.f10753a.mo13936a(this.f10775e), false);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            GlMapGestureDetector.this.f10755c.setIsLongpressEnabled(false);
            this.f10774d = motionEvent.getPointerCount();
            if (GlMapGestureDetector.this.f10756d != null) {
                GlMapGestureDetector.this.f10756d.onDoubleTap(motionEvent.getX(), motionEvent.getY());
            }
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            if (this.f10774d < motionEvent.getPointerCount()) {
                this.f10774d = motionEvent.getPointerCount();
            }
            int action = motionEvent.getAction() & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
            if (this.f10774d != 1) {
                return false;
            }
            try {
                if (!GlMapGestureDetector.this.f10753a.mo13903h().isZoomGesturesEnabled()) {
                    return false;
                }
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "GLMapGestrureDetector", "onDoubleTapEvent");
                th.printStackTrace();
            }
            if (action == 0) {
                EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f10775e;
                eAMapPlatformGestureInfo.mGestureState = 1;
                eAMapPlatformGestureInfo.mGestureType = 9;
                eAMapPlatformGestureInfo.mLocation = new float[]{motionEvent.getX(), motionEvent.getY()};
                int a = GlMapGestureDetector.this.f10753a.mo13936a(this.f10775e);
                this.f10771a = motionEvent.getY();
                GlMapGestureDetector.this.f10753a.mo13943a(a, ScaleGestureMapMessage.obtain(100, 1.0f, 0, 0));
                this.f10772b = SystemClock.uptimeMillis();
                return true;
            } else if (action == 2) {
                GlMapGestureDetector.this.f10767o = true;
                float y = this.f10771a - motionEvent.getY();
                if (Math.abs(y) < 20) {
                    return true;
                }
                EAMapPlatformGestureInfo eAMapPlatformGestureInfo2 = this.f10775e;
                eAMapPlatformGestureInfo2.mGestureState = 2;
                eAMapPlatformGestureInfo2.mGestureType = 9;
                eAMapPlatformGestureInfo2.mLocation = new float[]{motionEvent.getX(), motionEvent.getY()};
                int a2 = GlMapGestureDetector.this.f10753a.mo13936a(this.f10775e);
                float mapHeight = (4.0f * y) / GlMapGestureDetector.this.f10753a.getMapHeight();
                if (y > 0.0f) {
                    GlMapGestureDetector.this.f10753a.mo13943a(a2, ScaleGestureMapMessage.obtain(101, mapHeight, 0, 0));
                } else {
                    GlMapGestureDetector.this.f10753a.mo13943a(a2, ScaleGestureMapMessage.obtain(101, mapHeight, 0, 0));
                }
                this.f10771a = motionEvent.getY();
                return true;
            } else {
                EAMapPlatformGestureInfo eAMapPlatformGestureInfo3 = this.f10775e;
                eAMapPlatformGestureInfo3.mGestureState = 3;
                eAMapPlatformGestureInfo3.mGestureType = 9;
                eAMapPlatformGestureInfo3.mLocation = new float[]{motionEvent.getX(), motionEvent.getY()};
                int a3 = GlMapGestureDetector.this.f10753a.mo13936a(this.f10775e);
                GlMapGestureDetector.this.f10755c.setIsLongpressEnabled(true);
                GlMapGestureDetector.this.f10753a.mo13943a(a3, ScaleGestureMapMessage.obtain(102, 1.0f, 0, 0));
                if (action == 1) {
                    GlMapGestureDetector.this.f10753a.mo13950a(a3, 3);
                    long uptimeMillis = SystemClock.uptimeMillis() - this.f10772b;
                    if (!GlMapGestureDetector.this.f10767o || uptimeMillis < 200) {
                        return GlMapGestureDetector.this.f10753a.mo13923b(a3, motionEvent);
                    }
                    GlMapGestureDetector.this.f10767o = false;
                    return true;
                }
                GlMapGestureDetector.this.f10767o = false;
                return true;
            }
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (GlMapGestureDetector.this.f10766n != 1) {
                return false;
            }
            EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f10775e;
            eAMapPlatformGestureInfo.mGestureState = 3;
            eAMapPlatformGestureInfo.mGestureType = 8;
            eAMapPlatformGestureInfo.mLocation = new float[]{motionEvent.getX(), motionEvent.getY()};
            int a = GlMapGestureDetector.this.f10753a.mo13936a(this.f10775e);
            if (GlMapGestureDetector.this.f10756d != null) {
                try {
                    GlMapGestureDetector.this.f10756d.onSingleTap(motionEvent.getX(), motionEvent.getY());
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            return GlMapGestureDetector.this.f10753a.mo13917c(a, motionEvent);
        }
    }

    /* compiled from: GlMapGestureDetector.java */
    /* renamed from: com.amap.api.a.a.li$d */
    /* loaded from: classes.dex */
    private class C2206d extends ScaleRotateGestureDetector.AbstractC2216a {

        /* renamed from: b */
        private boolean f10781b;

        /* renamed from: c */
        private boolean f10782c;

        /* renamed from: d */
        private boolean f10783d;

        /* renamed from: e */
        private Point f10784e;

        /* renamed from: f */
        private float[] f10785f;

        /* renamed from: g */
        private float f10786g;

        /* renamed from: h */
        private float[] f10787h;

        /* renamed from: i */
        private float f10788i;

        /* renamed from: j */
        private EAMapPlatformGestureInfo f10789j;

        private C2206d() {
            this.f10781b = false;
            this.f10782c = false;
            this.f10783d = false;
            this.f10784e = new Point();
            this.f10785f = new float[10];
            this.f10786g = 0.0f;
            this.f10787h = new float[10];
            this.f10788i = 0.0f;
            this.f10789j = new EAMapPlatformGestureInfo();
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x00f6 A[Catch: Throwable -> 0x0107, TryCatch #4 {Throwable -> 0x0107, blocks: (B:26:0x00b6, B:34:0x00cc, B:36:0x00f6, B:37:0x00fe), top: B:87:0x00b6 }] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00fe A[Catch: Throwable -> 0x0107, TRY_LEAVE, TryCatch #4 {Throwable -> 0x0107, blocks: (B:26:0x00b6, B:34:0x00cc, B:36:0x00f6, B:37:0x00fe), top: B:87:0x00b6 }] */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0127 A[Catch: Throwable -> 0x01a2, TryCatch #3 {Throwable -> 0x01a2, blocks: (B:46:0x0119, B:48:0x0127, B:50:0x0131, B:52:0x0135, B:54:0x013f, B:56:0x0147, B:57:0x0149, B:59:0x014d, B:65:0x015f, B:71:0x016f), top: B:85:0x0119 }] */
        /* JADX WARN: Removed duplicated region for block: B:88:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
        @Override // com.amap.api.p213a.p214a.ScaleRotateGestureDetector.AbstractC2216a
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean mo13762a(com.amap.api.p213a.p214a.ScaleRotateGestureDetector r18) {
            /*
                Method dump skipped, instructions count: 430
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.GlMapGestureDetector.C2206d.mo13762a(com.amap.api.a.a.u):boolean");
        }

        @Override // com.amap.api.p213a.p214a.ScaleRotateGestureDetector.AbstractC2216a
        /* renamed from: b */
        public boolean mo13760b(ScaleRotateGestureDetector uVar) {
            EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f10789j;
            eAMapPlatformGestureInfo.mGestureState = 1;
            eAMapPlatformGestureInfo.mGestureType = 4;
            eAMapPlatformGestureInfo.mLocation = new float[]{uVar.m13781a().getX(), uVar.m13781a().getY()};
            int a = GlMapGestureDetector.this.f10753a.mo13936a(this.f10789j);
            int b = (int) uVar.m13777b();
            int c = (int) uVar.m13774c();
            this.f10783d = false;
            Point point = this.f10784e;
            point.x = b;
            point.y = c;
            this.f10781b = false;
            this.f10782c = false;
            GlMapGestureDetector.this.f10753a.mo13943a(a, ScaleGestureMapMessage.obtain(100, 1.0f, b, c));
            try {
                if (GlMapGestureDetector.this.f10753a.mo13903h().isRotateGesturesEnabled() && !GlMapGestureDetector.this.f10753a.mo13909e(a)) {
                    GlMapGestureDetector.this.f10753a.mo13943a(a, RotateGestureMapMessage.obtain(100, GlMapGestureDetector.this.f10753a.mo13889n(a), b, c));
                }
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "GLMapGestrureDetector", "onScaleRotateBegin");
                th.printStackTrace();
            }
            return true;
        }

        @Override // com.amap.api.p213a.p214a.ScaleRotateGestureDetector.AbstractC2216a
        /* renamed from: c */
        public void mo13758c(ScaleRotateGestureDetector uVar) {
            float f;
            float f2;
            EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f10789j;
            eAMapPlatformGestureInfo.mGestureState = 3;
            eAMapPlatformGestureInfo.mGestureType = 4;
            boolean z = true;
            eAMapPlatformGestureInfo.mLocation = new float[]{uVar.m13781a().getX(), uVar.m13781a().getY()};
            int a = GlMapGestureDetector.this.f10753a.mo13936a(this.f10789j);
            this.f10783d = false;
            GlMapGestureDetector.this.f10753a.mo13943a(a, ScaleGestureMapMessage.obtain(102, 1.0f, 0, 0));
            if (GlMapGestureDetector.this.f10763k > 0) {
                int i = GlMapGestureDetector.this.f10763k > 10 ? 10 : GlMapGestureDetector.this.f10763k;
                float f3 = 0.0f;
                for (int i2 = 0; i2 < 10; i2++) {
                    float[] fArr = this.f10785f;
                    f3 += fArr[i2];
                    fArr[i2] = 0.0f;
                }
                float f4 = f3 / i;
                if (0.004f <= f4) {
                    float f5 = f4 * 300.0f;
                    float f6 = 1.5f;
                    if (f5 < 1.5f) {
                        f6 = f5;
                    }
                    if (this.f10786g < 0.0f) {
                        f6 = -f6;
                    }
                    f = f6 + GlMapGestureDetector.this.f10753a.mo13952a(a);
                } else {
                    f = -9999.0f;
                }
                this.f10786g = 0.0f;
            } else {
                f = -9999.0f;
            }
            if (!GlMapGestureDetector.this.f10753a.mo13909e(a)) {
                try {
                    if (GlMapGestureDetector.this.f10753a.mo13903h().isRotateGesturesEnabled()) {
                        GlMapGestureDetector.this.f10753a.mo13943a(a, RotateGestureMapMessage.obtain(102, GlMapGestureDetector.this.f10753a.mo13889n(a), 0, 0));
                    }
                } catch (Throwable th) {
                    SDKLogHandler.m14807c(th, "GLMapGestrureDetector", "onScaleRotateEnd");
                    th.printStackTrace();
                }
                if (GlMapGestureDetector.this.f10764l > 0) {
                    GlMapGestureDetector.this.f10753a.mo13950a(a, 6);
                    int i3 = GlMapGestureDetector.this.f10764l > 10 ? 10 : GlMapGestureDetector.this.f10764l;
                    float f7 = 0.0f;
                    for (int i4 = 0; i4 < 10; i4++) {
                        float[] fArr2 = this.f10787h;
                        f7 += fArr2[i4];
                        fArr2[i4] = 0.0f;
                    }
                    float f8 = f7 / i3;
                    if (0.1f <= f8) {
                        float f9 = f8 * 200.0f;
                        int n = ((int) GlMapGestureDetector.this.f10753a.mo13889n(a)) % SpatialRelationUtil.A_CIRCLE_DEGREE;
                        float f10 = 60.0f;
                        if (f9 < 60.0f) {
                            f10 = f9;
                        }
                        if (this.f10788i < 0.0f) {
                            f10 = -f10;
                        }
                        f2 = ((int) (n + f10)) % SpatialRelationUtil.A_CIRCLE_DEGREE;
                        this.f10786g = 0.0f;
                    }
                }
                f2 = -9999.0f;
                this.f10786g = 0.0f;
            } else {
                f2 = -9999.0f;
            }
            if (f == -9999.0f && f2 == -9999.0f) {
                z = false;
            }
            if (z) {
                GlMapGestureDetector.this.f10753a.mo13956a().startPivotZoomRotateAnim(a, this.f10784e, f, (int) f2, 500);
            }
        }
    }

    /* compiled from: GlMapGestureDetector.java */
    /* renamed from: com.amap.api.a.a.li$c */
    /* loaded from: classes.dex */
    private class C2205c implements MoveGestureDetector.AbstractC2214a {

        /* renamed from: b */
        private EAMapPlatformGestureInfo f10779b;

        private C2205c() {
            this.f10779b = new EAMapPlatformGestureInfo();
        }

        @Override // com.amap.api.p213a.p214a.MoveGestureDetector.AbstractC2214a
        /* renamed from: a */
        public boolean mo13784a(MoveGestureDetector sVar) {
            if (GlMapGestureDetector.this.f10761i) {
                return true;
            }
            try {
                if (GlMapGestureDetector.this.f10753a.mo13903h().isScrollGesturesEnabled()) {
                    if (!GlMapGestureDetector.this.f10768p) {
                        EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f10779b;
                        eAMapPlatformGestureInfo.mGestureState = 2;
                        eAMapPlatformGestureInfo.mGestureType = 3;
                        eAMapPlatformGestureInfo.mLocation = new float[]{sVar.m13792c().getX(), sVar.m13792c().getY()};
                        int a = GlMapGestureDetector.this.f10753a.mo13936a(this.f10779b);
                        PointF d = sVar.m13785d();
                        float f = 1.0f;
                        if (GlMapGestureDetector.this.f10762j == 0) {
                            f = 4.0f;
                        }
                        if (Math.abs(d.x) <= f && Math.abs(d.y) <= f) {
                            return false;
                        }
                        if (GlMapGestureDetector.this.f10762j == 0) {
                            GlMapGestureDetector.this.f10753a.mo13956a().clearAnimations(a, false);
                        }
                        GlMapGestureDetector.this.f10753a.mo13943a(a, MoveGestureMapMessage.obtain(101, d.x, d.y));
                        GlMapGestureDetector.m13997l(GlMapGestureDetector.this);
                        return true;
                    }
                }
                return true;
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "GLMapGestrureDetector", "onMove");
                th.printStackTrace();
                return true;
            }
        }

        @Override // com.amap.api.p213a.p214a.MoveGestureDetector.AbstractC2214a
        /* renamed from: b */
        public boolean mo13783b(MoveGestureDetector sVar) {
            try {
                if (!GlMapGestureDetector.this.f10753a.mo13903h().isScrollGesturesEnabled()) {
                    return true;
                }
                EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f10779b;
                eAMapPlatformGestureInfo.mGestureState = 1;
                eAMapPlatformGestureInfo.mGestureType = 3;
                eAMapPlatformGestureInfo.mLocation = new float[]{sVar.m13792c().getX(), sVar.m13792c().getY()};
                GlMapGestureDetector.this.f10753a.mo13943a(GlMapGestureDetector.this.f10753a.mo13936a(this.f10779b), MoveGestureMapMessage.obtain(100, 0.0f, 0.0f));
                return true;
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "GLMapGestrureDetector", "onMoveBegin");
                th.printStackTrace();
                return true;
            }
        }

        @Override // com.amap.api.p213a.p214a.MoveGestureDetector.AbstractC2214a
        /* renamed from: c */
        public void mo13782c(MoveGestureDetector sVar) {
            try {
                if (GlMapGestureDetector.this.f10753a.mo13903h().isScrollGesturesEnabled()) {
                    EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f10779b;
                    eAMapPlatformGestureInfo.mGestureState = 3;
                    eAMapPlatformGestureInfo.mGestureType = 3;
                    eAMapPlatformGestureInfo.mLocation = new float[]{sVar.m13792c().getX(), sVar.m13792c().getY()};
                    int a = GlMapGestureDetector.this.f10753a.mo13936a(this.f10779b);
                    if (GlMapGestureDetector.this.f10762j > 0) {
                        GlMapGestureDetector.this.f10753a.mo13950a(a, 5);
                    }
                    GlMapGestureDetector.this.f10753a.mo13943a(a, MoveGestureMapMessage.obtain(102, 0.0f, 0.0f));
                }
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "GLMapGestrureDetector", "onMoveEnd");
                th.printStackTrace();
            }
        }
    }

    /* compiled from: GlMapGestureDetector.java */
    /* renamed from: com.amap.api.a.a.li$b */
    /* loaded from: classes.dex */
    private class C2204b implements HoverGestureDetectorAbstract.AbstractC2213a {

        /* renamed from: b */
        private EAMapPlatformGestureInfo f10777b;

        private C2204b() {
            this.f10777b = new EAMapPlatformGestureInfo();
        }

        @Override // com.amap.api.p213a.p214a.HoverGestureDetectorAbstract.AbstractC2213a
        /* renamed from: a */
        public boolean mo13788a(HoverGestureDetectorAbstract rVar) {
            EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f10777b;
            eAMapPlatformGestureInfo.mGestureState = 2;
            eAMapPlatformGestureInfo.mGestureType = 6;
            boolean z = false;
            eAMapPlatformGestureInfo.mLocation = new float[]{rVar.m13792c().getX(), rVar.m13792c().getY()};
            try {
                if (!GlMapGestureDetector.this.f10753a.mo13903h().isTiltGesturesEnabled()) {
                    return true;
                }
                int a = GlMapGestureDetector.this.f10753a.mo13936a(this.f10777b);
                if (GlMapGestureDetector.this.f10753a.mo13913d(a) || GlMapGestureDetector.this.f10764l > 3) {
                    return false;
                }
                float f = rVar.m13789d().x;
                float f2 = rVar.m13789d().y;
                if (!GlMapGestureDetector.this.f10761i) {
                    PointF a2 = rVar.m13797a(0);
                    PointF a3 = rVar.m13797a(1);
                    if ((a2.y > 10.0f && a3.y > 10.0f) || (a2.y < -10.0f && a3.y < -10.0f)) {
                        z = true;
                    }
                    if (z) {
                        float f3 = 10;
                        if (Math.abs(f2) > f3 && Math.abs(f) < f3) {
                            GlMapGestureDetector.this.f10761i = true;
                        }
                    }
                }
                if (GlMapGestureDetector.this.f10761i) {
                    GlMapGestureDetector.this.f10761i = true;
                    float f4 = f2 / 6.0f;
                    if (Math.abs(f4) > 1.0f) {
                        GlMapGestureDetector.this.f10753a.mo13943a(a, HoverGestureMapMessage.obtain(101, f4));
                        GlMapGestureDetector.m13996m(GlMapGestureDetector.this);
                        return true;
                    }
                }
                return true;
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "GLMapGestrureDetector", "onHove");
                th.printStackTrace();
                return true;
            }
        }

        @Override // com.amap.api.p213a.p214a.HoverGestureDetectorAbstract.AbstractC2213a
        /* renamed from: b */
        public boolean mo13787b(HoverGestureDetectorAbstract rVar) {
            EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f10777b;
            eAMapPlatformGestureInfo.mGestureState = 1;
            eAMapPlatformGestureInfo.mGestureType = 6;
            eAMapPlatformGestureInfo.mLocation = new float[]{rVar.m13792c().getX(), rVar.m13792c().getY()};
            try {
                if (!GlMapGestureDetector.this.f10753a.mo13903h().isTiltGesturesEnabled()) {
                    return true;
                }
                int a = GlMapGestureDetector.this.f10753a.mo13936a(this.f10777b);
                if (GlMapGestureDetector.this.f10753a.mo13913d(a)) {
                    return false;
                }
                GlMapGestureDetector.this.f10753a.mo13943a(a, HoverGestureMapMessage.obtain(100, GlMapGestureDetector.this.f10753a.mo13887o(a)));
                return true;
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "GLMapGestrureDetector", "onHoveBegin");
                th.printStackTrace();
                return true;
            }
        }

        @Override // com.amap.api.p213a.p214a.HoverGestureDetectorAbstract.AbstractC2213a
        /* renamed from: c */
        public void mo13786c(HoverGestureDetectorAbstract rVar) {
            EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f10777b;
            eAMapPlatformGestureInfo.mGestureState = 3;
            eAMapPlatformGestureInfo.mGestureType = 6;
            eAMapPlatformGestureInfo.mLocation = new float[]{rVar.m13792c().getX(), rVar.m13792c().getY()};
            try {
                if (GlMapGestureDetector.this.f10753a.mo13903h().isTiltGesturesEnabled()) {
                    int a = GlMapGestureDetector.this.f10753a.mo13936a(this.f10777b);
                    if (!GlMapGestureDetector.this.f10753a.mo13913d(a)) {
                        if (GlMapGestureDetector.this.f10753a.mo13887o(a) >= 0.0f && GlMapGestureDetector.this.f10765m > 0) {
                            GlMapGestureDetector.this.f10753a.mo13950a(a, 7);
                        }
                        GlMapGestureDetector.this.f10761i = false;
                        GlMapGestureDetector.this.f10753a.mo13943a(a, HoverGestureMapMessage.obtain(102, GlMapGestureDetector.this.f10753a.mo13887o(a)));
                    }
                }
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "GLMapGestrureDetector", "onHoveEnd");
                th.printStackTrace();
            }
        }
    }

    /* compiled from: GlMapGestureDetector.java */
    /* renamed from: com.amap.api.a.a.li$e */
    /* loaded from: classes.dex */
    private class C2207e extends ZoomOutGestureDetectorAbstract.C2218b {

        /* renamed from: a */
        EAMapPlatformGestureInfo f10790a;

        private C2207e() {
            this.f10790a = new EAMapPlatformGestureInfo();
        }

        @Override // com.amap.api.p213a.p214a.ZoomOutGestureDetectorAbstract.C2218b, com.amap.api.p213a.p214a.ZoomOutGestureDetectorAbstract.AbstractC2217a
        /* renamed from: b */
        public void mo13750b(ZoomOutGestureDetectorAbstract vVar) {
            try {
                if (GlMapGestureDetector.this.f10753a.mo13903h().isZoomGesturesEnabled()) {
                    float f = 10;
                    if (Math.abs(vVar.m13753d()) <= f && Math.abs(vVar.m13752e()) <= f && vVar.m13793b() < 200) {
                        GlMapGestureDetector.this.f10769q = true;
                        EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f10790a;
                        eAMapPlatformGestureInfo.mGestureState = 2;
                        eAMapPlatformGestureInfo.mGestureType = 2;
                        eAMapPlatformGestureInfo.mLocation = new float[]{vVar.m13792c().getX(), vVar.m13792c().getY()};
                        int a = GlMapGestureDetector.this.f10753a.mo13936a(this.f10790a);
                        GlMapGestureDetector.this.f10753a.mo13950a(a, 4);
                        GlMapGestureDetector.this.f10753a.mo13918c(a);
                    }
                }
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "GLMapGestrureDetector", "onZoomOut");
                th.printStackTrace();
            }
        }
    }
}
