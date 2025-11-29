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
import com.google.android.material.internal.C4953l;
import java.util.HashSet;
import p006b.p007a.C0871a;
import p006b.p007a.p008k.p009a.C0881a;
import p006b.p028g.p037k.AbstractC1086e;
import p006b.p028g.p037k.C1088g;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.C1124c;
import p006b.p050m.p051a.p052a.C1234b;
import p006b.p058q.C1279b;
import p006b.p058q.C1332o;
import p006b.p058q.C1336q;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.p171n.C2595a;

/* loaded from: classes.dex */
public class BottomNavigationMenuView extends ViewGroup implements AbstractC0143n {

    /* renamed from: a */
    private static final int[] f18329a = {16842912};

    /* renamed from: b */
    private static final int[] f18330b = {-16842910};

    /* renamed from: A */
    private C4778b f18331A;

    /* renamed from: B */
    private C0126g f18332B;

    /* renamed from: c */
    private final C1336q f18333c;

    /* renamed from: d */
    private final int f18334d;

    /* renamed from: e */
    private final int f18335e;

    /* renamed from: f */
    private final int f18336f;

    /* renamed from: g */
    private final int f18337g;

    /* renamed from: h */
    private final int f18338h;

    /* renamed from: i */
    private final View.OnClickListener f18339i;

    /* renamed from: j */
    private final AbstractC1086e<BottomNavigationItemView> f18340j;

    /* renamed from: k */
    private final SparseArray<View.OnTouchListener> f18341k;

    /* renamed from: l */
    private boolean f18342l;

    /* renamed from: m */
    private int f18343m;

    /* renamed from: n */
    private BottomNavigationItemView[] f18344n;

    /* renamed from: o */
    private int f18345o;

    /* renamed from: p */
    private int f18346p;

    /* renamed from: q */
    private ColorStateList f18347q;

    /* renamed from: r */
    private int f18348r;

    /* renamed from: s */
    private ColorStateList f18349s;

    /* renamed from: t */
    private final ColorStateList f18350t;

    /* renamed from: u */
    private int f18351u;

    /* renamed from: v */
    private int f18352v;

    /* renamed from: w */
    private Drawable f18353w;

    /* renamed from: x */
    private int f18354x;

    /* renamed from: y */
    private int[] f18355y;

    /* renamed from: z */
    private SparseArray<C2595a> f18356z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationMenuView$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4770a implements View.OnClickListener {
        View$OnClickListenerC4770a() {
            BottomNavigationMenuView.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C0130i itemData = ((BottomNavigationItemView) view).getItemData();
            if (!BottomNavigationMenuView.this.f18332B.m27219O(itemData, BottomNavigationMenuView.this.f18331A, 0)) {
                itemData.setChecked(true);
            }
        }
    }

    public BottomNavigationMenuView(Context context) {
        this(context, null);
    }

