package com.google.android.material.navigation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import com.qq.ssw6.R;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p333k.AppCompatResources;
import tencent.p342k8.TextScale;
import tencent.p373l8.NavigationBarPresenter;
import tencent.p427n0.C3331e;
import tencent.p427n0.Pools;
import tencent.p457o.MenuBuilder;
import tencent.p457o.MenuItemImpl;
import tencent.p457o.MenuView;
import tencent.p458o0.ViewCompat;
import tencent.p459o1.AutoTransition;
import tencent.p459o1.TransitionSet;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p744x7.BadgeDrawable;
import tencent.p744x7.BadgeUtils;
import tencent.p799z0.FastOutSlowInInterpolator;

/* loaded from: classes.dex */
public abstract class NavigationBarMenuView extends ViewGroup implements MenuView {

    /* renamed from: t */
    public static final int[] f2301t = {16842912};

    /* renamed from: u */
    public static final int[] f2302u = {-16842910};

    /* renamed from: a */
    public final TransitionSet f2303a;

    /* renamed from: e */
    public int f2307e;

    /* renamed from: f */
    public NavigationBarItemView[] f2308f;

    /* renamed from: i */
    public ColorStateList f2311i;

    /* renamed from: j */
    public int f2312j;

    /* renamed from: k */
    public ColorStateList f2313k;

    /* renamed from: m */
    public int f2315m;

    /* renamed from: n */
    public int f2316n;

    /* renamed from: o */
    public Drawable f2317o;

    /* renamed from: p */
    public int f2318p;

    /* renamed from: r */
    public NavigationBarPresenter f2320r;

    /* renamed from: s */
    public MenuBuilder f2321s;

    /* renamed from: c */
    public final Pools<NavigationBarItemView> f2305c = new C3331e(5);

    /* renamed from: d */
    public final SparseArray<View.OnTouchListener> f2306d = new SparseArray<>(5);

    /* renamed from: g */
    public int f2309g = 0;

    /* renamed from: h */
    public int f2310h = 0;

    /* renamed from: q */
    public SparseArray<BadgeDrawable> f2319q = new SparseArray<>(5);

    /* renamed from: l */
    public final ColorStateList f2314l = m11746c(16842808);

    /* renamed from: b */
    public final View.OnClickListener f2304b = new View$OnClickListenerC0405a();

