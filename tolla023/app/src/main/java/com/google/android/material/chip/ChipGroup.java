package com.google.android.material.chip;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import com.google.android.material.internal.C4956n;
import com.google.android.material.internal.FlowLayout;
import com.google.android.material.theme.p330a.C5108a;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.C1124c;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;

/* loaded from: classes.dex */
public class ChipGroup extends FlowLayout {

    /* renamed from: e */
    private static final int f18565e = C2582k.f11202v;

    /* renamed from: f */
    private int f18566f;

    /* renamed from: g */
    private int f18567g;

    /* renamed from: h */
    private boolean f18568h;

    /* renamed from: i */
    private boolean f18569i;

    /* renamed from: j */
    private AbstractC4817d f18570j;

    /* renamed from: k */
    private final C4815b f18571k;

    /* renamed from: l */
    private ViewGroup$OnHierarchyChangeListenerC4818e f18572l;

    /* renamed from: m */
    private int f18573m;

    /* renamed from: n */
    private boolean f18574n;

    /* renamed from: com.google.android.material.chip.ChipGroup$b */
    /* loaded from: classes.dex */
    private class C4815b implements CompoundButton.OnCheckedChangeListener {
        private C4815b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (ChipGroup.this.f18574n) {
                return;
            }
            if (ChipGroup.this.getCheckedChipIds().isEmpty() && ChipGroup.this.f18569i) {
                ChipGroup.this.m10898r(compoundButton.getId(), true);
                ChipGroup.this.m10899q(compoundButton.getId(), false);
                return;
            }
            int id = compoundButton.getId();
            if (!z) {
                if (ChipGroup.this.f18573m != id) {
                    return;
                }
                ChipGroup.this.setCheckedId(-1);
                return;
            }
            if (ChipGroup.this.f18573m != -1 && ChipGroup.this.f18573m != id && ChipGroup.this.f18568h) {
                ChipGroup chipGroup = ChipGroup.this;
                chipGroup.m10898r(chipGroup.f18573m, false);
            }
            ChipGroup.this.setCheckedId(id);
        }
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$c */
    /* loaded from: classes.dex */
    public static class C4816c extends ViewGroup.MarginLayoutParams {
        public C4816c(int i, int i2) {
            super(i, i2);
        }

        public C4816c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C4816c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$d */
    /* loaded from: classes.dex */
    public interface AbstractC4817d {
        /* renamed from: a */
        void m10896a(ChipGroup chipGroup, int i);
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$e */
    /* loaded from: classes.dex */
    private class ViewGroup$OnHierarchyChangeListenerC4818e implements ViewGroup.OnHierarchyChangeListener {

        /* renamed from: a */
        private ViewGroup.OnHierarchyChangeListener f18576a;

