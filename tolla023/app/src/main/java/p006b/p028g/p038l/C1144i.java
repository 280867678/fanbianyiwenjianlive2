package p006b.p028g.p038l;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import p006b.p028g.p030e.p031a.AbstractMenuItemC1042b;

/* renamed from: b.g.l.i */
/* loaded from: classes.dex */
public final class C1144i {
    /* renamed from: a */
    public static MenuItem m22693a(MenuItem menuItem, AbstractC1097b abstractC1097b) {
        if (menuItem instanceof AbstractMenuItemC1042b) {
            return ((AbstractMenuItemC1042b) menuItem).mo22995a(abstractC1097b);
        }
        Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
        return menuItem;
    }

    /* renamed from: b */
    public static void m22692b(MenuItem menuItem, char c, int i) {
        if (menuItem instanceof AbstractMenuItemC1042b) {
            ((AbstractMenuItemC1042b) menuItem).setAlphabeticShortcut(c, i);
        } else if (Build.VERSION.SDK_INT < 26) {
        } else {
            menuItem.setAlphabeticShortcut(c, i);
        }
    }

    /* renamed from: c */
    public static void m22691c(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof AbstractMenuItemC1042b) {
            ((AbstractMenuItemC1042b) menuItem).mo27599setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT < 26) {
        } else {
            menuItem.setContentDescription(charSequence);
        }
    }

    /* renamed from: d */
    public static void m22690d(MenuItem menuItem, ColorStateList colorStateList) {
        if (menuItem instanceof AbstractMenuItemC1042b) {
            ((AbstractMenuItemC1042b) menuItem).setIconTintList(colorStateList);
        } else if (Build.VERSION.SDK_INT < 26) {
        } else {
            menuItem.setIconTintList(colorStateList);
        }
    }

    /* renamed from: e */
    public static void m22689e(MenuItem menuItem, PorterDuff.Mode mode) {
        if (menuItem instanceof AbstractMenuItemC1042b) {
            ((AbstractMenuItemC1042b) menuItem).setIconTintMode(mode);
        } else if (Build.VERSION.SDK_INT < 26) {
        } else {
            menuItem.setIconTintMode(mode);
        }
    }

    /* renamed from: f */
    public static void m22688f(MenuItem menuItem, char c, int i) {
        if (menuItem instanceof AbstractMenuItemC1042b) {
            ((AbstractMenuItemC1042b) menuItem).setNumericShortcut(c, i);
        } else if (Build.VERSION.SDK_INT < 26) {
        } else {
            menuItem.setNumericShortcut(c, i);
        }
    }

    /* renamed from: g */
    public static void m22687g(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof AbstractMenuItemC1042b) {
            ((AbstractMenuItemC1042b) menuItem).mo27600setTooltipText(charSequence);
        } else if (Build.VERSION.SDK_INT < 26) {
        } else {
            menuItem.setTooltipText(charSequence);
        }
    }
}
