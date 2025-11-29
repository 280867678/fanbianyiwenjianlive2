package moe.codeest.enviews;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import com.shuyu.gsyvideoplayer.R;

/* loaded from: classes2.dex */
public class ENDownloadView extends View {
    private static final int DEFAULT_BG_LINE_COLOR = -12959931;
    private static final int DEFAULT_BG_LINE_WIDTH = 9;
    private static final int DEFAULT_DOWNLOAD_TIME = 2000;
    private static final DownloadUnit DEFAULT_DOWNLOAD_UNIT = DownloadUnit.B;
    private static final int DEFAULT_LINE_COLOR = -1;
    private static final int DEFAULT_LINE_WIDTH = 9;
    private static final int DEFAULT_RIPPLE_SPEED = 2;
    private static final int DEFAULT_STATE = 0;
    private static final int DEFAULT_TEXT_COLOR = -1;
    private static final int DEFAULT_TEXT_SIZE = 14;
    public static final int STATE_DOWNLOADING = 1;
    public static final int STATE_END = 2;
    public static final int STATE_PRE = 0;
    public static final int STATE_RESET = 3;
    private float mBaseLength;
    private float mBaseRippleLength;
    private Paint mBgPaint;
    private float mCenterX;
    private float mCenterY;
    private float mCircleRadius;
    private RectF mClipRectF;
    private float mCurrentRippleX;
    private double mCurrentSize;
    private int mCurrentState;
    private int mDownloadTime;
    private float mFraction;
    private float mHeight;
    private Paint mPaint;
    private Path mPath;
    private RectF mRectF;
    private Paint mTextPaint;
    private int mTextSize;
    private double mTotalSize;
    private DownloadUnit mUnit;
    ValueAnimator mValueAnimator;
    private float mWidth;
    private OnDownloadStateListener onDownloadStateListener;

    /* loaded from: classes2.dex */
    public enum DownloadUnit {
        GB,
        MB,
        KB,
        B,
        NONE
    }

    /* loaded from: classes2.dex */
    interface OnDownloadStateListener {
        void onDownloadFinish();

        void onResetFinish();
    }

    public ENDownloadView(Context context) {
        super(context);
    }

