package p063c.p120j.p121a.p122a.p131i2.p138k0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;

/* renamed from: c.j.a.a.i2.k0.e */
/* loaded from: classes.dex */
abstract class AbstractC1957e {

    /* renamed from: a */
    public final int f8365a;

    /* renamed from: c.j.a.a.i2.k0.e$a */
    /* loaded from: classes.dex */
    static final class C1958a extends AbstractC1957e {

        /* renamed from: b */
        public final long f8366b;

        /* renamed from: c */
        public final List<C1959b> f8367c = new ArrayList();

        /* renamed from: d */
        public final List<C1958a> f8368d = new ArrayList();

        public C1958a(int i, long j) {
            super(i);
            this.f8366b = j;
        }

        /* renamed from: d */
        public void m20353d(C1958a c1958a) {
            this.f8368d.add(c1958a);
        }

        /* renamed from: e */
        public void m20352e(C1959b c1959b) {
            this.f8367c.add(c1959b);
        }

        /* renamed from: f */
        public C1958a m20351f(int i) {
            int size = this.f8368d.size();
            for (int i2 = 0; i2 < size; i2++) {
                C1958a c1958a = this.f8368d.get(i2);
                if (c1958a.f8365a == i) {
                    return c1958a;
                }
            }
            return null;
        }

        /* renamed from: g */
        public C1959b m20350g(int i) {
            int size = this.f8367c.size();
            for (int i2 = 0; i2 < size; i2++) {
                C1959b c1959b = this.f8367c.get(i2);
                if (c1959b.f8365a == i) {
                    return c1959b;
                }
            }
            return null;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p138k0.AbstractC1957e
        public String toString() {
            String m20356a = AbstractC1957e.m20356a(this.f8365a);
            String arrays = Arrays.toString(this.f8367c.toArray());
            String arrays2 = Arrays.toString(this.f8368d.toArray());
            StringBuilder sb = new StringBuilder(String.valueOf(m20356a).length() + 22 + String.valueOf(arrays).length() + String.valueOf(arrays2).length());
            sb.append(m20356a);
            sb.append(" leaves: ");
            sb.append(arrays);
            sb.append(" containers: ");
            sb.append(arrays2);
            return sb.toString();
        }
    }

    /* renamed from: c.j.a.a.i2.k0.e$b */
    /* loaded from: classes.dex */
    static final class C1959b extends AbstractC1957e {

        /* renamed from: b */
        public final C2461b0 f8369b;

        public C1959b(int i, C2461b0 c2461b0) {
            super(i);
            this.f8369b = c2461b0;
        }
    }

    public AbstractC1957e(int i) {
        this.f8365a = i;
    }

    /* renamed from: a */
    public static String m20356a(int i) {
        StringBuilder sb = new StringBuilder(4);
        sb.append((char) ((i >> 24) & 255));
        sb.append((char) ((i >> 16) & 255));
        sb.append((char) ((i >> 8) & 255));
        sb.append((char) (i & 255));
        return sb.toString();
    }

    /* renamed from: b */
    public static int m20355b(int i) {
        return i & 16777215;
    }

    /* renamed from: c */
    public static int m20354c(int i) {
        return (i >> 24) & 255;
    }

    public String toString() {
        return m20356a(this.f8365a);
    }
}
