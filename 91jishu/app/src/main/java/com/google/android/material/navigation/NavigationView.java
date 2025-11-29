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
import androidx.appcompat.view.menu.C0126g;
import androidx.appcompat.view.menu.C0130i;
import androidx.appcompat.widget.C0242g0;
import androidx.core.content.C0464b;
import com.google.android.material.internal.C4852b;
import com.google.android.material.internal.C4855e;
import com.google.android.material.internal.C4856f;
import com.google.android.material.internal.C4883n;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.theme.p325a.C5035a;
import p006b.p007a.C0863a;
import p006b.p007a.p008k.p009a.C0873a;
import p006b.p007a.p014o.C0901g;
import p006b.p028g.p038l.C1102e0;
import p006b.p028g.p038l.C1150w;
import p006b.p042i.p043a.AbstractC1171a;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p177v.C2587c;
import p063c.p118i.p119a.p166b.p180y.C2606h;
import p063c.p118i.p119a.p166b.p180y.C2610i;
import p063c.p118i.p119a.p166b.p180y.C2614m;

/* loaded from: classes.dex */
public class NavigationView extends ScrimInsetsFrameLayout {

    /* renamed from: f */
    private static final int[] f18959f = {16842912};

    /* renamed from: g */
    private static final int[] f18960g = {-16842910};

    /* renamed from: h */
    private static final int f18961h = C2558k.f11165m;

    /* renamed from: i */
    private final C4855e f18962i;

    /* renamed from: j */
    private final C4856f f18963j;

    /* renamed from: k */
    AbstractC4897c f18964k;

    /* renamed from: l */
    private final int f18965l;

    /* renamed from: m */
    private final int[] f18966m;

    /* renamed from: n */
    private MenuInflater f18967n;

    /* renamed from: o */
    private ViewTreeObserver.OnGlobalLayoutListener f18968o;

    /* renamed from: com.google.android.material.navigation.NavigationView$a */
    /* loaded from: classes.dex */
    class C4895a implements C0126g.AbstractC0127a {
        C4895a() {
        }

        @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
        /* renamed from: a */
        public boolean mo9271a(C0126g c0126g, MenuItem menuItem) {
            AbstractC4897c abstractC4897c = NavigationView.this.f18964k;
            return abstractC4897c != null && abstractC4897c.m9269a(menuItem);
        }

        @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
        /* renamed from: b */
        public void mo9270b(C0126g c0126g) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.navigation.NavigationView$b */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC4896b implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC4896b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            NavigationView navigationView = NavigationView.this;
            navigationView.getLocationOnScreen(navigationView.f18966m);
            boolean z = true;
            boolean z2 = NavigationView.this.f18966m[1] == 0;
            NavigationView.this.f18963j.m9362y(z2);
            NavigationView.this.setDrawTopInsetForeground(z2);
            Activity m9402a = C4852b.m9402a(NavigationView.this.getContext());
            if (m9402a == null || Build.VERSION.SDK_INT < 21) {
                return;
            }
            boolean z3 = m9402a.findViewById(16908290).getHeight() == NavigationView.this.getHeight();
            boolean z4 = Color.alpha(m9402a.getWindow().getNavigationBarColor()) != 0;
            NavigationView navigationView2 = NavigationView.this;
            if (!z3 || !z4) {
                z = false;
            }
            navigationView2.setDrawBottomInsetForeground(z);
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationView$c */
    /* loaded from: classes.dex */
    public interface AbstractC4897c {
        /* renamed from: a */
        boolean m9269a(MenuItem menuItem);
    }

    /* renamed from: com.google.android.material.navigation.NavigationView$d */
    /* loaded from: classes.dex */
    public static class C4898d extends AbstractC1171a {
        public static final Parcelable.Creator<C4898d> CREATOR = new C4899a();

        /* renamed from: c */
        public Bundle f18971c;

        /* renamed from: com.google.android.material.navigation.NavigationView$d$a */
        /* loaded from: classes.dex */
        static class C4899a implements Parcelable.ClassLoaderCreator<C4898d> {
            C4899a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4898d createFromParcel(Parcel parcel) {
                return new C4898d(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C4898d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C4898d(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C4898d[] newArray(int i) {
                return new C4898d[i];
            }
        }

        public C4898d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f18971c = parcel.readBundle(classLoader);
        }

        public C4898d(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // p006b.p042i.p043a.AbstractC1171a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.f18971c);
        }
    }

