package com.google.android.material.navigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.FrameLayout;
import com.qq.ssw6.R;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p249h8.ElevationOverlayProvider;
import tencent.p342k8.ThemeEnforcement;
import tencent.p373l8.NavigationBarMenu;
import tencent.p373l8.NavigationBarPresenter;
import tencent.p426n.SupportMenuInflater;
import tencent.p457o.MenuBuilder;
import tencent.p457o.MenuView;
import tencent.p458o0.ViewCompat;
import tencent.p488p.TintTypedArray;
import tencent.p497p8.RippleUtils;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p613t0.AbsSavedState;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p745x8.MaterialThemeOverlay;

/* loaded from: classes.dex */
public abstract class NavigationBarView extends FrameLayout {

    /* renamed from: a */
    public final NavigationBarMenu f2322a;

    /* renamed from: b */
    public final NavigationBarMenuView f2323b;

    /* renamed from: c */
    public final NavigationBarPresenter f2324c;

    /* renamed from: d */
    public ColorStateList f2325d;

    /* renamed from: e */
    public MenuInflater f2326e;

    /* renamed from: f */
    public AbstractC0408c f2327f;

    /* renamed from: g */
    public AbstractC0407b f2328g;

    /* renamed from: com.google.android.material.navigation.NavigationBarView$a */
    /* loaded from: classes.dex */
    public class C0406a implements MenuBuilder.AbstractC3572a {
        public C0406a() {
        }

        @Override // tencent.p457o.MenuBuilder.AbstractC3572a
        /* renamed from: a */
        public boolean mo6654a(MenuBuilder gVar, MenuItem menuItem) {
            if (NavigationBarView.this.f2328g == null || menuItem.getItemId() != NavigationBarView.this.getSelectedItemId()) {
                AbstractC0408c cVar = NavigationBarView.this.f2327f;
                return cVar != null && !cVar.mo8120a(menuItem);
            }
            NavigationBarView.this.f2328g.m11744a(menuItem);
            return true;
        }

        @Override // tencent.p457o.MenuBuilder.AbstractC3572a
        /* renamed from: b */
        public void mo6653b(MenuBuilder gVar) {
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationBarView$b */
    /* loaded from: classes.dex */
    public interface AbstractC0407b {
        /* renamed from: a */
        void m11744a(MenuItem menuItem);
    }

    /* renamed from: com.google.android.material.navigation.NavigationBarView$c */
    /* loaded from: classes.dex */
    public interface AbstractC0408c {
        /* renamed from: a */
        boolean mo8120a(MenuItem menuItem);
    }

    /* renamed from: com.google.android.material.navigation.NavigationBarView$d */
    /* loaded from: classes.dex */
    public static class C0409d extends AbsSavedState {
        public static final Parcelable.Creator<C0409d> CREATOR = new C0410a();

        /* renamed from: c */
        public Bundle f2329c;

        /* renamed from: com.google.android.material.navigation.NavigationBarView$d$a */
        /* loaded from: classes.dex */
        public static class C0410a implements Parcelable.ClassLoaderCreator<C0409d> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public C0409d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0409d(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new C0409d[i];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new C0409d(parcel, null);
            }
        }

        public C0409d(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // tencent.p613t0.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f20428a, i);
            parcel.writeBundle(this.f2329c);
        }

        public C0409d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2329c = parcel.readBundle(classLoader == null ? C0409d.class.getClassLoader() : classLoader);
        }
    }

