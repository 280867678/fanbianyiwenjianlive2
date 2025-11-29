package com.google.android.exoplayer2.extractor.p202f;

import android.support.annotation.AbstractC0209ag;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.p202f.AbstractC6177w;
import com.google.android.exoplayer2.util.C6818d;
import com.google.android.exoplayer2.util.C6828n;
import com.google.android.exoplayer2.util.C6835q;
import com.google.android.exoplayer2.util.C6836r;
import java.util.Collections;

/* renamed from: com.google.android.exoplayer2.extractor.f.m */
/* loaded from: classes4.dex */
public final class C6161m implements AbstractC6151h {

    /* renamed from: a */
    private static final int f18685a = 0;

    /* renamed from: b */
    private static final int f18686b = 1;

    /* renamed from: c */
    private static final int f18687c = 2;

    /* renamed from: d */
    private static final int f18688d = 3;

    /* renamed from: e */
    private static final int f18689e = 1024;

    /* renamed from: f */
    private static final int f18690f = 86;

    /* renamed from: g */
    private static final int f18691g = 224;

    /* renamed from: A */
    private int f18692A;

    /* renamed from: h */
    private final String f18693h;

    /* renamed from: i */
    private final C6836r f18694i = new C6836r(1024);

    /* renamed from: j */
    private final C6835q f18695j = new C6835q(this.f18694i.f22633a);

    /* renamed from: k */
    private AbstractC6234o f18696k;

    /* renamed from: l */
    private Format f18697l;

    /* renamed from: m */
    private String f18698m;

    /* renamed from: n */
    private int f18699n;

    /* renamed from: o */
    private int f18700o;

    /* renamed from: p */
    private int f18701p;

    /* renamed from: q */
    private int f18702q;

    /* renamed from: r */
    private long f18703r;

    /* renamed from: s */
    private boolean f18704s;

    /* renamed from: t */
    private int f18705t;

    /* renamed from: u */
    private int f18706u;

    /* renamed from: v */
    private int f18707v;

    /* renamed from: w */
    private boolean f18708w;

    /* renamed from: x */
    private long f18709x;

    /* renamed from: y */
    private int f18710y;

    /* renamed from: z */
    private long f18711z;

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: b */
    public void mo50370b() {
    }

