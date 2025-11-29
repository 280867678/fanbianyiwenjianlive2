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
import androidx.viewpager.widget.ViewPager;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import tencent.p552r1.PagerAdapter;

@ViewPager.AbstractC0225e
/* loaded from: classes.dex */
public class PagerTitleStrip extends ViewGroup {

    /* renamed from: o */
    public static final int[] f1210o = {16842804, 16842901, 16842904, 16842927};

    /* renamed from: p */
    public static final int[] f1211p = {16843660};

    /* renamed from: a */
    public ViewPager f1212a;

    /* renamed from: b */
    public TextView f1213b;

    /* renamed from: c */
    public TextView f1214c;

    /* renamed from: d */
    public TextView f1215d;

    /* renamed from: e */
    public int f1216e;

    /* renamed from: f */
    public float f1217f;

    /* renamed from: g */
    public int f1218g;

    /* renamed from: h */
    public int f1219h;

    /* renamed from: i */
    public boolean f1220i;

    /* renamed from: j */
    public boolean f1221j;

    /* renamed from: k */
    public final C0219a f1222k;

    /* renamed from: l */
    public WeakReference<PagerAdapter> f1223l;

    /* renamed from: m */
    public int f1224m;

    /* renamed from: n */
    public int f1225n;

    /* renamed from: androidx.viewpager.widget.PagerTitleStrip$a */
    /* loaded from: classes.dex */
    public class C0219a extends DataSetObserver implements ViewPager.AbstractC0230j, ViewPager.AbstractC0229i {

        /* renamed from: a */
        public int f1226a;

