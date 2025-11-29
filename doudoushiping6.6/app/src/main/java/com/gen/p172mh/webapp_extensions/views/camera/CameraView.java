package com.gen.p172mh.webapp_extensions.views.camera;

import android.content.Context;
import android.hardware.Camera;
import android.util.Log;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.gen.p172mh.webapp_extensions.plugins.C5313h;
import com.gen.p172mh.webapp_extensions.rxpermission.RxPermissions;
import com.gen.p172mh.webapps.pugins.NativeViewPlugin;
import com.one.cucumber.utils.C10723w;
import com.umeng.socialize.net.dplus.C16398a;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.views.camera.CameraView */
/* loaded from: classes4.dex */
public class CameraView extends NativeViewPlugin.NativeView {

    /* renamed from: b */
    CameraPreview f16086b;

    /* renamed from: c */
    CoverView f16087c;

    /* renamed from: a */
    boolean f16085a = false;

    /* renamed from: f */
    private NativeViewPlugin.NativeView.MethodHandler f16090f = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.camera.CameraView.1
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, final NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (CameraView.this.f16086b != null) {
                CameraView.this.f16086b.f16083a.takePicture(null, null, new Camera.PictureCallback() { // from class: com.gen.mh.webapp_extensions.views.camera.CameraView.1.1
                    @Override // android.hardware.Camera.PictureCallback
                    public void onPictureTaken(byte[] bArr, Camera camera) {
                        File file = new File(CameraView.this.getWebViewFragment().getTempDir().getAbsolutePath() + "/photo_" + new Date().getTime() + C10723w.f36402a);
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            fileOutputStream.write(bArr);
                            fileOutputStream.close();
                            HashMap hashMap = new HashMap();
                            hashMap.put(C16398a.f51290X, true);
                            hashMap.put("tempImagePath", file.getAbsolutePath());
                            methodCallback.run(hashMap);
                        } catch (IOException e) {
                            e.printStackTrace();
                            HashMap hashMap2 = new HashMap();
                            hashMap2.put(C16398a.f51290X, false);
                            hashMap2.put("msg", "Write failed!");
                            methodCallback.run(hashMap2);
                        }
                        CameraView.this.f16086b.f16083a.startPreview();
                    }
                });
            }
        }
    };

    /* renamed from: d */
    String f16088d = null;

    /* renamed from: e */
    Camera.PreviewCallback f16089e = new Camera.PreviewCallback() { // from class: com.gen.mh.webapp_extensions.views.camera.CameraView.2
        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
            Camera.Size previewSize = camera.getParameters().getPreviewSize();
            String scanImage = CameraView.this.scanImage(previewSize.width, previewSize.height, bArr);
            if (scanImage != null && !scanImage.equals(CameraView.this.f16088d)) {
                CameraView.this.f16088d = scanImage;
                HashMap hashMap = new HashMap();
                hashMap.put("type", "scancode");
                hashMap.put("value", scanImage);
                CameraView.this.sendEvent(hashMap, null);
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public native String scanImage(int i, int i2, byte[] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    public native void startScan();

    private native void stopScan();

    public CameraView(Context context) {
        super(context);
        registerMethod("takePhoto", this.f16090f);
    }

    @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView
    public void onInitialize(final Object obj) {
        super.onInitialize(obj);
        new RxPermissions(getWebViewFragment().getActivity()).request(C5313h.f15696b).subscribe(new AbstractC17742ag<Boolean>() { // from class: com.gen.mh.webapp_extensions.views.camera.CameraView.3
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
            }

            /* renamed from: a */
            public void onNext(Boolean bool) {
                int i = 0;
                if (!bool.booleanValue()) {
                    Toast.makeText(CameraView.this.getContext(), "请打开相机权限", 0).show();
                } else if (CameraView.this.getContext() != null) {
                    Object obj2 = obj;
                    Map hashMap = obj2 == null ? new HashMap() : (Map) obj2;
                    CameraView.this.f16085a = "scanCode".equals((String) hashMap.get("mode"));
                    String str = (String) hashMap.get("flash");
                    boolean equals = "front".equals((String) hashMap.get("device-position"));
                    int numberOfCameras = Camera.getNumberOfCameras();
                    Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                    Camera camera = null;
                    while (true) {
                        if (i >= numberOfCameras) {
                            break;
                        }
                        Camera.getCameraInfo(i, cameraInfo);
                        if (cameraInfo.facing == equals) {
                            camera = Camera.open(i);
                            break;
                        }
                        i++;
                    }
                    if (camera == null) {
                        Log.i("CameraView", "No camera found!");
                        return;
                    }
                    Camera.Parameters parameters = camera.getParameters();
                    parameters.setFocusMode("continuous-video");
                    camera.setParameters(parameters);
                    camera.setDisplayOrientation(90);
                    CameraView cameraView = CameraView.this;
                    cameraView.f16086b = new CameraPreview(cameraView.getContext(), camera);
                    CameraView.this.f16086b.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                    CameraView cameraView2 = CameraView.this;
                    cameraView2.addView(cameraView2.f16086b);
                    if (CameraView.this.f16085a) {
                        CameraView.this.startScan();
                        CameraView.this.f16086b.f16083a.setPreviewCallback(CameraView.this.f16089e);
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                        CameraView cameraView3 = CameraView.this;
                        cameraView3.f16087c = new CoverView(cameraView3.getContext());
                        CameraView.this.f16087c.setLayoutParams(layoutParams);
                        CameraView cameraView4 = CameraView.this;
                        cameraView4.addView(cameraView4.f16087c);
                    }
                }
            }
        });
    }

    @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView
    public void onDestroy() {
        super.onDestroy();
        CameraPreview cameraPreview = this.f16086b;
        if (cameraPreview != null) {
            cameraPreview.f16083a.stopPreview();
        }
        if (this.f16085a) {
            stopScan();
        }
    }
}
