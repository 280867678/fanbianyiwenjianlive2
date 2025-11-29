package it.sephiroth.android.library.imagezoom;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewConfiguration;

/* loaded from: classes.dex */
public class ImageViewTouch extends ImageViewTouchBase {

    /* renamed from: a */
    static final float f59239a = 1.0f;

    /* renamed from: D */
    private AbstractC18624b f59240D;

    /* renamed from: E */
    private AbstractC18625c f59241E;

    /* renamed from: b */
    protected ScaleGestureDetector f59242b;

    /* renamed from: c */
    protected GestureDetector f59243c;

    /* renamed from: d */
    protected int f59244d;

    /* renamed from: e */
    protected float f59245e;

    /* renamed from: f */
    protected int f59246f;

    /* renamed from: g */
    protected GestureDetector.OnGestureListener f59247g;

    /* renamed from: h */
    protected ScaleGestureDetector.OnScaleGestureListener f59248h;

    /* renamed from: i */
    protected boolean f59249i;

    /* renamed from: j */
    protected boolean f59250j;

    /* renamed from: k */
    protected boolean f59251k;

    /* renamed from: it.sephiroth.android.library.imagezoom.ImageViewTouch$b */
    /* loaded from: classes.dex */
    public interface AbstractC18624b {
        /* renamed from: a */
        void m15032a();
    }

    /* renamed from: it.sephiroth.android.library.imagezoom.ImageViewTouch$c */
    /* loaded from: classes.dex */
    public interface AbstractC18625c {
        void onSingleTapConfirmed();
    }

    /* renamed from: a */
    public boolean m15040a(MotionEvent motionEvent) {
        return true;
    }

    /* renamed from: b */
    public boolean m15037b(MotionEvent motionEvent) {
        return true;
    }

    /* renamed from: d */
    public boolean m15033d(MotionEvent motionEvent) {
        return true;
    }

    public ImageViewTouch(Context context) {
        super(context);
        this.f59249i = true;
        this.f59250j = true;
        this.f59251k = true;
    }

