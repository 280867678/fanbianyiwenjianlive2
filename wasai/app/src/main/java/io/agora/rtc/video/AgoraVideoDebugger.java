package io.agora.rtc.video;

import android.app.Activity;
import android.view.ViewGroup;
import com.amap.api.maps.utils.SpatialRelationUtil;
import com.autonavi.amap.mapcore.tools.GlMapUtil;
import io.agora.rtc.mediaio.AgoraSurfaceView;
import io.agora.rtc.mediaio.MediaIO;
import io.agora.rtc.p468gl.EglBase;
import io.agora.rtc.p468gl.VideoFrame;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* loaded from: classes2.dex */
public class AgoraVideoDebugger {
    public static final boolean DIRECT_OES = false;
    public static final boolean ENABLE_DEBUG = false;
    public static final String TAG = "AgoraVideoDebugger";
    public static final boolean VERBOSE = false;
    public static final boolean VERBOSE_DETAIL = false;
    static DebugViewHolder capturePreviewHolder = null;
    static int droppedTextureFrameCnt = 0;
    static DebugViewHolder i420BufferPreviewHolder = null;
    static DebugViewHolder observerPreviewHolder = null;
    static DebugViewHolder textureBufferPreviewHolder = null;
    static int textureFrameCnt = 0;
    static boolean yuvRender = false;

    public static void onCaptureVideoFrame(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void onDropTextureBuffer(long j) {
    }

    public static void onI420Buffer(VideoFrame.I420Buffer i420Buffer, int i, long j) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void onRawBufferAvailable(VideoCapture videoCapture, byte[] bArr, int i) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void onTextureAndRawBufferAvailable(VideoCapture videoCapture, VideoFrame.TextureBuffer textureBuffer, int i, long j, byte[] bArr, int i2) {
    }

    public static void onTextureBuffer(VideoFrame.TextureBuffer textureBuffer, int i, long j) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void onTextureBufferAvailable(VideoCapture videoCapture, EglBase.Context context, VideoFrame.TextureBuffer textureBuffer, int i, long j) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void reset() {
    }

    public static void setCapturePreview(AgoraSurfaceView agoraSurfaceView, boolean z, boolean z2, boolean z3, boolean z4) {
    }

    public static void setI420BufferPreview(AgoraSurfaceView agoraSurfaceView) {
    }

    public static void setObserverPreview(AgoraSurfaceView agoraSurfaceView) {
    }

    public static void setTextureBufferPreview(AgoraSurfaceView agoraSurfaceView) {
    }

    public static AgoraSurfaceView exampleUsage(Activity activity) {
        AgoraSurfaceView agoraSurfaceView = new AgoraSurfaceView(activity);
        ((ViewGroup) activity.findViewById(16908290)).addView(agoraSurfaceView, SpatialRelationUtil.A_CIRCLE_DEGREE, GlMapUtil.DEVICE_DISPLAY_DPI_XXHIGH);
        agoraSurfaceView.setZOrderOnTop(true);
        setCapturePreview(agoraSurfaceView, false, true, true, false);
        return agoraSurfaceView;
    }

    public static void setCapturePreview(AgoraSurfaceView agoraSurfaceView) {
        setCapturePreview(agoraSurfaceView, true, true, true, false);
    }

    public static ByteBuffer convertI420ToCompactByteBuffer(VideoFrame.I420Buffer i420Buffer) {
        int width = i420Buffer.getWidth();
        int height = i420Buffer.getHeight();
        int i = (height + 1) / 2;
        int i2 = (width + 1) / 2;
        int i3 = width * height;
        int i4 = i3 + 0;
        int i5 = i2 * i;
        int i6 = i4 + i5;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i3 + (i2 * 2 * i));
        allocateDirect.position(0);
        allocateDirect.limit(i4);
        ByteBuffer slice = allocateDirect.slice();
        allocateDirect.position(i4);
        allocateDirect.limit(i6);
        ByteBuffer slice2 = allocateDirect.slice();
        allocateDirect.position(i6);
        allocateDirect.limit(i6 + i5);
        ByteBuffer slice3 = allocateDirect.slice();
        ByteBuffer dataY = i420Buffer.getDataY();
        for (int i7 = 0; i7 < height; i7++) {
            int strideY = i420Buffer.getStrideY() * i7;
            dataY.limit(strideY + width);
            dataY.position(strideY);
            slice.put(dataY.slice());
        }
        ByteBuffer dataU = i420Buffer.getDataU();
        for (int i8 = 0; i8 < i; i8++) {
            int strideU = i420Buffer.getStrideU() * i8;
            dataU.limit(strideU + i2);
            dataU.position(strideU);
            slice2.put(dataU.slice());
        }
        ByteBuffer dataV = i420Buffer.getDataV();
        for (int i9 = 0; i9 < i; i9++) {
            int strideV = i420Buffer.getStrideV() * i9;
            dataV.limit(strideV + i2);
            dataV.position(strideV);
            slice3.put(dataV.slice());
        }
        allocateDirect.position(0);
        return allocateDirect;
    }

