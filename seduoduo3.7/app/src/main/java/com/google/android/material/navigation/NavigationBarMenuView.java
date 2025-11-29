package com.google.android.material.navigation;

import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.C0072R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.core.util.Pools;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.internal.TextScale;
import java.util.HashSet;

/* loaded from: classes.dex */
public abstract class NavigationBarMenuView extends ViewGroup implements MenuView {

    /* renamed from: a */
    public static final int[] f23144a = {16842912};

    /* renamed from: b */
    public static final int[] f23145b = {-16842910};

    /* renamed from: g */
    public int f23150g;
    @Nullable

    /* renamed from: h */
    public NavigationBarItemView[] f23151h;
    @Nullable

    /* renamed from: k */
    public ColorStateList f23154k;
    @Dimension

    /* renamed from: l */
    public int f23155l;

    /* renamed from: m */
    public ColorStateList f23156m;
    @StyleRes

    /* renamed from: o */
    public int f23158o;
    @StyleRes

    /* renamed from: p */
    public int f23159p;

    /* renamed from: q */
    public Drawable f23160q;

    /* renamed from: r */
    public int f23161r;

    /* renamed from: t */
    public NavigationBarPresenter f23163t;

    /* renamed from: u */
    public MenuBuilder f23164u;

    /* renamed from: e */
    public final Pools.Pool<NavigationBarItemView> f23148e = new Pools.SynchronizedPool(5);
    @NonNull

    /* renamed from: f */
    public final SparseArray<View.OnTouchListener> f23149f = new SparseArray<>(5);

    /* renamed from: i */
    public int f23152i = 0;

    /* renamed from: j */
    public int f23153j = 0;
    @NonNull

    /* renamed from: s */
    public SparseArray<BadgeDrawable> f23162s = new SparseArray<>(5);
    @Nullable

    /* renamed from: n */
    public final ColorStateList f23157n = m20448a(16842808);
    @NonNull

    /* renamed from: c */
    public final TransitionSet f23146c = new AutoTransition();
    @NonNull

