package com.google.android.material.chip;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.annotation.BoolRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.C3162R;
import com.google.android.material.internal.FlowLayout;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ChipGroup extends FlowLayout {

    /* renamed from: e */
    public static final int f22613e = C3162R.C3169style.Widget_MaterialComponents_ChipGroup;
    @Dimension

    /* renamed from: f */
    public int f22614f;
    @Dimension

    /* renamed from: g */
    public int f22615g;

    /* renamed from: h */
    public boolean f22616h;

    /* renamed from: i */
    public boolean f22617i;
    @Nullable

    /* renamed from: j */
    public OnCheckedChangeListener f22618j;

    /* renamed from: k */
    public final CheckedStateTracker f22619k;
    @NonNull

    /* renamed from: l */
    public PassThroughHierarchyChangeListener f22620l;
    @IdRes

    /* renamed from: m */
    public int f22621m;

    /* renamed from: n */
    public boolean f22622n;

    /* loaded from: classes.dex */
    private class CheckedStateTracker implements CompoundButton.OnCheckedChangeListener {
        public CheckedStateTracker() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean z) {
            if (!ChipGroup.this.f22622n) {
                if (!ChipGroup.this.getCheckedChipIds().isEmpty() || !ChipGroup.this.f22617i) {
                    int id = compoundButton.getId();
                    if (z) {
                        if (!(ChipGroup.this.f22621m == -1 || ChipGroup.this.f22621m == id || !ChipGroup.this.f22616h)) {
                            ChipGroup chipGroup = ChipGroup.this;
                            chipGroup.m21101b(chipGroup.f22621m, false);
                        }
                        ChipGroup.this.setCheckedId(id);
                    } else if (ChipGroup.this.f22621m == id) {
                        ChipGroup.this.setCheckedId(-1);
                    }
                } else {
                    ChipGroup.this.m21101b(compoundButton.getId(), true);
                    ChipGroup.this.m21106a(compoundButton.getId(), false);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }
    }

    /* loaded from: classes.dex */
    public interface OnCheckedChangeListener {
        /* renamed from: a */
        void m21093a(ChipGroup chipGroup, @IdRes int i);
    }

    /* loaded from: classes.dex */
    private class PassThroughHierarchyChangeListener implements ViewGroup.OnHierarchyChangeListener {

        /* renamed from: a */
        public ViewGroup.OnHierarchyChangeListener f22623a;

        public PassThroughHierarchyChangeListener() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (view == ChipGroup.this && (view2 instanceof Chip)) {
                if (view2.getId() == -1) {
                    view2.setId(ViewCompat.m39627b());
                }
                Chip chip = (Chip) view2;
                if (chip.isChecked()) {
                    ((ChipGroup) view).m21107a(chip.getId());
                }
                chip.setOnCheckedChangeListenerInternal(ChipGroup.this.f22619k);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f22623a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            if (view == ChipGroup.this && (view2 instanceof Chip)) {
                ((Chip) view2).setOnCheckedChangeListenerInternal(null);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f22623a;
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
        m21106a(i, true);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof Chip) {
            Chip chip = (Chip) view;
            if (chip.isChecked()) {
                int i2 = this.f22621m;
                if (i2 != -1 && this.f22616h) {
                    m21101b(i2, false);
                }
                setCheckedId(chip.getId());
            }
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    @Override // android.view.ViewGroup
    @NonNull
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    @NonNull
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @IdRes
    public int getCheckedChipId() {
        if (this.f22616h) {
            return this.f22621m;
        }
        return -1;
    }

    @NonNull
    public List<Integer> getCheckedChipIds() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof Chip) && ((Chip) childAt).isChecked()) {
                arrayList.add(Integer.valueOf(childAt.getId()));
                if (this.f22616h) {
                    return arrayList;
                }
            }
        }
        return arrayList;
    }

    @Dimension
    public int getChipSpacingHorizontal() {
        return this.f22614f;
    }

    @Dimension
    public int getChipSpacingVertical() {
        return this.f22615g;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i = this.f22621m;
        if (i != -1) {
            m21101b(i, true);
            setCheckedId(this.f22621m);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.m39424a(accessibilityNodeInfo).m39418a(AccessibilityNodeInfoCompat.CollectionInfoCompat.m39343a(getRowCount(), mo20587a() ? getChipCount() : -1, false, m21097c() ? 1 : 2));
    }

    public void setChipSpacing(@Dimension int i) {
        setChipSpacingHorizontal(i);
        setChipSpacingVertical(i);
    }

    public void setChipSpacingHorizontal(@Dimension int i) {
        if (this.f22614f != i) {
            this.f22614f = i;
            setItemSpacing(i);
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(@DimenRes int i) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i));
    }

    public void setChipSpacingResource(@DimenRes int i) {
        setChipSpacing(getResources().getDimensionPixelOffset(i));
    }

    public void setChipSpacingVertical(@Dimension int i) {
        if (this.f22615g != i) {
            this.f22615g = i;
            setLineSpacing(i);
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(@DimenRes int i) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i));
    }

    @Deprecated
    public void setDividerDrawableHorizontal(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setDividerDrawableVertical(@Nullable Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int i) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    public void setOnCheckedChangeListener(OnCheckedChangeListener onCheckedChangeListener) {
        this.f22618j = onCheckedChangeListener;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f22620l.f22623a = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z) {
        this.f22617i = z;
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
        if (this.f22616h != z) {
            this.f22616h = z;
            m21102b();
        }
    }

    public ChipGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.chipGroupStyle);
    }

    /* renamed from: c */
    public boolean m21097c() {
        return this.f22616h;
    }

    @Override // android.view.ViewGroup
    @NonNull
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public void setSingleLine(@BoolRes int i) {
        setSingleLine(getResources().getBoolean(i));
    }

    public ChipGroup(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, f22613e), attributeSet, i);
        this.f22619k = new CheckedStateTracker();
        this.f22620l = new PassThroughHierarchyChangeListener();
        this.f22621m = -1;
        this.f22622n = false;
        TypedArray c = ThemeEnforcement.m20497c(getContext(), attributeSet, C3162R.styleable.ChipGroup, i, f22613e, new int[0]);
        int dimensionPixelOffset = c.getDimensionPixelOffset(C3162R.styleable.ChipGroup_chipSpacing, 0);
        setChipSpacingHorizontal(c.getDimensionPixelOffset(C3162R.styleable.ChipGroup_chipSpacingHorizontal, dimensionPixelOffset));
        setChipSpacingVertical(c.getDimensionPixelOffset(C3162R.styleable.ChipGroup_chipSpacingVertical, dimensionPixelOffset));
        setSingleLine(c.getBoolean(C3162R.styleable.ChipGroup_singleLine, false));
        setSingleSelection(c.getBoolean(C3162R.styleable.ChipGroup_singleSelection, false));
        setSelectionRequired(c.getBoolean(C3162R.styleable.ChipGroup_selectionRequired, false));
        int resourceId = c.getResourceId(C3162R.styleable.ChipGroup_checkedChip, -1);
        if (resourceId != -1) {
            this.f22621m = resourceId;
        }
        c.recycle();
        super.setOnHierarchyChangeListener(this.f22620l);
        ViewCompat.m39602h(this, 1);
    }

    /* renamed from: b */
    public void m21102b() {
        this.f22622n = true;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof Chip) {
                ((Chip) childAt).setChecked(false);
            }
        }
        this.f22622n = false;
        setCheckedId(-1);
    }

    /* renamed from: a */
    public void m21107a(@IdRes int i) {
        int i2 = this.f22621m;
        if (i != i2) {
            if (i2 != -1 && this.f22616h) {
                m21101b(i2, false);
            }
            if (i != -1) {
                m21101b(i, true);
            }
            setCheckedId(i);
        }
    }

    public void setSingleSelection(@BoolRes int i) {
        setSingleSelection(getResources().getBoolean(i));
    }

    /* renamed from: a */
    public final void m21106a(int i, boolean z) {
        this.f22621m = i;
        OnCheckedChangeListener onCheckedChangeListener = this.f22618j;
        if (onCheckedChangeListener != null && this.f22616h && z) {
            onCheckedChangeListener.m21093a(this, i);
        }
    }

    /* renamed from: b */
    public final void m21101b(@IdRes int i, boolean z) {
        View findViewById = findViewById(i);
        if (findViewById instanceof Chip) {
            this.f22622n = true;
            ((Chip) findViewById).setChecked(z);
            this.f22622n = false;
        }
    }

    @Override // com.google.android.material.internal.FlowLayout
    /* renamed from: a */
    public boolean mo20587a() {
        return super.mo20587a();
    }

    /* renamed from: b */
    public int m21100b(@Nullable View view) {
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
}
