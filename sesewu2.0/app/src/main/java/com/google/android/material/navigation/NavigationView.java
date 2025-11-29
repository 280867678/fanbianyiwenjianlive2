package com.google.android.material.navigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.qq.ssw6.R;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p179f0.ContextCompat;
import tencent.p249h8.ElevationOverlayProvider;
import tencent.p333k.AppCompatResources;
import tencent.p342k8.NavigationMenu;
import tencent.p342k8.NavigationMenuPresenter;
import tencent.p342k8.ThemeEnforcement;
import tencent.p426n.SupportMenuInflater;
import tencent.p457o.MenuBuilder;
import tencent.p457o.MenuItemImpl;
import tencent.p458o0.ViewCompat;
import tencent.p458o0.WindowInsetsCompat;
import tencent.p488p.TintTypedArray;
import tencent.p559r8.AbsoluteCornerSize;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p559r8.ShapeAppearanceModel;
import tencent.p613t0.AbsSavedState;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p745x8.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class NavigationView extends ScrimInsetsFrameLayout {

    /* renamed from: m */
    public static final int[] f2330m = {16842912};

    /* renamed from: n */
    public static final int[] f2331n = {-16842910};

    /* renamed from: f */
    public final NavigationMenu f2332f;

    /* renamed from: g */
    public final NavigationMenuPresenter f2333g;

    /* renamed from: h */
    public AbstractC0412b f2334h;

    /* renamed from: i */
    public final int f2335i;

    /* renamed from: j */
    public final int[] f2336j;

    /* renamed from: k */
    public MenuInflater f2337k;

    /* renamed from: l */
    public ViewTreeObserver.OnGlobalLayoutListener f2338l;

    /* renamed from: com.google.android.material.navigation.NavigationView$a */
    /* loaded from: classes.dex */
    public class C0411a implements MenuBuilder.AbstractC3572a {
        public C0411a() {
        }

        @Override // tencent.p457o.MenuBuilder.AbstractC3572a
        /* renamed from: a */
        public boolean mo6654a(MenuBuilder gVar, MenuItem menuItem) {
            AbstractC0412b bVar = NavigationView.this.f2334h;
            return bVar != null && bVar.m11741a(menuItem);
        }

        @Override // tencent.p457o.MenuBuilder.AbstractC3572a
        /* renamed from: b */
        public void mo6653b(MenuBuilder gVar) {
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationView$b */
    /* loaded from: classes.dex */
    public interface AbstractC0412b {
        /* renamed from: a */
        boolean m11741a(MenuItem menuItem);
    }

    public NavigationView(Context context) {
        this(context, null);
    }

    private MenuInflater getMenuInflater() {
        if (this.f2337k == null) {
            this.f2337k = new SupportMenuInflater(getContext());
        }
        return this.f2337k;
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    /* renamed from: a */
    public void mo11743a(WindowInsetsCompat b0Var) {
        NavigationMenuPresenter dVar = this.f2333g;
        Objects.requireNonNull(dVar);
        int e = b0Var.m6588e();
        if (dVar.f12697r != e) {
            dVar.f12697r = e;
            dVar.m7411n();
        }
        NavigationMenuView navigationMenuView = dVar.f12680a;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, b0Var.m6591b());
        ViewCompat.m6536c(dVar.f12681b, b0Var);
    }

    /* renamed from: b */
    public final ColorStateList m11742b(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        Context context = getContext();
        int i2 = typedValue.resourceId;
        ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
        ColorStateList colorStateList = context.getColorStateList(i2);
        if (!getContext().getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i3 = typedValue.data;
        int defaultColor = colorStateList.getDefaultColor();
        int[] iArr = f2331n;
        return new ColorStateList(new int[][]{iArr, f2330m, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateList.getColorForState(iArr, defaultColor), i3, defaultColor});
    }

    public MenuItem getCheckedItem() {
        return this.f2333g.f12684e.f12702b;
    }

    public int getHeaderCount() {
        return this.f2333g.f12681b.getChildCount();
    }

    public Drawable getItemBackground() {
        return this.f2333g.f12690k;
    }

    public int getItemHorizontalPadding() {
        return this.f2333g.f12691l;
    }

    public int getItemIconPadding() {
        return this.f2333g.f12692m;
    }

    public ColorStateList getItemIconTintList() {
        return this.f2333g.f12689j;
    }

    public int getItemMaxLines() {
        return this.f2333g.f12696q;
    }

    public ColorStateList getItemTextColor() {
        return this.f2333g.f12688i;
    }

    public Menu getMenu() {
        return this.f2332f;
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof MaterialShapeDrawable) {
            AnimatorSetCompat.m2321q0(this, (MaterialShapeDrawable) background);
        }
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f2338l);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), this.f2335i), 1073741824);
        } else if (mode == 0) {
            i = View.MeasureSpec.makeMeasureSpec(this.f2335i, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0413c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0413c cVar = (C0413c) parcelable;
        super.onRestoreInstanceState(cVar.f20428a);
        this.f2332f.m6658w(cVar.f2339c);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0413c cVar = new C0413c(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        cVar.f2339c = bundle;
        this.f2332f.m6656y(bundle);
        return cVar;
    }

    public void setCheckedItem(int i) {
        MenuItem findItem = this.f2332f.findItem(i);
        if (findItem != null) {
            this.f2333g.f12684e.m7409b((MenuItemImpl) findItem);
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        AnimatorSetCompat.m2323p0(this, f);
    }

    public void setItemBackground(Drawable drawable) {
        NavigationMenuPresenter dVar = this.f2333g;
        dVar.f12690k = drawable;
        dVar.mo5227f(false);
    }

    public void setItemBackgroundResource(int i) {
        Context context = getContext();
        Object obj = ContextCompat.f8603a;
        setItemBackground(context.getDrawable(i));
    }

    public void setItemHorizontalPadding(int i) {
        NavigationMenuPresenter dVar = this.f2333g;
        dVar.f12691l = i;
        dVar.mo5227f(false);
    }

    public void setItemHorizontalPaddingResource(int i) {
        this.f2333g.m7414e(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconPadding(int i) {
        NavigationMenuPresenter dVar = this.f2333g;
        dVar.f12692m = i;
        dVar.mo5227f(false);
    }

    public void setItemIconPaddingResource(int i) {
        this.f2333g.m7413l(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconSize(int i) {
        NavigationMenuPresenter dVar = this.f2333g;
        if (dVar.f12693n != i) {
            dVar.f12693n = i;
            dVar.f12694o = true;
            dVar.mo5227f(false);
        }
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        NavigationMenuPresenter dVar = this.f2333g;
        dVar.f12689j = colorStateList;
        dVar.mo5227f(false);
    }

    public void setItemMaxLines(int i) {
        NavigationMenuPresenter dVar = this.f2333g;
        dVar.f12696q = i;
        dVar.mo5227f(false);
    }

    public void setItemTextAppearance(int i) {
        NavigationMenuPresenter dVar = this.f2333g;
        dVar.f12686g = i;
        dVar.f12687h = true;
        dVar.mo5227f(false);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        NavigationMenuPresenter dVar = this.f2333g;
        dVar.f12688i = colorStateList;
        dVar.mo5227f(false);
    }

    public void setNavigationItemSelectedListener(AbstractC0412b bVar) {
        this.f2334h = bVar;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        super.setOverScrollMode(i);
        NavigationMenuPresenter dVar = this.f2333g;
        if (dVar != null) {
            dVar.f12699t = i;
            NavigationMenuView navigationMenuView = dVar.f12680a;
            if (navigationMenuView != null) {
                navigationMenuView.setOverScrollMode(i);
            }
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationView$c */
    /* loaded from: classes.dex */
    public static class C0413c extends AbsSavedState {
        public static final Parcelable.Creator<C0413c> CREATOR = new C0414a();

        /* renamed from: c */
        public Bundle f2339c;

        /* renamed from: com.google.android.material.navigation.NavigationView$c$a */
        /* loaded from: classes.dex */
        public static class C0414a implements Parcelable.ClassLoaderCreator<C0413c> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public C0413c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0413c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new C0413c[i];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new C0413c(parcel, null);
            }
        }

        public C0413c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2339c = parcel.readBundle(classLoader);
        }

        @Override // tencent.p613t0.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f20428a, i);
            parcel.writeBundle(this.f2339c);
        }

        public C0413c(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.navigationViewStyle);
    }

    public NavigationView(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, i, 2131755719), attributeSet, i);
        ColorStateList colorStateList;
        boolean z;
        int i2;
        NavigationMenuPresenter dVar = new NavigationMenuPresenter();
        this.f2333g = dVar;
        this.f2336j = new int[2];
        Context context2 = getContext();
        NavigationMenu cVar = new NavigationMenu(context2);
        this.f2332f = cVar;
        TintTypedArray e = ThemeEnforcement.m7400e(context2, attributeSet, C5582a.f21222L, i, 2131755719, new int[0]);
        if (e.m5159p(0)) {
            Drawable g = e.m5168g(0);
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            setBackground(g);
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            ShapeAppearanceModel a = ShapeAppearanceModel.m3848b(context2, attributeSet, i, 2131755719, new AbsoluteCornerSize(0)).m3844a();
            Drawable background = getBackground();
            MaterialShapeDrawable hVar = new MaterialShapeDrawable(a);
            if (background instanceof ColorDrawable) {
                hVar.m3862q(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            hVar.f19615a.f19638b = new ElevationOverlayProvider(context2);
            hVar.m3878B();
            AtomicInteger atomicInteger2 = ViewCompat.f15283a;
            setBackground(hVar);
        }
        if (e.m5159p(3)) {
            setElevation(e.m5169f(3, 0));
        }
        setFitsSystemWindows(e.m5174a(1, false));
        this.f2335i = e.m5169f(2, 0);
        if (e.m5159p(9)) {
            colorStateList = e.m5172c(9);
        } else {
            colorStateList = m11742b(16842808);
        }
        if (e.m5159p(18)) {
            i2 = e.m5162m(18, 0);
            z = true;
        } else {
            i2 = 0;
            z = false;
        }
        if (e.m5159p(8)) {
            setItemIconSize(e.m5169f(8, 0));
        }
        ColorStateList c = e.m5159p(19) ? e.m5172c(19) : null;
        if (!z && c == null) {
            c = m11742b(16842806);
        }
        Drawable g2 = e.m5168g(5);
        if (g2 == null) {
            if (e.m5159p(11) || e.m5159p(12)) {
                MaterialShapeDrawable hVar2 = new MaterialShapeDrawable(ShapeAppearanceModel.m3849a(getContext(), e.m5162m(11, 0), e.m5162m(12, 0), new AbsoluteCornerSize(0)).m3844a());
                hVar2.m3862q(AnimatorSetCompat.m2367N(getContext(), e, 13));
                g2 = new InsetDrawable((Drawable) hVar2, e.m5169f(16, 0), e.m5169f(17, 0), e.m5169f(15, 0), e.m5169f(14, 0));
            }
        }
        if (e.m5159p(6)) {
            dVar.m7414e(e.m5169f(6, 0));
        }
        int f = e.m5169f(7, 0);
        setItemMaxLines(e.m5165j(10, 1));
        cVar.f15130e = new C0411a();
        dVar.f12683d = 1;
        dVar.mo5231b(context2, cVar);
        dVar.f12689j = colorStateList;
        dVar.mo5227f(false);
        int overScrollMode = getOverScrollMode();
        dVar.f12699t = overScrollMode;
        NavigationMenuView navigationMenuView = dVar.f12680a;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(overScrollMode);
        }
        if (z) {
            dVar.f12686g = i2;
            dVar.f12687h = true;
            dVar.mo5227f(false);
        }
        dVar.f12688i = c;
        dVar.mo5227f(false);
        dVar.f12690k = g2;
        dVar.mo5227f(false);
        dVar.m7413l(f);
        cVar.m6671b(dVar, cVar.f15126a);
        if (dVar.f12680a == null) {
            NavigationMenuView navigationMenuView2 = (NavigationMenuView) dVar.f12685f.inflate(R.layout.design_navigation_menu, (ViewGroup) this, false);
            dVar.f12680a = navigationMenuView2;
            navigationMenuView2.setAccessibilityDelegateCompat(new NavigationMenuPresenter.C2859h(dVar.f12680a));
            if (dVar.f12684e == null) {
                dVar.f12684e = new NavigationMenuPresenter.C2854c();
            }
            int i3 = dVar.f12699t;
            if (i3 != -1) {
                dVar.f12680a.setOverScrollMode(i3);
            }
            dVar.f12681b = (LinearLayout) dVar.f12685f.inflate(R.layout.design_navigation_item_header, (ViewGroup) dVar.f12680a, false);
            dVar.f12680a.setAdapter(dVar.f12684e);
        }
        addView(dVar.f12680a);
        if (e.m5159p(20)) {
            int m = e.m5162m(20, 0);
            dVar.m7412m(true);
            getMenuInflater().inflate(m, cVar);
            dVar.m7412m(false);
            dVar.mo5227f(false);
        }
        if (e.m5159p(4)) {
            dVar.f12681b.addView(dVar.f12685f.inflate(e.m5162m(4, 0), (ViewGroup) dVar.f12681b, false));
            NavigationMenuView navigationMenuView3 = dVar.f12680a;
            navigationMenuView3.setPadding(0, 0, 0, navigationMenuView3.getPaddingBottom());
        }
        e.f16731b.recycle();
        this.f2338l = new tencent.p373l8.NavigationView(this);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f2338l);
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem findItem = this.f2332f.findItem(menuItem.getItemId());
        if (findItem != null) {
            this.f2333g.f12684e.m7409b((MenuItemImpl) findItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }
}
