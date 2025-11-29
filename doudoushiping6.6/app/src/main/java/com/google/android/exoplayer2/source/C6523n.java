package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.C5954ad;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.C6300n;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.AbstractC6138e;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6199m;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.C6091b;
import com.google.android.exoplayer2.extractor.C6198l;
import com.google.android.exoplayer2.p194c.C6033e;
import com.google.android.exoplayer2.source.AbstractC6539r;
import com.google.android.exoplayer2.source.AbstractC6568t;
import com.google.android.exoplayer2.source.C6585w;
import com.google.android.exoplayer2.trackselection.AbstractC6687f;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6820f;
import com.google.android.exoplayer2.util.C6828n;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.source.n */
/* loaded from: classes4.dex */
final class C6523n implements AbstractC6187g, AbstractC6539r, C6585w.AbstractC6587b, Loader.AbstractC6739a<C6526a>, Loader.AbstractC6742d {

    /* renamed from: a */
    private static final long f20725a = 10000;

    /* renamed from: A */
    private TrackGroupArray f20726A;

    /* renamed from: C */
    private boolean[] f20728C;

    /* renamed from: D */
    private boolean[] f20729D;

    /* renamed from: E */
    private boolean[] f20730E;

    /* renamed from: F */
    private boolean f20731F;

    /* renamed from: H */
    private long f20733H;

    /* renamed from: J */
    private boolean f20735J;

    /* renamed from: K */
    private int f20736K;

    /* renamed from: L */
    private boolean f20737L;

    /* renamed from: M */
    private boolean f20738M;

    /* renamed from: b */
    private final Uri f20739b;

    /* renamed from: c */
    private final AbstractC6782h f20740c;

    /* renamed from: d */
    private final int f20741d;

    /* renamed from: e */
    private final AbstractC6568t.C6569a f20742e;

    /* renamed from: f */
    private final AbstractC6528c f20743f;

    /* renamed from: g */
    private final AbstractC6750b f20744g;
    @AbstractC0209ag

    /* renamed from: h */
    private final String f20745h;

    /* renamed from: i */
    private final long f20746i;

    /* renamed from: k */
    private final C6527b f20748k;
    @AbstractC0209ag

    /* renamed from: p */
    private AbstractC6539r.AbstractC6540a f20753p;

    /* renamed from: q */
    private AbstractC6199m f20754q;

    /* renamed from: t */
    private boolean f20757t;

    /* renamed from: u */
    private boolean f20758u;

    /* renamed from: v */
    private int f20759v;

    /* renamed from: w */
    private boolean f20760w;

    /* renamed from: x */
    private boolean f20761x;

    /* renamed from: y */
    private boolean f20762y;

    /* renamed from: z */
    private int f20763z;

    /* renamed from: j */
    private final Loader f20747j = new Loader("Loader:ExtractorMediaPeriod");

    /* renamed from: l */
    private final C6820f f20749l = new C6820f();

    /* renamed from: m */
    private final Runnable f20750m = new Runnable() { // from class: com.google.android.exoplayer2.source.n.1
        @Override // java.lang.Runnable
        public void run() {
            C6523n.this.m49016j();
        }
    };

    /* renamed from: n */
    private final Runnable f20751n = new Runnable() { // from class: com.google.android.exoplayer2.source.n.2
        @Override // java.lang.Runnable
        public void run() {
            if (!C6523n.this.f20738M) {
                C6523n.this.f20753p.mo48767a((AbstractC6539r.AbstractC6540a) C6523n.this);
            }
        }
    };

    /* renamed from: o */
    private final Handler f20752o = new Handler();

    /* renamed from: s */
    private int[] f20756s = new int[0];

    /* renamed from: r */
    private C6585w[] f20755r = new C6585w[0];

    /* renamed from: I */
    private long f20734I = C6011c.f17743b;

    /* renamed from: G */
    private long f20732G = -1;

    /* renamed from: B */
    private long f20727B = C6011c.f17743b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.source.n$c */
    /* loaded from: classes4.dex */
    public interface AbstractC6528c {
        /* renamed from: a */
        void mo49003a(long j, boolean z);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: a */
    public void mo48771a(long j) {
    }

