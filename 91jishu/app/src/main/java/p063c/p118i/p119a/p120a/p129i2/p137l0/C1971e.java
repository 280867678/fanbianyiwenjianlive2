package p063c.p118i.p119a.p120a.p129i2.p137l0;

import java.util.Arrays;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.i2.l0.e */
/* loaded from: classes.dex */
final class C1971e {

    /* renamed from: a */
    private final C1972f f8538a = new C1972f();

    /* renamed from: b */
    private final C2437b0 f8539b = new C2437b0(new byte[65025], 0);

    /* renamed from: c */
    private int f8540c = -1;

    /* renamed from: d */
    private int f8541d;

    /* renamed from: e */
    private boolean f8542e;

    /* renamed from: a */
    private int m19174a(int i) {
        int i2;
        int i3 = 0;
        this.f8541d = 0;
        do {
            int i4 = this.f8541d;
            int i5 = i + i4;
            C1972f c1972f = this.f8538a;
            if (i5 >= c1972f.f8549g) {
                break;
            }
            int[] iArr = c1972f.f8552j;
            this.f8541d = i4 + 1;
            i2 = iArr[i4 + i];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    /* renamed from: b */
    public C1972f m19173b() {
        return this.f8538a;
    }

    /* renamed from: c */
    public C2437b0 m19172c() {
        return this.f8539b;
    }

    /* renamed from: d */
    public boolean m19171d(AbstractC1928k abstractC1928k) {
        int i;
        C2445f.m17559f(abstractC1928k != null);
        if (this.f8542e) {
            this.f8542e = false;
            this.f8539b.m17613L(0);
        }
        while (!this.f8542e) {
            if (this.f8540c < 0) {
                if (!this.f8538a.m19165d(abstractC1928k) || !this.f8538a.m19167b(abstractC1928k, true)) {
                    return false;
                }
                C1972f c1972f = this.f8538a;
                int i2 = c1972f.f8550h;
                if ((c1972f.f8544b & 1) == 1 && this.f8539b.m17602f() == 0) {
                    i2 += m19174a(0);
                    i = this.f8541d + 0;
                } else {
                    i = 0;
                }
                abstractC1928k.mo18891l(i2);
                this.f8540c = i;
            }
            int m19174a = m19174a(this.f8540c);
            int i3 = this.f8540c + this.f8541d;
            if (m19174a > 0) {
                C2437b0 c2437b0 = this.f8539b;
                c2437b0.m17605c(c2437b0.m17602f() + m19174a);
                abstractC1928k.readFully(this.f8539b.m17604d(), this.f8539b.m17602f(), m19174a);
                C2437b0 c2437b02 = this.f8539b;
                c2437b02.m17610O(c2437b02.m17602f() + m19174a);
                this.f8542e = this.f8538a.f8552j[i3 + (-1)] != 255;
            }
            if (i3 == this.f8538a.f8549g) {
                i3 = -1;
            }
            this.f8540c = i3;
        }
        return true;
    }

    /* renamed from: e */
    public void m19170e() {
        this.f8538a.m19166c();
        this.f8539b.m17613L(0);
        this.f8540c = -1;
        this.f8542e = false;
    }

    /* renamed from: f */
    public void m19169f() {
        if (this.f8539b.m17604d().length == 65025) {
            return;
        }
        C2437b0 c2437b0 = this.f8539b;
        c2437b0.m17611N(Arrays.copyOf(c2437b0.m17604d(), Math.max(65025, this.f8539b.m17602f())), this.f8539b.m17602f());
    }
}
