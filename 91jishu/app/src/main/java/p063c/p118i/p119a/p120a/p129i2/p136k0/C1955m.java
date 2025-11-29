package p063c.p118i.p119a.p120a.p129i2.p136k0;

import java.util.ArrayList;
import java.util.List;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.p148n.C2169d;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p182b.p183a.C2647i;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.k0.m */
/* loaded from: classes.dex */
public final class C1955m {

    /* renamed from: a */
    private static final C2647i f8461a = C2647i.m16377d(':');

    /* renamed from: b */
    private static final C2647i f8462b = C2647i.m16377d('*');

    /* renamed from: c */
    private final List<C1956a> f8463c = new ArrayList();

    /* renamed from: d */
    private int f8464d = 0;

    /* renamed from: e */
    private int f8465e;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.k0.m$a */
    /* loaded from: classes.dex */
    public static final class C1956a {

        /* renamed from: a */
        public final int f8466a;

        /* renamed from: b */
        public final long f8467b;

        /* renamed from: c */
        public final int f8468c;

        public C1956a(int i, long j, int i2) {
            this.f8466a = i;
            this.f8467b = j;
            this.f8468c = i2;
        }
    }

    /* renamed from: a */
    private void m19211a(AbstractC1928k abstractC1928k, C2059x c2059x) {
        C2437b0 c2437b0 = new C2437b0(8);
        abstractC1928k.readFully(c2437b0.m17604d(), 0, 8);
        this.f8465e = c2437b0.m17591q() + 8;
        if (c2437b0.m17594n() != 1397048916) {
            c2059x.f9027a = 0L;
            return;
        }
        c2059x.f9027a = abstractC1928k.getPosition() - (this.f8465e - 12);
        this.f8464d = 2;
    }

    /* renamed from: b */
    private static int m19210b(String str) {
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
                throw new C1852h1("Invalid SEF name");
        }
    }

    /* renamed from: d */
    private void m19208d(AbstractC1928k abstractC1928k, C2059x c2059x) {
        long j;
        long mo18899b = abstractC1928k.mo18899b();
        int i = (this.f8465e - 12) - 8;
        C2437b0 c2437b0 = new C2437b0(i);
        abstractC1928k.readFully(c2437b0.m17604d(), 0, i);
        for (int i2 = 0; i2 < i / 12; i2++) {
            c2437b0.m17608Q(2);
            short m17589s = c2437b0.m17589s();
            if (m17589s == 2192 || m17589s == 2816 || m17589s == 2817 || m17589s == 2819 || m17589s == 2820) {
                this.f8463c.add(new C1956a(m17589s, (mo18899b - this.f8465e) - c2437b0.m17591q(), c2437b0.m17591q()));
            } else {
                c2437b0.m17608Q(8);
            }
        }
        if (this.f8463c.isEmpty()) {
            j = 0;
        } else {
            this.f8464d = 3;
            j = this.f8463c.get(0).f8467b;
        }
        c2059x.f9027a = j;
    }

    /* renamed from: e */
    private void m19207e(AbstractC1928k abstractC1928k, List<C2110a.AbstractC2112b> list) {
        long position = abstractC1928k.getPosition();
        int mo18899b = (int) ((abstractC1928k.mo18899b() - abstractC1928k.getPosition()) - this.f8465e);
        C2437b0 c2437b0 = new C2437b0(mo18899b);
        abstractC1928k.readFully(c2437b0.m17604d(), 0, mo18899b);
        for (int i = 0; i < this.f8463c.size(); i++) {
            C1956a c1956a = this.f8463c.get(i);
            c2437b0.m17609P((int) (c1956a.f8467b - position));
            c2437b0.m17608Q(4);
            int m17591q = c2437b0.m17591q();
            int m19210b = m19210b(c2437b0.m17624A(m17591q));
            int i2 = c1956a.f8468c - (m17591q + 8);
            if (m19210b == 2192) {
                list.add(m19206f(c2437b0, i2));
            } else if (m19210b != 2816 && m19210b != 2817 && m19210b != 2819 && m19210b != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    /* renamed from: f */
    private static C2169d m19206f(C2437b0 c2437b0, int i) {
        ArrayList arrayList = new ArrayList();
        List<String> m16375f = f8462b.m16375f(c2437b0.m17624A(i));
        for (int i2 = 0; i2 < m16375f.size(); i2++) {
            List<String> m16375f2 = f8461a.m16375f(m16375f.get(i2));
            if (m16375f2.size() != 3) {
                throw new C1852h1();
            }
            try {
                arrayList.add(new C2169d.C2171b(Long.parseLong(m16375f2.get(0)), Long.parseLong(m16375f2.get(1)), 1 << (Integer.parseInt(m16375f2.get(2)) - 1)));
            } catch (NumberFormatException e) {
                throw new C1852h1(e);
            }
        }
        return new C2169d(arrayList);
    }

    /* renamed from: c */
    public int m19209c(AbstractC1928k abstractC1928k, C2059x c2059x, List<C2110a.AbstractC2112b> list) {
        int i = this.f8464d;
        long j = 0;
        if (i == 0) {
            long mo18899b = abstractC1928k.mo18899b();
            if (mo18899b != -1 && mo18899b >= 8) {
                j = mo18899b - 8;
            }
            c2059x.f9027a = j;
            this.f8464d = 1;
        } else if (i == 1) {
            m19211a(abstractC1928k, c2059x);
        } else if (i == 2) {
            m19208d(abstractC1928k, c2059x);
        } else if (i != 3) {
            throw new IllegalStateException();
        } else {
            m19207e(abstractC1928k, list);
            c2059x.f9027a = 0L;
        }
        return 1;
    }

    /* renamed from: g */
    public void m19205g() {
        this.f8463c.clear();
        this.f8464d = 0;
    }
}
