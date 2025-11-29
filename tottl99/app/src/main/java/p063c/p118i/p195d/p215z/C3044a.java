package p063c.p118i.p195d.p215z;

import java.util.List;
import java.util.Map;
import p063c.p118i.p195d.AbstractC2925m;
import p063c.p118i.p195d.C2915c;
import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.C2927o;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.EnumC2913a;
import p063c.p118i.p195d.EnumC2917e;
import p063c.p118i.p195d.EnumC2928p;
import p063c.p118i.p195d.p199u.C2940b;
import p063c.p118i.p195d.p199u.C2943e;
import p063c.p118i.p195d.p199u.C2945g;
import p063c.p118i.p195d.p215z.p216c.C3059e;
import p063c.p118i.p195d.p215z.p216c.C3063i;
import p063c.p118i.p195d.p215z.p217d.C3069c;

/* renamed from: c.i.d.z.a */
/* loaded from: classes.dex */
public class C3044a implements AbstractC2925m {

    /* renamed from: a */
    private static final C2929q[] f12775a = new C2929q[0];

    /* renamed from: b */
    private final C3059e f12776b = new C3059e();

    /* renamed from: b */
    private static C2940b m14541b(C2940b c2940b) {
        int[] mo10196i = c2940b.mo10196i();
        int[] mo10190e = c2940b.mo10190e();
        if (mo10196i == null || mo10190e == null) {
            throw C2922j.m13963a();
        }
        float m14542c = m14542c(mo10196i, c2940b);
        int i = mo10196i[1];
        int i2 = mo10190e[1];
        int i3 = mo10196i[0];
        int i4 = mo10190e[0];
        if (i3 >= i4 || i >= i2) {
            throw C2922j.m13963a();
        }
        int i5 = i2 - i;
        if (i5 != i4 - i3 && (i4 = i3 + i5) >= c2940b.mo10197j()) {
            throw C2922j.m13963a();
        }
        int round = Math.round(((i4 - i3) + 1) / m14542c);
        int round2 = Math.round((i5 + 1) / m14542c);
        if (round <= 0 || round2 <= 0) {
            throw C2922j.m13963a();
        }
        if (round2 != round) {
            throw C2922j.m13963a();
        }
        int i6 = (int) (m14542c / 2.0f);
        int i7 = i + i6;
        int i8 = i3 + i6;
        int i9 = (((int) ((round - 1) * m14542c)) + i8) - i4;
        if (i9 > 0) {
            if (i9 > i6) {
                throw C2922j.m13963a();
            }
            i8 -= i9;
        }
        int i10 = (((int) ((round2 - 1) * m14542c)) + i7) - i2;
        if (i10 > 0) {
            if (i10 > i6) {
                throw C2922j.m13963a();
            }
            i7 -= i10;
        }
        C2940b c2940b2 = new C2940b(round, round2);
        for (int i11 = 0; i11 < round2; i11++) {
            int i12 = ((int) (i11 * m14542c)) + i7;
            for (int i13 = 0; i13 < round; i13++) {
                if (c2940b.mo10189d(((int) (i13 * m14542c)) + i8, i12)) {
                    c2940b2.mo10199m(i13, i11);
                }
            }
        }
        return c2940b2;
    }

    /* renamed from: c */
    private static float m14542c(int[] iArr, C2940b c2940b) {
        int mo10193g = c2940b.mo10193g();
        int mo10197j = c2940b.mo10197j();
        int i = iArr[0];
        boolean z = true;
        int i2 = iArr[1];
        int i3 = 0;
        while (i < mo10197j && i2 < mo10193g) {
            if (z != c2940b.mo10189d(i, i2)) {
                i3++;
                if (i3 == 5) {
                    break;
                }
                z = !z;
            }
            i++;
            i2++;
        }
        if (i == mo10197j || i2 == mo10193g) {
            throw C2922j.m13963a();
        }
        return (i - iArr[0]) / 7.0f;
    }

    @Override // p063c.p118i.p195d.AbstractC2925m
    /* renamed from: a */
    public final C2927o mo10136a(C2915c c2915c, Map<EnumC2917e, ?> map) {
        C2929q[] mo10225b;
        C2943e c2943e;
        if (map == null || !map.containsKey(EnumC2917e.PURE_BARCODE)) {
            C2945g mo10475e = new C3069c(c2915c.mo10121a()).mo10475e(map);
            C2943e mo10449b = this.f12776b.mo10449b(mo10475e.mo10224a(), map);
            mo10225b = mo10475e.mo10225b();
            c2943e = mo10449b;
        } else {
            c2943e = this.f12776b.mo10449b(m14541b(c2915c.mo10121a()), map);
            mo10225b = f12775a;
        }
        if (c2943e.mo10212d() instanceof C3063i) {
            ((C3063i) c2943e.mo10212d()).mo10457a(mo10225b);
        }
        C2927o c2927o = new C2927o(c2943e.mo10216h(), c2943e.mo10213e(), mo10225b, EnumC2913a.QR_CODE);
        List<byte[]> mo10209a = c2943e.mo10209a();
        if (mo10209a != null) {
            c2927o.mo10148h(EnumC2928p.BYTE_SEGMENTS, mo10209a);
        }
        String mo10210b = c2943e.mo10210b();
        if (mo10210b != null) {
            c2927o.mo10148h(EnumC2928p.ERROR_CORRECTION_LEVEL, mo10210b);
        }
        if (c2943e.mo10217i()) {
            c2927o.mo10148h(EnumC2928p.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(c2943e.mo10215g()));
            c2927o.mo10148h(EnumC2928p.STRUCTURED_APPEND_PARITY, Integer.valueOf(c2943e.mo10214f()));
        }
        return c2927o;
    }

    @Override // p063c.p118i.p195d.AbstractC2925m
    public void reset() {
    }
}
