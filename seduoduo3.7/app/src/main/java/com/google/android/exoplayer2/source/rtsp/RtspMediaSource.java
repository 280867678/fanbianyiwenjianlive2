package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.BaseMediaSource;
import com.google.android.exoplayer2.source.ForwardingTimeline;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceFactory;
import com.google.android.exoplayer2.source.SinglePeriodTimeline;
import com.google.android.exoplayer2.source.rtsp.RtpDataChannel;
import com.google.android.exoplayer2.source.rtsp.RtspMediaPeriod;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import com.google.android.exoplayer2.source.rtsp.RtspSessionTiming;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;

/* loaded from: classes.dex */
public final class RtspMediaSource extends BaseMediaSource {

    /* renamed from: g */
    public final MediaItem f17773g;

    /* renamed from: h */
    public final RtpDataChannel.Factory f17774h;

    /* renamed from: i */
    public final String f17775i;

    /* renamed from: j */
    public final Uri f17776j;

    /* renamed from: k */
    public long f17777k;

    /* renamed from: l */
    public boolean f17778l;

    /* renamed from: m */
    public boolean f17779m;

    /* renamed from: n */
    public boolean f17780n;

    /* loaded from: classes.dex */
    public static final class Factory implements MediaSourceFactory {

        /* renamed from: a */
        public long f17781a = 8000;

        /* renamed from: b */
        public String f17782b = "ExoPlayerLib/2.14.2";

        /* renamed from: c */
        public boolean f17783c;

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        /* renamed from: a */
        public int[] mo12157a() {
            return new int[]{3};
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        /* renamed from: a */
        public RtspMediaSource mo12155a(MediaItem mediaItem) {
            RtpDataChannel.Factory factory;
            Assertions.m25717a(mediaItem.f13987c);
            if (this.f17783c) {
                factory = new TransferRtpDataChannelFactory(this.f17781a);
            } else {
                factory = new UdpDataSourceRtpDataChannelFactory(this.f17781a);
            }
            return new RtspMediaSource(mediaItem, factory, this.f17782b);
        }
    }

    /* loaded from: classes.dex */
    public static final class RtspPlaybackException extends IOException {
        public RtspPlaybackException(String str) {
            super(str);
        }

        public RtspPlaybackException(Throwable th) {
            super(th);
        }

        public RtspPlaybackException(String str, Throwable th) {
            super(str, th);
        }
    }

    static {
        ExoPlayerLibraryInfo.m30543a("goog.exo.rtsp");
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo12162a(@Nullable TransferListener transferListener) {
        m27153i();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo12161b() {
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: h */
    public void mo12158h() {
    }

    /* renamed from: i */
    public final void m27153i() {
        SinglePeriodTimeline singlePeriodTimeline = new SinglePeriodTimeline(this.f17777k, this.f17778l, false, this.f17779m, null, this.f17773g);
        m28272a(this.f17780n ? new ForwardingTimeline(this, singlePeriodTimeline) { // from class: com.google.android.exoplayer2.source.rtsp.RtspMediaSource.1
            @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
            /* renamed from: a */
            public Timeline.Window mo27151a(int i, Timeline.Window window, long j) {
                super.mo27151a(i, window, j);
                window.f14353p = true;
                return window;
            }

            @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
            /* renamed from: a */
            public Timeline.Period mo27152a(int i, Timeline.Period period, boolean z) {
                super.mo27152a(i, period, z);
                period.f14332g = true;
                return period;
            }
        } : singlePeriodTimeline);
    }

    public RtspMediaSource(MediaItem mediaItem, RtpDataChannel.Factory factory, String str) {
        this.f17773g = mediaItem;
        this.f17774h = factory;
        this.f17775i = str;
        MediaItem.PlaybackProperties playbackProperties = this.f17773g.f13987c;
        Assertions.m25717a(playbackProperties);
        this.f17776j = playbackProperties.f14042a;
        this.f17777k = -9223372036854775807L;
        this.f17780n = true;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaItem mo12168a() {
        return this.f17773g;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo12165a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        return new RtspMediaPeriod(allocator, this.f17774h, this.f17776j, new RtspMediaPeriod.Listener() { // from class: c.b.a.a.j.e.f
            @Override // com.google.android.exoplayer2.source.rtsp.RtspMediaPeriod.Listener
            /* renamed from: a */
            public final void mo27173a(RtspSessionTiming rtspSessionTiming) {
                RtspMediaSource.this.m27154a(rtspSessionTiming);
            }
        }, this.f17775i);
    }

    /* renamed from: a */
    public /* synthetic */ void m27154a(RtspSessionTiming rtspSessionTiming) {
        this.f17777k = C2980C.m30775a(rtspSessionTiming.m27108a());
        this.f17778l = !rtspSessionTiming.m27105b();
        this.f17779m = rtspSessionTiming.m27105b();
        this.f17780n = false;
        m27153i();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo12166a(MediaPeriod mediaPeriod) {
        ((RtspMediaPeriod) mediaPeriod).m27198i();
    }
}
