package android.support.p036v7.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.p025v4.content.ContextCompat;
import android.support.p025v4.p026a.p027a.SupportMenu;
import android.support.p025v4.view.ActionProvider;
import android.support.p025v4.view.ViewConfigurationCompat;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: android.support.v7.view.menu.h */
/* loaded from: classes.dex */
public class MenuBuilder implements SupportMenu {

    /* renamed from: d */
    private static final int[] f3230d = {1, 4, 5, 3, 2, 0};

    /* renamed from: A */
    private boolean f3231A;

    /* renamed from: a */
    CharSequence f3232a;

    /* renamed from: b */
    Drawable f3233b;

    /* renamed from: c */
    View f3234c;

    /* renamed from: e */
    private final Context f3235e;

    /* renamed from: f */
    private final Resources f3236f;

    /* renamed from: g */
    private boolean f3237g;

    /* renamed from: h */
    private boolean f3238h;

    /* renamed from: i */
    private AbstractC0605a f3239i;

    /* renamed from: q */
    private ContextMenu.ContextMenuInfo f3247q;

    /* renamed from: y */
    private MenuItemImpl f3255y;

    /* renamed from: p */
    private int f3246p = 0;

    /* renamed from: r */
    private boolean f3248r = false;

    /* renamed from: s */
    private boolean f3249s = false;

    /* renamed from: t */
    private boolean f3250t = false;

    /* renamed from: u */
    private boolean f3251u = false;

    /* renamed from: v */
    private boolean f3252v = false;

    /* renamed from: w */
    private ArrayList<MenuItemImpl> f3253w = new ArrayList<>();

    /* renamed from: x */
    private CopyOnWriteArrayList<WeakReference<MenuPresenter>> f3254x = new CopyOnWriteArrayList<>();

    /* renamed from: z */
    private boolean f3256z = false;

    /* renamed from: j */
    private ArrayList<MenuItemImpl> f3240j = new ArrayList<>();

    /* renamed from: k */
    private ArrayList<MenuItemImpl> f3241k = new ArrayList<>();

    /* renamed from: l */
    private boolean f3242l = true;

    /* renamed from: m */
    private ArrayList<MenuItemImpl> f3243m = new ArrayList<>();

    /* renamed from: n */
    private ArrayList<MenuItemImpl> f3244n = new ArrayList<>();

    /* renamed from: o */
    private boolean f3245o = true;

    /* compiled from: MenuBuilder.java */
    /* renamed from: android.support.v7.view.menu.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC0605a {
        /* renamed from: a */
        void mo22840a(MenuBuilder hVar);

