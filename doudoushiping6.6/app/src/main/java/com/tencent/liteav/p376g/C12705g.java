package com.tencent.liteav.p376g;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.view.Surface;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p373d.C12586e;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

@TargetApi(19)
/* renamed from: com.tencent.liteav.g.g */
/* loaded from: classes5.dex */
public class C12705g implements AbstractC12700b {

    /* renamed from: a */
    private MediaCodec f44070a;

    /* renamed from: b */
    private ByteBuffer[] f44071b;

    /* renamed from: c */
    private ByteBuffer[] f44072c;

    /* renamed from: e */
    private long f44074e = 1000;

    /* renamed from: d */
    private AtomicBoolean f44073d = new AtomicBoolean(false);

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: a */
    public void mo27470a(MediaFormat mediaFormat) {
        if (mediaFormat == null) {
            TXCLog.m29916e("TXHWAudioDecoder", "create AudioDecoder error format:" + mediaFormat);
            return;
        }
        try {
            this.f44070a = MediaCodec.createDecoderByType(mediaFormat.getString("mime"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: a */
    public void mo27469a(MediaFormat mediaFormat, Surface surface) {
        if (mediaFormat == null) {
            TXCLog.m29916e("TXHWAudioDecoder", "configure AudioDecoder error");
        } else {
            this.f44070a.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
        }
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: a */
    public void mo27471a() {
        MediaCodec mediaCodec = this.f44070a;
        if (mediaCodec == null) {
            TXCLog.m29916e("TXHWAudioDecoder", "start AudioDecoder error");
            return;
        }
        mediaCodec.start();
        this.f44072c = this.f44070a.getInputBuffers();
        this.f44071b = this.f44070a.getOutputBuffers();
        this.f44073d.getAndSet(true);
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: b */
    public void mo27465b() {
        MediaCodec mediaCodec = this.f44070a;
        if (mediaCodec == null) {
            TXCLog.m29916e("TXHWAudioDecoder", "stop AudioDecoder error");
            return;
        }
        try {
            try {
                mediaCodec.stop();
                this.f44070a.release();
            } catch (IllegalStateException e) {
                TXCLog.m29916e("TXHWAudioDecoder", "audio decoder stop exception: " + e);
            }
        } finally {
            this.f44073d.getAndSet(false);
        }
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: c */
    public C12586e mo27463c() {
        int i;
        ByteBuffer byteBuffer;
        if (!this.f44073d.get()) {
            return null;
        }
        try {
            i = this.f44070a.dequeueInputBuffer(this.f44074e);
        } catch (Exception e) {
            TXCLog.m29916e("TXHWAudioDecoder", "audio dequeueInputBuffer exception: " + e);
            i = -1;
        }
        if (i < 0) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            byteBuffer = this.f44070a.getInputBuffer(i);
        } else {
            byteBuffer = this.f44072c[i];
        }
        return new C12586e(byteBuffer, 0, 0L, i, 0, 0);
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: a */
    public void mo27468a(C12586e eVar) {
        if (this.f44073d.get()) {
            this.f44070a.queueInputBuffer(eVar.m29334d(), 0, eVar.m29327g(), eVar.m29331e(), eVar.m29329f());
        }
    }

    @Override // com.tencent.liteav.p376g.AbstractC12700b
    /* renamed from: d */
    public C12586e mo27462d() {
        C12586e eVar = null;
        if (!this.f44073d.get()) {
            return null;
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int dequeueOutputBuffer = this.f44070a.dequeueOutputBuffer(bufferInfo, this.f44074e);
        if (!(dequeueOutputBuffer == -1 || dequeueOutputBuffer == -3 || dequeueOutputBuffer == -2 || dequeueOutputBuffer < 0 || dequeueOutputBuffer < 0)) {
            eVar = new C12586e();
            eVar.m29346a(1);
            eVar.m29345a(bufferInfo.presentationTimeUs);
            eVar.m29336c(bufferInfo.flags);
            eVar.m29333d(bufferInfo.size);
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
            if (Build.VERSION.SDK_INT >= 21) {
                allocateDirect.put(this.f44070a.getOutputBuffer(dequeueOutputBuffer));
            } else {
                ByteBuffer byteBuffer = this.f44070a.getOutputBuffers()[dequeueOutputBuffer];
                byteBuffer.rewind();
                byteBuffer.limit(bufferInfo.size);
                allocateDirect.put(byteBuffer);
            }
            allocateDirect.position(0);
            if (eVar.m29327g() >= 0) {
                allocateDirect.limit(eVar.m29327g());
            }
            eVar.m29343a(allocateDirect);
            this.f44070a.releaseOutputBuffer(dequeueOutputBuffer, false);
        }
        return eVar;
    }
}
