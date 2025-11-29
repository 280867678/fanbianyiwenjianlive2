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
import android.widget.LinearLayout;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.C0072R;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.C3162R;

/* loaded from: classes.dex */
public class NavigationMenuItemView extends ForegroundLinearLayout implements MenuView.ItemView {

    /* renamed from: v */
    public static final int[] f23027v = {16842912};

    /* renamed from: A */
    public FrameLayout f23028A;

    /* renamed from: B */
    public MenuItemImpl f23029B;

    /* renamed from: C */
    public ColorStateList f23030C;

    /* renamed from: D */
    public boolean f23031D;

    /* renamed from: E */
    public Drawable f23032E;

    /* renamed from: F */
    public final AccessibilityDelegateCompat f23033F;

    /* renamed from: w */
    public int f23034w;

    /* renamed from: x */
    public boolean f23035x;

    /* renamed from: y */
    public boolean f23036y;

    /* renamed from: z */
    public final CheckedTextView f23037z;

    public NavigationMenuItemView(@NonNull Context context) {
        this(context, null);
    }

    private void setActionView(@Nullable View view) {
        if (view != null) {
            if (this.f23028A == null) {
                this.f23028A = (FrameLayout) ((ViewStub) findViewById(C3162R.C3166id.design_menu_item_action_area_stub)).inflate();
            }
            this.f23028A.removeAllViews();
            this.f23028A.addView(view);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    /* renamed from: a */
    public void mo20458a(@NonNull MenuItemImpl menuItemImpl, int i) {
        this.f23029B = menuItemImpl;
        if (menuItemImpl.getItemId() > 0) {
            setId(menuItemImpl.getItemId());
        }
        setVisibility(menuItemImpl.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            ViewCompat.m39644a(this, m20578c());
        }
        setCheckable(menuItemImpl.isCheckable());
        setChecked(menuItemImpl.isChecked());
        setEnabled(menuItemImpl.isEnabled());
        setTitle(menuItemImpl.getTitle());
        setIcon(menuItemImpl.getIcon());
        setActionView(menuItemImpl.getActionView());
        setContentDescription(menuItemImpl.getContentDescription());
        TooltipCompat.m41589a(this, menuItemImpl.getTooltipText());
        m20579b();
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    /* renamed from: a */
    public boolean mo20464a() {
        return false;
    }

    /* renamed from: b */
    public final void m20579b() {
        if (m20576e()) {
            this.f23037z.setVisibility(8);
            FrameLayout frameLayout = this.f23028A;
            if (frameLayout != null) {
                LinearLayoutCompat.LayoutParams layoutParams = (LinearLayoutCompat.LayoutParams) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) layoutParams).width = -1;
                this.f23028A.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        this.f23037z.setVisibility(0);
        FrameLayout frameLayout2 = this.f23028A;
        if (frameLayout2 != null) {
            LinearLayoutCompat.LayoutParams layoutParams2 = (LinearLayoutCompat.LayoutParams) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) layoutParams2).width = -2;
            this.f23028A.setLayoutParams(layoutParams2);
        }
    }

    @Nullable
    /* renamed from: c */
    public final StateListDrawable m20578c() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(C0072R.attr.colorControlHighlight, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f23027v, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    /* renamed from: d */
    public void m20577d() {
        FrameLayout frameLayout = this.f23028A;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.f23037z.setCompoundDrawables(null, null, null, null);
    }

    /* renamed from: e */
    public final boolean m20576e() {
        return this.f23029B.getTitle() == null && this.f23029B.getIcon() == null && this.f23029B.getActionView() != null;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public MenuItemImpl getItemData() {
        return this.f23029B;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        MenuItemImpl menuItemImpl = this.f23029B;
        if (menuItemImpl != null && menuItemImpl.isCheckable() && this.f23029B.isChecked()) {
            ViewGroup.mergeDrawableStates(onCreateDrawableState, f23027v);
        }
        return onCreateDrawableState;
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.f23036y != z) {
            this.f23036y = z;
            this.f23033F.mo37188a(this.f23037z, 2048);
        }
    }

    public void setChecked(boolean z) {
        refreshDrawableState();
        this.f23037z.setChecked(z);
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, 0, i, 0);
    }

    public void setIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            if (this.f23031D) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = DrawableCompat.m39953i(drawable).mutate();
                DrawableCompat.m39966a(drawable, this.f23030C);
            }
            int i = this.f23034w;
            drawable.setBounds(0, 0, i, i);
        } else if (this.f23035x) {
            if (this.f23032E == null) {
                this.f23032E = ResourcesCompat.m40076a(getResources(), C3162R.C3165drawable.navigation_empty_icon, getContext().getTheme());
                Drawable drawable2 = this.f23032E;
                if (drawable2 != null) {
                    int i2 = this.f23034w;
                    drawable2.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.f23032E;
        }
        TextViewCompat.m39189a(this.f23037z, drawable, null, null, null);
    }

    public void setIconPadding(int i) {
        this.f23037z.setCompoundDrawablePadding(i);
    }

    public void setIconSize(@Dimension int i) {
        this.f23034w = i;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f23030C = colorStateList;
        this.f23031D = this.f23030C != null;
        MenuItemImpl menuItemImpl = this.f23029B;
        if (menuItemImpl != null) {
            setIcon(menuItemImpl.getIcon());
        }
    }

    public void setMaxLines(int i) {
        this.f23037z.setMaxLines(i);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.f23035x = z;
    }

    public void setTextAppearance(int i) {
        TextViewCompat.m39178d(this.f23037z, i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f23037z.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f23037z.setText(charSequence);
    }

    public NavigationMenuItemView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f23033F = new AccessibilityDelegateCompat() { // from class: com.google.android.material.internal.NavigationMenuItemView.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* renamed from: a */
            public void mo19505a(View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.mo19505a(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.m39400c(NavigationMenuItemView.this.f23036y);
            }
        };
        setOrientation(0);
        LayoutInflater.from(context).inflate(C3162R.C3168layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(C3162R.dimen.design_navigation_icon_size));
        this.f23037z = (CheckedTextView) findViewById(C3162R.C3166id.design_menu_item_text);
        this.f23037z.setDuplicateParentStateEnabled(true);
        ViewCompat.m39642a(this.f23037z, this.f23033F);
    }
}
