package com.slzhibo.library.ui.view.widget.imagezoom;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import com.slzhibo.library.ui.view.widget.imagezoom.graphics.FastBitmapDrawable;
import com.slzhibo.library.ui.view.widget.imagezoom.utils.IDisposable;

public abstract class ImageViewTouchBase extends ImageView implements IDisposable {
    protected static boolean DEBUG = false;
    public static final float MIN_SCALE_DIFF = 0.1f;
    public static final String TAG = "ImageViewTouchBase";
    public static final String VERSION = "4.1.0";
    public static final float ZOOM_INVALID = -1.0f;
    protected Matrix mBaseMatrix;
    protected boolean mBitmapChanged;
    protected RectF mBitmapRect;
    protected RectF mBitmapRectTmp;
    protected PointF mCenter;
    protected RectF mCenterRect;
    private Animator mCurrentAnimation;
    protected int mDefaultAnimationDuration;
    protected final Matrix mDisplayMatrix;
    private OnDrawableChangeListener mDrawableChangeListener;
    protected Runnable mLayoutRunnable;
    protected final float[] mMatrixValues;
    protected int mMaxFlingVelocity;
    protected float mMaxZoom;
    protected boolean mMaxZoomDefined;
    protected int mMinFlingVelocity;
    protected float mMinZoom;
    protected boolean mMinZoomDefined;
    protected Matrix mNextMatrix;
    private OnLayoutChangeListener mOnLayoutChangeListener;
    protected DisplayType mScaleType;
    protected boolean mScaleTypeChanged;
    protected PointF mScrollPoint;
    protected Matrix mSuppMatrix;
    protected boolean mUserScaled;
    protected RectF mViewPort;
    protected RectF mViewPortOld;

    public enum DisplayType {
        NONE,
        FIT_TO_SCREEN,
        FIT_IF_BIGGER,
        FIT_HEIGHT,
        FIT_WIDTH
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

    protected void updateRect(RectF rectF, PointF pointF) {
        if (rectF != null) {
        }
    }

    public ImageViewTouchBase(Context context) {
        this(context, null);
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mBaseMatrix = new Matrix();
        this.mSuppMatrix = new Matrix();
        this.mLayoutRunnable = null;
        this.mUserScaled = false;
        this.mMaxZoom = -1.0f;
        this.mMinZoom = -1.0f;
        this.mDisplayMatrix = new Matrix();
        this.mMatrixValues = new float[9];
        this.mScaleType = DisplayType.FIT_IF_BIGGER;
        this.mCenter = new PointF();
        this.mBitmapRect = new RectF();
        this.mBitmapRectTmp = new RectF();
        this.mCenterRect = new RectF();
        this.mScrollPoint = new PointF();
        this.mViewPort = new RectF();
        this.mViewPortOld = new RectF();
        init(context, attributeSet, i);
    }

    public boolean getBitmapChanged() {
        return this.mBitmapChanged;
    }

    public void setOnDrawableChangedListener(OnDrawableChangeListener onDrawableChangeListener) {
        this.mDrawableChangeListener = onDrawableChangeListener;
    }

    public void setOnLayoutChangeListener(OnLayoutChangeListener onLayoutChangeListener) {
        this.mOnLayoutChangeListener = onLayoutChangeListener;
    }

    protected void init(Context context, AttributeSet attributeSet, int i) {
        context = ViewConfiguration.get(context);
        this.mMinFlingVelocity = context.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = context.getScaledMaximumFlingVelocity();
        this.mDefaultAnimationDuration = getResources().getInteger(17694720);
        setScaleType(ScaleType.MATRIX);
    }

    public void clear() {
        setImageBitmap(null);
    }

    public void setDisplayType(DisplayType displayType) {
        if (displayType != this.mScaleType) {
            if (DEBUG) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("setDisplayType: ");
                stringBuilder.append(displayType);
                Log.i("ImageViewTouchBase", stringBuilder.toString());
            }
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
        if (DEBUG) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("setMinZoom: ");
            stringBuilder.append(f);
            Log.d("ImageViewTouchBase", stringBuilder.toString());
        }
        this.mMinZoom = f;
    }

