package p006b.p021e.p024b.p025k.p026n;

import java.util.ArrayList;
import p006b.p021e.p024b.p025k.C0959f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.e.b.k.n.m */
/* loaded from: classes.dex */
public class C0985m {

    /* renamed from: a */
    public static int f5364a;

    /* renamed from: d */
    AbstractC0990p f5367d;

    /* renamed from: e */
    AbstractC0990p f5368e;

    /* renamed from: g */
    int f5370g;

    /* renamed from: h */
    int f5371h;

    /* renamed from: b */
    public int f5365b = 0;

    /* renamed from: c */
    public boolean f5366c = false;

    /* renamed from: f */
    ArrayList<AbstractC0990p> f5369f = new ArrayList<>();

    public C0985m(AbstractC0990p abstractC0990p, int i) {
        this.f5367d = null;
        this.f5368e = null;
        this.f5370g = 0;
        int i2 = f5364a;
        this.f5370g = i2;
        f5364a = i2 + 1;
        this.f5367d = abstractC0990p;
        this.f5368e = abstractC0990p;
        this.f5371h = i;
    }

    /* renamed from: c */
    private long m5723c(C0976f c0976f, long j) {
        AbstractC0990p abstractC0990p = c0976f.f5351d;
        if (abstractC0990p instanceof C0982k) {
            return j;
        }
        int size = c0976f.f5358k.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            AbstractC0974d abstractC0974d = c0976f.f5358k.get(i);
            if (abstractC0974d instanceof C0976f) {
                C0976f c0976f2 = (C0976f) abstractC0974d;
                if (c0976f2.f5351d != abstractC0990p) {
                    j2 = Math.min(j2, m5723c(c0976f2, c0976f2.f5353f + j));
                }
            }
        }
        if (c0976f != abstractC0990p.f5398i) {
            return j2;
        }
        long mo5771j = j - abstractC0990p.mo5771j();
        return Math.min(Math.min(j2, m5723c(abstractC0990p.f5397h, mo5771j)), mo5771j - abstractC0990p.f5397h.f5353f);
    }

    /* renamed from: d */
    private long m5724d(C0976f c0976f, long j) {
        AbstractC0990p abstractC0990p = c0976f.f5351d;
        if (abstractC0990p instanceof C0982k) {
            return j;
        }
        int size = c0976f.f5358k.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            AbstractC0974d abstractC0974d = c0976f.f5358k.get(i);
            if (abstractC0974d instanceof C0976f) {
                C0976f c0976f2 = (C0976f) abstractC0974d;
                if (c0976f2.f5351d != abstractC0990p) {
                    j2 = Math.max(j2, m5724d(c0976f2, c0976f2.f5353f + j));
                }
            }
        }
        if (c0976f != abstractC0990p.f5397h) {
            return j2;
        }
        long mo5771j = j + abstractC0990p.mo5771j();
        return Math.max(Math.max(j2, m5724d(abstractC0990p.f5398i, mo5771j)), mo5771j - abstractC0990p.f5398i.f5353f);
    }

    /* renamed from: a */
    public void mo5789a(AbstractC0990p abstractC0990p) {
        this.f5369f.add(abstractC0990p);
        this.f5368e = abstractC0990p;
    }

    /* renamed from: b */
    public long mo5790b(C0959f c0959f, int i) {
        AbstractC0990p abstractC0990p;
        long mo5771j;
        AbstractC0990p abstractC0990p2;
        C0976f c0976f;
        long j;
        long j2;
        C0976f c0976f2;
        AbstractC0990p abstractC0990p3 = this.f5367d;
        long j3 = 0;
        if (abstractC0990p3 instanceof C0973c) {
            if (((C0973c) abstractC0990p3).f5395f != i) {
                return 0L;
            }
        } else if (i == 0) {
            if (!(abstractC0990p3 instanceof C0983l)) {
                return 0L;
            }
        } else if (!(abstractC0990p3 instanceof C0986n)) {
            return 0L;
        }
        C0976f c0976f3 = (i == 0 ? c0959f.f5180f : c0959f.f5182g).f5397h;
        C0976f c0976f4 = (i == 0 ? c0959f.f5180f : c0959f.f5182g).f5398i;
        boolean contains = abstractC0990p3.f5397h.f5359l.contains(c0976f3);
        boolean contains2 = this.f5367d.f5398i.f5359l.contains(c0976f4);
        long mo5771j2 = this.f5367d.mo5771j();
        if (!contains || !contains2) {
            if (contains) {
                j2 = m5724d(this.f5367d.f5397h, c0976f2.f5353f);
                j = this.f5367d.f5397h.f5353f + mo5771j2;
            } else if (contains2) {
                j = (-this.f5367d.f5398i.f5353f) + mo5771j2;
                j2 = -m5723c(this.f5367d.f5398i, c0976f.f5353f);
            } else {
                mo5771j = abstractC0990p.f5397h.f5353f + this.f5367d.mo5771j();
                abstractC0990p2 = this.f5367d;
            }
            return Math.max(j2, j);
        }
        long m5724d = m5724d(this.f5367d.f5397h, 0L);
        long m5723c = m5723c(this.f5367d.f5398i, 0L);
        long j4 = m5724d - mo5771j2;
        AbstractC0990p abstractC0990p4 = this.f5367d;
        int i2 = abstractC0990p4.f5398i.f5353f;
        if (j4 >= (-i2)) {
            j4 += i2;
        }
        int i3 = abstractC0990p4.f5397h.f5353f;
        long j5 = ((-m5723c) - mo5771j2) - i3;
        if (j5 >= i3) {
            j5 -= i3;
        }
        float mo5654r = abstractC0990p4.f5391b.mo5654r(i);
        if (mo5654r > 0.0f) {
            j3 = (((float) j5) / mo5654r) + (((float) j4) / (1.0f - mo5654r));
        }
        float f = (float) j3;
        long j6 = (f * mo5654r) + 0.5f + mo5771j2 + (f * (1.0f - mo5654r)) + 0.5f;
        abstractC0990p2 = this.f5367d;
        mo5771j = abstractC0990p2.f5397h.f5353f + j6;
        return mo5771j - abstractC0990p2.f5398i.f5353f;
    }
}
