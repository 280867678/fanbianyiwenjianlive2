package p063c.p118i.p195d.p202v;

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
import p063c.p118i.p195d.p202v.p203b.C2964d;
import p063c.p118i.p195d.p202v.p204c.C2969a;

/* renamed from: c.i.d.v.a */
/* loaded from: classes.dex */
public final class C2958a implements AbstractC2925m {

    /* renamed from: a */
    private static final C2929q[] f12565a = new C2929q[0];

    /* renamed from: b */
    private final C2964d f12566b = new C2964d();

    /* renamed from: b */
    private static C2940b m14130b(C2940b c2940b) {
        int[] mo10196i = c2940b.mo10196i();
        int[] mo10190e = c2940b.mo10190e();
        if (mo10196i == null || mo10190e == null) {
            throw C2922j.m13963a();
        }
        int m14131c = m14131c(mo10196i, c2940b);
        int i = mo10196i[1];
        int i2 = mo10190e[1];
        int i3 = mo10196i[0];
        int i4 = ((mo10190e[0] - i3) + 1) / m14131c;
        int i5 = ((i2 - i) + 1) / m14131c;
        if (i4 <= 0 || i5 <= 0) {
            throw C2922j.m13963a();
        }
        int i6 = m14131c / 2;
        int i7 = i + i6;
        int i8 = i3 + i6;
        C2940b c2940b2 = new C2940b(i4, i5);
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = (i9 * m14131c) + i7;
            for (int i11 = 0; i11 < i4; i11++) {
                if (c2940b.mo10189d((i11 * m14131c) + i8, i10)) {
                    c2940b2.mo10199m(i11, i9);
                }
            }
        }
        return c2940b2;
    }

    /* renamed from: c */
    private static int m14131c(int[] iArr, C2940b c2940b) {
        int mo10197j = c2940b.mo10197j();
        int i = iArr[0];
        int i2 = iArr[1];
        while (i < mo10197j && c2940b.mo10189d(i, i2)) {
            i++;
        }
        if (i != mo10197j) {
            int i3 = i - iArr[0];
            if (i3 == 0) {
                throw C2922j.m13963a();
            }
            return i3;
        }
        throw C2922j.m13963a();
    }

    @Override // p063c.p118i.p195d.AbstractC2925m
    /* renamed from: a */
    public C2927o mo10136a(C2915c c2915c, Map<EnumC2917e, ?> map) {
        C2929q[] mo10225b;
        C2943e c2943e;
        if (map == null || !map.containsKey(EnumC2917e.PURE_BARCODE)) {
            C2945g mo10270c = new C2969a(c2915c.mo10121a()).mo10270c();
            C2943e mo10257b = this.f12566b.mo10257b(mo10270c.mo10224a());
            mo10225b = mo10270c.mo10225b();
            c2943e = mo10257b;
        } else {
            c2943e = this.f12566b.mo10257b(m14130b(c2915c.mo10121a()));
            mo10225b = f12565a;
        }
        C2927o c2927o = new C2927o(c2943e.mo10216h(), c2943e.mo10213e(), mo10225b, EnumC2913a.DATA_MATRIX);
        List<byte[]> mo10209a = c2943e.mo10209a();
        if (mo10209a != null) {
            c2927o.mo10148h(EnumC2928p.BYTE_SEGMENTS, mo10209a);
        }
        String mo10210b = c2943e.mo10210b();
        if (mo10210b != null) {
            c2927o.mo10148h(EnumC2928p.ERROR_CORRECTION_LEVEL, mo10210b);
        }
        return c2927o;
    }

    @Override // p063c.p118i.p195d.AbstractC2925m
    public void reset() {
    }
}
