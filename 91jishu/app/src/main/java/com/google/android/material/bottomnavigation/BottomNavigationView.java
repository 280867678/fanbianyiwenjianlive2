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
import com.google.android.material.internal.C4883n;
import com.google.android.material.internal.C4889s;
import com.google.android.material.theme.p325a.C5035a;
import p006b.p007a.p014o.C0901g;
import p006b.p028g.p038l.C1102e0;
import p006b.p028g.p038l.C1150w;
import p006b.p042i.p043a.AbstractC1171a;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2550c;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p177v.C2587c;
import p063c.p118i.p119a.p166b.p178w.C2596b;
import p063c.p118i.p119a.p166b.p180y.C2606h;
import p063c.p118i.p119a.p166b.p180y.C2610i;

/* loaded from: classes.dex */
public class BottomNavigationView extends FrameLayout {

    /* renamed from: a */
    private static final int f18185a = C2558k.f11161i;

    /* renamed from: b */
    private final C0126g f18186b;

    /* renamed from: c */
    final BottomNavigationMenuView f18187c;

    /* renamed from: d */
    private final C4705b f18188d;

    /* renamed from: e */
    private ColorStateList f18189e;

    /* renamed from: f */
    private MenuInflater f18190f;

    /* renamed from: g */
    private AbstractC4701d f18191g;

    /* renamed from: h */
    private AbstractC4700c f18192h;

    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$a */
    /* loaded from: classes.dex */
    class C4698a implements C0126g.AbstractC0127a {
        C4698a() {
        }

        @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
        /* renamed from: a */
        public boolean mo9271a(C0126g c0126g, MenuItem menuItem) {
            if (BottomNavigationView.this.f18192h == null || menuItem.getItemId() != BottomNavigationView.this.getSelectedItemId()) {
                return BottomNavigationView.this.f18191g != null && !BottomNavigationView.this.f18191g.m10276a(menuItem);
            }
            BottomNavigationView.this.f18192h.m10277a(menuItem);
            return true;
        }

        @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
        /* renamed from: b */
        public void mo9270b(C0126g c0126g) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$b */
    /* loaded from: classes.dex */
    public class C4699b implements C4889s.AbstractC4893d {
        C4699b() {
        }

        @Override // com.google.android.material.internal.C4889s.AbstractC4893d
        /* renamed from: a */
        public C1102e0 mo9284a(View view, C1102e0 c1102e0, C4889s.C4894e c4894e) {
            c4894e.f18958d += c1102e0.m21792e();
            boolean z = true;
            if (C1150w.m21599B(view) != 1) {
                z = false;
            }
            int m21791f = c1102e0.m21791f();
            int m21790g = c1102e0.m21790g();
            c4894e.f18955a += z ? m21790g : m21791f;
            int i = c4894e.f18957c;
            if (!z) {
                m21791f = m21790g;
            }
            c4894e.f18957c = i + m21791f;
            c4894e.m9283a(view);
            return c1102e0;
        }
    }

    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$c */
    /* loaded from: classes.dex */
    public interface AbstractC4700c {
        /* renamed from: a */
        void m10277a(MenuItem menuItem);
    }

    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$d */
    /* loaded from: classes.dex */
    public interface AbstractC4701d {
        /* renamed from: a */
        boolean m10276a(MenuItem menuItem);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$e */
    /* loaded from: classes.dex */
    public static class C4702e extends AbstractC1171a {
        public static final Parcelable.Creator<C4702e> CREATOR = new C4703a();

        /* renamed from: c */
        Bundle f18195c;

