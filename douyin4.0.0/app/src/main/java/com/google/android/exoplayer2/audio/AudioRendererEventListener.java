package com.google.android.exoplayer2.audio;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.audio.d */
/* loaded from: classes.dex */
public interface AudioRendererEventListener {
    /* renamed from: a */
    void mo437a(int i);

    /* renamed from: a */
    void mo433a(int i, long j, long j2);

    /* renamed from: b */
    void mo414b(Format format);

    /* renamed from: b */
    void mo412b(String str, long j, long j2);

    /* renamed from: c */
    void mo408c(DecoderCounters dVar);

    /* renamed from: d */
    void mo404d(DecoderCounters dVar);

    /* compiled from: AudioRendererEventListener.java */
    /* renamed from: com.google.android.exoplayer2.audio.d$a */
    /* loaded from: classes.dex */
    public static final class C2456a {
        @Nullable

        /* renamed from: a */
        private final Handler f15444a;
        @Nullable

        /* renamed from: b */
        private final AudioRendererEventListener f15445b;

        public C2456a(@Nullable Handler handler, @Nullable AudioRendererEventListener dVar) {
            this.f15444a = dVar != null ? (Handler) Assertions.m22991a(handler) : null;
            this.f15445b = dVar;
        }

        /* renamed from: a */
        public void m26134a(final DecoderCounters dVar) {
            if (this.f15445b != null) {
                this.f15444a.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.d.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C2456a.this.f15445b.mo408c(dVar);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m26133a(final String str, final long j, final long j2) {
            if (this.f15445b != null) {
                this.f15444a.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.d.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C2456a.this.f15445b.mo412b(str, j, j2);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m26136a(final Format format) {
            if (this.f15445b != null) {
                this.f15444a.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.d.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        C2456a.this.f15445b.mo414b(format);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m26137a(final int i, final long j, final long j2) {
            if (this.f15445b != null) {
                this.f15444a.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.d.a.4
                    @Override // java.lang.Runnable
                    public void run() {
                        C2456a.this.f15445b.mo433a(i, j, j2);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m26132b(final DecoderCounters dVar) {
            if (this.f15445b != null) {
                this.f15444a.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.d.a.5
                    @Override // java.lang.Runnable
                    public void run() {
                        dVar.m25983a();
                        C2456a.this.f15445b.mo404d(dVar);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m26138a(final int i) {
            if (this.f15445b != null) {
                this.f15444a.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.d.a.6
                    @Override // java.lang.Runnable
                    public void run() {
                        C2456a.this.f15445b.mo437a(i);
                    }
                });
            }
        }
    }
}
