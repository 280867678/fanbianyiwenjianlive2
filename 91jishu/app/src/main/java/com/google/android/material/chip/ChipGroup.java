package com.google.android.material.chip;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import com.google.android.material.internal.C4883n;
import com.google.android.material.internal.FlowLayout;
import com.google.android.material.theme.p325a.C5035a;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.C1116c;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;

/* loaded from: classes.dex */
public class ChipGroup extends FlowLayout {

    /* renamed from: e */
    private static final int f18392e = C2558k.f11174v;

    /* renamed from: f */
    private int f18393f;

    /* renamed from: g */
    private int f18394g;

    /* renamed from: h */
    private boolean f18395h;

    /* renamed from: i */
    private boolean f18396i;

    /* renamed from: j */
    private AbstractC4744d f18397j;

    /* renamed from: k */
    private final C4742b f18398k;

    /* renamed from: l */
    private ViewGroup$OnHierarchyChangeListenerC4745e f18399l;

    /* renamed from: m */
    private int f18400m;

    /* renamed from: n */
    private boolean f18401n;

    /* renamed from: com.google.android.material.chip.ChipGroup$b */
    /* loaded from: classes.dex */
    private class C4742b implements CompoundButton.OnCheckedChangeListener {
        private C4742b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (ChipGroup.this.f18401n) {
                return;
            }
            if (ChipGroup.this.getCheckedChipIds().isEmpty() && ChipGroup.this.f18396i) {
                ChipGroup.this.m9988r(compoundButton.getId(), true);
                ChipGroup.this.m9989q(compoundButton.getId(), false);
                return;
            }
            int id = compoundButton.getId();
            if (!z) {
                if (ChipGroup.this.f18400m != id) {
                    return;
                }
                ChipGroup.this.setCheckedId(-1);
                return;
            }
            if (ChipGroup.this.f18400m != -1 && ChipGroup.this.f18400m != id && ChipGroup.this.f18395h) {
                ChipGroup chipGroup = ChipGroup.this;
                chipGroup.m9988r(chipGroup.f18400m, false);
            }
            ChipGroup.this.setCheckedId(id);
        }
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$c */
    /* loaded from: classes.dex */
    public static class C4743c extends ViewGroup.MarginLayoutParams {
        public C4743c(int i, int i2) {
            super(i, i2);
        }

        public C4743c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C4743c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$d */
    /* loaded from: classes.dex */
    public interface AbstractC4744d {
        /* renamed from: a */
        void m9986a(ChipGroup chipGroup, int i);
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$e */
    /* loaded from: classes.dex */
    private class ViewGroup$OnHierarchyChangeListenerC4745e implements ViewGroup.OnHierarchyChangeListener {

        /* renamed from: a */
        private ViewGroup.OnHierarchyChangeListener f18403a;

