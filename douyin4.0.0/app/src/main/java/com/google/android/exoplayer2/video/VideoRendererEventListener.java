package com.google.android.exoplayer2.video;

import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.video.f */
/* loaded from: classes.dex */
public interface VideoRendererEventListener {
    /* renamed from: a */
    void mo435a(int i, int i2, int i3, float f);

    /* renamed from: a */
    void mo434a(int i, long j);

    /* renamed from: a */
    void mo427a(Surface surface);

    /* renamed from: a */
    void mo426a(Format format);

    /* renamed from: a */
    void mo425a(DecoderCounters dVar);

    /* renamed from: a */
    void mo420a(String str, long j, long j2);

    /* renamed from: b */
    void mo413b(DecoderCounters dVar);

    /* compiled from: VideoRendererEventListener.java */
    /* renamed from: com.google.android.exoplayer2.video.f$a */
    /* loaded from: classes.dex */
    public static final class C2874a {
        @Nullable

        /* renamed from: a */
        private final Handler f20647a;
        @Nullable

        /* renamed from: b */
        private final VideoRendererEventListener f20648b;

        public C2874a(@Nullable Handler handler, @Nullable VideoRendererEventListener fVar) {
            this.f20647a = fVar != null ? (Handler) Assertions.m22991a(handler) : null;
            this.f20648b = fVar;
        }

        /* renamed from: a */
        public void m22607a(final DecoderCounters dVar) {
            if (this.f20648b != null) {
                this.f20647a.post(new Runnable() { // from class: com.google.android.exoplayer2.video.f.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C2874a.this.f20648b.mo425a(dVar);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m22605a(final String str, final long j, final long j2) {
            if (this.f20648b != null) {
                this.f20647a.post(new Runnable() { // from class: com.google.android.exoplayer2.video.f.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C2874a.this.f20648b.mo420a(str, j, j2);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m22608a(final Format format) {
            if (this.f20648b != null) {
                this.f20647a.post(new Runnable() { // from class: com.google.android.exoplayer2.video.f.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        C2874a.this.f20648b.mo426a(format);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m22610a(final int i, final long j) {
            if (this.f20648b != null) {
                this.f20647a.post(new Runnable() { // from class: com.google.android.exoplayer2.video.f.a.4
                    @Override // java.lang.Runnable
                    public void run() {
                        C2874a.this.f20648b.mo434a(i, j);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m22611a(final int i, final int i2, final int i3, final float f) {
            if (this.f20648b != null) {
                this.f20647a.post(new Runnable() { // from class: com.google.android.exoplayer2.video.f.a.5
                    @Override // java.lang.Runnable
                    public void run() {
                        C2874a.this.f20648b.mo435a(i, i2, i3, f);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m22609a(final Surface surface) {
            if (this.f20648b != null) {
                this.f20647a.post(new Runnable() { // from class: com.google.android.exoplayer2.video.f.a.6
                    @Override // java.lang.Runnable
                    public void run() {
                        C2874a.this.f20648b.mo427a(surface);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m22604b(final DecoderCounters dVar) {
            if (this.f20648b != null) {
                this.f20647a.post(new Runnable() { // from class: com.google.android.exoplayer2.video.f.a.7
                    @Override // java.lang.Runnable
                    public void run() {
                        dVar.m25983a();
                        C2874a.this.f20648b.mo413b(dVar);
                    }
                });
            }
        }
    }
}
