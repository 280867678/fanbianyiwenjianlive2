package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class FunGameBattleCityHeader extends FunGameView {
    protected static final int DEFAULT_BULLET_NUM_SPACING = 360;
    protected static final int DEFAULT_ENEMY_TANK_NUM_SPACING = 60;
    protected static final int DEFAULT_TANK_MAGIC_TOTAL_NUM = 8;
    protected static final float TANK_BARREL_RATIO = 0.33333334f;
    protected static int TANK_ROW_NUM = 3;
    protected int barrelSize;
    protected float bulletRadius;
    protected int bulletSpace;
    protected int bulletSpeed;
    protected SparseArray<Queue<RectF>> eTankSparseArray;
    protected int enemySpeed;
    protected int enemyTankSpace;
    protected int levelNum;
    protected Queue<Point> mBulletList;
    protected int offsetETankX;
    protected int offsetMBulletX;
    protected boolean once;
    protected int overstepNum;
    protected Random random;
    protected Point usedBullet;
    protected int wipeOutNum;

    public FunGameBattleCityHeader(Context context) {
        this(context, null);
    }

    public FunGameBattleCityHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.enemySpeed = 1;
        this.bulletSpeed = 4;
        this.once = true;
        this.random = new Random();
    }

    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        this.controllerSize = i / TANK_ROW_NUM;
        this.barrelSize = (int) Math.floor((double) ((((float) this.controllerSize) * TANK_BARREL_RATIO) + 0.5f));
        this.bulletRadius = (((float) this.barrelSize) - (this.DIVIDING_LINE_SIZE * 2.0f)) * 0.5f;
        super.onInitialized(refreshKernel, i, i2);
    }

    protected void resetConfigParams() {
        int i = 0;
        this.status = 0;
        this.controllerPosition = this.DIVIDING_LINE_SIZE;
        this.enemySpeed = SmartUtil.dp2px(1.0f);
        this.bulletSpeed = SmartUtil.dp2px(4.0f);
        this.levelNum = 8;
        this.wipeOutNum = 0;
        this.once = true;
        this.enemyTankSpace = (this.controllerSize + this.barrelSize) + 60;
        this.bulletSpace = DEFAULT_BULLET_NUM_SPACING;
        this.eTankSparseArray = new SparseArray();
        while (i < TANK_ROW_NUM) {
            this.eTankSparseArray.put(i, new LinkedList());
            i++;
        }
        this.mBulletList = new LinkedList();
    }

    protected RectF generateEnemyTank(int i) {
        int i2 = this.controllerSize;
        int i3 = this.barrelSize;
        float f = (float) (-(i2 + i3));
        i = ((float) (i * i2)) + this.DIVIDING_LINE_SIZE;
        return new RectF(f, i, (((float) i3) * 2.5f) + f, ((float) i2) + i);
    }

    protected int getTrackIndex(int i) {
        int i2 = this.mHeaderHeight;
        int i3 = TANK_ROW_NUM;
        i /= i2 / i3;
        if (i >= i3) {
            i = i3 - 1;
        }
        return i < 0 ? 0 : i;
    }

    protected boolean checkWipeOutETank(Point point) {
        int trackIndex = getTrackIndex(point.y);
        RectF rectF = (RectF) ((Queue) this.eTankSparseArray.get(trackIndex)).peek();
        if (rectF == null || rectF.contains((float) point.x, (float) point.y) == null) {
            return false;
        }
        point = this.wipeOutNum + 1;
        this.wipeOutNum = point;
        if (point == this.levelNum) {
            upLevel();
        }
        ((Queue) this.eTankSparseArray.get(trackIndex)).poll();
        return true;
    }

    protected void upLevel() {
        this.levelNum += 8;
        this.enemySpeed += SmartUtil.dp2px(1.0f);
        this.bulletSpeed += SmartUtil.dp2px(1.0f);
        this.wipeOutNum = 0;
        int i = this.enemyTankSpace;
        if (i > 12) {
            this.enemyTankSpace = i - 12;
        }
        i = this.bulletSpace;
        if (i > 30) {
            this.bulletSpace = i - 30;
        }
    }

    protected boolean checkTankCrash(int i, float f, float f2) {
        RectF rectF = (RectF) ((Queue) this.eTankSparseArray.get(i)).peek();
        return (rectF == null || rectF.contains(f, f2) == 0) ? false : true;
    }

    protected int appearanceOption() {
        return this.random.nextInt(TANK_ROW_NUM);
    }

    protected void drawGame(Canvas canvas, int i, int i2) {
        drawSelfTank(canvas, i);
        i2 = this.status;
        if (i2 == 1 || i2 == 3 || i2 == 4) {
            drawEnemyTank(canvas, i);
            drawBulletPath(canvas, i);
        }
        if (isInEditMode() != 0) {
            i2 = this.controllerSize;
            drawTank(canvas, new RectF((float) i2, 0.0f, (float) (i2 * 2), (float) i2));
            i2 = this.controllerSize;
            drawTank(canvas, new RectF(0.0f, (float) i2, (float) i2, (float) (i2 * 2)));
            i2 = this.controllerSize;
            drawTank(canvas, new RectF((float) (i2 * 3), (float) (i2 * 2), (float) (i2 * 4), (float) (i2 * 3)));
        }
    }

    protected void drawBulletPath(Canvas canvas, int i) {
        this.mPaint.setColor(this.mModelColor);
        this.offsetMBulletX += this.bulletSpeed;
        int i2 = 0;
        if (this.offsetMBulletX / this.bulletSpace == 1) {
            this.offsetMBulletX = 0;
        }
        if (this.offsetMBulletX == 0) {
            Point point = new Point();
            int i3 = this.controllerSize;
            point.x = (i - i3) - this.barrelSize;
            point.y = (int) (this.controllerPosition + (((float) i3) * 0.5f));
            this.mBulletList.offer(point);
        }
        for (Point point2 : this.mBulletList) {
            if (checkWipeOutETank(point2)) {
                this.usedBullet = point2;
            } else {
                if (((float) point2.x) + this.bulletRadius <= 0.0f) {
                    i2 = 1;
                }
                drawBullet(canvas, point2);
            }
        }
        if (i2 != 0) {
            this.mBulletList.poll();
        }
        this.mBulletList.remove(this.usedBullet);
        this.usedBullet = null;
    }

    protected void drawBullet(Canvas canvas, Point point) {
        point.x -= this.bulletSpeed;
        canvas.drawCircle((float) point.x, (float) point.y, this.bulletRadius, this.mPaint);
    }

    protected void drawSelfTank(Canvas canvas, int i) {
        this.mPaint.setColor(this.rModelColor);
        boolean checkTankCrash = checkTankCrash(getTrackIndex((int) this.controllerPosition), (float) (i - this.controllerSize), this.controllerPosition);
        int trackIndex = getTrackIndex((int) (this.controllerPosition + ((float) this.controllerSize)));
        int i2 = this.controllerSize;
        boolean checkTankCrash2 = checkTankCrash(trackIndex, (float) (i - i2), this.controllerPosition + ((float) i2));
        if (checkTankCrash || checkTankCrash2) {
            this.status = 2;
        }
        int i3 = this.controllerSize;
        float f = (float) (i - i3);
        float f2 = this.controllerPosition;
        float f3 = this.DIVIDING_LINE_SIZE;
        canvas.drawRect(f, f2 + f3, (float) i, (f2 + ((float) i3)) + f3, this.mPaint);
        i3 = this.controllerSize;
        trackIndex = i - i3;
        i2 = this.barrelSize;
        float f4 = (float) (trackIndex - i2);
        f2 = this.controllerPosition;
        canvas.drawRect(f4, f2 + (((float) (i3 - i2)) * 0.5f), (float) (i - i3), (f2 + (((float) (i3 - i2)) * 0.5f)) + ((float) i2), this.mPaint);
    }

    protected void drawEnemyTank(Canvas canvas, int i) {
        this.mPaint.setColor(this.lModelColor);
        this.offsetETankX += this.enemySpeed;
        if (this.offsetETankX / this.enemyTankSpace == 1 || this.once) {
            this.offsetETankX = 0;
            this.once = false;
        }
        int appearanceOption = appearanceOption();
        int i2 = 0;
        Object obj = null;
        while (i2 < TANK_ROW_NUM) {
            Queue<RectF> queue = (Queue) this.eTankSparseArray.get(i2);
            if (this.offsetETankX == 0 && i2 == appearanceOption) {
                queue.offer(generateEnemyTank(i2));
            }
            for (RectF rectF : queue) {
                if (rectF.left >= ((float) i)) {
                    int i3 = this.overstepNum + 1;
                    this.overstepNum = i3;
                    if (i3 >= 8) {
                        this.status = 2;
                        obj = 1;
                        break;
                    }
                    obj = 1;
                } else {
                    drawTank(canvas, rectF);
                }
            }
            if (this.status == 2) {
                break;
            }
            if (obj != null) {
                queue.poll();
                obj = null;
            }
            i2++;
        }
        invalidate();
    }

    protected void drawTank(Canvas canvas, RectF rectF) {
        float f = rectF.left;
        int i = this.enemySpeed;
        rectF.set(f + ((float) i), rectF.top, rectF.right + ((float) i), rectF.bottom);
        canvas.drawRect(rectF, this.mPaint);
        f = rectF.top;
        i = this.controllerSize;
        int i2 = this.barrelSize;
        float f2 = f + (((float) (i - i2)) * 0.5f);
        float f3 = rectF.right;
        canvas.drawRect(f3, f2, f3 + ((float) i2), f2 + ((float) i2), this.mPaint);
    }
}
