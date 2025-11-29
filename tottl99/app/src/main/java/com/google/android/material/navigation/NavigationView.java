package com.google.android.material.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.C0116g;
import androidx.appcompat.view.menu.C0120i;
import androidx.appcompat.widget.C0231g0;
import androidx.core.content.C0453b;
import com.google.android.material.internal.C4828b;
import com.google.android.material.internal.C4831e;
import com.google.android.material.internal.C4832f;
import com.google.android.material.internal.C4859n;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.theme.p326a.C5011a;
import p006b.p007a.C0845a;
import p006b.p007a.p008k.p009a.C0855a;
import p006b.p007a.p014o.C0883g;
import p006b.p028g.p038l.C1084e0;
import p006b.p028g.p038l.C1132w;
import p006b.p042i.p043a.AbstractC1153a;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p177v.C2569c;
import p063c.p118i.p119a.p166b.p180y.C2588h;
import p063c.p118i.p119a.p166b.p180y.C2592i;
import p063c.p118i.p119a.p166b.p180y.C2596m;

/* loaded from: classes.dex */
public class NavigationView extends ScrimInsetsFrameLayout {

    /* renamed from: f */
    private static final int[] f18946f = {16842912};

    /* renamed from: g */
    private static final int[] f18947g = {-16842910};

    /* renamed from: h */
    private static final int f18948h = C2540k.f11159m;

    /* renamed from: i */
    private final C4831e f18949i;

    /* renamed from: j */
    private final C4832f f18950j;

    /* renamed from: k */
    AbstractC4873c f18951k;

    /* renamed from: l */
    private final int f18952l;

    /* renamed from: m */
    private final int[] f18953m;

    /* renamed from: n */
    private MenuInflater f18954n;

    /* renamed from: o */
    private ViewTreeObserver.OnGlobalLayoutListener f18955o;

    /* renamed from: com.google.android.material.navigation.NavigationView$a */
    /* loaded from: classes.dex */
    class C4871a implements C0116g.AbstractC0117a {
        C4871a() {
        }

        @Override // androidx.appcompat.view.menu.C0116g.AbstractC0117a
        /* renamed from: a */
        public boolean mo312a(C0116g c0116g, MenuItem menuItem) {
            AbstractC4873c abstractC4873c = NavigationView.this.f18951k;
            return abstractC4873c != null && abstractC4873c.mo17626a(menuItem);
        }

        @Override // androidx.appcompat.view.menu.C0116g.AbstractC0117a
        /* renamed from: b */
        public void mo313b(C0116g c0116g) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.navigation.NavigationView$b */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC4872b implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC4872b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            NavigationView navigationView = NavigationView.this;
            navigationView.getLocationOnScreen(navigationView.f18953m);
            boolean z = true;
            boolean z2 = NavigationView.this.f18953m[1] == 0;
            NavigationView.this.f18950j.mo17536y(z2);
            NavigationView.this.setDrawTopInsetForeground(z2);
            Activity m21618a = C4828b.m21618a(NavigationView.this.getContext());
            if (m21618a == null || Build.VERSION.SDK_INT < 21) {
                return;
            }
            boolean z3 = m21618a.findViewById(16908290).getHeight() == NavigationView.this.getHeight();
            boolean z4 = Color.alpha(m21618a.getWindow().getNavigationBarColor()) != 0;
            NavigationView navigationView2 = NavigationView.this;
            if (!z3 || !z4) {
                z = false;
            }
            navigationView2.setDrawBottomInsetForeground(z);
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationView$c */
    /* loaded from: classes.dex */
    public interface AbstractC4873c {
        /* renamed from: a */
        boolean mo17626a(MenuItem menuItem);
    }

    /* renamed from: com.google.android.material.navigation.NavigationView$d */
    /* loaded from: classes.dex */
    public static class C4874d extends AbstractC1153a {
        public static final Parcelable.Creator<C4874d> CREATOR = new C4875a();

        /* renamed from: c */
        public Bundle f18958c;

        /* renamed from: com.google.android.material.navigation.NavigationView$d$a */
        /* loaded from: classes.dex */
        static class C4875a implements Parcelable.ClassLoaderCreator<C4874d> {
            C4875a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4874d createFromParcel(Parcel parcel) {
                return new C4874d(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C4874d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C4874d(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C4874d[] newArray(int i) {
                return new C4874d[i];
            }
        }

        public C4874d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f18958c = parcel.readBundle(classLoader);
        }

        public C4874d(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // p006b.p042i.p043a.AbstractC1153a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.f18958c);
        }
    }

