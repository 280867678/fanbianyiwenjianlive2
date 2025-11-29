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
import com.google.android.material.internal.C4925b;
import com.google.android.material.internal.C4928e;
import com.google.android.material.internal.C4929f;
import com.google.android.material.internal.C4956n;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.theme.p330a.C5108a;
import p006b.p007a.C0871a;
import p006b.p007a.p008k.p009a.C0881a;
import p006b.p007a.p014o.C0909g;
import p006b.p028g.p038l.C1110e0;
import p006b.p028g.p038l.C1158w;
import p006b.p042i.p043a.AbstractC1179a;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p179v.C2611c;
import p063c.p120j.p121a.p168b.p182y.C2630h;
import p063c.p120j.p121a.p168b.p182y.C2634i;
import p063c.p120j.p121a.p168b.p182y.C2638m;

/* loaded from: classes.dex */
public class NavigationView extends ScrimInsetsFrameLayout {

    /* renamed from: f */
    private static final int[] f19132f = {16842912};

    /* renamed from: g */
    private static final int[] f19133g = {-16842910};

    /* renamed from: h */
    private static final int f19134h = C2582k.f11193m;

    /* renamed from: i */
    private final C4928e f19135i;

    /* renamed from: j */
    private final C4929f f19136j;

    /* renamed from: k */
    AbstractC4970c f19137k;

    /* renamed from: l */
    private final int f19138l;

    /* renamed from: m */
    private final int[] f19139m;

    /* renamed from: n */
    private MenuInflater f19140n;

    /* renamed from: o */
    private ViewTreeObserver.OnGlobalLayoutListener f19141o;

    /* renamed from: com.google.android.material.navigation.NavigationView$a */
    /* loaded from: classes.dex */
    class C4968a implements C0126g.AbstractC0127a {
        C4968a() {
        }

        @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
        /* renamed from: a */
        public boolean mo10181a(C0126g c0126g, MenuItem menuItem) {
            AbstractC4970c abstractC4970c = NavigationView.this.f19137k;
            return abstractC4970c != null && abstractC4970c.m10179a(menuItem);
        }

        @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
        /* renamed from: b */
        public void mo10180b(C0126g c0126g) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.navigation.NavigationView$b */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC4969b implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC4969b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            NavigationView navigationView = NavigationView.this;
            navigationView.getLocationOnScreen(navigationView.f19139m);
            boolean z = true;
            boolean z2 = NavigationView.this.f19139m[1] == 0;
            NavigationView.this.f19136j.m10272y(z2);
            NavigationView.this.setDrawTopInsetForeground(z2);
            Activity m10312a = C4925b.m10312a(NavigationView.this.getContext());
            if (m10312a == null || Build.VERSION.SDK_INT < 21) {
                return;
            }
            boolean z3 = m10312a.findViewById(16908290).getHeight() == NavigationView.this.getHeight();
            boolean z4 = Color.alpha(m10312a.getWindow().getNavigationBarColor()) != 0;
            NavigationView navigationView2 = NavigationView.this;
            if (!z3 || !z4) {
                z = false;
            }
            navigationView2.setDrawBottomInsetForeground(z);
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationView$c */
    /* loaded from: classes.dex */
    public interface AbstractC4970c {
        /* renamed from: a */
        boolean m10179a(MenuItem menuItem);
    }

    /* renamed from: com.google.android.material.navigation.NavigationView$d */
    /* loaded from: classes.dex */
    public static class C4971d extends AbstractC1179a {
        public static final Parcelable.Creator<C4971d> CREATOR = new C4972a();

        /* renamed from: c */
        public Bundle f19144c;

        /* renamed from: com.google.android.material.navigation.NavigationView$d$a */
        /* loaded from: classes.dex */
        static class C4972a implements Parcelable.ClassLoaderCreator<C4971d> {
            C4972a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4971d createFromParcel(Parcel parcel) {
                return new C4971d(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C4971d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C4971d(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C4971d[] newArray(int i) {
                return new C4971d[i];
            }
        }

        public C4971d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f19144c = parcel.readBundle(classLoader);
        }

        public C4971d(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // p006b.p042i.p043a.AbstractC1179a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.f19144c);
        }
    }

