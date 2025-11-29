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
import androidx.appcompat.view.menu.C0126g;
import androidx.appcompat.widget.C0242g0;
import androidx.core.content.C0464b;
import androidx.core.graphics.drawable.C0485a;
import com.google.android.material.internal.C4956n;
import com.google.android.material.internal.C4962s;
import com.google.android.material.theme.p330a.C5108a;
import p006b.p007a.p014o.C0909g;
import p006b.p028g.p038l.C1110e0;
import p006b.p028g.p038l.C1158w;
import p006b.p042i.p043a.AbstractC1179a;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2574c;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p179v.C2611c;
import p063c.p120j.p121a.p168b.p180w.C2620b;
import p063c.p120j.p121a.p168b.p182y.C2630h;
import p063c.p120j.p121a.p168b.p182y.C2634i;

/* loaded from: classes.dex */
public class BottomNavigationView extends FrameLayout {

    /* renamed from: a */
    private static final int f18358a = C2582k.f11189i;

    /* renamed from: b */
    private final C0126g f18359b;

    /* renamed from: c */
    final BottomNavigationMenuView f18360c;

    /* renamed from: d */
    private final C4778b f18361d;

    /* renamed from: e */
    private ColorStateList f18362e;

    /* renamed from: f */
    private MenuInflater f18363f;

    /* renamed from: g */
    private AbstractC4774d f18364g;

    /* renamed from: h */
    private AbstractC4773c f18365h;

    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$a */
    /* loaded from: classes.dex */
    class C4771a implements C0126g.AbstractC0127a {
        C4771a() {
        }

        @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
        /* renamed from: a */
        public boolean mo10181a(C0126g c0126g, MenuItem menuItem) {
            if (BottomNavigationView.this.f18365h == null || menuItem.getItemId() != BottomNavigationView.this.getSelectedItemId()) {
                return BottomNavigationView.this.f18364g != null && !BottomNavigationView.this.f18364g.m11186a(menuItem);
            }
            BottomNavigationView.this.f18365h.m11187a(menuItem);
            return true;
        }

        @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
        /* renamed from: b */
        public void mo10180b(C0126g c0126g) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$b */
    /* loaded from: classes.dex */
    public class C4772b implements C4962s.AbstractC4966d {
        C4772b() {
        }

        @Override // com.google.android.material.internal.C4962s.AbstractC4966d
        /* renamed from: a */
        public C1110e0 mo10194a(View view, C1110e0 c1110e0, C4962s.C4967e c4967e) {
            c4967e.f19131d += c1110e0.m22837e();
            boolean z = true;
            if (C1158w.m22644B(view) != 1) {
                z = false;
            }
            int m22836f = c1110e0.m22836f();
            int m22835g = c1110e0.m22835g();
            c4967e.f19128a += z ? m22835g : m22836f;
            int i = c4967e.f19130c;
            if (!z) {
                m22836f = m22835g;
            }
            c4967e.f19130c = i + m22836f;
            c4967e.m10193a(view);
            return c1110e0;
        }
    }

    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$c */
    /* loaded from: classes.dex */
    public interface AbstractC4773c {
        /* renamed from: a */
        void m11187a(MenuItem menuItem);
    }

    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$d */
    /* loaded from: classes.dex */
    public interface AbstractC4774d {
        /* renamed from: a */
        boolean m11186a(MenuItem menuItem);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$e */
    /* loaded from: classes.dex */
    public static class C4775e extends AbstractC1179a {
        public static final Parcelable.Creator<C4775e> CREATOR = new C4776a();

        /* renamed from: c */
        Bundle f18368c;

