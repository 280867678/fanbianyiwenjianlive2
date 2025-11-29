package com.google.android.material.navigation;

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
import androidx.annotation.AttrRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.C3162R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public abstract class NavigationBarView extends FrameLayout {
    @NonNull

    /* renamed from: a */
    public final NavigationBarMenu f23171a;
    @NonNull

    /* renamed from: b */
    public final NavigationBarMenuView f23172b;
    @NonNull

    /* renamed from: c */
    public final NavigationBarPresenter f23173c = new NavigationBarPresenter();
    @Nullable

    /* renamed from: d */
    public ColorStateList f23174d;

    /* renamed from: e */
    public MenuInflater f23175e;

    /* renamed from: f */
    public OnItemSelectedListener f23176f;

    /* renamed from: g */
    public OnItemReselectedListener f23177g;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface LabelVisibility {
    }

    /* loaded from: classes.dex */
    public interface OnItemReselectedListener {
        /* renamed from: a */
        void m20421a(@NonNull MenuItem menuItem);
    }

    /* loaded from: classes.dex */
    public interface OnItemSelectedListener {
        /* renamed from: a */
        boolean mo14643a(@NonNull MenuItem menuItem);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.navigation.NavigationBarView.SavedState.1
            @Override // android.os.Parcelable.Creator
            @NonNull
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            public SavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @Nullable
            public SavedState createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel, null);
            }
        };
        @Nullable

        /* renamed from: c */
        public Bundle f23178c;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: a */
        public final void m20420a(@NonNull Parcel parcel, ClassLoader classLoader) {
            this.f23178c = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.f23178c);
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m20420a(parcel, classLoader == null ? SavedState.class.getClassLoader() : classLoader);
        }
    }

    public NavigationBarView(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        TintTypedArray d = ThemeEnforcement.m20496d(context2, attributeSet, C3162R.styleable.NavigationBarView, i, i2, C3162R.styleable.NavigationBarView_itemTextAppearanceInactive, C3162R.styleable.NavigationBarView_itemTextAppearanceActive);
        this.f23171a = new NavigationBarMenu(context2, getClass(), getMaxItemCount());
        this.f23172b = mo20398b(context2);
        this.f23173c.m20432a(this.f23172b);
        this.f23173c.m20438a(1);
        this.f23172b.setPresenter(this.f23173c);
        this.f23171a.m42296a(this.f23173c);
        this.f23173c.mo20437a(getContext(), this.f23171a);
        if (d.m41666g(C3162R.styleable.NavigationBarView_itemIconTint)) {
            this.f23172b.setIconTintList(d.m41686a(C3162R.styleable.NavigationBarView_itemIconTint));
        } else {
            NavigationBarMenuView navigationBarMenuView = this.f23172b;
            navigationBarMenuView.setIconTintList(navigationBarMenuView.m20448a(16842808));
        }
        setItemIconSize(d.m41673c(C3162R.styleable.NavigationBarView_itemIconSize, getResources().getDimensionPixelSize(C3162R.dimen.mtrl_navigation_bar_item_default_icon_size)));
        if (d.m41666g(C3162R.styleable.NavigationBarView_itemTextAppearanceInactive)) {
            setItemTextAppearanceInactive(d.m41665g(C3162R.styleable.NavigationBarView_itemTextAppearanceInactive, 0));
        }
        if (d.m41666g(C3162R.styleable.NavigationBarView_itemTextAppearanceActive)) {
            setItemTextAppearanceActive(d.m41665g(C3162R.styleable.NavigationBarView_itemTextAppearanceActive, 0));
        }
        if (d.m41666g(C3162R.styleable.NavigationBarView_itemTextColor)) {
            setItemTextColor(d.m41686a(C3162R.styleable.NavigationBarView_itemTextColor));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            ViewCompat.m39644a(this, m20425a(context2));
        }
        if (d.m41666g(C3162R.styleable.NavigationBarView_elevation)) {
            setElevation(d.m41673c(C3162R.styleable.NavigationBarView_elevation, 0));
        }
        DrawableCompat.m39966a(getBackground().mutate(), MaterialResources.m20254a(context2, d, C3162R.styleable.NavigationBarView_backgroundTint));
        setLabelVisibilityMode(d.m41669e(C3162R.styleable.NavigationBarView_labelVisibilityMode, -1));
        int g = d.m41665g(C3162R.styleable.NavigationBarView_itemBackground, 0);
        if (g != 0) {
            this.f23172b.setItemBackgroundRes(g);
        } else {
            setItemRippleColor(MaterialResources.m20254a(context2, d, C3162R.styleable.NavigationBarView_itemRippleColor));
        }
        if (d.m41666g(C3162R.styleable.NavigationBarView_menu)) {
            m20426a(d.m41665g(C3162R.styleable.NavigationBarView_menu, 0));
        }
        d.m41678b();
        addView(this.f23172b);
        this.f23171a.mo42204a(new MenuBuilder.Callback() { // from class: com.google.android.material.navigation.NavigationBarView.1
            @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
            /* renamed from: a */
            public void mo20410a(MenuBuilder menuBuilder) {
            }

            @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
            /* renamed from: a */
            public boolean mo20409a(MenuBuilder menuBuilder, @NonNull MenuItem menuItem) {
                if (NavigationBarView.this.f23177g == null || menuItem.getItemId() != NavigationBarView.this.getSelectedItemId()) {
                    return NavigationBarView.this.f23176f != null && !NavigationBarView.this.f23176f.mo14643a(menuItem);
                }
                NavigationBarView.this.f23177g.m20421a(menuItem);
                return true;
            }
        });
        m20427a();
    }

    private MenuInflater getMenuInflater() {
        if (this.f23175e == null) {
            this.f23175e = new SupportMenuInflater(getContext());
        }
        return this.f23175e;
    }

    @NonNull
    /* renamed from: b */
    public abstract NavigationBarMenuView mo20398b(@NonNull Context context);

    @Nullable
    public Drawable getItemBackground() {
        return this.f23172b.getItemBackground();
    }

    @DrawableRes
    @Deprecated
    public int getItemBackgroundResource() {
        return this.f23172b.getItemBackgroundRes();
    }

    @Dimension
    public int getItemIconSize() {
        return this.f23172b.getItemIconSize();
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.f23172b.getIconTintList();
    }

    @Nullable
    public ColorStateList getItemRippleColor() {
        return this.f23174d;
    }

    @StyleRes
    public int getItemTextAppearanceActive() {
        return this.f23172b.getItemTextAppearanceActive();
    }

    @StyleRes
    public int getItemTextAppearanceInactive() {
        return this.f23172b.getItemTextAppearanceInactive();
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.f23172b.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f23172b.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    @NonNull
    public Menu getMenu() {
        return this.f23171a;
    }

    @NonNull
    public MenuView getMenuView() {
        return this.f23172b;
    }

    @NonNull
    public NavigationBarPresenter getPresenter() {
        return this.f23173c;
    }

    @IdRes
    public int getSelectedItemId() {
        return this.f23172b.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.m20143a(this);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(@Nullable Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m39150a());
        this.f23171a.m42279d(savedState.f23178c);
    }

    @Override // android.view.View
    @NonNull
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f23178c = new Bundle();
        this.f23171a.m42270f(savedState.f23178c);
        return savedState;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            super.setElevation(f);
        }
        MaterialShapeUtils.m20142a(this, f);
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.f23172b.setItemBackground(drawable);
        this.f23174d = null;
    }

    public void setItemBackgroundResource(@DrawableRes int i) {
        this.f23172b.setItemBackgroundRes(i);
        this.f23174d = null;
    }

    public void setItemIconSize(@Dimension int i) {
        this.f23172b.setItemIconSize(i);
    }

    public void setItemIconSizeRes(@DimenRes int i) {
        setItemIconSize(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        this.f23172b.setIconTintList(colorStateList);
    }

    public void setItemRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.f23174d != colorStateList) {
            this.f23174d = colorStateList;
            if (colorStateList == null) {
                this.f23172b.setItemBackground(null);
                return;
            }
            ColorStateList a = RippleUtils.m20231a(colorStateList);
            if (Build.VERSION.SDK_INT >= 21) {
                this.f23172b.setItemBackground(new RippleDrawable(a, null, null));
                return;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(1.0E-5f);
            Drawable i = DrawableCompat.m39953i(gradientDrawable);
            DrawableCompat.m39966a(i, a);
            this.f23172b.setItemBackground(i);
        } else if (colorStateList == null && this.f23172b.getItemBackground() != null) {
            this.f23172b.setItemBackground(null);
        }
    }

    public void setItemTextAppearanceActive(@StyleRes int i) {
        this.f23172b.setItemTextAppearanceActive(i);
    }

    public void setItemTextAppearanceInactive(@StyleRes int i) {
        this.f23172b.setItemTextAppearanceInactive(i);
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.f23172b.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i) {
        if (this.f23172b.getLabelVisibilityMode() != i) {
            this.f23172b.setLabelVisibilityMode(i);
            this.f23173c.mo20431a(false);
        }
    }

    public void setOnItemReselectedListener(@Nullable OnItemReselectedListener onItemReselectedListener) {
        this.f23177g = onItemReselectedListener;
    }

    public void setOnItemSelectedListener(@Nullable OnItemSelectedListener onItemSelectedListener) {
        this.f23176f = onItemSelectedListener;
    }

    public void setSelectedItemId(@IdRes int i) {
        MenuItem findItem = this.f23171a.findItem(i);
        if (findItem != null && !this.f23171a.m42298a(findItem, this.f23173c, 0)) {
            findItem.setChecked(true);
        }
    }

    /* renamed from: a */
    public final void m20427a() {
        ViewUtils.m20478a(this, new ViewUtils.OnApplyWindowInsetsListener() { // from class: com.google.android.material.navigation.NavigationBarView.2
            @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
            @NonNull
            /* renamed from: a */
            public WindowInsetsCompat mo20422a(View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull ViewUtils.RelativePadding relativePadding) {
                relativePadding.f23123d += windowInsetsCompat.m39484g();
                boolean z = true;
                if (ViewCompat.m39591r(view) != 1) {
                    z = false;
                }
                int h = windowInsetsCompat.m39483h();
                int i = windowInsetsCompat.m39482i();
                relativePadding.f23120a += z ? i : h;
                int i2 = relativePadding.f23122c;
                if (!z) {
                    h = i;
                }
                relativePadding.f23122c = i2 + h;
                relativePadding.m20471a(view);
                return windowInsetsCompat;
            }
        });
    }

    @NonNull
    /* renamed from: a */
    public final MaterialShapeDrawable m20425a(Context context) {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        Drawable background = getBackground();
        if (background instanceof ColorDrawable) {
            materialShapeDrawable.m20200a(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
        }
        materialShapeDrawable.m20202a(context);
        return materialShapeDrawable;
    }

    /* renamed from: a */
    public void m20426a(int i) {
        this.f23173c.m20428b(true);
        getMenuInflater().inflate(i, this.f23171a);
        this.f23173c.m20428b(false);
        this.f23173c.mo20431a(true);
    }
}
