package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.k */
/* loaded from: classes.dex */
public final class DeferredMediaPeriod implements MediaPeriod, MediaPeriod.AbstractC2728a {

    /* renamed from: a */
    public final MediaSource f18593a;

    /* renamed from: b */
    public final MediaSource.C2729a f18594b;

    /* renamed from: c */
    private final Allocator f18595c;

    /* renamed from: d */
    private MediaPeriod f18596d;

    /* renamed from: e */
    private MediaPeriod.AbstractC2728a f18597e;

    /* renamed from: f */
    private long f18598f;
    @Nullable

    /* renamed from: g */
    private AbstractC2715a f18599g;

    /* renamed from: h */
    private boolean f18600h;

    /* renamed from: i */
    private long f18601i = C2423C.f15137b;

    /* compiled from: DeferredMediaPeriod.java */
    /* renamed from: com.google.android.exoplayer2.source.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC2715a {
        /* renamed from: a */
        void mo24203a(MediaSource.C2729a aVar, IOException iOException);
    }

    public DeferredMediaPeriod(MediaSource sVar, MediaSource.C2729a aVar, Allocator bVar) {
        this.f18594b = aVar;
        this.f18595c = bVar;
        this.f18593a = sVar;
    }

    /* renamed from: a */
    public void m24208a(AbstractC2715a aVar) {
        this.f18599g = aVar;
    }

    /* renamed from: d */
    public void m24206d(long j) {
        if (this.f18598f == 0 && j != 0) {
            this.f18601i = j;
            this.f18598f = j;
        }
    }

    /* renamed from: f */
    public void m24205f() {
        this.f18596d = this.f18593a.mo24088a(this.f18594b, this.f18595c);
        if (this.f18597e != null) {
            this.f18596d.mo24010a(this, this.f18598f);
        }
    }

    /* renamed from: g */
    public void m24204g() {
        MediaPeriod rVar = this.f18596d;
        if (rVar != null) {
            this.f18593a.mo24089a(rVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo24010a(MediaPeriod.AbstractC2728a aVar, long j) {
        this.f18597e = aVar;
        this.f18598f = j;
        MediaPeriod rVar = this.f18596d;
        if (rVar != null) {
            rVar.mo24010a(this, j);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: i_ */
    public void mo24003i_() throws IOException {
        try {
            if (this.f18596d != null) {
                this.f18596d.mo24003i_();
            } else {
                this.f18593a.mo24083b();
            }
        } catch (IOException e) {
            AbstractC2715a aVar = this.f18599g;
            if (aVar == null) {
                throw e;
            } else if (!this.f18600h) {
                this.f18600h = true;
                aVar.mo24203a(this.f18594b, e);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public TrackGroupArray mo24007b() {
        return this.f18596d.mo24007b();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo24008a(TrackSelection[] fVarArr, boolean[] zArr, SampleStream[] xVarArr, boolean[] zArr2, long j) {
        long j2;
        long j3 = this.f18601i;
        if (j3 == C2423C.f15137b || j != 0) {
            j2 = j;
        } else {
            this.f18601i = C2423C.f15137b;
            j2 = j3;
        }
        return this.f18596d.mo24008a(fVarArr, zArr, xVarArr, zArr2, j2);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo24011a(long j, boolean z) {
        this.f18596d.mo24011a(j, z);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: c */
    public long mo24004c() {
        return this.f18596d.mo24004c();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    public long mo23929d() {
        return this.f18596d.mo23929d();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public long mo24006b(long j) {
        return this.f18596d.mo24006b(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo24012a(long j, SeekParameters aaVar) {
        return this.f18596d.mo24012a(j, aaVar);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    public long mo23928e() {
        return this.f18596d.mo23928e();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    public void mo23931a(long j) {
        this.f18596d.mo23931a(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public boolean mo23930c(long j) {
        MediaPeriod rVar = this.f18596d;
        return rVar != null && rVar.mo23930c(j);
    }

    /* renamed from: b */
    public void mo23927a(MediaPeriod rVar) {
        this.f18597e.mo23927a((MediaPeriod.AbstractC2728a) this);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.MediaPeriod.AbstractC2728a
    /* renamed from: a */
    public void mo24009a(MediaPeriod rVar) {
        this.f18597e.mo24009a((MediaPeriod) this);
    }
}
