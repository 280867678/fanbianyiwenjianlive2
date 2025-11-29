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
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.C0072R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.C3162R;
import com.google.android.material.internal.ContextUtils;
import com.google.android.material.internal.NavigationMenu;
import com.google.android.material.internal.NavigationMenuPresenter;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.lody.virtual.remote.InstalledAppInfo;

/* loaded from: classes.dex */
public class NavigationView extends ScrimInsetsFrameLayout {

    /* renamed from: f */
    public static final int[] f23179f = {16842912};

    /* renamed from: g */
    public static final int[] f23180g = {-16842910};

    /* renamed from: h */
    public static final int f23181h = C3162R.C3169style.Widget_Design_NavigationView;
    @NonNull

    /* renamed from: i */
    public final NavigationMenu f23182i;

    /* renamed from: j */
    public final NavigationMenuPresenter f23183j;

    /* renamed from: k */
    public OnNavigationItemSelectedListener f23184k;

    /* renamed from: l */
    public final int f23185l;

    /* renamed from: m */
    public final int[] f23186m;

    /* renamed from: n */
    public MenuInflater f23187n;

    /* renamed from: o */
    public ViewTreeObserver.OnGlobalLayoutListener f23188o;

    /* loaded from: classes.dex */
    public interface OnNavigationItemSelectedListener {
        /* renamed from: a */
        boolean m20408a(@NonNull MenuItem menuItem);
    }

    public NavigationView(@NonNull Context context) {
        this(context, null);
    }

    private MenuInflater getMenuInflater() {
        if (this.f23187n == null) {
            this.f23187n = new SupportMenuInflater(getContext());
        }
        return this.f23187n;
    }

    /* renamed from: c */
    public void m20411c(int i) {
        this.f23183j.m20562c(true);
        getMenuInflater().inflate(i, this.f23182i);
        this.f23183j.m20562c(false);
        this.f23183j.mo20431a(false);
    }

    @Nullable
    public MenuItem getCheckedItem() {
        return this.f23183j.m20564c();
    }

    public int getHeaderCount() {
        return this.f23183j.m20561d();
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.f23183j.m20559e();
    }

    @Dimension
    public int getItemHorizontalPadding() {
        return this.f23183j.m20557f();
    }

    @Dimension
    public int getItemIconPadding() {
        return this.f23183j.m20555g();
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.f23183j.m20550j();
    }

    public int getItemMaxLines() {
        return this.f23183j.m20553h();
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.f23183j.m20551i();
    }

