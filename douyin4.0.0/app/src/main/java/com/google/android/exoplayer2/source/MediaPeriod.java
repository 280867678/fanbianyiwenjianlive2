package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.r */
/* loaded from: classes.dex */
public interface MediaPeriod extends SequenceableLoader {

    /* compiled from: MediaPeriod.java */
    /* renamed from: com.google.android.exoplayer2.source.r$a */
    /* loaded from: classes.dex */
    public interface AbstractC2728a extends SequenceableLoader.AbstractC2761a<MediaPeriod> {
        /* renamed from: a */
        void mo24009a(MediaPeriod rVar);
    }

    /* renamed from: a */
    long mo24012a(long j, SeekParameters aaVar);

    /* renamed from: a */
    long mo24008a(TrackSelection[] fVarArr, boolean[] zArr, SampleStream[] xVarArr, boolean[] zArr2, long j);

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    void mo23931a(long j);

    /* renamed from: a */
    void mo24011a(long j, boolean z);

    /* renamed from: a */
    void mo24010a(AbstractC2728a aVar, long j);

    /* renamed from: b */
    long mo24006b(long j);

    /* renamed from: b */
    TrackGroupArray mo24007b();

    /* renamed from: c */
    long mo24004c();

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    boolean mo23930c(long j);

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    long mo23929d();

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    long mo23928e();

    /* renamed from: i_ */
    void mo24003i_() throws IOException;
}
