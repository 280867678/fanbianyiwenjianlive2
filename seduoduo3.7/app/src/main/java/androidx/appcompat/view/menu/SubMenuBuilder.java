package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.MenuBuilder;

/* loaded from: classes.dex */
public class SubMenuBuilder extends MenuBuilder implements SubMenu {

    /* renamed from: B */
    public MenuBuilder f784B;

    /* renamed from: C */
    public MenuItemImpl f785C;

    public SubMenuBuilder(Context context, MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        super(context);
        this.f784B = menuBuilder;
        this.f785C = menuItemImpl;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: a */
    public void mo42204a(MenuBuilder.Callback callback) {
        this.f784B.mo42204a(callback);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: b */
    public boolean mo42201b(MenuItemImpl menuItemImpl) {
        return this.f784B.mo42201b(menuItemImpl);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: d */
    public String mo42200d() {
        MenuItemImpl menuItemImpl = this.f785C;
        int itemId = menuItemImpl != null ? menuItemImpl.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.mo42200d() + ":" + itemId;
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f785C;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: m */
    public MenuBuilder mo42199m() {
        return this.f784B.mo42199m();
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: o */
    public boolean mo42198o() {
        return this.f784B.mo42198o();
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: p */
    public boolean mo42197p() {
        return this.f784B.mo42197p();
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: q */
    public boolean mo42196q() {
        return this.f784B.mo42196q();
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f784B.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        super.m42302a(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        super.m42293a(charSequence);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        super.m42297a(view);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f785C.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f784B.setQwertyMode(z);
    }

    /* renamed from: t */
    public Menu m42195t() {
        return this.f784B;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: a */
    public boolean mo42203a(@NonNull MenuBuilder menuBuilder, @NonNull MenuItem menuItem) {
        return super.mo42203a(menuBuilder, menuItem) || this.f784B.mo42203a(menuBuilder, menuItem);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        super.m42275e(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        super.m42271f(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        this.f785C.setIcon(i);
        return this;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    /* renamed from: a */
    public boolean mo42202a(MenuItemImpl menuItemImpl) {
        return this.f784B.mo42202a(menuItemImpl);
    }
}
