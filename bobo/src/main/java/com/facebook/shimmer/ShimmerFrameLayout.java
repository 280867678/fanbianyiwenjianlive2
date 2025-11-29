package com.facebook.shimmer;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;

public class ShimmerFrameLayout extends FrameLayout {
    private static final PorterDuffXfermode DST_IN_PORTER_DUFF_XFERMODE = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    private static final String TAG = "ShimmerFrameLayout";
    private Paint mAlphaPaint;
    private boolean mAnimationStarted;
    protected ValueAnimator mAnimator;
    private boolean mAutoStart;
    private int mDuration;
    private ViewTreeObserver.OnGlobalLayoutListener mGlobalLayoutListener;
    private Mask mMask;
    protected Bitmap mMaskBitmap;
    private int mMaskOffsetX;
    private int mMaskOffsetY;
    private Paint mMaskPaint;
    private MaskTranslation mMaskTranslation;
    private Bitmap mRenderMaskBitmap;
    private Bitmap mRenderUnmaskBitmap;
    private int mRepeatCount;
    private int mRepeatDelay;
    private int mRepeatMode;

    public enum MaskAngle {
        CW_0,
        CW_90,
        CW_180,
        CW_270
    }

    public enum MaskShape {
        LINEAR,
        RADIAL
    }

    /* access modifiers changed from: private */
    public static class Mask {
        public MaskAngle angle;
        public float dropoff;
        public int fixedHeight;
        public int fixedWidth;
        public float intensity;
        public float relativeHeight;
        public float relativeWidth;
        public MaskShape shape;
        public float tilt;

        private Mask() {
        }

        public int maskWidth(int i) {
            int i2 = this.fixedWidth;
            return i2 > 0 ? i2 : (int) (((float) i) * this.relativeWidth);
        }

        public int maskHeight(int i) {
            int i2 = this.fixedHeight;
            return i2 > 0 ? i2 : (int) (((float) i) * this.relativeHeight);
        }

        public int[] getGradientColors() {
            if (AnonymousClass3.$SwitchMap$com$facebook$shimmer$ShimmerFrameLayout$MaskShape[this.shape.ordinal()] != 2) {
                return new int[]{0, -16777216, -16777216, 0};
            }
            return new int[]{-16777216, -16777216, 0};
        }

        public float[] getGradientPositions() {
            if (AnonymousClass3.$SwitchMap$com$facebook$shimmer$ShimmerFrameLayout$MaskShape[this.shape.ordinal()] != 2) {
                return new float[]{Math.max(((1.0f - this.intensity) - this.dropoff) / 2.0f, 0.0f), Math.max((1.0f - this.intensity) / 2.0f, 0.0f), Math.min((this.intensity + 1.0f) / 2.0f, 1.0f), Math.min(((this.intensity + 1.0f) + this.dropoff) / 2.0f, 1.0f)};
            }
            return new float[]{0.0f, Math.min(this.intensity, 1.0f), Math.min(this.intensity + this.dropoff, 1.0f)};
        }
    }

    /* access modifiers changed from: private */
    public static class MaskTranslation {
        public int fromX;
        public int fromY;
        public int toX;
        public int toY;

        private MaskTranslation() {
        }

        public void set(int i, int i2, int i3, int i4) {
            this.fromX = i;
            this.fromY = i2;
            this.toX = i3;
            this.toY = i4;
        }
    }

