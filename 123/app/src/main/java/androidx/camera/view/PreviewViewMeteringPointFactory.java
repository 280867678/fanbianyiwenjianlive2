package androidx.camera.view;

import android.graphics.Point;
import android.graphics.PointF;
import android.util.Size;
import android.view.Display;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.DisplayOrientedMeteringPointFactory;
import androidx.camera.core.MeteringPoint;
import androidx.camera.core.MeteringPointFactory;
import androidx.camera.view.PreviewView;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class PreviewViewMeteringPointFactory extends MeteringPointFactory {
    private DisplayOrientedMeteringPointFactory mDisplayOrientedMeteringPointFactory;
    private float mFactoryHeight;
    private float mFactoryWidth;
    private final boolean mIsValid;
    private final PreviewView.ScaleType mScaleType;
    private final float mViewHeight;
    private final float mViewWidth;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PreviewViewMeteringPointFactory(@NonNull Display display, @NonNull CameraSelector cameraSelector, @Nullable Size size, @NonNull PreviewView.ScaleType scaleType, int i, int i2) {
        int i3;
        int i4;
        float f;
        float f2 = i;
        this.mViewWidth = f2;
        float f3 = i2;
        this.mViewHeight = f3;
        this.mScaleType = scaleType;
        if (size == null || this.mViewWidth <= 0.0f || this.mViewHeight <= 0.0f) {
            this.mIsValid = false;
            return;
        }
        boolean z = true;
        this.mIsValid = true;
        if (!isNaturalPortrait(display) ? !(display.getRotation() == 1 || display.getRotation() == 3) : !(display.getRotation() == 0 || display.getRotation() == 2)) {
            z = false;
        }
        if (z) {
            i4 = size.getHeight();
            i3 = size.getWidth();
        } else {
            i4 = size.getWidth();
            i3 = size.getHeight();
        }
        PreviewView.ScaleType scaleType2 = this.mScaleType;
        if (scaleType2 == PreviewView.ScaleType.FILL_CENTER || scaleType2 == PreviewView.ScaleType.FILL_START || scaleType2 == PreviewView.ScaleType.FILL_END) {
            f = Math.max(f2 / i4, f3 / i3);
        } else if (scaleType2 == PreviewView.ScaleType.FIT_START || scaleType2 == PreviewView.ScaleType.FIT_CENTER || scaleType2 == PreviewView.ScaleType.FIT_END) {
            f = Math.min(f2 / i4, f3 / i3);
        } else {
            throw new IllegalArgumentException("Unknown scale type " + scaleType);
        }
        this.mFactoryWidth = i4 * f;
        this.mFactoryHeight = i3 * f;
        this.mDisplayOrientedMeteringPointFactory = new DisplayOrientedMeteringPointFactory(display, cameraSelector, this.mFactoryWidth, this.mFactoryHeight);
    }

    @Override // androidx.camera.core.MeteringPointFactory
    @NonNull
    protected PointF convertPoint(float f, float f2) {
        float f3;
        if (!this.mIsValid) {
            return new PointF(2.0f, 2.0f);
        }
        PreviewView.ScaleType scaleType = this.mScaleType;
        float f4 = 0.0f;
        if (!(scaleType == PreviewView.ScaleType.FILL_START || scaleType == PreviewView.ScaleType.FIT_START)) {
            if (scaleType == PreviewView.ScaleType.FILL_CENTER || scaleType == PreviewView.ScaleType.FIT_CENTER) {
                f4 = (this.mFactoryWidth - this.mViewWidth) / 2.0f;
                f3 = (this.mFactoryHeight - this.mViewHeight) / 2.0f;
            } else if (scaleType == PreviewView.ScaleType.FILL_END || scaleType == PreviewView.ScaleType.FIT_END) {
                f4 = this.mFactoryWidth - this.mViewWidth;
                f3 = this.mFactoryHeight - this.mViewHeight;
            }
            float f5 = f2 + f3;
            MeteringPoint createPoint = this.mDisplayOrientedMeteringPointFactory.createPoint(f + f4, f5);
            return new PointF(createPoint.getX(), createPoint.getY());
        }
        f3 = 0.0f;
        float f52 = f2 + f3;
        MeteringPoint createPoint2 = this.mDisplayOrientedMeteringPointFactory.createPoint(f + f4, f52);
        return new PointF(createPoint2.getX(), createPoint2.getY());
    }

    private boolean isNaturalPortrait(Display display) {
        Point point = new Point();
        display.getRealSize(point);
        int rotation = display.getRotation();
        int i = point.x;
        int i2 = point.y;
        if ((rotation == 0 || rotation == 2) && i < i2) {
            return true;
        }
        return (rotation == 1 || rotation == 3) && i >= i2;
    }
}
