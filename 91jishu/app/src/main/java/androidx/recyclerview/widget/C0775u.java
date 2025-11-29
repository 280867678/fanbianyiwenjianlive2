package androidx.recyclerview.widget;

import android.view.View;

/* renamed from: androidx.recyclerview.widget.u */
/* loaded from: classes.dex */
class C0775u {

    /* renamed from: a */
    final AbstractC0777b f3868a;

    /* renamed from: b */
    C0776a f3869b = new C0776a();

    /* renamed from: androidx.recyclerview.widget.u$a */
    /* loaded from: classes.dex */
    static class C0776a {

        /* renamed from: a */
        int f3870a = 0;

        /* renamed from: b */
        int f3871b;

        /* renamed from: c */
        int f3872c;

        /* renamed from: d */
        int f3873d;

        /* renamed from: e */
        int f3874e;

        C0776a() {
        }

        /* renamed from: a */
        void m23081a(int i) {
            this.f3870a = i | this.f3870a;
        }

        /* renamed from: b */
        boolean m23080b() {
            int i = this.f3870a;
            if ((i & 7) == 0 || (i & (m23079c(this.f3873d, this.f3871b) << 0)) != 0) {
                int i2 = this.f3870a;
                if ((i2 & 112) != 0 && (i2 & (m23079c(this.f3873d, this.f3872c) << 4)) == 0) {
                    return false;
                }
                int i3 = this.f3870a;
                if ((i3 & 1792) != 0 && (i3 & (m23079c(this.f3874e, this.f3871b) << 8)) == 0) {
                    return false;
                }
                int i4 = this.f3870a;
                return (i4 & 28672) == 0 || (i4 & (m23079c(this.f3874e, this.f3872c) << 12)) != 0;
            }
            return false;
        }

        /* renamed from: c */
        int m23079c(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }

        /* renamed from: d */
        void m23078d() {
            this.f3870a = 0;
        }

        /* renamed from: e */
        void m23077e(int i, int i2, int i3, int i4) {
            this.f3871b = i;
            this.f3872c = i2;
            this.f3873d = i3;
            this.f3874e = i4;
        }
    }

    /* renamed from: androidx.recyclerview.widget.u$b */
    /* loaded from: classes.dex */
    interface AbstractC0777b {
        /* renamed from: a */
        View mo23076a(int i);

        /* renamed from: b */
        int mo23075b(View view);

        /* renamed from: c */
        int mo23074c();

        /* renamed from: d */
        int mo23073d();

        /* renamed from: e */
        int mo23072e(View view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0775u(AbstractC0777b abstractC0777b) {
        this.f3868a = abstractC0777b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public View m23083a(int i, int i2, int i3, int i4) {
        int mo23074c = this.f3868a.mo23074c();
        int mo23073d = this.f3868a.mo23073d();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View mo23076a = this.f3868a.mo23076a(i);
            this.f3869b.m23077e(mo23074c, mo23073d, this.f3868a.mo23075b(mo23076a), this.f3868a.mo23072e(mo23076a));
            if (i3 != 0) {
                this.f3869b.m23078d();
                this.f3869b.m23081a(i3);
                if (this.f3869b.m23080b()) {
                    return mo23076a;
                }
            }
            if (i4 != 0) {
                this.f3869b.m23078d();
                this.f3869b.m23081a(i4);
                if (this.f3869b.m23080b()) {
                    view = mo23076a;
                }
            }
            i += i5;
        }
        return view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m23082b(View view, int i) {
        this.f3869b.m23077e(this.f3868a.mo23074c(), this.f3868a.mo23073d(), this.f3868a.mo23075b(view), this.f3868a.mo23072e(view));
        if (i != 0) {
            this.f3869b.m23078d();
            this.f3869b.m23081a(i);
            return this.f3869b.m23080b();
        }
        return false;
    }
}
