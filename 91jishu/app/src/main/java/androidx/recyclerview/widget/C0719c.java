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
        private void m23274c() {
            if (this.f3691b == null) {
                this.f3691b = new C0720a();
            }
        }

        /* renamed from: a */
        void m23276a(int i) {
            if (i < 64) {
                this.f3690a &= ~(1 << i);
                return;
            }
            C0720a c0720a = this.f3691b;
            if (c0720a == null) {
                return;
            }
            c0720a.m23276a(i - 64);
        }

        /* renamed from: b */
        int m23275b(int i) {
            C0720a c0720a = this.f3691b;
            return c0720a == null ? i >= 64 ? Long.bitCount(this.f3690a) : Long.bitCount(this.f3690a & ((1 << i) - 1)) : i < 64 ? Long.bitCount(this.f3690a & ((1 << i) - 1)) : c0720a.m23275b(i - 64) + Long.bitCount(this.f3690a);
        }

        /* renamed from: d */
        boolean m23273d(int i) {
            if (i < 64) {
                return (this.f3690a & (1 << i)) != 0;
            }
            m23274c();
            return this.f3691b.m23273d(i - 64);
        }

        /* renamed from: e */
        void m23272e(int i, boolean z) {
            if (i >= 64) {
                m23274c();
                this.f3691b.m23272e(i - 64, z);
                return;
            }
            long j = this.f3690a;
            boolean z2 = (Long.MIN_VALUE & j) != 0;
            long j2 = (1 << i) - 1;
            this.f3690a = ((j & (~j2)) << 1) | (j & j2);
            if (z) {
                m23269h(i);
            } else {
                m23276a(i);
            }
            if (!z2 && this.f3691b == null) {
                return;
            }
            m23274c();
            this.f3691b.m23272e(0, z2);
        }

        /* renamed from: f */
        boolean m23271f(int i) {
            if (i >= 64) {
                m23274c();
                return this.f3691b.m23271f(i - 64);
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
                if (c0720a.m23273d(0)) {
                    m23269h(63);
                }
                this.f3691b.m23271f(0);
            }
            return z;
        }

        /* renamed from: g */
        void m23270g() {
            this.f3690a = 0L;
            C0720a c0720a = this.f3691b;
            if (c0720a != null) {
                c0720a.m23270g();
            }
        }

        /* renamed from: h */
        void m23269h(int i) {
            if (i < 64) {
                this.f3690a |= 1 << i;
                return;
            }
            m23274c();
            this.f3691b.m23269h(i - 64);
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
        View mo23268a(int i);

        /* renamed from: b */
        void mo23267b(View view);

        /* renamed from: c */
        int mo23266c();

        /* renamed from: d */
        void mo23265d();

        /* renamed from: e */
        int mo23264e(View view);

        /* renamed from: f */
        RecyclerView.AbstractC0675d0 mo23263f(View view);

        /* renamed from: g */
        void mo23262g(int i);

        /* renamed from: h */
        void mo23261h(View view);

        /* renamed from: i */
        void mo23260i(View view, int i);

        /* renamed from: j */
        void mo23259j(int i);

        /* renamed from: k */
        void mo23258k(View view, int i, ViewGroup.LayoutParams layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0719c(AbstractC0721b abstractC0721b) {
        this.f3687a = abstractC0721b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
        if (r4.f3688b.m23273d(r2) == false) goto L14;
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
    private int m23289h(int i) {
        if (i < 0) {
            return -1;
        }
        int mo23266c = this.f3687a.mo23266c();
        int i2 = i;
        while (i2 < mo23266c) {
            int m23275b = i - (i2 - this.f3688b.m23275b(i2));
            if (m23275b == 0) {
                break;
            }
            i2 += m23275b;
        }
        return -1;
    }

    /* renamed from: l */
    private void m23285l(View view) {
        this.f3689c.add(view);
        this.f3687a.mo23267b(view);
    }

    /* renamed from: t */
    private boolean m23277t(View view) {
        if (this.f3689c.remove(view)) {
            this.f3687a.mo23261h(view);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m23296a(View view, int i, boolean z) {
        int mo23266c = i < 0 ? this.f3687a.mo23266c() : m23289h(i);
        this.f3688b.m23272e(mo23266c, z);
        if (z) {
            m23285l(view);
        }
        this.f3687a.mo23260i(view, mo23266c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m23295b(View view, boolean z) {
        m23296a(view, -1, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m23294c(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int mo23266c = i < 0 ? this.f3687a.mo23266c() : m23289h(i);
        this.f3688b.m23272e(mo23266c, z);
        if (z) {
            m23285l(view);
        }
        this.f3687a.mo23258k(view, mo23266c, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m23293d(int i) {
        int m23289h = m23289h(i);
        this.f3688b.m23271f(m23289h);
        this.f3687a.mo23262g(m23289h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public View m23292e(int i) {
        int size = this.f3689c.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.f3689c.get(i2);
            RecyclerView.AbstractC0675d0 mo23263f = this.f3687a.mo23263f(view);
            if (mo23263f.getLayoutPosition() == i && !mo23263f.isInvalid() && !mo23263f.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public View m23291f(int i) {
        return this.f3687a.mo23268a(m23289h(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int m23290g() {
        return this.f3687a.mo23266c() - this.f3689c.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public View m23288i(int i) {
        return this.f3687a.mo23268a(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public int m23287j() {
        return this.f3687a.mo23266c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public void m23286k(View view) {
        int mo23264e = this.f3687a.mo23264e(view);
        if (mo23264e >= 0) {
            this.f3688b.m23269h(mo23264e);
            m23285l(view);
            return;
        }
        throw new IllegalArgumentException("view is not a child, cannot hide " + view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public int m23284m(View view) {
        int mo23264e = this.f3687a.mo23264e(view);
        if (mo23264e != -1 && !this.f3688b.m23273d(mo23264e)) {
            return mo23264e - this.f3688b.m23275b(mo23264e);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public boolean m23283n(View view) {
        return this.f3689c.contains(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public void m23282o() {
        this.f3688b.m23270g();
        for (int size = this.f3689c.size() - 1; size >= 0; size--) {
            this.f3687a.mo23261h(this.f3689c.get(size));
            this.f3689c.remove(size);
        }
        this.f3687a.mo23265d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public void m23281p(View view) {
        int mo23264e = this.f3687a.mo23264e(view);
        if (mo23264e < 0) {
            return;
        }
        if (this.f3688b.m23271f(mo23264e)) {
            m23277t(view);
        }
        this.f3687a.mo23259j(mo23264e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public void m23280q(int i) {
        int m23289h = m23289h(i);
        View mo23268a = this.f3687a.mo23268a(m23289h);
        if (mo23268a == null) {
            return;
        }
        if (this.f3688b.m23271f(m23289h)) {
            m23277t(mo23268a);
        }
        this.f3687a.mo23259j(m23289h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public boolean m23279r(View view) {
        int mo23264e = this.f3687a.mo23264e(view);
        if (mo23264e == -1) {
            m23277t(view);
            return true;
        } else if (!this.f3688b.m23273d(mo23264e)) {
            return false;
        } else {
            this.f3688b.m23271f(mo23264e);
            m23277t(view);
            this.f3687a.mo23259j(mo23264e);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public void m23278s(View view) {
        int mo23264e = this.f3687a.mo23264e(view);
        if (mo23264e < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        } else if (this.f3688b.m23273d(mo23264e)) {
            this.f3688b.m23276a(mo23264e);
            m23277t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f3688b.toString() + ", hidden list:" + this.f3689c.size();
    }
}
