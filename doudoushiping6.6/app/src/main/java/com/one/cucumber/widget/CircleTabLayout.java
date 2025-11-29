package com.one.cucumber.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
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
public class CircleTabLayout extends TabLayout {

    /* renamed from: g */
    private static final int f36979g = 4;

    /* renamed from: h */
    private static final float f36980h = 0.55f;

    /* renamed from: p */
    private static final String f36981p = "SlidingTabLayout";

    /* renamed from: a */
    private int f36982a;

    /* renamed from: b */
    private int f36983b;

    /* renamed from: c */
    private Bitmap f36984c;

    /* renamed from: d */
    private int f36985d;

    /* renamed from: e */
    private int f36986e;

    /* renamed from: f */
    private int f36987f;

    /* renamed from: i */
    private int f36988i;

    /* renamed from: j */
    private float f36989j;

    /* renamed from: k */
    private int f36990k;

    /* renamed from: l */
    private int f36991l;

    /* renamed from: m */
    private String[] f36992m;

    /* renamed from: n */
    private Paint f36993n;

    /* renamed from: o */
    private int f36994o;

    /* renamed from: q */
    private ArrayList<TextView> f36995q;

    /* renamed from: a */
    private float m35587a(float f, float f2, float f3) {
        return (f2 * f3) / f;
    }

    /* renamed from: b */
    private float m35582b(float f, float f2, float f3) {
        return (f * f3) / f2;
    }

    public CircleTabLayout(Context context) {
        super(context);
        this.f36988i = 4;
        this.f36989j = f36980h;
        this.f36994o = 0;
        this.f36995q = new ArrayList<>();
    }

    public CircleTabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f36988i = 4;
        this.f36989j = f36980h;
        this.f36994o = 0;
        this.f36995q = new ArrayList<>();
        this.f36993n = new Paint(1);
        this.f36993n.setStrokeWidth(20.0f);
        this.f36993n.setColor(getResources().getColor(C8607R.color.theme));
        this.f36983b = getResources().getDisplayMetrics().widthPixels;
        this.f36990k = (int) m35587a(375.0f, 80.0f, this.f36983b);
        this.f36991l = (int) m35587a(80.0f, 39.0f, this.f36990k);
        Bitmap createBitmap = Bitmap.createBitmap(this.f36990k, this.f36991l, Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(createBitmap);
        float b = m35582b(8.0f, 80.0f, this.f36990k);
        canvas.drawRoundRect(new RectF((int) b, 10.0f, (int) (this.f36990k - b), this.f36991l - 10), 100.0f, 100.0f, this.f36993n);
        new Paint().setStrokeWidth(20.0f);
        this.f36984c = createBitmap;
        post(new Runnable() { // from class: com.one.cucumber.widget.-$$Lambda$CircleTabLayout$j4ASWvkeqcBKdLCV6iM_u2GBxoY
            @Override // java.lang.Runnable
            public final void run() {
                CircleTabLayout.this.m35588a();
            }
        });
    }

    /* renamed from: a */
    public void m35585a(int i, float f) {
        this.f36985d = (int) ((i + f) * this.f36982a);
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
        if (this.f36984c != null) {
            canvas.save();
            canvas.translate(this.f36986e + this.f36985d, this.f36987f);
            canvas.drawBitmap(this.f36984c, 0.0f, 0.0f, (Paint) null);
            canvas.restore();
            super.dispatchDraw(canvas);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m35588a() {
        LinearLayout tabStrip = getTabStrip();
        if (tabStrip != null) {
            for (int i = 0; i < tabStrip.getChildCount(); i++) {
                LinearLayout linearLayout = (LinearLayout) tabStrip.getChildAt(i);
                linearLayout.setLayoutParams(new LinearLayout.LayoutParams((int) (this.f36983b / (this.f36988i + this.f36989j)), -2));
                linearLayout.setClipChildren(false);
                linearLayout.setClipToPadding(false);
                linearLayout.setPadding(0, 30, 0, 30);
            }
            m35584a(tabStrip, this.f36983b);
        }
    }

    /* renamed from: a */
    private void m35584a(LinearLayout linearLayout, int i) {
        if (this.f36984c != null) {
            this.f36982a = (int) (i / (this.f36988i + this.f36989j));
            View childAt = linearLayout.getChildAt(0);
            if (childAt != null) {
                this.f36986e = (childAt.getLeft() + (this.f36982a / 2)) - (this.f36984c.getWidth() / 2);
                this.f36987f = (getBottom() - getTop()) - this.f36984c.getHeight();
            }
        }
    }

    @Override // android.support.design.widget.TabLayout
    public void setupWithViewPager(ViewPager viewPager) {
        super.setupWithViewPager(viewPager);
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.one.cucumber.widget.CircleTabLayout.1
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
                CircleTabLayout.this.m35585a(i, f);
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                CircleTabLayout.this.m35586a(i);
                CircleTabLayout.this.f36994o = i;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m35586a(int i) {
        for (int i2 = 0; i2 < this.f36995q.size(); i2++) {
            this.f36995q.get(i2).setTextColor(getResources().getColor(C8607R.color.desc));
        }
        if (this.f36995q.size() > i) {
            this.f36995q.get(i).setTextColor(getResources().getColor(C8607R.color.title));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        for (int i5 = 0; i5 < getTabCount(); i5++) {
            TabLayout.Tab tabAt = getTabAt(i5);
            if (tabAt != null) {
                tabAt.setCustomView(m35581b(i5));
                if (tabAt.getCustomView() != null) {
                    ((View) tabAt.getCustomView().getParent()).setTag(Integer.valueOf(i5));
                }
            }
        }
        m35586a(0);
    }

    /* renamed from: b */
    private View m35581b(int i) {
        View inflate = LayoutInflater.from(getContext()).inflate(C8607R.C8611layout.layout_tab_item, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(C8607R.C8610id.tv_tab_title);
        this.f36995q.add(textView);
        textView.setText(this.f36992m[i]);
        return inflate;
    }

    public void setData(String[] strArr) {
        this.f36992m = strArr;
    }
}
