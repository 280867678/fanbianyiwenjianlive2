package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Point;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import java.util.ArrayList;
import java.util.List;

public class FunGameHitBlockHeader extends FunGameView {
    protected static final int BLOCK_HORIZONTAL_NUM = 3;
    protected static final float BLOCK_POSITION_RATIO = 0.08f;
    protected static final int BLOCK_VERTICAL_NUM = 5;
    protected static final float BLOCK_WIDTH_RATIO = 0.01806f;
    protected static final int DEFAULT_ANGLE = 30;
    static final float DIVIDING_LINE_SIZE = 1.0f;
    protected static final float RACKET_POSITION_RATIO = 0.8f;
    protected static final int SPEED = 3;
    protected float BALL_RADIUS;
    protected int angle;
    protected float blockHeight;
    protected int blockHorizontalNum;
    protected float blockLeft;
    protected Paint blockPaint;
    protected float blockWidth;
    protected float cx;
    protected float cy;
    protected boolean isLeft;
    protected List<Point> pointList;
    protected float racketLeft;
    protected int speed;

    public FunGameHitBlockHeader(Context context) {
        this(context, null);
    }

    public FunGameHitBlockHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        context = context.obtainStyledAttributes(attributeSet, R.styleable.Common_FunGameHitBlockHeader);
        this.speed = context.getInt(R.styleable.Common_FunGameHitBlockHeader_common_fghBallSpeed, SmartUtil.dp2px(3.0f));
        this.blockHorizontalNum = context.getInt(R.styleable.Common_FunGameHitBlockHeader_common_fghBlockHorizontalNum, 3);
        context.recycle();
        this.blockPaint = new Paint(1);
        this.blockPaint.setStyle(Style.FILL);
        this.BALL_RADIUS = (float) SmartUtil.dp2px(4.0f);
    }

    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        int measuredWidth = getMeasuredWidth();
        this.blockHeight = ((((float) i) * 1.0f) / 5.0f) - 1.0f;
        float f = (float) measuredWidth;
        this.blockWidth = BLOCK_WIDTH_RATIO * f;
        this.blockLeft = 0.08f * f;
        this.racketLeft = f * RACKET_POSITION_RATIO;
        this.controllerSize = (int) (this.blockHeight * 1.6f);
        super.onInitialized(refreshKernel, i, i2);
    }

    protected void resetConfigParams() {
        this.cx = this.racketLeft - (this.BALL_RADIUS * 3.0f);
        this.cy = (float) ((int) (((float) this.mHeaderHeight) * 0.5f));
        this.controllerPosition = 1.0f;
        this.angle = 30;
        this.isLeft = true;
        List list = this.pointList;
        if (list == null) {
            this.pointList = new ArrayList();
        } else {
            list.clear();
        }
    }

    protected boolean checkTouchRacket(float f) {
        f -= this.controllerPosition;
        return f >= 0.0f && f <= ((float) this.controllerSize);
    }

    protected boolean checkTouchBlock(float f, float f2) {
        f = (int) ((((f - this.blockLeft) - this.BALL_RADIUS) - ((float) this.speed)) / this.blockWidth);
        if (f == this.blockHorizontalNum) {
            f--;
        }
        f2 = (int) (f2 / this.blockHeight);
        if (f2 == 5) {
            f2--;
        }
        Point point = new Point();
        point.set(f, f2);
        f = 0.0f;
        for (Point equals : this.pointList) {
            if (equals.equals(point.x, point.y)) {
                f = Float.MIN_VALUE;
                break;
            }
        }
        if (f == null) {
            this.pointList.add(point);
        }
        return f ^ 1;
    }

    protected void drawGame(Canvas canvas, int i, int i2) {
        drawColorBlock(canvas);
        drawRacket(canvas);
        i2 = this.status;
        if (i2 == 1 || i2 == 3 || i2 == 4 || isInEditMode() != 0) {
            drawBallPath(canvas, i);
        }
    }

    protected void drawRacket(Canvas canvas) {
        this.mPaint.setColor(this.rModelColor);
        float f = this.racketLeft;
        float f2 = this.controllerPosition;
        canvas.drawRect(f, f2, f + this.blockWidth, f2 + ((float) this.controllerSize), this.mPaint);
    }

    protected void drawBallPath(Canvas canvas, int i) {
        this.mPaint.setColor(this.mModelColor);
        float f = this.cx;
        float f2 = this.blockLeft;
        int i2 = this.blockHorizontalNum;
        if (f <= ((f2 + (((float) i2) * this.blockWidth)) + (((float) (i2 - 1)) * 1.0f)) + this.BALL_RADIUS && checkTouchBlock(f, this.cy)) {
            this.isLeft = false;
        }
        if (this.cx <= this.blockLeft + this.BALL_RADIUS) {
            this.isLeft = false;
        }
        f = this.cx;
        f2 = this.BALL_RADIUS;
        float f3 = f + f2;
        float f4 = this.racketLeft;
        if (f3 < f4 || f - f2 >= f4 + this.blockWidth) {
            if (this.cx > ((float) i)) {
                this.status = 2;
            }
        } else if (checkTouchRacket(this.cy) != 0) {
            if (this.pointList.size() == this.blockHorizontalNum * 5) {
                this.status = 2;
                return;
            }
            this.isLeft = true;
        }
        i = this.cy;
        f = this.BALL_RADIUS;
        if (i <= f + 1.0f) {
            this.angle = 150;
        } else if (i >= (((float) this.mHeaderHeight) - f) - 1.0f) {
            this.angle = ErrorCode.ROM_NOT_ENOUGH;
        }
        if (this.isLeft != 0) {
            this.cx -= (float) this.speed;
        } else {
            this.cx += (float) this.speed;
        }
        this.cy -= ((float) Math.tan(Math.toRadians((double) this.angle))) * ((float) this.speed);
        canvas.drawCircle(this.cx, this.cy, this.BALL_RADIUS, this.mPaint);
        invalidate();
    }

    protected void drawColorBlock(Canvas canvas) {
        int i = 0;
        while (true) {
            int i2 = this.blockHorizontalNum;
            if (i < i2 * 5) {
                Object obj;
                int i3 = i / i2;
                i2 = i % i2;
                for (Point equals : this.pointList) {
                    if (equals.equals(i2, i3)) {
                        obj = 1;
                        break;
                    }
                }
                obj = null;
                if (obj == null) {
                    this.blockPaint.setColor(ColorUtils.setAlphaComponent(this.lModelColor, 255 / (i2 + 1)));
                    float f = this.blockLeft;
                    float f2 = (float) i2;
                    float f3 = this.blockWidth;
                    float f4 = f + (f2 * (f3 + 1.0f));
                    f2 = (float) i3;
                    float f5 = this.blockHeight;
                    float f6 = (f2 * (f5 + 1.0f)) + 1.0f;
                    canvas.drawRect(f4, f6, f4 + f3, f6 + f5, this.blockPaint);
                }
                i++;
            } else {
                return;
            }
        }
    }
}
