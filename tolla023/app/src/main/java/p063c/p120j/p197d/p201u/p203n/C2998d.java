package p063c.p120j.p197d.p201u.p203n;

import java.util.ArrayList;
import java.util.List;

/* renamed from: c.j.d.u.n.d */
/* loaded from: classes.dex */
public final class C2998d {

    /* renamed from: a */
    private final C2995a f12597a;

    /* renamed from: b */
    private final List<C2996b> f12598b;

    public C2998d(C2995a c2995a) {
        this.f12597a = c2995a;
        ArrayList arrayList = new ArrayList();
        this.f12598b = arrayList;
        arrayList.add(new C2996b(c2995a, new int[]{1}));
    }

    /* renamed from: a */
    private C2996b m16599a(int i) {
        if (i >= this.f12598b.size()) {
            List<C2996b> list = this.f12598b;
            C2996b c2996b = list.get(list.size() - 1);
            for (int size = this.f12598b.size(); size <= i; size++) {
                C2995a c2995a = this.f12597a;
                c2996b = c2996b.m16605i(new C2996b(c2995a, new int[]{1, c2995a.m16621c((size - 1) + c2995a.m16620d())}));
                this.f12598b.add(c2996b);
            }
        }
        return this.f12598b.get(i);
    }

    /* renamed from: b */
    public void m16598b(int[] iArr, int i) {
        if (i != 0) {
            int length = iArr.length - i;
            if (length <= 0) {
                throw new IllegalArgumentException("No data bytes provided");
            }
            C2996b m16599a = m16599a(i);
            int[] iArr2 = new int[length];
            System.arraycopy(iArr, 0, iArr2, 0, length);
            int[] m16609e = new C2996b(this.f12597a, iArr2).m16604j(i, 1).m16612b(m16599a)[1].m16609e();
            int length2 = i - m16609e.length;
            for (int i2 = 0; i2 < length2; i2++) {
                iArr[length + i2] = 0;
            }
            System.arraycopy(m16609e, 0, iArr, length + length2, m16609e.length);
            return;
        }
        throw new IllegalArgumentException("No error correction bytes");
    }
}