    /* renamed from: com.google.android.material.navigation.NavigationBarMenuView$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0405a implements View.OnClickListener {
        public View$OnClickListenerC0405a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MenuItemImpl itemData = ((NavigationBarItemView) view).getItemData();
            NavigationBarMenuView navigationBarMenuView = NavigationBarMenuView.this;
            if (!navigationBarMenuView.f2321s.m6662s(itemData, navigationBarMenuView.f2320r, 0)) {
                itemData.setChecked(true);
            }
        }
    }

    public NavigationBarMenuView(Context context) {
        super(context);
        AutoTransition aVar = new AutoTransition();
        this.f2303a = aVar;
        aVar.m6463L(0);
        aVar.m6465J(115L);
        aVar.m6464K(new FastOutSlowInInterpolator());
        aVar.m6467H(new TextScale());
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        setImportantForAccessibility(1);
    }

    private NavigationBarItemView getNewItem() {
        NavigationBarItemView b = this.f2305c.mo6910b();
        return b == null ? mo11740d(getContext()) : b;
    }

    private void setBadgeIfNeeded(NavigationBarItemView navigationBarItemView) {
        BadgeDrawable aVar;
        int id = navigationBarItemView.getId();
        if ((id != -1) && (aVar = this.f2319q.get(id)) != null) {
            navigationBarItemView.setBadge(aVar);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: a */
    public void m11747a() {
        removeAllViews();
        NavigationBarItemView[] navigationBarItemViewArr = this.f2308f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                if (navigationBarItemView != null) {
                    this.f2305c.mo6911a(navigationBarItemView);
                    ImageView imageView = navigationBarItemView.f2291g;
                    if (navigationBarItemView.m11751b()) {
                        if (imageView != null) {
                            navigationBarItemView.setClipChildren(true);
                            navigationBarItemView.setClipToPadding(true);
                            BadgeUtils.m1262b(navigationBarItemView.f2300p, imageView);
                        }
                        navigationBarItemView.f2300p = null;
                    }
                }
            }
        }
        if (this.f2321s.size() == 0) {
            this.f2309g = 0;
            this.f2310h = 0;
            this.f2308f = null;
            return;
        }
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.f2321s.size(); i++) {
            hashSet.add(Integer.valueOf(this.f2321s.getItem(i).getItemId()));
        }
        for (int i2 = 0; i2 < this.f2319q.size(); i2++) {
            int keyAt = this.f2319q.keyAt(i2);
            if (!hashSet.contains(Integer.valueOf(keyAt))) {
                this.f2319q.delete(keyAt);
            }
        }
        this.f2308f = new NavigationBarItemView[this.f2321s.size()];
        boolean e = m11745e(this.f2307e, this.f2321s.m6666l().size());
        for (int i3 = 0; i3 < this.f2321s.size(); i3++) {
            this.f2320r.f13242c = true;
            this.f2321s.getItem(i3).setCheckable(true);
            this.f2320r.f13242c = false;
            NavigationBarItemView newItem = getNewItem();
            this.f2308f[i3] = newItem;
            newItem.setIconTintList(this.f2311i);
            newItem.setIconSize(this.f2312j);
            newItem.setTextColor(this.f2314l);
            newItem.setTextAppearanceInactive(this.f2315m);
            newItem.setTextAppearanceActive(this.f2316n);
            newItem.setTextColor(this.f2313k);
            Drawable drawable = this.f2317o;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f2318p);
            }
            newItem.setShifting(e);
            newItem.setLabelVisibilityMode(this.f2307e);
            MenuItemImpl iVar = (MenuItemImpl) this.f2321s.getItem(i3);
            newItem.mo6624d(iVar, 0);
            newItem.setItemPosition(i3);
            int i4 = iVar.f15157a;
            newItem.setOnTouchListener(this.f2306d.get(i4));
            newItem.setOnClickListener(this.f2304b);
            int i5 = this.f2309g;
            if (i5 != 0 && i4 == i5) {
                this.f2310h = i3;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int min = Math.min(this.f2321s.size() - 1, this.f2310h);
        this.f2310h = min;
        this.f2321s.getItem(min).setChecked(true);
    }

    @Override // tencent.p457o.MenuView
    /* renamed from: b */
    public void mo6625b(MenuBuilder gVar) {
        this.f2321s = gVar;
    }

    /* renamed from: c */
    public ColorStateList m11746c(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        Context context = getContext();
        int i2 = typedValue.resourceId;
        ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
        ColorStateList colorStateList = context.getColorStateList(i2);
        if (!getContext().getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i3 = typedValue.data;
        int defaultColor = colorStateList.getDefaultColor();
        int[] iArr = f2302u;
        return new ColorStateList(new int[][]{iArr, f2301t, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateList.getColorForState(iArr, defaultColor), i3, defaultColor});
    }

    /* renamed from: d */
    public abstract NavigationBarItemView mo11740d(Context context);

    /* renamed from: e */
    public boolean m11745e(int i, int i2) {
        if (i == -1) {
            if (i2 > 3) {
                return true;
            }
        } else if (i == 0) {
            return true;
        }
        return false;
    }

    public SparseArray<BadgeDrawable> getBadgeDrawables() {
        return this.f2319q;
    }

    public ColorStateList getIconTintList() {
        return this.f2311i;
    }

    public Drawable getItemBackground() {
        NavigationBarItemView[] navigationBarItemViewArr = this.f2308f;
        if (navigationBarItemViewArr == null || navigationBarItemViewArr.length <= 0) {
            return this.f2317o;
        }
        return navigationBarItemViewArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f2318p;
    }

    public int getItemIconSize() {
        return this.f2312j;
    }

    public int getItemTextAppearanceActive() {
        return this.f2316n;
    }

    public int getItemTextAppearanceInactive() {
        return this.f2315m;
    }

    public ColorStateList getItemTextColor() {
        return this.f2313k;
    }

    public int getLabelVisibilityMode() {
        return this.f2307e;
    }

    public MenuBuilder getMenu() {
        return this.f2321s;
    }

    public int getSelectedItemId() {
        return this.f2309g;
    }

    public int getSelectedItemPosition() {
        return this.f2310h;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) AccessibilityNodeInfoCompat.C4258b.m5036a(1, this.f2321s.m6666l().size(), false, 1).f16872a);
    }

    public void setBadgeDrawables(SparseArray<BadgeDrawable> sparseArray) {
        this.f2319q = sparseArray;
        NavigationBarItemView[] navigationBarItemViewArr = this.f2308f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setBadge(sparseArray.get(navigationBarItemView.getId()));
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f2311i = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f2308f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f2317o = drawable;
        NavigationBarItemView[] navigationBarItemViewArr = this.f2308f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i) {
        this.f2318p = i;
        NavigationBarItemView[] navigationBarItemViewArr = this.f2308f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemBackground(i);
            }
        }
    }

    public void setItemIconSize(int i) {
        this.f2312j = i;
        NavigationBarItemView[] navigationBarItemViewArr = this.f2308f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setIconSize(i);
            }
        }
    }

    public void setItemTextAppearanceActive(int i) {
        this.f2316n = i;
        NavigationBarItemView[] navigationBarItemViewArr = this.f2308f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceActive(i);
                ColorStateList colorStateList = this.f2313k;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i) {
        this.f2315m = i;
        NavigationBarItemView[] navigationBarItemViewArr = this.f2308f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceInactive(i);
                ColorStateList colorStateList = this.f2313k;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f2313k = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f2308f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i) {
        this.f2307e = i;
    }

    public void setPresenter(NavigationBarPresenter bVar) {
        this.f2320r = bVar;
    }
}
