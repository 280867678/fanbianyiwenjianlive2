package io.agora.rtc.video;

import java.nio.ByteBuffer;

public class VideoRenderer {
    long nativeVideoRenderer;

    public interface Callbacks {
        void renderFrame(I420Frame i420Frame);
    }

    public static class I420Frame {
        public final int height;
        private long nativeFramePointer;
        public int rotationDegree;
        public final float[] samplingMatrix;
        public int textureId;
        public final int width;
        public final boolean yuvFrame;
        public ByteBuffer[] yuvPlanes;
        public final int[] yuvStrides;

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        I420Frame(int r1, int r2, int r3, int[] r4, java.nio.ByteBuffer[] r5, long r6) {
            /*
            r0 = this;
            r0.<init>();
            r0.width = r1;
            r0.height = r2;
            r0.yuvStrides = r4;
            r0.yuvPlanes = r5;
            r1 = 1;
            r0.yuvFrame = r1;
            r0.rotationDegree = r3;
            r0.nativeFramePointer = r6;
            r1 = r3 % 90;
            if (r1 != 0) goto L_0x0020;
        L_0x0016:
            r1 = 16;
            r1 = new float[r1];
            r1 = {1065353216, 0, 0, 0, 0, -1082130432, 0, 0, 0, 0, 1065353216, 0, 0, 1065353216, 0, 1065353216};
            r0.samplingMatrix = r1;
            return;
        L_0x0020:
            r1 = new java.lang.IllegalArgumentException;
            r2 = new java.lang.StringBuilder;
            r2.<init>();
            r4 = "Rotation degree not multiple of 90: ";
            r2.append(r4);
            r2.append(r3);
            r2 = r2.toString();
            r1.<init>(r2);
            throw r1;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.VideoRenderer.I420Frame.<init>(int, int, int, int[], java.nio.ByteBuffer[], long):void");
        }

        I420Frame(int i, int i2, int i3, int i4, float[] fArr, long j) {
            this.width = i;
            this.height = i2;
            this.yuvStrides = null;
            this.yuvPlanes = null;
            this.samplingMatrix = fArr;
            this.textureId = i4;
            this.yuvFrame = false;
            this.rotationDegree = i3;
            this.nativeFramePointer = j;
            if (i3 % 90 != 0) {
                i2 = new StringBuilder();
                i2.append("Rotation degree not multiple of 90: ");
                i2.append(i3);
                throw new IllegalArgumentException(i2.toString());
            }
        }

        public int rotatedWidth() {
            return this.rotationDegree % 180 == 0 ? this.width : this.height;
        }

        public int rotatedHeight() {
            return this.rotationDegree % 180 == 0 ? this.height : this.width;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.width);
            stringBuilder.append("x");
            stringBuilder.append(this.height);
            String str = ":";
            stringBuilder.append(str);
            stringBuilder.append(this.yuvStrides[0]);
            stringBuilder.append(str);
            stringBuilder.append(this.yuvStrides[1]);
            stringBuilder.append(str);
            stringBuilder.append(this.yuvStrides[2]);
            return stringBuilder.toString();
        }
    }

    private static native void freeWrappedVideoRenderer(long j);

    public static native void nativeCopyPlane(ByteBuffer byteBuffer, int i, int i2, int i3, ByteBuffer byteBuffer2, int i4);

    private static native long nativeWrapVideoRenderer(Callbacks callbacks);

    private static native void releaseNativeFrame(long j);

    public static void renderFrameDone(I420Frame i420Frame) {
        i420Frame.yuvPlanes = null;
        i420Frame.textureId = 0;
        if (i420Frame.nativeFramePointer != 0) {
            releaseNativeFrame(i420Frame.nativeFramePointer);
            i420Frame.nativeFramePointer = 0;
        }
    }

    public VideoRenderer(Callbacks callbacks) {
        this.nativeVideoRenderer = nativeWrapVideoRenderer(callbacks);
    }

    public void dispose() {
        long j = this.nativeVideoRenderer;
        if (j != 0) {
            freeWrappedVideoRenderer(j);
            this.nativeVideoRenderer = 0;
        }
    }
}
