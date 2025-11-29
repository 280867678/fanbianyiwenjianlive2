package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ActionProvider;
import androidx.core.view.ViewConfigurationCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class MenuBuilder implements SupportMenu {

    /* renamed from: a */
    public static final int[] f680a = {1, 4, 5, 3, 2, 0};

    /* renamed from: A */
    public boolean f681A;

    /* renamed from: b */
    public final Context f682b;

    /* renamed from: c */
    public final Resources f683c;

    /* renamed from: d */
    public boolean f684d;

    /* renamed from: e */
    public boolean f685e;

    /* renamed from: f */
    public Callback f686f;

    /* renamed from: n */
    public ContextMenu.ContextMenuInfo f694n;

    /* renamed from: o */
    public CharSequence f695o;

    /* renamed from: p */
    public Drawable f696p;

    /* renamed from: q */
    public View f697q;

    /* renamed from: y */
    public MenuItemImpl f705y;

    /* renamed from: m */
    public int f693m = 0;

    /* renamed from: r */
    public boolean f698r = false;

    /* renamed from: s */
    public boolean f699s = false;

    /* renamed from: t */
    public boolean f700t = false;

    /* renamed from: u */
    public boolean f701u = false;

    /* renamed from: v */
    public boolean f702v = false;

    /* renamed from: w */
    public ArrayList<MenuItemImpl> f703w = new ArrayList<>();

    /* renamed from: x */
    public CopyOnWriteArrayList<WeakReference<MenuPresenter>> f704x = new CopyOnWriteArrayList<>();

    /* renamed from: z */
    public boolean f706z = false;

    /* renamed from: g */
    public ArrayList<MenuItemImpl> f687g = new ArrayList<>();

    /* renamed from: h */
    public ArrayList<MenuItemImpl> f688h = new ArrayList<>();

    /* renamed from: i */
    public boolean f689i = true;

    /* renamed from: j */
    public ArrayList<MenuItemImpl> f690j = new ArrayList<>();

    /* renamed from: k */
    public ArrayList<MenuItemImpl> f691k = new ArrayList<>();

    /* renamed from: l */
    public boolean f692l = true;

    /* loaded from: classes.dex */
    public interface Callback {
        /* renamed from: a */
        void mo20410a(@NonNull MenuBuilder menuBuilder);

        /* renamed from: a */
        boolean mo20409a(@NonNull MenuBuilder menuBuilder, @NonNull MenuItem menuItem);
    }

    /* loaded from: classes.dex */
    public interface ItemInvoker {
        /* renamed from: a */
        boolean mo42135a(MenuItemImpl menuItemImpl);
    }

    public MenuBuilder(Context context) {
        this.f682b = context;
        this.f683c = context.getResources();
        m42273e(true);
    }

    /* renamed from: a */
    public void m42296a(MenuPresenter menuPresenter) {
        m42295a(menuPresenter, this.f682b);
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return mo20450a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.f682b.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = queryIntentActivityOptions != null ? queryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            intent2.setComponent(new ComponentName(resolveInfo.activityInfo.applicationInfo.packageName, resolveInfo.activityInfo.name));
            MenuItem intent3 = add(i, i2, i3, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    /* renamed from: b */
    public void m42286b(MenuPresenter menuPresenter) {
        Iterator<WeakReference<MenuPresenter>> it = this.f704x.iterator();
        while (it.hasNext()) {
            WeakReference<MenuPresenter> next = it.next();
            MenuPresenter menuPresenter2 = next.get();
            if (menuPresenter2 == null || menuPresenter2 == menuPresenter) {
                this.f704x.remove(next);
            }
        }
    }

    /* renamed from: c */
    public void m42282c(Bundle bundle) {
        MenuItem findItem;
        if (bundle != null) {
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo42200d());
            int size = size();
            for (int i = 0; i < size; i++) {
                MenuItem item = getItem(i);
                View actionView = item.getActionView();
                if (!(actionView == null || actionView.getId() == -1)) {
                    actionView.restoreHierarchyState(sparseParcelableArray);
                }
                if (item.hasSubMenu()) {
                    ((SubMenuBuilder) item.getSubMenu()).m42282c(bundle);
                }
            }
            int i2 = bundle.getInt("android:menu:expandedactionview");
            if (i2 > 0 && (findItem = findItem(i2)) != null) {
                findItem.expandActionView();
            }
        }
    }

    @Override // android.view.Menu
    public void clear() {
        MenuItemImpl menuItemImpl = this.f705y;
        if (menuItemImpl != null) {
            mo42202a(menuItemImpl);
        }
        this.f687g.clear();
        mo20531c(true);
    }

    public void clearHeader() {
        this.f696p = null;
        this.f695o = null;
        this.f697q = null;
        mo20531c(false);
    }

    @Override // android.view.Menu
    public void close() {
        m42290a(true);
    }

    /* renamed from: d */
    public MenuBuilder m42280d(int i) {
        this.f693m = i;
        return this;
    }

    /* renamed from: d */
    public String mo42200d() {
        return "android:menu:actionviewstates";
    }

    /* renamed from: e */
    public void m42274e(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (!(actionView == null || actionView.getId() == -1)) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuBuilder) item.getSubMenu()).m42274e(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo42200d(), sparseArray);
        }
    }

    /* renamed from: f */
    public void m42270f(Bundle bundle) {
        m42287b(bundle);
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        MenuItem findItem;
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl menuItemImpl = this.f687g.get(i2);
            if (menuItemImpl.getItemId() == i) {
                return menuItemImpl;
            }
            if (menuItemImpl.hasSubMenu() && (findItem = menuItemImpl.getSubMenu().findItem(i)) != null) {
                return findItem;
            }
        }
        return null;
    }

    /* renamed from: g */
    public Drawable m42269g() {
        return this.f696p;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return this.f687g.get(i);
    }

    /* renamed from: h */
    public CharSequence m42268h() {
        return this.f695o;
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f681A) {
            return true;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f687g.get(i).isVisible()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public View m42267i() {
        return this.f697q;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return m42305a(i, keyEvent) != null;
    }

    /* renamed from: j */
    public ArrayList<MenuItemImpl> m42266j() {
        m42289b();
        return this.f691k;
    }

    /* renamed from: k */
    public boolean m42265k() {
        return this.f701u;
    }

    /* renamed from: l */
    public Resources m42264l() {
        return this.f683c;
    }

    /* renamed from: m */
    public MenuBuilder mo42199m() {
        return this;
    }

    @NonNull
    /* renamed from: n */
    public ArrayList<MenuItemImpl> m42263n() {
        if (!this.f689i) {
            return this.f688h;
        }
        this.f688h.clear();
        int size = this.f687g.size();
        for (int i = 0; i < size; i++) {
            MenuItemImpl menuItemImpl = this.f687g.get(i);
            if (menuItemImpl.isVisible()) {
                this.f688h.add(menuItemImpl);
            }
        }
        this.f689i = false;
        this.f692l = true;
        return this.f688h;
    }

    /* renamed from: o */
    public boolean mo42198o() {
        return this.f706z;
    }

    /* renamed from: p */
    public boolean mo42197p() {
        return this.f684d;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return m42299a(findItem(i), i2);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        MenuItemImpl a = m42305a(i, keyEvent);
        boolean a2 = a != null ? m42299a(a, i2) : false;
        if ((i2 & 2) != 0) {
            m42290a(true);
        }
        return a2;
    }

    /* renamed from: q */
    public boolean mo42196q() {
        return this.f685e;
    }

    /* renamed from: r */
    public void m42262r() {
        this.f698r = false;
        if (this.f699s) {
            this.f699s = false;
            mo20531c(this.f700t);
        }
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        int a = m42308a(i);
        if (a >= 0) {
            int size = this.f687g.size() - a;
            int i2 = 0;
            while (true) {
                i2++;
                if (i2 >= size || this.f687g.get(a).getGroupId() != i) {
                    break;
                }
                m42303a(a, false);
            }
            mo20531c(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        m42303a(m42288b(i), true);
    }

    /* renamed from: s */
    public void m42261s() {
        if (!this.f698r) {
            this.f698r = true;
            this.f699s = false;
            this.f700t = false;
        }
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        int size = this.f687g.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl menuItemImpl = this.f687g.get(i2);
            if (menuItemImpl.getGroupId() == i) {
                menuItemImpl.m42249c(z2);
                menuItemImpl.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f706z = z;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        int size = this.f687g.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl menuItemImpl = this.f687g.get(i2);
            if (menuItemImpl.getGroupId() == i) {
                menuItemImpl.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        int size = this.f687g.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl menuItemImpl = this.f687g.get(i2);
            if (menuItemImpl.getGroupId() == i && menuItemImpl.m42245e(z)) {
                z2 = true;
            }
        }
        if (z2) {
            mo20531c(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f684d = z;
        mo20531c(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f687g.size();
    }

    /* renamed from: a */
    public void m42295a(MenuPresenter menuPresenter, Context context) {
        this.f704x.add(new WeakReference<>(menuPresenter));
        menuPresenter.mo20437a(context, this);
        this.f692l = true;
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return mo20450a(0, 0, 0, this.f683c.getString(i));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.f683c.getString(i));
    }

    /* renamed from: d */
    public void m42279d(Bundle bundle) {
        m42301a(bundle);
    }

    /* renamed from: f */
    public MenuBuilder m42271f(int i) {
        m42304a(i, null, 0, null, null);
        return this;
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return mo20450a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        MenuItemImpl menuItemImpl = (MenuItemImpl) mo20450a(i, i2, i3, charSequence);
        SubMenuBuilder subMenuBuilder = new SubMenuBuilder(this.f682b, this, menuItemImpl);
        menuItemImpl.m42255a(subMenuBuilder);
        return subMenuBuilder;
    }

    /* renamed from: d */
    public void m42278d(MenuItemImpl menuItemImpl) {
        this.f689i = true;
        mo20531c(true);
    }

    /* renamed from: f */
    public MenuItemImpl m42272f() {
        return this.f705y;
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return mo20450a(i, i2, i3, this.f683c.getString(i4));
    }

    /* renamed from: b */
    public final void m42285b(boolean z) {
        if (!this.f704x.isEmpty()) {
            m42261s();
            Iterator<WeakReference<MenuPresenter>> it = this.f704x.iterator();
            while (it.hasNext()) {
                WeakReference<MenuPresenter> next = it.next();
                MenuPresenter menuPresenter = next.get();
                if (menuPresenter == null) {
                    this.f704x.remove(next);
                } else {
                    menuPresenter.mo20431a(z);
                }
            }
            m42262r();
        }
    }

    /* renamed from: a */
    public final boolean m42294a(SubMenuBuilder subMenuBuilder, MenuPresenter menuPresenter) {
        boolean z = false;
        if (this.f704x.isEmpty()) {
            return false;
        }
        if (menuPresenter != null) {
            z = menuPresenter.mo20433a(subMenuBuilder);
        }
        Iterator<WeakReference<MenuPresenter>> it = this.f704x.iterator();
        while (it.hasNext()) {
            WeakReference<MenuPresenter> next = it.next();
            MenuPresenter menuPresenter2 = next.get();
            if (menuPresenter2 == null) {
                this.f704x.remove(next);
            } else if (!z) {
                z = menuPresenter2.mo20433a(subMenuBuilder);
            }
        }
        return z;
    }

    /* renamed from: d */
    public void m42277d(boolean z) {
        this.f681A = z;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.f683c.getString(i4));
    }

    /* renamed from: a */
    public final void m42301a(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null && !this.f704x.isEmpty()) {
            Iterator<WeakReference<MenuPresenter>> it = this.f704x.iterator();
            while (it.hasNext()) {
                WeakReference<MenuPresenter> next = it.next();
                MenuPresenter menuPresenter = next.get();
                if (menuPresenter == null) {
                    this.f704x.remove(next);
                } else {
                    int id = menuPresenter.getId();
                    if (id > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id)) != null) {
                        menuPresenter.mo20436a(parcelable);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final void m42287b(Bundle bundle) {
        Parcelable a;
        if (!this.f704x.isEmpty()) {
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            Iterator<WeakReference<MenuPresenter>> it = this.f704x.iterator();
            while (it.hasNext()) {
                WeakReference<MenuPresenter> next = it.next();
                MenuPresenter menuPresenter = next.get();
                if (menuPresenter == null) {
                    this.f704x.remove(next);
                } else {
                    int id = menuPresenter.getId();
                    if (id > 0 && (a = menuPresenter.mo20439a()) != null) {
                        sparseArray.put(id, a);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
        }
    }

    /* renamed from: e */
    public final void m42273e(boolean z) {
        boolean z2 = true;
        if (!z || this.f683c.getConfiguration().keyboard == 1 || !ViewConfigurationCompat.m39546d(ViewConfiguration.get(this.f682b), this.f682b)) {
            z2 = false;
        }
        this.f685e = z2;
    }

    /* renamed from: c */
    public static int m42283c(int i) {
        int i2 = ((-65536) & i) >> 16;
        if (i2 >= 0) {
            int[] iArr = f680a;
            if (i2 < iArr.length) {
                return (i & 65535) | (iArr[i2] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    /* renamed from: c */
    public void mo20531c(boolean z) {
        if (!this.f698r) {
            if (z) {
                this.f689i = true;
                this.f692l = true;
            }
            m42285b(z);
            return;
        }
        this.f699s = true;
        if (z) {
            this.f700t = true;
        }
    }

    /* renamed from: e */
    public Context m42276e() {
        return this.f682b;
    }

    /* renamed from: e */
    public MenuBuilder m42275e(int i) {
        m42304a(0, null, i, null, null);
        return this;
    }

    /* renamed from: a */
    public void mo42204a(Callback callback) {
        this.f686f = callback;
    }

    /* renamed from: a */
    public MenuItem mo20450a(int i, int i2, int i3, CharSequence charSequence) {
        int c = m42283c(i3);
        MenuItemImpl a = m42306a(i, i2, i3, c, charSequence, this.f693m);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f694n;
        if (contextMenuInfo != null) {
            a.m42257a(contextMenuInfo);
        }
        ArrayList<MenuItemImpl> arrayList = this.f687g;
        arrayList.add(m42292a(arrayList, c), a);
        mo20531c(true);
        return a;
    }

    /* renamed from: b */
    public int m42288b(int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f687g.get(i2).getItemId() == i) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public void m42289b() {
        ArrayList<MenuItemImpl> n = m42263n();
        if (this.f692l) {
            Iterator<WeakReference<MenuPresenter>> it = this.f704x.iterator();
            boolean z = false;
            while (it.hasNext()) {
                WeakReference<MenuPresenter> next = it.next();
                MenuPresenter menuPresenter = next.get();
                if (menuPresenter == null) {
                    this.f704x.remove(next);
                } else {
                    z |= menuPresenter.mo20430b();
                }
            }
            if (z) {
                this.f690j.clear();
                this.f691k.clear();
                int size = n.size();
                for (int i = 0; i < size; i++) {
                    MenuItemImpl menuItemImpl = n.get(i);
                    if (menuItemImpl.m42242h()) {
                        this.f690j.add(menuItemImpl);
                    } else {
                        this.f691k.add(menuItemImpl);
                    }
                }
            } else {
                this.f690j.clear();
                this.f691k.clear();
                this.f691k.addAll(m42263n());
            }
            this.f692l = false;
        }
    }

    /* renamed from: c */
    public void m42281c(MenuItemImpl menuItemImpl) {
        this.f692l = true;
        mo20531c(true);
    }

    /* renamed from: c */
    public ArrayList<MenuItemImpl> m42284c() {
        m42289b();
        return this.f690j;
    }

    /* renamed from: a */
    public final MenuItemImpl m42306a(int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        return new MenuItemImpl(this, i, i2, i3, i4, charSequence, i5);
    }

    /* renamed from: a */
    public final void m42303a(int i, boolean z) {
        if (i >= 0 && i < this.f687g.size()) {
            this.f687g.remove(i);
            if (z) {
                mo20531c(true);
            }
        }
    }

    /* renamed from: a */
    public void m42300a(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f687g.size();
        m42261s();
        for (int i = 0; i < size; i++) {
            MenuItemImpl menuItemImpl = this.f687g.get(i);
            if (menuItemImpl.getGroupId() == groupId && menuItemImpl.m42241i() && menuItemImpl.isCheckable()) {
                menuItemImpl.m42251b(menuItemImpl == menuItem);
            }
        }
        m42262r();
    }

    /* renamed from: a */
    public int m42308a(int i) {
        return m42307a(i, 0);
    }

    /* renamed from: a */
    public int m42307a(int i, int i2) {
        int size = size();
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < size) {
            if (this.f687g.get(i2).getGroupId() == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    /* renamed from: b */
    public boolean mo42201b(MenuItemImpl menuItemImpl) {
        boolean z = false;
        if (this.f704x.isEmpty()) {
            return false;
        }
        m42261s();
        Iterator<WeakReference<MenuPresenter>> it = this.f704x.iterator();
        while (it.hasNext()) {
            WeakReference<MenuPresenter> next = it.next();
            MenuPresenter menuPresenter = next.get();
            if (menuPresenter == null) {
                this.f704x.remove(next);
            } else {
                z = menuPresenter.mo20435a(this, menuItemImpl);
                if (z) {
                    break;
                }
            }
        }
        m42262r();
        if (z) {
            this.f705y = menuItemImpl;
        }
        return z;
    }

    /* renamed from: a */
    public boolean mo42203a(@NonNull MenuBuilder menuBuilder, @NonNull MenuItem menuItem) {
        Callback callback = this.f686f;
        return callback != null && callback.mo20409a(menuBuilder, menuItem);
    }

    /* renamed from: a */
    public void m42309a() {
        Callback callback = this.f686f;
        if (callback != null) {
            callback.mo20410a(this);
        }
    }

    /* renamed from: a */
    public static int m42292a(ArrayList<MenuItemImpl> arrayList, int i) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).m42250c() <= i) {
                return size + 1;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public void m42291a(List<MenuItemImpl> list, int i, KeyEvent keyEvent) {
        boolean p = mo42197p();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            int size = this.f687g.size();
            for (int i2 = 0; i2 < size; i2++) {
                MenuItemImpl menuItemImpl = this.f687g.get(i2);
                if (menuItemImpl.hasSubMenu()) {
                    ((MenuBuilder) menuItemImpl.getSubMenu()).m42291a(list, i, keyEvent);
                }
                char alphabeticShortcut = p ? menuItemImpl.getAlphabeticShortcut() : menuItemImpl.getNumericShortcut();
                if (((modifiers & 69647) == ((p ? menuItemImpl.getAlphabeticModifiers() : menuItemImpl.getNumericModifiers()) & 69647)) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (p && alphabeticShortcut == '\b' && i == 67)) && menuItemImpl.isEnabled()) {
                        list.add(menuItemImpl);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public MenuItemImpl m42305a(int i, KeyEvent keyEvent) {
        char c;
        ArrayList<MenuItemImpl> arrayList = this.f703w;
        arrayList.clear();
        m42291a(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean p = mo42197p();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl menuItemImpl = arrayList.get(i2);
            if (p) {
                c = menuItemImpl.getAlphabeticShortcut();
            } else {
                c = menuItemImpl.getNumericShortcut();
            }
            if ((c == keyData.meta[0] && (metaState & 2) == 0) || ((c == keyData.meta[2] && (metaState & 2) != 0) || (p && c == '\b' && i == 67))) {
                return menuItemImpl;
            }
        }
        return null;
    }

    /* renamed from: a */
    public boolean m42299a(MenuItem menuItem, int i) {
        return m42298a(menuItem, (MenuPresenter) null, i);
    }

    /* renamed from: a */
    public boolean m42298a(MenuItem menuItem, MenuPresenter menuPresenter, int i) {
        MenuItemImpl menuItemImpl = (MenuItemImpl) menuItem;
        if (menuItemImpl == null || !menuItemImpl.isEnabled()) {
            return false;
        }
        boolean g = menuItemImpl.m42243g();
        ActionProvider a = menuItemImpl.mo39911a();
        boolean z = a != null && a.mo39770a();
        if (menuItemImpl.m42244f()) {
            g |= menuItemImpl.expandActionView();
            if (g) {
                m42290a(true);
            }
        } else if (menuItemImpl.hasSubMenu() || z) {
            if ((i & 4) == 0) {
                m42290a(false);
            }
            if (!menuItemImpl.hasSubMenu()) {
                menuItemImpl.m42255a(new SubMenuBuilder(m42276e(), this, menuItemImpl));
            }
            SubMenuBuilder subMenuBuilder = (SubMenuBuilder) menuItemImpl.getSubMenu();
            if (z) {
                a.mo39768a(subMenuBuilder);
            }
            g |= m42294a(subMenuBuilder, menuPresenter);
            if (!g) {
                m42290a(true);
            }
        } else if ((i & 1) == 0) {
            m42290a(true);
        }
        return g;
    }

    /* renamed from: a */
    public final void m42290a(boolean z) {
        if (!this.f702v) {
            this.f702v = true;
            Iterator<WeakReference<MenuPresenter>> it = this.f704x.iterator();
            while (it.hasNext()) {
                WeakReference<MenuPresenter> next = it.next();
                MenuPresenter menuPresenter = next.get();
                if (menuPresenter == null) {
                    this.f704x.remove(next);
                } else {
                    menuPresenter.mo20434a(this, z);
                }
            }
            this.f702v = false;
        }
    }

    /* renamed from: a */
    public final void m42304a(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        Resources l = m42264l();
        if (view != null) {
            this.f697q = view;
            this.f695o = null;
            this.f696p = null;
        } else {
            if (i > 0) {
                this.f695o = l.getText(i);
            } else if (charSequence != null) {
                this.f695o = charSequence;
            }
            if (i2 > 0) {
                this.f696p = ContextCompat.m40140c(m42276e(), i2);
            } else if (drawable != null) {
                this.f696p = drawable;
            }
            this.f697q = null;
        }
        mo20531c(false);
    }

    /* renamed from: a */
    public MenuBuilder m42293a(CharSequence charSequence) {
        m42304a(0, charSequence, 0, null, null);
        return this;
    }

    /* renamed from: a */
    public MenuBuilder m42302a(Drawable drawable) {
        m42304a(0, null, 0, drawable, null);
        return this;
    }

    /* renamed from: a */
    public MenuBuilder m42297a(View view) {
        m42304a(0, null, 0, null, view);
        return this;
    }

    /* renamed from: a */
    public boolean mo42202a(MenuItemImpl menuItemImpl) {
        boolean z = false;
        if (!this.f704x.isEmpty() && this.f705y == menuItemImpl) {
            m42261s();
            Iterator<WeakReference<MenuPresenter>> it = this.f704x.iterator();
            while (it.hasNext()) {
                WeakReference<MenuPresenter> next = it.next();
                MenuPresenter menuPresenter = next.get();
                if (menuPresenter == null) {
                    this.f704x.remove(next);
                } else {
                    z = menuPresenter.mo20429b(this, menuItemImpl);
                    if (z) {
                        break;
                    }
                }
            }
            m42262r();
            if (z) {
                this.f705y = null;
            }
        }
        return z;
    }
}
