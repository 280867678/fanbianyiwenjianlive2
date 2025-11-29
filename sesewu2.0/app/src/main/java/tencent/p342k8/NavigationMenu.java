package tencent.p342k8;

import android.content.Context;
import android.view.SubMenu;
import tencent.p457o.MenuBuilder;
import tencent.p457o.MenuItemImpl;

/* renamed from: tencent.k8.c */
/* loaded from: classes.dex */
public class NavigationMenu extends MenuBuilder {
    public NavigationMenu(Context context) {
        super(context);
    }

    @Override // tencent.p457o.MenuBuilder, android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        MenuItemImpl iVar = (MenuItemImpl) mo6672a(i, i2, i3, charSequence);
        NavigationSubMenu eVar = new NavigationSubMenu(this.f15126a, this, iVar);
        iVar.f15171o = eVar;
        eVar.setHeaderTitle(iVar.f15161e);
        return eVar;
    }
}
