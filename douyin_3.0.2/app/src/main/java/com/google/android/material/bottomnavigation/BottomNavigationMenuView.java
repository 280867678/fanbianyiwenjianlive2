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
import androidx.core.p029h.C0414h;
import androidx.core.view.ViewCompat;
import androidx.p037e.p038a.p039a.FastOutSlowInInterpolator;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.google.android.material.C3846R;
import com.google.android.material.internal.TextScale;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class BottomNavigationMenuView extends ViewGroup implements MenuView {

    /* renamed from: a */
    private static final long f21887a = 115;

    /* renamed from: b */
    private static final int[] f21888b = {16842912};

    /* renamed from: c */
    private static final int[] f21889c = {-16842910};

    /* renamed from: A */
    private MenuBuilder f21890A;

    /* renamed from: d */
    private final TransitionSet f21891d;

    /* renamed from: e */
    private final int f21892e;

    /* renamed from: f */
    private final int f21893f;

    /* renamed from: g */
    private final int f21894g;

    /* renamed from: h */
    private final int f21895h;

    /* renamed from: i */
    private final int f21896i;

    /* renamed from: j */
    private final View.OnClickListener f21897j;

    /* renamed from: k */
    private final C0414h.AbstractC0415a<BottomNavigationItemView> f21898k;

    /* renamed from: l */
    private boolean f21899l;

    /* renamed from: m */
    private int f21900m;

    /* renamed from: n */
    private BottomNavigationItemView[] f21901n;

    /* renamed from: o */
    private int f21902o;

    /* renamed from: p */
    private int f21903p;

    /* renamed from: q */
    private ColorStateList f21904q;
    @Dimension

    /* renamed from: r */
    private int f21905r;

    /* renamed from: s */
    private ColorStateList f21906s;

    /* renamed from: t */
    private final ColorStateList f21907t;
    @StyleRes

    /* renamed from: u */
    private int f21908u;
    @StyleRes

    /* renamed from: v */
    private int f21909v;

    /* renamed from: w */
    private Drawable f21910w;

    /* renamed from: x */
    private int f21911x;

    /* renamed from: y */
    private int[] f21912y;

    /* renamed from: z */
    private BottomNavigationPresenter f21913z;

    /* renamed from: a */
    private boolean m15306a(int i, int i2) {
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
        this.f21898k = new C0414h.C0417c(5);
        this.f21902o = 0;
        this.f21903p = 0;
        Resources resources = getResources();
        this.f21892e = resources.getDimensionPixelSize(C3846R.dimen.design_bottom_navigation_item_max_width);
        this.f21893f = resources.getDimensionPixelSize(C3846R.dimen.design_bottom_navigation_item_min_width);
        this.f21894g = resources.getDimensionPixelSize(C3846R.dimen.design_bottom_navigation_active_item_max_width);
        this.f21895h = resources.getDimensionPixelSize(C3846R.dimen.design_bottom_navigation_active_item_min_width);
        this.f21896i = resources.getDimensionPixelSize(C3846R.dimen.design_bottom_navigation_height);
        this.f21907t = m15307a(16842808);
        this.f21891d = new AutoTransition();
        this.f21891d.m31606a(0);
        this.f21891d.mo31604a(f21887a);
        this.f21891d.mo31603a(new FastOutSlowInInterpolator());
        this.f21891d.m31596a(new TextScale());
        this.f21897j = new View.OnClickListener() { // from class: com.google.android.material.bottomnavigation.BottomNavigationMenuView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MenuItemImpl itemData = ((BottomNavigationItemView) view).getItemData();
                if (!BottomNavigationMenuView.this.f21890A.m38300a(itemData, BottomNavigationMenuView.this.f21913z, 0)) {
                    itemData.setChecked(true);
                }
            }
        };
        this.f21912y = new int[5];
    }

    @Override // androidx.appcompat.view.menu.MenuView
    /* renamed from: a */
    public void mo14761a(MenuBuilder fVar) {
        this.f21890A = fVar;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = this.f21890A.m38267k().size();
        int childCount = getChildCount();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f21896i, 1073741824);
        if (!m15306a(this.f21900m, size2) || !this.f21899l) {
            int min = Math.min(size / (size2 == 0 ? 1 : size2), this.f21894g);
            int i3 = size - (size2 * min);
            for (int i4 = 0; i4 < childCount; i4++) {
                if (getChildAt(i4).getVisibility() != 8) {
                    int[] iArr = this.f21912y;
                    iArr[i4] = min;
                    if (i3 > 0) {
                        iArr[i4] = iArr[i4] + 1;
                        i3--;
                    }
                } else {
                    this.f21912y[i4] = 0;
                }
            }
        } else {
            View childAt = getChildAt(this.f21903p);
            int i5 = this.f21895h;
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.f21894g, Integer.MIN_VALUE), makeMeasureSpec);
                i5 = Math.max(i5, childAt.getMeasuredWidth());
            }
            int i6 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int min2 = Math.min(size - (this.f21893f * i6), Math.min(i5, this.f21894g));
            int i7 = size - min2;
            int min3 = Math.min(i7 / (i6 == 0 ? 1 : i6), this.f21892e);
            int i8 = i7 - (i6 * min3);
            int i9 = 0;
            while (i9 < childCount) {
                if (getChildAt(i9).getVisibility() != 8) {
                    this.f21912y[i9] = i9 == this.f21903p ? min2 : min3;
                    if (i8 > 0) {
                        int[] iArr2 = this.f21912y;
                        iArr2[i9] = iArr2[i9] + 1;
                        i8--;
                    }
                } else {
                    this.f21912y[i9] = 0;
                }
                i9++;
            }
        }
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = getChildAt(i11);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(this.f21912y[i11], 1073741824), makeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                i10 += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(i10, View.MeasureSpec.makeMeasureSpec(i10, 1073741824), 0), View.resolveSizeAndState(this.f21896i, makeMeasureSpec, 0));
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
                if (ViewCompat.m35191p(this) == 1) {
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
        this.f21904q = colorStateList;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f21901n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setIconTintList(colorStateList);
            }
        }
    }

    @Nullable
    public ColorStateList getIconTintList() {
        return this.f21904q;
    }

    public void setItemIconSize(@Dimension int i) {
        this.f21905r = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f21901n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setIconSize(i);
            }
        }
    }

    @Dimension
    public int getItemIconSize() {
        return this.f21905r;
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f21906s = colorStateList;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f21901n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextColor(colorStateList);
            }
        }
    }

    public ColorStateList getItemTextColor() {
        return this.f21906s;
    }

    public void setItemTextAppearanceInactive(@StyleRes int i) {
        this.f21908u = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f21901n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextAppearanceInactive(i);
                ColorStateList colorStateList = this.f21906s;
                if (colorStateList != null) {
                    bottomNavigationItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    @StyleRes
    public int getItemTextAppearanceInactive() {
        return this.f21908u;
    }

    public void setItemTextAppearanceActive(@StyleRes int i) {
        this.f21909v = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f21901n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextAppearanceActive(i);
                ColorStateList colorStateList = this.f21906s;
                if (colorStateList != null) {
                    bottomNavigationItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    @StyleRes
    public int getItemTextAppearanceActive() {
        return this.f21909v;
    }

    public void setItemBackgroundRes(int i) {
        this.f21911x = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f21901n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setItemBackground(i);
            }
        }
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f21911x;
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.f21910w = drawable;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f21901n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setItemBackground(drawable);
            }
        }
    }

    @Nullable
    public Drawable getItemBackground() {
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f21901n;
        if (bottomNavigationItemViewArr == null || bottomNavigationItemViewArr.length <= 0) {
            return this.f21910w;
        }
        return bottomNavigationItemViewArr[0].getBackground();
    }

    public void setLabelVisibilityMode(int i) {
        this.f21900m = i;
    }

    public int getLabelVisibilityMode() {
        return this.f21900m;
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        this.f21899l = z;
    }

    /* renamed from: a */
    public boolean m15308a() {
        return this.f21899l;
    }

    /* renamed from: a */
    public ColorStateList m15307a(int i) {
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
        return new ColorStateList(new int[][]{f21889c, f21888b, EMPTY_STATE_SET}, new int[]{a.getColorForState(f21889c, defaultColor), i2, defaultColor});
    }

    public void setPresenter(BottomNavigationPresenter bottomNavigationPresenter) {
        this.f21913z = bottomNavigationPresenter;
    }

    /* renamed from: b */
    public void m15304b() {
        removeAllViews();
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f21901n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                if (bottomNavigationItemView != null) {
                    this.f21898k.mo24235a(bottomNavigationItemView);
                }
            }
        }
        if (this.f21890A.size() == 0) {
            this.f21902o = 0;
            this.f21903p = 0;
            this.f21901n = null;
            return;
        }
        this.f21901n = new BottomNavigationItemView[this.f21890A.size()];
        boolean a = m15306a(this.f21900m, this.f21890A.m38267k().size());
        for (int i = 0; i < this.f21890A.size(); i++) {
            this.f21913z.m15298b(true);
            this.f21890A.getItem(i).setCheckable(true);
            this.f21913z.m15298b(false);
            BottomNavigationItemView newItem = getNewItem();
            this.f21901n[i] = newItem;
            newItem.setIconTintList(this.f21904q);
            newItem.setIconSize(this.f21905r);
            newItem.setTextColor(this.f21907t);
            newItem.setTextAppearanceInactive(this.f21908u);
            newItem.setTextAppearanceActive(this.f21909v);
            newItem.setTextColor(this.f21906s);
            Drawable drawable = this.f21910w;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f21911x);
            }
            newItem.setShifting(a);
            newItem.setLabelVisibilityMode(this.f21900m);
            newItem.mo14768a((MenuItemImpl) this.f21890A.getItem(i), 0);
            newItem.setItemPosition(i);
            newItem.setOnClickListener(this.f21897j);
            addView(newItem);
        }
        this.f21903p = Math.min(this.f21890A.size() - 1, this.f21903p);
        this.f21890A.getItem(this.f21903p).setChecked(true);
    }

    /* renamed from: c */
    public void m15301c() {
        MenuBuilder fVar = this.f21890A;
        if (!(fVar == null || this.f21901n == null)) {
            int size = fVar.size();
            if (size != this.f21901n.length) {
                m15304b();
                return;
            }
            int i = this.f21902o;
            for (int i2 = 0; i2 < size; i2++) {
                MenuItem item = this.f21890A.getItem(i2);
                if (item.isChecked()) {
                    this.f21902o = item.getItemId();
                    this.f21903p = i2;
                }
            }
            if (i != this.f21902o) {
                TransitionManager.m31408a(this, this.f21891d);
            }
            boolean a = m15306a(this.f21900m, this.f21890A.m38267k().size());
            for (int i3 = 0; i3 < size; i3++) {
                this.f21913z.m15298b(true);
                this.f21901n[i3].setLabelVisibilityMode(this.f21900m);
                this.f21901n[i3].setShifting(a);
                this.f21901n[i3].mo14768a((MenuItemImpl) this.f21890A.getItem(i3), 0);
                this.f21913z.m15298b(false);
            }
        }
    }

    private BottomNavigationItemView getNewItem() {
        BottomNavigationItemView a = this.f21898k.mo24236a();
        return a == null ? new BottomNavigationItemView(getContext()) : a;
    }

    public int getSelectedItemId() {
        return this.f21902o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m15303b(int i) {
        int size = this.f21890A.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = this.f21890A.getItem(i2);
            if (i == item.getItemId()) {
                this.f21902o = i;
                this.f21903p = i2;
                item.setChecked(true);
                return;
            }
        }
    }
}