    public ImageViewTouch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ImageViewTouch(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f59249i = true;
        this.f59250j = true;
        this.f59251k = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // it.sephiroth.android.library.imagezoom.ImageViewTouchBase
    /* renamed from: a */
    public void mo15024a(Context context, AttributeSet attributeSet, int i) {
        super.mo15024a(context, attributeSet, i);
        this.f59244d = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.f59247g = getGestureListener();
        this.f59248h = getScaleListener();
        this.f59242b = new ScaleGestureDetector(getContext(), this.f59248h);
        this.f59243c = new GestureDetector(getContext(), this.f59247g, null, true);
        this.f59246f = 1;
    }

    public void setDoubleTapListener(AbstractC18624b bVar) {
        this.f59240D = bVar;
    }

    public void setSingleTapListener(AbstractC18625c cVar) {
        this.f59241E = cVar;
    }

    public void setDoubleTapEnabled(boolean z) {
        this.f59249i = z;
    }

    public void setScaleEnabled(boolean z) {
        this.f59250j = z;
    }

    public void setScrollEnabled(boolean z) {
        this.f59251k = z;
    }

    public boolean getDoubleTapEnabled() {
        return this.f59249i;
    }

    protected GestureDetector.OnGestureListener getGestureListener() {
        return new C18623a();
    }

    protected ScaleGestureDetector.OnScaleGestureListener getScaleListener() {
        return new C18626d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // it.sephiroth.android.library.imagezoom.ImageViewTouchBase
    /* renamed from: a */
    public void mo15017a(Drawable drawable, Matrix matrix, float f, float f2) {
        super.mo15017a(drawable, matrix, f, f2);
        this.f59245e = getMaxScale() / 3.0f;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f59242b.onTouchEvent(motionEvent);
        if (!this.f59242b.isInProgress()) {
            this.f59243c.onTouchEvent(motionEvent);
        }
        if ((motionEvent.getAction() & 255) != 1) {
            return true;
        }
        return m15034c(motionEvent);
    }

    @Override // it.sephiroth.android.library.imagezoom.ImageViewTouchBase
    /* renamed from: a */
    protected void mo15029a(float f) {
        if (f < getMinScale()) {
            m15004c(getMinScale(), 50.0f);
        }
    }

    /* renamed from: a */
    protected float m15042a(float f, float f2) {
        if (this.f59246f == 1) {
            float f3 = this.f59245e;
            if ((2.0f * f3) + f <= f2) {
                return f + f3;
            }
            this.f59246f = -1;
            return f2;
        }
        this.f59246f = 1;
        return 1.0f;
    }

    /* renamed from: a */
    public boolean m15039a(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (getScale() == 1.0f) {
            return false;
        }
        this.f59279v = true;
        m15001d(-f, -f2);
        invalidate();
        return true;
    }

    /* renamed from: b */
    public boolean m15036b(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float x = motionEvent2.getX() - motionEvent.getX();
        float y = motionEvent2.getY() - motionEvent.getY();
        if (Math.abs(f) <= 800.0f && Math.abs(f2) <= 800.0f) {
            return false;
        }
        this.f59279v = true;
        m15028a(x / 2.0f, y / 2.0f, 300.0d);
        invalidate();
        return true;
    }

    /* renamed from: c */
    public boolean m15034c(MotionEvent motionEvent) {
        if (getScale() >= getMinScale()) {
            return true;
        }
        m15004c(getMinScale(), 50.0f);
        return true;
    }

    /* renamed from: a */
    public boolean m15041a(int i) {
        RectF bitmapRect = getBitmapRect();
        m15020a(bitmapRect, this.f59261C);
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        if (bitmapRect == null) {
            return false;
        }
        return (bitmapRect.right < ((float) rect.right) || i >= 0) ? ((double) Math.abs(bitmapRect.left - this.f59261C.left)) > 1.0d : Math.abs(bitmapRect.right - ((float) rect.right)) > 1.0f;
    }

    /* renamed from: it.sephiroth.android.library.imagezoom.ImageViewTouch$a */
    /* loaded from: classes.dex */
    public class C18623a extends GestureDetector.SimpleOnGestureListener {
        public C18623a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (ImageViewTouch.this.f59241E != null) {
                ImageViewTouch.this.f59241E.onSingleTapConfirmed();
            }
            return ImageViewTouch.this.m15040a(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            Log.i(ImageViewTouchBase.f59256m, "onDoubleTap. double tap enabled? " + ImageViewTouch.this.f59249i);
            if (ImageViewTouch.this.f59249i) {
                ImageViewTouch imageViewTouch = ImageViewTouch.this;
                imageViewTouch.f59279v = true;
                float scale = imageViewTouch.getScale();
                ImageViewTouch imageViewTouch2 = ImageViewTouch.this;
                ImageViewTouch.this.m15026a(Math.min(ImageViewTouch.this.getMaxScale(), Math.max(imageViewTouch2.m15042a(scale, imageViewTouch2.getMaxScale()), ImageViewTouch.this.getMinScale())), motionEvent.getX(), motionEvent.getY(), 200.0f);
                ImageViewTouch.this.invalidate();
            }
            if (ImageViewTouch.this.f59240D != null) {
                ImageViewTouch.this.f59240D.m15032a();
            }
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (ImageViewTouch.this.isLongClickable() && !ImageViewTouch.this.f59242b.isInProgress()) {
                ImageViewTouch.this.setPressed(true);
                ImageViewTouch.this.performLongClick();
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (ImageViewTouch.this.f59251k && motionEvent != null && motionEvent2 != null && motionEvent.getPointerCount() <= 1 && motionEvent2.getPointerCount() <= 1 && !ImageViewTouch.this.f59242b.isInProgress()) {
                return ImageViewTouch.this.m15039a(motionEvent, motionEvent2, f, f2);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (ImageViewTouch.this.f59251k && motionEvent.getPointerCount() <= 1 && motionEvent2.getPointerCount() <= 1 && !ImageViewTouch.this.f59242b.isInProgress() && ImageViewTouch.this.getScale() != 1.0f) {
                return ImageViewTouch.this.m15036b(motionEvent, motionEvent2, f, f2);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return ImageViewTouch.this.m15033d(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return ImageViewTouch.this.m15037b(motionEvent);
        }
    }

    /* renamed from: it.sephiroth.android.library.imagezoom.ImageViewTouch$d */
    /* loaded from: classes.dex */
    public class C18626d extends ScaleGestureDetector.SimpleOnScaleGestureListener {

        /* renamed from: a */
        protected boolean f59253a = false;

        public C18626d() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float currentSpan = scaleGestureDetector.getCurrentSpan() - scaleGestureDetector.getPreviousSpan();
            float scale = ImageViewTouch.this.getScale() * scaleGestureDetector.getScaleFactor();
            if (ImageViewTouch.this.f59250j) {
                if (this.f59253a && currentSpan != 0.0f) {
                    ImageViewTouch imageViewTouch = ImageViewTouch.this;
                    imageViewTouch.f59279v = true;
                    ImageViewTouch.this.m15011b(Math.min(imageViewTouch.getMaxScale(), Math.max(scale, ImageViewTouch.this.getMinScale() - 0.1f)), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                    ImageViewTouch imageViewTouch2 = ImageViewTouch.this;
                    imageViewTouch2.f59246f = 1;
                    imageViewTouch2.invalidate();
                    return true;
                } else if (!this.f59253a) {
                    this.f59253a = true;
                }
            }
            return true;
        }
    }
}
