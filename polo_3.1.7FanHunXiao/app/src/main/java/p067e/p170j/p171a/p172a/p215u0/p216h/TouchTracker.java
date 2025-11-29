package p067e.p170j.p171a.p172a.p215u0.p216h;

import android.content.Context;
import android.graphics.PointF;
import android.support.annotation.BinderThread;
import android.support.annotation.Nullable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: e.j.a.a.u0.h.h */
/* loaded from: classes.dex */
public class TouchTracker extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener {

    /* renamed from: d */
    public final AbstractC4615a f16196d;

    /* renamed from: e */
    public final float f16197e;

    /* renamed from: f */
    public final GestureDetector f16198f;
    @Nullable

    /* renamed from: h */
    public SingleTapListener f16200h;

    /* renamed from: b */
    public final PointF f16194b = new PointF();

    /* renamed from: c */
    public final PointF f16195c = new PointF();

    /* renamed from: g */
    public volatile float f16199g = 3.1415927f;

    /* compiled from: TouchTracker.java */
    /* renamed from: e.j.a.a.u0.h.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC4615a {
        /* renamed from: a */
        void mo6589a(PointF pointF);
    }

    public TouchTracker(Context context, AbstractC4615a aVar, float f) {
        this.f16196d = aVar;
        this.f16197e = f;
        this.f16198f = new GestureDetector(context, this);
    }

    /* renamed from: a */
    public void m6590a(@Nullable SingleTapListener gVar) {
        this.f16200h = gVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f16194b.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float x = (motionEvent2.getX() - this.f16194b.x) / this.f16197e;
        float y = motionEvent2.getY();
        PointF pointF = this.f16194b;
        float f3 = (y - pointF.y) / this.f16197e;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d = this.f16199g;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        PointF pointF2 = this.f16195c;
        pointF2.x -= (cos * x) - (sin * f3);
        pointF2.y += (sin * x) + (cos * f3);
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, pointF2.y));
        this.f16196d.mo6589a(this.f16195c);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        SingleTapListener gVar = this.f16200h;
        if (gVar != null) {
            return gVar.onSingleTapUp(motionEvent);
        }
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f16198f.onTouchEvent(motionEvent);
    }

    @BinderThread
    /* renamed from: a */
    public void m6591a(float f) {
        this.f16199g = -f;
    }
}
