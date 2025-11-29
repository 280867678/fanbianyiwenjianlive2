package com.google.android.material.navigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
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
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.C0060R;
import androidx.appcompat.p009a.p010a.AppCompatResources;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.C4209R;
import com.google.android.material.internal.NavigationMenu;
import com.google.android.material.internal.NavigationMenuPresenter;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.internal.ThemeEnforcement;

/* loaded from: classes.dex */
public class NavigationView extends ScrimInsetsFrameLayout {

    /* renamed from: d */
    private static final int[] f24537d = {16842912};

    /* renamed from: e */
    private static final int[] f24538e = {-16842910};

    /* renamed from: f */
    private static final int f24539f = 1;

    /* renamed from: c */
    AbstractC4314a f24540c;

    /* renamed from: g */
    private final NavigationMenu f24541g;

    /* renamed from: h */
    private final NavigationMenuPresenter f24542h;

    /* renamed from: i */
    private final int f24543i;

    /* renamed from: j */
    private MenuInflater f24544j;

    /* renamed from: com.google.android.material.navigation.NavigationView$a */
    /* loaded from: classes.dex */
    public interface AbstractC4314a {
        /* renamed from: a */
        boolean m17197a(@NonNull MenuItem menuItem);
    }

    public NavigationView(Context context) {
        this(context, null);
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C4209R.attr.navigationViewStyle);
    }

    public NavigationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ColorStateList colorStateList;
        int i2;
        boolean z;
        this.f24542h = new NavigationMenuPresenter();
        this.f24541g = new NavigationMenu(context);
        TintTypedArray b = ThemeEnforcement.m17216b(context, attributeSet, C4209R.styleable.NavigationView, i, C4209R.style.Widget_Design_NavigationView, new int[0]);
        ViewCompat.m39067a(this, b.m42718a(C4209R.styleable.NavigationView_android_background));
        if (b.m42686j(C4209R.styleable.NavigationView_elevation)) {
            ViewCompat.m38961m(this, b.m42695e(C4209R.styleable.NavigationView_elevation, 0));
        }
        ViewCompat.m39004b(this, b.m42711a(C4209R.styleable.NavigationView_android_fitsSystemWindows, false));
        this.f24543i = b.m42695e(C4209R.styleable.NavigationView_android_maxWidth, 0);
        if (b.m42686j(C4209R.styleable.NavigationView_itemIconTint)) {
            colorStateList = b.m42690g(C4209R.styleable.NavigationView_itemIconTint);
        } else {
            colorStateList = m17203d(16842808);
        }
        if (b.m42686j(C4209R.styleable.NavigationView_itemTextAppearance)) {
            i2 = b.m42689g(C4209R.styleable.NavigationView_itemTextAppearance, 0);
            z = true;
        } else {
            z = false;
            i2 = 0;
        }
        ColorStateList g = b.m42686j(C4209R.styleable.NavigationView_itemTextColor) ? b.m42690g(C4209R.styleable.NavigationView_itemTextColor) : null;
        if (!z && g == null) {
            g = m17203d(16842806);
        }
        Drawable a = b.m42718a(C4209R.styleable.NavigationView_itemBackground);
        if (b.m42686j(C4209R.styleable.NavigationView_itemHorizontalPadding)) {
            this.f24542h.m17253e(b.m42695e(C4209R.styleable.NavigationView_itemHorizontalPadding, 0));
        }
        int e = b.m42695e(C4209R.styleable.NavigationView_itemIconPadding, 0);
        this.f24541g.mo43118a(new MenuBuilder.AbstractC0154a() { // from class: com.google.android.material.navigation.NavigationView.1
            @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0154a
            /* renamed from: a */
            public void mo17202a(MenuBuilder fVar) {
            }

            @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0154a
            /* renamed from: a */
            public boolean mo17201a(MenuBuilder fVar, MenuItem menuItem) {
                return NavigationView.this.f24540c != null && NavigationView.this.f24540c.m17197a(menuItem);
            }
        });
        this.f24542h.m17278a(1);
        this.f24542h.mo17277a(context, this.f24541g);
        this.f24542h.m17276a(colorStateList);
        if (z) {
            this.f24542h.m17255d(i2);
        }
        this.f24542h.m17262b(g);
        this.f24542h.m17275a(a);
        this.f24542h.m17251f(e);
        this.f24541g.m43221a(this.f24542h);
        addView((View) this.f24542h.mo17272a((ViewGroup) this));
        if (b.m42686j(C4209R.styleable.NavigationView_menu)) {
            m17209a(b.m42689g(C4209R.styleable.NavigationView_menu, 0));
        }
        if (b.m42686j(C4209R.styleable.NavigationView_headerLayout)) {
            m17206b(b.m42689g(C4209R.styleable.NavigationView_headerLayout, 0));
        }
        b.m42694f();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f24546a = new Bundle();
        this.f24541g.m43228a(savedState.f24546a);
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
        this.f24541g.m43214b(savedState.f24546a);
    }

    public void setNavigationItemSelectedListener(@Nullable AbstractC4314a aVar) {
        this.f24540c = aVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), this.f24543i), 1073741824);
        } else if (mode == 0) {
            i = View.MeasureSpec.makeMeasureSpec(this.f24543i, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    protected void mo17207a(WindowInsetsCompat anVar) {
        this.f24542h.m17266a(anVar);
    }

    /* renamed from: a */
    public void m17209a(int i) {
        this.f24542h.m17259b(true);
        getMenuInflater().inflate(i, this.f24541g);
        this.f24542h.m17259b(false);
        this.f24542h.mo17265a(false);
    }

    public Menu getMenu() {
        return this.f24541g;
    }

    /* renamed from: b */
    public View m17206b(@LayoutRes int i) {
        return this.f24542h.m17263b(i);
    }

    /* renamed from: a */
    public void m17208a(@NonNull View view) {
        this.f24542h.m17273a(view);
    }

    /* renamed from: b */
    public void m17205b(@NonNull View view) {
        this.f24542h.m17261b(view);
    }

    public int getHeaderCount() {
        return this.f24542h.m17256d();
    }

    /* renamed from: c */
    public View m17204c(int i) {
        return this.f24542h.m17257c(i);
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.f24542h.m17254e();
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        this.f24542h.m17276a(colorStateList);
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.f24542h.m17250g();
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.f24542h.m17262b(colorStateList);
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.f24542h.m17249h();
    }

    public void setItemBackgroundResource(@DrawableRes int i) {
        setItemBackground(ContextCompat.m39737a(getContext(), i));
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.f24542h.m17275a(drawable);
    }

    @Dimension
    public int getItemHorizontalPadding() {
        return this.f24542h.m17248i();
    }

    public void setItemHorizontalPadding(@Dimension int i) {
        this.f24542h.m17253e(i);
    }

    public void setItemHorizontalPaddingResource(@DimenRes int i) {
        this.f24542h.m17253e(getResources().getDimensionPixelSize(i));
    }

    @Dimension
    public int getItemIconPadding() {
        return this.f24542h.m17247j();
    }

    public void setItemIconPadding(@Dimension int i) {
        this.f24542h.m17251f(i);
    }

    public void setItemIconPaddingResource(int i) {
        this.f24542h.m17251f(getResources().getDimensionPixelSize(i));
    }

    public void setCheckedItem(@IdRes int i) {
        MenuItem findItem = this.f24541g.findItem(i);
        if (findItem != null) {
            this.f24542h.m17269a((MenuItemImpl) findItem);
        }
    }

    public void setCheckedItem(@NonNull MenuItem menuItem) {
        MenuItem findItem = this.f24541g.findItem(menuItem.getItemId());
        if (findItem != null) {
            this.f24542h.m17269a((MenuItemImpl) findItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }

    @Nullable
    public MenuItem getCheckedItem() {
        return this.f24542h.m17279a();
    }

    public void setItemTextAppearance(@StyleRes int i) {
        this.f24542h.m17255d(i);
    }

    private MenuInflater getMenuInflater() {
        if (this.f24544j == null) {
            this.f24544j = new SupportMenuInflater(getContext());
        }
        return this.f24544j;
    }

    /* renamed from: d */
    private ColorStateList m17203d(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList a = AppCompatResources.m43836a(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(C0060R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = a.getDefaultColor();
        return new ColorStateList(new int[][]{f24538e, f24537d, EMPTY_STATE_SET}, new int[]{a.getColorForState(f24538e, defaultColor), i2, defaultColor});
    }

    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.navigation.NavigationView.SavedState.1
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
        public Bundle f24546a;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f24546a = parcel.readBundle(classLoader);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.f24546a);
        }
    }
}
