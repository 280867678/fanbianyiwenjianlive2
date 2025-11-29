package p067e.p170j.p171a.p172a.p196r0.p203l0;

import android.support.annotation.Nullable;
import android.util.Base64;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import java.io.IOException;
import java.util.ArrayList;
import p067e.p170j.p171a.p172a.SeekParameters;
import p067e.p170j.p171a.p172a.p179m0.p184v.TrackEncryptionBox;
import p067e.p170j.p171a.p172a.p196r0.CompositeSequenceableLoaderFactory;
import p067e.p170j.p171a.p172a.p196r0.MediaPeriod;
import p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener;
import p067e.p170j.p171a.p172a.p196r0.SampleStream;
import p067e.p170j.p171a.p172a.p196r0.SequenceableLoader;
import p067e.p170j.p171a.p172a.p196r0.p198i0.ChunkSampleStream;
import p067e.p170j.p171a.p172a.p196r0.p203l0.SsChunkSource;
import p067e.p170j.p171a.p172a.p196r0.p203l0.p204f.SsManifest;
import p067e.p170j.p171a.p172a.p214t0.AbstractC4604f;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4617a0;
import p067e.p170j.p171a.p172a.p217v0.Allocator;
import p067e.p170j.p171a.p172a.p217v0.LoadErrorHandlingPolicy;
import p067e.p170j.p171a.p172a.p217v0.LoaderErrorThrower;

/* renamed from: e.j.a.a.r0.l0.d */
/* loaded from: classes.dex */
public final class SsMediaPeriod implements MediaPeriod, SequenceableLoader.AbstractC4494a<ChunkSampleStream<SsChunkSource>> {

    /* renamed from: b */
    public final SsChunkSource.AbstractC4556a f15533b;
    @Nullable

    /* renamed from: c */
    public final AbstractC4617a0 f15534c;

    /* renamed from: d */
    public final LoaderErrorThrower f15535d;

    /* renamed from: e */
    public final LoadErrorHandlingPolicy f15536e;

    /* renamed from: f */
    public final MediaSourceEventListener.C4483a f15537f;

    /* renamed from: g */
    public final Allocator f15538g;

    /* renamed from: h */
    public final TrackGroupArray f15539h;

    /* renamed from: i */
    public final TrackEncryptionBox[] f15540i;

    /* renamed from: j */
    public final CompositeSequenceableLoaderFactory f15541j;
    @Nullable

    /* renamed from: k */
    public MediaPeriod.AbstractC4573a f15542k;

    /* renamed from: l */
    public SsManifest f15543l;

    /* renamed from: m */
    public ChunkSampleStream<SsChunkSource>[] f15544m;

    /* renamed from: n */
    public SequenceableLoader f15545n;

    /* renamed from: o */
    public boolean f15546o;

