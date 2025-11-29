package com.google.android.exoplayer2.source.smoothstreaming;

import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.p169a.ChunkSampleStream;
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
public final class SsMediaPeriod implements MediaPeriod, SequenceableLoader.AbstractC2399a<ChunkSampleStream<SsChunkSource>> {

    /* renamed from: a */
    private static final int f16688a = 8;

    /* renamed from: b */
    private final SsChunkSource.AbstractC2373a f16689b;

    /* renamed from: c */
    private final LoaderErrorThrower f16690c;

    /* renamed from: d */
    private final int f16691d;

    /* renamed from: e */
    private final MediaSourceEventListener.C2383a f16692e;

    /* renamed from: f */
    private final Allocator f16693f;

    /* renamed from: g */
    private final TrackGroupArray f16694g;

    /* renamed from: h */
    private final TrackEncryptionBox[] f16695h;

    /* renamed from: i */
    private final CompositeSequenceableLoaderFactory f16696i;
    @Nullable

    /* renamed from: j */
    private MediaPeriod.AbstractC2366a f16697j;

    /* renamed from: k */
    private SsManifest f16698k;

    /* renamed from: l */
    private ChunkSampleStream<SsChunkSource>[] f16699l;

    /* renamed from: m */
    private SequenceableLoader f16700m;

    /* renamed from: n */
    private boolean f16701n;

    public SsMediaPeriod(SsManifest aVar, SsChunkSource.AbstractC2373a aVar2, CompositeSequenceableLoaderFactory gVar, int i, MediaSourceEventListener.C2383a aVar3, LoaderErrorThrower rVar, Allocator bVar) {
        this.f16689b = aVar2;
        this.f16690c = rVar;
        this.f16691d = i;
        this.f16692e = aVar3;
        this.f16693f = bVar;
        this.f16696i = gVar;
        this.f16694g = m21508b(aVar);
        SsManifest.C2381a aVar4 = aVar.f16809f;
        if (aVar4 != null) {
            this.f16695h = new TrackEncryptionBox[]{new TrackEncryptionBox(true, null, 8, m21510a(aVar4.f16814b), 0, 0, null)};
        } else {
            this.f16695h = null;
        }
        this.f16698k = aVar;
        this.f16699l = m21514a(0);
        this.f16700m = gVar.mo21624a(this.f16699l);
        aVar3.m21451a();
    }

    /* renamed from: a */
    public void m21512a(SsManifest aVar) {
        this.f16698k = aVar;
        for (ChunkSampleStream<SsChunkSource> fVar : this.f16699l) {
            fVar.m22192a().mo21516a(aVar);
        }
        this.f16697j.mo21342a((MediaPeriod.AbstractC2366a) this);
    }

    /* renamed from: f */
    public void m21507f() {
        for (ChunkSampleStream<SsChunkSource> fVar : this.f16699l) {
            fVar.m22171f();
        }
        this.f16697j = null;
        this.f16692e.m21434b();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo21425a(MediaPeriod.AbstractC2366a aVar, long j) {
        this.f16697j = aVar;
        aVar.mo21424a((MediaPeriod) this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: j_ */
    public void mo21418j_() throws IOException {
        this.f16690c.mo20438a();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public TrackGroupArray mo21422b() {
        return this.f16694g;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo21423a(TrackSelection[] fVarArr, boolean[] zArr, SampleStream[] xVarArr, boolean[] zArr2, long j) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < fVarArr.length; i++) {
            if (xVarArr[i] != null) {
                ChunkSampleStream fVar = (ChunkSampleStream) xVarArr[i];
                if (fVarArr[i] == null || !zArr[i]) {
                    fVar.m22171f();
                    xVarArr[i] = null;
                } else {
                    arrayList.add(fVar);
                }
            }
            if (xVarArr[i] == null && fVarArr[i] != null) {
                ChunkSampleStream<SsChunkSource> a = m21511a(fVarArr[i], j);
                arrayList.add(a);
                xVarArr[i] = a;
                zArr2[i] = true;
            }
        }
        this.f16699l = m21514a(arrayList.size());
        arrayList.toArray(this.f16699l);
        this.f16700m = this.f16696i.mo21624a(this.f16699l);
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo21426a(long j, boolean z) {
        for (ChunkSampleStream<SsChunkSource> fVar : this.f16699l) {
            fVar.m22187a(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    public void mo21346a(long j) {
        this.f16700m.mo21346a(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public boolean mo21345c(long j) {
        return this.f16700m.mo21345c(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    public long mo21343e() {
        return this.f16700m.mo21343e();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: c */
    public long mo21419c() {
        if (this.f16701n) {
            return C2061C.f13111b;
        }
        this.f16692e.m21429c();
        this.f16701n = true;
        return C2061C.f13111b;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    public long mo21344d() {
        return this.f16700m.mo21344d();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public long mo21421b(long j) {
        for (ChunkSampleStream<SsChunkSource> fVar : this.f16699l) {
            fVar.m22178b(j);
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo21427a(long j, SeekParameters aaVar) {
        ChunkSampleStream<SsChunkSource>[] fVarArr;
        for (ChunkSampleStream<SsChunkSource> fVar : this.f16699l) {
            if (fVar.f15791a == 2) {
                return fVar.m22188a(j, aaVar);
            }
        }
        return j;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo21342a(ChunkSampleStream<SsChunkSource> fVar) {
        this.f16697j.mo21342a((MediaPeriod.AbstractC2366a) this);
    }

    /* renamed from: a */
    private ChunkSampleStream<SsChunkSource> m21511a(TrackSelection fVar, long j) {
        int a = this.f16694g.m22209a(fVar.mo20902f());
        return new ChunkSampleStream<>(this.f16698k.f16810g[a].f16819a, null, null, this.f16689b.mo21515a(this.f16690c, this.f16698k, a, fVar, this.f16695h), this, this.f16693f, j, this.f16691d, this.f16692e);
    }

    /* renamed from: b */
    private static TrackGroupArray m21508b(SsManifest aVar) {
        TrackGroup[] trackGroupArr = new TrackGroup[aVar.f16810g.length];
        for (int i = 0; i < aVar.f16810g.length; i++) {
            trackGroupArr[i] = new TrackGroup(aVar.f16810g[i].f16828j);
        }
        return new TrackGroupArray(trackGroupArr);
    }

    /* renamed from: a */
    private static ChunkSampleStream<SsChunkSource>[] m21514a(int i) {
        return new ChunkSampleStream[i];
    }

    /* renamed from: a */
    private static byte[] m21510a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bArr.length; i += 2) {
            sb.append((char) bArr[i]);
        }
        String sb2 = sb.toString();
        byte[] decode = Base64.decode(sb2.substring(sb2.indexOf("<KID>") + 5, sb2.indexOf("</KID>")), 0);
        m21509a(decode, 0, 3);
        m21509a(decode, 1, 2);
        m21509a(decode, 4, 5);
        m21509a(decode, 6, 7);
        return decode;
    }

    /* renamed from: a */
    private static void m21509a(byte[] bArr, int i, int i2) {
        byte b = bArr[i];
        bArr[i] = bArr[i2];
        bArr[i2] = b;
    }
}
