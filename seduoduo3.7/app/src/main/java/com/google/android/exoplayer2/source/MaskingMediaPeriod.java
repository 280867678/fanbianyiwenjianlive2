package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* loaded from: classes.dex */
public final class MaskingMediaPeriod implements MediaPeriod, MediaPeriod.Callback {

    /* renamed from: a */
    public final MediaSource.MediaPeriodId f16606a;

    /* renamed from: b */
    public final long f16607b;

    /* renamed from: c */
    public final Allocator f16608c;

    /* renamed from: d */
    public MediaSource f16609d;

    /* renamed from: e */
    public MediaPeriod f16610e;
    @Nullable

    /* renamed from: f */
    public MediaPeriod.Callback f16611f;
    @Nullable

    /* renamed from: g */
    public PrepareListener f16612g;

    /* renamed from: h */
    public boolean f16613h;

    /* renamed from: i */
    public long f16614i = -9223372036854775807L;

    /* loaded from: classes.dex */
    public interface PrepareListener {
        /* renamed from: a */
        void mo27920a(MediaSource.MediaPeriodId mediaPeriodId);

        /* renamed from: a */
        void mo27919a(MediaSource.MediaPeriodId mediaPeriodId, IOException iOException);
    }

    public MaskingMediaPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        this.f16606a = mediaPeriodId;
        this.f16608c = allocator;
        this.f16607b = j;
    }

    /* renamed from: b */
    public long m28192b() {
        return this.f16607b;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public long mo27022c() {
        MediaPeriod mediaPeriod = this.f16610e;
        Util.m25335a(mediaPeriod);
        return mediaPeriod.mo27022c();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: d */
    public long mo27020d() {
        MediaPeriod mediaPeriod = this.f16610e;
        Util.m25335a(mediaPeriod);
        return mediaPeriod.mo27020d();
    }

    /* renamed from: e */
    public void m28189e(long j) {
        this.f16614i = j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: f */
    public TrackGroupArray mo27018f() {
        MediaPeriod mediaPeriod = this.f16610e;
        Util.m25335a(mediaPeriod);
        return mediaPeriod.mo27018f();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: g */
    public long mo27017g() {
        MediaPeriod mediaPeriod = this.f16610e;
        Util.m25335a(mediaPeriod);
        return mediaPeriod.mo27017g();
    }

    /* renamed from: h */
    public void m28188h() {
        if (this.f16610e != null) {
            MediaSource mediaSource = this.f16609d;
            Assertions.m25717a(mediaSource);
            mediaSource.mo12166a(this.f16610e);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        MediaPeriod mediaPeriod = this.f16610e;
        return mediaPeriod != null && mediaPeriod.isLoading();
    }

    /* renamed from: a */
    public void m28195a(PrepareListener prepareListener) {
        this.f16612g = prepareListener;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: b */
    public boolean mo27023b(long j) {
        MediaPeriod mediaPeriod = this.f16610e;
        return mediaPeriod != null && mediaPeriod.mo27023b(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public void mo27021c(long j) {
        MediaPeriod mediaPeriod = this.f16610e;
        Util.m25335a(mediaPeriod);
        mediaPeriod.mo27021c(j);
    }

    /* renamed from: d */
    public final long m28190d(long j) {
        long j2 = this.f16614i;
        return j2 != -9223372036854775807L ? j2 : j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: e */
    public void mo27019e() throws IOException {
        try {
            if (this.f16610e != null) {
                this.f16610e.mo27019e();
            } else if (this.f16609d != null) {
                this.f16609d.mo12161b();
            }
        } catch (IOException e) {
            PrepareListener prepareListener = this.f16612g;
            if (prepareListener == null) {
                throw e;
            } else if (!this.f16613h) {
                this.f16613h = true;
                prepareListener.mo27919a(this.f16606a, e);
            }
        }
    }

    /* renamed from: a */
    public long m28196a() {
        return this.f16614i;
    }

    /* renamed from: b */
    public void mo27029a(MediaPeriod mediaPeriod) {
        MediaPeriod.Callback callback = this.f16611f;
        Util.m25335a(callback);
        callback.mo27029a((MediaPeriod.Callback) this);
    }

    /* renamed from: a */
    public void m28193a(MediaSource mediaSource) {
        Assertions.m25710b(this.f16609d == null);
        this.f16609d = mediaSource;
    }

    /* renamed from: a */
    public void m28194a(MediaSource.MediaPeriodId mediaPeriodId) {
        long d = m28190d(this.f16607b);
        MediaSource mediaSource = this.f16609d;
        Assertions.m25717a(mediaSource);
        this.f16610e = mediaSource.mo12165a(mediaPeriodId, this.f16608c, d);
        if (this.f16611f != null) {
            this.f16610e.mo27030a(this, d);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo27030a(MediaPeriod.Callback callback, long j) {
        this.f16611f = callback;
        MediaPeriod mediaPeriod = this.f16610e;
        if (mediaPeriod != null) {
            mediaPeriod.mo27030a(this, m28190d(this.f16607b));
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27024a(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        long j2;
        long j3 = this.f16614i;
        if (j3 == -9223372036854775807L || j != this.f16607b) {
            j2 = j;
        } else {
            this.f16614i = -9223372036854775807L;
            j2 = j3;
        }
        MediaPeriod mediaPeriod = this.f16610e;
        Util.m25335a(mediaPeriod);
        return mediaPeriod.mo27024a(exoTrackSelectionArr, zArr, sampleStreamArr, zArr2, j2);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo27031a(long j, boolean z) {
        MediaPeriod mediaPeriod = this.f16610e;
        Util.m25335a(mediaPeriod);
        mediaPeriod.mo27031a(j, z);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27033a(long j) {
        MediaPeriod mediaPeriod = this.f16610e;
        Util.m25335a(mediaPeriod);
        return mediaPeriod.mo27033a(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27032a(long j, SeekParameters seekParameters) {
        MediaPeriod mediaPeriod = this.f16610e;
        Util.m25335a(mediaPeriod);
        return mediaPeriod.mo27032a(j, seekParameters);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
    /* renamed from: a */
    public void mo28136a(MediaPeriod mediaPeriod) {
        MediaPeriod.Callback callback = this.f16611f;
        Util.m25335a(callback);
        callback.mo28136a((MediaPeriod) this);
        PrepareListener prepareListener = this.f16612g;
        if (prepareListener != null) {
            prepareListener.mo27920a(this.f16606a);
        }
    }
}
