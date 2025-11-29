package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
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
import androidx.core.content.C0464b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p006b.p028g.p030e.p031a.AbstractMenuC1033a;
import p006b.p028g.p038l.AbstractC1089b;
import p006b.p028g.p038l.C1162x;

/* renamed from: androidx.appcompat.view.menu.g */
/* loaded from: classes.dex */
public class C0126g implements AbstractMenuC1033a {

    /* renamed from: a */
    private static final int[] f537a = {1, 4, 5, 3, 2, 0};

    /* renamed from: A */
    private boolean f538A;

    /* renamed from: b */
    private final Context f539b;

    /* renamed from: c */
    private final Resources f540c;

    /* renamed from: d */
    private boolean f541d;

    /* renamed from: e */
    private boolean f542e;

    /* renamed from: f */
    private AbstractC0127a f543f;

    /* renamed from: n */
    private ContextMenu.ContextMenuInfo f551n;

    /* renamed from: o */
    CharSequence f552o;

    /* renamed from: p */
    Drawable f553p;

    /* renamed from: q */
    View f554q;

    /* renamed from: y */
    private C0130i f562y;

    /* renamed from: m */
    private int f550m = 0;

    /* renamed from: r */
    private boolean f555r = false;

    /* renamed from: s */
    private boolean f556s = false;

    /* renamed from: t */
    private boolean f557t = false;

    /* renamed from: u */
    private boolean f558u = false;

    /* renamed from: v */
    private boolean f559v = false;

    /* renamed from: w */
    private ArrayList<C0130i> f560w = new ArrayList<>();

    /* renamed from: x */
    private CopyOnWriteArrayList<WeakReference<AbstractC0141m>> f561x = new CopyOnWriteArrayList<>();

    /* renamed from: z */
    private boolean f563z = false;

    /* renamed from: g */
    private ArrayList<C0130i> f544g = new ArrayList<>();

    /* renamed from: h */
    private ArrayList<C0130i> f545h = new ArrayList<>();

    /* renamed from: i */
    private boolean f546i = true;

    /* renamed from: j */
    private ArrayList<C0130i> f547j = new ArrayList<>();

    /* renamed from: k */
    private ArrayList<C0130i> f548k = new ArrayList<>();

    /* renamed from: l */
    private boolean f549l = true;

    /* renamed from: androidx.appcompat.view.menu.g$a */
    /* loaded from: classes.dex */
    public interface AbstractC0127a {
        /* renamed from: a */
        boolean mo9271a(C0126g c0126g, MenuItem menuItem);

        /* renamed from: b */
        void mo9270b(C0126g c0126g);
    }

    /* renamed from: androidx.appcompat.view.menu.g$b */
    /* loaded from: classes.dex */
    public interface AbstractC0128b {
        /* renamed from: a */
        boolean mo26033a(C0130i c0130i);
    }

    public C0126g(Context context) {
        this.f539b = context;
        this.f540c = context.getResources();
        m26164f0(true);
    }

