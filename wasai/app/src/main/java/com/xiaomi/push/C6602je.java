package com.xiaomi.push;

/* renamed from: com.xiaomi.push.je */
/* loaded from: classes2.dex */
public class C6602je {

    /* renamed from: a */
    private static int f25716a = Integer.MAX_VALUE;

    /* renamed from: a */
    public static void m951a(AbstractC6599jb jbVar, byte b) {
        m950a(jbVar, b, f25716a);
    }

    /* renamed from: a */
    public static void m950a(AbstractC6599jb jbVar, byte b, int i) {
        if (i > 0) {
            int i2 = 0;
            switch (b) {
                case 2:
                    jbVar.m973a();
                    return;
                case 3:
                    jbVar.mo26354a();
                    return;
                case 4:
                    jbVar.m985a();
                    return;
                case 5:
                case 7:
                case 9:
                default:
                    return;
                case 6:
                    jbVar.m975a();
                    return;
                case 8:
                    jbVar.m984a();
                    return;
                case 10:
                    jbVar.m983a();
                    return;
                case 11:
                    jbVar.m976a();
                    return;
                case 12:
                    jbVar.m978a();
                    while (true) {
                        C6592iy a = jbVar.m982a();
                        if (a.f25701a == 0) {
                            jbVar.mo957f();
                            return;
                        } else {
                            m950a(jbVar, a.f25701a, i - 1);
                            jbVar.mo956g();
                        }
                    }
                case 13:
                    C6598ja a2 = jbVar.m980a();
                    while (i2 < a2.f25712a) {
                        int i3 = i - 1;
                        m950a(jbVar, a2.f25711a, i3);
                        m950a(jbVar, a2.f25713b, i3);
                        i2++;
                    }
                    jbVar.mo955h();
                    return;
                case 14:
                    C6603jf a3 = jbVar.m979a();
                    while (i2 < a3.f25718a) {
                        m950a(jbVar, a3.f25717a, i - 1);
                        i2++;
                    }
                    jbVar.mo953j();
                    return;
                case 15:
                    C6593iz a4 = jbVar.m981a();
                    while (i2 < a4.f25705a) {
                        m950a(jbVar, a4.f25704a, i - 1);
                        i2++;
                    }
                    jbVar.mo954i();
                    return;
            }
        } else {
            throw new C6588iv("Maximum skip depth exceeded");
        }
    }
}
