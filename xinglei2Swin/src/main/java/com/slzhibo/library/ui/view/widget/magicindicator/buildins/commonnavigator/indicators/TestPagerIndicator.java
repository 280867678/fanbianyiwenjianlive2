package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.RectF;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import com.slzhibo.library.ui.view.widget.magicindicator.FragmentContainerHelper;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.model.PositionData;
import java.util.List;

public class TestPagerIndicator extends View implements IPagerIndicator {
    private RectF mInnerRect = new RectF();
    private int mInnerRectColor;
    private RectF mOutRect = new RectF();
    private int mOutRectColor;
    private Paint mPaint;
    private List<PositionData> mPositionDataList;

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageSelected(int i) {
    }

    public TestPagerIndicator(Context context) {
        super(context);
        init(context);
    }

    private void init(Context context) {
        this.mPaint = new Paint(1);
        this.mPaint.setStyle(Style.STROKE);
        this.mOutRectColor = SupportMenu.CATEGORY_MASK;
        this.mInnerRectColor = -16711936;
    }

    protected void onDraw(Canvas canvas) {
        this.mPaint.setColor(this.mOutRectColor);
        canvas.drawRect(this.mOutRect, this.mPaint);
        this.mPaint.setColor(this.mInnerRectColor);
        canvas.drawRect(this.mInnerRect, this.mPaint);
    }

    public void onPageScrolled(int i, float f, int i2) {
        i2 = this.mPositionDataList;
        if (i2 == 0) {
            return;
        }
        if (i2.isEmpty() == 0) {
            i2 = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, i);
            i = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, i + 1);
            RectF rectF = this.mOutRect;
            int i3 = i2.mLeft;
            rectF.left = ((float) i3) + (((float) (i.mLeft - i3)) * f);
            i3 = i2.mTop;
            rectF.top = ((float) i3) + (((float) (i.mTop - i3)) * f);
            i3 = i2.mRight;
            rectF.right = ((float) i3) + (((float) (i.mRight - i3)) * f);
            i3 = i2.mBottom;
            rectF.bottom = ((float) i3) + (((float) (i.mBottom - i3)) * f);
            rectF = this.mInnerRect;
            i3 = i2.mContentLeft;
            rectF.left = ((float) i3) + (((float) (i.mContentLeft - i3)) * f);
            i3 = i2.mContentTop;
            rectF.top = ((float) i3) + (((float) (i.mContentTop - i3)) * f);
            i3 = i2.mContentRight;
            rectF.right = ((float) i3) + (((float) (i.mContentRight - i3)) * f);
            i2 = i2.mContentBottom;
            rectF.bottom = ((float) i2) + (((float) (i.mContentBottom - i2)) * f);
            invalidate();
        }
    }

    public void onPositionDataProvide(List<PositionData> list) {
        this.mPositionDataList = list;
    }

    public int getOutRectColor() {
        return this.mOutRectColor;
    }

    public void setOutRectColor(int i) {
        this.mOutRectColor = i;
    }

    public int getInnerRectColor() {
        return this.mInnerRectColor;
    }

    public void setInnerRectColor(int i) {
        this.mInnerRectColor = i;
    }
}
