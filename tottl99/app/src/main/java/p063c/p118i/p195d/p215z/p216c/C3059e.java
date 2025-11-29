package p063c.p118i.p195d.p215z.p216c;

import java.util.Map;
import p063c.p118i.p195d.C2916d;
import p063c.p118i.p195d.C2919g;
import p063c.p118i.p195d.EnumC2917e;
import p063c.p118i.p195d.p199u.C2940b;
import p063c.p118i.p195d.p199u.C2943e;
import p063c.p118i.p195d.p199u.p201n.C2953a;
import p063c.p118i.p195d.p199u.p201n.C2955c;
import p063c.p118i.p195d.p199u.p201n.C2957e;

/* renamed from: c.i.d.z.c.e */
/* loaded from: classes.dex */
public final class C3059e {

    /* renamed from: a */
    private final C2955c f12785a = new C2955c(C2953a.f12549e);

    /* renamed from: a */
    private void m14564a(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.f12785a.mo10251a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (C2957e unused) {
            throw C2916d.m13950a();
        }
    }

    /* renamed from: c */
    private C2943e m14565c(C3046a c3046a, Map<EnumC2917e, ?> map) {
        C3064j mo10442e = c3046a.mo10442e();
        EnumC3060f mo10452d = c3046a.mo10441d().mo10452d();
        C3047b[] m14553b = C3047b.m14553b(c3046a.mo10440c(), mo10442e, mo10452d);
        int i = 0;
        for (C3047b c3047b : m14553b) {
            i += c3047b.mo10446c();
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (C3047b c3047b2 : m14553b) {
            byte[] mo10445a = c3047b2.mo10445a();
            int mo10446c = c3047b2.mo10446c();
            m14564a(mo10445a, mo10446c);
            int i3 = 0;
            while (i3 < mo10446c) {
                bArr[i2] = mo10445a[i3];
                i3++;
                i2++;
            }
        }
        return C3057d.m14556a(bArr, mo10442e, mo10452d, map);
    }

    /* renamed from: b */
    public C2943e mo10449b(C2940b c2940b, Map<EnumC2917e, ?> map) {
        C2916d e;
        C3046a c3046a = new C3046a(c2940b);
        C2919g c2919g = null;
        try {
            return m14565c(c3046a, map);
        } catch (C2916d e2) {
            e = e2;
            try {
                c3046a.mo10443f();
                c3046a.mo10444g(true);
                c3046a.mo10442e();
                c3046a.mo10441d();
                c3046a.mo10439b();
                C2943e m14565c = m14565c(c3046a, map);
                m14565c.mo10221m(new C3063i(true));
                return m14565c;
            } catch (C2916d | C2919g unused) {
                if (c2919g == null) {
                    throw e;
                }
                throw c2919g;
            }
        } catch (C2919g e3) {
            e = null;
            c2919g = e3;
            c3046a.mo10443f();
            c3046a.mo10444g(true);
            c3046a.mo10442e();
            c3046a.mo10441d();
            c3046a.mo10439b();
            C2943e m14565c2 = m14565c(c3046a, map);
            m14565c2.mo10221m(new C3063i(true));
            return m14565c2;
        }
    }
}
