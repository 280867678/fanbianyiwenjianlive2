package com.gen.mh.webapp_extensions.views.camera;

import android.content.Context;
import android.hardware.Camera;
import android.hardware.Camera.CameraInfo;
import android.hardware.Camera.PreviewCallback;
import android.util.Log;
import android.widget.RelativeLayout;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.Toast;
import com.gen.mh.webapp_extensions.plugins.PickImagePlugin;
import com.gen.mh.webapp_extensions.rxpermission.RxPermissions;
import com.gen.mh.webapps.pugins.NativeViewPlugin$NativeView$MethodCallback;
import com.gen.mh.webapps.pugins.NativeViewPlugin$NativeView$MethodHandler;
import com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CameraView extends NativeView {
    CameraPreview cameraPreview;
    CoverView coverView;
    String oldResult = null;
    PreviewCallback previewCallback = new CameraView$2(this);
    boolean scanCode = null;
    private NativeViewPlugin$NativeView$MethodHandler takePhoto = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            list = CameraView.this.cameraPreview;
            if (list != null) {
                list.mCamera.takePicture(null, null, new CameraView$1$1(this, nativeViewPlugin$NativeView$MethodCallback));
            }
        }
    };

    private native String scanImage(int i, int i2, byte[] bArr);

    private native void startScan();

    private native void stopScan();

    public CameraView(Context context) {
        super(context);
        registerMethod("takePhoto", this.takePhoto);
    }

    public void onInitialize(final Object obj) {
        super.onInitialize(obj);
        new RxPermissions(getWebViewFragment().getActivity()).request(PickImagePlugin.CAMERA).subscribe(new Observer<Boolean>() {
            public void onComplete() {
            }

            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
            }

            public void onNext(Boolean bool) {
                int i = 0;
                if (bool.booleanValue() == null) {
                    Toast.makeText(CameraView.this.getContext(), "请打开相机权限", 0).show();
                } else if (CameraView.this.getContext() != null) {
                    bool = obj;
                    bool = bool == null ? new HashMap() : (Map) bool;
                    CameraView.this.scanCode = "scanCode".equals((String) bool.get("mode"));
                    String str = (String) bool.get("device-position");
                    String str2 = (String) bool.get("flash");
                    bool = "front".equals(str);
                    int numberOfCameras = Camera.getNumberOfCameras();
                    CameraInfo cameraInfo = new CameraInfo();
                    Camera camera = null;
                    while (i < numberOfCameras) {
                        Camera.getCameraInfo(i, cameraInfo);
                        if (cameraInfo.facing == bool) {
                            camera = Camera.open(i);
                            break;
                        }
                        i++;
                    }
                    if (camera == null) {
                        Log.i("CameraView", "No camera found!");
                        return;
                    }
                    bool = camera.getParameters();
                    bool.setFocusMode("continuous-video");
                    camera.setParameters(bool);
                    camera.setDisplayOrientation(90);
                    bool = CameraView.this;
                    bool.cameraPreview = new CameraPreview(bool.getContext(), camera);
                    CameraView.this.cameraPreview.setLayoutParams(new LayoutParams(-1, -1));
                    bool = CameraView.this;
                    bool.addView(bool.cameraPreview);
                    bool = CameraView.this;
                    if (bool.scanCode) {
                        bool.startScan();
                        bool = CameraView.this;
                        bool.cameraPreview.mCamera.setPreviewCallback(bool.previewCallback);
                        bool = new LayoutParams(-1, -1);
                        RelativeLayout relativeLayout = CameraView.this;
                        relativeLayout.coverView = new CoverView(relativeLayout.getContext());
                        CameraView.this.coverView.setLayoutParams(bool);
                        bool = CameraView.this;
                        bool.addView(bool.coverView);
                    }
                }
            }
        });
    }

    public void onDestroy() {
        super.onDestroy();
        CameraPreview cameraPreview = this.cameraPreview;
        if (cameraPreview != null) {
            cameraPreview.mCamera.stopPreview();
        }
        if (this.scanCode) {
            stopScan();
        }
    }
}
