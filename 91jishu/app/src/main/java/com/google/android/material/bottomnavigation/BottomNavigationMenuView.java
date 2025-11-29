package com.google.android.material.bottomnavigation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.view.menu.AbstractC0143n;
import androidx.appcompat.view.menu.C0126g;
import androidx.appcompat.view.menu.C0130i;
import com.google.android.material.internal.C4880l;
import java.util.HashSet;
import p006b.p007a.C0863a;
import p006b.p007a.p008k.p009a.C0873a;
import p006b.p028g.p037k.AbstractC1078e;
import p006b.p028g.p037k.C1080g;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.C1116c;
import p006b.p050m.p051a.p052a.C1226b;
import p006b.p058q.C1271b;
import p006b.p058q.C1324o;
import p006b.p058q.C1328q;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.p169n.C2571a;

/* loaded from: classes.dex */
public class BottomNavigationMenuView extends ViewGroup implements AbstractC0143n {

    /* renamed from: a */
    private static final int[] f18156a = {16842912};

    /* renamed from: b */
    private static final int[] f18157b = {-16842910};

    /* renamed from: A */
    private C4705b f18158A;

    /* renamed from: B */
    private C0126g f18159B;

    /* renamed from: c */
    private final C1328q f18160c;

    /* renamed from: d */
    private final int f18161d;

    /* renamed from: e */
    private final int f18162e;

    /* renamed from: f */
    private final int f18163f;

    /* renamed from: g */
    private final int f18164g;

    /* renamed from: h */
    private final int f18165h;

    /* renamed from: i */
    private final View.OnClickListener f18166i;

    /* renamed from: j */
    private final AbstractC1078e<BottomNavigationItemView> f18167j;

    /* renamed from: k */
    private final SparseArray<View.OnTouchListener> f18168k;

    /* renamed from: l */
    private boolean f18169l;

    /* renamed from: m */
    private int f18170m;

    /* renamed from: n */
    private BottomNavigationItemView[] f18171n;

    /* renamed from: o */
    private int f18172o;

    /* renamed from: p */
    private int f18173p;

    /* renamed from: q */
    private ColorStateList f18174q;

    /* renamed from: r */
    private int f18175r;

    /* renamed from: s */
    private ColorStateList f18176s;

    /* renamed from: t */
    private final ColorStateList f18177t;

    /* renamed from: u */
    private int f18178u;

    /* renamed from: v */
    private int f18179v;

    /* renamed from: w */
    private Drawable f18180w;

    /* renamed from: x */
    private int f18181x;

    /* renamed from: y */
    private int[] f18182y;

    /* renamed from: z */
    private SparseArray<C2571a> f18183z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationMenuView$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4697a implements View.OnClickListener {
        View$OnClickListenerC4697a() {
            BottomNavigationMenuView.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C0130i itemData = ((BottomNavigationItemView) view).getItemData();
            if (!BottomNavigationMenuView.this.f18159B.m26184O(itemData, BottomNavigationMenuView.this.f18158A, 0)) {
                itemData.setChecked(true);
            }
        }
    }

    public BottomNavigationMenuView(Context context) {
        this(context, null);
    }

