package com.google.android.exoplayer2.p192a;

import android.net.NetworkInfo;
import android.support.annotation.AbstractC0209ag;
import android.view.Surface;
import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.C6849v;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.p194c.C6032d;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.source.AbstractC6568t;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.C6689g;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.a.b */
/* loaded from: classes4.dex */
public interface AbstractC5948b {
    void onAudioSessionId(C5949a aVar, int i);

    void onAudioUnderrun(C5949a aVar, int i, long j, long j2);

    void onBandwidthEstimate(C5949a aVar, int i, long j, long j2);

    void onDecoderDisabled(C5949a aVar, int i, C6032d dVar);

    void onDecoderEnabled(C5949a aVar, int i, C6032d dVar);

    void onDecoderInitialized(C5949a aVar, int i, String str, long j);

    void onDecoderInputFormatChanged(C5949a aVar, int i, Format format);

    void onDownstreamFormatChanged(C5949a aVar, AbstractC6568t.C6581c cVar);

    void onDrmKeysLoaded(C5949a aVar);

    void onDrmKeysRemoved(C5949a aVar);

    void onDrmKeysRestored(C5949a aVar);

    void onDrmSessionManagerError(C5949a aVar, Exception exc);

    void onDroppedVideoFrames(C5949a aVar, int i, long j);

    void onLoadCanceled(C5949a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar);

    void onLoadCompleted(C5949a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar);

    void onLoadError(C5949a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar, IOException iOException, boolean z);

    void onLoadStarted(C5949a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar);

    void onLoadingChanged(C5949a aVar, boolean z);

    void onMediaPeriodCreated(C5949a aVar);

    void onMediaPeriodReleased(C5949a aVar);

    void onMetadata(C5949a aVar, Metadata metadata);

    void onNetworkTypeChanged(C5949a aVar, @AbstractC0209ag NetworkInfo networkInfo);

    void onPlaybackParametersChanged(C5949a aVar, C6849v vVar);

    void onPlayerError(C5949a aVar, ExoPlaybackException exoPlaybackException);

    void onPlayerStateChanged(C5949a aVar, boolean z, int i);

    void onPositionDiscontinuity(C5949a aVar, int i);

    void onReadingStarted(C5949a aVar);

    void onRenderedFirstFrame(C5949a aVar, Surface surface);

    void onRepeatModeChanged(C5949a aVar, int i);

    void onSeekProcessed(C5949a aVar);

    void onSeekStarted(C5949a aVar);

    void onShuffleModeChanged(C5949a aVar, boolean z);

    void onTimelineChanged(C5949a aVar, int i);

    void onTracksChanged(C5949a aVar, TrackGroupArray trackGroupArray, C6689g gVar);

    void onUpstreamDiscarded(C5949a aVar, AbstractC6568t.C6581c cVar);

    void onVideoSizeChanged(C5949a aVar, int i, int i2, int i3, float f);

    void onViewportSizeChange(C5949a aVar, int i, int i2);

    /* renamed from: com.google.android.exoplayer2.a.b$a */
    /* loaded from: classes4.dex */
    public static final class C5949a {

        /* renamed from: a */
        public final long f17240a;

        /* renamed from: b */
        public final AbstractC5959af f17241b;

        /* renamed from: c */
        public final int f17242c;
        @AbstractC0209ag

        /* renamed from: d */
        public final AbstractC6541s.C6542a f17243d;

        /* renamed from: e */
        public final long f17244e;

        /* renamed from: f */
        public final long f17245f;

        /* renamed from: g */
        public final long f17246g;

        public C5949a(long j, AbstractC5959af afVar, int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, long j2, long j3, long j4) {
            this.f17240a = j;
            this.f17241b = afVar;
            this.f17242c = i;
            this.f17243d = aVar;
            this.f17244e = j2;
            this.f17245f = j3;
            this.f17246g = j4;
        }
    }
}
