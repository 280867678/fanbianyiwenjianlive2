package p063c.p118i.p195d.p199u.p201n;

import java.util.ArrayList;
import java.util.List;

/* renamed from: c.i.d.u.n.d */
/* loaded from: classes.dex */
public final class C2974d {

    /* renamed from: a */
    private final C2971a f12569a;

    /* renamed from: b */
    private final List<C2972b> f12570b;

    public C2974d(C2971a c2971a) {
        this.f12569a = c2971a;
        ArrayList arrayList = new ArrayList();
        this.f12570b = arrayList;
        arrayList.add(new C2972b(c2971a, new int[]{1}));
    }

    /* renamed from: a */
    private C2972b m15592a(int i) {
        if (i >= this.f12570b.size()) {
            List<C2972b> list = this.f12570b;
            C2972b c2972b = list.get(list.size() - 1);
            for (int size = this.f12570b.size(); size <= i; size++) {
                C2971a c2971a = this.f12569a;
                c2972b = c2972b.m15598i(new C2972b(c2971a, new int[]{1, c2971a.m15614c((size - 1) + c2971a.m15613d())}));
                this.f12570b.add(c2972b);
            }
        }
        return this.f12570b.get(i);
    }

    /* renamed from: b */
    public void m15591b(int[] iArr, int i) {
        if (i != 0) {
            int length = iArr.length - i;
            if (length <= 0) {
                throw new IllegalArgumentException("No data bytes provided");
            }
            C2972b m15592a = m15592a(i);
            int[] iArr2 = new int[length];
            System.arraycopy(iArr, 0, iArr2, 0, length);
            int[] m15602e = new C2972b(this.f12569a, iArr2).m15597j(i, 1).m15605b(m15592a)[1].m15602e();
            int length2 = i - m15602e.length;
            for (int i2 = 0; i2 < length2; i2++) {
                iArr[length + i2] = 0;
            }
            System.arraycopy(m15602e, 0, iArr, length + length2, m15602e.length);
            return;
        }
        throw new IllegalArgumentException("No error correction bytes");
    }
}
