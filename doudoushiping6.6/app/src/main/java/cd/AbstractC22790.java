package cd;

import android.content.Context;
import android.support.p019v4.internal.view.SupportMenuItem;
import android.support.p019v4.internal.view.SupportSubMenu;
import android.support.p019v4.util.ArrayMap;
import android.view.MenuItem;
import android.view.SubMenu;
import java.util.Iterator;
import java.util.Map;

/* renamed from: cd.̗̗̖̖̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public abstract class AbstractC22790<T> extends C22796<T> {
    protected final Context mContext;

    /* renamed from: ̗̙̙̗̙̙̗  reason: not valid java name and contains not printable characters */
    private Map<SupportSubMenu, SubMenu> f68945;

    /* renamed from: ̗̙̙̙̗̖̖  reason: not valid java name and contains not printable characters */
    private Map<SupportMenuItem, MenuItem> f68946;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC22790(Context context, T t) {
        super(t);
        this.mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̖ */
    public final MenuItem m69099(MenuItem menuItem) {
        if (!(menuItem instanceof SupportMenuItem)) {
            return menuItem;
        }
        SupportMenuItem supportMenuItem = (SupportMenuItem) menuItem;
        if (this.f68946 == null) {
            this.f68946 = new ArrayMap();
        }
        MenuItem menuItem2 = this.f68946.get(menuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItem menuItem3 = C22761.m69107(this.mContext, supportMenuItem);
        this.f68946.put(supportMenuItem, menuItem3);
        return menuItem3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ̗ */
    public final SubMenu m69098(SubMenu subMenu) {
        if (!(subMenu instanceof SupportSubMenu)) {
            return subMenu;
        }
        SupportSubMenu supportSubMenu = (SupportSubMenu) subMenu;
        if (this.f68945 == null) {
            this.f68945 = new ArrayMap();
        }
        SubMenu subMenu2 = this.f68945.get(supportSubMenu);
        if (subMenu2 != null) {
            return subMenu2;
        }
        SubMenu subMenu3 = C22761.m69106(this.mContext, supportSubMenu);
        this.f68945.put(supportSubMenu, subMenu3);
        return subMenu3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̖̗̗̗̙  reason: not valid java name and contains not printable characters */
    public final void m73189() {
        Map<SupportMenuItem, MenuItem> map = this.f68946;
        if (map != null) {
            map.clear();
        }
        Map<SupportSubMenu, SubMenu> map2 = this.f68945;
        if (map2 != null) {
            map2.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̖̙̖̗  reason: not valid java name and contains not printable characters */
    public final void m73190(int i) {
        Map<SupportMenuItem, MenuItem> map = this.f68946;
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
    /* renamed from: ̙̙̙̖  reason: not valid java name and contains not printable characters */
    public final void m73191(int i) {
        Map<SupportMenuItem, MenuItem> map = this.f68946;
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
