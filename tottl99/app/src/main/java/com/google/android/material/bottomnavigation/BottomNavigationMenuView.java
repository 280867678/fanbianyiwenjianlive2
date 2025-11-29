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
import androidx.appcompat.view.menu.AbstractC0133n;
import androidx.appcompat.view.menu.C0116g;
import androidx.appcompat.view.menu.C0120i;
import com.google.android.material.internal.C4856l;
import java.util.HashSet;
import p006b.p007a.C0845a;
import p006b.p007a.p008k.p009a.C0855a;
import p006b.p028g.p037k.AbstractC1060e;
import p006b.p028g.p037k.C1062g;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.C1098c;
import p006b.p050m.p051a.p052a.C1208b;
import p006b.p058q.C1253b;
import p006b.p058q.C1306o;
import p006b.p058q.C1310q;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.p169n.C2553a;

/* loaded from: classes.dex */
public class BottomNavigationMenuView extends ViewGroup implements AbstractC0133n {

    /* renamed from: a */
    private static final int[] f18143a = {16842912};

    /* renamed from: b */
    private static final int[] f18144b = {-16842910};

    /* renamed from: A */
    private C4683b f18145A;

    /* renamed from: B */
    private C0116g f18146B;

    /* renamed from: c */
    private final C1310q f18147c;

    /* renamed from: d */
    private final int f18148d;

    /* renamed from: e */
    private final int f18149e;

    /* renamed from: f */
    private final int f18150f;

    /* renamed from: g */
    private final int f18151g;

    /* renamed from: h */
    private final int f18152h;

    /* renamed from: i */
    private final View.OnClickListener f18153i;

    /* renamed from: j */
    private final AbstractC1060e<BottomNavigationItemView> f18154j;

    /* renamed from: k */
    private final SparseArray<View.OnTouchListener> f18155k;

    /* renamed from: l */
    private boolean f18156l;

    /* renamed from: m */
    private int f18157m;

    /* renamed from: n */
    private BottomNavigationItemView[] f18158n;

    /* renamed from: o */
    private int f18159o;

    /* renamed from: p */
    private int f18160p;

    /* renamed from: q */
    private ColorStateList f18161q;

    /* renamed from: r */
    private int f18162r;

    /* renamed from: s */
    private ColorStateList f18163s;

    /* renamed from: t */
    private final ColorStateList f18164t;

    /* renamed from: u */
    private int f18165u;

    /* renamed from: v */
    private int f18166v;

    /* renamed from: w */
    private Drawable f18167w;

    /* renamed from: x */
    private int f18168x;

    /* renamed from: y */
    private int[] f18169y;

    /* renamed from: z */
    private SparseArray<C2553a> f18170z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationMenuView$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4675a implements View.OnClickListener {
        View$OnClickListenerC4675a() {
            BottomNavigationMenuView.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C0120i itemData = ((BottomNavigationItemView) view).getItemData();
            if (!BottomNavigationMenuView.this.f18146B.mo617O(itemData, BottomNavigationMenuView.this.f18145A, 0)) {
                itemData.setChecked(true);
            }
        }
    }

    public BottomNavigationMenuView(Context context) {
        this(context, null);
    }

