package com.amap.api.p213a.p214a;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.tencent.imsdk.TIMImageElem;

/* renamed from: com.amap.api.a.a.t */
/* loaded from: classes.dex */
public class ScaleGestureDetector {

    /* renamed from: a */
    private final Context f10885a;

    /* renamed from: b */
    private final AbstractC2215a f10886b;

    /* renamed from: c */
    private boolean f10887c;

    /* renamed from: d */
    private MotionEvent f10888d;

    /* renamed from: e */
    private MotionEvent f10889e;

    /* renamed from: f */
    private float f10890f;

    /* renamed from: g */
    private float f10891g;

    /* renamed from: h */
    private float f10892h;

    /* renamed from: i */
    private float f10893i;

    /* renamed from: j */
    private float f10894j;

    /* renamed from: k */
    private float f10895k;

    /* renamed from: l */
    private float f10896l;

    /* renamed from: m */
    private float f10897m;

    /* renamed from: n */
    private float f10898n;

    /* renamed from: o */
    private float f10899o;

    /* renamed from: p */
    private float f10900p;

    /* renamed from: q */
    private long f10901q;

    /* renamed from: r */
    private final float f10902r;

    /* renamed from: s */
    private float f10903s;

    /* renamed from: t */
    private float f10904t;

    /* renamed from: u */
    private boolean f10905u;

    /* renamed from: v */
    private boolean f10906v;

    /* renamed from: w */
    private int f10907w;

    /* renamed from: x */
    private int f10908x;

    /* renamed from: y */
    private boolean f10909y;

    /* compiled from: ScaleGestureDetector.java */
    /* renamed from: com.amap.api.a.a.t$a */
    /* loaded from: classes.dex */
    public interface AbstractC2215a {
        /* renamed from: a */
        boolean mo13763a(ScaleGestureDetector tVar);

        /* renamed from: b */
        boolean mo13761b(ScaleGestureDetector tVar);

        /* renamed from: c */
        void mo13759c(ScaleGestureDetector tVar);
    }

    /* renamed from: a */
    public MotionEvent m13781a() {
        return this.f10889e;
    }

    public ScaleGestureDetector(Context context, AbstractC2215a aVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f10885a = context;
        this.f10886b = aVar;
        this.f10902r = viewConfiguration.getScaledEdgeSlop();
    }

