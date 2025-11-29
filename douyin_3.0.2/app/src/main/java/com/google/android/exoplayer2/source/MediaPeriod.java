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
    public interface AbstractC2366a extends SequenceableLoader.AbstractC2399a<MediaPeriod> {
        /* renamed from: a */
        void mo21424a(MediaPeriod rVar);
    }

    /* renamed from: a */
    long mo21427a(long j, SeekParameters aaVar);

    /* renamed from: a */
    long mo21423a(TrackSelection[] fVarArr, boolean[] zArr, SampleStream[] xVarArr, boolean[] zArr2, long j);

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    void mo21346a(long j);

    /* renamed from: a */
    void mo21426a(long j, boolean z);

    /* renamed from: a */
    void mo21425a(AbstractC2366a aVar, long j);

    /* renamed from: b */
    long mo21421b(long j);

    /* renamed from: b */
    TrackGroupArray mo21422b();

    /* renamed from: c */
    long mo21419c();

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    boolean mo21345c(long j);

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    long mo21344d();

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    long mo21343e();

    /* renamed from: j_ */
    void mo21418j_() throws IOException;
}