    public SsMediaPeriod(SsManifest aVar, SsChunkSource.AbstractC4556a aVar2, @Nullable AbstractC4617a0 a0Var, CompositeSequenceableLoaderFactory rVar, LoadErrorHandlingPolicy vVar, MediaSourceEventListener.C4483a aVar3, LoaderErrorThrower wVar, Allocator dVar) {
        this.f15533b = aVar2;
        this.f15534c = a0Var;
        this.f15535d = wVar;
        this.f15536e = vVar;
        this.f15537f = aVar3;
        this.f15538g = dVar;
        this.f15541j = rVar;
        this.f15539h = m7138b(aVar);
        SsManifest.C4559a aVar4 = aVar.f15576e;
        if (aVar4 != null) {
            this.f15540i = new TrackEncryptionBox[]{new TrackEncryptionBox(true, null, 8, m7140a(aVar4.f15581b), 0, 0, null)};
        } else {
            this.f15540i = null;
        }
        this.f15543l = aVar;
        this.f15544m = m7144a(0);
        this.f15545n = rVar.mo7101a(this.f15544m);
        aVar3.m7676a();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod, p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: b */
    public boolean mo7022b(long j) {
        return this.f15545n.mo7022b(j);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: c */
    public void mo7021c() throws IOException {
        this.f15535d.mo6412a();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: d */
    public long mo7019d() {
        if (this.f15546o) {
            return -9223372036854775807L;
        }
        this.f15537f.m7647c();
        this.f15546o = true;
        return -9223372036854775807L;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: e */
    public TrackGroupArray mo7018e() {
        return this.f15539h;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod, p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: f */
    public long mo7017f() {
        return this.f15545n.mo7017f();
    }

    /* renamed from: a */
    public void m7142a(SsManifest aVar) {
        this.f15543l = aVar;
        for (ChunkSampleStream<SsChunkSource> gVar : this.f15544m) {
            gVar.m7536h().mo7147a(aVar);
        }
        this.f15542k.mo7111a((MediaPeriod.AbstractC4573a) this);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod, p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: b */
    public long mo7023b() {
        return this.f15545n.mo7023b();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod, p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: c */
    public void mo7020c(long j) {
        this.f15545n.mo7020c(j);
    }

    /* renamed from: b */
    public static TrackGroupArray m7138b(SsManifest aVar) {
        TrackGroup[] trackGroupArr = new TrackGroup[aVar.f15577f.length];
        int i = 0;
        while (true) {
            SsManifest.C4560b[] bVarArr = aVar.f15577f;
            if (i >= bVarArr.length) {
                return new TrackGroupArray(trackGroupArr);
            }
            trackGroupArr[i] = new TrackGroup(bVarArr[i].f15591j);
            i++;
        }
    }

    /* renamed from: a */
    public void m7145a() {
        for (ChunkSampleStream<SsChunkSource> gVar : this.f15544m) {
            gVar.m7532l();
        }
        this.f15542k = null;
        this.f15537f.m7654b();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    public void mo7025a(MediaPeriod.AbstractC4573a aVar, long j) {
        this.f15542k = aVar;
        aVar.mo7016a((MediaPeriod) this);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    public long mo7024a(AbstractC4604f[] fVarArr, boolean[] zArr, SampleStream[] d0VarArr, boolean[] zArr2, long j) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < fVarArr.length; i++) {
            if (d0VarArr[i] != null) {
                ChunkSampleStream gVar = (ChunkSampleStream) d0VarArr[i];
                if (fVarArr[i] == null || !zArr[i]) {
                    gVar.m7532l();
                    d0VarArr[i] = null;
                } else {
                    arrayList.add(gVar);
                }
            }
            if (d0VarArr[i] == null && fVarArr[i] != null) {
                ChunkSampleStream<SsChunkSource> a = m7141a(fVarArr[i], j);
                arrayList.add(a);
                d0VarArr[i] = a;
                zArr2[i] = true;
            }
        }
        this.f15544m = m7144a(arrayList.size());
        arrayList.toArray(this.f15544m);
        this.f15545n = this.f15541j.mo7101a(this.f15544m);
        return j;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    public void mo7026a(long j, boolean z) {
        for (ChunkSampleStream<SsChunkSource> gVar : this.f15544m) {
            gVar.m7550a(j, z);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    public long mo7028a(long j) {
        for (ChunkSampleStream<SsChunkSource> gVar : this.f15544m) {
            gVar.m7553a(j);
        }
        return j;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    public long mo7027a(long j, SeekParameters e0Var) {
        ChunkSampleStream<SsChunkSource>[] gVarArr;
        for (ChunkSampleStream<SsChunkSource> gVar : this.f15544m) {
            if (gVar.f15006b == 2) {
                return gVar.m7551a(j, e0Var);
            }
        }
        return j;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7111a(ChunkSampleStream<SsChunkSource> gVar) {
        this.f15542k.mo7111a((MediaPeriod.AbstractC4573a) this);
    }

    /* renamed from: a */
    public final ChunkSampleStream<SsChunkSource> m7141a(AbstractC4604f fVar, long j) {
        int a = this.f15539h.m19092a(fVar.mo6654a());
        return new ChunkSampleStream<>(this.f15543l.f15577f[a].f15582a, null, null, this.f15533b.mo7146a(this.f15535d, this.f15543l, a, fVar, this.f15540i, this.f15534c), this, this.f15538g, j, this.f15536e, this.f15537f);
    }

    /* renamed from: a */
    public static ChunkSampleStream<SsChunkSource>[] m7144a(int i) {
        return new ChunkSampleStream[i];
    }

    /* renamed from: a */
    public static byte[] m7140a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bArr.length; i += 2) {
            sb.append((char) bArr[i]);
        }
        String sb2 = sb.toString();
        byte[] decode = Base64.decode(sb2.substring(sb2.indexOf("<KID>") + 5, sb2.indexOf("</KID>")), 0);
        m7139a(decode, 0, 3);
        m7139a(decode, 1, 2);
        m7139a(decode, 4, 5);
        m7139a(decode, 6, 7);
        return decode;
    }

    /* renamed from: a */
    public static void m7139a(byte[] bArr, int i, int i2) {
        byte b = bArr[i];
        bArr[i] = bArr[i2];
        bArr[i2] = b;
    }
}