        /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$e$a */
        /* loaded from: classes.dex */
        static class C4703a implements Parcelable.ClassLoaderCreator<C4702e> {
            C4703a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4702e createFromParcel(Parcel parcel) {
                return new C4702e(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C4702e createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C4702e(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C4702e[] newArray(int i) {
                return new C4702e[i];
            }
        }

        public C4702e(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m10275C(parcel, classLoader == null ? C4702e.class.getClassLoader() : classLoader);
        }

        public C4702e(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: C */
        private void m10275C(Parcel parcel, ClassLoader classLoader) {
            this.f18195c = parcel.readBundle(classLoader);
        }

        @Override // p006b.p042i.p043a.AbstractC1171a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.f18195c);
        }
    }

    public BottomNavigationView(Context context) {
        this(context, null);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10899e);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i) {
        super(C5035a.m8626c(context, attributeSet, i, f18185a), attributeSet, i);
        C4705b c4705b = new C4705b();
        this.f18188d = c4705b;
        Context context2 = getContext();
        C0126g c4704a = new C4704a(context2);
        this.f18186b = c4704a;
        BottomNavigationMenuView bottomNavigationMenuView = new BottomNavigationMenuView(context2);
        this.f18187c = bottomNavigationMenuView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        bottomNavigationMenuView.setLayoutParams(layoutParams);
        c4705b.m10270a(bottomNavigationMenuView);
        c4705b.m10269k(1);
        bottomNavigationMenuView.setPresenter(c4705b);
        c4704a.m26172b(c4705b);
        c4705b.mo9378i(getContext(), c4704a);
        int[] iArr = C2559l.f11500f0;
        int i2 = C2558k.f11161i;
        int i3 = C2559l.f11599o0;
        int i4 = C2559l.f11588n0;
        C0242g0 m9303i = C4883n.m9303i(context2, attributeSet, iArr, i, i2, i3, i4);
        int i5 = C2559l.f11566l0;
        bottomNavigationMenuView.setIconTintList(m9303i.m25703s(i5) ? m9303i.m25719c(i5) : bottomNavigationMenuView.m10295e(16842808));
        setItemIconSize(m9303i.m25716f(C2559l.f11555k0, getResources().getDimensionPixelSize(C2551d.f10971e)));
        if (m9303i.m25703s(i3)) {
            setItemTextAppearanceInactive(m9303i.m25708n(i3, 0));
        }
        if (m9303i.m25703s(i4)) {
            setItemTextAppearanceActive(m9303i.m25708n(i4, 0));
        }
        int i6 = C2559l.f11610p0;
        if (m9303i.m25703s(i6)) {
            setItemTextColor(m9303i.m25719c(i6));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            C1150w.m21521r0(this, m10283e(context2));
        }
        int i7 = C2559l.f11522h0;
        if (m9303i.m25703s(i7)) {
            setElevation(m9303i.m25716f(i7, 0));
        }
        C0485a.m24540o(getBackground().mutate(), C2587c.m16645b(context2, m9303i, C2559l.f11511g0));
        setLabelVisibilityMode(m9303i.m25710l(C2559l.f11621q0, -1));
        m10280x8985bbc9(m9303i.m25721a(C2559l.f11544j0, true));
        int m25708n = m9303i.m25708n(C2559l.f11533i0, 0);
        if (m25708n != 0) {
            bottomNavigationMenuView.setItemBackgroundRes(m25708n);
        } else {
            setItemRippleColor(C2587c.m16645b(context2, m9303i, C2559l.f11577m0));
        }
        int i8 = C2559l.f11632r0;
        if (m9303i.m25703s(i8)) {
            m10282f(m9303i.m25708n(i8, 0));
        }
        m9303i.m25699w();
        addView(bottomNavigationMenuView, layoutParams);
        if (m10281g()) {
            m10285c(context2);
        }
        c4704a.mo26081V(new C4698a());
        m10284d();
    }

    /* renamed from: c */
    private void m10285c(Context context) {
        View view = new View(context);
        view.setBackgroundColor(C0464b.m24647b(context, C2550c.f10921a));
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(C2551d.f10979i)));
        addView(view);
    }

    /* renamed from: d */
    private void m10284d() {
        C4889s.m9293b(this, new C4699b());
    }

