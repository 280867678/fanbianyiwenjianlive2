package androidx.recyclerview.widget;

import android.view.View;

/* renamed from: androidx.recyclerview.widget.u */
/* loaded from: classes.dex */
class C0758u {

    /* renamed from: a */
    final AbstractC0760b f3862a;

    /* renamed from: b */
    C0759a f3863b = new C0759a();

    /* renamed from: androidx.recyclerview.widget.u$a */
    /* loaded from: classes.dex */
    static class C0759a {

        /* renamed from: a */
        int f3864a = 0;

        /* renamed from: b */
        int f3865b;

        /* renamed from: c */
        int f3866c;

        /* renamed from: d */
        int f3867d;

        /* renamed from: e */
        int f3868e;

        C0759a() {
        }

        /* renamed from: a */
        void mo4581a(int i) {
            this.f3864a = i | this.f3864a;
        }

        /* renamed from: b */
        boolean mo4582b() {
            int i = this.f3864a;
            if ((i & 7) == 0 || (i & (mo4583c(this.f3867d, this.f3865b) << 0)) != 0) {
                int i2 = this.f3864a;
                if ((i2 & 112) != 0 && (i2 & (mo4583c(this.f3867d, this.f3866c) << 4)) == 0) {
                    return false;
                }
                int i3 = this.f3864a;
                if ((i3 & 1792) != 0 && (i3 & (mo4583c(this.f3868e, this.f3865b) << 8)) == 0) {
                    return false;
                }
                int i4 = this.f3864a;
                return (i4 & 28672) == 0 || (i4 & (mo4583c(this.f3868e, this.f3866c) << 12)) != 0;
            }
            return false;
        }

        /* renamed from: c */
        int mo4583c(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }

        /* renamed from: d */
        void mo4584d() {
            this.f3864a = 0;
        }

        /* renamed from: e */
        void mo4585e(int i, int i2, int i3, int i4) {
            this.f3865b = i;
            this.f3866c = i2;
            this.f3867d = i3;
            this.f3868e = i4;
        }
    }

    /* renamed from: androidx.recyclerview.widget.u$b */
    /* loaded from: classes.dex */
    interface AbstractC0760b {
        /* renamed from: a */
        View mo4019a(int i);

        /* renamed from: b */
        int mo4020b(View view);

        /* renamed from: c */
        int mo4021c();

        /* renamed from: d */
        int mo4022d();

        /* renamed from: e */
        int mo4023e(View view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0758u(AbstractC0760b abstractC0760b) {
        this.f3862a = abstractC0760b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public View mo4579a(int i, int i2, int i3, int i4) {
        int mo4021c = this.f3862a.mo4021c();
        int mo4022d = this.f3862a.mo4022d();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View mo4019a = this.f3862a.mo4019a(i);
            this.f3863b.mo4585e(mo4021c, mo4022d, this.f3862a.mo4020b(mo4019a), this.f3862a.mo4023e(mo4019a));
            if (i3 != 0) {
                this.f3863b.mo4584d();
                this.f3863b.mo4581a(i3);
                if (this.f3863b.mo4582b()) {
                    return mo4019a;
                }
            }
            if (i4 != 0) {
                this.f3863b.mo4584d();
                this.f3863b.mo4581a(i4);
                if (this.f3863b.mo4582b()) {
                    view = mo4019a;
                }
            }
            i += i5;
        }
        return view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean mo4580b(View view, int i) {
        this.f3863b.mo4585e(this.f3862a.mo4021c(), this.f3862a.mo4022d(), this.f3862a.mo4020b(view), this.f3862a.mo4023e(view));
        if (i != 0) {
            this.f3863b.mo4584d();
            this.f3863b.mo4581a(i);
            return this.f3863b.mo4582b();
        }
        return false;
    }
}
