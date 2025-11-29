package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.k */
/* loaded from: classes.dex */
public final class DeferredMediaPeriod implements MediaPeriod, MediaPeriod.AbstractC2366a {

    /* renamed from: a */
    public final MediaSource f16567a;

    /* renamed from: b */
    public final MediaSource.C2367a f16568b;

    /* renamed from: c */
    private final Allocator f16569c;

    /* renamed from: d */
    private MediaPeriod f16570d;

    /* renamed from: e */
    private MediaPeriod.AbstractC2366a f16571e;

    /* renamed from: f */
    private long f16572f;
    @Nullable

    /* renamed from: g */
    private AbstractC2353a f16573g;

    /* renamed from: h */
    private boolean f16574h;

    /* renamed from: i */
    private long f16575i = C2061C.f13111b;

    /* compiled from: DeferredMediaPeriod.java */
    /* renamed from: com.google.android.exoplayer2.source.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC2353a {
        /* renamed from: a */
        void mo21618a(MediaSource.C2367a aVar, IOException iOException);
    }

    public DeferredMediaPeriod(MediaSource sVar, MediaSource.C2367a aVar, Allocator bVar) {
        this.f16568b = aVar;
        this.f16569c = bVar;
        this.f16567a = sVar;
    }

    /* renamed from: a */
    public void m21623a(AbstractC2353a aVar) {
        this.f16573g = aVar;
    }

    /* renamed from: d */
    public void m21621d(long j) {
        if (this.f16572f == 0 && j != 0) {
            this.f16575i = j;
            this.f16572f = j;
        }
    }

    /* renamed from: f */
    public void m21620f() {
        this.f16570d = this.f16567a.mo21503a(this.f16568b, this.f16569c);
        if (this.f16571e != null) {
            this.f16570d.mo21425a(this, this.f16572f);
        }
    }

    /* renamed from: g */
    public void m21619g() {
        MediaPeriod rVar = this.f16570d;
        if (rVar != null) {
            this.f16567a.mo21504a(rVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo21425a(MediaPeriod.AbstractC2366a aVar, long j) {
        this.f16571e = aVar;
        this.f16572f = j;
        MediaPeriod rVar = this.f16570d;
        if (rVar != null) {
            rVar.mo21425a(this, j);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: j_ */
    public void mo21418j_() throws IOException {
        try {
            if (this.f16570d != null) {
                this.f16570d.mo21418j_();
            } else {
                this.f16567a.mo21498b();
            }
        } catch (IOException e) {
            AbstractC2353a aVar = this.f16573g;
            if (aVar == null) {
                throw e;
            } else if (!this.f16574h) {
                this.f16574h = true;
                aVar.mo21618a(this.f16568b, e);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public TrackGroupArray mo21422b() {
        return this.f16570d.mo21422b();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo21423a(TrackSelection[] fVarArr, boolean[] zArr, SampleStream[] xVarArr, boolean[] zArr2, long j) {
        long j2;
        long j3 = this.f16575i;
        if (j3 == C2061C.f13111b || j != 0) {
            j2 = j;
        } else {
            this.f16575i = C2061C.f13111b;
            j2 = j3;
        }
        return this.f16570d.mo21423a(fVarArr, zArr, xVarArr, zArr2, j2);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo21426a(long j, boolean z) {
        this.f16570d.mo21426a(j, z);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: c */
    public long mo21419c() {
        return this.f16570d.mo21419c();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    public long mo21344d() {
        return this.f16570d.mo21344d();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public long mo21421b(long j) {
        return this.f16570d.mo21421b(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo21427a(long j, SeekParameters aaVar) {
        return this.f16570d.mo21427a(j, aaVar);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    public long mo21343e() {
        return this.f16570d.mo21343e();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    public void mo21346a(long j) {
        this.f16570d.mo21346a(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public boolean mo21345c(long j) {
        MediaPeriod rVar = this.f16570d;
        return rVar != null && rVar.mo21345c(j);
    }

    /* renamed from: b */
    public void mo21342a(MediaPeriod rVar) {
        this.f16571e.mo21342a((MediaPeriod.AbstractC2366a) this);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.MediaPeriod.AbstractC2366a
    /* renamed from: a */
    public void mo21424a(MediaPeriod rVar) {
        this.f16571e.mo21424a((MediaPeriod) this);
    }
}
