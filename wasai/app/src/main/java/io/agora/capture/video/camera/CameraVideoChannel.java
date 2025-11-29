package io.agora.capture.video.camera;

import android.content.Context;
import io.agora.capture.framework.modules.channels.VideoChannel;
import io.agora.capture.video.camera.VideoCapture;

/* loaded from: classes2.dex */
public class CameraVideoChannel extends VideoChannel {
    private static final int FACING = 0;
    private static final int FRAME_RATE = 24;
    private static final int HEIGHT = 1080;
    private static final String TAG = "CameraVideoChannel";
    private static final int WIDTH = 1920;
    private volatile boolean mCapturedStarted;
    private VideoCapture mVideoCapture;
    private int mWidth = WIDTH;
    private int mHeight = HEIGHT;
    private int mFrameRate = 24;
    private int mFacing = 0;

    public CameraVideoChannel(Context context, int i) {
        super(context, i);
    }

    @Override // io.agora.capture.framework.modules.channels.VideoChannel
    protected void onChannelContextCreated() {
        this.mVideoCapture = VideoCaptureFactory.createVideoCapture(getChannelContext().getContext());
    }

    public void setFacing(int i) {
        this.mFacing = i;
    }

    public void setPictureSize(int i, int i2) {
        this.mWidth = i;
        this.mHeight = i2;
    }

    public void setIdealFrameRate(int i) {
        this.mFrameRate = i;
    }

    public void startCapture() {
        if (isRunning()) {
            getHandler().post(new Runnable() { // from class: io.agora.capture.video.camera.-$$Lambda$CameraVideoChannel$xTDVXMevJsyE0q6lbt0AuTbhw64
                @Override // java.lang.Runnable
                public final void run() {
                    CameraVideoChannel.lambda$startCapture$0(CameraVideoChannel.this);
                }
            });
        }
    }

    public static /* synthetic */ void lambda$startCapture$0(CameraVideoChannel cameraVideoChannel) {
        if (!cameraVideoChannel.mCapturedStarted) {
            cameraVideoChannel.mVideoCapture.connectChannel(0);
            cameraVideoChannel.mVideoCapture.setSharedContext(cameraVideoChannel.getChannelContext().getEglCore().getEGLContext());
            cameraVideoChannel.mVideoCapture.allocate(cameraVideoChannel.mWidth, cameraVideoChannel.mHeight, cameraVideoChannel.mFrameRate, cameraVideoChannel.mFacing);
            cameraVideoChannel.mVideoCapture.startCaptureMaybeAsync(false);
            cameraVideoChannel.mCapturedStarted = true;
        }
    }

    public void switchCamera() {
        if (isRunning()) {
            getHandler().postAtFrontOfQueue(new Runnable() { // from class: io.agora.capture.video.camera.-$$Lambda$CameraVideoChannel$yzh217mt_CJ8FNaj3U_KNIJxaNA
                @Override // java.lang.Runnable
                public final void run() {
                    CameraVideoChannel.lambda$switchCamera$1(CameraVideoChannel.this);
                }
            });
        }
    }

    public static /* synthetic */ void lambda$switchCamera$1(CameraVideoChannel cameraVideoChannel) {
        if (cameraVideoChannel.mCapturedStarted) {
            cameraVideoChannel.mVideoCapture.deallocate();
            cameraVideoChannel.switchCameraFacing();
            cameraVideoChannel.mVideoCapture.allocate(cameraVideoChannel.mWidth, cameraVideoChannel.mHeight, cameraVideoChannel.mFrameRate, cameraVideoChannel.mFacing);
            cameraVideoChannel.mVideoCapture.startCaptureMaybeAsync(false);
        }
    }

    private void switchCameraFacing() {
        int i = this.mFacing;
        if (i == 0) {
            this.mFacing = 1;
        } else if (i == 1) {
            this.mFacing = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void stopCapture() {
        if (isRunning()) {
            getHandler().postAtFrontOfQueue(new Runnable() { // from class: io.agora.capture.video.camera.-$$Lambda$CameraVideoChannel$B9oEci0x7OdY2FS5W0gnCrVsdog
                @Override // java.lang.Runnable
                public final void run() {
                    CameraVideoChannel.lambda$stopCapture$2(CameraVideoChannel.this);
                }
            });
        }
    }

    public static /* synthetic */ void lambda$stopCapture$2(CameraVideoChannel cameraVideoChannel) {
        if (cameraVideoChannel.mCapturedStarted) {
            cameraVideoChannel.mVideoCapture.deallocate();
            cameraVideoChannel.mCapturedStarted = false;
        }
    }

    public boolean hasCaptureStarted() {
        return this.mCapturedStarted;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCameraStateListener(final VideoCapture.VideoCaptureStateListener videoCaptureStateListener) {
        if (isRunning()) {
            getHandler().postAtFrontOfQueue(new Runnable() { // from class: io.agora.capture.video.camera.-$$Lambda$CameraVideoChannel$Lj42-XpfS3Of_c6PKjFvJheJs6g
                @Override // java.lang.Runnable
                public final void run() {
                    CameraVideoChannel.this.mVideoCapture.setCaptureStateListener(videoCaptureStateListener);
                }
            });
        }
    }
}
