package android.support.design.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.support.annotation.RestrictTo;
import android.support.design.C0318R;
import android.support.p019v4.content.res.ResourcesCompat;
import android.support.p019v4.graphics.drawable.DrawableCompat;
import android.support.p019v4.view.AccessibilityDelegateCompat;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.accessibility.AccessibilityNodeInfoCompat;
import android.support.p019v4.widget.TextViewCompat;
import android.support.p022v7.appcompat.C0865R;
import android.support.p022v7.view.menu.MenuItemImpl;
import android.support.p022v7.view.menu.MenuView;
import android.support.p022v7.widget.LinearLayoutCompat;
import android.support.p022v7.widget.TooltipCompat;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes3.dex */
public class NavigationMenuItemView extends ForegroundLinearLayout implements MenuView.ItemView {

    /* renamed from: d */
    private static final int[] f1008d = {16842912};

    /* renamed from: c */
    boolean f1009c;

    /* renamed from: e */
    private final int f1010e;

    /* renamed from: f */
    private boolean f1011f;

    /* renamed from: g */
    private final CheckedTextView f1012g;

    /* renamed from: h */
    private FrameLayout f1013h;

    /* renamed from: i */
    private MenuItemImpl f1014i;

    /* renamed from: j */
    private ColorStateList f1015j;

    /* renamed from: k */
    private boolean f1016k;

    /* renamed from: l */
    private Drawable f1017l;

    /* renamed from: m */
    private final AccessibilityDelegateCompat f1018m;

    @Override // android.support.p022v7.view.menu.MenuView.ItemView
    public boolean prefersCondensedTitle() {
        return false;
    }

    @Override // android.support.p022v7.view.menu.MenuView.ItemView
    public void setShortcut(boolean z, char c) {
    }

    @Override // android.support.p022v7.view.menu.MenuView.ItemView
    public boolean showsIcon() {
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
        this.f1018m = new AccessibilityDelegateCompat() { // from class: android.support.design.internal.NavigationMenuItemView.1
            @Override // android.support.p019v4.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.setCheckable(NavigationMenuItemView.this.f1009c);
            }
        };
        setOrientation(0);
        LayoutInflater.from(context).inflate(C0318R.C0322layout.design_navigation_menu_item, (ViewGroup) this, true);
        this.f1010e = context.getResources().getDimensionPixelSize(C0318R.dimen.design_navigation_icon_size);
        this.f1012g = (CheckedTextView) findViewById(C0318R.C0321id.design_menu_item_text);
        this.f1012g.setDuplicateParentStateEnabled(true);
        ViewCompat.setAccessibilityDelegate(this.f1012g, this.f1018m);
    }

    @Override // android.support.p022v7.view.menu.MenuView.ItemView
    public void initialize(MenuItemImpl menuItemImpl, int i) {
        this.f1014i = menuItemImpl;
        setVisibility(menuItemImpl.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            ViewCompat.setBackground(this, m71666d());
        }
        setCheckable(menuItemImpl.isCheckable());
        setChecked(menuItemImpl.isChecked());
        setEnabled(menuItemImpl.isEnabled());
        setTitle(menuItemImpl.getTitle());
        setIcon(menuItemImpl.getIcon());
        setActionView(menuItemImpl.getActionView());
        setContentDescription(menuItemImpl.getContentDescription());
        TooltipCompat.setTooltipText(this, menuItemImpl.getTooltipText());
        m71667c();
    }

    /* renamed from: b */
    private boolean m71668b() {
        return this.f1014i.getTitle() == null && this.f1014i.getIcon() == null && this.f1014i.getActionView() != null;
    }

    /* renamed from: c */
    private void m71667c() {
        if (m71668b()) {
            this.f1012g.setVisibility(8);
            FrameLayout frameLayout = this.f1013h;
            if (frameLayout != null) {
                LinearLayoutCompat.LayoutParams layoutParams = (LinearLayoutCompat.LayoutParams) frameLayout.getLayoutParams();
                layoutParams.width = -1;
                this.f1013h.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        this.f1012g.setVisibility(0);
        FrameLayout frameLayout2 = this.f1013h;
        if (frameLayout2 != null) {
            LinearLayoutCompat.LayoutParams layoutParams2 = (LinearLayoutCompat.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams2.width = -2;
            this.f1013h.setLayoutParams(layoutParams2);
        }
    }

    /* renamed from: a */
    public void m71669a() {
        FrameLayout frameLayout = this.f1013h;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.f1012g.setCompoundDrawables(null, null, null, null);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f1013h == null) {
                this.f1013h = (FrameLayout) ((ViewStub) findViewById(C0318R.C0321id.design_menu_item_action_area_stub)).inflate();
            }
            this.f1013h.removeAllViews();
            this.f1013h.addView(view);
        }
    }

    /* renamed from: d */
    private StateListDrawable m71666d() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(C0865R.attr.colorControlHighlight, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f1008d, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    @Override // android.support.p022v7.view.menu.MenuView.ItemView
    public MenuItemImpl getItemData() {
        return this.f1014i;
    }

    @Override // android.support.p022v7.view.menu.MenuView.ItemView
    public void setTitle(CharSequence charSequence) {
        this.f1012g.setText(charSequence);
    }

    @Override // android.support.p022v7.view.menu.MenuView.ItemView
    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.f1009c != z) {
            this.f1009c = z;
            this.f1018m.sendAccessibilityEvent(this.f1012g, 2048);
        }
    }

    @Override // android.support.p022v7.view.menu.MenuView.ItemView
    public void setChecked(boolean z) {
        refreshDrawableState();
        this.f1012g.setChecked(z);
    }

    @Override // android.support.p022v7.view.menu.MenuView.ItemView
    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f1016k) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = DrawableCompat.wrap(drawable).mutate();
                DrawableCompat.setTintList(drawable, this.f1015j);
            }
            int i = this.f1010e;
            drawable.setBounds(0, 0, i, i);
        } else if (this.f1011f) {
            if (this.f1017l == null) {
                this.f1017l = ResourcesCompat.getDrawable(getResources(), C0318R.C0320drawable.navigation_empty_icon, getContext().getTheme());
                Drawable drawable2 = this.f1017l;
                if (drawable2 != null) {
                    int i2 = this.f1010e;
                    drawable2.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.f1017l;
        }
        TextViewCompat.setCompoundDrawablesRelative(this.f1012g, drawable, null, null, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        MenuItemImpl menuItemImpl = this.f1014i;
        if (menuItemImpl != null && menuItemImpl.isCheckable() && this.f1014i.isChecked()) {
            mergeDrawableStates(onCreateDrawableState, f1008d);
        }
        return onCreateDrawableState;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setIconTintList(ColorStateList colorStateList) {
        this.f1015j = colorStateList;
        this.f1016k = this.f1015j != null;
        MenuItemImpl menuItemImpl = this.f1014i;
        if (menuItemImpl != null) {
            setIcon(menuItemImpl.getIcon());
        }
    }

    public void setTextAppearance(int i) {
        TextViewCompat.setTextAppearance(this.f1012g, i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f1012g.setTextColor(colorStateList);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.f1011f = z;
    }
}
