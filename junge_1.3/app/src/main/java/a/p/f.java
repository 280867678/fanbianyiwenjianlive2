package a.p;

import a.n.g;
import a.n.s;
import a.p.p;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public final Context f1179a;

    /* renamed from: b  reason: collision with root package name */
    public Activity f1180b;

    /* renamed from: c  reason: collision with root package name */
    public m f1181c;

    /* renamed from: d  reason: collision with root package name */
    public j f1182d;

    /* renamed from: e  reason: collision with root package name */
    public Bundle f1183e;

    /* renamed from: f  reason: collision with root package name */
    public String[] f1184f;

    /* renamed from: g  reason: collision with root package name */
    public int[] f1185g;
    public Parcelable[] h;
    public boolean i;
    public g k;
    public g l;
    public final Deque<e> j = new ArrayDeque();
    public final q m = new q();
    public final CopyOnWriteArrayList<b> n = new CopyOnWriteArrayList<>();
    public final a.a.b o = new a(false);
    public boolean p = true;

    /* loaded from: classes.dex */
    public class a extends a.a.b {
        public a(boolean z) {
            super(z);
        }

        @Override // a.a.b
        public void a() {
            f.this.d();
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(f fVar, i iVar, Bundle bundle);
    }

    public f(Context context) {
        this.f1179a = context;
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                break;
            } else if (context instanceof Activity) {
                this.f1180b = (Activity) context;
                break;
            } else {
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        q qVar = this.m;
        qVar.a(new k(qVar));
        this.m.a(new a.p.a(this.f1179a));
    }

    public final boolean a() {
        while (!this.j.isEmpty() && (this.j.peekLast().f1175b instanceof j) && e(this.j.peekLast().f1175b.f1195d, true)) {
        }
        if (this.j.isEmpty()) {
            return false;
        }
        e peekLast = this.j.peekLast();
        Iterator<b> it = this.n.iterator();
        while (it.hasNext()) {
            it.next().a(this, peekLast.f1175b, peekLast.f1176c);
        }
        return true;
    }

    public i b(int i) {
        j jVar = this.f1182d;
        if (jVar == null) {
            return null;
        }
        if (jVar.f1195d == i) {
            return jVar;
        }
        i iVar = this.j.isEmpty() ? this.f1182d : this.j.getLast().f1175b;
        return (iVar instanceof j ? (j) iVar : iVar.f1194c).h(i, true);
    }

    public final void c(i iVar, Bundle bundle, n nVar, p.a aVar) {
        int i;
        boolean e2 = (nVar == null || (i = nVar.f1210b) == -1) ? false : e(i, nVar.f1211c);
        p c2 = this.m.c(iVar.f1193b);
        Bundle a2 = iVar.a(bundle);
        i b2 = c2.b(iVar, a2, nVar, null);
        if (b2 != null) {
            if (!(b2 instanceof a.p.b)) {
                while (!this.j.isEmpty() && (this.j.peekLast().f1175b instanceof a.p.b) && e(this.j.peekLast().f1175b.f1195d, true)) {
                }
            }
            if (this.j.isEmpty()) {
                this.j.add(new e(this.f1182d, a2, this.l));
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            i iVar2 = b2;
            while (iVar2 != null && b(iVar2.f1195d) == null) {
                iVar2 = iVar2.f1194c;
                if (iVar2 != null) {
                    arrayDeque.addFirst(new e(iVar2, a2, this.l));
                }
            }
            this.j.addAll(arrayDeque);
            this.j.add(new e(b2, b2.a(a2), this.l));
        }
        g();
        if (e2 || b2 != null) {
            a();
        }
    }

    public boolean d() {
        if (this.j.isEmpty()) {
            return false;
        }
        return e((this.j.isEmpty() ? null : this.j.getLast().f1175b).f1195d, true) && a();
    }

    public boolean e(int i, boolean z) {
        boolean z2;
        boolean z3 = false;
        if (this.j.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<e> descendingIterator = this.j.descendingIterator();
        while (true) {
            if (!descendingIterator.hasNext()) {
                z2 = false;
                break;
            }
            i iVar = descendingIterator.next().f1175b;
            p c2 = this.m.c(iVar.f1193b);
            if (z || iVar.f1195d != i) {
                arrayList.add(c2);
            }
            if (iVar.f1195d == i) {
                z2 = true;
                break;
            }
        }
        if (!z2) {
            String b2 = i.b(this.f1179a, i);
            Log.i("NavController", "Ignoring popBackStack to destination " + b2 + " as it was not found on the current back stack");
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext() && ((p) it.next()).e()) {
            e removeLast = this.j.removeLast();
            g gVar = this.l;
            if (gVar != null) {
                s remove = gVar.f1188b.remove(removeLast.f1177d);
                if (remove != null) {
                    remove.a();
                }
            }
            z3 = true;
        }
        g();
        return z3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:149:0x02f0, code lost:
        if (r0 == false) goto L_0x02f3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(int r19, android.os.Bundle r20) {
        /*
            Method dump skipped, instructions count: 766
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.p.f.f(int, android.os.Bundle):void");
    }

    public final void g() {
        a.a.b bVar = this.o;
        boolean z = false;
        if (this.p) {
            int i = 0;
            for (e eVar : this.j) {
                if (!(eVar.f1175b instanceof j)) {
                    i++;
                }
            }
            if (i > 1) {
                z = true;
            }
        }
        bVar.f0a = z;
    }
}
