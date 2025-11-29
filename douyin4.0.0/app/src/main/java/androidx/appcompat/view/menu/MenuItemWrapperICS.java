package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.p026d.p027a.SupportMenuItem;
import androidx.core.view.ActionProvider;
import java.lang.reflect.Method;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.view.menu.j */
/* loaded from: classes.dex */
public class MenuItemWrapperICS extends BaseMenuWrapper implements MenuItem {

    /* renamed from: b */
    static final String f845b = "MenuItemWrapper";

    /* renamed from: c */
    private final SupportMenuItem f846c;

    /* renamed from: d */
    private Method f847d;

    public MenuItemWrapperICS(Context context, SupportMenuItem bVar) {
        super(context);
        if (bVar != null) {
            this.f846c = bVar;
            return;
        }
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f846c.getItemId();
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f846c.getGroupId();
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f846c.getOrder();
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f846c.setTitle(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.f846c.setTitle(i);
        return this;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f846c.getTitle();
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f846c.setTitleCondensed(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.f846c.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f846c.setIcon(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f846c.setIcon(i);
        return this;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f846c.getIcon();
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f846c.setIntent(intent);
        return this;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f846c.getIntent();
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f846c.setShortcut(c, c2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f846c.setShortcut(c, c2, i, i2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this.f846c.setNumericShortcut(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        this.f846c.setNumericShortcut(c, i);
        return this;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f846c.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.f846c.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.f846c.setAlphabeticShortcut(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        this.f846c.setAlphabeticShortcut(c, i);
        return this;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f846c.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f846c.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.f846c.setCheckable(z);
        return this;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return this.f846c.isCheckable();
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.f846c.setChecked(z);
        return this;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return this.f846c.isChecked();
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        return this.f846c.setVisible(z);
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return this.f846c.isVisible();
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.f846c.setEnabled(z);
        return this;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.f846c.isEnabled();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f846c.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return m43250a(this.f846c.getSubMenu());
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f846c.setOnMenuItemClickListener(onMenuItemClickListener != null ? new MenuItem$OnMenuItemClickListenerC0161e(onMenuItemClickListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f846c.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i) {
        this.f846c.setShowAsAction(i);
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i) {
        this.f846c.setShowAsActionFlags(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new C0159c(view);
        }
        this.f846c.setActionView(view);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i) {
        this.f846c.setActionView(i);
        View actionView = this.f846c.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            this.f846c.setActionView(new C0159c(actionView));
        }
        return this;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View actionView = this.f846c.getActionView();
        return actionView instanceof C0159c ? ((C0159c) actionView).m43151c() : actionView;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        androidx.core.view.ActionProvider bVar;
        if (Build.VERSION.SDK_INT >= 16) {
            bVar = new ActionProvider$VisibilityListenerC0158b(this.f746a, actionProvider);
        } else {
            bVar = new C0157a(this.f746a, actionProvider);
        }
        SupportMenuItem bVar2 = this.f846c;
        if (actionProvider == null) {
            bVar = null;
        }
        bVar2.mo39573a(bVar);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        androidx.core.view.ActionProvider d = this.f846c.mo39568d();
        if (d instanceof C0157a) {
            return ((C0157a) d).f848a;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return this.f846c.expandActionView();
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return this.f846c.collapseActionView();
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f846c.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f846c.setOnActionExpandListener(onActionExpandListener != null ? new MenuItem$OnActionExpandListenerC0160d(onActionExpandListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.f846c.mo39572a(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f846c.getContentDescription();
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.f846c.mo39570b(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f846c.getTooltipText();
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f846c.setIconTintList(colorStateList);
        return this;
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f846c.getIconTintList();
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f846c.setIconTintMode(mode);
        return this;
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f846c.getIconTintMode();
    }

    /* renamed from: a */
    public void m43152a(boolean z) {
        try {
            if (this.f847d == null) {
                this.f847d = this.f846c.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
            }
            this.f847d.invoke(this.f846c, Boolean.valueOf(z));
        } catch (Exception e) {
            Log.w(f845b, "Error while calling setExclusiveCheckable", e);
        }
    }

    /* compiled from: MenuItemWrapperICS.java */
    /* renamed from: androidx.appcompat.view.menu.j$e */
    /* loaded from: classes.dex */
    private class MenuItem$OnMenuItemClickListenerC0161e implements MenuItem.OnMenuItemClickListener {

        /* renamed from: b */
        private final MenuItem.OnMenuItemClickListener f856b;

        MenuItem$OnMenuItemClickListenerC0161e(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            this.f856b = onMenuItemClickListener;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            return this.f856b.onMenuItemClick(MenuItemWrapperICS.this.m43251a(menuItem));
        }
    }

    /* compiled from: MenuItemWrapperICS.java */
    /* renamed from: androidx.appcompat.view.menu.j$d */
    /* loaded from: classes.dex */
    private class MenuItem$OnActionExpandListenerC0160d implements MenuItem.OnActionExpandListener {

        /* renamed from: b */
        private final MenuItem.OnActionExpandListener f854b;

        MenuItem$OnActionExpandListenerC0160d(MenuItem.OnActionExpandListener onActionExpandListener) {
            this.f854b = onActionExpandListener;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.f854b.onMenuItemActionExpand(MenuItemWrapperICS.this.m43251a(menuItem));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.f854b.onMenuItemActionCollapse(MenuItemWrapperICS.this.m43251a(menuItem));
        }
    }

    /* compiled from: MenuItemWrapperICS.java */
    /* renamed from: androidx.appcompat.view.menu.j$a */
    /* loaded from: classes.dex */
    private class C0157a extends androidx.core.view.ActionProvider {

        /* renamed from: a */
        final ActionProvider f848a;

        C0157a(Context context, ActionProvider actionProvider) {
            super(context);
            this.f848a = actionProvider;
        }

        @Override // androidx.core.view.ActionProvider
        /* renamed from: a */
        public View mo38486a() {
            return this.f848a.onCreateActionView();
        }

        @Override // androidx.core.view.ActionProvider
        /* renamed from: b */
        public boolean mo38480b() {
            return this.f848a.onPerformDefaultAction();
        }

        @Override // androidx.core.view.ActionProvider
        /* renamed from: c */
        public boolean mo38479c() {
            return this.f848a.hasSubMenu();
        }

        @Override // androidx.core.view.ActionProvider
        /* renamed from: a */
        public void mo38484a(SubMenu subMenu) {
            this.f848a.onPrepareSubMenu(MenuItemWrapperICS.this.m43250a(subMenu));
        }
    }

    /* compiled from: MenuItemWrapperICS.java */
    @RequiresApi(16)
    /* renamed from: androidx.appcompat.view.menu.j$b */
    /* loaded from: classes.dex */
    private class ActionProvider$VisibilityListenerC0158b extends C0157a implements ActionProvider.VisibilityListener {

        /* renamed from: d */
        private ActionProvider.AbstractC0625b f851d;

        ActionProvider$VisibilityListenerC0158b(Context context, android.view.ActionProvider actionProvider) {
            super(context, actionProvider);
        }

        @Override // androidx.core.view.ActionProvider
        /* renamed from: a */
        public View mo38485a(MenuItem menuItem) {
            return this.f848a.onCreateActionView(menuItem);
        }

        @Override // androidx.core.view.ActionProvider
        /* renamed from: d */
        public boolean mo38478d() {
            return this.f848a.overridesItemVisibility();
        }

        @Override // androidx.core.view.ActionProvider
        /* renamed from: e */
        public boolean mo38477e() {
            return this.f848a.isVisible();
        }

        @Override // androidx.core.view.ActionProvider
        /* renamed from: f */
        public void mo38476f() {
            this.f848a.refreshVisibility();
        }

        @Override // androidx.core.view.ActionProvider
        /* renamed from: a */
        public void mo38482a(ActionProvider.AbstractC0625b bVar) {
            this.f851d = bVar;
            this.f848a.setVisibilityListener(bVar != null ? this : null);
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean z) {
            ActionProvider.AbstractC0625b bVar = this.f851d;
            if (bVar != null) {
                bVar.mo38467a(z);
            }
        }
    }

    /* compiled from: MenuItemWrapperICS.java */
    /* renamed from: androidx.appcompat.view.menu.j$c */
    /* loaded from: classes.dex */
    static class C0159c extends FrameLayout implements androidx.appcompat.view.CollapsibleActionView {

        /* renamed from: a */
        final CollapsibleActionView f852a;

        C0159c(View view) {
            super(view.getContext());
            this.f852a = (CollapsibleActionView) view;
            addView(view);
        }

        @Override // androidx.appcompat.view.CollapsibleActionView
        /* renamed from: a */
        public void mo42874a() {
            this.f852a.onActionViewExpanded();
        }

        @Override // androidx.appcompat.view.CollapsibleActionView
        /* renamed from: b */
        public void mo42860b() {
            this.f852a.onActionViewCollapsed();
        }

        /* renamed from: c */
        View m43151c() {
            return (View) this.f852a;
        }
    }
}
