package com.tomatolive.library.p400ui.view.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.List;
import net.lucode.hackware.magicindicator.C19947b;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p525b.C19958a;

/* renamed from: com.tomatolive.library.ui.view.widget.DrawablePagerIndicator */
/* loaded from: classes5.dex */
public class DrawablePagerIndicator extends View implements AbstractC19956c {
    public static final int MODE_EXACTLY = 2;
    public static final int MODE_MATCH_EDGE = 0;
    public static final int MODE_WRAP_CONTENT = 1;
    private float mDrawableHeight;
    private float mDrawableWidth;
    private Drawable mIndicatorDrawable;
    private int mMode;
    private List<C19958a> mPositionDataList;
    private float mXOffset;
    private float mYOffset;
    private Interpolator mStartInterpolator = new LinearInterpolator();
    private Interpolator mEndInterpolator = new LinearInterpolator();
    private Rect mDrawableRect = new Rect();

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPageScrollStateChanged(int i) {
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPageSelected(int i) {
    }

    public DrawablePagerIndicator(Context context) {
        super(context);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPageScrolled(int i, float f, int i2) {
        List<C19958a> list;
        float f2;
        float f3;
        float f4;
        float f5;
        if (this.mIndicatorDrawable != null && (list = this.mPositionDataList) != null && !list.isEmpty()) {
            C19958a a = C19947b.m8680a(this.mPositionDataList, i);
            C19958a a2 = C19947b.m8680a(this.mPositionDataList, i + 1);
            int i3 = this.mMode;
            if (i3 == 0) {
                f5 = a.f61223a + this.mXOffset;
                f4 = a2.f61223a + this.mXOffset;
                f2 = a.f61225c - this.mXOffset;
                f3 = a2.f61225c - this.mXOffset;
                Rect rect = this.mDrawableRect;
                rect.top = (int) this.mYOffset;
                rect.bottom = (int) (getHeight() - this.mYOffset);
            } else if (i3 == 1) {
                f5 = a.f61227e + this.mXOffset;
                f4 = a2.f61227e + this.mXOffset;
                f2 = a.f61229g - this.mXOffset;
                f3 = a2.f61229g - this.mXOffset;
                this.mDrawableRect.top = (int) (a.f61228f - this.mYOffset);
                this.mDrawableRect.bottom = (int) (a.f61230h + this.mYOffset);
            } else {
                f5 = a.f61223a + ((a.m8640a() - this.mDrawableWidth) / 2.0f);
                f4 = a2.f61223a + ((a2.m8640a() - this.mDrawableWidth) / 2.0f);
                f2 = ((a.m8640a() + this.mDrawableWidth) / 2.0f) + a.f61223a;
                f3 = ((a2.m8640a() + this.mDrawableWidth) / 2.0f) + a2.f61223a;
                this.mDrawableRect.top = (int) ((getHeight() - this.mDrawableHeight) - this.mYOffset);
                this.mDrawableRect.bottom = (int) (getHeight() - this.mYOffset);
            }
            this.mDrawableRect.left = (int) (f5 + ((f4 - f5) * this.mStartInterpolator.getInterpolation(f)));
            this.mDrawableRect.right = (int) (f2 + ((f3 - f2) * this.mEndInterpolator.getInterpolation(f)));
            this.mIndicatorDrawable.setBounds(this.mDrawableRect);
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Drawable drawable = this.mIndicatorDrawable;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPositionDataProvide(List<C19958a> list) {
        this.mPositionDataList = list;
    }

    public Drawable getIndicatorDrawable() {
        return this.mIndicatorDrawable;
    }

    public void setIndicatorDrawable(Drawable drawable) {
        this.mIndicatorDrawable = drawable;
    }

    public Interpolator getStartInterpolator() {
        return this.mStartInterpolator;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.mStartInterpolator = interpolator;
    }

    public Interpolator getEndInterpolator() {
        return this.mEndInterpolator;
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.mEndInterpolator = interpolator;
    }

    public int getMode() {
        return this.mMode;
    }

    public void setMode(int i) {
        if (i == 2 || i == 0 || i == 1) {
            this.mMode = i;
            return;
        }
        throw new IllegalArgumentException("mode " + i + " not supported.");
    }

    public float getDrawableHeight() {
        return this.mDrawableHeight;
    }

    public void setDrawableHeight(float f) {
        this.mDrawableHeight = f;
    }

    public float getDrawableWidth() {
        return this.mDrawableWidth;
    }

    public void setDrawableWidth(float f) {
        this.mDrawableWidth = f;
    }

    public float getYOffset() {
        return this.mYOffset;
    }

    public void setYOffset(float f) {
        this.mYOffset = f;
    }

    public float getXOffset() {
        return this.mXOffset;
    }

    public void setXOffset(float f) {
        this.mXOffset = f;
    }
}
