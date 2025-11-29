package p063c.p118i.p195d.p199u.p201n;

import java.util.ArrayList;
import java.util.List;

/* renamed from: c.i.d.u.n.d */
/* loaded from: classes.dex */
public final class C2956d {

    /* renamed from: a */
    private final C2953a f12563a;

    /* renamed from: b */
    private final List<C2954b> f12564b;

    public C2956d(C2953a c2953a) {
        this.f12563a = c2953a;
        ArrayList arrayList = new ArrayList();
        this.f12564b = arrayList;
        arrayList.add(new C2954b(c2953a, new int[]{1}));
    }

    /* renamed from: a */
    private C2954b m14128a(int i) {
        if (i >= this.f12564b.size()) {
            List<C2954b> list = this.f12564b;
            C2954b c2954b = list.get(list.size() - 1);
            for (int size = this.f12564b.size(); size <= i; size++) {
                C2953a c2953a = this.f12563a;
                c2954b = c2954b.mo10248i(new C2954b(c2953a, new int[]{1, c2953a.mo10231c((size - 1) + c2953a.mo10232d())}));
                this.f12564b.add(c2954b);
            }
        }
        return this.f12564b.get(i);
    }

    /* renamed from: b */
    public void mo10252b(int[] iArr, int i) {
        if (i != 0) {
            int length = iArr.length - i;
            if (length <= 0) {
                throw new IllegalArgumentException("No data bytes provided");
            }
            C2954b m14128a = m14128a(i);
            int[] iArr2 = new int[length];
            System.arraycopy(iArr, 0, iArr2, 0, length);
            int[] mo10244e = new C2954b(this.f12563a, iArr2).mo10249j(i, 1).mo10241b(m14128a)[1].mo10244e();
            int length2 = i - mo10244e.length;
            for (int i2 = 0; i2 < length2; i2++) {
                iArr[length + i2] = 0;
            }
            System.arraycopy(mo10244e, 0, iArr, length + length2, mo10244e.length);
            return;
        }
        throw new IllegalArgumentException("No error correction bytes");
    }
}
