package d.l.c;

/* loaded from: classes.dex */
public class p8 {

    /* renamed from: a  reason: collision with root package name */
    private static int f10745a = Integer.MAX_VALUE;

    public static void a(m8 m8Var, byte b2) {
        a(m8Var, b2, f10745a);
    }

    public static void a(m8 m8Var, byte b2, int i2) {
        if (i2 > 0) {
            int i3 = 0;
            switch (b2) {
                case 2:
                    m8Var.m5855a();
                    return;
                case 3:
                    m8Var.mo5928a();
                    return;
                case 4:
                    m8Var.a();
                    return;
                case 5:
                case 7:
                case 9:
                default:
                    return;
                case 6:
                    m8Var.m5853a();
                    return;
                case 8:
                    m8Var.m5844a();
                    return;
                case 10:
                    m8Var.m5845a();
                    return;
                case 11:
                    m8Var.m5852a();
                    return;
                case 12:
                    m8Var.m5850a();
                    while (true) {
                        byte b3 = m8Var.m5846a().f10369b;
                        if (b3 == 0) {
                            m8Var.f();
                            return;
                        } else {
                            a(m8Var, b3, i2 - 1);
                            m8Var.g();
                        }
                    }
                case 13:
                    l8 a2 = m8Var.m5848a();
                    while (i3 < a2.f10583c) {
                        int i4 = i2 - 1;
                        a(m8Var, a2.f10581a, i4);
                        a(m8Var, a2.f10582b, i4);
                        i3++;
                    }
                    m8Var.h();
                    return;
                case 14:
                    q8 a3 = m8Var.m5849a();
                    while (i3 < a3.f10777b) {
                        a(m8Var, a3.f10776a, i2 - 1);
                        i3++;
                    }
                    m8Var.j();
                    return;
                case 15:
                    k8 a4 = m8Var.m5847a();
                    while (i3 < a4.f10550b) {
                        a(m8Var, a4.f10549a, i2 - 1);
                        i3++;
                    }
                    m8Var.i();
                    return;
            }
        } else {
            throw new f8("Maximum skip depth exceeded");
        }
    }
}