    public BottomNavigationMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18154j = new C1062g(5);
        this.f18155k = new SparseArray<>(5);
        this.f18159o = 0;
        this.f18160p = 0;
        this.f18170z = new SparseArray<>(5);
        Resources resources = getResources();
        this.f18148d = resources.getDimensionPixelSize(C2533d.f10967f);
        this.f18149e = resources.getDimensionPixelSize(C2533d.f10969g);
        this.f18150f = resources.getDimensionPixelSize(C2533d.f10959b);
        this.f18151g = resources.getDimensionPixelSize(C2533d.f10961c);
        this.f18152h = resources.getDimensionPixelSize(C2533d.f10963d);
        this.f18164t = mo16377e(16842808);
        C1253b c1253b = new C1253b();
        this.f18147c = c1253b;
        c1253b.mo6503r0(0);
        c1253b.mo6459Z(115L);
        c1253b.mo6463b0(new C1208b());
        c1253b.mo6496j0(new C4856l());
        this.f18153i = new View$OnClickListenerC4675a();
        this.f18169y = new int[5];
        C1132w.m6341y0(this, 1);
    }

    /* renamed from: g */
    private boolean m20608g(int i, int i2) {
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
        BottomNavigationItemView mo5915b = this.f18154j.mo5915b();
        return mo5915b == null ? new BottomNavigationItemView(getContext()) : mo5915b;
    }

    /* renamed from: h */
    private boolean m20609h(int i) {
        return i != -1;
    }

    /* renamed from: i */
    private void m20610i() {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.f18146B.size(); i++) {
            hashSet.add(Integer.valueOf(this.f18146B.getItem(i).getItemId()));
        }
        for (int i2 = 0; i2 < this.f18170z.size(); i2++) {
            int keyAt = this.f18170z.keyAt(i2);
            if (!hashSet.contains(Integer.valueOf(keyAt))) {
                this.f18170z.delete(keyAt);
            }
        }
    }

    private void setBadgeIfNeeded(BottomNavigationItemView bottomNavigationItemView) {
        C2553a c2553a;
        int id = bottomNavigationItemView.getId();
        if (m20609h(id) && (c2553a = this.f18170z.get(id)) != null) {
            bottomNavigationItemView.setBadge(c2553a);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0133n
    /* renamed from: b */
    public void mo463b(C0116g c0116g) {
        this.f18146B = c0116g;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: d */
    public void mo16376d() {
        removeAllViews();
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18158n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                if (bottomNavigationItemView != null) {
                    this.f18154j.mo5914a(bottomNavigationItemView);
                    bottomNavigationItemView.mo16356h();
                }
            }
        }
        if (this.f18146B.size() == 0) {
            this.f18159o = 0;
            this.f18160p = 0;
            this.f18158n = null;
            return;
        }
        m20610i();
        this.f18158n = new BottomNavigationItemView[this.f18146B.size()];
        boolean m20608g = m20608g(this.f18157m, this.f18146B.mo609G().size());
        for (int i = 0; i < this.f18146B.size(); i++) {
            this.f18145A.mo16448n(true);
            this.f18146B.getItem(i).setCheckable(true);
            this.f18145A.mo16448n(false);
            BottomNavigationItemView newItem = getNewItem();
            this.f18158n[i] = newItem;
            newItem.setIconTintList(this.f18161q);
            newItem.setIconSize(this.f18162r);
            newItem.setTextColor(this.f18164t);
            newItem.setTextAppearanceInactive(this.f18165u);
            newItem.setTextAppearanceActive(this.f18166v);
            newItem.setTextColor(this.f18163s);
            Drawable drawable = this.f18167w;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f18168x);
            }
            newItem.setShifting(m20608g);
            newItem.setLabelVisibilityMode(this.f18157m);
            C0120i c0120i = (C0120i) this.f18146B.getItem(i);
            newItem.mo443e(c0120i, 0);
            newItem.setItemPosition(i);
            int itemId = c0120i.getItemId();
            newItem.setOnTouchListener(this.f18155k.get(itemId));
            newItem.setOnClickListener(this.f18153i);
            int i2 = this.f18159o;
            if (i2 != 0 && itemId == i2) {
                this.f18160p = i;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int min = Math.min(this.f18146B.size() - 1, this.f18160p);
        this.f18160p = min;
        this.f18146B.getItem(min).setChecked(true);
    }

    /* renamed from: e */
    public ColorStateList mo16377e(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList m4859c = C0855a.m4859c(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(C0845a.f4249y, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = m4859c.getDefaultColor();
        int[] iArr = f18144b;
        return new ColorStateList(new int[][]{iArr, f18143a, ViewGroup.EMPTY_STATE_SET}, new int[]{m4859c.getColorForState(iArr, defaultColor), i2, defaultColor});
    }

    /* renamed from: f */
    public boolean mo16378f() {
        return this.f18156l;
    }

    public SparseArray<C2553a> getBadgeDrawables() {
        return this.f18170z;
    }

    public ColorStateList getIconTintList() {
        return this.f18161q;
    }

    public Drawable getItemBackground() {
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18158n;
        return (bottomNavigationItemViewArr == null || bottomNavigationItemViewArr.length <= 0) ? this.f18167w : bottomNavigationItemViewArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f18168x;
    }

    public int getItemIconSize() {
        return this.f18162r;
    }

    public int getItemTextAppearanceActive() {
        return this.f18166v;
    }

    public int getItemTextAppearanceInactive() {
        return this.f18165u;
    }

    public ColorStateList getItemTextColor() {
        return this.f18163s;
    }

    public int getLabelVisibilityMode() {
        return this.f18157m;
    }

    public int getSelectedItemId() {
        return this.f18159o;
    }

    public int getWindowAnimations() {
        return 0;
    }

    /* renamed from: j */
    public void mo16390j(int i) {
        int size = this.f18146B.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = this.f18146B.getItem(i2);
            if (i == item.getItemId()) {
                this.f18159o = i;
                this.f18160p = i2;
                item.setChecked(true);
                return;
            }
        }
    }

    /* renamed from: k */
    public void mo16391k() {
        C0116g c0116g = this.f18146B;
        if (c0116g == null || this.f18158n == null) {
            return;
        }
        int size = c0116g.size();
        if (size != this.f18158n.length) {
            mo16376d();
            return;
        }
        int i = this.f18159o;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = this.f18146B.getItem(i2);
            if (item.isChecked()) {
                this.f18159o = item.getItemId();
                this.f18160p = i2;
            }
        }
        if (i != this.f18159o) {
            C1306o.m7017b(this, this.f18147c);
        }
        boolean m20608g = m20608g(this.f18157m, this.f18146B.mo609G().size());
        for (int i3 = 0; i3 < size; i3++) {
            this.f18145A.mo16448n(true);
            this.f18158n[i3].setLabelVisibilityMode(this.f18157m);
            this.f18158n[i3].setShifting(m20608g);
            this.f18158n[i3].mo443e((C0120i) this.f18146B.getItem(i3), 0);
            this.f18145A.mo16448n(false);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C1098c.m6090H0(accessibilityNodeInfo).mo6021e0(C1098c.C1100b.m6180b(1, this.f18146B.mo609G().size(), false, 1));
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
                if (C1132w.m6249B(this) == 1) {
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
        int size2 = this.f18146B.mo609G().size();
        int childCount = getChildCount();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f18152h, 1073741824);
        if (!m20608g(this.f18157m, size2) || !this.f18156l) {
            int min = Math.min(size / (size2 == 0 ? 1 : size2), this.f18150f);
            int i3 = size - (size2 * min);
            for (int i4 = 0; i4 < childCount; i4++) {
                if (getChildAt(i4).getVisibility() != 8) {
                    int[] iArr = this.f18169y;
                    iArr[i4] = min;
                    if (i3 > 0) {
                        iArr[i4] = iArr[i4] + 1;
                        i3--;
                    }
                } else {
                    this.f18169y[i4] = 0;
                }
            }
        } else {
            View childAt = getChildAt(this.f18160p);
            int i5 = this.f18151g;
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.f18150f, Integer.MIN_VALUE), makeMeasureSpec);
                i5 = Math.max(i5, childAt.getMeasuredWidth());
            }
            int i6 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int min2 = Math.min(size - (this.f18149e * i6), Math.min(i5, this.f18150f));
            int i7 = size - min2;
            int min3 = Math.min(i7 / (i6 == 0 ? 1 : i6), this.f18148d);
            int i8 = i7 - (i6 * min3);
            int i9 = 0;
            while (i9 < childCount) {
                if (getChildAt(i9).getVisibility() != 8) {
                    int[] iArr2 = this.f18169y;
                    iArr2[i9] = i9 == this.f18160p ? min2 : min3;
                    if (i8 > 0) {
                        iArr2[i9] = iArr2[i9] + 1;
                        i8--;
                    }
                } else {
                    this.f18169y[i9] = 0;
                }
                i9++;
            }
        }
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = getChildAt(i11);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(this.f18169y[i11], 1073741824), makeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                i10 += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(i10, View.MeasureSpec.makeMeasureSpec(i10, 1073741824), 0), View.resolveSizeAndState(this.f18152h, makeMeasureSpec, 0));
    }

    public void setBadgeDrawables(SparseArray<C2553a> sparseArray) {
        this.f18170z = sparseArray;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18158n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setBadge(sparseArray.get(bottomNavigationItemView.getId()));
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f18161q = colorStateList;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18158n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f18167w = drawable;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18158n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i) {
        this.f18168x = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18158n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setItemBackground(i);
            }
        }
    }

    /* renamed from: setItemHorizontalTranslationEnabled */
    public void m32973x8985bbc9(boolean z) {
        this.f18156l = z;
    }

    public void setItemIconSize(int i) {
        this.f18162r = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18158n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setIconSize(i);
            }
        }
    }

    public void setItemTextAppearanceActive(int i) {
        this.f18166v = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18158n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextAppearanceActive(i);
                ColorStateList colorStateList = this.f18163s;
                if (colorStateList != null) {
                    bottomNavigationItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i) {
        this.f18165u = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18158n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextAppearanceInactive(i);
                ColorStateList colorStateList = this.f18163s;
                if (colorStateList != null) {
                    bottomNavigationItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f18163s = colorStateList;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18158n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i) {
        this.f18157m = i;
    }

    public void setPresenter(C4683b c4683b) {
        this.f18145A = c4683b;
    }
}
