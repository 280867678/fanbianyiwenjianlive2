package com.google.android.exoplayer2.p327ui.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.exoplayer2.p327ui.spherical.C4541d;

/* renamed from: com.google.android.exoplayer2.ui.spherical.h */
/* loaded from: classes.dex */
class View$OnTouchListenerC4547h extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, C4541d.AbstractC4542a {

    /* renamed from: c */
    private final AbstractC4548a f17476c;

    /* renamed from: d */
    private final float f17477d;

    /* renamed from: e */
    private final GestureDetector f17478e;

    /* renamed from: g */
    private AbstractC4546g f17480g;

    /* renamed from: a */
    private final PointF f17474a = new PointF();

    /* renamed from: b */
    private final PointF f17475b = new PointF();

    /* renamed from: f */
    private volatile float f17479f = 3.1415927f;

    /* renamed from: com.google.android.exoplayer2.ui.spherical.h$a */
    /* loaded from: classes.dex */
    interface AbstractC4548a {
        /* renamed from: b */
        void mo12167b(PointF pointF);
    }

    public View$OnTouchListenerC4547h(Context context, AbstractC4548a abstractC4548a, float f) {
        this.f17476c = abstractC4548a;
        this.f17477d = f;
        this.f17478e = new GestureDetector(context, this);
    }

    @Override // com.google.android.exoplayer2.p327ui.spherical.C4541d.AbstractC4542a
    /* renamed from: a */
    public void mo12169a(float[] fArr, float f) {
        this.f17479f = -f;
    }

    /* renamed from: b */
    public void m12168b(AbstractC4546g abstractC4546g) {
        this.f17480g = abstractC4546g;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f17474a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float x = (motionEvent2.getX() - this.f17474a.x) / this.f17477d;
        float y = motionEvent2.getY();
        PointF pointF = this.f17474a;
        float f3 = (y - pointF.y) / this.f17477d;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d = this.f17479f;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        PointF pointF2 = this.f17475b;
        pointF2.x -= (cos * x) - (sin * f3);
        float f4 = pointF2.y + (sin * x) + (cos * f3);
        pointF2.y = f4;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f4));
        this.f17476c.mo12167b(this.f17475b);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        AbstractC4546g abstractC4546g = this.f17480g;
        if (abstractC4546g != null) {
            return abstractC4546g.onSingleTapUp(motionEvent);
        }
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f17478e.onTouchEvent(motionEvent);
    }
}
