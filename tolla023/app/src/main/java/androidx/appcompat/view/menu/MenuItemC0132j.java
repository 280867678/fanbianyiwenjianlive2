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
import java.lang.reflect.Method;
import p006b.p007a.p014o.AbstractC0904c;
import p006b.p028g.p030e.p031a.AbstractMenuItemC1042b;
import p006b.p028g.p038l.AbstractC1097b;

/* renamed from: androidx.appcompat.view.menu.j */
/* loaded from: classes.dex */
public class MenuItemC0132j extends AbstractC0116c implements MenuItem {

    /* renamed from: d */
    private final AbstractMenuItemC1042b f600d;

    /* renamed from: e */
    private Method f601e;

    /* renamed from: androidx.appcompat.view.menu.j$a */
    /* loaded from: classes.dex */
    private class C0133a extends AbstractC1097b {

        /* renamed from: d */
        final ActionProvider f602d;

        C0133a(Context context, ActionProvider actionProvider) {
            super(context);
            this.f602d = actionProvider;
        }

        @Override // p006b.p028g.p038l.AbstractC1097b
        /* renamed from: a */
        public boolean mo22869a() {
            return this.f602d.hasSubMenu();
        }

        @Override // p006b.p028g.p038l.AbstractC1097b
        /* renamed from: c */
        public View mo22867c() {
            return this.f602d.onCreateActionView();
        }

        @Override // p006b.p028g.p038l.AbstractC1097b
        /* renamed from: e */
        public boolean mo22865e() {
            return this.f602d.onPerformDefaultAction();
        }

        @Override // p006b.p028g.p038l.AbstractC1097b
        /* renamed from: f */
        public void mo22864f(SubMenu subMenu) {
            this.f602d.onPrepareSubMenu(MenuItemC0132j.this.m27250d(subMenu));
        }
    }

    /* renamed from: androidx.appcompat.view.menu.j$b */
    /* loaded from: classes.dex */
    private class ActionProvider$VisibilityListenerC0134b extends C0133a implements ActionProvider.VisibilityListener {

        /* renamed from: f */
        private AbstractC1097b.AbstractC1099b f604f;

        ActionProvider$VisibilityListenerC0134b(Context context, ActionProvider actionProvider) {
            super(context, actionProvider);
        }

        @Override // p006b.p028g.p038l.AbstractC1097b
        /* renamed from: b */
        public boolean mo22868b() {
            return this.f602d.isVisible();
        }

        @Override // p006b.p028g.p038l.AbstractC1097b
        /* renamed from: d */
        public View mo22866d(MenuItem menuItem) {
            return this.f602d.onCreateActionView(menuItem);
        }

        @Override // p006b.p028g.p038l.AbstractC1097b
        /* renamed from: g */
        public boolean mo22863g() {
            return this.f602d.overridesItemVisibility();
        }

        @Override // p006b.p028g.p038l.AbstractC1097b
        /* renamed from: j */
        public void mo22860j(AbstractC1097b.AbstractC1099b abstractC1099b) {
            this.f604f = abstractC1099b;
            this.f602d.setVisibilityListener(abstractC1099b != null ? this : null);
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean z) {
            AbstractC1097b.AbstractC1099b abstractC1099b = this.f604f;
            if (abstractC1099b != null) {
                abstractC1099b.mo22857xc27331dc(z);
            }
        }
    }

    /* renamed from: androidx.appcompat.view.menu.j$c */
    /* loaded from: classes.dex */
    static class C0135c extends FrameLayout implements AbstractC0904c {

        /* renamed from: a */
        final CollapsibleActionView f606a;

        C0135c(View view) {
            super(view.getContext());
            this.f606a = (CollapsibleActionView) view;
            addView(view);
        }

        /* renamed from: a */
        View m27150a() {
            return (View) this.f606a;
        }

        @Override // p006b.p007a.p014o.AbstractC0904c
        /* renamed from: c */
        public void mo23705c() {
            this.f606a.onActionViewExpanded();
        }

        @Override // p006b.p007a.p014o.AbstractC0904c
        /* renamed from: f */
        public void mo23704f() {
            this.f606a.onActionViewCollapsed();
        }
    }

    /* renamed from: androidx.appcompat.view.menu.j$d */
    /* loaded from: classes.dex */
    private class MenuItem$OnActionExpandListenerC0136d implements MenuItem.OnActionExpandListener {

