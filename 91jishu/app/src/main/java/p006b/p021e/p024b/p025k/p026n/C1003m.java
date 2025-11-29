package p006b.p021e.p024b.p025k.p026n;

import java.util.ArrayList;
import p006b.p021e.p024b.p025k.C0977f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.e.b.k.n.m */
/* loaded from: classes.dex */
public class C1003m {

    /* renamed from: a */
    public static int f5370a;

    /* renamed from: d */
    AbstractC1008p f5373d;

    /* renamed from: e */
    AbstractC1008p f5374e;

    /* renamed from: g */
    int f5376g;

    /* renamed from: h */
    int f5377h;

    /* renamed from: b */
    public int f5371b = 0;

    /* renamed from: c */
    public boolean f5372c = false;

    /* renamed from: f */
    ArrayList<AbstractC1008p> f5375f = new ArrayList<>();

    public C1003m(AbstractC1008p abstractC1008p, int i) {
        this.f5373d = null;
        this.f5374e = null;
        this.f5376g = 0;
        int i2 = f5370a;
        this.f5376g = i2;
        f5370a = i2 + 1;
        this.f5373d = abstractC1008p;
        this.f5374e = abstractC1008p;
        this.f5377h = i;
    }

    /* renamed from: c */
    private long m22055c(C0994f c0994f, long j) {
        AbstractC1008p abstractC1008p = c0994f.f5357d;
        if (abstractC1008p instanceof C1000k) {
            return j;
        }
        int size = c0994f.f5364k.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            AbstractC0992d abstractC0992d = c0994f.f5364k.get(i);
            if (abstractC0992d instanceof C0994f) {
                C0994f c0994f2 = (C0994f) abstractC0992d;
                if (c0994f2.f5357d != abstractC1008p) {
                    j2 = Math.min(j2, m22055c(c0994f2, c0994f2.f5359f + j));
                }
            }
        }
        if (c0994f != abstractC1008p.f5404i) {
            return j2;
        }
        long mo22033j = j - abstractC1008p.mo22033j();
        return Math.min(Math.min(j2, m22055c(abstractC1008p.f5403h, mo22033j)), mo22033j - abstractC1008p.f5403h.f5359f);
    }

    /* renamed from: d */
    private long m22054d(C0994f c0994f, long j) {
        AbstractC1008p abstractC1008p = c0994f.f5357d;
        if (abstractC1008p instanceof C1000k) {
            return j;
        }
        int size = c0994f.f5364k.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            AbstractC0992d abstractC0992d = c0994f.f5364k.get(i);
            if (abstractC0992d instanceof C0994f) {
                C0994f c0994f2 = (C0994f) abstractC0992d;
                if (c0994f2.f5357d != abstractC1008p) {
                    j2 = Math.max(j2, m22054d(c0994f2, c0994f2.f5359f + j));
                }
            }
        }
        if (c0994f != abstractC1008p.f5403h) {
            return j2;
        }
        long mo22033j = j + abstractC1008p.mo22033j();
        return Math.max(Math.max(j2, m22054d(abstractC1008p.f5404i, mo22033j)), mo22033j - abstractC1008p.f5404i.f5359f);
    }

    /* renamed from: a */
    public void m22057a(AbstractC1008p abstractC1008p) {
        this.f5375f.add(abstractC1008p);
        this.f5374e = abstractC1008p;
    }

    /* renamed from: b */
    public long m22056b(C0977f c0977f, int i) {
        AbstractC1008p abstractC1008p;
        long mo22033j;
        AbstractC1008p abstractC1008p2;
        C0994f c0994f;
        long j;
        long j2;
        C0994f c0994f2;
        AbstractC1008p abstractC1008p3 = this.f5373d;
        long j3 = 0;
        if (abstractC1008p3 instanceof C0991c) {
            if (((C0991c) abstractC1008p3).f5401f != i) {
                return 0L;
            }
        } else if (i == 0) {
            if (!(abstractC1008p3 instanceof C1001l)) {
                return 0L;
            }
        } else if (!(abstractC1008p3 instanceof C1004n)) {
            return 0L;
        }
        C0994f c0994f3 = (i == 0 ? c0977f.f5186f : c0977f.f5188g).f5403h;
        C0994f c0994f4 = (i == 0 ? c0977f.f5186f : c0977f.f5188g).f5404i;
        boolean contains = abstractC1008p3.f5403h.f5365l.contains(c0994f3);
        boolean contains2 = this.f5373d.f5404i.f5365l.contains(c0994f4);
        long mo22033j2 = this.f5373d.mo22033j();
        if (!contains || !contains2) {
            if (contains) {
                j2 = m22054d(this.f5373d.f5403h, c0994f2.f5359f);
                j = this.f5373d.f5403h.f5359f + mo22033j2;
            } else if (contains2) {
                j = (-this.f5373d.f5404i.f5359f) + mo22033j2;
                j2 = -m22055c(this.f5373d.f5404i, c0994f.f5359f);
            } else {
                mo22033j = abstractC1008p.f5403h.f5359f + this.f5373d.mo22033j();
                abstractC1008p2 = this.f5373d;
            }
            return Math.max(j2, j);
        }
        long m22054d = m22054d(this.f5373d.f5403h, 0L);
        long m22055c = m22055c(this.f5373d.f5404i, 0L);
        long j4 = m22054d - mo22033j2;
        AbstractC1008p abstractC1008p4 = this.f5373d;
        int i2 = abstractC1008p4.f5404i.f5359f;
        if (j4 >= (-i2)) {
            j4 += i2;
        }
        int i3 = abstractC1008p4.f5403h.f5359f;
        long j5 = ((-m22055c) - mo22033j2) - i3;
        if (j5 >= i3) {
            j5 -= i3;
        }
        float m22258r = abstractC1008p4.f5397b.m22258r(i);
        if (m22258r > 0.0f) {
            j3 = (((float) j5) / m22258r) + (((float) j4) / (1.0f - m22258r));
        }
        float f = (float) j3;
        long j6 = (f * m22258r) + 0.5f + mo22033j2 + (f * (1.0f - m22258r)) + 0.5f;
        abstractC1008p2 = this.f5373d;
        mo22033j = abstractC1008p2.f5403h.f5359f + j6;
        return mo22033j - abstractC1008p2.f5404i.f5359f;
    }
}
