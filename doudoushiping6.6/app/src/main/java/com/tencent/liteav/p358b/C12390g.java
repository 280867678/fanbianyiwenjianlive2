package com.tencent.liteav.p358b;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.view.Surface;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p376g.AbstractC12700b;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

@TargetApi(16)
/* renamed from: com.tencent.liteav.b.g */
/* loaded from: classes5.dex */
public class C12390g implements AbstractC12700b {

    /* renamed from: a */
    private MediaCodec f42255a;

    /* renamed from: b */
    private ByteBuffer[] f42256b;

    /* renamed from: c */
    private ByteBuffer[] f42257c;

    /* renamed from: e */
    private long f42259e = 1000;

    /* renamed from: d */
    private AtomicBoolean f42258d = new AtomicBoolean(false);

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: a */
    public void mo27470a(MediaFormat mediaFormat) {
        if (mediaFormat == null) {
            TXCLog.m29916e("TXCombineVideoDecoder", "create VideoDecoder error format:" + mediaFormat);
            return;
        }
        try {
            this.f42255a = MediaCodec.createDecoderByType(mediaFormat.getString("mime"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: a */
    public void mo27469a(MediaFormat mediaFormat, Surface surface) {
        if (mediaFormat == null) {
            TXCLog.m29916e("TXCombineVideoDecoder", "configure VideoDecoder error");
            return;
        }
        TXCLog.m29917d("TXCombineVideoDecoder", "format: " + mediaFormat + ", surface: " + surface + ", mMediaCodec: " + this.f42255a);
        mediaFormat.setInteger("rotation-degrees", 0);
        this.f42255a.configure(mediaFormat, surface, (MediaCrypto) null, 0);
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: a */
    public void mo27471a() {
        TXCLog.m29917d("TXCombineVideoDecoder", C6639b.f21503L);
        MediaCodec mediaCodec = this.f42255a;
        if (mediaCodec == null) {
            TXCLog.m29916e("TXCombineVideoDecoder", "start VideoDecoder error");
            return;
        }
        mediaCodec.start();
        this.f42256b = this.f42255a.getInputBuffers();
        this.f42257c = this.f42255a.getOutputBuffers();
        this.f42258d.getAndSet(true);
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: b */
    public void mo27465b() {
        TXCLog.m29917d("TXCombineVideoDecoder", "stop");
        MediaCodec mediaCodec = this.f42255a;
        if (mediaCodec == null) {
            TXCLog.m29916e("TXCombineVideoDecoder", "stop VideoDecoder error");
            return;
        }
        try {
            try {
                mediaCodec.stop();
                this.f42255a.release();
            } catch (IllegalStateException e) {
                TXCLog.m29916e("TXCombineVideoDecoder", "video decoder stop exception: " + e);
            }
        } finally {
            this.f42258d.getAndSet(false);
        }
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: c */
    public C12586e mo27463c() {
        int i;
        ByteBuffer byteBuffer;
        if (!this.f42258d.get()) {
            return null;
        }
        try {
            i = this.f42255a.dequeueInputBuffer(this.f42259e);
        } catch (Exception e) {
            TXCLog.m29916e("TXCombineVideoDecoder", "video dequeueInputBuffer exception: " + e);
            i = -1;
        }
        if (i < 0) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            byteBuffer = this.f42255a.getInputBuffer(i);
        } else {
            byteBuffer = this.f42256b[i];
        }
        return new C12586e(byteBuffer, 0, 0L, i, 0, 0);
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: a */
    public void mo27468a(C12586e eVar) {
        if (this.f42258d.get()) {
            this.f42255a.queueInputBuffer(eVar.m29334d(), 0, eVar.m29327g(), eVar.m29331e(), eVar.m29329f());
        }
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: d */
    public C12586e mo27462d() {
        MediaCodec.BufferInfo bufferInfo;
        int dequeueOutputBuffer;
        if (!this.f42258d.get() || (dequeueOutputBuffer = this.f42255a.dequeueOutputBuffer((bufferInfo = new MediaCodec.BufferInfo()), this.f42259e)) == -1) {
            return null;
        }
        if (dequeueOutputBuffer == -3) {
            TXCLog.m29917d("TXCombineVideoDecoder", "INFO_OUTPUT_BUFFERS_CHANGED info.size :" + bufferInfo.size);
            return null;
        } else if (dequeueOutputBuffer == -2) {
            TXCLog.m29917d("TXCombineVideoDecoder", "INFO_OUTPUT_FORMAT_CHANGED info.size :" + bufferInfo.size);
            return null;
        } else if (dequeueOutputBuffer < 0 || dequeueOutputBuffer < 0) {
            return null;
        } else {
            this.f42255a.releaseOutputBuffer(dequeueOutputBuffer, true);
            return new C12586e(null, bufferInfo.size, bufferInfo.presentationTimeUs, dequeueOutputBuffer, bufferInfo.flags, 0);
        }
    }

    /* renamed from: a */
    public C12586e m30232a(C12586e eVar, C12586e eVar2) {
        if (!this.f42258d.get()) {
            return null;
        }
        eVar2.m29318k(eVar.m29313n());
        eVar2.m29320j(eVar.m29315m());
        eVar2.m29330e(eVar.m29325h());
        eVar2.m29328f(eVar.m29323i());
        eVar2.m29322i(eVar.m29317l());
        eVar2.m29324h(eVar.m29319k());
        eVar2.m29326g(eVar.m29321j());
        return eVar2;
    }
}
