package com.xiaomi.push;

/* renamed from: com.xiaomi.push.ha */
/* loaded from: classes3.dex */
public class C17017ha {

    /* renamed from: a */
    private static int f53540a = Integer.MAX_VALUE;

    /* renamed from: a */
    public static void m20312a(AbstractC17015gz gzVar, byte b) {
        m20311a(gzVar, b, f53540a);
    }

    /* renamed from: a */
    public static void m20311a(AbstractC17015gz gzVar, byte b, int i) {
        if (i > 0) {
            int i2 = 0;
            switch (b) {
                case 2:
                    gzVar.mo19665p();
                    return;
                case 3:
                    gzVar.mo19664q();
                    return;
                case 4:
                    gzVar.mo19660u();
                    return;
                case 5:
                case 7:
                case 9:
                default:
                    return;
                case 6:
                    gzVar.mo19663r();
                    return;
                case 8:
                    gzVar.mo19662s();
                    return;
                case 10:
                    gzVar.mo19661t();
                    return;
                case 11:
                    gzVar.mo19630w();
                    return;
                case 12:
                    gzVar.mo19672f();
                    while (true) {
                        C17008gv h = gzVar.mo19670h();
                        if (h.f53527b == 0) {
                            gzVar.mo19671g();
                            return;
                        } else {
                            m20311a(gzVar, h.f53527b, i - 1);
                            gzVar.mo19669i();
                        }
                    }
                case 13:
                    C17014gy j = gzVar.mo19634j();
                    while (i2 < j.f53538c) {
                        int i3 = i - 1;
                        m20311a(gzVar, j.f53536a, i3);
                        m20311a(gzVar, j.f53537b, i3);
                        i2++;
                    }
                    gzVar.mo19668k();
                    return;
                case 14:
                    C17018hb n = gzVar.mo19632n();
                    while (i2 < n.f53542b) {
                        m20311a(gzVar, n.f53541a, i - 1);
                        i2++;
                    }
                    gzVar.mo19666o();
                    return;
                case 15:
                    C17009gw l = gzVar.mo19633l();
                    while (i2 < l.f53530b) {
                        m20311a(gzVar, l.f53529a, i - 1);
                        i2++;
                    }
                    gzVar.mo19667m();
                    return;
            }
        } else {
            throw new C17065iv("Maximum skip depth exceeded");
        }
    }
}
