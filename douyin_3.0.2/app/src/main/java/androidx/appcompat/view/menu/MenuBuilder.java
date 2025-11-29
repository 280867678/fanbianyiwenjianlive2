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
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.p023d.p024a.SupportMenu;
import androidx.core.view.ActionProvider;
import androidx.core.view.ViewConfigurationCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.view.menu.f */
/* loaded from: classes.dex */
public class MenuBuilder implements SupportMenu {

    /* renamed from: j */
    private static final String f775j = "MenuBuilder";

    /* renamed from: k */
    private static final String f776k = "android:menu:presenters";

    /* renamed from: l */
    private static final String f777l = "android:menu:actionviewstates";

    /* renamed from: m */
    private static final String f778m = "android:menu:expandedactionview";

    /* renamed from: n */
    private static final int[] f779n = {1, 4, 5, 3, 2, 0};

    /* renamed from: A */
    private ContextMenu.ContextMenuInfo f780A;

    /* renamed from: B */
    private SparseArray<Parcelable> f781B;

    /* renamed from: J */
    private MenuItemImpl f789J;

    /* renamed from: L */
    private boolean f791L;

    /* renamed from: a */
    CharSequence f792a;

    /* renamed from: b */
    Drawable f793b;

    /* renamed from: c */
    View f794c;

    /* renamed from: o */
    private final Context f795o;

    /* renamed from: p */
    private final Resources f796p;

    /* renamed from: q */
    private boolean f797q;

    /* renamed from: r */
    private boolean f798r;

    /* renamed from: s */
    private AbstractC0150a f799s;

    /* renamed from: z */
    private int f806z = 0;

    /* renamed from: C */
    private boolean f782C = false;

    /* renamed from: D */
    private boolean f783D = false;

    /* renamed from: E */
    private boolean f784E = false;

    /* renamed from: F */
    private boolean f785F = false;

    /* renamed from: G */
    private boolean f786G = false;

    /* renamed from: H */
    private ArrayList<MenuItemImpl> f787H = new ArrayList<>();

    /* renamed from: I */
    private CopyOnWriteArrayList<WeakReference<MenuPresenter>> f788I = new CopyOnWriteArrayList<>();

    /* renamed from: K */
    private boolean f790K = false;

    /* renamed from: t */
    private ArrayList<MenuItemImpl> f800t = new ArrayList<>();

    /* renamed from: u */
    private ArrayList<MenuItemImpl> f801u = new ArrayList<>();

    /* renamed from: v */
    private boolean f802v = true;

    /* renamed from: w */
    private ArrayList<MenuItemImpl> f803w = new ArrayList<>();

    /* renamed from: x */
    private ArrayList<MenuItemImpl> f804x = new ArrayList<>();

    /* renamed from: y */
    private boolean f805y = true;

    /* compiled from: MenuBuilder.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: androidx.appcompat.view.menu.f$a */
    /* loaded from: classes.dex */
    public interface AbstractC0150a {
        /* renamed from: a */
        void mo14617a(MenuBuilder fVar);

        /* renamed from: a */
        boolean mo14616a(MenuBuilder fVar, MenuItem menuItem);
    }

