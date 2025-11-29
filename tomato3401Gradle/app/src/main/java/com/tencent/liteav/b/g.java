package com.tencent.liteav.b;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.view.Surface;
import com.one.tomato.entity.Ad;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.d.e;
import com.tencent.liteav.g.b;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: TXCombineVideoDecoder.java */
@TargetApi(16)
/* loaded from: classes3.dex */
public class g implements b {

    /* renamed from: a  reason: collision with root package name */
    private MediaCodec f767a;

    /* renamed from: b  reason: collision with root package name */
    private ByteBuffer[] f768b;
    private ByteBuffer[] c;
    private long e = 1000;
    private AtomicBoolean d = new AtomicBoolean(false);

    @Override // com.tencent.liteav.g.b
    public void a(MediaFormat mediaFormat) {
        if (mediaFormat == null) {
            TXCLog.e("TXCombineVideoDecoder", "create VideoDecoder error format:" + mediaFormat);
            return;
        }
        try {
            this.f767a = MediaCodec.createDecoderByType(mediaFormat.getString("mime"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // com.tencent.liteav.g.b
    public void a(MediaFormat mediaFormat, Surface surface) {
        if (mediaFormat == null) {
            TXCLog.e("TXCombineVideoDecoder", "configure VideoDecoder error");
            return;
        }
        TXCLog.d("TXCombineVideoDecoder", "format: " + mediaFormat + ", surface: " + surface + ", mMediaCodec: " + this.f767a);
        mediaFormat.setInteger("rotation-degrees", 0);
        this.f767a.configure(mediaFormat, surface, (MediaCrypto) null, 0);
    }

    @Override // com.tencent.liteav.g.b
    public void a() {
        TXCLog.d("TXCombineVideoDecoder", Ad.TYPE_START);
        MediaCodec mediaCodec = this.f767a;
        if (mediaCodec == null) {
            TXCLog.e("TXCombineVideoDecoder", "start VideoDecoder error");
            return;
        }
        mediaCodec.start();
        this.f768b = this.f767a.getInputBuffers();
        this.c = this.f767a.getOutputBuffers();
        this.d.getAndSet(true);
    }

    @Override // com.tencent.liteav.g.b
    public void b() {
        TXCLog.d("TXCombineVideoDecoder", "stop");
        MediaCodec mediaCodec = this.f767a;
        if (mediaCodec == null) {
            TXCLog.e("TXCombineVideoDecoder", "stop VideoDecoder error");
            return;
        }
        try {
            try {
                mediaCodec.stop();
                this.f767a.release();
            } catch (IllegalStateException e) {
                TXCLog.e("TXCombineVideoDecoder", "video decoder stop exception: " + e);
            }
        } finally {
            this.d.getAndSet(false);
        }
    }

    @Override // com.tencent.liteav.g.b
    public e c() {
        int i;
        ByteBuffer byteBuffer;
        if (!this.d.get()) {
            return null;
        }
        try {
            i = this.f767a.dequeueInputBuffer(this.e);
        } catch (Exception e) {
            TXCLog.e("TXCombineVideoDecoder", "video dequeueInputBuffer exception: " + e);
            i = -1;
        }
        if (i < 0) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            byteBuffer = this.f767a.getInputBuffer(i);
        } else {
            byteBuffer = this.f768b[i];
        }
        return new e(byteBuffer, 0, 0L, i, 0, 0);
    }

    @Override // com.tencent.liteav.g.b
    public void a(e eVar) {
        if (this.d.get()) {
            this.f767a.queueInputBuffer(eVar.d(), 0, eVar.g(), eVar.e(), eVar.f());
        }
    }

    @Override // com.tencent.liteav.g.b
    public e d() {
        MediaCodec.BufferInfo bufferInfo;
        int dequeueOutputBuffer;
        if (!this.d.get() || (dequeueOutputBuffer = this.f767a.dequeueOutputBuffer((bufferInfo = new MediaCodec.BufferInfo()), this.e)) == -1) {
            return null;
        }
        if (dequeueOutputBuffer == -3) {
            TXCLog.d("TXCombineVideoDecoder", "INFO_OUTPUT_BUFFERS_CHANGED info.size :" + bufferInfo.size);
            return null;
        } else if (dequeueOutputBuffer == -2) {
            TXCLog.d("TXCombineVideoDecoder", "INFO_OUTPUT_FORMAT_CHANGED info.size :" + bufferInfo.size);
            return null;
        } else if (dequeueOutputBuffer < 0 || dequeueOutputBuffer < 0) {
            return null;
        } else {
            this.f767a.releaseOutputBuffer(dequeueOutputBuffer, true);
            return new e(null, bufferInfo.size, bufferInfo.presentationTimeUs, dequeueOutputBuffer, bufferInfo.flags, 0);
        }
    }

    public e a(e eVar, e eVar2) {
        if (!this.d.get()) {
            return null;
        }
        eVar2.k(eVar.n());
        eVar2.j(eVar.m());
        eVar2.e(eVar.h());
        eVar2.f(eVar.i());
        eVar2.i(eVar.l());
        eVar2.h(eVar.k());
        eVar2.g(eVar.j());
        return eVar2;
    }
}
