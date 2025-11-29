package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.pathview.PathsDrawable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.SpinnerStyle;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Random;

public class TaurusHeader extends InternalAbstract implements RefreshHeader {
    protected static final Interpolator ACCELERATE_DECELERATE_INTERPOLATOR = new AccelerateDecelerateInterpolator();
    protected static final int ANIMATION_DURATION = 1000;
    protected static final float CENTER_CLOUDS_FINAL_SCALE = 1.0f;
    protected static final float CENTER_CLOUDS_INITIAL_SCALE = 0.8f;
    protected static final int LOADING_ANIMATION_COEFFICIENT = 80;
    protected static final int MAX_WIND_LINE_WIDTH = 300;
    protected static final int MAX_WIND_X_OFFSET = 2000;
    protected static final int MIN_WIND_LINE_WIDTH = 50;
    protected static final int MIN_WIND_X_OFFSET = 1000;
    protected static final int RANDOM_Y_COEFFICIENT = 5;
    protected static final float SCALE_START_PERCENT = 0.5f;
    protected static final float SIDE_CLOUDS_FINAL_SCALE = 1.0f;
    protected static final float SIDE_CLOUDS_INITIAL_SCALE = 0.6f;
    protected static final int SLOW_DOWN_ANIMATION_COEFFICIENT = 6;
    protected static final int WIND_SET_AMOUNT = 10;
    protected static final int X_SIDE_CLOUDS_SLOW_DOWN_COF = 2;
    protected static final int Y_SIDE_CLOUDS_SLOW_DOWN_COF = 4;
    protected static int[] airplaneColors = new int[]{-1};
    protected static String[] airplanePaths = new String[]{"m23.01,81.48c-0.21,-0.3 -0.38,-0.83 -0.38,-1.19 0,-0.55 0.24,-0.78 1.5,-1.48 1.78,-0.97 2.62,-1.94 2.24,-2.57 -0.57,-0.93 -1.97,-1.24 -11.64,-2.59 -5.35,-0.74 -10.21,-1.44 -10.82,-1.54l-1.09,-0.18 1.19,-0.91c0.99,-0.76 1.38,-0.91 2.35,-0.91 0.64,0 6.39,0.33 12.79,0.74 6.39,0.41 12.09,0.71 12.65,0.67l1.03,-0.07 -1.24,-2.19C30.18,66.77 15.91,42 15.13,40.68l-0.51,-0.87 4.19,-1.26c2.3,-0.69 4.27,-1.26 4.37,-1.26 0.1,0 5.95,3.85 13,8.55 14.69,9.81 17.1,11.31 19.7,12.31 4.63,1.78 6.45,1.69 12.94,-0.64 13.18,-4.73 25.22,-9.13 25.75,-9.4 0.69,-0.36 3.6,1.33 -24.38,-14.22L50.73,23.07 46.74,16.42 42.75,9.77 43.63,8.89c0.83,-0.83 0.91,-0.86 1.46,-0.52 0.32,0.2 3.72,3.09 7.55,6.44 3.83,3.34 7.21,6.16 7.5,6.27 0.29,0.11 13.6,2.82 29.58,6.03 15.98,3.21 31.86,6.4 35.3,7.1l6.26,1.26 3.22,-1.13c41.63,-14.63 67.88,-23.23 85.38,-28 14.83,-4.04 23.75,-4.75 32.07,-2.57 7.04,1.84 9.87,4.88 7.71,8.27 -1.6,2.5 -4.6,4.63 -10.61,7.54 -5.94,2.88 -10.22,4.46 -25.4,9.41 -8.15,2.66 -16.66,5.72 -39.01,14.02 -66.79,24.82 -88.49,31.25 -121.66,36.07 -14.56,2.11 -24.17,2.95 -34.08,2.95 -5.43,0 -5.52,-0.01 -5.89,-0.54z"};
    protected static int[] cloudColors = new int[]{-1429742351, -571935747, -131587};
    protected static String[] cloudPaths = new String[]{"M551.81,1.01A65.42,65.42 0,0 0,504.38 21.5A50.65,50.65 0,0 0,492.4 20A50.65,50.65 0,0 0,441.75 70.65A50.65,50.65 0,0 0,492.4 121.3A50.65,50.65 0,0 0,511.22 117.64A65.42,65.42 0,0 0,517.45 122L586.25,122A65.42,65.42 0,0 0,599.79 110.78A59.79,59.79 0,0 0,607.81 122L696.34,122A59.79,59.79 0,0 0,711.87 81.9A59.79,59.79 0,0 0,652.07 22.11A59.79,59.79 0,0 0,610.93 38.57A65.42,65.42 0,0 0,551.81 1.01zM246.2,1.71A54.87,54.87 0,0 0,195.14 36.64A46.78,46.78 0,0 0,167.77 27.74A46.78,46.78 0,0 0,120.99 74.52A46.78,46.78 0,0 0,167.77 121.3A46.78,46.78 0,0 0,208.92 96.74A54.87,54.87 0,0 0,246.2 111.45A54.87,54.87 0,0 0,268.71 106.54A39.04,39.04 0,0 0,281.09 122L327.6,122A39.04,39.04 0,0 0,343.38 90.7A39.04,39.04 0,0 0,304.34 51.66A39.04,39.04 0,0 0,300.82 51.85A54.87,54.87 0,0 0,246.2 1.71z", "m506.71,31.37a53.11,53.11 0,0 0,-53.11 53.11,53.11 53.11,0 0,0 15.55,37.5h75.12a53.11,53.11 0,0 0,1.88 -2.01,28.49 28.49,0 0,0 0.81,2.01h212.96a96.72,96.72 0,0 0,-87.09 -54.85,96.72 96.72,0 0,0 -73.14,33.52 28.49,28.49 0,0 0,-26.74 -18.74,28.49 28.49,0 0,0 -13.16,3.23 53.11,53.11 0,0 0,0.03 -0.66,53.11 53.11,0 0,0 -53.11,-53.11zM206.23,31.81a53.81,53.81 0,0 0,-49.99 34.03,74.91 74.91,0 0,0 -47.45,-17 74.91,74.91 0,0 0,-73.54 60.82,31.3 31.3,0 0,0 -10.17,-1.73 31.3,31.3 0,0 0,-26.09 14.05L300.86,121.98a37.63,37.63 0,0 0,0.2 -3.85,37.63 37.63,0 0,0 -37.63,-37.63 37.63,37.63 0,0 0,-3.65 0.21,53.81 53.81,0 0,0 -53.54,-48.9z", "m424.05,36.88a53.46,53.46 0,0 0,-40.89 19.02,53.46 53.46,0 0,0 -1.34,1.76 62.6,62.6 0,0 0,-5.39 -0.27,62.6 62.6,0 0,0 -61.36,50.17 62.6,62.6 0,0 0,-0.53 3.51,15.83 15.83,0 0,0 -10.33,-3.84 15.83,15.83 0,0 0,-8.06 2.23,21.1 21.1,0 0,0 -18.31,-10.67 21.1,21.1 0,0 0,-19.47 12.97,21.81 21.81,0 0,0 -6.56,-1.01 21.81,21.81 0,0 0,-19.09 11.32L522.84,122.07a43.61,43.61 0,0 0,-43.11 -37.35,43.61 43.61,0 0,0 -2.57,0.09 53.46,53.46 0,0 0,-53.11 -47.93zM129.08,38.4a50.29,50.29 0,0 0,-50.29 50.29,50.29 50.29,0 0,0 2.37,15.06 15.48,15.83 0,0 0,-5.87 1.68,15.48 15.83,0 0,0 -0.98,0.58 16.53,16.18 0,0 0,-0.19 -0.21,16.53 16.18,0 0,0 -11.86,-4.91 16.53,16.18 0,0 0,-16.38 14.13,20.05 16.18,0 0,0 -14.97,7.04L223.95,122.07a42.56,42.56 0,0 0,1.14 -9.56,42.56 42.56,0 0,0 -42.56,-42.56 42.56,42.56 0,0 0,-6.58 0.54,50.29 50.29,0 0,0 -0,-0.01 50.29,50.29 0,0 0,-46.88 -32.07zM631.67,82.61a64.01,64.01 0,0 0,-44.9 18.42,26.73 26.73,0 0,0 -10.67,-2.24 26.73,26.73 0,0 0,-22.72 12.71,16.88 16.88,0 0,0 -0.25,-0.12 16.88,16.88 0,0 0,-6.57 -1.33,16.88 16.88,0 0,0 -16.15,12.03h160.36a64.01,64.01 0,0 0,-59.1 -39.46z"};
    protected boolean isRefreshing;
    protected Drawable mAirplane;
    protected Animation mAnimation;
    protected int mBackgroundColor;
    protected Drawable mCloudCenter;
    protected float mFinishTransformation;
    protected int mHeaderHeight;
    protected int mHeight;
    protected boolean mInverseDirection;
    protected RefreshKernel mKernel;
    protected float mLastAnimationTime;
    protected float mLoadingAnimationTime;
    protected Matrix mMatrix;
    protected boolean mNewWindSet;
    protected float mPercent;
    protected Random mRandom;
    protected float mWindLineWidth;
    protected Paint mWindPaint;
    protected Map<Float, Float> mWinds;

