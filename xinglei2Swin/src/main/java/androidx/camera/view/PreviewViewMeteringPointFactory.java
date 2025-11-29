package androidx.camera.view;

import android.graphics.Point;
import android.graphics.PointF;
import android.util.Size;
import android.view.Display;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.DisplayOrientedMeteringPointFactory;
import androidx.camera.core.MeteringPointFactory;
import androidx.camera.view.PreviewView.ScaleType;

class PreviewViewMeteringPointFactory extends MeteringPointFactory {
    private DisplayOrientedMeteringPointFactory mDisplayOrientedMeteringPointFactory;
    private float mFactoryHeight;
    private float mFactoryWidth;
    private final boolean mIsValid;
    private final ScaleType mScaleType;
    private final float mViewHeight;
    private final float mViewWidth;

    PreviewViewMeteringPointFactory(@NonNull Display display, @NonNull CameraSelector cameraSelector, @Nullable Size size, @NonNull ScaleType scaleType, int i, int i2) {
        i = (float) i;
        this.mViewWidth = i;
        i2 = (float) i2;
        this.mViewHeight = i2;
        this.mScaleType = scaleType;
        if (size != null && this.mViewWidth > 0.0f) {
            if (this.mViewHeight > 0.0f) {
                int height;
                ScaleType scaleType2;
                boolean z = true;
                this.mIsValid = true;
                if (isNaturalPortrait(display)) {
                    if (display.getRotation() != 0) {
                        if (display.getRotation() == 2) {
                        }
                    }
                    if (z) {
                        height = size.getHeight();
                        size = size.getWidth();
                    } else {
                        height = size.getWidth();
                        size = size.getHeight();
                    }
                    scaleType2 = this.mScaleType;
                    if (!(scaleType2 == ScaleType.FILL_CENTER || scaleType2 == ScaleType.FILL_START)) {
                        if (scaleType2 == ScaleType.FILL_END) {
                            if (!(scaleType2 == ScaleType.FIT_START || scaleType2 == ScaleType.FIT_CENTER)) {
                                if (scaleType2 != ScaleType.FIT_END) {
                                    cameraSelector = new StringBuilder();
                                    cameraSelector.append("Unknown scale type ");
                                    cameraSelector.append(scaleType);
                                    throw new IllegalArgumentException(cameraSelector.toString());
                                }
                            }
                            scaleType = Math.min(i / ((float) height), i2 / ((float) size));
                            this.mFactoryWidth = ((float) height) * scaleType;
                            this.mFactoryHeight = ((float) size) * scaleType;
                            this.mDisplayOrientedMeteringPointFactory = new DisplayOrientedMeteringPointFactory(display, cameraSelector, this.mFactoryWidth, this.mFactoryHeight);
                            return;
                        }
                    }
                    scaleType = Math.max(i / ((float) height), i2 / ((float) size));
                    this.mFactoryWidth = ((float) height) * scaleType;
                    this.mFactoryHeight = ((float) size) * scaleType;
                    this.mDisplayOrientedMeteringPointFactory = new DisplayOrientedMeteringPointFactory(display, cameraSelector, this.mFactoryWidth, this.mFactoryHeight);
                    return;
                }
                if (display.getRotation() != 1) {
                    if (display.getRotation() == 3) {
                    }
                }
                if (z) {
                    height = size.getWidth();
                    size = size.getHeight();
                } else {
                    height = size.getHeight();
                    size = size.getWidth();
                }
                scaleType2 = this.mScaleType;
                if (scaleType2 == ScaleType.FILL_END) {
                    scaleType = Math.max(i / ((float) height), i2 / ((float) size));
                    this.mFactoryWidth = ((float) height) * scaleType;
                    this.mFactoryHeight = ((float) size) * scaleType;
                    this.mDisplayOrientedMeteringPointFactory = new DisplayOrientedMeteringPointFactory(display, cameraSelector, this.mFactoryWidth, this.mFactoryHeight);
                    return;
                } else if (scaleType2 != ScaleType.FIT_END) {
                    cameraSelector = new StringBuilder();
                    cameraSelector.append("Unknown scale type ");
                    cameraSelector.append(scaleType);
                    throw new IllegalArgumentException(cameraSelector.toString());
                } else {
                    scaleType = Math.min(i / ((float) height), i2 / ((float) size));
                    this.mFactoryWidth = ((float) height) * scaleType;
                    this.mFactoryHeight = ((float) size) * scaleType;
                    this.mDisplayOrientedMeteringPointFactory = new DisplayOrientedMeteringPointFactory(display, cameraSelector, this.mFactoryWidth, this.mFactoryHeight);
                    return;
                }
                z = false;
                if (z) {
                    height = size.getHeight();
                    size = size.getWidth();
                } else {
                    height = size.getWidth();
                    size = size.getHeight();
                }
                scaleType2 = this.mScaleType;
                if (scaleType2 == ScaleType.FILL_END) {
                    scaleType = Math.max(i / ((float) height), i2 / ((float) size));
                    this.mFactoryWidth = ((float) height) * scaleType;
                    this.mFactoryHeight = ((float) size) * scaleType;
                    this.mDisplayOrientedMeteringPointFactory = new DisplayOrientedMeteringPointFactory(display, cameraSelector, this.mFactoryWidth, this.mFactoryHeight);
                    return;
                } else if (scaleType2 != ScaleType.FIT_END) {
                    scaleType = Math.min(i / ((float) height), i2 / ((float) size));
                    this.mFactoryWidth = ((float) height) * scaleType;
                    this.mFactoryHeight = ((float) size) * scaleType;
                    this.mDisplayOrientedMeteringPointFactory = new DisplayOrientedMeteringPointFactory(display, cameraSelector, this.mFactoryWidth, this.mFactoryHeight);
                    return;
                } else {
                    cameraSelector = new StringBuilder();
                    cameraSelector.append("Unknown scale type ");
                    cameraSelector.append(scaleType);
                    throw new IllegalArgumentException(cameraSelector.toString());
                }
            }
        }
        this.mIsValid = false;
    }

