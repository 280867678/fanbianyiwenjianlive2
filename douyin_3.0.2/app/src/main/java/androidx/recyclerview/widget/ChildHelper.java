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
    private static final boolean f6483d = false;

    /* renamed from: e */
    private static final String f6484e = "ChildrenHelper";

    /* renamed from: a */
    final AbstractC0861b f6485a;

    /* renamed from: b */
    final C0860a f6486b = new C0860a();

    /* renamed from: c */
    final List<View> f6487c = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChildHelper.java */
    /* renamed from: androidx.recyclerview.widget.g$b */
    /* loaded from: classes.dex */
    public interface AbstractC0861b {
        /* renamed from: a */
        int mo32210a();

        /* renamed from: a */
        int mo32208a(View view);

        /* renamed from: a */
        void mo32209a(int i);

        /* renamed from: a */
        void mo32207a(View view, int i);

        /* renamed from: a */
        void mo32206a(View view, int i, ViewGroup.LayoutParams layoutParams);

        /* renamed from: b */
        View mo32204b(int i);

        /* renamed from: b */
        RecyclerView.AbstractC0832u mo32203b(View view);

        /* renamed from: b */
        void mo32205b();

        /* renamed from: c */
        void mo32202c(int i);

        /* renamed from: c */
        void mo32201c(View view);

        /* renamed from: d */
        void mo32200d(View view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ChildHelper(AbstractC0861b bVar) {
        this.f6485a = bVar;
    }

    /* renamed from: g */
    private void m32220g(View view) {
        this.f6487c.add(view);
        this.f6485a.mo32201c(view);
    }

    /* renamed from: h */
    private boolean m32219h(View view) {
        if (!this.f6487c.remove(view)) {
            return false;
        }
        this.f6485a.mo32200d(view);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32233a(View view, boolean z) {
        m32234a(view, -1, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32234a(View view, int i, boolean z) {
        int i2;
        if (i < 0) {
            i2 = this.f6485a.mo32210a();
        } else {
            i2 = m32222f(i);
        }
        this.f6486b.m32216a(i2, z);
        if (z) {
            m32220g(view);
        }
        this.f6485a.mo32207a(view, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
        if (r4.f6486b.m32213c(r2) == false) goto L_0x0024;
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
    private int m32222f(int r5) {
        /*
            r4 = this;
            r0 = -1
            if (r5 >= 0) goto L_0x0004
            return r0
        L_0x0004:
            androidx.recyclerview.widget.g$b r1 = r4.f6485a
            int r1 = r1.mo32210a()
            r2 = r5
        L_0x000b:
            if (r2 >= r1) goto L_0x0027
            androidx.recyclerview.widget.g$a r3 = r4.f6486b
            int r3 = r3.m32211e(r2)
            int r3 = r2 - r3
            int r3 = r5 - r3
            if (r3 != 0) goto L_0x0025
        L_0x0019:
            androidx.recyclerview.widget.g$a r5 = r4.f6486b
            boolean r5 = r5.m32213c(r2)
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ChildHelper.m32222f(int):int");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32236a(View view) {
        int a = this.f6485a.mo32208a(view);
        if (a >= 0) {
            if (this.f6486b.m32212d(a)) {
                m32219h(view);
            }
            this.f6485a.mo32209a(a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32237a(int i) {
        int f = m32222f(i);
        View b = this.f6485a.mo32204b(f);
        if (b != null) {
            if (this.f6486b.m32212d(f)) {
                m32219h(b);
            }
            this.f6485a.mo32209a(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public View m32231b(int i) {
        return this.f6485a.mo32204b(m32222f(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32238a() {
        this.f6486b.m32218a();
        for (int size = this.f6487c.size() - 1; size >= 0; size--) {
            this.f6485a.mo32200d(this.f6487c.get(size));
            this.f6487c.remove(size);
        }
        this.f6485a.mo32205b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public View m32228c(int i) {
        int size = this.f6487c.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.f6487c.get(i2);
            RecyclerView.AbstractC0832u b = this.f6485a.mo32203b(view);
            if (!(b.m32580e() != i || b.m32569p() || b.m32566s())) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32235a(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int i2;
        if (i < 0) {
            i2 = this.f6485a.mo32210a();
        } else {
            i2 = m32222f(i);
        }
        this.f6486b.m32216a(i2, z);
        if (z) {
            m32220g(view);
        }
        this.f6485a.mo32206a(view, i2, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m32232b() {
        return this.f6485a.mo32210a() - this.f6487c.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m32229c() {
        return this.f6485a.mo32210a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public View m32226d(int i) {
        return this.f6485a.mo32204b(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m32224e(int i) {
        int f = m32222f(i);
        this.f6486b.m32212d(f);
        this.f6485a.mo32202c(f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m32230b(View view) {
        int a = this.f6485a.mo32208a(view);
        if (a != -1 && !this.f6486b.m32213c(a)) {
            return a - this.f6486b.m32211e(a);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m32227c(View view) {
        return this.f6487c.contains(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m32225d(View view) {
        int a = this.f6485a.mo32208a(view);
        if (a >= 0) {
            this.f6486b.m32217a(a);
            m32220g(view);
            return;
        }
        throw new IllegalArgumentException("view is not a child, cannot hide " + view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m32223e(View view) {
        int a = this.f6485a.mo32208a(view);
        if (a < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        } else if (this.f6486b.m32213c(a)) {
            this.f6486b.m32214b(a);
            m32219h(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f6486b.toString() + ", hidden list:" + this.f6487c.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m32221f(View view) {
        int a = this.f6485a.mo32208a(view);
        if (a == -1) {
            m32219h(view);
            return true;
        } else if (!this.f6486b.m32213c(a)) {
            return false;
        } else {
            this.f6486b.m32212d(a);
            m32219h(view);
            this.f6485a.mo32209a(a);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChildHelper.java */
    /* renamed from: androidx.recyclerview.widget.g$a */
    /* loaded from: classes.dex */
    public static class C0860a {

        /* renamed from: a */
        static final int f6488a = 64;

        /* renamed from: b */
        static final long f6489b = Long.MIN_VALUE;

        /* renamed from: c */
        long f6490c = 0;

        /* renamed from: d */
        C0860a f6491d;

        C0860a() {
        }

        /* renamed from: a */
        void m32217a(int i) {
            if (i >= 64) {
                m32215b();
                this.f6491d.m32217a(i - 64);
                return;
            }
            this.f6490c |= 1 << i;
        }

        /* renamed from: b */
        private void m32215b() {
            if (this.f6491d == null) {
                this.f6491d = new C0860a();
            }
        }

        /* renamed from: b */
        void m32214b(int i) {
            if (i >= 64) {
                C0860a aVar = this.f6491d;
                if (aVar != null) {
                    aVar.m32214b(i - 64);
                    return;
                }
                return;
            }
            this.f6490c &= ~(1 << i);
        }

        /* renamed from: c */
        boolean m32213c(int i) {
            if (i < 64) {
                return (this.f6490c & (1 << i)) != 0;
            }
            m32215b();
            return this.f6491d.m32213c(i - 64);
        }

        /* renamed from: a */
        void m32218a() {
            this.f6490c = 0L;
            C0860a aVar = this.f6491d;
            if (aVar != null) {
                aVar.m32218a();
            }
        }

        /* renamed from: a */
        void m32216a(int i, boolean z) {
            if (i >= 64) {
                m32215b();
                this.f6491d.m32216a(i - 64, z);
                return;
            }
            boolean z2 = (this.f6490c & Long.MIN_VALUE) != 0;
            long j = (1 << i) - 1;
            long j2 = this.f6490c;
            this.f6490c = ((j2 & (~j)) << 1) | (j2 & j);
            if (z) {
                m32217a(i);
            } else {
                m32214b(i);
            }
            if (z2 || this.f6491d != null) {
                m32215b();
                this.f6491d.m32216a(0, z2);
            }
        }

        /* renamed from: d */
        boolean m32212d(int i) {
            if (i >= 64) {
                m32215b();
                return this.f6491d.m32212d(i - 64);
            }
            long j = 1 << i;
            boolean z = (this.f6490c & j) != 0;
            this.f6490c &= ~j;
            long j2 = j - 1;
            long j3 = this.f6490c;
            this.f6490c = Long.rotateRight(j3 & (~j2), 1) | (j3 & j2);
            C0860a aVar = this.f6491d;
            if (aVar != null) {
                if (aVar.m32213c(0)) {
                    m32217a(63);
                }
                this.f6491d.m32212d(0);
            }
            return z;
        }

        /* renamed from: e */
        int m32211e(int i) {
            C0860a aVar = this.f6491d;
            if (aVar == null) {
                if (i >= 64) {
                    return Long.bitCount(this.f6490c);
                }
                return Long.bitCount(this.f6490c & ((1 << i) - 1));
            } else if (i < 64) {
                return Long.bitCount(this.f6490c & ((1 << i) - 1));
            } else {
                return aVar.m32211e(i - 64) + Long.bitCount(this.f6490c);
            }
        }

        public String toString() {
            if (this.f6491d == null) {
                return Long.toBinaryString(this.f6490c);
            }
            return this.f6491d.toString() + "xx" + Long.toBinaryString(this.f6490c);
        }
    }
}
