package com.google.android.material.tabs;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.BoolRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.h0;
import androidx.core.i.h;
import androidx.core.view.ViewCompat;
import androidx.core.view.a0;
import androidx.core.view.m;
import androidx.core.widget.TextViewCompat;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.R;
import com.google.android.material.internal.k;
import com.google.android.material.internal.l;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

@ViewPager.DecorView
/* loaded from: classes.dex */
public class TabLayout extends HorizontalScrollView {
    @Dimension(unit = 0)
    private static final int c1 = 72;
    @Dimension(unit = 0)
    static final int d1 = 8;
    @Dimension(unit = 0)
    private static final int e1 = 48;
    @Dimension(unit = 0)
    private static final int f1 = 56;
    @Dimension(unit = 0)
    private static final int g1 = 24;
    @Dimension(unit = 0)
    static final int h1 = 16;
    private static final int i1 = -1;
    private static final int j1 = 300;
    private static final h.a<g> k1 = new h.c(16);
    public static final int l1 = 0;
    public static final int m1 = 1;
    public static final int n1 = 0;
    public static final int o1 = 1;
    public static final int p1 = 0;
    public static final int q1 = 1;
    public static final int r1 = 2;
    public static final int s1 = 3;
    @Nullable
    Drawable A0;
    PorterDuff.Mode B0;
    float C0;
    float D0;
    final int E0;
    int F0;
    private final int G0;
    private final int H0;
    private final int I0;
    private int J0;
    int K0;
    int L0;
    int M0;
    int N0;
    boolean O0;
    boolean P0;
    boolean Q0;
    private c R0;
    private final ArrayList<c> S0;
    private c T0;
    private ValueAnimator U0;
    ViewPager V0;
    private androidx.viewpager.widget.a W0;
    private DataSetObserver X0;
    private h Y0;
    private b Z0;
    private boolean a1;
    private final h.a<i> b1;
    private final ArrayList<g> o0;
    private g p0;
    private final RectF q0;
    private final f r0;
    int s0;
    int t0;
    int u0;
    int v0;
    int w0;
    ColorStateList x0;
    ColorStateList y0;
    ColorStateList z0;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface Mode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface TabGravity {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface TabIndicatorGravity {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    /* loaded from: classes.dex */
    public interface c<T extends g> {
        void a(T t);

        void b(T t);

        void c(T t);
    }

    /* loaded from: classes.dex */
    public interface d extends c<g> {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class e extends DataSetObserver {
        e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.g();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.g();
        }
    }

    /* loaded from: classes.dex */
    public static class g {
        public static final int i = -1;

        /* renamed from: a  reason: collision with root package name */
        private Object f6957a;

        /* renamed from: b  reason: collision with root package name */
        private Drawable f6958b;

        /* renamed from: c  reason: collision with root package name */
        private CharSequence f6959c;

        /* renamed from: d  reason: collision with root package name */
        private CharSequence f6960d;
        private int e = -1;
        private View f;
        public TabLayout g;
        public i h;

        @Nullable
        public Drawable c() {
            return this.f6958b;
        }

        public int d() {
            return this.e;
        }

        @Nullable
        public Object e() {
            return this.f6957a;
        }

        @Nullable
        public CharSequence f() {
            return this.f6959c;
        }

        public boolean g() {
            TabLayout tabLayout = this.g;
            if (tabLayout != null) {
                return tabLayout.getSelectedTabPosition() == this.e;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        void h() {
            this.g = null;
            this.h = null;
            this.f6957a = null;
            this.f6958b = null;
            this.f6959c = null;
            this.f6960d = null;
            this.e = -1;
            this.f = null;
        }

        public void i() {
            TabLayout tabLayout = this.g;
            if (tabLayout != null) {
                tabLayout.d(this);
                return;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        void j() {
            i iVar = this.h;
            if (iVar != null) {
                iVar.c();
            }
        }

        @NonNull
        public g a(@Nullable Object obj) {
            this.f6957a = obj;
            return this;
        }

        @Nullable
        public View b() {
            return this.f;
        }

        @NonNull
        public g c(@DrawableRes int i2) {
            TabLayout tabLayout = this.g;
            if (tabLayout != null) {
                return a(androidx.appcompat.a.a.a.c(tabLayout.getContext(), i2));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        void d(int i2) {
            this.e = i2;
        }

        @NonNull
        public g e(@StringRes int i2) {
            TabLayout tabLayout = this.g;
            if (tabLayout != null) {
                return b(tabLayout.getResources().getText(i2));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @NonNull
        public g a(@Nullable View view) {
            this.f = view;
            j();
            return this;
        }

        @NonNull
        public g b(@LayoutRes int i2) {
            return a(LayoutInflater.from(this.h.getContext()).inflate(i2, (ViewGroup) this.h, false));
        }

        @NonNull
        public g a(@Nullable Drawable drawable) {
            this.f6958b = drawable;
            j();
            return this;
        }

        @NonNull
        public g b(@Nullable CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f6960d) && !TextUtils.isEmpty(charSequence)) {
                this.h.setContentDescription(charSequence);
            }
            this.f6959c = charSequence;
            j();
            return this;
        }

        @NonNull
        public g a(@StringRes int i2) {
            TabLayout tabLayout = this.g;
            if (tabLayout != null) {
                return a(tabLayout.getResources().getText(i2));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @NonNull
        public g a(@Nullable CharSequence charSequence) {
            this.f6960d = charSequence;
            j();
            return this;
        }

        @Nullable
        public CharSequence a() {
            i iVar = this.h;
            if (iVar == null) {
                return null;
            }
            return iVar.getContentDescription();
        }
    }

    /* loaded from: classes.dex */
    public static class h implements ViewPager.h {
        private final WeakReference<TabLayout> o0;
        private int p0;
        private int q0;

        public h(TabLayout tabLayout) {
            this.o0 = new WeakReference<>(tabLayout);
        }

        void a() {
            this.q0 = 0;
            this.p0 = 0;
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrollStateChanged(int i) {
            this.p0 = this.q0;
            this.q0 = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrolled(int i, float f, int i2) {
            TabLayout tabLayout = this.o0.get();
            if (tabLayout != null) {
                boolean z = false;
                boolean z2 = this.q0 != 2 || this.p0 == 1;
                if (!(this.q0 == 2 && this.p0 == 0)) {
                    z = true;
                }
                tabLayout.a(i, f, z2, z);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageSelected(int i) {
            TabLayout tabLayout = this.o0.get();
            if (tabLayout != null && tabLayout.getSelectedTabPosition() != i && i < tabLayout.getTabCount()) {
                int i2 = this.q0;
                tabLayout.b(tabLayout.b(i), i2 == 0 || (i2 == 2 && this.p0 == 0));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class i extends LinearLayout {
        private g o0;
        private TextView p0;
        private ImageView q0;
        private View r0;
        private TextView s0;
        private ImageView t0;
        @Nullable
        private Drawable u0;
        private int v0 = 2;

        public i(Context context) {
            super(context);
            a(context);
            ViewCompat.b(this, TabLayout.this.s0, TabLayout.this.t0, TabLayout.this.u0, TabLayout.this.v0);
            setGravity(17);
            setOrientation(!TabLayout.this.O0 ? 1 : 0);
            setClickable(true);
            ViewCompat.a(this, a0.a(getContext(), 1002));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int e() {
            View[] viewArr;
            int i = 0;
            int i2 = 0;
            boolean z = false;
            for (View view : new View[]{this.p0, this.q0, this.r0}) {
                if (view != null && view.getVisibility() == 0) {
                    i2 = z ? Math.min(i2, view.getLeft()) : view.getLeft();
                    i = z ? Math.max(i, view.getRight()) : view.getRight();
                    z = true;
                }
            }
            return i - i2;
        }

        void b() {
            a((g) null);
            setSelected(false);
        }

        final void c() {
            g gVar = this.o0;
            Drawable drawable = null;
            View b2 = gVar != null ? gVar.b() : null;
            if (b2 != null) {
                ViewParent parent = b2.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(b2);
                    }
                    addView(b2);
                }
                this.r0 = b2;
                TextView textView = this.p0;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.q0;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.q0.setImageDrawable(null);
                }
                this.s0 = (TextView) b2.findViewById(16908308);
                TextView textView2 = this.s0;
                if (textView2 != null) {
                    this.v0 = TextViewCompat.k(textView2);
                }
                this.t0 = (ImageView) b2.findViewById(16908294);
            } else {
                View view = this.r0;
                if (view != null) {
                    removeView(view);
                    this.r0 = null;
                }
                this.s0 = null;
                this.t0 = null;
            }
            boolean z = false;
            if (this.r0 == null) {
                if (this.q0 == null) {
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(R.layout.design_layout_tab_icon, (ViewGroup) this, false);
                    addView(imageView2, 0);
                    this.q0 = imageView2;
                }
                if (!(gVar == null || gVar.c() == null)) {
                    drawable = androidx.core.graphics.drawable.a.i(gVar.c()).mutate();
                }
                if (drawable != null) {
                    androidx.core.graphics.drawable.a.a(drawable, TabLayout.this.y0);
                    PorterDuff.Mode mode = TabLayout.this.B0;
                    if (mode != null) {
                        androidx.core.graphics.drawable.a.a(drawable, mode);
                    }
                }
                if (this.p0 == null) {
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.design_layout_tab_text, (ViewGroup) this, false);
                    addView(textView3);
                    this.p0 = textView3;
                    this.v0 = TextViewCompat.k(this.p0);
                }
                TextViewCompat.e(this.p0, TabLayout.this.w0);
                ColorStateList colorStateList = TabLayout.this.x0;
                if (colorStateList != null) {
                    this.p0.setTextColor(colorStateList);
                }
                a(this.p0, this.q0);
            } else if (!(this.s0 == null && this.t0 == null)) {
                a(this.s0, this.t0);
            }
            if (gVar != null && !TextUtils.isEmpty(gVar.f6960d)) {
                setContentDescription(gVar.f6960d);
            }
            if (gVar != null && gVar.g()) {
                z = true;
            }
            setSelected(z);
        }

        final void d() {
            setOrientation(!TabLayout.this.O0 ? 1 : 0);
            if (this.s0 == null && this.t0 == null) {
                a(this.p0, this.q0);
            } else {
                a(this.s0, this.t0);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.u0;
            boolean z = false;
            if (drawable != null && drawable.isStateful()) {
                z = false | this.u0.setState(drawableState);
            }
            if (z) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName(ActionBar.c.class.getName());
        }

        @Override // android.view.View
        @TargetApi(14)
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(ActionBar.c.class.getName());
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i = View.MeasureSpec.makeMeasureSpec(TabLayout.this.F0, Integer.MIN_VALUE);
            }
            super.onMeasure(i, i2);
            if (this.p0 != null) {
                float f = TabLayout.this.C0;
                int i3 = this.v0;
                ImageView imageView = this.q0;
                boolean z = true;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.p0;
                    if (textView != null && textView.getLineCount() > 1) {
                        f = TabLayout.this.D0;
                    }
                } else {
                    i3 = 1;
                }
                float textSize = this.p0.getTextSize();
                int lineCount = this.p0.getLineCount();
                int k = TextViewCompat.k(this.p0);
                int i4 = (f > textSize ? 1 : (f == textSize ? 0 : -1));
                if (i4 != 0 || (k >= 0 && i3 != k)) {
                    if (TabLayout.this.N0 == 1 && i4 > 0 && lineCount == 1 && ((layout = this.p0.getLayout()) == null || a(layout, 0, f) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        z = false;
                    }
                    if (z) {
                        this.p0.setTextSize(0, f);
                        this.p0.setMaxLines(i3);
                        super.onMeasure(i, i2);
                    }
                }
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean performClick = super.performClick();
            if (this.o0 == null) {
                return performClick;
            }
            if (!performClick) {
                playSoundEffect(0);
            }
            this.o0.i();
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            boolean z2 = isSelected() != z;
            super.setSelected(z);
            if (z2 && z && Build.VERSION.SDK_INT < 16) {
                sendAccessibilityEvent(4);
            }
            TextView textView = this.p0;
            if (textView != null) {
                textView.setSelected(z);
            }
            ImageView imageView = this.q0;
            if (imageView != null) {
                imageView.setSelected(z);
            }
            View view = this.r0;
            if (view != null) {
                view.setSelected(z);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [android.graphics.drawable.RippleDrawable] */
        /* JADX WARN: Type inference failed for: r2v3, types: [android.graphics.drawable.LayerDrawable] */
        public void a(Context context) {
            int i = TabLayout.this.E0;
            GradientDrawable gradientDrawable = null;
            if (i != 0) {
                this.u0 = androidx.appcompat.a.a.a.c(context, i);
                Drawable drawable = this.u0;
                if (drawable != null && drawable.isStateful()) {
                    this.u0.setState(getDrawableState());
                }
            } else {
                this.u0 = null;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(0);
            if (TabLayout.this.z0 != null) {
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setCornerRadius(1.0E-5f);
                gradientDrawable3.setColor(-1);
                ColorStateList a2 = com.google.android.material.g.a.a(TabLayout.this.z0);
                if (Build.VERSION.SDK_INT >= 21) {
                    if (TabLayout.this.Q0) {
                        gradientDrawable2 = null;
                    }
                    if (!TabLayout.this.Q0) {
                        gradientDrawable = gradientDrawable3;
                    }
                    gradientDrawable2 = new RippleDrawable(a2, gradientDrawable2, gradientDrawable);
                } else {
                    Drawable i2 = androidx.core.graphics.drawable.a.i(gradientDrawable3);
                    androidx.core.graphics.drawable.a.a(i2, a2);
                    gradientDrawable2 = new LayerDrawable(new Drawable[]{gradientDrawable2, i2});
                }
            }
            ViewCompat.a(this, gradientDrawable2);
            TabLayout.this.invalidate();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(Canvas canvas) {
            Drawable drawable = this.u0;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.u0.draw(canvas);
            }
        }

        void a(@Nullable g gVar) {
            if (gVar != this.o0) {
                this.o0 = gVar;
                c();
            }
        }

        private void a(@Nullable TextView textView, @Nullable ImageView imageView) {
            g gVar = this.o0;
            Drawable mutate = (gVar == null || gVar.c() == null) ? null : androidx.core.graphics.drawable.a.i(this.o0.c()).mutate();
            g gVar2 = this.o0;
            CharSequence f = gVar2 != null ? gVar2.f() : null;
            if (imageView != null) {
                if (mutate != null) {
                    imageView.setImageDrawable(mutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean z = !TextUtils.isEmpty(f);
            if (textView != null) {
                if (z) {
                    textView.setText(f);
                    textView.setVisibility(0);
                    setVisibility(0);
                } else {
                    textView.setVisibility(8);
                    textView.setText((CharSequence) null);
                }
            }
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int a2 = (!z || imageView.getVisibility() != 0) ? 0 : TabLayout.this.a(8);
                if (TabLayout.this.O0) {
                    if (a2 != m.b(marginLayoutParams)) {
                        m.c(marginLayoutParams, a2);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (a2 != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = a2;
                    m.c(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            g gVar3 = this.o0;
            CharSequence charSequence = gVar3 != null ? gVar3.f6960d : null;
            if (z) {
                charSequence = null;
            }
            h0.a(this, charSequence);
        }

        public g a() {
            return this.o0;
        }

        private float a(Layout layout, int i, float f) {
            return layout.getLineWidth(i) * (f / layout.getPaint().getTextSize());
        }
    }

    /* loaded from: classes.dex */
    public static class j implements d {

        /* renamed from: a  reason: collision with root package name */
        private final ViewPager f6961a;

        public j(ViewPager viewPager) {
            this.f6961a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(g gVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void b(g gVar) {
            this.f6961a.setCurrentItem(gVar.d());
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void c(g gVar) {
        }
    }

    public TabLayout(Context context) {
        this(context, null);
    }

    @Dimension(unit = 0)
    private int getDefaultHeight() {
        int size = this.o0.size();
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                g gVar = this.o0.get(i2);
                if (gVar != null && gVar.c() != null && !TextUtils.isEmpty(gVar.f())) {
                    z = true;
                    break;
                }
                i2++;
            } else {
                break;
            }
        }
        return (!z || this.O0) ? 48 : 72;
    }

    private int getTabMinWidth() {
        int i2 = this.G0;
        if (i2 != -1) {
            return i2;
        }
        if (this.N0 == 0) {
            return this.I0;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.r0.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void i(@NonNull g gVar) {
        for (int size = this.S0.size() - 1; size >= 0; size--) {
            this.S0.get(size).c(gVar);
        }
    }

    private LinearLayout.LayoutParams j() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        a(layoutParams);
        return layoutParams;
    }

    private void k() {
        if (this.U0 == null) {
            this.U0 = new ValueAnimator();
            this.U0.setInterpolator(com.google.android.material.a.a.f6757b);
            this.U0.setDuration(this.L0);
            this.U0.addUpdateListener(new a());
        }
    }

    private void l() {
        int size = this.o0.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.o0.get(i2).j();
        }
    }

    private void setSelectedTabView(int i2) {
        int childCount = this.r0.getChildCount();
        if (i2 < childCount) {
            int i3 = 0;
            while (i3 < childCount) {
                View childAt = this.r0.getChildAt(i3);
                boolean z = true;
                childAt.setSelected(i3 == i2);
                if (i3 != i2) {
                    z = false;
                }
                childAt.setActivated(z);
                i3++;
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        a(view);
    }

    public void b(@NonNull c cVar) {
        this.S0.remove(cVar);
    }

    public void c(g gVar) {
        if (gVar.g == this) {
            c(gVar.d());
            return;
        }
        throw new IllegalArgumentException("Tab does not belong to this TabLayout.");
    }

    public boolean d() {
        return this.O0;
    }

    public boolean e() {
        return this.P0;
    }

    @NonNull
    public g f() {
        g b2 = b();
        b2.g = this;
        b2.h = f(b2);
        return b2;
    }

    void g() {
        int currentItem;
        h();
        androidx.viewpager.widget.a aVar = this.W0;
        if (aVar != null) {
            int a2 = aVar.a();
            for (int i2 = 0; i2 < a2; i2++) {
                a(f().b(this.W0.a(i2)), false);
            }
            ViewPager viewPager = this.V0;
            if (viewPager != null && a2 > 0 && (currentItem = viewPager.getCurrentItem()) != getSelectedTabPosition() && currentItem < getTabCount()) {
                d(b(currentItem));
            }
        }
    }

    public int getSelectedTabPosition() {
        g gVar = this.p0;
        if (gVar != null) {
            return gVar.d();
        }
        return -1;
    }

    public int getTabCount() {
        return this.o0.size();
    }

    public int getTabGravity() {
        return this.K0;
    }

    @Nullable
    public ColorStateList getTabIconTint() {
        return this.y0;
    }

    public int getTabIndicatorGravity() {
        return this.M0;
    }

    int getTabMaxWidth() {
        return this.F0;
    }

    public int getTabMode() {
        return this.N0;
    }

    @Nullable
    public ColorStateList getTabRippleColor() {
        return this.z0;
    }

    @Nullable
    public Drawable getTabSelectedIndicator() {
        return this.A0;
    }

    @Nullable
    public ColorStateList getTabTextColors() {
        return this.x0;
    }

    public void h() {
        for (int childCount = this.r0.getChildCount() - 1; childCount >= 0; childCount--) {
            e(childCount);
        }
        Iterator<g> it = this.o0.iterator();
        while (it.hasNext()) {
            g next = it.next();
            it.remove();
            next.h();
            b(next);
        }
        this.p0 = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.V0 == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                a((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.a1) {
            setupWithViewPager(null);
            this.a1 = false;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        for (int i2 = 0; i2 < this.r0.getChildCount(); i2++) {
            View childAt = this.r0.getChildAt(i2);
            if (childAt instanceof i) {
                ((i) childAt).a(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i2, int i3) {
        int a2 = a(getDefaultHeight()) + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i3);
        if (mode == Integer.MIN_VALUE) {
            i3 = View.MeasureSpec.makeMeasureSpec(Math.min(a2, View.MeasureSpec.getSize(i3)), 1073741824);
        } else if (mode == 0) {
            i3 = View.MeasureSpec.makeMeasureSpec(a2, 1073741824);
        }
        int size = View.MeasureSpec.getSize(i2);
        if (View.MeasureSpec.getMode(i2) != 0) {
            int i4 = this.H0;
            if (i4 <= 0) {
                i4 = size - a(56);
            }
            this.F0 = i4;
        }
        super.onMeasure(i2, i3);
        if (getChildCount() == 1) {
            boolean z = false;
            View childAt = getChildAt(0);
            int i5 = this.N0;
            if (i5 == 0 ? childAt.getMeasuredWidth() < getMeasuredWidth() : !(i5 != 1 || childAt.getMeasuredWidth() == getMeasuredWidth())) {
                z = true;
            }
            if (z) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), HorizontalScrollView.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom(), childAt.getLayoutParams().height));
            }
        }
    }

    public void setInlineLabel(boolean z) {
        if (this.O0 != z) {
            this.O0 = z;
            for (int i2 = 0; i2 < this.r0.getChildCount(); i2++) {
                View childAt = this.r0.getChildAt(i2);
                if (childAt instanceof i) {
                    ((i) childAt).d();
                }
            }
            i();
        }
    }

    public void setInlineLabelResource(@BoolRes int i2) {
        setInlineLabel(getResources().getBoolean(i2));
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable c cVar) {
        c cVar2 = this.R0;
        if (cVar2 != null) {
            b(cVar2);
        }
        this.R0 = cVar;
        if (cVar != null) {
            a(cVar);
        }
    }

    void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        k();
        this.U0.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(@Nullable Drawable drawable) {
        if (this.A0 != drawable) {
            this.A0 = drawable;
            ViewCompat.x0(this.r0);
        }
    }

    public void setSelectedTabIndicatorColor(@ColorInt int i2) {
        this.r0.a(i2);
    }

    public void setSelectedTabIndicatorGravity(int i2) {
        if (this.M0 != i2) {
            this.M0 = i2;
            ViewCompat.x0(this.r0);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i2) {
        this.r0.b(i2);
    }

    public void setTabGravity(int i2) {
        if (this.K0 != i2) {
            this.K0 = i2;
            i();
        }
    }

    public void setTabIconTint(@Nullable ColorStateList colorStateList) {
        if (this.y0 != colorStateList) {
            this.y0 = colorStateList;
            l();
        }
    }

    public void setTabIconTintResource(@ColorRes int i2) {
        setTabIconTint(androidx.appcompat.a.a.a.b(getContext(), i2));
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.P0 = z;
        ViewCompat.x0(this.r0);
    }

    public void setTabMode(int i2) {
        if (i2 != this.N0) {
            this.N0 = i2;
            i();
        }
    }

    public void setTabRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.z0 != colorStateList) {
            this.z0 = colorStateList;
            for (int i2 = 0; i2 < this.r0.getChildCount(); i2++) {
                View childAt = this.r0.getChildAt(i2);
                if (childAt instanceof i) {
                    ((i) childAt).a(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(@ColorRes int i2) {
        setTabRippleColor(androidx.appcompat.a.a.a.b(getContext(), i2));
    }

    public void setTabTextColors(@Nullable ColorStateList colorStateList) {
        if (this.x0 != colorStateList) {
            this.x0 = colorStateList;
            l();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(@Nullable androidx.viewpager.widget.a aVar) {
        a(aVar, false);
    }

    public void setUnboundedRipple(boolean z) {
        if (this.Q0 != z) {
            this.Q0 = z;
            for (int i2 = 0; i2 < this.r0.getChildCount(); i2++) {
                View childAt = this.r0.getChildAt(i2);
                if (childAt instanceof i) {
                    ((i) childAt).a(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(@BoolRes int i2) {
        setUnboundedRipple(getResources().getBoolean(i2));
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager) {
        a(viewPager, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b implements ViewPager.g {
        private boolean o0;

        b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.g
        public void a(@NonNull ViewPager viewPager, @Nullable androidx.viewpager.widget.a aVar, @Nullable androidx.viewpager.widget.a aVar2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.V0 == viewPager) {
                tabLayout.a(aVar2, this.o0);
            }
        }

        void a(boolean z) {
            this.o0 = z;
        }
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.tabStyle);
    }

    private void d(int i2) {
        if (i2 != -1) {
            if (getWindowToken() == null || !ViewCompat.q0(this) || this.r0.a()) {
                a(i2, 0.0f, true);
                return;
            }
            int scrollX = getScrollX();
            int a2 = a(i2, 0.0f);
            if (scrollX != a2) {
                k();
                this.U0.setIntValues(scrollX, a2);
                this.U0.start();
            }
            this.r0.a(i2, this.L0);
        }
    }

    private void e(g gVar) {
        this.r0.addView(gVar.h, gVar.d(), j());
    }

    public void a(int i2, float f2, boolean z) {
        a(i2, f2, z, true);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i2) {
        a(view);
    }

    protected g b() {
        g a2 = k1.a();
        return a2 == null ? new g() : a2;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class f extends LinearLayout {
        private int o0;
        float s0;
        private ValueAnimator w0;
        int r0 = -1;
        private int t0 = -1;
        private int u0 = -1;
        private int v0 = -1;
        private final Paint p0 = new Paint();
        private final GradientDrawable q0 = new GradientDrawable();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ int o0;
            final /* synthetic */ int p0;
            final /* synthetic */ int q0;
            final /* synthetic */ int r0;

            a(int i, int i2, int i3, int i4) {
                this.o0 = i;
                this.p0 = i2;
                this.q0 = i3;
                this.r0 = i4;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float animatedFraction = valueAnimator.getAnimatedFraction();
                f.this.b(com.google.android.material.a.a.a(this.o0, this.p0, animatedFraction), com.google.android.material.a.a.a(this.q0, this.r0, animatedFraction));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class b extends AnimatorListenerAdapter {
            final /* synthetic */ int o0;

            b(int i) {
                this.o0 = i;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                f fVar = f.this;
                fVar.r0 = this.o0;
                fVar.s0 = 0.0f;
            }
        }

        f(Context context) {
            super(context);
            setWillNotDraw(false);
        }

        private void c() {
            int i;
            int i2;
            View childAt = getChildAt(this.r0);
            if (childAt == null || childAt.getWidth() <= 0) {
                i2 = -1;
                i = -1;
            } else {
                i2 = childAt.getLeft();
                i = childAt.getRight();
                TabLayout tabLayout = TabLayout.this;
                if (!tabLayout.P0 && (childAt instanceof i)) {
                    a((i) childAt, tabLayout.q0);
                    i2 = (int) TabLayout.this.q0.left;
                    i = (int) TabLayout.this.q0.right;
                }
                if (this.s0 > 0.0f && this.r0 < getChildCount() - 1) {
                    View childAt2 = getChildAt(this.r0 + 1);
                    int left = childAt2.getLeft();
                    int right = childAt2.getRight();
                    TabLayout tabLayout2 = TabLayout.this;
                    if (!tabLayout2.P0 && (childAt2 instanceof i)) {
                        a((i) childAt2, tabLayout2.q0);
                        left = (int) TabLayout.this.q0.left;
                        right = (int) TabLayout.this.q0.right;
                    }
                    float f = this.s0;
                    i2 = (int) ((left * f) + ((1.0f - f) * i2));
                    i = (int) ((right * f) + ((1.0f - f) * i));
                }
            }
            b(i2, i);
        }

        void a(int i) {
            if (this.p0.getColor() != i) {
                this.p0.setColor(i);
                ViewCompat.x0(this);
            }
        }

        void b(int i) {
            if (this.o0 != i) {
                this.o0 = i;
                ViewCompat.x0(this);
            }
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            Drawable drawable = TabLayout.this.A0;
            int i = 0;
            int intrinsicHeight = drawable != null ? drawable.getIntrinsicHeight() : 0;
            int i2 = this.o0;
            if (i2 >= 0) {
                intrinsicHeight = i2;
            }
            int i3 = TabLayout.this.M0;
            if (i3 == 0) {
                i = getHeight() - intrinsicHeight;
                intrinsicHeight = getHeight();
            } else if (i3 == 1) {
                i = (getHeight() - intrinsicHeight) / 2;
                intrinsicHeight = (getHeight() + intrinsicHeight) / 2;
            } else if (i3 != 2) {
                intrinsicHeight = i3 != 3 ? 0 : getHeight();
            }
            int i4 = this.u0;
            if (i4 >= 0 && this.v0 > i4) {
                Drawable drawable2 = TabLayout.this.A0;
                if (drawable2 == null) {
                    drawable2 = this.q0;
                }
                Drawable i5 = androidx.core.graphics.drawable.a.i(drawable2);
                i5.setBounds(this.u0, i, this.v0, intrinsicHeight);
                Paint paint = this.p0;
                if (paint != null) {
                    if (Build.VERSION.SDK_INT == 21) {
                        i5.setColorFilter(paint.getColor(), PorterDuff.Mode.SRC_IN);
                    } else {
                        androidx.core.graphics.drawable.a.b(i5, paint.getColor());
                    }
                }
                i5.draw(canvas);
            }
            super.draw(canvas);
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            ValueAnimator valueAnimator = this.w0;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                c();
                return;
            }
            this.w0.cancel();
            a(this.r0, Math.round((1.0f - this.w0.getAnimatedFraction()) * ((float) this.w0.getDuration())));
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (View.MeasureSpec.getMode(i) == 1073741824) {
                TabLayout tabLayout = TabLayout.this;
                boolean z = true;
                if (tabLayout.N0 == 1 && tabLayout.K0 == 1) {
                    int childCount = getChildCount();
                    int i3 = 0;
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = getChildAt(i4);
                        if (childAt.getVisibility() == 0) {
                            i3 = Math.max(i3, childAt.getMeasuredWidth());
                        }
                    }
                    if (i3 > 0) {
                        if (i3 * childCount <= getMeasuredWidth() - (TabLayout.this.a(16) * 2)) {
                            boolean z2 = false;
                            for (int i5 = 0; i5 < childCount; i5++) {
                                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i5).getLayoutParams();
                                if (layoutParams.width != i3 || layoutParams.weight != 0.0f) {
                                    layoutParams.width = i3;
                                    layoutParams.weight = 0.0f;
                                    z2 = true;
                                }
                            }
                            z = z2;
                        } else {
                            TabLayout tabLayout2 = TabLayout.this;
                            tabLayout2.K0 = 0;
                            tabLayout2.a(false);
                        }
                        if (z) {
                            super.onMeasure(i, i2);
                        }
                    }
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i) {
            super.onRtlPropertiesChanged(i);
            if (Build.VERSION.SDK_INT < 23 && this.t0 != i) {
                requestLayout();
                this.t0 = i;
            }
        }

        boolean a() {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (getChildAt(i).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        float b() {
            return this.r0 + this.s0;
        }

        void b(int i, int i2) {
            if (i != this.u0 || i2 != this.v0) {
                this.u0 = i;
                this.v0 = i2;
                ViewCompat.x0(this);
            }
        }

        void a(int i, float f) {
            ValueAnimator valueAnimator = this.w0;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.w0.cancel();
            }
            this.r0 = i;
            this.s0 = f;
            c();
        }

        void a(int i, int i2) {
            ValueAnimator valueAnimator = this.w0;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.w0.cancel();
            }
            View childAt = getChildAt(i);
            if (childAt == null) {
                c();
                return;
            }
            int left = childAt.getLeft();
            int right = childAt.getRight();
            TabLayout tabLayout = TabLayout.this;
            if (!tabLayout.P0 && (childAt instanceof i)) {
                a((i) childAt, tabLayout.q0);
                left = (int) TabLayout.this.q0.left;
                right = (int) TabLayout.this.q0.right;
            }
            int i3 = this.u0;
            int i4 = this.v0;
            if (i3 != left || i4 != right) {
                ValueAnimator valueAnimator2 = new ValueAnimator();
                this.w0 = valueAnimator2;
                valueAnimator2.setInterpolator(com.google.android.material.a.a.f6757b);
                valueAnimator2.setDuration(i2);
                valueAnimator2.setFloatValues(0.0f, 1.0f);
                valueAnimator2.addUpdateListener(new a(i3, left, i4, right));
                valueAnimator2.addListener(new b(i));
                valueAnimator2.start();
            }
        }

        private void a(i iVar, RectF rectF) {
            int e = iVar.e();
            if (e < TabLayout.this.a(24)) {
                e = TabLayout.this.a(24);
            }
            int left = (iVar.getLeft() + iVar.getRight()) / 2;
            int i = e / 2;
            rectF.set(left - i, 0.0f, left + i, 0.0f);
        }
    }

    /* JADX WARN: Finally extract failed */
    public TabLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.o0 = new ArrayList<>();
        this.q0 = new RectF();
        this.F0 = Integer.MAX_VALUE;
        this.S0 = new ArrayList<>();
        this.b1 = new h.b(12);
        setHorizontalScrollBarEnabled(false);
        this.r0 = new f(context);
        super.addView(this.r0, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray c2 = k.c(context, attributeSet, R.styleable.TabLayout, i2, R.style.Widget_Design_TabLayout, R.styleable.TabLayout_tabTextAppearance);
        this.r0.b(c2.getDimensionPixelSize(R.styleable.TabLayout_tabIndicatorHeight, -1));
        this.r0.a(c2.getColor(R.styleable.TabLayout_tabIndicatorColor, 0));
        setSelectedTabIndicator(com.google.android.material.f.a.b(context, c2, R.styleable.TabLayout_tabIndicator));
        setSelectedTabIndicatorGravity(c2.getInt(R.styleable.TabLayout_tabIndicatorGravity, 0));
        setTabIndicatorFullWidth(c2.getBoolean(R.styleable.TabLayout_tabIndicatorFullWidth, true));
        int dimensionPixelSize = c2.getDimensionPixelSize(R.styleable.TabLayout_tabPadding, 0);
        this.v0 = dimensionPixelSize;
        this.u0 = dimensionPixelSize;
        this.t0 = dimensionPixelSize;
        this.s0 = dimensionPixelSize;
        this.s0 = c2.getDimensionPixelSize(R.styleable.TabLayout_tabPaddingStart, this.s0);
        this.t0 = c2.getDimensionPixelSize(R.styleable.TabLayout_tabPaddingTop, this.t0);
        this.u0 = c2.getDimensionPixelSize(R.styleable.TabLayout_tabPaddingEnd, this.u0);
        this.v0 = c2.getDimensionPixelSize(R.styleable.TabLayout_tabPaddingBottom, this.v0);
        this.w0 = c2.getResourceId(R.styleable.TabLayout_tabTextAppearance, R.style.TextAppearance_Design_Tab);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(this.w0, androidx.appcompat.R.styleable.TextAppearance);
        try {
            this.C0 = obtainStyledAttributes.getDimensionPixelSize(androidx.appcompat.R.styleable.TextAppearance_android_textSize, 0);
            this.x0 = com.google.android.material.f.a.a(context, obtainStyledAttributes, androidx.appcompat.R.styleable.TextAppearance_android_textColor);
            obtainStyledAttributes.recycle();
            if (c2.hasValue(R.styleable.TabLayout_tabTextColor)) {
                this.x0 = com.google.android.material.f.a.a(context, c2, R.styleable.TabLayout_tabTextColor);
            }
            if (c2.hasValue(R.styleable.TabLayout_tabSelectedTextColor)) {
                this.x0 = b(this.x0.getDefaultColor(), c2.getColor(R.styleable.TabLayout_tabSelectedTextColor, 0));
            }
            this.y0 = com.google.android.material.f.a.a(context, c2, R.styleable.TabLayout_tabIconTint);
            this.B0 = l.a(c2.getInt(R.styleable.TabLayout_tabIconTintMode, -1), null);
            this.z0 = com.google.android.material.f.a.a(context, c2, R.styleable.TabLayout_tabRippleColor);
            this.L0 = c2.getInt(R.styleable.TabLayout_tabIndicatorAnimationDuration, 300);
            this.G0 = c2.getDimensionPixelSize(R.styleable.TabLayout_tabMinWidth, -1);
            this.H0 = c2.getDimensionPixelSize(R.styleable.TabLayout_tabMaxWidth, -1);
            this.E0 = c2.getResourceId(R.styleable.TabLayout_tabBackground, 0);
            this.J0 = c2.getDimensionPixelSize(R.styleable.TabLayout_tabContentStart, 0);
            this.N0 = c2.getInt(R.styleable.TabLayout_tabMode, 1);
            this.K0 = c2.getInt(R.styleable.TabLayout_tabGravity, 0);
            this.O0 = c2.getBoolean(R.styleable.TabLayout_tabInlineLabel, false);
            this.Q0 = c2.getBoolean(R.styleable.TabLayout_tabUnboundedRipple, false);
            c2.recycle();
            Resources resources = getResources();
            this.D0 = resources.getDimensionPixelSize(R.dimen.design_tab_text_size_2line);
            this.I0 = resources.getDimensionPixelSize(R.dimen.design_tab_scrollable_min_width);
            i();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    private void i() {
        ViewCompat.b(this.r0, this.N0 == 0 ? Math.max(0, this.J0 - this.s0) : 0, 0, 0, 0);
        int i2 = this.N0;
        if (i2 == 0) {
            this.r0.setGravity(androidx.core.view.h.f1105b);
        } else if (i2 == 1) {
            this.r0.setGravity(1);
        }
        a(true);
    }

    void a(int i2, float f2, boolean z, boolean z2) {
        int round = Math.round(i2 + f2);
        if (round >= 0 && round < this.r0.getChildCount()) {
            if (z2) {
                this.r0.a(i2, f2);
            }
            ValueAnimator valueAnimator = this.U0;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.U0.cancel();
            }
            scrollTo(a(i2, f2), 0);
            if (z) {
                setSelectedTabView(round);
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        a(view);
    }

    private void e(int i2) {
        i iVar = (i) this.r0.getChildAt(i2);
        this.r0.removeViewAt(i2);
        if (iVar != null) {
            iVar.b();
            this.b1.a(iVar);
        }
        requestLayout();
    }

    private i f(@NonNull g gVar) {
        h.a<i> aVar = this.b1;
        i a2 = aVar != null ? aVar.a() : null;
        if (a2 == null) {
            a2 = new i(getContext());
        }
        a2.a(gVar);
        a2.setFocusable(true);
        a2.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(gVar.f6960d)) {
            a2.setContentDescription(gVar.f6959c);
        } else {
            a2.setContentDescription(gVar.f6960d);
        }
        return a2;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        a(view);
    }

    protected boolean b(g gVar) {
        return k1.a(gVar);
    }

    public void c(int i2) {
        g gVar = this.p0;
        int d2 = gVar != null ? gVar.d() : 0;
        e(i2);
        g remove = this.o0.remove(i2);
        if (remove != null) {
            remove.h();
            b(remove);
        }
        int size = this.o0.size();
        for (int i3 = i2; i3 < size; i3++) {
            this.o0.get(i3).d(i3);
        }
        if (d2 == i2) {
            d(this.o0.isEmpty() ? null : this.o0.get(Math.max(0, i2 - 1)));
        }
    }

    public void setSelectedTabIndicator(@DrawableRes int i2) {
        if (i2 != 0) {
            setSelectedTabIndicator(androidx.appcompat.a.a.a.c(getContext(), i2));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    @Nullable
    public g b(int i2) {
        if (i2 < 0 || i2 >= getTabCount()) {
            return null;
        }
        return this.o0.get(i2);
    }

    private void b(g gVar, int i2) {
        gVar.d(i2);
        this.o0.add(i2, gVar);
        int size = this.o0.size();
        while (true) {
            i2++;
            if (i2 < size) {
                this.o0.get(i2).d(i2);
            } else {
                return;
            }
        }
    }

    private void g(@NonNull g gVar) {
        for (int size = this.S0.size() - 1; size >= 0; size--) {
            this.S0.get(size).a(gVar);
        }
    }

    private void h(@NonNull g gVar) {
        for (int size = this.S0.size() - 1; size >= 0; size--) {
            this.S0.get(size).b(gVar);
        }
    }

    public void a(@NonNull g gVar) {
        a(gVar, this.o0.isEmpty());
    }

    void b(g gVar, boolean z) {
        g gVar2 = this.p0;
        if (gVar2 != gVar) {
            int d2 = gVar != null ? gVar.d() : -1;
            if (z) {
                if ((gVar2 == null || gVar2.d() == -1) && d2 != -1) {
                    a(d2, 0.0f, true);
                } else {
                    d(d2);
                }
                if (d2 != -1) {
                    setSelectedTabView(d2);
                }
            }
            this.p0 = gVar;
            if (gVar2 != null) {
                i(gVar2);
            }
            if (gVar != null) {
                h(gVar);
            }
        } else if (gVar2 != null) {
            g(gVar);
            d(gVar.d());
        }
    }

    public void a(@NonNull g gVar, int i2) {
        a(gVar, i2, this.o0.isEmpty());
    }

    public void a(@NonNull g gVar, boolean z) {
        a(gVar, this.o0.size(), z);
    }

    public boolean c() {
        return this.Q0;
    }

    void d(g gVar) {
        b(gVar, true);
    }

    public void a(@NonNull g gVar, int i2, boolean z) {
        if (gVar.g == this) {
            b(gVar, i2);
            e(gVar);
            if (z) {
                gVar.i();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    private void a(@NonNull TabItem tabItem) {
        g f2 = f();
        CharSequence charSequence = tabItem.o0;
        if (charSequence != null) {
            f2.b(charSequence);
        }
        Drawable drawable = tabItem.p0;
        if (drawable != null) {
            f2.a(drawable);
        }
        int i2 = tabItem.q0;
        if (i2 != 0) {
            f2.b(i2);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            f2.a(tabItem.getContentDescription());
        }
        a(f2);
    }

    private static ColorStateList b(int i2, int i3) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i3, i2});
    }

    public void a(@NonNull c cVar) {
        if (!this.S0.contains(cVar)) {
            this.S0.add(cVar);
        }
    }

    public void a() {
        this.S0.clear();
    }

    public void a(int i2, int i3) {
        setTabTextColors(b(i2, i3));
    }

    public void a(@Nullable ViewPager viewPager, boolean z) {
        a(viewPager, z, false);
    }

    private void a(@Nullable ViewPager viewPager, boolean z, boolean z2) {
        ViewPager viewPager2 = this.V0;
        if (viewPager2 != null) {
            h hVar = this.Y0;
            if (hVar != null) {
                viewPager2.b(hVar);
            }
            b bVar = this.Z0;
            if (bVar != null) {
                this.V0.b(bVar);
            }
        }
        c cVar = this.T0;
        if (cVar != null) {
            b(cVar);
            this.T0 = null;
        }
        if (viewPager != null) {
            this.V0 = viewPager;
            if (this.Y0 == null) {
                this.Y0 = new h(this);
            }
            this.Y0.a();
            viewPager.a(this.Y0);
            this.T0 = new j(viewPager);
            a(this.T0);
            androidx.viewpager.widget.a adapter = viewPager.getAdapter();
            if (adapter != null) {
                a(adapter, z);
            }
            if (this.Z0 == null) {
                this.Z0 = new b();
            }
            this.Z0.a(z);
            viewPager.a(this.Z0);
            a(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.V0 = null;
            a((androidx.viewpager.widget.a) null, false);
        }
        this.a1 = z2;
    }

    void a(@Nullable androidx.viewpager.widget.a aVar, boolean z) {
        DataSetObserver dataSetObserver;
        androidx.viewpager.widget.a aVar2 = this.W0;
        if (!(aVar2 == null || (dataSetObserver = this.X0) == null)) {
            aVar2.c(dataSetObserver);
        }
        this.W0 = aVar;
        if (z && aVar != null) {
            if (this.X0 == null) {
                this.X0 = new e();
            }
            aVar.a(this.X0);
        }
        g();
    }

    private void a(View view) {
        if (view instanceof TabItem) {
            a((TabItem) view);
            return;
        }
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    private void a(LinearLayout.LayoutParams layoutParams) {
        if (this.N0 == 1 && this.K0 == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
            return;
        }
        layoutParams.width = -2;
        layoutParams.weight = 0.0f;
    }

    @Dimension(unit = 1)
    int a(@Dimension(unit = 0) int i2) {
        return Math.round(getResources().getDisplayMetrics().density * i2);
    }

    private int a(int i2, float f2) {
        int i3 = 0;
        if (this.N0 != 0) {
            return 0;
        }
        View childAt = this.r0.getChildAt(i2);
        int i4 = i2 + 1;
        View childAt2 = i4 < this.r0.getChildCount() ? this.r0.getChildAt(i4) : null;
        int width = childAt != null ? childAt.getWidth() : 0;
        if (childAt2 != null) {
            i3 = childAt2.getWidth();
        }
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i5 = (int) ((width + i3) * 0.5f * f2);
        return ViewCompat.y(this) == 0 ? left + i5 : left - i5;
    }

    void a(boolean z) {
        for (int i2 = 0; i2 < this.r0.getChildCount(); i2++) {
            View childAt = this.r0.getChildAt(i2);
            childAt.setMinimumWidth(getTabMinWidth());
            a((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z) {
                childAt.requestLayout();
            }
        }
    }
}
