package p063c.p120j.p121a.p122a.p143j2;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.Objects;
import p063c.p120j.p121a.p122a.p126e2.C1784b;
import p063c.p120j.p121a.p122a.p143j2.AbstractC2111q;
import p063c.p120j.p121a.p122a.p143j2.C2102l;
import p063c.p120j.p184b.p185a.AbstractC2677k;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.j2.l */
/* loaded from: classes.dex */
public final class C2102l implements AbstractC2111q {

    /* renamed from: a */
    private final MediaCodec f9082a;

    /* renamed from: b */
    private final C2108n f9083b;

    /* renamed from: c */
    private final C2105m f9084c;

    /* renamed from: d */
    private final boolean f9085d;

    /* renamed from: e */
    private boolean f9086e;

    /* renamed from: f */
    private int f9087f;

    /* renamed from: c.j.a.a.j2.l$b */
    /* loaded from: classes.dex */
    public static final class C2104b implements AbstractC2111q.AbstractC2112a {

        /* renamed from: b */
        private final AbstractC2677k<HandlerThread> f9088b;

        /* renamed from: c */
        private final AbstractC2677k<HandlerThread> f9089c;

        /* renamed from: d */
        private final boolean f9090d;

        /* renamed from: e */
        private final boolean f9091e;

        public C2104b(final int i, boolean z, boolean z2) {
            this(new AbstractC2677k() { // from class: c.j.a.a.j2.a
                @Override // p063c.p120j.p184b.p185a.AbstractC2677k
                public final Object get() {
                    return C2102l.C2104b.m19876c(i);
                }
            }, new AbstractC2677k() { // from class: c.j.a.a.j2.b
                @Override // p063c.p120j.p184b.p185a.AbstractC2677k
                public final Object get() {
                    return C2102l.C2104b.m19875d(i);
                }
            }, z, z2);
        }

        C2104b(AbstractC2677k<HandlerThread> abstractC2677k, AbstractC2677k<HandlerThread> abstractC2677k2, boolean z, boolean z2) {
            this.f9088b = abstractC2677k;
            this.f9089c = abstractC2677k2;
            this.f9090d = z;
            this.f9091e = z2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c */
        public static /* synthetic */ HandlerThread m19876c(int i) {
            return new HandlerThread(C2102l.m19883q(i));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: d */
        public static /* synthetic */ HandlerThread m19875d(int i) {
            return new HandlerThread(C2102l.m19882r(i));
        }

        @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q.AbstractC2112a
        /* renamed from: b */
        public C2102l mo19666a(MediaCodec mediaCodec) {
            return new C2102l(mediaCodec, this.f9088b.get(), this.f9089c.get(), this.f9090d, this.f9091e);
        }
    }

    private C2102l(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z, boolean z2) {
        this.f9082a = mediaCodec;
        this.f9083b = new C2108n(handlerThread);
        this.f9084c = new C2105m(mediaCodec, handlerThread2, z);
        this.f9085d = z2;
        this.f9087f = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static String m19883q(int i) {
        return m19881s(i, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public static String m19882r(int i) {
        return m19881s(i, "ExoPlayer:MediaCodecQueueingThread:");
    }

    /* renamed from: s */
    private static String m19881s(int i, String str) {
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
    public /* synthetic */ void m19879u(AbstractC2111q.AbstractC2113b abstractC2113b, MediaCodec mediaCodec, long j, long j2) {
        abstractC2113b.mo11736a(this, j, j2);
    }

    /* renamed from: v */
    private void m19878v() {
        if (this.f9085d) {
            try {
                this.f9084c.m19855t();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: a */
    public void mo19682a(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        this.f9083b.m19847g(this.f9082a);
        this.f9082a.configure(mediaFormat, surface, mediaCrypto, i);
        this.f9087f = 1;
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: b */
    public void mo19681b(int i, int i2, C1784b c1784b, long j, int i3) {
        this.f9084c.m19860o(i, i2, c1784b, j, i3);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: c */
    public MediaFormat mo19680c() {
        return this.f9083b.m19848f();
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: d */
    public void mo19679d(Bundle bundle) {
        m19878v();
        this.f9082a.setParameters(bundle);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: e */
    public void mo19678e(int i, long j) {
        this.f9082a.releaseOutputBuffer(i, j);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: f */
    public int mo19677f() {
        return this.f9083b.m19852b();
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    public void flush() {
        this.f9084c.m19866i();
        this.f9082a.flush();
        C2108n c2108n = this.f9083b;
        final MediaCodec mediaCodec = this.f9082a;
        Objects.requireNonNull(mediaCodec);
        c2108n.m19850d(new Runnable() { // from class: c.j.a.a.j2.j
            @Override // java.lang.Runnable
            public final void run() {
                mediaCodec.start();
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: g */
    public int mo19676g(MediaCodec.BufferInfo bufferInfo) {
        return this.f9083b.m19851c(bufferInfo);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: h */
    public void mo19675h(final AbstractC2111q.AbstractC2113b abstractC2113b, Handler handler) {
        m19878v();
        this.f9082a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: c.j.a.a.j2.c
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                C2102l.this.m19879u(abstractC2113b, mediaCodec, j, j2);
            }
        }, handler);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: i */
    public void mo19674i(int i, boolean z) {
        this.f9082a.releaseOutputBuffer(i, z);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: j */
    public void mo19673j(int i) {
        m19878v();
        this.f9082a.setVideoScalingMode(i);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: k */
    public ByteBuffer mo19672k(int i) {
        return this.f9082a.getInputBuffer(i);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: l */
    public void mo19671l(Surface surface) {
        m19878v();
        this.f9082a.setOutputSurface(surface);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: m */
    public void mo19670m(int i, int i2, int i3, long j, int i4) {
        this.f9084c.m19861n(i, i2, i3, j, i4);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: n */
    public ByteBuffer mo19669n(int i) {
        return this.f9082a.getOutputBuffer(i);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    public void release() {
        try {
            if (this.f9087f == 2) {
                this.f9084c.m19857r();
            }
            int i = this.f9087f;
            if (i == 1 || i == 2) {
                this.f9083b.m19837q();
            }
            this.f9087f = 3;
        } finally {
            if (!this.f9086e) {
                this.f9082a.release();
                this.f9086e = true;
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    public void start() {
        this.f9084c.m19856s();
        this.f9082a.start();
        this.f9087f = 2;
    }
}