    public C6161m(@AbstractC0209ag String str) {
        this.f18693h = str;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50374a() {
        this.f18699n = 0;
        this.f18704s = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50372a(AbstractC6187g gVar, AbstractC6177w.C6181d dVar) {
        dVar.m50326a();
        this.f18696k = gVar.mo49039a(dVar.m50325b(), 1);
        this.f18698m = dVar.m50324c();
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50373a(long j, boolean z) {
        this.f18703r = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50371a(C6836r rVar) throws ParserException {
        while (rVar.m47599b() > 0) {
            int i = this.f18699n;
            if (i != 0) {
                if (i == 1) {
                    int h = rVar.m47588h();
                    if ((h & 224) == 224) {
                        this.f18702q = h;
                        this.f18699n = 2;
                    } else if (h != 86) {
                        this.f18699n = 0;
                    }
                } else if (i == 2) {
                    this.f18701p = ((this.f18702q & (-225)) << 8) | rVar.m47588h();
                    if (this.f18701p > this.f18694i.f22633a.length) {
                        m50382a(this.f18701p);
                    }
                    this.f18700o = 0;
                    this.f18699n = 3;
                } else if (i == 3) {
                    int min = Math.min(rVar.m47599b(), this.f18701p - this.f18700o);
                    rVar.m47600a(this.f18695j.f22629a, this.f18700o, min);
                    this.f18700o += min;
                    if (this.f18700o == this.f18701p) {
                        this.f18695j.m47628a(0);
                        m50381a(this.f18695j);
                        this.f18699n = 0;
                    }
                }
            } else if (rVar.m47588h() == 86) {
                this.f18699n = 1;
            }
        }
    }

    /* renamed from: a */
    private void m50381a(C6835q qVar) throws ParserException {
        if (!qVar.m47615e()) {
            this.f18704s = true;
            m50379b(qVar);
        } else if (!this.f18704s) {
            return;
        }
        if (this.f18705t != 0) {
            throw new ParserException();
        } else if (this.f18706u == 0) {
            m50380a(qVar, m50376e(qVar));
            if (this.f18708w) {
                qVar.m47621b((int) this.f18709x);
            }
        } else {
            throw new ParserException();
        }
    }

    /* renamed from: b */
    private void m50379b(C6835q qVar) throws ParserException {
        boolean e;
        int c = qVar.m47618c(1);
        this.f18705t = c == 1 ? qVar.m47618c(1) : 0;
        if (this.f18705t == 0) {
            if (c == 1) {
                m50375f(qVar);
            }
            if (qVar.m47615e()) {
                this.f18706u = qVar.m47618c(6);
                int c2 = qVar.m47618c(4);
                int c3 = qVar.m47618c(3);
                if (c2 == 0 && c3 == 0) {
                    if (c == 0) {
                        int b = qVar.m47622b();
                        int d = m50377d(qVar);
                        qVar.m47628a(b);
                        byte[] bArr = new byte[(d + 7) / 8];
                        qVar.m47623a(bArr, 0, d);
                        Format a = Format.m51130a(this.f18698m, C6828n.f22589r, null, -1, -1, this.f18692A, this.f18710y, Collections.singletonList(bArr), null, 0, this.f18693h);
                        if (!a.equals(this.f18697l)) {
                            this.f18697l = a;
                            this.f18711z = 1024000000 / a.f17213v;
                            this.f18696k.mo48808a(a);
                        }
                    } else {
                        qVar.m47621b(((int) m50375f(qVar)) - m50377d(qVar));
                    }
                    m50378c(qVar);
                    this.f18708w = qVar.m47615e();
                    this.f18709x = 0L;
                    if (this.f18708w) {
                        if (c == 1) {
                            this.f18709x = m50375f(qVar);
                        } else {
                            do {
                                e = qVar.m47615e();
                                this.f18709x = (this.f18709x << 8) + qVar.m47618c(8);
                            } while (e);
                        }
                    }
                    if (qVar.m47615e()) {
                        qVar.m47621b(8);
                        return;
                    }
                    return;
                }
                throw new ParserException();
            }
            throw new ParserException();
        }
        throw new ParserException();
    }

    /* renamed from: c */
    private void m50378c(C6835q qVar) {
        this.f18707v = qVar.m47618c(3);
        int i = this.f18707v;
        if (i == 0) {
            qVar.m47621b(8);
        } else if (i == 1) {
            qVar.m47621b(9);
        } else if (i == 3 || i == 4 || i == 5) {
            qVar.m47621b(6);
        } else if (i == 6 || i == 7) {
            qVar.m47621b(1);
        }
    }

    /* renamed from: d */
    private int m50377d(C6835q qVar) throws ParserException {
        int a = qVar.m47629a();
        Pair<Integer, Integer> a2 = C6818d.m47706a(qVar, true);
        this.f18710y = ((Integer) a2.first).intValue();
        this.f18692A = ((Integer) a2.second).intValue();
        return a - qVar.m47629a();
    }

    /* renamed from: e */
    private int m50376e(C6835q qVar) throws ParserException {
        int c;
        if (this.f18707v == 0) {
            int i = 0;
            do {
                c = qVar.m47618c(8);
                i += c;
            } while (c == 255);
            return i;
        }
        throw new ParserException();
    }

    /* renamed from: a */
    private void m50380a(C6835q qVar, int i) {
        int b = qVar.m47622b();
        if ((b & 7) == 0) {
            this.f18694i.m47596c(b >> 3);
        } else {
            qVar.m47623a(this.f18694i.f22633a, 0, i * 8);
            this.f18694i.m47596c(0);
        }
        this.f18696k.mo48801a(this.f18694i, i);
        this.f18696k.mo48812a(this.f18703r, 1, i, 0, null);
        this.f18703r += this.f18711z;
    }

    /* renamed from: a */
    private void m50382a(int i) {
        this.f18694i.m47605a(i);
        this.f18695j.m47625a(this.f18694i.f22633a);
    }

    /* renamed from: f */
    private static long m50375f(C6835q qVar) {
        return qVar.m47618c((qVar.m47618c(2) + 1) * 8);
    }
}