    public ShimmerFrameLayout(Context context) {
        this(context, null, 0);
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setWillNotDraw(false);
        this.mMask = new Mask();
        this.mAlphaPaint = new Paint();
        this.mMaskPaint = new Paint();
        this.mMaskPaint.setAntiAlias(true);
        this.mMaskPaint.setDither(true);
        this.mMaskPaint.setFilterBitmap(true);
        this.mMaskPaint.setXfermode(DST_IN_PORTER_DUFF_XFERMODE);
        useDefaults();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ShimmerFrameLayout, 0, 0);
            try {
                if (obtainStyledAttributes.hasValue(0)) {
                    setAutoStart(obtainStyledAttributes.getBoolean(0, false));
                }
                if (obtainStyledAttributes.hasValue(1)) {
                    setBaseAlpha(obtainStyledAttributes.getFloat(1, 0.0f));
                }
                if (obtainStyledAttributes.hasValue(2)) {
                    setDuration(obtainStyledAttributes.getInt(2, 0));
                }
                if (obtainStyledAttributes.hasValue(3)) {
                    setRepeatCount(obtainStyledAttributes.getInt(3, 0));
                }
                if (obtainStyledAttributes.hasValue(4)) {
                    setRepeatDelay(obtainStyledAttributes.getInt(4, 0));
                }
                if (obtainStyledAttributes.hasValue(5)) {
                    setRepeatMode(obtainStyledAttributes.getInt(5, 0));
                }
                if (obtainStyledAttributes.hasValue(6)) {
                    int i2 = obtainStyledAttributes.getInt(6, 0);
                    if (i2 == 90) {
                        this.mMask.angle = MaskAngle.CW_90;
                    } else if (i2 == 180) {
                        this.mMask.angle = MaskAngle.CW_180;
                    } else if (i2 != 270) {
                        this.mMask.angle = MaskAngle.CW_0;
                    } else {
                        this.mMask.angle = MaskAngle.CW_270;
                    }
                }
                if (obtainStyledAttributes.hasValue(13)) {
                    if (obtainStyledAttributes.getInt(13, 0) != 1) {
                        this.mMask.shape = MaskShape.LINEAR;
                    } else {
                        this.mMask.shape = MaskShape.RADIAL;
                    }
                }
                if (obtainStyledAttributes.hasValue(7)) {
                    this.mMask.dropoff = obtainStyledAttributes.getFloat(7, 0.0f);
                }
                if (obtainStyledAttributes.hasValue(8)) {
                    this.mMask.fixedWidth = obtainStyledAttributes.getDimensionPixelSize(8, 0);
                }
                if (obtainStyledAttributes.hasValue(9)) {
                    this.mMask.fixedHeight = obtainStyledAttributes.getDimensionPixelSize(9, 0);
                }
                if (obtainStyledAttributes.hasValue(10)) {
                    this.mMask.intensity = obtainStyledAttributes.getFloat(10, 0.0f);
                }
                if (obtainStyledAttributes.hasValue(11)) {
                    this.mMask.relativeWidth = obtainStyledAttributes.getFloat(11, 0.0f);
                }
                if (obtainStyledAttributes.hasValue(12)) {
                    this.mMask.relativeHeight = obtainStyledAttributes.getFloat(12, 0.0f);
                }
                if (obtainStyledAttributes.hasValue(14)) {
                    this.mMask.tilt = obtainStyledAttributes.getFloat(14, 0.0f);
                }
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
    }

    public void useDefaults() {
        setAutoStart(false);
        setDuration(1000);
        setRepeatCount(-1);
        setRepeatDelay(0);
        setRepeatMode(1);
        this.mMask.angle = MaskAngle.CW_0;
        this.mMask.shape = MaskShape.LINEAR;
        Mask mask = this.mMask;
        mask.dropoff = 0.5f;
        mask.fixedWidth = 0;
        mask.fixedHeight = 0;
        mask.intensity = 0.0f;
        mask.relativeWidth = 1.0f;
        mask.relativeHeight = 1.0f;
        mask.tilt = 20.0f;
        this.mMaskTranslation = new MaskTranslation();
        setBaseAlpha(0.3f);
        resetAll();
    }

    public boolean isAutoStart() {
        return this.mAutoStart;
    }

    public void setAutoStart(boolean z) {
        this.mAutoStart = z;
        resetAll();
    }

    public float getBaseAlpha() {
        return ((float) this.mAlphaPaint.getAlpha()) / 255.0f;
    }

    public void setBaseAlpha(float f) {
        this.mAlphaPaint.setAlpha((int) (clamp(0.0f, 1.0f, f) * 255.0f));
        resetAll();
    }

    public int getDuration() {
        return this.mDuration;
    }

    public void setDuration(int i) {
        this.mDuration = i;
        resetAll();
    }

    public int getRepeatCount() {
        return this.mRepeatCount;
    }

    public void setRepeatCount(int i) {
        this.mRepeatCount = i;
        resetAll();
    }

    public int getRepeatDelay() {
        return this.mRepeatDelay;
    }

    public void setRepeatDelay(int i) {
        this.mRepeatDelay = i;
        resetAll();
    }

    public int getRepeatMode() {
        return this.mRepeatMode;
    }

    public void setRepeatMode(int i) {
        this.mRepeatMode = i;
        resetAll();
    }

    public MaskShape getMaskShape() {
        return this.mMask.shape;
    }

