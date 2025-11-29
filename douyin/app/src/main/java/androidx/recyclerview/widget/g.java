package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ChildHelper.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: d  reason: collision with root package name */
    private static final boolean f1654d = false;
    private static final String e = "ChildrenHelper";

    /* renamed from: a  reason: collision with root package name */
    final b f1655a;

    /* renamed from: b  reason: collision with root package name */
    final a f1656b = new a();

    /* renamed from: c  reason: collision with root package name */
    final List<View> f1657c = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChildHelper.java */
    /* loaded from: classes.dex */
    public interface b {
        int a();

        View a(int i);

        void a(View view);

        void a(View view, int i);

        void a(View view, int i, ViewGroup.LayoutParams layoutParams);

        int b(View view);

        void b();

        void b(int i);

        RecyclerView.a0 c(View view);

        void c(int i);

        void d(View view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(b bVar) {
        this.f1655a = bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
        if (r4.f1656b.c(r2) == false) goto L_0x0024;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int f(int r5) {
        /*
            r4 = this;
            r0 = -1
            if (r5 >= 0) goto L_0x0004
            return r0
        L_0x0004:
            androidx.recyclerview.widget.g$b r1 = r4.f1655a
            int r1 = r1.a()
            r2 = r5
        L_0x000b:
            if (r2 >= r1) goto L_0x0027
            androidx.recyclerview.widget.g$a r3 = r4.f1656b
            int r3 = r3.b(r2)
            int r3 = r2 - r3
            int r3 = r5 - r3
            if (r3 != 0) goto L_0x0025
        L_0x0019:
            androidx.recyclerview.widget.g$a r5 = r4.f1656b
            boolean r5 = r5.c(r2)
            if (r5 == 0) goto L_0x0024
            int r2 = r2 + 1
            goto L_0x0019
        L_0x0024:
            return r2
        L_0x0025:
            int r2 = r2 + r3
            goto L_0x000b
        L_0x0027:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.g.f(int):int");
    }

    private void g(View view) {
        this.f1657c.add(view);
        this.f1655a.a(view);
    }

    private boolean h(View view) {
        if (!this.f1657c.remove(view)) {
            return false;
        }
        this.f1655a.d(view);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(View view, boolean z) {
        a(view, -1, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View b(int i) {
        int size = this.f1657c.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.f1657c.get(i2);
            RecyclerView.a0 c2 = this.f1655a.c(view);
            if (!(c2.getLayoutPosition() != i || c2.isInvalid() || c2.isRemoved())) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View c(int i) {
        return this.f1655a.a(f(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(View view) {
        int b2 = this.f1655a.b(view);
        if (b2 >= 0) {
            if (this.f1656b.d(b2)) {
                h(view);
            }
            this.f1655a.c(b2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(int i) {
        int f = f(i);
        View a2 = this.f1655a.a(f);
        if (a2 != null) {
            if (this.f1656b.d(f)) {
                h(a2);
            }
            this.f1655a.c(f);
        }
    }

    public String toString() {
        return this.f1656b.toString() + ", hidden list:" + this.f1657c.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChildHelper.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: c  reason: collision with root package name */
        static final int f1658c = 64;

        /* renamed from: d  reason: collision with root package name */
        static final long f1659d = Long.MIN_VALUE;

        /* renamed from: a  reason: collision with root package name */
        long f1660a = 0;

        /* renamed from: b  reason: collision with root package name */
        a f1661b;

        a() {
        }

        private void b() {
            if (this.f1661b == null) {
                this.f1661b = new a();
            }
        }

        void a(int i) {
            if (i >= 64) {
                a aVar = this.f1661b;
                if (aVar != null) {
                    aVar.a(i - 64);
                    return;
                }
                return;
            }
            this.f1660a &= ~(1 << i);
        }

        boolean c(int i) {
            if (i < 64) {
                return (this.f1660a & (1 << i)) != 0;
            }
            b();
            return this.f1661b.c(i - 64);
        }

        boolean d(int i) {
            if (i >= 64) {
                b();
                return this.f1661b.d(i - 64);
            }
            long j = 1 << i;
            boolean z = (this.f1660a & j) != 0;
            this.f1660a &= ~j;
            long j2 = j - 1;
            long j3 = this.f1660a;
            this.f1660a = Long.rotateRight(j3 & (~j2), 1) | (j3 & j2);
            a aVar = this.f1661b;
            if (aVar != null) {
                if (aVar.c(0)) {
                    e(63);
                }
                this.f1661b.d(0);
            }
            return z;
        }

        void e(int i) {
            if (i >= 64) {
                b();
                this.f1661b.e(i - 64);
                return;
            }
            this.f1660a |= 1 << i;
        }

        public String toString() {
            if (this.f1661b == null) {
                return Long.toBinaryString(this.f1660a);
            }
            return this.f1661b.toString() + "xx" + Long.toBinaryString(this.f1660a);
        }

        int b(int i) {
            a aVar = this.f1661b;
            if (aVar == null) {
                if (i >= 64) {
                    return Long.bitCount(this.f1660a);
                }
                return Long.bitCount(this.f1660a & ((1 << i) - 1));
            } else if (i < 64) {
                return Long.bitCount(this.f1660a & ((1 << i) - 1));
            } else {
                return aVar.b(i - 64) + Long.bitCount(this.f1660a);
            }
        }

        void a() {
            this.f1660a = 0L;
            a aVar = this.f1661b;
            if (aVar != null) {
                aVar.a();
            }
        }

        void a(int i, boolean z) {
            if (i >= 64) {
                b();
                this.f1661b.a(i - 64, z);
                return;
            }
            boolean z2 = (this.f1660a & Long.MIN_VALUE) != 0;
            long j = (1 << i) - 1;
            long j2 = this.f1660a;
            this.f1660a = ((j2 & (~j)) << 1) | (j2 & j);
            if (z) {
                e(i);
            } else {
                a(i);
            }
            if (z2 || this.f1661b != null) {
                b();
                this.f1661b.a(0, z2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(View view, int i, boolean z) {
        int i2;
        if (i < 0) {
            i2 = this.f1655a.a();
        } else {
            i2 = f(i);
        }
        this.f1656b.a(i2, z);
        if (z) {
            g(view);
        }
        this.f1655a.a(view, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        this.f1656b.a();
        for (int size = this.f1657c.size() - 1; size >= 0; size--) {
            this.f1655a.d(this.f1657c.get(size));
            this.f1657c.remove(size);
        }
        this.f1655a.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(View view) {
        int b2 = this.f1655a.b(view);
        if (b2 < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        } else if (this.f1656b.c(b2)) {
            this.f1656b.a(b2);
            h(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View d(int i) {
        return this.f1655a.a(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e(View view) {
        int b2 = this.f1655a.b(view);
        if (b2 == -1) {
            h(view);
            return true;
        } else if (!this.f1656b.c(b2)) {
            return false;
        } else {
            this.f1656b.d(b2);
            h(view);
            this.f1655a.c(b2);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int i2;
        if (i < 0) {
            i2 = this.f1655a.a();
        } else {
            i2 = f(i);
        }
        this.f1656b.a(i2, z);
        if (z) {
            g(view);
        }
        this.f1655a.a(view, i2, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f1655a.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b(View view) {
        int b2 = this.f1655a.b(view);
        if (b2 != -1 && !this.f1656b.c(b2)) {
            return b2 - this.f1656b.b(b2);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c(View view) {
        return this.f1657c.contains(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a() {
        return this.f1655a.a() - this.f1657c.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i) {
        int f = f(i);
        this.f1656b.d(f);
        this.f1655a.b(f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(View view) {
        int b2 = this.f1655a.b(view);
        if (b2 >= 0) {
            this.f1656b.e(b2);
            g(view);
            return;
        }
        throw new IllegalArgumentException("view is not a child, cannot hide " + view);
    }
}
