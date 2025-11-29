package tencent.p457o;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.FrameLayout;
import java.lang.reflect.Method;
import tencent.p303j0.SupportMenuItem;
import tencent.p426n.CollapsibleActionView;
import tencent.p458o0.ActionProvider;

/* renamed from: tencent.o.j */
/* loaded from: classes.dex */
public class MenuItemWrapperICS extends BaseMenuWrapper implements MenuItem {

    /* renamed from: d */
    public final SupportMenuItem f15183d;

    /* renamed from: e */
    public Method f15184e;

    /* compiled from: MenuItemWrapperICS.java */
    /* renamed from: tencent.o.j$a */
    /* loaded from: classes.dex */
    public class C3575a extends ActionProvider {

        /* renamed from: c */
        public final android.view.ActionProvider f15185c;

        public C3575a(Context context, android.view.ActionProvider actionProvider) {
            super(context);
            this.f15185c = actionProvider;
        }

        @Override // tencent.p458o0.ActionProvider
        /* renamed from: a */
        public boolean mo6601a() {
            return this.f15185c.hasSubMenu();
        }

        @Override // tencent.p458o0.ActionProvider
        /* renamed from: c */
        public View mo6599c() {
            return this.f15185c.onCreateActionView();
        }

        @Override // tencent.p458o0.ActionProvider
        /* renamed from: e */
        public boolean mo6597e() {
            return this.f15185c.onPerformDefaultAction();
        }

        @Override // tencent.p458o0.ActionProvider
        /* renamed from: f */
        public void mo6596f(SubMenu subMenu) {
            this.f15185c.onPrepareSubMenu(MenuItemWrapperICS.this.m6681d(subMenu));
        }
    }

    /* compiled from: MenuItemWrapperICS.java */
    /* renamed from: tencent.o.j$b */
    /* loaded from: classes.dex */
    public class ActionProvider$VisibilityListenerC3576b extends C3575a implements ActionProvider.VisibilityListener {

        /* renamed from: d */
        public ActionProvider.AbstractC3587b f15186d;

        public ActionProvider$VisibilityListenerC3576b(MenuItemWrapperICS jVar, Context context, android.view.ActionProvider actionProvider) {
            super(context, actionProvider);
        }

        @Override // tencent.p458o0.ActionProvider
        /* renamed from: b */
        public boolean mo6600b() {
            return this.f15185c.isVisible();
        }

        @Override // tencent.p458o0.ActionProvider
        /* renamed from: d */
        public View mo6598d(MenuItem menuItem) {
            return this.f15185c.onCreateActionView(menuItem);
        }

        @Override // tencent.p458o0.ActionProvider
        /* renamed from: g */
        public boolean mo6595g() {
            return this.f15185c.overridesItemVisibility();
        }

        @Override // tencent.p458o0.ActionProvider
        /* renamed from: h */
        public void mo6594h(ActionProvider.AbstractC3587b bVar) {
            this.f15186d = bVar;
            this.f15185c.setVisibilityListener(this);
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean z) {
            ActionProvider.AbstractC3587b bVar = this.f15186d;
            if (bVar != null) {
                MenuBuilder gVar = MenuItemImpl.this.f15170n;
                gVar.f15133h = true;
                gVar.mo6664q(true);
            }
        }
    }

    /* compiled from: MenuItemWrapperICS.java */
    /* renamed from: tencent.o.j$c */
    /* loaded from: classes.dex */
    public static class C3577c extends FrameLayout implements CollapsibleActionView {

        /* renamed from: a */
        public final android.view.CollapsibleActionView f15187a;

        public C3577c(View view) {
            super(view.getContext());
            this.f15187a = (android.view.CollapsibleActionView) view;
            addView(view);
        }

        @Override // tencent.p426n.CollapsibleActionView
        /* renamed from: c */
        public void mo6637c() {
            this.f15187a.onActionViewExpanded();
        }

        @Override // tencent.p426n.CollapsibleActionView
        /* renamed from: e */
        public void mo6636e() {
            this.f15187a.onActionViewCollapsed();
        }
    }

    /* compiled from: MenuItemWrapperICS.java */
    /* renamed from: tencent.o.j$d */
    /* loaded from: classes.dex */
    public class MenuItem$OnActionExpandListenerC3578d implements MenuItem.OnActionExpandListener {

