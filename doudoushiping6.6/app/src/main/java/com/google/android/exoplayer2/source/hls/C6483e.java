package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.SystemClock;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.hls.playlist.C6507b;
import com.google.android.exoplayer2.source.hls.playlist.C6509c;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.p204a.AbstractC6358c;
import com.google.android.exoplayer2.source.p204a.AbstractC6369j;
import com.google.android.exoplayer2.source.p204a.C6367h;
import com.google.android.exoplayer2.trackselection.AbstractC6678b;
import com.google.android.exoplayer2.trackselection.AbstractC6687f;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.util.C6811ac;
import com.google.android.exoplayer2.util.C6812ad;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.e */
/* loaded from: classes4.dex */
class C6483e {

    /* renamed from: a */
    private final AbstractC6488g f20436a;

    /* renamed from: b */
    private final AbstractC6782h f20437b;

    /* renamed from: c */
    private final AbstractC6782h f20438c;

    /* renamed from: d */
    private final C6501o f20439d;

    /* renamed from: e */
    private final C6507b.C6508a[] f20440e;

    /* renamed from: f */
    private final HlsPlaylistTracker f20441f;

    /* renamed from: g */
    private final TrackGroup f20442g;

    /* renamed from: h */
    private final List<Format> f20443h;

    /* renamed from: i */
    private boolean f20444i;

    /* renamed from: j */
    private byte[] f20445j;

    /* renamed from: k */
    private IOException f20446k;

    /* renamed from: l */
    private C6507b.C6508a f20447l;

    /* renamed from: m */
    private boolean f20448m;

    /* renamed from: n */
    private Uri f20449n;

    /* renamed from: o */
    private byte[] f20450o;

    /* renamed from: p */
    private String f20451p;

    /* renamed from: q */
    private byte[] f20452q;

    /* renamed from: r */
    private AbstractC6687f f20453r;

    /* renamed from: s */
    private long f20454s = C6011c.f17743b;

    /* renamed from: t */
    private boolean f20455t;

    /* renamed from: com.google.android.exoplayer2.source.hls.e$b */
    /* loaded from: classes4.dex */
    public static final class C6485b {

        /* renamed from: a */
        public AbstractC6358c f20458a;

        /* renamed from: b */
        public boolean f20459b;

        /* renamed from: c */
        public C6507b.C6508a f20460c;

        public C6485b() {
            m49204a();
        }

        /* renamed from: a */
        public void m49204a() {
            this.f20458a = null;
            this.f20459b = false;
            this.f20460c = null;
        }
    }

    public C6483e(AbstractC6488g gVar, HlsPlaylistTracker hlsPlaylistTracker, C6507b.C6508a[] aVarArr, AbstractC6487f fVar, C6501o oVar, List<Format> list) {
        this.f20436a = gVar;
        this.f20441f = hlsPlaylistTracker;
        this.f20440e = aVarArr;
        this.f20439d = oVar;
        this.f20443h = list;
        Format[] formatArr = new Format[aVarArr.length];
        int[] iArr = new int[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            formatArr[i] = aVarArr[i].f20618b;
            iArr[i] = i;
        }
        this.f20437b = fVar.mo49203a(1);
        this.f20438c = fVar.mo49203a(3);
        this.f20442g = new TrackGroup(formatArr);
        this.f20453r = new C6486c(this.f20442g, iArr);
    }

    /* renamed from: a */
    public void m49221a() throws IOException {
        IOException iOException = this.f20446k;
        if (iOException == null) {
            C6507b.C6508a aVar = this.f20447l;
            if (aVar != null && this.f20455t) {
                this.f20441f.mo49102c(aVar);
                return;
            }
            return;
        }
        throw iOException;
    }

    /* renamed from: b */
    public TrackGroup m49210b() {
        return this.f20442g;
    }

    /* renamed from: a */
    public void m49212a(AbstractC6687f fVar) {
        this.f20453r = fVar;
    }

    /* renamed from: c */
    public AbstractC6687f m49209c() {
        return this.f20453r;
    }

    /* renamed from: d */
    public void m49208d() {
        this.f20446k = null;
    }

    /* renamed from: a */
    public void m49211a(boolean z) {
        this.f20444i = z;
    }

