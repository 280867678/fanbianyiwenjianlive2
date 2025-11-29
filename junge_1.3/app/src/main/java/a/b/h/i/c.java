package a.b.h.i;

import a.e.a;
import a.h.e.a.b;
import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    public final Context f211a;

    /* renamed from: b  reason: collision with root package name */
    public Map<b, MenuItem> f212b;

    /* renamed from: c  reason: collision with root package name */
    public Map<a.h.e.a.c, SubMenu> f213c;

    public c(Context context) {
        this.f211a = context;
    }

    public final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof b)) {
            return menuItem;
        }
        b bVar = (b) menuItem;
        if (this.f212b == null) {
            this.f212b = new a();
        }
        MenuItem menuItem2 = this.f212b.get(menuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        j jVar = new j(this.f211a, bVar);
        this.f212b.put(bVar, jVar);
        return jVar;
    }

    public final SubMenu d(SubMenu subMenu) {
        if (!(subMenu instanceof a.h.e.a.c)) {
            return subMenu;
        }
        a.h.e.a.c cVar = (a.h.e.a.c) subMenu;
        if (this.f213c == null) {
            this.f213c = new a();
        }
        SubMenu subMenu2 = this.f213c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        s sVar = new s(this.f211a, cVar);
        this.f213c.put(cVar, sVar);
        return sVar;
    }
}
