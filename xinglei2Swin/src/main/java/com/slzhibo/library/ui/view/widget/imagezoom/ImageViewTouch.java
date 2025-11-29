package com.slzhibo.library.ui.view.widget.imagezoom;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build.VERSION;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.GestureDetector.OnGestureListener;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ScaleGestureDetector.OnScaleGestureListener;
import android.view.ScaleGestureDetector.SimpleOnScaleGestureListener;
import android.view.ViewConfiguration;

public class ImageViewTouch extends ImageViewTouchBase {
    public static final long MIN_FLING_DELTA_TIME = 150;
    static final float SCROLL_DELTA_THRESHOLD = 1.0f;
    protected int mDoubleTapDirection;
    protected boolean mDoubleTapEnabled = true;
    private OnImageViewTouchDoubleTapListener mDoubleTapListener;
    protected GestureDetector mGestureDetector;
    protected OnGestureListener mGestureListener;
    long mPointerUpTime;
    protected ScaleGestureDetector mScaleDetector;
    protected boolean mScaleEnabled = true;
    private float mScaleFactor;
    protected OnScaleGestureListener mScaleListener;
    protected boolean mScrollEnabled = true;
    private OnImageViewTouchSingleTapListener mSingleTapListener;
    protected int mTouchSlop;

    public class GestureListener extends SimpleOnGestureListener {
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (ImageViewTouch.this.mSingleTapListener != null) {
                ImageViewTouch.this.mSingleTapListener.onSingleTapConfirmed();
            }
            return ImageViewTouch.this.onSingleTapConfirmed(motionEvent);
        }

        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (ImageViewTouchBase.DEBUG) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onDoubleTap. double tap enabled? ");
                stringBuilder.append(ImageViewTouch.this.mDoubleTapEnabled);
                Log.i("ImageViewTouchBase", stringBuilder.toString());
            }
            ImageViewTouch imageViewTouch = ImageViewTouch.this;
            if (imageViewTouch.mDoubleTapEnabled) {
                if (VERSION.SDK_INT >= 19 && imageViewTouch.mScaleDetector.isQuickScaleEnabled()) {
                    return true;
                }
                ImageViewTouchBase imageViewTouchBase = ImageViewTouch.this;
                imageViewTouchBase.mUserScaled = true;
                float scale = imageViewTouchBase.getScale();
                ImageViewTouchBase imageViewTouchBase2 = ImageViewTouch.this;
                ImageViewTouch.this.zoomTo(Math.min(ImageViewTouch.this.getMaxScale(), Math.max(imageViewTouchBase2.onDoubleTapPost(scale, imageViewTouchBase2.getMaxScale(), ImageViewTouch.this.getMinScale()), ImageViewTouch.this.getMinScale())), motionEvent.getX(), motionEvent.getY(), (long) ImageViewTouch.this.mDefaultAnimationDuration);
            }
            if (ImageViewTouch.this.mDoubleTapListener != null) {
                ImageViewTouch.this.mDoubleTapListener.onDoubleTap();
            }
            return super.onDoubleTap(motionEvent);
        }

        public void onLongPress(MotionEvent motionEvent) {
            if (ImageViewTouch.this.isLongClickable() != null && ImageViewTouch.this.mScaleDetector.isInProgress() == null) {
                ImageViewTouch.this.setPressed(true);
                ImageViewTouch.this.performLongClick();
            }
        }

        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (ImageViewTouch.this.mScrollEnabled && motionEvent != null) {
                if (motionEvent2 != null) {
                    if (motionEvent.getPointerCount() <= 1) {
                        if (motionEvent2.getPointerCount() <= 1) {
                            if (ImageViewTouch.this.mScaleDetector.isInProgress()) {
                                return false;
                            }
                            return ImageViewTouch.this.onScroll(motionEvent, motionEvent2, f, f2);
                        }
                    }
                }
            }
            return false;
        }

        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (ImageViewTouch.this.mScrollEnabled && motionEvent != null) {
                if (motionEvent2 != null) {
                    if (motionEvent.getPointerCount() <= 1) {
                        if (motionEvent2.getPointerCount() <= 1) {
                            if (ImageViewTouch.this.mScaleDetector.isInProgress()) {
                                return false;
                            }
                            long uptimeMillis = SystemClock.uptimeMillis();
                            ImageViewTouch imageViewTouch = ImageViewTouch.this;
                            if (uptimeMillis - imageViewTouch.mPointerUpTime > 150) {
                                return imageViewTouch.onFling(motionEvent, motionEvent2, f, f2);
                            }
                        }
                    }
                }
            }
            return false;
        }

        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return ImageViewTouch.this.onSingleTapUp(motionEvent);
        }

        public boolean onDown(MotionEvent motionEvent) {
            if (ImageViewTouchBase.DEBUG) {
                Log.i("ImageViewTouchBase", "onDown");
            }
            ImageViewTouch.this.stopAllAnimations();
            return ImageViewTouch.this.onDown(motionEvent);
        }
    }

    public interface OnImageViewTouchDoubleTapListener {
        void onDoubleTap();
    }

    public interface OnImageViewTouchSingleTapListener {
        void onSingleTapConfirmed();
    }

    public class ScaleListener extends SimpleOnScaleGestureListener {
        protected boolean mScaled = null;

        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float currentSpan = scaleGestureDetector.getCurrentSpan() - scaleGestureDetector.getPreviousSpan();
            float scale = ImageViewTouch.this.getScale() * scaleGestureDetector.getScaleFactor();
            ImageViewTouchBase imageViewTouchBase = ImageViewTouch.this;
            if (imageViewTouchBase.mScaleEnabled) {
                if (this.mScaled && currentSpan != 0.0f) {
                    imageViewTouchBase.mUserScaled = true;
                    ImageViewTouch.this.zoomTo(Math.min(imageViewTouchBase.getMaxScale(), Math.max(scale, ImageViewTouch.this.getMinScale() - 0.1f)), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                    scaleGestureDetector = ImageViewTouch.this;
                    scaleGestureDetector.mDoubleTapDirection = 1;
                    scaleGestureDetector.invalidate();
                    return true;
                } else if (this.mScaled == null) {
                    this.mScaled = true;
                }
            }
            return true;
        }
    }

    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return true;
    }

    public ImageViewTouch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ImageViewTouch(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    protected void init(Context context, AttributeSet attributeSet, int i) {
        super.init(context, attributeSet, i);
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.mGestureListener = getGestureListener();
        this.mScaleListener = getScaleListener();
        this.mScaleDetector = new ScaleGestureDetector(getContext(), this.mScaleListener);
        this.mGestureDetector = new GestureDetector(getContext(), this.mGestureListener, null, true);
        this.mDoubleTapDirection = 1;
        setQuickScaleEnabled(null);
    }

    @TargetApi(19)
    public void setQuickScaleEnabled(boolean z) {
        if (VERSION.SDK_INT >= 19) {
            this.mScaleDetector.setQuickScaleEnabled(z);
        }
    }

    @TargetApi(19)
    public boolean getQuickScaleEnabled() {
        return VERSION.SDK_INT >= 19 ? this.mScaleDetector.isQuickScaleEnabled() : false;
    }

    public float getScaleFactor() {
        return this.mScaleFactor;
    }

    public void setDoubleTapListener(OnImageViewTouchDoubleTapListener onImageViewTouchDoubleTapListener) {
        this.mDoubleTapListener = onImageViewTouchDoubleTapListener;
    }

    public void setSingleTapListener(OnImageViewTouchSingleTapListener onImageViewTouchSingleTapListener) {
        this.mSingleTapListener = onImageViewTouchSingleTapListener;
    }

    public void setDoubleTapEnabled(boolean z) {
        this.mDoubleTapEnabled = z;
    }

    public void setScaleEnabled(boolean z) {
        this.mScaleEnabled = z;
    }

    public void setScrollEnabled(boolean z) {
        this.mScrollEnabled = z;
    }

    public boolean getDoubleTapEnabled() {
        return this.mDoubleTapEnabled;
    }

    protected OnGestureListener getGestureListener() {
        return new GestureListener();
    }

    protected OnScaleGestureListener getScaleListener() {
        return new ScaleListener();
    }

    protected void onLayoutChanged(int i, int i2, int i3, int i4) {
        super.onLayoutChanged(i, i2, i3, i4);
        i = new StringBuilder();
        i.append("min: ");
        i.append(getMinScale());
        i.append(", max: ");
        i.append(getMaxScale());
        i.append(", result: ");
        i.append((getMaxScale() - getMinScale()) / 1073741824);
        Log.v("ImageViewTouchBase", i.toString());
        this.mScaleFactor = ((getMaxScale() - getMinScale()) / 1073741824) + 1056964608;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (getBitmapChanged()) {
            return null;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 6) {
            this.mPointerUpTime = motionEvent.getEventTime();
        }
        this.mScaleDetector.onTouchEvent(motionEvent);
        if (!this.mScaleDetector.isInProgress()) {
            this.mGestureDetector.onTouchEvent(motionEvent);
        }
        if (actionMasked != 1) {
            return true;
        }
        return onUp(motionEvent);
    }

    protected void onZoomAnimationCompleted(float f) {
        if (ImageViewTouchBase.DEBUG) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("onZoomAnimationCompleted. scale: ");
            stringBuilder.append(f);
            stringBuilder.append(", minZoom: ");
            stringBuilder.append(getMinScale());
            Log.d("ImageViewTouchBase", stringBuilder.toString());
        }
        if (f < getMinScale()) {
            zoomTo(getMinScale(), 50);
        }
    }

    protected float onDoubleTapPost(float f, float f2, float f3) {
        float f4 = this.mScaleFactor;
        return f + f4 <= f2 ? f + f4 : f3;
    }

    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (canScroll() == null) {
            return null;
        }
        this.mUserScaled = true;
        scrollBy(-f, -f2);
        invalidate();
        return true;
    }

    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (!canScroll()) {
            return false;
        }
        String str = "ImageViewTouchBase";
        if (ImageViewTouchBase.DEBUG) {
            Log.i(str, "onFling");
        }
        if (Math.abs(f) <= ((float) (this.mMinFlingVelocity * 4))) {
            if (Math.abs(f2) <= ((float) (this.mMinFlingVelocity * 4))) {
                return false;
            }
        }
        if (ImageViewTouchBase.DEBUG) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("velocity: ");
            stringBuilder.append(f2);
            Log.v(str, stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append("diff: ");
            stringBuilder.append(motionEvent2.getY() - motionEvent.getY());
            Log.v(str, stringBuilder.toString());
        }
        motionEvent = Math.min(Math.max(2.0f, getScale() / 1073741824), 3.0f);
        f = (f / ((float) this.mMaxFlingVelocity)) * (((float) getWidth()) * motionEvent);
        f2 = (f2 / ((float) this.mMaxFlingVelocity)) * (((float) getHeight()) * motionEvent);
        if (ImageViewTouchBase.DEBUG != null) {
            motionEvent2 = new StringBuilder();
            motionEvent2.append("scale: ");
            motionEvent2.append(getScale());
            motionEvent2.append(", scale_final: ");
            motionEvent2.append(motionEvent);
            Log.v(str, motionEvent2.toString());
            motionEvent = new StringBuilder();
            motionEvent.append("scaledDistanceX: ");
            motionEvent.append(f);
            Log.v(str, motionEvent.toString());
            motionEvent = new StringBuilder();
            motionEvent.append("scaledDistanceY: ");
            motionEvent.append(f2);
            Log.v(str, motionEvent.toString());
        }
        this.mUserScaled = true;
        scrollBy(f, f2, (long) Math.min(Math.max(300.0d, Math.sqrt(Math.pow((double) f, 2.0d) + Math.pow((double) f2, 2.0d)) / 5.0d), 800.0d));
        postInvalidate();
        return true;
    }

    public boolean onDown(MotionEvent motionEvent) {
        return getBitmapChanged() ^ 1;
    }

    public boolean onUp(MotionEvent motionEvent) {
        if (getBitmapChanged() != null) {
            return null;
        }
        if (getScale() < getMinScale()) {
            zoomTo(getMinScale(), 50);
        }
        return true;
    }

    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return getBitmapChanged() ^ 1;
    }

    public boolean canScroll() {
        if (getScale() > 1.0f) {
            return true;
        }
        return this.mViewPort.contains(getBitmapRect()) ^ true;
    }

    public boolean canScroll(int i) {
        RectF bitmapRect = getBitmapRect();
        updateRect(bitmapRect, this.mScrollPoint);
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        boolean z = false;
        if (bitmapRect == null) {
            return false;
        }
        float f = bitmapRect.right;
        int i2 = rect.right;
        if (f < ((float) i2) || i >= 0) {
            if (((double) Math.abs(bitmapRect.left - this.mScrollPoint.x)) > 1.0d) {
                z = true;
            }
            return z;
        }
        if (Math.abs(f - ((float) i2)) > 1065353216) {
            z = true;
        }
        return z;
    }
}
