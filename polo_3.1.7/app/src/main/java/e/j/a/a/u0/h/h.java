package e.j.a.a.u0.h;

import android.content.Context;
import android.graphics.PointF;
import android.support.annotation.BinderThread;
import android.support.annotation.Nullable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: TouchTracker.java */
/* loaded from: classes.dex */
public class h extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener {

    /* renamed from: d  reason: collision with root package name */
    public final a f10666d;

    /* renamed from: e  reason: collision with root package name */
    public final float f10667e;

    /* renamed from: f  reason: collision with root package name */
    public final GestureDetector f10668f;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public g f10670h;

    /* renamed from: b  reason: collision with root package name */
    public final PointF f10664b = new PointF();

    /* renamed from: c  reason: collision with root package name */
    public final PointF f10665c = new PointF();

    /* renamed from: g  reason: collision with root package name */
    public volatile float f10669g = 3.1415927f;

    /* compiled from: TouchTracker.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(PointF pointF);
    }

    public h(Context context, a aVar, float f2) {
        this.f10666d = aVar;
        this.f10667e = f2;
        this.f10668f = new GestureDetector(context, this);
    }

    public void a(@Nullable g gVar) {
        this.f10670h = gVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f10664b.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        float x = (motionEvent2.getX() - this.f10664b.x) / this.f10667e;
        float y = motionEvent2.getY();
        PointF pointF = this.f10664b;
        float f4 = (y - pointF.y) / this.f10667e;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d2 = this.f10669g;
        float cos = (float) Math.cos(d2);
        float sin = (float) Math.sin(d2);
        PointF pointF2 = this.f10665c;
        pointF2.x -= (cos * x) - (sin * f4);
        pointF2.y += (sin * x) + (cos * f4);
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, pointF2.y));
        this.f10666d.a(this.f10665c);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        g gVar = this.f10670h;
        if (gVar != null) {
            return gVar.onSingleTapUp(motionEvent);
        }
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f10668f.onTouchEvent(motionEvent);
    }

    @BinderThread
    public void a(float f2) {
        this.f10669g = -f2;
    }
}
