package com.kwad.components.ad.interstitial.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.kwad.sdk.R;

/* loaded from: classes6.dex */
public class ViewPagerIndicator extends View {

    /* renamed from: a  reason: collision with root package name */
    private int f1785a;

    /* renamed from: b  reason: collision with root package name */
    private int f1786b;
    private final Context c;
    private int d;
    private int e;
    private float f;
    private float g;
    private Paint h;
    private float i;
    private float j;
    private float k;
    private int l;
    private Paint m;
    private float n;
    private boolean o;
    private a p;

    /* loaded from: classes6.dex */
    public interface a {
        void a();
    }

    public ViewPagerIndicator(Context context) {
        this(context, null);
    }

    public ViewPagerIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ViewPagerIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = context;
        setWillNotDraw(false);
        a(context, attributeSet, i);
        a();
    }

    private void a() {
        Paint paint = new Paint(1);
        this.h = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.h.setStrokeWidth(1.0f);
        this.h.setColor(this.f1786b);
        Paint paint2 = new Paint(1);
        this.m = paint2;
        paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        this.m.setStrokeWidth(1.0f);
        this.m.setColor(this.f1785a);
    }

    private void a(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ksad_ViewPagerIndicator, i, 0);
        this.g = obtainStyledAttributes.getDimension(R.styleable.ksad_ViewPagerIndicator_ksad_dot_distance, com.kwad.sdk.b.kwai.a.a(this.c, 5.0f));
        this.i = obtainStyledAttributes.getDimension(R.styleable.ksad_ViewPagerIndicator_ksad_dot_height, com.kwad.sdk.b.kwai.a.a(this.c, 6.0f));
        this.j = obtainStyledAttributes.getDimension(R.styleable.ksad_ViewPagerIndicator_ksad_dot_selected_width, com.kwad.sdk.b.kwai.a.a(this.c, 50.0f));
        this.k = obtainStyledAttributes.getDimension(R.styleable.ksad_ViewPagerIndicator_ksad_dot_unselected_width, com.kwad.sdk.b.kwai.a.a(this.c, 6.0f));
        this.f1786b = obtainStyledAttributes.getColor(R.styleable.ksad_ViewPagerIndicator_ksad_default_color, getResources().getColor(R.color.ksad_88_white));
        this.f1785a = obtainStyledAttributes.getColor(R.styleable.ksad_ViewPagerIndicator_ksad_height_color, getResources().getColor(R.color.ksad_white));
        obtainStyledAttributes.recycle();
    }

    private void a(Canvas canvas) {
        float f;
        Paint paint;
        int i;
        RectF rectF = new RectF();
        for (int i2 = 0; i2 < this.d; i2++) {
            int i3 = this.e;
            if (i2 < i3) {
                f = i2 * (this.g + this.k);
            } else {
                if (i2 == i3) {
                    rectF.left = i2 * (this.g + this.k);
                    float f2 = rectF.left;
                    float f3 = this.k;
                    rectF.right = f2 + f3 + ((this.j - f3) * (1.0f - this.f));
                    if (this.o) {
                        this.h.setColor(this.f1785a);
                        paint = this.h;
                        i = (int) (((1.0f - this.f) * 127.0f) + 127.0f);
                        paint.setAlpha(i);
                    }
                    this.h.setColor(this.f1786b);
                } else if (i2 == i3 + 1) {
                    float f4 = this.g;
                    float f5 = this.k;
                    rectF.left = ((i2 - 1) * (f4 + f5)) + f5 + ((this.j - f5) * (1.0f - this.f)) + f4;
                    float f6 = rectF.left;
                    float f7 = this.f;
                    float f8 = this.j;
                    float f9 = this.k;
                    rectF.right = f6 + (f7 * (f8 - f9)) + f9;
                    if (this.o) {
                        this.h.setColor(this.f1785a);
                        paint = this.h;
                        i = (int) (255.0f - ((1.0f - this.f) * 127.0f));
                        paint.setAlpha(i);
                    }
                    this.h.setColor(this.f1786b);
                } else {
                    float f10 = this.g;
                    f = ((i2 - 1) * (this.k + f10)) + f10 + this.j;
                }
                rectF.top = 0.0f;
                rectF.bottom = rectF.top + this.i;
                float f11 = this.i;
                canvas.drawRoundRect(rectF, f11 / 2.0f, f11 / 2.0f, this.h);
            }
            rectF.left = f;
            rectF.right = rectF.left + this.k;
            this.h.setColor(this.f1786b);
            rectF.top = 0.0f;
            rectF.bottom = rectF.top + this.i;
            float f112 = this.i;
            canvas.drawRoundRect(rectF, f112 / 2.0f, f112 / 2.0f, this.h);
        }
    }

    private void b() {
        if (this.l <= 0) {
            setVisibility(8);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.k, this.j);
        ofFloat.setDuration(this.l * 1000);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.interstitial.widget.ViewPagerIndicator.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ViewPagerIndicator.this.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ViewPagerIndicator.this.invalidate();
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.interstitial.widget.ViewPagerIndicator.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                ViewPagerIndicator.this.o = true;
                if (ViewPagerIndicator.this.p != null) {
                    ViewPagerIndicator.this.p.a();
                }
            }
        });
        ofFloat.start();
    }

    private void b(Canvas canvas) {
        if (this.o || this.e != 0) {
            return;
        }
        RectF rectF = new RectF(0.0f, 0.0f, this.n, this.i);
        float f = this.i;
        canvas.drawRoundRect(rectF, f / 2.0f, f / 2.0f, this.m);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        a(canvas);
        b(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 != 1073741824) {
            size2 = mode2 == Integer.MIN_VALUE ? (int) this.i : 0;
        }
        if (mode != 1073741824) {
            if (mode == Integer.MIN_VALUE) {
                int i3 = this.d;
                size = i3 > 1 ? (int) (this.j + ((i3 - 1) * (this.g + this.k))) : (int) this.j;
            } else {
                size = 0;
            }
        }
        setMeasuredDimension(size, size2);
    }

    public void setFirstAdShowTime(int i) {
        this.l = i;
    }

    public void setPlayProgressListener(a aVar) {
        this.p = aVar;
    }

    public void setViewPager(ViewPager viewPager) {
        PagerAdapter adapter = viewPager.getAdapter();
        if (adapter == null) {
            return;
        }
        int count = adapter.getCount();
        this.d = count;
        if (count <= 1) {
            return;
        }
        this.o = false;
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.kwad.components.ad.interstitial.widget.ViewPagerIndicator.3
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                ViewPagerIndicator.this.e = i;
                ViewPagerIndicator.this.f = f;
                ViewPagerIndicator.this.invalidate();
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                ViewPagerIndicator.this.e = i;
                ViewPagerIndicator.this.f = 0.0f;
                ViewPagerIndicator.this.invalidate();
            }
        });
        b();
    }
}
