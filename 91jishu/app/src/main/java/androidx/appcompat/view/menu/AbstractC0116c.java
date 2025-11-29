package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import p006b.p020d.C0939g;
import p006b.p028g.p030e.p031a.AbstractMenuItemC1034b;
import p006b.p028g.p030e.p031a.AbstractSubMenuC1035c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.view.menu.c */
/* loaded from: classes.dex */
public abstract class AbstractC0116c {

    /* renamed from: a */
    final Context f479a;

    /* renamed from: b */
    private C0939g<AbstractMenuItemC1034b, MenuItem> f480b;

    /* renamed from: c */
    private C0939g<AbstractSubMenuC1035c, SubMenu> f481c;

    public AbstractC0116c(Context context) {
        this.f479a = context;
    }

    /* renamed from: c */
    public final MenuItem m26216c(MenuItem menuItem) {
        if (menuItem instanceof AbstractMenuItemC1034b) {
            AbstractMenuItemC1034b abstractMenuItemC1034b = (AbstractMenuItemC1034b) menuItem;
            if (this.f480b == null) {
                this.f480b = new C0939g<>();
            }
            MenuItem menuItem2 = this.f480b.get(menuItem);
            if (menuItem2 != null) {
                return menuItem2;
            }
            MenuItemC0132j menuItemC0132j = new MenuItemC0132j(this.f479a, abstractMenuItemC1034b);
            this.f480b.put(abstractMenuItemC1034b, menuItemC0132j);
            return menuItemC0132j;
        }
        return menuItem;
    }

    /* renamed from: d */
    public final SubMenu m26215d(SubMenu subMenu) {
        if (subMenu instanceof AbstractSubMenuC1035c) {
            AbstractSubMenuC1035c abstractSubMenuC1035c = (AbstractSubMenuC1035c) subMenu;
            if (this.f481c == null) {
                this.f481c = new C0939g<>();
            }
            SubMenu subMenu2 = this.f481c.get(abstractSubMenuC1035c);
            if (subMenu2 != null) {
                return subMenu2;
            }
            SubMenuC0151s subMenuC0151s = new SubMenuC0151s(this.f479a, abstractSubMenuC1035c);
            this.f481c.put(abstractSubMenuC1035c, subMenuC0151s);
            return subMenuC0151s;
        }
        return subMenu;
    }

    /* renamed from: e */
    public final void m26214e() {
        C0939g<AbstractMenuItemC1034b, MenuItem> c0939g = this.f480b;
        if (c0939g != null) {
            c0939g.clear();
        }
        C0939g<AbstractSubMenuC1035c, SubMenu> c0939g2 = this.f481c;
        if (c0939g2 != null) {
            c0939g2.clear();
        }
    }

    /* renamed from: f */
    public final void m26213f(int i) {
        if (this.f480b == null) {
            return;
        }
        int i2 = 0;
        while (i2 < this.f480b.size()) {
            if (this.f480b.m22528i(i2).getGroupId() == i) {
                this.f480b.mo12988k(i2);
                i2--;
            }
            i2++;
        }
    }

    /* renamed from: g */
    public final void m26212g(int i) {
        if (this.f480b == null) {
            return;
        }
        for (int i2 = 0; i2 < this.f480b.size(); i2++) {
            if (this.f480b.m22528i(i2).getItemId() == i) {
                this.f480b.mo12988k(i2);
                return;
            }
        }
    }
}
