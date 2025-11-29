package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;

/* renamed from: com.amap.api.a.a.r */
/* loaded from: classes.dex */
public class HoverGestureDetectorAbstract extends AbstractTwoFingerGestureDetector {

    /* renamed from: l */
    private static final PointF f10872l = new PointF();

    /* renamed from: m */
    private final AbstractC2213a f10873m;

    /* renamed from: n */
    private boolean f10874n;

    /* renamed from: o */
    private PointF f10875o;

    /* renamed from: p */
    private PointF f10876p;

    /* renamed from: q */
    private PointF f10877q = new PointF();

    /* renamed from: r */
    private PointF f10878r = new PointF();

    /* compiled from: HoverGestureDetectorAbstract.java */
    /* renamed from: com.amap.api.a.a.r$a */
    /* loaded from: classes.dex */
    public interface AbstractC2213a {
        /* renamed from: a */
        boolean mo13788a(HoverGestureDetectorAbstract rVar);

        /* renamed from: b */
        boolean mo13787b(HoverGestureDetectorAbstract rVar);

        /* renamed from: c */
        void mo13786c(HoverGestureDetectorAbstract rVar);
    }

    public HoverGestureDetectorAbstract(Context context, AbstractC2213a aVar) {
        super(context);
        this.f10873m = aVar;
    }

    @Override // com.amap.api.p213a.p214a.BaseGestureDetector
    /* renamed from: a */
    protected void mo13756a(int i, MotionEvent motionEvent) {
        if (i != 2) {
            switch (i) {
                case 5:
                    mo13757a();
                    this.f10867g = MotionEvent.obtain(motionEvent);
                    this.f10871k = 0L;
                    mo13755a(motionEvent);
                    this.f10874n = m13795b(motionEvent);
                    if (!this.f10874n) {
                        this.f10866f = this.f10873m.mo13787b(this);
                        return;
                    }
                    return;
                case 6:
                    boolean z = this.f10874n;
                    return;
                default:
                    return;
            }
        } else if (this.f10874n) {
            this.f10874n = m13795b(motionEvent);
            if (!this.f10874n) {
                this.f10866f = this.f10873m.mo13787b(this);
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.BaseGestureDetector
    /* renamed from: b */
    protected void mo13754b(int i, MotionEvent motionEvent) {
        if (i != 6) {
            switch (i) {
                case 2:
                    mo13755a(motionEvent);
                    if (this.f10869i / this.f10870j > 0.67f && this.f10873m.mo13788a(this)) {
                        this.f10867g.recycle();
                        this.f10867g = MotionEvent.obtain(motionEvent);
                        return;
                    }
                    return;
                case 3:
                    if (!this.f10874n) {
                        this.f10873m.mo13786c(this);
                    }
                    mo13757a();
                    return;
                default:
                    return;
            }
        } else {
            mo13755a(motionEvent);
            if (!this.f10874n) {
                this.f10873m.mo13786c(this);
            }
            mo13757a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.amap.api.p213a.p214a.BaseGestureDetector
    /* renamed from: a */
    public void mo13757a() {
        super.mo13757a();
        this.f10874n = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.amap.api.p213a.p214a.AbstractTwoFingerGestureDetector, com.amap.api.p213a.p214a.BaseGestureDetector
    /* renamed from: a */
    public void mo13755a(MotionEvent motionEvent) {
        super.mo13755a(motionEvent);
        MotionEvent motionEvent2 = this.f10867g;
        this.f10875o = m13790d(motionEvent);
        this.f10876p = m13790d(motionEvent2);
        this.f10878r = this.f10867g.getPointerCount() != motionEvent.getPointerCount() ? f10872l : new PointF(this.f10875o.x - this.f10876p.x, this.f10875o.y - this.f10876p.y);
        this.f10877q.x += this.f10878r.x;
        this.f10877q.y += this.f10878r.y;
    }

    /* renamed from: d */
    public PointF m13789d() {
        return this.f10878r;
    }
}
