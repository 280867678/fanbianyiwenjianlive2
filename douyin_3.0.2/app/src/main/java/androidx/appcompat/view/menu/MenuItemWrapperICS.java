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
import androidx.core.p023d.p024a.SupportMenuItem;
import androidx.core.view.ActionProvider;
import java.lang.reflect.Method;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.view.menu.j */
/* loaded from: classes.dex */
public class MenuItemWrapperICS extends BaseMenuWrapper implements MenuItem {

    /* renamed from: b */
    static final String f852b = "MenuItemWrapper";

    /* renamed from: c */
    private final SupportMenuItem f853c;

    /* renamed from: d */
    private Method f854d;

    public MenuItemWrapperICS(Context context, SupportMenuItem bVar) {
        super(context);
        if (bVar != null) {
            this.f853c = bVar;
            return;
        }
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f853c.getItemId();
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f853c.getGroupId();
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f853c.getOrder();
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f853c.setTitle(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.f853c.setTitle(i);
        return this;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f853c.getTitle();
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f853c.setTitleCondensed(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.f853c.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f853c.setIcon(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f853c.setIcon(i);
        return this;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f853c.getIcon();
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f853c.setIntent(intent);
        return this;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f853c.getIntent();
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f853c.setShortcut(c, c2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f853c.setShortcut(c, c2, i, i2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this.f853c.setNumericShortcut(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        this.f853c.setNumericShortcut(c, i);
        return this;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f853c.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.f853c.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.f853c.setAlphabeticShortcut(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        this.f853c.setAlphabeticShortcut(c, i);
        return this;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f853c.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f853c.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.f853c.setCheckable(z);
        return this;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return this.f853c.isCheckable();
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.f853c.setChecked(z);
        return this;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return this.f853c.isChecked();
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        return this.f853c.setVisible(z);
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return this.f853c.isVisible();
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.f853c.setEnabled(z);
        return this;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.f853c.isEnabled();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f853c.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return m38326a(this.f853c.getSubMenu());
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f853c.setOnMenuItemClickListener(onMenuItemClickListener != null ? new MenuItem$OnMenuItemClickListenerC0157e(onMenuItemClickListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f853c.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i) {
        this.f853c.setShowAsAction(i);
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i) {
        this.f853c.setShowAsActionFlags(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new C0155c(view);
        }
        this.f853c.setActionView(view);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i) {
        this.f853c.setActionView(i);
        View actionView = this.f853c.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            this.f853c.setActionView(new C0155c(actionView));
        }
        return this;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View actionView = this.f853c.getActionView();
        return actionView instanceof C0155c ? ((C0155c) actionView).m38227c() : actionView;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        androidx.core.view.ActionProvider bVar;
        if (Build.VERSION.SDK_INT >= 16) {
            bVar = new ActionProvider$VisibilityListenerC0154b(this.f752a, actionProvider);
        } else {
            bVar = new C0153a(this.f752a, actionProvider);
        }
        SupportMenuItem bVar2 = this.f853c;
        if (actionProvider == null) {
            bVar = null;
        }
        bVar2.mo35783a(bVar);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        androidx.core.view.ActionProvider d = this.f853c.mo35778d();
        if (d instanceof C0153a) {
            return ((C0153a) d).f855a;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return this.f853c.expandActionView();
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return this.f853c.collapseActionView();
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f853c.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f853c.setOnActionExpandListener(onActionExpandListener != null ? new MenuItem$OnActionExpandListenerC0156d(onActionExpandListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.f853c.mo35782a(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f853c.getContentDescription();
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.f853c.mo35780b(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f853c.getTooltipText();
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f853c.setIconTintList(colorStateList);
        return this;
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f853c.getIconTintList();
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f853c.setIconTintMode(mode);
        return this;
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f853c.getIconTintMode();
    }

    /* renamed from: a */
    public void m38228a(boolean z) {
        try {
            if (this.f854d == null) {
                this.f854d = this.f853c.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
            }
            this.f854d.invoke(this.f853c, Boolean.valueOf(z));
        } catch (Exception e) {
            Log.w(f852b, "Error while calling setExclusiveCheckable", e);
        }
    }

    /* compiled from: MenuItemWrapperICS.java */
    /* renamed from: androidx.appcompat.view.menu.j$e */
    /* loaded from: classes.dex */
    private class MenuItem$OnMenuItemClickListenerC0157e implements MenuItem.OnMenuItemClickListener {

        /* renamed from: b */
        private final MenuItem.OnMenuItemClickListener f863b;

        MenuItem$OnMenuItemClickListenerC0157e(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            this.f863b = onMenuItemClickListener;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            return this.f863b.onMenuItemClick(MenuItemWrapperICS.this.m38327a(menuItem));
        }
    }

    /* compiled from: MenuItemWrapperICS.java */
    /* renamed from: androidx.appcompat.view.menu.j$d */
    /* loaded from: classes.dex */
    private class MenuItem$OnActionExpandListenerC0156d implements MenuItem.OnActionExpandListener {

        /* renamed from: b */
        private final MenuItem.OnActionExpandListener f861b;

        MenuItem$OnActionExpandListenerC0156d(MenuItem.OnActionExpandListener onActionExpandListener) {
            this.f861b = onActionExpandListener;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.f861b.onMenuItemActionExpand(MenuItemWrapperICS.this.m38327a(menuItem));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.f861b.onMenuItemActionCollapse(MenuItemWrapperICS.this.m38327a(menuItem));
        }
    }

    /* compiled from: MenuItemWrapperICS.java */
    /* renamed from: androidx.appcompat.view.menu.j$a */
    /* loaded from: classes.dex */
    private class C0153a extends androidx.core.view.ActionProvider {

        /* renamed from: a */
        final ActionProvider f855a;

        C0153a(Context context, ActionProvider actionProvider) {
            super(context);
            this.f855a = actionProvider;
        }

        @Override // androidx.core.view.ActionProvider
        /* renamed from: a */
        public View mo34769a() {
            return this.f855a.onCreateActionView();
        }

        @Override // androidx.core.view.ActionProvider
        /* renamed from: b */
        public boolean mo34763b() {
            return this.f855a.onPerformDefaultAction();
        }

        @Override // androidx.core.view.ActionProvider
        /* renamed from: c */
        public boolean mo34762c() {
            return this.f855a.hasSubMenu();
        }

        @Override // androidx.core.view.ActionProvider
        /* renamed from: a */
        public void mo34767a(SubMenu subMenu) {
            this.f855a.onPrepareSubMenu(MenuItemWrapperICS.this.m38326a(subMenu));
        }
    }

    /* compiled from: MenuItemWrapperICS.java */
    @RequiresApi(16)
    /* renamed from: androidx.appcompat.view.menu.j$b */
    /* loaded from: classes.dex */
    private class ActionProvider$VisibilityListenerC0154b extends C0153a implements ActionProvider.VisibilityListener {

        /* renamed from: d */
        private ActionProvider.AbstractC0492b f858d;

        ActionProvider$VisibilityListenerC0154b(Context context, android.view.ActionProvider actionProvider) {
            super(context, actionProvider);
        }

        @Override // androidx.core.view.ActionProvider
        /* renamed from: a */
        public View mo34768a(MenuItem menuItem) {
            return this.f855a.onCreateActionView(menuItem);
        }

        @Override // androidx.core.view.ActionProvider
        /* renamed from: d */
        public boolean mo34761d() {
            return this.f855a.overridesItemVisibility();
        }

        @Override // androidx.core.view.ActionProvider
        /* renamed from: e */
        public boolean mo34760e() {
            return this.f855a.isVisible();
        }

        @Override // androidx.core.view.ActionProvider
        /* renamed from: f */
        public void mo34759f() {
            this.f855a.refreshVisibility();
        }

        @Override // androidx.core.view.ActionProvider
        /* renamed from: a */
        public void mo34765a(ActionProvider.AbstractC0492b bVar) {
            this.f858d = bVar;
            this.f855a.setVisibilityListener(bVar != null ? this : null);
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean z) {
            ActionProvider.AbstractC0492b bVar = this.f858d;
            if (bVar != null) {
                bVar.mo34750a(z);
            }
        }
    }

    /* compiled from: MenuItemWrapperICS.java */
    /* renamed from: androidx.appcompat.view.menu.j$c */
    /* loaded from: classes.dex */
    static class C0155c extends FrameLayout implements androidx.appcompat.view.CollapsibleActionView {

        /* renamed from: a */
        final CollapsibleActionView f859a;

        C0155c(View view) {
            super(view.getContext());
            this.f859a = (CollapsibleActionView) view;
            addView(view);
        }

        @Override // androidx.appcompat.view.CollapsibleActionView
        /* renamed from: a */
        public void mo37951a() {
            this.f859a.onActionViewExpanded();
        }

        @Override // androidx.appcompat.view.CollapsibleActionView
        /* renamed from: b */
        public void mo37937b() {
            this.f859a.onActionViewCollapsed();
        }

        /* renamed from: c */
        View m38227c() {
            return (View) this.f859a;
        }
    }
}
