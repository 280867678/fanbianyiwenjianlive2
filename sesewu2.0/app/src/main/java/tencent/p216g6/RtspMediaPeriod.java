package tencent.p216g6;

import android.net.Uri;
import android.os.Handler;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import java.io.IOException;
import java.net.BindException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import tencent.p092c9.ImmutableCollection;
import tencent.p092c9.ImmutableList;
import tencent.p092c9.RegularImmutableMap;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.SeekMap;
import tencent.p120d5.TrackOutput;
import tencent.p216g6.RtpDataChannel;
import tencent.p216g6.RtspClient;
import tencent.p216g6.RtspMediaPeriod;
import tencent.p583s1.outline;
import tencent.p650u6.ExoTrackSelection;
import tencent.p679v4.C;
import tencent.p679v4.Format;
import tencent.p679v4.FormatHolder;
import tencent.p679v4.SeekParameters;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p712w6.DefaultAllocator;
import tencent.p712w6.Loader;
import tencent.p774y6.C6958m0;
import tencent.p803z4.DecoderInputBuffer;
import tencent.p804z5.MediaPeriod;
import tencent.p804z5.SampleQueue;
import tencent.p804z5.SampleStream;
import tencent.p804z5.TrackGroup;
import tencent.p804z5.TrackGroupArray;

/* renamed from: tencent.g6.s */
/* loaded from: classes.dex */
public final class RtspMediaPeriod implements MediaPeriod {

    /* renamed from: a */
    public final DefaultAllocator f9793a;

    /* renamed from: c */
    public final C2126b f9795c;

    /* renamed from: d */
    public final RtspClient f9796d;

    /* renamed from: g */
    public final AbstractC2127c f9799g;

    /* renamed from: h */
    public final RtpDataChannel.AbstractC2112a f9800h;

    /* renamed from: i */
    public MediaPeriod.AbstractC7131a f9801i;

    /* renamed from: j */
    public ImmutableList<TrackGroup> f9802j;

    /* renamed from: k */
    public IOException f9803k;

    /* renamed from: l */
    public RtspMediaSource.C0302b f9804l;

    /* renamed from: m */
    public long f9805m;

    /* renamed from: o */
    public boolean f9807o;

    /* renamed from: p */
    public boolean f9808p;

    /* renamed from: q */
    public boolean f9809q;

    /* renamed from: r */
    public boolean f9810r;

    /* renamed from: s */
    public int f9811s;

    /* renamed from: t */
    public boolean f9812t;

    /* renamed from: b */
    public final Handler f9794b = C6958m0.m617l();

    /* renamed from: e */
    public final List<C2129e> f9797e = new ArrayList();

    /* renamed from: f */
    public final List<C2128d> f9798f = new ArrayList();

    /* renamed from: n */
    public long f9806n = -9223372036854775807L;

    /* compiled from: RtspMediaPeriod.java */
    /* renamed from: tencent.g6.s$b */
    /* loaded from: classes.dex */
    public final class C2126b implements ExtractorOutput, Loader.AbstractC6143b<RtpDataLoadable>, SampleQueue.AbstractC7158d, RtspClient.AbstractC2122f, RtspClient.AbstractC2121e {
        public C2126b(C2125a aVar) {
        }

        @Override // tencent.p120d5.ExtractorOutput
        /* renamed from: a */
        public void mo333a(SeekMap rVar) {
        }

        /* renamed from: b */
        public void m8453b(String str, Throwable th) {
            RtspMediaPeriod.this.f9803k = th == null ? new IOException(str) : new IOException(str, th);
        }