    public BottomNavigationMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18167j = new C1080g(5);
        this.f18168k = new SparseArray<>(5);
        this.f18172o = 0;
        this.f18173p = 0;
        this.f18183z = new SparseArray<>(5);
        Resources resources = getResources();
        this.f18161d = resources.getDimensionPixelSize(C2551d.f10973f);
        this.f18162e = resources.getDimensionPixelSize(C2551d.f10975g);
        this.f18163f = resources.getDimensionPixelSize(C2551d.f10965b);
        this.f18164g = resources.getDimensionPixelSize(C2551d.f10967c);
        this.f18165h = resources.getDimensionPixelSize(C2551d.f10969d);
        this.f18177t = m10295e(16842808);
        C1271b c1271b = new C1271b();
        this.f18160c = c1271b;
        c1271b.m20965r0(0);
        c1271b.mo20987Z(115L);
        c1271b.mo20983b0(new C1226b());
        c1271b.m20975j0(new C4880l());
        this.f18166i = new View$OnClickListenerC4697a();
        this.f18182y = new int[5];
        C1150w.m21507y0(this, 1);
    }

    /* renamed from: g */
    private boolean m10293g(int i, int i2) {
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
        BottomNavigationItemView mo12927b = this.f18167j.mo12927b();
        return mo12927b == null ? new BottomNavigationItemView(getContext()) : mo12927b;
    }

    /* renamed from: h */
    private boolean m10292h(int i) {
        return i != -1;
    }

    /* renamed from: i */
    private void m10291i() {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.f18159B.size(); i++) {
            hashSet.add(Integer.valueOf(this.f18159B.getItem(i).getItemId()));
        }
        for (int i2 = 0; i2 < this.f18183z.size(); i2++) {
            int keyAt = this.f18183z.keyAt(i2);
            if (!hashSet.contains(Integer.valueOf(keyAt))) {
                this.f18183z.delete(keyAt);
            }
        }
    }

    private void setBadgeIfNeeded(BottomNavigationItemView bottomNavigationItemView) {
        C2571a c2571a;
        int id = bottomNavigationItemView.getId();
        if (m10292h(id) && (c2571a = this.f18183z.get(id)) != null) {
            bottomNavigationItemView.setBadge(c2571a);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n
    /* renamed from: b */
    public void mo9469b(C0126g c0126g) {
        this.f18159B = c0126g;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: d */
    public void m10296d() {
        removeAllViews();
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18171n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                if (bottomNavigationItemView != null) {
                    this.f18167j.mo12928a(bottomNavigationItemView);
                    bottomNavigationItemView.m10305h();
                }
            }
        }
        if (this.f18159B.size() == 0) {
            this.f18172o = 0;
            this.f18173p = 0;
            this.f18171n = null;
            return;
        }
        m10291i();
        this.f18171n = new BottomNavigationItemView[this.f18159B.size()];
        boolean m10293g = m10293g(this.f18170m, this.f18159B.m26188G().size());
        for (int i = 0; i < this.f18159B.size(); i++) {
            this.f18158A.m10268n(true);
            this.f18159B.getItem(i).setCheckable(true);
            this.f18158A.m10268n(false);
            BottomNavigationItemView newItem = getNewItem();
            this.f18171n[i] = newItem;
            newItem.setIconTintList(this.f18174q);
            newItem.setIconSize(this.f18175r);
            newItem.setTextColor(this.f18177t);
            newItem.setTextAppearanceInactive(this.f18178u);
            newItem.setTextAppearanceActive(this.f18179v);
            newItem.setTextColor(this.f18176s);
            Drawable drawable = this.f18180w;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f18181x);
            }
            newItem.setShifting(m10293g);
            newItem.setLabelVisibilityMode(this.f18170m);
            C0130i c0130i = (C0130i) this.f18159B.getItem(i);
            newItem.mo9470e(c0130i, 0);
            newItem.setItemPosition(i);
            int itemId = c0130i.getItemId();
            newItem.setOnTouchListener(this.f18168k.get(itemId));
            newItem.setOnClickListener(this.f18166i);
            int i2 = this.f18172o;
            if (i2 != 0 && itemId == i2) {
                this.f18173p = i;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int min = Math.min(this.f18159B.size() - 1, this.f18173p);
        this.f18173p = min;
        this.f18159B.getItem(min).setChecked(true);
    }

    /* renamed from: e */
    public ColorStateList m10295e(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList m22741c = C0873a.m22741c(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(C0863a.f4255y, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = m22741c.getDefaultColor();
        int[] iArr = f18157b;
        return new ColorStateList(new int[][]{iArr, f18156a, ViewGroup.EMPTY_STATE_SET}, new int[]{m22741c.getColorForState(iArr, defaultColor), i2, defaultColor});
    }

    /* renamed from: f */
    public boolean m10294f() {
        return this.f18169l;
    }

    public SparseArray<C2571a> getBadgeDrawables() {
        return this.f18183z;
    }

    public ColorStateList getIconTintList() {
        return this.f18174q;
    }

    public Drawable getItemBackground() {
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18171n;
        return (bottomNavigationItemViewArr == null || bottomNavigationItemViewArr.length <= 0) ? this.f18180w : bottomNavigationItemViewArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f18181x;
    }

    public int getItemIconSize() {
        return this.f18175r;
    }

    public int getItemTextAppearanceActive() {
        return this.f18179v;
    }

    public int getItemTextAppearanceInactive() {
        return this.f18178u;
    }

    public ColorStateList getItemTextColor() {
        return this.f18176s;
    }

    public int getLabelVisibilityMode() {
        return this.f18170m;
    }

    public int getSelectedItemId() {
        return this.f18172o;
    }

    public int getWindowAnimations() {
        return 0;
    }

    /* renamed from: j */
    public void m10290j(int i) {
        int size = this.f18159B.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = this.f18159B.getItem(i2);
            if (i == item.getItemId()) {
                this.f18172o = i;
                this.f18173p = i2;
                item.setChecked(true);
                return;
            }
        }
    }

    /* renamed from: k */
    public void m10289k() {
        C0126g c0126g = this.f18159B;
        if (c0126g == null || this.f18171n == null) {
            return;
        }
        int size = c0126g.size();
        if (size != this.f18171n.length) {
            m10296d();
            return;
        }
        int i = this.f18172o;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = this.f18159B.getItem(i2);
            if (item.isChecked()) {
                this.f18172o = item.getItemId();
                this.f18173p = i2;
            }
        }
        if (i != this.f18172o) {
            C1324o.m20997b(this, this.f18160c);
        }
        boolean m10293g = m10293g(this.f18170m, this.f18159B.m26188G().size());
        for (int i3 = 0; i3 < size; i3++) {
            this.f18158A.m10268n(true);
            this.f18171n[i3].setLabelVisibilityMode(this.f18170m);
            this.f18171n[i3].setShifting(m10293g);
            this.f18171n[i3].mo9470e((C0130i) this.f18159B.getItem(i3), 0);
            this.f18158A.m10268n(false);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C1116c.m21739H0(accessibilityNodeInfo).m21711e0(C1116c.C1118b.m21663b(1, this.f18159B.m26188G().size(), false, 1));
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
                if (C1150w.m21599B(this) == 1) {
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
        int size2 = this.f18159B.m26188G().size();
        int childCount = getChildCount();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f18165h, 1073741824);
        if (!m10293g(this.f18170m, size2) || !this.f18169l) {
            int min = Math.min(size / (size2 == 0 ? 1 : size2), this.f18163f);
            int i3 = size - (size2 * min);
            for (int i4 = 0; i4 < childCount; i4++) {
                if (getChildAt(i4).getVisibility() != 8) {
                    int[] iArr = this.f18182y;
                    iArr[i4] = min;
                    if (i3 > 0) {
                        iArr[i4] = iArr[i4] + 1;
                        i3--;
                    }
                } else {
                    this.f18182y[i4] = 0;
                }
            }
        } else {
            View childAt = getChildAt(this.f18173p);
            int i5 = this.f18164g;
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.f18163f, Integer.MIN_VALUE), makeMeasureSpec);
                i5 = Math.max(i5, childAt.getMeasuredWidth());
            }
            int i6 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int min2 = Math.min(size - (this.f18162e * i6), Math.min(i5, this.f18163f));
            int i7 = size - min2;
            int min3 = Math.min(i7 / (i6 == 0 ? 1 : i6), this.f18161d);
            int i8 = i7 - (i6 * min3);
            int i9 = 0;
            while (i9 < childCount) {
                if (getChildAt(i9).getVisibility() != 8) {
                    int[] iArr2 = this.f18182y;
                    iArr2[i9] = i9 == this.f18173p ? min2 : min3;
                    if (i8 > 0) {
                        iArr2[i9] = iArr2[i9] + 1;
                        i8--;
                    }
                } else {
                    this.f18182y[i9] = 0;
                }
                i9++;
            }
        }
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = getChildAt(i11);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(this.f18182y[i11], 1073741824), makeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                i10 += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(i10, View.MeasureSpec.makeMeasureSpec(i10, 1073741824), 0), View.resolveSizeAndState(this.f18165h, makeMeasureSpec, 0));
    }

    public void setBadgeDrawables(SparseArray<C2571a> sparseArray) {
        this.f18183z = sparseArray;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18171n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setBadge(sparseArray.get(bottomNavigationItemView.getId()));
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f18174q = colorStateList;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18171n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f18180w = drawable;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18171n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i) {
        this.f18181x = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18171n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setItemBackground(i);
            }
        }
    }

    /* renamed from: setItemHorizontalTranslationEnabled */
    public void m10288x8985bbc9(boolean z) {
        this.f18169l = z;
    }

    public void setItemIconSize(int i) {
        this.f18175r = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18171n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setIconSize(i);
            }
        }
    }

    public void setItemTextAppearanceActive(int i) {
        this.f18179v = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18171n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextAppearanceActive(i);
                ColorStateList colorStateList = this.f18176s;
                if (colorStateList != null) {
                    bottomNavigationItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i) {
        this.f18178u = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18171n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextAppearanceInactive(i);
                ColorStateList colorStateList = this.f18176s;
                if (colorStateList != null) {
                    bottomNavigationItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f18176s = colorStateList;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18171n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i) {
        this.f18170m = i;
    }

    public void setPresenter(C4705b c4705b) {
        this.f18158A = c4705b;
    }
}