    /* renamed from: a */
    public void m49215a(C6490i iVar, long j, long j2, C6485b bVar) {
        long a;
        int a2 = iVar == null ? -1 : this.f20442g.m49638a(iVar.f19918d);
        long j3 = j2 - j;
        long a3 = m49220a(j);
        if (iVar != null && !this.f20448m) {
            long d = iVar.m49623d();
            j3 = Math.max(0L, j3 - d);
            if (a3 != C6011c.f17743b) {
                a3 = Math.max(0L, a3 - d);
            }
        }
        this.f20453r.mo48335a(j, j3, a3);
        int i = this.f20453r.mo48323i();
        boolean z = false;
        boolean z2 = a2 != i;
        C6507b.C6508a aVar = this.f20440e[i];
        if (!this.f20441f.mo49106b(aVar)) {
            bVar.f20460c = aVar;
            boolean z3 = this.f20455t;
            if (this.f20447l == aVar) {
                z = true;
            }
            this.f20455t = z3 & z;
            this.f20447l = aVar;
            return;
        }
        C6509c a4 = this.f20441f.mo49117a(aVar);
        this.f20448m = a4.f20630l;
        m49213a(a4);
        long c = a4.f20624f - this.f20441f.mo49104c();
        if (iVar == null || z2) {
            long j4 = a4.f20635q + c;
            long j5 = (iVar == null || this.f20448m) ? j2 : iVar.f19921g;
            if (a4.f20631m || j5 < j4) {
                a = C6812ad.m47768a((List<? extends Comparable<? super Long>>) a4.f20634p, Long.valueOf(j5 - c), true, !this.f20441f.mo49096e() || iVar == null) + a4.f20627i;
                if (a < a4.f20627i && iVar != null) {
                    aVar = this.f20440e[a2];
                    C6509c a5 = this.f20441f.mo49117a(aVar);
                    c = a5.f20624f - this.f20441f.mo49104c();
                    a = iVar.mo49585f();
                    a4 = a5;
                    i = a2;
                }
            } else {
                a = a4.f20627i + a4.f20634p.size();
            }
        } else {
            a = iVar.mo49585f();
        }
        int i2 = i;
        C6509c cVar = a4;
        long j6 = a;
        C6507b.C6508a aVar2 = aVar;
        if (j6 < cVar.f20627i) {
            this.f20446k = new BehindLiveWindowException();
            return;
        }
        int i3 = (int) (j6 - cVar.f20627i);
        if (i3 < cVar.f20634p.size()) {
            this.f20455t = false;
            C6785j jVar = null;
            this.f20447l = null;
            C6509c.C6511b bVar2 = cVar.f20634p.get(i3);
            if (bVar2.f20641f != null) {
                Uri a6 = C6811ac.m47804a(cVar.f20646r, bVar2.f20641f);
                if (!a6.equals(this.f20449n)) {
                    bVar.f20458a = m49219a(a6, bVar2.f20642g, i2, this.f20453r.mo48332b(), this.f20453r.mo48330c());
                    return;
                } else if (!C6812ad.m47778a((Object) bVar2.f20642g, (Object) this.f20451p)) {
                    m49218a(a6, bVar2.f20642g, this.f20450o);
                }
            } else {
                m49207e();
            }
            C6509c.C6511b bVar3 = bVar2.f20637b;
            if (bVar3 != null) {
                jVar = new C6785j(C6811ac.m47804a(cVar.f20646r, bVar3.f20636a), bVar3.f20643h, bVar3.f20644i, null);
            }
            C6785j jVar2 = jVar;
            long j7 = bVar2.f20640e + c;
            int i4 = cVar.f20626h + bVar2.f20639d;
            bVar.f20458a = new C6490i(this.f20436a, this.f20437b, new C6785j(C6811ac.m47804a(cVar.f20646r, bVar2.f20636a), bVar2.f20643h, bVar2.f20644i, null), jVar2, aVar2, this.f20443h, this.f20453r.mo48332b(), this.f20453r.mo48330c(), j7, j7 + bVar2.f20638c, j6, i4, bVar2.f20645j, this.f20444i, this.f20439d.m49135a(i4), iVar, cVar.f20633o, this.f20450o, this.f20452q);
        } else if (cVar.f20631m) {
            bVar.f20459b = true;
        } else {
            bVar.f20460c = aVar2;
            boolean z4 = this.f20455t;
            if (this.f20447l == aVar2) {
                z = true;
            }
            this.f20455t = z4 & z;
            this.f20447l = aVar2;
        }
    }

