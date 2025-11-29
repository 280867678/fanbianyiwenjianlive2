package io.agora.rtc.mediaio;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.GLException;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class VideoFrameConsumerImpl implements IVideoFrameConsumer {
    public long mCaptureHandle;

    public VideoFrameConsumerImpl(long j) {
        this.mCaptureHandle = j;
    }

    @Override // io.agora.rtc.mediaio.IVideoFrameConsumer
    public void consumeByteArrayFrame(byte[] bArr, int i2, int i3, int i4, int i5, long j) {
        provideByteArrayFrame(this.mCaptureHandle, bArr, i2, i3, i4, i5, j);
    }

    @Override // io.agora.rtc.mediaio.IVideoFrameConsumer
    public void consumeByteBufferFrame(ByteBuffer byteBuffer, int i2, int i3, int i4, int i5, long j) {
        provideByteBufferFrame(this.mCaptureHandle, byteBuffer, i2, i3, i4, i5, j);
    }

    @Override // io.agora.rtc.mediaio.IVideoFrameConsumer
    public void consumeTextureFrame(int i2, int i3, int i4, int i5, int i6, long j, float[] fArr) {
        EGLContext eglGetCurrentContext = EGL14.eglGetCurrentContext();
        int eglGetError = EGL14.eglGetError();
        if (eglGetError == 12288) {
            provideTextureFrame(this.mCaptureHandle, eglGetCurrentContext, i2, i3, i4, i5, i6, j, fArr);
            return;
        }
        throw new GLException(eglGetError, "eglError: " + eglGetError);
    }

    public native void provideByteArrayFrame(long j, byte[] bArr, int i2, int i3, int i4, int i5, long j2);

    public native void provideByteBufferFrame(long j, ByteBuffer byteBuffer, int i2, int i3, int i4, int i5, long j2);

    public native void provideTextureFrame(long j, Object obj, int i2, int i3, int i4, int i5, int i6, long j2, float[] fArr);
}
