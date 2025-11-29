package tencent.p457o;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import tencent.p303j0.SupportMenuItem;
import tencent.p303j0.SupportSubMenu;
import tencent.p643u.SimpleArrayMap;

/* renamed from: tencent.o.c */
/* loaded from: classes.dex */
public abstract class BaseMenuWrapper {

    /* renamed from: a */
    public final Context f15077a;

    /* renamed from: b */
    public SimpleArrayMap<SupportMenuItem, MenuItem> f15078b;

    /* renamed from: c */
    public SimpleArrayMap<SupportSubMenu, SubMenu> f15079c;

    public BaseMenuWrapper(Context context) {
        this.f15077a = context;
    }

    /* renamed from: c */
    public final MenuItem m6682c(MenuItem menuItem) {
        if (!(menuItem instanceof SupportMenuItem)) {
            return menuItem;
        }
        SupportMenuItem bVar = (SupportMenuItem) menuItem;
        if (this.f15078b == null) {
            this.f15078b = new SimpleArrayMap<>();
        }
        MenuItem orDefault = this.f15078b.getOrDefault(menuItem, null);
        if (orDefault != null) {
            return orDefault;
        }
        MenuItemWrapperICS jVar = new MenuItemWrapperICS(this.f15077a, bVar);
        this.f15078b.put(bVar, jVar);
        return jVar;
    }

    /* renamed from: d */
    public final SubMenu m6681d(SubMenu subMenu) {
        if (!(subMenu instanceof SupportSubMenu)) {
            return subMenu;
        }
        SupportSubMenu cVar = (SupportSubMenu) subMenu;
        if (this.f15079c == null) {
            this.f15079c = new SimpleArrayMap<>();
        }
        SubMenu subMenu2 = this.f15079c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        SubMenuWrapperICS sVar = new SubMenuWrapperICS(this.f15077a, cVar);
        this.f15079c.put(cVar, sVar);
        return sVar;
    }
}