    /* compiled from: MenuBuilder.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: androidx.appcompat.view.menu.f$b */
    /* loaded from: classes.dex */
    public interface AbstractC0151b {
        /* renamed from: a */
        boolean mo38122a(MenuItemImpl iVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public String mo38195a() {
        return f777l;
    }

    /* renamed from: r */
    public MenuBuilder mo38186r() {
        return this;
    }

    public MenuBuilder(Context context) {
        this.f795o = context;
        this.f796p = context.getResources();
        m38271g(true);
    }

    /* renamed from: a */
    public MenuBuilder m38311a(int i) {
        this.f806z = i;
        return this;
    }

    /* renamed from: a */
    public void m38297a(MenuPresenter mVar) {
        m38296a(mVar, this.f795o);
    }

    /* renamed from: a */
    public void m38296a(MenuPresenter mVar, Context context) {
        this.f788I.add(new WeakReference<>(mVar));
        mVar.mo14692a(context, this);
        this.f805y = true;
    }

    /* renamed from: b */
    public void m38288b(MenuPresenter mVar) {
        Iterator<WeakReference<MenuPresenter>> it = this.f788I.iterator();
        while (it.hasNext()) {
            WeakReference<MenuPresenter> next = it.next();
            MenuPresenter mVar2 = next.get();
            if (mVar2 == null || mVar2 == mVar) {
                this.f788I.remove(next);
            }
        }
    }

    /* renamed from: f */
    private void m38274f(boolean z) {
        if (!this.f788I.isEmpty()) {
            m38269i();
            Iterator<WeakReference<MenuPresenter>> it = this.f788I.iterator();
            while (it.hasNext()) {
                WeakReference<MenuPresenter> next = it.next();
                MenuPresenter mVar = next.get();
                if (mVar == null) {
                    this.f788I.remove(next);
                } else {
                    mVar.mo14680a(z);
                }
            }
            m38268j();
        }
    }

    /* renamed from: a */
    private boolean m38295a(SubMenuBuilder rVar, MenuPresenter mVar) {
        boolean z = false;
        if (this.f788I.isEmpty()) {
            return false;
        }
        if (mVar != null) {
            z = mVar.mo14682a(rVar);
        }
        Iterator<WeakReference<MenuPresenter>> it = this.f788I.iterator();
        while (it.hasNext()) {
            WeakReference<MenuPresenter> next = it.next();
            MenuPresenter mVar2 = next.get();
            if (mVar2 == null) {
                this.f788I.remove(next);
            } else if (!z) {
                z = mVar2.mo14682a(rVar);
            }
        }
        return z;
    }

    /* renamed from: e */
    private void m38279e(Bundle bundle) {
        Parcelable f;
        if (!this.f788I.isEmpty()) {
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            Iterator<WeakReference<MenuPresenter>> it = this.f788I.iterator();
            while (it.hasNext()) {
                WeakReference<MenuPresenter> next = it.next();
                MenuPresenter mVar = next.get();
                if (mVar == null) {
                    this.f788I.remove(next);
                } else {
                    int c = mVar.mo14673c();
                    if (c > 0 && (f = mVar.mo14667f()) != null) {
                        sparseArray.put(c, f);
                    }
                }
            }
            bundle.putSparseParcelableArray(f776k, sparseArray);
        }
    }

    /* renamed from: f */
    private void m38275f(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(f776k);
        if (sparseParcelableArray != null && !this.f788I.isEmpty()) {
            Iterator<WeakReference<MenuPresenter>> it = this.f788I.iterator();
            while (it.hasNext()) {
                WeakReference<MenuPresenter> next = it.next();
                MenuPresenter mVar = next.get();
                if (mVar == null) {
                    this.f788I.remove(next);
                } else {
                    int c = mVar.mo14673c();
                    if (c > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(c)) != null) {
                        mVar.mo14689a(parcelable);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m38304a(Bundle bundle) {
        m38279e(bundle);
    }

    /* renamed from: b */
    public void m38290b(Bundle bundle) {
        m38275f(bundle);
    }

    /* renamed from: c */
    public void m38284c(Bundle bundle) {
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
                    bundle.putInt(f778m, item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuBuilder) item.getSubMenu()).m38284c(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo38195a(), sparseArray);
        }
    }

    /* renamed from: d */
    public void m38282d(Bundle bundle) {
        MenuItem findItem;
        if (bundle != null) {
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo38195a());
            int size = size();
            for (int i = 0; i < size; i++) {
                MenuItem item = getItem(i);
                View actionView = item.getActionView();
                if (!(actionView == null || actionView.getId() == -1)) {
                    actionView.restoreHierarchyState(sparseParcelableArray);
                }
                if (item.hasSubMenu()) {
                    ((SubMenuBuilder) item.getSubMenu()).m38282d(bundle);
                }
            }
            int i2 = bundle.getInt(f778m);
            if (i2 > 0 && (findItem = findItem(i2)) != null) {
                findItem.expandActionView();
            }
        }
    }

    /* renamed from: a */
    public void mo38194a(AbstractC0150a aVar) {
        this.f799s = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public MenuItem mo15284a(int i, int i2, int i3, CharSequence charSequence) {
        int g = m38272g(i3);
        MenuItemImpl a = m38309a(i, i2, i3, g, charSequence, this.f806z);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f780A;
        if (contextMenuInfo != null) {
            a.m38252a(contextMenuInfo);
        }
        ArrayList<MenuItemImpl> arrayList = this.f800t;
        arrayList.add(m38293a(arrayList, g), a);
        mo14647c(true);
        return a;
    }

    /* renamed from: a */
    private MenuItemImpl m38309a(int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        return new MenuItemImpl(this, i, i2, i3, i4, charSequence, i5);
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return mo15284a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return mo15284a(0, 0, 0, this.f796p.getString(i));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return mo15284a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return mo15284a(i, i2, i3, this.f796p.getString(i4));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.f796p.getString(i));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        MenuItemImpl iVar = (MenuItemImpl) mo15284a(i, i2, i3, charSequence);
        SubMenuBuilder rVar = new SubMenuBuilder(this.f795o, this, iVar);
        iVar.m38249a(rVar);
        return rVar;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.f796p.getString(i4));
    }

    @Override // androidx.core.p023d.p024a.SupportMenu, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f790K = z;
    }

