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
import androidx.core.content.C0453b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p006b.p028g.p030e.p031a.AbstractMenuC1015a;
import p006b.p028g.p038l.AbstractC1071b;
import p006b.p028g.p038l.C1144x;

/* renamed from: androidx.appcompat.view.menu.g */
/* loaded from: classes.dex */
public class C0116g implements AbstractMenuC1015a {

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
    private AbstractC0117a f543f;

    /* renamed from: n */
    private ContextMenu.ContextMenuInfo f551n;

    /* renamed from: o */
    CharSequence f552o;

    /* renamed from: p */
    Drawable f553p;

    /* renamed from: q */
    View f554q;

    /* renamed from: y */
    private C0120i f562y;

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
    private ArrayList<C0120i> f560w = new ArrayList<>();

    /* renamed from: x */
    private CopyOnWriteArrayList<WeakReference<AbstractC0131m>> f561x = new CopyOnWriteArrayList<>();

    /* renamed from: z */
    private boolean f563z = false;

    /* renamed from: g */
    private ArrayList<C0120i> f544g = new ArrayList<>();

    /* renamed from: h */
    private ArrayList<C0120i> f545h = new ArrayList<>();

    /* renamed from: i */
    private boolean f546i = true;

    /* renamed from: j */
    private ArrayList<C0120i> f547j = new ArrayList<>();

    /* renamed from: k */
    private ArrayList<C0120i> f548k = new ArrayList<>();

    /* renamed from: l */
    private boolean f549l = true;

    /* renamed from: androidx.appcompat.view.menu.g$a */
    /* loaded from: classes.dex */
    public interface AbstractC0117a {
        /* renamed from: a */
        boolean mo312a(C0116g c0116g, MenuItem menuItem);

        /* renamed from: b */
        void mo313b(C0116g c0116g);
    }

    /* renamed from: androidx.appcompat.view.menu.g$b */
    /* loaded from: classes.dex */
    public interface AbstractC0118b {
        /* renamed from: a */
        boolean mo462a(C0120i c0120i);
    }

    public C0116g(Context context) {
        this.f539b = context;
        this.f540c = context.getResources();
        m579f0(true);
    }

