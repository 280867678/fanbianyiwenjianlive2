package com.one.cucumber.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.p019v4.view.ViewPager;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import java.util.Locale;

/* loaded from: classes4.dex */
public class PagerSlidingTabStrip extends HorizontalScrollView {

    /* renamed from: b */
    private static final int[] f37431b = {16842901, 16842904};

    /* renamed from: A */
    private int f37432A;

    /* renamed from: B */
    private int f37433B;

    /* renamed from: C */
    private Typeface f37434C;

    /* renamed from: D */
    private int f37435D;

    /* renamed from: E */
    private int f37436E;

    /* renamed from: F */
    private int f37437F;

    /* renamed from: G */
    private int f37438G;

    /* renamed from: H */
    private Locale f37439H;

    /* renamed from: I */
    private Context f37440I;

    /* renamed from: J */
    private int f37441J;

    /* renamed from: a */
    public ViewPager.OnPageChangeListener f37442a;

    /* renamed from: c */
    private LinearLayout.LayoutParams f37443c;

    /* renamed from: d */
    private LinearLayout.LayoutParams f37444d;

    /* renamed from: e */
    private final C10958b f37445e;

    /* renamed from: f */
    private LinearLayout f37446f;

    /* renamed from: g */
    private ViewPager f37447g;

    /* renamed from: h */
    private int f37448h;

    /* renamed from: i */
    private int f37449i;

    /* renamed from: j */
    private int f37450j;

    /* renamed from: k */
    private float f37451k;

    /* renamed from: l */
    private Paint f37452l;

    /* renamed from: m */
    private Paint f37453m;

    /* renamed from: n */
    private int f37454n;

    /* renamed from: o */
    private int f37455o;

    /* renamed from: p */
    private int f37456p;

    /* renamed from: q */
    private boolean f37457q;

    /* renamed from: r */
    private boolean f37458r;

    /* renamed from: s */
    private boolean f37459s;

    /* renamed from: t */
    private int f37460t;

    /* renamed from: u */
    private int f37461u;

    /* renamed from: v */
    private int f37462v;

    /* renamed from: w */
    private int f37463w;

    /* renamed from: x */
    private int f37464x;

    /* renamed from: y */
    private int f37465y;

    /* renamed from: z */
    private int f37466z;

