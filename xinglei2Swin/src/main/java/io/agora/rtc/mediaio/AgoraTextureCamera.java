package io.agora.rtc.mediaio;

import android.content.Context;
import android.hardware.Camera;
import android.hardware.Camera.CameraInfo;
import android.hardware.Camera.Parameters;
import android.hardware.Camera.Size;
import android.util.Log;
import android.view.WindowManager;
import io.agora.rtc.gl.RendererCommon;
import io.agora.rtc.mediaio.MediaIO.PixelFormat;
import java.util.List;

public class AgoraTextureCamera extends TextureSource {
    private static final String TAG = "AgoraTextureCamera";
    private Camera camera;
    private CameraInfo info;
    private Context mContext;

    public AgoraTextureCamera(Context context, int i, int i2) {
        super(null, i, i2);
        this.mContext = context;
    }

    public void onTextureFrameAvailable(int i, float[] fArr, long j) {
        super.onTextureFrameAvailable(i, fArr, j);
        int frameOrientation = getFrameOrientation();
        if (this.info.facing == 1) {
            fArr = RendererCommon.multiplyMatrices(fArr, RendererCommon.horizontalFlipMatrix());
        }
        float[] fArr2 = fArr;
        fArr = this.mConsumer;
        if (fArr != null) {
            IVideoFrameConsumer iVideoFrameConsumer = (IVideoFrameConsumer) fArr.get();
            if (iVideoFrameConsumer != null) {
                iVideoFrameConsumer.consumeTextureFrame(i, PixelFormat.TEXTURE_OES.intValue(), this.mWidth, this.mHeight, frameOrientation, System.currentTimeMillis(), fArr2);
            }
        }
    }

    protected boolean onCapturerOpened() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r2.openCamera();	 Catch:{ IOException -> 0x0013 }
        r0 = r2.camera;	 Catch:{ IOException -> 0x0013 }
        r1 = r2.getSurfaceTexture();	 Catch:{ IOException -> 0x0013 }
        r0.setPreviewTexture(r1);	 Catch:{ IOException -> 0x0013 }
        r0 = r2.camera;	 Catch:{ IOException -> 0x0013 }
        r0.startPreview();	 Catch:{ IOException -> 0x0013 }
        r0 = 1;
        return r0;
    L_0x0013:
        r0 = TAG;
        r1 = "initialize: failed to initalize camera device";
        android.util.Log.e(r0, r1);
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.mediaio.AgoraTextureCamera.onCapturerOpened():boolean");
    }

    protected boolean onCapturerStarted() {
        this.camera.startPreview();
        return true;
    }

    protected void onCapturerStopped() {
        this.camera.stopPreview();
    }

    protected void onCapturerClosed() {
        releaseCamera();
    }

    private void openCamera() {
        if (this.camera == null) {
            this.info = new CameraInfo();
            int numberOfCameras = Camera.getNumberOfCameras();
            for (int i = 0; i < numberOfCameras; i++) {
                Camera.getCameraInfo(i, this.info);
                if (this.info.facing == 1) {
                    this.camera = Camera.open(i);
                    break;
                }
            }
            if (this.camera == null) {
                Log.d(TAG, "No front-facing camera found; opening default");
                this.camera = Camera.open();
            }
            Camera camera = this.camera;
            if (camera != null) {
                Parameters parameters = camera.getParameters();
                List supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
                parameters.setPreviewFpsRange(((int[]) supportedPreviewFpsRange.get(supportedPreviewFpsRange.size() - 1))[0], ((int[]) supportedPreviewFpsRange.get(supportedPreviewFpsRange.size() - 1))[1]);
                parameters.setPreviewSize(this.mWidth, this.mHeight);
                parameters.setRecordingHint(true);
                this.camera.setParameters(parameters);
                Size previewSize = parameters.getPreviewSize();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(previewSize.width);
                stringBuilder.append("x");
                stringBuilder.append(previewSize.height);
                String stringBuilder2 = stringBuilder.toString();
                String str = TAG;
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Camera config: ");
                stringBuilder3.append(stringBuilder2);
                Log.i(str, stringBuilder3.toString());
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
        } else {
            return 180;
        }
    }

    private int getFrameOrientation() {
        int deviceOrientation = getDeviceOrientation();
        if (this.info.facing == 0) {
            deviceOrientation = 360 - deviceOrientation;
        }
        return (this.info.orientation + deviceOrientation) % 360;
    }

    private void releaseCamera() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        r0 = r3.camera;
        if (r0 == 0) goto L_0x0023;
    L_0x0004:
        r0.stopPreview();
        r0 = 0;
        r1 = r3.camera;	 Catch:{ Exception -> 0x000e }
        r1.setPreviewTexture(r0);	 Catch:{ Exception -> 0x000e }
        goto L_0x0015;
    L_0x000e:
        r1 = TAG;
        r2 = "failed to set Preview Texture";
        android.util.Log.e(r1, r2);
    L_0x0015:
        r1 = r3.camera;
        r1.release();
        r3.camera = r0;
        r0 = TAG;
        r1 = "releaseCamera -- done";
        android.util.Log.d(r0, r1);
    L_0x0023:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.mediaio.AgoraTextureCamera.releaseCamera():void");
    }
}