    /* renamed from: b */
    public boolean mo38191b() {
        return this.f790K;
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        PackageManager packageManager = this.f795o.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = queryIntentActivityOptions != null ? queryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i5 = 0; i5 < size; i5++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i5);
            Intent intent2 = new Intent(resolveInfo.specificIndex < 0 ? intent : intentArr[resolveInfo.specificIndex]);
            intent2.setComponent(new ComponentName(resolveInfo.activityInfo.applicationInfo.packageName, resolveInfo.activityInfo.name));
            MenuItem intent3 = add(i, i2, i3, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && resolveInfo.specificIndex >= 0) {
                menuItemArr[resolveInfo.specificIndex] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        m38306a(m38285c(i), true);
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        int d = m38283d(i);
        if (d >= 0) {
            int size = this.f800t.size() - d;
            int i2 = 0;
            while (true) {
                i2++;
                if (i2 >= size || this.f800t.get(d).getGroupId() != i) {
                    break;
                }
                m38306a(d, false);
            }
            mo14647c(true);
        }
    }

    /* renamed from: a */
    private void m38306a(int i, boolean z) {
        if (i >= 0 && i < this.f800t.size()) {
            this.f800t.remove(i);
            if (z) {
                mo14647c(true);
            }
        }
    }

    /* renamed from: b */
    public void m38291b(int i) {
        m38306a(i, true);
    }

    /* renamed from: c */
    public void m38286c() {
        this.f782C = true;
        clear();
        clearHeader();
        this.f788I.clear();
        this.f782C = false;
        this.f783D = false;
        this.f784E = false;
        mo14647c(true);
    }