    public NavigationBarView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, i, i2), attributeSet, i);
        NavigationBarPresenter bVar = new NavigationBarPresenter();
        this.f2324c = bVar;
        Context context2 = getContext();
        TintTypedArray e = ThemeEnforcement.m7400e(context2, attributeSet, C5582a.f21220J, i, i2, 7, 6);
        NavigationBarMenu aVar = new NavigationBarMenu(context2, getClass(), getMaxItemCount());
        this.f2322a = aVar;
        NavigationBarMenuView a = mo11737a(context2);
        this.f2323b = a;
        bVar.f13241b = a;
        bVar.f13243d = 1;
        a.setPresenter(bVar);
        aVar.m6671b(bVar, aVar.f15126a);
        getContext();
        bVar.f13240a = aVar;
        bVar.f13241b.f2321s = aVar;
        if (e.m5159p(4)) {
            a.setIconTintList(e.m5172c(4));
        } else {
            a.setIconTintList(a.m11746c(16842808));
        }
        setItemIconSize(e.m5169f(3, getResources().getDimensionPixelSize(R.dimen.mtrl_navigation_bar_item_default_icon_size)));
        if (e.m5159p(7)) {
            setItemTextAppearanceInactive(e.m5162m(7, 0));
        }
        if (e.m5159p(6)) {
            setItemTextAppearanceActive(e.m5162m(6, 0));
        }
        if (e.m5159p(8)) {
            setItemTextColor(e.m5172c(8));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            MaterialShapeDrawable hVar = new MaterialShapeDrawable();
            Drawable background = getBackground();
            if (background instanceof ColorDrawable) {
                hVar.m3862q(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            hVar.f19615a.f19638b = new ElevationOverlayProvider(context2);
            hVar.m3878B();
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            setBackground(hVar);
        }
        if (e.m5159p(1)) {
            setElevation(e.m5169f(1, 0));
        }
        getBackground().mutate().setTintList(AnimatorSetCompat.m2367N(context2, e, 0));
        setLabelVisibilityMode(e.m5164k(9, -1));
        int m = e.m5162m(2, 0);
        if (m != 0) {
            a.setItemBackgroundRes(m);
        } else {
            setItemRippleColor(AnimatorSetCompat.m2367N(context2, e, 5));
        }
        if (e.m5159p(10)) {
            int m2 = e.m5162m(10, 0);
            bVar.f13242c = true;
            getMenuInflater().inflate(m2, aVar);
            bVar.f13242c = false;
            bVar.mo5227f(true);
        }
        e.f16731b.recycle();
        addView(a);
        aVar.f15130e = new C0406a();
        AnimatorSetCompat.m2304z(this, new tencent.p373l8.NavigationBarView(this));
    }

    private MenuInflater getMenuInflater() {
        if (this.f2326e == null) {
            this.f2326e = new SupportMenuInflater(getContext());
        }
        return this.f2326e;
    }

    /* renamed from: a */
    public abstract NavigationBarMenuView mo11737a(Context context);

    public Drawable getItemBackground() {
        return this.f2323b.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f2323b.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f2323b.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f2323b.getIconTintList();
    }

    public ColorStateList getItemRippleColor() {
        return this.f2325d;
    }

    public int getItemTextAppearanceActive() {
        return this.f2323b.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f2323b.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f2323b.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f2323b.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    public Menu getMenu() {
        return this.f2322a;
    }

    public MenuView getMenuView() {
        return this.f2323b;
    }

    public NavigationBarPresenter getPresenter() {
        return this.f2324c;
    }

    public int getSelectedItemId() {
        return this.f2323b.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof MaterialShapeDrawable) {
            AnimatorSetCompat.m2321q0(this, (MaterialShapeDrawable) background);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0409d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0409d dVar = (C0409d) parcelable;
        super.onRestoreInstanceState(dVar.f20428a);
        this.f2322a.m6658w(dVar.f2329c);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0409d dVar = new C0409d(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        dVar.f2329c = bundle;
        this.f2322a.m6656y(bundle);
        return dVar;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        AnimatorSetCompat.m2323p0(this, f);
    }

    public void setItemBackground(Drawable drawable) {
        this.f2323b.setItemBackground(drawable);
        this.f2325d = null;
    }

    public void setItemBackgroundResource(int i) {
        this.f2323b.setItemBackgroundRes(i);
        this.f2325d = null;
    }

    public void setItemIconSize(int i) {
        this.f2323b.setItemIconSize(i);
    }

    public void setItemIconSizeRes(int i) {
        setItemIconSize(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f2323b.setIconTintList(colorStateList);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        if (this.f2325d != colorStateList) {
            this.f2325d = colorStateList;
            if (colorStateList == null) {
                this.f2323b.setItemBackground(null);
                return;
            }
            this.f2323b.setItemBackground(new RippleDrawable(RippleUtils.m4941a(colorStateList), null, null));
        } else if (colorStateList == null && this.f2323b.getItemBackground() != null) {
            this.f2323b.setItemBackground(null);
        }
    }

    public void setItemTextAppearanceActive(int i) {
        this.f2323b.setItemTextAppearanceActive(i);
    }

    public void setItemTextAppearanceInactive(int i) {
        this.f2323b.setItemTextAppearanceInactive(i);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f2323b.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i) {
        if (this.f2323b.getLabelVisibilityMode() != i) {
            this.f2323b.setLabelVisibilityMode(i);
            this.f2324c.mo5227f(false);
        }
    }

    public void setOnItemReselectedListener(AbstractC0407b bVar) {
        this.f2328g = bVar;
    }

    public void setOnItemSelectedListener(AbstractC0408c cVar) {
        this.f2327f = cVar;
    }

    public void setSelectedItemId(int i) {
        MenuItem findItem = this.f2322a.findItem(i);
        if (findItem != null && !this.f2322a.m6662s(findItem, this.f2324c, 0)) {
            findItem.setChecked(true);
        }
    }
}
