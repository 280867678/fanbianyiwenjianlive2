package com.one.cucumber.p292ui.main;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.support.p019v4.view.ViewPager;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;

/* renamed from: com.one.cucumber.ui.main.ViewPagerIndicator_Fix */
/* loaded from: classes4.dex */
public class ViewPagerIndicator_Fix extends LinearLayout {

    /* renamed from: a */
    private Paint f32749a;

    /* renamed from: e */
    private ViewPager f32753e;

    /* renamed from: f */
    private List<String> f32754f;

    /* renamed from: g */
    private int f32755g;

    /* renamed from: h */
    private int f32756h;

    /* renamed from: i */
    private int f32757i;

    /* renamed from: l */
    private int f32760l;

    /* renamed from: m */
    private float f32761m;

    /* renamed from: b */
    private int f32750b = Color.parseColor("#b4854d");

    /* renamed from: c */
    private int f32751c = -1;

    /* renamed from: d */
    private int f32752d = 16;

    /* renamed from: k */
    private RectF f32759k = new RectF();

    /* renamed from: j */
    private int f32758j = m39210b(3.0f);

    /* renamed from: a */
    private int m39215a(float f) {
        return (int) TypedValue.applyDimension(2, f, getContext().getResources().getDisplayMetrics());
    }

    /* renamed from: b */
    private int m39210b(float f) {
        return (int) TypedValue.applyDimension(1, f, getContext().getResources().getDisplayMetrics());
    }

    /* renamed from: a */
    private void m39216a() {
        this.f32749a = new Paint(1);
        this.f32749a.setTextSize(m39215a(this.f32752d));
        this.f32749a.setStyle(Paint.Style.FILL);
        this.f32749a.setColor(this.f32750b);
    }

    public ViewPagerIndicator_Fix(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setGravity(16);
        setOrientation(0);
        m39216a();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f32756h = i;
        this.f32757i = i2;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        List<String> list = this.f32754f;
        if (list != null && this.f32755g > 0) {
            Paint paint = this.f32749a;
            int i2 = this.f32756h / this.f32755g;
            RectF rectF = this.f32759k;
            float f = i2;
            int i3 = this.f32760l;
            float f2 = this.f32761m;
            float f3 = i2 / 2;
            float measureText = ((int) paint.measureText(list.get(this.f32760l))) / 6;
            rectF.set((((i3 + f2) * f) + f3) - measureText, i - this.f32758j, (f * (i3 + f2)) + f3 + measureText, this.f32757i);
            canvas.drawRect(this.f32759k, this.f32749a);
        }
    }

    public void setViewPager(ViewPager viewPager) {
        this.f32753e = viewPager;
        this.f32753e.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.one.cucumber.ui.main.ViewPagerIndicator_Fix.1
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
                ViewPagerIndicator_Fix.this.f32760l = i;
                ViewPagerIndicator_Fix.this.f32761m = f;
                int round = Math.round(i + f);
                for (int i3 = 0; i3 < ViewPagerIndicator_Fix.this.f32755g; i3++) {
                    TextView textView = (TextView) ViewPagerIndicator_Fix.this.getChildAt(i3);
                    if (i3 == round) {
                        textView.setTextColor(ViewPagerIndicator_Fix.this.f32750b);
                    } else {
                        textView.setTextColor(ViewPagerIndicator_Fix.this.f32751c);
                    }
                }
                ViewPagerIndicator_Fix.this.postInvalidate();
            }
        });
    }

    public void setTabTitle(List<String> list) {
        if (list != null) {
            this.f32754f = list;
            this.f32755g = list.size();
            for (int i = 0; i < list.size(); i++) {
                addView(m39211a(list.get(i)));
            }
            setTabOnClickListener();
        }
    }

    /* renamed from: a */
    public TextView m39211a(String str) {
        TextView textView = new TextView(getContext());
        textView.setTextSize(2, this.f32752d);
        textView.setTextColor(this.f32751c);
        textView.setGravity(17);
        textView.setText(str);
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
        return textView;
    }

    public void setTabOnClickListener() {
        if (this.f32754f != null) {
            for (int i = 0; i < this.f32755g; i++) {
                ((TextView) getChildAt(i)).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.main.ViewPagerIndicator_Fix.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        int indexOfChild = ViewPagerIndicator_Fix.this.indexOfChild(view);
                        if (ViewPagerIndicator_Fix.this.f32753e != null) {
                            ViewPagerIndicator_Fix.this.f32753e.setCurrentItem(indexOfChild, true);
                        }
                    }
                });
            }
        }
    }
}
