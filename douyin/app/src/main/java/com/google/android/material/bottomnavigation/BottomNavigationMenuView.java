package com.google.android.material.bottomnavigation;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Dimension;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.n;
import androidx.core.i.h;
import androidx.core.view.ViewCompat;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionSet;
import androidx.transition.t;
import b.g.b.a.b;
import com.google.android.material.R;
import com.google.android.material.internal.j;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class BottomNavigationMenuView extends ViewGroup implements n {
    private static final long M0 = 115;
    private static final int[] N0 = {16842912};
    private static final int[] O0 = {-16842910};
    private int A0;
    private ColorStateList B0;
    @Dimension
    private int C0;
    private ColorStateList D0;
    private final ColorStateList E0;
    @StyleRes
    private int F0;
    @StyleRes
    private int G0;
    private Drawable H0;
    private int I0;
    private int[] J0;
    private BottomNavigationPresenter K0;
    private f L0;
    private final TransitionSet o0;
    private final int p0;
    private final int q0;
    private final int r0;
    private final int s0;
    private final int t0;
    private final View.OnClickListener u0;
    private final h.a<BottomNavigationItemView> v0;
    private boolean w0;
    private int x0;
    private BottomNavigationItemView[] y0;
    private int z0;

    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i itemData = ((BottomNavigationItemView) view).getItemData();
            if (!BottomNavigationMenuView.this.L0.a(itemData, BottomNavigationMenuView.this.K0, 0)) {
                itemData.setChecked(true);
            }
        }
    }

    public BottomNavigationMenuView(Context context) {
        this(context, null);
    }

    private boolean a(int i, int i2) {
        if (i == -1) {
            if (i2 > 3) {
                return true;
            }
        } else if (i == 0) {
            return true;
        }
        return false;
    }

    private BottomNavigationItemView getNewItem() {
        BottomNavigationItemView a2 = this.v0.a();
        return a2 == null ? new BottomNavigationItemView(getContext()) : a2;
    }

    public void c() {
        f fVar = this.L0;
        if (!(fVar == null || this.y0 == null)) {
            int size = fVar.size();
            if (size != this.y0.length) {
                a();
                return;
            }
            int i = this.z0;
            for (int i2 = 0; i2 < size; i2++) {
                MenuItem item = this.L0.getItem(i2);
                if (item.isChecked()) {
                    this.z0 = item.getItemId();
                    this.A0 = i2;
                }
            }
            if (i != this.z0) {
                t.a(this, this.o0);
            }
            boolean a2 = a(this.x0, this.L0.o().size());
            for (int i3 = 0; i3 < size; i3++) {
                this.K0.b(true);
                this.y0[i3].setLabelVisibilityMode(this.x0);
                this.y0[i3].setShifting(a2);
                this.y0[i3].a((i) this.L0.getItem(i3), 0);
                this.K0.b(false);
            }
        }
    }

    @Nullable
    public ColorStateList getIconTintList() {
        return this.B0;
    }

    @Nullable
    public Drawable getItemBackground() {
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.y0;
        if (bottomNavigationItemViewArr == null || bottomNavigationItemViewArr.length <= 0) {
            return this.H0;
        }
        return bottomNavigationItemViewArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.I0;
    }

    @Dimension
    public int getItemIconSize() {
        return this.C0;
    }

    @StyleRes
    public int getItemTextAppearanceActive() {
        return this.G0;
    }

    @StyleRes
    public int getItemTextAppearanceInactive() {
        return this.F0;
    }

    public ColorStateList getItemTextColor() {
        return this.D0;
    }

    public int getLabelVisibilityMode() {
        return this.x0;
    }

    public int getSelectedItemId() {
        return this.z0;
    }

    @Override // androidx.appcompat.view.menu.n
    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                if (ViewCompat.y(this) == 1) {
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
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = this.L0.o().size();
        int childCount = getChildCount();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.t0, 1073741824);
        if (!a(this.x0, size2) || !this.w0) {
            int min = Math.min(size / (size2 == 0 ? 1 : size2), this.r0);
            int i3 = size - (size2 * min);
            for (int i4 = 0; i4 < childCount; i4++) {
                if (getChildAt(i4).getVisibility() != 8) {
                    int[] iArr = this.J0;
                    iArr[i4] = min;
                    if (i3 > 0) {
                        iArr[i4] = iArr[i4] + 1;
                        i3--;
                    }
                } else {
                    this.J0[i4] = 0;
                }
            }
        } else {
            View childAt = getChildAt(this.A0);
            int i5 = this.s0;
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.r0, Integer.MIN_VALUE), makeMeasureSpec);
                i5 = Math.max(i5, childAt.getMeasuredWidth());
            }
            int i6 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int min2 = Math.min(size - (this.q0 * i6), Math.min(i5, this.r0));
            int i7 = size - min2;
            int min3 = Math.min(i7 / (i6 == 0 ? 1 : i6), this.p0);
            int i8 = i7 - (i6 * min3);
            int i9 = 0;
            while (i9 < childCount) {
                if (getChildAt(i9).getVisibility() != 8) {
                    this.J0[i9] = i9 == this.A0 ? min2 : min3;
                    if (i8 > 0) {
                        int[] iArr2 = this.J0;
                        iArr2[i9] = iArr2[i9] + 1;
                        i8--;
                    }
                } else {
                    this.J0[i9] = 0;
                }
                i9++;
            }
        }
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = getChildAt(i11);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(this.J0[i11], 1073741824), makeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                i10 += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(i10, View.MeasureSpec.makeMeasureSpec(i10, 1073741824), 0), View.resolveSizeAndState(this.t0, makeMeasureSpec, 0));
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.B0 = colorStateList;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.y0;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.H0 = drawable;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.y0;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i) {
        this.I0 = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.y0;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setItemBackground(i);
            }
        }
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        this.w0 = z;
    }

    public void setItemIconSize(@Dimension int i) {
        this.C0 = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.y0;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setIconSize(i);
            }
        }
    }

    public void setItemTextAppearanceActive(@StyleRes int i) {
        this.G0 = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.y0;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextAppearanceActive(i);
                ColorStateList colorStateList = this.D0;
                if (colorStateList != null) {
                    bottomNavigationItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(@StyleRes int i) {
        this.F0 = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.y0;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextAppearanceInactive(i);
                ColorStateList colorStateList = this.D0;
                if (colorStateList != null) {
                    bottomNavigationItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.D0 = colorStateList;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.y0;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i) {
        this.x0 = i;
    }

    public void setPresenter(BottomNavigationPresenter bottomNavigationPresenter) {
        this.K0 = bottomNavigationPresenter;
    }

    public BottomNavigationMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.v0 = new h.c(5);
        this.z0 = 0;
        this.A0 = 0;
        Resources resources = getResources();
        this.p0 = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_item_max_width);
        this.q0 = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_item_min_width);
        this.r0 = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_active_item_max_width);
        this.s0 = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_active_item_min_width);
        this.t0 = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_height);
        this.E0 = a(16842808);
        this.o0 = new AutoTransition();
        this.o0.d(0);
        this.o0.a(M0);
        this.o0.a((TimeInterpolator) new b());
        this.o0.a(new j());
        this.u0 = new a();
        this.J0 = new int[5];
    }

    @Override // androidx.appcompat.view.menu.n
    public void a(f fVar) {
        this.L0 = fVar;
    }

    public boolean b() {
        return this.w0;
    }

    public ColorStateList a(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList b2 = androidx.appcompat.a.a.a.b(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(androidx.appcompat.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = b2.getDefaultColor();
        return new ColorStateList(new int[][]{O0, N0, ViewGroup.EMPTY_STATE_SET}, new int[]{b2.getColorForState(O0, defaultColor), i2, defaultColor});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(int i) {
        int size = this.L0.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = this.L0.getItem(i2);
            if (i == item.getItemId()) {
                this.z0 = i;
                this.A0 = i2;
                item.setChecked(true);
                return;
            }
        }
    }

    public void a() {
        removeAllViews();
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.y0;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                if (bottomNavigationItemView != null) {
                    this.v0.a(bottomNavigationItemView);
                }
            }
        }
        if (this.L0.size() == 0) {
            this.z0 = 0;
            this.A0 = 0;
            this.y0 = null;
            return;
        }
        this.y0 = new BottomNavigationItemView[this.L0.size()];
        boolean a2 = a(this.x0, this.L0.o().size());
        for (int i = 0; i < this.L0.size(); i++) {
            this.K0.b(true);
            this.L0.getItem(i).setCheckable(true);
            this.K0.b(false);
            BottomNavigationItemView newItem = getNewItem();
            this.y0[i] = newItem;
            newItem.setIconTintList(this.B0);
            newItem.setIconSize(this.C0);
            newItem.setTextColor(this.E0);
            newItem.setTextAppearanceInactive(this.F0);
            newItem.setTextAppearanceActive(this.G0);
            newItem.setTextColor(this.D0);
            Drawable drawable = this.H0;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.I0);
            }
            newItem.setShifting(a2);
            newItem.setLabelVisibilityMode(this.x0);
            newItem.a((i) this.L0.getItem(i), 0);
            newItem.setItemPosition(i);
            newItem.setOnClickListener(this.u0);
            addView(newItem);
        }
        this.A0 = Math.min(this.L0.size() - 1, this.A0);
        this.L0.getItem(this.A0).setChecked(true);
    }
}