        /* renamed from: a */
        boolean mo22839a(MenuBuilder hVar, MenuItem menuItem);
    }

    /* compiled from: MenuBuilder.java */
    /* renamed from: android.support.v7.view.menu.h$b */
    /* loaded from: classes.dex */
    public interface AbstractC0606b {
        /* renamed from: a */
        boolean mo22854a(MenuItemImpl jVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public String mo22894a() {
        return "android:menu:actionviewstates";
    }

    /* renamed from: q */
    public MenuBuilder mo22886q() {
        return this;
    }

    public MenuBuilder(Context context) {
        this.f3235e = context;
        this.f3236f = context.getResources();
        m22986e(true);
    }

    /* renamed from: a */
    public MenuBuilder m23018a(int i) {
        this.f3246p = i;
        return this;
    }

    /* renamed from: a */
    public void m23008a(MenuPresenter oVar) {
        m23007a(oVar, this.f3235e);
    }

    /* renamed from: a */
    public void m23007a(MenuPresenter oVar, Context context) {
        this.f3254x.add(new WeakReference<>(oVar));
        oVar.mo21888a(context, this);
        this.f3245o = true;
    }

    /* renamed from: b */
    public void m22994b(MenuPresenter oVar) {
        Iterator<WeakReference<MenuPresenter>> it2 = this.f3254x.iterator();
        while (it2.hasNext()) {
            WeakReference<MenuPresenter> next = it2.next();
            MenuPresenter oVar2 = next.get();
            if (oVar2 == null || oVar2 == oVar) {
                this.f3254x.remove(next);
            }
        }
    }

    /* renamed from: d */
    private void m22989d(boolean z) {
        if (!this.f3254x.isEmpty()) {
            m22982h();
            Iterator<WeakReference<MenuPresenter>> it2 = this.f3254x.iterator();
            while (it2.hasNext()) {
                WeakReference<MenuPresenter> next = it2.next();
                MenuPresenter oVar = next.get();
                if (oVar == null) {
                    this.f3254x.remove(next);
                } else {
                    oVar.mo21873b(z);
                }
            }
            m22981i();
        }
    }

    /* renamed from: a */
    private boolean m23006a(SubMenuBuilder uVar, MenuPresenter oVar) {
        boolean z = false;
        if (this.f3254x.isEmpty()) {
            return false;
        }
        if (oVar != null) {
            z = oVar.mo21882a(uVar);
        }
        Iterator<WeakReference<MenuPresenter>> it2 = this.f3254x.iterator();
        while (it2.hasNext()) {
            WeakReference<MenuPresenter> next = it2.next();
            MenuPresenter oVar2 = next.get();
            if (oVar2 == null) {
                this.f3254x.remove(next);
            } else if (!z) {
                z = oVar2.mo21882a(uVar);
            }
        }
        return z;
    }

    /* renamed from: a */
    public void m23010a(Bundle bundle) {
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
                ((SubMenuBuilder) item.getSubMenu()).m23010a(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo22894a(), sparseArray);
        }
    }

    /* renamed from: b */
    public void m22996b(Bundle bundle) {
        MenuItem findItem;
        if (bundle != null) {
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo22894a());
            int size = size();
            for (int i = 0; i < size; i++) {
                MenuItem item = getItem(i);
                View actionView = item.getActionView();
                if (!(actionView == null || actionView.getId() == -1)) {
                    actionView.restoreHierarchyState(sparseParcelableArray);
                }
                if (item.hasSubMenu()) {
                    ((SubMenuBuilder) item.getSubMenu()).m22996b(bundle);
                }
            }
            int i2 = bundle.getInt("android:menu:expandedactionview");
            if (i2 > 0 && (findItem = findItem(i2)) != null) {
                findItem.expandActionView();
            }
        }
    }

    /* renamed from: a */
    public void mo22893a(AbstractC0605a aVar) {
        this.f3239i = aVar;
    }

    /* renamed from: a */
    protected MenuItem m23015a(int i, int i2, int i3, CharSequence charSequence) {
        int f = m22984f(i3);
        MenuItemImpl a = m23016a(i, i2, i3, f, charSequence, this.f3246p);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f3247q;
        if (contextMenuInfo != null) {
            a.m22963a(contextMenuInfo);
        }
        ArrayList<MenuItemImpl> arrayList = this.f3240j;
        arrayList.add(m23000a(arrayList, f), a);
        m22993b(true);
        return a;
    }

    /* renamed from: a */
    private MenuItemImpl m23016a(int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        return new MenuItemImpl(this, i, i2, i3, i4, charSequence, i5);
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return m23015a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return m23015a(0, 0, 0, this.f3236f.getString(i));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return m23015a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return m23015a(i, i2, i3, this.f3236f.getString(i4));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.f3236f.getString(i));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        MenuItemImpl jVar = (MenuItemImpl) m23015a(i, i2, i3, charSequence);
        SubMenuBuilder uVar = new SubMenuBuilder(this.f3235e, this, jVar);
        jVar.m22964a(uVar);
        return uVar;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.f3236f.getString(i4));
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f3256z = z;
    }

    /* renamed from: b */
    public boolean mo22891b() {
        return this.f3256z;
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        PackageManager packageManager = this.f3235e.getPackageManager();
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
        m23012a(m22997b(i), true);
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        int c = m22992c(i);
        if (c >= 0) {
            int size = this.f3240j.size() - c;
            int i2 = 0;
            while (true) {
                i2++;
                if (i2 >= size || this.f3240j.get(c).getGroupId() != i) {
                    break;
                }
                m23012a(c, false);
            }
            m22993b(true);
        }
    }

    /* renamed from: a */
    private void m23012a(int i, boolean z) {
        if (i >= 0 && i < this.f3240j.size()) {
            this.f3240j.remove(i);
            if (z) {
                m22993b(true);
            }
        }
    }

    @Override // android.view.Menu
    public void clear() {
        MenuItemImpl jVar = this.f3255y;
        if (jVar != null) {
            mo22887d(jVar);
        }
        this.f3240j.clear();
        m22993b(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m23005a(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f3240j.size();
        m22982h();
        for (int i = 0; i < size; i++) {
            MenuItemImpl jVar = this.f3240j.get(i);
            if (jVar.getGroupId() == groupId && jVar.m22947g() && jVar.isCheckable()) {
                jVar.m22955b(jVar == menuItem);
            }
        }
        m22981i();
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        int size = this.f3240j.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl jVar = this.f3240j.get(i2);
            if (jVar.getGroupId() == i) {
                jVar.m22959a(z2);
                jVar.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        int size = this.f3240j.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl jVar = this.f3240j.get(i2);
            if (jVar.getGroupId() == i && jVar.m22953c(z)) {
                z2 = true;
            }
        }
        if (z2) {
            m22993b(true);
        }
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        int size = this.f3240j.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl jVar = this.f3240j.get(i2);
            if (jVar.getGroupId() == i) {
                jVar.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f3231A) {
            return true;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f3240j.get(i).isVisible()) {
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
            MenuItemImpl jVar = this.f3240j.get(i2);
            if (jVar.getItemId() == i) {
                return jVar;
            }
            if (jVar.hasSubMenu() && (findItem = jVar.getSubMenu().findItem(i)) != null) {
                return findItem;
            }
        }
        return null;
    }

    /* renamed from: b */
    public int m22997b(int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f3240j.get(i2).getItemId() == i) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: c */
    public int m22992c(int i) {
        return m23017a(i, 0);
    }

    /* renamed from: a */
    public int m23017a(int i, int i2) {
        int size = size();
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < size) {
            if (this.f3240j.get(i2).getGroupId() == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    @Override // android.view.Menu
    public int size() {
        return this.f3240j.size();
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return this.f3240j.get(i);
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return m23014a(i, keyEvent) != null;
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f3237g = z;
        m22993b(false);
    }

    /* renamed from: f */
    private static int m22984f(int i) {
        int i2 = ((-65536) & i) >> 16;
        if (i2 >= 0) {
            int[] iArr = f3230d;
            if (i2 < iArr.length) {
                return (i & 65535) | (iArr[i2] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean mo22890c() {
        return this.f3237g;
    }

    /* renamed from: e */
    private void m22986e(boolean z) {
        boolean z2 = true;
        if (!z || this.f3236f.getConfiguration().keyboard == 1 || !ViewConfigurationCompat.m23636c(ViewConfiguration.get(this.f3235e), this.f3235e)) {
            z2 = false;
        }
        this.f3238h = z2;
    }

    /* renamed from: d */
    public boolean mo22888d() {
        return this.f3238h;
    }

    /* renamed from: e */
    Resources m22988e() {
        return this.f3236f;
    }

    /* renamed from: f */
    public Context m22985f() {
        return this.f3235e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean mo22892a(MenuBuilder hVar, MenuItem menuItem) {
        AbstractC0605a aVar = this.f3239i;
        return aVar != null && aVar.mo22839a(hVar, menuItem);
    }

    /* renamed from: g */
    public void m22983g() {
        AbstractC0605a aVar = this.f3239i;
        if (aVar != null) {
            aVar.mo22840a(this);
        }
    }

    /* renamed from: a */
    private static int m23000a(ArrayList<MenuItemImpl> arrayList, int i) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).m22954c() <= i) {
                return size + 1;
            }
        }
        return 0;
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        MenuItemImpl a = m23014a(i, keyEvent);
        boolean a2 = a != null ? m23004a(a, i2) : false;
        if ((i2 & 2) != 0) {
            m22998a(true);
        }
        return a2;
    }

    /* renamed from: a */
    void m22999a(List<MenuItemImpl> list, int i, KeyEvent keyEvent) {
        boolean c = mo22890c();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            int size = this.f3240j.size();
            for (int i2 = 0; i2 < size; i2++) {
                MenuItemImpl jVar = this.f3240j.get(i2);
                if (jVar.hasSubMenu()) {
                    ((MenuBuilder) jVar.getSubMenu()).m22999a(list, i, keyEvent);
                }
                char alphabeticShortcut = c ? jVar.getAlphabeticShortcut() : jVar.getNumericShortcut();
                if (((modifiers & 69647) == ((c ? jVar.getAlphabeticModifiers() : jVar.getNumericModifiers()) & 69647)) && alphabeticShortcut != 0 && ((alphabeticShortcut == keyData.meta[0] || alphabeticShortcut == keyData.meta[2] || (c && alphabeticShortcut == '\b' && i == 67)) && jVar.isEnabled())) {
                    list.add(jVar);
                }
            }
        }
    }

    /* renamed from: a */
    MenuItemImpl m23014a(int i, KeyEvent keyEvent) {
        char c;
        ArrayList<MenuItemImpl> arrayList = this.f3253w;
        arrayList.clear();
        m22999a(arrayList, i, keyEvent);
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
        boolean c2 = mo22890c();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl jVar = arrayList.get(i2);
            if (c2) {
                c = jVar.getAlphabeticShortcut();
            } else {
                c = jVar.getNumericShortcut();
            }
            if ((c == keyData.meta[0] && (metaState & 2) == 0) || ((c == keyData.meta[2] && (metaState & 2) != 0) || (c2 && c == '\b' && i == 67))) {
                return jVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return m23004a(findItem(i), i2);
    }

    /* renamed from: a */
    public boolean m23004a(MenuItem menuItem, int i) {
        return m23003a(menuItem, (MenuPresenter) null, i);
    }

    /* renamed from: a */
    public boolean m23003a(MenuItem menuItem, MenuPresenter oVar, int i) {
        MenuItemImpl jVar = (MenuItemImpl) menuItem;
        if (jVar == null || !jVar.isEnabled()) {
            return false;
        }
        boolean b = jVar.m22958b();
        ActionProvider a = jVar.mo22969a();
        boolean z = a != null && a.mo22934e();
        if (jVar.m22940n()) {
            b |= jVar.expandActionView();
            if (b) {
                m22998a(true);
            }
        } else if (jVar.hasSubMenu() || z) {
            if ((i & 4) == 0) {
                m22998a(false);
            }
            if (!jVar.hasSubMenu()) {
                jVar.m22964a(new SubMenuBuilder(m22985f(), this, jVar));
            }
            SubMenuBuilder uVar = (SubMenuBuilder) jVar.getSubMenu();
            if (z) {
                a.mo22936a(uVar);
            }
            b |= m23006a(uVar, oVar);
            if (!b) {
                m22998a(true);
            }
        } else if ((i & 1) == 0) {
            m22998a(true);
        }
        return b;
    }

    /* renamed from: a */
    public final void m22998a(boolean z) {
        if (!this.f3252v) {
            this.f3252v = true;
            Iterator<WeakReference<MenuPresenter>> it2 = this.f3254x.iterator();
            while (it2.hasNext()) {
                WeakReference<MenuPresenter> next = it2.next();
                MenuPresenter oVar = next.get();
                if (oVar == null) {
                    this.f3254x.remove(next);
                } else {
                    oVar.mo21885a(this, z);
                }
            }
            this.f3252v = false;
        }
    }

    @Override // android.view.Menu
    public void close() {
        m22998a(true);
    }

    /* renamed from: b */
    public void m22993b(boolean z) {
        if (!this.f3248r) {
            if (z) {
                this.f3242l = true;
                this.f3245o = true;
            }
            m22989d(z);
            return;
        }
        this.f3249s = true;
        if (z) {
            this.f3250t = true;
        }
    }

    /* renamed from: h */
    public void m22982h() {
        if (!this.f3248r) {
            this.f3248r = true;
            this.f3249s = false;
            this.f3250t = false;
        }
    }

    /* renamed from: i */
    public void m22981i() {
        this.f3248r = false;
        if (this.f3249s) {
            this.f3249s = false;
            m22993b(this.f3250t);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m23009a(MenuItemImpl jVar) {
        this.f3242l = true;
        m22993b(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m22995b(MenuItemImpl jVar) {
        this.f3245o = true;
        m22993b(true);
    }

    /* renamed from: j */
    public ArrayList<MenuItemImpl> m22980j() {
        if (!this.f3242l) {
            return this.f3241k;
        }
        this.f3241k.clear();
        int size = this.f3240j.size();
        for (int i = 0; i < size; i++) {
            MenuItemImpl jVar = this.f3240j.get(i);
            if (jVar.isVisible()) {
                this.f3241k.add(jVar);
            }
        }
        this.f3242l = false;
        this.f3245o = true;
        return this.f3241k;
    }

    /* renamed from: k */
    public void m22979k() {
        ArrayList<MenuItemImpl> j = m22980j();
        if (this.f3245o) {
            Iterator<WeakReference<MenuPresenter>> it2 = this.f3254x.iterator();
            boolean z = false;
            while (it2.hasNext()) {
                WeakReference<MenuPresenter> next = it2.next();
                MenuPresenter oVar = next.get();
                if (oVar == null) {
                    this.f3254x.remove(next);
                } else {
                    z |= oVar.mo21875b();
                }
            }
            if (z) {
                this.f3243m.clear();
                this.f3244n.clear();
                int size = j.size();
                for (int i = 0; i < size; i++) {
                    MenuItemImpl jVar = j.get(i);
                    if (jVar.m22944j()) {
                        this.f3243m.add(jVar);
                    } else {
                        this.f3244n.add(jVar);
                    }
                }
            } else {
                this.f3243m.clear();
                this.f3244n.clear();
                this.f3244n.addAll(m22980j());
            }
            this.f3245o = false;
        }
    }

    /* renamed from: l */
    public ArrayList<MenuItemImpl> m22978l() {
        m22979k();
        return this.f3243m;
    }

    /* renamed from: m */
    public ArrayList<MenuItemImpl> m22977m() {
        m22979k();
        return this.f3244n;
    }

    public void clearHeader() {
        this.f3233b = null;
        this.f3232a = null;
        this.f3234c = null;
        m22993b(false);
    }

    /* renamed from: a */
    private void m23013a(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        Resources e = m22988e();
        if (view != null) {
            this.f3234c = view;
            this.f3232a = null;
            this.f3233b = null;
        } else {
            if (i > 0) {
                this.f3232a = e.getText(i);
            } else if (charSequence != null) {
                this.f3232a = charSequence;
            }
            if (i2 > 0) {
                this.f3233b = ContextCompat.m24404a(m22985f(), i2);
            } else if (drawable != null) {
                this.f3233b = drawable;
            }
            this.f3234c = null;
        }
        m22993b(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public MenuBuilder m23001a(CharSequence charSequence) {
        m23013a(0, charSequence, 0, null, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public MenuBuilder m22990d(int i) {
        m23013a(i, null, 0, null, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public MenuBuilder m23011a(Drawable drawable) {
        m23013a(0, null, 0, drawable, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public MenuBuilder m22987e(int i) {
        m23013a(0, null, i, null, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public MenuBuilder m23002a(View view) {
        m23013a(0, null, 0, null, view);
        return this;
    }

    /* renamed from: n */
    public CharSequence m22976n() {
        return this.f3232a;
    }

    /* renamed from: o */
    public Drawable m22975o() {
        return this.f3233b;
    }

    /* renamed from: p */
    public View m22974p() {
        return this.f3234c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public boolean m22973r() {
        return this.f3251u;
    }

    /* renamed from: c */
    public boolean mo22889c(MenuItemImpl jVar) {
        boolean z = false;
        if (this.f3254x.isEmpty()) {
            return false;
        }
        m22982h();
        Iterator<WeakReference<MenuPresenter>> it2 = this.f3254x.iterator();
        while (it2.hasNext()) {
            WeakReference<MenuPresenter> next = it2.next();
            MenuPresenter oVar = next.get();
            if (oVar == null) {
                this.f3254x.remove(next);
            } else {
                z = oVar.mo22436a(this, jVar);
                if (z) {
                    break;
                }
            }
        }
        m22981i();
        if (z) {
            this.f3255y = jVar;
        }
        return z;
    }

    /* renamed from: d */
    public boolean mo22887d(MenuItemImpl jVar) {
        boolean z = false;
        if (this.f3254x.isEmpty() || this.f3255y != jVar) {
            return false;
        }
        m22982h();
        Iterator<WeakReference<MenuPresenter>> it2 = this.f3254x.iterator();
        while (it2.hasNext()) {
            WeakReference<MenuPresenter> next = it2.next();
            MenuPresenter oVar = next.get();
            if (oVar == null) {
                this.f3254x.remove(next);
            } else {
                z = oVar.mo22434b(this, jVar);
                if (z) {
                    break;
                }
            }
        }
        m22981i();
        if (z) {
            this.f3255y = null;
        }
        return z;
    }

    /* renamed from: s */
    public MenuItemImpl m22972s() {
        return this.f3255y;
    }

    /* renamed from: c */
    public void m22991c(boolean z) {
        this.f3231A = z;
    }
}