        public C0219a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0229i
        /* renamed from: a */
        public void mo11706a(ViewPager viewPager, PagerAdapter aVar, PagerAdapter aVar2) {
            PagerTitleStrip.this.m12121a(aVar, aVar2);
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
            pagerTitleStrip.m12120b(pagerTitleStrip.f1212a.getCurrentItem(), PagerTitleStrip.this.f1212a.getAdapter());
            PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
            float f = pagerTitleStrip2.f1217f;
            if (f < 0.0f) {
                f = 0.0f;
            }
            pagerTitleStrip2.mo12119c(pagerTitleStrip2.f1212a.getCurrentItem(), f, true);
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0230j
        public void onPageScrollStateChanged(int i) {
            this.f1226a = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0230j
        public void onPageScrolled(int i, float f, int i2) {
            if (f > 0.5f) {
                i++;
            }
            PagerTitleStrip.this.mo12119c(i, f, false);
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0230j
        public void onPageSelected(int i) {
            if (this.f1226a == 0) {
                PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
                pagerTitleStrip.m12120b(pagerTitleStrip.f1212a.getCurrentItem(), PagerTitleStrip.this.f1212a.getAdapter());
                PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
                float f = pagerTitleStrip2.f1217f;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                pagerTitleStrip2.mo12119c(pagerTitleStrip2.f1212a.getCurrentItem(), f, true);
            }
        }
    }

    /* renamed from: androidx.viewpager.widget.PagerTitleStrip$b */
    /* loaded from: classes.dex */
    public static class C0220b extends SingleLineTransformationMethod {

        /* renamed from: a */
        public Locale f1227a;

        public C0220b(Context context) {
            this.f1227a = context.getResources().getConfiguration().locale;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            if (transformation != null) {
                return transformation.toString().toUpperCase(this.f1227a);
            }
            return null;
        }
    }

    public PagerTitleStrip(Context context) {
        this(context, null);
    }

    private static void setSingleLineAllCaps(TextView textView) {
        textView.setTransformationMethod(new C0220b(textView.getContext()));
    }

    /* renamed from: a */
    public void m12121a(PagerAdapter aVar, PagerAdapter aVar2) {
        if (aVar != null) {
            aVar.f18483a.unregisterObserver(this.f1222k);
            this.f1223l = null;
        }
        if (aVar2 != null) {
            aVar2.mo4445f(this.f1222k);
            this.f1223l = new WeakReference<>(aVar2);
        }
        ViewPager viewPager = this.f1212a;
        if (viewPager != null) {
            this.f1216e = -1;
            this.f1217f = -1.0f;
            m12120b(viewPager.getCurrentItem(), aVar2);
            requestLayout();
        }
    }

    /* renamed from: b */
    public void m12120b(int i, PagerAdapter aVar) {
        if (aVar != null) {
            aVar.mo4449b();
        }
        this.f1220i = true;
        this.f1213b.setText((CharSequence) null);
        this.f1214c.setText((CharSequence) null);
        int i2 = i + 1;
        this.f1215d.setText((CharSequence) null);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        this.f1213b.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f1214c.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f1215d.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f1216e = i;
        if (!this.f1221j) {
            mo12119c(i, this.f1217f, false);
        }
        this.f1220i = false;
    }

    /* renamed from: c */
    public void mo12119c(int i, float f, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (i != this.f1216e) {
            m12120b(i, this.f1212a.getAdapter());
        } else if (!z && f == this.f1217f) {
            return;
        }
        this.f1221j = true;
        int measuredWidth = this.f1213b.getMeasuredWidth();
        int measuredWidth2 = this.f1214c.getMeasuredWidth();
        int measuredWidth3 = this.f1215d.getMeasuredWidth();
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
        int baseline = this.f1213b.getBaseline();
        int baseline2 = this.f1214c.getBaseline();
        int baseline3 = this.f1215d.getBaseline();
        int max = Math.max(Math.max(baseline, baseline2), baseline3);
        int i11 = max - baseline;
        int i12 = max - baseline2;
        int i13 = max - baseline3;
        int max2 = Math.max(Math.max(this.f1213b.getMeasuredHeight() + i11, this.f1214c.getMeasuredHeight() + i12), this.f1215d.getMeasuredHeight() + i13);
        int i14 = this.f1219h & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
        if (i14 == 16) {
            i5 = (((height - paddingTop) - paddingBottom) - max2) / 2;
        } else if (i14 != 80) {
            i4 = i11 + paddingTop;
            i2 = i12 + paddingTop;
            i3 = paddingTop + i13;
            TextView textView = this.f1214c;
            textView.layout(i9, i2, i10, textView.getMeasuredHeight() + i2);
            int min = Math.min(paddingLeft, (i9 - this.f1218g) - measuredWidth);
            TextView textView2 = this.f1213b;
            textView2.layout(min, i4, measuredWidth + min, textView2.getMeasuredHeight() + i4);
            int max3 = Math.max((width - paddingRight) - measuredWidth3, i10 + this.f1218g);
            TextView textView3 = this.f1215d;
            textView3.layout(max3, i3, max3 + measuredWidth3, textView3.getMeasuredHeight() + i3);
            this.f1217f = f;
            this.f1221j = false;
        } else {
            i5 = (height - paddingBottom) - max2;
        }
        i4 = i11 + i5;
        i2 = i12 + i5;
        i3 = i5 + i13;
        TextView textView4 = this.f1214c;
        textView4.layout(i9, i2, i10, textView4.getMeasuredHeight() + i2);
        int min2 = Math.min(paddingLeft, (i9 - this.f1218g) - measuredWidth);
        TextView textView22 = this.f1213b;
        textView22.layout(min2, i4, measuredWidth + min2, textView22.getMeasuredHeight() + i4);
        int max32 = Math.max((width - paddingRight) - measuredWidth3, i10 + this.f1218g);
        TextView textView32 = this.f1215d;
        textView32.layout(max32, i3, max32 + measuredWidth3, textView32.getMeasuredHeight() + i3);
        this.f1217f = f;
        this.f1221j = false;
    }

    public int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int getTextSpacing() {
        return this.f1218g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof ViewPager) {
            ViewPager viewPager = (ViewPager) parent;
            PagerAdapter adapter = viewPager.getAdapter();
            C0219a aVar = this.f1222k;
            viewPager.f1258g0 = aVar;
            if (viewPager.f1260h0 == null) {
                viewPager.f1260h0 = new ArrayList();
            }
            viewPager.f1260h0.add(aVar);
            this.f1212a = viewPager;
            WeakReference<PagerAdapter> weakReference = this.f1223l;
            m12121a(weakReference != null ? weakReference.get() : null, adapter);
            return;
        }
        throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f1212a;
        if (viewPager != null) {
            m12121a(viewPager.getAdapter(), null);
            ViewPager viewPager2 = this.f1212a;
            ViewPager.AbstractC0230j jVar = viewPager2.f1258g0;
            viewPager2.f1258g0 = null;
            C0219a aVar = this.f1222k;
            List<ViewPager.AbstractC0229i> list = viewPager2.f1260h0;
            if (list != null) {
                list.remove(aVar);
            }
            this.f1212a = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f1212a != null) {
            float f = this.f1217f;
            if (f < 0.0f) {
                f = 0.0f;
            }
            mo12119c(this.f1216e, f, true);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
            int size = View.MeasureSpec.getSize(i);
            int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i, (int) (size * 0.2f), -2);
            this.f1213b.measure(childMeasureSpec2, childMeasureSpec);
            this.f1214c.measure(childMeasureSpec2, childMeasureSpec);
            this.f1215d.measure(childMeasureSpec2, childMeasureSpec);
            if (View.MeasureSpec.getMode(i2) == 1073741824) {
                i3 = View.MeasureSpec.getSize(i2);
            } else {
                i3 = Math.max(getMinHeight(), this.f1214c.getMeasuredHeight() + paddingBottom);
            }
            setMeasuredDimension(size, View.resolveSizeAndState(i3, i2, this.f1214c.getMeasuredState() << 16));
            return;
        }
        throw new IllegalStateException("Must measure with an exact width");
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f1220i) {
            super.requestLayout();
        }
    }

