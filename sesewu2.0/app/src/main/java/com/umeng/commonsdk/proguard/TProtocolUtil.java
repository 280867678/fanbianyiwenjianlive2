package com.umeng.commonsdk.proguard;

import com.umeng.commonsdk.proguard.TCompactProtocol;

/* renamed from: com.umeng.commonsdk.proguard.ak */
/* loaded from: classes.dex */
public class TProtocolUtil {

    /* renamed from: a */
    private static int f4269a = Integer.MAX_VALUE;

    /* renamed from: a */
    public static void m10706a(int i) {
        f4269a = i;
    }

    /* renamed from: a */
    public static void m10705a(TProtocol ahVar, byte b) {
        m10704a(ahVar, b, f4269a);
    }

    /* renamed from: a */
    public static void m10704a(TProtocol ahVar, byte b, int i) {
        if (i > 0) {
            int i2 = 0;
            switch (b) {
                case 2:
                    ahVar.mo10714t();
                    return;
                case 3:
                    ahVar.mo10713u();
                    return;
                case 4:
                    ahVar.mo10709y();
                    return;
                case 5:
                case 7:
                case 9:
                default:
                    return;
                case 6:
                    ahVar.mo10712v();
                    return;
                case 8:
                    ahVar.mo10711w();
                    return;
                case 10:
                    ahVar.mo10710x();
                    return;
                case 11:
                    ahVar.mo10750A();
                    return;
                case 12:
                    ahVar.mo10724j();
                    while (true) {
                        byte b2 = ahVar.mo10722l().f4246b;
                        if (b2 == 0) {
                            ahVar.mo10723k();
                            return;
                        } else {
                            m10704a(ahVar, b2, i - 1);
                            ahVar.mo10721m();
                        }
                    }
                case 13:
                    TMap n = ahVar.mo10720n();
                    while (i2 < n.f4252c) {
                        int i3 = i - 1;
                        m10704a(ahVar, n.f4250a, i3);
                        m10704a(ahVar, n.f4251b, i3);
                        i2++;
                    }
                    ahVar.mo10719o();
                    return;
                case 14:
                    TSet r = ahVar.mo10716r();
                    while (i2 < r.f4271b) {
                        m10704a(ahVar, r.f4270a, i - 1);
                        i2++;
                    }
                    ahVar.mo10715s();
                    return;
                case 15:
                    TList p = ahVar.mo10718p();
                    while (i2 < p.f4249b) {
                        m10704a(ahVar, p.f4248a, i - 1);
                        i2++;
                    }
                    ahVar.mo10717q();
                    return;
            }
        } else {
            throw new TException("Maximum skip depth exceeded");
        }
    }

    /* renamed from: a */
    public static TProtocolFactory m10703a(byte[] bArr, TProtocolFactory ajVar) {
        if (bArr[0] > 16) {
            return new TCompactProtocol.C0690a();
        }
        return (bArr.length <= 1 || (bArr[1] & 128) == 0) ? ajVar : new TCompactProtocol.C0690a();
    }
}
