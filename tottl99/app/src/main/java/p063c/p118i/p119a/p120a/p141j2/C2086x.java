package p063c.p118i.p119a.p120a.p141j2;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.p124e2.C1742b;
import p063c.p118i.p119a.p120a.p141j2.AbstractC2069q;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.j2.x */
/* loaded from: classes.dex */
public final class C2086x implements AbstractC2069q {

    /* renamed from: a */
    private final MediaCodec f9195a;

    /* renamed from: b */
    private ByteBuffer[] f9196b;

    /* renamed from: c */
    private ByteBuffer[] f9197c;

    /* renamed from: c.i.a.a.j2.x$b */
    /* loaded from: classes.dex */
    public static final class C2088b implements AbstractC2069q.AbstractC2070a {
        @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q.AbstractC2070a
        /* renamed from: a */
        public AbstractC2069q mo7888a(MediaCodec mediaCodec) {
            return new C2086x(mediaCodec);
        }
    }

    private C2086x(MediaCodec mediaCodec) {
        this.f9195a = mediaCodec;
    }

    /* renamed from: o */
    public /* synthetic */ void mo7962p(AbstractC2069q.AbstractC2071b abstractC2071b, MediaCodec mediaCodec, long j, long j2) {
        abstractC2071b.mo7918a(this, j, j2);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: a */
    public void mo7870a(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        this.f9195a.configure(mediaFormat, surface, mediaCrypto, i);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: b */
    public void mo7871b(int i, int i2, C1742b c1742b, long j, int i3) {
        this.f9195a.queueSecureInputBuffer(i, i2, c1742b.mo7385a(), j, i3);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: c */
    public MediaFormat mo7872c() {
        return this.f9195a.getOutputFormat();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: d */
    public void mo7873d(Bundle bundle) {
        this.f9195a.setParameters(bundle);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: e */
    public void mo7874e(int i, long j) {
        this.f9195a.releaseOutputBuffer(i, j);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: f */
    public int mo7875f() {
        return this.f9195a.dequeueInputBuffer(0L);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    public void flush() {
        this.f9195a.flush();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: g */
    public int mo7877g(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.f9195a.dequeueOutputBuffer(bufferInfo, 0L);
            if (dequeueOutputBuffer == -3 && C2458p0.f10466a < 21) {
                this.f9197c = this.f9195a.getOutputBuffers();
                continue;
            }
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: h */
    public void mo7878h(final AbstractC2069q.AbstractC2071b abstractC2071b, Handler handler) {
        this.f9195a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: c.i.a.a.j2.i
            {
                C2086x.this = this;
            }

            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                C2086x.this.mo7962p(abstractC2071b, mediaCodec, j, j2);
            }
        }, handler);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: i */
    public void mo7879i(int i, boolean z) {
        this.f9195a.releaseOutputBuffer(i, z);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: j */
    public void mo7880j(int i) {
        this.f9195a.setVideoScalingMode(i);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: k */
    public ByteBuffer mo7881k(int i) {
        return C2458p0.f10466a >= 21 ? this.f9195a.getInputBuffer(i) : ((ByteBuffer[]) C2458p0.m11962i(this.f9196b))[i];
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: l */
    public void mo7882l(Surface surface) {
        this.f9195a.setOutputSurface(surface);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: m */
    public void mo7883m(int i, int i2, int i3, long j, int i4) {
        this.f9195a.queueInputBuffer(i, i2, i3, j, i4);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    /* renamed from: n */
    public ByteBuffer mo7884n(int i) {
        return C2458p0.f10466a >= 21 ? this.f9195a.getOutputBuffer(i) : ((ByteBuffer[]) C2458p0.m11962i(this.f9197c))[i];
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    public void release() {
        this.f9196b = null;
        this.f9197c = null;
        this.f9195a.release();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2069q
    public void start() {
        this.f9195a.start();
        if (C2458p0.f10466a < 21) {
            this.f9196b = this.f9195a.getInputBuffers();
            this.f9197c = this.f9195a.getOutputBuffers();
        }
    }
}
