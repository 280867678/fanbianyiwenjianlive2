package p067e.p170j.p171a.p172a.p174i0;

import android.os.Handler;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener;
import p067e.p170j.p171a.p172a.p175j0.DecoderCounters;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.i0.l */
/* loaded from: classes.dex */
public interface AudioRendererEventListener {
    void onAudioDecoderInitialized(String str, long j, long j2);

    void onAudioDisabled(DecoderCounters dVar);

    void onAudioEnabled(DecoderCounters dVar);

    void onAudioInputFormatChanged(Format format);

    void onAudioSessionId(int i);

    void onAudioSinkUnderrun(int i, long j, long j2);

    /* compiled from: AudioRendererEventListener.java */
    /* renamed from: e.j.a.a.i0.l$a */
    /* loaded from: classes.dex */
    public static final class C4373a {
        @Nullable

        /* renamed from: a */
        public final Handler f13496a;
        @Nullable

        /* renamed from: b */
        public final AudioRendererEventListener f13497b;

        public C4373a(@Nullable Handler handler, @Nullable AudioRendererEventListener lVar) {
            Handler handler2;
            if (lVar != null) {
                Assertions.m6345a(handler);
                handler2 = handler;
            } else {
                handler2 = null;
            }
            this.f13496a = handler2;
            this.f13497b = lVar;
        }

        /* renamed from: a */
        public void m8643a(final String str, final long j, final long j2) {
            if (this.f13497b != null) {
                this.f13496a.post(new Runnable() { // from class: e.j.a.a.i0.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioRendererEventListener.C4373a.this.m8638b(str, j, j2);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m8639b(final DecoderCounters dVar) {
            if (this.f13497b != null) {
                this.f13496a.post(new Runnable() { // from class: e.j.a.a.i0.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioRendererEventListener.C4373a.this.m8636d(dVar);
                    }
                });
            }
        }

        /* renamed from: c */
        public /* synthetic */ void m8637c(DecoderCounters dVar) {
            dVar.m8511a();
            this.f13497b.onAudioDisabled(dVar);
        }

        /* renamed from: d */
        public /* synthetic */ void m8636d(DecoderCounters dVar) {
            this.f13497b.onAudioEnabled(dVar);
        }

        /* renamed from: a */
        public void m8645a(final Format format) {
            if (this.f13497b != null) {
                this.f13496a.post(new Runnable() { // from class: e.j.a.a.i0.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioRendererEventListener.C4373a.this.m8640b(format);
                    }
                });
            }
        }

        /* renamed from: b */
        public /* synthetic */ void m8638b(String str, long j, long j2) {
            this.f13497b.onAudioDecoderInitialized(str, j, j2);
        }

        /* renamed from: b */
        public /* synthetic */ void m8640b(Format format) {
            this.f13497b.onAudioInputFormatChanged(format);
        }

        /* renamed from: a */
        public void m8646a(final int i, final long j, final long j2) {
            if (this.f13497b != null) {
                this.f13496a.post(new Runnable() { // from class: e.j.a.a.i0.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioRendererEventListener.C4373a.this.m8641b(i, j, j2);
                    }
                });
            }
        }

        /* renamed from: b */
        public /* synthetic */ void m8641b(int i, long j, long j2) {
            this.f13497b.onAudioSinkUnderrun(i, j, j2);
        }

        /* renamed from: b */
        public /* synthetic */ void m8642b(int i) {
            this.f13497b.onAudioSessionId(i);
        }

        /* renamed from: a */
        public void m8644a(final DecoderCounters dVar) {
            if (this.f13497b != null) {
                this.f13496a.post(new Runnable() { // from class: e.j.a.a.i0.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioRendererEventListener.C4373a.this.m8637c(dVar);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m8647a(final int i) {
            if (this.f13497b != null) {
                this.f13496a.post(new Runnable() { // from class: e.j.a.a.i0.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioRendererEventListener.C4373a.this.m8642b(i);
                    }
                });
            }
        }
    }
}
