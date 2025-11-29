package p063c.p118i.p119a.p120a;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2256p0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.o1 */
/* loaded from: classes.dex */
public final class C2397o1 extends AbstractC1749d0 {

    /* renamed from: e */
    private final int f10209e;

    /* renamed from: f */
    private final int f10210f;

    /* renamed from: g */
    private final int[] f10211g;

    /* renamed from: h */
    private final int[] f10212h;

    /* renamed from: i */
    private final AbstractC2539y1[] f10213i;

    /* renamed from: j */
    private final Object[] f10214j;

    /* renamed from: k */
    private final HashMap<Object, Integer> f10215k = new HashMap<>();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2397o1(Collection<? extends AbstractC1777f1> collection, AbstractC2256p0 abstractC2256p0) {
        super(false, abstractC2256p0);
        int i = 0;
        int size = collection.size();
        this.f10211g = new int[size];
        this.f10212h = new int[size];
        this.f10213i = new AbstractC2539y1[size];
        this.f10214j = new Object[size];
        int i2 = 0;
        int i3 = 0;
        for (AbstractC1777f1 abstractC1777f1 : collection) {
            this.f10213i[i3] = abstractC1777f1.mo17190b();
            this.f10212h[i3] = i;
            this.f10211g[i3] = i2;
            i += this.f10213i[i3].mo12221p();
            i2 += this.f10213i[i3].mo12224i();
            this.f10214j[i3] = abstractC1777f1.mo17191a();
            this.f10215k.put(this.f10214j[i3], Integer.valueOf(i3));
            i3++;
        }
        this.f10209e = i;
        this.f10210f = i2;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1749d0
    /* renamed from: A */
    protected int mo17776A(int i) {
        return this.f10212h[i];
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1749d0
    /* renamed from: D */
    protected AbstractC2539y1 mo17775D(int i) {
        return this.f10213i[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: E */
    public List<AbstractC2539y1> m17774E() {
        return Arrays.asList(this.f10213i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
    /* renamed from: i */
    public int mo12224i() {
        return this.f10210f;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
    /* renamed from: p */
    public int mo12221p() {
        return this.f10209e;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1749d0
    /* renamed from: s */
    protected int mo17773s(Object obj) {
        Integer num = this.f10215k.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1749d0
    /* renamed from: t */
    protected int mo17772t(int i) {
        return C2476p0.m17391g(this.f10211g, i + 1, false, false);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1749d0
    /* renamed from: u */
    protected int mo17771u(int i) {
        return C2476p0.m17391g(this.f10212h, i + 1, false, false);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1749d0
    /* renamed from: x */
    protected Object mo17770x(int i) {
        return this.f10214j[i];
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1749d0
    /* renamed from: z */
    protected int mo17769z(int i) {
        return this.f10211g[i];
    }
}
