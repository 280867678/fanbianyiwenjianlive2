package tencent.p373l8;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import tencent.p457o.MenuBuilder;
import tencent.p457o.MenuItemImpl;
import tencent.p583s1.outline;

/* renamed from: tencent.l8.a */
/* loaded from: classes.dex */
public final class NavigationBarMenu extends MenuBuilder {

    /* renamed from: A */
    public final int f13238A;

    /* renamed from: z */
    public final Class<?> f13239z;

    public NavigationBarMenu(Context context, Class<?> cls, int i) {
        super(context);
        this.f13239z = cls;
        this.f13238A = i;
    }

    @Override // tencent.p457o.MenuBuilder
    /* renamed from: a */
    public MenuItem mo6672a(int i, int i2, int i3, CharSequence charSequence) {
        if (size() + 1 <= this.f13238A) {
            m6673B();
            MenuItem a = super.mo6672a(i, i2, i3, charSequence);
            ((MenuItemImpl) a).m6641k(true);
            m6674A();
            return a;
        }
        String simpleName = this.f13239z.getSimpleName();
        StringBuilder W = outline.m3643W("Maximum number of items supported by ", simpleName, " is ");
        W.append(this.f13238A);
        W.append(". Limit can be checked with ");
        W.append(simpleName);
        W.append("#getMaxItemCount()");
        throw new IllegalArgumentException(W.toString());
    }

    @Override // tencent.p457o.MenuBuilder, android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.f13239z.getSimpleName() + " does not support submenus");
    }
}
