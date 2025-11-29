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
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import java.util.Locale;

@ViewPager.DecorView
/* loaded from: classes.dex */
public class PagerTitleStrip extends ViewGroup {

    /* renamed from: n */
    private static final int[] f9189n = {16842804, 16842901, 16842904, 16842927};

    /* renamed from: o */
    private static final int[] f9190o = {16843660};

    /* renamed from: p */
    private static final float f9191p = 0.6f;

    /* renamed from: q */
    private static final int f9192q = 16;

    /* renamed from: a */
    ViewPager f9193a;

    /* renamed from: b */
    TextView f9194b;

    /* renamed from: c */
    TextView f9195c;

    /* renamed from: d */
    TextView f9196d;

    /* renamed from: e */
    float f9197e;

    /* renamed from: f */
    int f9198f;

    /* renamed from: g */
    private int f9199g;

    /* renamed from: h */
    private int f9200h;

    /* renamed from: i */
    private int f9201i;

    /* renamed from: j */
    private boolean f9202j;

    /* renamed from: k */
    private boolean f9203k;

    /* renamed from: l */
    private final C1236a f9204l;

    /* renamed from: m */
    private WeakReference<PagerAdapter> f9205m;

    /* renamed from: r */
    private int f9206r;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.viewpager.widget.PagerTitleStrip$b */
    /* loaded from: classes.dex */
    public static class C1237b extends SingleLineTransformationMethod {

        /* renamed from: a */
        private Locale f9209a;

        C1237b(Context context) {
            this.f9209a = context.getResources().getConfiguration().locale;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            if (transformation != null) {
                return transformation.toString().toUpperCase(this.f9209a);
            }
            return null;
        }
    }

    private static void setSingleLineAllCaps(TextView textView) {
        textView.setTransformationMethod(new C1237b(textView.getContext()));
    }

    public PagerTitleStrip(@NonNull Context context) {
        this(context, null);
    }

