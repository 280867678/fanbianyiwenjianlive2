package com.google.android.exoplayer2.source.p204a;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.C5954ad;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.C6300n;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.p194c.C6033e;
import com.google.android.exoplayer2.source.AbstractC6568t;
import com.google.android.exoplayer2.source.AbstractC6588x;
import com.google.android.exoplayer2.source.AbstractC6589y;
import com.google.android.exoplayer2.source.C6585w;
import com.google.android.exoplayer2.source.p204a.AbstractC6366g;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.a.f */
/* loaded from: classes4.dex */
public class C6363f<T extends AbstractC6366g> implements AbstractC6588x, AbstractC6589y, Loader.AbstractC6739a<AbstractC6358c>, Loader.AbstractC6742d {

    /* renamed from: d */
    private static final String f19939d = "ChunkSampleStream";

    /* renamed from: a */
    public final int f19940a;

    /* renamed from: b */
    long f19941b;

    /* renamed from: c */
    boolean f19942c;

    /* renamed from: e */
    private final int[] f19943e;

    /* renamed from: f */
    private final Format[] f19944f;

    /* renamed from: g */
    private final boolean[] f19945g;

    /* renamed from: h */
    private final T f19946h;

    /* renamed from: i */
    private final AbstractC6589y.AbstractC6590a<C6363f<T>> f19947i;

    /* renamed from: j */
    private final AbstractC6568t.C6569a f19948j;

    /* renamed from: k */
    private final int f19949k;

    /* renamed from: l */
    private final Loader f19950l = new Loader("Loader:ChunkSampleStream");

    /* renamed from: m */
    private final C6362e f19951m = new C6362e();

    /* renamed from: n */
    private final ArrayList<AbstractC6356a> f19952n = new ArrayList<>();

    /* renamed from: o */
    private final List<AbstractC6356a> f19953o = Collections.unmodifiableList(this.f19952n);

    /* renamed from: p */
    private final C6585w f19954p;

    /* renamed from: q */
    private final C6585w[] f19955q;

    /* renamed from: r */
    private final C6357b f19956r;

    /* renamed from: s */
    private Format f19957s;
    @AbstractC0209ag

    /* renamed from: t */
    private AbstractC6365b<T> f19958t;

    /* renamed from: u */
    private long f19959u;

    /* renamed from: v */
    private long f19960v;

    /* renamed from: com.google.android.exoplayer2.source.a.f$b */
    /* loaded from: classes4.dex */
    public interface AbstractC6365b<T extends AbstractC6366g> {
        /* renamed from: a */
        void mo49406a(C6363f<T> fVar);
    }

    public C6363f(int i, int[] iArr, Format[] formatArr, T t, AbstractC6589y.AbstractC6590a<C6363f<T>> aVar, AbstractC6750b bVar, long j, int i2, AbstractC6568t.C6569a aVar2) {
        this.f19940a = i;
        this.f19943e = iArr;
        this.f19944f = formatArr;
        this.f19946h = t;
        this.f19947i = aVar;
        this.f19948j = aVar2;
        this.f19949k = i2;
        int i3 = 0;
        int length = iArr == null ? 0 : iArr.length;
        this.f19955q = new C6585w[length];
        this.f19945g = new boolean[length];
        int i4 = length + 1;
        int[] iArr2 = new int[i4];
        C6585w[] wVarArr = new C6585w[i4];
        this.f19954p = new C6585w(bVar);
        iArr2[0] = i;
        wVarArr[0] = this.f19954p;
        while (i3 < length) {
            C6585w wVar = new C6585w(bVar);
            this.f19955q[i3] = wVar;
            int i5 = i3 + 1;
            wVarArr[i5] = wVar;
            iArr2[i5] = iArr[i3];
            i3 = i5;
        }
        this.f19956r = new C6357b(iArr2, wVarArr);
        this.f19959u = j;
        this.f19960v = j;
    }