    public NavigationView(Context context) {
        this(context, null);
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10876I);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public NavigationView(Context context, AttributeSet attributeSet, int i) {
        super(C5035a.m8626c(context, attributeSet, i, r6), attributeSet, i);
        int i2;
        boolean z;
        int i3 = f18961h;
        C4856f c4856f = new C4856f();
        this.f18963j = c4856f;
        this.f18966m = new int[2];
        Context context2 = getContext();
        C4855e c4855e = new C4855e(context2);
        this.f18962i = c4855e;
        C0242g0 m9303i = C4883n.m9303i(context2, attributeSet, C2559l.f11560k5, i, i3, new int[0]);
        int i4 = C2559l.f11571l5;
        if (m9303i.m25703s(i4)) {
            C1150w.m21521r0(this, m9303i.m25715g(i4));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            C2614m m16488m = C2614m.m16531e(context2, attributeSet, i, i3).m16488m();
            Drawable background = getBackground();
            C2606h c2606h = new C2606h(m16488m);
            if (background instanceof ColorDrawable) {
                c2606h.m16585a0(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            c2606h.m16596P(context2);
            C1150w.m21521r0(this, c2606h);
        }
        int i5 = C2559l.f11604o5;
        if (m9303i.m25703s(i5)) {
            setElevation(m9303i.m25716f(i5, 0));
        }
        setFitsSystemWindows(m9303i.m25721a(C2559l.f11582m5, false));
        this.f18965l = m9303i.m25716f(C2559l.f11593n5, 0);
        int i6 = C2559l.f11670u5;
        ColorStateList m25719c = m9303i.m25703s(i6) ? m9303i.m25719c(i6) : m9279d(16842808);
        int i7 = C2559l.f11218D5;
        if (m9303i.m25703s(i7)) {
            i2 = m9303i.m25708n(i7, 0);
            z = true;
        } else {
            i2 = 0;
            z = false;
        }
        int i8 = C2559l.f11659t5;
        if (m9303i.m25703s(i8)) {
            setItemIconSize(m9303i.m25716f(i8, 0));
        }
        ColorStateList colorStateList = null;
        int i9 = C2559l.f11229E5;
        colorStateList = m9303i.m25703s(i9) ? m9303i.m25719c(i9) : colorStateList;
        if (!z && colorStateList == null) {
            colorStateList = m9279d(16842806);
        }
        Drawable m25715g = m9303i.m25715g(C2559l.f11626q5);
        if (m25715g == null && m9277f(m9303i)) {
            m25715g = m9278e(m9303i);
        }
        int i10 = C2559l.f11637r5;
        if (m9303i.m25703s(i10)) {
            c4856f.m9395C(m9303i.m25716f(i10, 0));
        }
        int m25716f = m9303i.m25716f(C2559l.f11648s5, 0);
        setItemMaxLines(m9303i.m25711k(C2559l.f11681v5, 1));
        c4855e.mo26081V(new C4895a());
        c4856f.m9397A(1);
        c4856f.mo9378i(context2, c4855e);
        c4856f.m9392F(m25719c);
        c4856f.m9388J(getOverScrollMode());
        if (z) {
            c4856f.m9390H(i2);
        }
        c4856f.m9389I(colorStateList);
        c4856f.m9396B(m25715g);
        c4856f.m9394D(m25716f);
        c4855e.m26172b(c4856f);
        addView((View) c4856f.m9364w(this));
        int i11 = C2559l.f11240F5;
        if (m9303i.m25703s(i11)) {
            m9275h(m9303i.m25708n(i11, 0));
        }
        int i12 = C2559l.f11615p5;
        if (m9303i.m25703s(i12)) {
            m9276g(m9303i.m25708n(i12, 0));
        }
        m9303i.m25699w();
        m9274i();
    }

    /* renamed from: d */
    private ColorStateList m9279d(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList m22741c = C0873a.m22741c(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(C0863a.f4255y, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = m22741c.getDefaultColor();
        int[] iArr = f18960g;
        return new ColorStateList(new int[][]{iArr, f18959f, FrameLayout.EMPTY_STATE_SET}, new int[]{m22741c.getColorForState(iArr, defaultColor), i2, defaultColor});
    }

    /* renamed from: e */
    private final Drawable m9278e(C0242g0 c0242g0) {
        C2606h c2606h = new C2606h(C2614m.m16534b(getContext(), c0242g0.m25708n(C2559l.f11692w5, 0), c0242g0.m25708n(C2559l.f11703x5, 0)).m16488m());
        c2606h.m16585a0(C2587c.m16645b(getContext(), c0242g0, C2559l.f11714y5));
        return new InsetDrawable((Drawable) c2606h, c0242g0.m25716f(C2559l.f11196B5, 0), c0242g0.m25716f(C2559l.f11207C5, 0), c0242g0.m25716f(C2559l.f11185A5, 0), c0242g0.m25716f(C2559l.f11725z5, 0));
    }

    /* renamed from: f */
    private boolean m9277f(C0242g0 c0242g0) {
        return c0242g0.m25703s(C2559l.f11692w5) || c0242g0.m25703s(C2559l.f11703x5);
    }

    private MenuInflater getMenuInflater() {
        if (this.f18967n == null) {
            this.f18967n = new C0901g(getContext());
        }
        return this.f18967n;
    }

    /* renamed from: i */
    private void m9274i() {
        this.f18968o = new ViewTreeObserver$OnGlobalLayoutListenerC4896b();
        getViewTreeObserver().addOnGlobalLayoutListener(this.f18968o);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    /* renamed from: a */
    protected void mo9282a(C1102e0 c1102e0) {
        this.f18963j.m9373n(c1102e0);
    }

    /* renamed from: g */
    public View m9276g(int i) {
        return this.f18963j.m9363x(i);
    }

    public MenuItem getCheckedItem() {
        return this.f18963j.m9372o();
    }

    public int getHeaderCount() {
        return this.f18963j.m9371p();
    }

    public Drawable getItemBackground() {
        return this.f18963j.m9370q();
    }

    public int getItemHorizontalPadding() {
        return this.f18963j.m9369r();
    }

    public int getItemIconPadding() {
        return this.f18963j.m9368s();
    }

    public ColorStateList getItemIconTintList() {
        return this.f18963j.m9365v();
    }

    public int getItemMaxLines() {
        return this.f18963j.m9367t();
    }

    public ColorStateList getItemTextColor() {
        return this.f18963j.m9366u();
    }

    public Menu getMenu() {
        return this.f18962i;
    }

    /* renamed from: h */
    public void m9275h(int i) {
        this.f18963j.m9387K(true);
        getMenuInflater().inflate(i, this.f18962i);
        this.f18963j.m9387K(false);
        this.f18963j.mo9383c(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2610i.m16540e(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT < 16) {
            getViewTreeObserver().removeGlobalOnLayoutListener(this.f18968o);
        } else {
            getViewTreeObserver().removeOnGlobalLayoutListener(this.f18968o);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int min;
        int mode = View.MeasureSpec.getMode(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                min = this.f18965l;
            }
            super.onMeasure(i, i2);
        }
        min = Math.min(View.MeasureSpec.getSize(i), this.f18965l);
        i = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C4898d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C4898d c4898d = (C4898d) parcelable;
        super.onRestoreInstanceState(c4898d.m21450l());
        this.f18962i.m26180S(c4898d.f18971c);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C4898d c4898d = new C4898d(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        c4898d.f18971c = bundle;
        this.f18962i.m26178U(bundle);
        return c4898d;
    }

    public void setCheckedItem(int i) {
        MenuItem findItem = this.f18962i.findItem(i);
        if (findItem != null) {
            this.f18963j.m9361z((C0130i) findItem);
        }
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem findItem = this.f18962i.findItem(menuItem.getItemId());
        if (findItem != null) {
            this.f18963j.m9361z((C0130i) findItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }

    @Override // android.view.View
    public void setElevation(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            super.setElevation(f);
        }
        C2610i.m16541d(this, f);
    }

    public void setItemBackground(Drawable drawable) {
        this.f18963j.m9396B(drawable);
    }

    public void setItemBackgroundResource(int i) {
        setItemBackground(C0464b.m24645d(getContext(), i));
    }

    public void setItemHorizontalPadding(int i) {
        this.f18963j.m9395C(i);
    }

    /* renamed from: setItemHorizontalPaddingResource */
    public void m9273xc3d7f966(int i) {
        this.f18963j.m9395C(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconPadding(int i) {
        this.f18963j.m9394D(i);
    }

    public void setItemIconPaddingResource(int i) {
        this.f18963j.m9394D(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconSize(int i) {
        this.f18963j.m9393E(i);
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f18963j.m9392F(colorStateList);
    }

    public void setItemMaxLines(int i) {
        this.f18963j.m9391G(i);
    }

    public void setItemTextAppearance(int i) {
        this.f18963j.m9390H(i);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f18963j.m9389I(colorStateList);
    }

    /* renamed from: setNavigationItemSelectedListener */
    public void m9272x7ae2e6d8(AbstractC4897c abstractC4897c) {
        this.f18964k = abstractC4897c;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        super.setOverScrollMode(i);
        C4856f c4856f = this.f18963j;
        if (c4856f != null) {
            c4856f.m9388J(i);
        }
    }
}