        /* renamed from: c */
        public void m8452c(RtspSessionTiming yVar, ImmutableList<RtspMediaTrack> rVar) {
            for (int i = 0; i < rVar.size(); i++) {
                RtspMediaPeriod sVar = RtspMediaPeriod.this;
                C2129e eVar = new C2129e(rVar.get(i), i, sVar.f9800h);
                eVar.f9817b.m1847h(eVar.f9816a.f9814b, sVar.f9795c, 0);
                RtspMediaPeriod.this.f9797e.add(eVar);
            }
            RtspMediaSource rtspMediaSource = ((C2107g) RtspMediaPeriod.this.f9799g).f9691a;
            Objects.requireNonNull(rtspMediaSource);
            rtspMediaSource.f1544k = C.m2788b(yVar.f9860b - yVar.f9859a);
            int i2 = (yVar.f9860b > (-9223372036854775807L) ? 1 : (yVar.f9860b == (-9223372036854775807L) ? 0 : -1));
            boolean z = true;
            rtspMediaSource.f1545l = !(i2 == 0);
            if (i2 != 0) {
                z = false;
            }
            rtspMediaSource.f1546m = z;
            rtspMediaSource.f1547n = false;
            rtspMediaSource.m12011z();
        }

        @Override // tencent.p120d5.ExtractorOutput
        /* renamed from: g */
        public void mo332g() {
        }

        @Override // tencent.p804z5.SampleQueue.AbstractC7158d
        /* renamed from: i */
        public void mo275i(Format y0Var) {
            final RtspMediaPeriod sVar = RtspMediaPeriod.this;
            sVar.f9794b.post(new Runnable() { // from class: tencent.g6.e
                @Override // java.lang.Runnable
                public final void run() {
                    RtspMediaPeriod sVar2 = RtspMediaPeriod.this;
                    if (!(sVar2.f9808p || sVar2.f9809q)) {
                        for (int i = 0; i < sVar2.f9797e.size(); i++) {
                            if (sVar2.f9797e.get(i).f9818c.m282t() == null) {
                                return;
                            }
                        }
                        sVar2.f9809q = true;
                        ImmutableList r = ImmutableList.m9427r(sVar2.f9797e);
                        AnimatorSetCompat.m2334k(4, "initialCapacity");
                        Object[] objArr = new Object[4];
                        int i2 = 0;
                        int i3 = 0;
                        while (i2 < r.size()) {
                            Format t = ((RtspMediaPeriod.C2129e) r.get(i2)).f9818c.m282t();
                            Objects.requireNonNull(t);
                            TrackGroup q0Var = new TrackGroup(t);
                            int i4 = i3 + 1;
                            if (objArr.length < i4) {
                                objArr = Arrays.copyOf(objArr, ImmutableCollection.AbstractC1319b.m9432a(objArr.length, i4));
                            }
                            objArr[i3] = q0Var;
                            i2++;
                            i3 = i4;
                        }
                        sVar2.f9802j = ImmutableList.m9429p(objArr, i3);
                        MediaPeriod.AbstractC7131a aVar = sVar2.f9801i;
                        Objects.requireNonNull(aVar);
                        aVar.mo213i(sVar2);
                    }
                }
            });
        }

        @Override // tencent.p712w6.Loader.AbstractC6143b
        /* renamed from: k */
        public void mo330k(RtpDataLoadable kVar, long j, long j2, boolean z) {
        }

        @Override // tencent.p712w6.Loader.AbstractC6143b
        /* renamed from: p */
        public Loader.C6144c mo329p(RtpDataLoadable kVar, long j, long j2, IOException iOException, int i) {
            RtpDataLoadable kVar2 = kVar;
            RtspMediaPeriod sVar = RtspMediaPeriod.this;
            if (!sVar.f9809q) {
                sVar.f9803k = iOException;
            } else if (iOException.getCause() instanceof BindException) {
                RtspMediaPeriod sVar2 = RtspMediaPeriod.this;
                int i2 = sVar2.f9811s;
                sVar2.f9811s = i2 + 1;
                if (i2 < 3) {
                    return Loader.f23551d;
                }
            } else {
                RtspMediaPeriod.this.f9804l = new RtspMediaSource.C0302b(kVar2.f9719b.f9823b.toString(), iOException);
            }
            return Loader.f23552e;
        }

        @Override // tencent.p120d5.ExtractorOutput
        /* renamed from: q */
        public TrackOutput mo328q(int i, int i2) {
            C2129e eVar = RtspMediaPeriod.this.f9797e.get(i);
            Objects.requireNonNull(eVar);
            return eVar.f9818c;
        }

