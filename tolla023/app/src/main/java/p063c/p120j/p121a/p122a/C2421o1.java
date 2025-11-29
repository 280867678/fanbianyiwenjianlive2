package p063c.p120j.p121a.p122a;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2280p0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.o1 */
/* loaded from: classes.dex */
final class C2421o1 extends AbstractC1773d0 {

    /* renamed from: e */
    private final int f10237e;

    /* renamed from: f */
    private final int f10238f;

    /* renamed from: g */
    private final int[] f10239g;

    /* renamed from: h */
    private final int[] f10240h;

    /* renamed from: i */
    private final AbstractC2563y1[] f10241i;

    /* renamed from: j */
    private final Object[] f10242j;

    /* renamed from: k */
    private final HashMap<Object, Integer> f10243k = new HashMap<>();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2421o1(Collection<? extends AbstractC1801f1> collection, AbstractC2280p0 abstractC2280p0) {
        super(false, abstractC2280p0);
        int i = 0;
        int size = collection.size();
        this.f10239g = new int[size];
        this.f10240h = new int[size];
        this.f10241i = new AbstractC2563y1[size];
        this.f10242j = new Object[size];
        int i2 = 0;
        int i3 = 0;
        for (AbstractC1801f1 abstractC1801f1 : collection) {
            this.f10241i[i3] = abstractC1801f1.mo18197b();
            this.f10240h[i3] = i;
            this.f10239g[i3] = i2;
            i += this.f10241i[i3].mo13131p();
            i2 += this.f10241i[i3].mo13134i();
            this.f10242j[i3] = abstractC1801f1.mo18198a();
            this.f10243k.put(this.f10242j[i3], Integer.valueOf(i3));
            i3++;
        }
        this.f10237e = i;
        this.f10238f = i2;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1773d0
    /* renamed from: A */
    protected int mo18783A(int i) {
        return this.f10240h[i];
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1773d0
    /* renamed from: D */
    protected AbstractC2563y1 mo18782D(int i) {
        return this.f10241i[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: E */
    public List<AbstractC2563y1> m18781E() {
        return Arrays.asList(this.f10241i);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
    /* renamed from: i */
    public int mo13134i() {
        return this.f10238f;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
    /* renamed from: p */
    public int mo13131p() {
        return this.f10237e;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1773d0
    /* renamed from: s */
    protected int mo18780s(Object obj) {
        Integer num = this.f10243k.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1773d0
    /* renamed from: t */
    protected int mo18779t(int i) {
        return C2500p0.m18398g(this.f10239g, i + 1, false, false);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1773d0
    /* renamed from: u */
    protected int mo18778u(int i) {
        return C2500p0.m18398g(this.f10240h, i + 1, false, false);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1773d0
    /* renamed from: x */
    protected Object mo18777x(int i) {
        return this.f10242j[i];
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1773d0
    /* renamed from: z */
    protected int mo18776z(int i) {
        return this.f10239g[i];
    }
}
