package com.google.android.material.chip;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import com.google.android.material.internal.FlowLayout;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p342k8.ThemeEnforcement;
import tencent.p458o0.ViewCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p651u7.C5582a;
import tencent.p745x8.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class ChipGroup extends FlowLayout {

    /* renamed from: e */
    public int f2171e;

    /* renamed from: f */
    public int f2172f;

    /* renamed from: g */
    public boolean f2173g;

    /* renamed from: h */
    public boolean f2174h;

    /* renamed from: i */
    public AbstractC0382d f2175i;

    /* renamed from: j */
    public final C0380b f2176j;

    /* renamed from: k */
    public ViewGroup$OnHierarchyChangeListenerC0383e f2177k;

    /* renamed from: l */
    public int f2178l;

    /* renamed from: m */
    public boolean f2179m;

    /* renamed from: com.google.android.material.chip.ChipGroup$b */
    /* loaded from: classes.dex */
    public class C0380b implements CompoundButton.OnCheckedChangeListener {
        public C0380b(C0379a aVar) {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            ChipGroup chipGroup = ChipGroup.this;
            if (!chipGroup.f2179m) {
                if (chipGroup.getCheckedChipIds().isEmpty()) {
                    ChipGroup chipGroup2 = ChipGroup.this;
                    if (chipGroup2.f2174h) {
                        chipGroup2.m11790d(compoundButton.getId(), true);
                        ChipGroup chipGroup3 = ChipGroup.this;
                        chipGroup3.f2178l = compoundButton.getId();
                        AbstractC0382d dVar = chipGroup3.f2175i;
                        return;
                    }
                }
                int id = compoundButton.getId();
                if (z) {
                    ChipGroup chipGroup4 = ChipGroup.this;
                    int i = chipGroup4.f2178l;
                    if (!(i == -1 || i == id || !chipGroup4.f2173g)) {
                        chipGroup4.m11790d(i, false);
                    }
                    ChipGroup.this.setCheckedId(id);
                    return;
                }
                ChipGroup chipGroup5 = ChipGroup.this;
                if (chipGroup5.f2178l == id) {
                    chipGroup5.setCheckedId(-1);
                }
            }
        }
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$c */
    /* loaded from: classes.dex */
    public static class C0381c extends ViewGroup.MarginLayoutParams {
        public C0381c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0381c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C0381c(int i, int i2) {
            super(i, i2);
        }
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$d */
    /* loaded from: classes.dex */
    public interface AbstractC0382d {
        /* renamed from: a */
        void m11789a(ChipGroup chipGroup, int i);
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$e */
    /* loaded from: classes.dex */
    public class ViewGroup$OnHierarchyChangeListenerC0383e implements ViewGroup.OnHierarchyChangeListener {

        /* renamed from: a */
        public ViewGroup.OnHierarchyChangeListener f2180a;

        public ViewGroup$OnHierarchyChangeListenerC0383e(C0379a aVar) {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (view == ChipGroup.this && (view2 instanceof Chip)) {
                if (view2.getId() == -1) {
                    AtomicInteger atomicInteger = ViewCompat.f15283a;
                    view2.setId(View.generateViewId());
                }
                Chip chip = (Chip) view2;
                if (chip.isChecked()) {
                    ((ChipGroup) view).m11791c(chip.getId());
                }
                chip.setOnCheckedChangeListenerInternal(ChipGroup.this.f2176j);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f2180a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            if (view == ChipGroup.this && (view2 instanceof Chip)) {
                ((Chip) view2).setOnCheckedChangeListenerInternal(null);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f2180a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public ChipGroup(Context context) {
        this(context, null);
    }

    private int getChipCount() {
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof Chip) {
                i++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckedId(int i) {
        this.f2178l = i;
        AbstractC0382d dVar = this.f2175i;
        if (dVar != null && this.f2173g) {
            dVar.m11789a(this, i);
        }
    }

    @Override // com.google.android.material.internal.FlowLayout
    /* renamed from: a */
    public boolean mo11754a() {
        return this.f2259c;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof Chip) {
            Chip chip = (Chip) view;
            if (chip.isChecked()) {
                int i2 = this.f2178l;
                if (i2 != -1 && this.f2173g) {
                    m11790d(i2, false);
                }
                setCheckedId(chip.getId());
            }
        }
        super.addView(view, i, layoutParams);
    }

    /* renamed from: c */
    public void m11791c(int i) {
        int i2 = this.f2178l;
        if (i != i2) {
            if (i2 != -1 && this.f2173g) {
                m11790d(i2, false);
            }
            if (i != -1) {
                m11790d(i, true);
            }
            setCheckedId(i);
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C0381c);
    }

    /* renamed from: d */
    public final void m11790d(int i, boolean z) {
        View findViewById = findViewById(i);
        if (findViewById instanceof Chip) {
            this.f2179m = true;
            ((Chip) findViewById).setChecked(z);
            this.f2179m = false;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0381c(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0381c(getContext(), attributeSet);
    }

    public int getCheckedChipId() {
        if (this.f2173g) {
            return this.f2178l;
        }
        return -1;
    }

    public List<Integer> getCheckedChipIds() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof Chip) && ((Chip) childAt).isChecked()) {
                arrayList.add(Integer.valueOf(childAt.getId()));
                if (this.f2173g) {
                    return arrayList;
                }
            }
        }
        return arrayList;
    }

    public int getChipSpacingHorizontal() {
        return this.f2171e;
    }

    public int getChipSpacingVertical() {
        return this.f2172f;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i = this.f2178l;
        if (i != -1) {
            m11790d(i, true);
            setCheckedId(this.f2178l);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) AccessibilityNodeInfoCompat.C4258b.m5036a(getRowCount(), this.f2259c ? getChipCount() : -1, false, this.f2173g ? 1 : 2).f16872a);
    }

    public void setChipSpacing(int i) {
        setChipSpacingHorizontal(i);
        setChipSpacingVertical(i);
    }

    public void setChipSpacingHorizontal(int i) {
        if (this.f2171e != i) {
            this.f2171e = i;
            setItemSpacing(i);
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(int i) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i));
    }

    public void setChipSpacingResource(int i) {
        setChipSpacing(getResources().getDimensionPixelOffset(i));
    }

    public void setChipSpacingVertical(int i) {
        if (this.f2172f != i) {
            this.f2172f = i;
            setLineSpacing(i);
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(int i) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i));
    }

    @Deprecated
    public void setDividerDrawableHorizontal(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setDividerDrawableVertical(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int i) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    public void setOnCheckedChangeListener(AbstractC0382d dVar) {
        this.f2175i = dVar;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f2177k.f2180a = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z) {
        this.f2174h = z;
    }

    @Deprecated
    public void setShowDividerHorizontal(int i) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Override // com.google.android.material.internal.FlowLayout
    public void setSingleLine(boolean z) {
        super.setSingleLine(z);
    }

    public void setSingleSelection(boolean z) {
        if (this.f2173g != z) {
            this.f2173g = z;
            this.f2179m = true;
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (childAt instanceof Chip) {
                    ((Chip) childAt).setChecked(false);
                }
            }
            this.f2179m = false;
            setCheckedId(-1);
        }
    }

    public ChipGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.chipGroupStyle);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0381c(layoutParams);
    }

    public void setSingleLine(int i) {
        setSingleLine(getResources().getBoolean(i));
    }

    public ChipGroup(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, i, 2131755763), attributeSet, i);
        this.f2176j = new C0380b(null);
        this.f2177k = new ViewGroup$OnHierarchyChangeListenerC0383e(null);
        this.f2178l = -1;
        this.f2179m = false;
        TypedArray d = ThemeEnforcement.m7401d(getContext(), attributeSet, C5582a.f21248j, i, 2131755763, new int[0]);
        int dimensionPixelOffset = d.getDimensionPixelOffset(1, 0);
        setChipSpacingHorizontal(d.getDimensionPixelOffset(2, dimensionPixelOffset));
        setChipSpacingVertical(d.getDimensionPixelOffset(3, dimensionPixelOffset));
        setSingleLine(d.getBoolean(5, false));
        setSingleSelection(d.getBoolean(6, false));
        setSelectionRequired(d.getBoolean(4, false));
        int resourceId = d.getResourceId(0, -1);
        if (resourceId != -1) {
            this.f2178l = resourceId;
        }
        d.recycle();
        super.setOnHierarchyChangeListener(this.f2177k);
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        setImportantForAccessibility(1);
    }

    public void setSingleSelection(int i) {
        setSingleSelection(getResources().getBoolean(i));
    }
}
