package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* renamed from: com.amap.api.a.a.p */
/* loaded from: classes.dex */
public abstract class AbstractTwoFingerGestureDetector extends BaseGestureDetector {

    /* renamed from: a */
    protected float f10852a;

    /* renamed from: b */
    protected float f10853b;

    /* renamed from: c */
    protected float f10854c;

    /* renamed from: d */
    protected float f10855d;

    /* renamed from: l */
    private final float f10856l;

    /* renamed from: m */
    private float f10857m;

    /* renamed from: n */
    private float f10858n;

    /* renamed from: o */
    private float f10859o;

    /* renamed from: p */
    private float f10860p;

    /* renamed from: q */
    private float f10861q = 0.0f;

    /* renamed from: r */
    private float f10862r = 0.0f;

    /* renamed from: s */
    private float f10863s = 0.0f;

    /* renamed from: t */
    private float f10864t = 0.0f;

    public AbstractTwoFingerGestureDetector(Context context) {
        super(context);
        this.f10856l = ViewConfiguration.get(context).getScaledEdgeSlop();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.amap.api.p213a.p214a.BaseGestureDetector
    /* renamed from: a */
    public void mo13755a(MotionEvent motionEvent) {
        super.mo13755a(motionEvent);
        MotionEvent motionEvent2 = this.f10867g;
        int pointerCount = this.f10867g.getPointerCount();
        int pointerCount2 = motionEvent.getPointerCount();
        if (pointerCount2 == 2 && pointerCount2 == pointerCount) {
            this.f10859o = -1.0f;
            this.f10860p = -1.0f;
            float x = motionEvent2.getX(0);
            float y = motionEvent2.getY(0);
            float x2 = motionEvent2.getX(1);
            float y2 = motionEvent2.getY(1);
            this.f10852a = x2 - x;
            this.f10853b = y2 - y;
            float x3 = motionEvent.getX(0);
            float y3 = motionEvent.getY(0);
            float x4 = motionEvent.getX(1);
            float y4 = motionEvent.getY(1);
            this.f10854c = x4 - x3;
            this.f10855d = y4 - y3;
            this.f10861q = x3 - x;
            this.f10862r = y3 - y;
            this.f10863s = x4 - x2;
            this.f10864t = y4 - y2;
        }
    }

    /* renamed from: a */
    public PointF m13797a(int i) {
        if (i == 0) {
            return new PointF(this.f10861q, this.f10862r);
        }
        return new PointF(this.f10863s, this.f10864t);
    }

    /* renamed from: a */
    protected static float m13796a(MotionEvent motionEvent, int i) {
        float x = motionEvent.getX() - motionEvent.getRawX();
        if (i < motionEvent.getPointerCount()) {
            return motionEvent.getX(i) + x;
        }
        return 0.0f;
    }

    /* renamed from: b */
    protected static float m13794b(MotionEvent motionEvent, int i) {
        float y = motionEvent.getY() - motionEvent.getRawY();
        if (i < motionEvent.getPointerCount()) {
            return motionEvent.getY(i) + y;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public boolean m13795b(MotionEvent motionEvent) {
        DisplayMetrics displayMetrics = this.f10865e.getResources().getDisplayMetrics();
        this.f10857m = displayMetrics.widthPixels - this.f10856l;
        float f = this.f10856l;
        this.f10858n = displayMetrics.heightPixels - f;
        float f2 = this.f10857m;
        float f3 = this.f10858n;
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        float a = m13796a(motionEvent, 1);
        float b = m13794b(motionEvent, 1);
        boolean z = rawX < f || rawY < f || rawX > f2 || rawY > f3;
        boolean z2 = a < f || b < f || a > f2 || b > f3;
        return (z && z2) || z || z2;
    }
}
