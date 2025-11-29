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
import androidx.core.widget.TextViewCompat;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import java.util.Locale;

@ViewPager.DecorView
/* loaded from: classes.dex */
public class PagerTitleStrip extends ViewGroup {

    /* renamed from: a */
    public static final int[] f6344a = {16842804, 16842901, 16842904, 16842927};

    /* renamed from: b */
    public static final int[] f6345b = {16843660};

    /* renamed from: c */
    public ViewPager f6346c;

    /* renamed from: d */
    public TextView f6347d;

    /* renamed from: e */
    public TextView f6348e;

    /* renamed from: f */
    public TextView f6349f;

    /* renamed from: g */
    public int f6350g;

    /* renamed from: h */
    public float f6351h;

    /* renamed from: i */
    public int f6352i;

    /* renamed from: j */
    public int f6353j;

    /* renamed from: k */
    public boolean f6354k;

    /* renamed from: l */
    public boolean f6355l;

    /* renamed from: m */
    public final PageListener f6356m;

    /* renamed from: n */
    public WeakReference<PagerAdapter> f6357n;

    /* renamed from: o */
    public int f6358o;

    /* renamed from: p */
    public int f6359p;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class PageListener extends DataSetObserver implements ViewPager.OnPageChangeListener, ViewPager.OnAdapterChangeListener {

        /* renamed from: a */
        public int f6360a;

        public PageListener() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* renamed from: a */
        public void mo3498a(int i, float f, int i2) {
            if (f > 0.5f) {
                i++;
            }
            PagerTitleStrip.this.mo36269a(i, f, false);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* renamed from: b */
        public void mo3497b(int i) {
            if (this.f6360a == 0) {
                PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
                pagerTitleStrip.m36268a(pagerTitleStrip.f6346c.getCurrentItem(), PagerTitleStrip.this.f6346c.getAdapter());
                float f = PagerTitleStrip.this.f6351h;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
                pagerTitleStrip2.mo36269a(pagerTitleStrip2.f6346c.getCurrentItem(), f, true);
            }
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
            pagerTitleStrip.m36268a(pagerTitleStrip.f6346c.getCurrentItem(), PagerTitleStrip.this.f6346c.getAdapter());
            float f = PagerTitleStrip.this.f6351h;
            if (f < 0.0f) {
                f = 0.0f;
            }
            PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
            pagerTitleStrip2.mo36269a(pagerTitleStrip2.f6346c.getCurrentItem(), f, true);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* renamed from: a */
        public void mo3499a(int i) {
            this.f6360a = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnAdapterChangeListener
        /* renamed from: a */
        public void mo19784a(ViewPager viewPager, PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
            PagerTitleStrip.this.m36267a(pagerAdapter, pagerAdapter2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class SingleLineAllCapsTransform extends SingleLineTransformationMethod {

        /* renamed from: a */
        public Locale f6361a;

        public SingleLineAllCapsTransform(Context context) {
            this.f6361a = context.getResources().getConfiguration().locale;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            if (transformation != null) {
                return transformation.toString().toUpperCase(this.f6361a);
            }
            return null;
        }
    }

    public PagerTitleStrip(@NonNull Context context) {
        this(context, null);
    }

    public static void setSingleLineAllCaps(TextView textView) {
        textView.setTransformationMethod(new SingleLineAllCapsTransform(textView.getContext()));
    }

    /* renamed from: a */
    public void m36270a(int i, float f) {
        this.f6347d.setTextSize(i, f);
        this.f6348e.setTextSize(i, f);
        this.f6349f.setTextSize(i, f);
    }

    public int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int getTextSpacing() {
        return this.f6352i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof ViewPager) {
            ViewPager viewPager = (ViewPager) parent;
            PagerAdapter adapter = viewPager.getAdapter();
            viewPager.m36234c(this.f6356m);
            viewPager.m36248a((ViewPager.OnAdapterChangeListener) this.f6356m);
            this.f6346c = viewPager;
            WeakReference<PagerAdapter> weakReference = this.f6357n;
            m36267a(weakReference != null ? weakReference.get() : null, adapter);
            return;
        }
        throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f6346c;
        if (viewPager != null) {
            m36267a(viewPager.getAdapter(), (PagerAdapter) null);
            this.f6346c.m36234c((ViewPager.OnPageChangeListener) null);
            this.f6346c.m36240b((ViewPager.OnAdapterChangeListener) this.f6356m);
            this.f6346c = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f6346c != null) {
            float f = this.f6351h;
            if (f < 0.0f) {
                f = 0.0f;
            }
            mo36269a(this.f6350g, f, true);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingTop, -2);
            int size = View.MeasureSpec.getSize(i);
            int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i, (int) (size * 0.2f), -2);
            this.f6347d.measure(childMeasureSpec2, childMeasureSpec);
            this.f6348e.measure(childMeasureSpec2, childMeasureSpec);
            this.f6349f.measure(childMeasureSpec2, childMeasureSpec);
            if (View.MeasureSpec.getMode(i2) == 1073741824) {
                i3 = View.MeasureSpec.getSize(i2);
            } else {
                i3 = Math.max(getMinHeight(), this.f6348e.getMeasuredHeight() + paddingTop);
            }
            setMeasuredDimension(size, View.resolveSizeAndState(i3, i2, this.f6348e.getMeasuredState() << 16));
            return;
        }
        throw new IllegalStateException("Must measure with an exact width");
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f6354k) {
            super.requestLayout();
        }
    }

    public void setGravity(int i) {
        this.f6353j = i;
        requestLayout();
    }

    public void setNonPrimaryAlpha(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.f6358o = ((int) (f * 255.0f)) & 255;
        int i = (this.f6358o << 24) | (this.f6359p & 16777215);
        this.f6347d.setTextColor(i);
        this.f6349f.setTextColor(i);
    }

    public void setTextColor(@ColorInt int i) {
        this.f6359p = i;
        this.f6348e.setTextColor(i);
        int i2 = (this.f6358o << 24) | (this.f6359p & 16777215);
        this.f6347d.setTextColor(i2);
        this.f6349f.setTextColor(i2);
    }

    public void setTextSpacing(int i) {
        this.f6352i = i;
        requestLayout();
    }

    public PagerTitleStrip(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6350g = -1;
        this.f6351h = -1.0f;
        this.f6356m = new PageListener();
        TextView textView = new TextView(context);
        this.f6347d = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.f6348e = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.f6349f = textView3;
        addView(textView3);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f6344a);
        boolean z = false;
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            TextViewCompat.m39178d(this.f6347d, resourceId);
            TextViewCompat.m39178d(this.f6348e, resourceId);
            TextViewCompat.m39178d(this.f6349f, resourceId);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            m36270a(0, dimensionPixelSize);
        }
        if (obtainStyledAttributes.hasValue(2)) {
            int color = obtainStyledAttributes.getColor(2, 0);
            this.f6347d.setTextColor(color);
            this.f6348e.setTextColor(color);
            this.f6349f.setTextColor(color);
        }
        this.f6353j = obtainStyledAttributes.getInteger(3, 80);
        obtainStyledAttributes.recycle();
        this.f6359p = this.f6348e.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        this.f6347d.setEllipsize(TextUtils.TruncateAt.END);
        this.f6348e.setEllipsize(TextUtils.TruncateAt.END);
        this.f6349f.setEllipsize(TextUtils.TruncateAt.END);
        if (resourceId != 0) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, f6345b);
            z = obtainStyledAttributes2.getBoolean(0, false);
            obtainStyledAttributes2.recycle();
        }
        if (z) {
            setSingleLineAllCaps(this.f6347d);
            setSingleLineAllCaps(this.f6348e);
            setSingleLineAllCaps(this.f6349f);
        } else {
            this.f6347d.setSingleLine();
            this.f6348e.setSingleLine();
            this.f6349f.setSingleLine();
        }
        this.f6352i = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }

    /* renamed from: a */
    public void m36268a(int i, PagerAdapter pagerAdapter) {
        int a = pagerAdapter != null ? pagerAdapter.mo8677a() : 0;
        this.f6354k = true;
        CharSequence charSequence = null;
        this.f6347d.setText((i < 1 || pagerAdapter == null) ? null : pagerAdapter.mo31592c(i - 1));
        this.f6348e.setText((pagerAdapter == null || i >= a) ? null : pagerAdapter.mo31592c(i));
        int i2 = i + 1;
        if (i2 < a && pagerAdapter != null) {
            charSequence = pagerAdapter.mo31592c(i2);
        }
        this.f6349f.setText(charSequence);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        this.f6347d.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f6348e.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f6349f.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f6350g = i;
        if (!this.f6355l) {
            mo36269a(i, this.f6351h, false);
        }
        this.f6354k = false;
    }

    /* renamed from: a */
    public void m36267a(PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
        if (pagerAdapter != null) {
            pagerAdapter.m36272c(this.f6356m);
            this.f6357n = null;
        }
        if (pagerAdapter2 != null) {
            pagerAdapter2.mo8676a((DataSetObserver) this.f6356m);
            this.f6357n = new WeakReference<>(pagerAdapter2);
        }
        ViewPager viewPager = this.f6346c;
        if (viewPager != null) {
            this.f6350g = -1;
            this.f6351h = -1.0f;
            m36268a(viewPager.getCurrentItem(), pagerAdapter2);
            requestLayout();
        }
    }

    /* renamed from: a */
    public void mo36269a(int i, float f, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (i != this.f6350g) {
            m36268a(i, this.f6346c.getAdapter());
        } else if (!z && f == this.f6351h) {
            return;
        }
        this.f6355l = true;
        int measuredWidth = this.f6347d.getMeasuredWidth();
        int measuredWidth2 = this.f6348e.getMeasuredWidth();
        int measuredWidth3 = this.f6349f.getMeasuredWidth();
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
        int baseline = this.f6347d.getBaseline();
        int baseline2 = this.f6348e.getBaseline();
        int baseline3 = this.f6349f.getBaseline();
        int max = Math.max(Math.max(baseline, baseline2), baseline3);
        int i11 = max - baseline;
        int i12 = max - baseline2;
        int i13 = max - baseline3;
        int max2 = Math.max(Math.max(this.f6347d.getMeasuredHeight() + i11, this.f6348e.getMeasuredHeight() + i12), this.f6349f.getMeasuredHeight() + i13);
        int i14 = this.f6353j & 112;
        if (i14 == 16) {
            i5 = (((height - paddingTop) - paddingBottom) - max2) / 2;
        } else if (i14 != 80) {
            i4 = i11 + paddingTop;
            i2 = i12 + paddingTop;
            i3 = paddingTop + i13;
            TextView textView = this.f6348e;
            textView.layout(i9, i2, i10, textView.getMeasuredHeight() + i2);
            int min = Math.min(paddingLeft, (i9 - this.f6352i) - measuredWidth);
            TextView textView2 = this.f6347d;
            textView2.layout(min, i4, measuredWidth + min, textView2.getMeasuredHeight() + i4);
            int max3 = Math.max((width - paddingRight) - measuredWidth3, i10 + this.f6352i);
            TextView textView3 = this.f6349f;
            textView3.layout(max3, i3, max3 + measuredWidth3, textView3.getMeasuredHeight() + i3);
            this.f6351h = f;
            this.f6355l = false;
        } else {
            i5 = (height - paddingBottom) - max2;
        }
        i4 = i11 + i5;
        i2 = i12 + i5;
        i3 = i5 + i13;
        TextView textView4 = this.f6348e;
        textView4.layout(i9, i2, i10, textView4.getMeasuredHeight() + i2);
        int min2 = Math.min(paddingLeft, (i9 - this.f6352i) - measuredWidth);
        TextView textView22 = this.f6347d;
        textView22.layout(min2, i4, measuredWidth + min2, textView22.getMeasuredHeight() + i4);
        int max32 = Math.max((width - paddingRight) - measuredWidth3, i10 + this.f6352i);
        TextView textView32 = this.f6349f;
        textView32.layout(max32, i3, max32 + measuredWidth3, textView32.getMeasuredHeight() + i3);
        this.f6351h = f;
        this.f6355l = false;
    }
}
