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
import androidx.core.content.c;
import androidx.core.view.f0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: MenuBuilder.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class f implements androidx.core.d.b.a {
    private static final String L = "MenuBuilder";
    private static final String M = "android:menu:presenters";
    private static final String N = "android:menu:actionviewstates";
    private static final String O = "android:menu:expandedactionview";
    private static final int[] P = {1, 4, 5, 3, 2, 0};
    View A;
    private i I;
    private boolean K;
    private final Context l;
    private final Resources m;
    private boolean n;
    private boolean o;
    private a p;
    private ContextMenu.ContextMenuInfo x;
    CharSequence y;
    Drawable z;
    private int w = 0;
    private boolean B = false;
    private boolean C = false;
    private boolean D = false;
    private boolean E = false;
    private boolean F = false;
    private ArrayList<i> G = new ArrayList<>();
    private CopyOnWriteArrayList<WeakReference<m>> H = new CopyOnWriteArrayList<>();
    private boolean J = false;
    private ArrayList<i> q = new ArrayList<>();
    private ArrayList<i> r = new ArrayList<>();
    private boolean s = true;
    private ArrayList<i> t = new ArrayList<>();
    private ArrayList<i> u = new ArrayList<>();
    private boolean v = true;

    /* compiled from: MenuBuilder.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public interface a {
        void a(@NonNull f fVar);

        boolean a(@NonNull f fVar, @NonNull MenuItem menuItem);
    }

    /* compiled from: MenuBuilder.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public interface b {
        boolean a(i iVar);
    }

    public f(Context context) {
        this.l = context;
        this.m = context.getResources();
        g(true);
    }

    private void e(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(M);
        if (sparseParcelableArray != null && !this.H.isEmpty()) {
            Iterator<WeakReference<m>> it = this.H.iterator();
            while (it.hasNext()) {
                WeakReference<m> next = it.next();
                m mVar = next.get();
                if (mVar == null) {
                    this.H.remove(next);
                } else {
                    int a2 = mVar.a();
                    if (a2 > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(a2)) != null) {
                        mVar.a(parcelable);
                    }
                }
            }
        }
    }

    private void f(boolean z) {
        if (!this.H.isEmpty()) {
            t();
            Iterator<WeakReference<m>> it = this.H.iterator();
            while (it.hasNext()) {
                WeakReference<m> next = it.next();
                m mVar = next.get();
                if (mVar == null) {
                    this.H.remove(next);
                } else {
                    mVar.a(z);
                }
            }
            s();
        }
    }

    private static int g(int i) {
        int i2 = ((-65536) & i) >> 16;
        if (i2 >= 0) {
            int[] iArr = P;
            if (i2 < iArr.length) {
                return (i & 65535) | (iArr[i2] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    public void a(m mVar) {
        a(mVar, this.l);
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.l.getPackageManager();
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

    public void b(m mVar) {
        Iterator<WeakReference<m>> it = this.H.iterator();
        while (it.hasNext()) {
            WeakReference<m> next = it.next();
            m mVar2 = next.get();
            if (mVar2 == null || mVar2 == mVar) {
                this.H.remove(next);
            }
        }
    }

    public void c(Bundle bundle) {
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
                    bundle.putInt(O, item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((r) item.getSubMenu()).c(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(e(), sparseArray);
        }
    }

    @Override // android.view.Menu
    public void clear() {
        i iVar = this.I;
        if (iVar != null) {
            a(iVar);
        }
        this.q.clear();
        b(true);
    }

    public void clearHeader() {
        this.z = null;
        this.y = null;
        this.A = null;
        b(false);
    }

    @Override // android.view.Menu
    public void close() {
        a(true);
    }

    public f d(int i) {
        this.w = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String e() {
        return N;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        MenuItem findItem;
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            i iVar = this.q.get(i2);
            if (iVar.getItemId() == i) {
                return iVar;
            }
            if (iVar.hasSubMenu() && (findItem = iVar.getSubMenu().findItem(i)) != null) {
                return findItem;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return this.q.get(i);
    }

    public Drawable h() {
        return this.z;
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.K) {
            return true;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.q.get(i).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public CharSequence i() {
        return this.y;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return a(i, keyEvent) != null;
    }

    public View j() {
        return this.A;
    }

    public ArrayList<i> k() {
        c();
        return this.u;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean l() {
        return this.E;
    }

    Resources m() {
        return this.m;
    }

    public f n() {
        return this;
    }

    @NonNull
    public ArrayList<i> o() {
        if (!this.s) {
            return this.r;
        }
        this.r.clear();
        int size = this.q.size();
        for (int i = 0; i < size; i++) {
            i iVar = this.q.get(i);
            if (iVar.isVisible()) {
                this.r.add(iVar);
            }
        }
        this.s = false;
        this.v = true;
        return this.r;
    }

    public boolean p() {
        return this.J;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return a(findItem(i), i2);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        i a2 = a(i, keyEvent);
        boolean a3 = a2 != null ? a(a2, i2) : false;
        if ((i2 & 2) != 0) {
            a(true);
        }
        return a3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean q() {
        return this.n;
    }

    public boolean r() {
        return this.o;
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        int a2 = a(i);
        if (a2 >= 0) {
            int size = this.q.size() - a2;
            int i2 = 0;
            while (true) {
                i2++;
                if (i2 >= size || this.q.get(a2).getGroupId() != i) {
                    break;
                }
                a(a2, false);
            }
            b(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        a(b(i), true);
    }

    public void s() {
        this.B = false;
        if (this.C) {
            this.C = false;
            b(this.D);
        }
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        int size = this.q.size();
        for (int i2 = 0; i2 < size; i2++) {
            i iVar = this.q.get(i2);
            if (iVar.getGroupId() == i) {
                iVar.c(z2);
                iVar.setCheckable(z);
            }
        }
    }

    @Override // androidx.core.d.b.a, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.J = z;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        int size = this.q.size();
        for (int i2 = 0; i2 < size; i2++) {
            i iVar = this.q.get(i2);
            if (iVar.getGroupId() == i) {
                iVar.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        int size = this.q.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            i iVar = this.q.get(i2);
            if (iVar.getGroupId() == i && iVar.e(z)) {
                z2 = true;
            }
        }
        if (z2) {
            b(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.n = z;
        b(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.q.size();
    }

    public void t() {
        if (!this.B) {
            this.B = true;
            this.C = false;
            this.D = false;
        }
    }

    public void a(m mVar, Context context) {
        this.H.add(new WeakReference<>(mVar));
        mVar.a(context, this);
        this.v = true;
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return a(0, 0, 0, this.m.getString(i));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.m.getString(i));
    }

    public void d(Bundle bundle) {
        f(bundle);
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        i iVar = (i) a(i, i2, i3, charSequence);
        r rVar = new r(this.l, this, iVar);
        iVar.a(rVar);
        return rVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(i iVar) {
        this.s = true;
        b(true);
    }

    private void g(boolean z) {
        boolean z2 = true;
        if (!z || this.m.getConfiguration().keyboard == 1 || !f0.d(ViewConfiguration.get(this.l), this.l)) {
            z2 = false;
        }
        this.o = z2;
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return a(i, i2, i3, this.m.getString(i4));
    }

    public void b(Bundle bundle) {
        e(bundle);
    }

    private boolean a(r rVar, m mVar) {
        boolean z = false;
        if (this.H.isEmpty()) {
            return false;
        }
        if (mVar != null) {
            z = mVar.a(rVar);
        }
        Iterator<WeakReference<m>> it = this.H.iterator();
        while (it.hasNext()) {
            WeakReference<m> next = it.next();
            m mVar2 = next.get();
            if (mVar2 == null) {
                this.H.remove(next);
            } else if (!z) {
                z = mVar2.a(rVar);
            }
        }
        return z;
    }

    public void b() {
        this.B = true;
        clear();
        clearHeader();
        this.H.clear();
        this.B = false;
        this.C = false;
        this.D = false;
        b(true);
    }

    public ArrayList<i> d() {
        c();
        return this.t;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.m.getString(i4));
    }

    public void d(boolean z) {
        this.K = z;
    }

    private void f(Bundle bundle) {
        Parcelable c2;
        if (!this.H.isEmpty()) {
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            Iterator<WeakReference<m>> it = this.H.iterator();
            while (it.hasNext()) {
                WeakReference<m> next = it.next();
                m mVar = next.get();
                if (mVar == null) {
                    this.H.remove(next);
                } else {
                    int a2 = mVar.a();
                    if (a2 > 0 && (c2 = mVar.c()) != null) {
                        sparseArray.put(a2, c2);
                    }
                }
            }
            bundle.putSparseParcelableArray(M, sparseArray);
        }
    }

    public i g() {
        return this.I;
    }

    public void e(boolean z) {
        if (this.o != z) {
            g(z);
            b(false);
        }
    }

    public void a(Bundle bundle) {
        MenuItem findItem;
        if (bundle != null) {
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(e());
            int size = size();
            for (int i = 0; i < size; i++) {
                MenuItem item = getItem(i);
                View actionView = item.getActionView();
                if (!(actionView == null || actionView.getId() == -1)) {
                    actionView.restoreHierarchyState(sparseParcelableArray);
                }
                if (item.hasSubMenu()) {
                    ((r) item.getSubMenu()).a(bundle);
                }
            }
            int i2 = bundle.getInt(O);
            if (i2 > 0 && (findItem = findItem(i2)) != null) {
                findItem.expandActionView();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public f e(int i) {
        a(0, null, i, null, null);
        return this;
    }

    public int b(int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.q.get(i2).getItemId() == i) {
                return i2;
            }
        }
        return -1;
    }

    public void c(int i) {
        a(i, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(i iVar) {
        this.v = true;
        b(true);
    }

    public void b(boolean z) {
        if (!this.B) {
            if (z) {
                this.s = true;
                this.v = true;
            }
            f(z);
            return;
        }
        this.C = true;
        if (z) {
            this.D = true;
        }
    }

    public void c() {
        ArrayList<i> o = o();
        if (this.v) {
            Iterator<WeakReference<m>> it = this.H.iterator();
            boolean z = false;
            while (it.hasNext()) {
                WeakReference<m> next = it.next();
                m mVar = next.get();
                if (mVar == null) {
                    this.H.remove(next);
                } else {
                    z |= mVar.d();
                }
            }
            if (z) {
                this.t.clear();
                this.u.clear();
                int size = o.size();
                for (int i = 0; i < size; i++) {
                    i iVar = o.get(i);
                    if (iVar.k()) {
                        this.t.add(iVar);
                    } else {
                        this.u.add(iVar);
                    }
                }
            } else {
                this.t.clear();
                this.u.clear();
                this.u.addAll(o());
            }
            this.v = false;
        }
    }

    public Context f() {
        return this.l;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public f f(int i) {
        a(i, null, 0, null, null);
        return this;
    }

    public boolean b(i iVar) {
        boolean z = false;
        if (this.H.isEmpty()) {
            return false;
        }
        t();
        Iterator<WeakReference<m>> it = this.H.iterator();
        while (it.hasNext()) {
            WeakReference<m> next = it.next();
            m mVar = next.get();
            if (mVar == null) {
                this.H.remove(next);
            } else {
                z = mVar.b(this, iVar);
                if (z) {
                    break;
                }
            }
        }
        s();
        if (z) {
            this.I = iVar;
        }
        return z;
    }

    public void a(a aVar) {
        this.p = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MenuItem a(int i, int i2, int i3, CharSequence charSequence) {
        int g = g(i3);
        i a2 = a(i, i2, i3, g, charSequence, this.w);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.x;
        if (contextMenuInfo != null) {
            a2.a(contextMenuInfo);
        }
        ArrayList<i> arrayList = this.q;
        arrayList.add(a(arrayList, g), a2);
        b(true);
        return a2;
    }

    private i a(int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        return new i(this, i, i2, i3, i4, charSequence, i5);
    }

    private void a(int i, boolean z) {
        if (i >= 0 && i < this.q.size()) {
            this.q.remove(i);
            if (z) {
                b(true);
            }
        }
    }

    public void c(boolean z) {
        this.E = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.q.size();
        t();
        for (int i = 0; i < size; i++) {
            i iVar = this.q.get(i);
            if (iVar.getGroupId() == groupId && iVar.l() && iVar.isCheckable()) {
                iVar.b(iVar == menuItem);
            }
        }
        s();
    }

    public int a(int i) {
        return a(i, 0);
    }

    public int a(int i, int i2) {
        int size = size();
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < size) {
            if (this.q.get(i2).getGroupId() == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(@NonNull f fVar, @NonNull MenuItem menuItem) {
        a aVar = this.p;
        return aVar != null && aVar.a(fVar, menuItem);
    }

    public void a() {
        a aVar = this.p;
        if (aVar != null) {
            aVar.a(this);
        }
    }

    private static int a(ArrayList<i> arrayList, int i) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).f() <= i) {
                return size + 1;
            }
        }
        return 0;
    }

    void a(List<i> list, int i, KeyEvent keyEvent) {
        boolean q = q();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            int size = this.q.size();
            for (int i2 = 0; i2 < size; i2++) {
                i iVar = this.q.get(i2);
                if (iVar.hasSubMenu()) {
                    ((f) iVar.getSubMenu()).a(list, i, keyEvent);
                }
                char alphabeticShortcut = q ? iVar.getAlphabeticShortcut() : iVar.getNumericShortcut();
                if (((modifiers & androidx.core.d.b.a.e) == ((q ? iVar.getAlphabeticModifiers() : iVar.getNumericModifiers()) & androidx.core.d.b.a.e)) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (q && alphabeticShortcut == '\b' && i == 67)) && iVar.isEnabled()) {
                        list.add(iVar);
                    }
                }
            }
        }
    }

    i a(int i, KeyEvent keyEvent) {
        char c2;
        ArrayList<i> arrayList = this.G;
        arrayList.clear();
        a(arrayList, i, keyEvent);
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
        boolean q = q();
        for (int i2 = 0; i2 < size; i2++) {
            i iVar = arrayList.get(i2);
            if (q) {
                c2 = iVar.getAlphabeticShortcut();
            } else {
                c2 = iVar.getNumericShortcut();
            }
            if ((c2 == keyData.meta[0] && (metaState & 2) == 0) || ((c2 == keyData.meta[2] && (metaState & 2) != 0) || (q && c2 == '\b' && i == 67))) {
                return iVar;
            }
        }
        return null;
    }

    public boolean a(MenuItem menuItem, int i) {
        return a(menuItem, (m) null, i);
    }

    public boolean a(MenuItem menuItem, m mVar, int i) {
        i iVar = (i) menuItem;
        if (iVar == null || !iVar.isEnabled()) {
            return false;
        }
        boolean j = iVar.j();
        androidx.core.view.b a2 = iVar.a();
        boolean z = a2 != null && a2.b();
        if (iVar.i()) {
            j |= iVar.expandActionView();
            if (j) {
                a(true);
            }
        } else if (iVar.hasSubMenu() || z) {
            if ((i & 4) == 0) {
                a(false);
            }
            if (!iVar.hasSubMenu()) {
                iVar.a(new r(f(), this, iVar));
            }
            r rVar = (r) iVar.getSubMenu();
            if (z) {
                a2.a(rVar);
            }
            j |= a(rVar, mVar);
            if (!j) {
                a(true);
            }
        } else if ((i & 1) == 0) {
            a(true);
        }
        return j;
    }

    public final void a(boolean z) {
        if (!this.F) {
            this.F = true;
            Iterator<WeakReference<m>> it = this.H.iterator();
            while (it.hasNext()) {
                WeakReference<m> next = it.next();
                m mVar = next.get();
                if (mVar == null) {
                    this.H.remove(next);
                } else {
                    mVar.a(this, z);
                }
            }
            this.F = false;
        }
    }

    private void a(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        Resources m = m();
        if (view != null) {
            this.A = view;
            this.y = null;
            this.z = null;
        } else {
            if (i > 0) {
                this.y = m.getText(i);
            } else if (charSequence != null) {
                this.y = charSequence;
            }
            if (i2 > 0) {
                this.z = c.c(f(), i2);
            } else if (drawable != null) {
                this.z = drawable;
            }
            this.A = null;
        }
        b(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public f a(CharSequence charSequence) {
        a(0, charSequence, 0, null, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public f a(Drawable drawable) {
        a(0, null, 0, drawable, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public f a(View view) {
        a(0, null, 0, null, view);
        return this;
    }

    public void a(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.x = contextMenuInfo;
    }

    public boolean a(i iVar) {
        boolean z = false;
        if (!this.H.isEmpty() && this.I == iVar) {
            t();
            Iterator<WeakReference<m>> it = this.H.iterator();
            while (it.hasNext()) {
                WeakReference<m> next = it.next();
                m mVar = next.get();
                if (mVar == null) {
                    this.H.remove(next);
                } else {
                    z = mVar.a(this, iVar);
                    if (z) {
                        break;
                    }
                }
            }
            s();
            if (z) {
                this.I = null;
            }
        }
        return z;
    }
}
