package p006b.p021e.p024b.p025k.p026n;

import java.util.ArrayList;
import p006b.p021e.p024b.p025k.C0985f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.e.b.k.n.m */
/* loaded from: classes.dex */
public class C1011m {

    /* renamed from: a */
    public static int f5355a;

    /* renamed from: d */
    AbstractC1016p f5358d;

    /* renamed from: e */
    AbstractC1016p f5359e;

    /* renamed from: g */
    int f5361g;

    /* renamed from: h */
    int f5362h;

    /* renamed from: b */
    public int f5356b = 0;

    /* renamed from: c */
    public boolean f5357c = false;

    /* renamed from: f */
    ArrayList<AbstractC1016p> f5360f = new ArrayList<>();

    public C1011m(AbstractC1016p abstractC1016p, int i) {
        this.f5358d = null;
        this.f5359e = null;
        this.f5361g = 0;
        int i2 = f5355a;
        this.f5361g = i2;
        f5355a = i2 + 1;
        this.f5358d = abstractC1016p;
        this.f5359e = abstractC1016p;
        this.f5362h = i;
    }

    /* renamed from: c */
    private long m23100c(C1002f c1002f, long j) {
        AbstractC1016p abstractC1016p = c1002f.f5342d;
        if (abstractC1016p instanceof C1008k) {
            return j;
        }
        int size = c1002f.f5349k.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            AbstractC1000d abstractC1000d = c1002f.f5349k.get(i);
            if (abstractC1000d instanceof C1002f) {
                C1002f c1002f2 = (C1002f) abstractC1000d;
                if (c1002f2.f5342d != abstractC1016p) {
                    j2 = Math.min(j2, m23100c(c1002f2, c1002f2.f5344f + j));
                }
            }
        }
        if (c1002f != abstractC1016p.f5389i) {
            return j2;
        }
        long mo23078j = j - abstractC1016p.mo23078j();
        return Math.min(Math.min(j2, m23100c(abstractC1016p.f5388h, mo23078j)), mo23078j - abstractC1016p.f5388h.f5344f);
    }

    /* renamed from: d */
    private long m23099d(C1002f c1002f, long j) {
        AbstractC1016p abstractC1016p = c1002f.f5342d;
        if (abstractC1016p instanceof C1008k) {
            return j;
        }
        int size = c1002f.f5349k.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            AbstractC1000d abstractC1000d = c1002f.f5349k.get(i);
            if (abstractC1000d instanceof C1002f) {
                C1002f c1002f2 = (C1002f) abstractC1000d;
                if (c1002f2.f5342d != abstractC1016p) {
                    j2 = Math.max(j2, m23099d(c1002f2, c1002f2.f5344f + j));
                }
            }
        }
        if (c1002f != abstractC1016p.f5388h) {
            return j2;
        }
        long mo23078j = j + abstractC1016p.mo23078j();
        return Math.max(Math.max(j2, m23099d(abstractC1016p.f5389i, mo23078j)), mo23078j - abstractC1016p.f5389i.f5344f);
    }

    /* renamed from: a */
    public void m23102a(AbstractC1016p abstractC1016p) {
        this.f5360f.add(abstractC1016p);
        this.f5359e = abstractC1016p;
    }

    /* renamed from: b */
    public long m23101b(C0985f c0985f, int i) {
        AbstractC1016p abstractC1016p;
        long mo23078j;
        AbstractC1016p abstractC1016p2;
        C1002f c1002f;
        long j;
        long j2;
        C1002f c1002f2;
        AbstractC1016p abstractC1016p3 = this.f5358d;
        long j3 = 0;
        if (abstractC1016p3 instanceof C0999c) {
            if (((C0999c) abstractC1016p3).f5386f != i) {
                return 0L;
            }
        } else if (i == 0) {
            if (!(abstractC1016p3 instanceof C1009l)) {
                return 0L;
            }
        } else if (!(abstractC1016p3 instanceof C1012n)) {
            return 0L;
        }
        C1002f c1002f3 = (i == 0 ? c0985f.f5171f : c0985f.f5173g).f5388h;
        C1002f c1002f4 = (i == 0 ? c0985f.f5171f : c0985f.f5173g).f5389i;
        boolean contains = abstractC1016p3.f5388h.f5350l.contains(c1002f3);
        boolean contains2 = this.f5358d.f5389i.f5350l.contains(c1002f4);
        long mo23078j2 = this.f5358d.mo23078j();
        if (!contains || !contains2) {
            if (contains) {
                j2 = m23099d(this.f5358d.f5388h, c1002f2.f5344f);
                j = this.f5358d.f5388h.f5344f + mo23078j2;
            } else if (contains2) {
                j = (-this.f5358d.f5389i.f5344f) + mo23078j2;
                j2 = -m23100c(this.f5358d.f5389i, c1002f.f5344f);
            } else {
                mo23078j = abstractC1016p.f5388h.f5344f + this.f5358d.mo23078j();
                abstractC1016p2 = this.f5358d;
            }
            return Math.max(j2, j);
        }
        long m23099d = m23099d(this.f5358d.f5388h, 0L);
        long m23100c = m23100c(this.f5358d.f5389i, 0L);
        long j4 = m23099d - mo23078j2;
        AbstractC1016p abstractC1016p4 = this.f5358d;
        int i2 = abstractC1016p4.f5389i.f5344f;
        if (j4 >= (-i2)) {
            j4 += i2;
        }
        int i3 = abstractC1016p4.f5388h.f5344f;
        long j5 = ((-m23100c) - mo23078j2) - i3;
        if (j5 >= i3) {
            j5 -= i3;
        }
        float m23303r = abstractC1016p4.f5382b.m23303r(i);
        if (m23303r > 0.0f) {
            j3 = (((float) j5) / m23303r) + (((float) j4) / (1.0f - m23303r));
        }
        float f = (float) j3;
        long j6 = (f * m23303r) + 0.5f + mo23078j2 + (f * (1.0f - m23303r)) + 0.5f;
        abstractC1016p2 = this.f5358d;
        mo23078j = abstractC1016p2.f5388h.f5344f + j6;
        return mo23078j - abstractC1016p2.f5389i.f5344f;
    }
}
