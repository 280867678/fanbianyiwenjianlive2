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
import androidx.appcompat.C0060R;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.p034a.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.C4209R;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class NavigationMenuItemView extends ForegroundLinearLayout implements MenuView.AbstractC0164a {

    /* renamed from: d */
    private static final int[] f24403d = {16842912};

    /* renamed from: c */
    boolean f24404c;

    /* renamed from: k */
    private final int f24405k;

    /* renamed from: l */
    private boolean f24406l;

    /* renamed from: m */
    private final CheckedTextView f24407m;

    /* renamed from: n */
    private FrameLayout f24408n;

    /* renamed from: o */
    private MenuItemImpl f24409o;

    /* renamed from: p */
    private ColorStateList f24410p;

    /* renamed from: q */
    private boolean f24411q;

    /* renamed from: r */
    private Drawable f24412r;

    /* renamed from: s */
    private final AccessibilityDelegateCompat f24413s;

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    /* renamed from: a */
    public void mo17352a(boolean z, char c) {
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    /* renamed from: a */
    public boolean mo17354a() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    /* renamed from: c */
    public boolean mo17350c() {
        return true;
    }

    public NavigationMenuItemView(Context context) {
        this(context, null);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f24413s = new AccessibilityDelegateCompat() { // from class: com.google.android.material.internal.NavigationMenuItemView.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat dVar) {
                super.onInitializeAccessibilityNodeInfo(view, dVar);
                dVar.m38839a(NavigationMenuItemView.this.f24404c);
            }
        };
        setOrientation(0);
        LayoutInflater.from(context).inflate(C4209R.C4212layout.design_navigation_menu_item, (ViewGroup) this, true);
        this.f24405k = context.getResources().getDimensionPixelSize(C4209R.dimen.design_navigation_icon_size);
        this.f24407m = (CheckedTextView) findViewById(C4209R.C4211id.design_menu_item_text);
        this.f24407m.setDuplicateParentStateEnabled(true);
        ViewCompat.m39058a(this.f24407m, this.f24413s);
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    /* renamed from: a */
    public void mo17353a(MenuItemImpl iVar, int i) {
        this.f24409o = iVar;
        setVisibility(iVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            ViewCompat.m39067a(this, m17347f());
        }
        setCheckable(iVar.isCheckable());
        setChecked(iVar.isChecked());
        setEnabled(iVar.isEnabled());
        setTitle(iVar.getTitle());
        setIcon(iVar.getIcon());
        setActionView(iVar.getActionView());
        setContentDescription(iVar.getContentDescription());
        TooltipCompat.m42678a(this, iVar.getTooltipText());
        m17348e();
    }

    /* renamed from: d */
    private boolean m17349d() {
        return this.f24409o.getTitle() == null && this.f24409o.getIcon() == null && this.f24409o.getActionView() != null;
    }

    /* renamed from: e */
    private void m17348e() {
        if (m17349d()) {
            this.f24407m.setVisibility(8);
            FrameLayout frameLayout = this.f24408n;
            if (frameLayout != null) {
                LinearLayoutCompat.LayoutParams layoutParams = (LinearLayoutCompat.LayoutParams) frameLayout.getLayoutParams();
                layoutParams.width = -1;
                this.f24408n.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        this.f24407m.setVisibility(0);
        FrameLayout frameLayout2 = this.f24408n;
        if (frameLayout2 != null) {
            LinearLayoutCompat.LayoutParams layoutParams2 = (LinearLayoutCompat.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams2.width = -2;
            this.f24408n.setLayoutParams(layoutParams2);
        }
    }

    /* renamed from: b */
    public void m17351b() {
        FrameLayout frameLayout = this.f24408n;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.f24407m.setCompoundDrawables(null, null, null, null);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f24408n == null) {
                this.f24408n = (FrameLayout) ((ViewStub) findViewById(C4209R.C4211id.design_menu_item_action_area_stub)).inflate();
            }
            this.f24408n.removeAllViews();
            this.f24408n.addView(view);
        }
    }

    /* renamed from: f */
    private StateListDrawable m17347f() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(C0060R.attr.colorControlHighlight, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f24403d, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    public MenuItemImpl getItemData() {
        return this.f24409o;
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    public void setTitle(CharSequence charSequence) {
        this.f24407m.setText(charSequence);
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.f24404c != z) {
            this.f24404c = z;
            this.f24413s.sendAccessibilityEvent(this.f24407m, 2048);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    public void setChecked(boolean z) {
        refreshDrawableState();
        this.f24407m.setChecked(z);
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0164a
    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f24411q) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = DrawableCompat.m39476g(drawable).mutate();
                DrawableCompat.m39487a(drawable, this.f24410p);
            }
            int i = this.f24405k;
            drawable.setBounds(0, 0, i, i);
        } else if (this.f24406l) {
            if (this.f24412r == null) {
                this.f24412r = ResourcesCompat.m39601a(getResources(), C4209R.C4210drawable.navigation_empty_icon, getContext().getTheme());
                Drawable drawable2 = this.f24412r;
                if (drawable2 != null) {
                    int i2 = this.f24405k;
                    drawable2.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.f24412r;
        }
        TextViewCompat.m38261a(this.f24407m, drawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        MenuItemImpl iVar = this.f24409o;
        if (iVar != null && iVar.isCheckable() && this.f24409o.isChecked()) {
            mergeDrawableStates(onCreateDrawableState, f24403d);
        }
        return onCreateDrawableState;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setIconTintList(ColorStateList colorStateList) {
        this.f24410p = colorStateList;
        this.f24411q = this.f24410p != null;
        MenuItemImpl iVar = this.f24409o;
        if (iVar != null) {
            setIcon(iVar.getIcon());
        }
    }

    public void setTextAppearance(int i) {
        TextViewCompat.m38265a(this.f24407m, i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f24407m.setTextColor(colorStateList);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.f24406l = z;
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, 0, i, 0);
    }

    public void setIconPadding(int i) {
        this.f24407m.setCompoundDrawablePadding(i);
    }
}
