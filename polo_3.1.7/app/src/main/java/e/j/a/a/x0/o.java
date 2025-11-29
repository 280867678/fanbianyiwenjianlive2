package e.j.a.a.x0;

import android.os.Handler;
import android.support.annotation.Nullable;
import android.view.Surface;
import com.google.android.exoplayer2.Format;
import e.j.a.a.j0.d;
import e.j.a.a.w0.e;
import e.j.a.a.x0.o;

/* compiled from: VideoRendererEventListener.java */
/* loaded from: classes.dex */
public interface o {
    void onDroppedFrames(int i2, long j);

    void onRenderedFirstFrame(@Nullable Surface surface);

    void onVideoDecoderInitialized(String str, long j, long j2);

    void onVideoDisabled(d dVar);

    void onVideoEnabled(d dVar);

    void onVideoInputFormatChanged(Format format);

    void onVideoSizeChanged(int i2, int i3, int i4, float f2);

    /* compiled from: VideoRendererEventListener.java */
    /* loaded from: classes.dex */
    public static final class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        public final Handler f10962a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        public final o f10963b;

        public a(@Nullable Handler handler, @Nullable o oVar) {
            Handler handler2;
            if (oVar != null) {
                e.a(handler);
                handler2 = handler;
            } else {
                handler2 = null;
            }
            this.f10962a = handler2;
            this.f10963b = oVar;
        }

        public void a(final String str, final long j, final long j2) {
            if (this.f10963b != null) {
                this.f10962a.post(new Runnable() { // from class: e.j.a.a.x0.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.a.this.b(str, j, j2);
                    }
                });
            }
        }

        public void b(final d dVar) {
            if (this.f10963b != null) {
                this.f10962a.post(new Runnable() { // from class: e.j.a.a.x0.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.a.this.d(dVar);
                    }
                });
            }
        }

        public /* synthetic */ void c(d dVar) {
            dVar.a();
            this.f10963b.onVideoDisabled(dVar);
        }

        public /* synthetic */ void d(d dVar) {
            this.f10963b.onVideoEnabled(dVar);
        }

        public void a(final Format format) {
            if (this.f10963b != null) {
                this.f10962a.post(new Runnable() { // from class: e.j.a.a.x0.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.a.this.b(format);
                    }
                });
            }
        }

        public /* synthetic */ void b(String str, long j, long j2) {
            this.f10963b.onVideoDecoderInitialized(str, j, j2);
        }

        public /* synthetic */ void b(Format format) {
            this.f10963b.onVideoInputFormatChanged(format);
        }

        public void a(final int i2, final long j) {
            if (this.f10963b != null) {
                this.f10962a.post(new Runnable() { // from class: e.j.a.a.x0.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.a.this.b(i2, j);
                    }
                });
            }
        }

        public /* synthetic */ void b(int i2, long j) {
            this.f10963b.onDroppedFrames(i2, j);
        }

        public void b(final int i2, final int i3, final int i4, final float f2) {
            if (this.f10963b != null) {
                this.f10962a.post(new Runnable() { // from class: e.j.a.a.x0.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.a.this.a(i2, i3, i4, f2);
                    }
                });
            }
        }

        public /* synthetic */ void a(int i2, int i3, int i4, float f2) {
            this.f10963b.onVideoSizeChanged(i2, i3, i4, f2);
        }

        public /* synthetic */ void a(@Nullable Surface surface) {
            this.f10963b.onRenderedFirstFrame(surface);
        }

        public void b(@Nullable final Surface surface) {
            if (this.f10963b != null) {
                this.f10962a.post(new Runnable() { // from class: e.j.a.a.x0.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.a.this.a(surface);
                    }
                });
            }
        }

        public void a(final d dVar) {
            if (this.f10963b != null) {
                this.f10962a.post(new Runnable() { // from class: e.j.a.a.x0.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.a.this.c(dVar);
                    }
                });
            }
        }
    }
}
