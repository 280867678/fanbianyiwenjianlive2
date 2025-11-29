package androidx.recyclerview.widget;

import android.view.View;

/* renamed from: androidx.recyclerview.widget.u */
/* loaded from: classes.dex */
class C0782u {

    /* renamed from: a */
    final AbstractC0784b f3913a;

    /* renamed from: b */
    C0783a f3914b = new C0783a();

    /* renamed from: androidx.recyclerview.widget.u$a */
    /* loaded from: classes.dex */
    static class C0783a {

        /* renamed from: a */
        int f3915a = 0;

        /* renamed from: b */
        int f3916b;

        /* renamed from: c */
        int f3917c;

        /* renamed from: d */
        int f3918d;

        /* renamed from: e */
        int f3919e;

        C0783a() {
        }

        /* renamed from: a */
        void m24083a(int i) {
            this.f3915a = i | this.f3915a;
        }

        /* renamed from: b */
        boolean m24082b() {
            int i = this.f3915a;
            if ((i & 7) == 0 || (i & (m24081c(this.f3918d, this.f3916b) << 0)) != 0) {
                int i2 = this.f3915a;
                if ((i2 & 112) != 0 && (i2 & (m24081c(this.f3918d, this.f3917c) << 4)) == 0) {
                    return false;
                }
                int i3 = this.f3915a;
                if ((i3 & 1792) != 0 && (i3 & (m24081c(this.f3919e, this.f3916b) << 8)) == 0) {
                    return false;
                }
                int i4 = this.f3915a;
                return (i4 & 28672) == 0 || (i4 & (m24081c(this.f3919e, this.f3917c) << 12)) != 0;
            }
            return false;
        }

        /* renamed from: c */
        int m24081c(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }

        /* renamed from: d */
        void m24080d() {
            this.f3915a = 0;
        }

        /* renamed from: e */
        void m24079e(int i, int i2, int i3, int i4) {
            this.f3916b = i;
            this.f3917c = i2;
            this.f3918d = i3;
            this.f3919e = i4;
        }
    }

    /* renamed from: androidx.recyclerview.widget.u$b */
    /* loaded from: classes.dex */
    interface AbstractC0784b {
        /* renamed from: a */
        View mo24078a(int i);

        /* renamed from: b */
        int mo24077b(View view);

        /* renamed from: c */
        int mo24076c();

        /* renamed from: d */
        int mo24075d();

        /* renamed from: e */
        int mo24074e(View view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0782u(AbstractC0784b abstractC0784b) {
        this.f3913a = abstractC0784b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public View m24085a(int i, int i2, int i3, int i4) {
        int mo24076c = this.f3913a.mo24076c();
        int mo24075d = this.f3913a.mo24075d();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View mo24078a = this.f3913a.mo24078a(i);
            this.f3914b.m24079e(mo24076c, mo24075d, this.f3913a.mo24077b(mo24078a), this.f3913a.mo24074e(mo24078a));
            if (i3 != 0) {
                this.f3914b.m24080d();
                this.f3914b.m24083a(i3);
                if (this.f3914b.m24082b()) {
                    return mo24078a;
                }
            }
            if (i4 != 0) {
                this.f3914b.m24080d();
                this.f3914b.m24083a(i4);
                if (this.f3914b.m24082b()) {
                    view = mo24078a;
                }
            }
            i += i5;
        }
        return view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m24084b(View view, int i) {
        this.f3914b.m24079e(this.f3913a.mo24076c(), this.f3913a.mo24075d(), this.f3913a.mo24077b(view), this.f3913a.mo24074e(view));
        if (i != 0) {
            this.f3914b.m24080d();
            this.f3914b.m24083a(i);
            return this.f3914b.m24082b();
        }
        return false;
    }
}
