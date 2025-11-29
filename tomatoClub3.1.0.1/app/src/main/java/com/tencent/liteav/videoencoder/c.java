package com.tencent.liteav.videoencoder;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.tencent.liteav.basic.e.g;
import com.tencent.liteav.basic.g.b;
import com.tencent.liteav.basic.module.a;
import java.nio.ByteBuffer;

/* compiled from: TXIVideoEncoder.java */
/* loaded from: classes2.dex */
public class c extends a {
    protected g mEncodeFilter;
    protected boolean mInit;
    protected g mInputFilter;
    protected d mListener = null;
    protected int mInputWidth = 0;
    protected int mInputHeight = 0;
    protected int mOutputWidth = 0;
    protected int mOutputHeight = 0;
    protected int mInputTextureID = -1;
    protected Object mGLContextExternal = null;
    private long mVideoGOPEncode = 0;
    private boolean mEncodeFirstGOP = false;

    /* JADX INFO: Access modifiers changed from: protected */
    public void callDelegate(int i) {
        callDelegate(null, 0, 0L, 0L, 0L, 0L, 0L, 0L, i, null, null);
    }

    public long getRealBitrate() {
        return 0L;
    }

    public long getRealFPS() {
        return 0L;
    }

    public int getVideoHeight() {
        return this.mOutputHeight;
    }

    public int getVideoWidth() {
        return this.mOutputWidth;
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

    public void setListener(d dVar) {
        this.mListener = dVar;
    }

    public void signalEOSAndFlush() {
    }

    public int start(TXSVideoEncoderParam tXSVideoEncoderParam) {
        if (tXSVideoEncoderParam != null) {
            int i = tXSVideoEncoderParam.width;
            this.mOutputWidth = i;
            int i2 = tXSVideoEncoderParam.height;
            this.mOutputHeight = i2;
            this.mInputWidth = i;
            this.mInputHeight = i2;
            this.mGLContextExternal = tXSVideoEncoderParam.glContext;
        }
        this.mVideoGOPEncode = 0L;
        this.mEncodeFirstGOP = false;
        return 10000002;
    }

    public void stop() {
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
        d dVar = this.mListener;
        if (dVar != null) {
            b bVar = new b();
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
            setStatusValue(4001, Double.valueOf(getRealFPS()));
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
        d dVar = this.mListener;
        if (dVar != null) {
            dVar.onEncodeFormat(mediaFormat);
        }
    }
}
