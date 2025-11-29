package p063c.p120j.p121a.p122a.p143j2;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import p063c.p120j.p121a.p122a.p126e2.C1784b;
import p063c.p120j.p121a.p122a.p143j2.AbstractC2111q;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.j2.x */
/* loaded from: classes.dex */
public final class C2128x implements AbstractC2111q {

    /* renamed from: a */
    private final MediaCodec f9229a;

    /* renamed from: b */
    private ByteBuffer[] f9230b;

    /* renamed from: c */
    private ByteBuffer[] f9231c;

    /* renamed from: c.j.a.a.j2.x$b */
    /* loaded from: classes.dex */
    public static final class C2130b implements AbstractC2111q.AbstractC2112a {
        @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q.AbstractC2112a
        /* renamed from: a */
        public AbstractC2111q mo19666a(MediaCodec mediaCodec) {
            return new C2128x(mediaCodec);
        }
    }

    private C2128x(MediaCodec mediaCodec) {
        this.f9229a = mediaCodec;
    }

    /* renamed from: o */
    public /* synthetic */ void m19667p(AbstractC2111q.AbstractC2113b abstractC2113b, MediaCodec mediaCodec, long j, long j2) {
        abstractC2113b.mo11736a(this, j, j2);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: a */
    public void mo19682a(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        this.f9229a.configure(mediaFormat, surface, mediaCrypto, i);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: b */
    public void mo19681b(int i, int i2, C1784b c1784b, long j, int i3) {
        this.f9229a.queueSecureInputBuffer(i, i2, c1784b.m20847a(), j, i3);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: c */
    public MediaFormat mo19680c() {
        return this.f9229a.getOutputFormat();
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: d */
    public void mo19679d(Bundle bundle) {
        this.f9229a.setParameters(bundle);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: e */
    public void mo19678e(int i, long j) {
        this.f9229a.releaseOutputBuffer(i, j);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: f */
    public int mo19677f() {
        return this.f9229a.dequeueInputBuffer(0L);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    public void flush() {
        this.f9229a.flush();
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: g */
    public int mo19676g(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.f9229a.dequeueOutputBuffer(bufferInfo, 0L);
            if (dequeueOutputBuffer == -3 && C2500p0.f10500a < 21) {
                this.f9231c = this.f9229a.getOutputBuffers();
                continue;
            }
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: h */
    public void mo19675h(final AbstractC2111q.AbstractC2113b abstractC2113b, Handler handler) {
        this.f9229a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: c.j.a.a.j2.i
            {
                C2128x.this = this;
            }

            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                C2128x.this.m19667p(abstractC2113b, mediaCodec, j, j2);
            }
        }, handler);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: i */
    public void mo19674i(int i, boolean z) {
        this.f9229a.releaseOutputBuffer(i, z);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: j */
    public void mo19673j(int i) {
        this.f9229a.setVideoScalingMode(i);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: k */
    public ByteBuffer mo19672k(int i) {
        return C2500p0.f10500a >= 21 ? this.f9229a.getInputBuffer(i) : ((ByteBuffer[]) C2500p0.m18394i(this.f9230b))[i];
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: l */
    public void mo19671l(Surface surface) {
        this.f9229a.setOutputSurface(surface);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: m */
    public void mo19670m(int i, int i2, int i3, long j, int i4) {
        this.f9229a.queueInputBuffer(i, i2, i3, j, i4);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    /* renamed from: n */
    public ByteBuffer mo19669n(int i) {
        return C2500p0.f10500a >= 21 ? this.f9229a.getOutputBuffer(i) : ((ByteBuffer[]) C2500p0.m18394i(this.f9231c))[i];
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    public void release() {
        this.f9230b = null;
        this.f9231c = null;
        this.f9229a.release();
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2111q
    public void start() {
        this.f9229a.start();
        if (C2500p0.f10500a < 21) {
            this.f9230b = this.f9229a.getInputBuffers();
            this.f9231c = this.f9229a.getOutputBuffers();
        }
    }
}
