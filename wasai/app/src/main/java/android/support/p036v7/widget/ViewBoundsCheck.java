package android.support.p036v7.widget;

import android.view.View;

/* renamed from: android.support.v7.widget.bw */
/* loaded from: classes.dex */
class ViewBoundsCheck {

    /* renamed from: a */
    final AbstractC0773b f4178a;

    /* renamed from: b */
    C0772a f4179b = new C0772a();

    /* compiled from: ViewBoundsCheck.java */
    /* renamed from: android.support.v7.widget.bw$b */
    /* loaded from: classes.dex */
    interface AbstractC0773b {
        /* renamed from: a */
        int mo21922a();

        /* renamed from: a */
        int mo21920a(View view);

        /* renamed from: a */
        View mo21921a(int i);

        /* renamed from: b */
        int mo21919b();

        /* renamed from: b */
        int mo21918b(View view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewBoundsCheck(AbstractC0773b bVar) {
        this.f4178a = bVar;
    }

    /* compiled from: ViewBoundsCheck.java */
    /* renamed from: android.support.v7.widget.bw$a */
    /* loaded from: classes.dex */
    static class C0772a {

        /* renamed from: a */
        int f4180a = 0;

        /* renamed from: b */
        int f4181b;

        /* renamed from: c */
        int f4182c;

        /* renamed from: d */
        int f4183d;

        /* renamed from: e */
        int f4184e;

        /* renamed from: a */
        int m21925a(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }

        C0772a() {
        }

        /* renamed from: a */
        void m21924a(int i, int i2, int i3, int i4) {
            this.f4181b = i;
            this.f4182c = i2;
            this.f4183d = i3;
            this.f4184e = i4;
        }

        /* renamed from: a */
        void m21926a(int i) {
            this.f4180a = i | this.f4180a;
        }

        /* renamed from: a */
        void m21927a() {
            this.f4180a = 0;
        }

        /* renamed from: b */
        boolean m21923b() {
            int i = this.f4180a;
            if ((i & 7) != 0 && (i & (m21925a(this.f4183d, this.f4181b) << 0)) == 0) {
                return false;
            }
            int i2 = this.f4180a;
            if ((i2 & 112) != 0 && (i2 & (m21925a(this.f4183d, this.f4182c) << 4)) == 0) {
                return false;
            }
            int i3 = this.f4180a;
            if ((i3 & 1792) != 0 && (i3 & (m21925a(this.f4184e, this.f4181b) << 8)) == 0) {
                return false;
            }
            int i4 = this.f4180a;
            return (i4 & 28672) == 0 || (i4 & (m21925a(this.f4184e, this.f4182c) << 12)) != 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public View m21929a(int i, int i2, int i3, int i4) {
        int a = this.f4178a.mo21922a();
        int b = this.f4178a.mo21919b();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View a2 = this.f4178a.mo21921a(i);
            this.f4179b.m21924a(a, b, this.f4178a.mo21920a(a2), this.f4178a.mo21918b(a2));
            if (i3 != 0) {
                this.f4179b.m21927a();
                this.f4179b.m21926a(i3);
                if (this.f4179b.m21923b()) {
                    return a2;
                }
            }
            if (i4 != 0) {
                this.f4179b.m21927a();
                this.f4179b.m21926a(i4);
                if (this.f4179b.m21923b()) {
                    view = a2;
                }
            }
            i += i5;
        }
        return view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m21928a(View view, int i) {
        this.f4179b.m21924a(this.f4178a.mo21922a(), this.f4178a.mo21919b(), this.f4178a.mo21920a(view), this.f4178a.mo21918b(view));
        if (i == 0) {
            return false;
        }
        this.f4179b.m21927a();
        this.f4179b.m21926a(i);
        return this.f4179b.m21923b();
    }
}
