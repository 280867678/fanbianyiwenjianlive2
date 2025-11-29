package com.yanzhenjie.permission.checker;

import android.content.Context;
import android.hardware.Camera;
import android.hardware.Camera.PreviewCallback;
import android.view.SurfaceHolder;
import android.view.SurfaceHolder.Callback;

class CameraTest implements PermissionTest {
    private static final Callback CALLBACK = new Callback() {
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }

        public void surfaceCreated(SurfaceHolder surfaceHolder) {
        }

        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        }
    };
    private static final PreviewCallback PREVIEW_CALLBACK = new PreviewCallback() {
        public void onPreviewFrame(byte[] bArr, Camera camera) {
        }
    };
    private Context mContext;

    CameraTest(Context context) {
        this.mContext = context;
    }

    public boolean test() throws java.lang.Throwable {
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
        r5 = this;
        r0 = new android.view.SurfaceView;
        r1 = r5.mContext;
        r0.<init>(r1);
        r0 = r0.getHolder();
        r1 = CALLBACK;
        r0.addCallback(r1);
        r1 = 1;
        r2 = 0;
        r3 = android.hardware.Camera.open();	 Catch:{ all -> 0x0037 }
        r4 = r3.getParameters();	 Catch:{ all -> 0x0038 }
        r3.setParameters(r4);	 Catch:{ all -> 0x0038 }
        r3.setPreviewDisplay(r0);	 Catch:{ all -> 0x0038 }
        r0 = PREVIEW_CALLBACK;	 Catch:{ all -> 0x0038 }
        r3.setPreviewCallback(r0);	 Catch:{ all -> 0x0038 }
        r3.startPreview();	 Catch:{ all -> 0x0038 }
        if (r3 == 0) goto L_0x0036;
    L_0x002a:
        r3.stopPreview();
        r3.setPreviewDisplay(r2);
        r3.setPreviewCallback(r2);
        r3.release();
    L_0x0036:
        return r1;
    L_0x0037:
        r3 = r2;
    L_0x0038:
        r0 = r5.mContext;	 Catch:{ all -> 0x0054 }
        r0 = r0.getPackageManager();	 Catch:{ all -> 0x0054 }
        r4 = "android.hardware.camera";	 Catch:{ all -> 0x0054 }
        r0 = r0.hasSystemFeature(r4);	 Catch:{ all -> 0x0054 }
        r0 = r0 ^ r1;
        if (r3 == 0) goto L_0x0053;
    L_0x0047:
        r3.stopPreview();
        r3.setPreviewDisplay(r2);
        r3.setPreviewCallback(r2);
        r3.release();
    L_0x0053:
        return r0;
    L_0x0054:
        r0 = move-exception;
        if (r3 == 0) goto L_0x0063;
    L_0x0057:
        r3.stopPreview();
        r3.setPreviewDisplay(r2);
        r3.setPreviewCallback(r2);
        r3.release();
    L_0x0063:
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yanzhenjie.permission.checker.CameraTest.test():boolean");
    }
}
