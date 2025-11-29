package tencent.p278i6;

import java.util.ArrayList;
import java.util.Objects;
import tencent.p056b5.DrmSessionEventListener;
import tencent.p056b5.DrmSessionManager;
import tencent.p057b6.ChunkSampleStream;
import tencent.p278i6.SsChunkSource;
import tencent.p309j6.SsManifest;
import tencent.p650u6.ExoTrackSelection;
import tencent.p679v4.Format;
import tencent.p679v4.SeekParameters;
import tencent.p712w6.DefaultAllocator;
import tencent.p712w6.LoadErrorHandlingPolicy;
import tencent.p712w6.LoaderErrorThrower;
import tencent.p712w6.TransferListener;
import tencent.p804z5.CompositeSequenceableLoader;
import tencent.p804z5.DefaultCompositeSequenceableLoaderFactory;
import tencent.p804z5.MediaPeriod;
import tencent.p804z5.MediaSourceEventListener;
import tencent.p804z5.SampleStream;
import tencent.p804z5.SequenceableLoader;
import tencent.p804z5.TrackGroup;
import tencent.p804z5.TrackGroupArray;

/* renamed from: tencent.i6.d */
/* loaded from: classes.dex */
public final class SsMediaPeriod implements MediaPeriod, SequenceableLoader.AbstractC7160a<ChunkSampleStream<SsChunkSource>> {

    /* renamed from: a */
    public final SsChunkSource.AbstractC2381a f10785a;

    /* renamed from: b */
    public final TransferListener f10786b;

    /* renamed from: c */
    public final LoaderErrorThrower f10787c;

    /* renamed from: d */
    public final DrmSessionManager f10788d;

    /* renamed from: e */
    public final DrmSessionEventListener.C1030a f10789e;

    /* renamed from: f */
    public final LoadErrorHandlingPolicy f10790f;

    /* renamed from: g */
    public final MediaSourceEventListener.C7138a f10791g;

    /* renamed from: h */
    public final DefaultAllocator f10792h;

    /* renamed from: i */
    public final TrackGroupArray f10793i;

    /* renamed from: j */
    public final DefaultCompositeSequenceableLoaderFactory f10794j;

    /* renamed from: k */
    public MediaPeriod.AbstractC7131a f10795k;

    /* renamed from: l */
    public SsManifest f10796l;

    /* renamed from: m */
    public ChunkSampleStream<SsChunkSource>[] f10797m;

    /* renamed from: n */
    public SequenceableLoader f10798n;

