package tencent.p027a7;

import android.content.Context;
import android.graphics.PointF;
import android.opengl.Matrix;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import tencent.p027a7.OrientationListener;

/* renamed from: tencent.a7.k */
/* loaded from: classes.dex */
public final class TouchTracker extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, OrientationListener.AbstractC0851a {

    /* renamed from: c */
    public final AbstractC0855a f5416c;

    /* renamed from: d */
    public final float f5417d;

    /* renamed from: e */
    public final GestureDetector f5418e;

    /* renamed from: a */
    public final PointF f5414a = new PointF();

    /* renamed from: b */
    public final PointF f5415b = new PointF();

    /* renamed from: f */
    public volatile float f5419f = 3.1415927f;

    /* compiled from: TouchTracker.java */
    /* renamed from: tencent.a7.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC0855a {
    }

    public TouchTracker(Context context, AbstractC0855a aVar, float f) {
        this.f5416c = aVar;
        this.f5417d = f;
        this.f5418e = new GestureDetector(context, this);
    }

    @Override // tencent.p027a7.OrientationListener.AbstractC0851a
    /* renamed from: a */
    public void mo9907a(float[] fArr, float f) {
        this.f5419f = -f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f5414a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float x = (motionEvent2.getX() - this.f5414a.x) / this.f5417d;
        float y = motionEvent2.getY();
        PointF pointF = this.f5414a;
        float f3 = (y - pointF.y) / this.f5417d;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d = this.f5419f;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        PointF pointF2 = this.f5415b;
        pointF2.x -= (cos * x) - (sin * f3);
        float f4 = (cos * f3) + (sin * x) + pointF2.y;
        pointF2.y = f4;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f4));
        AbstractC0855a aVar = this.f5416c;
        PointF pointF3 = this.f5415b;
        SphericalGLSurfaceView.C0332a aVar2 = (SphericalGLSurfaceView.C0332a) aVar;
        synchronized (aVar2) {
            aVar2.f1909g = pointF3.y;
            aVar2.m11912b();
            Matrix.setRotateM(aVar2.f1908f, 0, -pointF3.x, 0.0f, 1.0f, 0.0f);
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return SphericalGLSurfaceView.this.performClick();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f5418e.onTouchEvent(motionEvent);
    }
}
