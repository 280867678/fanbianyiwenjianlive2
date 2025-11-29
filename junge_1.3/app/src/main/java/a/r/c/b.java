package a.r.c;

import a.h.j.m;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public final AbstractC0028b f1264a;

    /* renamed from: b  reason: collision with root package name */
    public final a f1265b = new a();

    /* renamed from: c  reason: collision with root package name */
    public final List<View> f1266c = new ArrayList();

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public long f1267a = 0;

        /* renamed from: b  reason: collision with root package name */
        public a f1268b;

        public void a(int i) {
            if (i >= 64) {
                a aVar = this.f1268b;
                if (aVar != null) {
                    aVar.a(i - 64);
                    return;
                }
                return;
            }
            this.f1267a &= (1 << i) ^ (-1);
        }

        public int b(int i) {
            long j;
            a aVar = this.f1268b;
            if (aVar == null) {
                if (i >= 64) {
                    j = this.f1267a;
                    return Long.bitCount(j);
                }
            } else if (i >= 64) {
                return Long.bitCount(this.f1267a) + aVar.b(i - 64);
            }
            j = this.f1267a & ((1 << i) - 1);
            return Long.bitCount(j);
        }

        public final void c() {
            if (this.f1268b == null) {
                this.f1268b = new a();
            }
        }

        public boolean d(int i) {
            if (i < 64) {
                return (this.f1267a & (1 << i)) != 0;
            }
            c();
            return this.f1268b.d(i - 64);
        }

        public void e(int i, boolean z) {
            if (i >= 64) {
                c();
                this.f1268b.e(i - 64, z);
                return;
            }
            long j = this.f1267a;
            boolean z2 = (Long.MIN_VALUE & j) != 0;
            long j2 = (1 << i) - 1;
            this.f1267a = ((j & (j2 ^ (-1))) << 1) | (j & j2);
            if (z) {
                h(i);
            } else {
                a(i);
            }
            if (z2 || this.f1268b != null) {
                c();
                this.f1268b.e(0, z2);
            }
        }

        public boolean f(int i) {
            if (i >= 64) {
                c();
                return this.f1268b.f(i - 64);
            }
            long j = 1 << i;
            long j2 = this.f1267a;
            boolean z = (j2 & j) != 0;
            long j3 = j2 & (j ^ (-1));
            this.f1267a = j3;
            long j4 = j - 1;
            this.f1267a = (j3 & j4) | Long.rotateRight((j4 ^ (-1)) & j3, 1);
            a aVar = this.f1268b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f1268b.f(0);
            }
            return z;
        }

        public void g() {
            this.f1267a = 0L;
            a aVar = this.f1268b;
            if (aVar != null) {
                aVar.g();
            }
        }

        public void h(int i) {
            if (i >= 64) {
                c();
                this.f1268b.h(i - 64);
                return;
            }
            this.f1267a |= 1 << i;
        }

        public String toString() {
            if (this.f1268b == null) {
                return Long.toBinaryString(this.f1267a);
            }
            return this.f1268b.toString() + "xx" + Long.toBinaryString(this.f1267a);
        }
    }

    /* renamed from: a.r.c.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0028b {
    }

    public b(AbstractC0028b bVar) {
        this.f1264a = bVar;
    }

    public void a(View view, int i, boolean z) {
        int b2 = i < 0 ? ((u) this.f1264a).b() : f(i);
        this.f1265b.e(b2, z);
        if (z) {
            i(view);
        }
        u uVar = (u) this.f1264a;
        uVar.f1354a.addView(view, b2);
        RecyclerView recyclerView = uVar.f1354a;
        recyclerView.getClass();
        RecyclerView.K(view);
        recyclerView.S();
    }

    public void b(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int b2 = i < 0 ? ((u) this.f1264a).b() : f(i);
        this.f1265b.e(b2, z);
        if (z) {
            i(view);
        }
        u uVar = (u) this.f1264a;
        uVar.getClass();
        RecyclerView.z K = RecyclerView.K(view);
        if (K != null) {
            if (K.n() || K.t()) {
                K.j &= -257;
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("Called attach on a child which is not detached: ");
                sb.append(K);
                throw new IllegalArgumentException(b.a.a.a.a.a(uVar.f1354a, sb));
            }
        }
        uVar.f1354a.attachViewToParent(view, b2, layoutParams);
    }

    public void c(int i) {
        RecyclerView.z K;
        int f2 = f(i);
        this.f1265b.f(f2);
        u uVar = (u) this.f1264a;
        View childAt = uVar.f1354a.getChildAt(f2);
        if (!(childAt == null || (K = RecyclerView.K(childAt)) == null)) {
            if (!K.n() || K.t()) {
                K.b(256);
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("called detach on an already detached child ");
                sb.append(K);
                throw new IllegalArgumentException(b.a.a.a.a.a(uVar.f1354a, sb));
            }
        }
        uVar.f1354a.detachViewFromParent(f2);
    }

    public View d(int i) {
        return ((u) this.f1264a).a(f(i));
    }

    public int e() {
        return ((u) this.f1264a).b() - this.f1266c.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
        if (r4.f1265b.d(r2) == false) goto L_0x0026;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int f(int r5) {
        /*
            r4 = this;
            r0 = -1
            if (r5 >= 0) goto L_0x0004
            return r0
        L_0x0004:
            a.r.c.b$b r1 = r4.f1264a
            a.r.c.u r1 = (a.r.c.u) r1
            int r1 = r1.b()
            r2 = r5
        L_0x000d:
            if (r2 >= r1) goto L_0x0029
            a.r.c.b$a r3 = r4.f1265b
            int r3 = r3.b(r2)
            int r3 = r2 - r3
            int r3 = r5 - r3
            if (r3 != 0) goto L_0x0027
        L_0x001b:
            a.r.c.b$a r5 = r4.f1265b
            boolean r5 = r5.d(r2)
            if (r5 == 0) goto L_0x0026
            int r2 = r2 + 1
            goto L_0x001b
        L_0x0026:
            return r2
        L_0x0027:
            int r2 = r2 + r3
            goto L_0x000d
        L_0x0029:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a.r.c.b.f(int):int");
    }

    public View g(int i) {
        return ((u) this.f1264a).f1354a.getChildAt(i);
    }

    public int h() {
        return ((u) this.f1264a).b();
    }

    public final void i(View view) {
        this.f1266c.add(view);
        u uVar = (u) this.f1264a;
        uVar.getClass();
        RecyclerView.z K = RecyclerView.K(view);
        if (K != null) {
            RecyclerView recyclerView = uVar.f1354a;
            int i = K.q;
            if (i == -1) {
                View view2 = K.f1904a;
                WeakHashMap<View, String> weakHashMap = m.f910a;
                i = view2.getImportantForAccessibility();
            }
            K.p = i;
            recyclerView.j0(K, 4);
        }
    }

    public int j(View view) {
        int indexOfChild = ((u) this.f1264a).f1354a.indexOfChild(view);
        if (indexOfChild != -1 && !this.f1265b.d(indexOfChild)) {
            return indexOfChild - this.f1265b.b(indexOfChild);
        }
        return -1;
    }

    public boolean k(View view) {
        return this.f1266c.contains(view);
    }

    public final boolean l(View view) {
        if (!this.f1266c.remove(view)) {
            return false;
        }
        u uVar = (u) this.f1264a;
        uVar.getClass();
        RecyclerView.z K = RecyclerView.K(view);
        if (K == null) {
            return true;
        }
        uVar.f1354a.j0(K, K.p);
        K.p = 0;
        return true;
    }

    public String toString() {
        return this.f1265b.toString() + ", hidden list:" + this.f1266c.size();
    }
}
