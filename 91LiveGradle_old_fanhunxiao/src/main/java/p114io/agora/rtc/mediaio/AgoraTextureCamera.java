package p114io.agora.rtc.mediaio;

import android.content.Context;
import android.hardware.Camera;
import android.util.Log;
import android.view.WindowManager;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import p114io.agora.rtc.mediaio.MediaIO;
import p114io.agora.rtc.p115gl.RendererCommon;

/* renamed from: io.agora.rtc.mediaio.AgoraTextureCamera */
public class AgoraTextureCamera extends TextureSource {
    private static final String TAG = "AgoraTextureCamera";
    private Camera camera;
    private Camera.CameraInfo info;
    private Context mContext;

    public AgoraTextureCamera(Context context, int i, int i2) {
        super(null, i, i2);
        this.mContext = context;
    }

    @Override // p114io.agora.rtc.mediaio.SurfaceTextureHelper.OnTextureFrameAvailableListener, p114io.agora.rtc.mediaio.TextureSource
    public void onTextureFrameAvailable(int i, float[] fArr, long j) {
        IVideoFrameConsumer iVideoFrameConsumer;
        super.onTextureFrameAvailable(i, fArr, j);
        int frameOrientation = getFrameOrientation();
        if (this.info.facing == 1) {
            fArr = RendererCommon.multiplyMatrices(fArr, RendererCommon.horizontalFlipMatrix());
        }
        WeakReference<IVideoFrameConsumer> weakReference = this.mConsumer;
        if (weakReference != null && (iVideoFrameConsumer = weakReference.get()) != null) {
            iVideoFrameConsumer.consumeTextureFrame(i, MediaIO.PixelFormat.TEXTURE_OES.intValue(), this.mWidth, this.mHeight, frameOrientation, System.currentTimeMillis(), fArr);
        }
    }

    /* access modifiers changed from: protected */
    @Override // p114io.agora.rtc.mediaio.TextureSource
    public boolean onCapturerOpened() {
        try {
            openCamera();
            this.camera.setPreviewTexture(getSurfaceTexture());
            this.camera.startPreview();
            return true;
        } catch (IOException unused) {
            Log.e(TAG, "initialize: failed to initalize camera device");
            return false;
        }
    }

    /* access modifiers changed from: protected */
    @Override // p114io.agora.rtc.mediaio.TextureSource
    public boolean onCapturerStarted() {
        this.camera.startPreview();
        return true;
    }

    /* access modifiers changed from: protected */
    @Override // p114io.agora.rtc.mediaio.TextureSource
    public void onCapturerStopped() {
        this.camera.stopPreview();
    }

    /* access modifiers changed from: protected */
    @Override // p114io.agora.rtc.mediaio.TextureSource
    public void onCapturerClosed() {
        releaseCamera();
    }

    private void openCamera() {
        if (this.camera == null) {
            this.info = new Camera.CameraInfo();
            int numberOfCameras = Camera.getNumberOfCameras();
            int i = 0;
            while (true) {
                if (i >= numberOfCameras) {
                    break;
                }
                Camera.getCameraInfo(i, this.info);
                if (this.info.facing == 1) {
                    this.camera = Camera.open(i);
                    break;
                }
                i++;
            }
            if (this.camera == null) {
                Log.d(TAG, "No front-facing camera found; opening default");
                this.camera = Camera.open();
            }
            Camera camera2 = this.camera;
            if (camera2 != null) {
                Camera.Parameters parameters = camera2.getParameters();
                List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
                parameters.setPreviewFpsRange(supportedPreviewFpsRange.get(supportedPreviewFpsRange.size() - 1)[0], supportedPreviewFpsRange.get(supportedPreviewFpsRange.size() - 1)[1]);
                parameters.setPreviewSize(this.mWidth, this.mHeight);
                parameters.setRecordingHint(true);
                this.camera.setParameters(parameters);
                Camera.Size previewSize = parameters.getPreviewSize();
                String str = TAG;
                Log.i(str, "Camera config: " + (previewSize.width + "x" + previewSize.height));
                return;
            }
            throw new RuntimeException("Unable to open camera");
        }
        throw new RuntimeException("camera already initialized");
    }

    private int getDeviceOrientation() {
        int rotation = ((WindowManager) this.mContext.getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation != 2) {
            return rotation != 3 ? 0 : 270;
        }
        return SubsamplingScaleImageView.ORIENTATION_180;
    }

    private int getFrameOrientation() {
        int deviceOrientation = getDeviceOrientation();
        if (this.info.facing == 0) {
            deviceOrientation = 360 - deviceOrientation;
        }
        return (this.info.orientation + deviceOrientation) % 360;
    }

    private void releaseCamera() {
        Camera camera2 = this.camera;
        if (camera2 != null) {
            camera2.stopPreview();
            try {
                this.camera.setPreviewTexture(null);
            } catch (Exception unused) {
                Log.e(TAG, "failed to set Preview Texture");
            }
            this.camera.release();
            this.camera = null;
            Log.d(TAG, "releaseCamera -- done");
        }
    }
}
