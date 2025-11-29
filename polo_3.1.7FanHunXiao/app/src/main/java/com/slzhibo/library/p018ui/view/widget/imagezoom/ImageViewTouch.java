package com.slzhibo.library.p018ui.view.widget.imagezoom;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewConfiguration;

/* renamed from: com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouch */
/* loaded from: classes2.dex */
public class ImageViewTouch extends ImageViewTouchBase {

    /* renamed from: D */
    public float f8686D;

    /* renamed from: E */
    public ScaleGestureDetector f8687E;

    /* renamed from: F */
    public GestureDetector f8688F;

    /* renamed from: G */
    public int f8689G;

    /* renamed from: H */
    public GestureDetector.OnGestureListener f8690H;

    /* renamed from: I */
    public ScaleGestureDetector.OnScaleGestureListener f8691I;

    /* renamed from: J */
    public boolean f8692J = true;

    /* renamed from: K */
    public boolean f8693K = true;

    /* renamed from: L */
    public boolean f8694L = true;

    /* renamed from: M */
    public AbstractC2900b f8695M;

    /* renamed from: N */
    public AbstractC2901c f8696N;

    /* renamed from: O */
    public long f8697O;

    /* renamed from: com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouch$a */
    /* loaded from: classes2.dex */
    public class C2899a extends GestureDetector.SimpleOnGestureListener {
        public C2899a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (ImageViewTouchBase.f8701C) {
                Log.i("ImageViewTouchBase", "onDoubleTap. double tap enabled? " + ImageViewTouch.this.f8692J);
            }
            ImageViewTouch imageViewTouch = ImageViewTouch.this;
            if (imageViewTouch.f8692J) {
                if (Build.VERSION.SDK_INT >= 19 && imageViewTouch.f8687E.isQuickScaleEnabled()) {
                    return true;
                }
                ImageViewTouch imageViewTouch2 = ImageViewTouch.this;
                imageViewTouch2.f8708f = true;
                float scale = imageViewTouch2.getScale();
                ImageViewTouch imageViewTouch3 = ImageViewTouch.this;
                ImageViewTouch.this.m13878a(Math.min(ImageViewTouch.this.getMaxScale(), Math.max(imageViewTouch3.m13889c(scale, imageViewTouch3.getMaxScale(), ImageViewTouch.this.getMinScale()), ImageViewTouch.this.getMinScale())), motionEvent.getX(), motionEvent.getY(), ImageViewTouch.this.f8718p);
            }
            if (ImageViewTouch.this.f8695M != null) {
                ImageViewTouch.this.f8695M.m13885a();
            }
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            if (ImageViewTouchBase.f8701C) {
                Log.i("ImageViewTouchBase", "onDown");
            }
            ImageViewTouch.this.m13852e();
            return ImageViewTouch.this.m13895a(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (!ImageViewTouch.this.f8694L || motionEvent == null || motionEvent2 == null || motionEvent.getPointerCount() > 1 || motionEvent2.getPointerCount() > 1 || ImageViewTouch.this.f8687E.isInProgress()) {
                return false;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            ImageViewTouch imageViewTouch = ImageViewTouch.this;
            if (uptimeMillis - imageViewTouch.f8697O > 150) {
                return imageViewTouch.m13894a(motionEvent, motionEvent2, f, f2);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (ImageViewTouch.this.isLongClickable() && !ImageViewTouch.this.f8687E.isInProgress()) {
                ImageViewTouch.this.setPressed(true);
                ImageViewTouch.this.performLongClick();
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (ImageViewTouch.this.f8694L && motionEvent != null && motionEvent2 != null && motionEvent.getPointerCount() <= 1 && motionEvent2.getPointerCount() <= 1 && !ImageViewTouch.this.f8687E.isInProgress()) {
                return ImageViewTouch.this.m13891b(motionEvent, motionEvent2, f, f2);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (ImageViewTouch.this.f8696N != null) {
                ImageViewTouch.this.f8696N.mo13753a();
            }
            return ImageViewTouch.this.m13892b(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return ImageViewTouch.this.m13888c(motionEvent);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouch$b */
    /* loaded from: classes2.dex */
    public interface AbstractC2900b {
        /* renamed from: a */
        void m13885a();
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouch$c */
    /* loaded from: classes2.dex */
    public interface AbstractC2901c {
        /* renamed from: a */
        void mo13753a();
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouch$d */
    /* loaded from: classes2.dex */
    public class C2902d extends ScaleGestureDetector.SimpleOnScaleGestureListener {

        /* renamed from: b */
        public boolean f8699b = false;

        public C2902d() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float currentSpan = scaleGestureDetector.getCurrentSpan() - scaleGestureDetector.getPreviousSpan();
            float scale = ImageViewTouch.this.getScale() * scaleGestureDetector.getScaleFactor();
            ImageViewTouch imageViewTouch = ImageViewTouch.this;
            if (imageViewTouch.f8693K) {
                if (this.f8699b && currentSpan != 0.0f) {
                    imageViewTouch.f8708f = true;
                    ImageViewTouch.this.m13861b(Math.min(imageViewTouch.getMaxScale(), Math.max(scale, ImageViewTouch.this.getMinScale() - 0.1f)), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                    ImageViewTouch imageViewTouch2 = ImageViewTouch.this;
                    imageViewTouch2.f8689G = 1;
                    imageViewTouch2.invalidate();
                    return true;
                } else if (!this.f8699b) {
                    this.f8699b = true;
                }
            }
            return true;
        }
    }

    public ImageViewTouch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: b */
    public boolean m13892b(MotionEvent motionEvent) {
        return true;
    }

    /* renamed from: c */
    public float m13889c(float f, float f2, float f3) {
        float f4 = this.f8686D;
        return f + f4 <= f2 ? f + f4 : f3;
    }

    /* renamed from: d */
    public boolean m13887d(MotionEvent motionEvent) {
        if (getBitmapChanged()) {
            return false;
        }
        if (getScale() >= getMinScale()) {
            return true;
        }
        m13876a(getMinScale(), 50L);
        return true;
    }

    /* renamed from: f */
    public boolean m13886f() {
        if (getScale() > 1.0f) {
            return true;
        }
        return !this.f8726x.contains(getBitmapRect());
    }

    public boolean getDoubleTapEnabled() {
        return this.f8692J;
    }

    public GestureDetector.OnGestureListener getGestureListener() {
        return new C2899a();
    }

    @TargetApi(19)
    public boolean getQuickScaleEnabled() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.f8687E.isQuickScaleEnabled();
        }
        return false;
    }

    public float getScaleFactor() {
        return this.f8686D;
    }

    public ScaleGestureDetector.OnScaleGestureListener getScaleListener() {
        return new C2902d();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (getBitmapChanged()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 6) {
            this.f8697O = motionEvent.getEventTime();
        }
        this.f8687E.onTouchEvent(motionEvent);
        if (!this.f8687E.isInProgress()) {
            this.f8688F.onTouchEvent(motionEvent);
        }
        if (actionMasked != 1) {
            return true;
        }
        return m13887d(motionEvent);
    }

    public void setDoubleTapEnabled(boolean z) {
        this.f8692J = z;
    }

    public void setDoubleTapListener(AbstractC2900b bVar) {
        this.f8695M = bVar;
    }

    @TargetApi(19)
    public void setQuickScaleEnabled(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f8687E.setQuickScaleEnabled(z);
        }
    }

    public void setScaleEnabled(boolean z) {
        this.f8693K = z;
    }

    public void setScrollEnabled(boolean z) {
        this.f8694L = z;
    }

    public void setSingleTapListener(AbstractC2901c cVar) {
        this.f8696N = cVar;
    }

    @Override // com.slzhibo.library.p018ui.view.widget.imagezoom.ImageViewTouchBase
    /* renamed from: a */
    public void mo13874a(Context context, AttributeSet attributeSet, int i) {
        super.mo13874a(context, attributeSet, i);
        ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.f8690H = getGestureListener();
        this.f8691I = getScaleListener();
        this.f8687E = new ScaleGestureDetector(getContext(), this.f8691I);
        this.f8688F = new GestureDetector(getContext(), this.f8690H, null, true);
        setQuickScaleEnabled(false);
    }

    @Override // com.slzhibo.library.p018ui.view.widget.imagezoom.ImageViewTouchBase
    /* renamed from: b */
    public void mo13860b(int i, int i2, int i3, int i4) {
        super.mo13860b(i, i2, i3, i4);
        Log.v("ImageViewTouchBase", "min: " + getMinScale() + ", max: " + getMaxScale() + ", result: " + ((getMaxScale() - getMinScale()) / 2.0f));
        this.f8686D = ((getMaxScale() - getMinScale()) / 2.0f) + 0.5f;
    }

    /* renamed from: c */
    public boolean m13888c(MotionEvent motionEvent) {
        return !getBitmapChanged();
    }

    public ImageViewTouch(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* renamed from: b */
    public boolean m13891b(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (!m13886f()) {
            return false;
        }
        this.f8708f = true;
        m13862b(-f, -f2);
        invalidate();
        return true;
    }

    /* renamed from: a */
    public boolean m13894a(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (!m13886f()) {
            return false;
        }
        if (ImageViewTouchBase.f8701C) {
            Log.i("ImageViewTouchBase", "onFling");
        }
        if (Math.abs(f) <= this.f8719q * 4 && Math.abs(f2) <= this.f8719q * 4) {
            return false;
        }
        if (ImageViewTouchBase.f8701C) {
            Log.v("ImageViewTouchBase", "velocity: " + f2);
            Log.v("ImageViewTouchBase", "diff: " + (motionEvent2.getY() - motionEvent.getY()));
        }
        float min = Math.min(Math.max(2.0f, getScale() / 2.0f), 3.0f);
        float width = (f / this.f8720r) * getWidth() * min;
        float height = (f2 / this.f8720r) * getHeight() * min;
        if (ImageViewTouchBase.f8701C) {
            Log.v("ImageViewTouchBase", "scale: " + getScale() + ", scale_final: " + min);
            StringBuilder sb = new StringBuilder();
            sb.append("scaledDistanceX: ");
            sb.append(width);
            Log.v("ImageViewTouchBase", sb.toString());
            Log.v("ImageViewTouchBase", "scaledDistanceY: " + height);
        }
        this.f8708f = true;
        m13877a(width, height, (long) Math.min(Math.max(300.0d, Math.sqrt(Math.pow(width, 2.0d) + Math.pow(height, 2.0d)) / 5.0d), 800.0d));
        postInvalidate();
        return true;
    }

    /* renamed from: a */
    public boolean m13895a(MotionEvent motionEvent) {
        return !getBitmapChanged();
    }

    /* renamed from: a */
    public boolean m13896a(int i) {
        RectF bitmapRect = getBitmapRect();
        m13870a(bitmapRect, this.f8725w);
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        if (bitmapRect == null) {
            return false;
        }
        float f = bitmapRect.right;
        int i2 = rect.right;
        return (f < ((float) i2) || i >= 0) ? ((double) Math.abs(bitmapRect.left - this.f8725w.x)) > 1.0d : Math.abs(f - ((float) i2)) > 1.0f;
    }
}
