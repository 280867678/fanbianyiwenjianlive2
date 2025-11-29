package com.one.cucumber.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.support.annotation.AbstractC0209ag;
import android.support.design.widget.TabLayout;
import android.support.p019v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class SlidingTabLayout extends TabLayout {
    private static final int COUNT_DEFAULT_VISIBLE_TAB = 4;
    private static final float RATIO_DEFAULT_LAST_VISIBLE_TAB = 0.55f;
    private static final String TAG = "SlidingTabLayout";
    private int[] bgs;
    private int lastItem;
    private int mInitTranslationX;
    private int mInitTranslationY;
    private float mLastTabVisibleRatio;
    private int mScreenWidth;
    private Bitmap mSlideIcon;
    private int mTabVisibleCount;
    private int mTranslationX;
    private Paint shapePaint;
    private ArrayList<TextView> tabView;
    private int tabWidth;
    private int tab_Height;
    private int tab_Width;
    private String[] titles;

    private float getRateB1(float f, float f2, float f3) {
        return (f * f3) / f2;
    }

    private float getRateB2(float f, float f2, float f3) {
        return (f2 * f3) / f;
    }

    public SlidingTabLayout(Context context) {
        super(context);
        this.mTabVisibleCount = 4;
        this.mLastTabVisibleRatio = RATIO_DEFAULT_LAST_VISIBLE_TAB;
        this.lastItem = 0;
        this.tabView = new ArrayList<>();
    }

    public SlidingTabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTabVisibleCount = 4;
        this.mLastTabVisibleRatio = RATIO_DEFAULT_LAST_VISIBLE_TAB;
        this.lastItem = 0;
        this.tabView = new ArrayList<>();
        this.shapePaint = new Paint(1);
        this.shapePaint.setStrokeWidth(20.0f);
        this.shapePaint.setColor(getResources().getColor(C8607R.color.dd_page_bg));
        this.mScreenWidth = getResources().getDisplayMetrics().widthPixels;
        this.tab_Width = (int) getRateB2(375.0f, 80.0f, this.mScreenWidth);
        this.tab_Height = (int) getRateB2(80.0f, 39.0f, this.tab_Width);
        Bitmap createBitmap = Bitmap.createBitmap(this.tab_Width, this.tab_Height, Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(createBitmap);
        float rateB1 = getRateB1(8.0f, 80.0f, this.tab_Width);
        RectF rectF = new RectF((int) rateB1, 0.0f, (int) (this.tab_Width - rateB1), this.tab_Height);
        Path path = new Path();
        path.moveTo(0.0f, this.tab_Height);
        int i = this.tab_Height;
        path.quadTo(rateB1, i, rateB1, i - rateB1);
        path.lineTo((this.tab_Width - rateB1) - 1.0f, this.tab_Height - rateB1);
        int i2 = this.tab_Width;
        int i3 = this.tab_Height;
        path.quadTo(i2 - rateB1, i3, i2, i3);
        canvas.drawPath(path, this.shapePaint);
        canvas.drawRoundRect(rectF, rateB1, rateB1, this.shapePaint);
        new Paint().setStrokeWidth(20.0f);
        this.mSlideIcon = createBitmap;
        post(new Runnable() { // from class: com.one.cucumber.widget.SlidingTabLayout.1
            @Override // java.lang.Runnable
            public void run() {
                SlidingTabLayout.this.resetTabParams();
            }
        });
    }

    public void redrawIndicator(int i, float f) {
        this.mTranslationX = (int) ((i + f) * this.tabWidth);
        invalidate();
    }

    @AbstractC0209ag
    public LinearLayout getTabStrip() {
        Field field;
        LinearLayout linearLayout;
        try {
            field = TabLayout.class.getDeclaredField("mTabStrip");
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
            field = null;
        }
        field.setAccessible(true);
        try {
            linearLayout = (LinearLayout) field.get(this);
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            linearLayout = null;
        }
        linearLayout.setClipChildren(false);
        return linearLayout;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (this.mSlideIcon != null) {
            canvas.save();
            canvas.translate(this.mInitTranslationX + this.mTranslationX, this.mInitTranslationY);
            canvas.drawBitmap(this.mSlideIcon, 0.0f, 0.0f, (Paint) null);
            canvas.restore();
            super.dispatchDraw(canvas);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetTabParams() {
        LinearLayout tabStrip = getTabStrip();
        if (tabStrip != null) {
            for (int i = 0; i < tabStrip.getChildCount(); i++) {
                LinearLayout linearLayout = (LinearLayout) tabStrip.getChildAt(i);
                linearLayout.setLayoutParams(new LinearLayout.LayoutParams((int) (this.mScreenWidth / (this.mTabVisibleCount + this.mLastTabVisibleRatio)), -2));
                linearLayout.setClipChildren(false);
                linearLayout.setClipToPadding(false);
                linearLayout.setPadding(0, 30, 0, 30);
            }
            initTranslationParams(tabStrip, this.mScreenWidth);
        }
    }

    private void initTranslationParams(LinearLayout linearLayout, int i) {
        if (this.mSlideIcon != null) {
            this.tabWidth = (int) (i / (this.mTabVisibleCount + this.mLastTabVisibleRatio));
            View childAt = linearLayout.getChildAt(0);
            if (childAt != null) {
                this.mInitTranslationX = (childAt.getLeft() + (this.tabWidth / 2)) - (this.mSlideIcon.getWidth() / 2);
                this.mInitTranslationY = (getBottom() - getTop()) - this.mSlideIcon.getHeight();
            }
        }
    }

    @Override // android.support.design.widget.TabLayout
    public void setupWithViewPager(ViewPager viewPager) {
        super.setupWithViewPager(viewPager);
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.one.cucumber.widget.SlidingTabLayout.2
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
                SlidingTabLayout.this.redrawIndicator(i, f);
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                Resources resources = SlidingTabLayout.this.getResources();
                TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{resources.getDrawable(SlidingTabLayout.this.bgs[SlidingTabLayout.this.lastItem]), resources.getDrawable(SlidingTabLayout.this.bgs[i])});
                SlidingTabLayout.this.setBackground(transitionDrawable);
                transitionDrawable.startTransition(300);
                SlidingTabLayout.this.select(i);
                SlidingTabLayout.this.lastItem = i;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void select(int i) {
        for (int i2 = 0; i2 < this.tabView.size(); i2++) {
            this.tabView.get(i2).setTextColor(getResources().getColor(C8607R.color.dd_title));
        }
        if (this.tabView.size() > i) {
            this.tabView.get(i).setTextColor(getResources().getColor(C8607R.color.dd_title));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        for (int i5 = 0; i5 < getTabCount(); i5++) {
            TabLayout.Tab tabAt = getTabAt(i5);
            if (tabAt != null) {
                tabAt.setCustomView(getTabView(i5));
                if (tabAt.getCustomView() != null) {
                    ((View) tabAt.getCustomView().getParent()).setTag(Integer.valueOf(i5));
                }
            }
        }
        select(0);
    }

    private View getTabView(int i) {
        View inflate = LayoutInflater.from(getContext()).inflate(C8607R.C8611layout.layout_tab_item, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(C8607R.C8610id.tv_tab_title);
        this.tabView.add(textView);
        textView.setText(this.titles[i]);
        return inflate;
    }

    public void setData(String[] strArr, int[] iArr) {
        this.titles = strArr;
        this.bgs = iArr;
    }
}