        /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$e$a */
        /* loaded from: classes.dex */
        static class C4776a implements Parcelable.ClassLoaderCreator<C4775e> {
            C4776a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4775e createFromParcel(Parcel parcel) {
                return new C4775e(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C4775e createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C4775e(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C4775e[] newArray(int i) {
                return new C4775e[i];
            }
        }

        public C4775e(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m11185C(parcel, classLoader == null ? C4775e.class.getClassLoader() : classLoader);
        }

        public C4775e(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: C */
        private void m11185C(Parcel parcel, ClassLoader classLoader) {
            this.f18368c = parcel.readBundle(classLoader);
        }

        @Override // p006b.p042i.p043a.AbstractC1179a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.f18368c);
        }
    }

    public BottomNavigationView(Context context) {
        this(context, null);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10927e);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i) {
        super(C5108a.m9536c(context, attributeSet, i, f18358a), attributeSet, i);
        C4778b c4778b = new C4778b();
        this.f18361d = c4778b;
        Context context2 = getContext();
        C0126g c4777a = new C4777a(context2);
        this.f18359b = c4777a;
        BottomNavigationMenuView bottomNavigationMenuView = new BottomNavigationMenuView(context2);
        this.f18360c = bottomNavigationMenuView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        bottomNavigationMenuView.setLayoutParams(layoutParams);
        c4778b.m11180a(bottomNavigationMenuView);
        c4778b.m11179k(1);
        bottomNavigationMenuView.setPresenter(c4778b);
        c4777a.m27207b(c4778b);
        c4778b.mo10288i(getContext(), c4777a);
        int[] iArr = C2583l.f11528f0;
        int i2 = C2582k.f11189i;
        int i3 = C2583l.f11627o0;
        int i4 = C2583l.f11616n0;
        C0242g0 m10213i = C4956n.m10213i(context2, attributeSet, iArr, i, i2, i3, i4);
        int i5 = C2583l.f11594l0;
        bottomNavigationMenuView.setIconTintList(m10213i.m26738s(i5) ? m10213i.m26754c(i5) : bottomNavigationMenuView.m11205e(16842808));
        setItemIconSize(m10213i.m26751f(C2583l.f11583k0, getResources().getDimensionPixelSize(C2575d.f10999e)));
        if (m10213i.m26738s(i3)) {
            setItemTextAppearanceInactive(m10213i.m26743n(i3, 0));
        }
        if (m10213i.m26738s(i4)) {
            setItemTextAppearanceActive(m10213i.m26743n(i4, 0));
        }
        int i6 = C2583l.f11638p0;
        if (m10213i.m26738s(i6)) {
            setItemTextColor(m10213i.m26754c(i6));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            C1158w.m22566r0(this, m11193e(context2));
        }
        int i7 = C2583l.f11550h0;
        if (m10213i.m26738s(i7)) {
            setElevation(m10213i.m26751f(i7, 0));
        }
        C0485a.m25575o(getBackground().mutate(), C2611c.m17652b(context2, m10213i, C2583l.f11539g0));
        setLabelVisibilityMode(m10213i.m26745l(C2583l.f11649q0, -1));
        m11190x8985bbc9(m10213i.m26756a(C2583l.f11572j0, true));
        int m26743n = m10213i.m26743n(C2583l.f11561i0, 0);
        if (m26743n != 0) {
            bottomNavigationMenuView.setItemBackgroundRes(m26743n);
        } else {
            setItemRippleColor(C2611c.m17652b(context2, m10213i, C2583l.f11605m0));
        }
        int i8 = C2583l.f11660r0;
        if (m10213i.m26738s(i8)) {
            m11192f(m10213i.m26743n(i8, 0));
        }
        m10213i.m26734w();
        addView(bottomNavigationMenuView, layoutParams);
        if (m11191g()) {
            m11195c(context2);
        }
        c4777a.mo27116V(new C4771a());
        m11194d();
    }

    /* renamed from: c */
    private void m11195c(Context context) {
        View view = new View(context);
        view.setBackgroundColor(C0464b.m25682b(context, C2574c.f10949a));
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(C2575d.f11007i)));
        addView(view);
    }

    /* renamed from: d */
    private void m11194d() {
        C4962s.m10203b(this, new C4772b());
    }