    protected void setMaxScale(float f) {
        if (DEBUG) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("setMaxZoom: ");
            stringBuilder.append(f);
            Log.d("ImageViewTouchBase", stringBuilder.toString());
        }
        this.mMaxZoom = f;
    }

    protected void onViewPortChanged(float f, float f2, float f3, float f4) {
        this.mViewPort.set(f, f2, f3, f4);
        this.mCenter.x = this.mViewPort.centerX();
        this.mCenter.y = this.mViewPort.centerY();
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float height;
        ImageViewTouchBase imageViewTouchBase = this;
        boolean z2 = z;
        int i5 = i;
        int i6 = i2;
        int i7 = i3;
        int i8 = i4;
        String str = "ImageViewTouchBase";
        if (DEBUG) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("onLayout: ");
            stringBuilder.append(z2);
            stringBuilder.append(", bitmapChanged: ");
            stringBuilder.append(imageViewTouchBase.mBitmapChanged);
            stringBuilder.append(", scaleChanged: ");
            stringBuilder.append(imageViewTouchBase.mScaleTypeChanged);
            Log.e(str, stringBuilder.toString());
        }
        float f = 0.0f;
        if (z2) {
            imageViewTouchBase.mViewPortOld.set(imageViewTouchBase.mViewPort);
            onViewPortChanged((float) i5, (float) i6, (float) i7, (float) i8);
            f = imageViewTouchBase.mViewPort.width() - imageViewTouchBase.mViewPortOld.width();
            height = imageViewTouchBase.mViewPort.height() - imageViewTouchBase.mViewPortOld.height();
        } else {
            height = 0.0f;
        }
        super.onLayout(z, i, i2, i3, i4);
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
            if (z2 || imageViewTouchBase.mBitmapChanged || imageViewTouchBase.mScaleTypeChanged) {
                onLayoutChanged(i5, i6, i7, i8);
            }
            if (imageViewTouchBase.mBitmapChanged) {
                z2 = false;
                imageViewTouchBase.mBitmapChanged = false;
            } else {
                z2 = false;
            }
            if (imageViewTouchBase.mScaleTypeChanged) {
                imageViewTouchBase.mScaleTypeChanged = z2;
            }
        } else if (z2 || imageViewTouchBase.mScaleTypeChanged || imageViewTouchBase.mBitmapChanged) {
            StringBuilder stringBuilder2;
            StringBuilder stringBuilder3;
            StringBuilder stringBuilder4;
            float scale;
            if (imageViewTouchBase.mBitmapChanged) {
                imageViewTouchBase.mUserScaled = false;
                imageViewTouchBase.mBaseMatrix.reset();
                if (!imageViewTouchBase.mMinZoomDefined) {
                    imageViewTouchBase.mMinZoom = -1.0f;
                }
                if (!imageViewTouchBase.mMaxZoomDefined) {
                    imageViewTouchBase.mMaxZoom = -1.0f;
                }
            }
            float defaultScale = getDefaultScale(getDisplayType());
            float scale2 = getScale(imageViewTouchBase.mBaseMatrix);
            float scale3 = getScale();
            float min = Math.min(1.0f, 1.0f / scale2);
            getProperBaseMatrix(drawable, imageViewTouchBase.mBaseMatrix, imageViewTouchBase.mViewPort);
            float scale4 = getScale(imageViewTouchBase.mBaseMatrix);
            String str2 = "old scale: ";
            String str3 = "old min scale: ";
            if (DEBUG) {
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append("old matrix scale: ");
                stringBuilder5.append(scale2);
                Log.d(str, stringBuilder5.toString());
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("new matrix scale: ");
                stringBuilder2.append(scale4);
                Log.d(str, stringBuilder2.toString());
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str3);
                stringBuilder2.append(min);
                Log.d(str, stringBuilder2.toString());
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str2);
                stringBuilder2.append(scale3);
                Log.d(str, stringBuilder2.toString());
            }
            if (!imageViewTouchBase.mBitmapChanged) {
                if (!imageViewTouchBase.mScaleTypeChanged) {
                    if (z2) {
                        float f2;
                        if (imageViewTouchBase.mMinZoomDefined) {
                            f2 = -1.0f;
                        } else {
                            f2 = -1.0f;
                            imageViewTouchBase.mMinZoom = -1.0f;
                        }
                        if (!imageViewTouchBase.mMaxZoomDefined) {
                            imageViewTouchBase.mMaxZoom = f2;
                        }
                        setImageMatrix(getImageViewMatrix());
                        postTranslate(-f, -height);
                        if (imageViewTouchBase.mUserScaled) {
                            scale4 = Math.abs(scale3 - min) > 0.1f ? (scale2 / scale4) * scale3 : 1.0f;
                            if (DEBUG) {
                                stringBuilder2 = new StringBuilder();
                                stringBuilder2.append("userScaled. scale=");
                                stringBuilder2.append(scale4);
                                Log.v(str, stringBuilder2.toString());
                            }
                            zoomTo(scale4);
                        } else {
                            f2 = getDefaultScale(getDisplayType());
                            if (DEBUG) {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append("!userScaled. scale=");
                                stringBuilder.append(f2);
                                Log.v(str, stringBuilder.toString());
                            }
                            zoomTo(f2);
                            scale4 = f2;
                        }
                        if (DEBUG) {
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(str3);
                            stringBuilder2.append(defaultScale);
                            Log.d(str, stringBuilder2.toString());
                            StringBuilder stringBuilder6 = new StringBuilder();
                            stringBuilder6.append(str2);
                            stringBuilder6.append(scale3);
                            Log.d(str, stringBuilder6.toString());
                            stringBuilder3 = new StringBuilder();
                            stringBuilder3.append("new scale: ");
                            stringBuilder3.append(scale4);
                            Log.d(str, stringBuilder3.toString());
                        }
                    } else {
                        scale4 = 1.0f;
                    }
                    if (scale4 > getMaxScale() || scale4 < getMinScale()) {
                        zoomTo(scale4);
                    }
                    center(true, true);
                    if (imageViewTouchBase.mBitmapChanged) {
                        onDrawableChanged(drawable);
                    }
                    if (z2 || imageViewTouchBase.mBitmapChanged || imageViewTouchBase.mScaleTypeChanged) {
                        onLayoutChanged(i, i2, i3, i8);
                    }
                    if (imageViewTouchBase.mScaleTypeChanged) {
                        z2 = false;
                    } else {
                        z2 = false;
                        imageViewTouchBase.mScaleTypeChanged = false;
                    }
                    if (imageViewTouchBase.mBitmapChanged) {
                        imageViewTouchBase.mBitmapChanged = z2;
                    }
                    if (DEBUG) {
                        stringBuilder4 = new StringBuilder();
                        stringBuilder4.append("scale: ");
                        stringBuilder4.append(getScale());
                        stringBuilder4.append(", minScale: ");
                        stringBuilder4.append(getMinScale());
                        stringBuilder4.append(", maxScale: ");
                        stringBuilder4.append(getMaxScale());
                        Log.d(str, stringBuilder4.toString());
                    }
                }
            }
            if (DEBUG) {
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("display type: ");
                stringBuilder3.append(getDisplayType());
                Log.d(str, stringBuilder3.toString());
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("newMatrix: ");
                stringBuilder3.append(imageViewTouchBase.mNextMatrix);
                Log.d(str, stringBuilder3.toString());
            }
            Matrix matrix = imageViewTouchBase.mNextMatrix;
            if (matrix != null) {
                imageViewTouchBase.mSuppMatrix.set(matrix);
                imageViewTouchBase.mNextMatrix = null;
                scale = getScale();
            } else {
                imageViewTouchBase.mSuppMatrix.reset();
                scale = getDefaultScale(getDisplayType());
            }
            scale4 = scale;
            setImageMatrix(getImageViewMatrix());
            if (scale4 != getScale()) {
                if (DEBUG) {
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("scale != getScale: ");
                    stringBuilder3.append(scale4);
                    stringBuilder3.append(" != ");
                    stringBuilder3.append(getScale());
                    Log.v(str, stringBuilder3.toString());
                }
                zoomTo(scale4);
            }
            zoomTo(scale4);
            center(true, true);
            if (imageViewTouchBase.mBitmapChanged) {
                onDrawableChanged(drawable);
            }
            onLayoutChanged(i, i2, i3, i8);
            if (imageViewTouchBase.mScaleTypeChanged) {
                z2 = false;
            } else {
                z2 = false;
                imageViewTouchBase.mScaleTypeChanged = false;
            }
            if (imageViewTouchBase.mBitmapChanged) {
                imageViewTouchBase.mBitmapChanged = z2;
            }
            if (DEBUG) {
                stringBuilder4 = new StringBuilder();
                stringBuilder4.append("scale: ");
                stringBuilder4.append(getScale());
                stringBuilder4.append(", minScale: ");
                stringBuilder4.append(getMinScale());
                stringBuilder4.append(", maxScale: ");
                stringBuilder4.append(getMaxScale());
                Log.d(str, stringBuilder4.toString());
            }
        }
    }

    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        String str = "ImageViewTouchBase";
        if (DEBUG != null) {
            configuration = new StringBuilder();
            configuration.append("onConfigurationChanged. scale: ");
            configuration.append(getScale());
            configuration.append(", minScale: ");
            configuration.append(getMinScale());
            configuration.append(", mUserScaled: ");
            configuration.append(this.mUserScaled);
            Log.i(str, configuration.toString());
        }
        if (this.mUserScaled != null) {
            this.mUserScaled = Math.abs(getScale() - getMinScale()) > 0.1f ? true : null;
        }
        if (DEBUG != null) {
            configuration = new StringBuilder();
            configuration.append("mUserScaled: ");
            configuration.append(this.mUserScaled);
            Log.v(str, configuration.toString());
        }
    }

    public void resetDisplay() {
        this.mBitmapChanged = true;
        requestLayout();
    }

    public void resetMatrix() {
        String str = "ImageViewTouchBase";
        if (DEBUG) {
            Log.i(str, "resetMatrix");
        }
        this.mSuppMatrix = new Matrix();
        float defaultScale = getDefaultScale(getDisplayType());
        setImageMatrix(getImageViewMatrix());
        if (DEBUG) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("default scale: ");
            stringBuilder.append(defaultScale);
            stringBuilder.append(", scale: ");
            stringBuilder.append(getScale());
            Log.d(str, stringBuilder.toString());
        }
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
        if (displayType == DisplayType.FIT_HEIGHT) {
            return ((float) getHeight()) / (getYScale(this.mBaseMatrix) * this.mBitmapRect.height());
        }
        if (displayType == DisplayType.FIT_WIDTH) {
            return ((float) getWidth()) / (getXScale(this.mBaseMatrix) * this.mBitmapRect.width());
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
        setImageDrawableInternal(drawable, matrix, f, f2);
    }

    protected void setImageDrawableInternal(Drawable drawable, Matrix matrix, float f, float f2) {
        this.mBaseMatrix.reset();
        super.setImageDrawable(drawable);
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
            if (getDisplayType() == DisplayType.FIT_TO_SCREEN || getDisplayType() == DisplayType.FIT_IF_BIGGER) {
                if (this.mMinZoom >= 1.0f) {
                    this.mMinZoomDefined = false;
                    this.mMinZoom = -1.0f;
                }
                if (this.mMaxZoom <= 1.0f) {
                    this.mMaxZoomDefined = true;
                    this.mMaxZoom = -1.0f;
                }
            }
        }
        if (matrix != null) {
            this.mNextMatrix = new Matrix(matrix);
        }
        if (DEBUG != null) {
            matrix = new StringBuilder();
            matrix.append("mMinZoom: ");
            matrix.append(this.mMinZoom);
            matrix.append(", mMaxZoom: ");
            matrix.append(this.mMaxZoom);
            Log.v("ImageViewTouchBase", matrix.toString());
        }
        this.mBitmapChanged = true;
        updateDrawable(drawable);
        requestLayout();
    }

    protected void updateDrawable(Drawable drawable) {
        if (drawable != null) {
            this.mBitmapRect.set(0.0f, 0.0f, (float) drawable.getIntrinsicWidth(), (float) drawable.getIntrinsicHeight());
        } else {
            this.mBitmapRect.setEmpty();
        }
    }

    protected void onDrawableChanged(Drawable drawable) {
        if (DEBUG) {
            String str = "ImageViewTouchBase";
            Log.i(str, "onDrawableChanged");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("scale: ");
            stringBuilder.append(getScale());
            stringBuilder.append(", minScale: ");
            stringBuilder.append(getMinScale());
            Log.v(str, stringBuilder.toString());
        }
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
        if (DEBUG) {
            Log.i("ImageViewTouchBase", "onLayoutChanged");
        }
        fireOnLayoutChangeListener(i, i2, i3, i4);
    }

    protected float computeMaxZoom() {
        if (getDrawable() == null) {
            return 1.0f;
        }
        float max = Math.max(this.mBitmapRect.width() / this.mViewPort.width(), this.mBitmapRect.height() / this.mViewPort.height()) * 4.0f;
        if (DEBUG) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("computeMaxZoom: ");
            stringBuilder.append(max);
            Log.i("ImageViewTouchBase", stringBuilder.toString());
        }
        return max;
    }

    protected float computeMinZoom() {
        String str = "ImageViewTouchBase";
        if (DEBUG) {
            Log.i(str, "computeMinZoom");
        }
        if (getDrawable() == null) {
            return 1.0f;
        }
        float min = Math.min(1.0f, 1.0f / getScale(this.mBaseMatrix));
        if (DEBUG) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("computeMinZoom: ");
            stringBuilder.append(min);
            Log.i(str, stringBuilder.toString());
        }
        return min;
    }

    public float getMaxScale() {
        if (this.mMaxZoom == -1.0f) {
            this.mMaxZoom = computeMaxZoom();
        }
        return this.mMaxZoom;
    }

    public float getMinScale() {
        String str = "ImageViewTouchBase";
        if (DEBUG) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("getMinScale, mMinZoom: ");
            stringBuilder.append(this.mMinZoom);
            Log.i(str, stringBuilder.toString());
        }
        if (this.mMinZoom == -1.0f) {
            this.mMinZoom = computeMinZoom();
        }
        if (DEBUG) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("mMinZoom: ");
            stringBuilder.append(this.mMinZoom);
            Log.v(str, stringBuilder.toString());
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

    protected void getProperBaseMatrix(Drawable drawable, Matrix matrix, RectF rectF) {
        drawable = this.mBitmapRect.width();
        float height = this.mBitmapRect.height();
        matrix.reset();
        float min = Math.min(rectF.width() / drawable, rectF.height() / height);
        matrix.postScale(min, min);
        matrix.postTranslate(rectF.left, rectF.top);
        matrix.postTranslate((rectF.width() - (drawable * min)) / 2.0f, (rectF.height() - (height * min)) / 1073741824);
        printMatrix(matrix);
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
        getImageViewMatrix(matrix).mapRect(this.mBitmapRectTmp, this.mBitmapRect);
        return this.mBitmapRectTmp;
    }

    protected float getYScale(Matrix matrix) {
        return getValue(matrix, 4);
    }

    protected float getXScale(Matrix matrix) {
        return getValue(matrix, 0);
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
        RectF rectF;
        this.mCenterRect.set(0.0f, 0.0f, 0.0f, 0.0f);
        matrix = getBitmapRect(matrix);
        float height = matrix.height();
        float width = matrix.width();
        if (z2) {
            if (height < this.mViewPort.height()) {
                z2 = ((this.mViewPort.height() - height) / true) - (matrix.top - this.mViewPort.top);
            } else {
                z2 = matrix.top;
                rectF = this.mViewPort;
                float f = rectF.top;
                if (z2 > f) {
                    z2 = -(z2 - f);
                } else {
                    z2 = matrix.bottom;
                    height = rectF.bottom;
                    if (z2 < height) {
                        z2 = height - z2;
                    }
                }
            }
            if (z) {
                if (width >= this.mViewPort.width()) {
                    z = (this.mViewPort.width() - width) / true;
                    matrix = matrix.left - this.mViewPort.left;
                } else {
                    z = matrix.left;
                    rectF = this.mViewPort;
                    width = rectF.left;
                    if (z <= width) {
                        matrix = -(z - width);
                        this.mCenterRect.set(matrix, z2, 0.0f, 0.0f);
                        return this.mCenterRect;
                    }
                    matrix = matrix.right;
                    z = rectF.right;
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
            if (width >= this.mViewPort.width()) {
                z = matrix.left;
                rectF = this.mViewPort;
                width = rectF.left;
                if (z <= width) {
                    matrix = matrix.right;
                    z = rectF.right;
                    if (matrix < z) {
                    }
                } else {
                    matrix = -(z - width);
                    this.mCenterRect.set(matrix, z2, 0.0f, 0.0f);
                    return this.mCenterRect;
                }
            }
            z = (this.mViewPort.width() - width) / true;
            matrix = matrix.left - this.mViewPort.left;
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
        String str = "ImageViewTouchBase";
        if (DEBUG) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("zoomTo: ");
            stringBuilder.append(f);
            Log.i(str, stringBuilder.toString());
        }
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        if (f < getMinScale()) {
            f = getMinScale();
        }
        if (DEBUG) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("sanitized scale: ");
            stringBuilder.append(f);
            Log.d(str, stringBuilder.toString());
        }
        PointF center = getCenter();
        zoomTo(f, center.x, center.y);
    }

    public void zoomTo(float f, long j) {
        PointF center = getCenter();
        zoomTo(f, center.x, center.y, j);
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
        this.mScrollPoint.set((float) d, (float) d2);
        updateRect(bitmapRect, this.mScrollPoint);
        d = this.mScrollPoint;
        if (d.x != 0.0f || d.y != 0.0d) {
            d = this.mScrollPoint;
            postTranslate(d.x, d.y);
            center(true, true);
        }
    }

    protected void stopAllAnimations() {
        Animator animator = this.mCurrentAnimation;
        if (animator != null) {
            animator.cancel();
            this.mCurrentAnimation = null;
        }
    }

    protected void scrollBy(float f, float f2, long j) {
        f = ValueAnimator.ofFloat(new float[]{0.0f, f}).setDuration(j);
        f2 = ValueAnimator.ofFloat(new float[]{0.0f, f2}).setDuration(j);
        stopAllAnimations();
        this.mCurrentAnimation = new AnimatorSet();
        ((AnimatorSet) this.mCurrentAnimation).playTogether(new Animator[]{f, f2});
        this.mCurrentAnimation.setDuration(j);
        this.mCurrentAnimation.setInterpolator(new DecelerateInterpolator());
        this.mCurrentAnimation.start();
        f2.addUpdateListener(new AnimatorUpdateListener() {
            float oldValueX = 0.0f;
            float oldValueY = 0.0f;

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                valueAnimator = ((Float) f.getAnimatedValue()).floatValue();
                float floatValue = ((Float) f2.getAnimatedValue()).floatValue();
                ImageViewTouchBase.this.panBy((double) (valueAnimator - this.oldValueX), (double) (floatValue - this.oldValueY));
                this.oldValueX = valueAnimator;
                this.oldValueY = floatValue;
                ImageViewTouchBase.this.postInvalidateOnAnimation();
            }
        });
        this.mCurrentAnimation.addListener(new AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
                animator = ImageViewTouchBase.this;
                animator = animator.getCenter(animator.mSuppMatrix, true, true);
                if (animator.left != 0.0f || animator.top != 0.0f) {
                    ImageViewTouchBase.this.scrollBy(animator.left, animator.top);
                }
            }
        });
    }

    protected void zoomTo(float f, float f2, float f3, long j) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        float scale = getScale();
        Matrix matrix = new Matrix(this.mSuppMatrix);
        matrix.postScale(f, f, f2, f3);
        RectF center = getCenter(matrix, true, true);
        f2 += center.left * f;
        f3 += center.top * f;
        stopAllAnimations();
        f = ValueAnimator.ofFloat(new float[]{scale, f});
        f.setDuration(j);
        f.setInterpolator(new DecelerateInterpolator(1.0f));
        f.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ImageViewTouchBase.this.zoomTo(((Float) valueAnimator.getAnimatedValue()).floatValue(), f2, f3);
                ImageViewTouchBase.this.postInvalidateOnAnimation();
            }
        });
        f.start();
    }

    public void dispose() {
        clear();
    }

    protected void onDraw(Canvas canvas) {
        if (getScaleType() == ScaleType.FIT_XY) {
            Drawable drawable = getDrawable();
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        super.onDraw(canvas);
    }
}
