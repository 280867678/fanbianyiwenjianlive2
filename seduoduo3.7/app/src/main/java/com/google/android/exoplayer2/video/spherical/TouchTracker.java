package com.google.android.exoplayer2.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.BinderThread;
import com.google.android.exoplayer2.video.spherical.OrientationListener;

/* loaded from: classes.dex */
public final class TouchTracker extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, OrientationListener.Listener {

    /* renamed from: c */
    public final Listener f19851c;

    /* renamed from: d */
    public final float f19852d;

    /* renamed from: e */
    public final GestureDetector f19853e;

    /* renamed from: a */
    public final PointF f19849a = new PointF();

    /* renamed from: b */
    public final PointF f19850b = new PointF();

    /* renamed from: f */
    public volatile float f19854f = 3.1415927f;

    /* loaded from: classes.dex */
    public interface Listener {
        /* renamed from: a */
        void mo25009a(PointF pointF);

        boolean onSingleTapUp(MotionEvent motionEvent);
    }

    public TouchTracker(Context context, Listener listener, float f) {
        this.f19851c = listener;
        this.f19852d = f;
        this.f19853e = new GestureDetector(context, this);
    }

    @Override // com.google.android.exoplayer2.video.spherical.OrientationListener.Listener
    @BinderThread
    /* renamed from: a */
    public void mo25010a(float[] fArr, float f) {
        this.f19854f = -f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f19849a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float x = (motionEvent2.getX() - this.f19849a.x) / this.f19852d;
        float y = motionEvent2.getY();
        PointF pointF = this.f19849a;
        float f3 = (y - pointF.y) / this.f19852d;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d = this.f19854f;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        PointF pointF2 = this.f19850b;
        pointF2.x -= (cos * x) - (sin * f3);
        pointF2.y += (sin * x) + (cos * f3);
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, pointF2.y));
        this.f19851c.mo25009a(this.f19850b);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f19851c.onSingleTapUp(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f19853e.onTouchEvent(motionEvent);
    }
}
