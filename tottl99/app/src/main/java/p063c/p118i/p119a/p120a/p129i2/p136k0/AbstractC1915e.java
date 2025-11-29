package p063c.p118i.p119a.p120a.p129i2.p136k0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;

/* renamed from: c.i.a.a.i2.k0.e */
/* loaded from: classes.dex */
abstract class AbstractC1915e {

    /* renamed from: a */
    public final int f8331a;

    /* renamed from: c.i.a.a.i2.k0.e$a */
    /* loaded from: classes.dex */
    static final class C1916a extends AbstractC1915e {

        /* renamed from: b */
        public final long f8332b;

        /* renamed from: c */
        public final List<C1917b> f8333c = new ArrayList();

        /* renamed from: d */
        public final List<C1916a> f8334d = new ArrayList();

        public C1916a(int i, long j) {
            super(i);
            this.f8332b = j;
        }

        /* renamed from: d */
        public void mo7707d(C1916a c1916a) {
            this.f8334d.add(c1916a);
        }

        /* renamed from: e */
        public void mo7708e(C1917b c1917b) {
            this.f8333c.add(c1917b);
        }

        /* renamed from: f */
        public C1916a mo7709f(int i) {
            int size = this.f8334d.size();
            for (int i2 = 0; i2 < size; i2++) {
                C1916a c1916a = this.f8334d.get(i2);
                if (c1916a.f8331a == i) {
                    return c1916a;
                }
            }
            return null;
        }

        /* renamed from: g */
        public C1917b mo7710g(int i) {
            int size = this.f8333c.size();
            for (int i2 = 0; i2 < size; i2++) {
                C1917b c1917b = this.f8333c.get(i2);
                if (c1917b.f8331a == i) {
                    return c1917b;
                }
            }
            return null;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p136k0.AbstractC1915e
        public String toString() {
            String m9211a = AbstractC1915e.m9211a(this.f8331a);
            String arrays = Arrays.toString(this.f8333c.toArray());
            String arrays2 = Arrays.toString(this.f8334d.toArray());
            StringBuilder sb = new StringBuilder(String.valueOf(m9211a).length() + 22 + String.valueOf(arrays).length() + String.valueOf(arrays2).length());
            sb.append(m9211a);
            sb.append(" leaves: ");
            sb.append(arrays);
            sb.append(" containers: ");
            sb.append(arrays2);
            return sb.toString();
        }
    }

    /* renamed from: c.i.a.a.i2.k0.e$b */
    /* loaded from: classes.dex */
    static final class C1917b extends AbstractC1915e {

        /* renamed from: b */
        public final C2419b0 f8335b;

        public C1917b(int i, C2419b0 c2419b0) {
            super(i);
            this.f8335b = c2419b0;
        }
    }

    public AbstractC1915e(int i) {
        this.f8331a = i;
    }

    /* renamed from: a */
    public static String m9211a(int i) {
        StringBuilder sb = new StringBuilder(4);
        sb.append((char) ((i >> 24) & 255));
        sb.append((char) ((i >> 16) & 255));
        sb.append((char) ((i >> 8) & 255));
        sb.append((char) (i & 255));
        return sb.toString();
    }

    /* renamed from: b */
    public static int m9212b(int i) {
        return i & 16777215;
    }

    /* renamed from: c */
    public static int m9213c(int i) {
        return (i >> 24) & 255;
    }

    public String toString() {
        return m9211a(this.f8331a);
    }
}
