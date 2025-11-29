package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.recyclerview.widget.g */
/* loaded from: classes.dex */
public class ChildHelper {

    /* renamed from: d */
    private static final boolean f7767d = false;

    /* renamed from: e */
    private static final String f7768e = "ChildrenHelper";

    /* renamed from: a */
    final AbstractC1002b f7769a;

    /* renamed from: b */
    final C1001a f7770b = new C1001a();

    /* renamed from: c */
    final List<View> f7771c = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChildHelper.java */
    /* renamed from: androidx.recyclerview.widget.g$b */
    /* loaded from: classes.dex */
    public interface AbstractC1002b {
        /* renamed from: a */
        int mo36271a();

        /* renamed from: a */
        int mo36269a(View view);

        /* renamed from: a */
        void mo36270a(int i);

        /* renamed from: a */
        void mo36268a(View view, int i);

        /* renamed from: a */
        void mo36267a(View view, int i, ViewGroup.LayoutParams layoutParams);

        /* renamed from: b */
        View mo36265b(int i);

        /* renamed from: b */
        RecyclerView.AbstractC0959t mo36264b(View view);

        /* renamed from: b */
        void mo36266b();

        /* renamed from: c */
        void mo36263c(int i);

        /* renamed from: c */
        void mo36262c(View view);