    public BottomNavigationMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18340j = new C1088g(5);
        this.f18341k = new SparseArray<>(5);
        this.f18345o = 0;
        this.f18346p = 0;
        this.f18356z = new SparseArray<>(5);
        Resources resources = getResources();
        this.f18334d = resources.getDimensionPixelSize(C2575d.f11001f);
        this.f18335e = resources.getDimensionPixelSize(C2575d.f11003g);
        this.f18336f = resources.getDimensionPixelSize(C2575d.f10993b);
        this.f18337g = resources.getDimensionPixelSize(C2575d.f10995c);
        this.f18338h = resources.getDimensionPixelSize(C2575d.f10997d);
        this.f18350t = m11205e(16842808);
        C1279b c1279b = new C1279b();
        this.f18333c = c1279b;
        c1279b.m22010r0(0);
        c1279b.mo22032Z(115L);
        c1279b.mo22028b0(new C1234b());
        c1279b.m22020j0(new C4953l());
        this.f18339i = new View$OnClickListenerC4770a();
        this.f18355y = new int[5];
        C1158w.m22552y0(this, 1);
    }

    /* renamed from: g */
    private boolean m11203g(int i, int i2) {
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
        BottomNavigationItemView mo13838b = this.f18340j.mo13838b();
        return mo13838b == null ? new BottomNavigationItemView(getContext()) : mo13838b;
    }

    /* renamed from: h */
    private boolean m11202h(int i) {
        return i != -1;
    }

    /* renamed from: i */
    private void m11201i() {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.f18332B.size(); i++) {
            hashSet.add(Integer.valueOf(this.f18332B.getItem(i).getItemId()));
        }
        for (int i2 = 0; i2 < this.f18356z.size(); i2++) {
            int keyAt = this.f18356z.keyAt(i2);
            if (!hashSet.contains(Integer.valueOf(keyAt))) {
                this.f18356z.delete(keyAt);
            }
        }
    }

    private void setBadgeIfNeeded(BottomNavigationItemView bottomNavigationItemView) {
        C2595a c2595a;
        int id = bottomNavigationItemView.getId();
        if (m11202h(id) && (c2595a = this.f18356z.get(id)) != null) {
            bottomNavigationItemView.setBadge(c2595a);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0143n
    /* renamed from: b */
    public void mo10379b(C0126g c0126g) {
        this.f18332B = c0126g;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: d */
    public void m11206d() {
        removeAllViews();
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18344n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                if (bottomNavigationItemView != null) {
                    this.f18340j.mo13839a(bottomNavigationItemView);
                    bottomNavigationItemView.m11215h();
                }
            }
        }
        if (this.f18332B.size() == 0) {
            this.f18345o = 0;
            this.f18346p = 0;
            this.f18344n = null;
            return;
        }
        m11201i();
        this.f18344n = new BottomNavigationItemView[this.f18332B.size()];
        boolean m11203g = m11203g(this.f18343m, this.f18332B.m27223G().size());
        for (int i = 0; i < this.f18332B.size(); i++) {
            this.f18331A.m11178n(true);
            this.f18332B.getItem(i).setCheckable(true);
            this.f18331A.m11178n(false);
            BottomNavigationItemView newItem = getNewItem();
            this.f18344n[i] = newItem;
            newItem.setIconTintList(this.f18347q);
            newItem.setIconSize(this.f18348r);
            newItem.setTextColor(this.f18350t);
            newItem.setTextAppearanceInactive(this.f18351u);
            newItem.setTextAppearanceActive(this.f18352v);
            newItem.setTextColor(this.f18349s);
            Drawable drawable = this.f18353w;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f18354x);
            }
            newItem.setShifting(m11203g);
            newItem.setLabelVisibilityMode(this.f18343m);
            C0130i c0130i = (C0130i) this.f18332B.getItem(i);
            newItem.mo10380e(c0130i, 0);
            newItem.setItemPosition(i);
            int itemId = c0130i.getItemId();
            newItem.setOnTouchListener(this.f18341k.get(itemId));
            newItem.setOnClickListener(this.f18339i);
            int i2 = this.f18345o;
            if (i2 != 0 && itemId == i2) {
                this.f18346p = i;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int min = Math.min(this.f18332B.size() - 1, this.f18346p);
        this.f18346p = min;
        this.f18332B.getItem(min).setChecked(true);
    }

    /* renamed from: e */
    public ColorStateList m11205e(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList m23786c = C0881a.m23786c(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(C0871a.f4240y, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = m23786c.getDefaultColor();
        int[] iArr = f18330b;
        return new ColorStateList(new int[][]{iArr, f18329a, ViewGroup.EMPTY_STATE_SET}, new int[]{m23786c.getColorForState(iArr, defaultColor), i2, defaultColor});
    }

    /* renamed from: f */
    public boolean m11204f() {
        return this.f18342l;
    }

    public SparseArray<C2595a> getBadgeDrawables() {
        return this.f18356z;
    }

    public ColorStateList getIconTintList() {
        return this.f18347q;
    }

    public Drawable getItemBackground() {
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18344n;
        return (bottomNavigationItemViewArr == null || bottomNavigationItemViewArr.length <= 0) ? this.f18353w : bottomNavigationItemViewArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f18354x;
    }

    public int getItemIconSize() {
        return this.f18348r;
    }

    public int getItemTextAppearanceActive() {
        return this.f18352v;
    }

    public int getItemTextAppearanceInactive() {
        return this.f18351u;
    }

    public ColorStateList getItemTextColor() {
        return this.f18349s;
    }

    public int getLabelVisibilityMode() {
        return this.f18343m;
    }

    public int getSelectedItemId() {
        return this.f18345o;
    }

    public int getWindowAnimations() {
        return 0;
    }

    /* renamed from: j */
    public void m11200j(int i) {
        int size = this.f18332B.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = this.f18332B.getItem(i2);
            if (i == item.getItemId()) {
                this.f18345o = i;
                this.f18346p = i2;
                item.setChecked(true);
                return;
            }
        }
    }

    /* renamed from: k */
    public void m11199k() {
        C0126g c0126g = this.f18332B;
        if (c0126g == null || this.f18344n == null) {
            return;
        }
        int size = c0126g.size();
        if (size != this.f18344n.length) {
            m11206d();
            return;
        }
        int i = this.f18345o;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = this.f18332B.getItem(i2);
            if (item.isChecked()) {
                this.f18345o = item.getItemId();
                this.f18346p = i2;
            }
        }
        if (i != this.f18345o) {
            C1332o.m22042b(this, this.f18333c);
        }
        boolean m11203g = m11203g(this.f18343m, this.f18332B.m27223G().size());
        for (int i3 = 0; i3 < size; i3++) {
            this.f18331A.m11178n(true);
            this.f18344n[i3].setLabelVisibilityMode(this.f18343m);
            this.f18344n[i3].setShifting(m11203g);
            this.f18344n[i3].mo10380e((C0130i) this.f18332B.getItem(i3), 0);
            this.f18331A.m11178n(false);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C1124c.m22784H0(accessibilityNodeInfo).m22756e0(C1124c.C1126b.m22708b(1, this.f18332B.m27223G().size(), false, 1));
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
                if (C1158w.m22644B(this) == 1) {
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
        int size2 = this.f18332B.m27223G().size();
        int childCount = getChildCount();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f18338h, 1073741824);
        if (!m11203g(this.f18343m, size2) || !this.f18342l) {
            int min = Math.min(size / (size2 == 0 ? 1 : size2), this.f18336f);
            int i3 = size - (size2 * min);
            for (int i4 = 0; i4 < childCount; i4++) {
                if (getChildAt(i4).getVisibility() != 8) {
                    int[] iArr = this.f18355y;
                    iArr[i4] = min;
                    if (i3 > 0) {
                        iArr[i4] = iArr[i4] + 1;
                        i3--;
                    }
                } else {
                    this.f18355y[i4] = 0;
                }
            }
        } else {
            View childAt = getChildAt(this.f18346p);
            int i5 = this.f18337g;
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.f18336f, Integer.MIN_VALUE), makeMeasureSpec);
                i5 = Math.max(i5, childAt.getMeasuredWidth());
            }
            int i6 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int min2 = Math.min(size - (this.f18335e * i6), Math.min(i5, this.f18336f));
            int i7 = size - min2;
            int min3 = Math.min(i7 / (i6 == 0 ? 1 : i6), this.f18334d);
            int i8 = i7 - (i6 * min3);
            int i9 = 0;
            while (i9 < childCount) {
                if (getChildAt(i9).getVisibility() != 8) {
                    int[] iArr2 = this.f18355y;
                    iArr2[i9] = i9 == this.f18346p ? min2 : min3;
                    if (i8 > 0) {
                        iArr2[i9] = iArr2[i9] + 1;
                        i8--;
                    }
                } else {
                    this.f18355y[i9] = 0;
                }
                i9++;
            }
        }
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = getChildAt(i11);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(this.f18355y[i11], 1073741824), makeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                i10 += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(i10, View.MeasureSpec.makeMeasureSpec(i10, 1073741824), 0), View.resolveSizeAndState(this.f18338h, makeMeasureSpec, 0));
    }

    public void setBadgeDrawables(SparseArray<C2595a> sparseArray) {
        this.f18356z = sparseArray;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18344n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setBadge(sparseArray.get(bottomNavigationItemView.getId()));
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f18347q = colorStateList;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18344n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f18353w = drawable;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18344n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i) {
        this.f18354x = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18344n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setItemBackground(i);
            }
        }
    }

    /* renamed from: setItemHorizontalTranslationEnabled */
    public void m11198x8985bbc9(boolean z) {
        this.f18342l = z;
    }

    public void setItemIconSize(int i) {
        this.f18348r = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18344n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setIconSize(i);
            }
        }
    }

    public void setItemTextAppearanceActive(int i) {
        this.f18352v = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18344n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextAppearanceActive(i);
                ColorStateList colorStateList = this.f18349s;
                if (colorStateList != null) {
                    bottomNavigationItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i) {
        this.f18351u = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18344n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextAppearanceInactive(i);
                ColorStateList colorStateList = this.f18349s;
                if (colorStateList != null) {
                    bottomNavigationItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f18349s = colorStateList;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f18344n;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i) {
        this.f18343m = i;
    }

    public void setPresenter(C4778b c4778b) {
        this.f18331A = c4778b;
    }
}
