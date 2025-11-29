package androidx.core.view;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import androidx.core.p026d.p027a.SupportMenuItem;

/* renamed from: androidx.core.view.o */
/* loaded from: classes.dex */
public final class MenuItemCompat {
    @Deprecated

    /* renamed from: a */
    public static final int f5529a = 0;
    @Deprecated

    /* renamed from: b */
    public static final int f5530b = 1;
    @Deprecated

    /* renamed from: c */
    public static final int f5531c = 2;
    @Deprecated

    /* renamed from: d */
    public static final int f5532d = 4;
    @Deprecated

    /* renamed from: e */
    public static final int f5533e = 8;

    /* renamed from: f */
    private static final String f5534f = "MenuItemCompat";

    /* compiled from: MenuItemCompat.java */
    @Deprecated
    /* renamed from: androidx.core.view.o$a */
    /* loaded from: classes.dex */
    public interface AbstractC0643a {
        /* renamed from: a */
        boolean m38358a(MenuItem menuItem);

        /* renamed from: b */
        boolean m38357b(MenuItem menuItem);
    }

    @Deprecated
    /* renamed from: a */
    public static void m38378a(MenuItem menuItem, int i) {
        menuItem.setShowAsAction(i);
    }

    @Deprecated
    /* renamed from: a */
    public static MenuItem m38375a(MenuItem menuItem, View view) {
        return menuItem.setActionView(view);
    }

    @Deprecated
    /* renamed from: b */
    public static MenuItem m38369b(MenuItem menuItem, int i) {
        return menuItem.setActionView(i);
    }

    @Deprecated
    /* renamed from: a */
    public static View m38381a(MenuItem menuItem) {
        return menuItem.getActionView();
    }

    /* renamed from: a */
    public static MenuItem m38374a(MenuItem menuItem, ActionProvider bVar) {
        if (menuItem instanceof SupportMenuItem) {
            return ((SupportMenuItem) menuItem).mo39573a(bVar);
        }
        Log.w(f5534f, "setActionProvider: item does not implement SupportMenuItem; ignoring");
        return menuItem;
    }

    /* renamed from: b */
    public static ActionProvider m38371b(MenuItem menuItem) {
        if (menuItem instanceof SupportMenuItem) {
            return ((SupportMenuItem) menuItem).mo39568d();
        }
        Log.w(f5534f, "getActionProvider: item does not implement SupportMenuItem; returning null");
        return null;
    }

    @Deprecated
    /* renamed from: c */
    public static boolean m38367c(MenuItem menuItem) {
        return menuItem.expandActionView();
    }

    @Deprecated
    /* renamed from: d */
    public static boolean m38366d(MenuItem menuItem) {
        return menuItem.collapseActionView();
    }

    @Deprecated
    /* renamed from: e */
    public static boolean m38365e(MenuItem menuItem) {
        return menuItem.isActionViewExpanded();
    }

    @Deprecated
    /* renamed from: a */
    public static MenuItem m38373a(MenuItem menuItem, final AbstractC0643a aVar) {
        return menuItem.setOnActionExpandListener(new MenuItem.OnActionExpandListener() { // from class: androidx.core.view.o.1
            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionExpand(MenuItem menuItem2) {
                return AbstractC0643a.this.m38358a(menuItem2);
            }

            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionCollapse(MenuItem menuItem2) {
                return AbstractC0643a.this.m38357b(menuItem2);
            }
        });
    }

    /* renamed from: a */
    public static void m38372a(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).mo39572a(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            menuItem.setContentDescription(charSequence);
        }
    }

    /* renamed from: f */
    public static CharSequence m38364f(MenuItem menuItem) {
        if (menuItem instanceof SupportMenuItem) {
            return ((SupportMenuItem) menuItem).getContentDescription();
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return menuItem.getContentDescription();
        }
        return null;
    }

    /* renamed from: b */
    public static void m38368b(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).mo39570b(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            menuItem.setTooltipText(charSequence);
        }
    }

    /* renamed from: g */
    public static CharSequence m38363g(MenuItem menuItem) {
        if (menuItem instanceof SupportMenuItem) {
            return ((SupportMenuItem) menuItem).getTooltipText();
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return menuItem.getTooltipText();
        }
        return null;
    }

    /* renamed from: a */
    public static void m38380a(MenuItem menuItem, char c, char c2, int i, int i2) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).setShortcut(c, c2, i, i2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            menuItem.setShortcut(c, c2, i, i2);
        }
    }

    /* renamed from: a */
    public static void m38379a(MenuItem menuItem, char c, int i) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).setNumericShortcut(c, i);
        } else if (Build.VERSION.SDK_INT >= 26) {
            menuItem.setNumericShortcut(c, i);
        }
    }

    /* renamed from: h */
    public static int m38362h(MenuItem menuItem) {
        if (menuItem instanceof SupportMenuItem) {
            return ((SupportMenuItem) menuItem).getNumericModifiers();
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return menuItem.getNumericModifiers();
        }
        return 0;
    }

    /* renamed from: b */
    public static void m38370b(MenuItem menuItem, char c, int i) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).setAlphabeticShortcut(c, i);
        } else if (Build.VERSION.SDK_INT >= 26) {
            menuItem.setAlphabeticShortcut(c, i);
        }
    }

    /* renamed from: i */
    public static int m38361i(MenuItem menuItem) {
        if (menuItem instanceof SupportMenuItem) {
            return ((SupportMenuItem) menuItem).getAlphabeticModifiers();
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return menuItem.getAlphabeticModifiers();
        }
        return 0;
    }

    /* renamed from: a */
    public static void m38377a(MenuItem menuItem, ColorStateList colorStateList) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).setIconTintList(colorStateList);
        } else if (Build.VERSION.SDK_INT >= 26) {
            menuItem.setIconTintList(colorStateList);
        }
    }

    /* renamed from: j */
    public static ColorStateList m38360j(MenuItem menuItem) {
        if (menuItem instanceof SupportMenuItem) {
            return ((SupportMenuItem) menuItem).getIconTintList();
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return menuItem.getIconTintList();
        }
        return null;
    }

    /* renamed from: a */
    public static void m38376a(MenuItem menuItem, PorterDuff.Mode mode) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).setIconTintMode(mode);
        } else if (Build.VERSION.SDK_INT >= 26) {
            menuItem.setIconTintMode(mode);
        }
    }

    /* renamed from: k */
    public static PorterDuff.Mode m38359k(MenuItem menuItem) {
        if (menuItem instanceof SupportMenuItem) {
            return ((SupportMenuItem) menuItem).getIconTintMode();
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return menuItem.getIconTintMode();
        }
        return null;
    }

    private MenuItemCompat() {
    }
}