    /* renamed from: d */
    public final View.OnClickListener f23147d = new View.OnClickListener() { // from class: com.google.android.material.navigation.NavigationBarMenuView.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MenuItemImpl itemData = ((NavigationBarItemView) view).getItemData();
            if (!NavigationBarMenuView.this.f23164u.m42298a(itemData, NavigationBarMenuView.this.f23163t, 0)) {
                itemData.setChecked(true);
            }
        }
    };

    public NavigationBarMenuView(@NonNull Context context) {
        super(context);
        this.f23146c.m36472c(0);
        this.f23146c.mo36486a(115L);
        this.f23146c.mo36485a((TimeInterpolator) new FastOutSlowInInterpolator());
        this.f23146c.m36480a(new TextScale());
        ViewCompat.m39602h(this, 1);
    }

    private NavigationBarItemView getNewItem() {
        NavigationBarItemView a = this.f23148e.mo32039a();
        return a == null ? mo20405a(getContext()) : a;
    }

    private void setBadgeIfNeeded(@NonNull NavigationBarItemView navigationBarItemView) {
        BadgeDrawable badgeDrawable;
        int id = navigationBarItemView.getId();
        if (m20443b(id) && (badgeDrawable = this.f23162s.get(id)) != null) {
            navigationBarItemView.setBadge(badgeDrawable);
        }
    }

    @NonNull
    /* renamed from: a */
    public abstract NavigationBarItemView mo20405a(@NonNull Context context);

    /* renamed from: a */
    public boolean m20447a(int i, int i2) {
        if (i == -1) {
            if (i2 > 3) {
                return true;
            }
        } else if (i == 0) {
            return true;
        }
        return false;
    }

    /* renamed from: b */
    public final boolean m20443b(int i) {
        return i != -1;
    }

    /* renamed from: c */
    public void m20441c() {
        MenuBuilder menuBuilder = this.f23164u;
        if (!(menuBuilder == null || this.f23151h == null)) {
            int size = menuBuilder.size();
            if (size != this.f23151h.length) {
                m20449a();
                return;
            }
            int i = this.f23152i;
            for (int i2 = 0; i2 < size; i2++) {
                MenuItem item = this.f23164u.getItem(i2);
                if (item.isChecked()) {
                    this.f23152i = item.getItemId();
                    this.f23153j = i2;
                }
            }
            if (i != this.f23152i) {
                TransitionManager.m36491a(this, this.f23146c);
            }
            boolean a = m20447a(this.f23150g, this.f23164u.m42263n().size());
            for (int i3 = 0; i3 < size; i3++) {
                this.f23163t.m20428b(true);
                this.f23151h[i3].setLabelVisibilityMode(this.f23150g);
                this.f23151h[i3].setShifting(a);
                this.f23151h[i3].mo20458a((MenuItemImpl) this.f23164u.getItem(i3), 0);
                this.f23163t.m20428b(false);
            }
        }
    }

    public SparseArray<BadgeDrawable> getBadgeDrawables() {
        return this.f23162s;
    }

    @Nullable
    public ColorStateList getIconTintList() {
        return this.f23154k;
    }

    @Nullable
    public Drawable getItemBackground() {
        NavigationBarItemView[] navigationBarItemViewArr = this.f23151h;
        if (navigationBarItemViewArr == null || navigationBarItemViewArr.length <= 0) {
            return this.f23160q;
        }
        return navigationBarItemViewArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f23161r;
    }

    @Dimension
    public int getItemIconSize() {
        return this.f23155l;
    }

    @StyleRes
    public int getItemTextAppearanceActive() {
        return this.f23159p;
    }

    @StyleRes
    public int getItemTextAppearanceInactive() {
        return this.f23158o;
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.f23156m;
    }

    public int getLabelVisibilityMode() {
        return this.f23150g;
    }

    @Nullable
    public MenuBuilder getMenu() {
        return this.f23164u;
    }

    public int getSelectedItemId() {
        return this.f23152i;
    }

    public int getSelectedItemPosition() {
        return this.f23153j;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.m39424a(accessibilityNodeInfo).m39418a(AccessibilityNodeInfoCompat.CollectionInfoCompat.m39343a(1, this.f23164u.m42263n().size(), false, 1));
    }

    public void setBadgeDrawables(SparseArray<BadgeDrawable> sparseArray) {
        this.f23162s = sparseArray;
        NavigationBarItemView[] navigationBarItemViewArr = this.f23151h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setBadge(sparseArray.get(navigationBarItemView.getId()));
            }
        }
    }

    public void setIconTintList(@Nullable ColorStateList colorStateList) {
        this.f23154k = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f23151h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.f23160q = drawable;
        NavigationBarItemView[] navigationBarItemViewArr = this.f23151h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i) {
        this.f23161r = i;
        NavigationBarItemView[] navigationBarItemViewArr = this.f23151h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemBackground(i);
            }
        }
    }

    public void setItemIconSize(@Dimension int i) {
        this.f23155l = i;
        NavigationBarItemView[] navigationBarItemViewArr = this.f23151h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setIconSize(i);
            }
        }
    }

    public void setItemTextAppearanceActive(@StyleRes int i) {
        this.f23159p = i;
        NavigationBarItemView[] navigationBarItemViewArr = this.f23151h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceActive(i);
                ColorStateList colorStateList = this.f23156m;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(@StyleRes int i) {
        this.f23158o = i;
        NavigationBarItemView[] navigationBarItemViewArr = this.f23151h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceInactive(i);
                ColorStateList colorStateList = this.f23156m;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.f23156m = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f23151h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i) {
        this.f23150g = i;
    }

    public void setPresenter(@NonNull NavigationBarPresenter navigationBarPresenter) {
        this.f23163t = navigationBarPresenter;
    }

    @Override // androidx.appcompat.view.menu.MenuView
    /* renamed from: a */
    public void mo20446a(@NonNull MenuBuilder menuBuilder) {
        this.f23164u = menuBuilder;
    }

    /* renamed from: b */
    public final void m20444b() {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.f23164u.size(); i++) {
            hashSet.add(Integer.valueOf(this.f23164u.getItem(i).getItemId()));
        }
        for (int i2 = 0; i2 < this.f23162s.size(); i2++) {
            int keyAt = this.f23162s.keyAt(i2);
            if (!hashSet.contains(Integer.valueOf(keyAt))) {
                this.f23162s.delete(keyAt);
            }
        }
    }

    @Nullable
    /* renamed from: a */
    public ColorStateList m20448a(int i) {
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
        return new ColorStateList(new int[][]{f23145b, f23144a, ViewGroup.EMPTY_STATE_SET}, new int[]{b.getColorForState(f23145b, defaultColor), i2, defaultColor});
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: a */
    public void m20449a() {
        removeAllViews();
        NavigationBarItemView[] navigationBarItemViewArr = this.f23151h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                if (navigationBarItemView != null) {
                    this.f23148e.mo32038a(navigationBarItemView);
                    navigationBarItemView.m20453c();
                }
            }
        }
        if (this.f23164u.size() == 0) {
            this.f23152i = 0;
            this.f23153j = 0;
            this.f23151h = null;
            return;
        }
        m20444b();
        this.f23151h = new NavigationBarItemView[this.f23164u.size()];
        boolean a = m20447a(this.f23150g, this.f23164u.m42263n().size());
        for (int i = 0; i < this.f23164u.size(); i++) {
            this.f23163t.m20428b(true);
            this.f23164u.getItem(i).setCheckable(true);
            this.f23163t.m20428b(false);
            NavigationBarItemView newItem = getNewItem();
            this.f23151h[i] = newItem;
            newItem.setIconTintList(this.f23154k);
            newItem.setIconSize(this.f23155l);
            newItem.setTextColor(this.f23157n);
            newItem.setTextAppearanceInactive(this.f23158o);
            newItem.setTextAppearanceActive(this.f23159p);
            newItem.setTextColor(this.f23156m);
            Drawable drawable = this.f23160q;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f23161r);
            }
            newItem.setShifting(a);
            newItem.setLabelVisibilityMode(this.f23150g);
            MenuItemImpl menuItemImpl = (MenuItemImpl) this.f23164u.getItem(i);
            newItem.mo20458a(menuItemImpl, 0);
            newItem.setItemPosition(i);
            int itemId = menuItemImpl.getItemId();
            newItem.setOnTouchListener(this.f23149f.get(itemId));
            newItem.setOnClickListener(this.f23147d);
            int i2 = this.f23152i;
            if (i2 != 0 && itemId == i2) {
                this.f23153j = i;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        this.f23153j = Math.min(this.f23164u.size() - 1, this.f23153j);
        this.f23164u.getItem(this.f23153j).setChecked(true);
    }

    /* renamed from: c */
    public void m20440c(int i) {
        int size = this.f23164u.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = this.f23164u.getItem(i2);
            if (i == item.getItemId()) {
                this.f23152i = i;
                this.f23153j = i2;
                item.setChecked(true);
                return;
            }
        }
    }
}
