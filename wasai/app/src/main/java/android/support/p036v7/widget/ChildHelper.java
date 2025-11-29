package android.support.p036v7.widget;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v7.widget.ag */
/* loaded from: classes.dex */
public class ChildHelper {

    /* renamed from: a */
    final AbstractC0722b f3792a;

    /* renamed from: b */
    final C0721a f3793b = new C0721a();

    /* renamed from: c */
    final List<View> f3794c = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChildHelper.java */
    /* renamed from: android.support.v7.widget.ag$b */
    /* loaded from: classes.dex */
    public interface AbstractC0722b {
        /* renamed from: a */
        int mo22338a();

        /* renamed from: a */
        int mo22336a(View view);

        /* renamed from: a */
        void mo22337a(int i);

        /* renamed from: a */
        void mo22335a(View view, int i);

        /* renamed from: a */
        void mo22334a(View view, int i, ViewGroup.LayoutParams layoutParams);

        /* renamed from: b */
        RecyclerView.AbstractC0681x mo22331b(View view);

        /* renamed from: b */
        View mo22332b(int i);

        /* renamed from: b */
        void mo22333b();

        /* renamed from: c */
        void mo22330c(int i);

        /* renamed from: c */
        void mo22329c(View view);

        /* renamed from: d */
        void mo22328d(View view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ChildHelper(AbstractC0722b bVar) {
        this.f3792a = bVar;
    }

    /* renamed from: g */
    private void m22348g(View view) {
        this.f3794c.add(view);
        this.f3792a.mo22329c(view);
    }

    /* renamed from: h */
    private boolean m22347h(View view) {
        if (!this.f3794c.remove(view)) {
            return false;
        }
        this.f3792a.mo22328d(view);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22361a(View view, boolean z) {
        m22362a(view, -1, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22362a(View view, int i, boolean z) {
        int i2;
        if (i < 0) {
            i2 = this.f3792a.mo22338a();
        } else {
            i2 = m22350f(i);
        }
        this.f3793b.m22344a(i2, z);
        if (z) {
            m22348g(view);
        }
        this.f3792a.mo22335a(view, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
        if (r4.f3793b.m22341c(r2) == false) goto L_0x0024;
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
    private int m22350f(int r5) {
        /*
            r4 = this;
            r0 = -1
            if (r5 >= 0) goto L_0x0004
            return r0
        L_0x0004:
            android.support.v7.widget.ag$b r1 = r4.f3792a
            int r1 = r1.mo22338a()
            r2 = r5
        L_0x000b:
            if (r2 >= r1) goto L_0x0027
            android.support.v7.widget.ag$a r3 = r4.f3793b
            int r3 = r3.m22339e(r2)
            int r3 = r2 - r3
            int r3 = r5 - r3
            if (r3 != 0) goto L_0x0025
        L_0x0019:
            android.support.v7.widget.ag$a r5 = r4.f3793b
            boolean r5 = r5.m22341c(r2)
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
        throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.widget.ChildHelper.m22350f(int):int");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22364a(View view) {
        int a = this.f3792a.mo22336a(view);
        if (a >= 0) {
            if (this.f3793b.m22340d(a)) {
                m22347h(view);
            }
            this.f3792a.mo22337a(a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22365a(int i) {
        int f = m22350f(i);
        View b = this.f3792a.mo22332b(f);
        if (b != null) {
            if (this.f3793b.m22340d(f)) {
                m22347h(b);
            }
            this.f3792a.mo22337a(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public View m22359b(int i) {
        return this.f3792a.mo22332b(m22350f(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22366a() {
        this.f3793b.m22346a();
        for (int size = this.f3794c.size() - 1; size >= 0; size--) {
            this.f3792a.mo22328d(this.f3794c.get(size));
            this.f3794c.remove(size);
        }
        this.f3792a.mo22333b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public View m22356c(int i) {
        int size = this.f3794c.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.f3794c.get(i2);
            RecyclerView.AbstractC0681x b = this.f3792a.mo22331b(view);
            if (!(b.getLayoutPosition() != i || b.isInvalid() || b.isRemoved())) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22363a(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int i2;
        if (i < 0) {
            i2 = this.f3792a.mo22338a();
        } else {
            i2 = m22350f(i);
        }
        this.f3793b.m22344a(i2, z);
        if (z) {
            m22348g(view);
        }
        this.f3792a.mo22334a(view, i2, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m22360b() {
        return this.f3792a.mo22338a() - this.f3794c.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m22357c() {
        return this.f3792a.mo22338a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public View m22354d(int i) {
        return this.f3792a.mo22332b(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m22352e(int i) {
        int f = m22350f(i);
        this.f3793b.m22340d(f);
        this.f3792a.mo22330c(f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m22358b(View view) {
        int a = this.f3792a.mo22336a(view);
        if (a != -1 && !this.f3793b.m22341c(a)) {
            return a - this.f3793b.m22339e(a);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m22355c(View view) {
        return this.f3794c.contains(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m22353d(View view) {
        int a = this.f3792a.mo22336a(view);
        if (a >= 0) {
            this.f3793b.m22345a(a);
            m22348g(view);
            return;
        }
        throw new IllegalArgumentException("view is not a child, cannot hide " + view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m22351e(View view) {
        int a = this.f3792a.mo22336a(view);
        if (a < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        } else if (this.f3793b.m22341c(a)) {
            this.f3793b.m22342b(a);
            m22347h(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f3793b.toString() + ", hidden list:" + this.f3794c.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m22349f(View view) {
        int a = this.f3792a.mo22336a(view);
        if (a == -1) {
            m22347h(view);
            return true;
        } else if (!this.f3793b.m22341c(a)) {
            return false;
        } else {
            this.f3793b.m22340d(a);
            m22347h(view);
            this.f3792a.mo22337a(a);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChildHelper.java */
    /* renamed from: android.support.v7.widget.ag$a */
    /* loaded from: classes.dex */
    public static class C0721a {

        /* renamed from: a */
        long f3795a = 0;

        /* renamed from: b */
        C0721a f3796b;

        C0721a() {
        }

        /* renamed from: a */
        void m22345a(int i) {
            if (i >= 64) {
                m22343b();
                this.f3796b.m22345a(i - 64);
                return;
            }
            this.f3795a |= 1 << i;
        }

        /* renamed from: b */
        private void m22343b() {
            if (this.f3796b == null) {
                this.f3796b = new C0721a();
            }
        }

        /* renamed from: b */
        void m22342b(int i) {
            if (i >= 64) {
                C0721a aVar = this.f3796b;
                if (aVar != null) {
                    aVar.m22342b(i - 64);
                    return;
                }
                return;
            }
            this.f3795a &= ~(1 << i);
        }

        /* renamed from: c */
        boolean m22341c(int i) {
            if (i < 64) {
                return (this.f3795a & (1 << i)) != 0;
            }
            m22343b();
            return this.f3796b.m22341c(i - 64);
        }

        /* renamed from: a */
        void m22346a() {
            this.f3795a = 0L;
            C0721a aVar = this.f3796b;
            if (aVar != null) {
                aVar.m22346a();
            }
        }

        /* renamed from: a */
        void m22344a(int i, boolean z) {
            if (i >= 64) {
                m22343b();
                this.f3796b.m22344a(i - 64, z);
                return;
            }
            boolean z2 = (this.f3795a & Long.MIN_VALUE) != 0;
            long j = (1 << i) - 1;
            long j2 = this.f3795a;
            this.f3795a = ((j2 & (~j)) << 1) | (j2 & j);
            if (z) {
                m22345a(i);
            } else {
                m22342b(i);
            }
            if (z2 || this.f3796b != null) {
                m22343b();
                this.f3796b.m22344a(0, z2);
            }
        }

        /* renamed from: d */
        boolean m22340d(int i) {
            if (i >= 64) {
                m22343b();
                return this.f3796b.m22340d(i - 64);
            }
            long j = 1 << i;
            boolean z = (this.f3795a & j) != 0;
            this.f3795a &= ~j;
            long j2 = j - 1;
            long j3 = this.f3795a;
            this.f3795a = Long.rotateRight(j3 & (~j2), 1) | (j3 & j2);
            C0721a aVar = this.f3796b;
            if (aVar != null) {
                if (aVar.m22341c(0)) {
                    m22345a(63);
                }
                this.f3796b.m22340d(0);
            }
            return z;
        }

        /* renamed from: e */
        int m22339e(int i) {
            C0721a aVar = this.f3796b;
            if (aVar == null) {
                if (i >= 64) {
                    return Long.bitCount(this.f3795a);
                }
                return Long.bitCount(this.f3795a & ((1 << i) - 1));
            } else if (i < 64) {
                return Long.bitCount(this.f3795a & ((1 << i) - 1));
            } else {
                return aVar.m22339e(i - 64) + Long.bitCount(this.f3795a);
            }
        }

        public String toString() {
            if (this.f3796b == null) {
                return Long.toBinaryString(this.f3795a);
            }
            return this.f3796b.toString() + "xx" + Long.toBinaryString(this.f3795a);
        }
    }
}
