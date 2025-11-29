package p063c.p118i.p195d.p202v.p203b;

import p063c.p118i.p195d.C2916d;
import p063c.p118i.p195d.p199u.C2940b;
import p063c.p118i.p195d.p199u.C2943e;
import p063c.p118i.p195d.p199u.p201n.C2953a;
import p063c.p118i.p195d.p199u.p201n.C2955c;
import p063c.p118i.p195d.p199u.p201n.C2957e;

/* renamed from: c.i.d.v.b.d */
/* loaded from: classes.dex */
public final class C2964d {

    /* renamed from: a */
    private final C2955c f12578a = new C2955c(C2953a.f12550f);

    /* renamed from: a */
    private void m14155a(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.f12578a.mo10251a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (C2957e unused) {
            throw C2916d.m13950a();
        }
    }

    /* renamed from: b */
    public C2943e mo10257b(C2940b c2940b) {
        C2959a c2959a = new C2959a(c2940b);
        C2960b[] m14143b = C2960b.m14143b(c2959a.mo10254c(), c2959a.mo10253b());
        int i = 0;
        for (C2960b c2960b : m14143b) {
            i += c2960b.mo10256c();
        }
        byte[] bArr = new byte[i];
        int length = m14143b.length;
        for (int i2 = 0; i2 < length; i2++) {
            C2960b c2960b2 = m14143b[i2];
            byte[] mo10255a = c2960b2.mo10255a();
            int mo10256c = c2960b2.mo10256c();
            m14155a(mo10255a, mo10256c);
            for (int i3 = 0; i3 < mo10256c; i3++) {
                bArr[(i3 * length) + i2] = mo10255a[i3];
            }
        }
        return C2961c.m14146a(bArr);
    }
}
