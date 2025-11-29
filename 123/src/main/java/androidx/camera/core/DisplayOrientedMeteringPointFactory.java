package androidx.camera.core;

import android.graphics.PointF;
import android.view.Display;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.camera.core.impl.CameraInfoInternal;

public final class DisplayOrientedMeteringPointFactory extends MeteringPointFactory {
    @NonNull
    private final CameraInfoInternal mCameraInfo;
    private final CameraSelector mCameraSelector;
    @NonNull
    private final Display mDisplay;
    private final float mHeight;
    private final float mWidth;

    public DisplayOrientedMeteringPointFactory(@NonNull Display display, @NonNull CameraSelector cameraSelector, float f, float f2) {
        this.mWidth = f;
        this.mHeight = f2;
        this.mCameraSelector = cameraSelector;
        this.mDisplay = display;
        try {
            this.mCameraInfo = CameraX.getCameraWithCameraSelector(this.mCameraSelector).getCameraInfoInternal();
        } catch (Display display2) {
            throw new IllegalArgumentException("Unable to get camera id for the CameraSelector.", display2);
        }
    }

    @Nullable
    private Integer getLensFacing() {
        return this.mCameraInfo.getLensFacing();
    }

    @NonNull
    @RestrictTo({Scope.LIBRARY_GROUP})
    protected PointF convertPoint(float f, float f2) {
        float f3 = this.mWidth;
        float f4 = this.mHeight;
        Integer lensFacing = getLensFacing();
        boolean z = lensFacing != null && lensFacing.intValue() == 0;
        int relativeCameraOrientation = getRelativeCameraOrientation(z);
        if (relativeCameraOrientation != 90) {
            if (relativeCameraOrientation != 270) {
                float f5 = f2;
                f2 = f;
                f = f5;
                float f6 = f4;
                f4 = f3;
                f3 = f6;
            }
        }
        if (relativeCameraOrientation != 90) {
            if (relativeCameraOrientation != 180) {
                if (relativeCameraOrientation == 270) {
                    f2 = f4 - f2;
                }
                if (z) {
                    f2 = f4 - f2;
                }
                return new PointF(f2 / f4, f / f3);
            }
            f2 = f4 - f2;
        }
        f = f3 - f;
        if (z) {
            f2 = f4 - f2;
        }
        return new PointF(f2 / f4, f / f3);
    }

    private int getRelativeCameraOrientation(boolean r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:37)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:306)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler$1.run(JadxDecompiler.java:199)
*/
        /*
        r2 = this;
        r0 = r2.mDisplay;	 Catch:{ Exception -> 0x0013 }
        r0 = r0.getRotation();	 Catch:{ Exception -> 0x0013 }
        r1 = r2.mCameraInfo;	 Catch:{ Exception -> 0x0013 }
        r0 = r1.getSensorRotationDegrees(r0);	 Catch:{ Exception -> 0x0013 }
        if (r3 == 0) goto L_0x0014;	 Catch:{ Exception -> 0x0013 }
    L_0x000e:
        r3 = 360 - r0;	 Catch:{ Exception -> 0x0013 }
        r0 = r3 % 360;	 Catch:{ Exception -> 0x0013 }
        goto L_0x0014;
    L_0x0013:
        r0 = 0;
    L_0x0014:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.DisplayOrientedMeteringPointFactory.getRelativeCameraOrientation(boolean):int");
    }
}