    /* renamed from: D */
    private static int m576D(int i) {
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
    private void m577P(int i, boolean z) {
        if (i < 0 || i >= this.f544g.size()) {
            return;
        }
        this.f544g.remove(i);
        if (!z) {
            return;
        }
        mo615M(true);
    }

    /* renamed from: a0 */
    private void m578a0(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        Resources mo607E = mo607E();
        if (view != null) {
            this.f554q = view;
            this.f552o = null;
            this.f553p = null;
        } else {
            if (i > 0) {
                this.f552o = mo607E.getText(i);
            } else if (charSequence != null) {
                this.f552o = charSequence;
            }
            if (i2 > 0) {
                this.f553p = C0453b.m2468d(mo676w(), i2);
            } else if (drawable != null) {
                this.f553p = drawable;
            }
            this.f554q = null;
        }
        mo615M(false);
    }

    /* renamed from: f0 */
    private void m579f0(boolean z) {
        boolean z2 = true;
        if (!z || this.f540c.getConfiguration().keyboard == 1 || !C1144x.m6387e(ViewConfiguration.get(this.f539b), this.f539b)) {
            z2 = false;
        }
        this.f542e = z2;
    }

    /* renamed from: g */
    private C0120i m580g(int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        return new C0120i(this, i, i2, i3, i4, charSequence, i5);
    }

    /* renamed from: i */
    private void m581i(boolean z) {
        if (this.f561x.isEmpty()) {
            return;
        }
        mo654h0();
        Iterator<WeakReference<AbstractC0131m>> it = this.f561x.iterator();
        while (it.hasNext()) {
            WeakReference<AbstractC0131m> next = it.next();
            AbstractC0131m abstractC0131m = next.get();
            if (abstractC0131m == null) {
                this.f561x.remove(next);
            } else {
                abstractC0131m.mo537c(z);
            }
        }
        mo651g0();
    }

    /* renamed from: j */
    private void m582j(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray == null || this.f561x.isEmpty()) {
            return;
        }
        Iterator<WeakReference<AbstractC0131m>> it = this.f561x.iterator();
        while (it.hasNext()) {
            WeakReference<AbstractC0131m> next = it.next();
            AbstractC0131m abstractC0131m = next.get();
            if (abstractC0131m == null) {
                this.f561x.remove(next);
            } else {
                int mo538d = abstractC0131m.mo538d();
                if (mo538d > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(mo538d)) != null) {
                    abstractC0131m.mo561j(parcelable);
                }
            }
        }
    }

    /* renamed from: k */
    private void m583k(Bundle bundle) {
        Parcelable mo563m;
        if (this.f561x.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        Iterator<WeakReference<AbstractC0131m>> it = this.f561x.iterator();
        while (it.hasNext()) {
            WeakReference<AbstractC0131m> next = it.next();
            AbstractC0131m abstractC0131m = next.get();
            if (abstractC0131m == null) {
                this.f561x.remove(next);
            } else {
                int mo538d = abstractC0131m.mo538d();
                if (mo538d > 0 && (mo563m = abstractC0131m.mo563m()) != null) {
                    sparseArray.put(mo538d, mo563m);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    /* renamed from: l */
    private boolean m584l(SubMenuC0140r subMenuC0140r, AbstractC0131m abstractC0131m) {
        boolean z = false;
        if (this.f561x.isEmpty()) {
            return false;
        }
        if (abstractC0131m != null) {
            z = abstractC0131m.mo544l(subMenuC0140r);
        }
        Iterator<WeakReference<AbstractC0131m>> it = this.f561x.iterator();
        while (it.hasNext()) {
            WeakReference<AbstractC0131m> next = it.next();
            AbstractC0131m abstractC0131m2 = next.get();
            if (abstractC0131m2 == null) {
                this.f561x.remove(next);
            } else if (!z) {
                z = abstractC0131m2.mo544l(subMenuC0140r);
            }
        }
        return z;
    }

    /* renamed from: p */
    private static int m585p(ArrayList<C0120i> arrayList, int i) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).mo688f() <= i) {
                return size + 1;
            }
        }
        return 0;
    }

    /* renamed from: A */
    public View mo604A() {
        return this.f554q;
    }

    /* renamed from: B */
    public ArrayList<C0120i> mo605B() {
        mo673t();
        return this.f548k;
    }

    /* renamed from: C */
    public boolean mo606C() {
        return this.f558u;
    }

    /* renamed from: E */
    Resources mo607E() {
        return this.f540c;
    }

    /* renamed from: F */
    public C0116g mo608F() {
        return this;
    }

    /* renamed from: G */
    public ArrayList<C0120i> mo609G() {
        if (!this.f546i) {
            return this.f545h;
        }
        this.f545h.clear();
        int size = this.f544g.size();
        for (int i = 0; i < size; i++) {
            C0120i c0120i = this.f544g.get(i);
            if (c0120i.isVisible()) {
                this.f545h.add(c0120i);
            }
        }
        this.f546i = false;
        this.f549l = true;
        return this.f545h;
    }

    /* renamed from: H */
    public boolean mo610H() {
        return this.f563z;
    }

    /* renamed from: I */
    public boolean mo611I() {
        return this.f541d;
    }

    /* renamed from: J */
    public boolean mo612J() {
        return this.f542e;
    }

    /* renamed from: K */
    public void mo613K(C0120i c0120i) {
        this.f549l = true;
        mo615M(true);
    }

    /* renamed from: L */
    public void mo614L(C0120i c0120i) {
        this.f546i = true;
        mo615M(true);
    }

    /* renamed from: M */
    public void mo615M(boolean z) {
        if (!this.f555r) {
            if (z) {
                this.f546i = true;
                this.f549l = true;
            }
            m581i(z);
            return;
        }
        this.f556s = true;
        if (!z) {
            return;
        }
        this.f557t = true;
    }

    /* renamed from: N */
    public boolean mo616N(MenuItem menuItem, int i) {
        return mo617O(menuItem, null, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
        if (r1 != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
        mo647e(true);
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
    public boolean mo617O(MenuItem menuItem, AbstractC0131m abstractC0131m, int i) {
        C0120i c0120i = (C0120i) menuItem;
        if (c0120i == null || !c0120i.isEnabled()) {
            return false;
        }
        boolean mo710k = c0120i.mo710k();
        AbstractC1071b mo478b = c0120i.mo478b();
        boolean z = mo478b != null && mo478b.mo799a();
        if (c0120i.mo709j()) {
            mo710k |= c0120i.expandActionView();
        } else if (c0120i.hasSubMenu() || z) {
            if ((i & 4) == 0) {
                mo647e(false);
            }
            if (!c0120i.hasSubMenu()) {
                c0120i.mo740x(new SubMenuC0140r(mo676w(), this, c0120i));
            }
            SubMenuC0140r subMenuC0140r = (SubMenuC0140r) c0120i.getSubMenu();
            if (z) {
                mo478b.mo802f(subMenuC0140r);
            }
            mo710k |= m584l(subMenuC0140r, abstractC0131m);
        }
    }

    /* renamed from: Q */
    public void mo618Q(AbstractC0131m abstractC0131m) {
        Iterator<WeakReference<AbstractC0131m>> it = this.f561x.iterator();
        while (it.hasNext()) {
            WeakReference<AbstractC0131m> next = it.next();
            AbstractC0131m abstractC0131m2 = next.get();
            if (abstractC0131m2 == null || abstractC0131m2 == abstractC0131m) {
                this.f561x.remove(next);
            }
        }
    }

    /* renamed from: R */
    public void mo619R(Bundle bundle) {
        MenuItem findItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo675v());
        int size = size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((SubMenuC0140r) item.getSubMenu()).mo619R(bundle);
            }
        }
        int i2 = bundle.getInt("android:menu:expandedactionview");
        if (i2 <= 0 || (findItem = findItem(i2)) == null) {
            return;
        }
        findItem.expandActionView();
    }

    /* renamed from: S */
    public void mo620S(Bundle bundle) {
        m582j(bundle);
    }

    /* renamed from: T */
    public void mo621T(Bundle bundle) {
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
                ((SubMenuC0140r) item.getSubMenu()).mo621T(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo675v(), sparseArray);
        }
    }

    /* renamed from: U */
    public void mo622U(Bundle bundle) {
        m583k(bundle);
    }

    /* renamed from: V */
    public void mo623V(AbstractC0117a abstractC0117a) {
        this.f543f = abstractC0117a;
    }

    /* renamed from: W */
    public C0116g mo624W(int i) {
        this.f550m = i;
        return this;
    }

    /* renamed from: X */
    public void mo625X(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f544g.size();
        mo654h0();
        for (int i = 0; i < size; i++) {
            C0120i c0120i = this.f544g.get(i);
            if (c0120i.getGroupId() == groupId && c0120i.mo712m() && c0120i.isCheckable()) {
                c0120i.mo718s(c0120i == menuItem);
            }
        }
        mo651g0();
    }

    /* renamed from: Y */
    public C0116g mo626Y(int i) {
        m578a0(0, null, i, null, null);
        return this;
    }

    /* renamed from: Z */
    public C0116g mo627Z(Drawable drawable) {
        m578a0(0, null, 0, drawable, null);
        return this;
    }

    /* renamed from: a */
    public MenuItem mo628a(int i, int i2, int i3, CharSequence charSequence) {
        int m576D = m576D(i3);
        C0120i m580g = m580g(i, i2, i3, m576D, charSequence, this.f550m);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f551n;
        if (contextMenuInfo != null) {
            m580g.mo738v(contextMenuInfo);
        }
        ArrayList<C0120i> arrayList = this.f544g;
        arrayList.add(m585p(arrayList, m576D), m580g);
        mo615M(true);
        return m580g;
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return mo628a(0, 0, 0, this.f540c.getString(i));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return mo628a(i, i2, i3, this.f540c.getString(i4));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return mo628a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return mo628a(0, 0, 0, charSequence);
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
        C0120i c0120i = (C0120i) mo628a(i, i2, i3, charSequence);
        SubMenuC0140r subMenuC0140r = new SubMenuC0140r(this.f539b, this, c0120i);
        c0120i.mo740x(subMenuC0140r);
        return subMenuC0140r;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    /* renamed from: b */
    public void mo638b(AbstractC0131m abstractC0131m) {
        mo640c(abstractC0131m, this.f539b);
    }

    /* renamed from: b0 */
    public C0116g mo639b0(int i) {
        m578a0(i, null, 0, null, null);
        return this;
    }

    /* renamed from: c */
    public void mo640c(AbstractC0131m abstractC0131m, Context context) {
        this.f561x.add(new WeakReference<>(abstractC0131m));
        abstractC0131m.mo542i(context, this);
        this.f549l = true;
    }

    /* renamed from: c0 */
    public C0116g mo641c0(CharSequence charSequence) {
        m578a0(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.Menu
    public void clear() {
        C0120i c0120i = this.f562y;
        if (c0120i != null) {
            mo649f(c0120i);
        }
        this.f544g.clear();
        mo615M(true);
    }

    public void clearHeader() {
        this.f553p = null;
        this.f552o = null;
        this.f554q = null;
        mo615M(false);
    }

    @Override // android.view.Menu
    public void close() {
        mo647e(true);
    }

    /* renamed from: d */
    public void mo645d() {
        AbstractC0117a abstractC0117a = this.f543f;
        if (abstractC0117a != null) {
            abstractC0117a.mo313b(this);
        }
    }

    /* renamed from: d0 */
    public C0116g mo646d0(View view) {
        m578a0(0, null, 0, null, view);
        return this;
    }

    /* renamed from: e */
    public final void mo647e(boolean z) {
        if (this.f559v) {
            return;
        }
        this.f559v = true;
        Iterator<WeakReference<AbstractC0131m>> it = this.f561x.iterator();
        while (it.hasNext()) {
            WeakReference<AbstractC0131m> next = it.next();
            AbstractC0131m abstractC0131m = next.get();
            if (abstractC0131m == null) {
                this.f561x.remove(next);
            } else {
                abstractC0131m.mo536b(this, z);
            }
        }
        this.f559v = false;
    }

    /* renamed from: e0 */
    public void mo648e0(boolean z) {
        this.f538A = z;
    }

    /* renamed from: f */
    public boolean mo649f(C0120i c0120i) {
        boolean z = false;
        if (!this.f561x.isEmpty() && this.f562y == c0120i) {
            mo654h0();
            Iterator<WeakReference<AbstractC0131m>> it = this.f561x.iterator();
            while (it.hasNext()) {
                WeakReference<AbstractC0131m> next = it.next();
                AbstractC0131m abstractC0131m = next.get();
                if (abstractC0131m == null) {
                    this.f561x.remove(next);
                } else {
                    z = abstractC0131m.mo539f(this, c0120i);
                    if (z) {
                        break;
                    }
                }
            }
            mo651g0();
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
            C0120i c0120i = this.f544g.get(i2);
            if (c0120i.getItemId() == i) {
                return c0120i;
            }
            if (c0120i.hasSubMenu() && (findItem = c0120i.getSubMenu().findItem(i)) != null) {
                return findItem;
            }
        }
        return null;
    }

    /* renamed from: g0 */
    public void mo651g0() {
        this.f555r = false;
        if (this.f556s) {
            this.f556s = false;
            mo615M(this.f557t);
        }
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return this.f544g.get(i);
    }

    /* renamed from: h */
    public boolean mo653h(C0116g c0116g, MenuItem menuItem) {
        AbstractC0117a abstractC0117a = this.f543f;
        return abstractC0117a != null && abstractC0117a.mo312a(c0116g, menuItem);
    }

    /* renamed from: h0 */
    public void mo654h0() {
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
        return mo663r(i, keyEvent) != null;
    }

    /* renamed from: m */
    public boolean mo657m(C0120i c0120i) {
        boolean z = false;
        if (this.f561x.isEmpty()) {
            return false;
        }
        mo654h0();
        Iterator<WeakReference<AbstractC0131m>> it = this.f561x.iterator();
        while (it.hasNext()) {
            WeakReference<AbstractC0131m> next = it.next();
            AbstractC0131m abstractC0131m = next.get();
            if (abstractC0131m == null) {
                this.f561x.remove(next);
            } else {
                z = abstractC0131m.mo540g(this, c0120i);
                if (z) {
                    break;
                }
            }
        }
        mo651g0();
        if (z) {
            this.f562y = c0120i;
        }
        return z;
    }

    /* renamed from: n */
    public int mo658n(int i) {
        return mo659o(i, 0);
    }

    /* renamed from: o */
    public int mo659o(int i, int i2) {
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
        return mo616N(findItem(i), i2);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        C0120i mo663r = mo663r(i, keyEvent);
        boolean mo616N = mo663r != null ? mo616N(mo663r, i2) : false;
        if ((i2 & 2) != 0) {
            mo647e(true);
        }
        return mo616N;
    }

    /* renamed from: q */
    public int mo662q(int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f544g.get(i2).getItemId() == i) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: r */
    C0120i mo663r(int i, KeyEvent keyEvent) {
        ArrayList<C0120i> arrayList = this.f560w;
        arrayList.clear();
        mo666s(arrayList, i, keyEvent);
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
        boolean mo611I = mo611I();
        for (int i2 = 0; i2 < size; i2++) {
            C0120i c0120i = arrayList.get(i2);
            char alphabeticShortcut = mo611I ? c0120i.getAlphabeticShortcut() : c0120i.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (mo611I && alphabeticShortcut == '\b' && i == 67))) {
                return c0120i;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        int mo658n = mo658n(i);
        if (mo658n >= 0) {
            int size = this.f544g.size() - mo658n;
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (i2 >= size || this.f544g.get(mo658n).getGroupId() != i) {
                    break;
                }
                m577P(mo658n, false);
                i2 = i3;
            }
            mo615M(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        m577P(mo662q(i), true);
    }

    /* renamed from: s */
    void mo666s(List<C0120i> list, int i, KeyEvent keyEvent) {
        boolean mo611I = mo611I();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            int size = this.f544g.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0120i c0120i = this.f544g.get(i2);
                if (c0120i.hasSubMenu()) {
                    ((C0116g) c0120i.getSubMenu()).mo666s(list, i, keyEvent);
                }
                char alphabeticShortcut = mo611I ? c0120i.getAlphabeticShortcut() : c0120i.getNumericShortcut();
                if (((modifiers & 69647) == ((mo611I ? c0120i.getAlphabeticModifiers() : c0120i.getNumericModifiers()) & 69647)) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (mo611I && alphabeticShortcut == '\b' && i == 67)) && c0120i.isEnabled()) {
                        list.add(c0120i);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        int size = this.f544g.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0120i c0120i = this.f544g.get(i2);
            if (c0120i.getGroupId() == i) {
                c0120i.mo735t(z2);
                c0120i.setCheckable(z);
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
            C0120i c0120i = this.f544g.get(i2);
            if (c0120i.getGroupId() == i) {
                c0120i.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        int size = this.f544g.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            C0120i c0120i = this.f544g.get(i2);
            if (c0120i.getGroupId() == i && c0120i.mo741y(z)) {
                z2 = true;
            }
        }
        if (z2) {
            mo615M(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f541d = z;
        mo615M(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f544g.size();
    }

    /* renamed from: t */
    public void mo673t() {
        ArrayList<C0120i> mo609G = mo609G();
        if (!this.f549l) {
            return;
        }
        Iterator<WeakReference<AbstractC0131m>> it = this.f561x.iterator();
        boolean z = false;
        while (it.hasNext()) {
            WeakReference<AbstractC0131m> next = it.next();
            AbstractC0131m abstractC0131m = next.get();
            if (abstractC0131m == null) {
                this.f561x.remove(next);
            } else {
                z |= abstractC0131m.mo560e();
            }
        }
        if (z) {
            this.f547j.clear();
            this.f548k.clear();
            int size = mo609G.size();
            for (int i = 0; i < size; i++) {
                C0120i c0120i = mo609G.get(i);
                (c0120i.mo711l() ? this.f547j : this.f548k).add(c0120i);
            }
        } else {
            this.f547j.clear();
            this.f548k.clear();
            this.f548k.addAll(mo609G());
        }
        this.f549l = false;
    }

    /* renamed from: u */
    public ArrayList<C0120i> mo674u() {
        mo673t();
        return this.f547j;
    }

    /* renamed from: v */
    public String mo675v() {
        return "android:menu:actionviewstates";
    }

    /* renamed from: w */
    public Context mo676w() {
        return this.f539b;
    }

    /* renamed from: x */
    public C0120i mo677x() {
        return this.f562y;
    }

    /* renamed from: y */
    public Drawable mo678y() {
        return this.f553p;
    }

    /* renamed from: z */
    public CharSequence mo679z() {
        return this.f552o;
    }
}
