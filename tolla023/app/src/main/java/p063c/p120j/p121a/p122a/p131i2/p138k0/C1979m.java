package p063c.p120j.p121a.p122a.p131i2.p138k0;

import java.util.ArrayList;
import java.util.List;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.p150n.C2193d;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p184b.p185a.C2671i;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.i2.k0.m */
/* loaded from: classes.dex */
public final class C1979m {

    /* renamed from: a */
    private static final C2671i f8489a = C2671i.m17384d(':');

    /* renamed from: b */
    private static final C2671i f8490b = C2671i.m17384d('*');

    /* renamed from: c */
    private final List<C1980a> f8491c = new ArrayList();

    /* renamed from: d */
    private int f8492d = 0;

    /* renamed from: e */
    private int f8493e;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.i2.k0.m$a */
    /* loaded from: classes.dex */
    public static final class C1980a {

        /* renamed from: a */
        public final int f8494a;

        /* renamed from: b */
        public final long f8495b;

        /* renamed from: c */
        public final int f8496c;

        public C1980a(int i, long j, int i2) {
            this.f8494a = i;
            this.f8495b = j;
            this.f8496c = i2;
        }
    }

    /* renamed from: a */
    private void m20218a(AbstractC1952k abstractC1952k, C2083x c2083x) {
        C2461b0 c2461b0 = new C2461b0(8);
        abstractC1952k.readFully(c2461b0.m18611d(), 0, 8);
        this.f8493e = c2461b0.m18598q() + 8;
        if (c2461b0.m18601n() != 1397048916) {
            c2083x.f9055a = 0L;
            return;
        }
        c2083x.f9055a = abstractC1952k.getPosition() - (this.f8493e - 12);
        this.f8492d = 2;
    }

    /* renamed from: b */
    private static int m20217b(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1711564334:
                if (str.equals("SlowMotion_Data")) {
                    c = 0;
                    break;
                }
                break;
            case -1332107749:
                if (str.equals("Super_SlowMotion_Edit_Data")) {
                    c = 1;
                    break;
                }
                break;
            case -1251387154:
                if (str.equals("Super_SlowMotion_Data")) {
                    c = 2;
                    break;
                }
                break;
            case -830665521:
                if (str.equals("Super_SlowMotion_Deflickering_On")) {
                    c = 3;
                    break;
                }
                break;
            case 1760745220:
                if (str.equals("Super_SlowMotion_BGM")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 2192;
            case 1:
                return 2819;
            case 2:
                return 2816;
            case 3:
                return 2820;
            case 4:
                return 2817;
            default:
                throw new C1876h1("Invalid SEF name");
        }
    }

    /* renamed from: d */
    private void m20215d(AbstractC1952k abstractC1952k, C2083x c2083x) {
        long j;
        long mo19906b = abstractC1952k.mo19906b();
        int i = (this.f8493e - 12) - 8;
        C2461b0 c2461b0 = new C2461b0(i);
        abstractC1952k.readFully(c2461b0.m18611d(), 0, i);
        for (int i2 = 0; i2 < i / 12; i2++) {
            c2461b0.m18615Q(2);
            short m18596s = c2461b0.m18596s();
            if (m18596s == 2192 || m18596s == 2816 || m18596s == 2817 || m18596s == 2819 || m18596s == 2820) {
                this.f8491c.add(new C1980a(m18596s, (mo19906b - this.f8493e) - c2461b0.m18598q(), c2461b0.m18598q()));
            } else {
                c2461b0.m18615Q(8);
            }
        }
        if (this.f8491c.isEmpty()) {
            j = 0;
        } else {
            this.f8492d = 3;
            j = this.f8491c.get(0).f8495b;
        }
        c2083x.f9055a = j;
    }

    /* renamed from: e */
    private void m20214e(AbstractC1952k abstractC1952k, List<C2134a.AbstractC2136b> list) {
        long position = abstractC1952k.getPosition();
        int mo19906b = (int) ((abstractC1952k.mo19906b() - abstractC1952k.getPosition()) - this.f8493e);
        C2461b0 c2461b0 = new C2461b0(mo19906b);
        abstractC1952k.readFully(c2461b0.m18611d(), 0, mo19906b);
        for (int i = 0; i < this.f8491c.size(); i++) {
            C1980a c1980a = this.f8491c.get(i);
            c2461b0.m18616P((int) (c1980a.f8495b - position));
            c2461b0.m18615Q(4);
            int m18598q = c2461b0.m18598q();
            int m20217b = m20217b(c2461b0.m18631A(m18598q));
            int i2 = c1980a.f8496c - (m18598q + 8);
            if (m20217b == 2192) {
                list.add(m20213f(c2461b0, i2));
            } else if (m20217b != 2816 && m20217b != 2817 && m20217b != 2819 && m20217b != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    /* renamed from: f */
    private static C2193d m20213f(C2461b0 c2461b0, int i) {
        ArrayList arrayList = new ArrayList();
        List<String> m17382f = f8490b.m17382f(c2461b0.m18631A(i));
        for (int i2 = 0; i2 < m17382f.size(); i2++) {
            List<String> m17382f2 = f8489a.m17382f(m17382f.get(i2));
            if (m17382f2.size() != 3) {
                throw new C1876h1();
            }
            try {
                arrayList.add(new C2193d.C2195b(Long.parseLong(m17382f2.get(0)), Long.parseLong(m17382f2.get(1)), 1 << (Integer.parseInt(m17382f2.get(2)) - 1)));
            } catch (NumberFormatException e) {
                throw new C1876h1(e);
            }
        }
        return new C2193d(arrayList);
    }

    /* renamed from: c */
    public int m20216c(AbstractC1952k abstractC1952k, C2083x c2083x, List<C2134a.AbstractC2136b> list) {
        int i = this.f8492d;
        long j = 0;
        if (i == 0) {
            long mo19906b = abstractC1952k.mo19906b();
            if (mo19906b != -1 && mo19906b >= 8) {
                j = mo19906b - 8;
            }
            c2083x.f9055a = j;
            this.f8492d = 1;
        } else if (i == 1) {
            m20218a(abstractC1952k, c2083x);
        } else if (i == 2) {
            m20215d(abstractC1952k, c2083x);
        } else if (i != 3) {
            throw new IllegalStateException();
        } else {
            m20214e(abstractC1952k, list);
            c2083x.f9055a = 0L;
        }
        return 1;
    }

    /* renamed from: g */
    public void m20212g() {
        this.f8491c.clear();
        this.f8492d = 0;
    }
}
