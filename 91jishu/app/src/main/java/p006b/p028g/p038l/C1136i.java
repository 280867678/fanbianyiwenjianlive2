package p006b.p028g.p038l;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import p006b.p028g.p030e.p031a.AbstractMenuItemC1034b;

/* renamed from: b.g.l.i */
/* loaded from: classes.dex */
public final class C1136i {
    /* renamed from: a */
    public static MenuItem m21648a(MenuItem menuItem, AbstractC1089b abstractC1089b) {
        if (menuItem instanceof AbstractMenuItemC1034b) {
            return ((AbstractMenuItemC1034b) menuItem).mo21950a(abstractC1089b);
        }
        Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
        return menuItem;
    }

    /* renamed from: b */
    public static void m21647b(MenuItem menuItem, char c, int i) {
        if (menuItem instanceof AbstractMenuItemC1034b) {
            ((AbstractMenuItemC1034b) menuItem).setAlphabeticShortcut(c, i);
        } else if (Build.VERSION.SDK_INT < 26) {
        } else {
            menuItem.setAlphabeticShortcut(c, i);
        }
    }

    /* renamed from: c */
    public static void m21646c(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof AbstractMenuItemC1034b) {
            ((AbstractMenuItemC1034b) menuItem).mo26564setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT < 26) {
        } else {
            menuItem.setContentDescription(charSequence);
        }
    }

    /* renamed from: d */
    public static void m21645d(MenuItem menuItem, ColorStateList colorStateList) {
        if (menuItem instanceof AbstractMenuItemC1034b) {
            ((AbstractMenuItemC1034b) menuItem).setIconTintList(colorStateList);
        } else if (Build.VERSION.SDK_INT < 26) {
        } else {
            menuItem.setIconTintList(colorStateList);
        }
    }

    /* renamed from: e */
    public static void m21644e(MenuItem menuItem, PorterDuff.Mode mode) {
        if (menuItem instanceof AbstractMenuItemC1034b) {
            ((AbstractMenuItemC1034b) menuItem).setIconTintMode(mode);
        } else if (Build.VERSION.SDK_INT < 26) {
        } else {
            menuItem.setIconTintMode(mode);
        }
    }

    /* renamed from: f */
    public static void m21643f(MenuItem menuItem, char c, int i) {
        if (menuItem instanceof AbstractMenuItemC1034b) {
            ((AbstractMenuItemC1034b) menuItem).setNumericShortcut(c, i);
        } else if (Build.VERSION.SDK_INT < 26) {
        } else {
            menuItem.setNumericShortcut(c, i);
        }
    }

    /* renamed from: g */
    public static void m21642g(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof AbstractMenuItemC1034b) {
            ((AbstractMenuItemC1034b) menuItem).mo26565setTooltipText(charSequence);
        } else if (Build.VERSION.SDK_INT < 26) {
        } else {
            menuItem.setTooltipText(charSequence);
        }
    }
}
