package androidx.viewpager.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.SingleLineTransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.core.widget.C0507i;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import java.util.Locale;

@ViewPager.AbstractC0823e
/* loaded from: classes.dex */
public class PagerTitleStrip extends ViewGroup {

    /* renamed from: a */
    private static final int[] f4046a = {16842804, 16842901, 16842904, 16842927};

    /* renamed from: b */
    private static final int[] f4047b = {16843660};

    /* renamed from: c */
    ViewPager f4048c;

    /* renamed from: d */
    TextView f4049d;

    /* renamed from: e */
    TextView f4050e;

    /* renamed from: f */
    TextView f4051f;

    /* renamed from: g */
    private int f4052g;

    /* renamed from: h */
    float f4053h;

    /* renamed from: i */
    private int f4054i;

    /* renamed from: j */
    private int f4055j;

    /* renamed from: k */
    private boolean f4056k;

    /* renamed from: l */
    private boolean f4057l;

    /* renamed from: m */
    private final C0817a f4058m;

    /* renamed from: n */
    private WeakReference<AbstractC0834a> f4059n;

    /* renamed from: o */
    private int f4060o;

    /* renamed from: p */
    int f4061p;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.viewpager.widget.PagerTitleStrip$a */
    /* loaded from: classes.dex */
    public class C0817a extends DataSetObserver implements ViewPager.AbstractC0828j, ViewPager.AbstractC0827i {

        /* renamed from: a */
        private int f4062a;

        C0817a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: a */
        public void mo4875a(int i, float f, int i2) {
            if (f > 0.5f) {
                i++;
            }
            PagerTitleStrip.this.mo22892d(i, f, false);
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0827i
        /* renamed from: b */
        public void mo8885b(ViewPager viewPager, AbstractC0834a abstractC0834a, AbstractC0834a abstractC0834a2) {
            PagerTitleStrip.this.m22894b(abstractC0834a, abstractC0834a2);
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: c */
        public void mo4874c(int i) {
            this.f4062a = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: d */
        public void mo4873d(int i) {
            if (this.f4062a == 0) {
                PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
                pagerTitleStrip.m22893c(pagerTitleStrip.f4048c.getCurrentItem(), PagerTitleStrip.this.f4048c.getAdapter());
                PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
                float f = pagerTitleStrip2.f4053h;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                pagerTitleStrip2.mo22892d(pagerTitleStrip2.f4048c.getCurrentItem(), f, true);
            }
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
            pagerTitleStrip.m22893c(pagerTitleStrip.f4048c.getCurrentItem(), PagerTitleStrip.this.f4048c.getAdapter());
            PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
            float f = pagerTitleStrip2.f4053h;
            if (f < 0.0f) {
                f = 0.0f;
            }
            pagerTitleStrip2.mo22892d(pagerTitleStrip2.f4048c.getCurrentItem(), f, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.viewpager.widget.PagerTitleStrip$b */
    /* loaded from: classes.dex */
    public static class C0818b extends SingleLineTransformationMethod {

        /* renamed from: a */
        private Locale f4064a;

        C0818b(Context context) {
            this.f4064a = context.getResources().getConfiguration().locale;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            if (transformation != null) {
                return transformation.toString().toUpperCase(this.f4064a);
            }
            return null;
        }
    }

    public PagerTitleStrip(Context context) {
        this(context, null);
    }

    public PagerTitleStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4052g = -1;
        this.f4053h = -1.0f;
        this.f4058m = new C0817a();
        TextView textView = new TextView(context);
        this.f4049d = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.f4050e = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.f4051f = textView3;
        addView(textView3);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f4046a);
        boolean z = false;
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            C0507i.m24422q(this.f4049d, resourceId);
            C0507i.m24422q(this.f4050e, resourceId);
            C0507i.m24422q(this.f4051f, resourceId);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            m22895a(0, dimensionPixelSize);
        }
        if (obtainStyledAttributes.hasValue(2)) {
            int color = obtainStyledAttributes.getColor(2, 0);
            this.f4049d.setTextColor(color);
            this.f4050e.setTextColor(color);
            this.f4051f.setTextColor(color);
        }
        this.f4055j = obtainStyledAttributes.getInteger(3, 80);
        obtainStyledAttributes.recycle();
        this.f4061p = this.f4050e.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        this.f4049d.setEllipsize(TextUtils.TruncateAt.END);
        this.f4050e.setEllipsize(TextUtils.TruncateAt.END);
        this.f4051f.setEllipsize(TextUtils.TruncateAt.END);
        if (resourceId != 0) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, f4047b);
            z = obtainStyledAttributes2.getBoolean(0, false);
            obtainStyledAttributes2.recycle();
        }
        TextView textView4 = this.f4049d;
        if (z) {
            setSingleLineAllCaps(textView4);
            setSingleLineAllCaps(this.f4050e);
            setSingleLineAllCaps(this.f4051f);
        } else {
            textView4.setSingleLine();
            this.f4050e.setSingleLine();
            this.f4051f.setSingleLine();
        }
        this.f4054i = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }

    private static void setSingleLineAllCaps(TextView textView) {
        textView.setTransformationMethod(new C0818b(textView.getContext()));
    }

    /* renamed from: a */
    public void m22895a(int i, float f) {
        this.f4049d.setTextSize(i, f);
        this.f4050e.setTextSize(i, f);
        this.f4051f.setTextSize(i, f);
    }

    /* renamed from: b */
    void m22894b(AbstractC0834a abstractC0834a, AbstractC0834a abstractC0834a2) {
        if (abstractC0834a != null) {
            abstractC0834a.m22827u(this.f4058m);
            this.f4059n = null;
        }
        if (abstractC0834a2 != null) {
            abstractC0834a2.m22835m(this.f4058m);
            this.f4059n = new WeakReference<>(abstractC0834a2);
        }
        ViewPager viewPager = this.f4048c;
        if (viewPager != null) {
            this.f4052g = -1;
            this.f4053h = -1.0f;
            m22893c(viewPager.getCurrentItem(), abstractC0834a2);
            requestLayout();
        }
    }

    /* renamed from: c */
    void m22893c(int i, AbstractC0834a abstractC0834a) {
        int mo4847e = abstractC0834a != null ? abstractC0834a.mo4847e() : 0;
        this.f4056k = true;
        CharSequence charSequence = null;
        this.f4049d.setText((i < 1 || abstractC0834a == null) ? null : abstractC0834a.mo5362g(i - 1));
        this.f4050e.setText((abstractC0834a == null || i >= mo4847e) ? null : abstractC0834a.mo5362g(i));
        int i2 = i + 1;
        if (i2 < mo4847e && abstractC0834a != null) {
            charSequence = abstractC0834a.mo5362g(i2);
        }
        this.f4051f.setText(charSequence);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        this.f4049d.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f4050e.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f4051f.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f4052g = i;
        if (!this.f4057l) {
            mo22892d(i, this.f4053h, false);
        }
        this.f4056k = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo22892d(int i, float f, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (i != this.f4052g) {
            m22893c(i, this.f4048c.getAdapter());
        } else if (!z && f == this.f4053h) {
            return;
        }
        this.f4057l = true;
        int measuredWidth = this.f4049d.getMeasuredWidth();
        int measuredWidth2 = this.f4050e.getMeasuredWidth();
        int measuredWidth3 = this.f4051f.getMeasuredWidth();
        int i6 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i7 = paddingRight + i6;
        int i8 = (width - (paddingLeft + i6)) - i7;
        float f2 = 0.5f + f;
        if (f2 > 1.0f) {
            f2 -= 1.0f;
        }
        int i9 = ((width - i7) - ((int) (i8 * f2))) - i6;
        int i10 = measuredWidth2 + i9;
        int baseline = this.f4049d.getBaseline();
        int baseline2 = this.f4050e.getBaseline();
        int baseline3 = this.f4051f.getBaseline();
        int max = Math.max(Math.max(baseline, baseline2), baseline3);
        int i11 = max - baseline;
        int i12 = max - baseline2;
        int i13 = max - baseline3;
        int max2 = Math.max(Math.max(this.f4049d.getMeasuredHeight() + i11, this.f4050e.getMeasuredHeight() + i12), this.f4051f.getMeasuredHeight() + i13);
        int i14 = this.f4055j & 112;
        if (i14 == 16) {
            i2 = (((height - paddingTop) - paddingBottom) - max2) / 2;
        } else if (i14 != 80) {
            i3 = i11 + paddingTop;
            i4 = i12 + paddingTop;
            i5 = paddingTop + i13;
            TextView textView = this.f4050e;
            textView.layout(i9, i4, i10, textView.getMeasuredHeight() + i4);
            int min = Math.min(paddingLeft, (i9 - this.f4054i) - measuredWidth);
            TextView textView2 = this.f4049d;
            textView2.layout(min, i3, measuredWidth + min, textView2.getMeasuredHeight() + i3);
            int max3 = Math.max((width - paddingRight) - measuredWidth3, i10 + this.f4054i);
            TextView textView3 = this.f4051f;
            textView3.layout(max3, i5, max3 + measuredWidth3, textView3.getMeasuredHeight() + i5);
            this.f4053h = f;
            this.f4057l = false;
        } else {
            i2 = (height - paddingBottom) - max2;
        }
        i3 = i11 + i2;
        i4 = i12 + i2;
        i5 = i2 + i13;
        TextView textView4 = this.f4050e;
        textView4.layout(i9, i4, i10, textView4.getMeasuredHeight() + i4);
        int min2 = Math.min(paddingLeft, (i9 - this.f4054i) - measuredWidth);
        TextView textView22 = this.f4049d;
        textView22.layout(min2, i3, measuredWidth + min2, textView22.getMeasuredHeight() + i3);
        int max32 = Math.max((width - paddingRight) - measuredWidth3, i10 + this.f4054i);
        TextView textView32 = this.f4051f;
        textView32.layout(max32, i5, max32 + measuredWidth3, textView32.getMeasuredHeight() + i5);
        this.f4053h = f;
        this.f4057l = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int getTextSpacing() {
        return this.f4054i;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof ViewPager) {
            ViewPager viewPager = (ViewPager) parent;
            AbstractC0834a adapter = viewPager.getAdapter();
            viewPager.m22876Q(this.f4058m);
            viewPager.m22872b(this.f4058m);
            this.f4048c = viewPager;
            WeakReference<AbstractC0834a> weakReference = this.f4059n;
            m22894b(weakReference != null ? weakReference.get() : null, adapter);
            return;
        }
        throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f4048c;
        if (viewPager != null) {
            m22894b(viewPager.getAdapter(), null);
            this.f4048c.m22876Q(null);
            this.f4048c.m22883I(this.f4058m);
            this.f4048c = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f4048c != null) {
            float f = this.f4053h;
            if (f < 0.0f) {
                f = 0.0f;
            }
            mo22892d(this.f4052g, f, true);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int max;
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingTop, -2);
            int size = View.MeasureSpec.getSize(i);
            int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i, (int) (size * 0.2f), -2);
            this.f4049d.measure(childMeasureSpec2, childMeasureSpec);
            this.f4050e.measure(childMeasureSpec2, childMeasureSpec);
            this.f4051f.measure(childMeasureSpec2, childMeasureSpec);
            if (View.MeasureSpec.getMode(i2) == 1073741824) {
                max = View.MeasureSpec.getSize(i2);
            } else {
                max = Math.max(getMinHeight(), this.f4050e.getMeasuredHeight() + paddingTop);
            }
            setMeasuredDimension(size, View.resolveSizeAndState(max, i2, this.f4050e.getMeasuredState() << 16));
            return;
        }
        throw new IllegalStateException("Must measure with an exact width");
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f4056k) {
            super.requestLayout();
        }
    }

    public void setGravity(int i) {
        this.f4055j = i;
        requestLayout();
    }

    public void setNonPrimaryAlpha(float f) {
        int i = ((int) (f * 255.0f)) & 255;
        this.f4060o = i;
        int i2 = (i << 24) | (this.f4061p & 16777215);
        this.f4049d.setTextColor(i2);
        this.f4051f.setTextColor(i2);
    }

    public void setTextColor(int i) {
        this.f4061p = i;
        this.f4050e.setTextColor(i);
        int i2 = (this.f4060o << 24) | (this.f4061p & 16777215);
        this.f4049d.setTextColor(i2);
        this.f4051f.setTextColor(i2);
    }

    public void setTextSpacing(int i) {
        this.f4054i = i;
        requestLayout();
    }
}