        private ViewGroup$OnHierarchyChangeListenerC4818e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (view == ChipGroup.this && (view2 instanceof Chip)) {
                if (view2.getId() == -1) {
                    view2.setId(C1158w.m22581k());
                }
                Chip chip = (Chip) view2;
                if (chip.isChecked()) {
                    ((ChipGroup) view).m10903m(chip.getId());
                }
                chip.m10921x7da65987(ChipGroup.this.f18571k);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f18576a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            if (view == ChipGroup.this && (view2 instanceof Chip)) {
                ((Chip) view2).m10921x7da65987(null);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f18576a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public ChipGroup(Context context) {
        this(context, null);
    }

    public ChipGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10931i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ChipGroup(Context context, AttributeSet attributeSet, int i) {
        super(C5108a.m9536c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f18565e;
        this.f18571k = new C4815b();
        this.f18572l = new ViewGroup$OnHierarchyChangeListenerC4818e();
        this.f18573m = -1;
        this.f18574n = false;
        TypedArray m10214h = C4956n.m10214h(getContext(), attributeSet, C2583l.f11738y1, i, i2, new int[0]);
        int dimensionPixelOffset = m10214h.getDimensionPixelOffset(C2583l.f11209A1, 0);
        setChipSpacingHorizontal(m10214h.getDimensionPixelOffset(C2583l.f11220B1, dimensionPixelOffset));
        setChipSpacingVertical(m10214h.getDimensionPixelOffset(C2583l.f11231C1, dimensionPixelOffset));
        setSingleLine(m10214h.getBoolean(C2583l.f11253E1, false));
        setSingleSelection(m10214h.getBoolean(C2583l.f11264F1, false));
        setSelectionRequired(m10214h.getBoolean(C2583l.f11242D1, false));
        int resourceId = m10214h.getResourceId(C2583l.f11749z1, -1);
        if (resourceId != -1) {
            this.f18573m = resourceId;
        }
        m10214h.recycle();
        super.setOnHierarchyChangeListener(this.f18572l);
        C1158w.m22552y0(this, 1);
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
    public void m10899q(int i, boolean z) {
        this.f18573m = i;
        AbstractC4817d abstractC4817d = this.f18570j;
        if (abstractC4817d == null || !this.f18568h || !z) {
            return;
        }
        abstractC4817d.m10896a(this, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m10898r(int i, boolean z) {
        View findViewById = findViewById(i);
        if (findViewById instanceof Chip) {
            this.f18574n = true;
            ((Chip) findViewById).setChecked(z);
            this.f18574n = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckedId(int i) {
        m10899q(i, true);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof Chip) {
            Chip chip = (Chip) view;
            if (chip.isChecked()) {
                int i2 = this.f18573m;
                if (i2 != -1 && this.f18568h) {
                    m10898r(i2, false);
                }
                setCheckedId(chip.getId());
            }
        }
        super.addView(view, i, layoutParams);
    }

    @Override // com.google.android.material.internal.FlowLayout
    /* renamed from: c */
    public boolean mo10387c() {
        return super.mo10387c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C4816c);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C4816c(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C4816c(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C4816c(layoutParams);
    }

    public int getCheckedChipId() {
        if (this.f18568h) {
            return this.f18573m;
        }
        return -1;
    }

    public List<Integer> getCheckedChipIds() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof Chip) && ((Chip) childAt).isChecked()) {
                arrayList.add(Integer.valueOf(childAt.getId()));
                if (this.f18568h) {
                    return arrayList;
                }
            }
        }
        return arrayList;
    }

    public int getChipSpacingHorizontal() {
        return this.f18566f;
    }

    public int getChipSpacingVertical() {
        return this.f18567g;
    }

    /* renamed from: m */
    public void m10903m(int i) {
        int i2 = this.f18573m;
        if (i == i2) {
            return;
        }
        if (i2 != -1 && this.f18568h) {
            m10898r(i2, false);
        }
        if (i != -1) {
            m10898r(i, true);
        }
        setCheckedId(i);
    }

    /* renamed from: n */
    public void m10902n() {
        this.f18574n = true;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof Chip) {
                ((Chip) childAt).setChecked(false);
            }
        }
        this.f18574n = false;
        setCheckedId(-1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public int m10901o(View view) {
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
        int i = this.f18573m;
        if (i != -1) {
            m10898r(i, true);
            setCheckedId(this.f18573m);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C1124c.m22784H0(accessibilityNodeInfo).m22756e0(C1124c.C1126b.m22708b(getRowCount(), mo10387c() ? getChipCount() : -1, false, m10900p() ? 1 : 2));
    }

    /* renamed from: p */
    public boolean m10900p() {
        return this.f18568h;
    }

    public void setChipSpacing(int i) {
        setChipSpacingHorizontal(i);
        setChipSpacingVertical(i);
    }

    public void setChipSpacingHorizontal(int i) {
        if (this.f18566f != i) {
            this.f18566f = i;
            setItemSpacing(i);
            requestLayout();
        }
    }

    /* renamed from: setChipSpacingHorizontalResource */
    public void m10897xd3ea65c7(int i) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i));
    }

    public void setChipSpacingResource(int i) {
        setChipSpacing(getResources().getDimensionPixelOffset(i));
    }

    public void setChipSpacingVertical(int i) {
        if (this.f18567g != i) {
            this.f18567g = i;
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

    public void setOnCheckedChangeListener(AbstractC4817d abstractC4817d) {
        this.f18570j = abstractC4817d;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f18572l.f18576a = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z) {
        this.f18569i = z;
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
        if (this.f18568h != z) {
            this.f18568h = z;
            m10902n();
        }
    }
}
