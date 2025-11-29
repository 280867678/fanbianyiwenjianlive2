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
import com.tencent.imsdk.TIMImageElem;

/* loaded from: classes2.dex */
public class ImageViewTouch extends ImageViewTouchBase {

    /* renamed from: a */
    protected ScaleGestureDetector f26330a;

    /* renamed from: b */
    protected GestureDetector f26331b;

    /* renamed from: c */
    protected int f26332c;

    /* renamed from: d */
    protected float f26333d;

    /* renamed from: e */
    protected int f26334e;

    /* renamed from: f */
    protected GestureDetector.OnGestureListener f26335f;

    /* renamed from: g */
    protected ScaleGestureDetector.OnScaleGestureListener f26336g;

    /* renamed from: h */
    protected boolean f26337h;

    /* renamed from: i */
    protected boolean f26338i;

    /* renamed from: j */
    protected boolean f26339j;

    /* renamed from: y */
    private AbstractC6965b f26340y;

    /* renamed from: z */
    private AbstractC6966c f26341z;

    /* renamed from: it.sephiroth.android.library.imagezoom.ImageViewTouch$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6965b {
        /* renamed from: a */
        void m97a();
    }

    /* renamed from: it.sephiroth.android.library.imagezoom.ImageViewTouch$c */
    /* loaded from: classes2.dex */
    public interface AbstractC6966c {
        void onSingleTapConfirmed();
    }

    /* renamed from: a */
    public boolean m105a(MotionEvent motionEvent) {
        return true;
    }

    /* renamed from: b */
    public boolean m102b(MotionEvent motionEvent) {
        return true;
    }

    /* renamed from: d */
    public boolean m98d(MotionEvent motionEvent) {
        return true;
    }

    public ImageViewTouch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ImageViewTouch(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f26337h = true;
        this.f26338i = true;
        this.f26339j = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // it.sephiroth.android.library.imagezoom.ImageViewTouchBase
    /* renamed from: a */
    public void mo89a(Context context, AttributeSet attributeSet, int i) {
        super.mo89a(context, attributeSet, i);
        this.f26332c = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.f26335f = getGestureListener();
        this.f26336g = getScaleListener();
        this.f26330a = new ScaleGestureDetector(getContext(), this.f26336g);
        this.f26331b = new GestureDetector(getContext(), this.f26335f, null, true);
        this.f26334e = 1;
    }

    public void setDoubleTapListener(AbstractC6965b bVar) {
        this.f26340y = bVar;
    }

    public void setSingleTapListener(AbstractC6966c cVar) {
        this.f26341z = cVar;
    }

    public void setDoubleTapEnabled(boolean z) {
        this.f26337h = z;
    }

    public void setScaleEnabled(boolean z) {
        this.f26338i = z;
    }

    public void setScrollEnabled(boolean z) {
        this.f26339j = z;
    }

    public boolean getDoubleTapEnabled() {
        return this.f26337h;
    }

    protected GestureDetector.OnGestureListener getGestureListener() {
        return new C6964a();
    }

    protected ScaleGestureDetector.OnScaleGestureListener getScaleListener() {
        return new C6967d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // it.sephiroth.android.library.imagezoom.ImageViewTouchBase
    /* renamed from: a */
    public void mo81a(Drawable drawable, Matrix matrix, float f, float f2) {
        super.mo81a(drawable, matrix, f, f2);
        this.f26333d = getMaxScale() / 3.0f;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f26330a.onTouchEvent(motionEvent);
        if (!this.f26330a.isInProgress()) {
            this.f26331b.onTouchEvent(motionEvent);
        }
        if ((motionEvent.getAction() & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN) != 1) {
            return true;
        }
        return m99c(motionEvent);
    }

    @Override // it.sephiroth.android.library.imagezoom.ImageViewTouchBase
    /* renamed from: a */
    protected void mo94a(float f) {
        if (f < getMinScale()) {
            m68c(getMinScale(), 50.0f);
        }
    }

    /* renamed from: a */
    protected float m107a(float f, float f2) {
        if (this.f26334e == 1) {
            float f3 = this.f26333d;
            if ((2.0f * f3) + f <= f2) {
                return f + f3;
            }
            this.f26334e = -1;
            return f2;
        }
        this.f26334e = 1;
        return 1.0f;
    }

    /* renamed from: a */
    public boolean m104a(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (getScale() == 1.0f) {
            return false;
        }
        this.f26361q = true;
        m65d(-f, -f2);
        invalidate();
        return true;
    }

    /* renamed from: b */
    public boolean m101b(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float x = motionEvent2.getX() - motionEvent.getX();
        float y = motionEvent2.getY() - motionEvent.getY();
        if (Math.abs(f) <= 800.0f && Math.abs(f2) <= 800.0f) {
            return false;
        }
        this.f26361q = true;
        m93a(x / 2.0f, y / 2.0f, 300.0d);
        invalidate();
        return true;
    }

    /* renamed from: c */
    public boolean m99c(MotionEvent motionEvent) {
        if (getScale() >= getMinScale()) {
            return true;
        }
        m68c(getMinScale(), 50.0f);
        return true;
    }

    /* renamed from: a */
    public boolean m106a(int i) {
        RectF bitmapRect = getBitmapRect();
        m84a(bitmapRect, this.f26368x);
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        if (bitmapRect == null) {
            return false;
        }
        return (bitmapRect.right < ((float) rect.right) || i >= 0) ? ((double) Math.abs(bitmapRect.left - this.f26368x.left)) > 1.0d : Math.abs(bitmapRect.right - ((float) rect.right)) > 1.0f;
    }

    /* renamed from: it.sephiroth.android.library.imagezoom.ImageViewTouch$a */
    /* loaded from: classes2.dex */
    public class C6964a extends GestureDetector.SimpleOnGestureListener {
        public C6964a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (ImageViewTouch.this.f26341z != null) {
                ImageViewTouch.this.f26341z.onSingleTapConfirmed();
            }
            return ImageViewTouch.this.m105a(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            Log.i("ImageViewTouchBase", "onDoubleTap. double tap enabled? " + ImageViewTouch.this.f26337h);
            if (ImageViewTouch.this.f26337h) {
                ImageViewTouch imageViewTouch = ImageViewTouch.this;
                imageViewTouch.f26361q = true;
                float scale = imageViewTouch.getScale();
                ImageViewTouch imageViewTouch2 = ImageViewTouch.this;
                ImageViewTouch.this.m91a(Math.min(ImageViewTouch.this.getMaxScale(), Math.max(imageViewTouch2.m107a(scale, imageViewTouch2.getMaxScale()), ImageViewTouch.this.getMinScale())), motionEvent.getX(), motionEvent.getY(), 200.0f);
                ImageViewTouch.this.invalidate();
            }
            if (ImageViewTouch.this.f26340y != null) {
                ImageViewTouch.this.f26340y.m97a();
            }
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (ImageViewTouch.this.isLongClickable() && !ImageViewTouch.this.f26330a.isInProgress()) {
                ImageViewTouch.this.setPressed(true);
                ImageViewTouch.this.performLongClick();
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (ImageViewTouch.this.f26339j && motionEvent != null && motionEvent2 != null && motionEvent.getPointerCount() <= 1 && motionEvent2.getPointerCount() <= 1 && !ImageViewTouch.this.f26330a.isInProgress()) {
                return ImageViewTouch.this.m104a(motionEvent, motionEvent2, f, f2);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (ImageViewTouch.this.f26339j && motionEvent.getPointerCount() <= 1 && motionEvent2.getPointerCount() <= 1 && !ImageViewTouch.this.f26330a.isInProgress() && ImageViewTouch.this.getScale() != 1.0f) {
                return ImageViewTouch.this.m101b(motionEvent, motionEvent2, f, f2);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return ImageViewTouch.this.m98d(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return ImageViewTouch.this.m102b(motionEvent);
        }
    }

    /* renamed from: it.sephiroth.android.library.imagezoom.ImageViewTouch$d */
    /* loaded from: classes2.dex */
    public class C6967d extends ScaleGestureDetector.SimpleOnScaleGestureListener {

        /* renamed from: a */
        protected boolean f26343a = false;

        public C6967d() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float currentSpan = scaleGestureDetector.getCurrentSpan() - scaleGestureDetector.getPreviousSpan();
            float scale = ImageViewTouch.this.getScale() * scaleGestureDetector.getScaleFactor();
            if (ImageViewTouch.this.f26338i) {
                if (this.f26343a && currentSpan != 0.0f) {
                    ImageViewTouch imageViewTouch = ImageViewTouch.this;
                    imageViewTouch.f26361q = true;
                    ImageViewTouch.this.m75b(Math.min(imageViewTouch.getMaxScale(), Math.max(scale, ImageViewTouch.this.getMinScale() - 0.1f)), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                    ImageViewTouch imageViewTouch2 = ImageViewTouch.this;
                    imageViewTouch2.f26334e = 1;
                    imageViewTouch2.invalidate();
                    return true;
                } else if (!this.f26343a) {
                    this.f26343a = true;
                }
            }
            return true;
        }
    }
}