    public void setGravity(int i) {
        this.f1219h = i;
        requestLayout();
    }

    public void setNonPrimaryAlpha(float f) {
        int i = ((int) (f * 255.0f)) & NeuQuant.maxnetpos;
        this.f1224m = i;
        int i2 = (i << 24) | (this.f1225n & 16777215);
        this.f1213b.setTextColor(i2);
        this.f1215d.setTextColor(i2);
    }

    public void setTextColor(int i) {
        this.f1225n = i;
        this.f1214c.setTextColor(i);
        int i2 = (this.f1224m << 24) | (this.f1225n & 16777215);
        this.f1213b.setTextColor(i2);
        this.f1215d.setTextColor(i2);
    }

    public void setTextSpacing(int i) {
        this.f1218g = i;
        requestLayout();
    }

    public PagerTitleStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1216e = -1;
        this.f1217f = -1.0f;
        this.f1222k = new C0219a();
        TextView textView = new TextView(context);
        this.f1213b = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.f1214c = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.f1215d = textView3;
        addView(textView3);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f1210o);
        boolean z = false;
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            this.f1213b.setTextAppearance(resourceId);
            this.f1214c.setTextAppearance(resourceId);
            this.f1215d.setTextAppearance(resourceId);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            float f = dimensionPixelSize;
            this.f1213b.setTextSize(0, f);
            this.f1214c.setTextSize(0, f);
            this.f1215d.setTextSize(0, f);
        }
        if (obtainStyledAttributes.hasValue(2)) {
            int color = obtainStyledAttributes.getColor(2, 0);
            this.f1213b.setTextColor(color);
            this.f1214c.setTextColor(color);
            this.f1215d.setTextColor(color);
        }
        this.f1219h = obtainStyledAttributes.getInteger(3, 80);
        obtainStyledAttributes.recycle();
        this.f1225n = this.f1214c.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        this.f1213b.setEllipsize(TextUtils.TruncateAt.END);
        this.f1214c.setEllipsize(TextUtils.TruncateAt.END);
        this.f1215d.setEllipsize(TextUtils.TruncateAt.END);
        if (resourceId != 0) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, f1211p);
            z = obtainStyledAttributes2.getBoolean(0, false);
            obtainStyledAttributes2.recycle();
        }
        if (z) {
            setSingleLineAllCaps(this.f1213b);
            setSingleLineAllCaps(this.f1214c);
            setSingleLineAllCaps(this.f1215d);
        } else {
            this.f1213b.setSingleLine();
            this.f1214c.setSingleLine();
            this.f1215d.setSingleLine();
        }
        this.f1218g = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }
}
