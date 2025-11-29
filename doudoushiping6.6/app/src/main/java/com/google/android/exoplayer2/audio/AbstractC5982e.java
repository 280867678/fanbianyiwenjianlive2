package com.google.android.exoplayer2.audio;

import android.os.Handler;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.p194c.C6032d;
import com.google.android.exoplayer2.util.C6808a;

/* renamed from: com.google.android.exoplayer2.audio.e */
/* loaded from: classes2.dex */
public interface AbstractC5982e {
    void onAudioDecoderInitialized(String str, long j, long j2);

    void onAudioDisabled(C6032d dVar);

    void onAudioEnabled(C6032d dVar);

    void onAudioInputFormatChanged(Format format);

    void onAudioSessionId(int i);

    void onAudioSinkUnderrun(int i, long j, long j2);

    /* renamed from: com.google.android.exoplayer2.audio.e$a */
    /* loaded from: classes4.dex */
    public static final class C5983a {
        @AbstractC0209ag

        /* renamed from: a */
        private final Handler f17427a;
        @AbstractC0209ag

        /* renamed from: b */
        private final AbstractC5982e f17428b;

        public C5983a(@AbstractC0209ag Handler handler, @AbstractC0209ag AbstractC5982e eVar) {
            this.f17427a = eVar != null ? (Handler) C6808a.m47828a(handler) : null;
            this.f17428b = eVar;
        }

        /* renamed from: a */
        public void m50915a(final C6032d dVar) {
            if (this.f17428b != null) {
                this.f17427a.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.e.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C5983a.this.f17428b.onAudioEnabled(dVar);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m50914a(final String str, final long j, final long j2) {
            if (this.f17428b != null) {
                this.f17427a.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.e.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C5983a.this.f17428b.onAudioDecoderInitialized(str, j, j2);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m50917a(final Format format) {
            if (this.f17428b != null) {
                this.f17427a.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.e.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        C5983a.this.f17428b.onAudioInputFormatChanged(format);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m50918a(final int i, final long j, final long j2) {
            if (this.f17428b != null) {
                this.f17427a.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.e.a.4
                    @Override // java.lang.Runnable
                    public void run() {
                        C5983a.this.f17428b.onAudioSinkUnderrun(i, j, j2);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m50913b(final C6032d dVar) {
            if (this.f17428b != null) {
                this.f17427a.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.e.a.5
                    @Override // java.lang.Runnable
                    public void run() {
                        dVar.m50767a();
                        C5983a.this.f17428b.onAudioDisabled(dVar);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m50919a(final int i) {
            if (this.f17428b != null) {
                this.f17427a.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.e.a.6
                    @Override // java.lang.Runnable
                    public void run() {
                        C5983a.this.f17428b.onAudioSessionId(i);
                    }
                });
            }
        }
    }
}
