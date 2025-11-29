package tencent.p153e6;

import android.net.Uri;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p056b5.DrmInitData;
import tencent.p056b5.DrmSessionEventListener;
import tencent.p056b5.DrmSessionManager;
import tencent.p153e6.HlsSampleStreamWrapper;
import tencent.p185f6.DefaultHlsPlaylistTracker;
import tencent.p185f6.HlsPlaylistTracker;
import tencent.p525q5.Metadata;
import tencent.p679v4.Format;
import tencent.p679v4.ParserException;
import tencent.p679v4.SeekParameters;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p712w6.DefaultAllocator;
import tencent.p712w6.LoadErrorHandlingPolicy;
import tencent.p712w6.TransferListener;
import tencent.p774y6.C6958m0;
import tencent.p774y6.MimeTypes;
import tencent.p804z5.CompositeSequenceableLoader;
import tencent.p804z5.DefaultCompositeSequenceableLoaderFactory;
import tencent.p804z5.MediaPeriod;
import tencent.p804z5.MediaSourceEventListener;
import tencent.p804z5.SampleStream;
import tencent.p804z5.SequenceableLoader;
import tencent.p804z5.TrackGroup;
import tencent.p804z5.TrackGroupArray;

/* renamed from: tencent.e6.o */
/* loaded from: classes.dex */
public final class HlsMediaPeriod implements MediaPeriod, HlsSampleStreamWrapper.AbstractC1719b, HlsPlaylistTracker.AbstractC1858b {

    /* renamed from: a */
    public final HlsExtractorFactory f8330a;

    /* renamed from: b */
    public final HlsPlaylistTracker f8331b;

    /* renamed from: c */
    public final HlsDataSourceFactory f8332c;

    /* renamed from: d */
    public final TransferListener f8333d;

    /* renamed from: e */
    public final DrmSessionManager f8334e;

    /* renamed from: f */
    public final DrmSessionEventListener.C1030a f8335f;

    /* renamed from: g */
    public final LoadErrorHandlingPolicy f8336g;

    /* renamed from: h */
    public final MediaSourceEventListener.C7138a f8337h;

    /* renamed from: i */
    public final DefaultAllocator f8338i;

    /* renamed from: l */
    public final DefaultCompositeSequenceableLoaderFactory f8341l;

    /* renamed from: m */
    public final boolean f8342m;

    /* renamed from: n */
    public final int f8343n;

    /* renamed from: o */
    public final boolean f8344o;

    /* renamed from: p */
    public MediaPeriod.AbstractC7131a f8345p;

    /* renamed from: q */
    public int f8346q;

    /* renamed from: r */
    public TrackGroupArray f8347r;

    /* renamed from: u */
    public int f8350u;

    /* renamed from: v */
    public SequenceableLoader f8351v = new CompositeSequenceableLoader(new SequenceableLoader[0]);

    /* renamed from: j */
    public final IdentityHashMap<SampleStream, Integer> f8339j = new IdentityHashMap<>();

    /* renamed from: k */
    public final TimestampAdjusterProvider f8340k = new TimestampAdjusterProvider();

    /* renamed from: s */
    public HlsSampleStreamWrapper[] f8348s = new HlsSampleStreamWrapper[0];

    /* renamed from: t */
    public HlsSampleStreamWrapper[] f8349t = new HlsSampleStreamWrapper[0];

    public HlsMediaPeriod(HlsExtractorFactory kVar, HlsPlaylistTracker kVar2, HlsDataSourceFactory jVar, TransferListener d0Var, DrmSessionManager xVar, DrmSessionEventListener.C1030a aVar, LoadErrorHandlingPolicy wVar, MediaSourceEventListener.C7138a aVar2, DefaultAllocator nVar, DefaultCompositeSequenceableLoaderFactory sVar, boolean z, int i, boolean z2) {
        this.f8330a = kVar;
        this.f8331b = kVar2;
        this.f8332c = jVar;
        this.f8333d = d0Var;
        this.f8334e = xVar;
        this.f8335f = aVar;
        this.f8336g = wVar;
        this.f8337h = aVar2;
        this.f8338i = nVar;
        this.f8341l = sVar;
        this.f8342m = z;
        this.f8343n = i;
        this.f8344o = z2;
        Objects.requireNonNull(sVar);
    }