    public void setMaskShape(MaskShape maskShape) {
        this.mMask.shape = maskShape;
        resetAll();
    }

    public MaskAngle getAngle() {
        return this.mMask.angle;
    }

    public void setAngle(MaskAngle maskAngle) {
        this.mMask.angle = maskAngle;
        resetAll();
    }

    public float getDropoff() {
        return this.mMask.dropoff;
    }

    public void setDropoff(float f) {
        this.mMask.dropoff = f;
        resetAll();
    }

    public int getFixedWidth() {
        return this.mMask.fixedWidth;
    }

    public void setFixedWidth(int i) {
        this.mMask.fixedWidth = i;
        resetAll();
    }

    public int getFixedHeight() {
        return this.mMask.fixedHeight;
    }

    public void setFixedHeight(int i) {
        this.mMask.fixedHeight = i;
        resetAll();
    }

    public float getIntensity() {
        return this.mMask.intensity;
    }

    public void setIntensity(float f) {
        this.mMask.intensity = f;
        resetAll();
    }

    public float getRelativeWidth() {
        return this.mMask.relativeWidth;
    }

    public void setRelativeWidth(int i) {
        this.mMask.relativeWidth = (float) i;
        resetAll();
    }

    public float getRelativeHeight() {
        return this.mMask.relativeHeight;
    }

    public void setRelativeHeight(int i) {
        this.mMask.relativeHeight = (float) i;
        resetAll();
    }

    public float getTilt() {
        return this.mMask.tilt;
    }

    public void setTilt(float f) {
        this.mMask.tilt = f;
        resetAll();
    }

    public void startShimmerAnimation() {
        if (!this.mAnimationStarted) {
            getShimmerAnimation().start();
            this.mAnimationStarted = true;
        }
    }

