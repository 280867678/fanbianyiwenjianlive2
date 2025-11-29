package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.C0116g;
import androidx.appcompat.widget.C0231g0;
import androidx.core.content.C0453b;
import androidx.core.graphics.drawable.C0474a;
import com.google.android.material.internal.C4859n;
import com.google.android.material.internal.C4865s;
import com.google.android.material.theme.p326a.C5011a;
import p006b.p007a.p014o.C0883g;
import p006b.p028g.p038l.C1084e0;
import p006b.p028g.p038l.C1132w;
import p006b.p042i.p043a.AbstractC1153a;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2532c;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p177v.C2569c;
import p063c.p118i.p119a.p166b.p178w.C2578b;
import p063c.p118i.p119a.p166b.p180y.C2588h;
import p063c.p118i.p119a.p166b.p180y.C2592i;

/* loaded from: classes.dex */
public class BottomNavigationView extends FrameLayout {

    /* renamed from: a */
    private static final int f18172a = C2540k.f11155i;

    /* renamed from: b */
    private final C0116g f18173b;

    /* renamed from: c */
    final BottomNavigationMenuView f18174c;

    /* renamed from: d */
    private final C4683b f18175d;

    /* renamed from: e */
    private ColorStateList f18176e;

    /* renamed from: f */
    private MenuInflater f18177f;

    /* renamed from: g */
    private AbstractC4679d f18178g;

    /* renamed from: h */
    private AbstractC4678c f18179h;

    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$a */
    /* loaded from: classes.dex */
    class C4676a implements C0116g.AbstractC0117a {
        C4676a() {
        }

        @Override // androidx.appcompat.view.menu.C0116g.AbstractC0117a
        /* renamed from: a */
        public boolean mo312a(C0116g c0116g, MenuItem menuItem) {
            if (BottomNavigationView.this.f18179h == null || menuItem.getItemId() != BottomNavigationView.this.getSelectedItemId()) {
                return BottomNavigationView.this.f18178g != null && !BottomNavigationView.this.f18178g.mo16439a(menuItem);
            }
            BottomNavigationView.this.f18179h.mo16438a(menuItem);
            return true;
        }

        @Override // androidx.appcompat.view.menu.C0116g.AbstractC0117a
        /* renamed from: b */
        public void mo313b(C0116g c0116g) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$b */
    /* loaded from: classes.dex */
    public class C4677b implements C4865s.AbstractC4869d {
        C4677b() {
        }

        @Override // com.google.android.material.internal.C4865s.AbstractC4869d
        /* renamed from: a */
        public C1084e0 mo16325a(View view, C1084e0 c1084e0, C4865s.C4870e c4870e) {
            c4870e.f18945d += c1084e0.mo5955e();
            boolean z = true;
            if (C1132w.m6249B(view) != 1) {
                z = false;
            }
            int mo5957f = c1084e0.mo5957f();
            int mo5958g = c1084e0.mo5958g();
            c4870e.f18942a += z ? mo5958g : mo5957f;
            int i = c4870e.f18944c;
            if (!z) {
                mo5957f = mo5958g;
            }
            c4870e.f18944c = i + mo5957f;
            c4870e.mo17594a(view);
            return c1084e0;
        }
    }

    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$c */
    /* loaded from: classes.dex */
    public interface AbstractC4678c {
        /* renamed from: a */
        void mo16438a(MenuItem menuItem);
    }

    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$d */
    /* loaded from: classes.dex */
    public interface AbstractC4679d {
        /* renamed from: a */
        boolean mo16439a(MenuItem menuItem);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$e */
    /* loaded from: classes.dex */
    public static class C4680e extends AbstractC1153a {
        public static final Parcelable.Creator<C4680e> CREATOR = new C4681a();

        /* renamed from: c */
        Bundle f18182c;

