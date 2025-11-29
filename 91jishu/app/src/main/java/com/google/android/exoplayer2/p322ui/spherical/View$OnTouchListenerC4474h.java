package com.google.android.exoplayer2.p322ui.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.exoplayer2.p322ui.spherical.C4468d;

/* renamed from: com.google.android.exoplayer2.ui.spherical.h */
/* loaded from: classes.dex */
class View$OnTouchListenerC4474h extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, C4468d.AbstractC4469a {

    /* renamed from: c */
    private final AbstractC4475a f17303c;

    /* renamed from: d */
    private final float f17304d;

    /* renamed from: e */
    private final GestureDetector f17305e;

    /* renamed from: g */
    private AbstractC4473g f17307g;

    /* renamed from: a */
    private final PointF f17301a = new PointF();

    /* renamed from: b */
    private final PointF f17302b = new PointF();

    /* renamed from: f */
    private volatile float f17306f = 3.1415927f;

    /* renamed from: com.google.android.exoplayer2.ui.spherical.h$a */
    /* loaded from: classes.dex */
    interface AbstractC4475a {
        /* renamed from: b */
        void mo11257b(PointF pointF);
    }

    public View$OnTouchListenerC4474h(Context context, AbstractC4475a abstractC4475a, float f) {
        this.f17303c = abstractC4475a;
        this.f17304d = f;
        this.f17305e = new GestureDetector(context, this);
    }

    @Override // com.google.android.exoplayer2.p322ui.spherical.C4468d.AbstractC4469a
    /* renamed from: a */
    public void mo11259a(float[] fArr, float f) {
        this.f17306f = -f;
    }

    /* renamed from: b */
    public void m11258b(AbstractC4473g abstractC4473g) {
        this.f17307g = abstractC4473g;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f17301a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float x = (motionEvent2.getX() - this.f17301a.x) / this.f17304d;
        float y = motionEvent2.getY();
        PointF pointF = this.f17301a;
        float f3 = (y - pointF.y) / this.f17304d;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d = this.f17306f;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        PointF pointF2 = this.f17302b;
        pointF2.x -= (cos * x) - (sin * f3);
        float f4 = pointF2.y + (sin * x) + (cos * f3);
        pointF2.y = f4;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f4));
        this.f17303c.mo11257b(this.f17302b);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        AbstractC4473g abstractC4473g = this.f17307g;
        if (abstractC4473g != null) {
            return abstractC4473g.onSingleTapUp(motionEvent);
        }
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f17305e.onTouchEvent(motionEvent);
    }
}
