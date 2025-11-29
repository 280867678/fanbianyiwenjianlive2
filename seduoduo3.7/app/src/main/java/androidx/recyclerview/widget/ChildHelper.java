package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ChildHelper {

    /* renamed from: a */
    public final Callback f4985a;

    /* renamed from: b */
    public final Bucket f4986b = new Bucket();

    /* renamed from: c */
    public final List<View> f4987c = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface Callback {
        /* renamed from: a */
        int mo37459a();

        /* renamed from: a */
        View mo37458a(int i);

        /* renamed from: a */
        void mo37457a(View view);

        /* renamed from: a */
        void mo37456a(View view, int i);

        /* renamed from: a */
        void mo37455a(View view, int i, ViewGroup.LayoutParams layoutParams);

        /* renamed from: b */
        RecyclerView.ViewHolder mo37452b(View view);

        /* renamed from: b */
        void mo37454b();

        /* renamed from: b */
        void mo37453b(int i);

        /* renamed from: c */
        int mo37450c(View view);

        /* renamed from: c */
        void mo37451c(int i);

        /* renamed from: d */
        void mo37449d(View view);
    }

    public ChildHelper(Callback callback) {
        this.f4985a = callback;
    }

    /* renamed from: a */
    public void m37896a(View view, boolean z) {
        m37897a(view, -1, z);
    }

    /* renamed from: b */
    public final void m37893b(View view) {
        this.f4987c.add(view);
        this.f4985a.mo37457a(view);
    }

    /* renamed from: c */
    public View m37891c(int i) {
        return this.f4985a.mo37458a(m37889d(i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
        if (r4.f4986b.m37876c(r2) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        return r2;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m37889d(int r5) {
        /*
            r4 = this;
            r0 = -1
            if (r5 >= 0) goto L4
            return r0
        L4:
            androidx.recyclerview.widget.ChildHelper$Callback r1 = r4.f4985a
            int r1 = r1.mo37459a()
            r2 = r5
        Lb:
            if (r2 >= r1) goto L27
            androidx.recyclerview.widget.ChildHelper$Bucket r3 = r4.f4986b
            int r3 = r3.m37877b(r2)
            int r3 = r2 - r3
            int r3 = r5 - r3
            if (r3 != 0) goto L25
        L19:
            androidx.recyclerview.widget.ChildHelper$Bucket r5 = r4.f4986b
            boolean r5 = r5.m37876c(r2)
            if (r5 == 0) goto L24
            int r2 = r2 + 1
            goto L19
        L24:
            return r2
        L25:
            int r2 = r2 + r3
            goto Lb
        L27:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ChildHelper.m37889d(int):int");
    }

    /* renamed from: e */
    public void m37886e(View view) {
        int c = this.f4985a.mo37450c(view);
        if (c >= 0) {
            if (this.f4986b.m37875d(c)) {
                m37882h(view);
            }
            this.f4985a.mo37451c(c);
        }
    }

    /* renamed from: f */
    public void m37885f(int i) {
        int d = m37889d(i);
        View a = this.f4985a.mo37458a(d);
        if (a != null) {
            if (this.f4986b.m37875d(d)) {
                m37882h(a);
            }
            this.f4985a.mo37451c(d);
        }
    }

    /* renamed from: g */
    public void m37883g(View view) {
        int c = this.f4985a.mo37450c(view);
        if (c < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        } else if (this.f4986b.m37876c(c)) {
            this.f4986b.m37880a(c);
            m37882h(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    /* renamed from: h */
    public final boolean m37882h(View view) {
        if (!this.f4987c.remove(view)) {
            return false;
        }
        this.f4985a.mo37449d(view);
        return true;
    }

    public String toString() {
        return this.f4986b.toString() + ", hidden list:" + this.f4987c.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Bucket {

        /* renamed from: a */
        public long f4988a = 0;

        /* renamed from: b */
        public Bucket f4989b;

        /* renamed from: a */
        public final void m37881a() {
            if (this.f4989b == null) {
                this.f4989b = new Bucket();
            }
        }

        /* renamed from: b */
        public void m37878b() {
            this.f4988a = 0L;
            Bucket bucket = this.f4989b;
            if (bucket != null) {
                bucket.m37878b();
            }
        }

        /* renamed from: c */
        public boolean m37876c(int i) {
            if (i < 64) {
                return (this.f4988a & (1 << i)) != 0;
            }
            m37881a();
            return this.f4989b.m37876c(i - 64);
        }

        /* renamed from: d */
        public boolean m37875d(int i) {
            if (i >= 64) {
                m37881a();
                return this.f4989b.m37875d(i - 64);
            }
            long j = 1 << i;
            boolean z = (this.f4988a & j) != 0;
            this.f4988a &= ~j;
            long j2 = j - 1;
            long j3 = this.f4988a;
            this.f4988a = Long.rotateRight(j3 & (~j2), 1) | (j3 & j2);
            Bucket bucket = this.f4989b;
            if (bucket != null) {
                if (bucket.m37876c(0)) {
                    m37874e(63);
                }
                this.f4989b.m37875d(0);
            }
            return z;
        }

        /* renamed from: e */
        public void m37874e(int i) {
            if (i >= 64) {
                m37881a();
                this.f4989b.m37874e(i - 64);
                return;
            }
            this.f4988a |= 1 << i;
        }

        public String toString() {
            if (this.f4989b == null) {
                return Long.toBinaryString(this.f4988a);
            }
            return this.f4989b.toString() + "xx" + Long.toBinaryString(this.f4988a);
        }

        /* renamed from: a */
        public void m37880a(int i) {
            if (i >= 64) {
                Bucket bucket = this.f4989b;
                if (bucket != null) {
                    bucket.m37880a(i - 64);
                    return;
                }
                return;
            }
            this.f4988a &= ~(1 << i);
        }

        /* renamed from: b */
        public int m37877b(int i) {
            Bucket bucket = this.f4989b;
            if (bucket == null) {
                if (i >= 64) {
                    return Long.bitCount(this.f4988a);
                }
                return Long.bitCount(this.f4988a & ((1 << i) - 1));
            } else if (i < 64) {
                return Long.bitCount(this.f4988a & ((1 << i) - 1));
            } else {
                return bucket.m37877b(i - 64) + Long.bitCount(this.f4988a);
            }
        }

        /* renamed from: a */
        public void m37879a(int i, boolean z) {
            if (i >= 64) {
                m37881a();
                this.f4989b.m37879a(i - 64, z);
                return;
            }
            boolean z2 = (this.f4988a & Long.MIN_VALUE) != 0;
            long j = (1 << i) - 1;
            long j2 = this.f4988a;
            this.f4988a = ((j2 & (~j)) << 1) | (j2 & j);
            if (z) {
                m37874e(i);
            } else {
                m37880a(i);
            }
            if (z2 || this.f4989b != null) {
                m37881a();
                this.f4989b.m37879a(0, z2);
            }
        }
    }

    /* renamed from: a */
    public void m37897a(View view, int i, boolean z) {
        int i2;
        if (i < 0) {
            i2 = this.f4985a.mo37459a();
        } else {
            i2 = m37889d(i);
        }
        this.f4986b.m37879a(i2, z);
        if (z) {
            m37893b(view);
        }
        this.f4985a.mo37456a(view, i2);
    }

    /* renamed from: b */
    public View m37894b(int i) {
        int size = this.f4987c.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.f4987c.get(i2);
            RecyclerView.ViewHolder b = this.f4985a.mo37452b(view);
            if (!(b.getLayoutPosition() != i || b.isInvalid() || b.isRemoved())) {
                return view;
            }
        }
        return null;
    }

    /* renamed from: c */
    public void m37892c() {
        this.f4986b.m37878b();
        for (int size = this.f4987c.size() - 1; size >= 0; size--) {
            this.f4985a.mo37449d(this.f4987c.get(size));
            this.f4987c.remove(size);
        }
        this.f4985a.mo37454b();
    }

    /* renamed from: d */
    public boolean m37888d(View view) {
        return this.f4987c.contains(view);
    }

    /* renamed from: e */
    public View m37887e(int i) {
        return this.f4985a.mo37458a(i);
    }

    /* renamed from: f */
    public boolean m37884f(View view) {
        int c = this.f4985a.mo37450c(view);
        if (c == -1) {
            m37882h(view);
            return true;
        } else if (!this.f4986b.m37876c(c)) {
            return false;
        } else {
            this.f4986b.m37875d(c);
            m37882h(view);
            this.f4985a.mo37451c(c);
            return true;
        }
    }

    /* renamed from: a */
    public void m37898a(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int i2;
        if (i < 0) {
            i2 = this.f4985a.mo37459a();
        } else {
            i2 = m37889d(i);
        }
        this.f4986b.m37879a(i2, z);
        if (z) {
            m37893b(view);
        }
        this.f4985a.mo37455a(view, i2, layoutParams);
    }

    /* renamed from: c */
    public int m37890c(View view) {
        int c = this.f4985a.mo37450c(view);
        if (c != -1 && !this.f4986b.m37876c(c)) {
            return c - this.f4986b.m37877b(c);
        }
        return -1;
    }

    /* renamed from: b */
    public int m37895b() {
        return this.f4985a.mo37459a();
    }

    /* renamed from: a */
    public int m37901a() {
        return this.f4985a.mo37459a() - this.f4987c.size();
    }

    /* renamed from: a */
    public void m37900a(int i) {
        int d = m37889d(i);
        this.f4986b.m37875d(d);
        this.f4985a.mo37453b(d);
    }

    /* renamed from: a */
    public void m37899a(View view) {
        int c = this.f4985a.mo37450c(view);
        if (c >= 0) {
            this.f4986b.m37874e(c);
            m37893b(view);
            return;
        }
        throw new IllegalArgumentException("view is not a child, cannot hide " + view);
    }
}
