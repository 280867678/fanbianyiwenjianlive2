package com.google.android.exoplayer2.source.dash;

import android.os.SystemClock;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.C5954ad;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.AbstractC6138e;
import com.google.android.exoplayer2.extractor.AbstractC6199m;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.C6088a;
import com.google.android.exoplayer2.extractor.mp4.C6215d;
import com.google.android.exoplayer2.extractor.p198b.C6098d;
import com.google.android.exoplayer2.extractor.p201e.C6139a;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.dash.AbstractC6428b;
import com.google.android.exoplayer2.source.dash.C6456j;
import com.google.android.exoplayer2.source.dash.p205a.AbstractC6414h;
import com.google.android.exoplayer2.source.dash.p205a.C6406a;
import com.google.android.exoplayer2.source.dash.p205a.C6407b;
import com.google.android.exoplayer2.source.dash.p205a.C6413g;
import com.google.android.exoplayer2.source.p204a.AbstractC6358c;
import com.google.android.exoplayer2.source.p204a.AbstractC6371l;
import com.google.android.exoplayer2.source.p204a.C6359d;
import com.google.android.exoplayer2.source.p204a.C6362e;
import com.google.android.exoplayer2.source.p204a.C6367h;
import com.google.android.exoplayer2.source.p204a.C6368i;
import com.google.android.exoplayer2.source.p204a.C6370k;
import com.google.android.exoplayer2.source.p204a.C6372m;
import com.google.android.exoplayer2.trackselection.AbstractC6687f;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.AbstractC6798s;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6828n;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.h */
/* loaded from: classes4.dex */
public class C6452h implements AbstractC6428b {

    /* renamed from: a */
    protected final C6454b[] f20304a;

    /* renamed from: b */
    private final AbstractC6798s f20305b;

    /* renamed from: c */
    private final int[] f20306c;

    /* renamed from: d */
    private final AbstractC6687f f20307d;

    /* renamed from: e */
    private final int f20308e;

    /* renamed from: f */
    private final AbstractC6782h f20309f;

    /* renamed from: g */
    private final long f20310g;

    /* renamed from: h */
    private final int f20311h;
    @AbstractC0209ag

    /* renamed from: i */
    private final C6456j.C6459c f20312i;

    /* renamed from: j */
    private C6407b f20313j;

    /* renamed from: k */
    private int f20314k;

    /* renamed from: l */
    private IOException f20315l;

    /* renamed from: m */
    private boolean f20316m;

    /* renamed from: n */
    private long f20317n = C6011c.f17743b;

    /* renamed from: com.google.android.exoplayer2.source.dash.h$a */
    /* loaded from: classes4.dex */
    public static final class C6453a implements AbstractC6428b.AbstractC6429a {

        /* renamed from: a */
        private final AbstractC6782h.AbstractC6783a f20318a;

        /* renamed from: b */
        private final int f20319b;

        public C6453a(AbstractC6782h.AbstractC6783a aVar) {
            this(aVar, 1);
        }

        public C6453a(AbstractC6782h.AbstractC6783a aVar, int i) {
            this.f20318a = aVar;
            this.f20319b = i;
        }

        @Override // com.google.android.exoplayer2.source.dash.AbstractC6428b.AbstractC6429a
        /* renamed from: a */
        public AbstractC6428b mo49320a(AbstractC6798s sVar, C6407b bVar, int i, int[] iArr, AbstractC6687f fVar, int i2, long j, boolean z, boolean z2, @AbstractC0209ag C6456j.C6459c cVar) {
            return new C6452h(sVar, bVar, i, iArr, fVar, i2, this.f20318a.mo47852a(), j, this.f20319b, z, z2, cVar);
        }
    }

