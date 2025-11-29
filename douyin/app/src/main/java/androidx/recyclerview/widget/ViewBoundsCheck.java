package androidx.recyclerview.widget;

import android.view.View;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
class ViewBoundsCheck {

    /* renamed from: c  reason: collision with root package name */
    static final int f1603c = 1;

    /* renamed from: d  reason: collision with root package name */
    static final int f1604d = 2;
    static final int e = 4;
    static final int f = 0;
    static final int g = 1;
    static final int h = 2;
    static final int i = 4;
    static final int j = 4;
    static final int k = 16;
    static final int l = 32;
    static final int m = 64;
    static final int n = 8;
    static final int o = 256;
    static final int p = 512;
    static final int q = 1024;
    static final int r = 12;
    static final int s = 4096;
    static final int t = 8192;
    static final int u = 16384;
    static final int v = 7;

    /* renamed from: a  reason: collision with root package name */
    final b f1605a;

    /* renamed from: b  reason: collision with root package name */
    a f1606b = new a();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ViewBounds {
    }

    /* loaded from: classes.dex */
    interface b {
        int a();

        int a(View view);

        View a(int i);

        int b();

        int b(View view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewBoundsCheck(b bVar) {
        this.f1605a = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View a(int i2, int i3, int i4, int i5) {
        int a2 = this.f1605a.a();
        int b2 = this.f1605a.b();
        int i6 = i3 > i2 ? 1 : -1;
        View view = null;
        while (i2 != i3) {
            View a3 = this.f1605a.a(i2);
            this.f1606b.a(a2, b2, this.f1605a.a(a3), this.f1605a.b(a3));
            if (i4 != 0) {
                this.f1606b.b();
                this.f1606b.a(i4);
                if (this.f1606b.a()) {
                    return a3;
                }
            }
            if (i5 != 0) {
                this.f1606b.b();
                this.f1606b.a(i5);
                if (this.f1606b.a()) {
                    view = a3;
                }
            }
            i2 += i6;
        }
        return view;
    }

    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        int f1607a = 0;

        /* renamed from: b  reason: collision with root package name */
        int f1608b;

        /* renamed from: c  reason: collision with root package name */
        int f1609c;

        /* renamed from: d  reason: collision with root package name */
        int f1610d;
        int e;

        a() {
        }

        int a(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }

        void a(int i, int i2, int i3, int i4) {
            this.f1608b = i;
            this.f1609c = i2;
            this.f1610d = i3;
            this.e = i4;
        }

        void b() {
            this.f1607a = 0;
        }

        void a(int i) {
            this.f1607a = i | this.f1607a;
        }

        boolean a() {
            int i = this.f1607a;
            if ((i & 7) != 0 && (i & (a(this.f1610d, this.f1608b) << 0)) == 0) {
                return false;
            }
            int i2 = this.f1607a;
            if ((i2 & 112) != 0 && (i2 & (a(this.f1610d, this.f1609c) << 4)) == 0) {
                return false;
            }
            int i3 = this.f1607a;
            if ((i3 & 1792) != 0 && (i3 & (a(this.e, this.f1608b) << 8)) == 0) {
                return false;
            }
            int i4 = this.f1607a;
            return (i4 & 28672) == 0 || (i4 & (a(this.e, this.f1609c) << 12)) != 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(View view, int i2) {
        this.f1606b.a(this.f1605a.a(), this.f1605a.b(), this.f1605a.a(view), this.f1605a.b(view));
        if (i2 == 0) {
            return false;
        }
        this.f1606b.b();
        this.f1606b.a(i2);
        return this.f1606b.a();
    }
}