    /* renamed from: e */
    private C2630h m11193e(Context context) {
        C2630h c2630h = new C2630h();
        Drawable background = getBackground();
        if (background instanceof ColorDrawable) {
            c2630h.m17592a0(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
        }
        c2630h.m17603P(context);
        return c2630h;
    }

    /* renamed from: g */
    private boolean m11191g() {
        return Build.VERSION.SDK_INT < 21 && !(getBackground() instanceof C2630h);
    }

    private MenuInflater getMenuInflater() {
        if (this.f18363f == null) {
            this.f18363f = new C0909g(getContext());
        }
        return this.f18363f;
    }

    /* renamed from: f */
    public void m11192f(int i) {
        this.f18361d.m11178n(true);
        getMenuInflater().inflate(i, this.f18359b);
        this.f18361d.m11178n(false);
        this.f18361d.mo10293c(true);
    }

    public Drawable getItemBackground() {
        return this.f18360c.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f18360c.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f18360c.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f18360c.getIconTintList();
    }

    public ColorStateList getItemRippleColor() {
        return this.f18362e;
    }

    public int getItemTextAppearanceActive() {
        return this.f18360c.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f18360c.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f18360c.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f18360c.getLabelVisibilityMode();
    }

    public int getMaxItemCount() {
        return 5;
    }

    public Menu getMenu() {
        return this.f18359b;
    }

    public int getSelectedItemId() {
        return this.f18360c.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2634i.m17547e(this);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C4775e)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C4775e c4775e = (C4775e) parcelable;
        super.onRestoreInstanceState(c4775e.m22495n());
        this.f18359b.m27215S(c4775e.f18368c);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C4775e c4775e = new C4775e(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        c4775e.f18368c = bundle;
        this.f18359b.m27213U(bundle);
        return c4775e;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            super.setElevation(f);
        }
        C2634i.m17548d(this, f);
    }

    public void setItemBackground(Drawable drawable) {
        this.f18360c.setItemBackground(drawable);
        this.f18362e = null;
    }

    public void setItemBackgroundResource(int i) {
        this.f18360c.setItemBackgroundRes(i);
        this.f18362e = null;
    }

    /* renamed from: setItemHorizontalTranslationEnabled */
    public void m11190x8985bbc9(boolean z) {
        if (this.f18360c.m11204f() != z) {
            this.f18360c.m11198x8985bbc9(z);
            this.f18361d.mo10293c(false);
        }
    }

    public void setItemIconSize(int i) {
        this.f18360c.setItemIconSize(i);
    }

    public void setItemIconSizeRes(int i) {
        setItemIconSize(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f18360c.setIconTintList(colorStateList);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        if (this.f18362e == colorStateList) {
            if (colorStateList != null || this.f18360c.getItemBackground() == null) {
                return;
            }
            this.f18360c.setItemBackground(null);
            return;
        }
        this.f18362e = colorStateList;
        if (colorStateList == null) {
            this.f18360c.setItemBackground(null);
            return;
        }
        ColorStateList m17628a = C2620b.m17628a(colorStateList);
        if (Build.VERSION.SDK_INT >= 21) {
            this.f18360c.setItemBackground(new RippleDrawable(m17628a, null, null));
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(1.0E-5f);
        Drawable m25572r = C0485a.m25572r(gradientDrawable);
        C0485a.m25575o(m25572r, m17628a);
        this.f18360c.setItemBackground(m25572r);
    }

    public void setItemTextAppearanceActive(int i) {
        this.f18360c.setItemTextAppearanceActive(i);
    }

    public void setItemTextAppearanceInactive(int i) {
        this.f18360c.setItemTextAppearanceInactive(i);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f18360c.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i) {
        if (this.f18360c.getLabelVisibilityMode() != i) {
            this.f18360c.setLabelVisibilityMode(i);
            this.f18361d.mo10293c(false);
        }
    }

    /* renamed from: setOnNavigationItemReselectedListener */
    public void m11189xc376f64a(AbstractC4773c abstractC4773c) {
        this.f18365h = abstractC4773c;
    }

    /* renamed from: setOnNavigationItemSelectedListener */
    public void m11188x1806f817(AbstractC4774d abstractC4774d) {
        this.f18364g = abstractC4774d;
    }

    public void setSelectedItemId(int i) {
        MenuItem findItem = this.f18359b.findItem(i);
        if (findItem == null || this.f18359b.m27219O(findItem, this.f18361d, 0)) {
            return;
        }
        findItem.setChecked(true);
    }
}