    public static void textureDump(VideoFrame.TextureBuffer textureBuffer, FileOutputStream fileOutputStream) {
        VideoFrame.I420Buffer i420;
        if (textureBuffer != null && fileOutputStream != null && (i420 = textureBuffer.toI420()) != null) {
            try {
                ByteBuffer convertI420ToCompactByteBuffer = convertI420ToCompactByteBuffer(i420);
                FileChannel channel = fileOutputStream.getChannel();
                channel.write(convertI420ToCompactByteBuffer);
                channel.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static MediaIO.PixelFormat getMediaIOPixelFormat(VideoFrame.TextureBuffer textureBuffer) {
        return textureBuffer.getType() == VideoFrame.TextureBuffer.Type.OES ? MediaIO.PixelFormat.TEXTURE_OES : MediaIO.PixelFormat.TEXTURE_2D;
    }

    public static int getAgoraVideoFrameFormat(VideoFrame.TextureBuffer textureBuffer) {
        return textureBuffer.getType() == VideoFrame.TextureBuffer.Type.OES ? 11 : 10;
    }

    /* loaded from: classes2.dex */
    static class DebugViewHolder {
        AgoraSurfaceView agoraSurfaceView;
        boolean applyRotation;
        boolean followSourceDimension;
        boolean mirror;
        boolean isInitialized = false;
        int lastSourceWidth = 0;
        int lastSourceHeight = 0;

        public DebugViewHolder(AgoraSurfaceView agoraSurfaceView, boolean z, boolean z2, boolean z3) {
            this.agoraSurfaceView = agoraSurfaceView;
            this.followSourceDimension = z;
            this.mirror = z2;
            this.applyRotation = z3;
        }

        void init(EglBase.Context context, MediaIO.BufferType bufferType, MediaIO.PixelFormat pixelFormat) {
            if (!this.isInitialized) {
                this.agoraSurfaceView.init(context);
                this.agoraSurfaceView.setBufferType(bufferType);
                this.agoraSurfaceView.setPixelFormat(pixelFormat);
                this.agoraSurfaceView.setMirror(this.mirror);
                this.agoraSurfaceView.onInitialize();
                this.agoraSurfaceView.onStart();
                this.isInitialized = true;
            }
        }

        void setupViewUI(final int i, final int i2, final int i3) {
            if (!this.followSourceDimension) {
                return;
            }
            if (this.lastSourceWidth != i2 || this.lastSourceHeight != i3) {
                this.agoraSurfaceView.post(new Runnable() { // from class: io.agora.rtc.video.AgoraVideoDebugger.DebugViewHolder.1
                    @Override // java.lang.Runnable
                    public void run() {
                        int i4;
                        boolean z = DebugViewHolder.this.applyRotation && ((i4 = i) == 90 || i4 == 270);
                        DebugViewHolder.this.agoraSurfaceView.getLayoutParams().width = z ? i3 : i2;
                        DebugViewHolder.this.agoraSurfaceView.getLayoutParams().height = z ? i2 : i3;
                    }
                });
                this.lastSourceWidth = i2;
                this.lastSourceHeight = i3;
            }
        }

        void reset() {
            AgoraSurfaceView agoraSurfaceView = this.agoraSurfaceView;
            if (agoraSurfaceView != null) {
                if (this.isInitialized) {
                    agoraSurfaceView.onStop();
                    this.agoraSurfaceView.onDispose();
                }
                this.agoraSurfaceView = null;
            }
            this.followSourceDimension = false;
            this.mirror = false;
            this.applyRotation = false;
            this.lastSourceWidth = 0;
            this.lastSourceHeight = 0;
            this.isInitialized = false;
        }
    }
}