    public NavigationView(Context context) {
        this(context, null);
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10904I);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public NavigationView(Context context, AttributeSet attributeSet, int i) {
        super(C5108a.m9536c(context, attributeSet, i, r6), attributeSet, i);
        int i2;
        boolean z;
        int i3 = f19134h;
        C4929f c4929f = new C4929f();
        this.f19136j = c4929f;
        this.f19139m = new int[2];
        Context context2 = getContext();
        C4928e c4928e = new C4928e(context2);
        this.f19135i = c4928e;
        C0242g0 m10213i = C4956n.m10213i(context2, attributeSet, C2583l.f11588k5, i, i3, new int[0]);
        int i4 = C2583l.f11599l5;
        if (m10213i.m26738s(i4)) {
            C1158w.m22566r0(this, m10213i.m26750g(i4));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            C2638m m17495m = C2638m.m17538e(context2, attributeSet, i, i3).m17495m();
            Drawable background = getBackground();
            C2630h c2630h = new C2630h(m17495m);
            if (background instanceof ColorDrawable) {
                c2630h.m17592a0(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            c2630h.m17603P(context2);
            C1158w.m22566r0(this, c2630h);
        }
        int i5 = C2583l.f11632o5;
        if (m10213i.m26738s(i5)) {
            setElevation(m10213i.m26751f(i5, 0));
        }
        setFitsSystemWindows(m10213i.m26756a(C2583l.f11610m5, false));
        this.f19138l = m10213i.m26751f(C2583l.f11621n5, 0);
        int i6 = C2583l.f11698u5;
        ColorStateList m26754c = m10213i.m26738s(i6) ? m10213i.m26754c(i6) : m10189d(16842808);
        int i7 = C2583l.f11246D5;
        if (m10213i.m26738s(i7)) {
            i2 = m10213i.m26743n(i7, 0);
            z = true;
        } else {
            i2 = 0;
            z = false;
        }
        int i8 = C2583l.f11687t5;
        if (m10213i.m26738s(i8)) {
            setItemIconSize(m10213i.m26751f(i8, 0));
        }
        ColorStateList colorStateList = null;
        int i9 = C2583l.f11257E5;
        colorStateList = m10213i.m26738s(i9) ? m10213i.m26754c(i9) : colorStateList;
        if (!z && colorStateList == null) {
            colorStateList = m10189d(16842806);
        }
        Drawable m26750g = m10213i.m26750g(C2583l.f11654q5);
        if (m26750g == null && m10187f(m10213i)) {
            m26750g = m10188e(m10213i);
        }
        int i10 = C2583l.f11665r5;
        if (m10213i.m26738s(i10)) {
            c4929f.m10305C(m10213i.m26751f(i10, 0));
        }
        int m26751f = m10213i.m26751f(C2583l.f11676s5, 0);
        setItemMaxLines(m10213i.m26746k(C2583l.f11709v5, 1));
        c4928e.mo27116V(new C4968a());
        c4929f.m10307A(1);
        c4929f.mo10288i(context2, c4928e);
        c4929f.m10302F(m26754c);
        c4929f.m10298J(getOverScrollMode());
        if (z) {
            c4929f.m10300H(i2);
        }
        c4929f.m10299I(colorStateList);
        c4929f.m10306B(m26750g);
        c4929f.m10304D(m26751f);
        c4928e.m27207b(c4929f);
        addView((View) c4929f.m10274w(this));
        int i11 = C2583l.f11268F5;
        if (m10213i.m26738s(i11)) {
            m10185h(m10213i.m26743n(i11, 0));
        }
        int i12 = C2583l.f11643p5;
        if (m10213i.m26738s(i12)) {
            m10186g(m10213i.m26743n(i12, 0));
        }
        m10213i.m26734w();
        m10184i();
    }

    /* renamed from: d */
    private ColorStateList m10189d(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList m23786c = C0881a.m23786c(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(C0871a.f4240y, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = m23786c.getDefaultColor();
        int[] iArr = f19133g;
        return new ColorStateList(new int[][]{iArr, f19132f, FrameLayout.EMPTY_STATE_SET}, new int[]{m23786c.getColorForState(iArr, defaultColor), i2, defaultColor});
    }

    /* renamed from: e */
    private final Drawable m10188e(C0242g0 c0242g0) {
        C2630h c2630h = new C2630h(C2638m.m17541b(getContext(), c0242g0.m26743n(C2583l.f11720w5, 0), c0242g0.m26743n(C2583l.f11731x5, 0)).m17495m());
        c2630h.m17592a0(C2611c.m17652b(getContext(), c0242g0, C2583l.f11742y5));
        return new InsetDrawable((Drawable) c2630h, c0242g0.m26751f(C2583l.f11224B5, 0), c0242g0.m26751f(C2583l.f11235C5, 0), c0242g0.m26751f(C2583l.f11213A5, 0), c0242g0.m26751f(C2583l.f11753z5, 0));
    }

    /* renamed from: f */
    private boolean m10187f(C0242g0 c0242g0) {
        return c0242g0.m26738s(C2583l.f11720w5) || c0242g0.m26738s(C2583l.f11731x5);
    }

    private MenuInflater getMenuInflater() {
        if (this.f19140n == null) {
            this.f19140n = new C0909g(getContext());
        }
        return this.f19140n;
    }

    /* renamed from: i */
    private void m10184i() {
        this.f19141o = new ViewTreeObserver$OnGlobalLayoutListenerC4969b();
        getViewTreeObserver().addOnGlobalLayoutListener(this.f19141o);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    /* renamed from: a */
    protected void mo10192a(C1110e0 c1110e0) {
        this.f19136j.m10283n(c1110e0);
    }

    /* renamed from: g */
    public View m10186g(int i) {
        return this.f19136j.m10273x(i);
    }

    public MenuItem getCheckedItem() {
        return this.f19136j.m10282o();
    }

    public int getHeaderCount() {
        return this.f19136j.m10281p();
    }

    public Drawable getItemBackground() {
        return this.f19136j.m10280q();
    }

    public int getItemHorizontalPadding() {
        return this.f19136j.m10279r();
    }

    public int getItemIconPadding() {
        return this.f19136j.m10278s();
    }

    public ColorStateList getItemIconTintList() {
        return this.f19136j.m10275v();
    }

    public int getItemMaxLines() {
        return this.f19136j.m10277t();
    }

    public ColorStateList getItemTextColor() {
        return this.f19136j.m10276u();
    }

    public Menu getMenu() {
        return this.f19135i;
    }

    /* renamed from: h */
    public void m10185h(int i) {
        this.f19136j.m10297K(true);
        getMenuInflater().inflate(i, this.f19135i);
        this.f19136j.m10297K(false);
        this.f19136j.mo10293c(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2634i.m17547e(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT < 16) {
            getViewTreeObserver().removeGlobalOnLayoutListener(this.f19141o);
        } else {
            getViewTreeObserver().removeOnGlobalLayoutListener(this.f19141o);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int min;
        int mode = View.MeasureSpec.getMode(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                min = this.f19138l;
            }
            super.onMeasure(i, i2);
        }
        min = Math.min(View.MeasureSpec.getSize(i), this.f19138l);
        i = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C4971d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C4971d c4971d = (C4971d) parcelable;
        super.onRestoreInstanceState(c4971d.m22495n());
        this.f19135i.m27215S(c4971d.f19144c);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C4971d c4971d = new C4971d(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        c4971d.f19144c = bundle;
        this.f19135i.m27213U(bundle);
        return c4971d;
    }

    public void setCheckedItem(int i) {
        MenuItem findItem = this.f19135i.findItem(i);
        if (findItem != null) {
            this.f19136j.m10271z((C0130i) findItem);
        }
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem findItem = this.f19135i.findItem(menuItem.getItemId());
        if (findItem != null) {
            this.f19136j.m10271z((C0130i) findItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }

    @Override // android.view.View
    public void setElevation(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            super.setElevation(f);
        }
        C2634i.m17548d(this, f);
    }

    public void setItemBackground(Drawable drawable) {
        this.f19136j.m10306B(drawable);
    }

    public void setItemBackgroundResource(int i) {
        setItemBackground(C0464b.m25680d(getContext(), i));
    }

    public void setItemHorizontalPadding(int i) {
        this.f19136j.m10305C(i);
    }

    /* renamed from: setItemHorizontalPaddingResource */
    public void m10183xc3d7f966(int i) {
        this.f19136j.m10305C(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconPadding(int i) {
        this.f19136j.m10304D(i);
    }

    public void setItemIconPaddingResource(int i) {
        this.f19136j.m10304D(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconSize(int i) {
        this.f19136j.m10303E(i);
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f19136j.m10302F(colorStateList);
    }

    public void setItemMaxLines(int i) {
        this.f19136j.m10301G(i);
    }

    public void setItemTextAppearance(int i) {
        this.f19136j.m10300H(i);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f19136j.m10299I(colorStateList);
    }

    /* renamed from: setNavigationItemSelectedListener */
    public void m10182x7ae2e6d8(AbstractC4970c abstractC4970c) {
        this.f19137k = abstractC4970c;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        super.setOverScrollMode(i);
        C4929f c4929f = this.f19136j;
        if (c4929f != null) {
            c4929f.m10298J(i);
        }
    }
}
