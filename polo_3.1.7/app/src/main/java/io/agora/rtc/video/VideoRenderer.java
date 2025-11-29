package io.agora.rtc.video;

import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class VideoRenderer {
    public long nativeVideoRenderer;

    /* loaded from: classes2.dex */
    public interface Callbacks {
        void renderFrame(I420Frame i420Frame);
    }

    public VideoRenderer(Callbacks callbacks) {
        this.nativeVideoRenderer = nativeWrapVideoRenderer(callbacks);
    }

    public static native void freeWrappedVideoRenderer(long j);

    public static native void nativeCopyPlane(ByteBuffer byteBuffer, int i2, int i3, int i4, ByteBuffer byteBuffer2, int i5);

    public static native long nativeWrapVideoRenderer(Callbacks callbacks);

    public static native void releaseNativeFrame(long j);

    public static void renderFrameDone(I420Frame i420Frame) {
        i420Frame.yuvPlanes = null;
        i420Frame.textureId = 0;
        if (i420Frame.nativeFramePointer != 0) {
            releaseNativeFrame(i420Frame.nativeFramePointer);
            i420Frame.nativeFramePointer = 0L;
        }
    }

    public void dispose() {
        long j = this.nativeVideoRenderer;
        if (j != 0) {
            freeWrappedVideoRenderer(j);
            this.nativeVideoRenderer = 0L;
        }
    }

    /* loaded from: classes2.dex */
    public static class I420Frame {
        public final int height;
        public long nativeFramePointer;
        public int rotationDegree;
        public final float[] samplingMatrix;
        public int textureId;
        public final int width;
        public final boolean yuvFrame;
        public ByteBuffer[] yuvPlanes;
        public final int[] yuvStrides;

        public I420Frame(int i2, int i3, int i4, int[] iArr, ByteBuffer[] byteBufferArr, long j) {
            this.width = i2;
            this.height = i3;
            this.yuvStrides = iArr;
            this.yuvPlanes = byteBufferArr;
            this.yuvFrame = true;
            this.rotationDegree = i4;
            this.nativeFramePointer = j;
            if (i4 % 90 == 0) {
                this.samplingMatrix = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f};
                return;
            }
            throw new IllegalArgumentException("Rotation degree not multiple of 90: " + i4);
        }

        public int rotatedHeight() {
            return this.rotationDegree % 180 == 0 ? this.height : this.width;
        }

        public int rotatedWidth() {
            return this.rotationDegree % 180 == 0 ? this.width : this.height;
        }

        public String toString() {
            return this.width + "x" + this.height + ":" + this.yuvStrides[0] + ":" + this.yuvStrides[1] + ":" + this.yuvStrides[2];
        }

        public I420Frame(int i2, int i3, int i4, int i5, float[] fArr, long j) {
            this.width = i2;
            this.height = i3;
            this.yuvStrides = null;
            this.yuvPlanes = null;
            this.samplingMatrix = fArr;
            this.textureId = i5;
            this.yuvFrame = false;
            this.rotationDegree = i4;
            this.nativeFramePointer = j;
            if (i4 % 90 != 0) {
                throw new IllegalArgumentException("Rotation degree not multiple of 90: " + i4);
            }
        }
    }
}
