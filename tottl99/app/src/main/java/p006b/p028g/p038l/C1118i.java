package p006b.p028g.p038l;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import p006b.p028g.p030e.p031a.AbstractMenuItemC1016b;

/* renamed from: b.g.l.i */
/* loaded from: classes.dex */
public final class C1118i {
    /* renamed from: a */
    public static MenuItem m6199a(MenuItem menuItem, AbstractC1071b abstractC1071b) {
        if (menuItem instanceof AbstractMenuItemC1016b) {
            return ((AbstractMenuItemC1016b) menuItem).mo477a(abstractC1071b);
        }
        Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
        return menuItem;
    }

    /* renamed from: b */
    public static void m6200b(MenuItem menuItem, char c, int i) {
        if (menuItem instanceof AbstractMenuItemC1016b) {
            ((AbstractMenuItemC1016b) menuItem).setAlphabeticShortcut(c, i);
        } else if (Build.VERSION.SDK_INT < 26) {
        } else {
            menuItem.setAlphabeticShortcut(c, i);
        }
    }

    /* renamed from: c */
    public static void m6201c(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof AbstractMenuItemC1016b) {
            ((AbstractMenuItemC1016b) menuItem).mo33029setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT < 26) {
        } else {
            menuItem.setContentDescription(charSequence);
        }
    }

    /* renamed from: d */
    public static void m6202d(MenuItem menuItem, ColorStateList colorStateList) {
        if (menuItem instanceof AbstractMenuItemC1016b) {
            ((AbstractMenuItemC1016b) menuItem).setIconTintList(colorStateList);
        } else if (Build.VERSION.SDK_INT < 26) {
        } else {
            menuItem.setIconTintList(colorStateList);
        }
    }

    /* renamed from: e */
    public static void m6203e(MenuItem menuItem, PorterDuff.Mode mode) {
        if (menuItem instanceof AbstractMenuItemC1016b) {
            ((AbstractMenuItemC1016b) menuItem).setIconTintMode(mode);
        } else if (Build.VERSION.SDK_INT < 26) {
        } else {
            menuItem.setIconTintMode(mode);
        }
    }

    /* renamed from: f */
    public static void m6204f(MenuItem menuItem, char c, int i) {
        if (menuItem instanceof AbstractMenuItemC1016b) {
            ((AbstractMenuItemC1016b) menuItem).setNumericShortcut(c, i);
        } else if (Build.VERSION.SDK_INT < 26) {
        } else {
            menuItem.setNumericShortcut(c, i);
        }
    }

    /* renamed from: g */
    public static void m6205g(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof AbstractMenuItemC1016b) {
            ((AbstractMenuItemC1016b) menuItem).mo33030setTooltipText(charSequence);
        } else if (Build.VERSION.SDK_INT < 26) {
        } else {
            menuItem.setTooltipText(charSequence);
        }
    }
}