    public NavigationView(Context context) {
        this(context, null);
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10870I);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public NavigationView(Context context, AttributeSet attributeSet, int i) {
        super(C5011a.m22460c(context, attributeSet, i, r6), attributeSet, i);
        int i2;
        boolean z;
        int i3 = f18948h;
        C4832f c4832f = new C4832f();
        this.f18950j = c4832f;
        this.f18953m = new int[2];
        Context context2 = getContext();
        C4831e c4831e = new C4831e(context2);
        this.f18949i = c4831e;
        C0231g0 m21718i = C4859n.m21718i(context2, attributeSet, C2541l.f11554k5, i, i3, new int[0]);
        int i4 = C2541l.f11565l5;
        if (m21718i.mo1718s(i4)) {
            C1132w.m6327r0(this, m21718i.mo1706g(i4));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            C2596m mo9370m = C2596m.m12908e(context2, attributeSet, i, i3).mo9370m();
            Drawable background = getBackground();
            C2588h c2588h = new C2588h(mo9370m);
            if (background instanceof ColorDrawable) {
                c2588h.mo9303a0(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            c2588h.mo9296P(context2);
            C1132w.m6327r0(this, c2588h);
        }
        int i5 = C2541l.f11598o5;
        if (m21718i.mo1718s(i5)) {
            setElevation(m21718i.mo1705f(i5, 0));
        }
        setFitsSystemWindows(m21718i.mo1700a(C2541l.f11576m5, false));
        this.f18952l = m21718i.mo1705f(C2541l.f11587n5, 0);
        int i6 = C2541l.f11664u5;
        ColorStateList mo1702c = m21718i.mo1718s(i6) ? m21718i.mo1702c(i6) : m21747d(16842808);
        int i7 = C2541l.f11212D5;
        if (m21718i.mo1718s(i7)) {
            i2 = m21718i.mo1713n(i7, 0);
            z = true;
        } else {
            i2 = 0;
            z = false;
        }
        int i8 = C2541l.f11653t5;
        if (m21718i.mo1718s(i8)) {
            setItemIconSize(m21718i.mo1705f(i8, 0));
        }
        ColorStateList colorStateList = null;
        int i9 = C2541l.f11223E5;
        colorStateList = m21718i.mo1718s(i9) ? m21718i.mo1702c(i9) : colorStateList;
        if (!z && colorStateList == null) {
            colorStateList = m21747d(16842806);
        }
        Drawable mo1706g = m21718i.mo1706g(C2541l.f11620q5);
        if (mo1706g == null && m21749f(m21718i)) {
            mo1706g = m21748e(m21718i);
        }
        int i10 = C2541l.f11631r5;
        if (m21718i.mo1718s(i10)) {
            c4832f.mo17515C(m21718i.mo1705f(i10, 0));
        }
        int mo1705f = m21718i.mo1705f(C2541l.f11642s5, 0);
        setItemMaxLines(m21718i.mo1710k(C2541l.f11675v5, 1));
        c4831e.mo623V(new C4871a());
        c4832f.mo17513A(1);
        c4832f.mo542i(context2, c4831e);
        c4832f.mo17518F(mo1702c);
        c4832f.mo17522J(getOverScrollMode());
        if (z) {
            c4832f.mo17520H(i2);
        }
        c4832f.mo17521I(colorStateList);
        c4832f.mo17514B(mo1706g);
        c4832f.mo17516D(mo1705f);
        c4831e.mo638b(c4832f);
        addView((View) c4832f.mo17534w(this));
        int i11 = C2541l.f11234F5;
        if (m21718i.mo1718s(i11)) {
            mo17605h(m21718i.mo1713n(i11, 0));
        }
        int i12 = C2541l.f11609p5;
        if (m21718i.mo1718s(i12)) {
            mo17595g(m21718i.mo1713n(i12, 0));
        }
        m21718i.mo1719w();
        m21750i();
    }

    /* renamed from: d */
    private ColorStateList m21747d(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList m4859c = C0855a.m4859c(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(C0845a.f4249y, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = m4859c.getDefaultColor();
        int[] iArr = f18947g;
        return new ColorStateList(new int[][]{iArr, f18946f, FrameLayout.EMPTY_STATE_SET}, new int[]{m4859c.getColorForState(iArr, defaultColor), i2, defaultColor});
    }

    /* renamed from: e */
    private final Drawable m21748e(C0231g0 c0231g0) {
        C2588h c2588h = new C2588h(C2596m.m12905b(getContext(), c0231g0.mo1713n(C2541l.f11686w5, 0), c0231g0.mo1713n(C2541l.f11697x5, 0)).mo9370m());
        c2588h.mo9303a0(C2569c.m12774b(getContext(), c0231g0, C2541l.f11708y5));
        return new InsetDrawable((Drawable) c2588h, c0231g0.mo1705f(C2541l.f11190B5, 0), c0231g0.mo1705f(C2541l.f11201C5, 0), c0231g0.mo1705f(C2541l.f11179A5, 0), c0231g0.mo1705f(C2541l.f11719z5, 0));
    }

    /* renamed from: f */
    private boolean m21749f(C0231g0 c0231g0) {
        return c0231g0.mo1718s(C2541l.f11686w5) || c0231g0.mo1718s(C2541l.f11697x5);
    }

    private MenuInflater getMenuInflater() {
        if (this.f18954n == null) {
            this.f18954n = new C0883g(getContext());
        }
        return this.f18954n;
    }

    /* renamed from: i */
    private void m21750i() {
        this.f18955o = new ViewTreeObserver$OnGlobalLayoutListenerC4872b();
        getViewTreeObserver().addOnGlobalLayoutListener(this.f18955o);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    /* renamed from: a */
    protected void mo17467a(C1084e0 c1084e0) {
        this.f18950j.mo17525n(c1084e0);
    }

    /* renamed from: g */
    public View mo17595g(int i) {
        return this.f18950j.mo17535x(i);
    }

    public MenuItem getCheckedItem() {
        return this.f18950j.mo17526o();
    }

    public int getHeaderCount() {
        return this.f18950j.mo17527p();
    }

    public Drawable getItemBackground() {
        return this.f18950j.mo17528q();
    }

    public int getItemHorizontalPadding() {
        return this.f18950j.mo17529r();
    }

    public int getItemIconPadding() {
        return this.f18950j.mo17530s();
    }

    public ColorStateList getItemIconTintList() {
        return this.f18950j.mo17533v();
    }

    public int getItemMaxLines() {
        return this.f18950j.mo17531t();
    }

    public ColorStateList getItemTextColor() {
        return this.f18950j.mo17532u();
    }

    public Menu getMenu() {
        return this.f18949i;
    }

    /* renamed from: h */
    public void mo17605h(int i) {
        this.f18950j.mo17523K(true);
        getMenuInflater().inflate(i, this.f18949i);
        this.f18950j.mo17523K(false);
        this.f18950j.mo537c(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2592i.m12898e(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT < 16) {
            getViewTreeObserver().removeGlobalOnLayoutListener(this.f18955o);
        } else {
            getViewTreeObserver().removeOnGlobalLayoutListener(this.f18955o);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int min;
        int mode = View.MeasureSpec.getMode(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                min = this.f18952l;
            }
            super.onMeasure(i, i2);
        }
        min = Math.min(View.MeasureSpec.getSize(i), this.f18952l);
        i = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C4874d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C4874d c4874d = (C4874d) parcelable;
        super.onRestoreInstanceState(c4874d.mo6138l());
        this.f18949i.mo620S(c4874d.f18958c);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C4874d c4874d = new C4874d(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        c4874d.f18958c = bundle;
        this.f18949i.mo622U(bundle);
        return c4874d;
    }

    public void setCheckedItem(int i) {
        MenuItem findItem = this.f18949i.findItem(i);
        if (findItem != null) {
            this.f18950j.mo17537z((C0120i) findItem);
        }
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem findItem = this.f18949i.findItem(menuItem.getItemId());
        if (findItem != null) {
            this.f18950j.mo17537z((C0120i) findItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }

    @Override // android.view.View
    public void setElevation(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            super.setElevation(f);
        }
        C2592i.m12897d(this, f);
    }

    public void setItemBackground(Drawable drawable) {
        this.f18950j.mo17514B(drawable);
    }

    public void setItemBackgroundResource(int i) {
        setItemBackground(C0453b.m2468d(getContext(), i));
    }

    public void setItemHorizontalPadding(int i) {
        this.f18950j.mo17515C(i);
    }

    /* renamed from: setItemHorizontalPaddingResource */
    public void m32953xc3d7f966(int i) {
        this.f18950j.mo17515C(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconPadding(int i) {
        this.f18950j.mo17516D(i);
    }

    public void setItemIconPaddingResource(int i) {
        this.f18950j.mo17516D(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconSize(int i) {
        this.f18950j.mo17517E(i);
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f18950j.mo17518F(colorStateList);
    }

    public void setItemMaxLines(int i) {
        this.f18950j.mo17519G(i);
    }

    public void setItemTextAppearance(int i) {
        this.f18950j.mo17520H(i);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f18950j.mo17521I(colorStateList);
    }

    /* renamed from: setNavigationItemSelectedListener */
    public void m32952x7ae2e6d8(AbstractC4873c abstractC4873c) {
        this.f18951k = abstractC4873c;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        super.setOverScrollMode(i);
        C4832f c4832f = this.f18950j;
        if (c4832f != null) {
            c4832f.mo17522J(i);
        }
    }
}