        @Override // tencent.p712w6.Loader.AbstractC6143b
        /* renamed from: r */
        public void mo327r(RtpDataLoadable kVar, long j, long j2) {
            RtpDataLoadable kVar2 = kVar;
            int i = 0;
            if (RtspMediaPeriod.this.mo216e() == 0) {
                RtspMediaPeriod sVar = RtspMediaPeriod.this;
                if (!sVar.f9812t) {
                    RtspClient qVar = sVar.f9796d;
                    Objects.requireNonNull(qVar);
                    try {
                        qVar.close();
                        RtspMessageChannel uVar = new RtspMessageChannel(new RtspClient.C2119c());
                        qVar.f9779i = uVar;
                        uVar.m8448b(RtspClient.m8467Q(qVar.f9773c));
                        qVar.f9780j = null;
                        qVar.f9784n = false;
                        qVar.f9782l = null;
                    } catch (IOException e) {
                        RtspMediaPeriod.this.f9804l = new RtspMediaSource.C0302b(e);
                    }
                    RtpDataChannel.AbstractC2112a b = sVar.f9800h.mo8473b();
                    if (b == null) {
                        sVar.f9804l = new RtspMediaSource.C0302b("No fallback data channel factory for TCP retry");
                    } else {
                        ArrayList arrayList = new ArrayList(sVar.f9797e.size());
                        ArrayList arrayList2 = new ArrayList(sVar.f9798f.size());
                        for (int i2 = 0; i2 < sVar.f9797e.size(); i2++) {
                            C2129e eVar = sVar.f9797e.get(i2);
                            if (!eVar.f9819d) {
                                C2129e eVar2 = new C2129e(eVar.f9816a.f9813a, i2, b);
                                arrayList.add(eVar2);
                                eVar2.f9817b.m1847h(eVar2.f9816a.f9814b, RtspMediaPeriod.this.f9795c, 0);
                                if (sVar.f9798f.contains(eVar.f9816a)) {
                                    arrayList2.add(eVar2.f9816a);
                                }
                            } else {
                                arrayList.add(eVar);
                            }
                        }
                        ImmutableList r = ImmutableList.m9427r(sVar.f9797e);
                        sVar.f9797e.clear();
                        sVar.f9797e.addAll(arrayList);
                        sVar.f9798f.clear();
                        sVar.f9798f.addAll(arrayList2);
                        while (i < r.size()) {
                            ((C2129e) r.get(i)).m8450a();
                            i++;
                        }
                    }
                    RtspMediaPeriod.this.f9812t = true;
                    return;
                }
                return;
            }
            while (i < RtspMediaPeriod.this.f9797e.size()) {
                C2129e eVar3 = RtspMediaPeriod.this.f9797e.get(i);
                if (eVar3.f9816a.f9814b == kVar2) {
                    eVar3.m8450a();
                    return;
                }
                i++;
            }
        }
    }

    /* compiled from: RtspMediaPeriod.java */
    /* renamed from: tencent.g6.s$c */
    /* loaded from: classes.dex */
    public interface AbstractC2127c {
    }

    /* compiled from: RtspMediaPeriod.java */
    /* renamed from: tencent.g6.s$d */
    /* loaded from: classes.dex */
    public final class C2128d {

        /* renamed from: a */
        public final RtspMediaTrack f9813a;

        /* renamed from: b */
        public final RtpDataLoadable f9814b;

        /* renamed from: c */
        public String f9815c;

        public C2128d(RtspMediaTrack tVar, int i, RtpDataChannel.AbstractC2112a aVar) {
            this.f9813a = tVar;
            this.f9814b = new RtpDataLoadable(i, tVar, new C2106f(this), RtspMediaPeriod.this.f9795c, aVar);
        }

        /* renamed from: a */
        public Uri m8451a() {
            return this.f9814b.f9719b.f9823b;
        }
    }

    /* compiled from: RtspMediaPeriod.java */
    /* renamed from: tencent.g6.s$e */
    /* loaded from: classes.dex */
    public final class C2129e {

        /* renamed from: a */
        public final C2128d f9816a;

        /* renamed from: b */
        public final Loader f9817b;

        /* renamed from: c */
        public final SampleQueue f9818c;

        /* renamed from: d */
        public boolean f9819d;