    /* renamed from: a */
    public void m49217a(AbstractC6358c cVar) {
        if (cVar instanceof C6484a) {
            C6484a aVar = (C6484a) cVar;
            this.f20445j = aVar.m49587c();
            m49218a(aVar.f19916b.f22351c, aVar.f20456a, aVar.m49205f());
        }
    }

    /* renamed from: a */
    public boolean m49216a(AbstractC6358c cVar, boolean z, IOException iOException) {
        if (z) {
            AbstractC6687f fVar = this.f20453r;
            if (C6367h.m49590a(fVar, fVar.mo48329c(this.f20442g.m49638a(cVar.f19918d)), iOException)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m49214a(C6507b.C6508a aVar, boolean z) {
        int c;
        int a = this.f20442g.m49638a(aVar.f20618b);
        if (a == -1 || (c = this.f20453r.mo48329c(a)) == -1) {
            return true;
        }
        this.f20455t = (this.f20447l == aVar) | this.f20455t;
        return !z || this.f20453r.mo48336a(c, 60000L);
    }

    /* renamed from: a */
    private long m49220a(long j) {
        return (this.f20454s > C6011c.f17743b ? 1 : (this.f20454s == C6011c.f17743b ? 0 : -1)) != 0 ? this.f20454s - j : C6011c.f17743b;
    }

    /* renamed from: a */
    private void m49213a(C6509c cVar) {
        this.f20454s = cVar.f20631m ? C6011c.f17743b : cVar.m49071a() - this.f20441f.mo49104c();
    }

    /* renamed from: a */
    private C6484a m49219a(Uri uri, String str, int i, int i2, Object obj) {
        return new C6484a(this.f20438c, new C6785j(uri, 0L, -1L, null, 1), this.f20440e[i].f20618b, i2, obj, this.f20445j, str);
    }

    /* renamed from: a */
    private void m49218a(Uri uri, String str, byte[] bArr) {
        byte[] byteArray = new BigInteger(C6812ad.m47737d(str).startsWith("0x") ? str.substring(2) : str, 16).toByteArray();
        byte[] bArr2 = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr2, (bArr2.length - byteArray.length) + length, byteArray.length - length);
        this.f20449n = uri;
        this.f20450o = bArr;
        this.f20451p = str;
        this.f20452q = bArr2;
    }

    /* renamed from: e */
    private void m49207e() {
        this.f20449n = null;
        this.f20450o = null;
        this.f20451p = null;
        this.f20452q = null;
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.e$c */
    /* loaded from: classes4.dex */
    private static final class C6486c extends AbstractC6678b {

        /* renamed from: a */
        private int f20461a;

        @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
        /* renamed from: b */
        public int mo48332b() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
        /* renamed from: c */
        public Object mo48330c() {
            return null;
        }

        public C6486c(TrackGroup trackGroup, int[] iArr) {
            super(trackGroup, iArr);
            this.f20461a = mo48333a(trackGroup.m49639a(0));
        }

        @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
        /* renamed from: a */
        public void mo48335a(long j, long j2, long j3) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (m48360b(this.f20461a, elapsedRealtime)) {
                for (int i = this.f21818h - 1; i >= 0; i--) {
                    if (!m48360b(i, elapsedRealtime)) {
                        this.f20461a = i;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }

        @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
        /* renamed from: a */
        public int mo48339a() {
            return this.f20461a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.hls.e$a */
    /* loaded from: classes4.dex */
    public static final class C6484a extends AbstractC6369j {

        /* renamed from: a */
        public final String f20456a;

        /* renamed from: j */
        private byte[] f20457j;

        public C6484a(AbstractC6782h hVar, C6785j jVar, Format format, int i, Object obj, byte[] bArr, String str) {
            super(hVar, jVar, 3, format, i, obj, bArr);
            this.f20456a = str;
        }

        @Override // com.google.android.exoplayer2.source.p204a.AbstractC6369j
        /* renamed from: a */
        protected void mo49206a(byte[] bArr, int i) throws IOException {
            this.f20457j = Arrays.copyOf(bArr, i);
        }

        /* renamed from: f */
        public byte[] m49205f() {
            return this.f20457j;
        }
    }
}