        private ViewGroup$OnHierarchyChangeListenerC4745e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (view == ChipGroup.this && (view2 instanceof Chip)) {
                if (view2.getId() == -1) {
                    view2.setId(C1150w.m21536k());
                }
                Chip chip = (Chip) view2;
                if (chip.isChecked()) {
                    ((ChipGroup) view).m9993m(chip.getId());
                }
                chip.m10011x7da65987(ChipGroup.this.f18398k);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f18403a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            if (view == ChipGroup.this && (view2 instanceof Chip)) {
                ((Chip) view2).m10011x7da65987(null);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f18403a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public ChipGroup(Context context) {
        this(context, null);
    }

    public ChipGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10903i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ChipGroup(Context context, AttributeSet attributeSet, int i) {
        super(C5035a.m8626c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f18392e;
        this.f18398k = new C4742b();
        this.f18399l = new ViewGroup$OnHierarchyChangeListenerC4745e();
        this.f18400m = -1;
        this.f18401n = false;
        TypedArray m9304h = C4883n.m9304h(getContext(), attributeSet, C2559l.f11710y1, i, i2, new int[0]);
        int dimensionPixelOffset = m9304h.getDimensionPixelOffset(C2559l.f11181A1, 0);
        setChipSpacingHorizontal(m9304h.getDimensionPixelOffset(C2559l.f11192B1, dimensionPixelOffset));
        setChipSpacingVertical(m9304h.getDimensionPixelOffset(C2559l.f11203C1, dimensionPixelOffset));
        setSingleLine(m9304h.getBoolean(C2559l.f11225E1, false));
        setSingleSelection(m9304h.getBoolean(C2559l.f11236F1, false));
        setSelectionRequired(m9304h.getBoolean(C2559l.f11214D1, false));
        int resourceId = m9304h.getResourceId(C2559l.f11721z1, -1);
        if (resourceId != -1) {
            this.f18400m = resourceId;
        }
        m9304h.recycle();
        super.setOnHierarchyChangeListener(this.f18399l);
        C1150w.m21507y0(this, 1);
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
    /* renamed from: q */
    public void m9989q(int i, boolean z) {
        this.f18400m = i;
        AbstractC4744d abstractC4744d = this.f18397j;
        if (abstractC4744d == null || !this.f18395h || !z) {
            return;
        }
        abstractC4744d.m9986a(this, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m9988r(int i, boolean z) {
        View findViewById = findViewById(i);
        if (findViewById instanceof Chip) {
            this.f18401n = true;
            ((Chip) findViewById).setChecked(z);
            this.f18401n = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckedId(int i) {
        m9989q(i, true);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof Chip) {
            Chip chip = (Chip) view;
            if (chip.isChecked()) {
                int i2 = this.f18400m;
                if (i2 != -1 && this.f18395h) {
                    m9988r(i2, false);
                }
                setCheckedId(chip.getId());
            }
        }
        super.addView(view, i, layoutParams);
    }

    @Override // com.google.android.material.internal.FlowLayout
    /* renamed from: c */
    public boolean mo9477c() {
        return super.mo9477c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C4743c);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C4743c(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C4743c(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C4743c(layoutParams);
    }

    public int getCheckedChipId() {
        if (this.f18395h) {
            return this.f18400m;
        }
        return -1;
    }

    public List<Integer> getCheckedChipIds() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof Chip) && ((Chip) childAt).isChecked()) {
                arrayList.add(Integer.valueOf(childAt.getId()));
                if (this.f18395h) {
                    return arrayList;
                }
            }
        }
        return arrayList;
    }

    public int getChipSpacingHorizontal() {
        return this.f18393f;
    }

    public int getChipSpacingVertical() {
        return this.f18394g;
    }

    /* renamed from: m */
    public void m9993m(int i) {
        int i2 = this.f18400m;
        if (i == i2) {
            return;
        }
        if (i2 != -1 && this.f18395h) {
            m9988r(i2, false);
        }
        if (i != -1) {
            m9988r(i, true);
        }
        setCheckedId(i);
    }

    /* renamed from: n */
    public void m9992n() {
        this.f18401n = true;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof Chip) {
                ((Chip) childAt).setChecked(false);
            }
        }
        this.f18401n = false;
        setCheckedId(-1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public int m9991o(View view) {
        if (!(view instanceof Chip)) {
            return -1;
        }
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof Chip) {
                if (((Chip) getChildAt(i2)) == view) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i = this.f18400m;
        if (i != -1) {
            m9988r(i, true);
            setCheckedId(this.f18400m);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C1116c.m21739H0(accessibilityNodeInfo).m21711e0(C1116c.C1118b.m21663b(getRowCount(), mo9477c() ? getChipCount() : -1, false, m9990p() ? 1 : 2));
    }

    /* renamed from: p */
    public boolean m9990p() {
        return this.f18395h;
    }

    public void setChipSpacing(int i) {
        setChipSpacingHorizontal(i);
        setChipSpacingVertical(i);
    }

    public void setChipSpacingHorizontal(int i) {
        if (this.f18393f != i) {
            this.f18393f = i;
            setItemSpacing(i);
            requestLayout();
        }
    }

    /* renamed from: setChipSpacingHorizontalResource */
    public void m9987xd3ea65c7(int i) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i));
    }

    public void setChipSpacingResource(int i) {
        setChipSpacing(getResources().getDimensionPixelOffset(i));
    }

    public void setChipSpacingVertical(int i) {
        if (this.f18394g != i) {
            this.f18394g = i;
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

    public void setOnCheckedChangeListener(AbstractC4744d abstractC4744d) {
        this.f18397j = abstractC4744d;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f18399l.f18403a = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z) {
        this.f18396i = z;
    }

    @Deprecated
    public void setShowDividerHorizontal(int i) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    public void setSingleLine(int i) {
        setSingleLine(getResources().getBoolean(i));
    }

    @Override // com.google.android.material.internal.FlowLayout
    public void setSingleLine(boolean z) {
        super.setSingleLine(z);
    }

    public void setSingleSelection(int i) {
        setSingleSelection(getResources().getBoolean(i));
    }

    public void setSingleSelection(boolean z) {
        if (this.f18395h != z) {
            this.f18395h = z;
            m9992n();
        }
    }
}
