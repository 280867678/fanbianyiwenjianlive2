package com.tencent.liteav.videodecoder;

import android.view.Surface;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.p365g.C12455b;
import com.tencent.liteav.basic.util.C12462b;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

/* loaded from: classes5.dex */
public class TXCVideoFfmpegDecoder implements AbstractC12985a {
    private boolean mFirstDec;
    private AbstractC12989d mListener;
    private long mNativeDecoder;
    private long mNativeNotify;
    private ByteBuffer mPps;
    private byte[] mRawData;
    private ByteBuffer mSps;
    private int mVideoHeight;
    private int mVideoWidth;

    private static native void nativeClassInit();

    private native boolean nativeDecode(byte[] bArr, long j, long j2);

    private native void nativeInit(WeakReference<TXCVideoFfmpegDecoder> weakReference, boolean z);

    private native void nativeLoadRawData(byte[] bArr, long j, int i);

    private native void nativeRelease();

    @Override // com.tencent.liteav.videodecoder.AbstractC12985a
    public int config(Surface surface) {
        return 0;
    }

    @Override // com.tencent.liteav.videodecoder.AbstractC12985a
    public boolean isHevc() {
        return false;
    }

    @Override // com.tencent.liteav.videodecoder.AbstractC12985a
    public void setNotifyListener(WeakReference<AbstractC12414a> weakReference) {
    }

    @Override // com.tencent.liteav.videodecoder.AbstractC12985a
    public void setListener(AbstractC12989d dVar) {
        this.mListener = dVar;
    }

    @Override // com.tencent.liteav.videodecoder.AbstractC12985a
    public void decode(C12455b bVar) {
        if (this.mFirstDec) {
            ByteBuffer byteBuffer = this.mSps;
            if (!(byteBuffer == null || this.mPps == null)) {
                byte[] array = byteBuffer.array();
                byte[] array2 = this.mPps.array();
                byte[] bArr = new byte[array.length + array2.length];
                System.arraycopy(array, 0, bArr, 0, array.length);
                System.arraycopy(array2, 0, bArr, array.length, array2.length);
                nativeDecode(bArr, bVar.pts - 1, bVar.dts - 1);
            }
            this.mFirstDec = false;
        }
        nativeDecode(bVar.nalData, bVar.pts, bVar.dts);
    }

    @Override // com.tencent.liteav.videodecoder.AbstractC12985a
    public int start(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, boolean z, boolean z2) {
        this.mSps = byteBuffer;
        this.mPps = byteBuffer2;
        this.mFirstDec = true;
        this.mVideoWidth = 0;
        this.mVideoHeight = 0;
        nativeInit(new WeakReference<>(this), z);
        return 0;
    }

    @Override // com.tencent.liteav.videodecoder.AbstractC12985a
    public void stop() {
        nativeRelease();
    }

    private static void postEventFromNative(WeakReference<TXCVideoFfmpegDecoder> weakReference, long j, int i, int i2, long j2, long j3) {
        AbstractC12989d dVar;
        TXCVideoFfmpegDecoder tXCVideoFfmpegDecoder = weakReference.get();
        if (tXCVideoFfmpegDecoder != null && (dVar = tXCVideoFfmpegDecoder.mListener) != null) {
            dVar.mo27591a(j, i, i2, j2, j3);
            if (tXCVideoFfmpegDecoder.mVideoWidth != i || tXCVideoFfmpegDecoder.mVideoHeight != i2) {
                tXCVideoFfmpegDecoder.mVideoWidth = i;
                tXCVideoFfmpegDecoder.mVideoHeight = i2;
                dVar.mo27592a(tXCVideoFfmpegDecoder.mVideoWidth, tXCVideoFfmpegDecoder.mVideoHeight);
            }
        }
    }

    public void loadNativeData(byte[] bArr, long j, int i) {
        nativeLoadRawData(bArr, j, i);
    }

    static {
        C12462b.m29875e();
        nativeClassInit();
    }
}
