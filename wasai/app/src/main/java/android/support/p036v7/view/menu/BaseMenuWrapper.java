package android.support.p036v7.view.menu;

import android.content.Context;
import android.support.p025v4.p026a.p027a.SupportMenuItem;
import android.support.p025v4.p026a.p027a.SupportSubMenu;
import android.support.p025v4.p033f.ArrayMap;
import android.view.MenuItem;
import android.view.SubMenu;
import java.util.Iterator;
import java.util.Map;

/* renamed from: android.support.v7.view.menu.c */
/* loaded from: classes.dex */
abstract class BaseMenuWrapper<T> extends BaseWrapper<T> {

    /* renamed from: a */
    final Context f3172a;

    /* renamed from: c */
    private Map<SupportMenuItem, MenuItem> f3173c;

    /* renamed from: d */
    private Map<SupportSubMenu, SubMenu> f3174d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BaseMenuWrapper(Context context, T t) {
        super(t);
        this.f3172a = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final MenuItem m23037a(MenuItem menuItem) {
        if (!(menuItem instanceof SupportMenuItem)) {
            return menuItem;
        }
        SupportMenuItem bVar = (SupportMenuItem) menuItem;
        if (this.f3173c == null) {
            this.f3173c = new ArrayMap();
        }
        MenuItem menuItem2 = this.f3173c.get(menuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItem a = MenuWrapperFactory.m22905a(this.f3172a, bVar);
        this.f3173c.put(bVar, a);
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final SubMenu m23036a(SubMenu subMenu) {
        if (!(subMenu instanceof SupportSubMenu)) {
            return subMenu;
        }
        SupportSubMenu cVar = (SupportSubMenu) subMenu;
        if (this.f3174d == null) {
            this.f3174d = new ArrayMap();
        }
        SubMenu subMenu2 = this.f3174d.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        SubMenu a = MenuWrapperFactory.m22904a(this.f3172a, cVar);
        this.f3174d.put(cVar, a);
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m23039a() {
        Map<SupportMenuItem, MenuItem> map = this.f3173c;
        if (map != null) {
            map.clear();
        }
        Map<SupportSubMenu, SubMenu> map2 = this.f3174d;
        if (map2 != null) {
            map2.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m23038a(int i) {
        Map<SupportMenuItem, MenuItem> map = this.f3173c;
        if (map != null) {
            Iterator<SupportMenuItem> it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                if (i == it2.next().getGroupId()) {
                    it2.remove();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m23035b(int i) {
        Map<SupportMenuItem, MenuItem> map = this.f3173c;
        if (map != null) {
            Iterator<SupportMenuItem> it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                if (i == it2.next().getItemId()) {
                    it2.remove();
                    return;
                }
            }
        }
    }
}
