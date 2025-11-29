package com.gen.p172mh.webapp_extensions.views.camera;

import android.content.Context;
import android.hardware.Camera;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import java.io.IOException;

/* renamed from: com.gen.mh.webapp_extensions.views.camera.CameraPreview */
/* loaded from: classes4.dex */
public class CameraPreview extends SurfaceView implements SurfaceHolder.Callback {

    /* renamed from: a */
    public Camera f16083a;

    /* renamed from: b */
    private SurfaceHolder f16084b = getHolder();

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
    }

    public CameraPreview(Context context, Camera camera) {
        super(context);
        this.f16083a = camera;
        this.f16084b.addCallback(this);
        this.f16084b.setType(3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        try {
            this.f16083a.setPreviewDisplay(surfaceHolder);
            this.f16083a.startPreview();
        } catch (IOException e) {
            Log.d("CameraView", "Error setting camera preview: " + e.getMessage());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (this.f16084b.getSurface() != null) {
            try {
                this.f16083a.stopPreview();
            } catch (Exception unused) {
            }
            try {
                this.f16083a.setPreviewDisplay(this.f16084b);
                this.f16083a.startPreview();
            } catch (Exception e) {
                Log.d("CameraView", "Error starting camera preview: " + e.getMessage());
            }
        }
    }
}
