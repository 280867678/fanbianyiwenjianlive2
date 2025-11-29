package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuBuilder;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.view.menu.r */
/* loaded from: classes.dex */
public class SubMenuBuilder extends MenuBuilder implements SubMenu {

    /* renamed from: j */
    private MenuBuilder f903j;

    /* renamed from: k */
    private MenuItemImpl f904k;

    public SubMenuBuilder(Context context, MenuBuilder fVar, MenuItemImpl iVar) {
        super(context);
        this.f903j = fVar;
        this.f904k = iVar;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f903j.setQwertyMode(z);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: d */
    public boolean mo38189d() {
        return this.f903j.mo38189d();
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: a */
    public void mo38192a(boolean z) {
        this.f903j.mo38192a(z);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: e */
    public boolean mo38187e() {
        return this.f903j.mo38187e();
    }

    /* renamed from: u */
    public Menu m38185u() {
        return this.f903j;
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f904k;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: a */
    public void mo38194a(MenuBuilder.AbstractC0150a aVar) {
        this.f903j.mo38194a(aVar);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: r */
    public MenuBuilder mo38186r() {
        return this.f903j.mo38186r();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: a */
    public boolean mo38193a(MenuBuilder fVar, MenuItem menuItem) {
        return super.mo38193a(fVar, menuItem) || this.f903j.mo38193a(fVar, menuItem);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f904k.setIcon(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        this.f904k.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.m38305a(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        return (SubMenu) super.m38276f(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.m38294a(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        return (SubMenu) super.m38280e(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.m38299a(view);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: c */
    public boolean mo38190c(MenuItemImpl iVar) {
        return this.f903j.mo38190c(iVar);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: d */
    public boolean mo38188d(MenuItemImpl iVar) {
        return this.f903j.mo38188d(iVar);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: a */
    public String mo38195a() {
        MenuItemImpl iVar = this.f904k;
        int itemId = iVar != null ? iVar.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.mo38195a() + ":" + itemId;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, androidx.core.p023d.p024a.SupportMenu, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f903j.setGroupDividerEnabled(z);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: b */
    public boolean mo38191b() {
        return this.f903j.mo38191b();
    }
}