    /* renamed from: a */
    public void m49611a(long j, boolean z) {
        int e = this.f19954p.m48790e();
        this.f19954p.m48810a(j, z, true);
        int e2 = this.f19954p.m48790e();
        if (e2 > e) {
            long j2 = this.f19954p.m48784j();
            int i = 0;
            while (true) {
                C6585w[] wVarArr = this.f19955q;
                if (i < wVarArr.length) {
                    wVarArr[i].m48810a(j2, z, this.f19945g[i]);
                    i++;
                } else {
                    m49604b(e2);
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public C6363f<T>.C6364a m49613a(long j, int i) {
        for (int i2 = 0; i2 < this.f19955q.length; i2++) {
            if (this.f19943e[i2] == i) {
                C6808a.m47822b(!this.f19945g[i2]);
                this.f19945g[i2] = true;
                this.f19955q[i2].m48783k();
                this.f19955q[i2].m48796b(j, true, true);
                return new C6364a(this, this.f19955q[i2], i2);
            }
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public T m49616a() {
        return this.f19946h;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: d */
    public long mo48769d() {
        if (this.f19942c) {
            return Long.MIN_VALUE;
        }
        if (m49594h()) {
            return this.f19959u;
        }
        long j = this.f19960v;
        AbstractC6356a i = m49593i();
        if (!i.mo49196g()) {
            if (this.f19952n.size() > 1) {
                ArrayList<AbstractC6356a> arrayList = this.f19952n;
                i = arrayList.get(arrayList.size() - 2);
            } else {
                i = null;
            }
        }
        if (i != null) {
            j = Math.max(j, i.f19922h);
        }
        return Math.max(j, this.f19954p.m48785i());
    }

    /* renamed from: a */
    public long m49612a(long j, C5954ad adVar) {
        return this.f19946h.mo48947a(j, adVar);
    }

    /* renamed from: b */
    public void m49602b(long j) {
        boolean z;
        C6585w[] wVarArr;
        this.f19960v = j;
        this.f19954p.m48783k();
        if (m49594h()) {
            z = false;
        } else {
            AbstractC6356a aVar = null;
            int i = 0;
            while (true) {
                if (i >= this.f19952n.size()) {
                    break;
                }
                AbstractC6356a aVar2 = this.f19952n.get(i);
                long j2 = aVar2.f19921g;
                if (j2 == j && aVar2.f19910a == C6011c.f17743b) {
                    aVar = aVar2;
                    break;
                } else if (j2 > j) {
                    break;
                } else {
                    i++;
                }
            }
            if (aVar != null) {
                z = this.f19954p.m48794c(aVar.m49628a(0));
                this.f19941b = Long.MIN_VALUE;
            } else {
                z = this.f19954p.m48796b(j, true, (j > mo48768e() ? 1 : (j == mo48768e() ? 0 : -1)) < 0) != -1;
                this.f19941b = this.f19960v;
            }
        }
        if (z) {
            for (C6585w wVar : this.f19955q) {
                wVar.m48783k();
                wVar.m48796b(j, true, false);
            }
            return;
        }
        this.f19959u = j;
        this.f19942c = false;
        this.f19952n.clear();
        if (this.f19950l.m48073b()) {
            this.f19950l.m48071c();
            return;
        }
        this.f19954p.m48815a();
        for (C6585w wVar2 : this.f19955q) {
            wVar2.m48815a();
        }
    }

    /* renamed from: f */
    public void m49595f() {
        m49606a((AbstractC6365b) null);
    }

    /* renamed from: a */
    public void m49606a(@AbstractC0209ag AbstractC6365b<T> bVar) {
        this.f19958t = bVar;
        this.f19954p.m48781m();
        for (C6585w wVar : this.f19955q) {
            wVar.m48781m();
        }
        this.f19950l.m48077a(this);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC6742d
    /* renamed from: g */
    public void mo48060g() {
        this.f19954p.m48815a();
        for (C6585w wVar : this.f19955q) {
            wVar.m48815a();
        }
        AbstractC6365b<T> bVar = this.f19958t;
        if (bVar != null) {
            bVar.mo49406a(this);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6588x
    /* renamed from: b */
    public boolean mo48773b() {
        return this.f19942c || (!m49594h() && this.f19954p.m48792d());
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6588x
    /* renamed from: c */
    public void mo48772c() throws IOException {
        this.f19950l.mo47860a();
        if (!this.f19950l.m48073b()) {
            this.f19946h.mo48949a();
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6588x
    /* renamed from: a */
    public int mo48775a(C6300n nVar, C6033e eVar, boolean z) {
        if (m49594h()) {
            return -3;
        }
        int a = this.f19954p.m48804a(nVar, eVar, z, this.f19942c, this.f19941b);
        if (a == -4) {
            m49614a(this.f19954p.m48788f(), 1);
        }
        return a;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6588x
    /* renamed from: a_ */
    public int mo48774a_(long j) {
        int i = 0;
        if (m49594h()) {
            return 0;
        }
        if (!this.f19942c || j <= this.f19954p.m48785i()) {
            int b = this.f19954p.m48796b(j, true, true);
            if (b != -1) {
                i = b;
            }
        } else {
            i = this.f19954p.m48780n();
        }
        if (i > 0) {
            m49614a(this.f19954p.m48788f(), i);
        }
        return i;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo48069a(AbstractC6358c cVar, long j, long j2) {
        this.f19946h.mo48944a(cVar);
        this.f19948j.m48864a(cVar.f19916b, cVar.f19917c, this.f19940a, cVar.f19918d, cVar.f19919e, cVar.f19920f, cVar.f19921g, cVar.f19922h, j, j2, cVar.mo49197e());
        this.f19947i.mo48767a(this);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo48067a(AbstractC6358c cVar, long j, long j2, boolean z) {
        this.f19948j.m48856b(cVar.f19916b, cVar.f19917c, this.f19940a, cVar.f19918d, cVar.f19919e, cVar.f19920f, cVar.f19921g, cVar.f19922h, j, j2, cVar.mo49197e());
        if (!z) {
            this.f19954p.m48815a();
            for (C6585w wVar : this.f19955q) {
                wVar.m48815a();
            }
            this.f19947i.mo48767a(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0081 A[RETURN] */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int mo48068a(com.google.android.exoplayer2.source.p204a.AbstractC6358c r24, long r25, long r27, java.io.IOException r29) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            long r17 = r24.mo49197e()
            boolean r2 = r23.m49610a(r24)
            java.util.ArrayList<com.google.android.exoplayer2.source.a.a> r3 = r0.f19952n
            int r3 = r3.size()
            r4 = 1
            int r3 = r3 - r4
            r21 = 0
            r5 = 0
            int r7 = (r17 > r5 ? 1 : (r17 == r5 ? 0 : -1))
            if (r7 == 0) goto L27
            if (r2 == 0) goto L27
            boolean r5 = r0.m49615a(r3)
            if (r5 != 0) goto L25
            goto L27
        L25:
            r5 = 0
            goto L28
        L27:
            r5 = 1
        L28:
            T extends com.google.android.exoplayer2.source.a.g r6 = r0.f19946h
            r15 = r29
            boolean r6 = r6.mo48943a(r1, r5, r15)
            if (r6 == 0) goto L59
            if (r5 != 0) goto L3c
            java.lang.String r2 = "ChunkSampleStream"
            java.lang.String r3 = "Ignoring attempt to cancel non-cancelable load."
            android.util.Log.w(r2, r3)
            goto L59
        L3c:
            if (r2 == 0) goto L56
            com.google.android.exoplayer2.source.a.a r2 = r0.m49598d(r3)
            if (r2 != r1) goto L46
            r2 = 1
            goto L47
        L46:
            r2 = 0
        L47:
            com.google.android.exoplayer2.util.C6808a.m47822b(r2)
            java.util.ArrayList<com.google.android.exoplayer2.source.a.a> r2 = r0.f19952n
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L56
            long r2 = r0.f19960v
            r0.f19959u = r2
        L56:
            r22 = 1
            goto L5b
        L59:
            r22 = 0
        L5b:
            com.google.android.exoplayer2.source.t$a r2 = r0.f19948j
            com.google.android.exoplayer2.upstream.j r3 = r1.f19916b
            int r4 = r1.f19917c
            int r5 = r0.f19940a
            com.google.android.exoplayer2.Format r6 = r1.f19918d
            int r7 = r1.f19919e
            java.lang.Object r8 = r1.f19920f
            long r9 = r1.f19921g
            long r11 = r1.f19922h
            r13 = r25
            r15 = r27
            r19 = r29
            r20 = r22
            r2.m48863a(r3, r4, r5, r6, r7, r8, r9, r11, r13, r15, r17, r19, r20)
            if (r22 == 0) goto L81
            com.google.android.exoplayer2.source.y$a<com.google.android.exoplayer2.source.a.f<T extends com.google.android.exoplayer2.source.a.g>> r1 = r0.f19947i
            r1.mo48767a(r0)
            r1 = 2
            return r1
        L81:
            return r21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.p204a.C6363f.mo48068a(com.google.android.exoplayer2.source.a.c, long, long, java.io.IOException):int");
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: c */
    public boolean mo48770c(long j) {
        long j2;
        AbstractC6356a aVar;
        boolean z = false;
        if (this.f19942c || this.f19950l.m48073b()) {
            return false;
        }
        boolean h = m49594h();
        if (h) {
            aVar = null;
            j2 = this.f19959u;
        } else {
            aVar = m49593i();
            j2 = aVar.f19922h;
        }
        this.f19946h.mo48942a(aVar, j, j2, this.f19951m);
        boolean z2 = this.f19951m.f19938b;
        AbstractC6358c cVar = this.f19951m.f19937a;
        this.f19951m.m49617a();
        if (z2) {
            this.f19959u = C6011c.f17743b;
            this.f19942c = true;
            return true;
        } else if (cVar == null) {
            return false;
        } else {
            if (m49610a(cVar)) {
                AbstractC6356a aVar2 = (AbstractC6356a) cVar;
                if (h) {
                    if (aVar2.f19921g == this.f19959u) {
                        z = true;
                    }
                    this.f19941b = z ? Long.MIN_VALUE : this.f19959u;
                    this.f19959u = C6011c.f17743b;
                }
                aVar2.m49627a(this.f19956r);
                this.f19952n.add(aVar2);
            }
            this.f19948j.m48865a(cVar.f19916b, cVar.f19917c, this.f19940a, cVar.f19918d, cVar.f19919e, cVar.f19920f, cVar.f19921g, cVar.f19922h, this.f19950l.m48078a(cVar, this, this.f19949k));
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: e */
    public long mo48768e() {
        if (m49594h()) {
            return this.f19959u;
        }
        if (this.f19942c) {
            return Long.MIN_VALUE;
        }
        return m49593i().f19922h;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: a */
    public void mo48771a(long j) {
        int size;
        int a;
        if (!this.f19950l.m48073b() && !m49594h() && (size = this.f19952n.size()) > (a = this.f19946h.mo48946a(j, this.f19953o))) {
            while (true) {
                if (a >= size) {
                    a = size;
                    break;
                } else if (!m49615a(a)) {
                    break;
                } else {
                    a++;
                }
            }
            if (a != size) {
                long j2 = m49593i().f19922h;
                AbstractC6356a d = m49598d(a);
                if (this.f19952n.isEmpty()) {
                    this.f19959u = this.f19960v;
                }
                this.f19942c = false;
                this.f19948j.m48875a(this.f19940a, d.f19921g, j2);
            }
        }
    }

    /* renamed from: a */
    private boolean m49610a(AbstractC6358c cVar) {
        return cVar instanceof AbstractC6356a;
    }

    /* renamed from: a */
    private boolean m49615a(int i) {
        int f;
        AbstractC6356a aVar = this.f19952n.get(i);
        if (this.f19954p.m48788f() > aVar.m49628a(0)) {
            return true;
        }
        int i2 = 0;
        do {
            C6585w[] wVarArr = this.f19955q;
            if (i2 >= wVarArr.length) {
                return false;
            }
            f = wVarArr[i2].m48788f();
            i2++;
        } while (f <= aVar.m49628a(i2));
        return true;
    }

    /* renamed from: h */
    boolean m49594h() {
        return this.f19959u != C6011c.f17743b;
    }

    /* renamed from: b */
    private void m49604b(int i) {
        int b = m49603b(i, 0);
        if (b > 0) {
            C6812ad.m47770a((List) this.f19952n, 0, b);
        }
    }

    /* renamed from: a */
    private void m49614a(int i, int i2) {
        int b = m49603b(i - i2, 0);
        int b2 = i2 == 1 ? b : m49603b(i - 1, b);
        while (b <= b2) {
            m49600c(b);
            b++;
        }
    }

    /* renamed from: c */
    private void m49600c(int i) {
        AbstractC6356a aVar = this.f19952n.get(i);
        Format format = aVar.f19918d;
        if (!format.equals(this.f19957s)) {
            this.f19948j.m48874a(this.f19940a, format, aVar.f19919e, aVar.f19920f, aVar.f19921g);
        }
        this.f19957s = format;
    }

    /* renamed from: b */
    private int m49603b(int i, int i2) {
        do {
            i2++;
            if (i2 >= this.f19952n.size()) {
                return this.f19952n.size() - 1;
            }
        } while (this.f19952n.get(i2).m49628a(0) <= i);
        return i2 - 1;
    }

    /* renamed from: i */
    private AbstractC6356a m49593i() {
        ArrayList<AbstractC6356a> arrayList = this.f19952n;
        return arrayList.get(arrayList.size() - 1);
    }

    /* renamed from: d */
    private AbstractC6356a m49598d(int i) {
        AbstractC6356a aVar = this.f19952n.get(i);
        ArrayList<AbstractC6356a> arrayList = this.f19952n;
        C6812ad.m47770a((List) arrayList, i, arrayList.size());
        int i2 = 0;
        this.f19954p.m48798b(aVar.m49628a(0));
        while (true) {
            C6585w[] wVarArr = this.f19955q;
            if (i2 >= wVarArr.length) {
                return aVar;
            }
            C6585w wVar = wVarArr[i2];
            i2++;
            wVar.m48798b(aVar.m49628a(i2));
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.a.f$a */
    /* loaded from: classes4.dex */
    public final class C6364a implements AbstractC6588x {

        /* renamed from: a */
        public final C6363f<T> f19961a;

        /* renamed from: c */
        private final C6585w f19963c;

        /* renamed from: d */
        private final int f19964d;

        /* renamed from: e */
        private boolean f19965e;

        @Override // com.google.android.exoplayer2.source.AbstractC6588x
        /* renamed from: c */
        public void mo48772c() throws IOException {
        }

        public C6364a(C6363f<T> fVar, C6585w wVar, int i) {
            this.f19961a = fVar;
            this.f19963c = wVar;
            this.f19964d = i;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6588x
        /* renamed from: b */
        public boolean mo48773b() {
            return C6363f.this.f19942c || (!C6363f.this.m49594h() && this.f19963c.m48792d());
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6588x
        /* renamed from: a_ */
        public int mo48774a_(long j) {
            int i;
            if (!C6363f.this.f19942c || j <= this.f19963c.m48785i()) {
                i = this.f19963c.m48796b(j, true, true);
                if (i == -1) {
                    i = 0;
                }
            } else {
                i = this.f19963c.m48780n();
            }
            if (i > 0) {
                m49591d();
            }
            return i;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6588x
        /* renamed from: a */
        public int mo48775a(C6300n nVar, C6033e eVar, boolean z) {
            if (C6363f.this.m49594h()) {
                return -3;
            }
            int a = this.f19963c.m48804a(nVar, eVar, z, C6363f.this.f19942c, C6363f.this.f19941b);
            if (a == -4) {
                m49591d();
            }
            return a;
        }

        /* renamed from: a */
        public void m49592a() {
            C6808a.m47822b(C6363f.this.f19945g[this.f19964d]);
            C6363f.this.f19945g[this.f19964d] = false;
        }

        /* renamed from: d */
        private void m49591d() {
            if (!this.f19965e) {
                C6363f.this.f19948j.m48874a(C6363f.this.f19943e[this.f19964d], C6363f.this.f19944f[this.f19964d], 0, (Object) null, C6363f.this.f19960v);
                this.f19965e = true;
            }
        }
    }
}
