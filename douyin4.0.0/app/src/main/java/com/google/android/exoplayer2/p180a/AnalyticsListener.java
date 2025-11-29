package com.google.android.exoplayer2.p180a;

import android.net.NetworkInfo;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.a.b */
/* loaded from: classes.dex */
public interface AnalyticsListener {
    /* renamed from: a */
    void mo351a(C2436a aVar);

    /* renamed from: a */
    void mo350a(C2436a aVar, int i);

    /* renamed from: a */
    void mo349a(C2436a aVar, int i, int i2);

    /* renamed from: a */
    void mo348a(C2436a aVar, int i, int i2, int i3, float f);

    /* renamed from: a */
    void mo347a(C2436a aVar, int i, long j);

    /* renamed from: a */
    void mo346a(C2436a aVar, int i, long j, long j2);

    /* renamed from: a */
    void mo345a(C2436a aVar, int i, Format format);

    /* renamed from: a */
    void mo344a(C2436a aVar, int i, DecoderCounters dVar);

    /* renamed from: a */
    void mo343a(C2436a aVar, int i, String str, long j);

    /* renamed from: a */
    void mo342a(C2436a aVar, @Nullable NetworkInfo networkInfo);

    /* renamed from: a */
    void mo341a(C2436a aVar, Surface surface);

    /* renamed from: a */
    void mo340a(C2436a aVar, ExoPlaybackException exoPlaybackException);

    /* renamed from: a */
    void mo339a(C2436a aVar, Metadata metadata);

    /* renamed from: a */
    void mo338a(C2436a aVar, TrackGroupArray trackGroupArray, TrackSelectionArray gVar);

    /* renamed from: a */
    void mo337a(C2436a aVar, MediaSourceEventListener.C2756b bVar, MediaSourceEventListener.C2757c cVar);

    /* renamed from: a */
    void mo336a(C2436a aVar, MediaSourceEventListener.C2756b bVar, MediaSourceEventListener.C2757c cVar, IOException iOException, boolean z);

    /* renamed from: a */
    void mo335a(C2436a aVar, MediaSourceEventListener.C2757c cVar);

    /* renamed from: a */
    void mo334a(C2436a aVar, PlaybackParameters uVar);

    /* renamed from: a */
    void mo333a(C2436a aVar, Exception exc);

    /* renamed from: a */
    void mo332a(C2436a aVar, boolean z);

    /* renamed from: a */
    void mo331a(C2436a aVar, boolean z, int i);

    /* renamed from: b */
    void mo322b(C2436a aVar);

    /* renamed from: b */
    void mo321b(C2436a aVar, int i);

    /* renamed from: b */
    void mo320b(C2436a aVar, int i, long j, long j2);

    /* renamed from: b */
    void mo319b(C2436a aVar, int i, DecoderCounters dVar);

    /* renamed from: b */
    void mo318b(C2436a aVar, MediaSourceEventListener.C2756b bVar, MediaSourceEventListener.C2757c cVar);

    /* renamed from: b */
    void mo317b(C2436a aVar, MediaSourceEventListener.C2757c cVar);

    /* renamed from: b */
    void mo316b(C2436a aVar, boolean z);

    /* renamed from: c */
    void mo314c(C2436a aVar);

    /* renamed from: c */
    void mo313c(C2436a aVar, int i);

    /* renamed from: c */
    void mo312c(C2436a aVar, MediaSourceEventListener.C2756b bVar, MediaSourceEventListener.C2757c cVar);

    /* renamed from: d */
    void mo310d(C2436a aVar);

    /* renamed from: d */
    void mo309d(C2436a aVar, int i);

    /* renamed from: e */
    void mo308e(C2436a aVar);

    /* renamed from: f */
    void mo307f(C2436a aVar);

    /* renamed from: g */
    void mo305g(C2436a aVar);

    /* renamed from: h */
    void mo303h(C2436a aVar);

    /* compiled from: AnalyticsListener.java */
    /* renamed from: com.google.android.exoplayer2.a.b$a */
    /* loaded from: classes.dex */
    public static final class C2436a {

        /* renamed from: a */
        public final long f15272a;

        /* renamed from: b */
        public final Timeline f15273b;

        /* renamed from: c */
        public final int f15274c;
        @Nullable

        /* renamed from: d */
        public final MediaSource.C2729a f15275d;

        /* renamed from: e */
        public final long f15276e;

        /* renamed from: f */
        public final long f15277f;

        /* renamed from: g */
        public final long f15278g;

        public C2436a(long j, Timeline acVar, int i, @Nullable MediaSource.C2729a aVar, long j2, long j3, long j4) {
            this.f15272a = j;
            this.f15273b = acVar;
            this.f15274c = i;
            this.f15275d = aVar;
            this.f15276e = j2;
            this.f15277f = j3;
            this.f15278g = j4;
        }
    }
}
