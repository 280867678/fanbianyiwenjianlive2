package com.google.android.exoplayer2.video;

import android.os.Handler;
import android.support.annotation.AbstractC0209ag;
import android.view.Surface;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.p194c.C6032d;
import com.google.android.exoplayer2.util.C6808a;

/* renamed from: com.google.android.exoplayer2.video.f */
/* loaded from: classes3.dex */
public interface AbstractC6863f {
    void onDroppedFrames(int i, long j);

    void onRenderedFirstFrame(Surface surface);

    void onVideoDecoderInitialized(String str, long j, long j2);

    void onVideoDisabled(C6032d dVar);

    void onVideoEnabled(C6032d dVar);

    void onVideoInputFormatChanged(Format format);

    void onVideoSizeChanged(int i, int i2, int i3, float f);

    /* renamed from: com.google.android.exoplayer2.video.f$a */
    /* loaded from: classes4.dex */
    public static final class C6864a {
        @AbstractC0209ag

        /* renamed from: a */
        private final Handler f22775a;
        @AbstractC0209ag

        /* renamed from: b */
        private final AbstractC6863f f22776b;

        public C6864a(@AbstractC0209ag Handler handler, @AbstractC0209ag AbstractC6863f fVar) {
            this.f22775a = fVar != null ? (Handler) C6808a.m47828a(handler) : null;
            this.f22776b = fVar;
        }

        /* renamed from: a */
        public void m47443a(final C6032d dVar) {
            if (this.f22776b != null) {
                this.f22775a.post(new Runnable() { // from class: com.google.android.exoplayer2.video.f.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C6864a.this.f22776b.onVideoEnabled(dVar);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m47441a(final String str, final long j, final long j2) {
            if (this.f22776b != null) {
                this.f22775a.post(new Runnable() { // from class: com.google.android.exoplayer2.video.f.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C6864a.this.f22776b.onVideoDecoderInitialized(str, j, j2);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m47444a(final Format format) {
            if (this.f22776b != null) {
                this.f22775a.post(new Runnable() { // from class: com.google.android.exoplayer2.video.f.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        C6864a.this.f22776b.onVideoInputFormatChanged(format);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m47446a(final int i, final long j) {
            if (this.f22776b != null) {
                this.f22775a.post(new Runnable() { // from class: com.google.android.exoplayer2.video.f.a.4
                    @Override // java.lang.Runnable
                    public void run() {
                        C6864a.this.f22776b.onDroppedFrames(i, j);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m47447a(final int i, final int i2, final int i3, final float f) {
            if (this.f22776b != null) {
                this.f22775a.post(new Runnable() { // from class: com.google.android.exoplayer2.video.f.a.5
                    @Override // java.lang.Runnable
                    public void run() {
                        C6864a.this.f22776b.onVideoSizeChanged(i, i2, i3, f);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m47445a(final Surface surface) {
            if (this.f22776b != null) {
                this.f22775a.post(new Runnable() { // from class: com.google.android.exoplayer2.video.f.a.6
                    @Override // java.lang.Runnable
                    public void run() {
                        C6864a.this.f22776b.onRenderedFirstFrame(surface);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m47440b(final C6032d dVar) {
            if (this.f22776b != null) {
                this.f22775a.post(new Runnable() { // from class: com.google.android.exoplayer2.video.f.a.7
                    @Override // java.lang.Runnable
                    public void run() {
                        dVar.m50767a();
                        C6864a.this.f22776b.onVideoDisabled(dVar);
                    }
                });
            }
        }
    }
}
