package com.google.android.exoplayer2.p323ui.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.exoplayer2.p323ui.spherical.C4446d;

/* renamed from: com.google.android.exoplayer2.ui.spherical.h */
/* loaded from: classes.dex */
class View$OnTouchListenerC4452h extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, C4446d.AbstractC4447a {

    /* renamed from: c */
    private final AbstractC4453a f17290c;

    /* renamed from: d */
    private final float f17291d;

    /* renamed from: e */
    private final GestureDetector f17292e;

    /* renamed from: g */
    private AbstractC4451g f17294g;

    /* renamed from: a */
    private final PointF f17288a = new PointF();

    /* renamed from: b */
    private final PointF f17289b = new PointF();

    /* renamed from: f */
    private volatile float f17293f = 3.1415927f;

    /* renamed from: com.google.android.exoplayer2.ui.spherical.h$a */
    /* loaded from: classes.dex */
    interface AbstractC4453a {
        /* renamed from: b */
        void mo15675b(PointF pointF);
    }

    public View$OnTouchListenerC4452h(Context context, AbstractC4453a abstractC4453a, float f) {
        this.f17290c = abstractC4453a;
        this.f17291d = f;
        this.f17292e = new GestureDetector(context, this);
    }

    @Override // com.google.android.exoplayer2.p323ui.spherical.C4446d.AbstractC4447a
    /* renamed from: a */
    public void mo15674a(float[] fArr, float f) {
        this.f17293f = -f;
    }

    /* renamed from: b */
    public void mo15694b(AbstractC4451g abstractC4451g) {
        this.f17294g = abstractC4451g;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f17288a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float x = (motionEvent2.getX() - this.f17288a.x) / this.f17291d;
        float y = motionEvent2.getY();
        PointF pointF = this.f17288a;
        float f3 = (y - pointF.y) / this.f17291d;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d = this.f17293f;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        PointF pointF2 = this.f17289b;
        pointF2.x -= (cos * x) - (sin * f3);
        float f4 = pointF2.y + (sin * x) + (cos * f3);
        pointF2.y = f4;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f4));
        this.f17290c.mo15675b(this.f17289b);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        AbstractC4451g abstractC4451g = this.f17294g;
        if (abstractC4451g != null) {
            return abstractC4451g.onSingleTapUp(motionEvent);
        }
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f17292e.onTouchEvent(motionEvent);
    }
}
