package p063c.p118i.p119a.p120a;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2238p0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.o1 */
/* loaded from: classes.dex */
final class C2379o1 extends AbstractC1731d0 {

    /* renamed from: e */
    private final int f10203e;

    /* renamed from: f */
    private final int f10204f;

    /* renamed from: g */
    private final int[] f10205g;

    /* renamed from: h */
    private final int[] f10206h;

    /* renamed from: i */
    private final AbstractC2521y1[] f10207i;

    /* renamed from: j */
    private final Object[] f10208j;

    /* renamed from: k */
    private final HashMap<Object, Integer> f10209k = new HashMap<>();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2379o1(Collection<? extends AbstractC1759f1> collection, AbstractC2238p0 abstractC2238p0) {
        super(false, abstractC2238p0);
        int i = 0;
        int size = collection.size();
        this.f10205g = new int[size];
        this.f10206h = new int[size];
        this.f10207i = new AbstractC2521y1[size];
        this.f10208j = new Object[size];
        int i2 = 0;
        int i3 = 0;
        for (AbstractC1759f1 abstractC1759f1 : collection) {
            this.f10207i[i3] = abstractC1759f1.mo7423b();
            this.f10206h[i3] = i;
            this.f10205g[i3] = i2;
            i += this.f10207i[i3].mo8452p();
            i2 += this.f10207i[i3].mo8451i();
            this.f10208j[i3] = abstractC1759f1.mo7422a();
            this.f10209k.put(this.f10208j[i3], Integer.valueOf(i3));
            i3++;
        }
        this.f10203e = i;
        this.f10204f = i2;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1731d0
    /* renamed from: A */
    protected int mo7332A(int i) {
        return this.f10206h[i];
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1731d0
    /* renamed from: D */
    protected AbstractC2521y1 mo7333D(int i) {
        return this.f10207i[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: E */
    public List<AbstractC2521y1> mo8723E() {
        return Arrays.asList(this.f10207i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
    /* renamed from: i */
    public int mo8451i() {
        return this.f10204f;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
    /* renamed from: p */
    public int mo8452p() {
        return this.f10203e;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1731d0
    /* renamed from: s */
    protected int mo7343s(Object obj) {
        Integer num = this.f10209k.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1731d0
    /* renamed from: t */
    protected int mo7344t(int i) {
        return C2458p0.m11958g(this.f10205g, i + 1, false, false);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1731d0
    /* renamed from: u */
    protected int mo7345u(int i) {
        return C2458p0.m11958g(this.f10206h, i + 1, false, false);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1731d0
    /* renamed from: x */
    protected Object mo7346x(int i) {
        return this.f10208j[i];
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1731d0
    /* renamed from: z */
    protected int mo7347z(int i) {
        return this.f10205g[i];
    }
}
