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
    private static final int[] f7803n = {16842804, 16842901, 16842904, 16842927};

    /* renamed from: o */
    private static final int[] f7804o = {16843660};

    /* renamed from: p */
    private static final float f7805p = 0.6f;

    /* renamed from: q */
    private static final int f7806q = 16;

    /* renamed from: a */
    ViewPager f7807a;

    /* renamed from: b */
    TextView f7808b;

    /* renamed from: c */
    TextView f7809c;

    /* renamed from: d */
    TextView f7810d;

    /* renamed from: e */
    float f7811e;

    /* renamed from: f */
    int f7812f;

    /* renamed from: g */
    private int f7813g;

    /* renamed from: h */
    private int f7814h;

    /* renamed from: i */
    private int f7815i;

    /* renamed from: j */
    private boolean f7816j;

    /* renamed from: k */
    private boolean f7817k;

    /* renamed from: l */
    private final C1075a f7818l;

    /* renamed from: m */
    private WeakReference<PagerAdapter> f7819m;

    /* renamed from: r */
    private int f7820r;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.viewpager.widget.PagerTitleStrip$b */
    /* loaded from: classes.dex */
    public static class C1076b extends SingleLineTransformationMethod {

        /* renamed from: a */
        private Locale f7823a;

        C1076b(Context context) {
            this.f7823a = context.getResources().getConfiguration().locale;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            if (transformation != null) {
                return transformation.toString().toUpperCase(this.f7823a);
            }
            return null;
        }
    }

    private static void setSingleLineAllCaps(TextView textView) {
        textView.setTransformationMethod(new C1076b(textView.getContext()));
    }

    public PagerTitleStrip(@NonNull Context context) {
        this(context, null);
    }

    public PagerTitleStrip(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7813g = -1;
        this.f7811e = -1.0f;
        this.f7818l = new C1075a();
        TextView textView = new TextView(context);
        this.f7808b = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.f7809c = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.f7810d = textView3;
        addView(textView3);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f7803n);
        boolean z = false;
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            TextViewCompat.m34561a(this.f7808b, resourceId);
            TextViewCompat.m34561a(this.f7809c, resourceId);
            TextViewCompat.m34561a(this.f7810d, resourceId);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            m31166a(0, dimensionPixelSize);
        }
        if (obtainStyledAttributes.hasValue(2)) {
            int color = obtainStyledAttributes.getColor(2, 0);
            this.f7808b.setTextColor(color);
            this.f7809c.setTextColor(color);
            this.f7810d.setTextColor(color);
        }
        this.f7815i = obtainStyledAttributes.getInteger(3, 80);
        obtainStyledAttributes.recycle();
        this.f7812f = this.f7809c.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(f7805p);
        this.f7808b.setEllipsize(TextUtils.TruncateAt.END);
        this.f7809c.setEllipsize(TextUtils.TruncateAt.END);
        this.f7810d.setEllipsize(TextUtils.TruncateAt.END);
        if (resourceId != 0) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, f7804o);
            z = obtainStyledAttributes2.getBoolean(0, false);
            obtainStyledAttributes2.recycle();
        }
        if (z) {
            setSingleLineAllCaps(this.f7808b);
            setSingleLineAllCaps(this.f7809c);
            setSingleLineAllCaps(this.f7810d);
        } else {
            this.f7808b.setSingleLine();
            this.f7809c.setSingleLine();
            this.f7810d.setSingleLine();
        }
        this.f7814h = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }

    public void setTextSpacing(int i) {
        this.f7814h = i;
        requestLayout();
    }

    public int getTextSpacing() {
        return this.f7814h;
    }

    public void setNonPrimaryAlpha(@FloatRange(from = 0.0d, m38906to = 1.0d) float f) {
        this.f7820r = ((int) (f * 255.0f)) & 255;
        int i = (this.f7820r << 24) | (this.f7812f & ViewCompat.f3798r);
        this.f7808b.setTextColor(i);
        this.f7810d.setTextColor(i);
    }

    public void setTextColor(@ColorInt int i) {
        this.f7812f = i;
        this.f7809c.setTextColor(i);
        int i2 = (this.f7820r << 24) | (this.f7812f & ViewCompat.f3798r);
        this.f7808b.setTextColor(i2);
        this.f7810d.setTextColor(i2);
    }

    /* renamed from: a */
    public void m31166a(int i, float f) {
        this.f7808b.setTextSize(i, f);
        this.f7809c.setTextSize(i, f);
        this.f7810d.setTextSize(i, f);
    }

    public void setGravity(int i) {
        this.f7815i = i;
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof ViewPager) {
            ViewPager viewPager = (ViewPager) parent;
            PagerAdapter adapter = viewPager.getAdapter();
            viewPager.m31127c(this.f7818l);
            viewPager.m31145a((ViewPager.AbstractC1084c) this.f7818l);
            this.f7807a = viewPager;
            WeakReference<PagerAdapter> weakReference = this.f7819m;
            m31163a(weakReference != null ? weakReference.get() : null, adapter);
            return;
        }
        throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f7807a;
        if (viewPager != null) {
            m31163a(viewPager.getAdapter(), (PagerAdapter) null);
            this.f7807a.m31127c((ViewPager.AbstractC1085d) null);
            this.f7807a.m31134b((ViewPager.AbstractC1084c) this.f7818l);
            this.f7807a = null;
        }
    }

    /* renamed from: a */
    void m31164a(int i, PagerAdapter aVar) {
        int b = aVar != null ? aVar.mo4051b() : 0;
        this.f7816j = true;
        CharSequence charSequence = null;
        this.f7808b.setText((i < 1 || aVar == null) ? null : aVar.mo7095c(i - 1));
        this.f7809c.setText((aVar == null || i >= b) ? null : aVar.mo7095c(i));
        int i2 = i + 1;
        if (i2 < b && aVar != null) {
            charSequence = aVar.mo7095c(i2);
        }
        this.f7810d.setText(charSequence);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        this.f7808b.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f7809c.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f7810d.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f7813g = i;
        if (!this.f7817k) {
            mo31165a(i, this.f7811e, false);
        }
        this.f7816j = false;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f7816j) {
            super.requestLayout();
        }
    }

    /* renamed from: a */
    void m31163a(PagerAdapter aVar, PagerAdapter aVar2) {
        if (aVar != null) {
            aVar.m31098b(this.f7818l);
            this.f7819m = null;
        }
        if (aVar2 != null) {
            aVar2.m31104a((DataSetObserver) this.f7818l);
            this.f7819m = new WeakReference<>(aVar2);
        }
        ViewPager viewPager = this.f7807a;
        if (viewPager != null) {
            this.f7813g = -1;
            this.f7811e = -1.0f;
            m31164a(viewPager.getCurrentItem(), aVar2);
            requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo31165a(int i, float f, boolean z) {
        int i2;
        int i3;
        int i4;
        if (i != this.f7813g) {
            m31164a(i, this.f7807a.getAdapter());
        } else if (!z && f == this.f7811e) {
            return;
        }
        this.f7817k = true;
        int measuredWidth = this.f7808b.getMeasuredWidth();
        int measuredWidth2 = this.f7809c.getMeasuredWidth();
        int measuredWidth3 = this.f7810d.getMeasuredWidth();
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
        int baseline = this.f7808b.getBaseline();
        int baseline2 = this.f7809c.getBaseline();
        int baseline3 = this.f7810d.getBaseline();
        int max = Math.max(Math.max(baseline, baseline2), baseline3);
        int i10 = max - baseline;
        int i11 = max - baseline2;
        int i12 = max - baseline3;
        int max2 = Math.max(Math.max(this.f7808b.getMeasuredHeight() + i10, this.f7809c.getMeasuredHeight() + i11), this.f7810d.getMeasuredHeight() + i12);
        int i13 = this.f7815i & 112;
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
        TextView textView = this.f7809c;
        textView.layout(i8, i2, i9, textView.getMeasuredHeight() + i2);
        int min = Math.min(paddingLeft, (i8 - this.f7814h) - measuredWidth);
        TextView textView2 = this.f7808b;
        textView2.layout(min, i4, measuredWidth + min, textView2.getMeasuredHeight() + i4);
        int max3 = Math.max((width - paddingRight) - measuredWidth3, i9 + this.f7814h);
        TextView textView3 = this.f7810d;
        textView3.layout(max3, i3, max3 + measuredWidth3, textView3.getMeasuredHeight() + i3);
        this.f7811e = f;
        this.f7817k = false;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int childMeasureSpec = getChildMeasureSpec(i2, paddingTop, -2);
            int size = View.MeasureSpec.getSize(i);
            int childMeasureSpec2 = getChildMeasureSpec(i, (int) (size * 0.2f), -2);
            this.f7808b.measure(childMeasureSpec2, childMeasureSpec);
            this.f7809c.measure(childMeasureSpec2, childMeasureSpec);
            this.f7810d.measure(childMeasureSpec2, childMeasureSpec);
            if (View.MeasureSpec.getMode(i2) == 1073741824) {
                i3 = View.MeasureSpec.getSize(i2);
            } else {
                i3 = Math.max(getMinHeight(), this.f7809c.getMeasuredHeight() + paddingTop);
            }
            setMeasuredDimension(size, View.resolveSizeAndState(i3, i2, this.f7809c.getMeasuredState() << 16));
            return;
        }
        throw new IllegalStateException("Must measure with an exact width");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f7807a != null) {
            float f = this.f7811e;
            if (f < 0.0f) {
                f = 0.0f;
            }
            mo31165a(this.f7813g, f, true);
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
    public class C1075a extends DataSetObserver implements ViewPager.AbstractC1084c, ViewPager.AbstractC1085d {

        /* renamed from: b */
        private int f7822b;

        C1075a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4095a(int i, float f, int i2) {
            if (f > 0.5f) {
                i++;
            }
            PagerTitleStrip.this.mo31165a(i, f, false);
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4096a(int i) {
            if (this.f7822b == 0) {
                PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
                pagerTitleStrip.m31164a(pagerTitleStrip.f7807a.getCurrentItem(), PagerTitleStrip.this.f7807a.getAdapter());
                float f = 0.0f;
                if (PagerTitleStrip.this.f7811e >= 0.0f) {
                    f = PagerTitleStrip.this.f7811e;
                }
                PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
                pagerTitleStrip2.mo31165a(pagerTitleStrip2.f7807a.getCurrentItem(), f, true);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: b */
        public void mo4082b(int i) {
            this.f7822b = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1084c
        /* renamed from: a */
        public void mo14485a(ViewPager viewPager, PagerAdapter aVar, PagerAdapter aVar2) {
            PagerTitleStrip.this.m31163a(aVar, aVar2);
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
            pagerTitleStrip.m31164a(pagerTitleStrip.f7807a.getCurrentItem(), PagerTitleStrip.this.f7807a.getAdapter());
            float f = 0.0f;
            if (PagerTitleStrip.this.f7811e >= 0.0f) {
                f = PagerTitleStrip.this.f7811e;
            }
            PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
            pagerTitleStrip2.mo31165a(pagerTitleStrip2.f7807a.getCurrentItem(), f, true);
        }
    }
}
