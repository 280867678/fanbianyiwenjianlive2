package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.flyrefresh;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Paint.Join;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.slzhibo.library.R;

public class MountainSceneView extends View {
    protected static final int HEIGHT = 180;
    protected static final int TREE_HEIGHT = 200;
    protected static final int TREE_WIDTH = 100;
    protected static final int WIDTH = 240;
    protected int COLOR_BACKGROUND;
    protected int COLOR_MOUNTAIN_1;
    protected int COLOR_MOUNTAIN_2;
    protected int COLOR_MOUNTAIN_3;
    protected int COLOR_TREE_1_BRANCH;
    protected int COLOR_TREE_1_BRINK;
    protected int COLOR_TREE_2_BRANCH;
    protected int COLOR_TREE_2_BRINK;
    protected int COLOR_TREE_3_BRANCH;
    protected int COLOR_TREE_3_BRINK;
    protected Paint mBoarderPaint;
    protected float mBounceMax;
    protected Path mBranch;
    protected Paint mBranchPaint;
    protected Path mMount1;
    protected Path mMount2;
    protected Path mMount3;
    protected Paint mMountPaint;
    protected float mMoveFactor;
    protected float mScaleX;
    protected float mScaleY;
    protected Matrix mTransMatrix;
    protected float mTreeBendFactor;
    protected Path mTrunk;
    protected Paint mTrunkPaint;
    protected int mViewportHeight;

    public MountainSceneView(Context context) {
        this(context, null);
    }

