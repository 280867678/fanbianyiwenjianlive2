package p063c.p118i.p119a.p120a.p129i2.p137l0;

import java.util.Arrays;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.i2.l0.e */
/* loaded from: classes.dex */
final class C1953e {

    /* renamed from: a */
    private final C1954f f8532a = new C1954f();

    /* renamed from: b */
    private final C2419b0 f8533b = new C2419b0(new byte[65025], 0);

    /* renamed from: c */
    private int f8534c = -1;

    /* renamed from: d */
    private int f8535d;

    /* renamed from: e */
    private boolean f8536e;

    /* renamed from: a */
    private int m9427a(int i) {
        int i2;
        int i3 = 0;
        this.f8535d = 0;
        do {
            int i4 = this.f8535d;
            int i5 = i + i4;
            C1954f c1954f = this.f8532a;
            if (i5 >= c1954f.f8543g) {
                break;
            }
            int[] iArr = c1954f.f8546j;
            this.f8535d = i4 + 1;
            i2 = iArr[i4 + i];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    /* renamed from: b */
    public C1954f mo7749b() {
        return this.f8532a;
    }

    /* renamed from: c */
    public C2419b0 mo7750c() {
        return this.f8533b;
    }

    /* renamed from: d */
    public boolean mo7751d(AbstractC1910k abstractC1910k) {
        int i;
        C2427f.m11767f(abstractC1910k != null);
        if (this.f8536e) {
            this.f8536e = false;
            this.f8533b.mo8861L(0);
        }
        while (!this.f8536e) {
            if (this.f8534c < 0) {
                if (!this.f8532a.mo7756d(abstractC1910k) || !this.f8532a.mo7754b(abstractC1910k, true)) {
                    return false;
                }
                C1954f c1954f = this.f8532a;
                int i2 = c1954f.f8544h;
                if ((c1954f.f8538b & 1) == 1 && this.f8533b.mo8872f() == 0) {
                    i2 += m9427a(0);
                    i = this.f8535d + 0;
                } else {
                    i = 0;
                }
                abstractC1910k.mo7651l(i2);
                this.f8534c = i;
            }
            int m9427a = m9427a(this.f8534c);
            int i3 = this.f8534c + this.f8535d;
            if (m9427a > 0) {
                C2419b0 c2419b0 = this.f8533b;
                c2419b0.mo8869c(c2419b0.mo8872f() + m9427a);
                abstractC1910k.readFully(this.f8533b.mo8870d(), this.f8533b.mo8872f(), m9427a);
                C2419b0 c2419b02 = this.f8533b;
                c2419b02.mo8864O(c2419b02.mo8872f() + m9427a);
                this.f8536e = this.f8532a.f8546j[i3 + (-1)] != 255;
            }
            if (i3 == this.f8532a.f8543g) {
                i3 = -1;
            }
            this.f8534c = i3;
        }
        return true;
    }

    /* renamed from: e */
    public void mo7752e() {
        this.f8532a.mo7755c();
        this.f8533b.mo8861L(0);
        this.f8534c = -1;
        this.f8536e = false;
    }

    /* renamed from: f */
    public void mo7753f() {
        if (this.f8533b.mo8870d().length == 65025) {
            return;
        }
        C2419b0 c2419b0 = this.f8533b;
        c2419b0.mo8863N(Arrays.copyOf(c2419b0.mo8870d(), Math.max(65025, this.f8533b.mo8872f())), this.f8533b.mo8872f());
    }
}
