package com.google.android.exoplayer2.video;

import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoRendererEventListener;

/* loaded from: classes.dex */
public interface VideoRendererEventListener {
    /* renamed from: a */
    void mo51a(long j, int i);

    @Deprecated
    /* renamed from: a */
    void mo50a(Format format);

    /* renamed from: a */
    void mo48a(String str);

    /* renamed from: b */
    void mo44b(Exception exc);

    void onDroppedFrames(int i, long j);

    void onRenderedFirstFrame(Object obj, long j);

    void onVideoDecoderInitialized(String str, long j, long j2);

    void onVideoDisabled(DecoderCounters decoderCounters);

    void onVideoEnabled(DecoderCounters decoderCounters);

    void onVideoInputFormatChanged(Format format, @Nullable DecoderReuseEvaluation decoderReuseEvaluation);

    void onVideoSizeChanged(VideoSize videoSize);

    /* loaded from: classes.dex */
    public static final class EventDispatcher {
        @Nullable

        /* renamed from: a */
        public final Handler f19761a;
        @Nullable

        /* renamed from: b */
        public final VideoRendererEventListener f19762b;

        public EventDispatcher(@Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener) {
            Handler handler2;
            if (videoRendererEventListener != null) {
                Assertions.m25717a(handler);
                handler2 = handler;
            } else {
                handler2 = null;
            }
            this.f19761a = handler2;
            this.f19762b = videoRendererEventListener;
        }

        /* renamed from: a */
        public void m25081a(final String str, final long j, final long j2) {
            Handler handler = this.f19761a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.b.a.a.q.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher.this.m25073b(str, j, j2);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m25077b(final DecoderCounters decoderCounters) {
            Handler handler = this.f19761a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.b.a.a.q.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher.this.m25071d(decoderCounters);
                    }
                });
            }
        }

        /* renamed from: c */
        public /* synthetic */ void m25072c(DecoderCounters decoderCounters) {
            decoderCounters.m29586a();
            VideoRendererEventListener videoRendererEventListener = this.f19762b;
            Util.m25335a(videoRendererEventListener);
            videoRendererEventListener.onVideoDisabled(decoderCounters);
        }

        /* renamed from: d */
        public /* synthetic */ void m25071d(DecoderCounters decoderCounters) {
            VideoRendererEventListener videoRendererEventListener = this.f19762b;
            Util.m25335a(videoRendererEventListener);
            videoRendererEventListener.onVideoEnabled(decoderCounters);
        }

        /* renamed from: a */
        public void m25088a(final Format format, @Nullable final DecoderReuseEvaluation decoderReuseEvaluation) {
            Handler handler = this.f19761a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.b.a.a.q.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher.this.m25078b(format, decoderReuseEvaluation);
                    }
                });
            }
        }

        /* renamed from: b */
        public /* synthetic */ void m25073b(String str, long j, long j2) {
            VideoRendererEventListener videoRendererEventListener = this.f19762b;
            Util.m25335a(videoRendererEventListener);
            videoRendererEventListener.onVideoDecoderInitialized(str, j, j2);
        }

        /* renamed from: a */
        public void m25090a(final int i, final long j) {
            Handler handler = this.f19761a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.b.a.a.q.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher.this.m25080b(i, j);
                    }
                });
            }
        }

        /* renamed from: b */
        public /* synthetic */ void m25078b(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            VideoRendererEventListener videoRendererEventListener = this.f19762b;
            Util.m25335a(videoRendererEventListener);
            videoRendererEventListener.mo50a(format);
            VideoRendererEventListener videoRendererEventListener2 = this.f19762b;
            Util.m25335a(videoRendererEventListener2);
            videoRendererEventListener2.onVideoInputFormatChanged(format, decoderReuseEvaluation);
        }

        /* renamed from: a */
        public /* synthetic */ void m25089a(long j, int i) {
            VideoRendererEventListener videoRendererEventListener = this.f19762b;
            Util.m25335a(videoRendererEventListener);
            videoRendererEventListener.mo51a(j, i);
        }

        /* renamed from: b */
        public /* synthetic */ void m25080b(int i, long j) {
            VideoRendererEventListener videoRendererEventListener = this.f19762b;
            Util.m25335a(videoRendererEventListener);
            videoRendererEventListener.onDroppedFrames(i, j);
        }

        /* renamed from: b */
        public void m25079b(final long j, final int i) {
            Handler handler = this.f19761a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.b.a.a.q.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher.this.m25089a(j, i);
                    }
                });
            }
        }

        /* renamed from: a */
        public /* synthetic */ void m25086a(VideoSize videoSize) {
            VideoRendererEventListener videoRendererEventListener = this.f19762b;
            Util.m25335a(videoRendererEventListener);
            videoRendererEventListener.onVideoSizeChanged(videoSize);
        }

        /* renamed from: a */
        public void m25084a(final Object obj) {
            if (this.f19761a != null) {
                final long elapsedRealtime = SystemClock.elapsedRealtime();
                this.f19761a.post(new Runnable() { // from class: c.b.a.a.q.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher.this.m25083a(obj, elapsedRealtime);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m25076b(final VideoSize videoSize) {
            Handler handler = this.f19761a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.b.a.a.q.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher.this.m25086a(videoSize);
                    }
                });
            }
        }

        /* renamed from: b */
        public /* synthetic */ void m25074b(String str) {
            VideoRendererEventListener videoRendererEventListener = this.f19762b;
            Util.m25335a(videoRendererEventListener);
            videoRendererEventListener.mo48a(str);
        }

        /* renamed from: a */
        public /* synthetic */ void m25083a(Object obj, long j) {
            VideoRendererEventListener videoRendererEventListener = this.f19762b;
            Util.m25335a(videoRendererEventListener);
            videoRendererEventListener.onRenderedFirstFrame(obj, j);
        }

        /* renamed from: b */
        public void m25075b(final Exception exc) {
            Handler handler = this.f19761a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.b.a.a.q.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher.this.m25085a(exc);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m25082a(final String str) {
            Handler handler = this.f19761a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.b.a.a.q.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher.this.m25074b(str);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m25087a(final DecoderCounters decoderCounters) {
            decoderCounters.m29586a();
            Handler handler = this.f19761a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.b.a.a.q.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher.this.m25072c(decoderCounters);
                    }
                });
            }
        }

        /* renamed from: a */
        public /* synthetic */ void m25085a(Exception exc) {
            VideoRendererEventListener videoRendererEventListener = this.f19762b;
            Util.m25335a(videoRendererEventListener);
            videoRendererEventListener.mo44b(exc);
        }
    }
}
