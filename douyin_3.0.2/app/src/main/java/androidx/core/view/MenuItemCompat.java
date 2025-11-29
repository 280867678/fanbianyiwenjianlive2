package androidx.core.view;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import androidx.core.p023d.p024a.SupportMenuItem;

/* renamed from: androidx.core.view.n */
/* loaded from: classes.dex */
public final class MenuItemCompat {
    @Deprecated

    /* renamed from: a */
    public static final int f4101a = 0;
    @Deprecated

    /* renamed from: b */
    public static final int f4102b = 1;
    @Deprecated

    /* renamed from: c */
    public static final int f4103c = 2;
    @Deprecated

    /* renamed from: d */
    public static final int f4104d = 4;
    @Deprecated

    /* renamed from: e */
    public static final int f4105e = 8;

    /* renamed from: f */
    private static final String f4106f = "MenuItemCompat";

    /* compiled from: MenuItemCompat.java */
    @Deprecated
    /* renamed from: androidx.core.view.n$a */
    /* loaded from: classes.dex */
    public interface AbstractC0509a {
        /* renamed from: a */
        boolean m34654a(MenuItem menuItem);

        /* renamed from: b */
        boolean m34653b(MenuItem menuItem);
    }

    @Deprecated
    /* renamed from: a */
    public static void m34674a(MenuItem menuItem, int i) {
        menuItem.setShowAsAction(i);
    }

    @Deprecated
    /* renamed from: a */
    public static MenuItem m34671a(MenuItem menuItem, View view) {
        return menuItem.setActionView(view);
    }

    @Deprecated
    /* renamed from: b */
    public static MenuItem m34665b(MenuItem menuItem, int i) {
        return menuItem.setActionView(i);
    }

    @Deprecated
    /* renamed from: a */
    public static View m34677a(MenuItem menuItem) {
        return menuItem.getActionView();
    }

    /* renamed from: a */
    public static MenuItem m34670a(MenuItem menuItem, ActionProvider bVar) {
        if (menuItem instanceof SupportMenuItem) {
            return ((SupportMenuItem) menuItem).mo35783a(bVar);
        }
        Log.w(f4106f, "setActionProvider: item does not implement SupportMenuItem; ignoring");
        return menuItem;
    }

    /* renamed from: b */
    public static ActionProvider m34667b(MenuItem menuItem) {
        if (menuItem instanceof SupportMenuItem) {
            return ((SupportMenuItem) menuItem).mo35778d();
        }
        Log.w(f4106f, "getActionProvider: item does not implement SupportMenuItem; returning null");
        return null;
    }

    @Deprecated
    /* renamed from: c */
    public static boolean m34663c(MenuItem menuItem) {
        return menuItem.expandActionView();
    }

    @Deprecated
    /* renamed from: d */
    public static boolean m34662d(MenuItem menuItem) {
        return menuItem.collapseActionView();
    }

    @Deprecated
    /* renamed from: e */
    public static boolean m34661e(MenuItem menuItem) {
        return menuItem.isActionViewExpanded();
    }

    @Deprecated
    /* renamed from: a */
    public static MenuItem m34669a(MenuItem menuItem, final AbstractC0509a aVar) {
        return menuItem.setOnActionExpandListener(new MenuItem.OnActionExpandListener() { // from class: androidx.core.view.n.1
            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionExpand(MenuItem menuItem2) {
                return AbstractC0509a.this.m34654a(menuItem2);
            }

            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionCollapse(MenuItem menuItem2) {
                return AbstractC0509a.this.m34653b(menuItem2);
            }
        });
    }

    /* renamed from: a */
    public static void m34668a(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).mo35782a(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            menuItem.setContentDescription(charSequence);
        }
    }

    /* renamed from: f */
    public static CharSequence m34660f(MenuItem menuItem) {
        if (menuItem instanceof SupportMenuItem) {
            return ((SupportMenuItem) menuItem).getContentDescription();
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return menuItem.getContentDescription();
        }
        return null;
    }

    /* renamed from: b */
    public static void m34664b(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).mo35780b(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            menuItem.setTooltipText(charSequence);
        }
    }

    /* renamed from: g */
    public static CharSequence m34659g(MenuItem menuItem) {
        if (menuItem instanceof SupportMenuItem) {
            return ((SupportMenuItem) menuItem).getTooltipText();
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return menuItem.getTooltipText();
        }
        return null;
    }

    /* renamed from: a */
    public static void m34676a(MenuItem menuItem, char c, char c2, int i, int i2) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).setShortcut(c, c2, i, i2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            menuItem.setShortcut(c, c2, i, i2);
        }
    }

    /* renamed from: a */
    public static void m34675a(MenuItem menuItem, char c, int i) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).setNumericShortcut(c, i);
        } else if (Build.VERSION.SDK_INT >= 26) {
            menuItem.setNumericShortcut(c, i);
        }
    }

    /* renamed from: h */
    public static int m34658h(MenuItem menuItem) {
        if (menuItem instanceof SupportMenuItem) {
            return ((SupportMenuItem) menuItem).getNumericModifiers();
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return menuItem.getNumericModifiers();
        }
        return 0;
    }

    /* renamed from: b */
    public static void m34666b(MenuItem menuItem, char c, int i) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).setAlphabeticShortcut(c, i);
        } else if (Build.VERSION.SDK_INT >= 26) {
            menuItem.setAlphabeticShortcut(c, i);
        }
    }

    /* renamed from: i */
    public static int m34657i(MenuItem menuItem) {
        if (menuItem instanceof SupportMenuItem) {
            return ((SupportMenuItem) menuItem).getAlphabeticModifiers();
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return menuItem.getAlphabeticModifiers();
        }
        return 0;
    }

    /* renamed from: a */
    public static void m34673a(MenuItem menuItem, ColorStateList colorStateList) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).setIconTintList(colorStateList);
        } else if (Build.VERSION.SDK_INT >= 26) {
            menuItem.setIconTintList(colorStateList);
        }
    }

    /* renamed from: j */
    public static ColorStateList m34656j(MenuItem menuItem) {
        if (menuItem instanceof SupportMenuItem) {
            return ((SupportMenuItem) menuItem).getIconTintList();
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return menuItem.getIconTintList();
        }
        return null;
    }

    /* renamed from: a */
    public static void m34672a(MenuItem menuItem, PorterDuff.Mode mode) {
        if (menuItem instanceof SupportMenuItem) {
            ((SupportMenuItem) menuItem).setIconTintMode(mode);
        } else if (Build.VERSION.SDK_INT >= 26) {
            menuItem.setIconTintMode(mode);
        }
    }

    /* renamed from: k */
    public static PorterDuff.Mode m34655k(MenuItem menuItem) {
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
