package p421f.p439y;

import java.io.Serializable;
import p421f.p431v.C7212b;
import p421f.p435x.p437c.C7256g;

/* renamed from: f.y.c */
/* loaded from: classes2.dex */
public abstract class AbstractC7276c {

    /* renamed from: b */
    public static final C7277a f29208b = new C7277a(null);

    /* renamed from: a */
    private static final AbstractC7276c f29207a = C7212b.f29176a.mo1890b();

    /* renamed from: f.y.c$a */
    /* loaded from: classes2.dex */
    public static final class C7277a extends AbstractC7276c implements Serializable {
        private C7277a() {
        }

        public /* synthetic */ C7277a(C7256g c7256g) {
            this();
        }

        @Override // p421f.p439y.AbstractC7276c
        /* renamed from: b */
        public int mo1830b(int i) {
            return AbstractC7276c.f29207a.mo1830b(i);
        }

        @Override // p421f.p439y.AbstractC7276c
        /* renamed from: c */
        public int mo1829c() {
            return AbstractC7276c.f29207a.mo1829c();
        }

        @Override // p421f.p439y.AbstractC7276c
        /* renamed from: d */
        public int mo1828d(int i) {
            return AbstractC7276c.f29207a.mo1828d(i);
        }

        @Override // p421f.p439y.AbstractC7276c
        /* renamed from: e */
        public int mo1822e(int i, int i2) {
            return AbstractC7276c.f29207a.mo1822e(i, i2);
        }
    }

    /* renamed from: b */
    public abstract int mo1830b(int i);

    /* renamed from: c */
    public abstract int mo1829c();

    /* renamed from: d */
    public abstract int mo1828d(int i);

    /* renamed from: e */
    public int mo1822e(int i, int i2) {
        int mo1829c;
        int i3;
        int i4;
        C7278d.m1826b(i, i2);
        int i5 = i2 - i;
        if (i5 > 0 || i5 == Integer.MIN_VALUE) {
            if (((-i5) & i5) == i5) {
                i4 = mo1830b(C7278d.m1825c(i5));
            } else {
                do {
                    mo1829c = mo1829c() >>> 1;
                    i3 = mo1829c % i5;
                } while ((mo1829c - i3) + (i5 - 1) < 0);
                i4 = i3;
            }
            return i + i4;
        }
        while (true) {
            int mo1829c2 = mo1829c();
            if (i <= mo1829c2 && i2 > mo1829c2) {
                return mo1829c2;
            }
        }
    }
}