    public SsMediaPeriod(SsManifest aVar, SsChunkSource.AbstractC2381a aVar2, TransferListener d0Var, DefaultCompositeSequenceableLoaderFactory sVar, DrmSessionManager xVar, DrmSessionEventListener.C1030a aVar3, LoadErrorHandlingPolicy wVar, MediaSourceEventListener.C7138a aVar4, LoaderErrorThrower yVar, DefaultAllocator nVar) {
        this.f10796l = aVar;
        this.f10785a = aVar2;
        this.f10786b = d0Var;
        this.f10787c = yVar;
        this.f10788d = xVar;
        this.f10789e = aVar3;
        this.f10790f = wVar;
        this.f10791g = aVar4;
        this.f10792h = nVar;
        this.f10794j = sVar;
        TrackGroup[] q0VarArr = new TrackGroup[aVar.f11542f.length];
        int i = 0;
        while (true) {
            SsManifest.C2593b[] bVarArr = aVar.f11542f;
            if (i < bVarArr.length) {
                Format[] y0VarArr = bVarArr[i].f11557j;
                Format[] y0VarArr2 = new Format[y0VarArr.length];
                for (int i2 = 0; i2 < y0VarArr.length; i2++) {
                    Format y0Var = y0VarArr[i2];
                    y0VarArr2[i2] = y0Var.m2583b(xVar.mo9748c(y0Var));
                }
                q0VarArr[i] = new TrackGroup(y0VarArr2);
                i++;
            } else {
                this.f10793i = new TrackGroupArray(q0VarArr);
                ChunkSampleStream<SsChunkSource>[] iVarArr = new ChunkSampleStream[0];
                this.f10797m = iVarArr;
                Objects.requireNonNull(sVar);
                this.f10798n = new CompositeSequenceableLoader(iVarArr);
                return;
            }
        }
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: b */
    public boolean mo219b() {
        return this.f10798n.mo219b();
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: c */
    public long mo218c(long j, SeekParameters w1Var) {
        ChunkSampleStream<SsChunkSource>[] iVarArr;
        for (ChunkSampleStream<SsChunkSource> iVar : this.f10797m) {
            if (iVar.f5895a == 2) {
                return iVar.f5899e.mo8144c(j, w1Var);
            }
        }
        return j;
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: d */
    public long mo217d() {
        return this.f10798n.mo217d();
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: e */
    public long mo216e() {
        return this.f10798n.mo216e();
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: f */
    public boolean mo215f(long j) {
        return this.f10798n.mo215f(j);
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: h */
    public void mo214h(long j) {
        this.f10798n.mo214h(j);
    }

    @Override // tencent.p804z5.SequenceableLoader.AbstractC7160a
    /* renamed from: j */
    public void mo212j(ChunkSampleStream<SsChunkSource> iVar) {
        this.f10795k.mo212j(this);
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: l */
    public long mo211l() {
        return -9223372036854775807L;
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: m */
    public void mo210m(MediaPeriod.AbstractC7131a aVar, long j) {
        this.f10795k = aVar;
        aVar.mo213i(this);
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: n */
    public long mo209n(ExoTrackSelection[] gVarArr, boolean[] zArr, SampleStream[] l0VarArr, boolean[] zArr2, long j) {
        int i;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < gVarArr.length) {
            if (l0VarArr[i2] != null) {
                ChunkSampleStream iVar = (ChunkSampleStream) l0VarArr[i2];
                if (gVarArr[i2] == null || !zArr[i2]) {
                    iVar.m9728B(null);
                    l0VarArr[i2] = null;
                } else {
                    ((SsChunkSource) iVar.f5899e).mo8136b(gVarArr[i2]);
                    arrayList.add(iVar);
                }
            }
            if (l0VarArr[i2] != null || gVarArr[i2] == null) {
                i = i2;
            } else {
                ExoTrackSelection gVar = gVarArr[i2];
                int a = this.f10793i.m236a(gVar.mo3084l());
                i = i2;
                ChunkSampleStream iVar2 = new ChunkSampleStream(this.f10796l.f11542f[a].f11548a, null, null, this.f10785a.mo8134a(this.f10787c, this.f10796l, a, gVar, this.f10786b), this, this.f10792h, j, this.f10788d, this.f10789e, this.f10790f, this.f10791g);
                arrayList.add(iVar2);
                l0VarArr[i] = iVar2;
                zArr2[i] = true;
            }
            i2 = i + 1;
        }
        ChunkSampleStream<SsChunkSource>[] iVarArr = new ChunkSampleStream[arrayList.size()];
        this.f10797m = iVarArr;
        arrayList.toArray(iVarArr);
        DefaultCompositeSequenceableLoaderFactory sVar = this.f10794j;
        ChunkSampleStream<SsChunkSource>[] iVarArr2 = this.f10797m;
        Objects.requireNonNull(sVar);
        this.f10798n = new CompositeSequenceableLoader(iVarArr2);
        return j;
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: o */
    public TrackGroupArray mo208o() {
        return this.f10793i;
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: s */
    public void mo207s() {
        this.f10787c.mo1843a();
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: t */
    public void mo206t(long j, boolean z) {
        for (ChunkSampleStream<SsChunkSource> iVar : this.f10797m) {
            iVar.m9725t(j, z);
        }
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: u */
    public long mo205u(long j) {
        for (ChunkSampleStream<SsChunkSource> iVar : this.f10797m) {
            iVar.m9726D(j);
        }
        return j;
    }
}