    /* renamed from: com.one.cucumber.widget.PagerSlidingTabStrip$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10957a {
        /* renamed from: a */
        int m35232a(int i);
    }

    public PagerSlidingTabStrip(Context context) {
        this(context, null);
    }

    public PagerSlidingTabStrip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PagerSlidingTabStrip(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f37445e = new C10958b();
        this.f37449i = 0;
        this.f37450j = 0;
        this.f37451k = 0.0f;
        this.f37454n = -10066330;
        this.f37455o = 436207616;
        this.f37456p = 436207616;
        this.f37457q = false;
        this.f37458r = false;
        this.f37459s = true;
        this.f37460t = 52;
        this.f37461u = 5;
        this.f37462v = 2;
        this.f37463w = 12;
        this.f37464x = 18;
        this.f37465y = 0;
        this.f37466z = 15;
        this.f37432A = -10066330;
        this.f37433B = -10066330;
        this.f37434C = null;
        this.f37435D = 0;
        this.f37436E = 1;
        this.f37437F = 0;
        this.f37438G = 0;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        this.f37441J = displayMetrics.widthPixels;
        this.f37440I = context;
        setFillViewport(true);
        setWillNotDraw(false);
        this.f37446f = new LinearLayout(context);
        this.f37446f.setOrientation(0);
        this.f37446f.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(this.f37446f);
        DisplayMetrics displayMetrics2 = getResources().getDisplayMetrics();
        this.f37460t = (int) TypedValue.applyDimension(1, this.f37460t, displayMetrics2);
        this.f37461u = (int) TypedValue.applyDimension(1, this.f37461u, displayMetrics2);
        this.f37462v = (int) TypedValue.applyDimension(1, this.f37462v, displayMetrics2);
        this.f37463w = (int) TypedValue.applyDimension(1, this.f37463w, displayMetrics2);
        this.f37464x = (int) TypedValue.applyDimension(1, this.f37464x, displayMetrics2);
        this.f37465y = (int) TypedValue.applyDimension(1, this.f37465y, displayMetrics2);
        this.f37466z = (int) TypedValue.applyDimension(2, this.f37466z, displayMetrics2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f37431b);
        this.f37466z = obtainStyledAttributes.getDimensionPixelSize(0, this.f37466z);
        this.f37432A = obtainStyledAttributes.getColor(1, this.f37432A);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C8607R.styleable.PagerSlidingTabStrip);
        this.f37454n = obtainStyledAttributes2.getColor(C8607R.styleable.PagerSlidingTabStrip_pstsIndicatorColor, this.f37454n);
        this.f37455o = obtainStyledAttributes2.getColor(C8607R.styleable.PagerSlidingTabStrip_pstsUnderlineColor, this.f37455o);
        this.f37456p = obtainStyledAttributes2.getColor(C8607R.styleable.PagerSlidingTabStrip_pstsDividerColor, this.f37456p);
        this.f37461u = obtainStyledAttributes2.getDimensionPixelSize(C8607R.styleable.PagerSlidingTabStrip_pstsIndicatorHeight, this.f37461u);
        this.f37462v = obtainStyledAttributes2.getDimensionPixelSize(C8607R.styleable.PagerSlidingTabStrip_pstsUnderlineHeight, this.f37462v);
        this.f37463w = obtainStyledAttributes2.getDimensionPixelSize(C8607R.styleable.PagerSlidingTabStrip_pstsDividerPadding, this.f37463w);
        this.f37464x = obtainStyledAttributes2.getDimensionPixelSize(C8607R.styleable.PagerSlidingTabStrip_pstsTabPaddingLeftRight, this.f37464x);
        this.f37438G = obtainStyledAttributes2.getResourceId(C8607R.styleable.PagerSlidingTabStrip_pstsTabBackground, this.f37438G);
        this.f37458r = obtainStyledAttributes2.getBoolean(C8607R.styleable.PagerSlidingTabStrip_pstsShouldExpand, this.f37458r);
        this.f37460t = obtainStyledAttributes2.getDimensionPixelSize(C8607R.styleable.PagerSlidingTabStrip_pstsScrollOffset, this.f37460t);
        this.f37459s = obtainStyledAttributes2.getBoolean(C8607R.styleable.PagerSlidingTabStrip_pstsTextAllCaps, this.f37459s);
        obtainStyledAttributes2.recycle();
        this.f37452l = new Paint();
        this.f37452l.setAntiAlias(true);
        this.f37452l.setStyle(Paint.Style.FILL);
        this.f37453m = new Paint();
        this.f37453m.setAntiAlias(true);
        this.f37453m.setStrokeWidth(this.f37465y);
        this.f37443c = new LinearLayout.LayoutParams(-2, -1);
        this.f37444d = new LinearLayout.LayoutParams(0, -1, 1.0f);
        if (this.f37439H == null) {
            this.f37439H = getResources().getConfiguration().locale;
        }
    }

    public void setViewPager(ViewPager viewPager) {
        this.f37447g = viewPager;
        if (viewPager.getAdapter() != null) {
            viewPager.setOnPageChangeListener(this.f37445e);
            m35249a();
            return;
        }
        throw new IllegalStateException("ViewPager does not have adapter instance.");
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.f37442a = onPageChangeListener;
    }

    /* renamed from: a */
    public void m35249a() {
        this.f37446f.removeAllViews();
        this.f37448h = this.f37447g.getAdapter().getCount();
        for (int i = 0; i < this.f37448h; i++) {
            if (this.f37447g.getAdapter() instanceof AbstractC10957a) {
                m35248a(i, ((AbstractC10957a) this.f37447g.getAdapter()).m35232a(i));
            } else {
                m35246a(i, this.f37447g.getAdapter().getPageTitle(i).toString());
            }
        }
        m35237c();
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.one.cucumber.widget.PagerSlidingTabStrip.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                PagerSlidingTabStrip.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
                pagerSlidingTabStrip.f37449i = pagerSlidingTabStrip.f37447g.getCurrentItem();
                PagerSlidingTabStrip pagerSlidingTabStrip2 = PagerSlidingTabStrip.this;
                pagerSlidingTabStrip2.m35240b(pagerSlidingTabStrip2.f37449i, 0);
            }
        });
    }

    /* renamed from: a */
    private void m35246a(int i, String str) {
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(17);
        textView.setSingleLine();
        m35247a(i, textView);
    }

    /* renamed from: a */
    private void m35248a(int i, int i2) {
        ImageButton imageButton = new ImageButton(getContext());
        imageButton.setImageResource(i2);
        m35247a(i, imageButton);
    }

    /* renamed from: a */
    private void m35247a(final int i, View view) {
        LinearLayout.LayoutParams layoutParams;
        view.setFocusable(true);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.PagerSlidingTabStrip.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                PagerSlidingTabStrip.this.f37447g.setCurrentItem(i);
            }
        });
        int i2 = this.f37464x;
        view.setPadding(i2, 0, i2, 0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.f37441J / this.f37448h, -1, 1.0f);
        if (this.f37458r) {
            layoutParams = this.f37444d;
        } else {
            layoutParams = this.f37443c;
        }
        if (!this.f37457q) {
            layoutParams2 = layoutParams;
        }
        this.f37446f.addView(view, i, layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m35237c() {
        for (int i = 0; i < this.f37448h; i++) {
            View childAt = this.f37446f.getChildAt(i);
            childAt.setBackgroundResource(this.f37438G);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                textView.setTextSize(0, this.f37466z);
                textView.setTextColor(this.f37432A);
                if (this.f37459s) {
                    if (Build.VERSION.SDK_INT >= 14) {
                        textView.setAllCaps(true);
                    } else {
                        textView.setText(textView.getText().toString().toUpperCase(this.f37439H));
                    }
                }
                if (i == this.f37450j) {
                    textView.setTextColor(this.f37433B);
                    textView.setTypeface(this.f37434C, this.f37436E);
                } else {
                    textView.setTypeface(this.f37434C, this.f37435D);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m35240b(int i, int i2) {
        if (this.f37448h != 0) {
            int left = this.f37446f.getChildAt(i).getLeft() + i2;
            if (i > 0 || i2 > 0) {
                left -= this.f37460t;
            }
            if (left != this.f37437F) {
                this.f37437F = left;
                scrollTo(left, 0);
            }
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        View childAt;
        super.onDraw(canvas);
        if (!(isInEditMode() || this.f37448h == 0)) {
            int height = getHeight();
            this.f37452l.setColor(this.f37455o);
            canvas.drawRect(0.0f, height - this.f37462v, this.f37446f.getWidth(), height, this.f37452l);
            this.f37452l.setColor(this.f37454n);
            View childAt2 = this.f37446f.getChildAt(this.f37449i);
            float left = childAt2.getLeft() + (childAt2.getWidth() / 3);
            float right = childAt2.getRight() - (childAt2.getWidth() / 3);
            if (this.f37451k > 0.0f && (i = this.f37449i) < this.f37448h - 1) {
                float right2 = this.f37446f.getChildAt(i + 1).getRight() - (childAt2.getWidth() / 3);
                float f = this.f37451k;
                left = ((childAt.getLeft() + (childAt2.getWidth() / 3)) * f) + ((1.0f - f) * left);
                right = (right2 * f) + ((1.0f - f) * right);
            }
            canvas.drawRect(left, height - this.f37461u, right, height - 3, this.f37452l);
            this.f37453m.setColor(this.f37456p);
            for (int i2 = 0; i2 < this.f37448h - 1; i2++) {
                View childAt3 = this.f37446f.getChildAt(i2);
                canvas.drawLine(childAt3.getRight(), this.f37463w, childAt3.getRight(), height - this.f37463w, this.f37453m);
            }
        }
    }

    /* renamed from: com.one.cucumber.widget.PagerSlidingTabStrip$b */
    /* loaded from: classes4.dex */
    private class C10958b implements ViewPager.OnPageChangeListener {
        private C10958b() {
        }

        @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            PagerSlidingTabStrip.this.f37449i = i;
            PagerSlidingTabStrip.this.f37451k = f;
            PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
            pagerSlidingTabStrip.m35240b(i, (int) (pagerSlidingTabStrip.f37446f.getChildAt(i).getWidth() * f));
            PagerSlidingTabStrip.this.invalidate();
            if (PagerSlidingTabStrip.this.f37442a != null) {
                PagerSlidingTabStrip.this.f37442a.onPageScrolled(i, f, i2);
            }
        }

        @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            if (i == 0) {
                PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
                pagerSlidingTabStrip.m35240b(pagerSlidingTabStrip.f37447g.getCurrentItem(), 0);
            }
            if (PagerSlidingTabStrip.this.f37442a != null) {
                PagerSlidingTabStrip.this.f37442a.onPageScrollStateChanged(i);
            }
        }

        @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            PagerSlidingTabStrip.this.f37450j = i;
            PagerSlidingTabStrip.this.m35237c();
            if (PagerSlidingTabStrip.this.f37442a != null) {
                PagerSlidingTabStrip.this.f37442a.onPageSelected(i);
            }
        }
    }

    public void setIndicatorColor(int i) {
        this.f37454n = i;
        invalidate();
    }

    public void setIndicatorColorResource(int i) {
        this.f37454n = getResources().getColor(i);
        invalidate();
    }

    public int getIndicatorColor() {
        return this.f37454n;
    }

    public void setIndicatorHeight(int i) {
        this.f37461u = i;
        invalidate();
    }

    public int getIndicatorHeight() {
        return this.f37461u;
    }

    public void setUnderlineColor(int i) {
        this.f37455o = i;
        invalidate();
    }

    public void setUnderlineColorResource(int i) {
        this.f37455o = getResources().getColor(i);
        invalidate();
    }

    public int getUnderlineColor() {
        return this.f37455o;
    }

    public void setDividerColor(int i) {
        this.f37456p = i;
        invalidate();
    }

    public void setDividerColorResource(int i) {
        this.f37456p = getResources().getColor(i);
        invalidate();
    }

    public int getDividerColor() {
        return this.f37456p;
    }

    public void setUnderlineHeight(int i) {
        this.f37462v = i;
        invalidate();
    }

    public int getUnderlineHeight() {
        return this.f37462v;
    }

    public void setDividerPadding(int i) {
        this.f37463w = i;
        invalidate();
    }

    public int getDividerPadding() {
        return this.f37463w;
    }

    public void setScrollOffset(int i) {
        this.f37460t = i;
        invalidate();
    }

    public int getScrollOffset() {
        return this.f37460t;
    }

    public void setShouldExpand(boolean z) {
        this.f37458r = z;
        m35249a();
    }

    public boolean getShouldExpand() {
        return this.f37458r;
    }

    /* renamed from: b */
    public boolean m35241b() {
        return this.f37459s;
    }

    public void setAllCaps(boolean z) {
        this.f37459s = z;
    }

    public void setTextSize(int i) {
        this.f37466z = i;
        m35237c();
    }

    public int getTextSize() {
        return this.f37466z;
    }

    public void setTextColor(int i) {
        this.f37432A = i;
        m35237c();
    }

    public void setTextColorResource(int i) {
        this.f37432A = getResources().getColor(i);
        m35237c();
    }

    public int getTextColor() {
        return this.f37432A;
    }

    public void setSelectedTextColor(int i) {
        this.f37433B = i;
        m35237c();
    }

    public void setSelectedTextColorResource(int i) {
        this.f37433B = getResources().getColor(i);
        m35237c();
    }

    public int getSelectedTextColor() {
        return this.f37433B;
    }

    public void setTypeface(Typeface typeface, int i) {
        this.f37434C = typeface;
        this.f37435D = i;
        m35237c();
    }

    public void setSelectedTypeface(Typeface typeface, int i) {
        this.f37434C = typeface;
        this.f37436E = i;
        m35237c();
    }

    public void setTabBackground(int i) {
        this.f37438G = i;
        m35237c();
    }

    public int getTabBackground() {
        return this.f37438G;
    }

    public void setTabPaddingLeftRight(int i) {
        this.f37464x = i;
        m35237c();
    }

    public int getTabPaddingLeftRight() {
        return this.f37464x;
    }

    public void setIsShowAllTabs(boolean z) {
        this.f37457q = z;
        m35249a();
    }

    public boolean getIsShowAllTabs() {
        return this.f37457q;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f37449i = savedState.f37470a;
        requestLayout();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f37470a = this.f37449i;
        return savedState;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.one.cucumber.widget.PagerSlidingTabStrip.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        int f37470a;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f37470a = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f37470a);
        }
    }
}