        /* renamed from: e */
        public boolean f9820e;

        public C2129e(RtspMediaTrack tVar, int i, RtpDataChannel.AbstractC2112a aVar) {
            this.f9816a = new C2128d(tVar, i, aVar);
            this.f9817b = new Loader(outline.m3609p(55, "ExoPlayer:RtspMediaPeriod:RtspLoaderWrapper ", i));
            SampleQueue g = SampleQueue.m295g(RtspMediaPeriod.this.f9793a);
            this.f9818c = g;
            g.f27134g = RtspMediaPeriod.this.f9795c;
        }

        /* renamed from: a */
        public void m8450a() {
            if (!this.f9819d) {
                this.f9816a.f9814b.f9725h = true;
                this.f9819d = true;
                RtspMediaPeriod sVar = RtspMediaPeriod.this;
                sVar.f9807o = true;
                for (int i = 0; i < sVar.f9797e.size(); i++) {
                    sVar.f9807o &= sVar.f9797e.get(i).f9819d;
                }
            }
        }
    }

    /* compiled from: RtspMediaPeriod.java */
    /* renamed from: tencent.g6.s$f */
    /* loaded from: classes.dex */
    public final class C2130f implements SampleStream {

        /* renamed from: a */
        public final int f9821a;

        public C2130f(int i) {
            this.f9821a = i;
        }

        @Override // tencent.p804z5.SampleStream
        /* renamed from: a */
        public void mo234a() {
            RtspMediaSource.C0302b bVar = RtspMediaPeriod.this.f9804l;
            if (bVar != null) {
                throw bVar;
            }
        }

        @Override // tencent.p804z5.SampleStream
        /* renamed from: g */
        public boolean mo233g() {
            RtspMediaPeriod sVar = RtspMediaPeriod.this;
            C2129e eVar = sVar.f9797e.get(this.f9821a);
            return eVar.f9818c.m279w(eVar.f9819d);
        }

        @Override // tencent.p804z5.SampleStream
        /* renamed from: i */
        public int mo232i(FormatHolder z0Var, DecoderInputBuffer fVar, int i) {
            RtspMediaPeriod sVar = RtspMediaPeriod.this;
            C2129e eVar = sVar.f9797e.get(this.f9821a);
            return eVar.f9818c.m306C(z0Var, fVar, i, eVar.f9819d);
        }

        @Override // tencent.p804z5.SampleStream
        /* renamed from: q */
        public int mo231q(long j) {
            return 0;
        }
    }

    public RtspMediaPeriod(DefaultAllocator nVar, RtpDataChannel.AbstractC2112a aVar, Uri uri, AbstractC2127c cVar, String str) {
        this.f9793a = nVar;
        this.f9800h = aVar;
        this.f9799g = cVar;
        C2126b bVar = new C2126b(null);
        this.f9795c = bVar;
        this.f9796d = new RtspClient(bVar, bVar, str, uri);
    }

