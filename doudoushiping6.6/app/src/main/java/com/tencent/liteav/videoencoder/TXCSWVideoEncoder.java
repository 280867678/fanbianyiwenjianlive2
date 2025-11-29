package com.tencent.liteav.videoencoder;

import android.opengl.GLES20;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.liteav.beauty.p369b.C12535v;
import java.lang.ref.WeakReference;

/* loaded from: classes5.dex */
public class TXCSWVideoEncoder extends C13033c {
    private static final boolean DEBUG = false;
    private static final String TAG = "TXCSWVideoEncoder";
    private C12431g mRawFrameFilter;
    private C12431g mResizeFilter;
    private long mNativeX264Encoder = 0;
    private int mBitrate = 0;
    private long mPTS = 0;
    private int mPushIdx = 0;
    private int mRendIdx = 0;
    private int mPopIdx = 0;

    private static native void nativeClassInit();

    /* JADX INFO: Access modifiers changed from: private */
    public native int nativeEncode(long j, int i, int i2, int i3, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public native int nativeEncodeSync(long j, int i, int i2, int i3, long j2);

    private native long nativeGetRealFPS(long j);

    private native long nativeInit(WeakReference<TXCSWVideoEncoder> weakReference);

    private native void nativeRelease(long j);

    private native void nativeSetBitrate(long j, int i);

    private native void nativeSignalEOSAndFlush(long j);

    private native int nativeStart(long j, TXSVideoEncoderParam tXSVideoEncoderParam);

    private native void nativeStop(long j);

    private native long nativegetRealBitrate(long j);

    @Override // com.tencent.liteav.videoencoder.C13033c
    public void setFPS(int i) {
    }

    @Override // com.tencent.liteav.videoencoder.C13033c
    public int start(TXSVideoEncoderParam tXSVideoEncoderParam) {
        super.start(tXSVideoEncoderParam);
        int i = ((tXSVideoEncoderParam.width + 7) / 8) * 8;
        int i2 = ((tXSVideoEncoderParam.height + 1) / 2) * 2;
        if (!(i == tXSVideoEncoderParam.width && i2 == tXSVideoEncoderParam.height)) {
            TXCLog.m29913w(TAG, "Encode Resolution not supportted, transforming...");
            String str = TAG;
            TXCLog.m29913w(str, tXSVideoEncoderParam.width + "x" + tXSVideoEncoderParam.height + "-> " + i + "x" + i2);
        }
        tXSVideoEncoderParam.width = i;
        tXSVideoEncoderParam.height = i2;
        this.mOutputWidth = i;
        this.mOutputHeight = i2;
        this.mInputWidth = i;
        this.mInputHeight = i2;
        this.mNativeX264Encoder = nativeInit(new WeakReference<>(this));
        nativeSetBitrate(this.mNativeX264Encoder, this.mBitrate);
        nativeStart(this.mNativeX264Encoder, tXSVideoEncoderParam);
        return 0;
    }

    @Override // com.tencent.liteav.videoencoder.C13033c
    public void stop() {
        this.mGLContextExternal = null;
        nativeStop(this.mNativeX264Encoder);
        nativeRelease(this.mNativeX264Encoder);
        this.mNativeX264Encoder = 0L;
        C12431g gVar = this.mRawFrameFilter;
        if (gVar != null) {
            gVar.mo28353e();
            this.mRawFrameFilter = null;
        }
        C12431g gVar2 = this.mResizeFilter;
        if (gVar2 != null) {
            gVar2.mo28353e();
            this.mResizeFilter = null;
        }
        super.stop();
    }

    @Override // com.tencent.liteav.videoencoder.C13033c
    public void setBitrate(int i) {
        this.mBitrate = i;
        nativeSetBitrate(this.mNativeX264Encoder, i);
    }

    @Override // com.tencent.liteav.videoencoder.C13033c
    public long getRealFPS() {
        return nativeGetRealFPS(this.mNativeX264Encoder);
    }

    @Override // com.tencent.liteav.videoencoder.C13033c
    public long getRealBitrate() {
        return nativegetRealBitrate(this.mNativeX264Encoder);
    }

    @Override // com.tencent.liteav.videoencoder.C13033c
    public long pushVideoFrame(int i, int i2, int i3, long j) {
        return pushVideoFrameInternal(i, i2, i3, j, false);
    }

    @Override // com.tencent.liteav.videoencoder.C13033c
    public long pushVideoFrameSync(int i, int i2, int i3, long j) {
        return pushVideoFrameInternal(i, i2, i3, j, true);
    }

    @Override // com.tencent.liteav.videoencoder.C13033c
    public void signalEOSAndFlush() {
        nativeSignalEOSAndFlush(this.mNativeX264Encoder);
    }

    private static void postEventFromNative(WeakReference<TXCSWVideoEncoder> weakReference, byte[] bArr, int i, long j, long j2, long j3, long j4, long j5, long j6, int i2) {
        TXCSWVideoEncoder tXCSWVideoEncoder = weakReference.get();
        if (tXCSWVideoEncoder != null) {
            tXCSWVideoEncoder.callDelegate(bArr, i, j, j2, j3, j4, j5, j6, i2, null, null);
        }
    }

    private long pushVideoFrameInternal(final int i, int i2, int i3, long j, final boolean z) {
        if (this.mGLContextExternal == null) {
            return 0L;
        }
        if (!(this.mInputWidth == i2 && this.mInputHeight == i3)) {
            this.mInputWidth = i2;
            this.mInputHeight = i3;
            if (this.mResizeFilter == null) {
                this.mResizeFilter = new C12431g();
                this.mResizeFilter.mo29655c();
                this.mResizeFilter.mo28355a(true);
            }
            this.mResizeFilter.mo28335a(this.mOutputWidth, this.mOutputHeight);
        }
        GLES20.glViewport(0, 0, this.mOutputWidth, this.mOutputHeight);
        C12431g gVar = this.mResizeFilter;
        if (gVar != null) {
            gVar.mo29296a(i);
        }
        C12431g gVar2 = this.mResizeFilter;
        if (gVar2 != null) {
            i = gVar2.m30018l();
        }
        int[] iArr = new int[1];
        this.mPTS = j;
        if (this.mRawFrameFilter == null) {
            this.mRawFrameFilter = new C12535v(1);
            this.mRawFrameFilter.mo28355a(true);
            if (!this.mRawFrameFilter.mo29655c()) {
                this.mRawFrameFilter = null;
                return 10000004L;
            }
            this.mRawFrameFilter.mo28335a(this.mOutputWidth, this.mOutputHeight);
            this.mRawFrameFilter.m30031a(new C12431g.AbstractC12439a() { // from class: com.tencent.liteav.videoencoder.TXCSWVideoEncoder.1
                @Override // com.tencent.liteav.basic.p363e.C12431g.AbstractC12439a
                /* renamed from: a */
                public void mo27460a(int i4) {
                    if (z) {
                        TXCSWVideoEncoder tXCSWVideoEncoder = TXCSWVideoEncoder.this;
                        tXCSWVideoEncoder.nativeEncodeSync(tXCSWVideoEncoder.mNativeX264Encoder, i, TXCSWVideoEncoder.this.mOutputWidth, TXCSWVideoEncoder.this.mOutputHeight, TXCSWVideoEncoder.this.mPTS);
                        return;
                    }
                    TXCSWVideoEncoder tXCSWVideoEncoder2 = TXCSWVideoEncoder.this;
                    tXCSWVideoEncoder2.nativeEncode(tXCSWVideoEncoder2.mNativeX264Encoder, i, TXCSWVideoEncoder.this.mOutputWidth, TXCSWVideoEncoder.this.mOutputHeight, TXCSWVideoEncoder.this.mPTS);
                }
            });
        }
        if (this.mRawFrameFilter == null) {
            return 10000004L;
        }
        GLES20.glViewport(0, 0, this.mOutputWidth, this.mOutputHeight);
        this.mRawFrameFilter.mo29296a(i);
        int i4 = iArr[0];
        if (i4 == 0) {
            return 0L;
        }
        callDelegate(i4);
        return 0L;
    }

    static {
        C12462b.m29875e();
        nativeClassInit();
    }
}
