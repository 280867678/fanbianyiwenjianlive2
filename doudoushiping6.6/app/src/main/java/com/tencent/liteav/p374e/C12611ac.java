package com.tencent.liteav.p374e;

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
/* renamed from: com.tencent.liteav.e.ac */
/* loaded from: classes5.dex */
public class C12611ac implements AbstractC12700b {

    /* renamed from: a */
    private MediaCodec f43544a;

    /* renamed from: b */
    private ByteBuffer[] f43545b;

    /* renamed from: c */
    private ByteBuffer[] f43546c;

    /* renamed from: e */
    private long f43548e = 1000;

    /* renamed from: d */
    private AtomicBoolean f43547d = new AtomicBoolean(false);

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: a */
    public void mo27470a(MediaFormat mediaFormat) {
        if (mediaFormat == null) {
            TXCLog.m29916e("VideoMediaCodecDecoder", "create VideoDecoder error format:" + mediaFormat);
            return;
        }
        try {
            this.f43544a = MediaCodec.createDecoderByType(mediaFormat.getString("mime"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: a */
    public void mo27469a(MediaFormat mediaFormat, Surface surface) {
        if (mediaFormat == null) {
            TXCLog.m29916e("VideoMediaCodecDecoder", "configure VideoDecoder error");
            return;
        }
        TXCLog.m29917d("VideoMediaCodecDecoder", "format: " + mediaFormat + ", surface: " + surface + ", mMediaCodec: " + this.f43544a);
        mediaFormat.setInteger("rotation-degrees", 0);
        try {
            this.f43544a.configure(mediaFormat, surface, (MediaCrypto) null, 0);
        } catch (Exception unused) {
            TXCLog.m29913w("VideoMediaCodecDecoder", "mMediaCodec configure error ");
        }
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: a */
    public void mo27471a() {
        TXCLog.m29917d("VideoMediaCodecDecoder", C6639b.f21503L);
        MediaCodec mediaCodec = this.f43544a;
        if (mediaCodec == null) {
            TXCLog.m29916e("VideoMediaCodecDecoder", "start VideoDecoder error");
            return;
        }
        mediaCodec.start();
        this.f43545b = this.f43544a.getInputBuffers();
        this.f43546c = this.f43544a.getOutputBuffers();
        this.f43547d.getAndSet(true);
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: b */
    public void mo27465b() {
        TXCLog.m29917d("VideoMediaCodecDecoder", "stop");
        MediaCodec mediaCodec = this.f43544a;
        if (mediaCodec == null) {
            TXCLog.m29916e("VideoMediaCodecDecoder", "stop VideoDecoder error");
            return;
        }
        try {
            try {
                mediaCodec.stop();
                this.f43544a.release();
            } catch (IllegalStateException e) {
                TXCLog.m29916e("VideoMediaCodecDecoder", "video decoder stop exception: " + e);
            }
        } finally {
            this.f43547d.getAndSet(false);
        }
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: c */
    public C12586e mo27463c() {
        int i;
        ByteBuffer byteBuffer;
        if (!this.f43547d.get()) {
            return null;
        }
        try {
            i = this.f43544a.dequeueInputBuffer(this.f43548e);
        } catch (Exception e) {
            TXCLog.m29916e("VideoMediaCodecDecoder", "video dequeueInputBuffer exception: " + e);
            i = -1;
        }
        if (i < 0) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            byteBuffer = this.f43544a.getInputBuffer(i);
        } else {
            byteBuffer = this.f43545b[i];
        }
        return new C12586e(byteBuffer, 0, 0L, i, 0, 0);
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: a */
    public void mo27468a(C12586e eVar) {
        if (this.f43547d.get()) {
            this.f43544a.queueInputBuffer(eVar.m29334d(), 0, eVar.m29327g(), eVar.m29331e(), eVar.m29329f());
        }
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: d */
    public C12586e mo27462d() {
        MediaCodec.BufferInfo bufferInfo;
        int dequeueOutputBuffer;
        if (!this.f43547d.get() || (dequeueOutputBuffer = this.f43544a.dequeueOutputBuffer((bufferInfo = new MediaCodec.BufferInfo()), this.f43548e)) == -1 || dequeueOutputBuffer == -3 || dequeueOutputBuffer == -2 || dequeueOutputBuffer < 0 || dequeueOutputBuffer < 0) {
            return null;
        }
        C12586e eVar = new C12586e(null, bufferInfo.size, bufferInfo.presentationTimeUs, dequeueOutputBuffer, bufferInfo.flags, 0);
        this.f43544a.releaseOutputBuffer(dequeueOutputBuffer, true);
        return eVar;
    }

    /* renamed from: a */
    public C12586e m29212a(C12586e eVar, C12586e eVar2) {
        if (!this.f43547d.get()) {
            return null;
        }
        eVar2.m29318k(eVar.m29313n());
        eVar2.m29320j(eVar.m29315m());
        eVar2.m29330e(eVar.m29325h());
        eVar2.m29328f(eVar.m29323i());
        eVar2.m29322i(eVar.m29317l());
        eVar2.m29324h(eVar.m29319k());
        eVar2.m29326g(eVar.m29321j());
        eVar2.m29338b(eVar.m29331e());
        return eVar2;
    }

    /* renamed from: b */
    public C12586e m29211b(C12586e eVar) {
        if (!this.f43547d.get()) {
            return null;
        }
        eVar.m29333d(0);
        eVar.m29345a(0L);
        eVar.m29336c(4);
        TXCLog.m29917d("VideoMediaCodecDecoder", "------appendEndFrame----------");
        return eVar;
    }
}
