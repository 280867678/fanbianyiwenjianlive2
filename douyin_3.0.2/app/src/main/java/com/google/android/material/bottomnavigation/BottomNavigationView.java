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
import com.google.android.material.C3846R;
import com.google.android.material.internal.ThemeEnforcement;

/* loaded from: classes.dex */
public class BottomNavigationView extends FrameLayout {

    /* renamed from: a */
    private static final int f21920a = 1;

    /* renamed from: b */
    private final MenuBuilder f21921b;

    /* renamed from: c */
    private final BottomNavigationMenuView f21922c;

    /* renamed from: d */
    private final BottomNavigationPresenter f21923d;

    /* renamed from: e */
    private MenuInflater f21924e;

    /* renamed from: f */
    private AbstractC3879b f21925f;

    /* renamed from: g */
    private AbstractC3878a f21926g;

    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$a */
    /* loaded from: classes.dex */
    public interface AbstractC3878a {
        /* renamed from: a */
        void m15286a(@NonNull MenuItem menuItem);
    }

    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$b */
    /* loaded from: classes.dex */
    public interface AbstractC3879b {
        /* renamed from: a */
        boolean m15285a(@NonNull MenuItem menuItem);
    }

    public int getMaxItemCount() {
        return 5;
    }

    public BottomNavigationView(Context context) {
        this(context, null);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C3846R.attr.bottomNavigationStyle);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f21923d = new BottomNavigationPresenter();
        this.f21921b = new BottomNavigationMenu(context);
        this.f21922c = new BottomNavigationMenuView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        this.f21922c.setLayoutParams(layoutParams);
        this.f21923d.m15299a(this.f21922c);
        this.f21923d.m15300a(1);
        this.f21922c.setPresenter(this.f21923d);
        this.f21921b.m38297a(this.f21923d);
        this.f21923d.mo14692a(getContext(), this.f21921b);
        TintTypedArray b = ThemeEnforcement.m14631b(context, attributeSet, C3846R.styleable.BottomNavigationView, i, C3846R.style.Widget_Design_BottomNavigationView, C3846R.styleable.BottomNavigationView_itemTextAppearanceInactive, C3846R.styleable.BottomNavigationView_itemTextAppearanceActive);
        if (b.m37766j(C3846R.styleable.BottomNavigationView_itemIconTint)) {
            this.f21922c.setIconTintList(b.m37770g(C3846R.styleable.BottomNavigationView_itemIconTint));
        } else {
            BottomNavigationMenuView bottomNavigationMenuView = this.f21922c;
            bottomNavigationMenuView.setIconTintList(bottomNavigationMenuView.m15307a(16842808));
        }
        setItemIconSize(b.m37774e(C3846R.styleable.BottomNavigationView_itemIconSize, getResources().getDimensionPixelSize(C3846R.dimen.design_bottom_navigation_icon_size)));
        if (b.m37766j(C3846R.styleable.BottomNavigationView_itemTextAppearanceInactive)) {
            setItemTextAppearanceInactive(b.m37769g(C3846R.styleable.BottomNavigationView_itemTextAppearanceInactive, 0));
        }
        if (b.m37766j(C3846R.styleable.BottomNavigationView_itemTextAppearanceActive)) {
            setItemTextAppearanceActive(b.m37769g(C3846R.styleable.BottomNavigationView_itemTextAppearanceActive, 0));
        }
        if (b.m37766j(C3846R.styleable.BottomNavigationView_itemTextColor)) {
            setItemTextColor(b.m37770g(C3846R.styleable.BottomNavigationView_itemTextColor));
        }
        if (b.m37766j(C3846R.styleable.BottomNavigationView_elevation)) {
            ViewCompat.m35199m(this, b.m37774e(C3846R.styleable.BottomNavigationView_elevation, 0));
        }
        setLabelVisibilityMode(b.m37780c(C3846R.styleable.BottomNavigationView_labelVisibilityMode, -1));
        setItemHorizontalTranslationEnabled(b.m37790a(C3846R.styleable.BottomNavigationView_itemHorizontalTranslationEnabled, true));
        this.f21922c.setItemBackgroundRes(b.m37769g(C3846R.styleable.BottomNavigationView_itemBackground, 0));
        if (b.m37766j(C3846R.styleable.BottomNavigationView_menu)) {
            m15294a(b.m37769g(C3846R.styleable.BottomNavigationView_menu, 0));
        }
        b.m37776e();
        addView(this.f21922c, layoutParams);
        if (Build.VERSION.SDK_INT < 21) {
            m15293a(context);
        }
        this.f21921b.mo38194a(new MenuBuilder.AbstractC0150a() { // from class: com.google.android.material.bottomnavigation.BottomNavigationView.1
            @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0150a
            /* renamed from: a */
            public void mo14617a(MenuBuilder fVar) {
            }

            @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0150a
            /* renamed from: a */
            public boolean mo14616a(MenuBuilder fVar, MenuItem menuItem) {
                if (BottomNavigationView.this.f21926g == null || menuItem.getItemId() != BottomNavigationView.this.getSelectedItemId()) {
                    return BottomNavigationView.this.f21925f != null && !BottomNavigationView.this.f21925f.m15285a(menuItem);
                }
                BottomNavigationView.this.f21926g.m15286a(menuItem);
                return true;
            }
        });
    }

    public void setOnNavigationItemSelectedListener(@Nullable AbstractC3879b bVar) {
        this.f21925f = bVar;
    }

    public void setOnNavigationItemReselectedListener(@Nullable AbstractC3878a aVar) {
        this.f21926g = aVar;
    }

    @NonNull
    public Menu getMenu() {
        return this.f21921b;
    }

    /* renamed from: a */
    public void m15294a(int i) {
        this.f21923d.m15298b(true);
        getMenuInflater().inflate(i, this.f21921b);
        this.f21923d.m15298b(false);
        this.f21923d.mo14680a(true);
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.f21922c.getIconTintList();
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        this.f21922c.setIconTintList(colorStateList);
    }

    public void setItemIconSize(@Dimension int i) {
        this.f21922c.setItemIconSize(i);
    }

    public void setItemIconSizeRes(@DimenRes int i) {
        setItemIconSize(getResources().getDimensionPixelSize(i));
    }

    @Dimension
    public int getItemIconSize() {
        return this.f21922c.getItemIconSize();
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.f21922c.getItemTextColor();
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.f21922c.setItemTextColor(colorStateList);
    }

    @DrawableRes
    @Deprecated
    public int getItemBackgroundResource() {
        return this.f21922c.getItemBackgroundRes();
    }

    public void setItemBackgroundResource(@DrawableRes int i) {
        this.f21922c.setItemBackgroundRes(i);
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.f21922c.getItemBackground();
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.f21922c.setItemBackground(drawable);
    }

    @IdRes
    public int getSelectedItemId() {
        return this.f21922c.getSelectedItemId();
    }

    public void setSelectedItemId(@IdRes int i) {
        MenuItem findItem = this.f21921b.findItem(i);
        if (findItem != null && !this.f21921b.m38300a(findItem, this.f21923d, 0)) {
            findItem.setChecked(true);
        }
    }

    public void setLabelVisibilityMode(int i) {
        if (this.f21922c.getLabelVisibilityMode() != i) {
            this.f21922c.setLabelVisibilityMode(i);
            this.f21923d.mo14680a(false);
        }
    }

    public int getLabelVisibilityMode() {
        return this.f21922c.getLabelVisibilityMode();
    }

    public void setItemTextAppearanceInactive(@StyleRes int i) {
        this.f21922c.setItemTextAppearanceInactive(i);
    }

    @StyleRes
    public int getItemTextAppearanceInactive() {
        return this.f21922c.getItemTextAppearanceInactive();
    }

    public void setItemTextAppearanceActive(@StyleRes int i) {
        this.f21922c.setItemTextAppearanceActive(i);
    }

    @StyleRes
    public int getItemTextAppearanceActive() {
        return this.f21922c.getItemTextAppearanceActive();
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        if (this.f21922c.m15308a() != z) {
            this.f21922c.setItemHorizontalTranslationEnabled(z);
            this.f21923d.mo14680a(false);
        }
    }

    /* renamed from: a */
    public boolean m15295a() {
        return this.f21922c.m15308a();
    }

    /* renamed from: a */
    private void m15293a(Context context) {
        View view = new View(context);
        view.setBackgroundColor(ContextCompat.m35928c(context, C3846R.color.design_bottom_navigation_shadow_color));
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(C3846R.dimen.design_bottom_navigation_shadow_height)));
        addView(view);
    }

    private MenuInflater getMenuInflater() {
        if (this.f21924e == null) {
            this.f21924e = new SupportMenuInflater(getContext());
        }
        return this.f21924e;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f21928a = new Bundle();
        this.f21921b.m38304a(savedState.f21928a);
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
        this.f21921b.m38290b(savedState.f21928a);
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
        Bundle f21928a;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m15290a(parcel, classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.f21928a);
        }

        /* renamed from: a */
        private void m15290a(Parcel parcel, ClassLoader classLoader) {
            this.f21928a = parcel.readBundle(classLoader);
        }
    }
}
