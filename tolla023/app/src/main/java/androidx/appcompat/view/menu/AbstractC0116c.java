package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import p006b.p020d.C0947g;
import p006b.p028g.p030e.p031a.AbstractMenuItemC1042b;
import p006b.p028g.p030e.p031a.AbstractSubMenuC1043c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.view.menu.c */
/* loaded from: classes.dex */
public abstract class AbstractC0116c {

    /* renamed from: a */
    final Context f479a;

    /* renamed from: b */
    private C0947g<AbstractMenuItemC1042b, MenuItem> f480b;

    /* renamed from: c */
    private C0947g<AbstractSubMenuC1043c, SubMenu> f481c;

    public AbstractC0116c(Context context) {
        this.f479a = context;
    }

    /* renamed from: c */
    public final MenuItem m27251c(MenuItem menuItem) {
        if (menuItem instanceof AbstractMenuItemC1042b) {
            AbstractMenuItemC1042b abstractMenuItemC1042b = (AbstractMenuItemC1042b) menuItem;
            if (this.f480b == null) {
                this.f480b = new C0947g<>();
            }
            MenuItem menuItem2 = this.f480b.get(menuItem);
            if (menuItem2 != null) {
                return menuItem2;
            }
            MenuItemC0132j menuItemC0132j = new MenuItemC0132j(this.f479a, abstractMenuItemC1042b);
            this.f480b.put(abstractMenuItemC1042b, menuItemC0132j);
            return menuItemC0132j;
        }
        return menuItem;
    }

    /* renamed from: d */
    public final SubMenu m27250d(SubMenu subMenu) {
        if (subMenu instanceof AbstractSubMenuC1043c) {
            AbstractSubMenuC1043c abstractSubMenuC1043c = (AbstractSubMenuC1043c) subMenu;
            if (this.f481c == null) {
                this.f481c = new C0947g<>();
            }
            SubMenu subMenu2 = this.f481c.get(abstractSubMenuC1043c);
            if (subMenu2 != null) {
                return subMenu2;
            }
            SubMenuC0151s subMenuC0151s = new SubMenuC0151s(this.f479a, abstractSubMenuC1043c);
            this.f481c.put(abstractSubMenuC1043c, subMenuC0151s);
            return subMenuC0151s;
        }
        return subMenu;
    }

    /* renamed from: e */
    public final void m27249e() {
        C0947g<AbstractMenuItemC1042b, MenuItem> c0947g = this.f480b;
        if (c0947g != null) {
            c0947g.clear();
        }
        C0947g<AbstractSubMenuC1043c, SubMenu> c0947g2 = this.f481c;
        if (c0947g2 != null) {
            c0947g2.clear();
        }
    }

    /* renamed from: f */
    public final void m27248f(int i) {
        if (this.f480b == null) {
            return;
        }
        int i2 = 0;
        while (i2 < this.f480b.size()) {
            if (this.f480b.m23573i(i2).getGroupId() == i) {
                this.f480b.mo13899k(i2);
                i2--;
            }
            i2++;
        }
    }

    /* renamed from: g */
    public final void m27247g(int i) {
        if (this.f480b == null) {
            return;
        }
        for (int i2 = 0; i2 < this.f480b.size(); i2++) {
            if (this.f480b.m23573i(i2).getItemId() == i) {
                this.f480b.mo13899k(i2);
                return;
            }
        }
    }
}
