package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.recyclerview.widget.c */
/* loaded from: classes.dex */
public class C0702c {

    /* renamed from: a */
    final AbstractC0704b f3684a;

    /* renamed from: b */
    final C0703a f3685b = new C0703a();

    /* renamed from: c */
    final List<View> f3686c = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.c$a */
    /* loaded from: classes.dex */
    public static class C0703a {

        /* renamed from: a */
        long f3687a = 0;

        /* renamed from: b */
        C0703a f3688b;

        C0703a() {
        }

        /* renamed from: c */
        private void m4175c() {
            if (this.f3688b == null) {
                this.f3688b = new C0703a();
            }
        }

        /* renamed from: a */
        void mo4404a(int i) {
            if (i < 64) {
                this.f3687a &= ~(1 << i);
                return;
            }
            C0703a c0703a = this.f3688b;
            if (c0703a == null) {
                return;
            }
            c0703a.mo4404a(i - 64);
        }

        /* renamed from: b */
        int mo4405b(int i) {
            C0703a c0703a = this.f3688b;
            return c0703a == null ? i >= 64 ? Long.bitCount(this.f3687a) : Long.bitCount(this.f3687a & ((1 << i) - 1)) : i < 64 ? Long.bitCount(this.f3687a & ((1 << i) - 1)) : c0703a.mo4405b(i - 64) + Long.bitCount(this.f3687a);
        }

        /* renamed from: d */
        boolean mo4406d(int i) {
            if (i < 64) {
                return (this.f3687a & (1 << i)) != 0;
            }
            m4175c();
            return this.f3688b.mo4406d(i - 64);
        }

        /* renamed from: e */
        void mo4407e(int i, boolean z) {
            if (i >= 64) {
                m4175c();
                this.f3688b.mo4407e(i - 64, z);
                return;
            }
            long j = this.f3687a;
            boolean z2 = (Long.MIN_VALUE & j) != 0;
            long j2 = (1 << i) - 1;
            this.f3687a = ((j & (~j2)) << 1) | (j & j2);
            if (z) {
                mo4410h(i);
            } else {
                mo4404a(i);
            }
            if (!z2 && this.f3688b == null) {
                return;
            }
            m4175c();
            this.f3688b.mo4407e(0, z2);
        }

        /* renamed from: f */
        boolean mo4408f(int i) {
            if (i >= 64) {
                m4175c();
                return this.f3688b.mo4408f(i - 64);
            }
            long j = 1 << i;
            long j2 = this.f3687a;
            boolean z = (j2 & j) != 0;
            long j3 = j2 & (~j);
            this.f3687a = j3;
            long j4 = j - 1;
            this.f3687a = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
            C0703a c0703a = this.f3688b;
            if (c0703a != null) {
                if (c0703a.mo4406d(0)) {
                    mo4410h(63);
                }
                this.f3688b.mo4408f(0);
            }
            return z;
        }

        /* renamed from: g */
        void mo4409g() {
            this.f3687a = 0L;
            C0703a c0703a = this.f3688b;
            if (c0703a != null) {
                c0703a.mo4409g();
            }
        }

        /* renamed from: h */
        void mo4410h(int i) {
            if (i < 64) {
                this.f3687a |= 1 << i;
                return;
            }
            m4175c();
            this.f3688b.mo4410h(i - 64);
        }

