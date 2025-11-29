package tencent.p457o;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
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
import tencent.p179f0.ContextCompat;
import tencent.p303j0.SupportMenu;

/* renamed from: tencent.o.g */
/* loaded from: classes.dex */
public class MenuBuilder implements SupportMenu {

    /* renamed from: y */
    public static final int[] f15125y = {1, 4, 5, 3, 2, 0};

    /* renamed from: a */
    public final Context f15126a;

    /* renamed from: b */
    public final Resources f15127b;

    /* renamed from: c */
    public boolean f15128c;

    /* renamed from: d */
    public boolean f15129d;

    /* renamed from: e */
    public AbstractC3572a f15130e;

    /* renamed from: m */
    public CharSequence f15138m;

    /* renamed from: n */
    public Drawable f15139n;

    /* renamed from: o */
    public View f15140o;

    /* renamed from: v */
    public MenuItemImpl f15147v;

    /* renamed from: x */
    public boolean f15149x;

    /* renamed from: l */
    public int f15137l = 0;

    /* renamed from: p */
    public boolean f15141p = false;

    /* renamed from: q */
    public boolean f15142q = false;

    /* renamed from: r */
    public boolean f15143r = false;

    /* renamed from: s */
    public boolean f15144s = false;

    /* renamed from: t */
    public ArrayList<MenuItemImpl> f15145t = new ArrayList<>();

    /* renamed from: u */
    public CopyOnWriteArrayList<WeakReference<MenuPresenter>> f15146u = new CopyOnWriteArrayList<>();

    /* renamed from: w */
    public boolean f15148w = false;

    /* renamed from: f */
    public ArrayList<MenuItemImpl> f15131f = new ArrayList<>();

    /* renamed from: g */
    public ArrayList<MenuItemImpl> f15132g = new ArrayList<>();

    /* renamed from: h */
    public boolean f15133h = true;

    /* renamed from: i */
    public ArrayList<MenuItemImpl> f15134i = new ArrayList<>();

    /* renamed from: j */
    public ArrayList<MenuItemImpl> f15135j = new ArrayList<>();

    /* renamed from: k */
    public boolean f15136k = true;

    /* compiled from: MenuBuilder.java */
    /* renamed from: tencent.o.g$a */
    /* loaded from: classes.dex */
    public interface AbstractC3572a {
        /* renamed from: a */
        boolean mo6654a(MenuBuilder gVar, MenuItem menuItem);

        /* renamed from: b */
        void mo6653b(MenuBuilder gVar);
    }

    /* compiled from: MenuBuilder.java */
    /* renamed from: tencent.o.g$b */
    /* loaded from: classes.dex */
    public interface AbstractC3573b {
        /* renamed from: a */
        boolean mo6652a(MenuItemImpl iVar);
    }

    public MenuBuilder(Context context) {
        boolean z;
        boolean z2 = false;
        this.f15126a = context;
        Resources resources = context.getResources();
        this.f15127b = resources;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            if (Build.VERSION.SDK_INT >= 28) {
                z = viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                z = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (z) {
                z2 = true;
            }
        }
        this.f15129d = z2;
    }

    /* renamed from: A */
    public void m6674A() {
        this.f15141p = false;
        if (this.f15142q) {
            this.f15142q = false;
            mo6664q(this.f15143r);
        }
    }

    /* renamed from: B */
    public void m6673B() {
        if (!this.f15141p) {
            this.f15141p = true;
            this.f15142q = false;
            this.f15143r = false;
        }
    }