    /* renamed from: p */
    public static Format m8923p(Format y0Var, Format y0Var2, boolean z) {
        String str;
        int i;
        String str2;
        int i2;
        Metadata aVar;
        String str3;
        int i3 = 0;
        int i4 = -1;
        if (y0Var2 != null) {
            str3 = y0Var2.f22202i;
            aVar = y0Var2.f22203j;
            int i5 = y0Var2.f22218y;
            i3 = y0Var2.f22197d;
            int i6 = y0Var2.f22198e;
            String str4 = y0Var2.f22196c;
            str = y0Var2.f22195b;
            i = i5;
            i2 = i6;
            str2 = str4;
        } else {
            String s = C6958m0.m610s(y0Var.f22202i, 1);
            Metadata aVar2 = y0Var.f22203j;
            if (z) {
                int i7 = y0Var.f22218y;
                int i8 = y0Var.f22197d;
                int i9 = y0Var.f22198e;
                str2 = y0Var.f22196c;
                str3 = s;
                str = y0Var.f22195b;
                i = i7;
                i3 = i8;
                aVar = aVar2;
                i2 = i9;
            } else {
                str2 = null;
                i = -1;
                str3 = s;
                str = null;
                aVar = aVar2;
                i2 = 0;
            }
        }
        String e = MimeTypes.m573e(str3);
        int i10 = z ? y0Var.f22199f : -1;
        if (z) {
            i4 = y0Var.f22200g;
        }
        Format.C5784b bVar = new Format.C5784b();
        bVar.f22224a = y0Var.f22194a;
        bVar.f22225b = str;
        bVar.f22233j = y0Var.f22204k;
        bVar.f22234k = e;
        bVar.f22231h = str3;
        bVar.f22232i = aVar;
        bVar.f22229f = i10;
        bVar.f22230g = i4;
        bVar.f22247x = i;
        bVar.f22227d = i3;
        bVar.f22228e = i2;
        bVar.f22226c = str2;
        return bVar.m2579a();
    }

