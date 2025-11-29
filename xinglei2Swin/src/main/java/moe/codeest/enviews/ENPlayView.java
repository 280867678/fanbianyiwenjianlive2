package moe.codeest.enviews;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AnticipateInterpolator;
import com.shuyu.gsyvideoplayer.R;

public class ENPlayView extends View {
    public static int DEFAULT_BG_LINE_COLOR = -328966;
    public static int DEFAULT_BG_LINE_WIDTH = 4;
    public static int DEFAULT_DURATION = 1200;
    public static int DEFAULT_LINE_COLOR = -1;
    public static int DEFAULT_LINE_WIDTH = 4;
    public static int STATE_PAUSE = 1;
    public static int STATE_PLAY;
    private Paint mBgPaint;
    private RectF mBgRectF;
    private int mCenterX;
    private int mCenterY;
    private int mCircleRadius;
    private int mCurrentState = STATE_PAUSE;
    private Path mDstPath;
    private int mDuration;
    private float mFraction = 1.0f;
    private int mHeight;
    private Paint mPaint;
    private Path mPath;
    private float mPathLength;
    private PathMeasure mPathMeasure;
    private RectF mRectF;
    private int mWidth;

    public ENPlayView(Context context) {
        super(context);
    }

    public ENPlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context = context.obtainStyledAttributes(attributeSet, R.styleable.play);
        attributeSet = context.getColor(R.styleable.play_play_line_color, DEFAULT_LINE_COLOR);
        int color = context.getColor(R.styleable.play_play_bg_line_color, DEFAULT_BG_LINE_COLOR);
        int integer = context.getInteger(R.styleable.play_play_line_width, dp2px(DEFAULT_LINE_WIDTH));
        int integer2 = context.getInteger(R.styleable.play_play_bg_line_width, dp2px(DEFAULT_BG_LINE_WIDTH));
        context.recycle();
        setLayerType(1, null);
        this.mPaint = new Paint(1);
        this.mPaint.setStyle(Style.STROKE);
        this.mPaint.setStrokeCap(Cap.ROUND);
        this.mPaint.setColor(attributeSet);
        this.mPaint.setStrokeWidth((float) integer);
        this.mPaint.setPathEffect(new CornerPathEffect(1.0f));
        this.mBgPaint = new Paint(1);
        this.mBgPaint.setStyle(Style.STROKE);
        this.mBgPaint.setStrokeCap(Cap.ROUND);
        this.mBgPaint.setColor(color);
        this.mBgPaint.setStrokeWidth((float) integer2);
        this.mPath = new Path();
        this.mDstPath = new Path();
        this.mPathMeasure = new PathMeasure();
        this.mDuration = DEFAULT_DURATION;
    }

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mWidth = (i * 9) / 10;
        this.mHeight = (i2 * 9) / 10;
        this.mCircleRadius = this.mWidth / dp2px(4);
        this.mCenterX = i / 2;
        this.mCenterY = i2 / 2;
        i2 = this.mCenterX;
        i3 = this.mCircleRadius;
        i4 = (float) (i2 - i3);
        int i5 = this.mCenterY;
        this.mRectF = new RectF(i4, ((float) i5) + (((float) i3) * 0.6f), (float) (i2 + i3), ((float) i5) + (((float) i3) * 1076258406));
        i2 = this.mCenterX;
        i3 = this.mWidth;
        i4 = (float) (i2 - (i3 / 2));
        i5 = this.mCenterY;
        int i6 = this.mHeight;
        this.mBgRectF = new RectF(i4, (float) (i5 - (i6 / 2)), (float) (i2 + (i3 / 2)), (float) (i5 + (i6 / 2)));
        i = this.mPath;
        i2 = this.mCenterX;
        i3 = this.mCircleRadius;
        i.moveTo((float) (i2 - i3), ((float) this.mCenterY) + (((float) i3) * 1072064102));
        i = this.mPath;
        i2 = this.mCenterX;
        i3 = this.mCircleRadius;
        i.lineTo((float) (i2 - i3), ((float) this.mCenterY) - (((float) i3) * 1072064102));
        this.mPath.lineTo((float) (this.mCenterX + this.mCircleRadius), (float) this.mCenterY);
        this.mPath.close();
        this.mPathMeasure.setPath(this.mPath, 0);
        this.mPathLength = this.mPathMeasure.getLength();
    }

    protected void onDraw(Canvas canvas) {
        Canvas canvas2 = canvas;
        super.onDraw(canvas);
        canvas2.drawCircle((float) this.mCenterX, (float) this.mCenterY, (float) (this.mWidth / 2), this.mBgPaint);
        float f = this.mFraction;
        int i;
        int i2;
        float f2;
        int i3;
        int i4;
        float f3;
        int i5;
        if (f < 0.0f) {
            i = r0.mCenterX;
            i2 = r0.mCircleRadius;
            f2 = (float) (i + i2);
            i3 = r0.mCenterY;
            canvas.drawLine(f2, (((float) i3) - (((float) i2) * 1.6f)) + (((float) (i2 * 10)) * f), (float) (i + i2), (((float) i3) + (((float) i2) * 1.6f)) + (((float) (i2 * 10)) * f), r0.mPaint);
            i4 = r0.mCenterX;
            i = r0.mCircleRadius;
            f3 = (float) (i4 - i);
            i5 = r0.mCenterY;
            Canvas canvas3 = canvas;
            canvas3.drawLine(f3, ((float) i5) - (((float) i) * 1.6f), (float) (i4 - i), ((float) i5) + (((float) i) * 1.6f), r0.mPaint);
            canvas3.drawArc(r0.mBgRectF, -105.0f, 360.0f, false, r0.mPaint);
        } else if (((double) f) <= 0.3d) {
            i = r0.mCenterX;
            i2 = r0.mCircleRadius;
            f2 = (float) (i + i2);
            i3 = r0.mCenterY;
            canvas.drawLine(f2, (((float) i3) - (((float) i2) * 1.6f)) + (((((float) i2) * 3.2f) / 0.3f) * f), (float) (i + i2), ((float) i3) + (((float) i2) * 1.6f), r0.mPaint);
            i4 = r0.mCenterX;
            i = r0.mCircleRadius;
            f3 = (float) (i4 - i);
            i5 = r0.mCenterY;
            canvas.drawLine(f3, ((float) i5) - (((float) i) * 1.6f), (float) (i4 - i), ((float) i5) + (((float) i) * 1.6f), r0.mPaint);
            f = r0.mFraction;
            if (f != 0.0f) {
                canvas.drawArc(r0.mRectF, 0.0f, f * 600.0f, false, r0.mPaint);
            }
            r2 = r0.mBgRectF;
            f = r0.mFraction;
            canvas.drawArc(r2, (f * 360.0f) - 0.04248047f, (1.0f - f) * 360.0f, false, r0.mPaint);
        } else if (((double) f) <= 0.6d) {
            canvas.drawArc(r0.mRectF, (f - 0.3f) * 600.0f, 180.0f - ((f - 0.3f) * 600.0f), false, r0.mPaint);
            r0.mDstPath.reset();
            r1 = r0.mPathMeasure;
            r2 = r0.mPathLength;
            r1.getSegment(0.02f * r2, (0.38f * r2) + (((r2 * 0.42f) / 0.3f) * (r0.mFraction - 0.3f)), r0.mDstPath, true);
            canvas2.drawPath(r0.mDstPath, r0.mPaint);
            r2 = r0.mBgRectF;
            f = r0.mFraction;
            canvas.drawArc(r2, (f * 360.0f) - 0.04248047f, (1.0f - f) * 360.0f, false, r0.mPaint);
        } else if (((double) f) <= 0.8d) {
            r0.mDstPath.reset();
            r1 = r0.mPathMeasure;
            r2 = r0.mPathLength;
            float f4 = 0.02f * r2;
            f2 = (r2 * 0.2f) / 0.2f;
            float f5 = r0.mFraction;
            r1.getSegment(f4 + (f2 * (f5 - 0.6f)), (0.8f * r2) + (((r2 * 0.2f) / 0.2f) * (f5 - 0.6f)), r0.mDstPath, true);
            canvas2.drawPath(r0.mDstPath, r0.mPaint);
            r2 = r0.mBgRectF;
            f = r0.mFraction;
            canvas.drawArc(r2, (f * 360.0f) - 0.04248047f, (1.0f - f) * 360.0f, false, r0.mPaint);
        } else {
            r0.mDstPath.reset();
            r0.mPathMeasure.getSegment(((float) (r0.mCircleRadius * 10)) * (r0.mFraction - 1.0f), r0.mPathLength, r0.mDstPath, true);
            canvas2.drawPath(r0.mDstPath, r0.mPaint);
        }
    }

    public void play() {
        int i = this.mCurrentState;
        int i2 = STATE_PLAY;
        if (i != i2) {
            this.mCurrentState = i2;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{1.0f, 100.0f});
            ofFloat.setDuration((long) this.mDuration);
            ofFloat.setInterpolator(new AnticipateInterpolator());
            ofFloat.addUpdateListener(new AnimatorUpdateListener() {
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ENPlayView.this.mFraction = 1.0f - valueAnimator.getAnimatedFraction();
                    ENPlayView.this.invalidate();
                }
            });
            if (!ofFloat.isRunning()) {
                ofFloat.start();
            }
        }
    }

    public void pause() {
        int i = this.mCurrentState;
        int i2 = STATE_PAUSE;
        if (i != i2) {
            this.mCurrentState = i2;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{1.0f, 100.0f});
            ofFloat.setDuration((long) this.mDuration);
            ofFloat.setInterpolator(new AnticipateInterpolator());
            ofFloat.addUpdateListener(new AnimatorUpdateListener() {
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ENPlayView.this.mFraction = valueAnimator.getAnimatedFraction();
                    ENPlayView.this.invalidate();
                }
            });
            if (!ofFloat.isRunning()) {
                ofFloat.start();
            }
        }
    }

    public int getCurrentState() {
        return this.mCurrentState;
    }

    public void setDuration(int i) {
        this.mDuration = i;
    }

    private int dp2px(int i) {
        return (int) TypedValue.applyDimension(1, (float) i, getContext().getResources().getDisplayMetrics());
    }
}
