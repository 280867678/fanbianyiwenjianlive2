package p423f.p441y;

import java.io.Serializable;
import p423f.p433v.C7185b;
import p423f.p437x.p439c.C7229g;

/* renamed from: f.y.c */
/* loaded from: classes2.dex */
public abstract class AbstractC7249c {

    /* renamed from: b */
    public static final C7250a f26359b = new C7250a(null);

    /* renamed from: a */
    private static final AbstractC7249c f26358a = C7185b.f26327a.mo25007b();

    /* renamed from: f.y.c$a */
    /* loaded from: classes2.dex */
    public static final class C7250a extends AbstractC7249c implements Serializable {
        private C7250a() {
        }

        public /* synthetic */ C7250a(C7229g c7229g) {
            this();
        }

        @Override // p423f.p441y.AbstractC7249c
        /* renamed from: b */
        public int mo25039b(int i) {
            return AbstractC7249c.f26358a.mo25039b(i);
        }

        @Override // p423f.p441y.AbstractC7249c
        /* renamed from: c */
        public int mo25040c() {
            return AbstractC7249c.f26358a.mo25040c();
        }

        @Override // p423f.p441y.AbstractC7249c
        /* renamed from: d */
        public int mo25041d(int i) {
            return AbstractC7249c.f26358a.mo25041d(i);
        }

        @Override // p423f.p441y.AbstractC7249c
        /* renamed from: e */
        public int mo25045e(int i, int i2) {
            return AbstractC7249c.f26358a.mo25045e(i, i2);
        }
    }

    /* renamed from: b */
    public abstract int mo25039b(int i);

    /* renamed from: c */
    public abstract int mo25040c();

    /* renamed from: d */
    public abstract int mo25041d(int i);

    /* renamed from: e */
    public int mo25045e(int i, int i2) {
        int mo25040c;
        int i3;
        int i4;
        C7251d.m30664b(i, i2);
        int i5 = i2 - i;
        if (i5 > 0 || i5 == Integer.MIN_VALUE) {
            if (((-i5) & i5) == i5) {
                i4 = mo25039b(C7251d.m30665c(i5));
            } else {
                do {
                    mo25040c = mo25040c() >>> 1;
                    i3 = mo25040c % i5;
                } while ((mo25040c - i3) + (i5 - 1) < 0);
                i4 = i3;
            }
            return i + i4;
        }
        while (true) {
            int mo25040c2 = mo25040c();
            if (i <= mo25040c2 && i2 > mo25040c2) {
                return mo25040c2;
            }
        }
    }
}
