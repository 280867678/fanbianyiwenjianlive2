package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;

/* renamed from: com.amap.api.a.a.s */
/* loaded from: classes.dex */
public class MoveGestureDetector extends BaseGestureDetector {

    /* renamed from: a */
    private static final PointF f10879a = new PointF();

    /* renamed from: b */
    private final AbstractC2214a f10880b;

    /* renamed from: c */
    private PointF f10881c;

    /* renamed from: d */
    private PointF f10882d;

    /* renamed from: l */
    private PointF f10883l = new PointF();

    /* renamed from: m */
    private PointF f10884m = new PointF();

    /* compiled from: MoveGestureDetector.java */
    /* renamed from: com.amap.api.a.a.s$a */
    /* loaded from: classes.dex */
    public interface AbstractC2214a {
        /* renamed from: a */
        boolean mo13784a(MoveGestureDetector sVar);

        /* renamed from: b */
        boolean mo13783b(MoveGestureDetector sVar);

        /* renamed from: c */
        void mo13782c(MoveGestureDetector sVar);
    }

    public MoveGestureDetector(Context context, AbstractC2214a aVar) {
        super(context);
        this.f10880b = aVar;
    }

    @Override // com.amap.api.p213a.p214a.BaseGestureDetector
    /* renamed from: a */
    protected void mo13756a(int i, MotionEvent motionEvent) {
        if (i == 0) {
            mo13757a();
            this.f10867g = MotionEvent.obtain(motionEvent);
            this.f10871k = 0L;
            mo13755a(motionEvent);
        } else if (i == 2) {
            this.f10866f = this.f10880b.mo13783b(this);
        } else if (i == 5) {
            if (this.f10867g != null) {
                this.f10867g.recycle();
            }
            this.f10867g = MotionEvent.obtain(motionEvent);
            mo13755a(motionEvent);
        }
    }

    @Override // com.amap.api.p213a.p214a.BaseGestureDetector
    /* renamed from: b */
    protected void mo13754b(int i, MotionEvent motionEvent) {
        switch (i) {
            case 1:
            case 3:
                this.f10880b.mo13782c(this);
                mo13757a();
                return;
            case 2:
                mo13755a(motionEvent);
                if (this.f10869i / this.f10870j > 0.67f && motionEvent.getPointerCount() <= 1 && this.f10880b.mo13784a(this)) {
                    this.f10867g.recycle();
                    this.f10867g = MotionEvent.obtain(motionEvent);
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.amap.api.p213a.p214a.BaseGestureDetector
    /* renamed from: a */
    public void mo13755a(MotionEvent motionEvent) {
        super.mo13755a(motionEvent);
        MotionEvent motionEvent2 = this.f10867g;
        this.f10881c = m13790d(motionEvent);
        this.f10882d = m13790d(motionEvent2);
        boolean z = this.f10867g.getPointerCount() != motionEvent.getPointerCount();
        this.f10884m = z ? f10879a : new PointF(this.f10881c.x - this.f10882d.x, this.f10881c.y - this.f10882d.y);
        if (z) {
            this.f10867g.recycle();
            this.f10867g = MotionEvent.obtain(motionEvent);
        }
        this.f10883l.x += this.f10884m.x;
        this.f10883l.y += this.f10884m.y;
    }

    /* renamed from: d */
    public PointF m13785d() {
        return this.f10884m;
    }
}
