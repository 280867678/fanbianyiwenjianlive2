package p067e.p170j.p171a.p172a.p220x0;

import android.os.Handler;
import android.support.annotation.Nullable;
import android.view.Surface;
import com.google.android.exoplayer2.Format;
import p067e.p170j.p171a.p172a.p175j0.DecoderCounters;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener;

/* renamed from: e.j.a.a.x0.o */
/* loaded from: classes.dex */
public interface VideoRendererEventListener {
    void onDroppedFrames(int i, long j);

    void onRenderedFirstFrame(@Nullable Surface surface);

    void onVideoDecoderInitialized(String str, long j, long j2);

    void onVideoDisabled(DecoderCounters dVar);

    void onVideoEnabled(DecoderCounters dVar);

    void onVideoInputFormatChanged(Format format);

    void onVideoSizeChanged(int i, int i2, int i3, float f);

    /* compiled from: VideoRendererEventListener.java */
    /* renamed from: e.j.a.a.x0.o$a */
    /* loaded from: classes.dex */
    public static final class C4664a {
        @Nullable

        /* renamed from: a */
        public final Handler f16574a;
        @Nullable

        /* renamed from: b */
        public final VideoRendererEventListener f16575b;

        public C4664a(@Nullable Handler handler, @Nullable VideoRendererEventListener oVar) {
            Handler handler2;
            if (oVar != null) {
                Assertions.m6345a(handler);
                handler2 = handler;
            } else {
                handler2 = null;
            }
            this.f16574a = handler2;
            this.f16575b = oVar;
        }

        /* renamed from: a */
        public void m5990a(final String str, final long j, final long j2) {
            if (this.f16575b != null) {
                this.f16574a.post(new Runnable() { // from class: e.j.a.a.x0.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.C4664a.this.m5984b(str, j, j2);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m5985b(final DecoderCounters dVar) {
            if (this.f16575b != null) {
                this.f16574a.post(new Runnable() { // from class: e.j.a.a.x0.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.C4664a.this.m5982d(dVar);
                    }
                });
            }
        }

        /* renamed from: c */
        public /* synthetic */ void m5983c(DecoderCounters dVar) {
            dVar.m8511a();
            this.f16575b.onVideoDisabled(dVar);
        }

        /* renamed from: d */
        public /* synthetic */ void m5982d(DecoderCounters dVar) {
            this.f16575b.onVideoEnabled(dVar);
        }

        /* renamed from: a */
        public void m5992a(final Format format) {
            if (this.f16575b != null) {
                this.f16574a.post(new Runnable() { // from class: e.j.a.a.x0.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.C4664a.this.m5986b(format);
                    }
                });
            }
        }

        /* renamed from: b */
        public /* synthetic */ void m5984b(String str, long j, long j2) {
            this.f16575b.onVideoDecoderInitialized(str, j, j2);
        }

        /* renamed from: b */
        public /* synthetic */ void m5986b(Format format) {
            this.f16575b.onVideoInputFormatChanged(format);
        }

        /* renamed from: a */
        public void m5994a(final int i, final long j) {
            if (this.f16575b != null) {
                this.f16574a.post(new Runnable() { // from class: e.j.a.a.x0.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.C4664a.this.m5988b(i, j);
                    }
                });
            }
        }

        /* renamed from: b */
        public /* synthetic */ void m5988b(int i, long j) {
            this.f16575b.onDroppedFrames(i, j);
        }

        /* renamed from: b */
        public void m5989b(final int i, final int i2, final int i3, final float f) {
            if (this.f16575b != null) {
                this.f16574a.post(new Runnable() { // from class: e.j.a.a.x0.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.C4664a.this.m5995a(i, i2, i3, f);
                    }
                });
            }
        }

        /* renamed from: a */
        public /* synthetic */ void m5995a(int i, int i2, int i3, float f) {
            this.f16575b.onVideoSizeChanged(i, i2, i3, f);
        }

        /* renamed from: a */
        public /* synthetic */ void m5993a(@Nullable Surface surface) {
            this.f16575b.onRenderedFirstFrame(surface);
        }

        /* renamed from: b */
        public void m5987b(@Nullable final Surface surface) {
            if (this.f16575b != null) {
                this.f16574a.post(new Runnable() { // from class: e.j.a.a.x0.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.C4664a.this.m5993a(surface);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m5991a(final DecoderCounters dVar) {
            if (this.f16575b != null) {
                this.f16574a.post(new Runnable() { // from class: e.j.a.a.x0.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.C4664a.this.m5983c(dVar);
                    }
                });
            }
        }
    }
}
