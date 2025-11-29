package b.b.a.a.r;

import a.b.h.i.i;
import android.content.Context;
import android.view.SubMenu;

/* loaded from: classes.dex */
public class g extends a.b.h.i.g {
    public g(Context context) {
        super(context);
    }

    @Override // a.b.h.i.g, android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        i iVar = (i) a(i, i2, i3, charSequence);
        i iVar2 = new i(this.f243a, this, iVar);
        iVar.o = iVar2;
        iVar2.setHeaderTitle(iVar.f257e);
        return iVar2;
    }
}
