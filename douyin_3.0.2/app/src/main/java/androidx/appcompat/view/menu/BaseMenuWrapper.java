package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.core.p023d.p024a.SupportMenuItem;
import androidx.core.p023d.p024a.SupportSubMenu;
import androidx.p013b.ArrayMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.view.menu.c */
/* loaded from: classes.dex */
public abstract class BaseMenuWrapper {

    /* renamed from: a */
    final Context f752a;

    /* renamed from: b */
    private Map<SupportMenuItem, MenuItem> f753b;

    /* renamed from: c */
    private Map<SupportSubMenu, SubMenu> f754c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BaseMenuWrapper(Context context) {
        this.f752a = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final MenuItem m38327a(MenuItem menuItem) {
        if (!(menuItem instanceof SupportMenuItem)) {
            return menuItem;
        }
        SupportMenuItem bVar = (SupportMenuItem) menuItem;
        if (this.f753b == null) {
            this.f753b = new ArrayMap();
        }
        MenuItem menuItem2 = this.f753b.get(menuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemWrapperICS jVar = new MenuItemWrapperICS(this.f752a, bVar);
        this.f753b.put(bVar, jVar);
        return jVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final SubMenu m38326a(SubMenu subMenu) {
        if (!(subMenu instanceof SupportSubMenu)) {
            return subMenu;
        }
        SupportSubMenu cVar = (SupportSubMenu) subMenu;
        if (this.f754c == null) {
            this.f754c = new ArrayMap();
        }
        SubMenu subMenu2 = this.f754c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        SubMenuWrapperICS sVar = new SubMenuWrapperICS(this.f752a, cVar);
        this.f754c.put(cVar, sVar);
        return sVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m38329a() {
        Map<SupportMenuItem, MenuItem> map = this.f753b;
        if (map != null) {
            map.clear();
        }
        Map<SupportSubMenu, SubMenu> map2 = this.f754c;
        if (map2 != null) {
            map2.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m38328a(int i) {
        Map<SupportMenuItem, MenuItem> map = this.f753b;
        if (map != null) {
            Iterator<SupportMenuItem> it = map.keySet().iterator();
            while (it.hasNext()) {
                if (i == it.next().getGroupId()) {
                    it.remove();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m38325b(int i) {
        Map<SupportMenuItem, MenuItem> map = this.f753b;
        if (map != null) {
            Iterator<SupportMenuItem> it = map.keySet().iterator();
            while (it.hasNext()) {
                if (i == it.next().getItemId()) {
                    it.remove();
                    return;
                }
            }
        }
    }
}