        /* renamed from: a */
        public final MenuItem.OnActionExpandListener f15188a;

        public MenuItem$OnActionExpandListenerC3578d(MenuItem.OnActionExpandListener onActionExpandListener) {
            this.f15188a = onActionExpandListener;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.f15188a.onMenuItemActionCollapse(MenuItemWrapperICS.this.m6682c(menuItem));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.f15188a.onMenuItemActionExpand(MenuItemWrapperICS.this.m6682c(menuItem));
        }
    }

    /* compiled from: MenuItemWrapperICS.java */
    /* renamed from: tencent.o.j$e */
    /* loaded from: classes.dex */
    public class MenuItem$OnMenuItemClickListenerC3579e implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a */
        public final MenuItem.OnMenuItemClickListener f15189a;

        public MenuItem$OnMenuItemClickListenerC3579e(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            this.f15189a = onMenuItemClickListener;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            return this.f15189a.onMenuItemClick(MenuItemWrapperICS.this.m6682c(menuItem));
        }
    }

    public MenuItemWrapperICS(Context context, SupportMenuItem bVar) {
        super(context);
        if (bVar != null) {
            this.f15183d = bVar;
            return;
        }
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return this.f15183d.collapseActionView();
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return this.f15183d.expandActionView();
    }

    @Override // android.view.MenuItem
    public android.view.ActionProvider getActionProvider() {
        tencent.p458o0.ActionProvider b = this.f15183d.mo6650b();
        if (b instanceof C3575a) {
            return ((C3575a) b).f15185c;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View actionView = this.f15183d.getActionView();
        return actionView instanceof C3577c ? (View) ((C3577c) actionView).f15187a : actionView;
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f15183d.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f15183d.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f15183d.getContentDescription();
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f15183d.getGroupId();
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f15183d.getIcon();
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f15183d.getIconTintList();
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f15183d.getIconTintMode();
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f15183d.getIntent();
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f15183d.getItemId();
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f15183d.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.f15183d.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f15183d.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f15183d.getOrder();
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return m6681d(this.f15183d.getSubMenu());
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f15183d.getTitle();
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.f15183d.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f15183d.getTooltipText();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f15183d.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f15183d.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return this.f15183d.isCheckable();
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return this.f15183d.isChecked();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.f15183d.isEnabled();
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return this.f15183d.isVisible();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(android.view.ActionProvider actionProvider) {
        ActionProvider$VisibilityListenerC3576b bVar = new ActionProvider$VisibilityListenerC3576b(this, this.f15077a, actionProvider);
        SupportMenuItem bVar2 = this.f15183d;
        if (actionProvider == null) {
            bVar = null;
        }
        bVar2.mo6651a(bVar);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        if (view instanceof android.view.CollapsibleActionView) {
            view = new C3577c(view);
        }
        this.f15183d.setActionView(view);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.f15183d.setAlphabeticShortcut(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.f15183d.setCheckable(z);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.f15183d.setChecked(z);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.f15183d.mo12773setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.f15183d.setEnabled(z);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f15183d.setIcon(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f15183d.setIconTintList(colorStateList);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f15183d.setIconTintMode(mode);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f15183d.setIntent(intent);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this.f15183d.setNumericShortcut(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f15183d.setOnActionExpandListener(onActionExpandListener != null ? new MenuItem$OnActionExpandListenerC3578d(onActionExpandListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f15183d.setOnMenuItemClickListener(onMenuItemClickListener != null ? new MenuItem$OnMenuItemClickListenerC3579e(onMenuItemClickListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f15183d.setShortcut(c, c2);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i) {
        this.f15183d.setShowAsAction(i);
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i) {
        this.f15183d.setShowAsActionFlags(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f15183d.setTitle(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f15183d.setTitleCondensed(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.f15183d.mo12774setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        return this.f15183d.setVisible(z);
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        this.f15183d.setAlphabeticShortcut(c, i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f15183d.setIcon(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        this.f15183d.setNumericShortcut(c, i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f15183d.setShortcut(c, c2, i, i2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.f15183d.setTitle(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i) {
        this.f15183d.setActionView(i);
        View actionView = this.f15183d.getActionView();
        if (actionView instanceof android.view.CollapsibleActionView) {
            this.f15183d.setActionView(new C3577c(actionView));
        }
        return this;
    }
}
