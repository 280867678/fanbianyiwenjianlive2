package p063c.p118i.p119a.p120a.p141j2;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.Objects;
import p063c.p118i.p119a.p120a.p124e2.C1760b;
import p063c.p118i.p119a.p120a.p141j2.AbstractC2087q;
import p063c.p118i.p119a.p120a.p141j2.C2078l;
import p063c.p118i.p182b.p183a.AbstractC2653k;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.j2.l */
/* loaded from: classes.dex */
public final class C2078l implements AbstractC2087q {

    /* renamed from: a */
    private final MediaCodec f9054a;

    /* renamed from: b */
    private final C2084n f9055b;

    /* renamed from: c */
    private final C2081m f9056c;

    /* renamed from: d */
    private final boolean f9057d;

    /* renamed from: e */
    private boolean f9058e;

    /* renamed from: f */
    private int f9059f;

    /* renamed from: c.i.a.a.j2.l$b */
    /* loaded from: classes.dex */
    public static final class C2080b implements AbstractC2087q.AbstractC2088a {

        /* renamed from: b */
        private final AbstractC2653k<HandlerThread> f9060b;

        /* renamed from: c */
        private final AbstractC2653k<HandlerThread> f9061c;

        /* renamed from: d */
        private final boolean f9062d;

        /* renamed from: e */
        private final boolean f9063e;

        public C2080b(final int i, boolean z, boolean z2) {
            this(new AbstractC2653k() { // from class: c.i.a.a.j2.a
                @Override // p063c.p118i.p182b.p183a.AbstractC2653k
                public final Object get() {
                    return C2078l.C2080b.m18869c(i);
                }
            }, new AbstractC2653k() { // from class: c.i.a.a.j2.b
                @Override // p063c.p118i.p182b.p183a.AbstractC2653k
                public final Object get() {
                    return C2078l.C2080b.m18868d(i);
                }
            }, z, z2);
        }

        C2080b(AbstractC2653k<HandlerThread> abstractC2653k, AbstractC2653k<HandlerThread> abstractC2653k2, boolean z, boolean z2) {
            this.f9060b = abstractC2653k;
            this.f9061c = abstractC2653k2;
            this.f9062d = z;
            this.f9063e = z2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c */
        public static /* synthetic */ HandlerThread m18869c(int i) {
            return new HandlerThread(C2078l.m18876q(i));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: d */
        public static /* synthetic */ HandlerThread m18868d(int i) {
            return new HandlerThread(C2078l.m18875r(i));
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q.AbstractC2088a
        /* renamed from: b */
        public C2078l mo18659a(MediaCodec mediaCodec) {
            return new C2078l(mediaCodec, this.f9060b.get(), this.f9061c.get(), this.f9062d, this.f9063e);
        }
    }

    private C2078l(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z, boolean z2) {
        this.f9054a = mediaCodec;
        this.f9055b = new C2084n(handlerThread);
        this.f9056c = new C2081m(mediaCodec, handlerThread2, z);
        this.f9057d = z2;
        this.f9059f = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static String m18876q(int i) {
        return m18874s(i, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public static String m18875r(int i) {
        return m18874s(i, "ExoPlayer:MediaCodecQueueingThread:");
    }

    /* renamed from: s */
    private static String m18874s(int i, String str) {
        String str2;
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            str2 = "Audio";
        } else if (i == 2) {
            str2 = "Video";
        } else {
            sb.append("Unknown(");
            sb.append(i);
            str2 = ")";
        }
        sb.append(str2);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public /* synthetic */ void m18872u(AbstractC2087q.AbstractC2089b abstractC2089b, MediaCodec mediaCodec, long j, long j2) {
        abstractC2089b.mo10826a(this, j, j2);
    }

    /* renamed from: v */
    private void m18871v() {
        if (this.f9057d) {
            try {
                this.f9056c.m18848t();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: a */
    public void mo18675a(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        this.f9055b.m18840g(this.f9054a);
        this.f9054a.configure(mediaFormat, surface, mediaCrypto, i);
        this.f9059f = 1;
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: b */
    public void mo18674b(int i, int i2, C1760b c1760b, long j, int i3) {
        this.f9056c.m18853o(i, i2, c1760b, j, i3);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: c */
    public MediaFormat mo18673c() {
        return this.f9055b.m18841f();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: d */
    public void mo18672d(Bundle bundle) {
        m18871v();
        this.f9054a.setParameters(bundle);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: e */
    public void mo18671e(int i, long j) {
        this.f9054a.releaseOutputBuffer(i, j);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: f */
    public int mo18670f() {
        return this.f9055b.m18845b();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    public void flush() {
        this.f9056c.m18859i();
        this.f9054a.flush();
        C2084n c2084n = this.f9055b;
        final MediaCodec mediaCodec = this.f9054a;
        Objects.requireNonNull(mediaCodec);
        c2084n.m18843d(new Runnable() { // from class: c.i.a.a.j2.j
            @Override // java.lang.Runnable
            public final void run() {
                mediaCodec.start();
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: g */
    public int mo18669g(MediaCodec.BufferInfo bufferInfo) {
        return this.f9055b.m18844c(bufferInfo);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: h */
    public void mo18668h(final AbstractC2087q.AbstractC2089b abstractC2089b, Handler handler) {
        m18871v();
        this.f9054a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: c.i.a.a.j2.c
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                C2078l.this.m18872u(abstractC2089b, mediaCodec, j, j2);
            }
        }, handler);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: i */
    public void mo18667i(int i, boolean z) {
        this.f9054a.releaseOutputBuffer(i, z);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: j */
    public void mo18666j(int i) {
        m18871v();
        this.f9054a.setVideoScalingMode(i);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: k */
    public ByteBuffer mo18665k(int i) {
        return this.f9054a.getInputBuffer(i);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: l */
    public void mo18664l(Surface surface) {
        m18871v();
        this.f9054a.setOutputSurface(surface);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: m */
    public void mo18663m(int i, int i2, int i3, long j, int i4) {
        this.f9056c.m18854n(i, i2, i3, j, i4);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: n */
    public ByteBuffer mo18662n(int i) {
        return this.f9054a.getOutputBuffer(i);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    public void release() {
        try {
            if (this.f9059f == 2) {
                this.f9056c.m18850r();
            }
            int i = this.f9059f;
            if (i == 1 || i == 2) {
                this.f9055b.m18830q();
            }
            this.f9059f = 3;
        } finally {
            if (!this.f9058e) {
                this.f9054a.release();
                this.f9058e = true;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    public void start() {
        this.f9056c.m18849s();
        this.f9054a.start();
        this.f9059f = 2;
    }
}
