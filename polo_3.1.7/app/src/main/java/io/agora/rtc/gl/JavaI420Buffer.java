package io.agora.rtc.gl;

import io.agora.rtc.gl.VideoFrame;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class JavaI420Buffer implements VideoFrame.I420Buffer {
    public final ByteBuffer dataU;
    public final ByteBuffer dataV;
    public final ByteBuffer dataY;
    public final int height;
    public final Runnable releaseCallback;
    public final int strideU;
    public final int strideV;
    public final int strideY;
    public final int width;
    public final Object refCountLock = new Object();
    public int refCount = 1;

    public JavaI420Buffer(int i2, int i3, ByteBuffer byteBuffer, int i4, ByteBuffer byteBuffer2, int i5, ByteBuffer byteBuffer3, int i6, Runnable runnable) {
        this.width = i2;
        this.height = i3;
        this.dataY = byteBuffer;
        this.dataU = byteBuffer2;
        this.dataV = byteBuffer3;
        this.strideY = i4;
        this.strideU = i5;
        this.strideV = i6;
        this.releaseCallback = runnable;
    }

    public static JavaI420Buffer allocate(int i2, int i3) {
        int i4 = (i3 + 1) / 2;
        int i5 = (i2 + 1) / 2;
        int i6 = i2 * i3;
        int i7 = i6 + 0;
        int i8 = i5 * i4;
        int i9 = i7 + i8;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i6 + (i5 * 2 * i4));
        allocateDirect.position(0);
        allocateDirect.limit(i7);
        ByteBuffer slice = allocateDirect.slice();
        allocateDirect.position(i7);
        allocateDirect.limit(i9);
        ByteBuffer slice2 = allocateDirect.slice();
        allocateDirect.position(i9);
        allocateDirect.limit(i9 + i8);
        return new JavaI420Buffer(i2, i3, slice, i2, slice2, i5, allocateDirect.slice(), i5, null);
    }

    public static JavaI420Buffer createYUV(byte[] bArr, int i2, int i3) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JavaI420Buffer allocate = allocate(i2, i3);
        ByteBuffer dataY = allocate.getDataY();
        ByteBuffer dataU = allocate.getDataU();
        ByteBuffer dataV = allocate.getDataV();
        int i4 = (i3 + 1) / 2;
        int strideY = i3 * allocate.getStrideY();
        int strideU = allocate.getStrideU() * i4;
        dataY.put(bArr, 0, strideY);
        dataU.put(bArr, strideY, strideU);
        dataV.put(bArr, strideY + strideU, i4 * allocate.getStrideV());
        return allocate;
    }

    public static JavaI420Buffer wrap(int i2, int i3, ByteBuffer byteBuffer, int i4, ByteBuffer byteBuffer2, int i5, ByteBuffer byteBuffer3, int i6, Runnable runnable) {
        if (byteBuffer == null || byteBuffer2 == null || byteBuffer3 == null) {
            throw new IllegalArgumentException("Data buffers cannot be null.");
        } else if (!byteBuffer.isDirect() || !byteBuffer2.isDirect() || !byteBuffer3.isDirect()) {
            throw new IllegalArgumentException("Data buffers must be direct byte buffers.");
        } else {
            ByteBuffer slice = byteBuffer.slice();
            ByteBuffer slice2 = byteBuffer2.slice();
            ByteBuffer slice3 = byteBuffer3.slice();
            int i7 = (i3 + 1) / 2;
            int i8 = i4 * i3;
            int i9 = i5 * i7;
            int i10 = i7 * i6;
            if (slice.capacity() < i8) {
                throw new IllegalArgumentException("Y-buffer must be at least " + i8 + " bytes.");
            } else if (slice2.capacity() < i9) {
                throw new IllegalArgumentException("U-buffer must be at least " + i9 + " bytes.");
            } else if (slice3.capacity() >= i10) {
                return new JavaI420Buffer(i2, i3, slice, i4, slice2, i5, slice3, i6, runnable);
            } else {
                throw new IllegalArgumentException("V-buffer must be at least " + i10 + " bytes.");
            }
        }
    }

    @Override // io.agora.rtc.gl.VideoFrame.Buffer
    public VideoFrame.Buffer cropAndScale(int i2, int i3, int i4, int i5, int i6, int i7) {
        return VideoFrame.cropAndScaleI420(this, i2, i3, i4, i5, i6, i7);
    }

    @Override // io.agora.rtc.gl.VideoFrame.I420Buffer
    public ByteBuffer getDataU() {
        return this.dataU.slice();
    }

    @Override // io.agora.rtc.gl.VideoFrame.I420Buffer
    public ByteBuffer getDataV() {
        return this.dataV.slice();
    }

    @Override // io.agora.rtc.gl.VideoFrame.I420Buffer
    public ByteBuffer getDataY() {
        return this.dataY.slice();
    }

    @Override // io.agora.rtc.gl.VideoFrame.Buffer
    public int getHeight() {
        return this.height;
    }

    @Override // io.agora.rtc.gl.VideoFrame.I420Buffer
    public int getStrideU() {
        return this.strideU;
    }

    @Override // io.agora.rtc.gl.VideoFrame.I420Buffer
    public int getStrideV() {
        return this.strideV;
    }

    @Override // io.agora.rtc.gl.VideoFrame.I420Buffer
    public int getStrideY() {
        return this.strideY;
    }

    @Override // io.agora.rtc.gl.VideoFrame.Buffer
    public int getWidth() {
        return this.width;
    }

    @Override // io.agora.rtc.gl.VideoFrame.Buffer
    public void release() {
        synchronized (this.refCountLock) {
            int i2 = this.refCount - 1;
            this.refCount = i2;
            if (i2 == 0 && this.releaseCallback != null) {
                this.releaseCallback.run();
            }
        }
    }

    @Override // io.agora.rtc.gl.VideoFrame.Buffer
    public void retain() {
        synchronized (this.refCountLock) {
            this.refCount++;
        }
    }

    @Override // io.agora.rtc.gl.VideoFrame.Buffer
    public VideoFrame.I420Buffer toI420() {
        retain();
        return this;
    }
}
