package cd;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.support.p019v4.internal.view.SupportMenu;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC22935(14)
/* renamed from: cd.̗̖̙̗̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class MenuC22760 extends AbstractC22790<SupportMenu> implements Menu {
    /* JADX INFO: Access modifiers changed from: package-private */
    public MenuC22760(Context context, SupportMenu supportMenu) {
        super(context, supportMenu);
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return m69099(((SupportMenu) this.f68983).add(charSequence));
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return m69099(((SupportMenu) this.f68983).add(i));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return m69099(((SupportMenu) this.f68983).add(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return m69099(((SupportMenu) this.f68983).add(i, i2, i3, i4));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return m69098(((SupportMenu) this.f68983).addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return m69098(((SupportMenu) this.f68983).addSubMenu(i));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        return m69098(((SupportMenu) this.f68983).addSubMenu(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return m69098(((SupportMenu) this.f68983).addSubMenu(i, i2, i3, i4));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int addIntentOptions = ((SupportMenu) this.f68983).addIntentOptions(i, i2, i3, componentName, intentArr, intent, i4, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i5 = 0; i5 < length; i5++) {
                menuItemArr[i5] = m69099(menuItemArr2[i5]);
            }
        }
        return addIntentOptions;
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        m73191(i);
        ((SupportMenu) this.f68983).removeItem(i);
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        m73190(i);
        ((SupportMenu) this.f68983).removeGroup(i);
    }

    @Override // android.view.Menu
    public void clear() {
        m73189();
        ((SupportMenu) this.f68983).clear();
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        ((SupportMenu) this.f68983).setGroupCheckable(i, z, z2);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        ((SupportMenu) this.f68983).setGroupVisible(i, z);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        ((SupportMenu) this.f68983).setGroupEnabled(i, z);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return ((SupportMenu) this.f68983).hasVisibleItems();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        return m69099(((SupportMenu) this.f68983).findItem(i));
    }

    @Override // android.view.Menu
    public int size() {
        return ((SupportMenu) this.f68983).size();
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return m69099(((SupportMenu) this.f68983).getItem(i));
    }

    @Override // android.view.Menu
    public void close() {
        ((SupportMenu) this.f68983).close();
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        return ((SupportMenu) this.f68983).performShortcut(i, keyEvent, i2);
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return ((SupportMenu) this.f68983).isShortcutKey(i, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return ((SupportMenu) this.f68983).performIdentifierAction(i, i2);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        ((SupportMenu) this.f68983).setQwertyMode(z);
    }
}
