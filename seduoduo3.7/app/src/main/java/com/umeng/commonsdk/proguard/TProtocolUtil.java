package com.umeng.commonsdk.proguard;

/* renamed from: com.umeng.commonsdk.proguard.ak */
/* loaded from: classes2.dex */
public class TProtocolUtil {

    /* renamed from: a */
    public static int f34544a = Integer.MAX_VALUE;

    /* renamed from: a */
    public static void m6901a(TProtocol ahVar, byte b) throws TException {
        m6900a(ahVar, b, f34544a);
    }

    /* renamed from: a */
    public static void m6900a(TProtocol ahVar, byte b, int i) throws TException {
        if (i > 0) {
            int i2 = 0;
            switch (b) {
                case 2:
                    ahVar.mo6908s();
                    return;
                case 3:
                    ahVar.mo6907t();
                    return;
                case 4:
                    ahVar.mo6903x();
                    return;
                case 5:
                case 7:
                case 9:
                default:
                    return;
                case 6:
                    ahVar.mo6906u();
                    return;
                case 8:
                    ahVar.mo6905v();
                    return;
                case 10:
                    ahVar.mo6904w();
                    return;
                case 11:
                    ahVar.mo6934a();
                    return;
                case 12:
                    ahVar.mo6918i();
                    while (true) {
                        byte b2 = ahVar.mo6916k().f34532b;
                        if (b2 == 0) {
                            ahVar.mo6917j();
                            return;
                        } else {
                            m6900a(ahVar, b2, i - 1);
                            ahVar.mo6915l();
                        }
                    }
                case 13:
                    TMap m = ahVar.mo6914m();
                    while (i2 < m.f34538c) {
                        int i3 = i - 1;
                        m6900a(ahVar, m.f34536a, i3);
                        m6900a(ahVar, m.f34537b, i3);
                        i2++;
                    }
                    ahVar.mo6913n();
                    return;
                case 14:
                    TSet q = ahVar.mo6910q();
                    while (i2 < q.f34546b) {
                        m6900a(ahVar, q.f34545a, i - 1);
                        i2++;
                    }
                    ahVar.mo6909r();
                    return;
                case 15:
                    TList o = ahVar.mo6912o();
                    while (i2 < o.f34535b) {
                        m6900a(ahVar, o.f34534a, i - 1);
                        i2++;
                    }
                    ahVar.mo6911p();
                    return;
            }
        } else {
            throw new TException("Maximum skip depth exceeded");
        }
    }
}
