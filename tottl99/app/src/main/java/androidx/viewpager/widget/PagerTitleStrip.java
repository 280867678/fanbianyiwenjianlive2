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
import androidx.core.widget.C0496i;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import java.util.Locale;

@ViewPager.AbstractC0806e
/* loaded from: classes.dex */
public class PagerTitleStrip extends ViewGroup {

    /* renamed from: a */
    private static final int[] f4040a = {16842804, 16842901, 16842904, 16842927};

    /* renamed from: b */
    private static final int[] f4041b = {16843660};

    /* renamed from: c */
    ViewPager f4042c;

    /* renamed from: d */
    TextView f4043d;

    /* renamed from: e */
    TextView f4044e;

    /* renamed from: f */
    TextView f4045f;

    /* renamed from: g */
    private int f4046g;

    /* renamed from: h */
    float f4047h;

    /* renamed from: i */
    private int f4048i;

    /* renamed from: j */
    private int f4049j;

    /* renamed from: k */
    private boolean f4050k;

    /* renamed from: l */
    private boolean f4051l;

    /* renamed from: m */
    private final C0800a f4052m;

    /* renamed from: n */
    private WeakReference<AbstractC0817a> f4053n;

    /* renamed from: o */
    private int f4054o;

    /* renamed from: p */
    int f4055p;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.viewpager.widget.PagerTitleStrip$a */
    /* loaded from: classes.dex */
    public class C0800a extends DataSetObserver implements ViewPager.AbstractC0811j, ViewPager.AbstractC0810i {

        /* renamed from: a */
        private int f4056a;

        C0800a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: a */
        public void mo4844a(int i, float f, int i2) {
            if (f > 0.5f) {
                i++;
            }
            PagerTitleStrip.this.mo4816d(i, f, false);
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0810i
        /* renamed from: b */
        public void mo4845b(ViewPager viewPager, AbstractC0817a abstractC0817a, AbstractC0817a abstractC0817a2) {
            PagerTitleStrip.this.mo4833b(abstractC0817a, abstractC0817a2);
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: c */
        public void mo4846c(int i) {
            this.f4056a = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: d */
        public void mo4847d(int i) {
            if (this.f4056a == 0) {
                PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
                pagerTitleStrip.mo4834c(pagerTitleStrip.f4042c.getCurrentItem(), PagerTitleStrip.this.f4042c.getAdapter());
                PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
                float f = pagerTitleStrip2.f4047h;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                pagerTitleStrip2.mo4816d(pagerTitleStrip2.f4042c.getCurrentItem(), f, true);
            }
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
            pagerTitleStrip.mo4834c(pagerTitleStrip.f4042c.getCurrentItem(), PagerTitleStrip.this.f4042c.getAdapter());
            PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
            float f = pagerTitleStrip2.f4047h;
            if (f < 0.0f) {
                f = 0.0f;
            }
            pagerTitleStrip2.mo4816d(pagerTitleStrip2.f4042c.getCurrentItem(), f, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.viewpager.widget.PagerTitleStrip$b */
    /* loaded from: classes.dex */
    public static class C0801b extends SingleLineTransformationMethod {

        /* renamed from: a */
        private Locale f4058a;

        C0801b(Context context) {
            this.f4058a = context.getResources().getConfiguration().locale;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            if (transformation != null) {
                return transformation.toString().toUpperCase(this.f4058a);
            }
            return null;
        }
    }

    public PagerTitleStrip(Context context) {
        this(context, null);
    }

    public PagerTitleStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4046g = -1;
        this.f4047h = -1.0f;
        this.f4052m = new C0800a();
        TextView textView = new TextView(context);
        this.f4043d = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.f4044e = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.f4045f = textView3;
        addView(textView3);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f4040a);
        boolean z = false;
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            C0496i.m2708q(this.f4043d, resourceId);
            C0496i.m2708q(this.f4044e, resourceId);
            C0496i.m2708q(this.f4045f, resourceId);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            mo4832a(0, dimensionPixelSize);
        }
        if (obtainStyledAttributes.hasValue(2)) {
            int color = obtainStyledAttributes.getColor(2, 0);
            this.f4043d.setTextColor(color);
            this.f4044e.setTextColor(color);
            this.f4045f.setTextColor(color);
        }
        this.f4049j = obtainStyledAttributes.getInteger(3, 80);
        obtainStyledAttributes.recycle();
        this.f4055p = this.f4044e.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        this.f4043d.setEllipsize(TextUtils.TruncateAt.END);
        this.f4044e.setEllipsize(TextUtils.TruncateAt.END);
        this.f4045f.setEllipsize(TextUtils.TruncateAt.END);
        if (resourceId != 0) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, f4041b);
            z = obtainStyledAttributes2.getBoolean(0, false);
            obtainStyledAttributes2.recycle();
        }
        TextView textView4 = this.f4043d;
        if (z) {
            setSingleLineAllCaps(textView4);
            setSingleLineAllCaps(this.f4044e);
            setSingleLineAllCaps(this.f4045f);
        } else {
            textView4.setSingleLine();
            this.f4044e.setSingleLine();
            this.f4045f.setSingleLine();
        }
        this.f4048i = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }

    private static void setSingleLineAllCaps(TextView textView) {
        textView.setTransformationMethod(new C0801b(textView.getContext()));
    }

    /* renamed from: a */
    public void mo4832a(int i, float f) {
        this.f4043d.setTextSize(i, f);
        this.f4044e.setTextSize(i, f);
        this.f4045f.setTextSize(i, f);
    }

    /* renamed from: b */
    void mo4833b(AbstractC0817a abstractC0817a, AbstractC0817a abstractC0817a2) {
        if (abstractC0817a != null) {
            abstractC0817a.mo4941u(this.f4052m);
            this.f4053n = null;
        }
        if (abstractC0817a2 != null) {
            abstractC0817a2.mo4937m(this.f4052m);
            this.f4053n = new WeakReference<>(abstractC0817a2);
        }
        ViewPager viewPager = this.f4042c;
        if (viewPager != null) {
            this.f4046g = -1;
            this.f4047h = -1.0f;
            mo4834c(viewPager.getCurrentItem(), abstractC0817a2);
            requestLayout();
        }
    }

    /* renamed from: c */
    void mo4834c(int i, AbstractC0817a abstractC0817a) {
        int mo4931e = abstractC0817a != null ? abstractC0817a.mo4931e() : 0;
        this.f4050k = true;
        CharSequence charSequence = null;
        this.f4043d.setText((i < 1 || abstractC0817a == null) ? null : abstractC0817a.mo4933g(i - 1));
        this.f4044e.setText((abstractC0817a == null || i >= mo4931e) ? null : abstractC0817a.mo4933g(i));
        int i2 = i + 1;
        if (i2 < mo4931e && abstractC0817a != null) {
            charSequence = abstractC0817a.mo4933g(i2);
        }
        this.f4045f.setText(charSequence);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        this.f4043d.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f4044e.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f4045f.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f4046g = i;
        if (!this.f4051l) {
            mo4816d(i, this.f4047h, false);
        }
        this.f4050k = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo4816d(int i, float f, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (i != this.f4046g) {
            mo4834c(i, this.f4042c.getAdapter());
        } else if (!z && f == this.f4047h) {
            return;
        }
        this.f4051l = true;
        int measuredWidth = this.f4043d.getMeasuredWidth();
        int measuredWidth2 = this.f4044e.getMeasuredWidth();
        int measuredWidth3 = this.f4045f.getMeasuredWidth();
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
        int baseline = this.f4043d.getBaseline();
        int baseline2 = this.f4044e.getBaseline();
        int baseline3 = this.f4045f.getBaseline();
        int max = Math.max(Math.max(baseline, baseline2), baseline3);
        int i11 = max - baseline;
        int i12 = max - baseline2;
        int i13 = max - baseline3;
        int max2 = Math.max(Math.max(this.f4043d.getMeasuredHeight() + i11, this.f4044e.getMeasuredHeight() + i12), this.f4045f.getMeasuredHeight() + i13);
        int i14 = this.f4049j & 112;
        if (i14 == 16) {
            i2 = (((height - paddingTop) - paddingBottom) - max2) / 2;
        } else if (i14 != 80) {
            i3 = i11 + paddingTop;
            i4 = i12 + paddingTop;
            i5 = paddingTop + i13;
            TextView textView = this.f4044e;
            textView.layout(i9, i4, i10, textView.getMeasuredHeight() + i4);
            int min = Math.min(paddingLeft, (i9 - this.f4048i) - measuredWidth);
            TextView textView2 = this.f4043d;
            textView2.layout(min, i3, measuredWidth + min, textView2.getMeasuredHeight() + i3);
            int max3 = Math.max((width - paddingRight) - measuredWidth3, i10 + this.f4048i);
            TextView textView3 = this.f4045f;
            textView3.layout(max3, i5, max3 + measuredWidth3, textView3.getMeasuredHeight() + i5);
            this.f4047h = f;
            this.f4051l = false;
        } else {
            i2 = (height - paddingBottom) - max2;
        }
        i3 = i11 + i2;
        i4 = i12 + i2;
        i5 = i2 + i13;
        TextView textView4 = this.f4044e;
        textView4.layout(i9, i4, i10, textView4.getMeasuredHeight() + i4);
        int min2 = Math.min(paddingLeft, (i9 - this.f4048i) - measuredWidth);
        TextView textView22 = this.f4043d;
        textView22.layout(min2, i3, measuredWidth + min2, textView22.getMeasuredHeight() + i3);
        int max32 = Math.max((width - paddingRight) - measuredWidth3, i10 + this.f4048i);
        TextView textView32 = this.f4045f;
        textView32.layout(max32, i5, max32 + measuredWidth3, textView32.getMeasuredHeight() + i5);
        this.f4047h = f;
        this.f4051l = false;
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
        return this.f4048i;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof ViewPager) {
            ViewPager viewPager = (ViewPager) parent;
            AbstractC0817a adapter = viewPager.getAdapter();
            viewPager.mo4859Q(this.f4052m);
            viewPager.mo4865b(this.f4052m);
            this.f4042c = viewPager;
            WeakReference<AbstractC0817a> weakReference = this.f4053n;
            mo4833b(weakReference != null ? weakReference.get() : null, adapter);
            return;
        }
        throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f4042c;
        if (viewPager != null) {
            mo4833b(viewPager.getAdapter(), null);
            this.f4042c.mo4859Q(null);
            this.f4042c.mo4854I(this.f4052m);
            this.f4042c = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f4042c != null) {
            float f = this.f4047h;
            if (f < 0.0f) {
                f = 0.0f;
            }
            mo4816d(this.f4046g, f, true);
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
            this.f4043d.measure(childMeasureSpec2, childMeasureSpec);
            this.f4044e.measure(childMeasureSpec2, childMeasureSpec);
            this.f4045f.measure(childMeasureSpec2, childMeasureSpec);
            if (View.MeasureSpec.getMode(i2) == 1073741824) {
                max = View.MeasureSpec.getSize(i2);
            } else {
                max = Math.max(getMinHeight(), this.f4044e.getMeasuredHeight() + paddingTop);
            }
            setMeasuredDimension(size, View.resolveSizeAndState(max, i2, this.f4044e.getMeasuredState() << 16));
            return;
        }
        throw new IllegalStateException("Must measure with an exact width");
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f4050k) {
            super.requestLayout();
        }
    }

    public void setGravity(int i) {
        this.f4049j = i;
        requestLayout();
    }

    public void setNonPrimaryAlpha(float f) {
        int i = ((int) (f * 255.0f)) & 255;
        this.f4054o = i;
        int i2 = (i << 24) | (this.f4055p & 16777215);
        this.f4043d.setTextColor(i2);
        this.f4045f.setTextColor(i2);
    }

    public void setTextColor(int i) {
        this.f4055p = i;
        this.f4044e.setTextColor(i);
        int i2 = (this.f4054o << 24) | (this.f4055p & 16777215);
        this.f4043d.setTextColor(i2);
        this.f4045f.setTextColor(i2);
    }

    public void setTextSpacing(int i) {
        this.f4048i = i;
        requestLayout();
    }
}
