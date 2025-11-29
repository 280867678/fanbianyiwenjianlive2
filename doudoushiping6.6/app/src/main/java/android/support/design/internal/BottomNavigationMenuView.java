package android.support.design.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.RestrictTo;
import android.support.design.C0318R;
import android.support.p019v4.util.Pools;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.animation.FastOutSlowInInterpolator;
import android.support.p022v7.view.menu.MenuBuilder;
import android.support.p022v7.view.menu.MenuItemImpl;
import android.support.p022v7.view.menu.MenuView;
import android.support.transition.AutoTransition;
import android.support.transition.C0612ae;
import android.support.transition.TransitionSet;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes3.dex */
public class BottomNavigationMenuView extends ViewGroup implements MenuView {

    /* renamed from: a */
    private static final long f978a = 115;

    /* renamed from: b */
    private final TransitionSet f979b;

    /* renamed from: c */
    private final int f980c;

    /* renamed from: d */
    private final int f981d;

    /* renamed from: e */
    private final int f982e;

    /* renamed from: f */
    private final int f983f;

    /* renamed from: g */
    private final View.OnClickListener f984g;

    /* renamed from: h */
    private final Pools.Pool<BottomNavigationItemView> f985h;

    /* renamed from: i */
    private boolean f986i;

    /* renamed from: j */
    private BottomNavigationItemView[] f987j;

    /* renamed from: k */
    private int f988k;

    /* renamed from: l */
    private int f989l;

    /* renamed from: m */
    private ColorStateList f990m;

    /* renamed from: n */
    private ColorStateList f991n;

    /* renamed from: o */
    private int f992o;

    /* renamed from: p */
    private int[] f993p;

    /* renamed from: q */
    private BottomNavigationPresenter f994q;

    /* renamed from: r */
    private MenuBuilder f995r;

    @Override // android.support.p022v7.view.menu.MenuView
    public int getWindowAnimations() {
        return 0;
    }

    public BottomNavigationMenuView(Context context) {
        this(context, null);
    }

