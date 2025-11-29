package p063c.p118i.p119a.p120a.p129i2.p139n0;

import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0;
import p063c.p118i.p119a.p120a.p165p2.C2417a0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2449m0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.i2.n0.y */
/* loaded from: classes.dex */
public final class C2016y implements AbstractC1987i0 {

    /* renamed from: a */
    private final AbstractC1999o f8936a;

    /* renamed from: b */
    private final C2417a0 f8937b = new C2417a0(new byte[10]);

    /* renamed from: c */
    private int f8938c = 0;

    /* renamed from: d */
    private int f8939d;

    /* renamed from: e */
    private C2449m0 f8940e;

    /* renamed from: f */
    private boolean f8941f;

    /* renamed from: g */
    private boolean f8942g;

    /* renamed from: h */
    private boolean f8943h;

    /* renamed from: i */
    private int f8944i;

    /* renamed from: j */
    private int f8945j;

    /* renamed from: k */
    private boolean f8946k;

    /* renamed from: l */
    private long f8947l;

    public C2016y(AbstractC1999o abstractC1999o) {
        this.f8936a = abstractC1999o;
    }

    /* renamed from: d */
    private boolean m9759d(C2419b0 c2419b0, byte[] bArr, int i) {
        int min = Math.min(c2419b0.mo8867a(), i - this.f8939d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            c2419b0.mo8866Q(min);
        } else {
            c2419b0.mo8876j(bArr, this.f8939d, min);
        }
        int i2 = this.f8939d + min;
        this.f8939d = i2;
        return i2 == i;
    }

    /* renamed from: e */
    private boolean m9760e() {
        this.f8937b.mo8845p(0);
        int mo8837h = this.f8937b.mo8837h(24);
        if (mo8837h != 1) {
            StringBuilder sb = new StringBuilder(41);
            sb.append("Unexpected start code prefix: ");
            sb.append(mo8837h);
            C2467u.m12054h("PesReader", sb.toString());
            this.f8945j = -1;
            return false;
        }
        this.f8937b.mo8847r(8);
        int mo8837h2 = this.f8937b.mo8837h(16);
        this.f8937b.mo8847r(5);
        this.f8946k = this.f8937b.mo8836g();
        this.f8937b.mo8847r(2);
        this.f8941f = this.f8937b.mo8836g();
        this.f8942g = this.f8937b.mo8836g();
        this.f8937b.mo8847r(6);
        int mo8837h3 = this.f8937b.mo8837h(8);
        this.f8944i = mo8837h3;
        if (mo8837h2 != 0) {
            int i = ((mo8837h2 + 6) - 9) - mo8837h3;
            this.f8945j = i;
            if (i < 0) {
                StringBuilder sb2 = new StringBuilder(47);
                sb2.append("Found negative packet payload size: ");
                sb2.append(i);
                C2467u.m12054h("PesReader", sb2.toString());
            }
            return true;
        }
        this.f8945j = -1;
        return true;
    }

    @RequiresNonNull({"timestampAdjuster"})
    /* renamed from: f */
    private void m9761f() {
        this.f8937b.mo8845p(0);
        this.f8947l = -9223372036854775807L;
        if (this.f8941f) {
            this.f8937b.mo8847r(4);
            this.f8937b.mo8847r(1);
            this.f8937b.mo8847r(1);
            long mo8837h = (this.f8937b.mo8837h(3) << 30) | (this.f8937b.mo8837h(15) << 15) | this.f8937b.mo8837h(15);
            this.f8937b.mo8847r(1);
            if (!this.f8943h && this.f8942g) {
                this.f8937b.mo8847r(4);
                this.f8937b.mo8847r(1);
                this.f8937b.mo8847r(1);
                this.f8937b.mo8847r(1);
                this.f8940e.mo8956b((this.f8937b.mo8837h(3) << 30) | (this.f8937b.mo8837h(15) << 15) | this.f8937b.mo8837h(15));
                this.f8943h = true;
            }
            this.f8947l = this.f8940e.mo8956b(mo8837h);
        }
    }

    /* renamed from: g */
    private void m9762g(int i) {
        this.f8938c = i;
        this.f8939d = 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0
    /* renamed from: a */
    public void mo7773a(C2449m0 c2449m0, AbstractC1944l abstractC1944l, AbstractC1987i0.C1991d c1991d) {
        this.f8940e = c2449m0;
        this.f8936a.mo7781e(abstractC1944l, c1991d);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x007a -> B:12:0x007c). Please submit an issue!!! */
    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo7774b(C2419b0 c2419b0, int i) {
        C2427f.m11769h(this.f8940e);
        if ((i & 1) != 0) {
            int i2 = this.f8938c;
            if (i2 != 0 && i2 != 1) {
                if (i2 == 2) {
                    C2467u.m12054h("PesReader", "Unexpected start indicator reading extended header");
                } else if (i2 != 3) {
                    throw new IllegalStateException();
                } else {
                    int i3 = this.f8945j;
                    if (i3 != -1) {
                        StringBuilder sb = new StringBuilder(59);
                        sb.append("Unexpected start indicator: expected ");
                        sb.append(i3);
                        sb.append(" more bytes");
                        C2467u.m12054h("PesReader", sb.toString());
                    }
                    this.f8936a.mo7780d();
                }
            }
            m9762g(1);
        }
        while (c2419b0.mo8867a() > 0) {
            int i4 = this.f8938c;
            if (i4 != 0) {
                int i5 = 0;
                if (i4 != 1) {
                    if (i4 == 2) {
                        if (m9759d(c2419b0, this.f8937b.f10391a, Math.min(10, this.f8944i)) && m9759d(c2419b0, null, this.f8944i)) {
                            m9761f();
                            if (this.f8946k) {
                                i5 = 4;
                            }
                            i |= i5;
                            this.f8936a.mo7782f(this.f8947l, i);
                            m9762g(3);
                        }
                    } else if (i4 != 3) {
                        throw new IllegalStateException();
                    } else {
                        int mo8867a = c2419b0.mo8867a();
                        int i6 = this.f8945j;
                        if (i6 != -1) {
                            i5 = mo8867a - i6;
                        }
                        if (i5 > 0) {
                            mo8867a -= i5;
                            c2419b0.mo8864O(c2419b0.mo8871e() + mo8867a);
                        }
                        this.f8936a.mo7778b(c2419b0);
                        int i7 = this.f8945j;
                        if (i7 != -1) {
                            int i8 = i7 - mo8867a;
                            this.f8945j = i8;
                            if (i8 == 0) {
                                this.f8936a.mo7780d();
                                m9762g(1);
                                while (c2419b0.mo8867a() > 0) {
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                } else if (m9759d(c2419b0, this.f8937b.f10391a, 9)) {
                    if (m9760e()) {
                        i5 = 2;
                    }
                    m9762g(i5);
                }
            } else {
                c2419b0.mo8866Q(c2419b0.mo8867a());
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0
    /* renamed from: c */
    public final void mo7775c() {
        this.f8938c = 0;
        this.f8939d = 0;
        this.f8943h = false;
        this.f8936a.mo7779c();
    }
}
