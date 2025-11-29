package com.google.android.material.chip;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.BoolRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.IdRes;
import androidx.annotation.Nullable;
import com.google.android.material.C4209R;
import com.google.android.material.internal.FlowLayout;
import com.google.android.material.internal.ThemeEnforcement;

/* loaded from: classes.dex */
public class ChipGroup extends FlowLayout {
    @Dimension

    /* renamed from: a */
    private int f24070a;
    @Dimension

    /* renamed from: b */
    private int f24071b;

    /* renamed from: c */
    private boolean f24072c;
    @Nullable

    /* renamed from: d */
    private AbstractC4258b f24073d;

    /* renamed from: e */
    private final C4257a f24074e;

    /* renamed from: f */
    private ViewGroup$OnHierarchyChangeListenerC4259c f24075f;
    @IdRes

    /* renamed from: g */
    private int f24076g;

    /* renamed from: h */
    private boolean f24077h;

    /* renamed from: com.google.android.material.chip.ChipGroup$b */
    /* loaded from: classes.dex */
    public interface AbstractC4258b {
        /* renamed from: a */
        void m17755a(ChipGroup chipGroup, @IdRes int i);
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

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public ChipGroup(Context context) {
        this(context, null);
    }

    public ChipGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C4209R.attr.chipGroupStyle);
    }

    public ChipGroup(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f24074e = new C4257a();
        this.f24075f = new ViewGroup$OnHierarchyChangeListenerC4259c();
        this.f24076g = -1;
        this.f24077h = false;
        TypedArray a = ThemeEnforcement.m17220a(context, attributeSet, C4209R.styleable.ChipGroup, i, C4209R.style.Widget_MaterialComponents_ChipGroup, new int[0]);
        int dimensionPixelOffset = a.getDimensionPixelOffset(C4209R.styleable.ChipGroup_chipSpacing, 0);
        setChipSpacingHorizontal(a.getDimensionPixelOffset(C4209R.styleable.ChipGroup_chipSpacingHorizontal, dimensionPixelOffset));
        setChipSpacingVertical(a.getDimensionPixelOffset(C4209R.styleable.ChipGroup_chipSpacingVertical, dimensionPixelOffset));
        setSingleLine(a.getBoolean(C4209R.styleable.ChipGroup_singleLine, false));
        setSingleSelection(a.getBoolean(C4209R.styleable.ChipGroup_singleSelection, false));
        int resourceId = a.getResourceId(C4209R.styleable.ChipGroup_checkedChip, -1);
        if (resourceId != -1) {
            this.f24076g = resourceId;
        }
        a.recycle();
        super.setOnHierarchyChangeListener(this.f24075f);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f24075f.f24080b = onHierarchyChangeListener;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i = this.f24076g;
        if (i != -1) {
            m17763a(i, true);
            setCheckedId(this.f24076g);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof Chip) {
            Chip chip = (Chip) view;
            if (chip.isChecked()) {
                int i2 = this.f24076g;
                if (i2 != -1 && this.f24072c) {
                    m17763a(i2, false);
                }
                setCheckedId(chip.getId());
            }
        }
        super.addView(view, i, layoutParams);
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
    public void setShowDividerHorizontal(int i) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int i) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    /* renamed from: a */
    public void m17764a(@IdRes int i) {
        int i2 = this.f24076g;
        if (i != i2) {
            if (i2 != -1 && this.f24072c) {
                m17763a(i2, false);
            }
            if (i != -1) {
                m17763a(i, true);
            }
            setCheckedId(i);
        }
    }

    @IdRes
    public int getCheckedChipId() {
        if (this.f24072c) {
            return this.f24076g;
        }
        return -1;
    }

    /* renamed from: a */
    public void m17765a() {
        this.f24077h = true;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof Chip) {
                ((Chip) childAt).setChecked(false);
            }
        }
        this.f24077h = false;
        setCheckedId(-1);
    }

    public void setOnCheckedChangeListener(AbstractC4258b bVar) {
        this.f24073d = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckedId(int i) {
        this.f24076g = i;
        AbstractC4258b bVar = this.f24073d;
        if (bVar != null && this.f24072c) {
            bVar.m17755a(this, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m17763a(@IdRes int i, boolean z) {
        View findViewById = findViewById(i);
        if (findViewById instanceof Chip) {
            this.f24077h = true;
            ((Chip) findViewById).setChecked(z);
            this.f24077h = false;
        }
    }

    public void setChipSpacing(@Dimension int i) {
        setChipSpacingHorizontal(i);
        setChipSpacingVertical(i);
    }

    public void setChipSpacingResource(@DimenRes int i) {
        setChipSpacing(getResources().getDimensionPixelOffset(i));
    }

    @Dimension
    public int getChipSpacingHorizontal() {
        return this.f24070a;
    }

    public void setChipSpacingHorizontal(@Dimension int i) {
        if (this.f24070a != i) {
            this.f24070a = i;
            setItemSpacing(i);
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(@DimenRes int i) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i));
    }

    @Dimension
    public int getChipSpacingVertical() {
        return this.f24071b;
    }

    public void setChipSpacingVertical(@Dimension int i) {
        if (this.f24071b != i) {
            this.f24071b = i;
            setLineSpacing(i);
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(@DimenRes int i) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i));
    }

    public void setSingleLine(@BoolRes int i) {
        setSingleLine(getResources().getBoolean(i));
    }

    /* renamed from: b */
    public boolean m17759b() {
        return this.f24072c;
    }

    public void setSingleSelection(boolean z) {
        if (this.f24072c != z) {
            this.f24072c = z;
            m17765a();
        }
    }

    public void setSingleSelection(@BoolRes int i) {
        setSingleSelection(getResources().getBoolean(i));
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$a */
    /* loaded from: classes.dex */
    private class C4257a implements CompoundButton.OnCheckedChangeListener {
        private C4257a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (!ChipGroup.this.f24077h) {
                int id = compoundButton.getId();
                if (z) {
                    if (!(ChipGroup.this.f24076g == -1 || ChipGroup.this.f24076g == id || !ChipGroup.this.f24072c)) {
                        ChipGroup chipGroup = ChipGroup.this;
                        chipGroup.m17763a(chipGroup.f24076g, false);
                    }
                    ChipGroup.this.setCheckedId(id);
                } else if (ChipGroup.this.f24076g == id) {
                    ChipGroup.this.setCheckedId(-1);
                }
            }
        }
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$c */
    /* loaded from: classes.dex */
    private class ViewGroup$OnHierarchyChangeListenerC4259c implements ViewGroup.OnHierarchyChangeListener {

        /* renamed from: b */
        private ViewGroup.OnHierarchyChangeListener f24080b;

        private ViewGroup$OnHierarchyChangeListenerC4259c() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            int i;
            if (view == ChipGroup.this && (view2 instanceof Chip)) {
                if (view2.getId() == -1) {
                    if (Build.VERSION.SDK_INT >= 17) {
                        i = View.generateViewId();
                    } else {
                        i = view2.hashCode();
                    }
                    view2.setId(i);
                }
                ((Chip) view2).setOnCheckedChangeListenerInternal(ChipGroup.this.f24074e);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f24080b;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            if (view == ChipGroup.this && (view2 instanceof Chip)) {
                ((Chip) view2).setOnCheckedChangeListenerInternal(null);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f24080b;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }
}
