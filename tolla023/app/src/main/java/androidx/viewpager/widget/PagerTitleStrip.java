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

@ViewPager.AbstractC0830e
/* loaded from: classes.dex */
public class PagerTitleStrip extends ViewGroup {

    /* renamed from: a */
    private static final int[] f4091a = {16842804, 16842901, 16842904, 16842927};

    /* renamed from: b */
    private static final int[] f4092b = {16843660};

    /* renamed from: c */
    ViewPager f4093c;

    /* renamed from: d */
    TextView f4094d;

    /* renamed from: e */
    TextView f4095e;

    /* renamed from: f */
    TextView f4096f;

    /* renamed from: g */
    private int f4097g;

    /* renamed from: h */
    float f4098h;

    /* renamed from: i */
    private int f4099i;

    /* renamed from: j */
    private int f4100j;

    /* renamed from: k */
    private boolean f4101k;

    /* renamed from: l */
    private boolean f4102l;

    /* renamed from: m */
    private final C0824a f4103m;

    /* renamed from: n */
    private WeakReference<AbstractC0842a> f4104n;

    /* renamed from: o */
    private int f4105o;

    /* renamed from: p */
    int f4106p;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.viewpager.widget.PagerTitleStrip$a */
    /* loaded from: classes.dex */
    public class C0824a extends DataSetObserver implements ViewPager.AbstractC0835j, ViewPager.AbstractC0834i {

        /* renamed from: a */
        private int f4107a;

        C0824a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0834i
        /* renamed from: a */
        public void mo9796a(ViewPager viewPager, AbstractC0842a abstractC0842a, AbstractC0842a abstractC0842a2) {
            PagerTitleStrip.this.m23897b(abstractC0842a, abstractC0842a2);
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: b */
        public void mo5002b(int i, float f, int i2) {
            if (f > 0.5f) {
                i++;
            }
            PagerTitleStrip.this.mo23895d(i, f, false);
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: c */
        public void mo5001c(int i) {
            this.f4107a = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: d */
        public void mo5000d(int i) {
            if (this.f4107a == 0) {
                PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
                pagerTitleStrip.m23896c(pagerTitleStrip.f4093c.getCurrentItem(), PagerTitleStrip.this.f4093c.getAdapter());
                PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
                float f = pagerTitleStrip2.f4098h;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                pagerTitleStrip2.mo23895d(pagerTitleStrip2.f4093c.getCurrentItem(), f, true);
            }
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
            pagerTitleStrip.m23896c(pagerTitleStrip.f4093c.getCurrentItem(), PagerTitleStrip.this.f4093c.getAdapter());
            PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
            float f = pagerTitleStrip2.f4098h;
            if (f < 0.0f) {
                f = 0.0f;
            }
            pagerTitleStrip2.mo23895d(pagerTitleStrip2.f4093c.getCurrentItem(), f, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.viewpager.widget.PagerTitleStrip$b */
    /* loaded from: classes.dex */
    public static class C0825b extends SingleLineTransformationMethod {

        /* renamed from: a */
        private Locale f4109a;

        C0825b(Context context) {
            this.f4109a = context.getResources().getConfiguration().locale;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            if (transformation != null) {
                return transformation.toString().toUpperCase(this.f4109a);
            }
            return null;
        }
    }

    public PagerTitleStrip(Context context) {
        this(context, null);
    }

    public PagerTitleStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4097g = -1;
        this.f4098h = -1.0f;
        this.f4103m = new C0824a();
        TextView textView = new TextView(context);
        this.f4094d = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.f4095e = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.f4096f = textView3;
        addView(textView3);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f4091a);
        boolean z = false;
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            C0507i.m25457q(this.f4094d, resourceId);
            C0507i.m25457q(this.f4095e, resourceId);
            C0507i.m25457q(this.f4096f, resourceId);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            m23898a(0, dimensionPixelSize);
        }
        if (obtainStyledAttributes.hasValue(2)) {
            int color = obtainStyledAttributes.getColor(2, 0);
            this.f4094d.setTextColor(color);
            this.f4095e.setTextColor(color);
            this.f4096f.setTextColor(color);
        }
        this.f4100j = obtainStyledAttributes.getInteger(3, 80);
        obtainStyledAttributes.recycle();
        this.f4106p = this.f4095e.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        this.f4094d.setEllipsize(TextUtils.TruncateAt.END);
        this.f4095e.setEllipsize(TextUtils.TruncateAt.END);
        this.f4096f.setEllipsize(TextUtils.TruncateAt.END);
        if (resourceId != 0) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, f4092b);
            z = obtainStyledAttributes2.getBoolean(0, false);
            obtainStyledAttributes2.recycle();
        }
        TextView textView4 = this.f4094d;
        if (z) {
            setSingleLineAllCaps(textView4);
            setSingleLineAllCaps(this.f4095e);
            setSingleLineAllCaps(this.f4096f);
        } else {
            textView4.setSingleLine();
            this.f4095e.setSingleLine();
            this.f4096f.setSingleLine();
        }
        this.f4099i = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }

