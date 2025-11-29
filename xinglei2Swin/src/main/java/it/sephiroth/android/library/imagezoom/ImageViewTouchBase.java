package it.sephiroth.android.library.imagezoom;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import it.sephiroth.android.library.easing.Cubic;
import it.sephiroth.android.library.easing.Easing;
import it.sephiroth.android.library.imagezoom.graphics.FastBitmapDrawable;
import it.sephiroth.android.library.imagezoom.utils.IDisposable;

public abstract class ImageViewTouchBase extends ImageView implements IDisposable {
    protected static final boolean LOG_ENABLED = false;
    public static final String LOG_TAG = "ImageViewTouchBase";
    public static final String VERSION = "1.0.4";
    public static final float ZOOM_INVALID = -1.0f;
    protected final int DEFAULT_ANIMATION_DURATION;
    protected Matrix mBaseMatrix;
    private boolean mBitmapChanged;
    protected RectF mBitmapRect;
    private PointF mCenter;
    protected RectF mCenterRect;
    protected final Matrix mDisplayMatrix;
    private OnDrawableChangeListener mDrawableChangeListener;
    protected Easing mEasing;
    protected Handler mHandler;
    protected Runnable mLayoutRunnable;
    protected final float[] mMatrixValues;
    private float mMaxZoom;
    private boolean mMaxZoomDefined;
    private float mMinZoom;
    private boolean mMinZoomDefined;
    protected Matrix mNextMatrix;
    private OnLayoutChangeListener mOnLayoutChangeListener;
    protected DisplayType mScaleType;
    private boolean mScaleTypeChanged;
    protected RectF mScrollRect;
    protected Matrix mSuppMatrix;
    private int mThisHeight;
    private int mThisWidth;
    protected boolean mUserScaled;

    public enum DisplayType {
        NONE,
        FIT_TO_SCREEN,
        FIT_IF_BIGGER
    }

    public interface OnDrawableChangeListener {
        void onDrawableChanged(Drawable drawable);
    }

    public interface OnLayoutChangeListener {
        void onLayoutChanged(boolean z, int i, int i2, int i3, int i4);
    }

    @SuppressLint({"Override"})
    public float getRotation() {
        return 0.0f;
    }

    protected void onImageMatrixChanged() {
    }

    protected void onZoom(float f) {
    }

    protected void onZoomAnimationCompleted(float f) {
    }

    public ImageViewTouchBase(Context context) {
        this(context, null);
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mEasing = new Cubic();
        this.mBaseMatrix = new Matrix();
        this.mSuppMatrix = new Matrix();
        this.mHandler = new Handler();
        this.mLayoutRunnable = null;
        this.mUserScaled = false;
        this.mMaxZoom = -1.0f;
        this.mMinZoom = -1.0f;
        this.mDisplayMatrix = new Matrix();
        this.mMatrixValues = new float[9];
        this.mThisWidth = -1;
        this.mThisHeight = -1;
        this.mCenter = new PointF();
        this.mScaleType = DisplayType.NONE;
        this.DEFAULT_ANIMATION_DURATION = 200;
        this.mBitmapRect = new RectF();
        this.mCenterRect = new RectF();
        this.mScrollRect = new RectF();
        init(context, attributeSet, i);
    }

    public void setOnDrawableChangedListener(OnDrawableChangeListener onDrawableChangeListener) {
        this.mDrawableChangeListener = onDrawableChangeListener;
    }

    public void setOnLayoutChangeListener(OnLayoutChangeListener onLayoutChangeListener) {
        this.mOnLayoutChangeListener = onLayoutChangeListener;
    }

    protected void init(Context context, AttributeSet attributeSet, int i) {
        setScaleType(ScaleType.MATRIX);
    }

    public void setScaleType(ScaleType scaleType) {
        if (scaleType == ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        } else {
            Log.w("ImageViewTouchBase", "Unsupported scaletype. Only MATRIX can be used");
        }
    }

    public void clear() {
        setImageBitmap(null);
    }

    public void setDisplayType(DisplayType displayType) {
        if (displayType != this.mScaleType) {
            this.mUserScaled = false;
            this.mScaleType = displayType;
            this.mScaleTypeChanged = true;
            requestLayout();
        }
    }

    public DisplayType getDisplayType() {
        return this.mScaleType;
    }

    protected void setMinScale(float f) {
        this.mMinZoom = f;
    }

