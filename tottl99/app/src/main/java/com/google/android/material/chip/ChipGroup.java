package com.google.android.material.chip;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import com.google.android.material.internal.C4859n;
import com.google.android.material.internal.FlowLayout;
import com.google.android.material.theme.p326a.C5011a;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.C1098c;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;

/* loaded from: classes.dex */
public class ChipGroup extends FlowLayout {

    /* renamed from: e */
    private static final int f18379e = C2540k.f11168v;

    /* renamed from: f */
    private int f18380f;

    /* renamed from: g */
    private int f18381g;

    /* renamed from: h */
    private boolean f18382h;

    /* renamed from: i */
    private boolean f18383i;

    /* renamed from: j */
    private AbstractC4722d f18384j;

    /* renamed from: k */
    private final C4720b f18385k;

    /* renamed from: l */
    private ViewGroup$OnHierarchyChangeListenerC4723e f18386l;

    /* renamed from: m */
    private int f18387m;

    /* renamed from: n */
    private boolean f18388n;

    /* renamed from: com.google.android.material.chip.ChipGroup$b */
    /* loaded from: classes.dex */
    private class C4720b implements CompoundButton.OnCheckedChangeListener {
        private C4720b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (ChipGroup.this.f18388n) {
                return;
            }
            if (ChipGroup.this.getCheckedChipIds().isEmpty() && ChipGroup.this.f18383i) {
                ChipGroup.this.m20940r(compoundButton.getId(), true);
                ChipGroup.this.m20939q(compoundButton.getId(), false);
                return;
            }
            int id = compoundButton.getId();
            if (!z) {
                if (ChipGroup.this.f18387m != id) {
                    return;
                }
                ChipGroup.this.setCheckedId(-1);
                return;
            }
            if (ChipGroup.this.f18387m != -1 && ChipGroup.this.f18387m != id && ChipGroup.this.f18382h) {
                ChipGroup chipGroup = ChipGroup.this;
                chipGroup.m20940r(chipGroup.f18387m, false);
            }
            ChipGroup.this.setCheckedId(id);
        }
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$c */
    /* loaded from: classes.dex */
    public static class C4721c extends ViewGroup.MarginLayoutParams {
        public C4721c(int i, int i2) {
            super(i, i2);
        }

        public C4721c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C4721c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$d */
    /* loaded from: classes.dex */
    public interface AbstractC4722d {
        /* renamed from: a */
        void mo16875a(ChipGroup chipGroup, int i);
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$e */
    /* loaded from: classes.dex */
    private class ViewGroup$OnHierarchyChangeListenerC4723e implements ViewGroup.OnHierarchyChangeListener {

        /* renamed from: a */
        private ViewGroup.OnHierarchyChangeListener f18390a;

