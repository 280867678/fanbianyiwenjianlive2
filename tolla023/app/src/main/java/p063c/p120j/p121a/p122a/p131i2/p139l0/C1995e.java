package p063c.p120j.p121a.p122a.p131i2.p139l0;

import java.util.Arrays;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.i2.l0.e */
/* loaded from: classes.dex */
final class C1995e {

    /* renamed from: a */
    private final C1996f f8566a = new C1996f();

    /* renamed from: b */
    private final C2461b0 f8567b = new C2461b0(new byte[65025], 0);

    /* renamed from: c */
    private int f8568c = -1;

    /* renamed from: d */
    private int f8569d;

    /* renamed from: e */
    private boolean f8570e;

    /* renamed from: a */
    private int m20181a(int i) {
        int i2;
        int i3 = 0;
        this.f8569d = 0;
        do {
            int i4 = this.f8569d;
            int i5 = i + i4;
            C1996f c1996f = this.f8566a;
            if (i5 >= c1996f.f8577g) {
                break;
            }
            int[] iArr = c1996f.f8580j;
            this.f8569d = i4 + 1;
            i2 = iArr[i4 + i];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    /* renamed from: b */
    public C1996f m20180b() {
        return this.f8566a;
    }

    /* renamed from: c */
    public C2461b0 m20179c() {
        return this.f8567b;
    }

    /* renamed from: d */
    public boolean m20178d(AbstractC1952k abstractC1952k) {
        int i;
        C2469f.m18566f(abstractC1952k != null);
        if (this.f8570e) {
            this.f8570e = false;
            this.f8567b.m18620L(0);
        }
        while (!this.f8570e) {
            if (this.f8568c < 0) {
                if (!this.f8566a.m20172d(abstractC1952k) || !this.f8566a.m20174b(abstractC1952k, true)) {
                    return false;
                }
                C1996f c1996f = this.f8566a;
                int i2 = c1996f.f8578h;
                if ((c1996f.f8572b & 1) == 1 && this.f8567b.m18609f() == 0) {
                    i2 += m20181a(0);
                    i = this.f8569d + 0;
                } else {
                    i = 0;
                }
                abstractC1952k.mo19898l(i2);
                this.f8568c = i;
            }
            int m20181a = m20181a(this.f8568c);
            int i3 = this.f8568c + this.f8569d;
            if (m20181a > 0) {
                C2461b0 c2461b0 = this.f8567b;
                c2461b0.m18612c(c2461b0.m18609f() + m20181a);
                abstractC1952k.readFully(this.f8567b.m18611d(), this.f8567b.m18609f(), m20181a);
                C2461b0 c2461b02 = this.f8567b;
                c2461b02.m18617O(c2461b02.m18609f() + m20181a);
                this.f8570e = this.f8566a.f8580j[i3 + (-1)] != 255;
            }
            if (i3 == this.f8566a.f8577g) {
                i3 = -1;
            }
            this.f8568c = i3;
        }
        return true;
    }

    /* renamed from: e */
    public void m20177e() {
        this.f8566a.m20173c();
        this.f8567b.m18620L(0);
        this.f8568c = -1;
        this.f8570e = false;
    }

    /* renamed from: f */
    public void m20176f() {
        if (this.f8567b.m18611d().length == 65025) {
            return;
        }
        C2461b0 c2461b0 = this.f8567b;
        c2461b0.m18618N(Arrays.copyOf(c2461b0.m18611d(), Math.max(65025, this.f8567b.m18609f())), this.f8567b.m18609f());
    }
}
