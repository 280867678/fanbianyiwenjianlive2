package com.google.android.material.bottomnavigation;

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
import androidx.appcompat.C0060R;
import androidx.appcompat.p009a.p010a.AppCompatResources;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.core.p032h.C0534h;
import androidx.core.view.ViewCompat;
import androidx.p040e.p041a.p042a.FastOutSlowInInterpolator;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.google.android.material.C4209R;
import com.google.android.material.internal.TextScale;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class BottomNavigationMenuView extends ViewGroup implements MenuView {

    /* renamed from: a */
    private static final long f23913a = 115;

    /* renamed from: b */
    private static final int[] f23914b = {16842912};

    /* renamed from: c */
    private static final int[] f23915c = {-16842910};

    /* renamed from: A */
    private MenuBuilder f23916A;

    /* renamed from: d */
    private final TransitionSet f23917d;

    /* renamed from: e */
    private final int f23918e;

    /* renamed from: f */
    private final int f23919f;

    /* renamed from: g */
    private final int f23920g;

    /* renamed from: h */
    private final int f23921h;

    /* renamed from: i */
    private final int f23922i;

    /* renamed from: j */
    private final View.OnClickListener f23923j;

    /* renamed from: k */
    private final C0534h.AbstractC0535a<BottomNavigationItemView> f23924k;

    /* renamed from: l */
    private boolean f23925l;

    /* renamed from: m */
    private int f23926m;

    /* renamed from: n */
    private BottomNavigationItemView[] f23927n;

    /* renamed from: o */
    private int f23928o;

    /* renamed from: p */
    private int f23929p;

    /* renamed from: q */
    private ColorStateList f23930q;
    @Dimension

    /* renamed from: r */
    private int f23931r;

    /* renamed from: s */
    private ColorStateList f23932s;

    /* renamed from: t */
    private final ColorStateList f23933t;
    @StyleRes

    /* renamed from: u */
    private int f23934u;
    @StyleRes

    /* renamed from: v */
    private int f23935v;

    /* renamed from: w */
    private Drawable f23936w;

    /* renamed from: x */
    private int f23937x;

    /* renamed from: y */
    private int[] f23938y;

    /* renamed from: z */
    private BottomNavigationPresenter f23939z;

    /* renamed from: a */
    private boolean m17891a(int i, int i2) {
        if (i == -1) {
            if (i2 > 3) {
                return true;
            }
        } else if (i == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuView
    public int getWindowAnimations() {
        return 0;
    }

    public BottomNavigationMenuView(Context context) {
        this(context, null);
    }

    public BottomNavigationMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23924k = new C0534h.C0537c(5);
        this.f23928o = 0;
        this.f23929p = 0;
        Resources resources = getResources();
        this.f23918e = resources.getDimensionPixelSize(C4209R.dimen.design_bottom_navigation_item_max_width);
        this.f23919f = resources.getDimensionPixelSize(C4209R.dimen.design_bottom_navigation_item_min_width);
        this.f23920g = resources.getDimensionPixelSize(C4209R.dimen.design_bottom_navigation_active_item_max_width);
        this.f23921h = resources.getDimensionPixelSize(C4209R.dimen.design_bottom_navigation_active_item_min_width);
        this.f23922i = resources.getDimensionPixelSize(C4209R.dimen.design_bottom_navigation_height);
        this.f23933t = m17892a(16842808);
        this.f23917d = new AutoTransition();
        this.f23917d.m35592a(0);
        this.f23917d.mo35590a(f23913a);
        this.f23917d.mo35589a(new FastOutSlowInInterpolator());
        this.f23917d.m35582a(new TextScale());
        this.f23923j = new View.OnClickListener() { // from class: com.google.android.material.bottomnavigation.BottomNavigationMenuView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MenuItemImpl itemData = ((BottomNavigationItemView) view).getItemData();
                if (!BottomNavigationMenuView.this.f23916A.m43224a(itemData, BottomNavigationMenuView.this.f23939z, 0)) {
                    itemData.setChecked(true);
                }
            }
        };
        this.f23938y = new int[5];
    }

    @Override // androidx.appcompat.view.menu.MenuView
    /* renamed from: a */
    public void mo17346a(MenuBuilder fVar) {
        this.f23916A = fVar;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = this.f23916A.m43191k().size();
        int childCount = getChildCount();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f23922i, 1073741824);
        if (!m17891a(this.f23926m, size2) || !this.f23925l) {
            int min = Math.min(size / (size2 == 0 ? 1 : size2), this.f23920g);
            int i3 = size - (size2 * min);
            for (int i4 = 0; i4 < childCount; i4++) {
                if (getChildAt(i4).getVisibility() != 8) {
                    int[] iArr = this.f23938y;
                    iArr[i4] = min;
                    if (i3 > 0) {
                        iArr[i4] = iArr[i4] + 1;
                        i3--;
                    }
                } else {
                    this.f23938y[i4] = 0;
                }
            }
        } else {
            View childAt = getChildAt(this.f23929p);
            int i5 = this.f23921h;
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.f23920g, Integer.MIN_VALUE), makeMeasureSpec);
                i5 = Math.max(i5, childAt.getMeasuredWidth());
            }
            int i6 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int min2 = Math.min(size - (this.f23919f * i6), Math.min(i5, this.f23920g));
            int i7 = size - min2;
            int min3 = Math.min(i7 / (i6 == 0 ? 1 : i6), this.f23918e);
            int i8 = i7 - (i6 * min3);
            int i9 = 0;
            while (i9 < childCount) {
                if (getChildAt(i9).getVisibility() != 8) {
                    this.f23938y[i9] = i9 == this.f23929p ? min2 : min3;
                    if (i8 > 0) {
                        int[] iArr2 = this.f23938y;
                        iArr2[i9] = iArr2[i9] + 1;
                        i8--;
                    }
                } else {
                    this.f23938y[i9] = 0;
                }
                i9++;
            }
        }
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = getChildAt(i11);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(this.f23938y[i11], 1073741824), makeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                i10 += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(i10, View.MeasureSpec.makeMeasureSpec(i10, 1073741824), 0), View.resolveSizeAndState(this.f23922i, makeMeasureSpec, 0));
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
                if (ViewCompat.m38953p(this) == 1) {
                    int i9 = i5 - i7;
                    childAt.layout(i9 - childAt.getMeasuredWidth(), 0, i9, i6);
                } else {
                    childAt.layout(i7, 0, childAt.getMeasuredWidth() + i7, i6);
                }
                i7 += childAt.getMeasuredWidth();
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f23930q = colorStateList;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f23927n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setIconTintList(colorStateList);
            }
        }
    }

    @Nullable
    public ColorStateList getIconTintList() {
        return this.f23930q;
    }

    public void setItemIconSize(@Dimension int i) {
        this.f23931r = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f23927n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setIconSize(i);
            }
        }
    }

    @Dimension
    public int getItemIconSize() {
        return this.f23931r;
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f23932s = colorStateList;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f23927n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextColor(colorStateList);
            }
        }
    }

    public ColorStateList getItemTextColor() {
        return this.f23932s;
    }

    public void setItemTextAppearanceInactive(@StyleRes int i) {
        this.f23934u = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f23927n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextAppearanceInactive(i);
                ColorStateList colorStateList = this.f23932s;
                if (colorStateList != null) {
                    bottomNavigationItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    @StyleRes
    public int getItemTextAppearanceInactive() {
        return this.f23934u;
    }

    public void setItemTextAppearanceActive(@StyleRes int i) {
        this.f23935v = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f23927n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextAppearanceActive(i);
                ColorStateList colorStateList = this.f23932s;
                if (colorStateList != null) {
                    bottomNavigationItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    @StyleRes
    public int getItemTextAppearanceActive() {
        return this.f23935v;
    }

    public void setItemBackgroundRes(int i) {
        this.f23937x = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f23927n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setItemBackground(i);
            }
        }
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f23937x;
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.f23936w = drawable;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f23927n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setItemBackground(drawable);
            }
        }
    }

    @Nullable
    public Drawable getItemBackground() {
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f23927n;
        if (bottomNavigationItemViewArr == null || bottomNavigationItemViewArr.length <= 0) {
            return this.f23936w;
        }
        return bottomNavigationItemViewArr[0].getBackground();
    }

    public void setLabelVisibilityMode(int i) {
        this.f23926m = i;
    }

    public int getLabelVisibilityMode() {
        return this.f23926m;
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        this.f23925l = z;
    }

    /* renamed from: a */
    public boolean m17893a() {
        return this.f23925l;
    }

    /* renamed from: a */
    public ColorStateList m17892a(int i) {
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
        return new ColorStateList(new int[][]{f23915c, f23914b, EMPTY_STATE_SET}, new int[]{a.getColorForState(f23915c, defaultColor), i2, defaultColor});
    }

    public void setPresenter(BottomNavigationPresenter bottomNavigationPresenter) {
        this.f23939z = bottomNavigationPresenter;
    }

    /* renamed from: b */
    public void m17889b() {
        removeAllViews();
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f23927n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                if (bottomNavigationItemView != null) {
                    this.f23924k.mo27368a(bottomNavigationItemView);
                }
            }
        }
        if (this.f23916A.size() == 0) {
            this.f23928o = 0;
            this.f23929p = 0;
            this.f23927n = null;
            return;
        }
        this.f23927n = new BottomNavigationItemView[this.f23916A.size()];
        boolean a = m17891a(this.f23926m, this.f23916A.m43191k().size());
        for (int i = 0; i < this.f23916A.size(); i++) {
            this.f23939z.m17883b(true);
            this.f23916A.getItem(i).setCheckable(true);
            this.f23939z.m17883b(false);
            BottomNavigationItemView newItem = getNewItem();
            this.f23927n[i] = newItem;
            newItem.setIconTintList(this.f23930q);
            newItem.setIconSize(this.f23931r);
            newItem.setTextColor(this.f23933t);
            newItem.setTextAppearanceInactive(this.f23934u);
            newItem.setTextAppearanceActive(this.f23935v);
            newItem.setTextColor(this.f23932s);
            Drawable drawable = this.f23936w;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f23937x);
            }
            newItem.setShifting(a);
            newItem.setLabelVisibilityMode(this.f23926m);
            newItem.mo17353a((MenuItemImpl) this.f23916A.getItem(i), 0);
            newItem.setItemPosition(i);
            newItem.setOnClickListener(this.f23923j);
            addView(newItem);
        }
        this.f23929p = Math.min(this.f23916A.size() - 1, this.f23929p);
        this.f23916A.getItem(this.f23929p).setChecked(true);
    }

    /* renamed from: c */
    public void m17886c() {
        MenuBuilder fVar = this.f23916A;
        if (!(fVar == null || this.f23927n == null)) {
            int size = fVar.size();
            if (size != this.f23927n.length) {
                m17889b();
                return;
            }
            int i = this.f23928o;
            for (int i2 = 0; i2 < size; i2++) {
                MenuItem item = this.f23916A.getItem(i2);
                if (item.isChecked()) {
                    this.f23928o = item.getItemId();
                    this.f23929p = i2;
                }
            }
            if (i != this.f23928o) {
                TransitionManager.m35394a(this, this.f23917d);
            }
            boolean a = m17891a(this.f23926m, this.f23916A.m43191k().size());
            for (int i3 = 0; i3 < size; i3++) {
                this.f23939z.m17883b(true);
                this.f23927n[i3].setLabelVisibilityMode(this.f23926m);
                this.f23927n[i3].setShifting(a);
                this.f23927n[i3].mo17353a((MenuItemImpl) this.f23916A.getItem(i3), 0);
                this.f23939z.m17883b(false);
            }
        }
    }

    private BottomNavigationItemView getNewItem() {
        BottomNavigationItemView a = this.f23924k.mo27369a();
        return a == null ? new BottomNavigationItemView(getContext()) : a;
    }

    public int getSelectedItemId() {
        return this.f23928o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m17888b(int i) {
        int size = this.f23916A.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = this.f23916A.getItem(i2);
            if (i == item.getItemId()) {
                this.f23928o = i;
                this.f23929p = i2;
                item.setChecked(true);
                return;
            }
        }
    }
}
