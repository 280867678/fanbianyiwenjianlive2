package e.j.a.a.i0;

import android.os.Handler;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import e.j.a.a.i0.l;
import e.j.a.a.j0.d;
import e.j.a.a.w0.e;

/* compiled from: AudioRendererEventListener.java */
/* loaded from: classes.dex */
public interface l {
    void onAudioDecoderInitialized(String str, long j, long j2);

    void onAudioDisabled(d dVar);

    void onAudioEnabled(d dVar);

    void onAudioInputFormatChanged(Format format);

    void onAudioSessionId(int i2);

    void onAudioSinkUnderrun(int i2, long j, long j2);

    /* compiled from: AudioRendererEventListener.java */
    /* loaded from: classes.dex */
    public static final class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        public final Handler f8989a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        public final l f8990b;

        public a(@Nullable Handler handler, @Nullable l lVar) {
            Handler handler2;
            if (lVar != null) {
                e.a(handler);
                handler2 = handler;
            } else {
                handler2 = null;
            }
            this.f8989a = handler2;
            this.f8990b = lVar;
        }

        public void a(final String str, final long j, final long j2) {
            if (this.f8990b != null) {
                this.f8989a.post(new Runnable() { // from class: e.j.a.a.i0.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        l.a.this.b(str, j, j2);
                    }
                });
            }
        }

        public void b(final d dVar) {
            if (this.f8990b != null) {
                this.f8989a.post(new Runnable() { // from class: e.j.a.a.i0.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        l.a.this.d(dVar);
                    }
                });
            }
        }

        public /* synthetic */ void c(d dVar) {
            dVar.a();
            this.f8990b.onAudioDisabled(dVar);
        }

        public /* synthetic */ void d(d dVar) {
            this.f8990b.onAudioEnabled(dVar);
        }

        public void a(final Format format) {
            if (this.f8990b != null) {
                this.f8989a.post(new Runnable() { // from class: e.j.a.a.i0.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        l.a.this.b(format);
                    }
                });
            }
        }

        public /* synthetic */ void b(String str, long j, long j2) {
            this.f8990b.onAudioDecoderInitialized(str, j, j2);
        }

        public /* synthetic */ void b(Format format) {
            this.f8990b.onAudioInputFormatChanged(format);
        }

        public void a(final int i2, final long j, final long j2) {
            if (this.f8990b != null) {
                this.f8989a.post(new Runnable() { // from class: e.j.a.a.i0.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        l.a.this.b(i2, j, j2);
                    }
                });
            }
        }

        public /* synthetic */ void b(int i2, long j, long j2) {
            this.f8990b.onAudioSinkUnderrun(i2, j, j2);
        }

        public /* synthetic */ void b(int i2) {
            this.f8990b.onAudioSessionId(i2);
        }

        public void a(final d dVar) {
            if (this.f8990b != null) {
                this.f8989a.post(new Runnable() { // from class: e.j.a.a.i0.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        l.a.this.c(dVar);
                    }
                });
            }
        }

        public void a(final int i2) {
            if (this.f8990b != null) {
                this.f8989a.post(new Runnable() { // from class: e.j.a.a.i0.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        l.a.this.b(i2);
                    }
                });
            }
        }
    }
}
