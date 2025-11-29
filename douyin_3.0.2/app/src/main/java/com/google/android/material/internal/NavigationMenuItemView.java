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
import androidx.core.view.p031a.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.C3846R;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class NavigationMenuItemView extends ForegroundLinearLayout implements MenuView.AbstractC0160a {

    /* renamed from: d */
    private static final int[] f22377d = {16842912};

    /* renamed from: c */
    boolean f22378c;

    /* renamed from: k */
    private final int f22379k;

    /* renamed from: l */
    private boolean f22380l;

    /* renamed from: m */
    private final CheckedTextView f22381m;

    /* renamed from: n */
    private FrameLayout f22382n;

    /* renamed from: o */
    private MenuItemImpl f22383o;

    /* renamed from: p */
    private ColorStateList f22384p;

    /* renamed from: q */
    private boolean f22385q;

    /* renamed from: r */
    private Drawable f22386r;

    /* renamed from: s */
    private final AccessibilityDelegateCompat f22387s;

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    /* renamed from: a */
    public void mo14767a(boolean z, char c) {
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    /* renamed from: a */
    public boolean mo14769a() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    /* renamed from: c */
    public boolean mo14765c() {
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
        this.f22387s = new AccessibilityDelegateCompat() { // from class: com.google.android.material.internal.NavigationMenuItemView.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat dVar) {
                super.onInitializeAccessibilityNodeInfo(view, dVar);
                dVar.m35081a(NavigationMenuItemView.this.f22378c);
            }
        };
        setOrientation(0);
        LayoutInflater.from(context).inflate(C3846R.C3849layout.design_navigation_menu_item, (ViewGroup) this, true);
        this.f22379k = context.getResources().getDimensionPixelSize(C3846R.dimen.design_navigation_icon_size);
        this.f22381m = (CheckedTextView) findViewById(C3846R.C3848id.design_menu_item_text);
        this.f22381m.setDuplicateParentStateEnabled(true);
        ViewCompat.m35291a(this.f22381m, this.f22387s);
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    /* renamed from: a */
    public void mo14768a(MenuItemImpl iVar, int i) {
        this.f22383o = iVar;
        setVisibility(iVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            ViewCompat.m35300a(this, m14762f());
        }
        setCheckable(iVar.isCheckable());
        setChecked(iVar.isChecked());
        setEnabled(iVar.isEnabled());
        setTitle(iVar.getTitle());
        setIcon(iVar.getIcon());
        setActionView(iVar.getActionView());
        setContentDescription(iVar.getContentDescription());
        TooltipCompat.m37758a(this, iVar.getTooltipText());
        m14763e();
    }

    /* renamed from: d */
    private boolean m14764d() {
        return this.f22383o.getTitle() == null && this.f22383o.getIcon() == null && this.f22383o.getActionView() != null;
    }

    /* renamed from: e */
    private void m14763e() {
        if (m14764d()) {
            this.f22381m.setVisibility(8);
            FrameLayout frameLayout = this.f22382n;
            if (frameLayout != null) {
                LinearLayoutCompat.LayoutParams layoutParams = (LinearLayoutCompat.LayoutParams) frameLayout.getLayoutParams();
                layoutParams.width = -1;
                this.f22382n.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        this.f22381m.setVisibility(0);
        FrameLayout frameLayout2 = this.f22382n;
        if (frameLayout2 != null) {
            LinearLayoutCompat.LayoutParams layoutParams2 = (LinearLayoutCompat.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams2.width = -2;
            this.f22382n.setLayoutParams(layoutParams2);
        }
    }

    /* renamed from: b */
    public void m14766b() {
        FrameLayout frameLayout = this.f22382n;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.f22381m.setCompoundDrawables(null, null, null, null);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f22382n == null) {
                this.f22382n = (FrameLayout) ((ViewStub) findViewById(C3846R.C3848id.design_menu_item_action_area_stub)).inflate();
            }
            this.f22382n.removeAllViews();
            this.f22382n.addView(view);
        }
    }

    /* renamed from: f */
    private StateListDrawable m14762f() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(C0060R.attr.colorControlHighlight, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f22377d, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    public MenuItemImpl getItemData() {
        return this.f22383o;
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    public void setTitle(CharSequence charSequence) {
        this.f22381m.setText(charSequence);
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.f22378c != z) {
            this.f22378c = z;
            this.f22387s.sendAccessibilityEvent(this.f22381m, 2048);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    public void setChecked(boolean z) {
        refreshDrawableState();
        this.f22381m.setChecked(z);
    }

    @Override // androidx.appcompat.view.menu.MenuView.AbstractC0160a
    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f22385q) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = DrawableCompat.m35677g(drawable).mutate();
                DrawableCompat.m35688a(drawable, this.f22384p);
            }
            int i = this.f22379k;
            drawable.setBounds(0, 0, i, i);
        } else if (this.f22380l) {
            if (this.f22386r == null) {
                this.f22386r = ResourcesCompat.m35808a(getResources(), C3846R.C3847drawable.navigation_empty_icon, getContext().getTheme());
                Drawable drawable2 = this.f22386r;
                if (drawable2 != null) {
                    int i2 = this.f22379k;
                    drawable2.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.f22386r;
        }
        TextViewCompat.m34557a(this.f22381m, drawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        MenuItemImpl iVar = this.f22383o;
        if (iVar != null && iVar.isCheckable() && this.f22383o.isChecked()) {
            mergeDrawableStates(onCreateDrawableState, f22377d);
        }
        return onCreateDrawableState;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setIconTintList(ColorStateList colorStateList) {
        this.f22384p = colorStateList;
        this.f22385q = this.f22384p != null;
        MenuItemImpl iVar = this.f22383o;
        if (iVar != null) {
            setIcon(iVar.getIcon());
        }
    }

    public void setTextAppearance(int i) {
        TextViewCompat.m34561a(this.f22381m, i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f22381m.setTextColor(colorStateList);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.f22380l = z;
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, 0, i, 0);
    }

    public void setIconPadding(int i) {
        this.f22381m.setCompoundDrawablePadding(i);
    }
}
