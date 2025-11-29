package moe.codeest.enviews;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Align;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import com.shuyu.gsyvideoplayer.R;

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

    /* renamed from: moe.codeest.enviews.ENDownloadView$7 */
    static /* synthetic */ class AnonymousClass7 {
        static final /* synthetic */ int[] $SwitchMap$moe$codeest$enviews$ENDownloadView$DownloadUnit = new int[DownloadUnit.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = moe.codeest.enviews.ENDownloadView.DownloadUnit.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$moe$codeest$enviews$ENDownloadView$DownloadUnit = r0;
            r0 = $SwitchMap$moe$codeest$enviews$ENDownloadView$DownloadUnit;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = moe.codeest.enviews.ENDownloadView.DownloadUnit.GB;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$moe$codeest$enviews$ENDownloadView$DownloadUnit;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = moe.codeest.enviews.ENDownloadView.DownloadUnit.MB;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$moe$codeest$enviews$ENDownloadView$DownloadUnit;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = moe.codeest.enviews.ENDownloadView.DownloadUnit.KB;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$moe$codeest$enviews$ENDownloadView$DownloadUnit;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = moe.codeest.enviews.ENDownloadView.DownloadUnit.B;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: moe.codeest.enviews.ENDownloadView.7.<clinit>():void");
        }
    }

    public enum DownloadUnit {
        GB,
        MB,
        KB,
        B,
        NONE
    }

    interface OnDownloadStateListener {
        void onDownloadFinish();

        void onResetFinish();
    }

    public ENDownloadView(Context context) {
        super(context);
    }

    public ENDownloadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context = context.obtainStyledAttributes(attributeSet, R.styleable.download);
        attributeSet = context.getColor(R.styleable.download_download_line_color, -1);
        int color = context.getColor(R.styleable.download_download_bg_line_color, DEFAULT_BG_LINE_COLOR);
        int color2 = context.getColor(R.styleable.download_download_text_color, -1);
        int integer = context.getInteger(R.styleable.download_download_line_width, 9);
        int integer2 = context.getInteger(R.styleable.download_download_bg_line_width, 9);
        int integer3 = context.getInteger(R.styleable.download_download_text_size, 14);
        context.recycle();
        this.mPaint = new Paint(1);
        this.mPaint.setStyle(Style.STROKE);
        this.mPaint.setStrokeCap(Cap.ROUND);
        this.mPaint.setStrokeWidth((float) integer);
        this.mPaint.setColor(attributeSet);
        this.mBgPaint = new Paint(1);
        this.mBgPaint.setStyle(Style.STROKE);
        this.mBgPaint.setStrokeCap(Cap.ROUND);
        this.mBgPaint.setStrokeWidth((float) integer2);
        this.mBgPaint.setColor(color);
        this.mTextPaint = new Paint(1);
        this.mTextPaint.setColor(color2);
        this.mTextPaint.setTextSize((float) integer3);
        this.mTextPaint.setTextAlign(Align.CENTER);
        this.mPath = new Path();
        this.mTextSize = integer3;
        this.mCurrentState = null;
        this.mUnit = DEFAULT_DOWNLOAD_UNIT;
        this.mDownloadTime = 2000;
    }

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mWidth = (float) i;
        this.mHeight = (float) i2;
        i = this.mWidth;
        this.mCenterX = i / 1073741824;
        this.mCenterY = this.mHeight / 1073741824;
        this.mCircleRadius = (i * 1084227584) / 1094713344;
        i = this.mCircleRadius;
        this.mBaseLength = i / 1077936128;
        this.mBaseRippleLength = (this.mBaseLength * 1082969293) / 1094713344;
        i2 = this.mCenterX;
        this.mCurrentRippleX = i2 - (this.mBaseRippleLength * 1092616192);
        i4 = i2 - i;
        float f = this.mCenterY;
        this.mRectF = new RectF(i4, f - i, i2 + i, f + i);
        i2 = this.mCenterX;
        i3 = this.mBaseRippleLength;
        this.mClipRectF = new RectF(i2 - (i3 * 6.0f), 0, i2 + (i3 * 1086324736), this.mHeight);
    }

    protected void onDraw(Canvas canvas) {
        Canvas canvas2 = canvas;
        super.onDraw(canvas);
        int i = this.mCurrentState;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        if (i != 0) {
            int i2 = 0;
            if (i == 1) {
                f = r0.mFraction;
                if (((double) f) <= 0.2d) {
                    r0.mTextPaint.setTextSize((((float) r0.mTextSize) / 0.2f) * f);
                }
                canvas2.drawCircle(r0.mCenterX, r0.mCenterY, r0.mCircleRadius, r0.mBgPaint);
                canvas.drawArc(r0.mRectF, -90.0f, r0.mFraction * 359.99f, false, r0.mPaint);
                r0.mPath.reset();
                r0.mCurrentRippleX += 2.0f;
                f = r0.mCurrentRippleX;
                f2 = r0.mCenterX;
                f3 = r0.mBaseRippleLength;
                if (f > f2 - (6.0f * f3)) {
                    r0.mCurrentRippleX = f2 - (f3 * 10.0f);
                }
                r0.mPath.moveTo(r0.mCurrentRippleX, r0.mCenterY);
                while (i2 < 4) {
                    Path path = r0.mPath;
                    f2 = r0.mBaseRippleLength;
                    path.rQuadTo(f2, (-(1.0f - r0.mFraction)) * f2, f2 * 2.0f, 0.0f);
                    path = r0.mPath;
                    f2 = r0.mBaseRippleLength;
                    path.rQuadTo(f2, (1.0f - r0.mFraction) * f2, f2 * 2.0f, 0.0f);
                    i2++;
                }
                canvas.save();
                canvas2.clipRect(r0.mClipRectF);
                canvas2.drawPath(r0.mPath, r0.mPaint);
                canvas.restore();
                if (r0.mUnit != DownloadUnit.NONE) {
                    int i3 = (r0.mCurrentSize > 0.0d ? 1 : (r0.mCurrentSize == 0.0d ? 0 : -1));
                    return;
                }
                return;
            } else if (i == 2) {
                canvas2.drawCircle(r0.mCenterX, r0.mCenterY, r0.mCircleRadius, r0.mPaint);
                f = r0.mFraction;
                if (((double) f) <= 0.5d) {
                    Paint paint = r0.mTextPaint;
                    int i4 = r0.mTextSize;
                    paint.setTextSize(((float) i4) - ((((float) i4) / 0.2f) * f));
                } else {
                    r0.mTextPaint.setTextSize(0.0f);
                }
                if (r0.mUnit != DownloadUnit.NONE && r0.mCurrentSize > 0.0d) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(String.format("%.2f", new Object[]{Double.valueOf(r0.mCurrentSize)}));
                    stringBuilder.append(getUnitStr(r0.mUnit));
                    canvas2.drawText(stringBuilder.toString(), r0.mCenterX, r0.mCenterY + (r0.mBaseLength * 1.4f), r0.mTextPaint);
                }
                f = r0.mCenterX;
                f2 = r0.mBaseLength;
                f3 = f - (f2 * 2.2f);
                float f6 = 1.2f * f2;
                f4 = r0.mFraction;
                f3 += f6 * f4;
                f5 = r0.mCenterY;
                canvas.drawLine(f3, f5, f - (f2 * 0.5f), f5 + (((f2 * 0.5f) * f4) * 1.3f), r0.mPaint);
                f = r0.mCenterX;
                f2 = r0.mBaseLength;
                f3 = f - (f2 * 0.5f);
                f4 = r0.mCenterY;
                float f7 = 0.5f * f2;
                f5 = r0.mFraction;
                canvas.drawLine(f3, f4 + ((f7 * f5) * 1.3f), (f + (2.2f * f2)) - (f2 * f5), f4 - ((f2 * f5) * 1.3f), r0.mPaint);
                return;
            } else if (i == 3) {
                canvas2.drawCircle(r0.mCenterX, r0.mCenterY, r0.mCircleRadius, r0.mBgPaint);
                f = r0.mCenterX;
                f2 = r0.mBaseLength;
                f3 = f - f2;
                f4 = r0.mCenterY;
                f -= f2 * 0.5f;
                f5 = f2 * 0.5f;
                float f8 = r0.mFraction;
                canvas.drawLine(f3, f4, (f5 * f8) + f, ((f2 * 0.65f) + f4) + ((f2 * 0.35f) * f8), r0.mPaint);
                f = r0.mCenterX;
                f2 = r0.mBaseLength;
                f3 = f - (f2 * 0.5f);
                f4 = f2 * 0.5f;
                f5 = r0.mFraction;
                f3 += f4 * f5;
                f4 = r0.mCenterY;
                canvas.drawLine(f3, ((f2 * 0.65f) + f4) + ((f2 * 0.35f) * f5), (f + (1.2f * f2)) - ((0.2f * f2) * f5), (f4 - (f2 * 1.3f)) + ((f2 * 1.3f) * f5), r0.mPaint);
                f = r0.mCenterX;
                f2 = r0.mBaseLength;
                f3 = f - (f2 * 0.5f);
                f4 = f2 * 0.5f;
                f5 = r0.mFraction;
                f3 += f4 * f5;
                f4 = r0.mCenterY;
                canvas.drawLine(f3, ((f2 * 0.65f) + f4) + ((0.35f * f2) * f5), ((0.5f * f2) * f5) + (f - (f2 * 0.5f)), (f4 + (0.65f * f2)) - ((f2 * 2.25f) * f5), r0.mPaint);
                return;
            } else {
                return;
            }
        }
        f = r0.mFraction;
        if (((double) f) <= 0.4d) {
            canvas2.drawCircle(r0.mCenterX, r0.mCenterY, r0.mCircleRadius, r0.mBgPaint);
            f4 = r0.mCenterX;
            f = r0.mBaseLength;
            f2 = f4 - f;
            f3 = r0.mCenterY;
            canvas.drawLine(f2, f3, f4, f3 + f, r0.mPaint);
            f2 = r0.mCenterX;
            f5 = r0.mCenterY;
            f = r0.mBaseLength;
            canvas.drawLine(f2, f5 + f, f2 + f, f5, r0.mPaint);
            f4 = r0.mCenterX;
            f = r0.mCenterY;
            f2 = r0.mBaseLength;
            f3 = f + f2;
            f5 = (f2 * 1.3f) / 0.4f;
            f8 = r0.mFraction;
            canvas.drawLine(f4, f3 - (f5 * f8), f4, (f - (1.6f * f2)) + (((f2 * 1.3f) / 0.4f) * f8), r0.mPaint);
        } else if (((double) f) <= 0.6d) {
            canvas2.drawCircle(r0.mCenterX, r0.mCenterY, r0.mCircleRadius, r0.mBgPaint);
            canvas2.drawCircle(r0.mCenterX, r0.mCenterY - (r0.mBaseLength * 0.3f), 2.0f, r0.mPaint);
            f4 = r0.mCenterX;
            f = r0.mBaseLength;
            f2 = f4 - f;
            f3 = (f * 1.2f) / 0.2f;
            f5 = r0.mFraction;
            f2 -= f3 * (f5 - 0.4f);
            f3 = r0.mCenterY;
            canvas.drawLine(f2, f3, f4, (f3 + f) - ((f / 0.2f) * (f5 - 0.4f)), r0.mPaint);
            f2 = r0.mCenterX;
            f5 = r0.mCenterY;
            f = r0.mBaseLength;
            f3 = f5 + f;
            f4 = f / 0.2f;
            f8 = r0.mFraction;
            canvas.drawLine(f2, f3 - (f4 * (f8 - 0.4f)), (f2 + f) + (((f * 1.2f) / 0.2f) * (f8 - 0.4f)), f5, r0.mPaint);
        } else if (f <= 1.0f) {
            canvas2.drawCircle(r0.mCenterX, r0.mCenterY, r0.mCircleRadius, r0.mBgPaint);
            f = r0.mCenterX;
            f2 = r0.mCenterY;
            f3 = r0.mBaseLength;
            canvas2.drawCircle(f, (f2 - (f3 * 0.3f)) - (((r0.mCircleRadius - (f3 * 0.3f)) / 0.4f) * (r0.mFraction - 0.6f)), 2.0f, r0.mPaint);
            f = r0.mCenterX;
            f2 = r0.mBaseLength;
            f3 = f - (f2 * 2.2f);
            f5 = r0.mCenterY;
            canvas.drawLine(f3, f5, f + (f2 * 2.2f), f5, r0.mPaint);
        } else {
            canvas2.drawCircle(r0.mCenterX, r0.mCenterY, r0.mCircleRadius, r0.mBgPaint);
            canvas2.drawCircle(r0.mCenterX, (r0.mCenterY - r0.mCircleRadius) - ((r0.mBaseLength * 3.0f) * (r0.mFraction - 1.0f)), 3.0f, r0.mPaint);
            f = r0.mCenterX;
            f2 = r0.mBaseLength;
            f3 = f - (f2 * 2.2f);
            f5 = r0.mCenterY;
            canvas.drawLine(f3, f5, f + (f2 * 2.2f), f5, r0.mPaint);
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
        this.mValueAnimator = ValueAnimator.ofFloat(new float[]{1.0f, 100.0f});
        this.mValueAnimator.setDuration(1500);
        this.mValueAnimator.setInterpolator(new OvershootInterpolator());
        this.mValueAnimator.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ENDownloadView.this.mFraction = valueAnimator.getAnimatedFraction();
                ENDownloadView.this.invalidate();
            }
        });
        this.mValueAnimator.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                ENDownloadView.this.mCurrentState = 1;
                ENDownloadView.this.downloadAnim();
            }
        });
        this.mValueAnimator.start();
    }

    private void downloadAnim() {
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
            this.mValueAnimator = ValueAnimator.ofFloat(new float[]{1.0f, 100.0f});
            this.mValueAnimator.setDuration((long) this.mDownloadTime);
            this.mValueAnimator.setInterpolator(new LinearInterpolator());
            this.mValueAnimator.addUpdateListener(new AnimatorUpdateListener() {
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ENDownloadView.this.mFraction = valueAnimator.getAnimatedFraction();
                    if (ENDownloadView.this.mUnit != DownloadUnit.NONE && ENDownloadView.this.mTotalSize > 0.0d) {
                        valueAnimator = ENDownloadView.this;
                        double access$000 = (double) valueAnimator.mFraction;
                        double access$400 = ENDownloadView.this.mTotalSize;
                        Double.isNaN(access$000);
                        valueAnimator.mCurrentSize = access$000 * access$400;
                    }
                    ENDownloadView.this.invalidate();
                }
            });
            this.mValueAnimator.addListener(new AnimatorListenerAdapter() {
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
        this.mValueAnimator = ValueAnimator.ofFloat(new float[]{1.0f, 100.0f});
        this.mValueAnimator.setDuration(700);
        this.mValueAnimator.setInterpolator(new OvershootInterpolator());
        this.mValueAnimator.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ENDownloadView.this.mFraction = valueAnimator.getAnimatedFraction();
                ENDownloadView.this.invalidate();
            }
        });
        this.mValueAnimator.addListener(new AnimatorListenerAdapter() {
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

    private String getUnitStr(DownloadUnit downloadUnit) {
        downloadUnit = AnonymousClass7.$SwitchMap$moe$codeest$enviews$ENDownloadView$DownloadUnit[downloadUnit.ordinal()];
        if (downloadUnit == 1) {
            return " gb";
        }
        if (downloadUnit == 2) {
            return " mb";
        }
        if (downloadUnit == 3) {
            return " kb";
        }
        return downloadUnit != 4 ? " b" : " b";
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