        private ViewGroup$OnHierarchyChangeListenerC4723e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (view == ChipGroup.this && (view2 instanceof Chip)) {
                if (view2.getId() == -1) {
                    view2.setId(C1132w.m6312k());
                }
                Chip chip = (Chip) view2;
                if (chip.isChecked()) {
                    ((ChipGroup) view).mo16850m(chip.getId());
                }
                chip.m32966x7da65987(ChipGroup.this.f18385k);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f18390a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            if (view == ChipGroup.this && (view2 instanceof Chip)) {
                ((Chip) view2).m32966x7da65987(null);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f18390a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public ChipGroup(Context context) {
        this(context, null);
    }

    public ChipGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10897i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ChipGroup(Context context, AttributeSet attributeSet, int i) {
        super(C5011a.m22460c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f18379e;
        this.f18385k = new C4720b();
        this.f18386l = new ViewGroup$OnHierarchyChangeListenerC4723e();
        this.f18387m = -1;
        this.f18388n = false;
        TypedArray m21717h = C4859n.m21717h(getContext(), attributeSet, C2541l.f11704y1, i, i2, new int[0]);
        int dimensionPixelOffset = m21717h.getDimensionPixelOffset(C2541l.f11175A1, 0);
        setChipSpacingHorizontal(m21717h.getDimensionPixelOffset(C2541l.f11186B1, dimensionPixelOffset));
        setChipSpacingVertical(m21717h.getDimensionPixelOffset(C2541l.f11197C1, dimensionPixelOffset));
        setSingleLine(m21717h.getBoolean(C2541l.f11219E1, false));
        setSingleSelection(m21717h.getBoolean(C2541l.f11230F1, false));
        setSelectionRequired(m21717h.getBoolean(C2541l.f11208D1, false));
        int resourceId = m21717h.getResourceId(C2541l.f11715z1, -1);
        if (resourceId != -1) {
            this.f18387m = resourceId;
        }
        m21717h.recycle();
        super.setOnHierarchyChangeListener(this.f18386l);
        C1132w.m6341y0(this, 1);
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
    public void m20939q(int i, boolean z) {
        this.f18387m = i;
        AbstractC4722d abstractC4722d = this.f18384j;
        if (abstractC4722d == null || !this.f18382h || !z) {
            return;
        }
        abstractC4722d.mo16875a(this, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m20940r(int i, boolean z) {
        View findViewById = findViewById(i);
        if (findViewById instanceof Chip) {
            this.f18388n = true;
            ((Chip) findViewById).setChecked(z);
            this.f18388n = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckedId(int i) {
        m20939q(i, true);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof Chip) {
            Chip chip = (Chip) view;
            if (chip.isChecked()) {
                int i2 = this.f18387m;
                if (i2 != -1 && this.f18382h) {
                    m20940r(i2, false);
                }
                setCheckedId(chip.getId());
            }
        }
        super.addView(view, i, layoutParams);
    }

    @Override // com.google.android.material.internal.FlowLayout
    /* renamed from: c */
    public boolean mo16841c() {
        return super.mo16841c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C4721c);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C4721c(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C4721c(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C4721c(layoutParams);
    }

    public int getCheckedChipId() {
        if (this.f18382h) {
            return this.f18387m;
        }
        return -1;
    }

    public List<Integer> getCheckedChipIds() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof Chip) && ((Chip) childAt).isChecked()) {
                arrayList.add(Integer.valueOf(childAt.getId()));
                if (this.f18382h) {
                    return arrayList;
                }
            }
        }
        return arrayList;
    }

    public int getChipSpacingHorizontal() {
        return this.f18380f;
    }

    public int getChipSpacingVertical() {
        return this.f18381g;
    }

    /* renamed from: m */
    public void mo16850m(int i) {
        int i2 = this.f18387m;
        if (i == i2) {
            return;
        }
        if (i2 != -1 && this.f18382h) {
            m20940r(i2, false);
        }
        if (i != -1) {
            m20940r(i, true);
        }
        setCheckedId(i);
    }

    /* renamed from: n */
    public void mo16851n() {
        this.f18388n = true;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof Chip) {
                ((Chip) childAt).setChecked(false);
            }
        }
        this.f18388n = false;
        setCheckedId(-1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public int mo16852o(View view) {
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
        int i = this.f18387m;
        if (i != -1) {
            m20940r(i, true);
            setCheckedId(this.f18387m);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C1098c.m6090H0(accessibilityNodeInfo).mo6021e0(C1098c.C1100b.m6180b(getRowCount(), mo16841c() ? getChipCount() : -1, false, mo16855p() ? 1 : 2));
    }

    /* renamed from: p */
    public boolean mo16855p() {
        return this.f18382h;
    }

    public void setChipSpacing(int i) {
        setChipSpacingHorizontal(i);
        setChipSpacingVertical(i);
    }

    public void setChipSpacingHorizontal(int i) {
        if (this.f18380f != i) {
            this.f18380f = i;
            setItemSpacing(i);
            requestLayout();
        }
    }

    /* renamed from: setChipSpacingHorizontalResource */
    public void m32965xd3ea65c7(int i) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i));
    }

    public void setChipSpacingResource(int i) {
        setChipSpacing(getResources().getDimensionPixelOffset(i));
    }

    public void setChipSpacingVertical(int i) {
        if (this.f18381g != i) {
            this.f18381g = i;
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

    public void setOnCheckedChangeListener(AbstractC4722d abstractC4722d) {
        this.f18384j = abstractC4722d;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f18386l.f18390a = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z) {
        this.f18383i = z;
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
        if (this.f18382h != z) {
            this.f18382h = z;
            mo16851n();
        }
    }
}
