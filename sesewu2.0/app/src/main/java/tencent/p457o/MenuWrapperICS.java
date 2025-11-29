package tencent.p457o;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import tencent.p303j0.SupportMenu;
import tencent.p303j0.SupportMenuItem;
import tencent.p303j0.SupportSubMenu;
import tencent.p643u.SimpleArrayMap;

/* renamed from: tencent.o.o */
/* loaded from: classes.dex */
public class MenuWrapperICS extends BaseMenuWrapper implements Menu {

    /* renamed from: d */
    public final SupportMenu f15203d;

    public MenuWrapperICS(Context context, SupportMenu aVar) {
        super(context);
        if (aVar != null) {
            this.f15203d = aVar;
            return;
        }
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return m6682c(this.f15203d.add(charSequence));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int addIntentOptions = this.f15203d.addIntentOptions(i, i2, i3, componentName, intentArr, intent, i4, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i5 = 0; i5 < length; i5++) {
                menuItemArr[i5] = m6682c(menuItemArr2[i5]);
            }
        }
        return addIntentOptions;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return m6681d(this.f15203d.addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public void clear() {
        SimpleArrayMap<SupportMenuItem, MenuItem> hVar = this.f15078b;
        if (hVar != null) {
            hVar.clear();
        }
        SimpleArrayMap<SupportSubMenu, SubMenu> hVar2 = this.f15079c;
        if (hVar2 != null) {
            hVar2.clear();
        }
        this.f15203d.clear();
    }

    @Override // android.view.Menu
    public void close() {
        this.f15203d.close();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        return m6682c(this.f15203d.findItem(i));
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return m6682c(this.f15203d.getItem(i));
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return this.f15203d.hasVisibleItems();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return this.f15203d.isShortcutKey(i, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return this.f15203d.performIdentifierAction(i, i2);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        return this.f15203d.performShortcut(i, keyEvent, i2);
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        if (this.f15078b != null) {
            int i2 = 0;
            while (true) {
                SimpleArrayMap<SupportMenuItem, MenuItem> hVar = this.f15078b;
                if (i2 >= hVar.f20933c) {
                    break;
                }
                if (hVar.m3230h(i2).getGroupId() == i) {
                    this.f15078b.mo3228j(i2);
                    i2--;
                }
                i2++;
            }
        }
        this.f15203d.removeGroup(i);
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        if (this.f15078b != null) {
            int i2 = 0;
            while (true) {
                SimpleArrayMap<SupportMenuItem, MenuItem> hVar = this.f15078b;
                if (i2 >= hVar.f20933c) {
                    break;
                } else if (hVar.m3230h(i2).getItemId() == i) {
                    this.f15078b.mo3228j(i2);
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.f15203d.removeItem(i);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        this.f15203d.setGroupCheckable(i, z, z2);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        this.f15203d.setGroupEnabled(i, z);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        this.f15203d.setGroupVisible(i, z);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f15203d.setQwertyMode(z);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f15203d.size();
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return m6682c(this.f15203d.add(i));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return m6681d(this.f15203d.addSubMenu(i));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return m6682c(this.f15203d.add(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        return m6681d(this.f15203d.addSubMenu(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return m6682c(this.f15203d.add(i, i2, i3, i4));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return m6681d(this.f15203d.addSubMenu(i, i2, i3, i4));
    }
}
