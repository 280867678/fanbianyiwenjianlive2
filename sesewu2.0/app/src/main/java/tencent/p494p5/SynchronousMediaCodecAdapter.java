package tencent.p494p5;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;
import tencent.p494p5.MediaCodecAdapter;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;
import tencent.p803z4.CryptoInfo;
import tencent.p805z6.MediaCodecVideoRenderer;

/* renamed from: tencent.p5.x */
/* loaded from: classes.dex */
public class SynchronousMediaCodecAdapter implements MediaCodecAdapter {

    /* renamed from: a */
    public final MediaCodec f17101a;

    /* renamed from: b */
    public ByteBuffer[] f17102b;

    /* renamed from: c */
    public ByteBuffer[] f17103c;

    /* compiled from: SynchronousMediaCodecAdapter.java */
    /* renamed from: tencent.p5.x$b */
    /* loaded from: classes.dex */
    public static class C4296b implements MediaCodecAdapter.AbstractC4285b {
        @Override // tencent.p494p5.MediaCodecAdapter.AbstractC4285b
        /* renamed from: a */
        public MediaCodecAdapter mo4952a(MediaCodecAdapter.C4284a aVar) {
            Throwable e;
            MediaCodec mediaCodec = null;
            try {
                MediaCodec b = m4951b(aVar);
                try {
                    C5817h0.m2466d("configureCodec");
                    b.configure(aVar.f17007b, aVar.f17008c, aVar.f17009d, 0);
                    C5817h0.m2519E();
                    C5817h0.m2466d("startCodec");
                    b.start();
                    C5817h0.m2519E();
                    return new SynchronousMediaCodecAdapter(b, null);
                } catch (IOException | RuntimeException e2) {
                    e = e2;
                    mediaCodec = b;
                    if (mediaCodec != null) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (IOException e3) {
                e = e3;
            } catch (RuntimeException e4) {
                e = e4;
            }
        }

        /* renamed from: b */
        public MediaCodec m4951b(MediaCodecAdapter.C4284a aVar) {
            Objects.requireNonNull(aVar.f17006a);
            String str = aVar.f17006a.f17011a;
            String valueOf = String.valueOf(str);
            C5817h0.m2466d(valueOf.length() != 0 ? "createCodec:".concat(valueOf) : new String("createCodec:"));
            MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
            C5817h0.m2519E();
            return createByCodecName;
        }
    }

    public SynchronousMediaCodecAdapter(MediaCodec mediaCodec, C4295a aVar) {
        this.f17101a = mediaCodec;
        if (C6958m0.f26345a < 21) {
            this.f17102b = mediaCodec.getInputBuffers();
            this.f17103c = mediaCodec.getOutputBuffers();
        }
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: a */
    public int mo4965a(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.f17101a.dequeueOutputBuffer(bufferInfo, 0L);
            if (dequeueOutputBuffer == -3 && C6958m0.f26345a < 21) {
                this.f17103c = this.f17101a.getOutputBuffers();
                continue;
            }
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: b */
    public void mo4964b(final MediaCodecAdapter.AbstractC4286c cVar, Handler handler) {
        this.f17101a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: tencent.p5.i
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                SynchronousMediaCodecAdapter xVar = SynchronousMediaCodecAdapter.this;
                MediaCodecAdapter.AbstractC4286c cVar2 = cVar;
                Objects.requireNonNull(xVar);
                ((MediaCodecVideoRenderer.C7186b) cVar2).m128b(xVar, j, j2);
            }
        }, handler);
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: c */
    public void mo4963c(int i, boolean z) {
        this.f17101a.releaseOutputBuffer(i, z);
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: d */
    public void mo4962d(int i, int i2, CryptoInfo bVar, long j, int i3) {
        this.f17101a.queueSecureInputBuffer(i, i2, bVar.f26939i, j, i3);
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: e */
    public void mo4961e(int i) {
        this.f17101a.setVideoScalingMode(i);
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: f */
    public MediaFormat mo4960f() {
        return this.f17101a.getOutputFormat();
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    public void flush() {
        this.f17101a.flush();
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: g */
    public ByteBuffer mo4959g(int i) {
        if (C6958m0.f26345a >= 21) {
            return this.f17101a.getInputBuffer(i);
        }
        return this.f17102b[i];
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: h */
    public void mo4958h(Surface surface) {
        this.f17101a.setOutputSurface(surface);
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: i */
    public void mo4957i(int i, int i2, int i3, long j, int i4) {
        this.f17101a.queueInputBuffer(i, i2, i3, j, i4);
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: j */
    public void mo4956j(Bundle bundle) {
        this.f17101a.setParameters(bundle);
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: k */
    public ByteBuffer mo4955k(int i) {
        if (C6958m0.f26345a >= 21) {
            return this.f17101a.getOutputBuffer(i);
        }
        return this.f17103c[i];
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: l */
    public void mo4954l(int i, long j) {
        this.f17101a.releaseOutputBuffer(i, j);
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: m */
    public int mo4953m() {
        return this.f17101a.dequeueInputBuffer(0L);
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    public void release() {
        this.f17102b = null;
        this.f17103c = null;
        this.f17101a.release();
    }
}
