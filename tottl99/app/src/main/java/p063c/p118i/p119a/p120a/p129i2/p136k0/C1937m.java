package p063c.p118i.p119a.p120a.p129i2.p136k0;

import java.util.ArrayList;
import java.util.List;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.p148n.C2151d;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p182b.p183a.C2629i;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.k0.m */
/* loaded from: classes.dex */
public final class C1937m {

    /* renamed from: a */
    private static final C2629i f8455a = C2629i.m13071d(':');

    /* renamed from: b */
    private static final C2629i f8456b = C2629i.m13071d('*');

    /* renamed from: c */
    private final List<C1938a> f8457c = new ArrayList();

    /* renamed from: d */
    private int f8458d = 0;

    /* renamed from: e */
    private int f8459e;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.k0.m$a */
    /* loaded from: classes.dex */
    public static final class C1938a {

        /* renamed from: a */
        public final int f8460a;

        /* renamed from: b */
        public final long f8461b;

        /* renamed from: c */
        public final int f8462c;

        public C1938a(int i, long j, int i2) {
            this.f8460a = i;
            this.f8461b = j;
            this.f8462c = i2;
        }
    }

    /* renamed from: a */
    private void m9366a(AbstractC1910k abstractC1910k, C2041x c2041x) {
        C2419b0 c2419b0 = new C2419b0(8);
        abstractC1910k.readFully(c2419b0.mo8870d(), 0, 8);
        this.f8459e = c2419b0.mo8883q() + 8;
        if (c2419b0.mo8880n() != 1397048916) {
            c2041x.f9021a = 0L;
            return;
        }
        c2041x.f9021a = abstractC1910k.getPosition() - (this.f8459e - 12);
        this.f8458d = 2;
    }

    /* renamed from: b */
    private static int m9367b(String str) {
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
                throw new C1834h1("Invalid SEF name");
        }
    }

    /* renamed from: d */
    private void m9368d(AbstractC1910k abstractC1910k, C2041x c2041x) {
        long j;
        long mo7642b = abstractC1910k.mo7642b();
        int i = (this.f8459e - 12) - 8;
        C2419b0 c2419b0 = new C2419b0(i);
        abstractC1910k.readFully(c2419b0.mo8870d(), 0, i);
        for (int i2 = 0; i2 < i / 12; i2++) {
            c2419b0.mo8866Q(2);
            short mo8885s = c2419b0.mo8885s();
            if (mo8885s == 2192 || mo8885s == 2816 || mo8885s == 2817 || mo8885s == 2819 || mo8885s == 2820) {
                this.f8457c.add(new C1938a(mo8885s, (mo7642b - this.f8459e) - c2419b0.mo8883q(), c2419b0.mo8883q()));
            } else {
                c2419b0.mo8866Q(8);
            }
        }
        if (this.f8457c.isEmpty()) {
            j = 0;
        } else {
            this.f8458d = 3;
            j = this.f8457c.get(0).f8461b;
        }
        c2041x.f9021a = j;
    }

    /* renamed from: e */
    private void m9369e(AbstractC1910k abstractC1910k, List<C2092a.AbstractC2094b> list) {
        long position = abstractC1910k.getPosition();
        int mo7642b = (int) ((abstractC1910k.mo7642b() - abstractC1910k.getPosition()) - this.f8459e);
        C2419b0 c2419b0 = new C2419b0(mo7642b);
        abstractC1910k.readFully(c2419b0.mo8870d(), 0, mo7642b);
        for (int i = 0; i < this.f8457c.size(); i++) {
            C1938a c1938a = this.f8457c.get(i);
            c2419b0.mo8865P((int) (c1938a.f8461b - position));
            c2419b0.mo8866Q(4);
            int mo8883q = c2419b0.mo8883q();
            int m9367b = m9367b(c2419b0.mo8850A(mo8883q));
            int i2 = c1938a.f8462c - (mo8883q + 8);
            if (m9367b == 2192) {
                list.add(m9370f(c2419b0, i2));
            } else if (m9367b != 2816 && m9367b != 2817 && m9367b != 2819 && m9367b != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    /* renamed from: f */
    private static C2151d m9370f(C2419b0 c2419b0, int i) {
        ArrayList arrayList = new ArrayList();
        List<String> mo9419f = f8456b.mo9419f(c2419b0.mo8850A(i));
        for (int i2 = 0; i2 < mo9419f.size(); i2++) {
            List<String> mo9419f2 = f8455a.mo9419f(mo9419f.get(i2));
            if (mo9419f2.size() != 3) {
                throw new C1834h1();
            }
            try {
                arrayList.add(new C2151d.C2153b(Long.parseLong(mo9419f2.get(0)), Long.parseLong(mo9419f2.get(1)), 1 << (Integer.parseInt(mo9419f2.get(2)) - 1)));
            } catch (NumberFormatException e) {
                throw new C1834h1(e);
            }
        }
        return new C2151d(arrayList);
    }

    /* renamed from: c */
    public int mo7728c(AbstractC1910k abstractC1910k, C2041x c2041x, List<C2092a.AbstractC2094b> list) {
        int i = this.f8458d;
        long j = 0;
        if (i == 0) {
            long mo7642b = abstractC1910k.mo7642b();
            if (mo7642b != -1 && mo7642b >= 8) {
                j = mo7642b - 8;
            }
            c2041x.f9021a = j;
            this.f8458d = 1;
        } else if (i == 1) {
            m9366a(abstractC1910k, c2041x);
        } else if (i == 2) {
            m9368d(abstractC1910k, c2041x);
        } else if (i != 3) {
            throw new IllegalStateException();
        } else {
            m9369e(abstractC1910k, list);
            c2041x.f9021a = 0L;
        }
        return 1;
    }

    /* renamed from: g */
    public void mo7729g() {
        this.f8457c.clear();
        this.f8458d = 0;
    }
}
