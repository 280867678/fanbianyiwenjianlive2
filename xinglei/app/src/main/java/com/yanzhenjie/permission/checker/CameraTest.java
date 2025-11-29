package com.yanzhenjie.permission.checker;

import android.content.Context;
import android.hardware.Camera;
import android.view.SurfaceHolder;

/* loaded from: classes14.dex */
class CameraTest implements PermissionTest {
    private Context mContext;
    private static final Camera.PreviewCallback PREVIEW_CALLBACK = new Camera.PreviewCallback() { // from class: com.yanzhenjie.permission.checker.CameraTest.1
        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
        }
    };
    private static final SurfaceHolder.Callback CALLBACK = new SurfaceHolder.Callback() { // from class: com.yanzhenjie.permission.checker.CameraTest.2
        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public CameraTest(Context context) {
        this.mContext = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.hardware.Camera$PreviewCallback, android.view.SurfaceHolder] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // com.yanzhenjie.permission.checker.PermissionTest
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean test() throws java.lang.Throwable {
        /*
            r5 = this;
            android.view.SurfaceView r0 = new android.view.SurfaceView
            android.content.Context r1 = r5.mContext
            r0.<init>(r1)
            android.view.SurfaceHolder r0 = r0.getHolder()
            android.view.SurfaceHolder$Callback r1 = com.yanzhenjie.permission.checker.CameraTest.CALLBACK
            r0.addCallback(r1)
            r1 = 1
            r2 = 0
            android.hardware.Camera r3 = android.hardware.Camera.open()     // Catch: all -> 0x0037
            android.hardware.Camera$Parameters r4 = r3.getParameters()     // Catch: all -> 0x0038
            r3.setParameters(r4)     // Catch: all -> 0x0038
            r3.setPreviewDisplay(r0)     // Catch: all -> 0x0038
            android.hardware.Camera$PreviewCallback r0 = com.yanzhenjie.permission.checker.CameraTest.PREVIEW_CALLBACK     // Catch: all -> 0x0038
            r3.setPreviewCallback(r0)     // Catch: all -> 0x0038
            r3.startPreview()     // Catch: all -> 0x0038
            if (r3 == 0) goto L_0x0036
            r3.stopPreview()
            r3.setPreviewDisplay(r2)
            r3.setPreviewCallback(r2)
            r3.release()
        L_0x0036:
            return r1
        L_0x0037:
            r3 = r2
        L_0x0038:
            android.content.Context r0 = r5.mContext     // Catch: all -> 0x0054
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: all -> 0x0054
            java.lang.String r4 = "android.hardware.camera"
            boolean r0 = r0.hasSystemFeature(r4)     // Catch: all -> 0x0054
            r0 = r0 ^ r1
            if (r3 == 0) goto L_0x0053
            r3.stopPreview()
            r3.setPreviewDisplay(r2)
            r3.setPreviewCallback(r2)
            r3.release()
        L_0x0053:
            return r0
        L_0x0054:
            r0 = move-exception
            if (r3 == 0) goto L_0x0063
            r3.stopPreview()
            r3.setPreviewDisplay(r2)
            r3.setPreviewCallback(r2)
            r3.release()
        L_0x0063:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yanzhenjie.permission.checker.CameraTest.test():boolean");
    }
}
