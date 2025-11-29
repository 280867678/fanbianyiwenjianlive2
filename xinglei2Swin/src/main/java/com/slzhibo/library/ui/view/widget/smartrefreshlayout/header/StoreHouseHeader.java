package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.storehouse.StoreHouseBarItem;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.storehouse.StoreHousePath;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;
import java.util.ArrayList;
import java.util.List;

public class StoreHouseHeader extends InternalAbstract implements RefreshHeader {
    protected static final float mBarDarkAlpha = 0.4f;
    protected static final float mFromAlpha = 1.0f;
    protected static final float mInternalAnimationFactor = 0.7f;
    protected static final int mLoadingAniItemDuration = 400;
    protected static final float mToAlpha = 0.4f;
    protected AniController mAniController;
    protected int mBackgroundColor;
    protected int mDrawZoneHeight;
    protected int mDrawZoneWidth;
    protected int mDropHeight;
    protected boolean mEnableFadeAnimation;
    protected int mHorizontalRandomness;
    protected boolean mIsInLoading;
    public List<StoreHouseBarItem> mItemList;
    protected int mLineWidth;
    protected int mLoadingAniDuration;
    protected int mLoadingAniSegDuration;
    protected Matrix mMatrix;
    protected int mOffsetX;
    protected int mOffsetY;
    protected float mProgress;
    protected RefreshKernel mRefreshKernel;
    protected float mScale;
    protected int mTextColor;
    protected Transformation mTransformation;

    protected class AniController implements Runnable {
        int mCountPerSeg = 0;
        int mInterval = 0;
        boolean mRunning = true;
        int mSegCount = 0;
        int mTick = 0;

        protected AniController() {
        }

        protected void start() {
            this.mRunning = true;
            this.mTick = 0;
            StoreHouseHeader storeHouseHeader = StoreHouseHeader.this;
            this.mInterval = storeHouseHeader.mLoadingAniDuration / storeHouseHeader.mItemList.size();
            storeHouseHeader = StoreHouseHeader.this;
            this.mCountPerSeg = storeHouseHeader.mLoadingAniSegDuration / this.mInterval;
            this.mSegCount = (storeHouseHeader.mItemList.size() / this.mCountPerSeg) + 1;
            run();
        }

        public void run() {
            int i = this.mTick % this.mCountPerSeg;
            for (int i2 = 0; i2 < this.mSegCount; i2++) {
                int i3 = (this.mCountPerSeg * i2) + i;
                if (i3 <= this.mTick) {
                    StoreHouseBarItem storeHouseBarItem = (StoreHouseBarItem) StoreHouseHeader.this.mItemList.get(i3 % StoreHouseHeader.this.mItemList.size());
                    storeHouseBarItem.setFillAfter(false);
                    storeHouseBarItem.setFillEnabled(true);
                    storeHouseBarItem.setFillBefore(false);
                    storeHouseBarItem.setDuration(400);
                    storeHouseBarItem.start(1.0f, 0.4f);
                }
            }
            this.mTick++;
            if (this.mRunning) {
                RefreshKernel refreshKernel = StoreHouseHeader.this.mRefreshKernel;
                if (refreshKernel != null) {
                    refreshKernel.getRefreshLayout().getLayout().postDelayed(this, (long) this.mInterval);
                }
            }
        }

        protected void stop() {
            this.mRunning = false;
            StoreHouseHeader.this.removeCallbacks(this);
        }
    }

    public StoreHouseHeader(Context context) {
        this(context, null);
    }