    public BottomNavigationMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f985h = new Pools.SynchronizedPool(5);
        this.f986i = true;
        this.f988k = 0;
        this.f989l = 0;
        Resources resources = getResources();
        this.f980c = resources.getDimensionPixelSize(C0318R.dimen.design_bottom_navigation_item_max_width);
        this.f981d = resources.getDimensionPixelSize(C0318R.dimen.design_bottom_navigation_item_min_width);
        this.f982e = resources.getDimensionPixelSize(C0318R.dimen.design_bottom_navigation_active_item_max_width);
        this.f983f = resources.getDimensionPixelSize(C0318R.dimen.design_bottom_navigation_height);
        this.f979b = new AutoTransition();
        this.f979b.m70749a(0);
        this.f979b.mo70747a(f978a);
        this.f979b.mo70746a(new FastOutSlowInInterpolator());
        this.f979b.m70727b(new C0339a());
        this.f984g = new View.OnClickListener() { // from class: android.support.design.internal.BottomNavigationMenuView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MenuItemImpl itemData = ((BottomNavigationItemView) view).getItemData();
                if (!BottomNavigationMenuView.this.f995r.performItemAction(itemData, BottomNavigationMenuView.this.f994q, 0)) {
                    itemData.setChecked(true);
                }
            }
        };
        this.f993p = new int[5];
    }

    @Override // android.support.p022v7.view.menu.MenuView
    public void initialize(MenuBuilder menuBuilder) {
        this.f995r = menuBuilder;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int childCount = getChildCount();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f983f, 1073741824);
        if (this.f986i) {
            int i3 = childCount - 1;
            int min = Math.min(size - (this.f981d * i3), this.f982e);
            int i4 = size - min;
            int min2 = Math.min(i4 / i3, this.f980c);
            int i5 = i4 - (i3 * min2);
            int i6 = 0;
            while (i6 < childCount) {
                this.f993p[i6] = i6 == this.f989l ? min : min2;
                if (i5 > 0) {
                    int[] iArr = this.f993p;
                    iArr[i6] = iArr[i6] + 1;
                    i5--;
                }
                i6++;
            }
        } else {
            int min3 = Math.min(size / (childCount == 0 ? 1 : childCount), this.f982e);
            int i7 = size - (min3 * childCount);
            for (int i8 = 0; i8 < childCount; i8++) {
                int[] iArr2 = this.f993p;
                iArr2[i8] = min3;
                if (i7 > 0) {
                    iArr2[i8] = iArr2[i8] + 1;
                    i7--;
                }
            }
        }
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.f993p[i10], 1073741824), makeMeasureSpec);
                childAt.getLayoutParams().width = childAt.getMeasuredWidth();
                i9 += childAt.getMeasuredWidth();
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(i9, View.MeasureSpec.makeMeasureSpec(i9, 1073741824), 0), View.resolveSizeAndState(this.f983f, makeMeasureSpec, 0));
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
                if (ViewCompat.getLayoutDirection(this) == 1) {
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
        this.f990m = colorStateList;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f987j;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setIconTintList(colorStateList);
            }
        }
    }

    @AbstractC0209ag
    public ColorStateList getIconTintList() {
        return this.f990m;
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f991n = colorStateList;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f987j;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextColor(colorStateList);
            }
        }
    }

    public ColorStateList getItemTextColor() {
        return this.f991n;
    }

    public void setItemBackgroundRes(int i) {
        this.f992o = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f987j;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setItemBackground(i);
            }
        }
    }

    public int getItemBackgroundRes() {
        return this.f992o;
    }

    public void setPresenter(BottomNavigationPresenter bottomNavigationPresenter) {
        this.f994q = bottomNavigationPresenter;
    }

    /* renamed from: a */
    public void m71679a() {
        removeAllViews();
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f987j;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                this.f985h.release(bottomNavigationItemView);
            }
        }
        if (this.f995r.size() == 0) {
            this.f988k = 0;
            this.f989l = 0;
            this.f987j = null;
            return;
        }
        this.f987j = new BottomNavigationItemView[this.f995r.size()];
        this.f986i = this.f995r.size() > 3;
        for (int i = 0; i < this.f995r.size(); i++) {
            this.f994q.m71672a(true);
            this.f995r.getItem(i).setCheckable(true);
            this.f994q.m71672a(false);
            BottomNavigationItemView newItem = getNewItem();
            this.f987j[i] = newItem;
            newItem.setIconTintList(this.f990m);
            newItem.setTextColor(this.f991n);
            newItem.setItemBackground(this.f992o);
            newItem.setShiftingMode(this.f986i);
            newItem.initialize((MenuItemImpl) this.f995r.getItem(i), 0);
            newItem.setItemPosition(i);
            newItem.setOnClickListener(this.f984g);
            addView(newItem);
        }
        this.f989l = Math.min(this.f995r.size() - 1, this.f989l);
        this.f995r.getItem(this.f989l).setChecked(true);
    }

    /* renamed from: b */
    public void m71676b() {
        int size = this.f995r.size();
        if (size != this.f987j.length) {
            m71679a();
            return;
        }
        int i = this.f988k;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = this.f995r.getItem(i2);
            if (item.isChecked()) {
                this.f988k = item.getItemId();
                this.f989l = i2;
            }
        }
        if (i != this.f988k) {
            C0612ae.m70641a(this, this.f979b);
        }
        for (int i3 = 0; i3 < size; i3++) {
            this.f994q.m71672a(true);
            this.f987j[i3].initialize((MenuItemImpl) this.f995r.getItem(i3), 0);
            this.f994q.m71672a(false);
        }
    }

    private BottomNavigationItemView getNewItem() {
        BottomNavigationItemView acquire = this.f985h.acquire();
        return acquire == null ? new BottomNavigationItemView(getContext()) : acquire;
    }

    public int getSelectedItemId() {
        return this.f988k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m71678a(int i) {
        int size = this.f995r.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = this.f995r.getItem(i2);
            if (i == item.getItemId()) {
                this.f988k = i;
                this.f989l = i2;
                item.setChecked(true);
                return;
            }
        }
    }
}