    public C6523n(Uri uri, AbstractC6782h hVar, AbstractC6138e[] eVarArr, int i, AbstractC6568t.C6569a aVar, AbstractC6528c cVar, AbstractC6750b bVar, @AbstractC0209ag String str, int i2) {
        this.f20739b = uri;
        this.f20740c = hVar;
        this.f20741d = i;
        this.f20742e = aVar;
        this.f20743f = cVar;
        this.f20744g = bVar;
        this.f20745h = str;
        this.f20746i = i2;
        this.f20748k = new C6527b(eVarArr, this);
        this.f20759v = i == -1 ? 3 : i;
        aVar.m48876a();
    }

    /* renamed from: f */
    public void m49021f() {
        if (this.f20758u) {
            for (C6585w wVar : this.f20755r) {
                wVar.m48781m();
            }
        }
        this.f20747j.m48077a(this);
        this.f20752o.removeCallbacksAndMessages(null);
        this.f20753p = null;
        this.f20738M = true;
        this.f20742e.m48859b();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC6742d
    /* renamed from: g */
    public void mo48060g() {
        for (C6585w wVar : this.f20755r) {
            wVar.m48815a();
        }
        this.f20748k.m49006a();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public void mo48850a(AbstractC6539r.AbstractC6540a aVar, long j) {
        this.f20753p = aVar;
        this.f20749l.m47694a();
        m49015k();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: w_ */
    public void mo48843w_() throws IOException {
        m49018h();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: b */
    public TrackGroupArray mo48847b() {
        return this.f20726A;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public long mo48848a(AbstractC6687f[] fVarArr, boolean[] zArr, AbstractC6588x[] xVarArr, boolean[] zArr2, long j) {
        C6808a.m47822b(this.f20758u);
        int i = this.f20763z;
        int i2 = 0;
        for (int i3 = 0; i3 < fVarArr.length; i3++) {
            if (xVarArr[i3] != null && (fVarArr[i3] == null || !zArr[i3])) {
                int i4 = ((C6529d) xVarArr[i3]).f20782b;
                C6808a.m47822b(this.f20728C[i4]);
                this.f20763z--;
                this.f20728C[i4] = false;
                xVarArr[i3] = null;
            }
        }
        boolean z = !this.f20760w ? j != 0 : i == 0;
        for (int i5 = 0; i5 < fVarArr.length; i5++) {
            if (xVarArr[i5] == null && fVarArr[i5] != null) {
                AbstractC6687f fVar = fVarArr[i5];
                C6808a.m47822b(fVar.mo48325g() == 1);
                C6808a.m47822b(fVar.mo48331b(0) == 0);
                int a = this.f20726A.m49633a(fVar.mo48326f());
                C6808a.m47822b(!this.f20728C[a]);
                this.f20763z++;
                this.f20728C[a] = true;
                xVarArr[i5] = new C6529d(a);
                zArr2[i5] = true;
                if (!z) {
                    C6585w wVar = this.f20755r[a];
                    wVar.m48783k();
                    z = wVar.m48796b(j, true, true) == -1 && wVar.m48788f() != 0;
                }
            }
        }
        if (this.f20763z == 0) {
            this.f20735J = false;
            this.f20761x = false;
            if (this.f20747j.m48073b()) {
                C6585w[] wVarArr = this.f20755r;
                int length = wVarArr.length;
                while (i2 < length) {
                    wVarArr[i2].m48781m();
                    i2++;
                }
                this.f20747j.m48071c();
            } else {
                C6585w[] wVarArr2 = this.f20755r;
                int length2 = wVarArr2.length;
                while (i2 < length2) {
                    wVarArr2[i2].m48815a();
                    i2++;
                }
            }
        } else if (z) {
            j = mo48846b(j);
            while (i2 < xVarArr.length) {
                if (xVarArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.f20760w = true;
        return j;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public void mo48851a(long j, boolean z) {
        int length = this.f20755r.length;
        for (int i = 0; i < length; i++) {
            this.f20755r[i].m48810a(j, z, this.f20728C[i]);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: c */
    public boolean mo48770c(long j) {
        if (this.f20737L || this.f20735J) {
            return false;
        }
        if (this.f20758u && this.f20763z == 0) {
            return false;
        }
        boolean a = this.f20749l.m47694a();
        if (this.f20747j.m48073b()) {
            return a;
        }
        m49015k();
        return true;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: e */
    public long mo48768e() {
        if (this.f20763z == 0) {
            return Long.MIN_VALUE;
        }
        return mo48769d();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: c */
    public long mo48844c() {
        if (!this.f20762y) {
            this.f20742e.m48854c();
            this.f20762y = true;
        }
        if (!this.f20761x) {
            return C6011c.f17743b;
        }
        if (!this.f20737L && m49014l() <= this.f20736K) {
            return C6011c.f17743b;
        }
        this.f20761x = false;
        return this.f20733H;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: d */
    public long mo48769d() {
        long j;
        if (this.f20737L) {
            return Long.MIN_VALUE;
        }
        if (m49012n()) {
            return this.f20734I;
        }
        if (this.f20731F) {
            j = Long.MAX_VALUE;
            int length = this.f20755r.length;
            for (int i = 0; i < length; i++) {
                if (this.f20729D[i]) {
                    j = Math.min(j, this.f20755r[i].m48785i());
                }
            }
        } else {
            j = m49013m();
        }
        return j == Long.MIN_VALUE ? this.f20733H : j;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: b */
    public long mo48846b(long j) {
        if (!this.f20754q.mo50192a()) {
            j = 0;
        }
        this.f20733H = j;
        this.f20761x = false;
        if (!m49012n() && m49024d(j)) {
            return j;
        }
        this.f20735J = false;
        this.f20734I = j;
        this.f20737L = false;
        if (this.f20747j.m48073b()) {
            this.f20747j.m48071c();
        } else {
            for (C6585w wVar : this.f20755r) {
                wVar.m48815a();
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public long mo48852a(long j, C5954ad adVar) {
        if (!this.f20754q.mo50192a()) {
            return 0L;
        }
        AbstractC6199m.C6200a b = this.f20754q.mo50181b(j);
        return C6812ad.m47793a(j, adVar, b.f18965a.f19293b, b.f18966b.f19293b);
    }

    /* renamed from: a */
    boolean m49040a(int i) {
        return !m49017i() && (this.f20737L || this.f20755r[i].m48792d());
    }

    /* renamed from: h */
    void m49018h() throws IOException {
        this.f20747j.mo47859a(this.f20759v);
    }

    /* renamed from: a */
    int m49037a(int i, C6300n nVar, C6033e eVar, boolean z) {
        if (m49017i()) {
            return -3;
        }
        int a = this.f20755r[i].m48804a(nVar, eVar, z, this.f20737L, this.f20733H);
        if (a == -4) {
            m49028b(i);
        } else if (a == -3) {
            m49026c(i);
        }
        return a;
    }

    /* renamed from: a */
    int m49038a(int i, long j) {
        int i2 = 0;
        if (m49017i()) {
            return 0;
        }
        C6585w wVar = this.f20755r[i];
        if (!this.f20737L || j <= wVar.m48785i()) {
            int b = wVar.m48796b(j, true, true);
            if (b != -1) {
                i2 = b;
            }
        } else {
            i2 = wVar.m48780n();
        }
        if (i2 > 0) {
            m49028b(i);
        } else {
            m49026c(i);
        }
        return i2;
    }

    /* renamed from: b */
    private void m49028b(int i) {
        if (!this.f20730E[i]) {
            Format a = this.f20726A.m49634a(i).m49639a(0);
            this.f20742e.m48874a(C6828n.m47648h(a.f17199h), a, 0, (Object) null, this.f20733H);
            this.f20730E[i] = true;
        }
    }

    /* renamed from: c */
    private void m49026c(int i) {
        if (this.f20735J && this.f20729D[i] && !this.f20755r[i].m48792d()) {
            this.f20734I = 0L;
            this.f20735J = false;
            this.f20761x = true;
            this.f20733H = 0L;
            this.f20736K = 0;
            for (C6585w wVar : this.f20755r) {
                wVar.m48815a();
            }
            this.f20753p.mo48767a((AbstractC6539r.AbstractC6540a) this);
        }
    }

    /* renamed from: i */
    private boolean m49017i() {
        return this.f20761x || m49012n();
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo48069a(C6526a aVar, long j, long j2) {
        if (this.f20727B == C6011c.f17743b) {
            long m = m49013m();
            this.f20727B = m == Long.MIN_VALUE ? 0L : m + f20725a;
            this.f20743f.mo49003a(this.f20727B, this.f20754q.mo50192a());
        }
        this.f20742e.m48864a(aVar.f20775j, 1, -1, null, 0, null, aVar.f20774i, this.f20727B, j, j2, aVar.f20777l);
        m49035a(aVar);
        this.f20737L = true;
        this.f20753p.mo48767a((AbstractC6539r.AbstractC6540a) this);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo48067a(C6526a aVar, long j, long j2, boolean z) {
        this.f20742e.m48856b(aVar.f20775j, 1, -1, null, 0, null, aVar.f20774i, this.f20727B, j, j2, aVar.f20777l);
        if (!z) {
            m49035a(aVar);
            for (C6585w wVar : this.f20755r) {
                wVar.m48815a();
            }
            if (this.f20763z > 0) {
                this.f20753p.mo48767a((AbstractC6539r.AbstractC6540a) this);
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo48068a(C6526a aVar, long j, long j2, IOException iOException) {
        boolean z;
        C6526a aVar2;
        boolean a = m49029a(iOException);
        this.f20742e.m48863a(aVar.f20775j, 1, -1, null, 0, null, aVar.f20774i, this.f20727B, j, j2, aVar.f20777l, iOException, a);
        m49035a(aVar);
        if (a) {
            return 3;
        }
        int l = m49014l();
        if (l > this.f20736K) {
            aVar2 = aVar;
            z = true;
        } else {
            aVar2 = aVar;
            z = false;
        }
        if (m49034a(aVar2, l)) {
            return z ? 1 : 0;
        }
        return 2;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6187g
    /* renamed from: a */
    public AbstractC6234o mo49039a(int i, int i2) {
        int length = this.f20755r.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (this.f20756s[i3] == i) {
                return this.f20755r[i3];
            }
        }
        C6585w wVar = new C6585w(this.f20744g);
        wVar.m48802a(this);
        int i4 = length + 1;
        this.f20756s = Arrays.copyOf(this.f20756s, i4);
        this.f20756s[length] = i;
        this.f20755r = (C6585w[]) Arrays.copyOf(this.f20755r, i4);
        this.f20755r[length] = wVar;
        return wVar;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6187g
    /* renamed from: a */
    public void mo49041a() {
        this.f20757t = true;
        this.f20752o.post(this.f20750m);
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6187g
    /* renamed from: a */
    public void mo49036a(AbstractC6199m mVar) {
        this.f20754q = mVar;
        this.f20752o.post(this.f20750m);
    }

    @Override // com.google.android.exoplayer2.source.C6585w.AbstractC6587b
    /* renamed from: a */
    public void mo48776a(Format format) {
        this.f20752o.post(this.f20750m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m49016j() {
        if (!(this.f20738M || this.f20758u || this.f20754q == null || !this.f20757t)) {
            for (C6585w wVar : this.f20755r) {
                if (wVar.m48786h() == null) {
                    return;
                }
            }
            this.f20749l.m47692b();
            int length = this.f20755r.length;
            TrackGroup[] trackGroupArr = new TrackGroup[length];
            this.f20729D = new boolean[length];
            this.f20728C = new boolean[length];
            this.f20730E = new boolean[length];
            this.f20727B = this.f20754q.mo50183b();
            int i = 0;
            while (true) {
                boolean z = true;
                if (i >= length) {
                    break;
                }
                Format h = this.f20755r[i].m48786h();
                trackGroupArr[i] = new TrackGroup(h);
                String str = h.f17199h;
                if (!C6828n.m47654b(str) && !C6828n.m47656a(str)) {
                    z = false;
                }
                this.f20729D[i] = z;
                this.f20731F = z | this.f20731F;
                i++;
            }
            this.f20726A = new TrackGroupArray(trackGroupArr);
            if (this.f20741d == -1 && this.f20732G == -1 && this.f20754q.mo50183b() == C6011c.f17743b) {
                this.f20759v = 6;
            }
            this.f20758u = true;
            this.f20743f.mo49003a(this.f20727B, this.f20754q.mo50192a());
            this.f20753p.mo48849a((AbstractC6539r) this);
        }
    }

    /* renamed from: a */
    private void m49035a(C6526a aVar) {
        if (this.f20732G == -1) {
            this.f20732G = aVar.f20776k;
        }
    }

    /* renamed from: k */
    private void m49015k() {
        C6526a aVar = new C6526a(this.f20739b, this.f20740c, this.f20748k, this.f20749l);
        if (this.f20758u) {
            C6808a.m47822b(m49012n());
            long j = this.f20727B;
            if (j == C6011c.f17743b || this.f20734I < j) {
                aVar.m49011a(this.f20754q.mo50181b(this.f20734I).f18965a.f19294c, this.f20734I);
                this.f20734I = C6011c.f17743b;
            } else {
                this.f20737L = true;
                this.f20734I = C6011c.f17743b;
                return;
            }
        }
        this.f20736K = m49014l();
        this.f20742e.m48865a(aVar.f20775j, 1, -1, null, 0, null, aVar.f20774i, this.f20727B, this.f20747j.m48078a(aVar, this, this.f20759v));
    }

    /* renamed from: a */
    private boolean m49034a(C6526a aVar, int i) {
        AbstractC6199m mVar;
        if (this.f20732G == -1 && ((mVar = this.f20754q) == null || mVar.mo50183b() == C6011c.f17743b)) {
            if (!this.f20758u || m49017i()) {
                this.f20761x = this.f20758u;
                this.f20733H = 0L;
                this.f20736K = 0;
                for (C6585w wVar : this.f20755r) {
                    wVar.m48815a();
                }
                aVar.m49011a(0L, 0L);
                return true;
            }
            this.f20735J = true;
            return false;
        }
        this.f20736K = i;
        return true;
    }

    /* renamed from: d */
    private boolean m49024d(long j) {
        int length = this.f20755r.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                return true;
            }
            C6585w wVar = this.f20755r[i];
            wVar.m48783k();
            if (wVar.m48796b(j, true, false) == -1) {
                z = false;
            }
            if (z || (!this.f20729D[i] && this.f20731F)) {
                i++;
            }
        }
        return false;
    }

    /* renamed from: l */
    private int m49014l() {
        int i = 0;
        for (C6585w wVar : this.f20755r) {
            i += wVar.m48795c();
        }
        return i;
    }

    /* renamed from: m */
    private long m49013m() {
        long j = Long.MIN_VALUE;
        for (C6585w wVar : this.f20755r) {
            j = Math.max(j, wVar.m48785i());
        }
        return j;
    }

    /* renamed from: n */
    private boolean m49012n() {
        return this.f20734I != C6011c.f17743b;
    }

    /* renamed from: a */
    private static boolean m49029a(IOException iOException) {
        return iOException instanceof UnrecognizedInputFormatException;
    }

    /* renamed from: com.google.android.exoplayer2.source.n$d */
    /* loaded from: classes4.dex */
    private final class C6529d implements AbstractC6588x {

        /* renamed from: b */
        private final int f20782b;

        public C6529d(int i) {
            this.f20782b = i;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6588x
        /* renamed from: b */
        public boolean mo48773b() {
            return C6523n.this.m49040a(this.f20782b);
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6588x
        /* renamed from: c */
        public void mo48772c() throws IOException {
            C6523n.this.m49018h();
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6588x
        /* renamed from: a */
        public int mo48775a(C6300n nVar, C6033e eVar, boolean z) {
            return C6523n.this.m49037a(this.f20782b, nVar, eVar, z);
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6588x
        /* renamed from: a_ */
        public int mo48774a_(long j) {
            return C6523n.this.m49038a(this.f20782b, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.source.n$a */
    /* loaded from: classes4.dex */
    public final class C6526a implements Loader.AbstractC6741c {

        /* renamed from: b */
        private final Uri f20767b;

        /* renamed from: c */
        private final AbstractC6782h f20768c;

        /* renamed from: d */
        private final C6527b f20769d;

        /* renamed from: e */
        private final C6820f f20770e;

        /* renamed from: g */
        private volatile boolean f20772g;

        /* renamed from: i */
        private long f20774i;

        /* renamed from: j */
        private C6785j f20775j;

        /* renamed from: l */
        private long f20777l;

        /* renamed from: f */
        private final C6198l f20771f = new C6198l();

        /* renamed from: h */
        private boolean f20773h = true;

        /* renamed from: k */
        private long f20776k = -1;

        public C6526a(Uri uri, AbstractC6782h hVar, C6527b bVar, C6820f fVar) {
            this.f20767b = (Uri) C6808a.m47828a(uri);
            this.f20768c = (AbstractC6782h) C6808a.m47828a(hVar);
            this.f20769d = (C6527b) C6808a.m47828a(bVar);
            this.f20770e = fVar;
        }

        /* renamed from: a */
        public void m49011a(long j, long j2) {
            this.f20771f.f18964a = j;
            this.f20774i = j2;
            this.f20773h = true;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC6741c
        /* renamed from: a */
        public void mo47858a() {
            this.f20772g = true;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC6741c
        /* renamed from: b */
        public void mo47856b() throws IOException, InterruptedException {
            Throwable th;
            int i = 0;
            while (i == 0 && !this.f20772g) {
                C6091b bVar = null;
                try {
                    long j = this.f20771f.f18964a;
                    this.f20775j = new C6785j(this.f20767b, j, -1L, C6523n.this.f20745h);
                    this.f20776k = this.f20768c.mo47849a(this.f20775j);
                    if (this.f20776k != -1) {
                        this.f20776k += j;
                    }
                    bVar = new C6091b(this.f20768c, j, this.f20776k);
                    try {
                        AbstractC6138e a = this.f20769d.m49005a(bVar, this.f20768c.mo47847b());
                        if (this.f20773h) {
                            a.mo49132a(j, this.f20774i);
                            this.f20773h = false;
                        }
                        while (i == 0 && !this.f20772g) {
                            this.f20770e.m47691c();
                            i = a.mo49130a(bVar, this.f20771f);
                            if (bVar.mo50436c() > C6523n.this.f20746i + j) {
                                j = bVar.mo50436c();
                                this.f20770e.m47692b();
                                C6523n.this.f20752o.post(C6523n.this.f20751n);
                            }
                        }
                        if (i == 1) {
                            i = 0;
                        } else {
                            this.f20771f.f18964a = bVar.mo50436c();
                            this.f20777l = this.f20771f.f18964a - this.f20775j.f22353e;
                        }
                        C6812ad.m47782a(this.f20768c);
                    } catch (Throwable th2) {
                        th = th2;
                        if (!(i == 1 || bVar == null)) {
                            this.f20771f.f18964a = bVar.mo50436c();
                            this.f20777l = this.f20771f.f18964a - this.f20775j.f22353e;
                        }
                        C6812ad.m47782a(this.f20768c);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.n$b */
    /* loaded from: classes4.dex */
    public static final class C6527b {

        /* renamed from: a */
        private final AbstractC6138e[] f20778a;

        /* renamed from: b */
        private final AbstractC6187g f20779b;

        /* renamed from: c */
        private AbstractC6138e f20780c;

        public C6527b(AbstractC6138e[] eVarArr, AbstractC6187g gVar) {
            this.f20778a = eVarArr;
            this.f20779b = gVar;
        }

        /* renamed from: a */
        public AbstractC6138e m49005a(AbstractC6140f fVar, Uri uri) throws IOException, InterruptedException {
            AbstractC6138e eVar = this.f20780c;
            if (eVar != null) {
                return eVar;
            }
            AbstractC6138e[] eVarArr = this.f20778a;
            int length = eVarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                AbstractC6138e eVar2 = eVarArr[i];
                try {
                } catch (EOFException unused) {
                } catch (Throwable th) {
                    fVar.mo50447a();
                    throw th;
                }
                if (eVar2.mo49131a(fVar)) {
                    this.f20780c = eVar2;
                    fVar.mo50447a();
                    break;
                }
                continue;
                fVar.mo50447a();
                i++;
            }
            AbstractC6138e eVar3 = this.f20780c;
            if (eVar3 != null) {
                eVar3.mo49129a(this.f20779b);
                return this.f20780c;
            }
            throw new UnrecognizedInputFormatException("None of the available extractors (" + C6812ad.m47761a(this.f20778a) + ") could read the stream.", uri);
        }

        /* renamed from: a */
        public void m49006a() {
            AbstractC6138e eVar = this.f20780c;
            if (eVar != null) {
                eVar.mo49128c();
                this.f20780c = null;
            }
        }
    }
}
