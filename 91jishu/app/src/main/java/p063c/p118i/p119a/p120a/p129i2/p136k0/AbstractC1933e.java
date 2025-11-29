package p063c.p118i.p119a.p120a.p129i2.p136k0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;

/* renamed from: c.i.a.a.i2.k0.e */
/* loaded from: classes.dex */
abstract class AbstractC1933e {

    /* renamed from: a */
    public final int f8337a;

    /* renamed from: c.i.a.a.i2.k0.e$a */
    /* loaded from: classes.dex */
    static final class C1934a extends AbstractC1933e {

        /* renamed from: b */
        public final long f8338b;

        /* renamed from: c */
        public final List<C1935b> f8339c = new ArrayList();

        /* renamed from: d */
        public final List<C1934a> f8340d = new ArrayList();

        public C1934a(int i, long j) {
            super(i);
            this.f8338b = j;
        }

        /* renamed from: d */
        public void m19346d(C1934a c1934a) {
            this.f8340d.add(c1934a);
        }

        /* renamed from: e */
        public void m19345e(C1935b c1935b) {
            this.f8339c.add(c1935b);
        }

        /* renamed from: f */
        public C1934a m19344f(int i) {
            int size = this.f8340d.size();
            for (int i2 = 0; i2 < size; i2++) {
                C1934a c1934a = this.f8340d.get(i2);
                if (c1934a.f8337a == i) {
                    return c1934a;
                }
            }
            return null;
        }

        /* renamed from: g */
        public C1935b m19343g(int i) {
            int size = this.f8339c.size();
            for (int i2 = 0; i2 < size; i2++) {
                C1935b c1935b = this.f8339c.get(i2);
                if (c1935b.f8337a == i) {
                    return c1935b;
                }
            }
            return null;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p136k0.AbstractC1933e
        public String toString() {
            String m19349a = AbstractC1933e.m19349a(this.f8337a);
            String arrays = Arrays.toString(this.f8339c.toArray());
            String arrays2 = Arrays.toString(this.f8340d.toArray());
            StringBuilder sb = new StringBuilder(String.valueOf(m19349a).length() + 22 + String.valueOf(arrays).length() + String.valueOf(arrays2).length());
            sb.append(m19349a);
            sb.append(" leaves: ");
            sb.append(arrays);
            sb.append(" containers: ");
            sb.append(arrays2);
            return sb.toString();
        }
    }

    /* renamed from: c.i.a.a.i2.k0.e$b */
    /* loaded from: classes.dex */
    static final class C1935b extends AbstractC1933e {

        /* renamed from: b */
        public final C2437b0 f8341b;

        public C1935b(int i, C2437b0 c2437b0) {
            super(i);
            this.f8341b = c2437b0;
        }
    }

    public AbstractC1933e(int i) {
        this.f8337a = i;
    }

    /* renamed from: a */
    public static String m19349a(int i) {
        StringBuilder sb = new StringBuilder(4);
        sb.append((char) ((i >> 24) & 255));
        sb.append((char) ((i >> 16) & 255));
        sb.append((char) ((i >> 8) & 255));
        sb.append((char) (i & 255));
        return sb.toString();
    }

    /* renamed from: b */
    public static int m19348b(int i) {
        return i & 16777215;
    }

    /* renamed from: c */
    public static int m19347c(int i) {
        return (i >> 24) & 255;
    }

    public String toString() {
        return m19349a(this.f8337a);
    }
}