    @NonNull
    protected PointF convertPoint(float f, float f2) {
        if (!this.mIsValid) {
            return new PointF(2.0f, 2.0f);
        }
        float f3;
        ScaleType scaleType = this.mScaleType;
        float f4 = 0.0f;
        if (scaleType != ScaleType.FILL_START) {
            if (scaleType != ScaleType.FIT_START) {
                if (scaleType != ScaleType.FILL_CENTER) {
                    if (scaleType != ScaleType.FIT_CENTER) {
                        if (scaleType == ScaleType.FILL_END || scaleType == ScaleType.FIT_END) {
                            f4 = this.mFactoryWidth - this.mViewWidth;
                            f3 = this.mFactoryHeight - this.mViewHeight;
                            f = this.mDisplayOrientedMeteringPointFactory.createPoint(f + f4, f2 + f3);
                            return new PointF(f.getX(), f.getY());
                        }
                    }
                }
                f4 = (this.mFactoryWidth - this.mViewWidth) / 2.0f;
                f3 = (this.mFactoryHeight - this.mViewHeight) / 2.0f;
                f = this.mDisplayOrientedMeteringPointFactory.createPoint(f + f4, f2 + f3);
                return new PointF(f.getX(), f.getY());
            }
        }
        f3 = 0.0f;
        f = this.mDisplayOrientedMeteringPointFactory.createPoint(f + f4, f2 + f3);
        return new PointF(f.getX(), f.getY());
    }

    private boolean isNaturalPortrait(Display display) {
        Point point = new Point();
        display.getRealSize(point);
        display = display.getRotation();
        int i = point.x;
        int i2 = point.y;
        if ((display == null || display == 2) && i < i2) {
            return true;
        }
        return (display == 1 || display == 3) && i >= i2;
    }
}
