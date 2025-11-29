package com.google.android.exoplayer2.source.hls;

import android.os.Handler;
import android.util.Log;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.C6300n;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6199m;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.C6114d;
import com.google.android.exoplayer2.p194c.C6033e;
import com.google.android.exoplayer2.source.AbstractC6568t;
import com.google.android.exoplayer2.source.AbstractC6588x;
import com.google.android.exoplayer2.source.AbstractC6589y;
import com.google.android.exoplayer2.source.C6585w;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.hls.C6483e;
import com.google.android.exoplayer2.source.hls.playlist.C6507b;
import com.google.android.exoplayer2.source.p204a.AbstractC6358c;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6828n;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.source.hls.m */
/* loaded from: classes4.dex */
public final class C6496m implements AbstractC6187g, C6585w.AbstractC6587b, AbstractC6589y, Loader.AbstractC6739a<AbstractC6358c>, Loader.AbstractC6742d {

    /* renamed from: a */
    public static final int f20527a = -1;

    /* renamed from: b */
    public static final int f20528b = -2;

    /* renamed from: c */
    public static final int f20529c = -3;

    /* renamed from: d */
    private static final String f20530d = "HlsSampleStreamWrapper";

    /* renamed from: e */
    private static final int f20531e = 0;

    /* renamed from: f */
    private static final int f20532f = 1;

    /* renamed from: g */
    private static final int f20533g = 2;

    /* renamed from: h */
    private static final int f20534h = 3;

    /* renamed from: A */
    private boolean f20535A;

    /* renamed from: C */
    private boolean f20537C;

    /* renamed from: D */
    private boolean f20538D;

    /* renamed from: E */
    private int f20539E;

    /* renamed from: F */
    private Format f20540F;

    /* renamed from: G */
    private boolean f20541G;

    /* renamed from: H */
    private TrackGroupArray f20542H;

    /* renamed from: I */
    private TrackGroupArray f20543I;

    /* renamed from: J */
    private int[] f20544J;

    /* renamed from: K */
    private int f20545K;

    /* renamed from: L */
    private boolean f20546L;

    /* renamed from: O */
    private long f20549O;

    /* renamed from: P */
    private long f20550P;

    /* renamed from: Q */
    private boolean f20551Q;

    /* renamed from: R */
    private boolean f20552R;

    /* renamed from: S */
    private boolean f20553S;

    /* renamed from: T */
    private boolean f20554T;

    /* renamed from: U */
    private long f20555U;

    /* renamed from: V */
    private int f20556V;

    /* renamed from: i */
    private final int f20557i;

    /* renamed from: j */
    private final AbstractC6499a f20558j;

    /* renamed from: k */
    private final C6483e f20559k;

    /* renamed from: l */
    private final AbstractC6750b f20560l;

    /* renamed from: m */
    private final Format f20561m;

    /* renamed from: n */
    private final int f20562n;

    /* renamed from: p */
    private final AbstractC6568t.C6569a f20564p;

    /* renamed from: y */
    private boolean f20573y;

    /* renamed from: o */
    private final Loader f20563o = new Loader("Loader:HlsSampleStreamWrapper");

    /* renamed from: q */
    private final C6483e.C6485b f20565q = new C6483e.C6485b();

    /* renamed from: x */
    private int[] f20572x = new int[0];

    /* renamed from: z */
    private int f20574z = -1;

    /* renamed from: B */
    private int f20536B = -1;

    /* renamed from: w */
    private C6585w[] f20571w = new C6585w[0];

    /* renamed from: N */
    private boolean[] f20548N = new boolean[0];

    /* renamed from: M */
    private boolean[] f20547M = new boolean[0];

    /* renamed from: r */
    private final ArrayList<C6490i> f20566r = new ArrayList<>();

    /* renamed from: v */
    private final ArrayList<C6495l> f20570v = new ArrayList<>();

    /* renamed from: s */
    private final Runnable f20567s = new Runnable() { // from class: com.google.android.exoplayer2.source.hls.m.1
        @Override // java.lang.Runnable
        public void run() {
            C6496m.this.m49143l();
        }
    };

    /* renamed from: t */
    private final Runnable f20568t = new Runnable() { // from class: com.google.android.exoplayer2.source.hls.m.2
        @Override // java.lang.Runnable
        public void run() {
            C6496m.this.m49144k();
        }
    };

    /* renamed from: u */
    private final Handler f20569u = new Handler();

    /* renamed from: com.google.android.exoplayer2.source.hls.m$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6499a extends AbstractC6589y.AbstractC6590a<C6496m> {
        /* renamed from: a */
        void mo49138a(C6507b.C6508a aVar);

