package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import p006b.p020d.C0921g;
import p006b.p028g.p030e.p031a.AbstractMenuItemC1016b;
import p006b.p028g.p030e.p031a.AbstractSubMenuC1017c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.view.menu.c */
/* loaded from: classes.dex */
public abstract class AbstractC0106c {

    /* renamed from: a */
    final Context f479a;

    /* renamed from: b */
    private C0921g<AbstractMenuItemC1016b, MenuItem> f480b;

    /* renamed from: c */
    private C0921g<AbstractSubMenuC1017c, SubMenu> f481c;

    public AbstractC0106c(Context context) {
        this.f479a = context;
    }

    /* renamed from: c */
    public final MenuItem mo553c(MenuItem menuItem) {
        if (menuItem instanceof AbstractMenuItemC1016b) {
            AbstractMenuItemC1016b abstractMenuItemC1016b = (AbstractMenuItemC1016b) menuItem;
            if (this.f480b == null) {
                this.f480b = new C0921g<>();
            }
            MenuItem menuItem2 = this.f480b.get(menuItem);
            if (menuItem2 != null) {
                return menuItem2;
            }
            MenuItemC0122j menuItemC0122j = new MenuItemC0122j(this.f479a, abstractMenuItemC1016b);
            this.f480b.put(abstractMenuItemC1016b, menuItemC0122j);
            return menuItemC0122j;
        }
        return menuItem;
    }

    /* renamed from: d */
    public final SubMenu mo554d(SubMenu subMenu) {
        if (subMenu instanceof AbstractSubMenuC1017c) {
            AbstractSubMenuC1017c abstractSubMenuC1017c = (AbstractSubMenuC1017c) subMenu;
            if (this.f481c == null) {
                this.f481c = new C0921g<>();
            }
            SubMenu subMenu2 = this.f481c.get(abstractSubMenuC1017c);
            if (subMenu2 != null) {
                return subMenu2;
            }
            SubMenuC0141s subMenuC0141s = new SubMenuC0141s(this.f479a, abstractSubMenuC1017c);
            this.f481c.put(abstractSubMenuC1017c, subMenuC0141s);
            return subMenuC0141s;
        }
        return subMenu;
    }

    /* renamed from: e */
    public final void mo555e() {
        C0921g<AbstractMenuItemC1016b, MenuItem> c0921g = this.f480b;
        if (c0921g != null) {
            c0921g.clear();
        }
        C0921g<AbstractSubMenuC1017c, SubMenu> c0921g2 = this.f481c;
        if (c0921g2 != null) {
            c0921g2.clear();
        }
    }

    /* renamed from: f */
    public final void mo556f(int i) {
        if (this.f480b == null) {
            return;
        }
        int i2 = 0;
        while (i2 < this.f480b.size()) {
            if (this.f480b.mo5384i(i2).getGroupId() == i) {
                this.f480b.mo5387k(i2);
                i2--;
            }
            i2++;
        }
    }

    /* renamed from: g */
    public final void mo557g(int i) {
        if (this.f480b == null) {
            return;
        }
        for (int i2 = 0; i2 < this.f480b.size(); i2++) {
            if (this.f480b.mo5384i(i2).getItemId() == i) {
                this.f480b.mo5387k(i2);
                return;
            }
        }
    }
}
