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
import com.google.android.material.C3846R;
import com.google.android.material.internal.NavigationMenu;
import com.google.android.material.internal.NavigationMenuPresenter;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.internal.ThemeEnforcement;

/* loaded from: classes.dex */
public class NavigationView extends ScrimInsetsFrameLayout {

    /* renamed from: d */
    private static final int[] f22511d = {16842912};

    /* renamed from: e */
    private static final int[] f22512e = {-16842910};

    /* renamed from: f */
    private static final int f22513f = 1;

    /* renamed from: c */
    AbstractC3951a f22514c;

    /* renamed from: g */
    private final NavigationMenu f22515g;

    /* renamed from: h */
    private final NavigationMenuPresenter f22516h;

    /* renamed from: i */
    private final int f22517i;

    /* renamed from: j */
    private MenuInflater f22518j;

    /* renamed from: com.google.android.material.navigation.NavigationView$a */
    /* loaded from: classes.dex */
    public interface AbstractC3951a {
        /* renamed from: a */
        boolean m14612a(@NonNull MenuItem menuItem);
    }

    public NavigationView(Context context) {
        this(context, null);
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C3846R.attr.navigationViewStyle);
    }

    public NavigationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ColorStateList colorStateList;
        int i2;
        boolean z;
        this.f22516h = new NavigationMenuPresenter();
        this.f22515g = new NavigationMenu(context);
        TintTypedArray b = ThemeEnforcement.m14631b(context, attributeSet, C3846R.styleable.NavigationView, i, C3846R.style.Widget_Design_NavigationView, new int[0]);
        ViewCompat.m35300a(this, b.m37797a(C3846R.styleable.NavigationView_android_background));
        if (b.m37766j(C3846R.styleable.NavigationView_elevation)) {
            ViewCompat.m35199m(this, b.m37774e(C3846R.styleable.NavigationView_elevation, 0));
        }
        ViewCompat.m35242b(this, b.m37790a(C3846R.styleable.NavigationView_android_fitsSystemWindows, false));
        this.f22517i = b.m37774e(C3846R.styleable.NavigationView_android_maxWidth, 0);
        if (b.m37766j(C3846R.styleable.NavigationView_itemIconTint)) {
            colorStateList = b.m37770g(C3846R.styleable.NavigationView_itemIconTint);
        } else {
            colorStateList = m14618d(16842808);
        }
        if (b.m37766j(C3846R.styleable.NavigationView_itemTextAppearance)) {
            i2 = b.m37769g(C3846R.styleable.NavigationView_itemTextAppearance, 0);
            z = true;
        } else {
            z = false;
            i2 = 0;
        }
        ColorStateList g = b.m37766j(C3846R.styleable.NavigationView_itemTextColor) ? b.m37770g(C3846R.styleable.NavigationView_itemTextColor) : null;
        if (!z && g == null) {
            g = m14618d(16842806);
        }
        Drawable a = b.m37797a(C3846R.styleable.NavigationView_itemBackground);
        if (b.m37766j(C3846R.styleable.NavigationView_itemHorizontalPadding)) {
            this.f22516h.m14668e(b.m37774e(C3846R.styleable.NavigationView_itemHorizontalPadding, 0));
        }
        int e = b.m37774e(C3846R.styleable.NavigationView_itemIconPadding, 0);
        this.f22515g.mo38194a(new MenuBuilder.AbstractC0150a() { // from class: com.google.android.material.navigation.NavigationView.1
            @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0150a
            /* renamed from: a */
            public void mo14617a(MenuBuilder fVar) {
            }

            @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0150a
            /* renamed from: a */
            public boolean mo14616a(MenuBuilder fVar, MenuItem menuItem) {
                return NavigationView.this.f22514c != null && NavigationView.this.f22514c.m14612a(menuItem);
            }
        });
        this.f22516h.m14693a(1);
        this.f22516h.mo14692a(context, this.f22515g);
        this.f22516h.m14691a(colorStateList);
        if (z) {
            this.f22516h.m14670d(i2);
        }
        this.f22516h.m14677b(g);
        this.f22516h.m14690a(a);
        this.f22516h.m14666f(e);
        this.f22515g.m38297a(this.f22516h);
        addView((View) this.f22516h.mo14687a((ViewGroup) this));
        if (b.m37766j(C3846R.styleable.NavigationView_menu)) {
            m14624a(b.m37769g(C3846R.styleable.NavigationView_menu, 0));
        }
        if (b.m37766j(C3846R.styleable.NavigationView_headerLayout)) {
            m14621b(b.m37769g(C3846R.styleable.NavigationView_headerLayout, 0));
        }
        b.m37776e();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f22520a = new Bundle();
        this.f22515g.m38304a(savedState.f22520a);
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
        this.f22515g.m38290b(savedState.f22520a);
    }

    public void setNavigationItemSelectedListener(@Nullable AbstractC3951a aVar) {
        this.f22514c = aVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), this.f22517i), 1073741824);
        } else if (mode == 0) {
            i = View.MeasureSpec.makeMeasureSpec(this.f22517i, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    protected void mo14622a(WindowInsetsCompat amVar) {
        this.f22516h.m14681a(amVar);
    }

    /* renamed from: a */
    public void m14624a(int i) {
        this.f22516h.m14674b(true);
        getMenuInflater().inflate(i, this.f22515g);
        this.f22516h.m14674b(false);
        this.f22516h.mo14680a(false);
    }

    public Menu getMenu() {
        return this.f22515g;
    }

    /* renamed from: b */
    public View m14621b(@LayoutRes int i) {
        return this.f22516h.m14678b(i);
    }

    /* renamed from: a */
    public void m14623a(@NonNull View view) {
        this.f22516h.m14688a(view);
    }

    /* renamed from: b */
    public void m14620b(@NonNull View view) {
        this.f22516h.m14676b(view);
    }

    public int getHeaderCount() {
        return this.f22516h.m14671d();
    }

    /* renamed from: c */
    public View m14619c(int i) {
        return this.f22516h.m14672c(i);
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.f22516h.m14669e();
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        this.f22516h.m14691a(colorStateList);
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.f22516h.m14665g();
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.f22516h.m14677b(colorStateList);
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.f22516h.m14664h();
    }

    public void setItemBackgroundResource(@DrawableRes int i) {
        setItemBackground(ContextCompat.m35941a(getContext(), i));
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.f22516h.m14690a(drawable);
    }

    @Dimension
    public int getItemHorizontalPadding() {
        return this.f22516h.m14663i();
    }

    public void setItemHorizontalPadding(@Dimension int i) {
        this.f22516h.m14668e(i);
    }

    public void setItemHorizontalPaddingResource(@DimenRes int i) {
        this.f22516h.m14668e(getResources().getDimensionPixelSize(i));
    }

    @Dimension
    public int getItemIconPadding() {
        return this.f22516h.m14662j();
    }

    public void setItemIconPadding(@Dimension int i) {
        this.f22516h.m14666f(i);
    }

    public void setItemIconPaddingResource(int i) {
        this.f22516h.m14666f(getResources().getDimensionPixelSize(i));
    }

    public void setCheckedItem(@IdRes int i) {
        MenuItem findItem = this.f22515g.findItem(i);
        if (findItem != null) {
            this.f22516h.m14684a((MenuItemImpl) findItem);
        }
    }

    public void setCheckedItem(@NonNull MenuItem menuItem) {
        MenuItem findItem = this.f22515g.findItem(menuItem.getItemId());
        if (findItem != null) {
            this.f22516h.m14684a((MenuItemImpl) findItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }

    @Nullable
    public MenuItem getCheckedItem() {
        return this.f22516h.m14694a();
    }

    public void setItemTextAppearance(@StyleRes int i) {
        this.f22516h.m14670d(i);
    }

    private MenuInflater getMenuInflater() {
        if (this.f22518j == null) {
            this.f22518j = new SupportMenuInflater(getContext());
        }
        return this.f22518j;
    }

    /* renamed from: d */
    private ColorStateList m14618d(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList a = AppCompatResources.m38903a(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(C0060R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = a.getDefaultColor();
        return new ColorStateList(new int[][]{f22512e, f22511d, EMPTY_STATE_SET}, new int[]{a.getColorForState(f22512e, defaultColor), i2, defaultColor});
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
        public Bundle f22520a;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f22520a = parcel.readBundle(classLoader);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.f22520a);
        }
    }
}
