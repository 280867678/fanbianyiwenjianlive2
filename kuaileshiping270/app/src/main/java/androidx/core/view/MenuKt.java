package androidx.core.view;

import android.view.Menu;
import android.view.MenuItem;
import com.google.android.exoplayer2.util.AbstractC1227aw;
import com.google.android.exoplayer2.util.AbstractC1944ux;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class MenuKt {
    public static final boolean contains(Menu menu, MenuItem menuItem) {
        C1907tw.OooO0o0(menu, "<this>");
        C1907tw.OooO0o0(menuItem, "item");
        int size = menu.size();
        if (size > 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (C1907tw.OooO00o(menu.getItem(i), menuItem)) {
                    return true;
                }
                if (i2 >= size) {
                    break;
                }
                i = i2;
            }
        }
        return false;
    }

    public static final void forEach(Menu menu, AbstractC2015wv<? super MenuItem, C2122zs> wvVar) {
        C1907tw.OooO0o0(menu, "<this>");
        C1907tw.OooO0o0(wvVar, "action");
        int size = menu.size();
        if (size > 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                MenuItem item = menu.getItem(i);
                C1907tw.OooO0Oo(item, "getItem(index)");
                wvVar.invoke(item);
                if (i2 < size) {
                    i = i2;
                } else {
                    return;
                }
            }
        }
    }

    public static final void forEachIndexed(Menu menu, AbstractC1227aw<? super Integer, ? super MenuItem, C2122zs> awVar) {
        C1907tw.OooO0o0(menu, "<this>");
        C1907tw.OooO0o0(awVar, "action");
        int size = menu.size();
        if (size > 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                Integer valueOf = Integer.valueOf(i);
                MenuItem item = menu.getItem(i);
                C1907tw.OooO0Oo(item, "getItem(index)");
                awVar.invoke(valueOf, item);
                if (i2 < size) {
                    i = i2;
                } else {
                    return;
                }
            }
        }
    }

    public static final MenuItem get(Menu menu, int i) {
        C1907tw.OooO0o0(menu, "<this>");
        MenuItem item = menu.getItem(i);
        C1907tw.OooO0Oo(item, "getItem(index)");
        return item;
    }

    public static final AbstractC1944ux<MenuItem> getChildren(final Menu menu) {
        C1907tw.OooO0o0(menu, "<this>");
        return new AbstractC1944ux<MenuItem>() { // from class: androidx.core.view.MenuKt$children$1
            @Override // com.google.android.exoplayer2.util.AbstractC1944ux
            public Iterator<MenuItem> iterator() {
                return MenuKt.iterator(menu);
            }
        };
    }

    public static final int getSize(Menu menu) {
        C1907tw.OooO0o0(menu, "<this>");
        return menu.size();
    }

    public static final boolean isEmpty(Menu menu) {
        C1907tw.OooO0o0(menu, "<this>");
        return menu.size() == 0;
    }

    public static final boolean isNotEmpty(Menu menu) {
        C1907tw.OooO0o0(menu, "<this>");
        return menu.size() != 0;
    }

    public static final Iterator<MenuItem> iterator(final Menu menu) {
        C1907tw.OooO0o0(menu, "<this>");
        return new Iterator<MenuItem>() { // from class: androidx.core.view.MenuKt$iterator$1
            public int index;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < menu.size();
            }

            @Override // java.util.Iterator
            public void remove() {
                Menu menu2 = menu;
                int i = this.index - 1;
                this.index = i;
                menu2.removeItem(i);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.Iterator
            public MenuItem next() {
                Menu menu2 = menu;
                int i = this.index;
                this.index = i + 1;
                MenuItem item = menu2.getItem(i);
                if (item != null) {
                    return item;
                }
                throw new IndexOutOfBoundsException();
            }
        };
    }

    public static final void minusAssign(Menu menu, MenuItem menuItem) {
        C1907tw.OooO0o0(menu, "<this>");
        C1907tw.OooO0o0(menuItem, "item");
        menu.removeItem(menuItem.getItemId());
    }
}
