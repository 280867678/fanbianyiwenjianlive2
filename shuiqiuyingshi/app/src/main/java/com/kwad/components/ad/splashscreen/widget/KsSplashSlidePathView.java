package com.kwad.components.ad.splashscreen.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageView;

/* loaded from: classes6.dex */
public class KsSplashSlidePathView extends ImageView {

    /* renamed from: a  reason: collision with root package name */
    private Path f2458a;

    /* renamed from: b  reason: collision with root package name */
    private Paint f2459b;
    private float c;
    private float d;
    private float e;
    private float f;
    private int g = Color.parseColor("#66ffffff");
    private a h;
    private GestureDetector i;

    /* loaded from: classes6.dex */
    public interface a {
        void a();

        void a(float f, float f2, float f3, float f4);
    }

    public KsSplashSlidePathView(Context context) {
        super(context);
        a();
    }

    public KsSplashSlidePathView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    private void a() {
        this.f2458a = new Path();
        Paint paint = new Paint();
        this.f2459b = paint;
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.f2459b.setStrokeWidth(com.kwad.sdk.b.kwai.a.a(getContext(), 15.0f));
        this.f2459b.setStyle(Paint.Style.STROKE);
        this.f2459b.setColor(this.g);
        this.f2459b.setDither(true);
        this.i = new GestureDetector(new GestureDetector.OnGestureListener() { // from class: com.kwad.components.ad.splashscreen.widget.KsSplashSlidePathView.1
            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onShowPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent motionEvent) {
                if (KsSplashSlidePathView.this.h != null) {
                    KsSplashSlidePathView.this.h.a();
                    return true;
                }
                return false;
            }
        });
    }

    private void a(float f, float f2) {
        float abs = Math.abs(f - this.e);
        float abs2 = Math.abs(f2 - this.f);
        if (abs >= 3.0f || abs2 >= 3.0f) {
            Path path = this.f2458a;
            float f3 = this.e;
            float f4 = this.f;
            path.quadTo(f3, f4, (f + f3) / 2.0f, (f2 + f4) / 2.0f);
            this.e = f;
            this.f = f2;
        }
    }

    private void a(MotionEvent motionEvent) {
        if (this.i.onTouchEvent(motionEvent)) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2458a.reset();
            this.c = motionEvent.getX();
            float y = motionEvent.getY();
            this.d = y;
            float f = this.c;
            this.e = f;
            this.f = y;
            this.f2458a.moveTo(f, y);
            invalidate();
            if (this.h != null) {
            }
        } else if (actionMasked != 1) {
            if (actionMasked != 2) {
                return;
            }
            a(motionEvent.getX(), motionEvent.getY());
            invalidate();
        } else {
            this.f2458a.reset();
            invalidate();
            a aVar = this.h;
            if (aVar == null) {
                return;
            }
            aVar.a(this.c, this.d, motionEvent.getX(), motionEvent.getY());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f2458a, this.f2459b);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        a(motionEvent);
        return true;
    }

    public void setOnSlideTouchListener(a aVar) {
        this.h = aVar;
    }
}
