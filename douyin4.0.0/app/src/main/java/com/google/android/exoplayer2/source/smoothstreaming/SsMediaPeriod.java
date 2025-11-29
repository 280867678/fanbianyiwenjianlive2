package com.google.android.exoplayer2.source.smoothstreaming;

import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.p189a.ChunkSampleStream;
import com.google.android.exoplayer2.source.smoothstreaming.SsChunkSource;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e */
/* loaded from: classes.dex */
public final class SsMediaPeriod implements MediaPeriod, SequenceableLoader.AbstractC2761a<ChunkSampleStream<SsChunkSource>> {

    /* renamed from: a */
    private static final int f18714a = 8;

    /* renamed from: b */
    private final SsChunkSource.AbstractC2735a f18715b;

    /* renamed from: c */
    private final LoaderErrorThrower f18716c;

    /* renamed from: d */
    private final int f18717d;

    /* renamed from: e */
    private final MediaSourceEventListener.C2745a f18718e;

    /* renamed from: f */
    private final Allocator f18719f;

    /* renamed from: g */
    private final TrackGroupArray f18720g;

    /* renamed from: h */
    private final TrackEncryptionBox[] f18721h;

    /* renamed from: i */
    private final CompositeSequenceableLoaderFactory f18722i;
    @Nullable

    /* renamed from: j */
    private MediaPeriod.AbstractC2728a f18723j;

    /* renamed from: k */
    private SsManifest f18724k;

    /* renamed from: l */
    private ChunkSampleStream<SsChunkSource>[] f18725l;

    /* renamed from: m */
    private SequenceableLoader f18726m;

    /* renamed from: n */
    private boolean f18727n;

    public SsMediaPeriod(SsManifest aVar, SsChunkSource.AbstractC2735a aVar2, CompositeSequenceableLoaderFactory gVar, int i, MediaSourceEventListener.C2745a aVar3, LoaderErrorThrower rVar, Allocator bVar) {
        this.f18715b = aVar2;
        this.f18716c = rVar;
        this.f18717d = i;
        this.f18718e = aVar3;
        this.f18719f = bVar;
        this.f18722i = gVar;
        this.f18720g = m24093b(aVar);
        SsManifest.C2743a aVar4 = aVar.f18835f;
        if (aVar4 != null) {
            this.f18721h = new TrackEncryptionBox[]{new TrackEncryptionBox(true, null, 8, m24095a(aVar4.f18840b), 0, 0, null)};
        } else {
            this.f18721h = null;
        }
        this.f18724k = aVar;
        this.f18725l = m24099a(0);
        this.f18726m = gVar.mo24209a(this.f18725l);
        aVar3.m24036a();
    }

    /* renamed from: a */
    public void m24097a(SsManifest aVar) {
        this.f18724k = aVar;
        for (ChunkSampleStream<SsChunkSource> fVar : this.f18725l) {
            fVar.m24777a().mo24101a(aVar);
        }
        this.f18723j.mo23927a((MediaPeriod.AbstractC2728a) this);
    }

    /* renamed from: f */
    public void m24092f() {
        for (ChunkSampleStream<SsChunkSource> fVar : this.f18725l) {
            fVar.m24756f();
        }
        this.f18723j = null;
        this.f18718e.m24019b();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo24010a(MediaPeriod.AbstractC2728a aVar, long j) {
        this.f18723j = aVar;
        aVar.mo24009a((MediaPeriod) this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: i_ */
    public void mo24003i_() throws IOException {
        this.f18716c.mo23023a();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public TrackGroupArray mo24007b() {
        return this.f18720g;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo24008a(TrackSelection[] fVarArr, boolean[] zArr, SampleStream[] xVarArr, boolean[] zArr2, long j) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < fVarArr.length; i++) {
            if (xVarArr[i] != null) {
                ChunkSampleStream fVar = (ChunkSampleStream) xVarArr[i];
                if (fVarArr[i] == null || !zArr[i]) {
                    fVar.m24756f();
                    xVarArr[i] = null;
                } else {
                    arrayList.add(fVar);
                }
            }
            if (xVarArr[i] == null && fVarArr[i] != null) {
                ChunkSampleStream<SsChunkSource> a = m24096a(fVarArr[i], j);
                arrayList.add(a);
                xVarArr[i] = a;
                zArr2[i] = true;
            }
        }
        this.f18725l = m24099a(arrayList.size());
        arrayList.toArray(this.f18725l);
        this.f18726m = this.f18722i.mo24209a(this.f18725l);
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo24011a(long j, boolean z) {
        for (ChunkSampleStream<SsChunkSource> fVar : this.f18725l) {
            fVar.m24772a(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    public void mo23931a(long j) {
        this.f18726m.mo23931a(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public boolean mo23930c(long j) {
        return this.f18726m.mo23930c(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    public long mo23928e() {
        return this.f18726m.mo23928e();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: c */
    public long mo24004c() {
        if (this.f18727n) {
            return C2423C.f15137b;
        }
        this.f18718e.m24014c();
        this.f18727n = true;
        return C2423C.f15137b;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    public long mo23929d() {
        return this.f18726m.mo23929d();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public long mo24006b(long j) {
        for (ChunkSampleStream<SsChunkSource> fVar : this.f18725l) {
            fVar.m24763b(j);
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo24012a(long j, SeekParameters aaVar) {
        ChunkSampleStream<SsChunkSource>[] fVarArr;
        for (ChunkSampleStream<SsChunkSource> fVar : this.f18725l) {
            if (fVar.f17817a == 2) {
                return fVar.m24773a(j, aaVar);
            }
        }
        return j;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo23927a(ChunkSampleStream<SsChunkSource> fVar) {
        this.f18723j.mo23927a((MediaPeriod.AbstractC2728a) this);
    }

    /* renamed from: a */
    private ChunkSampleStream<SsChunkSource> m24096a(TrackSelection fVar, long j) {
        int a = this.f18720g.m24794a(fVar.mo23487f());
        return new ChunkSampleStream<>(this.f18724k.f18836g[a].f18845a, null, null, this.f18715b.mo24100a(this.f18716c, this.f18724k, a, fVar, this.f18721h), this, this.f18719f, j, this.f18717d, this.f18718e);
    }

    /* renamed from: b */
    private static TrackGroupArray m24093b(SsManifest aVar) {
        TrackGroup[] trackGroupArr = new TrackGroup[aVar.f18836g.length];
        for (int i = 0; i < aVar.f18836g.length; i++) {
            trackGroupArr[i] = new TrackGroup(aVar.f18836g[i].f18854j);
        }
        return new TrackGroupArray(trackGroupArr);
    }

    /* renamed from: a */
    private static ChunkSampleStream<SsChunkSource>[] m24099a(int i) {
        return new ChunkSampleStream[i];
    }

    /* renamed from: a */
    private static byte[] m24095a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bArr.length; i += 2) {
            sb.append((char) bArr[i]);
        }
        String sb2 = sb.toString();
        byte[] decode = Base64.decode(sb2.substring(sb2.indexOf("<KID>") + 5, sb2.indexOf("</KID>")), 0);
        m24094a(decode, 0, 3);
        m24094a(decode, 1, 2);
        m24094a(decode, 4, 5);
        m24094a(decode, 6, 7);
        return decode;
    }

    /* renamed from: a */
    private static void m24094a(byte[] bArr, int i, int i2) {
        byte b = bArr[i];
        bArr[i] = bArr[i2];
        bArr[i2] = b;
    }
}
