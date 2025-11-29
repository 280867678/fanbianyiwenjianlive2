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
import androidx.core.p026d.p027a.SupportMenu;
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
    private static final String f769j = "MenuBuilder";

    /* renamed from: k */
    private static final String f770k = "android:menu:presenters";

    /* renamed from: l */
    private static final String f771l = "android:menu:actionviewstates";

    /* renamed from: m */
    private static final String f772m = "android:menu:expandedactionview";

    /* renamed from: n */
    private static final int[] f773n = {1, 4, 5, 3, 2, 0};

    /* renamed from: A */
    private ContextMenu.ContextMenuInfo f774A;

    /* renamed from: I */
    private MenuItemImpl f782I;

    /* renamed from: K */
    private boolean f784K;

    /* renamed from: a */
    CharSequence f785a;

    /* renamed from: b */
    Drawable f786b;

    /* renamed from: c */
    View f787c;

    /* renamed from: o */
    private final Context f788o;

    /* renamed from: p */
    private final Resources f789p;

    /* renamed from: q */
    private boolean f790q;

    /* renamed from: r */
    private boolean f791r;

    /* renamed from: s */
    private AbstractC0154a f792s;

    /* renamed from: z */
    private int f799z = 0;

    /* renamed from: B */
    private boolean f775B = false;

    /* renamed from: C */
    private boolean f776C = false;

    /* renamed from: D */
    private boolean f777D = false;

    /* renamed from: E */
    private boolean f778E = false;

    /* renamed from: F */
    private boolean f779F = false;

    /* renamed from: G */
    private ArrayList<MenuItemImpl> f780G = new ArrayList<>();

    /* renamed from: H */
    private CopyOnWriteArrayList<WeakReference<MenuPresenter>> f781H = new CopyOnWriteArrayList<>();

    /* renamed from: J */
    private boolean f783J = false;

    /* renamed from: t */
    private ArrayList<MenuItemImpl> f793t = new ArrayList<>();

    /* renamed from: u */
    private ArrayList<MenuItemImpl> f794u = new ArrayList<>();

    /* renamed from: v */
    private boolean f795v = true;

    /* renamed from: w */
    private ArrayList<MenuItemImpl> f796w = new ArrayList<>();

    /* renamed from: x */
    private ArrayList<MenuItemImpl> f797x = new ArrayList<>();

    /* renamed from: y */
    private boolean f798y = true;

    /* compiled from: MenuBuilder.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: androidx.appcompat.view.menu.f$a */
    /* loaded from: classes.dex */
    public interface AbstractC0154a {
        /* renamed from: a */
        void mo17202a(@NonNull MenuBuilder fVar);

        /* renamed from: a */
        boolean mo17201a(@NonNull MenuBuilder fVar, @NonNull MenuItem menuItem);
    }

    /* compiled from: MenuBuilder.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: androidx.appcompat.view.menu.f$b */
    /* loaded from: classes.dex */
    public interface AbstractC0155b {
        /* renamed from: a */
        boolean mo43045a(MenuItemImpl iVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public String mo43119a() {
        return f771l;
    }

    /* renamed from: r */
    public MenuBuilder mo43110r() {
        return this;
    }

    public MenuBuilder(Context context) {
        this.f788o = context;
        this.f789p = context.getResources();
        m43195g(true);
    }

    /* renamed from: a */
    public MenuBuilder m43235a(int i) {
        this.f799z = i;
        return this;
    }

    /* renamed from: a */
    public void m43221a(MenuPresenter mVar) {
        m43220a(mVar, this.f788o);
    }

    /* renamed from: a */
    public void m43220a(MenuPresenter mVar, Context context) {
        this.f781H.add(new WeakReference<>(mVar));
        mVar.mo17277a(context, this);
        this.f798y = true;
    }

    /* renamed from: b */
    public void m43212b(MenuPresenter mVar) {
        Iterator<WeakReference<MenuPresenter>> it = this.f781H.iterator();
        while (it.hasNext()) {
            WeakReference<MenuPresenter> next = it.next();
            MenuPresenter mVar2 = next.get();
            if (mVar2 == null || mVar2 == mVar) {
                this.f781H.remove(next);
            }
        }
    }

    /* renamed from: f */
    private void m43198f(boolean z) {
        if (!this.f781H.isEmpty()) {
            m43193i();
            Iterator<WeakReference<MenuPresenter>> it = this.f781H.iterator();
            while (it.hasNext()) {
                WeakReference<MenuPresenter> next = it.next();
                MenuPresenter mVar = next.get();
                if (mVar == null) {
                    this.f781H.remove(next);
                } else {
                    mVar.mo17265a(z);
                }
            }
            m43192j();
        }
    }

    /* renamed from: a */
    private boolean m43219a(SubMenuBuilder rVar, MenuPresenter mVar) {
        boolean z = false;
        if (this.f781H.isEmpty()) {
            return false;
        }
        if (mVar != null) {
            z = mVar.mo17267a(rVar);
        }
        Iterator<WeakReference<MenuPresenter>> it = this.f781H.iterator();
        while (it.hasNext()) {
            WeakReference<MenuPresenter> next = it.next();
            MenuPresenter mVar2 = next.get();
            if (mVar2 == null) {
                this.f781H.remove(next);
            } else if (!z) {
                z = mVar2.mo17267a(rVar);
            }
        }
        return z;
    }

    /* renamed from: e */
    private void m43203e(Bundle bundle) {
        Parcelable f;
        if (!this.f781H.isEmpty()) {
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            Iterator<WeakReference<MenuPresenter>> it = this.f781H.iterator();
            while (it.hasNext()) {
                WeakReference<MenuPresenter> next = it.next();
                MenuPresenter mVar = next.get();
                if (mVar == null) {
                    this.f781H.remove(next);
                } else {
                    int c = mVar.mo17258c();
                    if (c > 0 && (f = mVar.mo17252f()) != null) {
                        sparseArray.put(c, f);
                    }
                }
            }
            bundle.putSparseParcelableArray(f770k, sparseArray);
        }
    }

    /* renamed from: f */
    private void m43199f(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(f770k);
        if (sparseParcelableArray != null && !this.f781H.isEmpty()) {
            Iterator<WeakReference<MenuPresenter>> it = this.f781H.iterator();
            while (it.hasNext()) {
                WeakReference<MenuPresenter> next = it.next();
                MenuPresenter mVar = next.get();
                if (mVar == null) {
                    this.f781H.remove(next);
                } else {
                    int c = mVar.mo17258c();
                    if (c > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(c)) != null) {
                        mVar.mo17274a(parcelable);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m43228a(Bundle bundle) {
        m43203e(bundle);
    }

    /* renamed from: b */
    public void m43214b(Bundle bundle) {
        m43199f(bundle);
    }

    /* renamed from: c */
    public void m43208c(Bundle bundle) {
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
                    bundle.putInt(f772m, item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuBuilder) item.getSubMenu()).m43208c(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo43119a(), sparseArray);
        }
    }

    /* renamed from: d */
    public void m43206d(Bundle bundle) {
        MenuItem findItem;
        if (bundle != null) {
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo43119a());
            int size = size();
            for (int i = 0; i < size; i++) {
                MenuItem item = getItem(i);
                View actionView = item.getActionView();
                if (!(actionView == null || actionView.getId() == -1)) {
                    actionView.restoreHierarchyState(sparseParcelableArray);
                }
                if (item.hasSubMenu()) {
                    ((SubMenuBuilder) item.getSubMenu()).m43206d(bundle);
                }
            }
            int i2 = bundle.getInt(f772m);
            if (i2 > 0 && (findItem = findItem(i2)) != null) {
                findItem.expandActionView();
            }
        }
    }

    /* renamed from: a */
    public void mo43118a(AbstractC0154a aVar) {
        this.f792s = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public MenuItem mo17869a(int i, int i2, int i3, CharSequence charSequence) {
        int g = m43196g(i3);
        MenuItemImpl a = m43233a(i, i2, i3, g, charSequence, this.f799z);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f774A;
        if (contextMenuInfo != null) {
            a.m43176a(contextMenuInfo);
        }
        ArrayList<MenuItemImpl> arrayList = this.f793t;
        arrayList.add(m43217a(arrayList, g), a);
        mo17232c(true);
        return a;
    }

    /* renamed from: a */
    private MenuItemImpl m43233a(int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        return new MenuItemImpl(this, i, i2, i3, i4, charSequence, i5);
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return mo17869a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return mo17869a(0, 0, 0, this.f789p.getString(i));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return mo17869a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return mo17869a(i, i2, i3, this.f789p.getString(i4));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.f789p.getString(i));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        MenuItemImpl iVar = (MenuItemImpl) mo17869a(i, i2, i3, charSequence);
        SubMenuBuilder rVar = new SubMenuBuilder(this.f788o, this, iVar);
        iVar.m43173a(rVar);
        return rVar;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.f789p.getString(i4));
    }

    @Override // androidx.core.p026d.p027a.SupportMenu, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f783J = z;
    }

    /* renamed from: b */
    public boolean mo43115b() {
        return this.f783J;
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        PackageManager packageManager = this.f788o.getPackageManager();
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
        m43230a(m43209c(i), true);
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        int d = m43207d(i);
        if (d >= 0) {
            int size = this.f793t.size() - d;
            int i2 = 0;
            while (true) {
                i2++;
                if (i2 >= size || this.f793t.get(d).getGroupId() != i) {
                    break;
                }
                m43230a(d, false);
            }
            mo17232c(true);
        }
    }

    /* renamed from: a */
    private void m43230a(int i, boolean z) {
        if (i >= 0 && i < this.f793t.size()) {
            this.f793t.remove(i);
            if (z) {
                mo17232c(true);
            }
        }
    }

    /* renamed from: b */
    public void m43215b(int i) {
        m43230a(i, true);
    }

    /* renamed from: c */
    public void m43210c() {
        this.f775B = true;
        clear();
        clearHeader();
        this.f781H.clear();
        this.f775B = false;
        this.f776C = false;
        this.f777D = false;
        mo17232c(true);
    }

    @Override // android.view.Menu
    public void clear() {
        MenuItemImpl iVar = this.f782I;
        if (iVar != null) {
            mo43112d(iVar);
        }
        this.f793t.clear();
        mo17232c(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m43226a(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f793t.size();
        m43193i();
        for (int i = 0; i < size; i++) {
            MenuItemImpl iVar = this.f793t.get(i);
            if (iVar.getGroupId() == groupId && iVar.m43159j() && iVar.isCheckable()) {
                iVar.m43168b(iVar == menuItem);
            }
        }
        m43192j();
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        int size = this.f793t.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl iVar = this.f793t.get(i2);
            if (iVar.getGroupId() == i) {
                iVar.m43170a(z2);
                iVar.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        int size = this.f793t.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl iVar = this.f793t.get(i2);
            if (iVar.getGroupId() == i && iVar.m43167c(z)) {
                z2 = true;
            }
        }
        if (z2) {
            mo17232c(true);
        }
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        int size = this.f793t.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl iVar = this.f793t.get(i2);
            if (iVar.getGroupId() == i) {
                iVar.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f784K) {
            return true;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f793t.get(i).isVisible()) {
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
            MenuItemImpl iVar = this.f793t.get(i2);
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
    public int m43209c(int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f793t.get(i2).getItemId() == i) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: d */
    public int m43207d(int i) {
        return m43234a(i, 0);
    }

    /* renamed from: a */
    public int m43234a(int i, int i2) {
        int size = size();
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < size) {
            if (this.f793t.get(i2).getGroupId() == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    @Override // android.view.Menu
    public int size() {
        return this.f793t.size();
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return this.f793t.get(i);
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return m43232a(i, keyEvent) != null;
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f790q = z;
        mo17232c(false);
    }

    /* renamed from: g */
    private static int m43196g(int i) {
        int i2 = ((-65536) & i) >> 16;
        if (i2 >= 0) {
            int[] iArr = f773n;
            if (i2 < iArr.length) {
                return (i & 65535) | (iArr[i2] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean mo43113d() {
        return this.f790q;
    }

    /* renamed from: a */
    public void mo43116a(boolean z) {
        if (this.f791r != z) {
            m43195g(z);
            mo17232c(false);
        }
    }

    /* renamed from: g */
    private void m43195g(boolean z) {
        boolean z2 = true;
        if (!z || this.f789p.getConfiguration().keyboard == 1 || !ViewConfigurationCompat.m38608c(ViewConfiguration.get(this.f788o), this.f788o)) {
            z2 = false;
        }
        this.f791r = z2;
    }

    /* renamed from: e */
    public boolean mo43111e() {
        return this.f791r;
    }

    /* renamed from: f */
    Resources m43201f() {
        return this.f789p;
    }

    /* renamed from: g */
    public Context m43197g() {
        return this.f788o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean mo43117a(@NonNull MenuBuilder fVar, @NonNull MenuItem menuItem) {
        AbstractC0154a aVar = this.f792s;
        return aVar != null && aVar.mo17201a(fVar, menuItem);
    }

    /* renamed from: h */
    public void m43194h() {
        AbstractC0154a aVar = this.f792s;
        if (aVar != null) {
            aVar.mo17202a(this);
        }
    }

    /* renamed from: a */
    private static int m43217a(ArrayList<MenuItemImpl> arrayList, int i) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).m43165e() <= i) {
                return size + 1;
            }
        }
        return 0;
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        MenuItemImpl a = m43232a(i, keyEvent);
        boolean a2 = a != null ? m43225a(a, i2) : false;
        if ((i2 & 2) != 0) {
            m43211b(true);
        }
        return a2;
    }

    /* renamed from: a */
    void m43216a(List<MenuItemImpl> list, int i, KeyEvent keyEvent) {
        boolean d = mo43113d();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            int size = this.f793t.size();
            for (int i2 = 0; i2 < size; i2++) {
                MenuItemImpl iVar = this.f793t.get(i2);
                if (iVar.hasSubMenu()) {
                    ((MenuBuilder) iVar.getSubMenu()).m43216a(list, i, keyEvent);
                }
                char alphabeticShortcut = d ? iVar.getAlphabeticShortcut() : iVar.getNumericShortcut();
                if (((modifiers & SupportMenu.f4725h) == ((d ? iVar.getAlphabeticModifiers() : iVar.getNumericModifiers()) & SupportMenu.f4725h)) && alphabeticShortcut != 0 && ((alphabeticShortcut == keyData.meta[0] || alphabeticShortcut == keyData.meta[2] || (d && alphabeticShortcut == '\b' && i == 67)) && iVar.isEnabled())) {
                    list.add(iVar);
                }
            }
        }
    }

    /* renamed from: a */
    MenuItemImpl m43232a(int i, KeyEvent keyEvent) {
        char c;
        ArrayList<MenuItemImpl> arrayList = this.f780G;
        arrayList.clear();
        m43216a(arrayList, i, keyEvent);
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
        boolean d = mo43113d();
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
        return m43225a(findItem(i), i2);
    }

    /* renamed from: a */
    public boolean m43225a(MenuItem menuItem, int i) {
        return m43224a(menuItem, (MenuPresenter) null, i);
    }

    /* renamed from: a */
    public boolean m43224a(MenuItem menuItem, MenuPresenter mVar, int i) {
        MenuItemImpl iVar = (MenuItemImpl) menuItem;
        if (iVar == null || !iVar.isEnabled()) {
            return false;
        }
        boolean a = iVar.m43179a();
        ActionProvider d = iVar.mo39568d();
        boolean z = d != null && d.mo38479c();
        if (iVar.m43153p()) {
            a |= iVar.expandActionView();
            if (a) {
                m43211b(true);
            }
        } else if (iVar.hasSubMenu() || z) {
            if ((i & 4) == 0) {
                m43211b(false);
            }
            if (!iVar.hasSubMenu()) {
                iVar.m43173a(new SubMenuBuilder(m43197g(), this, iVar));
            }
            SubMenuBuilder rVar = (SubMenuBuilder) iVar.getSubMenu();
            if (z) {
                d.mo38484a(rVar);
            }
            a |= m43219a(rVar, mVar);
            if (!a) {
                m43211b(true);
            }
        } else if ((i & 1) == 0) {
            m43211b(true);
        }
        return a;
    }

    /* renamed from: b */
    public final void m43211b(boolean z) {
        if (!this.f779F) {
            this.f779F = true;
            Iterator<WeakReference<MenuPresenter>> it = this.f781H.iterator();
            while (it.hasNext()) {
                WeakReference<MenuPresenter> next = it.next();
                MenuPresenter mVar = next.get();
                if (mVar == null) {
                    this.f781H.remove(next);
                } else {
                    mVar.mo17270a(this, z);
                }
            }
            this.f779F = false;
        }
    }

    @Override // android.view.Menu
    public void close() {
        m43211b(true);
    }

    /* renamed from: c */
    public void mo17232c(boolean z) {
        if (!this.f775B) {
            if (z) {
                this.f795v = true;
                this.f798y = true;
            }
            m43198f(z);
            return;
        }
        this.f776C = true;
        if (z) {
            this.f777D = true;
        }
    }

    /* renamed from: i */
    public void m43193i() {
        if (!this.f775B) {
            this.f775B = true;
            this.f776C = false;
            this.f777D = false;
        }
    }

    /* renamed from: j */
    public void m43192j() {
        this.f775B = false;
        if (this.f776C) {
            this.f776C = false;
            mo17232c(this.f777D);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m43222a(MenuItemImpl iVar) {
        this.f795v = true;
        mo17232c(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m43213b(MenuItemImpl iVar) {
        this.f798y = true;
        mo17232c(true);
    }

    @NonNull
    /* renamed from: k */
    public ArrayList<MenuItemImpl> m43191k() {
        if (!this.f795v) {
            return this.f794u;
        }
        this.f794u.clear();
        int size = this.f793t.size();
        for (int i = 0; i < size; i++) {
            MenuItemImpl iVar = this.f793t.get(i);
            if (iVar.isVisible()) {
                this.f794u.add(iVar);
            }
        }
        this.f795v = false;
        this.f798y = true;
        return this.f794u;
    }

    /* renamed from: l */
    public void m43190l() {
        ArrayList<MenuItemImpl> k = m43191k();
        if (this.f798y) {
            Iterator<WeakReference<MenuPresenter>> it = this.f781H.iterator();
            boolean z = false;
            while (it.hasNext()) {
                WeakReference<MenuPresenter> next = it.next();
                MenuPresenter mVar = next.get();
                if (mVar == null) {
                    this.f781H.remove(next);
                } else {
                    z |= mVar.mo17264b();
                }
            }
            if (z) {
                this.f796w.clear();
                this.f797x.clear();
                int size = k.size();
                for (int i = 0; i < size; i++) {
                    MenuItemImpl iVar = k.get(i);
                    if (iVar.m43156m()) {
                        this.f796w.add(iVar);
                    } else {
                        this.f797x.add(iVar);
                    }
                }
            } else {
                this.f796w.clear();
                this.f797x.clear();
                this.f797x.addAll(m43191k());
            }
            this.f798y = false;
        }
    }

    /* renamed from: m */
    public ArrayList<MenuItemImpl> m43189m() {
        m43190l();
        return this.f796w;
    }

    /* renamed from: n */
    public ArrayList<MenuItemImpl> m43188n() {
        m43190l();
        return this.f797x;
    }

    public void clearHeader() {
        this.f786b = null;
        this.f785a = null;
        this.f787c = null;
        mo17232c(false);
    }

    /* renamed from: a */
    private void m43231a(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        Resources f = m43201f();
        if (view != null) {
            this.f787c = view;
            this.f785a = null;
            this.f786b = null;
        } else {
            if (i > 0) {
                this.f785a = f.getText(i);
            } else if (charSequence != null) {
                this.f785a = charSequence;
            }
            if (i2 > 0) {
                this.f786b = ContextCompat.m39737a(m43197g(), i2);
            } else if (drawable != null) {
                this.f786b = drawable;
            }
            this.f787c = null;
        }
        mo17232c(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public MenuBuilder m43218a(CharSequence charSequence) {
        m43231a(0, charSequence, 0, null, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public MenuBuilder m43204e(int i) {
        m43231a(i, null, 0, null, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public MenuBuilder m43229a(Drawable drawable) {
        m43231a(0, null, 0, drawable, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public MenuBuilder m43200f(int i) {
        m43231a(0, null, i, null, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public MenuBuilder m43223a(View view) {
        m43231a(0, null, 0, null, view);
        return this;
    }

    /* renamed from: o */
    public CharSequence m43187o() {
        return this.f785a;
    }

    /* renamed from: p */
    public Drawable m43186p() {
        return this.f786b;
    }

    /* renamed from: q */
    public View m43185q() {
        return this.f787c;
    }

    /* renamed from: a */
    public void m43227a(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f774A = contextMenuInfo;
    }

    /* renamed from: d */
    public void m43205d(boolean z) {
        this.f778E = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public boolean m43184s() {
        return this.f778E;
    }

    /* renamed from: c */
    public boolean mo43114c(MenuItemImpl iVar) {
        boolean z = false;
        if (this.f781H.isEmpty()) {
            return false;
        }
        m43193i();
        Iterator<WeakReference<MenuPresenter>> it = this.f781H.iterator();
        while (it.hasNext()) {
            WeakReference<MenuPresenter> next = it.next();
            MenuPresenter mVar = next.get();
            if (mVar == null) {
                this.f781H.remove(next);
            } else {
                z = mVar.mo17271a(this, iVar);
                if (z) {
                    break;
                }
            }
        }
        m43192j();
        if (z) {
            this.f782I = iVar;
        }
        return z;
    }

    /* renamed from: d */
    public boolean mo43112d(MenuItemImpl iVar) {
        boolean z = false;
        if (this.f781H.isEmpty() || this.f782I != iVar) {
            return false;
        }
        m43193i();
        Iterator<WeakReference<MenuPresenter>> it = this.f781H.iterator();
        while (it.hasNext()) {
            WeakReference<MenuPresenter> next = it.next();
            MenuPresenter mVar = next.get();
            if (mVar == null) {
                this.f781H.remove(next);
            } else {
                z = mVar.mo17260b(this, iVar);
                if (z) {
                    break;
                }
            }
        }
        m43192j();
        if (z) {
            this.f782I = null;
        }
        return z;
    }

    /* renamed from: t */
    public MenuItemImpl m43183t() {
        return this.f782I;
    }

    /* renamed from: e */
    public void m43202e(boolean z) {
        this.f784K = z;
    }
}