        /* renamed from: a */
        private final MenuItem.OnActionExpandListener f607a;

        MenuItem$OnActionExpandListenerC0136d(MenuItem.OnActionExpandListener onActionExpandListener) {
            this.f607a = onActionExpandListener;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.f607a.onMenuItemActionCollapse(MenuItemC0132j.this.m27251c(menuItem));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.f607a.onMenuItemActionExpand(MenuItemC0132j.this.m27251c(menuItem));
        }
    }

    /* renamed from: androidx.appcompat.view.menu.j$e */
    /* loaded from: classes.dex */
    private class MenuItem$OnMenuItemClickListenerC0137e implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a */
        private final MenuItem.OnMenuItemClickListener f609a;

        MenuItem$OnMenuItemClickListenerC0137e(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            this.f609a = onMenuItemClickListener;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            return this.f609a.onMenuItemClick(MenuItemC0132j.this.m27251c(menuItem));
        }
    }

    public MenuItemC0132j(Context context, AbstractMenuItemC1042b abstractMenuItemC1042b) {
        super(context);
        if (abstractMenuItemC1042b != null) {
            this.f600d = abstractMenuItemC1042b;
            return;
        }
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return this.f600d.collapseActionView();
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return this.f600d.expandActionView();
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        AbstractC1097b mo22994b = this.f600d.mo22994b();
        if (mo22994b instanceof C0133a) {
            return ((C0133a) mo22994b).f602d;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View actionView = this.f600d.getActionView();
        return actionView instanceof C0135c ? ((C0135c) actionView).m27150a() : actionView;
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f600d.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f600d.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f600d.getContentDescription();
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f600d.getGroupId();
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f600d.getIcon();
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f600d.getIconTintList();
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f600d.getIconTintMode();
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f600d.getIntent();
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f600d.getItemId();
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f600d.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.f600d.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f600d.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f600d.getOrder();
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return m27250d(this.f600d.getSubMenu());
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f600d.getTitle();
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.f600d.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f600d.getTooltipText();
    }

    /* renamed from: h */
    public void m27151h(boolean z) {
        try {
            if (this.f601e == null) {
                this.f601e = this.f600d.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
            }
            this.f601e.invoke(this.f600d, Boolean.valueOf(z));
        } catch (Exception e) {
            Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e);
        }
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f600d.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f600d.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return this.f600d.isCheckable();
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return this.f600d.isChecked();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.f600d.isEnabled();
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return this.f600d.isVisible();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        AbstractC1097b actionProvider$VisibilityListenerC0134b = Build.VERSION.SDK_INT >= 16 ? new ActionProvider$VisibilityListenerC0134b(this.f479a, actionProvider) : new C0133a(this.f479a, actionProvider);
        AbstractMenuItemC1042b abstractMenuItemC1042b = this.f600d;
        if (actionProvider == null) {
            actionProvider$VisibilityListenerC0134b = null;
        }
        abstractMenuItemC1042b.mo22995a(actionProvider$VisibilityListenerC0134b);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i) {
        this.f600d.setActionView(i);
        View actionView = this.f600d.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            this.f600d.setActionView(new C0135c(actionView));
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new C0135c(view);
        }
        this.f600d.setActionView(view);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.f600d.setAlphabeticShortcut(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        this.f600d.setAlphabeticShortcut(c, i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.f600d.setCheckable(z);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.f600d.setChecked(z);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.f600d.mo27599setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.f600d.setEnabled(z);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f600d.setIcon(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f600d.setIcon(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f600d.setIconTintList(colorStateList);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f600d.setIconTintMode(mode);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f600d.setIntent(intent);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this.f600d.setNumericShortcut(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        this.f600d.setNumericShortcut(c, i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f600d.setOnActionExpandListener(onActionExpandListener != null ? new MenuItem$OnActionExpandListenerC0136d(onActionExpandListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f600d.setOnMenuItemClickListener(onMenuItemClickListener != null ? new MenuItem$OnMenuItemClickListenerC0137e(onMenuItemClickListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f600d.setShortcut(c, c2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f600d.setShortcut(c, c2, i, i2);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i) {
        this.f600d.setShowAsAction(i);
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i) {
        this.f600d.setShowAsActionFlags(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.f600d.setTitle(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f600d.setTitle(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f600d.setTitleCondensed(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.f600d.mo27600setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        return this.f600d.setVisible(z);
    }
}