    private static void setSingleLineAllCaps(TextView textView) {
        textView.setTransformationMethod(new C0825b(textView.getContext()));
    }

    /* renamed from: a */
    public void m23898a(int i, float f) {
        this.f4094d.setTextSize(i, f);
        this.f4095e.setTextSize(i, f);
        this.f4096f.setTextSize(i, f);
    }

    /* renamed from: b */
    void m23897b(AbstractC0842a abstractC0842a, AbstractC0842a abstractC0842a2) {
        if (abstractC0842a != null) {
            abstractC0842a.m23872u(this.f4103m);
            this.f4104n = null;
        }
        if (abstractC0842a2 != null) {
            abstractC0842a2.m23880m(this.f4103m);
            this.f4104n = new WeakReference<>(abstractC0842a2);
        }
        ViewPager viewPager = this.f4093c;
        if (viewPager != null) {
            this.f4097g = -1;
            this.f4098h = -1.0f;
            m23896c(viewPager.getCurrentItem(), abstractC0842a2);
            requestLayout();
        }
    }

    /* renamed from: c */
    void m23896c(int i, AbstractC0842a abstractC0842a) {
        int mo4974e = abstractC0842a != null ? abstractC0842a.mo4974e() : 0;
        this.f4101k = true;
        CharSequence charSequence = null;
        this.f4094d.setText((i < 1 || abstractC0842a == null) ? null : abstractC0842a.mo5493g(i - 1));
        this.f4095e.setText((abstractC0842a == null || i >= mo4974e) ? null : abstractC0842a.mo5493g(i));
        int i2 = i + 1;
        if (i2 < mo4974e && abstractC0842a != null) {
            charSequence = abstractC0842a.mo5493g(i2);
        }
        this.f4096f.setText(charSequence);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        this.f4094d.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f4095e.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f4096f.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f4097g = i;
        if (!this.f4102l) {
            mo23895d(i, this.f4098h, false);
        }
        this.f4101k = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo23895d(int i, float f, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (i != this.f4097g) {
            m23896c(i, this.f4093c.getAdapter());
        } else if (!z && f == this.f4098h) {
            return;
        }
        this.f4102l = true;
        int measuredWidth = this.f4094d.getMeasuredWidth();
        int measuredWidth2 = this.f4095e.getMeasuredWidth();
        int measuredWidth3 = this.f4096f.getMeasuredWidth();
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
        int baseline = this.f4094d.getBaseline();
        int baseline2 = this.f4095e.getBaseline();
        int baseline3 = this.f4096f.getBaseline();
        int max = Math.max(Math.max(baseline, baseline2), baseline3);
        int i11 = max - baseline;
        int i12 = max - baseline2;
        int i13 = max - baseline3;
        int max2 = Math.max(Math.max(this.f4094d.getMeasuredHeight() + i11, this.f4095e.getMeasuredHeight() + i12), this.f4096f.getMeasuredHeight() + i13);
        int i14 = this.f4100j & 112;
        if (i14 == 16) {
            i2 = (((height - paddingTop) - paddingBottom) - max2) / 2;
        } else if (i14 != 80) {
            i3 = i11 + paddingTop;
            i4 = i12 + paddingTop;
            i5 = paddingTop + i13;
            TextView textView = this.f4095e;
            textView.layout(i9, i4, i10, textView.getMeasuredHeight() + i4);
            int min = Math.min(paddingLeft, (i9 - this.f4099i) - measuredWidth);
            TextView textView2 = this.f4094d;
            textView2.layout(min, i3, measuredWidth + min, textView2.getMeasuredHeight() + i3);
            int max3 = Math.max((width - paddingRight) - measuredWidth3, i10 + this.f4099i);
            TextView textView3 = this.f4096f;
            textView3.layout(max3, i5, max3 + measuredWidth3, textView3.getMeasuredHeight() + i5);
            this.f4098h = f;
            this.f4102l = false;
        } else {
            i2 = (height - paddingBottom) - max2;
        }
        i3 = i11 + i2;
        i4 = i12 + i2;
        i5 = i2 + i13;
        TextView textView4 = this.f4095e;
        textView4.layout(i9, i4, i10, textView4.getMeasuredHeight() + i4);
        int min2 = Math.min(paddingLeft, (i9 - this.f4099i) - measuredWidth);
        TextView textView22 = this.f4094d;
        textView22.layout(min2, i3, measuredWidth + min2, textView22.getMeasuredHeight() + i3);
        int max32 = Math.max((width - paddingRight) - measuredWidth3, i10 + this.f4099i);
        TextView textView32 = this.f4096f;
        textView32.layout(max32, i5, max32 + measuredWidth3, textView32.getMeasuredHeight() + i5);
        this.f4098h = f;
        this.f4102l = false;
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
        return this.f4099i;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof ViewPager) {
            ViewPager viewPager = (ViewPager) parent;
            AbstractC0842a adapter = viewPager.getAdapter();
            viewPager.setInternalPageChangeListener(this.f4103m);
            viewPager.addOnAdapterChangeListener(this.f4103m);
            this.f4093c = viewPager;
            WeakReference<AbstractC0842a> weakReference = this.f4104n;
            m23897b(weakReference != null ? weakReference.get() : null, adapter);
            return;
        }
        throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f4093c;
        if (viewPager != null) {
            m23897b(viewPager.getAdapter(), null);
            this.f4093c.setInternalPageChangeListener(null);
            this.f4093c.removeOnAdapterChangeListener(this.f4103m);
            this.f4093c = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f4093c != null) {
            float f = this.f4098h;
            if (f < 0.0f) {
                f = 0.0f;
            }
            mo23895d(this.f4097g, f, true);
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
            this.f4094d.measure(childMeasureSpec2, childMeasureSpec);
            this.f4095e.measure(childMeasureSpec2, childMeasureSpec);
            this.f4096f.measure(childMeasureSpec2, childMeasureSpec);
            if (View.MeasureSpec.getMode(i2) == 1073741824) {
                max = View.MeasureSpec.getSize(i2);
            } else {
                max = Math.max(getMinHeight(), this.f4095e.getMeasuredHeight() + paddingTop);
            }
            setMeasuredDimension(size, View.resolveSizeAndState(max, i2, this.f4095e.getMeasuredState() << 16));
            return;
        }
        throw new IllegalStateException("Must measure with an exact width");
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f4101k) {
            super.requestLayout();
        }
    }

    public void setGravity(int i) {
        this.f4100j = i;
        requestLayout();
    }

    public void setNonPrimaryAlpha(float f) {
        int i = ((int) (f * 255.0f)) & 255;
        this.f4105o = i;
        int i2 = (i << 24) | (this.f4106p & 16777215);
        this.f4094d.setTextColor(i2);
        this.f4096f.setTextColor(i2);
    }

    public void setTextColor(int i) {
        this.f4106p = i;
        this.f4095e.setTextColor(i);
        int i2 = (this.f4105o << 24) | (this.f4106p & 16777215);
        this.f4094d.setTextColor(i2);
        this.f4096f.setTextColor(i2);
    }

    public void setTextSpacing(int i) {
        this.f4099i = i;
        requestLayout();
    }
}
