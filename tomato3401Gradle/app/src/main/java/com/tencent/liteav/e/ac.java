package com.tencent.liteav.e;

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

/* compiled from: VideoMediaCodecDecoder.java */
@TargetApi(16)
/* loaded from: classes3.dex */
public class ac implements b {

    /* renamed from: a  reason: collision with root package name */
    private MediaCodec f1037a;

    /* renamed from: b  reason: collision with root package name */
    private ByteBuffer[] f1038b;
    private ByteBuffer[] c;
    private long e = 1000;
    private AtomicBoolean d = new AtomicBoolean(false);

    @Override // com.tencent.liteav.g.b
    public void a(MediaFormat mediaFormat) {
        if (mediaFormat == null) {
            TXCLog.e("VideoMediaCodecDecoder", "create VideoDecoder error format:" + mediaFormat);
            return;
        }
        try {
            this.f1037a = MediaCodec.createDecoderByType(mediaFormat.getString("mime"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // com.tencent.liteav.g.b
    public void a(MediaFormat mediaFormat, Surface surface) {
        if (mediaFormat == null) {
            TXCLog.e("VideoMediaCodecDecoder", "configure VideoDecoder error");
            return;
        }
        TXCLog.d("VideoMediaCodecDecoder", "format: " + mediaFormat + ", surface: " + surface + ", mMediaCodec: " + this.f1037a);
        mediaFormat.setInteger("rotation-degrees", 0);
        try {
            this.f1037a.configure(mediaFormat, surface, (MediaCrypto) null, 0);
        } catch (Exception unused) {
            TXCLog.w("VideoMediaCodecDecoder", "mMediaCodec configure error ");
        }
    }

    @Override // com.tencent.liteav.g.b
    public void a() {
        TXCLog.d("VideoMediaCodecDecoder", Ad.TYPE_START);
        MediaCodec mediaCodec = this.f1037a;
        if (mediaCodec == null) {
            TXCLog.e("VideoMediaCodecDecoder", "start VideoDecoder error");
            return;
        }
        mediaCodec.start();
        this.f1038b = this.f1037a.getInputBuffers();
        this.c = this.f1037a.getOutputBuffers();
        this.d.getAndSet(true);
    }

    @Override // com.tencent.liteav.g.b
    public void b() {
        TXCLog.d("VideoMediaCodecDecoder", "stop");
        MediaCodec mediaCodec = this.f1037a;
        if (mediaCodec == null) {
            TXCLog.e("VideoMediaCodecDecoder", "stop VideoDecoder error");
            return;
        }
        try {
            try {
                mediaCodec.stop();
                this.f1037a.release();
            } catch (IllegalStateException e) {
                TXCLog.e("VideoMediaCodecDecoder", "video decoder stop exception: " + e);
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
            i = this.f1037a.dequeueInputBuffer(this.e);
        } catch (Exception e) {
            TXCLog.e("VideoMediaCodecDecoder", "video dequeueInputBuffer exception: " + e);
            i = -1;
        }
        if (i < 0) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            byteBuffer = this.f1037a.getInputBuffer(i);
        } else {
            byteBuffer = this.f1038b[i];
        }
        return new e(byteBuffer, 0, 0L, i, 0, 0);
    }

    @Override // com.tencent.liteav.g.b
    public void a(e eVar) {
        if (this.d.get()) {
            this.f1037a.queueInputBuffer(eVar.d(), 0, eVar.g(), eVar.e(), eVar.f());
        }
    }

    @Override // com.tencent.liteav.g.b
    public e d() {
        MediaCodec.BufferInfo bufferInfo;
        int dequeueOutputBuffer;
        if (!this.d.get() || (dequeueOutputBuffer = this.f1037a.dequeueOutputBuffer((bufferInfo = new MediaCodec.BufferInfo()), this.e)) == -1 || dequeueOutputBuffer == -3 || dequeueOutputBuffer == -2 || dequeueOutputBuffer < 0 || dequeueOutputBuffer < 0) {
            return null;
        }
        e eVar = new e(null, bufferInfo.size, bufferInfo.presentationTimeUs, dequeueOutputBuffer, bufferInfo.flags, 0);
        this.f1037a.releaseOutputBuffer(dequeueOutputBuffer, true);
        return eVar;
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
        eVar2.b(eVar.e());
        return eVar2;
    }

    public e b(e eVar) {
        if (!this.d.get()) {
            return null;
        }
        eVar.d(0);
        eVar.a(0L);
        eVar.c(4);
        TXCLog.d("VideoMediaCodecDecoder", "------appendEndFrame----------");
        return eVar;
    }
}
