package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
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
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.C4209R;
import com.google.android.material.internal.ThemeEnforcement;

/* loaded from: classes.dex */
public class BottomNavigationView extends FrameLayout {

    /* renamed from: a */
    private static final int f23946a = 1;

    /* renamed from: b */
    private final MenuBuilder f23947b;

    /* renamed from: c */
    private final BottomNavigationMenuView f23948c;

    /* renamed from: d */
    private final BottomNavigationPresenter f23949d;

    /* renamed from: e */
    private MenuInflater f23950e;

    /* renamed from: f */
    private AbstractC4242b f23951f;

    /* renamed from: g */
    private AbstractC4241a f23952g;

    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$a */
    /* loaded from: classes.dex */
    public interface AbstractC4241a {
        /* renamed from: a */
        void m17871a(@NonNull MenuItem menuItem);
    }

    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$b */
    /* loaded from: classes.dex */
    public interface AbstractC4242b {
        /* renamed from: a */
        boolean m17870a(@NonNull MenuItem menuItem);
    }

    public int getMaxItemCount() {
        return 5;
    }

    public BottomNavigationView(Context context) {
        this(context, null);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C4209R.attr.bottomNavigationStyle);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f23949d = new BottomNavigationPresenter();
        this.f23947b = new BottomNavigationMenu(context);
        this.f23948c = new BottomNavigationMenuView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        this.f23948c.setLayoutParams(layoutParams);
        this.f23949d.m17884a(this.f23948c);
        this.f23949d.m17885a(1);
        this.f23948c.setPresenter(this.f23949d);
        this.f23947b.m43221a(this.f23949d);
        this.f23949d.mo17277a(getContext(), this.f23947b);
        TintTypedArray b = ThemeEnforcement.m17216b(context, attributeSet, C4209R.styleable.BottomNavigationView, i, C4209R.style.Widget_Design_BottomNavigationView, C4209R.styleable.BottomNavigationView_itemTextAppearanceInactive, C4209R.styleable.BottomNavigationView_itemTextAppearanceActive);
        if (b.m42686j(C4209R.styleable.BottomNavigationView_itemIconTint)) {
            this.f23948c.setIconTintList(b.m42690g(C4209R.styleable.BottomNavigationView_itemIconTint));
        } else {
            BottomNavigationMenuView bottomNavigationMenuView = this.f23948c;
            bottomNavigationMenuView.setIconTintList(bottomNavigationMenuView.m17892a(16842808));
        }
        setItemIconSize(b.m42695e(C4209R.styleable.BottomNavigationView_itemIconSize, getResources().getDimensionPixelSize(C4209R.dimen.design_bottom_navigation_icon_size)));
        if (b.m42686j(C4209R.styleable.BottomNavigationView_itemTextAppearanceInactive)) {
            setItemTextAppearanceInactive(b.m42689g(C4209R.styleable.BottomNavigationView_itemTextAppearanceInactive, 0));
        }
        if (b.m42686j(C4209R.styleable.BottomNavigationView_itemTextAppearanceActive)) {
            setItemTextAppearanceActive(b.m42689g(C4209R.styleable.BottomNavigationView_itemTextAppearanceActive, 0));
        }
        if (b.m42686j(C4209R.styleable.BottomNavigationView_itemTextColor)) {
            setItemTextColor(b.m42690g(C4209R.styleable.BottomNavigationView_itemTextColor));
        }
        if (b.m42686j(C4209R.styleable.BottomNavigationView_elevation)) {
            ViewCompat.m38961m(this, b.m42695e(C4209R.styleable.BottomNavigationView_elevation, 0));
        }
        setLabelVisibilityMode(b.m42701c(C4209R.styleable.BottomNavigationView_labelVisibilityMode, -1));
        setItemHorizontalTranslationEnabled(b.m42711a(C4209R.styleable.BottomNavigationView_itemHorizontalTranslationEnabled, true));
        this.f23948c.setItemBackgroundRes(b.m42689g(C4209R.styleable.BottomNavigationView_itemBackground, 0));
        if (b.m42686j(C4209R.styleable.BottomNavigationView_menu)) {
            m17879a(b.m42689g(C4209R.styleable.BottomNavigationView_menu, 0));
        }
        b.m42694f();
        addView(this.f23948c, layoutParams);
        if (Build.VERSION.SDK_INT < 21) {
            m17878a(context);
        }
        this.f23947b.mo43118a(new MenuBuilder.AbstractC0154a() { // from class: com.google.android.material.bottomnavigation.BottomNavigationView.1
            @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0154a
            /* renamed from: a */
            public void mo17202a(MenuBuilder fVar) {
            }

            @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0154a
            /* renamed from: a */
            public boolean mo17201a(MenuBuilder fVar, MenuItem menuItem) {
                if (BottomNavigationView.this.f23952g == null || menuItem.getItemId() != BottomNavigationView.this.getSelectedItemId()) {
                    return BottomNavigationView.this.f23951f != null && !BottomNavigationView.this.f23951f.m17870a(menuItem);
                }
                BottomNavigationView.this.f23952g.m17871a(menuItem);
                return true;
            }
        });
    }

    public void setOnNavigationItemSelectedListener(@Nullable AbstractC4242b bVar) {
        this.f23951f = bVar;
    }

    public void setOnNavigationItemReselectedListener(@Nullable AbstractC4241a aVar) {
        this.f23952g = aVar;
    }

    @NonNull
    public Menu getMenu() {
        return this.f23947b;
    }

    /* renamed from: a */
    public void m17879a(int i) {
        this.f23949d.m17883b(true);
        getMenuInflater().inflate(i, this.f23947b);
        this.f23949d.m17883b(false);
        this.f23949d.mo17265a(true);
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.f23948c.getIconTintList();
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        this.f23948c.setIconTintList(colorStateList);
    }

    public void setItemIconSize(@Dimension int i) {
        this.f23948c.setItemIconSize(i);
    }

    public void setItemIconSizeRes(@DimenRes int i) {
        setItemIconSize(getResources().getDimensionPixelSize(i));
    }

    @Dimension
    public int getItemIconSize() {
        return this.f23948c.getItemIconSize();
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.f23948c.getItemTextColor();
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.f23948c.setItemTextColor(colorStateList);
    }

    @DrawableRes
    @Deprecated
    public int getItemBackgroundResource() {
        return this.f23948c.getItemBackgroundRes();
    }

    public void setItemBackgroundResource(@DrawableRes int i) {
        this.f23948c.setItemBackgroundRes(i);
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.f23948c.getItemBackground();
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.f23948c.setItemBackground(drawable);
    }

    @IdRes
    public int getSelectedItemId() {
        return this.f23948c.getSelectedItemId();
    }

    public void setSelectedItemId(@IdRes int i) {
        MenuItem findItem = this.f23947b.findItem(i);
        if (findItem != null && !this.f23947b.m43224a(findItem, this.f23949d, 0)) {
            findItem.setChecked(true);
        }
    }

    public void setLabelVisibilityMode(int i) {
        if (this.f23948c.getLabelVisibilityMode() != i) {
            this.f23948c.setLabelVisibilityMode(i);
            this.f23949d.mo17265a(false);
        }
    }

    public int getLabelVisibilityMode() {
        return this.f23948c.getLabelVisibilityMode();
    }

    public void setItemTextAppearanceInactive(@StyleRes int i) {
        this.f23948c.setItemTextAppearanceInactive(i);
    }

    @StyleRes
    public int getItemTextAppearanceInactive() {
        return this.f23948c.getItemTextAppearanceInactive();
    }

    public void setItemTextAppearanceActive(@StyleRes int i) {
        this.f23948c.setItemTextAppearanceActive(i);
    }

    @StyleRes
    public int getItemTextAppearanceActive() {
        return this.f23948c.getItemTextAppearanceActive();
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        if (this.f23948c.m17893a() != z) {
            this.f23948c.setItemHorizontalTranslationEnabled(z);
            this.f23949d.mo17265a(false);
        }
    }

    /* renamed from: a */
    public boolean m17880a() {
        return this.f23948c.m17893a();
    }

    /* renamed from: a */
    private void m17878a(Context context) {
        View view = new View(context);
        view.setBackgroundColor(ContextCompat.m39724c(context, C4209R.color.design_bottom_navigation_shadow_color));
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(C4209R.dimen.design_bottom_navigation_shadow_height)));
        addView(view);
    }

    private MenuInflater getMenuInflater() {
        if (this.f23950e == null) {
            this.f23950e = new SupportMenuInflater(getContext());
        }
        return this.f23950e;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f23954a = new Bundle();
        this.f23947b.m43228a(savedState.f23954a);
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f23947b.m43214b(savedState.f23954a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.bottomnavigation.BottomNavigationView.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        Bundle f23954a;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m17875a(parcel, classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.f23954a);
        }

        /* renamed from: a */
        private void m17875a(Parcel parcel, ClassLoader classLoader) {
            this.f23954a = parcel.readBundle(classLoader);
        }
    }
}