    public PagerTitleStrip(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9199g = -1;
        this.f9197e = -1.0f;
        this.f9204l = new C1236a();
        TextView textView = new TextView(context);
        this.f9194b = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.f9195c = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.f9196d = textView3;
        addView(textView3);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f9189n);
        boolean z = false;
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            TextViewCompat.m38265a(this.f9194b, resourceId);
            TextViewCompat.m38265a(this.f9195c, resourceId);
            TextViewCompat.m38265a(this.f9196d, resourceId);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            m35152a(0, dimensionPixelSize);
        }
        if (obtainStyledAttributes.hasValue(2)) {
            int color = obtainStyledAttributes.getColor(2, 0);
            this.f9194b.setTextColor(color);
            this.f9195c.setTextColor(color);
            this.f9196d.setTextColor(color);
        }
        this.f9201i = obtainStyledAttributes.getInteger(3, 80);
        obtainStyledAttributes.recycle();
        this.f9198f = this.f9195c.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(f9191p);
        this.f9194b.setEllipsize(TextUtils.TruncateAt.END);
        this.f9195c.setEllipsize(TextUtils.TruncateAt.END);
        this.f9196d.setEllipsize(TextUtils.TruncateAt.END);
        if (resourceId != 0) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, f9190o);
            z = obtainStyledAttributes2.getBoolean(0, false);
            obtainStyledAttributes2.recycle();
        }
        if (z) {
            setSingleLineAllCaps(this.f9194b);
            setSingleLineAllCaps(this.f9195c);
            setSingleLineAllCaps(this.f9196d);
        } else {
            this.f9194b.setSingleLine();
            this.f9195c.setSingleLine();
            this.f9196d.setSingleLine();
        }
        this.f9200h = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }

    public void setTextSpacing(int i) {
        this.f9200h = i;
        requestLayout();
    }

    public int getTextSpacing() {
        return this.f9200h;
    }

    public void setNonPrimaryAlpha(@FloatRange(from = 0.0d, m43839to = 1.0d) float f) {
        this.f9206r = ((int) (f * 255.0f)) & 255;
        int i = (this.f9206r << 24) | (this.f9198f & ViewCompat.f5178r);
        this.f9194b.setTextColor(i);
        this.f9196d.setTextColor(i);
    }

    public void setTextColor(@ColorInt int i) {
        this.f9198f = i;
        this.f9195c.setTextColor(i);
        int i2 = (this.f9206r << 24) | (this.f9198f & ViewCompat.f5178r);
        this.f9194b.setTextColor(i2);
        this.f9196d.setTextColor(i2);
    }

    /* renamed from: a */
    public void m35152a(int i, float f) {
        this.f9194b.setTextSize(i, f);
        this.f9195c.setTextSize(i, f);
        this.f9196d.setTextSize(i, f);
    }

    public void setGravity(int i) {
        this.f9201i = i;
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof ViewPager) {
            ViewPager viewPager = (ViewPager) parent;
            PagerAdapter adapter = viewPager.getAdapter();
            viewPager.m35113c(this.f9204l);
            viewPager.m35131a((ViewPager.AbstractC1245c) this.f9204l);
            this.f9193a = viewPager;
            WeakReference<PagerAdapter> weakReference = this.f9205m;
            m35149a(weakReference != null ? weakReference.get() : null, adapter);
            return;
        }
        throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f9193a;
        if (viewPager != null) {
            m35149a(viewPager.getAdapter(), (PagerAdapter) null);
            this.f9193a.m35113c((ViewPager.AbstractC1246d) null);
            this.f9193a.m35120b((ViewPager.AbstractC1245c) this.f9204l);
            this.f9193a = null;
        }
    }

    /* renamed from: a */
    void m35150a(int i, PagerAdapter aVar) {
        int b = aVar != null ? aVar.mo6275b() : 0;
        this.f9202j = true;
        CharSequence charSequence = null;
        this.f9194b.setText((i < 1 || aVar == null) ? null : aVar.mo6889c(i - 1));
        this.f9195c.setText((aVar == null || i >= b) ? null : aVar.mo6889c(i));
        int i2 = i + 1;
        if (i2 < b && aVar != null) {
            charSequence = aVar.mo6889c(i2);
        }
        this.f9196d.setText(charSequence);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        this.f9194b.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f9195c.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f9196d.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f9199g = i;
        if (!this.f9203k) {
            mo35151a(i, this.f9197e, false);
        }
        this.f9202j = false;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f9202j) {
            super.requestLayout();
        }
    }

    /* renamed from: a */
    void m35149a(PagerAdapter aVar, PagerAdapter aVar2) {
        if (aVar != null) {
            aVar.m35083b(this.f9204l);
            this.f9205m = null;
        }
        if (aVar2 != null) {
            aVar2.m35089a((DataSetObserver) this.f9204l);
            this.f9205m = new WeakReference<>(aVar2);
        }
        ViewPager viewPager = this.f9193a;
        if (viewPager != null) {
            this.f9199g = -1;
            this.f9197e = -1.0f;
            m35150a(viewPager.getCurrentItem(), aVar2);
            requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo35151a(int i, float f, boolean z) {
        int i2;
        int i3;
        int i4;
        if (i != this.f9199g) {
            m35150a(i, this.f9193a.getAdapter());
        } else if (!z && f == this.f9197e) {
            return;
        }
        this.f9203k = true;
        int measuredWidth = this.f9194b.getMeasuredWidth();
        int measuredWidth2 = this.f9195c.getMeasuredWidth();
        int measuredWidth3 = this.f9196d.getMeasuredWidth();
        int i5 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i6 = paddingRight + i5;
        int i7 = (width - (paddingLeft + i5)) - i6;
        float f2 = 0.5f + f;
        if (f2 > 1.0f) {
            f2 -= 1.0f;
        }
        int i8 = ((width - i6) - ((int) (i7 * f2))) - i5;
        int i9 = measuredWidth2 + i8;
        int baseline = this.f9194b.getBaseline();
        int baseline2 = this.f9195c.getBaseline();
        int baseline3 = this.f9196d.getBaseline();
        int max = Math.max(Math.max(baseline, baseline2), baseline3);
        int i10 = max - baseline;
        int i11 = max - baseline2;
        int i12 = max - baseline3;
        int max2 = Math.max(Math.max(this.f9194b.getMeasuredHeight() + i10, this.f9195c.getMeasuredHeight() + i11), this.f9196d.getMeasuredHeight() + i12);
        int i13 = this.f9201i & 112;
        if (i13 == 16) {
            int i14 = (((height - paddingTop) - paddingBottom) - max2) / 2;
            i4 = i10 + i14;
            i2 = i11 + i14;
            i3 = i14 + i12;
        } else if (i13 != 80) {
            i4 = i10 + paddingTop;
            i2 = i11 + paddingTop;
            i3 = paddingTop + i12;
        } else {
            int i15 = (height - paddingBottom) - max2;
            i4 = i10 + i15;
            i2 = i11 + i15;
            i3 = i15 + i12;
        }
        TextView textView = this.f9195c;
        textView.layout(i8, i2, i9, textView.getMeasuredHeight() + i2);
        int min = Math.min(paddingLeft, (i8 - this.f9200h) - measuredWidth);
        TextView textView2 = this.f9194b;
        textView2.layout(min, i4, measuredWidth + min, textView2.getMeasuredHeight() + i4);
        int max3 = Math.max((width - paddingRight) - measuredWidth3, i9 + this.f9200h);
        TextView textView3 = this.f9196d;
        textView3.layout(max3, i3, max3 + measuredWidth3, textView3.getMeasuredHeight() + i3);
        this.f9197e = f;
        this.f9203k = false;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int childMeasureSpec = getChildMeasureSpec(i2, paddingTop, -2);
            int size = View.MeasureSpec.getSize(i);
            int childMeasureSpec2 = getChildMeasureSpec(i, (int) (size * 0.2f), -2);
            this.f9194b.measure(childMeasureSpec2, childMeasureSpec);
            this.f9195c.measure(childMeasureSpec2, childMeasureSpec);
            this.f9196d.measure(childMeasureSpec2, childMeasureSpec);
            if (View.MeasureSpec.getMode(i2) == 1073741824) {
                i3 = View.MeasureSpec.getSize(i2);
            } else {
                i3 = Math.max(getMinHeight(), this.f9195c.getMeasuredHeight() + paddingTop);
            }
            setMeasuredDimension(size, View.resolveSizeAndState(i3, i2, this.f9195c.getMeasuredState() << 16));
            return;
        }
        throw new IllegalStateException("Must measure with an exact width");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f9193a != null) {
            float f = this.f9197e;
            if (f < 0.0f) {
                f = 0.0f;
            }
            mo35151a(this.f9199g, f, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.viewpager.widget.PagerTitleStrip$a */
    /* loaded from: classes.dex */
    public class C1236a extends DataSetObserver implements ViewPager.AbstractC1245c, ViewPager.AbstractC1246d {

        /* renamed from: b */
        private int f9208b;

        C1236a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6018a(int i, float f, int i2) {
            if (f > 0.5f) {
                i++;
            }
            PagerTitleStrip.this.mo35151a(i, f, false);
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6019a(int i) {
            if (this.f9208b == 0) {
                PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
                pagerTitleStrip.m35150a(pagerTitleStrip.f9193a.getCurrentItem(), PagerTitleStrip.this.f9193a.getAdapter());
                float f = 0.0f;
                if (PagerTitleStrip.this.f9197e >= 0.0f) {
                    f = PagerTitleStrip.this.f9197e;
                }
                PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
                pagerTitleStrip2.mo35151a(pagerTitleStrip2.f9193a.getCurrentItem(), f, true);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: b */
        public void mo6017b(int i) {
            this.f9208b = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1245c
        /* renamed from: a */
        public void mo17070a(ViewPager viewPager, PagerAdapter aVar, PagerAdapter aVar2) {
            PagerTitleStrip.this.m35149a(aVar, aVar2);
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
            pagerTitleStrip.m35150a(pagerTitleStrip.f9193a.getCurrentItem(), PagerTitleStrip.this.f9193a.getAdapter());
            float f = 0.0f;
            if (PagerTitleStrip.this.f9197e >= 0.0f) {
                f = PagerTitleStrip.this.f9197e;
            }
            PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
            pagerTitleStrip2.mo35151a(pagerTitleStrip2.f9193a.getCurrentItem(), f, true);
        }
    }
}
