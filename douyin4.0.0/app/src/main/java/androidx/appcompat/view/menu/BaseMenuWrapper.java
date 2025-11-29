package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.core.p026d.p027a.SupportMenuItem;
import androidx.core.p026d.p027a.SupportSubMenu;
import androidx.p013b.SimpleArrayMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.view.menu.c */
/* loaded from: classes.dex */
public abstract class BaseMenuWrapper {

    /* renamed from: a */
    final Context f746a;

    /* renamed from: b */
    private SimpleArrayMap<SupportMenuItem, MenuItem> f747b;

    /* renamed from: c */
    private SimpleArrayMap<SupportSubMenu, SubMenu> f748c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BaseMenuWrapper(Context context) {
        this.f746a = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final MenuItem m43251a(MenuItem menuItem) {
        if (!(menuItem instanceof SupportMenuItem)) {
            return menuItem;
        }
        SupportMenuItem bVar = (SupportMenuItem) menuItem;
        if (this.f747b == null) {
            this.f747b = new SimpleArrayMap<>();
        }
        MenuItem menuItem2 = this.f747b.get(menuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemWrapperICS jVar = new MenuItemWrapperICS(this.f746a, bVar);
        this.f747b.put(bVar, jVar);
        return jVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final SubMenu m43250a(SubMenu subMenu) {
        if (!(subMenu instanceof SupportSubMenu)) {
            return subMenu;
        }
        SupportSubMenu cVar = (SupportSubMenu) subMenu;
        if (this.f748c == null) {
            this.f748c = new SimpleArrayMap<>();
        }
        SubMenu subMenu2 = this.f748c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        SubMenuWrapperICS sVar = new SubMenuWrapperICS(this.f746a, cVar);
        this.f748c.put(cVar, sVar);
        return sVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m43253a() {
        SimpleArrayMap<SupportMenuItem, MenuItem> iVar = this.f747b;
        if (iVar != null) {
            iVar.clear();
        }
        SimpleArrayMap<SupportSubMenu, SubMenu> iVar2 = this.f748c;
        if (iVar2 != null) {
            iVar2.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m43252a(int i) {
        if (this.f747b != null) {
            int i2 = 0;
            while (i2 < this.f747b.size()) {
                if (this.f747b.m42201b(i2).getGroupId() == i) {
                    this.f747b.mo27354d(i2);
                    i2--;
                }
                i2++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m43249b(int i) {
        if (this.f747b != null) {
            for (int i2 = 0; i2 < this.f747b.size(); i2++) {
                if (this.f747b.m42201b(i2).getItemId() == i) {
                    this.f747b.mo27354d(i2);
                    return;
                }
            }
        }
    }
}