    /* renamed from: a */
    public boolean m13780a(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        int i4;
        int a;
        int action = motionEvent.getAction() & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
        if (action == 0) {
            m13765l();
        }
        boolean z = false;
        if (this.f10906v) {
            return false;
        }
        int i5 = -1;
        if (!this.f10887c) {
            switch (action) {
                case 0:
                    this.f10907w = motionEvent.getPointerId(0);
                    this.f10909y = true;
                    return true;
                case 1:
                    m13765l();
                    return true;
                case 2:
                    if (!this.f10905u) {
                        return true;
                    }
                    float f = this.f10902r;
                    float f2 = this.f10903s;
                    float f3 = this.f10904t;
                    int findPointerIndex = motionEvent.findPointerIndex(this.f10907w);
                    int findPointerIndex2 = motionEvent.findPointerIndex(this.f10908x);
                    float a2 = m13779a(motionEvent, findPointerIndex);
                    float b = m13775b(motionEvent, findPointerIndex);
                    float a3 = m13779a(motionEvent, findPointerIndex2);
                    float b2 = m13775b(motionEvent, findPointerIndex2);
                    boolean z2 = a2 < f || b < f || a2 > f2 || b > f3;
                    boolean z3 = a3 < f || b2 < f || a3 > f2 || b2 > f3;
                    if (!z2 || (i = m13778a(motionEvent, this.f10908x, findPointerIndex)) < 0) {
                        i = findPointerIndex;
                    } else {
                        this.f10907w = motionEvent.getPointerId(i);
                        m13779a(motionEvent, i);
                        m13775b(motionEvent, i);
                        z2 = false;
                    }
                    if (!z3 || (i2 = m13778a(motionEvent, this.f10907w, findPointerIndex2)) < 0) {
                        i2 = findPointerIndex2;
                    } else {
                        this.f10908x = motionEvent.getPointerId(i2);
                        m13779a(motionEvent, i2);
                        m13775b(motionEvent, i2);
                        z3 = false;
                    }
                    if (z2 && z3) {
                        this.f10890f = -1.0f;
                        this.f10891g = -1.0f;
                        return true;
                    } else if (z2) {
                        this.f10890f = motionEvent.getX(i2);
                        this.f10891g = motionEvent.getY(i2);
                        return true;
                    } else if (z3) {
                        this.f10890f = motionEvent.getX(i);
                        this.f10891g = motionEvent.getY(i);
                        return true;
                    } else {
                        this.f10905u = false;
                        this.f10887c = this.f10886b.mo13761b(this);
                        return true;
                    }
                case 3:
                case 4:
                default:
                    return true;
                case 5:
                    DisplayMetrics displayMetrics = this.f10885a.getResources().getDisplayMetrics();
                    this.f10903s = displayMetrics.widthPixels - this.f10902r;
                    this.f10904t = displayMetrics.heightPixels - this.f10902r;
                    MotionEvent motionEvent2 = this.f10888d;
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                    }
                    this.f10888d = MotionEvent.obtain(motionEvent);
                    this.f10901q = 0L;
                    if (Build.VERSION.SDK_INT >= 8) {
                        i4 = motionEvent.getActionIndex();
                        i3 = motionEvent.findPointerIndex(this.f10907w);
                        this.f10908x = motionEvent.getPointerId(i4);
                        if (i3 < 0 || i3 == i4) {
                            if (i3 != i4) {
                                i5 = this.f10908x;
                            }
                            i3 = m13778a(motionEvent, i5, i3);
                            this.f10907w = motionEvent.getPointerId(i3);
                        }
                    } else if (motionEvent.getPointerCount() > 0) {
                        i4 = motionEvent.findPointerIndex(1);
                        i3 = motionEvent.findPointerIndex(this.f10907w);
                        this.f10908x = motionEvent.getPointerId(i4);
                    } else {
                        i4 = 0;
                        i3 = 0;
                    }
                    this.f10909y = false;
                    m13776b(motionEvent);
                    float f4 = this.f10902r;
                    float f5 = this.f10903s;
                    float f6 = this.f10904t;
                    float a4 = m13779a(motionEvent, i3);
                    float b3 = m13775b(motionEvent, i3);
                    float a5 = m13779a(motionEvent, i4);
                    float b4 = m13775b(motionEvent, i4);
                    boolean z4 = a4 < f4 || b3 < f4 || a4 > f5 || b3 > f6;
                    boolean z5 = a5 < f4 || b4 < f4 || a5 > f5 || b4 > f6;
                    if (z4 && z5) {
                        this.f10890f = -1.0f;
                        this.f10891g = -1.0f;
                        this.f10905u = true;
                        return true;
                    } else if (z4) {
                        this.f10890f = motionEvent.getX(i4);
                        this.f10891g = motionEvent.getY(i4);
                        this.f10905u = true;
                        return true;
                    } else if (z5) {
                        this.f10890f = motionEvent.getX(i3);
                        this.f10891g = motionEvent.getY(i3);
                        this.f10905u = true;
                        return true;
                    } else {
                        this.f10905u = false;
                        this.f10887c = this.f10886b.mo13761b(this);
                        return true;
                    }
                case 6:
                    if (!this.f10905u) {
                        return true;
                    }
                    int pointerCount = motionEvent.getPointerCount();
                    int actionIndex = Build.VERSION.SDK_INT >= 8 ? motionEvent.getActionIndex() : 0;
                    int pointerId = motionEvent.getPointerId(actionIndex);
                    if (pointerCount > 2) {
                        int i6 = this.f10907w;
                        if (pointerId == i6) {
                            int a6 = m13778a(motionEvent, this.f10908x, actionIndex);
                            if (a6 < 0) {
                                return true;
                            }
                            this.f10907w = motionEvent.getPointerId(a6);
                            return true;
                        } else if (pointerId != this.f10908x || (a = m13778a(motionEvent, i6, actionIndex)) < 0) {
                            return true;
                        } else {
                            this.f10908x = motionEvent.getPointerId(a);
                            return true;
                        }
                    } else {
                        int i7 = this.f10907w;
                        if (pointerId == i7) {
                            i7 = this.f10908x;
                        }
                        int findPointerIndex3 = motionEvent.findPointerIndex(i7);
                        if (findPointerIndex3 < 0) {
                            this.f10906v = true;
                            if (this.f10887c) {
                                this.f10886b.mo13759c(this);
                            }
                            return false;
                        }
                        this.f10907w = motionEvent.getPointerId(findPointerIndex3);
                        this.f10909y = true;
                        this.f10908x = -1;
                        this.f10890f = motionEvent.getX(findPointerIndex3);
                        this.f10891g = motionEvent.getY(findPointerIndex3);
                        return true;
                    }
            }
        } else {
            switch (action) {
                case 1:
                    m13765l();
                    return true;
                case 2:
                    m13776b(motionEvent);
                    if (this.f10899o / this.f10900p <= 0.67f || !this.f10886b.mo13763a(this)) {
                        return true;
                    }
                    this.f10888d.recycle();
                    this.f10888d = MotionEvent.obtain(motionEvent);
                    return true;
                case 3:
                    this.f10886b.mo13759c(this);
                    m13765l();
                    return true;
                case 4:
                default:
                    return true;
                case 5:
                    this.f10886b.mo13759c(this);
                    int i8 = this.f10907w;
                    int i9 = this.f10908x;
                    m13765l();
                    this.f10888d = MotionEvent.obtain(motionEvent);
                    if (!this.f10909y) {
                        i8 = i9;
                    }
                    this.f10907w = i8;
                    if (Build.VERSION.SDK_INT >= 8) {
                        this.f10908x = motionEvent.getPointerId(motionEvent.getActionIndex());
                    } else {
                        this.f10908x = motionEvent.getPointerId(1);
                    }
                    this.f10909y = false;
                    int findPointerIndex4 = motionEvent.findPointerIndex(this.f10907w);
                    if (findPointerIndex4 < 0 || this.f10907w == this.f10908x) {
                        int i10 = this.f10907w;
                        int i11 = this.f10908x;
                        if (i10 == i11) {
                            i11 = -1;
                        }
                        this.f10907w = motionEvent.getPointerId(m13778a(motionEvent, i11, findPointerIndex4));
                    }
                    m13776b(motionEvent);
                    this.f10887c = this.f10886b.mo13761b(this);
                    return true;
                case 6:
                    int pointerCount2 = motionEvent.getPointerCount();
                    int actionIndex2 = Build.VERSION.SDK_INT >= 8 ? motionEvent.getActionIndex() : 0;
                    int pointerId2 = motionEvent.getPointerId(actionIndex2);
                    if (pointerCount2 > 2) {
                        int i12 = this.f10907w;
                        if (pointerId2 == i12) {
                            int a7 = m13778a(motionEvent, this.f10908x, actionIndex2);
                            if (a7 >= 0) {
                                this.f10886b.mo13759c(this);
                                this.f10907w = motionEvent.getPointerId(a7);
                                this.f10909y = true;
                                this.f10888d = MotionEvent.obtain(motionEvent);
                                m13776b(motionEvent);
                                this.f10887c = this.f10886b.mo13761b(this);
                            } else {
                                z = true;
                            }
                        } else if (pointerId2 == this.f10908x) {
                            int a8 = m13778a(motionEvent, i12, actionIndex2);
                            if (a8 >= 0) {
                                this.f10886b.mo13759c(this);
                                this.f10908x = motionEvent.getPointerId(a8);
                                this.f10909y = false;
                                this.f10888d = MotionEvent.obtain(motionEvent);
                                m13776b(motionEvent);
                                this.f10887c = this.f10886b.mo13761b(this);
                            } else {
                                z = true;
                            }
                        }
                        this.f10888d.recycle();
                        this.f10888d = MotionEvent.obtain(motionEvent);
                        m13776b(motionEvent);
                    } else {
                        z = true;
                    }
                    if (!z) {
                        return true;
                    }
                    m13776b(motionEvent);
                    int i13 = this.f10907w;
                    if (pointerId2 == i13) {
                        i13 = this.f10908x;
                    }
                    int findPointerIndex5 = motionEvent.findPointerIndex(i13);
                    this.f10890f = motionEvent.getX(findPointerIndex5);
                    this.f10891g = motionEvent.getY(findPointerIndex5);
                    this.f10886b.mo13759c(this);
                    m13765l();
                    this.f10907w = i13;
                    this.f10909y = true;
                    return true;
            }
        }
    }

    /* renamed from: a */
    private int m13778a(MotionEvent motionEvent, int i, int i2) {
        int pointerCount = motionEvent.getPointerCount();
        int findPointerIndex = motionEvent.findPointerIndex(i);
        for (int i3 = 0; i3 < pointerCount; i3++) {
            if (!(i3 == i2 || i3 == findPointerIndex)) {
                float f = this.f10902r;
                float f2 = this.f10903s;
                float f3 = this.f10904t;
                float a = m13779a(motionEvent, i3);
                float b = m13775b(motionEvent, i3);
                if (a >= f && b >= f && a <= f2 && b <= f3) {
                    return i3;
                }
            }
        }
        return -1;
    }

    /* renamed from: a */
    private static float m13779a(MotionEvent motionEvent, int i) {
        if (i < 0) {
            return Float.MIN_VALUE;
        }
        if (i == 0) {
            return motionEvent.getRawX();
        }
        return motionEvent.getX(i) + (motionEvent.getRawX() - motionEvent.getX());
    }

    /* renamed from: b */
    private static float m13775b(MotionEvent motionEvent, int i) {
        if (i < 0) {
            return Float.MIN_VALUE;
        }
        if (i == 0) {
            return motionEvent.getRawY();
        }
        return motionEvent.getY(i) + (motionEvent.getRawY() - motionEvent.getY());
    }

    /* renamed from: b */
    private void m13776b(MotionEvent motionEvent) {
        MotionEvent motionEvent2 = this.f10889e;
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        this.f10889e = MotionEvent.obtain(motionEvent);
        this.f10896l = -1.0f;
        this.f10897m = -1.0f;
        this.f10898n = -1.0f;
        MotionEvent motionEvent3 = this.f10888d;
        int findPointerIndex = motionEvent3.findPointerIndex(this.f10907w);
        int findPointerIndex2 = motionEvent3.findPointerIndex(this.f10908x);
        int findPointerIndex3 = motionEvent.findPointerIndex(this.f10907w);
        int findPointerIndex4 = motionEvent.findPointerIndex(this.f10908x);
        if (findPointerIndex < 0 || findPointerIndex2 < 0 || findPointerIndex3 < 0 || findPointerIndex4 < 0) {
            this.f10906v = true;
            if (this.f10887c) {
                this.f10886b.mo13759c(this);
                return;
            }
            return;
        }
        float x = motionEvent3.getX(findPointerIndex);
        float y = motionEvent3.getY(findPointerIndex);
        float x2 = motionEvent3.getX(findPointerIndex2);
        float y2 = motionEvent3.getY(findPointerIndex2);
        float x3 = motionEvent.getX(findPointerIndex3);
        float y3 = motionEvent.getY(findPointerIndex3);
        float x4 = motionEvent.getX(findPointerIndex4) - x3;
        float y4 = motionEvent.getY(findPointerIndex4) - y3;
        this.f10892h = x2 - x;
        this.f10893i = y2 - y;
        this.f10894j = x4;
        this.f10895k = y4;
        this.f10890f = x3 + (x4 * 0.5f);
        this.f10891g = y3 + (y4 * 0.5f);
        this.f10901q = motionEvent.getEventTime() - motionEvent3.getEventTime();
        this.f10899o = motionEvent.getPressure(findPointerIndex3) + motionEvent.getPressure(findPointerIndex4);
        this.f10900p = motionEvent3.getPressure(findPointerIndex) + motionEvent3.getPressure(findPointerIndex2);
    }

    /* renamed from: l */
    private void m13765l() {
        MotionEvent motionEvent = this.f10888d;
        if (motionEvent != null) {
            motionEvent.recycle();
            this.f10888d = null;
        }
        MotionEvent motionEvent2 = this.f10889e;
        if (motionEvent2 != null) {
            motionEvent2.recycle();
            this.f10889e = null;
        }
        this.f10905u = false;
        this.f10887c = false;
        this.f10907w = -1;
        this.f10908x = -1;
        this.f10906v = false;
    }

    /* renamed from: b */
    public float m13777b() {
        return this.f10890f;
    }

    /* renamed from: c */
    public float m13774c() {
        return this.f10891g;
    }

    /* renamed from: d */
    public float m13773d() {
        if (this.f10896l == -1.0f) {
            float f = this.f10894j;
            float f2 = this.f10895k;
            this.f10896l = (float) Math.sqrt((f * f) + (f2 * f2));
        }
        return this.f10896l;
    }

    /* renamed from: e */
    public float m13772e() {
        return this.f10894j;
    }

    /* renamed from: f */
    public float m13771f() {
        return this.f10895k;
    }

    /* renamed from: g */
    public float m13770g() {
        if (this.f10897m == -1.0f) {
            float f = this.f10892h;
            float f2 = this.f10893i;
            this.f10897m = (float) Math.sqrt((f * f) + (f2 * f2));
        }
        return this.f10897m;
    }

    /* renamed from: h */
    public float m13769h() {
        return this.f10892h;
    }

    /* renamed from: i */
    public float m13768i() {
        return this.f10893i;
    }

    /* renamed from: j */
    public float m13767j() {
        if (this.f10898n == -1.0f) {
            this.f10898n = m13773d() / m13770g();
        }
        return this.f10898n;
    }

    /* renamed from: k */
    public long m13766k() {
        return this.f10901q;
    }
}