    @Override // tencent.p185f6.HlsPlaylistTracker.AbstractC1858b
    /* renamed from: a */
    public void mo8685a() {
        HlsSampleStreamWrapper[] qVarArr;
        for (HlsSampleStreamWrapper qVar : this.f8348s) {
            if (!qVar.f8391m.isEmpty()) {
                HlsMediaChunk mVar = (HlsMediaChunk) AnimatorSetCompat.m2361T(qVar.f8391m);
                int b = qVar.f8376c.m8933b(mVar);
                if (b == 1) {
                    mVar.f8313K = true;
                } else if (b == 2 && !qVar.f8377c0 && qVar.f8387i.m1850e()) {
                    qVar.f8387i.m1853b();
                }
            }
        }
        this.f8345p.mo212j(this);
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: b */
    public boolean mo219b() {
        return this.f8351v.mo219b();
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: c */
    public long mo218c(long j, SeekParameters w1Var) {
        return j;
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: d */
    public long mo217d() {
        return this.f8351v.mo217d();
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: e */
    public long mo216e() {
        return this.f8351v.mo216e();
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: f */
    public boolean mo215f(long j) {
        HlsSampleStreamWrapper[] qVarArr;
        if (this.f8347r != null) {
            return this.f8351v.mo215f(j);
        }
        for (HlsSampleStreamWrapper qVar : this.f8348s) {
            if (!qVar.f8358C) {
                qVar.mo215f(qVar.f8370Y);
            }
        }
        return false;
    }

    @Override // tencent.p185f6.HlsPlaylistTracker.AbstractC1858b
    /* renamed from: g */
    public boolean mo8684g(Uri uri, long j) {
        boolean z;
        int t;
        boolean z2 = true;
        for (HlsSampleStreamWrapper qVar : this.f8348s) {
            HlsChunkSource iVar = qVar.f8376c;
            int i = 0;
            while (true) {
                Uri[] uriArr = iVar.f8276e;
                if (i >= uriArr.length) {
                    i = -1;
                    break;
                } else if (uriArr[i].equals(uri)) {
                    break;
                } else {
                    i++;
                }
            }
            if (!(i == -1 || (t = iVar.f8287p.mo3083t(i)) == -1)) {
                iVar.f8289r |= uri.equals(iVar.f8285n);
                if (j != -9223372036854775807L && !iVar.f8287p.mo3105a(t, j)) {
                    z = false;
                    z2 &= z;
                }
            }
            z = true;
            z2 &= z;
        }
        this.f8345p.mo212j(this);
        return z2;
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: h */
    public void mo214h(long j) {
        this.f8351v.mo214h(j);
    }

    @Override // tencent.p804z5.SequenceableLoader.AbstractC7160a
    /* renamed from: j */
    public void mo212j(HlsSampleStreamWrapper qVar) {
        this.f8345p.mo212j(this);
    }

    /* renamed from: k */
    public final HlsSampleStreamWrapper m8924k(int i, Uri[] uriArr, Format[] y0VarArr, Format y0Var, List<Format> list, Map<String, DrmInitData> map, long j) {
        return new HlsSampleStreamWrapper(i, this, new HlsChunkSource(this.f8330a, this.f8331b, uriArr, y0VarArr, this.f8332c, this.f8333d, this.f8340k, list), map, this.f8338i, j, y0Var, this.f8334e, this.f8335f, this.f8336g, this.f8337h, this.f8343n);
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: l */
    public long mo211l() {
        return -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0235  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v43, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v44, types: [java.util.HashMap] */
    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo210m(tencent.p804z5.MediaPeriod.AbstractC7131a r23, long r24) {
        /*
            Method dump skipped, instructions count: 1012
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p153e6.HlsMediaPeriod.mo210m(tencent.z5.b0$a, long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0263  */
    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo209n(tencent.p650u6.ExoTrackSelection[] r36, boolean[] r37, tencent.p804z5.SampleStream[] r38, boolean[] r39, long r40) {
        /*
            Method dump skipped, instructions count: 833
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p153e6.HlsMediaPeriod.mo209n(tencent.u6.g[], boolean[], tencent.z5.l0[], boolean[], long):long");
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: o */
    public TrackGroupArray mo208o() {
        TrackGroupArray r0Var = this.f8347r;
        Objects.requireNonNull(r0Var);
        return r0Var;
    }

    /* renamed from: q */
    public void m8922q() {
        HlsSampleStreamWrapper[] qVarArr;
        HlsSampleStreamWrapper[] qVarArr2;
        int i = this.f8346q - 1;
        this.f8346q = i;
        if (i <= 0) {
            int i2 = 0;
            for (HlsSampleStreamWrapper qVar : this.f8348s) {
                qVar.m8909v();
                i2 += qVar.f8363R.f27210a;
            }
            TrackGroup[] q0VarArr = new TrackGroup[i2];
            int i3 = 0;
            for (HlsSampleStreamWrapper qVar2 : this.f8348s) {
                qVar2.m8909v();
                int i4 = qVar2.f8363R.f27210a;
                for (int i5 = 0; i5 < i4; i5++) {
                    i3++;
                    qVar2.m8909v();
                    q0VarArr[i3] = qVar2.f8363R.f27211b[i5];
                }
            }
            this.f8347r = new TrackGroupArray(q0VarArr);
            this.f8345p.mo213i(this);
        }
    }

    /* renamed from: r */
    public void m8921r() {
        HlsSampleStreamWrapper[] qVarArr;
        ((DefaultHlsPlaylistTracker) this.f8331b).f8799e.remove(this);
        for (HlsSampleStreamWrapper qVar : this.f8348s) {
            if (qVar.f8358C) {
                for (HlsSampleStreamWrapper.C1721d dVar : qVar.f8399u) {
                    dVar.m307B();
                }
            }
            qVar.f8387i.m1848g(qVar);
            qVar.f8395q.removeCallbacksAndMessages(null);
            qVar.f8362Q = true;
            qVar.f8396r.clear();
        }
        this.f8345p = null;
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: s */
    public void mo207s() {
        HlsSampleStreamWrapper[] qVarArr;
        for (HlsSampleStreamWrapper qVar : this.f8348s) {
            qVar.m8914E();
            if (qVar.f8377c0 && !qVar.f8358C) {
                throw new ParserException("Loading finished before preparation is complete.");
            }
        }
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: t */
    public void mo206t(long j, boolean z) {
        HlsSampleStreamWrapper[] qVarArr;
        for (HlsSampleStreamWrapper qVar : this.f8349t) {
            if (qVar.f8357B && !qVar.m8916C()) {
                int length = qVar.f8399u.length;
                for (int i = 0; i < length; i++) {
                    qVar.f8399u[i].m293i(j, z, qVar.f8368W[i]);
                }
            }
        }
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: u */
    public long mo205u(long j) {
        HlsSampleStreamWrapper[] qVarArr = this.f8349t;
        if (qVarArr.length > 0) {
            boolean H = qVarArr[0].m8911H(j, false);
            int i = 1;
            while (true) {
                HlsSampleStreamWrapper[] qVarArr2 = this.f8349t;
                if (i >= qVarArr2.length) {
                    break;
                }
                qVarArr2[i].m8911H(j, H);
                i++;
            }
            if (H) {
                this.f8340k.f8424a.clear();
            }
        }
        return j;
    }
}
