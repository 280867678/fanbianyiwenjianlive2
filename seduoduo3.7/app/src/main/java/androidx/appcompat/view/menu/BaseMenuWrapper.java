package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.collection.SimpleArrayMap;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.internal.view.SupportSubMenu;

/* loaded from: classes.dex */
public abstract class BaseMenuWrapper {

    /* renamed from: a */
    public final Context f607a;

    /* renamed from: b */
    public SimpleArrayMap<SupportMenuItem, MenuItem> f608b;

    /* renamed from: c */
    public SimpleArrayMap<SupportSubMenu, SubMenu> f609c;

    public BaseMenuWrapper(Context context) {
        this.f607a = context;
    }

    /* renamed from: a */
    public final MenuItem m42335a(MenuItem menuItem) {
        if (!(menuItem instanceof SupportMenuItem)) {
            return menuItem;
        }
        SupportMenuItem supportMenuItem = (SupportMenuItem) menuItem;
        if (this.f608b == null) {
            this.f608b = new SimpleArrayMap<>();
        }
        MenuItem menuItem2 = this.f608b.get(menuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemWrapperICS menuItemWrapperICS = new MenuItemWrapperICS(this.f607a, supportMenuItem);
        this.f608b.put(supportMenuItem, menuItemWrapperICS);
        return menuItemWrapperICS;
    }

    /* renamed from: b */
    public final void m42333b() {
        SimpleArrayMap<SupportMenuItem, MenuItem> simpleArrayMap = this.f608b;
        if (simpleArrayMap != null) {
            simpleArrayMap.clear();
        }
        SimpleArrayMap<SupportSubMenu, SubMenu> simpleArrayMap2 = this.f609c;
        if (simpleArrayMap2 != null) {
            simpleArrayMap2.clear();
        }
    }

    /* renamed from: b */
    public final void m42332b(int i) {
        if (this.f608b != null) {
            for (int i2 = 0; i2 < this.f608b.size(); i2++) {
                if (this.f608b.m41422c(i2).getItemId() == i) {
                    this.f608b.mo32105d(i2);
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public final SubMenu m42334a(SubMenu subMenu) {
        if (!(subMenu instanceof SupportSubMenu)) {
            return subMenu;
        }
        SupportSubMenu supportSubMenu = (SupportSubMenu) subMenu;
        if (this.f609c == null) {
            this.f609c = new SimpleArrayMap<>();
        }
        SubMenu subMenu2 = this.f609c.get(supportSubMenu);
        if (subMenu2 != null) {
            return subMenu2;
        }
        SubMenuWrapperICS subMenuWrapperICS = new SubMenuWrapperICS(this.f607a, supportSubMenu);
        this.f609c.put(supportSubMenu, subMenuWrapperICS);
        return subMenuWrapperICS;
    }

    /* renamed from: a */
    public final void m42336a(int i) {
        if (this.f608b != null) {
            int i2 = 0;
            while (i2 < this.f608b.size()) {
                if (this.f608b.m41422c(i2).getGroupId() == i) {
                    this.f608b.mo32105d(i2);
                    i2--;
                }
                i2++;
            }
        }
    }
}
