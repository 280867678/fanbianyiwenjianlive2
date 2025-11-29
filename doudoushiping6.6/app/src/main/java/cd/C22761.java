package cd;

import android.content.Context;
import android.os.Build;
import android.support.annotation.RestrictTo;
import android.support.p019v4.internal.view.SupportMenu;
import android.support.p019v4.internal.view.SupportMenuItem;
import android.support.p019v4.internal.view.SupportSubMenu;
import android.support.p022v7.view.menu.MenuItemWrapperICS;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̖̙̗̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C22761 {
    private C22761() {
    }

    /* renamed from: ̗ */
    public static Menu m69108(Context context, SupportMenu supportMenu) {
        return new MenuC22760(context, supportMenu);
    }

    /* renamed from: ̗ */
    public static MenuItem m69107(Context context, SupportMenuItem supportMenuItem) {
        if (Build.VERSION.SDK_INT >= 16) {
            return new C22748(context, supportMenuItem);
        }
        return new MenuItemWrapperICS(context, supportMenuItem);
    }

    /* renamed from: ̗ */
    public static SubMenu m69106(Context context, SupportSubMenu supportSubMenu) {
        return new SubMenuC22768(context, supportSubMenu);
    }
}
