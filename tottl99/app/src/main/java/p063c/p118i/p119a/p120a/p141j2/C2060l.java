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
import p063c.p118i.p119a.p120a.p124e2.C1742b;
import p063c.p118i.p119a.p120a.p141j2.AbstractC2069q;
import p063c.p118i.p119a.p120a.p141j2.C2060l;
import p063c.p118i.p182b.p183a.AbstractC2635k;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.j2.l */
/* loaded from: classes.dex */
public final class C2060l implements AbstractC2069q {

    /* renamed from: a */
    private final MediaCodec f9048a;

    /* renamed from: b */
    private final C2066n f9049b;

    /* renamed from: c */
    private final C2063m f9050c;

    /* renamed from: d */
    private final boolean f9051d;

    /* renamed from: e */
    private boolean f9052e;

    /* renamed from: f */
    private int f9053f;

    /* renamed from: c.i.a.a.j2.l$b */
    /* loaded from: classes.dex */
    public static final class C2062b implements AbstractC2069q.AbstractC2070a {

        /* renamed from: b */
        private final AbstractC2635k<HandlerThread> f9054b;

        /* renamed from: c */
        private final AbstractC2635k<HandlerThread> f9055c;

        /* renamed from: d */
        private final boolean f9056d;

        /* renamed from: e */
        private final boolean f9057e;

        public C2062b(final int i, boolean z, boolean z2) {
            this(new AbstractC2635k() { // from class: c.i.a.a.j2.a
                @Override // p063c.p118i.p182b.p183a.AbstractC2635k
                public final Object get() {
                    return C2060l.C2062b.m9906c(i);
                }
            }, new AbstractC2635k() { // from class: c.i.a.a.j2.b
                @Override // p063c.p118i.p182b.p183a.AbstractC2635k
                public final Object get() {
                    return C2060l.C2062b.m9907d(i);
                }
            }, z, z2);
        }

        C2062b(AbstractC2635k<HandlerThread> abstractC2635k, AbstractC2635k<HandlerThread> abstractC2635k2, boolean z, boolean z2) {
            this.f9054b = abstractC2635k;
            this.f9055c = abstractC2635k2;
            this.f9056d = z;
            this.f9057e = z2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c */
        public static /* synthetic */ HandlerThread m9906c(int i) {
            return new HandlerThread(C2060l.m9886q(i));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: d */
        public static /* synthetic */ HandlerThread m9907d(int i) {
            return new HandlerThread(C2060l.m9887r(i));
        }

        @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q.AbstractC2070a
        /* renamed from: b */
        public C2060l mo7888a(MediaCodec mediaCodec) {
            return new C2060l(mediaCodec, this.f9054b.get(), this.f9055c.get(), this.f9056d, this.f9057e);
        }
    }

    private C2060l(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z, boolean z2) {
        this.f9048a = mediaCodec;
        this.f9049b = new C2066n(handlerThread);
        this.f9050c = new C2063m(mediaCodec, handlerThread2, z);
        this.f9051d = z2;
        this.f9053f = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static String m9886q(int i) {
        return m9888s(i, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public static String m9887r(int i) {
        return m9888s(i, "ExoPlayer:MediaCodecQueueingThread:");
    }

    /* renamed from: s */
    private static String m9888s(int i, String str) {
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
    public /* synthetic */ void mo7887u(AbstractC2069q.AbstractC2071b abstractC2071b, MediaCodec mediaCodec, long j, long j2) {
        abstractC2071b.mo7918a(this, j, j2);
    }

    /* renamed from: v */
    private void m9890v() {
        if (this.f9051d) {
            try {
                this.f9050c.mo7896t();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: a */
    public void mo7870a(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        this.f9049b.mo7903g(this.f9048a);
        this.f9048a.configure(mediaFormat, surface, mediaCrypto, i);
        this.f9053f = 1;
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: b */
    public void mo7871b(int i, int i2, C1742b c1742b, long j, int i3) {
        this.f9050c.mo7892o(i, i2, c1742b, j, i3);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: c */
    public MediaFormat mo7872c() {
        return this.f9049b.mo7902f();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: d */
    public void mo7873d(Bundle bundle) {
        m9890v();
        this.f9048a.setParameters(bundle);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: e */
    public void mo7874e(int i, long j) {
        this.f9048a.releaseOutputBuffer(i, j);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: f */
    public int mo7875f() {
        return this.f9049b.mo7899b();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    public void flush() {
        this.f9050c.mo7890i();
        this.f9048a.flush();
        C2066n c2066n = this.f9049b;
        final MediaCodec mediaCodec = this.f9048a;
        Objects.requireNonNull(mediaCodec);
        c2066n.mo7901d(new Runnable() { // from class: c.i.a.a.j2.j
            @Override // java.lang.Runnable
            public final void run() {
                mediaCodec.start();
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: g */
    public int mo7877g(MediaCodec.BufferInfo bufferInfo) {
        return this.f9049b.mo7900c(bufferInfo);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: h */
    public void mo7878h(final AbstractC2069q.AbstractC2071b abstractC2071b, Handler handler) {
        m9890v();
        this.f9048a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: c.i.a.a.j2.c
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                C2060l.this.mo7887u(abstractC2071b, mediaCodec, j, j2);
            }
        }, handler);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: i */
    public void mo7879i(int i, boolean z) {
        this.f9048a.releaseOutputBuffer(i, z);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: j */
    public void mo7880j(int i) {
        m9890v();
        this.f9048a.setVideoScalingMode(i);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: k */
    public ByteBuffer mo7881k(int i) {
        return this.f9048a.getInputBuffer(i);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: l */
    public void mo7882l(Surface surface) {
        m9890v();
        this.f9048a.setOutputSurface(surface);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: m */
    public void mo7883m(int i, int i2, int i3, long j, int i4) {
        this.f9050c.mo7891n(i, i2, i3, j, i4);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: n */
    public ByteBuffer mo7884n(int i) {
        return this.f9048a.getOutputBuffer(i);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    public void release() {
        try {
            if (this.f9053f == 2) {
                this.f9050c.mo7894r();
            }
            int i = this.f9053f;
            if (i == 1 || i == 2) {
                this.f9049b.mo7909q();
            }
            this.f9053f = 3;
        } finally {
            if (!this.f9052e) {
                this.f9048a.release();
                this.f9052e = true;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    public void start() {
        this.f9050c.mo7895s();
        this.f9048a.start();
        this.f9053f = 2;
    }
}