        /* renamed from: g */
        void mo49137g();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: a */
    public void mo48771a(long j) {
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6187g
    /* renamed from: a */
    public void mo49036a(AbstractC6199m mVar) {
    }

    public C6496m(int i, AbstractC6499a aVar, C6483e eVar, AbstractC6750b bVar, long j, Format format, int i2, AbstractC6568t.C6569a aVar2) {
        this.f20557i = i;
        this.f20558j = aVar;
        this.f20559k = eVar;
        this.f20560l = bVar;
        this.f20561m = format;
        this.f20562n = i2;
        this.f20564p = aVar2;
        this.f20549O = j;
        this.f20550P = j;
    }

    /* renamed from: b */
    public void m49157b() {
        if (!this.f20538D) {
            mo48770c(this.f20549O);
        }
    }

    /* renamed from: a */
    public void m49168a(TrackGroupArray trackGroupArray, int i, TrackGroupArray trackGroupArray2) {
        this.f20538D = true;
        this.f20542H = trackGroupArray;
        this.f20543I = trackGroupArray2;
        this.f20545K = i;
        this.f20558j.mo49137g();
    }

    /* renamed from: c */
    public void m49151c() throws IOException {
        m49146i();
    }

    /* renamed from: f */
    public TrackGroupArray m49148f() {
        return this.f20542H;
    }

    /* renamed from: a */
    public int m49175a(int i) {
        int i2 = this.f20544J[i];
        if (i2 == -1) {
            return this.f20543I.m49633a(this.f20542H.m49634a(i)) == -1 ? -2 : -3;
        }
        boolean[] zArr = this.f20547M;
        if (zArr[i2]) {
            return -2;
        }
        zArr[i2] = true;
        return i2;
    }

    /* renamed from: b */
    public void m49156b(int i) {
        int i2 = this.f20544J[i];
        C6808a.m47822b(this.f20547M[i2]);
        this.f20547M[i2] = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m49158a(com.google.android.exoplayer2.trackselection.AbstractC6687f[] r17, boolean[] r18, com.google.android.exoplayer2.source.AbstractC6588x[] r19, boolean[] r20, long r21, boolean r23) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.C6496m.m49158a(com.google.android.exoplayer2.trackselection.f[], boolean[], com.google.android.exoplayer2.source.x[], boolean[], long, boolean):boolean");
    }

    /* renamed from: a */
    public void m49171a(long j, boolean z) {
        if (this.f20537C) {
            int length = this.f20571w.length;
            for (int i = 0; i < length; i++) {
                this.f20571w[i].m48810a(j, z, this.f20547M[i]);
            }
        }
    }

    /* renamed from: b */
    public boolean m49153b(long j, boolean z) {
        this.f20549O = j;
        if (this.f20537C && !z && !m49139p() && m49149d(j)) {
            return false;
        }
        this.f20550P = j;
        this.f20553S = false;
        this.f20566r.clear();
        if (this.f20563o.m48073b()) {
            this.f20563o.m48071c();
            return true;
        }
        m49145j();
        return true;
    }

    /* renamed from: h */
    public void m49147h() {
        if (this.f20538D) {
            for (C6585w wVar : this.f20571w) {
                wVar.m48781m();
            }
        }
        this.f20563o.m48077a(this);
        this.f20569u.removeCallbacksAndMessages(null);
        this.f20541G = true;
        this.f20570v.clear();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC6742d
    /* renamed from: g */
    public void mo48060g() {
        m49145j();
    }

    /* renamed from: a */
    public void m49160a(boolean z) {
        this.f20559k.m49211a(z);
    }

    /* renamed from: a */
    public boolean m49161a(C6507b.C6508a aVar, boolean z) {
        return this.f20559k.m49214a(aVar, z);
    }

    /* renamed from: c */
    public boolean m49150c(int i) {
        return this.f20553S || (!m49139p() && this.f20571w[i].m48792d());
    }

    /* renamed from: i */
    public void m49146i() throws IOException {
        this.f20563o.mo47860a();
        this.f20559k.m49221a();
    }

    /* renamed from: a */
    public int m49173a(int i, C6300n nVar, C6033e eVar, boolean z) {
        if (m49139p()) {
            return -3;
        }
        if (!this.f20566r.isEmpty()) {
            int i2 = 0;
            while (i2 < this.f20566r.size() - 1 && m49163a(this.f20566r.get(i2))) {
                i2++;
            }
            if (i2 > 0) {
                C6812ad.m47770a((List) this.f20566r, 0, i2);
            }
            C6490i iVar = this.f20566r.get(0);
            Format format = iVar.f19918d;
            if (!format.equals(this.f20540F)) {
                this.f20564p.m48874a(this.f20557i, format, iVar.f19919e, iVar.f19920f, iVar.f19921g);
            }
            this.f20540F = format;
        }
        return this.f20571w[i].m48804a(nVar, eVar, z, this.f20553S, this.f20549O);
    }

    /* renamed from: a */
    public int m49174a(int i, long j) {
        if (m49139p()) {
            return 0;
        }
        C6585w wVar = this.f20571w[i];
        if (this.f20553S && j > wVar.m48785i()) {
            return wVar.m48780n();
        }
        int b = wVar.m48796b(j, true, true);
        if (b == -1) {
            return 0;
        }
        return b;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: d */
    public long mo48769d() {
        ArrayList<C6490i> arrayList;
        if (this.f20553S) {
            return Long.MIN_VALUE;
        }
        if (m49139p()) {
            return this.f20550P;
        }
        long j = this.f20549O;
        C6490i o = m49140o();
        if (!o.mo49196g()) {
            o = this.f20566r.size() > 1 ? this.f20566r.get(arrayList.size() - 2) : null;
        }
        if (o != null) {
            j = Math.max(j, o.f19922h);
        }
        if (this.f20537C) {
            for (C6585w wVar : this.f20571w) {
                j = Math.max(j, wVar.m48785i());
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: e */
    public long mo48768e() {
        if (m49139p()) {
            return this.f20550P;
        }
        if (this.f20553S) {
            return Long.MIN_VALUE;
        }
        return m49140o().f19922h;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: c */
    public boolean mo48770c(long j) {
        long j2;
        C6490i iVar;
        if (this.f20553S || this.f20563o.m48073b()) {
            return false;
        }
        if (m49139p()) {
            iVar = null;
            j2 = this.f20550P;
        } else {
            iVar = m49140o();
            j2 = iVar.f19922h;
        }
        this.f20559k.m49215a(iVar, j, j2, this.f20565q);
        boolean z = this.f20565q.f20459b;
        AbstractC6358c cVar = this.f20565q.f20458a;
        C6507b.C6508a aVar = this.f20565q.f20460c;
        this.f20565q.m49204a();
        if (z) {
            this.f20550P = C6011c.f17743b;
            this.f20553S = true;
            return true;
        } else if (cVar == null) {
            if (aVar != null) {
                this.f20558j.mo49138a(aVar);
            }
            return false;
        } else {
            if (m49167a(cVar)) {
                this.f20550P = C6011c.f17743b;
                C6490i iVar2 = (C6490i) cVar;
                iVar2.m49200a(this);
                this.f20566r.add(iVar2);
            }
            this.f20564p.m48865a(cVar.f19916b, cVar.f19917c, this.f20557i, cVar.f19918d, cVar.f19919e, cVar.f19920f, cVar.f19921g, cVar.f19922h, this.f20563o.m48078a(cVar, this, this.f20562n));
            return true;
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo48069a(AbstractC6358c cVar, long j, long j2) {
        this.f20559k.m49217a(cVar);
        this.f20564p.m48864a(cVar.f19916b, cVar.f19917c, this.f20557i, cVar.f19918d, cVar.f19919e, cVar.f19920f, cVar.f19921g, cVar.f19922h, j, j2, cVar.mo49197e());
        if (!this.f20538D) {
            mo48770c(this.f20549O);
        } else {
            this.f20558j.mo48767a((AbstractC6499a) this);
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo48067a(AbstractC6358c cVar, long j, long j2, boolean z) {
        this.f20564p.m48856b(cVar.f19916b, cVar.f19917c, this.f20557i, cVar.f19918d, cVar.f19919e, cVar.f19920f, cVar.f19921g, cVar.f19922h, j, j2, cVar.mo49197e());
        if (!z) {
            m49145j();
            if (this.f20539E > 0) {
                this.f20558j.mo48767a((AbstractC6499a) this);
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo48068a(AbstractC6358c cVar, long j, long j2, IOException iOException) {
        boolean z;
        long e = cVar.mo49197e();
        boolean a = m49167a(cVar);
        if (this.f20559k.m49216a(cVar, !a || e == 0, iOException)) {
            if (a) {
                ArrayList<C6490i> arrayList = this.f20566r;
                C6808a.m47822b(arrayList.remove(arrayList.size() - 1) == cVar);
                if (this.f20566r.isEmpty()) {
                    this.f20550P = this.f20549O;
                }
            }
            z = true;
        } else {
            z = false;
        }
        this.f20564p.m48863a(cVar.f19916b, cVar.f19917c, this.f20557i, cVar.f19918d, cVar.f19919e, cVar.f19920f, cVar.f19921g, cVar.f19922h, j, j2, cVar.mo49197e(), iOException, z);
        if (!z) {
            return iOException instanceof ParserException ? 3 : 0;
        }
        if (!this.f20538D) {
            mo48770c(this.f20549O);
            return 2;
        }
        this.f20558j.mo48767a((AbstractC6499a) this);
        return 2;
    }

    /* renamed from: a */
    public void m49172a(int i, boolean z, boolean z2) {
        if (!z2) {
            this.f20573y = false;
            this.f20535A = false;
        }
        this.f20556V = i;
        for (C6585w wVar : this.f20571w) {
            wVar.m48814a(i);
        }
        if (z) {
            for (C6585w wVar2 : this.f20571w) {
                wVar2.m48799b();
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6187g
    /* renamed from: a */
    public AbstractC6234o mo49039a(int i, int i2) {
        C6585w[] wVarArr = this.f20571w;
        int length = wVarArr.length;
        boolean z = false;
        if (i2 == 1) {
            int i3 = this.f20574z;
            if (i3 != -1) {
                if (this.f20573y) {
                    return this.f20572x[i3] == i ? wVarArr[i3] : m49155b(i, i2);
                }
                this.f20573y = true;
                this.f20572x[i3] = i;
                return wVarArr[i3];
            } else if (this.f20554T) {
                return m49155b(i, i2);
            }
        } else if (i2 == 2) {
            int i4 = this.f20536B;
            if (i4 != -1) {
                if (this.f20535A) {
                    return this.f20572x[i4] == i ? wVarArr[i4] : m49155b(i, i2);
                }
                this.f20535A = true;
                this.f20572x[i4] = i;
                return wVarArr[i4];
            } else if (this.f20554T) {
                return m49155b(i, i2);
            }
        } else {
            for (int i5 = 0; i5 < length; i5++) {
                if (this.f20572x[i5] == i) {
                    return this.f20571w[i5];
                }
            }
            if (this.f20554T) {
                return m49155b(i, i2);
            }
        }
        C6585w wVar = new C6585w(this.f20560l);
        wVar.m48814a(this.f20556V);
        wVar.m48813a(this.f20555U);
        wVar.m48802a(this);
        int i6 = length + 1;
        this.f20572x = Arrays.copyOf(this.f20572x, i6);
        this.f20572x[length] = i;
        this.f20571w = (C6585w[]) Arrays.copyOf(this.f20571w, i6);
        this.f20571w[length] = wVar;
        this.f20548N = Arrays.copyOf(this.f20548N, i6);
        boolean[] zArr = this.f20548N;
        if (i2 == 1 || i2 == 2) {
            z = true;
        }
        zArr[length] = z;
        this.f20546L |= this.f20548N[length];
        if (i2 == 1) {
            this.f20573y = true;
            this.f20574z = length;
        } else if (i2 == 2) {
            this.f20535A = true;
            this.f20536B = length;
        }
        this.f20547M = Arrays.copyOf(this.f20547M, i6);
        return wVar;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6187g
    /* renamed from: a */
    public void mo49041a() {
        this.f20554T = true;
        this.f20569u.post(this.f20568t);
    }

    @Override // com.google.android.exoplayer2.source.C6585w.AbstractC6587b
    /* renamed from: a */
    public void mo48776a(Format format) {
        this.f20569u.post(this.f20567s);
    }

    /* renamed from: b */
    public void m49154b(long j) {
        this.f20555U = j;
        for (C6585w wVar : this.f20571w) {
            wVar.m48813a(j);
        }
    }

    /* renamed from: a */
    private void m49159a(AbstractC6588x[] xVarArr) {
        this.f20570v.clear();
        for (AbstractC6588x xVar : xVarArr) {
            if (xVar != null) {
                this.f20570v.add((C6495l) xVar);
            }
        }
    }

    /* renamed from: a */
    private boolean m49163a(C6490i iVar) {
        int i = iVar.f20474a;
        int length = this.f20571w.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.f20547M[i2] && this.f20571w[i2].m48787g() == i) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: j */
    private void m49145j() {
        for (C6585w wVar : this.f20571w) {
            wVar.m48800a(this.f20551Q);
        }
        this.f20551Q = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m49144k() {
        this.f20537C = true;
        m49143l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m49143l() {
        if (!this.f20541G && this.f20544J == null && this.f20537C) {
            for (C6585w wVar : this.f20571w) {
                if (wVar.m48786h() == null) {
                    return;
                }
            }
            if (this.f20542H != null) {
                m49142m();
                return;
            }
            m49141n();
            this.f20538D = true;
            this.f20558j.mo49137g();
        }
    }

    /* renamed from: m */
    private void m49142m() {
        int i = this.f20542H.f19904b;
        this.f20544J = new int[i];
        Arrays.fill(this.f20544J, -1);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = 0;
            while (true) {
                C6585w[] wVarArr = this.f20571w;
                if (i3 >= wVarArr.length) {
                    break;
                } else if (m49170a(wVarArr[i3].m48786h(), this.f20542H.m49634a(i2).m49639a(0))) {
                    this.f20544J[i2] = i3;
                    break;
                } else {
                    i3++;
                }
            }
        }
        Iterator<C6495l> it2 = this.f20570v.iterator();
        while (it2.hasNext()) {
            it2.next().m49178a();
        }
    }

    /* renamed from: n */
    private void m49141n() {
        int length = this.f20571w.length;
        boolean z = false;
        int i = 0;
        char c = 0;
        int i2 = -1;
        while (true) {
            char c2 = 3;
            if (i >= length) {
                break;
            }
            String str = this.f20571w[i].m48786h().f17199h;
            if (!C6828n.m47654b(str)) {
                if (C6828n.m47656a(str)) {
                    c2 = 2;
                } else {
                    c2 = C6828n.m47653c(str) ? (char) 1 : (char) 0;
                }
            }
            if (c2 > c) {
                i2 = i;
                c = c2;
            } else if (c2 == c && i2 != -1) {
                i2 = -1;
            }
            i++;
        }
        TrackGroup b = this.f20559k.m49210b();
        int i3 = b.f19900a;
        this.f20545K = -1;
        this.f20544J = new int[length];
        for (int i4 = 0; i4 < length; i4++) {
            this.f20544J[i4] = i4;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        for (int i5 = 0; i5 < length; i5++) {
            Format h = this.f20571w[i5].m48786h();
            if (i5 == i2) {
                Format[] formatArr = new Format[i3];
                for (int i6 = 0; i6 < i3; i6++) {
                    formatArr[i6] = m49169a(b.m49639a(i6), h, true);
                }
                trackGroupArr[i5] = new TrackGroup(formatArr);
                this.f20545K = i5;
            } else {
                trackGroupArr[i5] = new TrackGroup(m49169a((c != 3 || !C6828n.m47656a(h.f17199h)) ? null : this.f20561m, h, false));
            }
        }
        this.f20542H = new TrackGroupArray(trackGroupArr);
        if (this.f20543I == null) {
            z = true;
        }
        C6808a.m47822b(z);
        this.f20543I = TrackGroupArray.f19903a;
    }

    /* renamed from: o */
    private C6490i m49140o() {
        ArrayList<C6490i> arrayList = this.f20566r;
        return arrayList.get(arrayList.size() - 1);
    }

    /* renamed from: p */
    private boolean m49139p() {
        return this.f20550P != C6011c.f17743b;
    }

    /* renamed from: d */
    private boolean m49149d(long j) {
        int length = this.f20571w.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                return true;
            }
            C6585w wVar = this.f20571w[i];
            wVar.m48783k();
            if (wVar.m48796b(j, true, false) == -1) {
                z = false;
            }
            if (z || (!this.f20548N[i] && this.f20546L)) {
                i++;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static Format m49169a(Format format, Format format2, boolean z) {
        if (format == null) {
            return format2;
        }
        int i = z ? format.f17195d : -1;
        String a = C6812ad.m47776a(format.f17196e, C6828n.m47648h(format2.f17199h));
        String g = C6828n.m47649g(a);
        if (g == null) {
            g = format2.f17199h;
        }
        return format2.m51131a(format.f17194c, g, a, i, format.f17204m, format.f17205n, format.f17217z, format.f17191A);
    }

    /* renamed from: a */
    private static boolean m49167a(AbstractC6358c cVar) {
        return cVar instanceof C6490i;
    }

    /* renamed from: a */
    private static boolean m49170a(Format format, Format format2) {
        String str = format.f17199h;
        String str2 = format2.f17199h;
        int h = C6828n.m47648h(str);
        if (h != 3) {
            return h == C6828n.m47648h(str2);
        }
        if (!C6812ad.m47778a((Object) str, (Object) str2)) {
            return false;
        }
        return (!C6828n.f22556W.equals(str) && !C6828n.f22557X.equals(str)) || format.f17192B == format2.f17192B;
    }

    /* renamed from: b */
    private static C6114d m49155b(int i, int i2) {
        Log.w(f20530d, "Unmapped track with id " + i + " of type " + i2);
        return new C6114d();
    }
}
