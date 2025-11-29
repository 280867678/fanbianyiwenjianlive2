package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.C2061C;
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
final class MergingMediaPeriod implements MediaPeriod, MediaPeriod.AbstractC2366a {

    /* renamed from: a */
    public final MediaPeriod[] f16884a;

    /* renamed from: c */
    private final CompositeSequenceableLoaderFactory f16886c;

    /* renamed from: e */
    private MediaPeriod.AbstractC2366a f16888e;

    /* renamed from: f */
    private TrackGroupArray f16889f;

    /* renamed from: g */
    private MediaPeriod[] f16890g;

    /* renamed from: h */
    private SequenceableLoader f16891h;

    /* renamed from: d */
    private final ArrayList<MediaPeriod> f16887d = new ArrayList<>();

    /* renamed from: b */
    private final IdentityHashMap<SampleStream, Integer> f16885b = new IdentityHashMap<>();

    public MergingMediaPeriod(CompositeSequenceableLoaderFactory gVar, MediaPeriod... rVarArr) {
        this.f16886c = gVar;
        this.f16884a = rVarArr;
        this.f16891h = gVar.mo21624a(new SequenceableLoader[0]);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo21425a(MediaPeriod.AbstractC2366a aVar, long j) {
        this.f16888e = aVar;
        Collections.addAll(this.f16887d, this.f16884a);
        for (MediaPeriod rVar : this.f16884a) {
            rVar.mo21425a(this, j);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: j_ */
    public void mo21418j_() throws IOException {
        for (MediaPeriod rVar : this.f16884a) {
            rVar.mo21418j_();
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public TrackGroupArray mo21422b() {
        return this.f16889f;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo21423a(TrackSelection[] fVarArr, boolean[] zArr, SampleStream[] xVarArr, boolean[] zArr2, long j) {
        int[] iArr = new int[fVarArr.length];
        int[] iArr2 = new int[fVarArr.length];
        for (int i = 0; i < fVarArr.length; i++) {
            iArr[i] = xVarArr[i] == null ? -1 : this.f16885b.get(xVarArr[i]).intValue();
            iArr2[i] = -1;
            if (fVarArr[i] != null) {
                TrackGroup f = fVarArr[i].mo20902f();
                int i2 = 0;
                while (true) {
                    MediaPeriod[] rVarArr = this.f16884a;
                    if (i2 >= rVarArr.length) {
                        break;
                    } else if (rVarArr[i2].mo21422b().m22209a(f) != -1) {
                        iArr2[i] = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        this.f16885b.clear();
        SampleStream[] xVarArr2 = new SampleStream[fVarArr.length];
        SampleStream[] xVarArr3 = new SampleStream[fVarArr.length];
        TrackSelection[] fVarArr2 = new TrackSelection[fVarArr.length];
        ArrayList arrayList = new ArrayList(this.f16884a.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < this.f16884a.length) {
            for (int i4 = 0; i4 < fVarArr.length; i4++) {
                TrackSelection fVar = null;
                xVarArr3[i4] = iArr[i4] == i3 ? xVarArr[i4] : null;
                if (iArr2[i4] == i3) {
                    fVar = fVarArr[i4];
                }
                fVarArr2[i4] = fVar;
            }
            long a = this.f16884a[i3].mo21423a(fVarArr2, zArr, xVarArr3, zArr2, j2);
            if (i3 == 0) {
                j2 = a;
            } else if (a != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i5 = 0; i5 < fVarArr.length; i5++) {
                boolean z2 = true;
                if (iArr2[i5] == i3) {
                    Assertions.m20400b(xVarArr3[i5] != null);
                    xVarArr2[i5] = xVarArr3[i5];
                    this.f16885b.put(xVarArr3[i5], Integer.valueOf(i3));
                    z = true;
                } else if (iArr[i5] == i3) {
                    if (xVarArr3[i5] != null) {
                        z2 = false;
                    }
                    Assertions.m20400b(z2);
                }
            }
            if (z) {
                arrayList.add(this.f16884a[i3]);
            }
            i3++;
            arrayList = arrayList;
            fVarArr2 = fVarArr2;
        }
        System.arraycopy(xVarArr2, 0, xVarArr, 0, xVarArr2.length);
        this.f16890g = new MediaPeriod[arrayList.size()];
        arrayList.toArray(this.f16890g);
        this.f16891h = this.f16886c.mo21624a(this.f16890g);
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo21426a(long j, boolean z) {
        for (MediaPeriod rVar : this.f16890g) {
            rVar.mo21426a(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    public void mo21346a(long j) {
        this.f16891h.mo21346a(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public boolean mo21345c(long j) {
        if (this.f16887d.isEmpty()) {
            return this.f16891h.mo21345c(j);
        }
        int size = this.f16887d.size();
        for (int i = 0; i < size; i++) {
            this.f16887d.get(i).mo21345c(j);
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    public long mo21343e() {
        return this.f16891h.mo21343e();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: c */
    public long mo21419c() {
        MediaPeriod[] rVarArr;
        long c = this.f16884a[0].mo21419c();
        int i = 1;
        while (true) {
            MediaPeriod[] rVarArr2 = this.f16884a;
            if (i >= rVarArr2.length) {
                if (c != C2061C.f13111b) {
                    for (MediaPeriod rVar : this.f16890g) {
                        if (rVar != this.f16884a[0] && rVar.mo21421b(c) != c) {
                            throw new IllegalStateException("Unexpected child seekToUs result.");
                        }
                    }
                }
                return c;
            } else if (rVarArr2[i].mo21419c() == C2061C.f13111b) {
                i++;
            } else {
                throw new IllegalStateException("Child reported discontinuity.");
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    public long mo21344d() {
        return this.f16891h.mo21344d();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public long mo21421b(long j) {
        long b = this.f16890g[0].mo21421b(j);
        int i = 1;
        while (true) {
            MediaPeriod[] rVarArr = this.f16890g;
            if (i >= rVarArr.length) {
                return b;
            }
            if (rVarArr[i].mo21421b(b) == b) {
                i++;
            } else {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo21427a(long j, SeekParameters aaVar) {
        return this.f16890g[0].mo21427a(j, aaVar);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.MediaPeriod.AbstractC2366a
    /* renamed from: a */
    public void mo21424a(MediaPeriod rVar) {
        this.f16887d.remove(rVar);
        if (this.f16887d.isEmpty()) {
            int i = 0;
            for (MediaPeriod rVar2 : this.f16884a) {
                i += rVar2.mo21422b().f15755b;
            }
            TrackGroup[] trackGroupArr = new TrackGroup[i];
            MediaPeriod[] rVarArr = this.f16884a;
            int length = rVarArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                TrackGroupArray b = rVarArr[i2].mo21422b();
                int i4 = b.f15755b;
                for (int i5 = 0; i5 < i4; i5++) {
                    i3++;
                    trackGroupArr[i3] = b.m22210a(i5);
                }
                i2++;
                i3 = i3;
            }
            this.f16889f = new TrackGroupArray(trackGroupArr);
            this.f16888e.mo21424a((MediaPeriod) this);
        }
    }

    /* renamed from: b */
    public void mo21342a(MediaPeriod rVar) {
        this.f16888e.mo21342a((MediaPeriod.AbstractC2366a) this);
    }
}
