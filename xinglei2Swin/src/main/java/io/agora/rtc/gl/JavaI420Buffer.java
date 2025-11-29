package io.agora.rtc.gl;

import io.agora.rtc.gl.VideoFrame.Buffer;
import io.agora.rtc.gl.VideoFrame.I420Buffer;
import java.nio.ByteBuffer;

public class JavaI420Buffer implements I420Buffer {
    private final ByteBuffer dataU;
    private final ByteBuffer dataV;
    private final ByteBuffer dataY;
    private final int height;
    private int refCount;
    private final Object refCountLock = new Object();
    private final Runnable releaseCallback;
    private final int strideU;
    private final int strideV;
    private final int strideY;
    private final int width;

    private JavaI420Buffer(int i, int i2, ByteBuffer byteBuffer, int i3, ByteBuffer byteBuffer2, int i4, ByteBuffer byteBuffer3, int i5, Runnable runnable) {
        this.width = i;
        this.height = i2;
        this.dataY = byteBuffer;
        this.dataU = byteBuffer2;
        this.dataV = byteBuffer3;
        this.strideY = i3;
        this.strideU = i4;
        this.strideV = i5;
        this.releaseCallback = runnable;
        this.refCount = 1;
    }

    public static JavaI420Buffer wrap(int i, int i2, ByteBuffer byteBuffer, int i3, ByteBuffer byteBuffer2, int i4, ByteBuffer byteBuffer3, int i5, Runnable runnable) {
        if (byteBuffer == null || byteBuffer2 == null || byteBuffer3 == null) {
            throw new IllegalArgumentException("Data buffers cannot be null.");
        } else if (byteBuffer.isDirect() && byteBuffer2.isDirect() && byteBuffer3.isDirect()) {
            ByteBuffer slice = byteBuffer.slice();
            ByteBuffer slice2 = byteBuffer2.slice();
            ByteBuffer slice3 = byteBuffer3.slice();
            int i6 = (i2 + 1) / 2;
            int i7 = i3 * i2;
            int i8 = i4 * i6;
            i6 *= i5;
            String str = " bytes.";
            StringBuilder stringBuilder;
            if (slice.capacity() < i7) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("Y-buffer must be at least ");
                stringBuilder.append(i7);
                stringBuilder.append(str);
                throw new IllegalArgumentException(stringBuilder.toString());
            } else if (slice2.capacity() < i8) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("U-buffer must be at least ");
                stringBuilder2.append(i8);
                stringBuilder2.append(str);
                throw new IllegalArgumentException(stringBuilder2.toString());
            } else if (slice3.capacity() >= i6) {
                return new JavaI420Buffer(i, i2, slice, i3, slice2, i4, slice3, i5, runnable);
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append("V-buffer must be at least ");
                stringBuilder.append(i6);
                stringBuilder.append(str);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        } else {
            throw new IllegalArgumentException("Data buffers must be direct byte buffers.");
        }
    }

    public static JavaI420Buffer createYUV(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            if (bArr.length != 0) {
                i = allocate(i, i2);
                ByteBuffer dataY = i.getDataY();
                ByteBuffer dataU = i.getDataU();
                ByteBuffer dataV = i.getDataV();
                int i3 = (i2 + 1) / 2;
                i2 *= i.getStrideY();
                int strideU = i.getStrideU() * i3;
                i3 *= i.getStrideV();
                dataY.put(bArr, 0, i2);
                dataU.put(bArr, i2, strideU);
                dataV.put(bArr, i2 + strideU, i3);
                return i;
            }
        }
        return null;
    }

    public static JavaI420Buffer allocate(int i, int i2) {
        int i3 = (i2 + 1) / 2;
        int i4 = (i + 1) / 2;
        int i5 = i * i2;
        int i6 = i5 + 0;
        int i7 = i4 * i3;
        int i8 = i6 + i7;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i5 + ((i4 * 2) * i3));
        allocateDirect.position(0);
        allocateDirect.limit(i6);
        ByteBuffer slice = allocateDirect.slice();
        allocateDirect.position(i6);
        allocateDirect.limit(i8);
        ByteBuffer slice2 = allocateDirect.slice();
        allocateDirect.position(i8);
        allocateDirect.limit(i8 + i7);
        return new JavaI420Buffer(i, i2, slice, i, slice2, i4, allocateDirect.slice(), i4, null);
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public ByteBuffer getDataY() {
        return this.dataY.slice();
    }

    public ByteBuffer getDataU() {
        return this.dataU.slice();
    }

    public ByteBuffer getDataV() {
        return this.dataV.slice();
    }

    public int getStrideY() {
        return this.strideY;
    }

    public int getStrideU() {
        return this.strideU;
    }

    public int getStrideV() {
        return this.strideV;
    }

    public I420Buffer toI420() {
        retain();
        return this;
    }

    public void retain() {
        synchronized (this.refCountLock) {
            this.refCount++;
        }
    }

    public void release() {
        synchronized (this.refCountLock) {
            int i = this.refCount - 1;
            this.refCount = i;
            if (i == 0 && this.releaseCallback != null) {
                this.releaseCallback.run();
            }
        }
    }

    public Buffer cropAndScale(int i, int i2, int i3, int i4, int i5, int i6) {
        return VideoFrame.cropAndScaleI420(this, i, i2, i3, i4, i5, i6);
    }
}