    @Override // android.view.Menu
    public void clear() {
        MenuItemImpl iVar = this.f789J;
        if (iVar != null) {
            mo38188d(iVar);
        }
        this.f800t.clear();
        mo14647c(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m38302a(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f800t.size();
        m38269i();
        for (int i = 0; i < size; i++) {
            MenuItemImpl iVar = this.f800t.get(i);
            if (iVar.getGroupId() == groupId && iVar.m38235j() && iVar.isCheckable()) {
                iVar.m38244b(iVar == menuItem);
            }
        }
        m38268j();
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        int size = this.f800t.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl iVar = this.f800t.get(i2);
            if (iVar.getGroupId() == i) {
                iVar.m38246a(z2);
                iVar.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        int size = this.f800t.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl iVar = this.f800t.get(i2);
            if (iVar.getGroupId() == i && iVar.m38243c(z)) {
                z2 = true;
            }
        }
        if (z2) {
            mo14647c(true);
        }
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        int size = this.f800t.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl iVar = this.f800t.get(i2);
            if (iVar.getGroupId() == i) {
                iVar.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f791L) {
            return true;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f800t.get(i).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        MenuItem findItem;
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl iVar = this.f800t.get(i2);
            if (iVar.getItemId() == i) {
                return iVar;
            }
            if (iVar.hasSubMenu() && (findItem = iVar.getSubMenu().findItem(i)) != null) {
                return findItem;
            }
        }
        return null;
    }

    /* renamed from: c */
    public int m38285c(int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f800t.get(i2).getItemId() == i) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: d */
    public int m38283d(int i) {
        return m38310a(i, 0);
    }

    /* renamed from: a */
    public int m38310a(int i, int i2) {
        int size = size();
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < size) {
            if (this.f800t.get(i2).getGroupId() == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    @Override // android.view.Menu
    public int size() {
        return this.f800t.size();
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return this.f800t.get(i);
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return m38308a(i, keyEvent) != null;
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f797q = z;
        mo14647c(false);
    }

    /* renamed from: g */
    private static int m38272g(int i) {
        int i2 = ((-65536) & i) >> 16;
        if (i2 >= 0) {
            int[] iArr = f779n;
            if (i2 < iArr.length) {
                return (i & 65535) | (iArr[i2] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean mo38189d() {
        return this.f797q;
    }

    /* renamed from: a */
    public void mo38192a(boolean z) {
        if (this.f798r != z) {
            m38271g(z);
            mo14647c(false);
        }
    }

    /* renamed from: g */
    private void m38271g(boolean z) {
        boolean z2 = true;
        if (!z || this.f796p.getConfiguration().keyboard == 1 || !ViewConfigurationCompat.m34856c(ViewConfiguration.get(this.f795o), this.f795o)) {
            z2 = false;
        }
        this.f798r = z2;
    }

    /* renamed from: e */
    public boolean mo38187e() {
        return this.f798r;
    }

    /* renamed from: f */
    Resources m38277f() {
        return this.f796p;
    }

    /* renamed from: g */
    public Context m38273g() {
        return this.f795o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean mo38193a(MenuBuilder fVar, MenuItem menuItem) {
        AbstractC0150a aVar = this.f799s;
        return aVar != null && aVar.mo14616a(fVar, menuItem);
    }

    /* renamed from: h */
    public void m38270h() {
        AbstractC0150a aVar = this.f799s;
        if (aVar != null) {
            aVar.mo14617a(this);
        }
    }

    /* renamed from: a */
    private static int m38293a(ArrayList<MenuItemImpl> arrayList, int i) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).m38241e() <= i) {
                return size + 1;
            }
        }
        return 0;
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        MenuItemImpl a = m38308a(i, keyEvent);
        boolean a2 = a != null ? m38301a(a, i2) : false;
        if ((i2 & 2) != 0) {
            m38287b(true);
        }
        return a2;
    }

    /* renamed from: a */
    void m38292a(List<MenuItemImpl> list, int i, KeyEvent keyEvent) {
        boolean d = mo38189d();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            int size = this.f800t.size();
            for (int i2 = 0; i2 < size; i2++) {
                MenuItemImpl iVar = this.f800t.get(i2);
                if (iVar.hasSubMenu()) {
                    ((MenuBuilder) iVar.getSubMenu()).m38292a(list, i, keyEvent);
                }
                char alphabeticShortcut = d ? iVar.getAlphabeticShortcut() : iVar.getNumericShortcut();
                if (((modifiers & SupportMenu.f3364h) == ((d ? iVar.getAlphabeticModifiers() : iVar.getNumericModifiers()) & SupportMenu.f3364h)) && alphabeticShortcut != 0 && ((alphabeticShortcut == keyData.meta[0] || alphabeticShortcut == keyData.meta[2] || (d && alphabeticShortcut == '\b' && i == 67)) && iVar.isEnabled())) {
                    list.add(iVar);
                }
            }
        }
    }

    /* renamed from: a */
    MenuItemImpl m38308a(int i, KeyEvent keyEvent) {
        char c;
        ArrayList<MenuItemImpl> arrayList = this.f787H;
        arrayList.clear();
        m38292a(arrayList, i, keyEvent);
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
        boolean d = mo38189d();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl iVar = arrayList.get(i2);
            if (d) {
                c = iVar.getAlphabeticShortcut();
            } else {
                c = iVar.getNumericShortcut();
            }
            if ((c == keyData.meta[0] && (metaState & 2) == 0) || ((c == keyData.meta[2] && (metaState & 2) != 0) || (d && c == '\b' && i == 67))) {
                return iVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return m38301a(findItem(i), i2);
    }

    /* renamed from: a */
    public boolean m38301a(MenuItem menuItem, int i) {
        return m38300a(menuItem, (MenuPresenter) null, i);
    }

    /* renamed from: a */
    public boolean m38300a(MenuItem menuItem, MenuPresenter mVar, int i) {
        MenuItemImpl iVar = (MenuItemImpl) menuItem;
        if (iVar == null || !iVar.isEnabled()) {
            return false;
        }
        boolean a = iVar.m38255a();
        ActionProvider d = iVar.mo35778d();
        boolean z = d != null && d.mo34762c();
        if (iVar.m38229p()) {
            a |= iVar.expandActionView();
            if (a) {
                m38287b(true);
            }
        } else if (iVar.hasSubMenu() || z) {
            if ((i & 4) == 0) {
                m38287b(false);
            }
            if (!iVar.hasSubMenu()) {
                iVar.m38249a(new SubMenuBuilder(m38273g(), this, iVar));
            }
            SubMenuBuilder rVar = (SubMenuBuilder) iVar.getSubMenu();
            if (z) {
                d.mo34767a(rVar);
            }
            a |= m38295a(rVar, mVar);
            if (!a) {
                m38287b(true);
            }
        } else if ((i & 1) == 0) {
            m38287b(true);
        }
        return a;
    }

    /* renamed from: b */
    public final void m38287b(boolean z) {
        if (!this.f786G) {
            this.f786G = true;
            Iterator<WeakReference<MenuPresenter>> it = this.f788I.iterator();
            while (it.hasNext()) {
                WeakReference<MenuPresenter> next = it.next();
                MenuPresenter mVar = next.get();
                if (mVar == null) {
                    this.f788I.remove(next);
                } else {
                    mVar.mo14685a(this, z);
                }
            }
            this.f786G = false;
        }
    }

    @Override // android.view.Menu
    public void close() {
        m38287b(true);
    }

    /* renamed from: c */
    public void mo14647c(boolean z) {
        if (!this.f782C) {
            if (z) {
                this.f802v = true;
                this.f805y = true;
            }
            m38274f(z);
            return;
        }
        this.f783D = true;
        if (z) {
            this.f784E = true;
        }
    }

    /* renamed from: i */
    public void m38269i() {
        if (!this.f782C) {
            this.f782C = true;
            this.f783D = false;
            this.f784E = false;
        }
    }

    /* renamed from: j */
    public void m38268j() {
        this.f782C = false;
        if (this.f783D) {
            this.f783D = false;
            mo14647c(this.f784E);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m38298a(MenuItemImpl iVar) {
        this.f802v = true;
        mo14647c(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m38289b(MenuItemImpl iVar) {
        this.f805y = true;
        mo14647c(true);
    }

    @NonNull
    /* renamed from: k */
    public ArrayList<MenuItemImpl> m38267k() {
        if (!this.f802v) {
            return this.f801u;
        }
        this.f801u.clear();
        int size = this.f800t.size();
        for (int i = 0; i < size; i++) {
            MenuItemImpl iVar = this.f800t.get(i);
            if (iVar.isVisible()) {
                this.f801u.add(iVar);
            }
        }
        this.f802v = false;
        this.f805y = true;
        return this.f801u;
    }

    /* renamed from: l */
    public void m38266l() {
        ArrayList<MenuItemImpl> k = m38267k();
        if (this.f805y) {
            Iterator<WeakReference<MenuPresenter>> it = this.f788I.iterator();
            boolean z = false;
            while (it.hasNext()) {
                WeakReference<MenuPresenter> next = it.next();
                MenuPresenter mVar = next.get();
                if (mVar == null) {
                    this.f788I.remove(next);
                } else {
                    z |= mVar.mo14679b();
                }
            }
            if (z) {
                this.f803w.clear();
                this.f804x.clear();
                int size = k.size();
                for (int i = 0; i < size; i++) {
                    MenuItemImpl iVar = k.get(i);
                    if (iVar.m38232m()) {
                        this.f803w.add(iVar);
                    } else {
                        this.f804x.add(iVar);
                    }
                }
            } else {
                this.f803w.clear();
                this.f804x.clear();
                this.f804x.addAll(m38267k());
            }
            this.f805y = false;
        }
    }

    /* renamed from: m */
    public ArrayList<MenuItemImpl> m38265m() {
        m38266l();
        return this.f803w;
    }

    /* renamed from: n */
    public ArrayList<MenuItemImpl> m38264n() {
        m38266l();
        return this.f804x;
    }

    public void clearHeader() {
        this.f793b = null;
        this.f792a = null;
        this.f794c = null;
        mo14647c(false);
    }

    /* renamed from: a */
    private void m38307a(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        Resources f = m38277f();
        if (view != null) {
            this.f794c = view;
            this.f792a = null;
            this.f793b = null;
        } else {
            if (i > 0) {
                this.f792a = f.getText(i);
            } else if (charSequence != null) {
                this.f792a = charSequence;
            }
            if (i2 > 0) {
                this.f793b = ContextCompat.m35941a(m38273g(), i2);
            } else if (drawable != null) {
                this.f793b = drawable;
            }
            this.f794c = null;
        }
        mo14647c(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public MenuBuilder m38294a(CharSequence charSequence) {
        m38307a(0, charSequence, 0, null, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public MenuBuilder m38280e(int i) {
        m38307a(i, null, 0, null, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public MenuBuilder m38305a(Drawable drawable) {
        m38307a(0, null, 0, drawable, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public MenuBuilder m38276f(int i) {
        m38307a(0, null, i, null, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public MenuBuilder m38299a(View view) {
        m38307a(0, null, 0, null, view);
        return this;
    }

    /* renamed from: o */
    public CharSequence m38263o() {
        return this.f792a;
    }

    /* renamed from: p */
    public Drawable m38262p() {
        return this.f793b;
    }

    /* renamed from: q */
    public View m38261q() {
        return this.f794c;
    }

    /* renamed from: a */
    public void m38303a(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f780A = contextMenuInfo;
    }

    /* renamed from: d */
    public void m38281d(boolean z) {
        this.f785F = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public boolean m38260s() {
        return this.f785F;
    }

    /* renamed from: c */
    public boolean mo38190c(MenuItemImpl iVar) {
        boolean z = false;
        if (this.f788I.isEmpty()) {
            return false;
        }
        m38269i();
        Iterator<WeakReference<MenuPresenter>> it = this.f788I.iterator();
        while (it.hasNext()) {
            WeakReference<MenuPresenter> next = it.next();
            MenuPresenter mVar = next.get();
            if (mVar == null) {
                this.f788I.remove(next);
            } else {
                z = mVar.mo14686a(this, iVar);
                if (z) {
                    break;
                }
            }
        }
        m38268j();
        if (z) {
            this.f789J = iVar;
        }
        return z;
    }

    /* renamed from: d */
    public boolean mo38188d(MenuItemImpl iVar) {
        boolean z = false;
        if (this.f788I.isEmpty() || this.f789J != iVar) {
            return false;
        }
        m38269i();
        Iterator<WeakReference<MenuPresenter>> it = this.f788I.iterator();
        while (it.hasNext()) {
            WeakReference<MenuPresenter> next = it.next();
            MenuPresenter mVar = next.get();
            if (mVar == null) {
                this.f788I.remove(next);
            } else {
                z = mVar.mo14675b(this, iVar);
                if (z) {
                    break;
                }
            }
        }
        m38268j();
        if (z) {
            this.f789J = null;
        }
        return z;
    }

    /* renamed from: t */
    public MenuItemImpl m38259t() {
        return this.f789J;
    }

    /* renamed from: e */
    public void m38278e(boolean z) {
        this.f791L = z;
    }
}
