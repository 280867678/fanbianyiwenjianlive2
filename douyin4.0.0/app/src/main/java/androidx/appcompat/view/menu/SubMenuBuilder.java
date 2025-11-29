package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuBuilder;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.view.menu.r */
/* loaded from: classes.dex */
public class SubMenuBuilder extends MenuBuilder implements SubMenu {

    /* renamed from: j */
    private MenuBuilder f896j;

    /* renamed from: k */
    private MenuItemImpl f897k;

    public SubMenuBuilder(Context context, MenuBuilder fVar, MenuItemImpl iVar) {
        super(context);
        this.f896j = fVar;
        this.f897k = iVar;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f896j.setQwertyMode(z);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: d */
    public boolean mo43113d() {
        return this.f896j.mo43113d();
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: a */
    public void mo43116a(boolean z) {
        this.f896j.mo43116a(z);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: e */
    public boolean mo43111e() {
        return this.f896j.mo43111e();
    }

    /* renamed from: u */
    public Menu m43109u() {
        return this.f896j;
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f897k;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: a */
    public void mo43118a(MenuBuilder.AbstractC0154a aVar) {
        this.f896j.mo43118a(aVar);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: r */
    public MenuBuilder mo43110r() {
        return this.f896j.mo43110r();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: a */
    public boolean mo43117a(@NonNull MenuBuilder fVar, @NonNull MenuItem menuItem) {
        return super.mo43117a(fVar, menuItem) || this.f896j.mo43117a(fVar, menuItem);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f897k.setIcon(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        this.f897k.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.m43229a(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        return (SubMenu) super.m43200f(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.m43218a(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        return (SubMenu) super.m43204e(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.m43223a(view);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: c */
    public boolean mo43114c(MenuItemImpl iVar) {
        return this.f896j.mo43114c(iVar);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: d */
    public boolean mo43112d(MenuItemImpl iVar) {
        return this.f896j.mo43112d(iVar);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: a */
    public String mo43119a() {
        MenuItemImpl iVar = this.f897k;
        int itemId = iVar != null ? iVar.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.mo43119a() + ":" + itemId;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, androidx.core.p026d.p027a.SupportMenu, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f896j.setGroupDividerEnabled(z);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: b */
    public boolean mo43115b() {
        return this.f896j.mo43115b();
    }
}
