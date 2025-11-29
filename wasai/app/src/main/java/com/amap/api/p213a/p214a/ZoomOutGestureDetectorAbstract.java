package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;

/* renamed from: com.amap.api.a.a.v */
/* loaded from: classes.dex */
public class ZoomOutGestureDetectorAbstract extends AbstractTwoFingerGestureDetector {

    /* renamed from: n */
    private static final PointF f10910n = new PointF();

    /* renamed from: l */
    private final AbstractC2217a f10911l;

    /* renamed from: m */
    private boolean f10912m;

    /* renamed from: o */
    private PointF f10913o;

    /* renamed from: p */
    private PointF f10914p;

    /* renamed from: q */
    private PointF f10915q = new PointF();

    /* renamed from: r */
    private PointF f10916r = new PointF();

    /* compiled from: ZoomOutGestureDetectorAbstract.java */
    /* renamed from: com.amap.api.a.a.v$a */
    /* loaded from: classes.dex */
    public interface AbstractC2217a {
        /* renamed from: a */
        boolean mo13751a(ZoomOutGestureDetectorAbstract vVar);

        /* renamed from: b */
        void mo13750b(ZoomOutGestureDetectorAbstract vVar);
    }

    /* compiled from: ZoomOutGestureDetectorAbstract.java */
    /* renamed from: com.amap.api.a.a.v$b */
    /* loaded from: classes.dex */
    public static class C2218b implements AbstractC2217a {
        @Override // com.amap.api.p213a.p214a.ZoomOutGestureDetectorAbstract.AbstractC2217a
        /* renamed from: a */
        public boolean mo13751a(ZoomOutGestureDetectorAbstract vVar) {
            return true;
        }

        @Override // com.amap.api.p213a.p214a.ZoomOutGestureDetectorAbstract.AbstractC2217a
        /* renamed from: b */
        public void mo13750b(ZoomOutGestureDetectorAbstract vVar) {
        }
    }

    public ZoomOutGestureDetectorAbstract(Context context, AbstractC2217a aVar) {
        super(context);
        this.f10911l = aVar;
    }

    @Override // com.amap.api.p213a.p214a.BaseGestureDetector
    /* renamed from: a */
    protected void mo13756a(int i, MotionEvent motionEvent) {
        if (i == 5) {
            mo13757a();
            this.f10867g = MotionEvent.obtain(motionEvent);
            this.f10871k = 0L;
            mo13755a(motionEvent);
            this.f10912m = m13795b(motionEvent);
            if (!this.f10912m) {
                this.f10866f = this.f10911l.mo13751a(this);
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.BaseGestureDetector
    /* renamed from: b */
    protected void mo13754b(int i, MotionEvent motionEvent) {
        if (i == 3) {
            mo13757a();
        } else if (i == 6) {
            mo13755a(motionEvent);
            if (!this.f10912m) {
                this.f10911l.mo13750b(this);
            }
            mo13757a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.amap.api.p213a.p214a.BaseGestureDetector
    /* renamed from: a */
    public void mo13757a() {
        super.mo13757a();
        this.f10912m = false;
        PointF pointF = this.f10915q;
        pointF.x = 0.0f;
        PointF pointF2 = this.f10916r;
        pointF2.x = 0.0f;
        pointF.y = 0.0f;
        pointF2.y = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.amap.api.p213a.p214a.AbstractTwoFingerGestureDetector, com.amap.api.p213a.p214a.BaseGestureDetector
    /* renamed from: a */
    public void mo13755a(MotionEvent motionEvent) {
        super.mo13755a(motionEvent);
        MotionEvent motionEvent2 = this.f10867g;
        this.f10913o = m13790d(motionEvent);
        this.f10914p = m13790d(motionEvent2);
        this.f10916r = this.f10867g.getPointerCount() != motionEvent.getPointerCount() ? f10910n : new PointF(this.f10913o.x - this.f10914p.x, this.f10913o.y - this.f10914p.y);
        this.f10915q.x += this.f10916r.x;
        this.f10915q.y += this.f10916r.y;
    }

    /* renamed from: d */
    public float m13753d() {
        return this.f10915q.x;
    }

    /* renamed from: e */
    public float m13752e() {
        return this.f10915q.y;
    }
}