        /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$e$a */
        /* loaded from: classes.dex */
        static class C4681a implements Parcelable.ClassLoaderCreator<C4680e> {
            C4681a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4680e createFromParcel(Parcel parcel) {
                return new C4680e(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C4680e createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C4680e(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C4680e[] newArray(int i) {
                return new C4680e[i];
            }
        }

        public C4680e(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m20629C(parcel, classLoader == null ? C4680e.class.getClassLoader() : classLoader);
        }

        public C4680e(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: C */
        private void m20629C(Parcel parcel, ClassLoader classLoader) {
            this.f18182c = parcel.readBundle(classLoader);
        }

        @Override // p006b.p042i.p043a.AbstractC1153a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.f18182c);
        }
    }

    public BottomNavigationView(Context context) {
        this(context, null);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10893e);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i) {
        super(C5011a.m22460c(context, attributeSet, i, f18172a), attributeSet, i);
        C4683b c4683b = new C4683b();
        this.f18175d = c4683b;
        Context context2 = getContext();
        C0116g c4682a = new C4682a(context2);
        this.f18173b = c4682a;
        BottomNavigationMenuView bottomNavigationMenuView = new BottomNavigationMenuView(context2);
        this.f18174c = bottomNavigationMenuView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        bottomNavigationMenuView.setLayoutParams(layoutParams);
        c4683b.mo16446a(bottomNavigationMenuView);
        c4683b.mo16447k(1);
        bottomNavigationMenuView.setPresenter(c4683b);
        c4682a.mo638b(c4683b);
        c4683b.mo542i(getContext(), c4682a);
        int[] iArr = C2541l.f11494f0;
        int i2 = C2540k.f11155i;
        int i3 = C2541l.f11593o0;
        int i4 = C2541l.f11582n0;
        C0231g0 m21718i = C4859n.m21718i(context2, attributeSet, iArr, i, i2, i3, i4);
        int i5 = C2541l.f11560l0;
        bottomNavigationMenuView.setIconTintList(m21718i.mo1718s(i5) ? m21718i.mo1702c(i5) : bottomNavigationMenuView.mo16377e(16842808));
        setItemIconSize(m21718i.mo1705f(C2541l.f11549k0, getResources().getDimensionPixelSize(C2533d.f10965e)));
        if (m21718i.mo1718s(i3)) {
            setItemTextAppearanceInactive(m21718i.mo1713n(i3, 0));
        }
        if (m21718i.mo1718s(i4)) {
            setItemTextAppearanceActive(m21718i.mo1713n(i4, 0));
        }
        int i6 = C2541l.f11604p0;
        if (m21718i.mo1718s(i6)) {
            setItemTextColor(m21718i.mo1702c(i6));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            C1132w.m6327r0(this, m20621e(context2));
        }
        int i7 = C2541l.f11516h0;
        if (m21718i.mo1718s(i7)) {
            setElevation(m21718i.mo1705f(i7, 0));
        }
        C0474a.m2575o(getBackground().mutate(), C2569c.m12774b(context2, m21718i, C2541l.f11505g0));
        setLabelVisibilityMode(m21718i.mo1711l(C2541l.f11615q0, -1));
        m32972x8985bbc9(m21718i.mo1700a(C2541l.f11538j0, true));
        int mo1713n = m21718i.mo1713n(C2541l.f11527i0, 0);
        if (mo1713n != 0) {
            bottomNavigationMenuView.setItemBackgroundRes(mo1713n);
        } else {
            setItemRippleColor(C2569c.m12774b(context2, m21718i, C2541l.f11571m0));
        }
        int i8 = C2541l.f11626r0;
        if (m21718i.mo1718s(i8)) {
            mo16407f(m21718i.mo1713n(i8, 0));
        }
        m21718i.mo1719w();
        addView(bottomNavigationMenuView, layoutParams);
        if (m20622g()) {
            m20619c(context2);
        }
        c4682a.mo623V(new C4676a());
        m20620d();
    }

    /* renamed from: c */
    private void m20619c(Context context) {
        View view = new View(context);
        view.setBackgroundColor(C0453b.m2466b(context, C2532c.f10915a));
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(C2533d.f10973i)));
        addView(view);
    }

    /* renamed from: d */
    private void m20620d() {
        C4865s.m21732b(this, new C4677b());
    }

