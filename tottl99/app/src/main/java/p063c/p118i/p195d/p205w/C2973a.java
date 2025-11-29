package p063c.p118i.p195d.p205w;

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
import p063c.p118i.p195d.p205w.p206b.C2976c;

/* renamed from: c.i.d.w.a */
/* loaded from: classes.dex */
public final class C2973a implements AbstractC2925m {

    /* renamed from: a */
    private static final C2929q[] f12596a = new C2929q[0];

    /* renamed from: b */
    private final C2976c f12597b = new C2976c();

    /* renamed from: b */
    private static C2940b m14182b(C2940b c2940b) {
        int[] mo10192f = c2940b.mo10192f();
        if (mo10192f != null) {
            int i = mo10192f[0];
            int i2 = mo10192f[1];
            int i3 = mo10192f[2];
            int i4 = mo10192f[3];
            C2940b c2940b2 = new C2940b(30, 33);
            for (int i5 = 0; i5 < 33; i5++) {
                int i6 = (((i5 * i4) + (i4 / 2)) / 33) + i2;
                for (int i7 = 0; i7 < 30; i7++) {
                    if (c2940b.mo10189d(((((i7 * i3) + (i3 / 2)) + (((i5 & 1) * i3) / 2)) / 30) + i, i6)) {
                        c2940b2.mo10199m(i7, i5);
                    }
                }
            }
            return c2940b2;
        }
        throw C2922j.m13963a();
    }

    @Override // p063c.p118i.p195d.AbstractC2925m
    /* renamed from: a */
    public C2927o mo10136a(C2915c c2915c, Map<EnumC2917e, ?> map) {
        if (map == null || !map.containsKey(EnumC2917e.PURE_BARCODE)) {
            throw C2922j.m13963a();
        }
        C2943e mo10278b = this.f12597b.mo10278b(m14182b(c2915c.mo10121a()), map);
        C2927o c2927o = new C2927o(mo10278b.mo10216h(), mo10278b.mo10213e(), f12596a, EnumC2913a.MAXICODE);
        String mo10210b = mo10278b.mo10210b();
        if (mo10210b != null) {
            c2927o.mo10148h(EnumC2928p.ERROR_CORRECTION_LEVEL, mo10210b);
        }
        return c2927o;
    }

    @Override // p063c.p118i.p195d.AbstractC2925m
    public void reset() {
    }
}