    /* renamed from: D */
    private static int m26190D(int i) {
        int i2 = ((-65536) & i) >> 16;
        if (i2 >= 0) {
            int[] iArr = f537a;
            if (i2 < iArr.length) {
                return (i & 65535) | (iArr[i2] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    /* renamed from: P */
    private void m26183P(int i, boolean z) {
        if (i < 0 || i >= this.f544g.size()) {
            return;
        }
        this.f544g.remove(i);
        if (!z) {
            return;
        }
        mo9345M(true);
    }

    /* renamed from: a0 */
    private void m26173a0(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        Resources m26189E = m26189E();
        if (view != null) {
            this.f554q = view;
            this.f552o = null;
            this.f553p = null;
        } else {
            if (i > 0) {
                this.f552o = m26189E.getText(i);
            } else if (charSequence != null) {
                this.f552o = charSequence;
            }
            if (i2 > 0) {
                this.f553p = C0464b.m24645d(m26148w(), i2);
            } else if (drawable != null) {
                this.f553p = drawable;
            }
            this.f554q = null;
        }
        mo9345M(false);
    }

    /* renamed from: f0 */
    private void m26164f0(boolean z) {
        boolean z2 = true;
        if (!z || this.f540c.getConfiguration().keyboard == 1 || !C1162x.m21470e(ViewConfiguration.get(this.f539b), this.f539b)) {
            z2 = false;
        }
        this.f542e = z2;
    }

    /* renamed from: g */
    private C0130i m26163g(int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        return new C0130i(this, i, i2, i3, i4, charSequence, i5);
    }

    /* renamed from: i */
    private void m26160i(boolean z) {
        if (this.f561x.isEmpty()) {
            return;
        }
        m26161h0();
        Iterator<WeakReference<AbstractC0141m>> it = this.f561x.iterator();
        while (it.hasNext()) {
            WeakReference<AbstractC0141m> next = it.next();
            AbstractC0141m abstractC0141m = next.get();
            if (abstractC0141m == null) {
                this.f561x.remove(next);
            } else {
                abstractC0141m.mo9383c(z);
            }
        }
        m26162g0();
    }

    /* renamed from: j */
    private void m26159j(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray == null || this.f561x.isEmpty()) {
            return;
        }
        Iterator<WeakReference<AbstractC0141m>> it = this.f561x.iterator();
        while (it.hasNext()) {
            WeakReference<AbstractC0141m> next = it.next();
            AbstractC0141m abstractC0141m = next.get();
            if (abstractC0141m == null) {
                this.f561x.remove(next);
            } else {
                int mo9382d = abstractC0141m.mo9382d();
                if (mo9382d > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(mo9382d)) != null) {
                    abstractC0141m.mo9377j(parcelable);
                }
            }
        }
    }

    /* renamed from: k */
    private void m26158k(Bundle bundle) {
        Parcelable mo9374m;
        if (this.f561x.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        Iterator<WeakReference<AbstractC0141m>> it = this.f561x.iterator();
        while (it.hasNext()) {
            WeakReference<AbstractC0141m> next = it.next();
            AbstractC0141m abstractC0141m = next.get();
            if (abstractC0141m == null) {
                this.f561x.remove(next);
            } else {
                int mo9382d = abstractC0141m.mo9382d();
                if (mo9382d > 0 && (mo9374m = abstractC0141m.mo9374m()) != null) {
                    sparseArray.put(mo9382d, mo9374m);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    /* renamed from: l */
    private boolean m26157l(SubMenuC0150r subMenuC0150r, AbstractC0141m abstractC0141m) {
        boolean z = false;
        if (this.f561x.isEmpty()) {
            return false;
        }
        if (abstractC0141m != null) {
            z = abstractC0141m.mo9375l(subMenuC0150r);
        }
        Iterator<WeakReference<AbstractC0141m>> it = this.f561x.iterator();
        while (it.hasNext()) {
            WeakReference<AbstractC0141m> next = it.next();
            AbstractC0141m abstractC0141m2 = next.get();
            if (abstractC0141m2 == null) {
                this.f561x.remove(next);
            } else if (!z) {
                z = abstractC0141m2.mo9375l(subMenuC0150r);
            }
        }
        return z;
    }

    /* renamed from: p */
    private static int m26154p(ArrayList<C0130i> arrayList, int i) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).m26137f() <= i) {
                return size + 1;
            }
        }
        return 0;
    }

    /* renamed from: A */
    public View m26193A() {
        return this.f554q;
    }

    /* renamed from: B */
    public ArrayList<C0130i> m26192B() {
        m26150t();
        return this.f548k;
    }

    /* renamed from: C */
    public boolean m26191C() {
        return this.f558u;
    }

    /* renamed from: E */
    Resources m26189E() {
        return this.f540c;
    }

    /* renamed from: F */
    public C0126g mo26085F() {
        return this;
    }

    /* renamed from: G */
    public ArrayList<C0130i> m26188G() {
        if (!this.f546i) {
            return this.f545h;
        }
        this.f545h.clear();
        int size = this.f544g.size();
        for (int i = 0; i < size; i++) {
            C0130i c0130i = this.f544g.get(i);
            if (c0130i.isVisible()) {
                this.f545h.add(c0130i);
            }
        }
        this.f546i = false;
        this.f549l = true;
        return this.f545h;
    }

    /* renamed from: H */
    public boolean mo26084H() {
        return this.f563z;
    }

    /* renamed from: I */
    public boolean mo26083I() {
        return this.f541d;
    }

    /* renamed from: J */
    public boolean mo26082J() {
        return this.f542e;
    }

    /* renamed from: K */
    public void m26187K(C0130i c0130i) {
        this.f549l = true;
        mo9345M(true);
    }

    /* renamed from: L */
    public void m26186L(C0130i c0130i) {
        this.f546i = true;
        mo9345M(true);
    }

    /* renamed from: M */
    public void mo9345M(boolean z) {
        if (!this.f555r) {
            if (z) {
                this.f546i = true;
                this.f549l = true;
            }
            m26160i(z);
            return;
        }
        this.f556s = true;
        if (!z) {
            return;
        }
        this.f557t = true;
    }

    /* renamed from: N */
    public boolean m26185N(MenuItem menuItem, int i) {
        return m26184O(menuItem, null, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
        if (r1 != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
        m26166e(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006b, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
        if ((r9 & 1) == 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0068, code lost:
        if (r1 == false) goto L14;
     */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m26184O(MenuItem menuItem, AbstractC0141m abstractC0141m, int i) {
        C0130i c0130i = (C0130i) menuItem;
        if (c0130i == null || !c0130i.isEnabled()) {
            return false;
        }
        boolean m26132k = c0130i.m26132k();
        AbstractC1089b mo21949b = c0130i.mo21949b();
        boolean z = mo21949b != null && mo21949b.mo21824a();
        if (c0130i.m26133j()) {
            m26132k |= c0130i.expandActionView();
        } else if (c0130i.hasSubMenu() || z) {
            if ((i & 4) == 0) {
                m26166e(false);
            }
            if (!c0130i.hasSubMenu()) {
                c0130i.m26119x(new SubMenuC0150r(m26148w(), this, c0130i));
            }
            SubMenuC0150r subMenuC0150r = (SubMenuC0150r) c0130i.getSubMenu();
            if (z) {
                mo21949b.mo21819f(subMenuC0150r);
            }
            m26132k |= m26157l(subMenuC0150r, abstractC0141m);
        }
    }

    /* renamed from: Q */
    public void m26182Q(AbstractC0141m abstractC0141m) {
        Iterator<WeakReference<AbstractC0141m>> it = this.f561x.iterator();
        while (it.hasNext()) {
            WeakReference<AbstractC0141m> next = it.next();
            AbstractC0141m abstractC0141m2 = next.get();
            if (abstractC0141m2 == null || abstractC0141m2 == abstractC0141m) {
                this.f561x.remove(next);
            }
        }
    }

    /* renamed from: R */
    public void m26181R(Bundle bundle) {
        MenuItem findItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo26076v());
        int size = size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((SubMenuC0150r) item.getSubMenu()).m26181R(bundle);
            }
        }
        int i2 = bundle.getInt("android:menu:expandedactionview");
        if (i2 <= 0 || (findItem = findItem(i2)) == null) {
            return;
        }
        findItem.expandActionView();
    }

    /* renamed from: S */
    public void m26180S(Bundle bundle) {
        m26159j(bundle);
    }

    /* renamed from: T */
    public void m26179T(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuC0150r) item.getSubMenu()).m26179T(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo26076v(), sparseArray);
        }
    }

    /* renamed from: U */
    public void m26178U(Bundle bundle) {
        m26158k(bundle);
    }

    /* renamed from: V */
    public void mo26081V(AbstractC0127a abstractC0127a) {
        this.f543f = abstractC0127a;
    }

    /* renamed from: W */
    public C0126g m26177W(int i) {
        this.f550m = i;
        return this;
    }

    /* renamed from: X */
    public void m26176X(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f544g.size();
        m26161h0();
        for (int i = 0; i < size; i++) {
            C0130i c0130i = this.f544g.get(i);
            if (c0130i.getGroupId() == groupId && c0130i.m26130m() && c0130i.isCheckable()) {
                c0130i.m26124s(c0130i == menuItem);
            }
        }
        m26162g0();
    }

    /* renamed from: Y */
    public C0126g m26175Y(int i) {
        m26173a0(0, null, i, null, null);
        return this;
    }

    /* renamed from: Z */
    public C0126g m26174Z(Drawable drawable) {
        m26173a0(0, null, 0, drawable, null);
        return this;
    }

    /* renamed from: a */
    public MenuItem mo10271a(int i, int i2, int i3, CharSequence charSequence) {
        int m26190D = m26190D(i3);
        C0130i m26163g = m26163g(i, i2, i3, m26190D, charSequence, this.f550m);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f551n;
        if (contextMenuInfo != null) {
            m26163g.m26121v(contextMenuInfo);
        }
        ArrayList<C0130i> arrayList = this.f544g;
        arrayList.add(m26154p(arrayList, m26190D), m26163g);
        mo9345M(true);
        return m26163g;
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return mo10271a(0, 0, 0, this.f540c.getString(i));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return mo10271a(i, i2, i3, this.f540c.getString(i4));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return mo10271a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return mo10271a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.f539b.getPackageManager();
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
            MenuItem intent3 = add(i, i2, i3, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.f540c.getString(i));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.f540c.getString(i4));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        C0130i c0130i = (C0130i) mo10271a(i, i2, i3, charSequence);
        SubMenuC0150r subMenuC0150r = new SubMenuC0150r(this.f539b, this, c0130i);
        c0130i.m26119x(subMenuC0150r);
        return subMenuC0150r;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    /* renamed from: b */
    public void m26172b(AbstractC0141m abstractC0141m) {
        m26170c(abstractC0141m, this.f539b);
    }

    /* renamed from: b0 */
    public C0126g m26171b0(int i) {
        m26173a0(i, null, 0, null, null);
        return this;
    }

    /* renamed from: c */
    public void m26170c(AbstractC0141m abstractC0141m, Context context) {
        this.f561x.add(new WeakReference<>(abstractC0141m));
        abstractC0141m.mo9378i(context, this);
        this.f549l = true;
    }

    /* renamed from: c0 */
    public C0126g m26169c0(CharSequence charSequence) {
        m26173a0(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.Menu
    public void clear() {
        C0130i c0130i = this.f562y;
        if (c0130i != null) {
            mo26080f(c0130i);
        }
        this.f544g.clear();
        mo9345M(true);
    }

    public void clearHeader() {
        this.f553p = null;
        this.f552o = null;
        this.f554q = null;
        mo9345M(false);
    }

    @Override // android.view.Menu
    public void close() {
        m26166e(true);
    }

    /* renamed from: d */
    public void m26168d() {
        AbstractC0127a abstractC0127a = this.f543f;
        if (abstractC0127a != null) {
            abstractC0127a.mo9270b(this);
        }
    }

    /* renamed from: d0 */
    public C0126g m26167d0(View view) {
        m26173a0(0, null, 0, null, view);
        return this;
    }

    /* renamed from: e */
    public final void m26166e(boolean z) {
        if (this.f559v) {
            return;
        }
        this.f559v = true;
        Iterator<WeakReference<AbstractC0141m>> it = this.f561x.iterator();
        while (it.hasNext()) {
            WeakReference<AbstractC0141m> next = it.next();
            AbstractC0141m abstractC0141m = next.get();
            if (abstractC0141m == null) {
                this.f561x.remove(next);
            } else {
                abstractC0141m.mo9384b(this, z);
            }
        }
        this.f559v = false;
    }

    /* renamed from: e0 */
    public void m26165e0(boolean z) {
        this.f538A = z;
    }

    /* renamed from: f */
    public boolean mo26080f(C0130i c0130i) {
        boolean z = false;
        if (!this.f561x.isEmpty() && this.f562y == c0130i) {
            m26161h0();
            Iterator<WeakReference<AbstractC0141m>> it = this.f561x.iterator();
            while (it.hasNext()) {
                WeakReference<AbstractC0141m> next = it.next();
                AbstractC0141m abstractC0141m = next.get();
                if (abstractC0141m == null) {
                    this.f561x.remove(next);
                } else {
                    z = abstractC0141m.mo9380f(this, c0130i);
                    if (z) {
                        break;
                    }
                }
            }
            m26162g0();
            if (z) {
                this.f562y = null;
            }
        }
        return z;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        MenuItem findItem;
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            C0130i c0130i = this.f544g.get(i2);
            if (c0130i.getItemId() == i) {
                return c0130i;
            }
            if (c0130i.hasSubMenu() && (findItem = c0130i.getSubMenu().findItem(i)) != null) {
                return findItem;
            }
        }
        return null;
    }

    /* renamed from: g0 */
    public void m26162g0() {
        this.f555r = false;
        if (this.f556s) {
            this.f556s = false;
            mo9345M(this.f557t);
        }
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return this.f544g.get(i);
    }

    /* renamed from: h */
    public boolean mo26079h(C0126g c0126g, MenuItem menuItem) {
        AbstractC0127a abstractC0127a = this.f543f;
        return abstractC0127a != null && abstractC0127a.mo9271a(c0126g, menuItem);
    }

    /* renamed from: h0 */
    public void m26161h0() {
        if (!this.f555r) {
            this.f555r = true;
            this.f556s = false;
            this.f557t = false;
        }
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f538A) {
            return true;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f544g.get(i).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return m26152r(i, keyEvent) != null;
    }

    /* renamed from: m */
    public boolean mo26077m(C0130i c0130i) {
        boolean z = false;
        if (this.f561x.isEmpty()) {
            return false;
        }
        m26161h0();
        Iterator<WeakReference<AbstractC0141m>> it = this.f561x.iterator();
        while (it.hasNext()) {
            WeakReference<AbstractC0141m> next = it.next();
            AbstractC0141m abstractC0141m = next.get();
            if (abstractC0141m == null) {
                this.f561x.remove(next);
            } else {
                z = abstractC0141m.mo9379g(this, c0130i);
                if (z) {
                    break;
                }
            }
        }
        m26162g0();
        if (z) {
            this.f562y = c0130i;
        }
        return z;
    }

    /* renamed from: n */
    public int m26156n(int i) {
        return m26155o(i, 0);
    }

    /* renamed from: o */
    public int m26155o(int i, int i2) {
        int size = size();
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < size) {
            if (this.f544g.get(i2).getGroupId() == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return m26185N(findItem(i), i2);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        C0130i m26152r = m26152r(i, keyEvent);
        boolean m26185N = m26152r != null ? m26185N(m26152r, i2) : false;
        if ((i2 & 2) != 0) {
            m26166e(true);
        }
        return m26185N;
    }

    /* renamed from: q */
    public int m26153q(int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f544g.get(i2).getItemId() == i) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: r */
    C0130i m26152r(int i, KeyEvent keyEvent) {
        ArrayList<C0130i> arrayList = this.f560w;
        arrayList.clear();
        m26151s(arrayList, i, keyEvent);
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
        boolean mo26083I = mo26083I();
        for (int i2 = 0; i2 < size; i2++) {
            C0130i c0130i = arrayList.get(i2);
            char alphabeticShortcut = mo26083I ? c0130i.getAlphabeticShortcut() : c0130i.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (mo26083I && alphabeticShortcut == '\b' && i == 67))) {
                return c0130i;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        int m26156n = m26156n(i);
        if (m26156n >= 0) {
            int size = this.f544g.size() - m26156n;
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (i2 >= size || this.f544g.get(m26156n).getGroupId() != i) {
                    break;
                }
                m26183P(m26156n, false);
                i2 = i3;
            }
            mo9345M(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        m26183P(m26153q(i), true);
    }

    /* renamed from: s */
    void m26151s(List<C0130i> list, int i, KeyEvent keyEvent) {
        boolean mo26083I = mo26083I();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            int size = this.f544g.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0130i c0130i = this.f544g.get(i2);
                if (c0130i.hasSubMenu()) {
                    ((C0126g) c0130i.getSubMenu()).m26151s(list, i, keyEvent);
                }
                char alphabeticShortcut = mo26083I ? c0130i.getAlphabeticShortcut() : c0130i.getNumericShortcut();
                if (((modifiers & 69647) == ((mo26083I ? c0130i.getAlphabeticModifiers() : c0130i.getNumericModifiers()) & 69647)) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (mo26083I && alphabeticShortcut == '\b' && i == 67)) && c0130i.isEnabled()) {
                        list.add(c0130i);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        int size = this.f544g.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0130i c0130i = this.f544g.get(i2);
            if (c0130i.getGroupId() == i) {
                c0130i.m26123t(z2);
                c0130i.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f563z = z;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        int size = this.f544g.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0130i c0130i = this.f544g.get(i2);
            if (c0130i.getGroupId() == i) {
                c0130i.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        int size = this.f544g.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            C0130i c0130i = this.f544g.get(i2);
            if (c0130i.getGroupId() == i && c0130i.m26118y(z)) {
                z2 = true;
            }
        }
        if (z2) {
            mo9345M(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f541d = z;
        mo9345M(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f544g.size();
    }

    /* renamed from: t */
    public void m26150t() {
        ArrayList<C0130i> m26188G = m26188G();
        if (!this.f549l) {
            return;
        }
        Iterator<WeakReference<AbstractC0141m>> it = this.f561x.iterator();
        boolean z = false;
        while (it.hasNext()) {
            WeakReference<AbstractC0141m> next = it.next();
            AbstractC0141m abstractC0141m = next.get();
            if (abstractC0141m == null) {
                this.f561x.remove(next);
            } else {
                z |= abstractC0141m.mo9381e();
            }
        }
        if (z) {
            this.f547j.clear();
            this.f548k.clear();
            int size = m26188G.size();
            for (int i = 0; i < size; i++) {
                C0130i c0130i = m26188G.get(i);
                (c0130i.m26131l() ? this.f547j : this.f548k).add(c0130i);
            }
        } else {
            this.f547j.clear();
            this.f548k.clear();
            this.f548k.addAll(m26188G());
        }
        this.f549l = false;
    }

    /* renamed from: u */
    public ArrayList<C0130i> m26149u() {
        m26150t();
        return this.f547j;
    }

    /* renamed from: v */
    public String mo26076v() {
        return "android:menu:actionviewstates";
    }

    /* renamed from: w */
    public Context m26148w() {
        return this.f539b;
    }

    /* renamed from: x */
    public C0130i m26147x() {
        return this.f562y;
    }

    /* renamed from: y */
    public Drawable m26146y() {
        return this.f553p;
    }

    /* renamed from: z */
    public CharSequence m26145z() {
        return this.f552o;
    }
}
