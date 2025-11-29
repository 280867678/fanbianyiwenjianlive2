package cn.bertsir.zbar;

import android.content.Context;
import android.hardware.Camera;
import android.hardware.Camera.AutoFocusCallback;
import android.hardware.Camera.Parameters;
import android.hardware.Camera.PreviewCallback;
import android.os.Build;
import android.util.Log;
import android.view.SurfaceHolder;
import cn.bertsir.zbar.utils.QRUtils;
import java.io.IOException;
import kotlinx.coroutines.DebugKt;

public final class CameraManager {
    private static final String TAG = "CameraManager";
    private Context context;
    private Camera mCamera;
    private final CameraConfiguration mConfiguration;

    public synchronized void openDriver() throws java.lang.Exception {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: cn.bertsir.zbar.CameraManager.openDriver():void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        monitor-enter(r4);
        r0 = r4.mCamera;
        if (r0 == 0) goto L_0x0007;
        monitor-exit(r4);
        return;
        r0 = android.hardware.Camera.open();
        r4.mCamera = r0;
        r0 = r4.mCamera;
        if (r0 == 0) goto L_0x004f;
        r0 = r4.mConfiguration;
        r1 = r4.mCamera;
        r0.initFromCameraParameters(r1);
        r0 = r4.mCamera;
        r0 = r0.getParameters();
        if (r0 != 0) goto L_0x0022;
        r0 = 0;
        goto L_0x0026;
        r0 = r0.flatten();
        r1 = r4.mConfiguration;
        r2 = r4.mCamera;
        r3 = 0;
        r1.setDesiredCameraParameters(r2, r3);
        goto L_0x004d;
        if (r0 == 0) goto L_0x004d;
        r1 = r4.mCamera;
        r1 = r1.getParameters();
        r1.unflatten(r0);
        r0 = r4.mCamera;
        r0.setParameters(r1);
        r0 = r4.mConfiguration;
        r1 = r4.mCamera;
        r2 = 1;
        r0.setDesiredCameraParameters(r1, r2);
        goto L_0x004d;
        r0 = move-exception;
        r0.printStackTrace();
        monitor-exit(r4);
        return;
        r0 = new java.io.IOException;
        r1 = "The camera is occupied.";
        r0.<init>(r1);
        throw r0;
    L_0x0057:
        r0 = move-exception;
        monitor-exit(r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.bertsir.zbar.CameraManager.openDriver():void");
    }

    public CameraManager(Context context) {
        this.context = context;
        this.mConfiguration = new CameraConfiguration(context);
    }

    public synchronized void closeDriver() {
        if (this.mCamera != null) {
            this.mCamera.setPreviewCallback(null);
            this.mCamera.release();
            this.mCamera = null;
        }
    }

    public boolean isOpen() {
        return this.mCamera != null;
    }

    public CameraConfiguration getConfiguration() {
        return this.mConfiguration;
    }

    public void startPreview(SurfaceHolder surfaceHolder, PreviewCallback previewCallback) throws IOException {
        if (this.mCamera != null) {
            if (Build.MANUFACTURER.equals("LGE") && Build.MODEL.equals("Nexus 5X")) {
                this.mCamera.setDisplayOrientation(QRUtils.getInstance().isScreenOriatationPortrait(this.context) ? 270 : 180);
            } else {
                this.mCamera.setDisplayOrientation(QRUtils.getInstance().isScreenOriatationPortrait(this.context) ? 90 : 0);
            }
            this.mCamera.setPreviewDisplay(surfaceHolder);
            this.mCamera.setPreviewCallback(previewCallback);
            this.mCamera.startPreview();
        }
    }

    public void stopPreview() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.mCamera;
        if (r0 == 0) goto L_0x000d;
    L_0x0004:
        r0.stopPreview();	 Catch:{ Exception -> 0x0007 }
    L_0x0007:
        r0 = r2.mCamera;	 Catch:{ IOException -> 0x000d }
        r1 = 0;	 Catch:{ IOException -> 0x000d }
        r0.setPreviewDisplay(r1);	 Catch:{ IOException -> 0x000d }
    L_0x000d:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.bertsir.zbar.CameraManager.stopPreview():void");
    }

    public void autoFocus(AutoFocusCallback autoFocusCallback) {
        Camera camera = this.mCamera;
        if (camera != null) {
            try {
                camera.autoFocus(autoFocusCallback);
            } catch (AutoFocusCallback autoFocusCallback2) {
                autoFocusCallback2.printStackTrace();
            }
        }
    }

    public void setFlash() {
        Camera camera = this.mCamera;
        if (camera != null) {
            Parameters parameters = camera.getParameters();
            if (parameters.getFlashMode() != null) {
                String str = "torch";
                if (parameters.getFlashMode().endsWith(str)) {
                    parameters.setFlashMode(DebugKt.DEBUG_PROPERTY_VALUE_OFF);
                } else {
                    parameters.setFlashMode(str);
                }
                this.mCamera.setParameters(parameters);
            }
        }
    }

    public void setFlash(boolean z) {
        Camera camera = this.mCamera;
        if (camera != null) {
            Parameters parameters = camera.getParameters();
            if (parameters.getFlashMode() != null) {
                String str = "torch";
                String str2 = DebugKt.DEBUG_PROPERTY_VALUE_OFF;
                if (z) {
                    if (parameters.getFlashMode().endsWith(str2)) {
                        parameters.setFlashMode(str);
                    }
                } else if (parameters.getFlashMode().endsWith(str)) {
                    parameters.setFlashMode(str2);
                }
                this.mCamera.setParameters(parameters);
            }
        }
    }

    public void setCameraZoom(float f) {
        Camera camera = this.mCamera;
        if (camera != null) {
            Parameters parameters = camera.getParameters();
            if (parameters.isZoomSupported()) {
                int maxZoom = parameters.getMaxZoom();
                if (maxZoom != 0) {
                    parameters.setZoom((int) (((float) maxZoom) * f));
                    this.mCamera.setParameters(parameters);
                }
            }
        }
    }

    public void handleZoom(boolean z) {
        Camera camera = this.mCamera;
        if (camera != null) {
            Parameters parameters = camera.getParameters();
            if (parameters.isZoomSupported()) {
                int maxZoom = parameters.getMaxZoom();
                int zoom = parameters.getZoom();
                if (z && zoom < maxZoom) {
                    zoom++;
                } else if (zoom > 0) {
                    zoom--;
                }
                parameters.setZoom(zoom);
                this.mCamera.setParameters(parameters);
                return;
            }
            Log.i(TAG, "zoom not supported");
        }
    }
}
