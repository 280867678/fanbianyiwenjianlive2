package p063c.p118i.p119a.p120a.p141j2;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.p124e2.C1760b;
import p063c.p118i.p119a.p120a.p141j2.AbstractC2087q;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.j2.x */
/* loaded from: classes.dex */
public final class C2104x implements AbstractC2087q {

    /* renamed from: a */
    private final MediaCodec f9201a;

    /* renamed from: b */
    private ByteBuffer[] f9202b;

    /* renamed from: c */
    private ByteBuffer[] f9203c;

    /* renamed from: c.i.a.a.j2.x$b */
    /* loaded from: classes.dex */
    public static final class C2106b implements AbstractC2087q.AbstractC2088a {
        @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q.AbstractC2088a
        /* renamed from: a */
        public AbstractC2087q mo18659a(MediaCodec mediaCodec) {
            return new C2104x(mediaCodec);
        }
    }

    private C2104x(MediaCodec mediaCodec) {
        this.f9201a = mediaCodec;
    }

    /* renamed from: o */
    public /* synthetic */ void m18660p(AbstractC2087q.AbstractC2089b abstractC2089b, MediaCodec mediaCodec, long j, long j2) {
        abstractC2089b.mo10826a(this, j, j2);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: a */
    public void mo18675a(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        this.f9201a.configure(mediaFormat, surface, mediaCrypto, i);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: b */
    public void mo18674b(int i, int i2, C1760b c1760b, long j, int i3) {
        this.f9201a.queueSecureInputBuffer(i, i2, c1760b.m19840a(), j, i3);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: c */
    public MediaFormat mo18673c() {
        return this.f9201a.getOutputFormat();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: d */
    public void mo18672d(Bundle bundle) {
        this.f9201a.setParameters(bundle);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: e */
    public void mo18671e(int i, long j) {
        this.f9201a.releaseOutputBuffer(i, j);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: f */
    public int mo18670f() {
        return this.f9201a.dequeueInputBuffer(0L);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    public void flush() {
        this.f9201a.flush();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: g */
    public int mo18669g(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.f9201a.dequeueOutputBuffer(bufferInfo, 0L);
            if (dequeueOutputBuffer == -3 && C2476p0.f10472a < 21) {
                this.f9203c = this.f9201a.getOutputBuffers();
                continue;
            }
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: h */
    public void mo18668h(final AbstractC2087q.AbstractC2089b abstractC2089b, Handler handler) {
        this.f9201a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: c.i.a.a.j2.i
            {
                C2104x.this = this;
            }

            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                C2104x.this.m18660p(abstractC2089b, mediaCodec, j, j2);
            }
        }, handler);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: i */
    public void mo18667i(int i, boolean z) {
        this.f9201a.releaseOutputBuffer(i, z);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: j */
    public void mo18666j(int i) {
        this.f9201a.setVideoScalingMode(i);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: k */
    public ByteBuffer mo18665k(int i) {
        return C2476p0.f10472a >= 21 ? this.f9201a.getInputBuffer(i) : ((ByteBuffer[]) C2476p0.m17387i(this.f9202b))[i];
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: l */
    public void mo18664l(Surface surface) {
        this.f9201a.setOutputSurface(surface);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: m */
    public void mo18663m(int i, int i2, int i3, long j, int i4) {
        this.f9201a.queueInputBuffer(i, i2, i3, j, i4);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    /* renamed from: n */
    public ByteBuffer mo18662n(int i) {
        return C2476p0.f10472a >= 21 ? this.f9201a.getOutputBuffer(i) : ((ByteBuffer[]) C2476p0.m17387i(this.f9203c))[i];
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    public void release() {
        this.f9202b = null;
        this.f9203c = null;
        this.f9201a.release();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2087q
    public void start() {
        this.f9201a.start();
        if (C2476p0.f10472a < 21) {
            this.f9202b = this.f9201a.getInputBuffers();
            this.f9203c = this.f9201a.getOutputBuffers();
        }
    }
}