    /* renamed from: e */
    private C2606h m10283e(Context context) {
        C2606h c2606h = new C2606h();
        Drawable background = getBackground();
        if (background instanceof ColorDrawable) {
            c2606h.m16585a0(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
        }
        c2606h.m16596P(context);
        return c2606h;
    }

    /* renamed from: g */
    private boolean m10281g() {
        return Build.VERSION.SDK_INT < 21 && !(getBackground() instanceof C2606h);
    }

    private MenuInflater getMenuInflater() {
        if (this.f18190f == null) {
            this.f18190f = new C0901g(getContext());
        }
        return this.f18190f;
    }

    /* renamed from: f */
    public void m10282f(int i) {
        this.f18188d.m10268n(true);
        getMenuInflater().inflate(i, this.f18186b);
        this.f18188d.m10268n(false);
        this.f18188d.mo9383c(true);
    }

    public Drawable getItemBackground() {
        return this.f18187c.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f18187c.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f18187c.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f18187c.getIconTintList();
    }

    public ColorStateList getItemRippleColor() {
        return this.f18189e;
    }

    public int getItemTextAppearanceActive() {
        return this.f18187c.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f18187c.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f18187c.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f18187c.getLabelVisibilityMode();
    }

    public int getMaxItemCount() {
        return 5;
    }

    public Menu getMenu() {
        return this.f18186b;
    }

    public int getSelectedItemId() {
        return this.f18187c.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2610i.m16540e(this);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C4702e)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C4702e c4702e = (C4702e) parcelable;
        super.onRestoreInstanceState(c4702e.m21450l());
        this.f18186b.m26180S(c4702e.f18195c);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C4702e c4702e = new C4702e(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        c4702e.f18195c = bundle;
        this.f18186b.m26178U(bundle);
        return c4702e;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            super.setElevation(f);
        }
        C2610i.m16541d(this, f);
    }

    public void setItemBackground(Drawable drawable) {
        this.f18187c.setItemBackground(drawable);
        this.f18189e = null;
    }

    public void setItemBackgroundResource(int i) {
        this.f18187c.setItemBackgroundRes(i);
        this.f18189e = null;
    }

    /* renamed from: setItemHorizontalTranslationEnabled */
    public void m10280x8985bbc9(boolean z) {
        if (this.f18187c.m10294f() != z) {
            this.f18187c.m10288x8985bbc9(z);
            this.f18188d.mo9383c(false);
        }
    }

    public void setItemIconSize(int i) {
        this.f18187c.setItemIconSize(i);
    }

    public void setItemIconSizeRes(int i) {
        setItemIconSize(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f18187c.setIconTintList(colorStateList);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        if (this.f18189e == colorStateList) {
            if (colorStateList != null || this.f18187c.getItemBackground() == null) {
                return;
            }
            this.f18187c.setItemBackground(null);
            return;
        }
        this.f18189e = colorStateList;
        if (colorStateList == null) {
            this.f18187c.setItemBackground(null);
            return;
        }
        ColorStateList m16621a = C2596b.m16621a(colorStateList);
        if (Build.VERSION.SDK_INT >= 21) {
            this.f18187c.setItemBackground(new RippleDrawable(m16621a, null, null));
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(1.0E-5f);
        Drawable m24537r = C0485a.m24537r(gradientDrawable);
        C0485a.m24540o(m24537r, m16621a);
        this.f18187c.setItemBackground(m24537r);
    }

    public void setItemTextAppearanceActive(int i) {
        this.f18187c.setItemTextAppearanceActive(i);
    }

    public void setItemTextAppearanceInactive(int i) {
        this.f18187c.setItemTextAppearanceInactive(i);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f18187c.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i) {
        if (this.f18187c.getLabelVisibilityMode() != i) {
            this.f18187c.setLabelVisibilityMode(i);
            this.f18188d.mo9383c(false);
        }
    }

    /* renamed from: setOnNavigationItemReselectedListener */
    public void m10279xc376f64a(AbstractC4700c abstractC4700c) {
        this.f18192h = abstractC4700c;
    }

    /* renamed from: setOnNavigationItemSelectedListener */
    public void m10278x1806f817(AbstractC4701d abstractC4701d) {
        this.f18191g = abstractC4701d;
    }

    public void setSelectedItemId(int i) {
        MenuItem findItem = this.f18186b.findItem(i);
        if (findItem == null || this.f18186b.m26184O(findItem, this.f18188d, 0)) {
            return;
        }
        findItem.setChecked(true);
    }
}
