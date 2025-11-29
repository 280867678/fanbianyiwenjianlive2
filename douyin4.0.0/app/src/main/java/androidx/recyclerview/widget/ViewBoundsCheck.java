package androidx.recyclerview.widget;

import android.view.View;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
class ViewBoundsCheck {

    /* renamed from: a */
    static final int f7588a = 1;

    /* renamed from: b */
    static final int f7589b = 2;

    /* renamed from: c */
    static final int f7590c = 4;

    /* renamed from: d */
    static final int f7591d = 0;

    /* renamed from: e */
    static final int f7592e = 1;

    /* renamed from: f */
    static final int f7593f = 2;

    /* renamed from: g */
    static final int f7594g = 4;

    /* renamed from: h */
    static final int f7595h = 4;

    /* renamed from: i */
    static final int f7596i = 16;

    /* renamed from: j */
    static final int f7597j = 32;

    /* renamed from: k */
    static final int f7598k = 64;

    /* renamed from: l */
    static final int f7599l = 8;

    /* renamed from: m */
    static final int f7600m = 256;

    /* renamed from: n */
    static final int f7601n = 512;

    /* renamed from: o */
    static final int f7602o = 1024;

    /* renamed from: p */
    static final int f7603p = 12;

    /* renamed from: q */
    static final int f7604q = 4096;

    /* renamed from: r */
    static final int f7605r = 8192;

    /* renamed from: s */
    static final int f7606s = 16384;

    /* renamed from: t */
    static final int f7607t = 7;

    /* renamed from: u */
    final AbstractC0966b f7608u;

    /* renamed from: v */
    C0965a f7609v = new C0965a();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ViewBounds {
    }

    /* renamed from: androidx.recyclerview.widget.ViewBoundsCheck$b */
    /* loaded from: classes.dex */
    interface AbstractC0966b {
        /* renamed from: a */
        int mo36487a();

        /* renamed from: a */
        int mo36485a(View view);

        /* renamed from: a */
        View mo36486a(int i);

        /* renamed from: b */
        int mo36484b();

        /* renamed from: b */
        int mo36483b(View view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewBoundsCheck(AbstractC0966b bVar) {
        this.f7608u = bVar;
    }

    /* renamed from: androidx.recyclerview.widget.ViewBoundsCheck$a */
    /* loaded from: classes.dex */
    static class C0965a {

        /* renamed from: a */
        int f7610a = 0;

        /* renamed from: b */
        int f7611b;

        /* renamed from: c */
        int f7612c;

        /* renamed from: d */
        int f7613d;

        /* renamed from: e */
        int f7614e;

        /* renamed from: a */
        int m36490a(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }

        C0965a() {
        }

        /* renamed from: a */
        void m36489a(int i, int i2, int i3, int i4) {
            this.f7611b = i;
            this.f7612c = i2;
            this.f7613d = i3;
            this.f7614e = i4;
        }

        /* renamed from: a */
        void m36491a(int i) {
            this.f7610a = i | this.f7610a;
        }

        /* renamed from: a */
        void m36492a() {
            this.f7610a = 0;
        }

        /* renamed from: b */
        boolean m36488b() {
            int i = this.f7610a;
            if ((i & 7) != 0 && (i & (m36490a(this.f7613d, this.f7611b) << 0)) == 0) {
                return false;
            }
            int i2 = this.f7610a;
            if ((i2 & 112) != 0 && (i2 & (m36490a(this.f7613d, this.f7612c) << 4)) == 0) {
                return false;
            }
            int i3 = this.f7610a;
            if ((i3 & 1792) != 0 && (i3 & (m36490a(this.f7614e, this.f7611b) << 8)) == 0) {
                return false;
            }
            int i4 = this.f7610a;
            return (i4 & 28672) == 0 || (i4 & (m36490a(this.f7614e, this.f7612c) << 12)) != 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public View m36494a(int i, int i2, int i3, int i4) {
        int a = this.f7608u.mo36487a();
        int b = this.f7608u.mo36484b();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View a2 = this.f7608u.mo36486a(i);
            this.f7609v.m36489a(a, b, this.f7608u.mo36485a(a2), this.f7608u.mo36483b(a2));
            if (i3 != 0) {
                this.f7609v.m36492a();
                this.f7609v.m36491a(i3);
                if (this.f7609v.m36488b()) {
                    return a2;
                }
            }
            if (i4 != 0) {
                this.f7609v.m36492a();
                this.f7609v.m36491a(i4);
                if (this.f7609v.m36488b()) {
                    view = a2;
                }
            }
            i += i5;
        }
        return view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m36493a(View view, int i) {
        this.f7609v.m36489a(this.f7608u.mo36487a(), this.f7608u.mo36484b(), this.f7608u.mo36485a(view), this.f7608u.mo36483b(view));
        if (i == 0) {
            return false;
        }
        this.f7609v.m36492a();
        this.f7609v.m36491a(i);
        return this.f7609v.m36488b();
    }
}
