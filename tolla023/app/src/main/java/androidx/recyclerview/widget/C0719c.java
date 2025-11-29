package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.recyclerview.widget.c */
/* loaded from: classes.dex */
public class C0719c {

    /* renamed from: a */
    final AbstractC0721b f3687a;

    /* renamed from: b */
    final C0720a f3688b = new C0720a();

    /* renamed from: c */
    final List<View> f3689c = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.c$a */
    /* loaded from: classes.dex */
    public static class C0720a {

        /* renamed from: a */
        long f3690a = 0;

        /* renamed from: b */
        C0720a f3691b;

        C0720a() {
        }

        /* renamed from: c */
        private void m24308c() {
            if (this.f3691b == null) {
                this.f3691b = new C0720a();
            }
        }

        /* renamed from: a */
        void m24310a(int i) {
            if (i < 64) {
                this.f3690a &= ~(1 << i);
                return;
            }
            C0720a c0720a = this.f3691b;
            if (c0720a == null) {
                return;
            }
            c0720a.m24310a(i - 64);
        }

        /* renamed from: b */
        int m24309b(int i) {
            C0720a c0720a = this.f3691b;
            return c0720a == null ? i >= 64 ? Long.bitCount(this.f3690a) : Long.bitCount(this.f3690a & ((1 << i) - 1)) : i < 64 ? Long.bitCount(this.f3690a & ((1 << i) - 1)) : c0720a.m24309b(i - 64) + Long.bitCount(this.f3690a);
        }

        /* renamed from: d */
        boolean m24307d(int i) {
            if (i < 64) {
                return (this.f3690a & (1 << i)) != 0;
            }
            m24308c();
            return this.f3691b.m24307d(i - 64);
        }

        /* renamed from: e */
        void m24306e(int i, boolean z) {
            if (i >= 64) {
                m24308c();
                this.f3691b.m24306e(i - 64, z);
                return;
            }
            long j = this.f3690a;
            boolean z2 = (Long.MIN_VALUE & j) != 0;
            long j2 = (1 << i) - 1;
            this.f3690a = ((j & (~j2)) << 1) | (j & j2);
            if (z) {
                m24303h(i);
            } else {
                m24310a(i);
            }
            if (!z2 && this.f3691b == null) {
                return;
            }
            m24308c();
            this.f3691b.m24306e(0, z2);
        }

        /* renamed from: f */
        boolean m24305f(int i) {
            if (i >= 64) {
                m24308c();
                return this.f3691b.m24305f(i - 64);
            }
            long j = 1 << i;
            long j2 = this.f3690a;
            boolean z = (j2 & j) != 0;
            long j3 = j2 & (~j);
            this.f3690a = j3;
            long j4 = j - 1;
            this.f3690a = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
            C0720a c0720a = this.f3691b;
            if (c0720a != null) {
                if (c0720a.m24307d(0)) {
                    m24303h(63);
                }
                this.f3691b.m24305f(0);
            }
            return z;
        }

        /* renamed from: g */
        void m24304g() {
            this.f3690a = 0L;
            C0720a c0720a = this.f3691b;
            if (c0720a != null) {
                c0720a.m24304g();
            }
        }

        /* renamed from: h */
        void m24303h(int i) {
            if (i < 64) {
                this.f3690a |= 1 << i;
                return;
            }
            m24308c();
            this.f3691b.m24303h(i - 64);
        }

