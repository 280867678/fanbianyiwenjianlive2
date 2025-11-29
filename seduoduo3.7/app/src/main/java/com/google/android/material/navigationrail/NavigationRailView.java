package com.google.android.material.navigationrail;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.TintTypedArray;
import com.google.android.material.C3162R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.navigation.NavigationBarView;
import com.lody.virtual.remote.InstalledAppInfo;

/* loaded from: classes.dex */
public class NavigationRailView extends NavigationBarView {

    /* renamed from: h */
    public final int f23191h;
    @Nullable

    /* renamed from: i */
    public View f23192i;

    public NavigationRailView(@NonNull Context context) {
        this(context, null);
    }

    private NavigationRailMenuView getNavigationRailMenuView() {
        return (NavigationRailMenuView) getMenuView();
    }

    /* renamed from: a */
    public void m20401a(@NonNull View view) {
        m20397c();
        this.f23192i = view;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 49;
        layoutParams.topMargin = this.f23191h;
        addView(view, 0, layoutParams);
    }

    /* renamed from: c */
    public void m20397c() {
        View view = this.f23192i;
        if (view != null) {
            removeView(view);
            this.f23192i = null;
        }
    }

    @Nullable
    public View getHeaderView() {
        return this.f23192i;
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getMaxItemCount() {
        return 7;
    }

    public int getMenuGravity() {
        return getNavigationRailMenuView().getMenuGravity();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        NavigationRailMenuView navigationRailMenuView = getNavigationRailMenuView();
        int i5 = 0;
        if (m20400b()) {
            int bottom = this.f23192i.getBottom() + this.f23191h;
            int top = navigationRailMenuView.getTop();
            if (top < bottom) {
                i5 = bottom - top;
            }
        } else if (navigationRailMenuView.m20402d()) {
            i5 = this.f23191h;
        }
        if (i5 > 0) {
            navigationRailMenuView.layout(navigationRailMenuView.getLeft(), navigationRailMenuView.getTop() + i5, navigationRailMenuView.getRight(), navigationRailMenuView.getBottom() + i5);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int c = m20396c(i);
        super.onMeasure(c, i2);
        if (m20400b()) {
            measureChild(getNavigationRailMenuView(), c, View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - this.f23192i.getMeasuredHeight()) - this.f23191h, Integer.MIN_VALUE));
        }
    }

    public void setMenuGravity(int i) {
        getNavigationRailMenuView().setMenuGravity(i);
    }

    public NavigationRailView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.navigationRailStyle);
    }

    /* renamed from: b */
    public void m20399b(@LayoutRes int i) {
        m20401a(LayoutInflater.from(getContext()).inflate(i, (ViewGroup) this, false));
    }

    public NavigationRailView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, C3162R.C3169style.Widget_MaterialComponents_NavigationRailView);
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    @NonNull
    /* renamed from: b */
    public NavigationRailMenuView mo20398b(@NonNull Context context) {
        return new NavigationRailMenuView(context);
    }

    public NavigationRailView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f23191h = getResources().getDimensionPixelSize(C3162R.dimen.mtrl_navigation_rail_margin);
        TintTypedArray d = ThemeEnforcement.m20496d(getContext(), attributeSet, C3162R.styleable.NavigationRailView, i, i2, new int[0]);
        int g = d.m41665g(C3162R.styleable.NavigationRailView_headerLayout, 0);
        if (g != 0) {
            m20399b(g);
        }
        setMenuGravity(d.m41671d(C3162R.styleable.NavigationRailView_menuGravity, 49));
        d.m41678b();
    }

    /* renamed from: b */
    public final boolean m20400b() {
        View view = this.f23192i;
        return (view == null || view.getVisibility() == 8) ? false : true;
    }

    /* renamed from: c */
    public final int m20396c(int i) {
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        if (View.MeasureSpec.getMode(i) == 1073741824 || suggestedMinimumWidth <= 0) {
            return i;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), suggestedMinimumWidth + getPaddingLeft() + getPaddingRight()), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
    }
}