    public C6452h(AbstractC6798s sVar, C6407b bVar, int i, int[] iArr, AbstractC6687f fVar, int i2, AbstractC6782h hVar, long j, int i3, boolean z, boolean z2, @AbstractC0209ag C6456j.C6459c cVar) {
        this.f20305b = sVar;
        this.f20313j = bVar;
        this.f20306c = iArr;
        this.f20307d = fVar;
        this.f20308e = i2;
        this.f20309f = hVar;
        this.f20314k = i;
        this.f20310g = j;
        this.f20311h = i3;
        this.f20312i = cVar;
        long c = bVar.m49502c(i);
        ArrayList<AbstractC6414h> b = m49322b();
        this.f20304a = new C6454b[fVar.mo48325g()];
        for (int i4 = 0; i4 < this.f20304a.length; i4++) {
            this.f20304a[i4] = new C6454b(c, i2, b.get(fVar.mo48331b(i4)), z, z2, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.p204a.AbstractC6366g
    /* renamed from: a */
    public long mo48947a(long j, C5954ad adVar) {
        C6454b[] bVarArr;
        for (C6454b bVar : this.f20304a) {
            if (bVar.f20322c != null) {
                long c = bVar.m49312c(j);
                long a = bVar.m49318a(c);
                return C6812ad.m47793a(j, adVar, a, (a >= j || c >= ((long) (bVar.m49315b() + (-1)))) ? a : bVar.m49318a(c + 1));
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC6428b
    /* renamed from: a */
    public void mo49326a(C6407b bVar, int i) {
        try {
            this.f20313j = bVar;
            this.f20314k = i;
            long c = this.f20313j.m49502c(this.f20314k);
            ArrayList<AbstractC6414h> b = m49322b();
            for (int i2 = 0; i2 < this.f20304a.length; i2++) {
                this.f20304a[i2].m49317a(c, b.get(this.f20307d.mo48331b(i2)));
            }
        } catch (BehindLiveWindowException e) {
            this.f20315l = e;
        }
    }

    @Override // com.google.android.exoplayer2.source.p204a.AbstractC6366g
    /* renamed from: a */
    public void mo48949a() throws IOException {
        IOException iOException = this.f20315l;
        if (iOException == null) {
            this.f20305b.mo47860a();
            return;
        }
        throw iOException;
    }

    @Override // com.google.android.exoplayer2.source.p204a.AbstractC6366g
    /* renamed from: a */
    public int mo48946a(long j, List<? extends AbstractC6371l> list) {
        if (this.f20315l != null || this.f20307d.mo48325g() < 2) {
            return list.size();
        }
        return this.f20307d.mo48334a(j, list);
    }

    @Override // com.google.android.exoplayer2.source.p204a.AbstractC6366g
    /* renamed from: a */
    public void mo48942a(AbstractC6371l lVar, long j, long j2, C6362e eVar) {
        long j3;
        long j4;
        boolean z;
        if (this.f20315l == null) {
            long j5 = j2 - j;
            long a = m49327a(j);
            long b = C6011c.m50781b(this.f20313j.f20115a) + C6011c.m50781b(this.f20313j.m49506a(this.f20314k).f20148b) + j2;
            C6456j.C6459c cVar = this.f20312i;
            if (cVar == null || !cVar.m49283a(b)) {
                this.f20307d.mo48335a(j, j5, a);
                C6454b bVar = this.f20304a[this.f20307d.mo48339a()];
                if (bVar.f20320a != null) {
                    AbstractC6414h hVar = bVar.f20321b;
                    C6413g c = bVar.f20320a.m49620c() == null ? hVar.m49440c() : null;
                    C6413g d = bVar.f20322c == null ? hVar.mo49438d() : null;
                    if (!(c == null && d == null)) {
                        eVar.f19937a = m49323a(bVar, this.f20309f, this.f20307d.mo48324h(), this.f20307d.mo48332b(), this.f20307d.mo48330c(), c, d);
                        return;
                    }
                }
                int b2 = bVar.m49315b();
                if (b2 == 0) {
                    eVar.f19938b = !this.f20313j.f20118d || this.f20314k < this.f20313j.m49507a() - 1;
                    return;
                }
                long a2 = bVar.m49319a();
                if (b2 == -1) {
                    long c2 = (m49321c() - C6011c.m50781b(this.f20313j.f20115a)) - C6011c.m50781b(this.f20313j.m49506a(this.f20314k).f20148b);
                    if (this.f20313j.f20120f != C6011c.f17743b) {
                        a2 = Math.max(a2, bVar.m49312c(c2 - C6011c.m50781b(this.f20313j.f20120f)));
                    }
                    j3 = bVar.m49312c(c2);
                } else {
                    j3 = b2 + a2;
                }
                long j6 = j3 - 1;
                long j7 = a2;
                m49325a(bVar, j6);
                if (lVar == null) {
                    j4 = C6812ad.m47794a(bVar.m49312c(j2), j7, j6);
                } else {
                    j4 = lVar.mo49585f();
                    if (j4 < j7) {
                        this.f20315l = new BehindLiveWindowException();
                        return;
                    }
                }
                long j8 = j4;
                if (j8 > j6 || (this.f20316m && j8 >= j6)) {
                    if (this.f20313j.f20118d) {
                        z = true;
                        if (this.f20314k >= this.f20313j.m49507a() - 1) {
                            z = false;
                        }
                    } else {
                        z = true;
                    }
                    eVar.f19938b = z;
                    return;
                }
                eVar.f19937a = m49324a(bVar, this.f20309f, this.f20308e, this.f20307d.mo48324h(), this.f20307d.mo48332b(), this.f20307d.mo48330c(), j8, (int) Math.min(this.f20311h, (j6 - j8) + 1), lVar == null ? j2 : -9223372036854775807L);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.p204a.AbstractC6366g
    /* renamed from: a */
    public void mo48944a(AbstractC6358c cVar) {
        AbstractC6199m b;
        if (cVar instanceof C6370k) {
            C6454b bVar = this.f20304a[this.f20307d.mo48333a(((C6370k) cVar).f19918d)];
            if (bVar.f20322c == null && (b = bVar.f20320a.m49621b()) != null) {
                bVar.f20322c = new C6451g((C6088a) b, bVar.f20321b.f20160f);
            }
        }
        C6456j.C6459c cVar2 = this.f20312i;
        if (cVar2 != null) {
            cVar2.m49280a(cVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.p204a.AbstractC6366g
    /* renamed from: a */
    public boolean mo48943a(AbstractC6358c cVar, boolean z, Exception exc) {
        C6454b bVar;
        int b;
        if (!z) {
            return false;
        }
        C6456j.C6459c cVar2 = this.f20312i;
        if (cVar2 != null && cVar2.m49278b(cVar)) {
            return true;
        }
        if (!this.f20313j.f20118d && (cVar instanceof AbstractC6371l) && (exc instanceof HttpDataSource.InvalidResponseCodeException) && ((HttpDataSource.InvalidResponseCodeException) exc).responseCode == 404 && (b = (bVar = this.f20304a[this.f20307d.mo48333a(cVar.f19918d)]).m49315b()) != -1 && b != 0) {
            if (((AbstractC6371l) cVar).mo49585f() > (bVar.m49319a() + b) - 1) {
                this.f20316m = true;
                return true;
            }
        }
        AbstractC6687f fVar = this.f20307d;
        return C6367h.m49590a(fVar, fVar.mo48333a(cVar.f19918d), exc);
    }

    /* renamed from: b */
    private ArrayList<AbstractC6414h> m49322b() {
        List<C6406a> list = this.f20313j.m49506a(this.f20314k).f20149c;
        ArrayList<AbstractC6414h> arrayList = new ArrayList<>();
        for (int i : this.f20306c) {
            arrayList.addAll(list.get(i).f20112d);
        }
        return arrayList;
    }

    /* renamed from: a */
    private void m49325a(C6454b bVar, long j) {
        this.f20317n = this.f20313j.f20118d ? bVar.m49314b(j) : C6011c.f17743b;
    }

    /* renamed from: c */
    private long m49321c() {
        long currentTimeMillis;
        if (this.f20310g != 0) {
            currentTimeMillis = SystemClock.elapsedRealtime() + this.f20310g;
        } else {
            currentTimeMillis = System.currentTimeMillis();
        }
        return currentTimeMillis * 1000;
    }

    /* renamed from: a */
    private long m49327a(long j) {
        return this.f20313j.f20118d && (this.f20317n > C6011c.f17743b ? 1 : (this.f20317n == C6011c.f17743b ? 0 : -1)) != 0 ? this.f20317n - j : C6011c.f17743b;
    }

    /* renamed from: a */
    protected static AbstractC6358c m49323a(C6454b bVar, AbstractC6782h hVar, Format format, int i, Object obj, C6413g gVar, C6413g gVar2) {
        String str = bVar.f20321b.f20159e;
        if (gVar != null && (gVar2 = gVar.m49446a(gVar2, str)) == null) {
            gVar2 = gVar;
        }
        return new C6370k(hVar, new C6785j(gVar2.m49445a(str), gVar2.f20151a, gVar2.f20152b, bVar.f20321b.mo49436f()), format, i, obj, bVar.f20320a);
    }

    /* renamed from: a */
    protected static AbstractC6358c m49324a(C6454b bVar, AbstractC6782h hVar, int i, Format format, int i2, Object obj, long j, int i3, long j2) {
        AbstractC6414h hVar2 = bVar.f20321b;
        long a = bVar.m49318a(j);
        C6413g d = bVar.m49311d(j);
        String str = hVar2.f20159e;
        if (bVar.f20320a == null) {
            return new C6372m(hVar, new C6785j(d.m49445a(str), d.f20151a, d.f20152b, hVar2.mo49436f()), format, i2, obj, a, bVar.m49314b(j), j, i, format);
        }
        int i4 = 1;
        C6413g gVar = d;
        int i5 = 1;
        while (i4 < i3) {
            C6413g a2 = gVar.m49446a(bVar.m49311d(i4 + j), str);
            if (a2 == null) {
                break;
            }
            i5++;
            i4++;
            gVar = a2;
        }
        return new C6368i(hVar, new C6785j(gVar.m49445a(str), gVar.f20151a, gVar.f20152b, hVar2.mo49436f()), format, i2, obj, a, bVar.m49314b((i5 + j) - 1), j2, j, i5, -hVar2.f20160f, bVar.f20320a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.exoplayer2.source.dash.h$b */
    /* loaded from: classes4.dex */
    public static final class C6454b {

        /* renamed from: a */
        final C6359d f20320a;

        /* renamed from: b */
        public AbstractC6414h f20321b;

        /* renamed from: c */
        public AbstractC6449e f20322c;

        /* renamed from: d */
        private long f20323d;

        /* renamed from: e */
        private long f20324e;

        C6454b(long j, int i, AbstractC6414h hVar, boolean z, boolean z2, AbstractC6234o oVar) {
            AbstractC6138e eVar;
            List list;
            this.f20323d = j;
            this.f20321b = hVar;
            String str = hVar.f20158d.f17198g;
            if (m49313b(str)) {
                this.f20320a = null;
            } else {
                if (C6828n.f22564ad.equals(str)) {
                    eVar = new C6139a(hVar.f20158d);
                } else if (m49316a(str)) {
                    eVar = new C6098d(1);
                } else {
                    int i2 = z ? 4 : 0;
                    if (z2) {
                        list = Collections.singletonList(Format.m51139a(null, C6828n.f22556W, 0, null));
                    } else {
                        list = Collections.emptyList();
                    }
                    eVar = new C6215d(i2, null, null, null, list, oVar);
                }
                this.f20320a = new C6359d(eVar, i, hVar.f20158d);
            }
            this.f20322c = hVar.mo49437e();
        }

        /* renamed from: a */
        void m49317a(long j, AbstractC6414h hVar) throws BehindLiveWindowException {
            int c;
            AbstractC6449e e = this.f20321b.mo49437e();
            AbstractC6449e e2 = hVar.mo49437e();
            this.f20323d = j;
            this.f20321b = hVar;
            if (e != null) {
                this.f20322c = e2;
                if (e.mo49331b() && (c = e.mo49328c(this.f20323d)) != 0) {
                    long a = (e.mo49334a() + c) - 1;
                    long a2 = e.mo49333a(a) + e.mo49329b(a, this.f20323d);
                    long a3 = e2.mo49334a();
                    long a4 = e2.mo49333a(a3);
                    if (a2 == a4) {
                        this.f20324e += (a + 1) - a3;
                    } else if (a2 >= a4) {
                        this.f20324e += e.mo49332a(a4, this.f20323d) - a3;
                    } else {
                        throw new BehindLiveWindowException();
                    }
                }
            }
        }

        /* renamed from: a */
        public long m49319a() {
            return this.f20322c.mo49334a() + this.f20324e;
        }

        /* renamed from: b */
        public int m49315b() {
            return this.f20322c.mo49328c(this.f20323d);
        }

        /* renamed from: a */
        public long m49318a(long j) {
            return this.f20322c.mo49333a(j - this.f20324e);
        }

        /* renamed from: b */
        public long m49314b(long j) {
            return m49318a(j) + this.f20322c.mo49329b(j - this.f20324e, this.f20323d);
        }

        /* renamed from: c */
        public long m49312c(long j) {
            return this.f20322c.mo49332a(j, this.f20323d) + this.f20324e;
        }

        /* renamed from: d */
        public C6413g m49311d(long j) {
            return this.f20322c.mo49330b(j - this.f20324e);
        }

        /* renamed from: a */
        private static boolean m49316a(String str) {
            return str.startsWith(C6828n.f22577f) || str.startsWith(C6828n.f22590s) || str.startsWith(C6828n.f22551R);
        }

        /* renamed from: b */
        private static boolean m49313b(String str) {
            return C6828n.m47653c(str) || C6828n.f22559Z.equals(str);
        }
    }
}
