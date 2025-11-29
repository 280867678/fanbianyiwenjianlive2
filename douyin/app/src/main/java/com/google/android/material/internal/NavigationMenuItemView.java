package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.h0;
import androidx.core.content.res.f;
import androidx.core.view.ViewCompat;
import androidx.core.view.o0.d;
import androidx.core.widget.TextViewCompat;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class NavigationMenuItemView extends ForegroundLinearLayout implements n.a {
    private static final int[] f1 = {16842912};
    private final int V0;
    private boolean W0;
    boolean X0;
    private final CheckedTextView Y0;
    private FrameLayout Z0;
    private i a1;
    private ColorStateList b1;
    private boolean c1;
    private Drawable d1;
    private final androidx.core.view.a e1;

    /* loaded from: classes.dex */
    class a extends androidx.core.view.a {
        a() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, d dVar) {
            super.onInitializeAccessibilityNodeInfo(view, dVar);
            dVar.c(NavigationMenuItemView.this.X0);
        }
    }

    public NavigationMenuItemView(Context context) {
        this(context, null);
    }

    private void h() {
        if (j()) {
            this.Y0.setVisibility(8);
            FrameLayout frameLayout = this.Z0;
            if (frameLayout != null) {
                LinearLayoutCompat.LayoutParams layoutParams = (LinearLayoutCompat.LayoutParams) frameLayout.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
                this.Z0.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        this.Y0.setVisibility(0);
        FrameLayout frameLayout2 = this.Z0;
        if (frameLayout2 != null) {
            LinearLayoutCompat.LayoutParams layoutParams2 = (LinearLayoutCompat.LayoutParams) frameLayout2.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = -2;
            this.Z0.setLayoutParams(layoutParams2);
        }
    }

    private StateListDrawable i() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R.attr.colorControlHighlight, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f1, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    private boolean j() {
        return this.a1.getTitle() == null && this.a1.getIcon() == null && this.a1.getActionView() != null;
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.Z0 == null) {
                this.Z0 = (FrameLayout) ((ViewStub) findViewById(com.google.android.material.R.id.design_menu_item_action_area_stub)).inflate();
            }
            this.Z0.removeAllViews();
            this.Z0.addView(view);
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void a(i iVar, int i) {
        this.a1 = iVar;
        setVisibility(iVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            ViewCompat.a(this, i());
        }
        setCheckable(iVar.isCheckable());
        setChecked(iVar.isChecked());
        setEnabled(iVar.isEnabled());
        setTitle(iVar.getTitle());
        setIcon(iVar.getIcon());
        setActionView(iVar.getActionView());
        setContentDescription(iVar.getContentDescription());
        h0.a(this, iVar.getTooltipText());
        h();
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void a(boolean z, char c2) {
    }

    @Override // androidx.appcompat.view.menu.n.a
    public boolean a() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public boolean b() {
        return true;
    }

    public void g() {
        FrameLayout frameLayout = this.Z0;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.Y0.setCompoundDrawables(null, null, null, null);
    }

    @Override // androidx.appcompat.view.menu.n.a
    public i getItemData() {
        return this.a1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        i iVar = this.a1;
        if (iVar != null && iVar.isCheckable() && this.a1.isChecked()) {
            ViewGroup.mergeDrawableStates(onCreateDrawableState, f1);
        }
        return onCreateDrawableState;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.X0 != z) {
            this.X0 = z;
            this.e1.sendAccessibilityEvent(this.Y0, 2048);
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void setChecked(boolean z) {
        refreshDrawableState();
        this.Y0.setChecked(z);
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, 0, i, 0);
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.c1) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = androidx.core.graphics.drawable.a.i(drawable).mutate();
                androidx.core.graphics.drawable.a.a(drawable, this.b1);
            }
            int i = this.V0;
            drawable.setBounds(0, 0, i, i);
        } else if (this.W0) {
            if (this.d1 == null) {
                this.d1 = f.c(getResources(), com.google.android.material.R.drawable.navigation_empty_icon, getContext().getTheme());
                Drawable drawable2 = this.d1;
                if (drawable2 != null) {
                    int i2 = this.V0;
                    drawable2.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.d1;
        }
        TextViewCompat.a(this.Y0, drawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public void setIconPadding(int i) {
        this.Y0.setCompoundDrawablePadding(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setIconTintList(ColorStateList colorStateList) {
        this.b1 = colorStateList;
        this.c1 = this.b1 != null;
        i iVar = this.a1;
        if (iVar != null) {
            setIcon(iVar.getIcon());
        }
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.W0 = z;
    }

    public void setTextAppearance(int i) {
        TextViewCompat.e(this.Y0, i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.Y0.setTextColor(colorStateList);
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void setTitle(CharSequence charSequence) {
        this.Y0.setText(charSequence);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e1 = new a();
        setOrientation(0);
        LayoutInflater.from(context).inflate(com.google.android.material.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        this.V0 = context.getResources().getDimensionPixelSize(com.google.android.material.R.dimen.design_navigation_icon_size);
        this.Y0 = (CheckedTextView) findViewById(com.google.android.material.R.id.design_menu_item_text);
        this.Y0.setDuplicateParentStateEnabled(true);
        ViewCompat.a(this.Y0, this.e1);
    }
}
