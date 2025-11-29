package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;

/* renamed from: com.google.android.exoplayer2.source.u */
/* loaded from: classes.dex */
final class MergingMediaPeriod implements MediaPeriod, MediaPeriod.AbstractC2728a {

    /* renamed from: a */
    public final MediaPeriod[] f18910a;

    /* renamed from: c */
    private final CompositeSequenceableLoaderFactory f18912c;

    /* renamed from: e */
    private MediaPeriod.AbstractC2728a f18914e;

    /* renamed from: f */
    private TrackGroupArray f18915f;

    /* renamed from: g */
    private MediaPeriod[] f18916g;

    /* renamed from: h */
    private SequenceableLoader f18917h;

    /* renamed from: d */
    private final ArrayList<MediaPeriod> f18913d = new ArrayList<>();

    /* renamed from: b */
    private final IdentityHashMap<SampleStream, Integer> f18911b = new IdentityHashMap<>();

    public MergingMediaPeriod(CompositeSequenceableLoaderFactory gVar, MediaPeriod... rVarArr) {
        this.f18912c = gVar;
        this.f18910a = rVarArr;
        this.f18917h = gVar.mo24209a(new SequenceableLoader[0]);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo24010a(MediaPeriod.AbstractC2728a aVar, long j) {
        this.f18914e = aVar;
        Collections.addAll(this.f18913d, this.f18910a);
        for (MediaPeriod rVar : this.f18910a) {
            rVar.mo24010a(this, j);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: i_ */
    public void mo24003i_() throws IOException {
        for (MediaPeriod rVar : this.f18910a) {
            rVar.mo24003i_();
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public TrackGroupArray mo24007b() {
        return this.f18915f;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo24008a(TrackSelection[] fVarArr, boolean[] zArr, SampleStream[] xVarArr, boolean[] zArr2, long j) {
        int[] iArr = new int[fVarArr.length];
        int[] iArr2 = new int[fVarArr.length];
        for (int i = 0; i < fVarArr.length; i++) {
            iArr[i] = xVarArr[i] == null ? -1 : this.f18911b.get(xVarArr[i]).intValue();
            iArr2[i] = -1;
            if (fVarArr[i] != null) {
                TrackGroup f = fVarArr[i].mo23487f();
                int i2 = 0;
                while (true) {
                    MediaPeriod[] rVarArr = this.f18910a;
                    if (i2 >= rVarArr.length) {
                        break;
                    } else if (rVarArr[i2].mo24007b().m24794a(f) != -1) {
                        iArr2[i] = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        this.f18911b.clear();
        SampleStream[] xVarArr2 = new SampleStream[fVarArr.length];
        SampleStream[] xVarArr3 = new SampleStream[fVarArr.length];
        TrackSelection[] fVarArr2 = new TrackSelection[fVarArr.length];
        ArrayList arrayList = new ArrayList(this.f18910a.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < this.f18910a.length) {
            for (int i4 = 0; i4 < fVarArr.length; i4++) {
                TrackSelection fVar = null;
                xVarArr3[i4] = iArr[i4] == i3 ? xVarArr[i4] : null;
                if (iArr2[i4] == i3) {
                    fVar = fVarArr[i4];
                }
                fVarArr2[i4] = fVar;
            }
            long a = this.f18910a[i3].mo24008a(fVarArr2, zArr, xVarArr3, zArr2, j2);
            if (i3 == 0) {
                j2 = a;
            } else if (a != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i5 = 0; i5 < fVarArr.length; i5++) {
                boolean z2 = true;
                if (iArr2[i5] == i3) {
                    Assertions.m22985b(xVarArr3[i5] != null);
                    xVarArr2[i5] = xVarArr3[i5];
                    this.f18911b.put(xVarArr3[i5], Integer.valueOf(i3));
                    z = true;
                } else if (iArr[i5] == i3) {
                    if (xVarArr3[i5] != null) {
                        z2 = false;
                    }
                    Assertions.m22985b(z2);
                }
            }
            if (z) {
                arrayList.add(this.f18910a[i3]);
            }
            i3++;
            arrayList = arrayList;
            fVarArr2 = fVarArr2;
        }
        System.arraycopy(xVarArr2, 0, xVarArr, 0, xVarArr2.length);
        this.f18916g = new MediaPeriod[arrayList.size()];
        arrayList.toArray(this.f18916g);
        this.f18917h = this.f18912c.mo24209a(this.f18916g);
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo24011a(long j, boolean z) {
        for (MediaPeriod rVar : this.f18916g) {
            rVar.mo24011a(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    public void mo23931a(long j) {
        this.f18917h.mo23931a(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public boolean mo23930c(long j) {
        if (this.f18913d.isEmpty()) {
            return this.f18917h.mo23930c(j);
        }
        int size = this.f18913d.size();
        for (int i = 0; i < size; i++) {
            this.f18913d.get(i).mo23930c(j);
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    public long mo23928e() {
        return this.f18917h.mo23928e();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: c */
    public long mo24004c() {
        MediaPeriod[] rVarArr;
        long c = this.f18910a[0].mo24004c();
        int i = 1;
        while (true) {
            MediaPeriod[] rVarArr2 = this.f18910a;
            if (i >= rVarArr2.length) {
                if (c != C2423C.f15137b) {
                    for (MediaPeriod rVar : this.f18916g) {
                        if (rVar != this.f18910a[0] && rVar.mo24006b(c) != c) {
                            throw new IllegalStateException("Unexpected child seekToUs result.");
                        }
                    }
                }
                return c;
            } else if (rVarArr2[i].mo24004c() == C2423C.f15137b) {
                i++;
            } else {
                throw new IllegalStateException("Child reported discontinuity.");
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    public long mo23929d() {
        return this.f18917h.mo23929d();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public long mo24006b(long j) {
        long b = this.f18916g[0].mo24006b(j);
        int i = 1;
        while (true) {
            MediaPeriod[] rVarArr = this.f18916g;
            if (i >= rVarArr.length) {
                return b;
            }
            if (rVarArr[i].mo24006b(b) == b) {
                i++;
            } else {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo24012a(long j, SeekParameters aaVar) {
        return this.f18916g[0].mo24012a(j, aaVar);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.MediaPeriod.AbstractC2728a
    /* renamed from: a */
    public void mo24009a(MediaPeriod rVar) {
        this.f18913d.remove(rVar);
        if (this.f18913d.isEmpty()) {
            int i = 0;
            for (MediaPeriod rVar2 : this.f18910a) {
                i += rVar2.mo24007b().f17781b;
            }
            TrackGroup[] trackGroupArr = new TrackGroup[i];
            MediaPeriod[] rVarArr = this.f18910a;
            int length = rVarArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                TrackGroupArray b = rVarArr[i2].mo24007b();
                int i4 = b.f17781b;
                for (int i5 = 0; i5 < i4; i5++) {
                    i3++;
                    trackGroupArr[i3] = b.m24795a(i5);
                }
                i2++;
                i3 = i3;
            }
            this.f18915f = new TrackGroupArray(trackGroupArr);
            this.f18914e.mo24009a((MediaPeriod) this);
        }
    }

    /* renamed from: b */
    public void mo23927a(MediaPeriod rVar) {
        this.f18914e.mo23927a((MediaPeriod.AbstractC2728a) this);
    }
}
