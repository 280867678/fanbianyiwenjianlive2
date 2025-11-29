package com.slzhibo.library.ui.view.sticker.core.sticker;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.RectF;
import android.view.MotionEvent;
import androidx.core.internal.view.SupportMenu;

public class IMGStickerX {
    private static final float SIZE_ANCHOR = 60.0f;
    private static final float STROKE_FRAME = 6.0f;
    private boolean isActivated = true;
    private RectF mAdjustFrame = new RectF();
    private float mBaseRotate = 0.0f;
    private float mBaseScale = 1.0f;
    protected RectF mFrame = new RectF();
    private Paint mPaint = new Paint(1);
    protected float[] mPivotXY = new float[]{0.0f, 0.0f};
    private RectF mRemoveFrame = new RectF();
    private float mRotate = 0.0f;
    private float mScale = 1.0f;
    private StickerEvent mTouchEvent;
    private float mX = 0.0f;
    private float mY = 0.0f;

    public enum StickerEvent {
        REMOVE,
        BODY,
        ADJUST
    }

    public IMGStickerX() {
        this.mPaint.setColor(SupportMenu.CATEGORY_MASK);
        this.mPaint.setStrokeWidth(STROKE_FRAME);
        this.mPaint.setStyle(Style.STROKE);
        this.mFrame.set(0.0f, 0.0f, 120.0f, 120.0f);
        this.mRemoveFrame.set(0.0f, 0.0f, 60.0f, 60.0f);
        this.mAdjustFrame.set(0.0f, 0.0f, 60.0f, 60.0f);
    }

    public boolean isActivated() {
        return this.isActivated;
    }

    public void setActivated(boolean z) {
        this.isActivated = z;
    }

    public void onMeasure(float f, float f2) {
        this.mFrame.set(0.0f, 0.0f, f, f2);
        f = this.mFrame;
        f.offset(this.mPivotXY[0] - f.centerX(), this.mPivotXY[1] - this.mFrame.centerY());
    }

    public void onDraw(Canvas canvas) {
        float f;
        float[] fArr;
        if (this.isActivated) {
            canvas.save();
            f = this.mRotate;
            fArr = this.mPivotXY;
            canvas.rotate(f, fArr[0], fArr[1]);
            canvas.drawRect(this.mFrame, this.mPaint);
            RectF rectF = this.mFrame;
            canvas.translate(rectF.left, rectF.top);
            canvas.drawRect(this.mRemoveFrame, this.mPaint);
            canvas.translate(this.mFrame.width() - this.mAdjustFrame.width(), this.mFrame.height() - this.mAdjustFrame.height());
            canvas.drawRect(this.mAdjustFrame, this.mPaint);
            canvas.restore();
        }
        f = this.mRotate;
        fArr = this.mPivotXY;
        canvas.rotate(f, fArr[0], fArr[1]);
    }

    public void setScale(float f) {
        this.mScale = f;
    }

    public void setRotate(float f) {
        this.mRotate = f;
    }

    public void setBaseScale(float f) {
        this.mBaseScale = f;
    }

    public void setBaseRotate(float f) {
        this.mBaseRotate = f;
    }

    public void offset(float f, float f2) {
        float[] fArr = this.mPivotXY;
        fArr[0] = fArr[0] + f;
        fArr[1] = fArr[1] + f2;
        f2 = this.mFrame;
        f2.offset(fArr[0] - f2.centerX(), this.mPivotXY[1] - this.mFrame.centerY());
    }

    public StickerEvent onTouch(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.mTouchEvent == null && actionMasked != 0) {
            return null;
        }
        if (actionMasked == 0) {
            this.mX = motionEvent.getX();
            this.mY = motionEvent.getY();
            this.mTouchEvent = getTouchEvent(this.mX, this.mY);
            return this.mTouchEvent;
        } else if (actionMasked != 2) {
            return this.mTouchEvent;
        } else {
            if (this.mTouchEvent == StickerEvent.BODY) {
                offset(motionEvent.getX() - this.mX, motionEvent.getY() - this.mY);
                this.mX = motionEvent.getX();
                this.mY = motionEvent.getY();
            }
            return this.mTouchEvent;
        }
    }

    private StickerEvent getTouchEvent(float f, float f2) {
        float[] fArr = new float[]{f, f2};
        f2 = new Matrix();
        f2.setRotate(this.mRotate, this.mFrame.centerX(), this.mFrame.centerY());
        f2.mapPoints(fArr);
        if (this.mFrame.contains(fArr[0], fArr[1]) == null) {
            return 0.0f;
        }
        if (isInsideRemove(fArr[0], fArr[1]) != null) {
            f = StickerEvent.REMOVE;
            this.mTouchEvent = f;
            return f;
        } else if (isInsideAdjust(fArr[0], fArr[1]) == null) {
            return StickerEvent.BODY;
        } else {
            f = StickerEvent.ADJUST;
            this.mTouchEvent = f;
            return f;
        }
    }

    public void setTouchEvent(StickerEvent stickerEvent) {
        this.mTouchEvent = stickerEvent;
    }

    public boolean isInsideRemove(float f, float f2) {
        RectF rectF = this.mRemoveFrame;
        RectF rectF2 = this.mFrame;
        return rectF.contains(f - rectF2.left, f2 - rectF2.top);
    }

    public boolean isInsideAdjust(float f, float f2) {
        RectF rectF = this.mAdjustFrame;
        return rectF.contains((f - this.mFrame.right) + rectF.width(), (f2 - this.mFrame.bottom) + this.mAdjustFrame.height());
    }

    public boolean isInside(float f, float f2) {
        float[] fArr = new float[]{f, f2};
        f2 = new Matrix();
        f2.setRotate(this.mRotate, this.mFrame.centerX(), this.mFrame.centerY());
        f2.mapPoints(fArr);
        return this.mFrame.contains(fArr[0], fArr[1]);
    }

    public void transform(Matrix matrix) {
        matrix.mapPoints(this.mPivotXY);
        matrix = this.mFrame;
        matrix.offset(this.mPivotXY[0] - matrix.centerX(), this.mPivotXY[1] - this.mFrame.centerY());
    }
}
