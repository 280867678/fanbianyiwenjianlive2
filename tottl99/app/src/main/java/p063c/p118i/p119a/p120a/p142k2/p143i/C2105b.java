package p063c.p118i.p119a.p120a.p142k2.p143i;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import p063c.p118i.p119a.p120a.p142k2.AbstractC2102h;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.C2099e;
import p063c.p118i.p119a.p120a.p165p2.C2417a0;
import p063c.p118i.p182b.p183a.C2623c;

/* renamed from: c.i.a.a.k2.i.b */
/* loaded from: classes.dex */
public final class C2105b extends AbstractC2102h {
    /* renamed from: c */
    private static C2092a m10226c(C2417a0 c2417a0) {
        c2417a0.mo8847r(12);
        int mo8833d = (c2417a0.mo8833d() + c2417a0.mo8837h(12)) - 4;
        c2417a0.mo8847r(44);
        c2417a0.mo8848s(c2417a0.mo8837h(12));
        c2417a0.mo8847r(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String str = null;
            if (c2417a0.mo8833d() >= mo8833d) {
                break;
            }
            c2417a0.mo8847r(48);
            int mo8837h = c2417a0.mo8837h(8);
            c2417a0.mo8847r(4);
            int mo8833d2 = c2417a0.mo8833d() + c2417a0.mo8837h(12);
            String str2 = null;
            while (c2417a0.mo8833d() < mo8833d2) {
                int mo8837h2 = c2417a0.mo8837h(8);
                int mo8837h3 = c2417a0.mo8837h(8);
                int mo8833d3 = c2417a0.mo8833d() + mo8837h3;
                if (mo8837h2 == 2) {
                    int mo8837h4 = c2417a0.mo8837h(16);
                    c2417a0.mo8847r(8);
                    if (mo8837h4 != 3) {
                    }
                    while (c2417a0.mo8833d() < mo8833d3) {
                        str = c2417a0.mo8841l(c2417a0.mo8837h(8), C2623c.f11980a);
                        int mo8837h5 = c2417a0.mo8837h(8);
                        for (int i = 0; i < mo8837h5; i++) {
                            c2417a0.mo8848s(c2417a0.mo8837h(8));
                        }
                    }
                } else if (mo8837h2 == 21) {
                    str2 = c2417a0.mo8841l(mo8837h3, C2623c.f11980a);
                }
                c2417a0.mo8845p(mo8833d3 * 8);
            }
            c2417a0.mo8845p(mo8833d2 * 8);
            if (str != null && str2 != null) {
                arrayList.add(new C2103a(mo8837h, str2.length() != 0 ? str.concat(str2) : new String(str)));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C2092a(arrayList);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.AbstractC2102h
    /* renamed from: b */
    protected C2092a mo7988b(C2099e c2099e, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return m10226c(new C2417a0(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