        /* renamed from: d */
        void mo36261d(View view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ChildHelper(AbstractC1002b bVar) {
        this.f7769a = bVar;
    }

    /* renamed from: g */
    private void m36281g(View view) {
        this.f7771c.add(view);
        this.f7769a.mo36262c(view);
    }

    /* renamed from: h */
    private boolean m36280h(View view) {
        if (!this.f7771c.remove(view)) {
            return false;
        }
        this.f7769a.mo36261d(view);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m36294a(View view, boolean z) {
        m36295a(view, -1, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m36295a(View view, int i, boolean z) {
        int i2;
        if (i < 0) {
            i2 = this.f7769a.mo36271a();
        } else {
            i2 = m36283f(i);
        }
        this.f7770b.m36277a(i2, z);
        if (z) {
            m36281g(view);
        }
        this.f7769a.mo36268a(view, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
        if (r4.f7770b.m36274c(r2) == false) goto L_0x0024;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        return r2;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int m36283f(int r5) {
        /*
            r4 = this;
            r0 = -1
            if (r5 >= 0) goto L_0x0004
            return r0
        L_0x0004:
            androidx.recyclerview.widget.g$b r1 = r4.f7769a
            int r1 = r1.mo36271a()
            r2 = r5
        L_0x000b:
            if (r2 >= r1) goto L_0x0027
            androidx.recyclerview.widget.g$a r3 = r4.f7770b
            int r3 = r3.m36272e(r2)
            int r3 = r2 - r3
            int r3 = r5 - r3
            if (r3 != 0) goto L_0x0025
        L_0x0019:
            androidx.recyclerview.widget.g$a r5 = r4.f7770b
            boolean r5 = r5.m36274c(r2)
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ChildHelper.m36283f(int):int");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m36297a(View view) {
        int a = this.f7769a.mo36269a(view);
        if (a >= 0) {
            if (this.f7770b.m36273d(a)) {
                m36280h(view);
            }
            this.f7769a.mo36270a(a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m36298a(int i) {
        int f = m36283f(i);
        View b = this.f7769a.mo36265b(f);
        if (b != null) {
            if (this.f7770b.m36273d(f)) {
                m36280h(b);
            }
            this.f7769a.mo36270a(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public View m36292b(int i) {
        return this.f7769a.mo36265b(m36283f(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m36299a() {
        this.f7770b.m36279a();
        for (int size = this.f7771c.size() - 1; size >= 0; size--) {
            this.f7769a.mo36261d(this.f7771c.get(size));
            this.f7771c.remove(size);
        }
        this.f7769a.mo36266b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public View m36289c(int i) {
        int size = this.f7771c.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.f7771c.get(i2);
            RecyclerView.AbstractC0959t b = this.f7769a.mo36264b(view);
            if (!(b.getLayoutPosition() != i || b.isInvalid() || b.isRemoved())) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m36296a(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int i2;
        if (i < 0) {
            i2 = this.f7769a.mo36271a();
        } else {
            i2 = m36283f(i);
        }
        this.f7770b.m36277a(i2, z);
        if (z) {
            m36281g(view);
        }
        this.f7769a.mo36267a(view, i2, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m36293b() {
        return this.f7769a.mo36271a() - this.f7771c.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m36290c() {
        return this.f7769a.mo36271a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public View m36287d(int i) {
        return this.f7769a.mo36265b(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m36285e(int i) {
        int f = m36283f(i);
        this.f7770b.m36273d(f);
        this.f7769a.mo36263c(f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m36291b(View view) {
        int a = this.f7769a.mo36269a(view);
        if (a != -1 && !this.f7770b.m36274c(a)) {
            return a - this.f7770b.m36272e(a);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m36288c(View view) {
        return this.f7771c.contains(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m36286d(View view) {
        int a = this.f7769a.mo36269a(view);
        if (a >= 0) {
            this.f7770b.m36278a(a);
            m36281g(view);
            return;
        }
        throw new IllegalArgumentException("view is not a child, cannot hide " + view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m36284e(View view) {
        int a = this.f7769a.mo36269a(view);
        if (a < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        } else if (this.f7770b.m36274c(a)) {
            this.f7770b.m36275b(a);
            m36280h(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f7770b.toString() + ", hidden list:" + this.f7771c.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m36282f(View view) {
        int a = this.f7769a.mo36269a(view);
        if (a == -1) {
            m36280h(view);
            return true;
        } else if (!this.f7770b.m36274c(a)) {
            return false;
        } else {
            this.f7770b.m36273d(a);
            m36280h(view);
            this.f7769a.mo36270a(a);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChildHelper.java */
    /* renamed from: androidx.recyclerview.widget.g$a */
    /* loaded from: classes.dex */
    public static class C1001a {

        /* renamed from: a */
        static final int f7772a = 64;

        /* renamed from: b */
        static final long f7773b = Long.MIN_VALUE;

        /* renamed from: c */
        long f7774c = 0;

        /* renamed from: d */
        C1001a f7775d;

        C1001a() {
        }

        /* renamed from: a */
        void m36278a(int i) {
            if (i >= 64) {
                m36276b();
                this.f7775d.m36278a(i - 64);
                return;
            }
            this.f7774c |= 1 << i;
        }

        /* renamed from: b */
        private void m36276b() {
            if (this.f7775d == null) {
                this.f7775d = new C1001a();
            }
        }

        /* renamed from: b */
        void m36275b(int i) {
            if (i >= 64) {
                C1001a aVar = this.f7775d;
                if (aVar != null) {
                    aVar.m36275b(i - 64);
                    return;
                }
                return;
            }
            this.f7774c &= ~(1 << i);
        }

        /* renamed from: c */
        boolean m36274c(int i) {
            if (i < 64) {
                return (this.f7774c & (1 << i)) != 0;
            }
            m36276b();
            return this.f7775d.m36274c(i - 64);
        }

        /* renamed from: a */
        void m36279a() {
            this.f7774c = 0L;
            C1001a aVar = this.f7775d;
            if (aVar != null) {
                aVar.m36279a();
            }
        }

        /* renamed from: a */
        void m36277a(int i, boolean z) {
            if (i >= 64) {
                m36276b();
                this.f7775d.m36277a(i - 64, z);
                return;
            }
            boolean z2 = (this.f7774c & Long.MIN_VALUE) != 0;
            long j = (1 << i) - 1;
            long j2 = this.f7774c;
            this.f7774c = ((j2 & (~j)) << 1) | (j2 & j);
            if (z) {
                m36278a(i);
            } else {
                m36275b(i);
            }
            if (z2 || this.f7775d != null) {
                m36276b();
                this.f7775d.m36277a(0, z2);
            }
        }

        /* renamed from: d */
        boolean m36273d(int i) {
            if (i >= 64) {
                m36276b();
                return this.f7775d.m36273d(i - 64);
            }
            long j = 1 << i;
            boolean z = (this.f7774c & j) != 0;
            this.f7774c &= ~j;
            long j2 = j - 1;
            long j3 = this.f7774c;
            this.f7774c = Long.rotateRight(j3 & (~j2), 1) | (j3 & j2);
            C1001a aVar = this.f7775d;
            if (aVar != null) {
                if (aVar.m36274c(0)) {
                    m36278a(63);
                }
                this.f7775d.m36273d(0);
            }
            return z;
        }

        /* renamed from: e */
        int m36272e(int i) {
            C1001a aVar = this.f7775d;
            if (aVar == null) {
                if (i >= 64) {
                    return Long.bitCount(this.f7774c);
                }
                return Long.bitCount(this.f7774c & ((1 << i) - 1));
            } else if (i < 64) {
                return Long.bitCount(this.f7774c & ((1 << i) - 1));
            } else {
                return aVar.m36272e(i - 64) + Long.bitCount(this.f7774c);
            }
        }

        public String toString() {
            if (this.f7775d == null) {
                return Long.toBinaryString(this.f7774c);
            }
            return this.f7775d.toString() + "xx" + Long.toBinaryString(this.f7774c);
        }
    }
}