    /* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.TaurusHeader$3 */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$header$TaurusHeader$AnimationPart = new int[AnimationPart.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.TaurusHeader.AnimationPart.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$header$TaurusHeader$AnimationPart = r0;
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$header$TaurusHeader$AnimationPart;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.TaurusHeader.AnimationPart.FIRST;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$header$TaurusHeader$AnimationPart;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.TaurusHeader.AnimationPart.SECOND;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$header$TaurusHeader$AnimationPart;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.TaurusHeader.AnimationPart.THIRD;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$header$TaurusHeader$AnimationPart;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.TaurusHeader.AnimationPart.FOURTH;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.TaurusHeader.3.<clinit>():void");
        }
    }

    protected enum AnimationPart {
        FIRST,
        SECOND,
        THIRD,
        FOURTH
    }

    public TaurusHeader(Context context) {
        this(context, null);
    }

    public TaurusHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.isRefreshing = false;
        setMinimumHeight(SmartUtil.dp2px(100.0f));
        this.mMatrix = new Matrix();
        this.mWinds = new HashMap();
        this.mRandom = new Random();
        this.mWindPaint = new Paint();
        this.mWindPaint.setColor(-1);
        this.mWindPaint.setStrokeWidth((float) SmartUtil.dp2px(3.0f));
        this.mWindPaint.setAlpha(50);
        this.mSpinnerStyle = SpinnerStyle.FixedBehind;
        this.mAnimation = new Animation() {
            public void applyTransformation(float f, @NonNull Transformation transformation) {
                TaurusHeader.this.mLoadingAnimationTime = (f / 6.0f) * 80.0f;
                this.invalidate();
            }
        };
        this.mAnimation.setRepeatCount(-1);
        this.mAnimation.setRepeatMode(2);
        this.mAnimation.setInterpolator(ACCELERATE_DECELERATE_INTERPOLATOR);
        this.mAnimation.setDuration(1000);
        Drawable pathsDrawable = new PathsDrawable();
        if (!pathsDrawable.parserPaths(airplanePaths)) {
            pathsDrawable.declareOriginal(3, 3, 257, 79);
        }
        pathsDrawable.parserColors(airplaneColors);
        Drawable pathsDrawable2 = new PathsDrawable();
        if (!pathsDrawable2.parserPaths(cloudPaths)) {
            pathsDrawable2.declareOriginal(-1, 1, 761, 121);
        }
        pathsDrawable2.parserColors(cloudColors);
        this.mAirplane = pathsDrawable;
        this.mCloudCenter = pathsDrawable2;
        this.mAirplane.setBounds(0, 0, SmartUtil.dp2px(65.0f), SmartUtil.dp2px(20.0f));
        this.mCloudCenter.setBounds(0, 0, SmartUtil.dp2px(260.0f), SmartUtil.dp2px(45.0f));
        context = context.obtainStyledAttributes(attributeSet, R.styleable.Common_TaurusHeader);
        attributeSet = context.getColor(R.styleable.Common_TaurusHeader_common_thPrimaryColor, 0);
        if (attributeSet != null) {
            this.mBackgroundColor = attributeSet;
        } else {
            this.mBackgroundColor = -15614977;
        }
        context.recycle();
    }

    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        this.mKernel = refreshKernel;
        refreshKernel.requestDrawBackgroundFor(this, this.mBackgroundColor);
    }

    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        this.mHeight = i;
        this.mPercent = f;
        this.mHeaderHeight = i2;
        if (z) {
            this.mFinishTransformation = false;
        }
        invalidate();
    }

    public void onStartAnimator(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        this.isRefreshing = true;
        this.mFinishTransformation = null;
        startAnimation(this.mAnimation);
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        clearAnimation();
        if (z) {
            startAnimation(new Animation() {
                protected void applyTransformation(float f, Transformation transformation) {
                    if (f == 1.0f) {
                        TaurusHeader.this.isRefreshing = false;
                    }
                    TaurusHeader.this.mFinishTransformation = f;
                    this.invalidate();
                }
            });
            return 200;
        }
        this.isRefreshing = false;
        return 0;
    }

    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        this.mBackgroundColor = iArr[0];
        iArr = this.mKernel;
        if (iArr != null) {
            iArr.requestDrawBackgroundFor(this, this.mBackgroundColor);
        }
    }

    protected void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int i = this.mHeight;
        RefreshKernel refreshKernel = this.mKernel;
        Object obj = (refreshKernel == null || !equals(refreshKernel.getRefreshLayout().getRefreshFooter())) ? null : 1;
        if (obj != null) {
            canvas.save();
            canvas.translate(0.0f, (float) (getHeight() - this.mHeight));
        }
        drawWinds(canvas, width);
        drawAirplane(canvas, width, i);
        drawSideClouds(canvas, width, i);
        drawCenterClouds(canvas, width, i);
        if (obj != null) {
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }

    protected void drawWinds(Canvas canvas, int i) {
        if (this.isRefreshing) {
            while (this.mWinds.size() < 10) {
                double d = (double) this.mHeaderHeight;
                double random = Math.random() * 5.0d;
                Double.isNaN(d);
                float f = (float) (d / random);
                float random2 = random(1000, 2000);
                if (this.mWinds.size() > 1) {
                    float f2;
                    while (true) {
                        f2 = 0.0f;
                        while (f2 == 0.0f) {
                            double d2 = (double) this.mHeaderHeight;
                            double random3 = Math.random() * 5.0d;
                            Double.isNaN(d2);
                            float f3 = (float) (d2 / random3);
                            for (Entry key : this.mWinds.entrySet()) {
                                if (Math.abs(((Float) key.getKey()).floatValue() - f3) > ((float) (this.mHeaderHeight / 5))) {
                                    f2 = f3;
                                }
                            }
                        }
                        break;
                    }
                    f = f2;
                }
                this.mWinds.put(Float.valueOf(f), Float.valueOf(random2));
                drawWind(canvas, f, random2, i);
            }
            if (this.mWinds.size() >= 10) {
                for (Entry entry : this.mWinds.entrySet()) {
                    drawWind(canvas, ((Float) entry.getKey()).floatValue(), ((Float) entry.getValue()).floatValue(), i);
                }
            }
            if (!(this.mInverseDirection == null || this.mNewWindSet == null)) {
                this.mWinds.clear();
                this.mNewWindSet = null;
                this.mWindLineWidth = random(50, 300);
            }
            this.mLastAnimationTime = this.mLoadingAnimationTime;
        }
    }

    protected void drawWind(Canvas canvas, float f, float f2, int i) {
        i = (float) i;
        float f3 = (i + f2) / 13.333333f;
        float f4 = this.mLoadingAnimationTime;
        if (this.mLastAnimationTime - f4 > 0.0f) {
            this.mInverseDirection = true;
            f4 = 13.333333f - f4;
        } else {
            this.mNewWindSet = true;
            this.mInverseDirection = false;
        }
        i = (i - (f4 * f3)) + f2;
        f2 = this.mWindLineWidth;
        float f5 = i - f2;
        canvas.drawLine(f5, f, f5 + f2, f, this.mWindPaint);
    }

    protected void drawSideClouds(Canvas canvas, int i, int i2) {
        Matrix matrix = this.mMatrix;
        matrix.reset();
        Drawable drawable = this.mCloudCenter;
        float min = Math.min(1.0f, Math.abs(this.mPercent));
        if (isInEditMode()) {
            this.mHeaderHeight = i2;
            min = 1.0f;
        }
        float f = min - SCALE_START_PERCENT;
        float f2 = SIDE_CLOUDS_INITIAL_SCALE;
        if (f > 0.0f) {
            f2 = SIDE_CLOUDS_INITIAL_SCALE + ((f / SCALE_START_PERCENT) * 0.39999998f);
        }
        float f3 = ((float) this.mHeaderHeight) * (1.0f - min);
        min = 0.0f - (((float) drawable.getBounds().width()) / 2.0f);
        i = ((float) i) - (((float) drawable.getBounds().width()) / 2.0f);
        if (this.isRefreshing) {
            if (checkCurrentAnimationPart(AnimationPart.FIRST)) {
                min -= (getAnimationPartValue(AnimationPart.FIRST) * 2.0f) / 4.0f;
                f = getAnimationPartValue(AnimationPart.FIRST);
            } else if (checkCurrentAnimationPart(AnimationPart.SECOND)) {
                min -= (getAnimationPartValue(AnimationPart.SECOND) * 2.0f) / 4.0f;
                f = getAnimationPartValue(AnimationPart.SECOND);
            } else if (checkCurrentAnimationPart(AnimationPart.THIRD)) {
                min -= getAnimationPartValue(AnimationPart.THIRD) / 4.0f;
                f = getAnimationPartValue(AnimationPart.THIRD) * 2.0f;
            } else if (checkCurrentAnimationPart(AnimationPart.FOURTH)) {
                min -= getAnimationPartValue(AnimationPart.FOURTH) / 2.0f;
                f = (getAnimationPartValue(AnimationPart.FOURTH) * 2.0f) / 4.0f;
                i += f;
            }
            f /= 2.0f;
            i += f;
        }
        i2 = (float) (i2 + 2);
        float height = (((float) drawable.getBounds().height()) * f2) + f3 < i2 ? i2 - (((float) drawable.getBounds().height()) * f2) : f3;
        if ((((float) drawable.getBounds().height()) * f2) + f3 < i2) {
            f3 = i2 - (((float) drawable.getBounds().height()) * f2);
        }
        i2 = canvas.getSaveCount();
        canvas.save();
        canvas.translate(min, height);
        matrix.postScale(f2, f2, ((float) (drawable.getBounds().width() * 3)) / 4.0f, (float) drawable.getBounds().height());
        canvas.concat(matrix);
        drawable.setAlpha(100);
        drawable.draw(canvas);
        drawable.setAlpha(255);
        canvas.restoreToCount(i2);
        canvas.save();
        canvas.translate(i, f3);
        matrix.postScale(f2, f2, 0.0f, (float) drawable.getBounds().height());
        canvas.concat(matrix);
        drawable.setAlpha(100);
        drawable.draw(canvas);
        drawable.setAlpha(255);
        canvas.restoreToCount(i2);
    }

    protected void drawCenterClouds(Canvas canvas, int i, int i2) {
        Object obj;
        Matrix matrix = this.mMatrix;
        matrix.reset();
        float min = Math.min(1.0f, Math.abs(this.mPercent));
        if (isInEditMode()) {
            this.mHeaderHeight = i2;
            min = 1.0f;
        }
        float f = this.mPercent;
        Object obj2 = 1;
        if (f > 1.0f) {
            f = Math.abs(1.0f - f);
            obj = 1;
        } else {
            obj = null;
            f = 0.0f;
        }
        float f2 = min - SCALE_START_PERCENT;
        float f3 = CENTER_CLOUDS_INITIAL_SCALE;
        if (f2 > 0.0f) {
            f3 = CENTER_CLOUDS_INITIAL_SCALE + ((f2 / SCALE_START_PERCENT) * 0.19999999f);
        }
        int i3 = this.mHeaderHeight;
        f2 = ((float) i3) * min;
        min = (float) (i3 - (this.mCloudCenter.getBounds().height() / 2));
        if (f2 > min) {
            min = f2 - min;
        } else {
            min = 0.0f;
            obj2 = null;
        }
        i = (((float) i) / 1073741824) - (((float) this.mCloudCenter.getBounds().width()) / 2.0f);
        f2 -= obj2 != null ? (((float) this.mCloudCenter.getBounds().height()) / 2.0f) + min : ((float) this.mCloudCenter.getBounds().height()) / 2.0f;
        min = obj != null ? (f / 4.0f) + f3 : f3;
        f = obj != null ? (f / 2.0f) + f3 : f3;
        if (this.isRefreshing && obj == null) {
            if (checkCurrentAnimationPart(AnimationPart.FIRST)) {
                min = getAnimationPartValue(AnimationPart.FIRST);
            } else if (checkCurrentAnimationPart(AnimationPart.SECOND)) {
                min = getAnimationPartValue(AnimationPart.SECOND);
            } else {
                if (checkCurrentAnimationPart(AnimationPart.THIRD)) {
                    min = getAnimationPartValue(AnimationPart.THIRD);
                } else {
                    if (checkCurrentAnimationPart(AnimationPart.FOURTH)) {
                        min = getAnimationPartValue(AnimationPart.FOURTH);
                    }
                    f = min;
                }
                f3 += (min / 80.0f) / 6.0f;
                min = f3;
                f = min;
            }
            f3 -= (min / 80.0f) / 8.0f;
            min = f3;
            f = min;
        }
        matrix.postScale(min, f, ((float) this.mCloudCenter.getBounds().width()) / 2.0f, 0.0f);
        i2 = (float) (i2 + 2);
        if ((((float) this.mCloudCenter.getBounds().height()) * f) + f2 < i2) {
            f2 = i2 - (f * ((float) this.mCloudCenter.getBounds().height()));
        }
        i2 = canvas.getSaveCount();
        canvas.save();
        canvas.translate(i, f2);
        canvas.concat(matrix);
        this.mCloudCenter.draw(canvas);
        canvas.restoreToCount(i2);
    }

    protected void drawAirplane(Canvas canvas, int i, int i2) {
        float pow;
        Matrix matrix = this.mMatrix;
        matrix.reset();
        float f = this.mPercent;
        if (isInEditMode()) {
            this.mHeaderHeight = i2;
            f = 1.0f;
        }
        if (f > 1.0f) {
            pow = ((float) (1.0d - Math.pow(100.0d, (double) ((-(f - 1.0f)) / 2.0f)))) * 20.0f;
            f = 1.0f;
        } else {
            pow = 0.0f;
        }
        float width = ((((float) i) * f) / 2.0f) - (((float) this.mAirplane.getBounds().width()) / 2.0f);
        float height = (((float) this.mHeaderHeight) * (1.0f - (f / 2.0f))) - (((float) this.mAirplane.getBounds().height()) / 2.0f);
        f = this.mFinishTransformation;
        if (f > 0.0f) {
            height += (0.0f - height) * f;
            width += (((float) (i + this.mAirplane.getBounds().width())) - width) * this.mFinishTransformation;
        }
        if (this.isRefreshing != 0) {
            if (checkCurrentAnimationPart(AnimationPart.FIRST) != 0) {
                i = getAnimationPartValue(AnimationPart.FIRST);
            } else if (checkCurrentAnimationPart(AnimationPart.SECOND) != 0) {
                i = getAnimationPartValue(AnimationPart.SECOND);
            } else {
                if (checkCurrentAnimationPart(AnimationPart.THIRD) != 0) {
                    i = getAnimationPartValue(AnimationPart.THIRD);
                } else if (checkCurrentAnimationPart(AnimationPart.FOURTH) != 0) {
                    i = getAnimationPartValue(AnimationPart.FOURTH);
                }
                height += i;
            }
            height -= i;
        }
        if (pow > 0.0f) {
            matrix.postRotate(pow, ((float) this.mAirplane.getBounds().width()) / 1073741824, ((float) this.mAirplane.getBounds().height()) / 1073741824);
        }
        i = canvas.getSaveCount();
        canvas.save();
        canvas.translate(width, height);
        canvas.concat(matrix);
        this.mAirplane.draw(canvas);
        canvas.restoreToCount(i);
    }

    protected float random(int i, int i2) {
        return (float) (this.mRandom.nextInt((i2 - i) + 1) + i);
    }

    protected float getAnimationPartValue(AnimationPart animationPart) {
        animationPart = AnonymousClass3.$SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$header$TaurusHeader$AnimationPart[animationPart.ordinal()];
        if (animationPart == 1) {
            return this.mLoadingAnimationTime;
        }
        float f;
        int animationTimePart;
        if (animationPart == 2) {
            animationPart = (float) getAnimationTimePart(AnimationPart.FOURTH);
            f = this.mLoadingAnimationTime;
            animationTimePart = getAnimationTimePart(AnimationPart.FOURTH);
        } else if (animationPart == 3) {
            animationPart = this.mLoadingAnimationTime;
            f = (float) getAnimationTimePart(AnimationPart.SECOND);
            return animationPart - f;
        } else if (animationPart != 4) {
            return null;
        } else {
            animationPart = (float) getAnimationTimePart(AnimationPart.THIRD);
            f = this.mLoadingAnimationTime;
            animationTimePart = getAnimationTimePart(AnimationPart.FOURTH);
        }
        f -= (float) animationTimePart;
        return animationPart - f;
    }

    protected boolean checkCurrentAnimationPart(AnimationPart animationPart) {
        int i = AnonymousClass3.$SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$header$TaurusHeader$AnimationPart[animationPart.ordinal()];
        boolean z = false;
        if (i == 1) {
            if (this.mLoadingAnimationTime < ((float) getAnimationTimePart(AnimationPart.FOURTH))) {
                z = true;
            }
            return z;
        } else if (i == 2 || i == 3) {
            if (this.mLoadingAnimationTime < ((float) getAnimationTimePart(animationPart))) {
                z = true;
            }
            return z;
        } else if (i != 4) {
            return false;
        } else {
            if (this.mLoadingAnimationTime > ((float) getAnimationTimePart(AnimationPart.THIRD))) {
                z = true;
            }
            return z;
        }
    }

    protected int getAnimationTimePart(AnimationPart animationPart) {
        animationPart = AnonymousClass3.$SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$header$TaurusHeader$AnimationPart[animationPart.ordinal()];
        if (animationPart == 2) {
            return 40;
        }
        if (animationPart != 3) {
            return animationPart != 4 ? null : 20;
        } else {
            return getAnimationTimePart(AnimationPart.FOURTH) * 3;
        }
    }
}
