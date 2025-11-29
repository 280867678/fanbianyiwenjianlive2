package p426f.p444y;

import java.io.Serializable;
import p426f.p436v.C7554b;
import p426f.p440x.p442c.C7598g;

/* renamed from: f.y.c */
/* loaded from: classes2.dex */
public abstract class AbstractC7619c {

    /* renamed from: b */
    public static final C7620a f29967b = new C7620a(null);

    /* renamed from: a */
    private static final AbstractC7619c f29966a = C7554b.f29934a.mo2007b();

    /* renamed from: f.y.c$a */
    /* loaded from: classes2.dex */
    public static final class C7620a extends AbstractC7619c implements Serializable {
        private C7620a() {
        }

        public /* synthetic */ C7620a(C7598g c7598g) {
            this();
        }

        @Override // p426f.p444y.AbstractC7619c
        /* renamed from: b */
        public int mo1947b(int i) {
            return AbstractC7619c.f29966a.mo1947b(i);
        }

        @Override // p426f.p444y.AbstractC7619c
        /* renamed from: c */
        public int mo1946c() {
            return AbstractC7619c.f29966a.mo1946c();
        }

        @Override // p426f.p444y.AbstractC7619c
        /* renamed from: d */
        public int mo1945d(int i) {
            return AbstractC7619c.f29966a.mo1945d(i);
        }

        @Override // p426f.p444y.AbstractC7619c
        /* renamed from: e */
        public int mo1939e(int i, int i2) {
            return AbstractC7619c.f29966a.mo1939e(i, i2);
        }
    }

    /* renamed from: b */
    public abstract int mo1947b(int i);

    /* renamed from: c */
    public abstract int mo1946c();

    /* renamed from: d */
    public abstract int mo1945d(int i);

    /* renamed from: e */
    public int mo1939e(int i, int i2) {
        int mo1946c;
        int i3;
        int i4;
        C7621d.m1943b(i, i2);
        int i5 = i2 - i;
        if (i5 > 0 || i5 == Integer.MIN_VALUE) {
            if (((-i5) & i5) == i5) {
                i4 = mo1947b(C7621d.m1942c(i5));
            } else {
                do {
                    mo1946c = mo1946c() >>> 1;
                    i3 = mo1946c % i5;
                } while ((mo1946c - i3) + (i5 - 1) < 0);
                i4 = i3;
            }
            return i + i4;
        }
        while (true) {
            int mo1946c2 = mo1946c();
            if (i <= mo1946c2 && i2 > mo1946c2) {
                return mo1946c2;
            }
        }
    }
}