    /* renamed from: a */
    public MenuItem mo6672a(int i, int i2, int i3, CharSequence charSequence) {
        int i4;
        int i5 = ((-65536) & i3) >> 16;
        if (i5 >= 0) {
            int[] iArr = f15125y;
            if (i5 < iArr.length) {
                int i6 = (iArr[i5] << 16) | (65535 & i3);
                MenuItemImpl iVar = new MenuItemImpl(this, i, i2, i3, i6, charSequence, this.f15137l);
                ArrayList<MenuItemImpl> arrayList = this.f15131f;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (size >= 0) {
                        if (arrayList.get(size).f15160d <= i6) {
                            i4 = size + 1;
                            break;
                        }
                    } else {
                        i4 = 0;
                        break;
                    }
                }
                arrayList.add(i4, iVar);
                mo6664q(true);
                return iVar;
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return mo6672a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.f15126a.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = queryIntentActivityOptions != null ? queryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = mo6672a(i, i2, i3, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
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
    public void m6671b(MenuPresenter mVar, Context context) {
        this.f15146u.add(new WeakReference<>(mVar));
        mVar.mo5231b(context, this);
        this.f15136k = true;
    }

    /* renamed from: c */
    public final void m6670c(boolean z) {
        if (!this.f15144s) {
            this.f15144s = true;
            Iterator<WeakReference<MenuPresenter>> it = this.f15146u.iterator();
            while (it.hasNext()) {
                WeakReference<MenuPresenter> next = it.next();
                MenuPresenter mVar = next.get();
                if (mVar == null) {
                    this.f15146u.remove(next);
                } else {
                    mVar.mo5232a(this, z);
                }
            }
            this.f15144s = false;
        }
    }

    @Override // android.view.Menu
    public void clear() {
        MenuItemImpl iVar = this.f15147v;
        if (iVar != null) {
            mo6614d(iVar);
        }
        this.f15131f.clear();
        mo6664q(true);
    }

    public void clearHeader() {
        this.f15139n = null;
        this.f15138m = null;
        this.f15140o = null;
        mo6664q(false);
    }

    @Override // android.view.Menu
    public void close() {
        m6670c(true);
    }

    /* renamed from: d */
    public boolean mo6614d(MenuItemImpl iVar) {
        boolean z = false;
        if (!this.f15146u.isEmpty() && this.f15147v == iVar) {
            m6673B();
            Iterator<WeakReference<MenuPresenter>> it = this.f15146u.iterator();
            while (it.hasNext()) {
                WeakReference<MenuPresenter> next = it.next();
                MenuPresenter mVar = next.get();
                if (mVar == null) {
                    this.f15146u.remove(next);
                } else {
                    z = mVar.mo6627i(this, iVar);
                    if (z) {
                        break;
                    }
                }
            }
            m6674A();
            if (z) {
                this.f15147v = null;
            }
        }
        return z;
    }

    /* renamed from: e */
    public boolean mo6613e(MenuBuilder gVar, MenuItem menuItem) {
        AbstractC3572a aVar = this.f15130e;
        return aVar != null && aVar.mo6654a(gVar, menuItem);
    }

    /* renamed from: f */
    public boolean mo6612f(MenuItemImpl iVar) {
        boolean z = false;
        if (this.f15146u.isEmpty()) {
            return false;
        }
        m6673B();
        Iterator<WeakReference<MenuPresenter>> it = this.f15146u.iterator();
        while (it.hasNext()) {
            WeakReference<MenuPresenter> next = it.next();
            MenuPresenter mVar = next.get();
            if (mVar == null) {
                this.f15146u.remove(next);
            } else {
                z = mVar.mo6626j(this, iVar);
                if (z) {
                    break;
                }
            }
        }
        m6674A();
        if (z) {
            this.f15147v = iVar;
        }
        return z;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        MenuItem findItem;
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl iVar = this.f15131f.get(i2);
            if (iVar.f15157a == i) {
                return iVar;
            }
            if (iVar.hasSubMenu() && (findItem = iVar.f15171o.findItem(i)) != null) {
                return findItem;
            }
        }
        return null;
    }

    /* renamed from: g */
    public MenuItemImpl m6669g(int i, KeyEvent keyEvent) {
        char c;
        ArrayList<MenuItemImpl> arrayList = this.f15145t;
        arrayList.clear();
        m6668h(arrayList, i, keyEvent);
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
        boolean n = mo6608n();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl iVar = arrayList.get(i2);
            if (n) {
                c = iVar.f15166j;
            } else {
                c = iVar.f15164h;
            }
            char[] cArr = keyData.meta;
            if ((c == cArr[0] && (metaState & 2) == 0) || ((c == cArr[2] && (metaState & 2) != 0) || (n && c == '\b' && i == 67))) {
                return iVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return this.f15131f.get(i);
    }

    /* renamed from: h */
    public void m6668h(List<MenuItemImpl> list, int i, KeyEvent keyEvent) {
        char c;
        int i2;
        boolean n = mo6608n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            int size = this.f15131f.size();
            for (int i3 = 0; i3 < size; i3++) {
                MenuItemImpl iVar = this.f15131f.get(i3);
                if (iVar.hasSubMenu()) {
                    iVar.f15171o.m6668h(list, i, keyEvent);
                }
                if (n) {
                    c = iVar.f15166j;
                } else {
                    c = iVar.f15164h;
                }
                if (n) {
                    i2 = iVar.f15167k;
                } else {
                    i2 = iVar.f15165i;
                }
                if (((modifiers & 69647) == (i2 & 69647)) && c != 0) {
                    char[] cArr = keyData.meta;
                    if ((c == cArr[0] || c == cArr[2] || (n && c == '\b' && i == 67)) && iVar.isEnabled()) {
                        list.add(iVar);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f15149x) {
            return true;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f15131f.get(i).isVisible()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public void m6667i() {
        ArrayList<MenuItemImpl> l = m6666l();
        if (this.f15136k) {
            Iterator<WeakReference<MenuPresenter>> it = this.f15146u.iterator();
            boolean z = false;
            while (it.hasNext()) {
                WeakReference<MenuPresenter> next = it.next();
                MenuPresenter mVar = next.get();
                if (mVar == null) {
                    this.f15146u.remove(next);
                } else {
                    z |= mVar.mo5226g();
                }
            }
            if (z) {
                this.f15134i.clear();
                this.f15135j.clear();
                int size = l.size();
                for (int i = 0; i < size; i++) {
                    MenuItemImpl iVar = l.get(i);
                    if (iVar.m6645g()) {
                        this.f15134i.add(iVar);
                    } else {
                        this.f15135j.add(iVar);
                    }
                }
            } else {
                this.f15134i.clear();
                this.f15135j.clear();
                this.f15135j.addAll(m6666l());
            }
            this.f15136k = false;
        }
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return m6669g(i, keyEvent) != null;
    }

    /* renamed from: j */
    public String mo6611j() {
        return "android:menu:actionviewstates";
    }

    /* renamed from: k */
    public MenuBuilder mo6610k() {
        return this;
    }

    /* renamed from: l */
    public ArrayList<MenuItemImpl> m6666l() {
        if (!this.f15133h) {
            return this.f15132g;
        }
        this.f15132g.clear();
        int size = this.f15131f.size();
        for (int i = 0; i < size; i++) {
            MenuItemImpl iVar = this.f15131f.get(i);
            if (iVar.isVisible()) {
                this.f15132g.add(iVar);
            }
        }
        this.f15133h = false;
        this.f15136k = true;
        return this.f15132g;
    }

    /* renamed from: m */
    public boolean mo6609m() {
        return this.f15148w;
    }

    /* renamed from: n */
    public boolean mo6608n() {
        return this.f15128c;
    }

    /* renamed from: o */
    public boolean mo6607o() {
        return this.f15129d;
    }

    /* renamed from: p */
    public void m6665p() {
        this.f15136k = true;
        mo6664q(true);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return m6663r(findItem(i), i2);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        MenuItemImpl g = m6669g(i, keyEvent);
        boolean s = g != null ? m6662s(g, null, i2) : false;
        if ((i2 & 2) != 0) {
            m6670c(true);
        }
        return s;
    }

    /* renamed from: q */
    public void mo6664q(boolean z) {
        if (!this.f15141p) {
            if (z) {
                this.f15133h = true;
                this.f15136k = true;
            }
            if (!this.f15146u.isEmpty()) {
                m6673B();
                Iterator<WeakReference<MenuPresenter>> it = this.f15146u.iterator();
                while (it.hasNext()) {
                    WeakReference<MenuPresenter> next = it.next();
                    MenuPresenter mVar = next.get();
                    if (mVar == null) {
                        this.f15146u.remove(next);
                    } else {
                        mVar.mo5227f(z);
                    }
                }
                m6674A();
                return;
            }
            return;
        }
        this.f15142q = true;
        if (z) {
            this.f15143r = true;
        }
    }

    /* renamed from: r */
    public boolean m6663r(MenuItem menuItem, int i) {
        return m6662s(menuItem, null, i);
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        int size = size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (this.f15131f.get(i2).f15158b == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 >= 0) {
            int size2 = this.f15131f.size() - i2;
            int i3 = 0;
            while (true) {
                i3++;
                if (i3 >= size2 || this.f15131f.get(i2).f15158b != i) {
                    break;
                }
                m6661t(i2, false);
            }
            mo6664q(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        int size = size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (this.f15131f.get(i2).f15157a == i) {
                break;
            } else {
                i2++;
            }
        }
        m6661t(i2, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m6662s(android.view.MenuItem r7, tencent.p457o.MenuPresenter r8, int r9) {
        /*
            r6 = this;
            tencent.o.i r7 = (tencent.p457o.MenuItemImpl) r7
            r0 = 0
            if (r7 == 0) goto Ld2
            boolean r1 = r7.isEnabled()
            if (r1 != 0) goto Ld
            goto Ld2
        Ld:
            android.view.MenuItem$OnMenuItemClickListener r1 = r7.f15172p
            r2 = 1
            if (r1 == 0) goto L19
            boolean r1 = r1.onMenuItemClick(r7)
            if (r1 == 0) goto L19
            goto L21
        L19:
            tencent.o.g r1 = r7.f15170n
            boolean r1 = r1.mo6613e(r1, r7)
            if (r1 == 0) goto L23
        L21:
            r1 = r2
            goto L43
        L23:
            android.content.Intent r1 = r7.f15163g
            if (r1 == 0) goto L37
            tencent.o.g r3 = r7.f15170n     // Catch: android.content.ActivityNotFoundException -> L2f
            android.content.Context r3 = r3.f15126a     // Catch: android.content.ActivityNotFoundException -> L2f
            r3.startActivity(r1)     // Catch: android.content.ActivityNotFoundException -> L2f
            goto L21
        L2f:
            r1 = move-exception
            java.lang.String r3 = "MenuItemImpl"
            java.lang.String r4 = "Can't find activity to handle intent; ignoring"
            android.util.Log.e(r3, r4, r1)
        L37:
            tencent.o0.b r1 = r7.f15153A
            if (r1 == 0) goto L42
            boolean r1 = r1.mo6597e()
            if (r1 == 0) goto L42
            goto L21
        L42:
            r1 = r0
        L43:
            tencent.o0.b r3 = r7.f15153A
            if (r3 == 0) goto L4f
            boolean r4 = r3.mo6601a()
            if (r4 == 0) goto L4f
            r4 = r2
            goto L50
        L4f:
            r4 = r0
        L50:
            boolean r5 = r7.m6646f()
            if (r5 == 0) goto L62
            boolean r7 = r7.expandActionView()
            r1 = r1 | r7
            if (r1 == 0) goto Ld1
            r6.m6670c(r2)
            goto Ld1
        L62:
            boolean r5 = r7.hasSubMenu()
            if (r5 != 0) goto L73
            if (r4 == 0) goto L6b
            goto L73
        L6b:
            r7 = r9 & 1
            if (r7 != 0) goto Ld1
            r6.m6670c(r2)
            goto Ld1
        L73:
            r9 = r9 & 4
            if (r9 != 0) goto L7a
            r6.m6670c(r0)
        L7a:
            boolean r9 = r7.hasSubMenu()
            if (r9 != 0) goto L8e
            tencent.o.r r9 = new tencent.o.r
            android.content.Context r5 = r6.f15126a
            r9.<init>(r5, r6, r7)
            r7.f15171o = r9
            java.lang.CharSequence r5 = r7.f15161e
            r9.setHeaderTitle(r5)
        L8e:
            tencent.o.r r7 = r7.f15171o
            if (r4 == 0) goto L95
            r3.mo6596f(r7)
        L95:
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<tencent.o.m>> r9 = r6.f15146u
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L9e
            goto Lcb
        L9e:
            if (r8 == 0) goto La4
            boolean r0 = r8.mo5229d(r7)
        La4:
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<tencent.o.m>> r8 = r6.f15146u
            java.util.Iterator r8 = r8.iterator()
        Laa:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto Lcb
            java.lang.Object r9 = r8.next()
            java.lang.ref.WeakReference r9 = (java.lang.ref.WeakReference) r9
            java.lang.Object r3 = r9.get()
            tencent.o.m r3 = (tencent.p457o.MenuPresenter) r3
            if (r3 != 0) goto Lc4
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<tencent.o.m>> r3 = r6.f15146u
            r3.remove(r9)
            goto Laa
        Lc4:
            if (r0 != 0) goto Laa
            boolean r0 = r3.mo5229d(r7)
            goto Laa
        Lcb:
            r1 = r1 | r0
            if (r1 != 0) goto Ld1
            r6.m6670c(r2)
        Ld1:
            return r1
        Ld2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p457o.MenuBuilder.m6662s(android.view.MenuItem, tencent.o.m, int):boolean");
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        int size = this.f15131f.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl iVar = this.f15131f.get(i2);
            if (iVar.f15158b == i) {
                iVar.m6641k(z2);
                iVar.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f15148w = z;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        int size = this.f15131f.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl iVar = this.f15131f.get(i2);
            if (iVar.f15158b == i) {
                iVar.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        int size = this.f15131f.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemImpl iVar = this.f15131f.get(i2);
            if (iVar.f15158b == i && iVar.m6639m(z)) {
                z2 = true;
            }
        }
        if (z2) {
            mo6664q(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f15128c = z;
        mo6664q(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f15131f.size();
    }

    /* renamed from: t */
    public final void m6661t(int i, boolean z) {
        if (i >= 0 && i < this.f15131f.size()) {
            this.f15131f.remove(i);
            if (z) {
                mo6664q(true);
            }
        }
    }

    /* renamed from: u */
    public void m6660u(MenuPresenter mVar) {
        Iterator<WeakReference<MenuPresenter>> it = this.f15146u.iterator();
        while (it.hasNext()) {
            WeakReference<MenuPresenter> next = it.next();
            MenuPresenter mVar2 = next.get();
            if (mVar2 == null || mVar2 == mVar) {
                this.f15146u.remove(next);
            }
        }
    }

    /* renamed from: v */
    public void m6659v(Bundle bundle) {
        MenuItem findItem;
        if (bundle != null) {
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo6611j());
            int size = size();
            for (int i = 0; i < size; i++) {
                MenuItem item = getItem(i);
                View actionView = item.getActionView();
                if (!(actionView == null || actionView.getId() == -1)) {
                    actionView.restoreHierarchyState(sparseParcelableArray);
                }
                if (item.hasSubMenu()) {
                    ((SubMenuBuilder) item.getSubMenu()).m6659v(bundle);
                }
            }
            int i2 = bundle.getInt("android:menu:expandedactionview");
            if (i2 > 0 && (findItem = findItem(i2)) != null) {
                findItem.expandActionView();
            }
        }
    }

    /* renamed from: w */
    public void m6658w(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null && !this.f15146u.isEmpty()) {
            Iterator<WeakReference<MenuPresenter>> it = this.f15146u.iterator();
            while (it.hasNext()) {
                WeakReference<MenuPresenter> next = it.next();
                MenuPresenter mVar = next.get();
                if (mVar == null) {
                    this.f15146u.remove(next);
                } else {
                    int id = mVar.getId();
                    if (id > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id)) != null) {
                        mVar.mo5230c(parcelable);
                    }
                }
            }
        }
    }

    /* renamed from: x */
    public void m6657x(Bundle bundle) {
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
                ((SubMenuBuilder) item.getSubMenu()).m6657x(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo6611j(), sparseArray);
        }
    }

    /* renamed from: y */
    public void m6656y(Bundle bundle) {
        Parcelable h;
        if (!this.f15146u.isEmpty()) {
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            Iterator<WeakReference<MenuPresenter>> it = this.f15146u.iterator();
            while (it.hasNext()) {
                WeakReference<MenuPresenter> next = it.next();
                MenuPresenter mVar = next.get();
                if (mVar == null) {
                    this.f15146u.remove(next);
                } else {
                    int id = mVar.getId();
                    if (id > 0 && (h = mVar.mo5225h()) != null) {
                        sparseArray.put(id, h);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
        }
    }

    /* renamed from: z */
    public final void m6655z(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        Resources resources = this.f15127b;
        if (view != null) {
            this.f15140o = view;
            this.f15138m = null;
            this.f15139n = null;
        } else {
            if (i > 0) {
                this.f15138m = resources.getText(i);
            } else if (charSequence != null) {
                this.f15138m = charSequence;
            }
            if (i2 > 0) {
                Context context = this.f15126a;
                Object obj = ContextCompat.f8603a;
                this.f15139n = context.getDrawable(i2);
            } else if (drawable != null) {
                this.f15139n = drawable;
            }
            this.f15140o = null;
        }
        mo6664q(false);
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return mo6672a(0, 0, 0, this.f15127b.getString(i));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.f15127b.getString(i));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return mo6672a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        MenuItemImpl iVar = (MenuItemImpl) mo6672a(i, i2, i3, charSequence);
        SubMenuBuilder rVar = new SubMenuBuilder(this.f15126a, this, iVar);
        iVar.f15171o = rVar;
        rVar.setHeaderTitle(iVar.f15161e);
        return rVar;
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return mo6672a(i, i2, i3, this.f15127b.getString(i4));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.f15127b.getString(i4));
    }
}