    public ENDownloadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.download);
        int color = obtainStyledAttributes.getColor(R.styleable.download_download_line_color, -1);
        int color2 = obtainStyledAttributes.getColor(R.styleable.download_download_bg_line_color, DEFAULT_BG_LINE_COLOR);
        int color3 = obtainStyledAttributes.getColor(R.styleable.download_download_text_color, -1);
        int integer = obtainStyledAttributes.getInteger(R.styleable.download_download_line_width, 9);
        int integer2 = obtainStyledAttributes.getInteger(R.styleable.download_download_bg_line_width, 9);
        int integer3 = obtainStyledAttributes.getInteger(R.styleable.download_download_text_size, 14);
        obtainStyledAttributes.recycle();
        this.mPaint = new Paint(1);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mPaint.setStrokeWidth(integer);
        this.mPaint.setColor(color);
        this.mBgPaint = new Paint(1);
        this.mBgPaint.setStyle(Paint.Style.STROKE);
        this.mBgPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mBgPaint.setStrokeWidth(integer2);
        this.mBgPaint.setColor(color2);
        this.mTextPaint = new Paint(1);
        this.mTextPaint.setColor(color3);
        this.mTextPaint.setTextSize(integer3);
        this.mTextPaint.setTextAlign(Paint.Align.CENTER);
        this.mPath = new Path();
        this.mTextSize = integer3;
        this.mCurrentState = 0;
        this.mUnit = DEFAULT_DOWNLOAD_UNIT;
        this.mDownloadTime = 2000;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mWidth = i;
        this.mHeight = i2;
        float f = this.mWidth;
        this.mCenterX = f / 2.0f;
        this.mCenterY = this.mHeight / 2.0f;
        this.mCircleRadius = (f * 5.0f) / 12.0f;
        float f2 = this.mCircleRadius;
        this.mBaseLength = f2 / 3.0f;
        this.mBaseRippleLength = (this.mBaseLength * 4.4f) / 12.0f;
        float f3 = this.mCenterX;
        this.mCurrentRippleX = f3 - (this.mBaseRippleLength * 10.0f);
        float f4 = this.mCenterY;
        this.mRectF = new RectF(f3 - f2, f4 - f2, f3 + f2, f4 + f2);
        float f5 = this.mCenterX;
        float f6 = this.mBaseRippleLength;
        this.mClipRectF = new RectF(f5 - (f6 * 6.0f), 0.0f, f5 + (f6 * 6.0f), this.mHeight);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.mCurrentState;
        if (i != 0) {
            if (i == 1) {
                float f = this.mFraction;
                if (f <= 0.2d) {
                    this.mTextPaint.setTextSize((this.mTextSize / 0.2f) * f);
                }
                canvas.drawCircle(this.mCenterX, this.mCenterY, this.mCircleRadius, this.mBgPaint);
                canvas.drawArc(this.mRectF, -90.0f, this.mFraction * 359.99f, false, this.mPaint);
                this.mPath.reset();
                this.mCurrentRippleX += 2.0f;
                float f2 = this.mCurrentRippleX;
                float f3 = this.mCenterX;
                float f4 = this.mBaseRippleLength;
                if (f2 > f3 - (6.0f * f4)) {
                    this.mCurrentRippleX = f3 - (f4 * 10.0f);
                }
                this.mPath.moveTo(this.mCurrentRippleX, this.mCenterY);
                for (int i2 = 0; i2 < 4; i2++) {
                    Path path = this.mPath;
                    float f5 = this.mBaseRippleLength;
                    path.rQuadTo(f5, (-(1.0f - this.mFraction)) * f5, f5 * 2.0f, 0.0f);
                    Path path2 = this.mPath;
                    float f6 = this.mBaseRippleLength;
                    path2.rQuadTo(f6, (1.0f - this.mFraction) * f6, f6 * 2.0f, 0.0f);
                }
                canvas.save();
                canvas.clipRect(this.mClipRectF);
                canvas.drawPath(this.mPath, this.mPaint);
                canvas.restore();
                if (this.mUnit != DownloadUnit.NONE) {
                    int i3 = (this.mCurrentSize > 0.0d ? 1 : (this.mCurrentSize == 0.0d ? 0 : -1));
                }
            } else if (i == 2) {
                canvas.drawCircle(this.mCenterX, this.mCenterY, this.mCircleRadius, this.mPaint);
                float f7 = this.mFraction;
                if (f7 <= 0.5d) {
                    Paint paint = this.mTextPaint;
                    int i4 = this.mTextSize;
                    paint.setTextSize(i4 - ((i4 / 0.2f) * f7));
                } else {
                    this.mTextPaint.setTextSize(0.0f);
                }
                if (this.mUnit != DownloadUnit.NONE && this.mCurrentSize > 0.0d) {
                    canvas.drawText(String.format("%.2f", Double.valueOf(this.mCurrentSize)) + getUnitStr(this.mUnit), this.mCenterX, this.mCenterY + (this.mBaseLength * 1.4f), this.mTextPaint);
                }
                float f8 = this.mCenterX;
                float f9 = this.mBaseLength;
                float f10 = this.mFraction;
                float f11 = this.mCenterY;
                canvas.drawLine((f8 - (f9 * 2.2f)) + (1.2f * f9 * f10), f11, f8 - (f9 * 0.5f), f11 + (f9 * 0.5f * f10 * 1.3f), this.mPaint);
                float f12 = this.mCenterX;
                float f13 = this.mBaseLength;
                float f14 = this.mCenterY;
                float f15 = this.mFraction;
                canvas.drawLine(f12 - (f13 * 0.5f), f14 + (0.5f * f13 * f15 * 1.3f), (f12 + (2.2f * f13)) - (f13 * f15), f14 - ((f13 * f15) * 1.3f), this.mPaint);
            } else if (i == 3) {
                canvas.drawCircle(this.mCenterX, this.mCenterY, this.mCircleRadius, this.mBgPaint);
                float f16 = this.mCenterX;
                float f17 = this.mBaseLength;
                float f18 = this.mCenterY;
                float f19 = this.mFraction;
                canvas.drawLine(f16 - f17, f18, (f17 * 0.5f * f19) + (f16 - (f17 * 0.5f)), (f17 * 0.65f) + f18 + (f17 * 0.35f * f19), this.mPaint);
                float f20 = this.mCenterX;
                float f21 = this.mBaseLength;
                float f22 = this.mFraction;
                float f23 = this.mCenterY;
                canvas.drawLine((f20 - (f21 * 0.5f)) + (f21 * 0.5f * f22), (f21 * 0.65f) + f23 + (f21 * 0.35f * f22), (f20 + (1.2f * f21)) - ((0.2f * f21) * f22), (f23 - (f21 * 1.3f)) + (f21 * 1.3f * f22), this.mPaint);
                float f24 = this.mCenterX;
                float f25 = this.mBaseLength;
                float f26 = this.mFraction;
                float f27 = this.mCenterY;
                canvas.drawLine((f24 - (f25 * 0.5f)) + (f25 * 0.5f * f26), (f25 * 0.65f) + f27 + (0.35f * f25 * f26), (0.5f * f25 * f26) + (f24 - (f25 * 0.5f)), (f27 + (0.65f * f25)) - ((f25 * 2.25f) * f26), this.mPaint);
            }
        } else {
            float f28 = this.mFraction;
            if (f28 <= 0.4d) {
                canvas.drawCircle(this.mCenterX, this.mCenterY, this.mCircleRadius, this.mBgPaint);
                float f29 = this.mCenterX;
                float f30 = this.mBaseLength;
                float f31 = this.mCenterY;
                canvas.drawLine(f29 - f30, f31, f29, f31 + f30, this.mPaint);
                float f32 = this.mCenterX;
                float f33 = this.mCenterY;
                float f34 = this.mBaseLength;
                canvas.drawLine(f32, f33 + f34, f32 + f34, f33, this.mPaint);
                float f35 = this.mCenterX;
                float f36 = this.mCenterY;
                float f37 = this.mBaseLength;
                float f38 = this.mFraction;
                canvas.drawLine(f35, (f36 + f37) - (((f37 * 1.3f) / 0.4f) * f38), f35, (f36 - (1.6f * f37)) + (((f37 * 1.3f) / 0.4f) * f38), this.mPaint);
            } else if (f28 <= 0.6d) {
                canvas.drawCircle(this.mCenterX, this.mCenterY, this.mCircleRadius, this.mBgPaint);
                canvas.drawCircle(this.mCenterX, this.mCenterY - (this.mBaseLength * 0.3f), 2.0f, this.mPaint);
                float f39 = this.mCenterX;
                float f40 = this.mBaseLength;
                float f41 = this.mFraction;
                float f42 = this.mCenterY;
                canvas.drawLine((f39 - f40) - (((f40 * 1.2f) / 0.2f) * (f41 - 0.4f)), f42, f39, (f42 + f40) - ((f40 / 0.2f) * (f41 - 0.4f)), this.mPaint);
                float f43 = this.mCenterX;
                float f44 = this.mCenterY;
                float f45 = this.mBaseLength;
                float f46 = this.mFraction;
                canvas.drawLine(f43, (f44 + f45) - ((f45 / 0.2f) * (f46 - 0.4f)), f43 + f45 + (((f45 * 1.2f) / 0.2f) * (f46 - 0.4f)), f44, this.mPaint);
            } else if (f28 <= 1.0f) {
                canvas.drawCircle(this.mCenterX, this.mCenterY, this.mCircleRadius, this.mBgPaint);
                float f47 = this.mCenterX;
                float f48 = this.mCenterY;
                float f49 = this.mBaseLength;
                canvas.drawCircle(f47, (f48 - (f49 * 0.3f)) - (((this.mCircleRadius - (f49 * 0.3f)) / 0.4f) * (this.mFraction - 0.6f)), 2.0f, this.mPaint);
                float f50 = this.mCenterX;
                float f51 = this.mBaseLength;
                float f52 = this.mCenterY;
                canvas.drawLine(f50 - (f51 * 2.2f), f52, f50 + (f51 * 2.2f), f52, this.mPaint);
            } else {
                canvas.drawCircle(this.mCenterX, this.mCenterY, this.mCircleRadius, this.mBgPaint);
                canvas.drawCircle(this.mCenterX, (this.mCenterY - this.mCircleRadius) - ((this.mBaseLength * 3.0f) * (this.mFraction - 1.0f)), 3.0f, this.mPaint);
                float f53 = this.mCenterX;
                float f54 = this.mBaseLength;
                float f55 = this.mCenterY;
                canvas.drawLine(f53 - (f54 * 2.2f), f55, f53 + (f54 * 2.2f), f55, this.mPaint);
            }
        }
    }

    public void release() {
        ValueAnimator valueAnimator = this.mValueAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.mValueAnimator.removeAllUpdateListeners();
            if (this.mValueAnimator.isRunning()) {
                this.mValueAnimator.cancel();
            }
            this.mValueAnimator = null;
        }
    }

    public void start() {
        ValueAnimator valueAnimator = this.mValueAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.mValueAnimator.removeAllUpdateListeners();
            if (this.mValueAnimator.isRunning()) {
                this.mValueAnimator.cancel();
            }
            this.mValueAnimator = null;
        }
        this.mCurrentState = 1;
        this.mValueAnimator = ValueAnimator.ofFloat(1.0f, 100.0f);
        this.mValueAnimator.setDuration(1500L);
        this.mValueAnimator.setInterpolator(new OvershootInterpolator());
        this.mValueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: moe.codeest.enviews.ENDownloadView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ENDownloadView.this.mFraction = valueAnimator2.getAnimatedFraction();
                ENDownloadView.this.invalidate();
            }
        });
        this.mValueAnimator.addListener(new AnimatorListenerAdapter() { // from class: moe.codeest.enviews.ENDownloadView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ENDownloadView.this.mCurrentState = 1;
                ENDownloadView.this.downloadAnim();
            }
        });
        this.mValueAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadAnim() {
        ValueAnimator valueAnimator = this.mValueAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.mValueAnimator.removeAllUpdateListeners();
            if (this.mValueAnimator.isRunning()) {
                this.mValueAnimator.cancel();
            }
            this.mValueAnimator = null;
        }
        if (this.mCurrentState == 1) {
            this.mValueAnimator = ValueAnimator.ofFloat(1.0f, 100.0f);
            this.mValueAnimator.setDuration(this.mDownloadTime);
            this.mValueAnimator.setInterpolator(new LinearInterpolator());
            this.mValueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: moe.codeest.enviews.ENDownloadView.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    ENDownloadView.this.mFraction = valueAnimator2.getAnimatedFraction();
                    if (ENDownloadView.this.mUnit != DownloadUnit.NONE && ENDownloadView.this.mTotalSize > 0.0d) {
                        ENDownloadView eNDownloadView = ENDownloadView.this;
                        double d = eNDownloadView.mFraction;
                        double d2 = ENDownloadView.this.mTotalSize;
                        Double.isNaN(d);
                        eNDownloadView.mCurrentSize = d * d2;
                    }
                    ENDownloadView.this.invalidate();
                }
            });
            this.mValueAnimator.addListener(new AnimatorListenerAdapter() { // from class: moe.codeest.enviews.ENDownloadView.4
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    ENDownloadView.this.mCurrentState = 1;
                    ENDownloadView.this.downloadAnim();
                }
            });
            this.mValueAnimator.start();
        }
    }

    private void endAnim() {
        ValueAnimator valueAnimator = this.mValueAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.mValueAnimator.removeAllUpdateListeners();
            if (this.mValueAnimator.isRunning()) {
                this.mValueAnimator.cancel();
            }
            this.mValueAnimator = null;
        }
        this.mValueAnimator = ValueAnimator.ofFloat(1.0f, 100.0f);
        this.mValueAnimator.setDuration(700L);
        this.mValueAnimator.setInterpolator(new OvershootInterpolator());
        this.mValueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: moe.codeest.enviews.ENDownloadView.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ENDownloadView.this.mFraction = valueAnimator2.getAnimatedFraction();
                ENDownloadView.this.invalidate();
            }
        });
        this.mValueAnimator.addListener(new AnimatorListenerAdapter() { // from class: moe.codeest.enviews.ENDownloadView.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ENDownloadView.this.mFraction = 0.0f;
                ENDownloadView.this.mCurrentState = 3;
                if (ENDownloadView.this.onDownloadStateListener != null) {
                    ENDownloadView.this.onDownloadStateListener.onDownloadFinish();
                }
            }
        });
        this.mValueAnimator.start();
    }

    public void reset() {
        this.mFraction = 0.0f;
        this.mCurrentState = 0;
        ValueAnimator valueAnimator = this.mValueAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.mValueAnimator.removeAllUpdateListeners();
            if (this.mValueAnimator.isRunning()) {
                this.mValueAnimator.cancel();
            }
            this.mValueAnimator = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: moe.codeest.enviews.ENDownloadView$7  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass7 {
        static final /* synthetic */ int[] $SwitchMap$moe$codeest$enviews$ENDownloadView$DownloadUnit = new int[DownloadUnit.values().length];

        static {
            try {
                $SwitchMap$moe$codeest$enviews$ENDownloadView$DownloadUnit[DownloadUnit.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$moe$codeest$enviews$ENDownloadView$DownloadUnit[DownloadUnit.MB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$moe$codeest$enviews$ENDownloadView$DownloadUnit[DownloadUnit.KB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$moe$codeest$enviews$ENDownloadView$DownloadUnit[DownloadUnit.B.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private String getUnitStr(DownloadUnit downloadUnit) {
        int i = AnonymousClass7.$SwitchMap$moe$codeest$enviews$ENDownloadView$DownloadUnit[downloadUnit.ordinal()];
        if (i == 1) {
            return " gb";
        }
        if (i == 2) {
            return " mb";
        }
        if (i == 3) {
            return " kb";
        }
        if (i != 4) {
        }
        return " b";
    }

    public void setDownloadConfig(int i, double d, DownloadUnit downloadUnit) {
        this.mDownloadTime = i;
        this.mTotalSize = d;
        this.mUnit = downloadUnit;
    }

    public int getCurrentState() {
        return this.mCurrentState;
    }

    public void setOnDownloadStateListener(OnDownloadStateListener onDownloadStateListener) {
        this.onDownloadStateListener = onDownloadStateListener;
    }
}
