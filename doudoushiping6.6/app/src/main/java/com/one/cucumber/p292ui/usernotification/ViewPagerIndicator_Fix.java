package com.one.cucumber.p292ui.usernotification;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.support.p019v4.view.ViewPager;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import java.util.List;

/* renamed from: com.one.cucumber.ui.usernotification.ViewPagerIndicator_Fix */
/* loaded from: classes4.dex */
public class ViewPagerIndicator_Fix extends LinearLayout {

    /* renamed from: a */
    private Paint f34350a;

    /* renamed from: e */
    private ViewPager f34354e;

    /* renamed from: f */
    private List<String> f34355f;

    /* renamed from: g */
    private int f34356g;

    /* renamed from: h */
    private int f34357h;

    /* renamed from: i */
    private int f34358i;

    /* renamed from: l */
    private int f34361l;

    /* renamed from: m */
    private float f34362m;

    /* renamed from: d */
    private int f34353d = 16;

    /* renamed from: k */
    private RectF f34360k = new RectF();

    /* renamed from: b */
    private int f34351b = getResources().getColor(C8607R.color.title);

    /* renamed from: c */
    private int f34352c = getResources().getColor(C8607R.color.desc);

    /* renamed from: j */
    private int f34359j = m37830b(3.0f);

    /* renamed from: a */
    private int m37835a(float f) {
        return (int) TypedValue.applyDimension(2, f, getContext().getResources().getDisplayMetrics());
    }

    /* renamed from: b */
    private int m37830b(float f) {
        return (int) TypedValue.applyDimension(1, f, getContext().getResources().getDisplayMetrics());
    }

    /* renamed from: a */
    private void m37836a() {
        this.f34350a = new Paint(1);
        this.f34350a.setTextSize(m37835a(this.f34353d));
        this.f34350a.setStyle(Paint.Style.FILL);
        this.f34350a.setColor(this.f34351b);
    }

    public ViewPagerIndicator_Fix(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setGravity(16);
        setOrientation(0);
        m37836a();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f34357h = i;
        this.f34358i = i2;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        List<String> list = this.f34355f;
        if (list != null && this.f34356g > 0) {
            Paint paint = this.f34350a;
            int i2 = this.f34357h / this.f34356g;
            this.f34350a.setColor(getResources().getColor(C8607R.color.theme));
            RectF rectF = this.f34360k;
            float f = i2;
            int i3 = this.f34361l;
            float f2 = this.f34362m;
            float f3 = i2 / 2;
            float measureText = ((int) paint.measureText(list.get(this.f34361l))) / 4;
            rectF.set((((i3 + f2) * f) + f3) - measureText, i - this.f34359j, (f * (i3 + f2)) + f3 + measureText, this.f34358i);
            canvas.drawRect(this.f34360k, this.f34350a);
        }
    }

    public void setViewPager(ViewPager viewPager) {
        this.f34354e = viewPager;
        this.f34354e.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.one.cucumber.ui.usernotification.ViewPagerIndicator_Fix.1
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
                ViewPagerIndicator_Fix.this.f34361l = i;
                ViewPagerIndicator_Fix.this.f34362m = f;
                int round = Math.round(i + f);
                for (int i3 = 0; i3 < ViewPagerIndicator_Fix.this.f34356g; i3++) {
                    TextView textView = (TextView) ViewPagerIndicator_Fix.this.getChildAt(i3);
                    if (i3 == round) {
                        textView.setTextColor(ViewPagerIndicator_Fix.this.f34351b);
                    } else {
                        textView.setTextColor(ViewPagerIndicator_Fix.this.f34352c);
                    }
                }
                ViewPagerIndicator_Fix.this.postInvalidate();
            }
        });
    }

    public void setPosition(int i) {
        this.f34361l = i;
        postInvalidate();
    }

    public void setTabTitle(List<String> list) {
        if (list != null) {
            this.f34355f = list;
            this.f34356g = list.size();
            for (int i = 0; i < list.size(); i++) {
                addView(m37831a(list.get(i)));
            }
            setTabOnClickListener();
        }
    }

    /* renamed from: a */
    public TextView m37831a(String str) {
        TextView textView = new TextView(getContext());
        textView.setTextSize(2, this.f34353d);
        textView.setTextColor(this.f34352c);
        textView.setGravity(17);
        textView.setText(str);
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
        return textView;
    }

    public void setTabOnClickListener() {
        if (this.f34355f != null) {
            for (int i = 0; i < this.f34356g; i++) {
                ((TextView) getChildAt(i)).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.usernotification.ViewPagerIndicator_Fix.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        int indexOfChild = ViewPagerIndicator_Fix.this.indexOfChild(view);
                        if (ViewPagerIndicator_Fix.this.f34354e != null) {
                            ViewPagerIndicator_Fix.this.f34354e.setCurrentItem(indexOfChild, true);
                        }
                    }
                });
            }
        }
    }
}
