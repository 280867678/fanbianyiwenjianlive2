package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import java.io.IOException;

/* loaded from: classes.dex */
public interface MediaPeriod extends SequenceableLoader {

    /* loaded from: classes.dex */
    public interface Callback extends SequenceableLoader.Callback<MediaPeriod> {
        /* renamed from: a */
        void mo28136a(MediaPeriod mediaPeriod);
    }

    /* renamed from: a */
    long mo27033a(long j);

    /* renamed from: a */
    long mo27032a(long j, SeekParameters seekParameters);

    /* renamed from: a */
    long mo27024a(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j);

    /* renamed from: a */
    void mo27031a(long j, boolean z);

    /* renamed from: a */
    void mo27030a(Callback callback, long j);

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: b */
    boolean mo27023b(long j);

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    long mo27022c();

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    void mo27021c(long j);

    /* renamed from: d */
    long mo27020d();

    /* renamed from: e */
    void mo27019e() throws IOException;

    /* renamed from: f */
    TrackGroupArray mo27018f();

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: g */
    long mo27017g();

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    boolean isLoading();
}