        public String toString() {
            if (this.f3688b == null) {
                return Long.toBinaryString(this.f3687a);
            }
            return this.f3688b.toString() + "xx" + Long.toBinaryString(this.f3687a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.c$b */
    /* loaded from: classes.dex */
    public interface AbstractC0704b {
        /* renamed from: a */
        View mo4088a(int i);

        /* renamed from: b */
        void mo4089b(View view);

        /* renamed from: c */
        int mo4090c();

        /* renamed from: d */
        void mo4091d();

        /* renamed from: e */
        int mo4092e(View view);

        /* renamed from: f */
        RecyclerView.AbstractC0658d0 mo4093f(View view);

        /* renamed from: g */
        void mo4094g(int i);

        /* renamed from: h */
        void mo4095h(View view);

        /* renamed from: i */
        void mo4096i(View view, int i);

        /* renamed from: j */
        void mo4097j(int i);

        /* renamed from: k */
        void mo4098k(View view, int i, ViewGroup.LayoutParams layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0702c(AbstractC0704b abstractC0704b) {
        this.f3684a = abstractC0704b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
        if (r4.f3685b.mo4406d(r2) == false) goto L14;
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
    private int m4155h(int i) {
        if (i < 0) {
            return -1;
        }
        int mo4090c = this.f3684a.mo4090c();
        int i2 = i;
        while (i2 < mo4090c) {
            int mo4405b = i - (i2 - this.f3685b.mo4405b(i2));
            if (mo4405b == 0) {
                break;
            }
            i2 += mo4405b;
        }
        return -1;
    }

    /* renamed from: l */
    private void m4156l(View view) {
        this.f3686c.add(view);
        this.f3684a.mo4089b(view);
    }

    /* renamed from: t */
    private boolean m4157t(View view) {
        if (this.f3686c.remove(view)) {
            this.f3684a.mo4095h(view);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo4386a(View view, int i, boolean z) {
        int mo4090c = i < 0 ? this.f3684a.mo4090c() : m4155h(i);
        this.f3685b.mo4407e(mo4090c, z);
        if (z) {
            m4156l(view);
        }
        this.f3684a.mo4096i(view, mo4090c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo4387b(View view, boolean z) {
        mo4386a(view, -1, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo4388c(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int mo4090c = i < 0 ? this.f3684a.mo4090c() : m4155h(i);
        this.f3685b.mo4407e(mo4090c, z);
        if (z) {
            m4156l(view);
        }
        this.f3684a.mo4098k(view, mo4090c, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo4389d(int i) {
        int m4155h = m4155h(i);
        this.f3685b.mo4408f(m4155h);
        this.f3684a.mo4094g(m4155h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public View mo4390e(int i) {
        int size = this.f3686c.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.f3686c.get(i2);
            RecyclerView.AbstractC0658d0 mo4093f = this.f3684a.mo4093f(view);
            if (mo4093f.getLayoutPosition() == i && !mo4093f.isInvalid() && !mo4093f.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public View mo4391f(int i) {
        return this.f3684a.mo4088a(m4155h(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int mo4392g() {
        return this.f3684a.mo4090c() - this.f3686c.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public View mo4393i(int i) {
        return this.f3684a.mo4088a(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public int mo4394j() {
        return this.f3684a.mo4090c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public void mo4395k(View view) {
        int mo4092e = this.f3684a.mo4092e(view);
        if (mo4092e >= 0) {
            this.f3685b.mo4410h(mo4092e);
            m4156l(view);
            return;
        }
        throw new IllegalArgumentException("view is not a child, cannot hide " + view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public int mo4396m(View view) {
        int mo4092e = this.f3684a.mo4092e(view);
        if (mo4092e != -1 && !this.f3685b.mo4406d(mo4092e)) {
            return mo4092e - this.f3685b.mo4405b(mo4092e);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public boolean mo4397n(View view) {
        return this.f3686c.contains(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public void mo4398o() {
        this.f3685b.mo4409g();
        for (int size = this.f3686c.size() - 1; size >= 0; size--) {
            this.f3684a.mo4095h(this.f3686c.get(size));
            this.f3686c.remove(size);
        }
        this.f3684a.mo4091d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public void mo4399p(View view) {
        int mo4092e = this.f3684a.mo4092e(view);
        if (mo4092e < 0) {
            return;
        }
        if (this.f3685b.mo4408f(mo4092e)) {
            m4157t(view);
        }
        this.f3684a.mo4097j(mo4092e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public void mo4400q(int i) {
        int m4155h = m4155h(i);
        View mo4088a = this.f3684a.mo4088a(m4155h);
        if (mo4088a == null) {
            return;
        }
        if (this.f3685b.mo4408f(m4155h)) {
            m4157t(mo4088a);
        }
        this.f3684a.mo4097j(m4155h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public boolean mo4401r(View view) {
        int mo4092e = this.f3684a.mo4092e(view);
        if (mo4092e == -1) {
            m4157t(view);
            return true;
        } else if (!this.f3685b.mo4406d(mo4092e)) {
            return false;
        } else {
            this.f3685b.mo4408f(mo4092e);
            m4157t(view);
            this.f3684a.mo4097j(mo4092e);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public void mo4402s(View view) {
        int mo4092e = this.f3684a.mo4092e(view);
        if (mo4092e < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        } else if (this.f3685b.mo4406d(mo4092e)) {
            this.f3685b.mo4404a(mo4092e);
            m4157t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f3685b.toString() + ", hidden list:" + this.f3686c.size();
    }
}