    @NonNull
    public Menu getMenu() {
        return this.f23182i;
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.m20143a(this);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT < 16) {
            getViewTreeObserver().removeGlobalOnLayoutListener(this.f23188o);
        } else {
            getViewTreeObserver().removeOnGlobalLayoutListener(this.f23188o);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), this.f23185l), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
        } else if (mode == 0) {
            i = View.MeasureSpec.makeMeasureSpec(this.f23185l, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m39150a());
        this.f23182i.m42279d(savedState.f23189c);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f23189c = new Bundle();
        this.f23182i.m42270f(savedState.f23189c);
        return savedState;
    }

    public void setCheckedItem(@IdRes int i) {
        MenuItem findItem = this.f23182i.findItem(i);
        if (findItem != null) {
            this.f23183j.m20570a((MenuItemImpl) findItem);
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            super.setElevation(f);
        }
        MaterialShapeUtils.m20142a(this, f);
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.f23183j.m20573a(drawable);
    }

    public void setItemBackgroundResource(@DrawableRes int i) {
        setItemBackground(ContextCompat.m40140c(getContext(), i));
    }

    public void setItemHorizontalPadding(@Dimension int i) {
        this.f23183j.m20563c(i);
    }

    public void setItemHorizontalPaddingResource(@DimenRes int i) {
        this.f23183j.m20563c(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconPadding(@Dimension int i) {
        this.f23183j.m20560d(i);
    }

    public void setItemIconPaddingResource(int i) {
        this.f23183j.m20560d(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconSize(@Dimension int i) {
        this.f23183j.m20558e(i);
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        this.f23183j.m20574a(colorStateList);
    }

    public void setItemMaxLines(int i) {
        this.f23183j.m20556f(i);
    }

    public void setItemTextAppearance(@StyleRes int i) {
        this.f23183j.m20554g(i);
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.f23183j.m20566b(colorStateList);
    }

    public void setNavigationItemSelectedListener(@Nullable OnNavigationItemSelectedListener onNavigationItemSelectedListener) {
        this.f23184k = onNavigationItemSelectedListener;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        super.setOverScrollMode(i);
        NavigationMenuPresenter navigationMenuPresenter = this.f23183j;
        if (navigationMenuPresenter != null) {
            navigationMenuPresenter.m20552h(i);
        }
    }

    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.navigation.NavigationView.SavedState.1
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
        public Bundle f23189c;

        public SavedState(@NonNull Parcel parcel, @Nullable ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f23189c = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.f23189c);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public NavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.navigationViewStyle);
    }

    @NonNull
    /* renamed from: a */
    public final Drawable m20417a(@NonNull TintTypedArray tintTypedArray) {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(ShapeAppearanceModel.m20134a(getContext(), tintTypedArray.m41665g(C3162R.styleable.NavigationView_itemShapeAppearance, 0), tintTypedArray.m41665g(C3162R.styleable.NavigationView_itemShapeAppearanceOverlay, 0)).m20111a());
        materialShapeDrawable.m20200a(MaterialResources.m20254a(getContext(), tintTypedArray, C3162R.styleable.NavigationView_itemShapeFillColor));
        return new InsetDrawable((Drawable) materialShapeDrawable, tintTypedArray.m41673c(C3162R.styleable.NavigationView_itemShapeInsetStart, 0), tintTypedArray.m41673c(C3162R.styleable.NavigationView_itemShapeInsetTop, 0), tintTypedArray.m41673c(C3162R.styleable.NavigationView_itemShapeInsetEnd, 0), tintTypedArray.m41673c(C3162R.styleable.NavigationView_itemShapeInsetBottom, 0));
    }

    /* renamed from: b */
    public final boolean m20413b(@NonNull TintTypedArray tintTypedArray) {
        return tintTypedArray.m41666g(C3162R.styleable.NavigationView_itemShapeAppearance) || tintTypedArray.m41666g(C3162R.styleable.NavigationView_itemShapeAppearanceOverlay);
    }

    public NavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, f23181h), attributeSet, i);
        ColorStateList colorStateList;
        boolean z;
        int i2;
        this.f23183j = new NavigationMenuPresenter();
        this.f23186m = new int[2];
        Context context2 = getContext();
        this.f23182i = new NavigationMenu(context2);
        TintTypedArray d = ThemeEnforcement.m20496d(context2, attributeSet, C3162R.styleable.NavigationView, i, f23181h, new int[0]);
        if (d.m41666g(C3162R.styleable.NavigationView_android_background)) {
            ViewCompat.m39644a(this, d.m41677b(C3162R.styleable.NavigationView_android_background));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            ShapeAppearanceModel a = ShapeAppearanceModel.m20131a(context2, attributeSet, i, f23181h).m20111a();
            Drawable background = getBackground();
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(a);
            if (background instanceof ColorDrawable) {
                materialShapeDrawable.m20200a(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            materialShapeDrawable.m20202a(context2);
            ViewCompat.m39644a(this, materialShapeDrawable);
        }
        if (d.m41666g(C3162R.styleable.NavigationView_elevation)) {
            setElevation(d.m41673c(C3162R.styleable.NavigationView_elevation, 0));
        }
        setFitsSystemWindows(d.m41682a(C3162R.styleable.NavigationView_android_fitsSystemWindows, false));
        this.f23185l = d.m41673c(C3162R.styleable.NavigationView_android_maxWidth, 0);
        if (d.m41666g(C3162R.styleable.NavigationView_itemIconTint)) {
            colorStateList = d.m41686a(C3162R.styleable.NavigationView_itemIconTint);
        } else {
            colorStateList = m20418a(16842808);
        }
        if (d.m41666g(C3162R.styleable.NavigationView_itemTextAppearance)) {
            i2 = d.m41665g(C3162R.styleable.NavigationView_itemTextAppearance, 0);
            z = true;
        } else {
            z = false;
            i2 = 0;
        }
        if (d.m41666g(C3162R.styleable.NavigationView_itemIconSize)) {
            setItemIconSize(d.m41673c(C3162R.styleable.NavigationView_itemIconSize, 0));
        }
        ColorStateList a2 = d.m41666g(C3162R.styleable.NavigationView_itemTextColor) ? d.m41686a(C3162R.styleable.NavigationView_itemTextColor) : null;
        if (!z && a2 == null) {
            a2 = m20418a(16842806);
        }
        Drawable b = d.m41677b(C3162R.styleable.NavigationView_itemBackground);
        if (b == null && m20413b(d)) {
            b = m20417a(d);
        }
        if (d.m41666g(C3162R.styleable.NavigationView_itemHorizontalPadding)) {
            this.f23183j.m20563c(d.m41673c(C3162R.styleable.NavigationView_itemHorizontalPadding, 0));
        }
        int c = d.m41673c(C3162R.styleable.NavigationView_itemIconPadding, 0);
        setItemMaxLines(d.m41671d(C3162R.styleable.NavigationView_itemMaxLines, 1));
        this.f23182i.mo42204a(new MenuBuilder.Callback() { // from class: com.google.android.material.navigation.NavigationView.1
            @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
            /* renamed from: a */
            public void mo20410a(MenuBuilder menuBuilder) {
            }

            @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
            /* renamed from: a */
            public boolean mo20409a(MenuBuilder menuBuilder, MenuItem menuItem) {
                OnNavigationItemSelectedListener onNavigationItemSelectedListener = NavigationView.this.f23184k;
                return onNavigationItemSelectedListener != null && onNavigationItemSelectedListener.m20408a(menuItem);
            }
        });
        this.f23183j.m20567b(1);
        this.f23183j.mo20437a(context2, this.f23182i);
        this.f23183j.m20574a(colorStateList);
        this.f23183j.m20552h(getOverScrollMode());
        if (z) {
            this.f23183j.m20554g(i2);
        }
        this.f23183j.m20566b(a2);
        this.f23183j.m20573a(b);
        this.f23183j.m20560d(c);
        this.f23182i.m42296a(this.f23183j);
        addView((View) this.f23183j.m20571a((ViewGroup) this));
        if (d.m41666g(C3162R.styleable.NavigationView_menu)) {
            m20411c(d.m41665g(C3162R.styleable.NavigationView_menu, 0));
        }
        if (d.m41666g(C3162R.styleable.NavigationView_headerLayout)) {
            m20414b(d.m41665g(C3162R.styleable.NavigationView_headerLayout, 0));
        }
        d.m41678b();
        m20419a();
    }

    public void setCheckedItem(@NonNull MenuItem menuItem) {
        MenuItem findItem = this.f23182i.findItem(menuItem.getItemId());
        if (findItem != null) {
            this.f23183j.m20570a((MenuItemImpl) findItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }

    /* renamed from: b */
    public View m20414b(@LayoutRes int i) {
        return this.f23183j.m20575a(i);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    /* renamed from: a */
    public void mo20416a(@NonNull WindowInsetsCompat windowInsetsCompat) {
        this.f23183j.m20569a(windowInsetsCompat);
    }

    @Nullable
    /* renamed from: a */
    public final ColorStateList m20418a(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList b = AppCompatResources.m42476b(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(C0072R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = b.getDefaultColor();
        return new ColorStateList(new int[][]{f23180g, f23179f, FrameLayout.EMPTY_STATE_SET}, new int[]{b.getColorForState(f23180g, defaultColor), i2, defaultColor});
    }

    /* renamed from: a */
    public final void m20419a() {
        this.f23188o = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.google.android.material.navigation.NavigationView.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                NavigationView navigationView = NavigationView.this;
                navigationView.getLocationOnScreen(navigationView.f23186m);
                boolean z = true;
                boolean z2 = NavigationView.this.f23186m[1] == 0;
                NavigationView.this.f23183j.m20565b(z2);
                NavigationView.this.setDrawTopInsetForeground(z2);
                Activity a = ContextUtils.m20591a(NavigationView.this.getContext());
                if (a != null && Build.VERSION.SDK_INT >= 21) {
                    boolean z3 = a.findViewById(16908290).getHeight() == NavigationView.this.getHeight();
                    boolean z4 = Color.alpha(a.getWindow().getNavigationBarColor()) != 0;
                    NavigationView navigationView2 = NavigationView.this;
                    if (!z3 || !z4) {
                        z = false;
                    }
                    navigationView2.setDrawBottomInsetForeground(z);
                }
            }
        };
        getViewTreeObserver().addOnGlobalLayoutListener(this.f23188o);
    }
}
