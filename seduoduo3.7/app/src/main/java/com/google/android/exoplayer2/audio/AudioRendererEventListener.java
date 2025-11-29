package com.google.android.exoplayer2.audio;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public interface AudioRendererEventListener {

    /* loaded from: classes.dex */
    public static final class EventDispatcher {
        @Nullable

        /* renamed from: a */
        public final Handler f14567a;
        @Nullable

        /* renamed from: b */
        public final AudioRendererEventListener f14568b;

        public EventDispatcher(@Nullable Handler handler, @Nullable AudioRendererEventListener audioRendererEventListener) {
            Handler handler2;
            if (audioRendererEventListener != null) {
                Assertions.m25717a(handler);
                handler2 = handler;
            } else {
                handler2 = null;
            }
            this.f14567a = handler2;
            this.f14568b = audioRendererEventListener;
        }

        /* renamed from: a */
        public void m29870a(final String str, final long j, final long j2) {
            Handler handler = this.f14567a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.b.a.a.b.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m29862b(str, j, j2);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m29865b(final DecoderCounters decoderCounters) {
            Handler handler = this.f14567a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.b.a.a.b.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m29858d(decoderCounters);
                    }
                });
            }
        }

        /* renamed from: c */
        public /* synthetic */ void m29860c(DecoderCounters decoderCounters) {
            decoderCounters.m29586a();
            AudioRendererEventListener audioRendererEventListener = this.f14568b;
            Util.m25335a(audioRendererEventListener);
            audioRendererEventListener.onAudioDisabled(decoderCounters);
        }

        /* renamed from: d */
        public /* synthetic */ void m29858d(DecoderCounters decoderCounters) {
            AudioRendererEventListener audioRendererEventListener = this.f14568b;
            Util.m25335a(audioRendererEventListener);
            audioRendererEventListener.onAudioEnabled(decoderCounters);
        }

        /* renamed from: d */
        public /* synthetic */ void m29857d(Exception exc) {
            AudioRendererEventListener audioRendererEventListener = this.f14568b;
            Util.m25335a(audioRendererEventListener);
            audioRendererEventListener.mo49a(exc);
        }

        /* renamed from: a */
        public void m29874a(final Format format, @Nullable final DecoderReuseEvaluation decoderReuseEvaluation) {
            Handler handler = this.f14567a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.b.a.a.b.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m29866b(format, decoderReuseEvaluation);
                    }
                });
            }
        }

        /* renamed from: b */
        public /* synthetic */ void m29862b(String str, long j, long j2) {
            AudioRendererEventListener audioRendererEventListener = this.f14568b;
            Util.m25335a(audioRendererEventListener);
            audioRendererEventListener.onAudioDecoderInitialized(str, j, j2);
        }

        /* renamed from: c */
        public /* synthetic */ void m29859c(Exception exc) {
            AudioRendererEventListener audioRendererEventListener = this.f14568b;
            Util.m25335a(audioRendererEventListener);
            audioRendererEventListener.mo41c(exc);
        }

        /* renamed from: a */
        public /* synthetic */ void m29875a(long j) {
            AudioRendererEventListener audioRendererEventListener = this.f14568b;
            Util.m25335a(audioRendererEventListener);
            audioRendererEventListener.mo52a(j);
        }

        /* renamed from: b */
        public /* synthetic */ void m29866b(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            AudioRendererEventListener audioRendererEventListener = this.f14568b;
            Util.m25335a(audioRendererEventListener);
            audioRendererEventListener.mo45b(format);
            AudioRendererEventListener audioRendererEventListener2 = this.f14568b;
            Util.m25335a(audioRendererEventListener2);
            audioRendererEventListener2.onAudioInputFormatChanged(format, decoderReuseEvaluation);
        }

        /* renamed from: a */
        public /* synthetic */ void m29876a(int i, long j, long j2) {
            AudioRendererEventListener audioRendererEventListener = this.f14568b;
            Util.m25335a(audioRendererEventListener);
            audioRendererEventListener.mo56a(i, j, j2);
        }

        /* renamed from: b */
        public void m29867b(final long j) {
            Handler handler = this.f14567a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.b.a.a.b.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m29875a(j);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m29871a(final String str) {
            Handler handler = this.f14567a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.b.a.a.b.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m29863b(str);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m29868b(final int i, final long j, final long j2) {
            Handler handler = this.f14567a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.b.a.a.b.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m29876a(i, j, j2);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m29873a(final DecoderCounters decoderCounters) {
            decoderCounters.m29586a();
            Handler handler = this.f14567a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.b.a.a.b.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m29860c(decoderCounters);
                    }
                });
            }
        }

        /* renamed from: b */
        public /* synthetic */ void m29863b(String str) {
            AudioRendererEventListener audioRendererEventListener = this.f14568b;
            Util.m25335a(audioRendererEventListener);
            audioRendererEventListener.mo43b(str);
        }

        /* renamed from: b */
        public void m29861b(final boolean z) {
            Handler handler = this.f14567a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.b.a.a.b.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m29869a(z);
                    }
                });
            }
        }

        /* renamed from: a */
        public /* synthetic */ void m29869a(boolean z) {
            AudioRendererEventListener audioRendererEventListener = this.f14568b;
            Util.m25335a(audioRendererEventListener);
            audioRendererEventListener.onSkipSilenceEnabledChanged(z);
        }

        /* renamed from: a */
        public void m29872a(final Exception exc) {
            Handler handler = this.f14567a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.b.a.a.b.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m29859c(exc);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m29864b(final Exception exc) {
            Handler handler = this.f14567a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.b.a.a.b.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.this.m29857d(exc);
                    }
                });
            }
        }
    }

    /* renamed from: a */
    void mo56a(int i, long j, long j2);

    /* renamed from: a */
    void mo52a(long j);

    /* renamed from: a */
    void mo49a(Exception exc);

    @Deprecated
    /* renamed from: b */
    void mo45b(Format format);

    /* renamed from: b */
    void mo43b(String str);

    /* renamed from: c */
    void mo41c(Exception exc);

    void onAudioDecoderInitialized(String str, long j, long j2);

    void onAudioDisabled(DecoderCounters decoderCounters);

    void onAudioEnabled(DecoderCounters decoderCounters);

    void onAudioInputFormatChanged(Format format, @Nullable DecoderReuseEvaluation decoderReuseEvaluation);

    void onSkipSilenceEnabledChanged(boolean z);
}