    public StoreHouseHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.mItemList = new ArrayList();
        this.mScale = 1.0f;
        this.mLineWidth = -1;
        this.mDropHeight = -1;
        this.mHorizontalRandomness = -1;
        this.mProgress = 0.0f;
        this.mDrawZoneWidth = 0;
        this.mDrawZoneHeight = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mLoadingAniDuration = 1000;
        this.mLoadingAniSegDuration = 1000;
        this.mTextColor = -1;
        this.mBackgroundColor = 0;
        this.mIsInLoading = false;
        this.mEnableFadeAnimation = false;
        this.mMatrix = new Matrix();
        this.mAniController = new AniController();
        this.mTransformation = new Transformation();
        this.mLineWidth = SmartUtil.dp2px(1.0f);
        this.mDropHeight = SmartUtil.dp2px(40.0f);
        this.mHorizontalRandomness = Resources.getSystem().getDisplayMetrics().widthPixels / 2;
        this.mBackgroundColor = -13421773;
        setTextColor(-3355444);
        context = context.obtainStyledAttributes(attributeSet, R.styleable.Common_StoreHouseHeader);
        this.mLineWidth = context.getDimensionPixelOffset(R.styleable.Common_StoreHouseHeader_common_shhLineWidth, this.mLineWidth);
        this.mDropHeight = context.getDimensionPixelOffset(R.styleable.Common_StoreHouseHeader_common_shhDropHeight, this.mDropHeight);
        this.mEnableFadeAnimation = context.getBoolean(R.styleable.Common_StoreHouseHeader_common_shhEnableFadeAnimation, this.mEnableFadeAnimation);
        if (context.hasValue(R.styleable.Common_StoreHouseHeader_common_shhText) != null) {
            initWithString(context.getString(R.styleable.Common_StoreHouseHeader_common_shhText));
        } else {
            initWithString("StoreHouse");
        }
        context.recycle();
        setMinimumHeight(this.mDrawZoneHeight + SmartUtil.dp2px(40.0f));
    }

    protected void onMeasure(int i, int i2) {
        super.setMeasuredDimension(View.resolveSize(super.getSuggestedMinimumWidth(), i), View.resolveSize(super.getSuggestedMinimumHeight(), i2));
        this.mOffsetX = (getMeasuredWidth() - this.mDrawZoneWidth) / 2;
        this.mOffsetY = (getMeasuredHeight() - this.mDrawZoneHeight) / 2;
        this.mDropHeight = getMeasuredHeight() / 2;
    }

    protected void dispatchDraw(Canvas canvas) {
        int save = canvas.save();
        int size = this.mItemList.size();
        float f = isInEditMode() ? 1.0f : this.mProgress;
        for (int i = 0; i < size; i++) {
            canvas.save();
            StoreHouseBarItem storeHouseBarItem = (StoreHouseBarItem) this.mItemList.get(i);
            float f2 = (float) this.mOffsetX;
            PointF pointF = storeHouseBarItem.midPoint;
            f2 += pointF.x;
            float f3 = ((float) this.mOffsetY) + pointF.y;
            if (this.mIsInLoading) {
                storeHouseBarItem.getTransformation(getDrawingTime(), this.mTransformation);
                canvas.translate(f2, f3);
            } else {
                float f4 = 0.0f;
                if (f == 0.0f) {
                    storeHouseBarItem.resetPosition(this.mHorizontalRandomness);
                } else {
                    float f5 = (((float) i) * 0.3f) / ((float) size);
                    float f6 = 0.3f - f5;
                    if (f != 1.0f) {
                        if (f < 1.0f - f6) {
                            if (f > f5) {
                                f4 = Math.min(1.0f, (f - f5) / 0.7f);
                            }
                            f6 = 1.0f - f4;
                            f2 += storeHouseBarItem.translationX * f6;
                            f3 += ((float) (-this.mDropHeight)) * f6;
                            this.mMatrix.reset();
                            this.mMatrix.postRotate(360.0f * f4);
                            this.mMatrix.postScale(f4, f4);
                            this.mMatrix.postTranslate(f2, f3);
                            storeHouseBarItem.setAlpha(f4 * 0.4f);
                            canvas.concat(this.mMatrix);
                        }
                    }
                    canvas.translate(f2, f3);
                    storeHouseBarItem.setAlpha(0.4f);
                }
            }
            storeHouseBarItem.draw(canvas);
            canvas.restore();
        }
        if (this.mIsInLoading) {
            invalidate();
        }
        canvas.restoreToCount(save);
        super.dispatchDraw(canvas);
    }

    public StoreHouseHeader setLoadingAniDuration(int i) {
        this.mLoadingAniDuration = i;
        this.mLoadingAniSegDuration = i;
        return this;
    }

    public StoreHouseHeader setLineWidth(int i) {
        this.mLineWidth = i;
        for (int i2 = 0; i2 < this.mItemList.size(); i2++) {
            ((StoreHouseBarItem) this.mItemList.get(i2)).setLineWidth(i);
        }
        return this;
    }

    public StoreHouseHeader setTextColor(@ColorInt int i) {
        this.mTextColor = i;
        for (int i2 = 0; i2 < this.mItemList.size(); i2++) {
            ((StoreHouseBarItem) this.mItemList.get(i2)).setColor(i);
        }
        return this;
    }

    public StoreHouseHeader setDropHeight(int i) {
        this.mDropHeight = i;
        return this;
    }

    public StoreHouseHeader initWithString(String str) {
        initWithString(str, 25);
        return this;
    }

    public StoreHouseHeader initWithString(String str, int i) {
        initWithPointList(StoreHousePath.getPath(str, ((float) i) * 1008981770, 14));
        return this;
    }

    public StoreHouseHeader initWithStringArray(int i) {
        i = getResources().getStringArray(i);
        List arrayList = new ArrayList();
        for (String split : i) {
            String[] split2 = split.split(",");
            Object obj = new float[4];
            for (int i2 = 0; i2 < 4; i2++) {
                obj[i2] = Float.parseFloat(split2[i2]);
            }
            arrayList.add(obj);
        }
        initWithPointList(arrayList);
        return this;
    }

    public StoreHouseHeader setScale(float f) {
        this.mScale = f;
        return this;
    }

    public StoreHouseHeader initWithPointList(List<float[]> list) {
        Object obj = this.mItemList.size() > 0 ? 1 : null;
        this.mItemList.clear();
        int i = 0;
        float f = 0.0f;
        float f2 = 0.0f;
        while (i < list.size()) {
            float[] fArr = (float[]) list.get(i);
            PointF pointF = new PointF(((float) SmartUtil.dp2px(fArr[0])) * this.mScale, ((float) SmartUtil.dp2px(fArr[1])) * this.mScale);
            PointF pointF2 = new PointF(((float) SmartUtil.dp2px(fArr[2])) * this.mScale, ((float) SmartUtil.dp2px(fArr[3])) * this.mScale);
            float max = Math.max(Math.max(f, pointF.x), pointF2.x);
            float max2 = Math.max(Math.max(f2, pointF.y), pointF2.y);
            StoreHouseBarItem storeHouseBarItem = new StoreHouseBarItem(i, pointF, pointF2, this.mTextColor, this.mLineWidth);
            storeHouseBarItem.resetPosition(this.mHorizontalRandomness);
            this.mItemList.add(storeHouseBarItem);
            i++;
            f = max;
            f2 = max2;
        }
        this.mDrawZoneWidth = (int) Math.ceil((double) f);
        this.mDrawZoneHeight = (int) Math.ceil((double) f2);
        if (obj != null) {
            requestLayout();
        }
        return this;
    }

    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        this.mRefreshKernel = refreshKernel;
        this.mRefreshKernel.requestDrawBackgroundFor(this, this.mBackgroundColor);
    }

    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        this.mProgress = f * true;
        invalidate();
    }

    public void onReleased(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        this.mIsInLoading = true;
        this.mAniController.start();
        invalidate();
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        this.mIsInLoading = false;
        this.mAniController.stop();
        if (z && this.mEnableFadeAnimation) {
            startAnimation(new Animation() {
                {
                    super.setDuration(250);
                    super.setInterpolator(new AccelerateInterpolator());
                }

                protected void applyTransformation(float f, Transformation transformation) {
                    transformation = StoreHouseHeader.this;
                    transformation.mProgress = 1.0f - f;
                    transformation.invalidate();
                    if (f == 1.0f) {
                        for (f = 0.0f; f < StoreHouseHeader.this.mItemList.size(); f++) {
                            ((StoreHouseBarItem) StoreHouseHeader.this.mItemList.get(f)).resetPosition(StoreHouseHeader.this.mHorizontalRandomness);
                        }
                    }
                }
            });
            return 250;
        }
        for (z = false; z < this.mItemList.size(); z++) {
            ((StoreHouseBarItem) this.mItemList.get(z)).resetPosition(this.mHorizontalRandomness);
        }
        return 0;
    }

    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            this.mBackgroundColor = iArr[0];
            RefreshKernel refreshKernel = this.mRefreshKernel;
            if (refreshKernel != null) {
                refreshKernel.requestDrawBackgroundFor(this, this.mBackgroundColor);
            }
            if (iArr.length > 1) {
                setTextColor(iArr[1]);
            }
        }
    }
}