    public MountainSceneView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.COLOR_BACKGROUND = -8466743;
        this.COLOR_MOUNTAIN_1 = -7939369;
        this.COLOR_MOUNTAIN_2 = -12807524;
        this.COLOR_MOUNTAIN_3 = -12689549;
        this.COLOR_TREE_1_BRANCH = -14716553;
        this.COLOR_TREE_1_BRINK = -15974840;
        this.COLOR_TREE_2_BRANCH = -13334385;
        this.COLOR_TREE_2_BRINK = -14982807;
        this.COLOR_TREE_3_BRANCH = -11030098;
        this.COLOR_TREE_3_BRINK = -10312531;
        this.mMountPaint = new Paint();
        this.mTrunkPaint = new Paint();
        this.mBranchPaint = new Paint();
        this.mBoarderPaint = new Paint();
        this.mMount1 = new Path();
        this.mMount2 = new Path();
        this.mMount3 = new Path();
        this.mTrunk = new Path();
        this.mBranch = new Path();
        this.mTransMatrix = new Matrix();
        this.mScaleX = 5.0f;
        this.mScaleY = 5.0f;
        this.mMoveFactor = 0.0f;
        this.mBounceMax = 1.0f;
        this.mTreeBendFactor = Float.MAX_VALUE;
        this.mViewportHeight = 0;
        this.mMountPaint.setAntiAlias(true);
        this.mMountPaint.setStyle(Style.FILL);
        this.mTrunkPaint.setAntiAlias(true);
        this.mBranchPaint.setAntiAlias(true);
        this.mBoarderPaint.setAntiAlias(true);
        this.mBoarderPaint.setStyle(Style.STROKE);
        this.mBoarderPaint.setStrokeWidth(2.0f);
        this.mBoarderPaint.setStrokeJoin(Join.ROUND);
        context = context.obtainStyledAttributes(attributeSet, R.styleable.Common_MountainSceneView);
        if (context.hasValue(R.styleable.Common_MountainSceneView_common_msvPrimaryColor) != null) {
            setPrimaryColor(context.getColor(R.styleable.Common_MountainSceneView_common_msvPrimaryColor, -16777216));
        }
        this.mViewportHeight = context.getDimensionPixelOffset(R.styleable.Common_MountainSceneView_common_msvViewportHeight, 0);
        context.recycle();
        updateMountainPath(this.mMoveFactor, 180);
        updateTreePath(this.mMoveFactor, true);
    }

    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        i = getMeasuredWidth();
        i2 = getMeasuredHeight();
        this.mScaleX = (((float) i) * 1065353216) / 1131413504;
        i = this.mViewportHeight;
        if (i <= 0) {
            i = i2;
        }
        this.mScaleY = (((float) i) * 1065353216) / 1127481344;
        updateMountainPath(this.mMoveFactor, i2);
        updateTreePath(this.mMoveFactor, 1);
    }

    protected void updateMountainPath(float f, int i) {
        this.mTransMatrix.reset();
        this.mTransMatrix.setScale(this.mScaleX, this.mScaleY);
        float f2 = 10.0f * f;
        this.mMount1.reset();
        this.mMount1.moveTo(0.0f, 95.0f + f2);
        this.mMount1.lineTo(55.0f, 74.0f + f2);
        this.mMount1.lineTo(146.0f, f2 + 104.0f);
        this.mMount1.lineTo(227.0f, 72.0f + f2);
        this.mMount1.lineTo(240.0f, f2 + 80.0f);
        this.mMount1.lineTo(240.0f, 180.0f);
        this.mMount1.lineTo(0.0f, 180.0f);
        this.mMount1.close();
        this.mMount1.transform(this.mTransMatrix);
        f2 = 20.0f * f;
        this.mMount2.reset();
        this.mMount2.moveTo(0.0f, 103.0f + f2);
        this.mMount2.lineTo(67.0f, 90.0f + f2);
        this.mMount2.lineTo(165.0f, 115.0f + f2);
        this.mMount2.lineTo(221.0f, 87.0f + f2);
        this.mMount2.lineTo(240.0f, f2 + 100.0f);
        this.mMount2.lineTo(240.0f, 180.0f);
        this.mMount2.lineTo(0.0f, 180.0f);
        this.mMount2.close();
        this.mMount2.transform(this.mTransMatrix);
        f *= 30.0f;
        this.mMount3.reset();
        this.mMount3.moveTo(0.0f, 114.0f + f);
        this.mMount3.cubicTo(30.0f, f + 106.0f, 196.0f, f + 97.0f, 240.0f, f + 104.0f);
        i = (float) i;
        this.mMount3.lineTo(240.0f, i / this.mScaleY);
        this.mMount3.lineTo(0.0f, i / this.mScaleY);
        this.mMount3.close();
        this.mMount3.transform(this.mTransMatrix);
    }

    protected void updateTreePath(float f, boolean z) {
        if (f != this.mTreeBendFactor || z) {
            int i;
            boolean z2;
            z = PathInterpolatorCompat.create(true, -0.5f * f);
            f *= 30.000002f;
            float[] fArr = new float[26];
            float[] fArr2 = new float[26];
            int i2 = 0;
            float f2 = 0.0f;
            float f3 = 200.0f;
            while (true) {
                i = 25;
                if (i2 > 25) {
                    break;
                }
                fArr[i2] = (z.getInterpolation(f2) * f) + 50.0f;
                fArr2[i2] = f3;
                f3 -= 0.5f;
                f2 += 0.04f;
                i2++;
            }
            this.mTrunk.reset();
            this.mTrunk.moveTo(true, 200.0f);
            z = (int) (((float) 17) * true);
            float f4 = (float) (17 - z);
            for (z2 = false; z2 < true; z2++) {
                if (z2 < z) {
                    this.mTrunk.lineTo(fArr[z2] - 5.0f, fArr2[z2]);
                } else {
                    this.mTrunk.lineTo(fArr[z2] - ((((float) (17 - z2)) * 5.0f) / f4), fArr2[z2]);
                }
            }
            for (z2 = true; z2 < false; z2--) {
                if (z2 < z) {
                    this.mTrunk.lineTo(fArr[z2] + 5.0f, fArr2[z2]);
                } else {
                    this.mTrunk.lineTo(fArr[z2] + ((((float) (17 - z2)) * 5.0f) / f4), fArr2[z2]);
                }
            }
            this.mTrunk.close();
            this.mBranch.reset();
            z = (float) true;
            this.mBranch.moveTo(fArr[10] - 20.0f, fArr2[10]);
            this.mBranch.addArc(new RectF(fArr[10] - 20.0f, fArr2[10] - 20.0f, fArr[10] + 20.0f, fArr2[10] + 20.0f), 0.0f, 180.0f);
            for (int i3 = 10; i3 <= 25; i3++) {
                float f5 = ((float) (i3 - 10)) / z;
                this.mBranch.lineTo((fArr[i3] - 20.0f) + ((f5 * f5) * 20.0f), fArr2[i3]);
            }
            while (i >= 10) {
                float f6 = ((float) (i - 10)) / z;
                this.mBranch.lineTo((fArr[i] + 20.0f) - ((f6 * f6) * 20.0f), fArr2[i]);
                i--;
            }
        }
    }

    protected void drawTree(Canvas canvas, float f, float f2, float f3, int i, int i2) {
        canvas.save();
        canvas.translate(f2 - ((100.0f * f) / 2.0f), f3 - (200.0f * f));
        canvas.scale(f, f);
        this.mBranchPaint.setColor(i2);
        canvas.drawPath(this.mBranch, this.mBranchPaint);
        this.mTrunkPaint.setColor(i);
        canvas.drawPath(this.mTrunk, this.mTrunkPaint);
        this.mBoarderPaint.setColor(i);
        canvas.drawPath(this.mBranch, this.mBoarderPaint);
        canvas.restore();
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawColor(this.COLOR_BACKGROUND);
        this.mMountPaint.setColor(this.COLOR_MOUNTAIN_1);
        canvas.drawPath(this.mMount1, this.mMountPaint);
        canvas.save();
        canvas.scale(-1.0f, 1.0f, ((float) getWidth()) / 2.0f, 0.0f);
        float f = this.mScaleX;
        drawTree(canvas, f * 0.12f, f * 180.0f, ((this.mMoveFactor * 20.0f) + 93.0f) * this.mScaleY, this.COLOR_TREE_3_BRINK, this.COLOR_TREE_3_BRANCH);
        f = this.mScaleX;
        drawTree(canvas, f * 0.1f, f * 200.0f, ((this.mMoveFactor * 20.0f) + 96.0f) * this.mScaleY, this.COLOR_TREE_3_BRINK, this.COLOR_TREE_3_BRANCH);
        canvas.restore();
        this.mMountPaint.setColor(this.COLOR_MOUNTAIN_2);
        canvas.drawPath(this.mMount2, this.mMountPaint);
        f = this.mScaleX;
        drawTree(canvas, f * 0.2f, f * 160.0f, ((this.mMoveFactor * 30.0f) + 105.0f) * this.mScaleY, this.COLOR_TREE_1_BRINK, this.COLOR_TREE_1_BRANCH);
        f = this.mScaleX;
        drawTree(canvas, f * 0.14f, f * 180.0f, ((this.mMoveFactor * 30.0f) + 105.0f) * this.mScaleY, this.COLOR_TREE_2_BRINK, this.COLOR_TREE_2_BRANCH);
        f = this.mScaleX;
        drawTree(canvas, f * 0.16f, f * 140.0f, ((this.mMoveFactor * 30.0f) + 105.0f) * this.mScaleY, this.COLOR_TREE_2_BRINK, this.COLOR_TREE_2_BRANCH);
        this.mMountPaint.setColor(this.COLOR_MOUNTAIN_3);
        canvas.drawPath(this.mMount3, this.mMountPaint);
    }

    public void setPrimaryColor(@ColorInt int i) {
        this.COLOR_BACKGROUND = i;
        this.COLOR_MOUNTAIN_1 = ColorUtils.compositeColors(-1711276033, i);
        this.COLOR_MOUNTAIN_2 = ColorUtils.compositeColors(-1724083556, i);
        this.COLOR_MOUNTAIN_3 = ColorUtils.compositeColors(-868327565, i);
        this.COLOR_TREE_1_BRANCH = ColorUtils.compositeColors(1428124023, i);
        this.COLOR_TREE_1_BRINK = ColorUtils.compositeColors(-871612856, i);
        this.COLOR_TREE_2_BRANCH = ColorUtils.compositeColors(1429506191, i);
        this.COLOR_TREE_2_BRINK = ColorUtils.compositeColors(-870620823, i);
        this.COLOR_TREE_3_BRANCH = ColorUtils.compositeColors(1431810478, i);
        this.COLOR_TREE_3_BRINK = ColorUtils.compositeColors(-865950547, i);
    }

    public void updatePercent(float f) {
        this.mBounceMax = f;
        f = Math.max(0.0f, f);
        this.mMoveFactor = Math.max(0.0f, this.mBounceMax);
        int measuredHeight = getMeasuredHeight();
        float f2 = this.mMoveFactor;
        if (measuredHeight <= 0) {
            measuredHeight = 180;
        }
        updateMountainPath(f2, measuredHeight);
        updateTreePath(f, false);
    }
}
