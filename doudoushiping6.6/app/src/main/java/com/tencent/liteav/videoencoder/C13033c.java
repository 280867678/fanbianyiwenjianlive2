package com.tencent.liteav.videoencoder;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.alipay.sdk.app.OpenAuthTask;
import com.tencent.liteav.basic.module.C12460a;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.basic.p365g.C12455b;
import java.nio.ByteBuffer;

/* renamed from: com.tencent.liteav.videoencoder.c */
/* loaded from: classes5.dex */
public class C13033c extends C12460a {
    protected C12431g mEncodeFilter;
    protected boolean mInit;
    protected C12431g mInputFilter;
    protected AbstractC13034d mListener = null;
    protected int mInputWidth = 0;
    protected int mInputHeight = 0;
    protected int mOutputWidth = 0;
    protected int mOutputHeight = 0;
    protected int mInputTextureID = -1;
    protected Object mGLContextExternal = null;
    private long mVideoGOPEncode = 0;
    private boolean mEncodeFirstGOP = false;

    public long getRealBitrate() {
        return 0L;
    }

    public long getRealFPS() {
        return 0L;
    }

    public long pushVideoFrame(int i, int i2, int i3, long j) {
        return 10000002L;
    }

    public long pushVideoFrameSync(int i, int i2, int i3, long j) {
        return 10000002L;
    }

    public void setBitrate(int i) {
    }

    public void setFPS(int i) {
    }

    public void signalEOSAndFlush() {
    }

    public void stop() {
    }

    public int start(TXSVideoEncoderParam tXSVideoEncoderParam) {
        if (tXSVideoEncoderParam != null) {
            this.mOutputWidth = tXSVideoEncoderParam.width;
            this.mOutputHeight = tXSVideoEncoderParam.height;
            this.mInputWidth = tXSVideoEncoderParam.width;
            this.mInputHeight = tXSVideoEncoderParam.height;
            this.mGLContextExternal = tXSVideoEncoderParam.glContext;
        }
        this.mVideoGOPEncode = 0L;
        this.mEncodeFirstGOP = false;
        return 10000002;
    }

    public void setListener(AbstractC13034d dVar) {
        this.mListener = dVar;
    }

    public int getVideoWidth() {
        return this.mOutputWidth;
    }

    public int getVideoHeight() {
        return this.mOutputHeight;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void callDelegate(int i) {
        callDelegate(null, 0, 0L, 0L, 0L, 0L, 0L, 0L, i, null, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void callDelegate(byte[] bArr, int i, long j, long j2, long j3, long j4, long j5, long j6, int i2, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        MediaCodec.BufferInfo bufferInfo2 = null;
        ByteBuffer asReadOnlyBuffer = byteBuffer == null ? null : byteBuffer.asReadOnlyBuffer();
        if (bufferInfo != null) {
            bufferInfo2 = new MediaCodec.BufferInfo();
        }
        if (bufferInfo2 != null) {
            bufferInfo2.set(bufferInfo.offset, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
        }
        AbstractC13034d dVar = this.mListener;
        if (dVar != null) {
            C12455b bVar = new C12455b();
            bVar.nalData = bArr;
            bVar.nalType = i;
            bVar.gopIndex = j;
            bVar.gopFrameIndex = j2;
            bVar.frameIndex = j3;
            bVar.refFremeIndex = j4;
            bVar.pts = j5;
            bVar.dts = j6;
            bVar.buffer = asReadOnlyBuffer;
            if (bufferInfo2 != null) {
                bVar.info = bufferInfo2;
            }
            dVar.onEncodeNAL(bVar, i2);
            setStatusValue(4002, Long.valueOf(getRealBitrate()));
            setStatusValue(OpenAuthTask.f5401c, Double.valueOf(getRealFPS()));
            if (i == 0) {
                long j7 = this.mVideoGOPEncode;
                if (j7 != 0) {
                    this.mEncodeFirstGOP = true;
                    setStatusValue(4003, Long.valueOf(j7));
                }
                this.mVideoGOPEncode = 1L;
                return;
            }
            this.mVideoGOPEncode++;
            if (!this.mEncodeFirstGOP) {
                setStatusValue(4003, Long.valueOf(this.mVideoGOPEncode));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void callDelegate(MediaFormat mediaFormat) {
        AbstractC13034d dVar = this.mListener;
        if (dVar != null) {
            dVar.onEncodeFormat(mediaFormat);
        }
    }
}