    protected void setMaxScale(float f) {
        this.mMaxZoom = f;
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        ImageViewTouchBase imageViewTouchBase = this;
        int i7 = i;
        int i8 = i2;
        int i9 = i3;
        int i10 = i4;
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            i5 = imageViewTouchBase.mThisWidth;
            i6 = imageViewTouchBase.mThisHeight;
            imageViewTouchBase.mThisWidth = i9 - i7;
            imageViewTouchBase.mThisHeight = i10 - i8;
            int i11 = imageViewTouchBase.mThisWidth;
            i5 = i11 - i5;
            int i12 = imageViewTouchBase.mThisHeight;
            i6 = i12 - i6;
            PointF pointF = imageViewTouchBase.mCenter;
            pointF.x = ((float) i11) / 2.0f;
            pointF.y = ((float) i12) / 2.0f;
        } else {
            i5 = 0;
            i6 = 0;
        }
        Runnable runnable = imageViewTouchBase.mLayoutRunnable;
        if (runnable != null) {
            imageViewTouchBase.mLayoutRunnable = null;
            runnable.run();
        }
        Drawable drawable = getDrawable();
        if (drawable == null) {
            if (imageViewTouchBase.mBitmapChanged) {
                onDrawableChanged(drawable);
            }
            if (z || imageViewTouchBase.mBitmapChanged || imageViewTouchBase.mScaleTypeChanged) {
                onLayoutChanged(i7, i8, i9, i10);
            }
            if (imageViewTouchBase.mBitmapChanged) {
                imageViewTouchBase.mBitmapChanged = false;
            }
            if (imageViewTouchBase.mScaleTypeChanged) {
                imageViewTouchBase.mScaleTypeChanged = false;
            }
        } else if (z || imageViewTouchBase.mScaleTypeChanged || imageViewTouchBase.mBitmapChanged) {
            float scale;
            getDefaultScale(imageViewTouchBase.mScaleType);
            float scale2 = getScale(imageViewTouchBase.mBaseMatrix);
            float scale3 = getScale();
            float f = 1.0f;
            float min = Math.min(1.0f, 1.0f / scale2);
            getProperBaseMatrix(drawable, imageViewTouchBase.mBaseMatrix);
            float scale4 = getScale(imageViewTouchBase.mBaseMatrix);
            if (!imageViewTouchBase.mBitmapChanged) {
                if (!imageViewTouchBase.mScaleTypeChanged) {
                    if (z) {
                        if (!imageViewTouchBase.mMinZoomDefined) {
                            imageViewTouchBase.mMinZoom = -1.0f;
                        }
                        if (!imageViewTouchBase.mMaxZoomDefined) {
                            imageViewTouchBase.mMaxZoom = -1.0f;
                        }
                        setImageMatrix(getImageViewMatrix());
                        postTranslate((float) (-i5), (float) (-i6));
                        if (imageViewTouchBase.mUserScaled) {
                            if (((double) Math.abs(scale3 - min)) > 0.001d) {
                                f = (scale2 / scale4) * scale3;
                            }
                            zoomTo(f);
                        } else {
                            f = getDefaultScale(imageViewTouchBase.mScaleType);
                            zoomTo(f);
                        }
                    }
                    imageViewTouchBase.mUserScaled = false;
                    if (f > getMaxScale() || f < getMinScale()) {
                        zoomTo(f);
                    }
                    center(true, true);
                    if (imageViewTouchBase.mBitmapChanged) {
                        onDrawableChanged(drawable);
                    }
                    if (z || imageViewTouchBase.mBitmapChanged || imageViewTouchBase.mScaleTypeChanged) {
                        onLayoutChanged(i7, i8, i9, i10);
                    }
                    if (imageViewTouchBase.mScaleTypeChanged) {
                        imageViewTouchBase.mScaleTypeChanged = false;
                    }
                    if (imageViewTouchBase.mBitmapChanged) {
                        imageViewTouchBase.mBitmapChanged = false;
                    }
                }
            }
            Matrix matrix = imageViewTouchBase.mNextMatrix;
            if (matrix != null) {
                imageViewTouchBase.mSuppMatrix.set(matrix);
                imageViewTouchBase.mNextMatrix = null;
                scale = getScale();
            } else {
                imageViewTouchBase.mSuppMatrix.reset();
                scale = getDefaultScale(imageViewTouchBase.mScaleType);
            }
            f = scale;
            setImageMatrix(getImageViewMatrix());
            if (f != getScale()) {
                zoomTo(f);
            }
            imageViewTouchBase.mUserScaled = false;
            zoomTo(f);
            center(true, true);
            if (imageViewTouchBase.mBitmapChanged) {
                onDrawableChanged(drawable);
            }
            onLayoutChanged(i7, i8, i9, i10);
            if (imageViewTouchBase.mScaleTypeChanged) {
                imageViewTouchBase.mScaleTypeChanged = false;
            }
            if (imageViewTouchBase.mBitmapChanged) {
                imageViewTouchBase.mBitmapChanged = false;
            }
        }
    }

    public void resetDisplay() {
        this.mBitmapChanged = true;
        requestLayout();
    }

    public void resetMatrix() {
        this.mSuppMatrix = new Matrix();
        float defaultScale = getDefaultScale(this.mScaleType);
        setImageMatrix(getImageViewMatrix());
        if (defaultScale != getScale()) {
            zoomTo(defaultScale);
        }
        postInvalidate();
    }

    protected float getDefaultScale(DisplayType displayType) {
        if (displayType == DisplayType.FIT_TO_SCREEN) {
            return 1.0f;
        }
        if (displayType == DisplayType.FIT_IF_BIGGER) {
            return Math.min(1.0f, 1065353216 / getScale(this.mBaseMatrix));
        }
        return 1.0f / getScale(this.mBaseMatrix);
    }

    public void setImageResource(int i) {
        setImageDrawable(getContext().getResources().getDrawable(i));
    }

    public void setImageBitmap(Bitmap bitmap) {
        setImageBitmap(bitmap, null, -1.0f, -1.0f);
    }

    public void setImageBitmap(Bitmap bitmap, Matrix matrix, float f, float f2) {
        if (bitmap != null) {
            setImageDrawable(new FastBitmapDrawable(bitmap), matrix, f, f2);
        } else {
            setImageDrawable(null, matrix, f, f2);
        }
    }

    public void setImageDrawable(Drawable drawable) {
        setImageDrawable(drawable, null, -1.0f, -1.0f);
    }

    public void setImageDrawable(Drawable drawable, Matrix matrix, float f, float f2) {
        if (getWidth() <= 0) {
            final Drawable drawable2 = drawable;
            final Matrix matrix2 = matrix;
            final float f3 = f;
            final float f4 = f2;
            this.mLayoutRunnable = new Runnable() {
                public void run() {
                    ImageViewTouchBase.this.setImageDrawable(drawable2, matrix2, f3, f4);
                }
            };
            return;
        }
        _setImageDrawable(drawable, matrix, f, f2);
    }

    protected void _setImageDrawable(Drawable drawable, Matrix matrix, float f, float f2) {
        if (drawable != null) {
            super.setImageDrawable(drawable);
        } else {
            this.mBaseMatrix.reset();
            super.setImageDrawable(null);
        }
        if (f == -1.0f || f2 == -1.0f) {
            this.mMinZoom = -1.0f;
            this.mMaxZoom = -1.0f;
            this.mMinZoomDefined = false;
            this.mMaxZoomDefined = false;
        } else {
            f = Math.min(f, f2);
            f2 = Math.max(f, f2);
            this.mMinZoom = f;
            this.mMaxZoom = f2;
            this.mMinZoomDefined = true;
            this.mMaxZoomDefined = true;
            f = this.mScaleType;
            if (f == DisplayType.FIT_TO_SCREEN || f == DisplayType.FIT_IF_BIGGER) {
                if (this.mMinZoom >= 1.0f) {
                    this.mMinZoomDefined = false;
                    this.mMinZoom = -1.0f;
                }
                if (this.mMaxZoom <= 1065353216) {
                    this.mMaxZoomDefined = true;
                    this.mMaxZoom = -1.0f;
                }
            }
        }
        if (matrix != null) {
            this.mNextMatrix = new Matrix(matrix);
        }
        this.mBitmapChanged = true;
        requestLayout();
    }

    protected void onDrawableChanged(Drawable drawable) {
        fireOnDrawableChangeListener(drawable);
    }

    protected void fireOnLayoutChangeListener(int i, int i2, int i3, int i4) {
        OnLayoutChangeListener onLayoutChangeListener = this.mOnLayoutChangeListener;
        if (onLayoutChangeListener != null) {
            onLayoutChangeListener.onLayoutChanged(true, i, i2, i3, i4);
        }
    }

    protected void fireOnDrawableChangeListener(Drawable drawable) {
        OnDrawableChangeListener onDrawableChangeListener = this.mDrawableChangeListener;
        if (onDrawableChangeListener != null) {
            onDrawableChangeListener.onDrawableChanged(drawable);
        }
    }

    protected void onLayoutChanged(int i, int i2, int i3, int i4) {
        fireOnLayoutChangeListener(i, i2, i3, i4);
    }

    protected float computeMaxZoom() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return 1.0f;
        }
        return Math.max(((float) drawable.getIntrinsicWidth()) / ((float) this.mThisWidth), ((float) drawable.getIntrinsicHeight()) / ((float) this.mThisHeight)) * 8.0f;
    }

    protected float computeMinZoom() {
        if (getDrawable() == null) {
            return 1.0f;
        }
        return Math.min(1.0f, 1.0f / getScale(this.mBaseMatrix));
    }

    public float getMaxScale() {
        if (this.mMaxZoom == -1.0f) {
            this.mMaxZoom = computeMaxZoom();
        }
        return this.mMaxZoom;
    }

    public float getMinScale() {
        if (this.mMinZoom == -1.0f) {
            this.mMinZoom = computeMinZoom();
        }
        return this.mMinZoom;
    }

    public Matrix getImageViewMatrix() {
        return getImageViewMatrix(this.mSuppMatrix);
    }

    public Matrix getImageViewMatrix(Matrix matrix) {
        this.mDisplayMatrix.set(this.mBaseMatrix);
        this.mDisplayMatrix.postConcat(matrix);
        return this.mDisplayMatrix;
    }

    public void setImageMatrix(Matrix matrix) {
        Matrix imageMatrix = getImageMatrix();
        Object obj = ((matrix != null || imageMatrix.isIdentity()) && (matrix == null || imageMatrix.equals(matrix))) ? null : 1;
        super.setImageMatrix(matrix);
        if (obj != null) {
            onImageMatrixChanged();
        }
    }

    public Matrix getDisplayMatrix() {
        return new Matrix(this.mSuppMatrix);
    }

    protected void getProperBaseMatrix(Drawable drawable, Matrix matrix) {
        float min;
        float f = (float) this.mThisWidth;
        float f2 = (float) this.mThisHeight;
        float intrinsicWidth = (float) drawable.getIntrinsicWidth();
        drawable = (float) drawable.getIntrinsicHeight();
        matrix.reset();
        if (intrinsicWidth <= f) {
            if (drawable <= f2) {
                min = Math.min(f / intrinsicWidth, f2 / drawable);
                matrix.postScale(min, min);
                matrix.postTranslate((f - (intrinsicWidth * min)) / 2.0f, (f2 - (drawable * min)) / 2.0f);
                return;
            }
        }
        min = Math.min(f / intrinsicWidth, f2 / drawable);
        matrix.postScale(min, min);
        matrix.postTranslate((f - (intrinsicWidth * min)) / 2.0f, (f2 - (drawable * min)) / 2.0f);
    }

    protected void getProperBaseMatrix2(Drawable drawable, Matrix matrix) {
        float f = (float) this.mThisWidth;
        float f2 = (float) this.mThisHeight;
        float intrinsicWidth = (float) drawable.getIntrinsicWidth();
        drawable = (float) drawable.getIntrinsicHeight();
        matrix.reset();
        float min = Math.min(f / intrinsicWidth, f2 / drawable);
        matrix.postScale(min, min);
        matrix.postTranslate((f - (intrinsicWidth * min)) / 2.0f, (f2 - (drawable * min)) / 2.0f);
    }

    protected float getValue(Matrix matrix, int i) {
        matrix.getValues(this.mMatrixValues);
        return this.mMatrixValues[i];
    }

    public void printMatrix(Matrix matrix) {
        float value = getValue(matrix, 0);
        float value2 = getValue(matrix, 4);
        float value3 = getValue(matrix, 2);
        matrix = getValue(matrix, 5);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("matrix: { x: ");
        stringBuilder.append(value3);
        stringBuilder.append(", y: ");
        stringBuilder.append(matrix);
        stringBuilder.append(", scalex: ");
        stringBuilder.append(value);
        stringBuilder.append(", scaley: ");
        stringBuilder.append(value2);
        stringBuilder.append(" }");
        Log.d("ImageViewTouchBase", stringBuilder.toString());
    }

    public RectF getBitmapRect() {
        return getBitmapRect(this.mSuppMatrix);
    }

    protected RectF getBitmapRect(Matrix matrix) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        matrix = getImageViewMatrix(matrix);
        this.mBitmapRect.set(0.0f, 0.0f, (float) drawable.getIntrinsicWidth(), (float) drawable.getIntrinsicHeight());
        matrix.mapRect(this.mBitmapRect);
        return this.mBitmapRect;
    }

    protected float getScale(Matrix matrix) {
        return getValue(matrix, 0);
    }

    public float getScale() {
        return getScale(this.mSuppMatrix);
    }

    public float getBaseScale() {
        return getScale(this.mBaseMatrix);
    }

    protected void center(boolean z, boolean z2) {
        if (getDrawable() != null) {
            z = getCenter(this.mSuppMatrix, z, z2);
            if (z.left || z.top) {
                postTranslate(z.left, z.top);
            }
        }
    }

    protected RectF getCenter(Matrix matrix, boolean z, boolean z2) {
        if (getDrawable() == null) {
            return new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        }
        this.mCenterRect.set(0.0f, 0.0f, 0.0f, 0.0f);
        matrix = getBitmapRect(matrix);
        float height = matrix.height();
        float width = matrix.width();
        if (z2) {
            z2 = this.mThisHeight;
            float f = (float) z2;
            if (height < f) {
                z2 = ((f - height) / 2.0f) - matrix.top;
            } else {
                height = matrix.top;
                if (height > 0.0f) {
                    z2 = -height;
                } else {
                    height = matrix.bottom;
                    if (height < f) {
                        z2 = ((float) z2) - height;
                    }
                }
            }
            if (z) {
                z = (float) this.mThisWidth;
                if (width >= z) {
                    z = (z - width) / true;
                    matrix = matrix.left;
                } else {
                    height = matrix.left;
                    if (height <= 0.0f) {
                        matrix = -height;
                        this.mCenterRect.set(matrix, z2, 0.0f, 0.0f);
                        return this.mCenterRect;
                    }
                    matrix = matrix.right;
                    if (matrix < z) {
                    }
                }
                matrix = z - matrix;
                this.mCenterRect.set(matrix, z2, 0.0f, 0.0f);
                return this.mCenterRect;
            }
            matrix = null;
            this.mCenterRect.set(matrix, z2, 0.0f, 0.0f);
            return this.mCenterRect;
        }
        z2 = false;
        if (z) {
            z = (float) this.mThisWidth;
            if (width >= z) {
                height = matrix.left;
                if (height <= 0.0f) {
                    matrix = matrix.right;
                    if (matrix < z) {
                    }
                } else {
                    matrix = -height;
                    this.mCenterRect.set(matrix, z2, 0.0f, 0.0f);
                    return this.mCenterRect;
                }
            }
            z = (z - width) / true;
            matrix = matrix.left;
            matrix = z - matrix;
            this.mCenterRect.set(matrix, z2, 0.0f, 0.0f);
            return this.mCenterRect;
        }
        matrix = null;
        this.mCenterRect.set(matrix, z2, 0.0f, 0.0f);
        return this.mCenterRect;
    }

    protected void postTranslate(float f, float f2) {
        if (f != 0.0f || f2 != 0.0f) {
            this.mSuppMatrix.postTranslate(f, f2);
            setImageMatrix(getImageViewMatrix());
        }
    }

    protected void postScale(float f, float f2, float f3) {
        this.mSuppMatrix.postScale(f, f, f2, f3);
        setImageMatrix(getImageViewMatrix());
    }

    protected PointF getCenter() {
        return this.mCenter;
    }

    protected void zoomTo(float f) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        if (f < getMinScale()) {
            f = getMinScale();
        }
        PointF center = getCenter();
        zoomTo(f, center.x, center.y);
    }

    public void zoomTo(float f, float f2) {
        PointF center = getCenter();
        zoomTo(f, center.x, center.y, f2);
    }

    protected void zoomTo(float f, float f2, float f3) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        postScale(f / getScale(), f2, f3);
        onZoom(getScale());
        center(true, true);
    }

    public void scrollBy(float f, float f2) {
        panBy((double) f, (double) f2);
    }

    protected void panBy(double d, double d2) {
        RectF bitmapRect = getBitmapRect();
        this.mScrollRect.set((float) d, (float) d2, 0.0f, 0.0f);
        updateRect(bitmapRect, this.mScrollRect);
        d = this.mScrollRect;
        postTranslate(d.left, d.top);
        center(true, true);
    }

    protected void updateRect(RectF rectF, RectF rectF2) {
        if (rectF != null) {
            if (rectF.top >= 0.0f && rectF.bottom <= ((float) this.mThisHeight)) {
                rectF2.top = 0.0f;
            }
            if (rectF.left >= 0.0f && rectF.right <= ((float) this.mThisWidth)) {
                rectF2.left = 0.0f;
            }
            float f = rectF.top;
            if (rectF2.top + f >= 0.0f && rectF.bottom > ((float) this.mThisHeight)) {
                rectF2.top = (float) ((int) (0.0f - f));
            }
            f = rectF.bottom;
            float f2 = rectF2.top + f;
            int i = this.mThisHeight;
            if (f2 <= ((float) (i + 0)) && rectF.top < 0.0f) {
                rectF2.top = (float) ((int) (((float) (i + 0)) - f));
            }
            f = rectF.left;
            if (rectF2.left + f >= 0.0f) {
                rectF2.left = (float) ((int) (0.0f - f));
            }
            rectF = rectF.right;
            f = rectF2.left + rectF;
            int i2 = this.mThisWidth;
            if (f <= ((float) (i2 + 0))) {
                rectF2.left = (float) ((int) (((float) (i2 + 0)) - rectF));
            }
        }
    }

    protected void scrollBy(float f, float f2, double d) {
        final double d2 = (double) f;
        final double d3 = (double) f2;
        final long currentTimeMillis = System.currentTimeMillis();
        final double d4 = d;
        this.mHandler.post(new Runnable() {
            double old_x = 0.0d;
            double old_y = 0.0d;

            public void run() {
                double min = Math.min(d4, (double) (System.currentTimeMillis() - currentTimeMillis));
                double d = min;
                double easeOut = ImageViewTouchBase.this.mEasing.easeOut(d, 0.0d, d2, d4);
                double easeOut2 = ImageViewTouchBase.this.mEasing.easeOut(d, 0.0d, d3, d4);
                ImageViewTouchBase.this.panBy(easeOut - this.old_x, easeOut2 - this.old_y);
                this.old_x = easeOut;
                this.old_y = easeOut2;
                if (min < d4) {
                    ImageViewTouchBase.this.mHandler.post(this);
                    return;
                }
                ImageViewTouchBase imageViewTouchBase = ImageViewTouchBase.this;
                RectF center = imageViewTouchBase.getCenter(imageViewTouchBase.mSuppMatrix, true, true);
                if (center.left != 0.0f || center.top != 0.0f) {
                    ImageViewTouchBase.this.scrollBy(center.left, center.top);
                }
            }
        });
    }

    protected void zoomTo(float f, float f2, float f3, float f4) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        final long currentTimeMillis = System.currentTimeMillis();
        final float scale = getScale();
        final float f5 = f - scale;
        Matrix matrix = new Matrix(this.mSuppMatrix);
        matrix.postScale(f, f, f2, f3);
        RectF center = getCenter(matrix, true, true);
        final float f6 = f2 + (center.left * f);
        final float f7 = f3 + (center.top * f);
        final float f8 = f4;
        this.mHandler.post(new Runnable() {
            public void run() {
                float min = Math.min(f8, (float) (System.currentTimeMillis() - currentTimeMillis));
                ImageViewTouchBase.this.zoomTo(scale + ((float) ImageViewTouchBase.this.mEasing.easeInOut((double) min, 0.0d, (double) f5, (double) f8)), f6, f7);
                if (min < f8) {
                    ImageViewTouchBase.this.mHandler.post(this);
                    return;
                }
                ImageViewTouchBase imageViewTouchBase = ImageViewTouchBase.this;
                imageViewTouchBase.onZoomAnimationCompleted(imageViewTouchBase.getScale());
                ImageViewTouchBase.this.center(true, true);
            }
        });
    }

    public void dispose() {
        clear();
    }
}
