package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.core.view.ViewCompat;
import com.google.android.material.C3162R;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;
import com.lody.virtual.remote.InstalledAppInfo;

/* loaded from: classes.dex */
public class BottomNavigationMenuView extends NavigationBarMenuView {

    /* renamed from: A */
    public boolean f22354A;

    /* renamed from: B */
    public int[] f22355B = new int[5];

    /* renamed from: v */
    public final int f22356v;

    /* renamed from: w */
    public final int f22357w;

    /* renamed from: x */
    public final int f22358x;

    /* renamed from: y */
    public final int f22359y;

    /* renamed from: z */
    public final int f22360z;

    public BottomNavigationMenuView(@NonNull Context context) {
        super(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        Resources resources = getResources();
        this.f22356v = resources.getDimensionPixelSize(C3162R.dimen.design_bottom_navigation_item_max_width);
        this.f22357w = resources.getDimensionPixelSize(C3162R.dimen.design_bottom_navigation_item_min_width);
        this.f22358x = resources.getDimensionPixelSize(C3162R.dimen.design_bottom_navigation_active_item_max_width);
        this.f22359y = resources.getDimensionPixelSize(C3162R.dimen.design_bottom_navigation_active_item_min_width);
        this.f22360z = resources.getDimensionPixelSize(C3162R.dimen.design_bottom_navigation_height);
    }

    @Override // com.google.android.material.navigation.NavigationBarMenuView
    @NonNull
    /* renamed from: a */
    public NavigationBarItemView mo20405a(@NonNull Context context) {
        return new BottomNavigationItemView(context);
    }

    /* renamed from: d */
    public boolean m21519d() {
        return this.f22354A;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                if (ViewCompat.m39591r(this) == 1) {
                    int i9 = i5 - i7;
                    childAt.layout(i9 - childAt.getMeasuredWidth(), 0, i9, i6);
                } else {
                    childAt.layout(i7, 0, childAt.getMeasuredWidth() + i7, i6);
                }
                i7 += childAt.getMeasuredWidth();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        MenuBuilder menu = getMenu();
        int size = View.MeasureSpec.getSize(i);
        int size2 = menu.m42263n().size();
        int childCount = getChildCount();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f22360z, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
        if (!m20447a(getLabelVisibilityMode(), size2) || !m21519d()) {
            int min = Math.min(size / (size2 == 0 ? 1 : size2), this.f22358x);
            int i3 = size - (size2 * min);
            for (int i4 = 0; i4 < childCount; i4++) {
                if (getChildAt(i4).getVisibility() != 8) {
                    int[] iArr = this.f22355B;
                    iArr[i4] = min;
                    if (i3 > 0) {
                        iArr[i4] = iArr[i4] + 1;
                        i3--;
                    }
                } else {
                    this.f22355B[i4] = 0;
                }
            }
        } else {
            View childAt = getChildAt(getSelectedItemPosition());
            int i5 = this.f22359y;
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.f22358x, Integer.MIN_VALUE), makeMeasureSpec);
                i5 = Math.max(i5, childAt.getMeasuredWidth());
            }
            int i6 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int min2 = Math.min(size - (this.f22357w * i6), Math.min(i5, this.f22358x));
            int i7 = size - min2;
            int min3 = Math.min(i7 / (i6 == 0 ? 1 : i6), this.f22356v);
            int i8 = i7 - (i6 * min3);
            int i9 = 0;
            while (i9 < childCount) {
                if (getChildAt(i9).getVisibility() != 8) {
                    this.f22355B[i9] = i9 == getSelectedItemPosition() ? min2 : min3;
                    if (i8 > 0) {
                        int[] iArr2 = this.f22355B;
                        iArr2[i9] = iArr2[i9] + 1;
                        i8--;
                    }
                } else {
                    this.f22355B[i9] = 0;
                }
                i9++;
            }
        }
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = getChildAt(i11);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(this.f22355B[i11], InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE), makeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                i10 += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(i10, View.MeasureSpec.makeMeasureSpec(i10, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE), 0), View.resolveSizeAndState(this.f22360z, makeMeasureSpec, 0));
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        this.f22354A = z;
    }
}
