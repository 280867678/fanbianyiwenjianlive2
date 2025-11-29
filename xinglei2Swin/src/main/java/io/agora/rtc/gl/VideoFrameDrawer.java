package io.agora.rtc.gl;

import android.graphics.Matrix;
import android.graphics.Point;
import android.opengl.GLES20;
import io.agora.rtc.gl.RendererCommon.GlDrawer;
import io.agora.rtc.gl.VideoFrame.I420Buffer;
import io.agora.rtc.gl.VideoFrame.TextureBuffer;
import io.agora.rtc.gl.VideoFrame.TextureBuffer.Type;
import java.nio.Buffer;
import java.nio.ByteBuffer;

public class VideoFrameDrawer {
    static final float[] srcPoints = new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f};
    private final float[] dstPoints = new float[6];
    private VideoFrame lastI420Frame;
    private VideoFrame lastRgbaFrame;
    private int renderHeight;
    private final Matrix renderMatrix = new Matrix();
    private final Point renderSize = new Point();
    private int renderWidth;
    private final RGBAUploader rgbaUploader = new RGBAUploader();
    private final YuvUploader yuvUploader = new YuvUploader();

    /* renamed from: io.agora.rtc.gl.VideoFrameDrawer$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$agora$rtc$gl$VideoFrame$TextureBuffer$Type = new int[Type.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r0 = io.agora.rtc.gl.VideoFrame.TextureBuffer.Type.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$io$agora$rtc$gl$VideoFrame$TextureBuffer$Type = r0;
            r0 = $SwitchMap$io$agora$rtc$gl$VideoFrame$TextureBuffer$Type;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = io.agora.rtc.gl.VideoFrame.TextureBuffer.Type.OES;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$io$agora$rtc$gl$VideoFrame$TextureBuffer$Type;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = io.agora.rtc.gl.VideoFrame.TextureBuffer.Type.RGB;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.gl.VideoFrameDrawer.1.<clinit>():void");
        }
    }

    private static class RGBAUploader {
        private ByteBuffer mData;
        private int mTextureId;

        private RGBAUploader() {
            this.mTextureId = 0;
        }

        public int uploadData(ByteBuffer byteBuffer, int i, int i2) {
            this.mData = byteBuffer;
            if (this.mTextureId == null) {
                this.mTextureId = GlUtil.generateTexture(3553);
            }
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.mTextureId);
            GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, this.mData);
            GlUtil.checkNoGLES2Error("glTexImage2D");
            return this.mTextureId;
        }

        public int getTextureId() {
            return this.mTextureId;
        }

        public void release() {
            this.mData = null;
            if (this.mTextureId != 0) {
                GLES20.glDeleteTextures(1, new int[]{this.mTextureId}, 0);
            }
        }
    }

    private static class YuvUploader {
        private ByteBuffer copyBuffer;
        private int[] yuvTextures;

        private YuvUploader() {
        }

        public int[] uploadYuvData(int i, int i2, int[] iArr, ByteBuffer[] byteBufferArr) {
            int i3;
            YuvUploader yuvUploader = this;
            int[] iArr2 = new int[3];
            int i4 = 0;
            iArr2[0] = i;
            int i5 = i / 2;
            iArr2[1] = i5;
            iArr2[2] = i5;
            r5 = new int[3];
            int i6 = i2 / 2;
            r5[1] = i6;
            r5[2] = i6;
            int i7 = 0;
            for (i3 = 0; i3 < 3; i3++) {
                if (iArr[i3] > iArr2[i3]) {
                    i7 = Math.max(i7, iArr2[i3] * r5[i3]);
                }
            }
            if (i7 > 0) {
                ByteBuffer byteBuffer = yuvUploader.copyBuffer;
                if (byteBuffer == null || byteBuffer.capacity() < i7) {
                    yuvUploader.copyBuffer = ByteBuffer.allocateDirect(i7);
                }
            }
            if (yuvUploader.yuvTextures == null) {
                yuvUploader.yuvTextures = new int[3];
                for (i3 = 0; i3 < 3; i3++) {
                    yuvUploader.yuvTextures[i3] = GlUtil.generateTexture(3553);
                }
            }
            while (i4 < 3) {
                Buffer buffer;
                GLES20.glActiveTexture(33984 + i4);
                GLES20.glBindTexture(3553, yuvUploader.yuvTextures[i4]);
                if (iArr[i4] == iArr2[i4]) {
                    buffer = byteBufferArr[i4];
                } else {
                    buffer = yuvUploader.copyBuffer;
                }
                GLES20.glTexImage2D(3553, 0, 6409, iArr2[i4], r5[i4], 0, 6409, 5121, buffer);
                i4++;
            }
            return yuvUploader.yuvTextures;
        }

        public int[] uploadFromBuffer(I420Buffer i420Buffer) {
            return uploadYuvData(i420Buffer.getWidth(), i420Buffer.getHeight(), new int[]{i420Buffer.getStrideY(), i420Buffer.getStrideU(), i420Buffer.getStrideV()}, new ByteBuffer[]{i420Buffer.getDataY(), i420Buffer.getDataU(), i420Buffer.getDataV()});
        }

        public int[] getYuvTextures() {
            return this.yuvTextures;
        }

        public void release() {
            this.copyBuffer = null;
            int[] iArr = this.yuvTextures;
            if (iArr != null) {
                GLES20.glDeleteTextures(3, iArr, 0);
                this.yuvTextures = null;
            }
        }
    }

    static void drawTexture(GlDrawer glDrawer, TextureBuffer textureBuffer, Matrix matrix, int i, int i2, int i3, int i4, int i5, int i6) {
        Matrix matrix2 = new Matrix(textureBuffer.getTransformMatrix());
        Matrix matrix3 = matrix;
        matrix2.preConcat(matrix);
        float[] convertMatrixFromAndroidGraphicsMatrix = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(matrix2);
        int i7 = AnonymousClass1.$SwitchMap$io$agora$rtc$gl$VideoFrame$TextureBuffer$Type[textureBuffer.getType().ordinal()];
        if (i7 == 1) {
            glDrawer.drawOes(textureBuffer.getTextureId(), convertMatrixFromAndroidGraphicsMatrix, i, i2, i3, i4, i5, i6);
        } else if (i7 == 2) {
            glDrawer.drawRgb(textureBuffer.getTextureId(), convertMatrixFromAndroidGraphicsMatrix, i, i2, i3, i4, i5, i6);
        } else {
            throw new RuntimeException("Unknown texture type.");
        }
    }

    private static int distance(float f, float f2, float f3, float f4) {
        return (int) Math.round(Math.hypot((double) (f3 - f), (double) (f4 - f2)));
    }

    private void calculateTransformedRenderSize(int i, int i2, Matrix matrix) {
        if (matrix == null) {
            this.renderWidth = i;
            this.renderHeight = i2;
            return;
        }
        matrix.mapPoints(this.dstPoints, srcPoints);
        for (int i3 = 0; i3 < 3; i3++) {
            float[] fArr = this.dstPoints;
            int i4 = i3 * 2;
            int i5 = i4 + 0;
            fArr[i5] = fArr[i5] * ((float) i);
            i4++;
            fArr[i4] = fArr[i4] * ((float) i2);
        }
        i = this.dstPoints;
        this.renderWidth = distance(i[0], i[1], i[2], i[3]);
        i = this.dstPoints;
        this.renderHeight = distance(i[0], i[1], i[4], i[5]);
    }

    public void drawFrame(VideoFrame videoFrame, GlDrawer glDrawer) {
        drawFrame(videoFrame, glDrawer, null);
    }

    public void drawFrame(VideoFrame videoFrame, GlDrawer glDrawer, Matrix matrix) {
        drawFrame(videoFrame, glDrawer, matrix, 0, 0, videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight());
    }

    public void drawFrame(VideoFrame videoFrame, GlDrawer glDrawer, Matrix matrix, int i, int i2, int i3, int i4) {
        VideoFrame videoFrame2 = videoFrame;
        Matrix matrix2 = matrix;
        calculateTransformedRenderSize(videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight(), matrix);
        boolean z = videoFrame.getBuffer() instanceof TextureBuffer;
        boolean z2 = videoFrame.getBuffer() instanceof RgbaBuffer;
        this.renderMatrix.reset();
        this.renderMatrix.preTranslate(0.5f, 0.5f);
        if (!z) {
            r0.renderMatrix.preScale(1.0f, -1.0f);
        }
        r0.renderMatrix.preRotate((float) videoFrame.getRotation());
        r0.renderMatrix.preTranslate(-0.5f, -0.5f);
        if (matrix2 != null) {
            r0.renderMatrix.preConcat(matrix);
        }
        if (z) {
            r0.lastI420Frame = null;
            r0.lastRgbaFrame = null;
            drawTexture(glDrawer, (TextureBuffer) videoFrame.getBuffer(), r0.renderMatrix, r0.renderWidth, r0.renderHeight, i, i2, i3, i4);
        } else if (z2) {
            if (videoFrame2 != r0.lastRgbaFrame) {
                r0.lastRgbaFrame = videoFrame2;
                RgbaBuffer rgbaBuffer = (RgbaBuffer) videoFrame.getBuffer();
                r0.rgbaUploader.uploadData(rgbaBuffer.getBuffer(), rgbaBuffer.getWidth(), rgbaBuffer.getHeight());
                rgbaBuffer.release();
            }
            glDrawer.drawRgb(r0.rgbaUploader.getTextureId(), RendererCommon.convertMatrixFromAndroidGraphicsMatrix(r0.renderMatrix), r0.renderWidth, r0.renderHeight, i, i2, i3, i4);
        } else {
            if (videoFrame2 != r0.lastI420Frame) {
                r0.lastI420Frame = videoFrame2;
                VideoFrame.Buffer toI420 = videoFrame.getBuffer().toI420();
                r0.yuvUploader.uploadFromBuffer(toI420);
                toI420.release();
            }
            glDrawer.drawYuv(r0.yuvUploader.getYuvTextures(), RendererCommon.convertMatrixFromAndroidGraphicsMatrix(r0.renderMatrix), r0.renderWidth, r0.renderHeight, i, i2, i3, i4);
        }
    }

    public void release() {
        this.yuvUploader.release();
        this.lastI420Frame = null;
        this.rgbaUploader.release();
        this.lastRgbaFrame = null;
    }
}
