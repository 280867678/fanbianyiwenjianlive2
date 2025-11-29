package android.support.p036v7.view.menu;

import android.content.Context;
import android.os.Build;
import android.support.p025v4.p026a.p027a.SupportMenu;
import android.support.p025v4.p026a.p027a.SupportMenuItem;
import android.support.p025v4.p026a.p027a.SupportSubMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

/* renamed from: android.support.v7.view.menu.q */
/* loaded from: classes.dex */
public final class MenuWrapperFactory {
    /* renamed from: a */
    public static Menu m22906a(Context context, SupportMenu aVar) {
        return new MenuWrapperICS(context, aVar);
    }

    /* renamed from: a */
    public static MenuItem m22905a(Context context, SupportMenuItem bVar) {
        if (Build.VERSION.SDK_INT >= 16) {
            return new MenuItemWrapperJB(context, bVar);
        }
        return new MenuItemWrapperICS(context, bVar);
    }

    /* renamed from: a */
    public static SubMenu m22904a(Context context, SupportSubMenu cVar) {
        return new SubMenuWrapperICS(context, cVar);
    }
}