    public void stopShimmerAnimation() {
        ValueAnimator valueAnimator = this.mAnimator;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.mAnimator.removeAllUpdateListeners();
            this.mAnimator.cancel();
        }
        this.mAnimator = null;
        this.mAnimationStarted = false;
    }

    public boolean isAnimationStarted() {
        return this.mAnimationStarted;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setMaskOffsetX(int i) {
        if (this.mMaskOffsetX != i) {
            this.mMaskOffsetX = i;
            invalidate();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setMaskOffsetY(int i) {
        if (this.mMaskOffsetY != i) {
            this.mMaskOffsetY = i;
            invalidate();
        }
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mGlobalLayoutListener == null) {
            this.mGlobalLayoutListener = getLayoutListener();
        }
        getViewTreeObserver().addOnGlobalLayoutListener(this.mGlobalLayoutListener);
    }

    private ViewTreeObserver.OnGlobalLayoutListener getLayoutListener() {
        return new ViewTreeObserver.OnGlobalLayoutListener() {
            /* class com.facebook.shimmer.ShimmerFrameLayout.AnonymousClass1 */

            public void onGlobalLayout() {
                boolean z = ShimmerFrameLayout.this.mAnimationStarted;
                ShimmerFrameLayout.this.resetAll();
                if (ShimmerFrameLayout.this.mAutoStart || z) {
                    ShimmerFrameLayout.this.startShimmerAnimation();
                }
            }
        };
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        stopShimmerAnimation();
        if (this.mGlobalLayoutListener != null) {
            getViewTreeObserver().removeGlobalOnLayoutListener(this.mGlobalLayoutListener);
            this.mGlobalLayoutListener = null;
        }
        super.onDetachedFromWindow();
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        if (!this.mAnimationStarted || getWidth() <= 0 || getHeight() <= 0) {
            super.dispatchDraw(canvas);
        } else {
            dispatchDrawUsingBitmap(canvas);
        }
    }

    private static float clamp(float f, float f2, float f3) {
        return Math.min(f2, Math.max(f, f3));
    }

    private boolean dispatchDrawUsingBitmap(Canvas canvas) {
        Bitmap tryObtainRenderUnmaskBitmap = tryObtainRenderUnmaskBitmap();
        Bitmap tryObtainRenderMaskBitmap = tryObtainRenderMaskBitmap();
        if (tryObtainRenderUnmaskBitmap == null || tryObtainRenderMaskBitmap == null) {
            return false;
        }
        drawUnmasked(new Canvas(tryObtainRenderUnmaskBitmap));
        canvas.drawBitmap(tryObtainRenderUnmaskBitmap, 0.0f, 0.0f, this.mAlphaPaint);
        drawMasked(new Canvas(tryObtainRenderMaskBitmap));
        canvas.drawBitmap(tryObtainRenderMaskBitmap, 0.0f, 0.0f, (Paint) null);
        return true;
    }

    private Bitmap tryObtainRenderUnmaskBitmap() {
        if (this.mRenderUnmaskBitmap == null) {
            this.mRenderUnmaskBitmap = tryCreateRenderBitmap();
        }
        return this.mRenderUnmaskBitmap;
    }

    private Bitmap tryObtainRenderMaskBitmap() {
        if (this.mRenderMaskBitmap == null) {
            this.mRenderMaskBitmap = tryCreateRenderBitmap();
        }
        return this.mRenderMaskBitmap;
    }

    private Bitmap tryCreateRenderBitmap() {
        int width = getWidth();
        int height = getHeight();
        try {
            return createBitmapAndGcIfNecessary(width, height);
        } catch (OutOfMemoryError unused) {
            StringBuilder sb = new StringBuilder("ShimmerFrameLayout failed to create working bitmap");
            sb.append(" (width = ");
            sb.append(width);
            sb.append(", height = ");
            sb.append(height);
            sb.append(")\n\n");
            for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                sb.append(stackTraceElement.toString());
                sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
            Log.d(TAG, sb.toString());
            return null;
        }
    }

    private void drawUnmasked(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    private void drawMasked(Canvas canvas) {
        Bitmap maskBitmap = getMaskBitmap();
        if (maskBitmap != null) {
            int i = this.mMaskOffsetX;
            canvas.clipRect(i, this.mMaskOffsetY, maskBitmap.getWidth() + i, this.mMaskOffsetY + maskBitmap.getHeight());
            super.dispatchDraw(canvas);
            canvas.drawBitmap(maskBitmap, (float) this.mMaskOffsetX, (float) this.mMaskOffsetY, this.mMaskPaint);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void resetAll() {
        stopShimmerAnimation();
        resetMaskBitmap();
        resetRenderedView();
    }

    private void resetMaskBitmap() {
        Bitmap bitmap = this.mMaskBitmap;
        if (bitmap != null) {
            bitmap.recycle();
            this.mMaskBitmap = null;
        }
    }

    private void resetRenderedView() {
        Bitmap bitmap = this.mRenderUnmaskBitmap;
        if (bitmap != null) {
            bitmap.recycle();
            this.mRenderUnmaskBitmap = null;
        }
        Bitmap bitmap2 = this.mRenderMaskBitmap;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.mRenderMaskBitmap = null;
        }
    }

    private Bitmap getMaskBitmap() {
        LinearGradient linearGradient;
        int i;
        int i2;
        int i3;
        Bitmap bitmap = this.mMaskBitmap;
        if (bitmap != null) {
            return bitmap;
        }
        int maskWidth = this.mMask.maskWidth(getWidth());
        int maskHeight = this.mMask.maskHeight(getHeight());
        this.mMaskBitmap = createBitmapAndGcIfNecessary(maskWidth, maskHeight);
        Canvas canvas = new Canvas(this.mMaskBitmap);
        if (AnonymousClass3.$SwitchMap$com$facebook$shimmer$ShimmerFrameLayout$MaskShape[this.mMask.shape.ordinal()] != 2) {
            int i4 = AnonymousClass3.$SwitchMap$com$facebook$shimmer$ShimmerFrameLayout$MaskAngle[this.mMask.angle.ordinal()];
            int i5 = 0;
            if (i4 != 2) {
                if (i4 == 3) {
                    i5 = maskWidth;
                    i3 = 0;
                    i2 = 0;
                } else if (i4 != 4) {
                    i2 = maskWidth;
                    i3 = 0;
                } else {
                    i3 = maskHeight;
                    i2 = 0;
                }
                i = 0;
            } else {
                i = maskHeight;
                i3 = 0;
                i2 = 0;
            }
            linearGradient = new LinearGradient((float) i5, (float) i3, (float) i2, (float) i, this.mMask.getGradientColors(), this.mMask.getGradientPositions(), Shader.TileMode.REPEAT);
        } else {
            double max = (double) Math.max(maskWidth, maskHeight);
            double sqrt = Math.sqrt(2.0d);
            Double.isNaN(max);
            linearGradient = new RadialGradient((float) (maskWidth / 2), (float) (maskHeight / 2), (float) (max / sqrt), this.mMask.getGradientColors(), this.mMask.getGradientPositions(), Shader.TileMode.REPEAT);
        }
        canvas.rotate(this.mMask.tilt, (float) (maskWidth / 2), (float) (maskHeight / 2));
        Paint paint = new Paint();
        paint.setShader(linearGradient);
        double sqrt2 = Math.sqrt(2.0d);
        double max2 = (double) Math.max(maskWidth, maskHeight);
        Double.isNaN(max2);
        int i6 = ((int) (sqrt2 * max2)) / 2;
        float f = (float) (-i6);
        canvas.drawRect(f, f, (float) (maskWidth + i6), (float) (maskHeight + i6), paint);
        return this.mMaskBitmap;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.facebook.shimmer.ShimmerFrameLayout$3  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$facebook$shimmer$ShimmerFrameLayout$MaskAngle = new int[MaskAngle.values().length];
        static final /* synthetic */ int[] $SwitchMap$com$facebook$shimmer$ShimmerFrameLayout$MaskShape = new int[MaskShape.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|(2:1|2)|3|5|6|7|8|(2:9|10)|11|13|14|(3:15|16|18)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0048 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x001f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002a */
        static {
            try {
                $SwitchMap$com$facebook$shimmer$ShimmerFrameLayout$MaskAngle[MaskAngle.CW_0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $SwitchMap$com$facebook$shimmer$ShimmerFrameLayout$MaskAngle[MaskAngle.CW_90.ordinal()] = 2;
            $SwitchMap$com$facebook$shimmer$ShimmerFrameLayout$MaskAngle[MaskAngle.CW_180.ordinal()] = 3;
            try {
                $SwitchMap$com$facebook$shimmer$ShimmerFrameLayout$MaskAngle[MaskAngle.CW_270.ordinal()] = 4;
            } catch (NoSuchFieldError unused2) {
            }
            $SwitchMap$com$facebook$shimmer$ShimmerFrameLayout$MaskShape[MaskShape.LINEAR.ordinal()] = 1;
            try {
                $SwitchMap$com$facebook$shimmer$ShimmerFrameLayout$MaskShape[MaskShape.RADIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private Animator getShimmerAnimation() {
        ValueAnimator valueAnimator = this.mAnimator;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        int width = getWidth();
        int height = getHeight();
        int i = AnonymousClass3.$SwitchMap$com$facebook$shimmer$ShimmerFrameLayout$MaskShape[this.mMask.shape.ordinal()];
        int i2 = AnonymousClass3.$SwitchMap$com$facebook$shimmer$ShimmerFrameLayout$MaskAngle[this.mMask.angle.ordinal()];
        if (i2 == 2) {
            this.mMaskTranslation.set(0, -height, 0, height);
        } else if (i2 == 3) {
            this.mMaskTranslation.set(width, 0, -width, 0);
        } else if (i2 != 4) {
            this.mMaskTranslation.set(-width, 0, width, 0);
        } else {
            this.mMaskTranslation.set(0, height, 0, -height);
        }
        this.mAnimator = ValueAnimator.ofFloat(0.0f, (((float) this.mRepeatDelay) / ((float) this.mDuration)) + 1.0f);
        this.mAnimator.setDuration((long) (this.mDuration + this.mRepeatDelay));
        this.mAnimator.setRepeatCount(this.mRepeatCount);
        this.mAnimator.setRepeatMode(this.mRepeatMode);
        this.mAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            /* class com.facebook.shimmer.ShimmerFrameLayout.AnonymousClass2 */

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float max = Math.max(0.0f, Math.min(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ShimmerFrameLayout shimmerFrameLayout = ShimmerFrameLayout.this;
                float f = 1.0f - max;
                shimmerFrameLayout.setMaskOffsetX((int) ((((float) shimmerFrameLayout.mMaskTranslation.fromX) * f) + (((float) ShimmerFrameLayout.this.mMaskTranslation.toX) * max)));
                ShimmerFrameLayout shimmerFrameLayout2 = ShimmerFrameLayout.this;
                shimmerFrameLayout2.setMaskOffsetY((int) ((((float) shimmerFrameLayout2.mMaskTranslation.fromY) * f) + (((float) ShimmerFrameLayout.this.mMaskTranslation.toY) * max)));
            }
        });
        return this.mAnimator;
    }

    protected static Bitmap createBitmapAndGcIfNecessary(int i, int i2) {
        try {
            return Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError unused) {
            System.gc();
            return Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        }
    }
}
