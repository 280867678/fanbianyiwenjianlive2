package android.support.p036v7.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.p036v7.view.menu.MenuBuilder;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* renamed from: android.support.v7.view.menu.u */
/* loaded from: classes.dex */
public class SubMenuBuilder extends MenuBuilder implements SubMenu {

    /* renamed from: d */
    private MenuBuilder f3338d;

    /* renamed from: e */
    private MenuItemImpl f3339e;

    public SubMenuBuilder(Context context, MenuBuilder hVar, MenuItemImpl jVar) {
        super(context);
        this.f3338d = hVar;
        this.f3339e = jVar;
    }

    @Override // android.support.p036v7.view.menu.MenuBuilder, android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f3338d.setQwertyMode(z);
    }

    @Override // android.support.p036v7.view.menu.MenuBuilder
    /* renamed from: c */
    public boolean mo22890c() {
        return this.f3338d.mo22890c();
    }

    @Override // android.support.p036v7.view.menu.MenuBuilder
    /* renamed from: d */
    public boolean mo22888d() {
        return this.f3338d.mo22888d();
    }

    /* renamed from: t */
    public Menu m22885t() {
        return this.f3338d;
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f3339e;
    }

    @Override // android.support.p036v7.view.menu.MenuBuilder
    /* renamed from: a */
    public void mo22893a(MenuBuilder.AbstractC0605a aVar) {
        this.f3338d.mo22893a(aVar);
    }

    @Override // android.support.p036v7.view.menu.MenuBuilder
    /* renamed from: q */
    public MenuBuilder mo22886q() {
        return this.f3338d.mo22886q();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.support.p036v7.view.menu.MenuBuilder
    /* renamed from: a */
    public boolean mo22892a(MenuBuilder hVar, MenuItem menuItem) {
        return super.mo22892a(hVar, menuItem) || this.f3338d.mo22892a(hVar, menuItem);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f3339e.setIcon(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        this.f3339e.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.m23011a(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        return (SubMenu) super.m22987e(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.m23001a(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        return (SubMenu) super.m22990d(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.m23002a(view);
    }

    @Override // android.support.p036v7.view.menu.MenuBuilder
    /* renamed from: c */
    public boolean mo22889c(MenuItemImpl jVar) {
        return this.f3338d.mo22889c(jVar);
    }

    @Override // android.support.p036v7.view.menu.MenuBuilder
    /* renamed from: d */
    public boolean mo22887d(MenuItemImpl jVar) {
        return this.f3338d.mo22887d(jVar);
    }

    @Override // android.support.p036v7.view.menu.MenuBuilder
    /* renamed from: a */
    public String mo22894a() {
        MenuItemImpl jVar = this.f3339e;
        int itemId = jVar != null ? jVar.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.mo22894a() + ":" + itemId;
    }

    @Override // android.support.p036v7.view.menu.MenuBuilder, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f3338d.setGroupDividerEnabled(z);
    }

    @Override // android.support.p036v7.view.menu.MenuBuilder
    /* renamed from: b */
    public boolean mo22891b() {
        return this.f3338d.mo22891b();
    }
}