    /* renamed from: e */
    private C2588h m20621e(Context context) {
        C2588h c2588h = new C2588h();
        Drawable background = getBackground();
        if (background instanceof ColorDrawable) {
            c2588h.mo9303a0(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
        }
        c2588h.mo9296P(context);
        return c2588h;
    }

    /* renamed from: g */
    private boolean m20622g() {
        return Build.VERSION.SDK_INT < 21 && !(getBackground() instanceof C2588h);
    }

    private MenuInflater getMenuInflater() {
        if (this.f18177f == null) {
            this.f18177f = new C0883g(getContext());
        }
        return this.f18177f;
    }

    /* renamed from: f */
    public void mo16407f(int i) {
        this.f18175d.mo16448n(true);
        getMenuInflater().inflate(i, this.f18173b);
        this.f18175d.mo16448n(false);
        this.f18175d.mo537c(true);
    }

    public Drawable getItemBackground() {
        return this.f18174c.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f18174c.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f18174c.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f18174c.getIconTintList();
    }

    public ColorStateList getItemRippleColor() {
        return this.f18176e;
    }

    public int getItemTextAppearanceActive() {
        return this.f18174c.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f18174c.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f18174c.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f18174c.getLabelVisibilityMode();
    }

    public int getMaxItemCount() {
        return 5;
    }

    public Menu getMenu() {
        return this.f18173b;
    }

    public int getSelectedItemId() {
        return this.f18174c.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2592i.m12898e(this);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C4680e)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C4680e c4680e = (C4680e) parcelable;
        super.onRestoreInstanceState(c4680e.mo6138l());
        this.f18173b.mo620S(c4680e.f18182c);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C4680e c4680e = new C4680e(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        c4680e.f18182c = bundle;
        this.f18173b.mo622U(bundle);
        return c4680e;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            super.setElevation(f);
        }
        C2592i.m12897d(this, f);
    }

    public void setItemBackground(Drawable drawable) {
        this.f18174c.setItemBackground(drawable);
        this.f18176e = null;
    }

    public void setItemBackgroundResource(int i) {
        this.f18174c.setItemBackgroundRes(i);
        this.f18176e = null;
    }

    /* renamed from: setItemHorizontalTranslationEnabled */
    public void m32972x8985bbc9(boolean z) {
        if (this.f18174c.mo16378f() != z) {
            this.f18174c.m32973x8985bbc9(z);
            this.f18175d.mo537c(false);
        }
    }

    public void setItemIconSize(int i) {
        this.f18174c.setItemIconSize(i);
    }

    public void setItemIconSizeRes(int i) {
        setItemIconSize(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f18174c.setIconTintList(colorStateList);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        if (this.f18176e == colorStateList) {
            if (colorStateList != null || this.f18174c.getItemBackground() == null) {
                return;
            }
            this.f18174c.setItemBackground(null);
            return;
        }
        this.f18176e = colorStateList;
        if (colorStateList == null) {
            this.f18174c.setItemBackground(null);
            return;
        }
        ColorStateList m12802a = C2578b.m12802a(colorStateList);
        if (Build.VERSION.SDK_INT >= 21) {
            this.f18174c.setItemBackground(new RippleDrawable(m12802a, null, null));
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(1.0E-5f);
        Drawable m2578r = C0474a.m2578r(gradientDrawable);
        C0474a.m2575o(m2578r, m12802a);
        this.f18174c.setItemBackground(m2578r);
    }

    public void setItemTextAppearanceActive(int i) {
        this.f18174c.setItemTextAppearanceActive(i);
    }

    public void setItemTextAppearanceInactive(int i) {
        this.f18174c.setItemTextAppearanceInactive(i);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f18174c.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i) {
        if (this.f18174c.getLabelVisibilityMode() != i) {
            this.f18174c.setLabelVisibilityMode(i);
            this.f18175d.mo537c(false);
        }
    }

    /* renamed from: setOnNavigationItemReselectedListener */
    public void m32971xc376f64a(AbstractC4678c abstractC4678c) {
        this.f18179h = abstractC4678c;
    }

    /* renamed from: setOnNavigationItemSelectedListener */
    public void m32970x1806f817(AbstractC4679d abstractC4679d) {
        this.f18178g = abstractC4679d;
    }

    public void setSelectedItemId(int i) {
        MenuItem findItem = this.f18173b.findItem(i);
        if (findItem == null || this.f18173b.mo617O(findItem, this.f18175d, 0)) {
            return;
        }
        findItem.setChecked(true);
    }
}
