package androidx.recyclerview.widget;

import android.view.View;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
class ViewBoundsCheck {

    /* renamed from: a */
    static final int f6322a = 1;

    /* renamed from: b */
    static final int f6323b = 2;

    /* renamed from: c */
    static final int f6324c = 4;

    /* renamed from: d */
    static final int f6325d = 0;

    /* renamed from: e */
    static final int f6326e = 1;

    /* renamed from: f */
    static final int f6327f = 2;

    /* renamed from: g */
    static final int f6328g = 4;

    /* renamed from: h */
    static final int f6329h = 4;

    /* renamed from: i */
    static final int f6330i = 16;

    /* renamed from: j */
    static final int f6331j = 32;

    /* renamed from: k */
    static final int f6332k = 64;

    /* renamed from: l */
    static final int f6333l = 8;

    /* renamed from: m */
    static final int f6334m = 256;

    /* renamed from: n */
    static final int f6335n = 512;

    /* renamed from: o */
    static final int f6336o = 1024;

    /* renamed from: p */
    static final int f6337p = 12;

    /* renamed from: q */
    static final int f6338q = 4096;

    /* renamed from: r */
    static final int f6339r = 8192;

    /* renamed from: s */
    static final int f6340s = 16384;

    /* renamed from: t */
    static final int f6341t = 7;

    /* renamed from: u */
    final AbstractC0839b f6342u;

    /* renamed from: v */
    C0838a f6343v = new C0838a();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ViewBounds {
    }

    /* renamed from: androidx.recyclerview.widget.ViewBoundsCheck$b */
    /* loaded from: classes.dex */
    interface AbstractC0839b {
        /* renamed from: a */
        int mo32412a();

        /* renamed from: a */
        int mo32410a(View view);

        /* renamed from: a */
        View mo32411a(int i);

        /* renamed from: b */
        int mo32408b(View view);

        /* renamed from: b */
        View mo32409b();

        /* renamed from: c */
        int mo32407c();

        /* renamed from: d */
        int mo32406d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewBoundsCheck(AbstractC0839b bVar) {
        this.f6342u = bVar;
    }

    /* renamed from: androidx.recyclerview.widget.ViewBoundsCheck$a */
    /* loaded from: classes.dex */
    static class C0838a {

        /* renamed from: a */
        int f6344a = 0;

        /* renamed from: b */
        int f6345b;

        /* renamed from: c */
        int f6346c;

        /* renamed from: d */
        int f6347d;

        /* renamed from: e */
        int f6348e;

        /* renamed from: b */
        int m32413b(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }

        C0838a() {
        }

        /* renamed from: a */
        void m32415a(int i, int i2, int i3, int i4) {
            this.f6345b = i;
            this.f6346c = i2;
            this.f6347d = i3;
            this.f6348e = i4;
        }

        /* renamed from: a */
        void m32416a(int i, int i2) {
            this.f6344a = (i & i2) | (this.f6344a & (~i2));
        }

        /* renamed from: a */
        void m32417a(int i) {
            this.f6344a = i | this.f6344a;
        }

        /* renamed from: a */
        void m32418a() {
            this.f6344a = 0;
        }

        /* renamed from: b */
        boolean m32414b() {
            int i = this.f6344a;
            if ((i & 7) != 0 && (i & (m32413b(this.f6347d, this.f6345b) << 0)) == 0) {
                return false;
            }
            int i2 = this.f6344a;
            if ((i2 & 112) != 0 && (i2 & (m32413b(this.f6347d, this.f6346c) << 4)) == 0) {
                return false;
            }
            int i3 = this.f6344a;
            if ((i3 & 1792) != 0 && (i3 & (m32413b(this.f6348e, this.f6345b) << 8)) == 0) {
                return false;
            }
            int i4 = this.f6344a;
            return (i4 & 28672) == 0 || (i4 & (m32413b(this.f6348e, this.f6346c) << 12)) != 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public View m32420a(int i, int i2, int i3, int i4) {
        int c = this.f6342u.mo32407c();
        int d = this.f6342u.mo32406d();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View a = this.f6342u.mo32411a(i);
            this.f6343v.m32415a(c, d, this.f6342u.mo32410a(a), this.f6342u.mo32408b(a));
            if (i3 != 0) {
                this.f6343v.m32418a();
                this.f6343v.m32417a(i3);
                if (this.f6343v.m32414b()) {
                    return a;
                }
            }
            if (i4 != 0) {
                this.f6343v.m32418a();
                this.f6343v.m32417a(i4);
                if (this.f6343v.m32414b()) {
                    view = a;
                }
            }
            i += i5;
        }
        return view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m32419a(View view, int i) {
        this.f6343v.m32415a(this.f6342u.mo32407c(), this.f6342u.mo32406d(), this.f6342u.mo32410a(view), this.f6342u.mo32408b(view));
        if (i == 0) {
            return false;
        }
        this.f6343v.m32418a();
        this.f6343v.m32417a(i);
        return this.f6343v.m32414b();
    }
}