        public String toString() {
            if (this.f3691b == null) {
                return Long.toBinaryString(this.f3690a);
            }
            return this.f3691b.toString() + "xx" + Long.toBinaryString(this.f3690a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.c$b */
    /* loaded from: classes.dex */
    public interface AbstractC0721b {
        /* renamed from: a */
        View mo24302a(int i);

        /* renamed from: b */
        void mo24301b(View view);

        /* renamed from: c */
        int mo24300c();

        /* renamed from: d */
        void mo24299d();

        /* renamed from: e */
        int mo24298e(View view);

        /* renamed from: f */
        RecyclerView.AbstractC0675d0 mo24297f(View view);

        /* renamed from: g */
        void mo24296g(int i);

        /* renamed from: h */
        void mo24295h(View view);

        /* renamed from: i */
        void mo24294i(View view, int i);

        /* renamed from: j */
        void mo24293j(int i);

        /* renamed from: k */
        void mo24292k(View view, int i, ViewGroup.LayoutParams layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0719c(AbstractC0721b abstractC0721b) {
        this.f3687a = abstractC0721b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
        if (r4.f3688b.m24307d(r2) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0021, code lost:
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
        return r2;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m24323h(int i) {
        if (i < 0) {
            return -1;
        }
        int mo24300c = this.f3687a.mo24300c();
        int i2 = i;
        while (i2 < mo24300c) {
            int m24309b = i - (i2 - this.f3688b.m24309b(i2));
            if (m24309b == 0) {
                break;
            }
            i2 += m24309b;
        }
        return -1;
    }

    /* renamed from: l */
    private void m24319l(View view) {
        this.f3689c.add(view);
        this.f3687a.mo24301b(view);
    }

    /* renamed from: t */
    private boolean m24311t(View view) {
        if (this.f3689c.remove(view)) {
            this.f3687a.mo24295h(view);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24330a(View view, int i, boolean z) {
        int mo24300c = i < 0 ? this.f3687a.mo24300c() : m24323h(i);
        this.f3688b.m24306e(mo24300c, z);
        if (z) {
            m24319l(view);
        }
        this.f3687a.mo24294i(view, mo24300c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m24329b(View view, boolean z) {
        m24330a(view, -1, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m24328c(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int mo24300c = i < 0 ? this.f3687a.mo24300c() : m24323h(i);
        this.f3688b.m24306e(mo24300c, z);
        if (z) {
            m24319l(view);
        }
        this.f3687a.mo24292k(view, mo24300c, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m24327d(int i) {
        int m24323h = m24323h(i);
        this.f3688b.m24305f(m24323h);
        this.f3687a.mo24296g(m24323h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public View m24326e(int i) {
        int size = this.f3689c.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.f3689c.get(i2);
            RecyclerView.AbstractC0675d0 mo24297f = this.f3687a.mo24297f(view);
            if (mo24297f.getLayoutPosition() == i && !mo24297f.isInvalid() && !mo24297f.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public View m24325f(int i) {
        return this.f3687a.mo24302a(m24323h(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int m24324g() {
        return this.f3687a.mo24300c() - this.f3689c.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public View m24322i(int i) {
        return this.f3687a.mo24302a(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public int m24321j() {
        return this.f3687a.mo24300c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public void m24320k(View view) {
        int mo24298e = this.f3687a.mo24298e(view);
        if (mo24298e >= 0) {
            this.f3688b.m24303h(mo24298e);
            m24319l(view);
            return;
        }
        throw new IllegalArgumentException("view is not a child, cannot hide " + view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public int m24318m(View view) {
        int mo24298e = this.f3687a.mo24298e(view);
        if (mo24298e != -1 && !this.f3688b.m24307d(mo24298e)) {
            return mo24298e - this.f3688b.m24309b(mo24298e);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public boolean m24317n(View view) {
        return this.f3689c.contains(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public void m24316o() {
        this.f3688b.m24304g();
        for (int size = this.f3689c.size() - 1; size >= 0; size--) {
            this.f3687a.mo24295h(this.f3689c.get(size));
            this.f3689c.remove(size);
        }
        this.f3687a.mo24299d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public void m24315p(View view) {
        int mo24298e = this.f3687a.mo24298e(view);
        if (mo24298e < 0) {
            return;
        }
        if (this.f3688b.m24305f(mo24298e)) {
            m24311t(view);
        }
        this.f3687a.mo24293j(mo24298e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public void m24314q(int i) {
        int m24323h = m24323h(i);
        View mo24302a = this.f3687a.mo24302a(m24323h);
        if (mo24302a == null) {
            return;
        }
        if (this.f3688b.m24305f(m24323h)) {
            m24311t(mo24302a);
        }
        this.f3687a.mo24293j(m24323h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public boolean m24313r(View view) {
        int mo24298e = this.f3687a.mo24298e(view);
        if (mo24298e == -1) {
            m24311t(view);
            return true;
        } else if (!this.f3688b.m24307d(mo24298e)) {
            return false;
        } else {
            this.f3688b.m24305f(mo24298e);
            m24311t(view);
            this.f3687a.mo24293j(mo24298e);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public void m24312s(View view) {
        int mo24298e = this.f3687a.mo24298e(view);
        if (mo24298e < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        } else if (this.f3688b.m24307d(mo24298e)) {
            this.f3688b.m24310a(mo24298e);
            m24311t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f3688b.toString() + ", hidden list:" + this.f3689c.size();
    }
}
