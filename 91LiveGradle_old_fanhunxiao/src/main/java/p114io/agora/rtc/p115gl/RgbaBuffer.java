package p114io.agora.rtc.p115gl;

import java.nio.ByteBuffer;
import p114io.agora.rtc.p115gl.VideoFrame;

/* renamed from: io.agora.rtc.gl.RgbaBuffer */
public class RgbaBuffer implements VideoFrame.Buffer {
    private final ByteBuffer mBuffer;
    private int mHeight;
    private int mWidth;
    private int refCount;
    private final Object refCountLock = new Object();
    private final Runnable releaseCallback;

    @Override // p114io.agora.rtc.p115gl.VideoFrame.Buffer
    public VideoFrame.Buffer cropAndScale(int i, int i2, int i3, int i4, int i5, int i6) {
        return null;
    }

    @Override // p114io.agora.rtc.p115gl.VideoFrame.Buffer
    public VideoFrame.I420Buffer toI420() {
        return null;
    }

    public RgbaBuffer(ByteBuffer byteBuffer, int i, int i2, Runnable runnable) {
        this.mBuffer = byteBuffer;
        this.mWidth = i;
        this.mHeight = i2;
        this.releaseCallback = runnable;
    }

    public ByteBuffer getBuffer() {
        return this.mBuffer;
    }

    @Override // p114io.agora.rtc.p115gl.VideoFrame.Buffer
    public int getWidth() {
        return this.mWidth;
    }

    @Override // p114io.agora.rtc.p115gl.VideoFrame.Buffer
    public int getHeight() {
        return this.mHeight;
    }

    @Override // p114io.agora.rtc.p115gl.VideoFrame.Buffer
    public void retain() {
        synchronized (this.refCountLock) {
            this.refCount++;
        }
    }

    @Override // p114io.agora.rtc.p115gl.VideoFrame.Buffer
    public void release() {
        synchronized (this.refCountLock) {
            int i = this.refCount - 1;
            this.refCount = i;
            if (i == 0 && this.releaseCallback != null) {
                this.releaseCallback.run();
            }
        }
    }
}
