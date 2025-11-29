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
import android.widget.FrameLayout;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.widget.f0;
import androidx.core.content.c;
import androidx.core.view.ViewCompat;
import androidx.core.view.n0;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.internal.f;
import com.google.android.material.internal.g;
import com.google.android.material.internal.k;

/* loaded from: classes.dex */
public class NavigationView extends ScrimInsetsFrameLayout {
    private static final int[] w0 = {16842912};
    private static final int[] x0 = {-16842910};
    private static final int y0 = 1;
    private final f r0;
    private final g s0;
    b t0;
    private final int u0;
    private MenuInflater v0;

    /* loaded from: classes.dex */
    class a implements f.a {
        a() {
        }

        @Override // androidx.appcompat.view.menu.f.a
        public void a(androidx.appcompat.view.menu.f fVar) {
        }

        @Override // androidx.appcompat.view.menu.f.a
        public boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
            b bVar = NavigationView.this.t0;
            return bVar != null && bVar.a(menuItem);
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        boolean a(@NonNull MenuItem menuItem);
    }

    public NavigationView(Context context) {
        this(context, null);
    }

    private ColorStateList d(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList b2 = androidx.appcompat.a.a.a.b(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = b2.getDefaultColor();
        return new ColorStateList(new int[][]{x0, w0, FrameLayout.EMPTY_STATE_SET}, new int[]{b2.getColorForState(x0, defaultColor), i2, defaultColor});
    }

    private MenuInflater getMenuInflater() {
        if (this.v0 == null) {
            this.v0 = new androidx.appcompat.c.g(getContext());
        }
        return this.v0;
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected void a(n0 n0Var) {
        this.s0.a(n0Var);
    }

    public View b(@LayoutRes int i) {
        return this.s0.b(i);
    }

    public void c(int i) {
        this.s0.b(true);
        getMenuInflater().inflate(i, this.r0);
        this.s0.b(false);
        this.s0.a(false);
    }

    @Nullable
    public MenuItem getCheckedItem() {
        return this.s0.b();
    }

    public int getHeaderCount() {
        return this.s0.e();
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.s0.f();
    }

    @Dimension
    public int getItemHorizontalPadding() {
        return this.s0.g();
    }

    @Dimension
    public int getItemIconPadding() {
        return this.s0.h();
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.s0.j();
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.s0.i();
    }

    public Menu getMenu() {
        return this.r0;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), this.u0), 1073741824);
        } else if (mode == 0) {
            i = View.MeasureSpec.makeMeasureSpec(this.u0, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.r0.b(savedState.o0);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.o0 = new Bundle();
        this.r0.d(savedState.o0);
        return savedState;
    }

    public void setCheckedItem(@IdRes int i) {
        MenuItem findItem = this.r0.findItem(i);
        if (findItem != null) {
            this.s0.a((i) findItem);
        }
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.s0.a(drawable);
    }

    public void setItemBackgroundResource(@DrawableRes int i) {
        setItemBackground(c.c(getContext(), i));
    }

    public void setItemHorizontalPadding(@Dimension int i) {
        this.s0.d(i);
    }

    public void setItemHorizontalPaddingResource(@DimenRes int i) {
        this.s0.d(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconPadding(@Dimension int i) {
        this.s0.e(i);
    }

    public void setItemIconPaddingResource(int i) {
        this.s0.e(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        this.s0.a(colorStateList);
    }

    public void setItemTextAppearance(@StyleRes int i) {
        this.s0.f(i);
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.s0.b(colorStateList);
    }

    public void setNavigationItemSelectedListener(@Nullable b bVar) {
        this.t0 = bVar;
    }

    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public Bundle o0;

        /* loaded from: classes.dex */
        static class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.o0 = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.o0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.R.attr.navigationViewStyle);
    }

    public void a(@NonNull View view) {
        this.s0.a(view);
    }

    public void b(@NonNull View view) {
        this.s0.b(view);
    }

    public NavigationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ColorStateList colorStateList;
        int i2;
        boolean z;
        this.s0 = new g();
        this.r0 = new com.google.android.material.internal.f(context);
        f0 d2 = k.d(context, attributeSet, com.google.android.material.R.styleable.NavigationView, i, com.google.android.material.R.style.Widget_Design_NavigationView, new int[0]);
        ViewCompat.a(this, d2.b(com.google.android.material.R.styleable.NavigationView_android_background));
        if (d2.j(com.google.android.material.R.styleable.NavigationView_elevation)) {
            ViewCompat.b(this, d2.c(com.google.android.material.R.styleable.NavigationView_elevation, 0));
        }
        ViewCompat.c(this, d2.a(com.google.android.material.R.styleable.NavigationView_android_fitsSystemWindows, false));
        this.u0 = d2.c(com.google.android.material.R.styleable.NavigationView_android_maxWidth, 0);
        if (d2.j(com.google.android.material.R.styleable.NavigationView_itemIconTint)) {
            colorStateList = d2.a(com.google.android.material.R.styleable.NavigationView_itemIconTint);
        } else {
            colorStateList = d(16842808);
        }
        if (d2.j(com.google.android.material.R.styleable.NavigationView_itemTextAppearance)) {
            i2 = d2.g(com.google.android.material.R.styleable.NavigationView_itemTextAppearance, 0);
            z = true;
        } else {
            z = false;
            i2 = 0;
        }
        ColorStateList a2 = d2.j(com.google.android.material.R.styleable.NavigationView_itemTextColor) ? d2.a(com.google.android.material.R.styleable.NavigationView_itemTextColor) : null;
        if (!z && a2 == null) {
            a2 = d(16842806);
        }
        Drawable b2 = d2.b(com.google.android.material.R.styleable.NavigationView_itemBackground);
        if (d2.j(com.google.android.material.R.styleable.NavigationView_itemHorizontalPadding)) {
            this.s0.d(d2.c(com.google.android.material.R.styleable.NavigationView_itemHorizontalPadding, 0));
        }
        int c2 = d2.c(com.google.android.material.R.styleable.NavigationView_itemIconPadding, 0);
        this.r0.a(new a());
        this.s0.c(1);
        this.s0.a(context, this.r0);
        this.s0.a(colorStateList);
        if (z) {
            this.s0.f(i2);
        }
        this.s0.b(a2);
        this.s0.a(b2);
        this.s0.e(c2);
        this.r0.a(this.s0);
        addView((View) this.s0.a((ViewGroup) this));
        if (d2.j(com.google.android.material.R.styleable.NavigationView_menu)) {
            c(d2.g(com.google.android.material.R.styleable.NavigationView_menu, 0));
        }
        if (d2.j(com.google.android.material.R.styleable.NavigationView_headerLayout)) {
            b(d2.g(com.google.android.material.R.styleable.NavigationView_headerLayout, 0));
        }
        d2.g();
    }

    public View a(int i) {
        return this.s0.a(i);
    }

    public void setCheckedItem(@NonNull MenuItem menuItem) {
        MenuItem findItem = this.r0.findItem(menuItem.getItemId());
        if (findItem != null) {
            this.s0.a((i) findItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }
}