    /* renamed from: a */
    public final boolean m8455a() {
        return this.f9806n != -9223372036854775807L;
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: b */
    public boolean mo219b() {
        return !this.f9807o;
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: c */
    public long mo218c(long j, SeekParameters w1Var) {
        return j;
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: d */
    public long mo217d() {
        return mo216e();
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: e */
    public long mo216e() {
        if (this.f9807o || this.f9797e.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (m8455a()) {
            return this.f9806n;
        }
        long j = RecyclerView.FOREVER_NS;
        boolean z = true;
        for (int i = 0; i < this.f9797e.size(); i++) {
            C2129e eVar = this.f9797e.get(i);
            if (!eVar.f9819d) {
                j = Math.min(j, eVar.f9818c.m287o());
                z = false;
            }
        }
        return (z || j == Long.MIN_VALUE) ? this.f9805m : j;
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: f */
    public boolean mo215f(long j) {
        return !this.f9807o;
    }

    /* renamed from: g */
    public final void m8454g() {
        boolean z = true;
        for (int i = 0; i < this.f9798f.size(); i++) {
            z &= this.f9798f.get(i).f9815c != null;
        }
        if (z && this.f9810r) {
            RtspClient qVar = this.f9796d;
            qVar.f9776f.addAll(this.f9798f);
            qVar.m8462s();
        }
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: h */
    public void mo214h(long j) {
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: l */
    public long mo211l() {
        return -9223372036854775807L;
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: m */
    public void mo210m(MediaPeriod.AbstractC7131a aVar, long j) {
        this.f9801i = aVar;
        try {
            this.f9796d.m8466S();
        } catch (IOException e) {
            this.f9803k = e;
            RtspClient qVar = this.f9796d;
            int i = C6958m0.f26345a;
            if (qVar != null) {
                try {
                    qVar.close();
                } catch (IOException unused) {
                }
            }
        }
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: n */
    public long mo209n(ExoTrackSelection[] gVarArr, boolean[] zArr, SampleStream[] l0VarArr, boolean[] zArr2, long j) {
        for (int i = 0; i < gVarArr.length; i++) {
            if (l0VarArr[i] != null && (gVarArr[i] == null || !zArr[i])) {
                l0VarArr[i] = null;
            }
        }
        this.f9798f.clear();
        for (int i2 = 0; i2 < gVarArr.length; i2++) {
            ExoTrackSelection gVar = gVarArr[i2];
            if (gVar != null) {
                TrackGroup l = gVar.mo3084l();
                ImmutableList<TrackGroup> rVar = this.f9802j;
                Objects.requireNonNull(rVar);
                int indexOf = rVar.indexOf(l);
                List<C2128d> list = this.f9798f;
                C2129e eVar = this.f9797e.get(indexOf);
                Objects.requireNonNull(eVar);
                list.add(eVar.f9816a);
                if (this.f9802j.contains(l) && l0VarArr[i2] == null) {
                    l0VarArr[i2] = new C2130f(indexOf);
                    zArr2[i2] = true;
                }
            }
        }
        for (int i3 = 0; i3 < this.f9797e.size(); i3++) {
            C2129e eVar2 = this.f9797e.get(i3);
            if (!this.f9798f.contains(eVar2.f9816a)) {
                eVar2.m8450a();
            }
        }
        this.f9810r = true;
        m8454g();
        return j;
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: o */
    public TrackGroupArray mo208o() {
        C5817h0.m2426r(this.f9809q);
        ImmutableList<TrackGroup> rVar = this.f9802j;
        Objects.requireNonNull(rVar);
        return new TrackGroupArray((TrackGroup[]) rVar.toArray(new TrackGroup[0]));
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: s */
    public void mo207s() {
        IOException iOException = this.f9803k;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: t */
    public void mo206t(long j, boolean z) {
        if (!m8455a()) {
            for (int i = 0; i < this.f9797e.size(); i++) {
                C2129e eVar = this.f9797e.get(i);
                if (!eVar.f9819d) {
                    eVar.f9818c.m293i(j, z, true);
                }
            }
        }
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: u */
    public long mo205u(long j) {
        boolean z;
        if (m8455a()) {
            return this.f9806n;
        }
        int i = 0;
        while (true) {
            if (i >= this.f9797e.size()) {
                z = true;
                break;
            } else if (!this.f9797e.get(i).f9818c.m302G(j, false)) {
                z = false;
                break;
            } else {
                i++;
            }
        }
        if (z) {
            return j;
        }
        this.f9805m = j;
        this.f9806n = j;
        RtspClient qVar = this.f9796d;
        RtspClient.C2120d dVar = qVar.f9778h;
        Uri uri = qVar.f9773c;
        String str = qVar.f9780j;
        Objects.requireNonNull(str);
        dVar.m8458c(dVar.m8460a(5, str, RegularImmutableMap.f6714g, uri));
        qVar.f9785o = j;
        for (int i2 = 0; i2 < this.f9797e.size(); i2++) {
            C2129e eVar = this.f9797e.get(i2);
            if (!eVar.f9819d) {
                RtpExtractor lVar = eVar.f9816a.f9814b.f9724g;
                Objects.requireNonNull(lVar);
                synchronized (lVar.f9732e) {
                    lVar.f9738k = true;
                }
                eVar.f9818c.m304E(false);
                eVar.f9818c.f27148u = j;
            }
        }
        return j;
    }
}
