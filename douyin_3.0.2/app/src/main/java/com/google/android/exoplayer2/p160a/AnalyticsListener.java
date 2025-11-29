package com.google.android.exoplayer2.p160a;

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
    void mo351a(C2074a aVar);

    /* renamed from: a */
    void mo350a(C2074a aVar, int i);

    /* renamed from: a */
    void mo349a(C2074a aVar, int i, int i2);

    /* renamed from: a */
    void mo348a(C2074a aVar, int i, int i2, int i3, float f);

    /* renamed from: a */
    void mo347a(C2074a aVar, int i, long j);

    /* renamed from: a */
    void mo346a(C2074a aVar, int i, long j, long j2);

    /* renamed from: a */
    void mo345a(C2074a aVar, int i, Format format);

    /* renamed from: a */
    void mo344a(C2074a aVar, int i, DecoderCounters dVar);

    /* renamed from: a */
    void mo343a(C2074a aVar, int i, String str, long j);

    /* renamed from: a */
    void mo342a(C2074a aVar, @Nullable NetworkInfo networkInfo);

    /* renamed from: a */
    void mo341a(C2074a aVar, Surface surface);

    /* renamed from: a */
    void mo340a(C2074a aVar, ExoPlaybackException exoPlaybackException);

    /* renamed from: a */
    void mo339a(C2074a aVar, Metadata metadata);

    /* renamed from: a */
    void mo338a(C2074a aVar, TrackGroupArray trackGroupArray, TrackSelectionArray gVar);

    /* renamed from: a */
    void mo337a(C2074a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar);

    /* renamed from: a */
    void mo336a(C2074a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar, IOException iOException, boolean z);

    /* renamed from: a */
    void mo335a(C2074a aVar, MediaSourceEventListener.C2395c cVar);

    /* renamed from: a */
    void mo334a(C2074a aVar, PlaybackParameters uVar);

    /* renamed from: a */
    void mo333a(C2074a aVar, Exception exc);

    /* renamed from: a */
    void mo332a(C2074a aVar, boolean z);

    /* renamed from: a */
    void mo331a(C2074a aVar, boolean z, int i);

    /* renamed from: b */
    void mo321b(C2074a aVar);

    /* renamed from: b */
    void mo320b(C2074a aVar, int i);

    /* renamed from: b */
    void mo319b(C2074a aVar, int i, long j, long j2);

    /* renamed from: b */
    void mo318b(C2074a aVar, int i, DecoderCounters dVar);

    /* renamed from: b */
    void mo317b(C2074a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar);

    /* renamed from: b */
    void mo316b(C2074a aVar, MediaSourceEventListener.C2395c cVar);

    /* renamed from: b */
    void mo315b(C2074a aVar, boolean z);

    /* renamed from: c */
    void mo313c(C2074a aVar);

    /* renamed from: c */
    void mo312c(C2074a aVar, int i);

    /* renamed from: c */
    void mo311c(C2074a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar);

    /* renamed from: d */
    void mo310d(C2074a aVar);

    /* renamed from: d */
    void mo309d(C2074a aVar, int i);

    /* renamed from: e */
    void mo308e(C2074a aVar);

    /* renamed from: f */
    void mo307f(C2074a aVar);

    /* renamed from: g */
    void mo305g(C2074a aVar);

    /* renamed from: h */
    void mo303h(C2074a aVar);

    /* compiled from: AnalyticsListener.java */
    /* renamed from: com.google.android.exoplayer2.a.b$a */
    /* loaded from: classes.dex */
    public static final class C2074a {

        /* renamed from: a */
        public final long f13246a;

        /* renamed from: b */
        public final Timeline f13247b;

        /* renamed from: c */
        public final int f13248c;
        @Nullable

        /* renamed from: d */
        public final MediaSource.C2367a f13249d;

        /* renamed from: e */
        public final long f13250e;

        /* renamed from: f */
        public final long f13251f;

        /* renamed from: g */
        public final long f13252g;

        public C2074a(long j, Timeline acVar, int i, @Nullable MediaSource.C2367a aVar, long j2, long j3, long j4) {
            this.f13246a = j;
            this.f13247b = acVar;
            this.f13248c = i;
            this.f13249d = aVar;
            this.f13250e = j2;
            this.f13251f = j3;
            this.f13252g = j4;
        }
    }
}
