package com.google.android.material.bottomappbar;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import com.google.android.material.shape.EdgeTreatment;
import com.google.android.material.shape.ShapePath;

public class BottomAppBarTopEdgeTreatment extends EdgeTreatment implements Cloneable {
    private static final int ANGLE_LEFT = 180;
    private static final int ANGLE_UP = 270;
    private static final int ARC_HALF = 180;
    private static final int ARC_QUARTER = 90;
    private float cradleVerticalOffset;
    private float fabDiameter;
    private float fabMargin;
    private float horizontalOffset = 0.0f;
    private float roundedCornerRadius;

    public BottomAppBarTopEdgeTreatment(float f, float f2, float f3) {
        this.fabMargin = f;
        this.roundedCornerRadius = f2;
        setCradleVerticalOffset(f3);
    }

    public void getEdgePath(float f, float f2, float f3, @NonNull ShapePath shapePath) {
        float f4 = f;
        ShapePath shapePath2 = shapePath;
        float f5 = this.fabDiameter;
        if (f5 == 0.0f) {
            shapePath2.lineTo(f4, 0.0f);
            return;
        }
        float f6 = ((r0.fabMargin * 2.0f) + f5) / 2.0f;
        float f7 = f3 * r0.roundedCornerRadius;
        float f8 = f2 + r0.horizontalOffset;
        float f9 = (r0.cradleVerticalOffset * f3) + ((1.0f - f3) * f6);
        if (f9 / f6 >= 1.0f) {
            shapePath2.lineTo(f4, 0.0f);
            return;
        }
        f5 = f6 + f7;
        float f10 = f9 + f7;
        f5 = (float) Math.sqrt((double) ((f5 * f5) - (f10 * f10)));
        float f11 = f8 - f5;
        float f12 = f8 + f5;
        float toDegrees = (float) Math.toDegrees(Math.atan((double) (f5 / f10)));
        float f13 = 90.0f - toDegrees;
        shapePath2.lineTo(f11, 0.0f);
        float f14 = f7 * 2.0f;
        ShapePath shapePath3 = shapePath;
        float f15 = toDegrees;
        shapePath3.addArc(f11 - f7, 0.0f, f11 + f7, f14, 270.0f, toDegrees);
        shapePath.addArc(f8 - f6, (-f6) - f9, f8 + f6, f6 - f9, 180.0f - f13, (f13 * 2.0f) - 180.0f);
        shapePath.addArc(f12 - f7, 0.0f, f12 + f7, f14, 270.0f - f15, f15);
        shapePath2.lineTo(f4, 0.0f);
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public float getFabDiameter() {
        return this.fabDiameter;
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public void setFabDiameter(float f) {
        this.fabDiameter = f;
    }

    void setHorizontalOffset(float f) {
        this.horizontalOffset = f;
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public float getHorizontalOffset() {
        return this.horizontalOffset;
    }

    float getCradleVerticalOffset() {
        return this.cradleVerticalOffset;
    }

    void setCradleVerticalOffset(@FloatRange(from = 0.0d) float f) {
        if (f >= 0.0f) {
            this.cradleVerticalOffset = f;
            return;
        }
        throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
    }

    float getFabCradleMargin() {
        return this.fabMargin;
    }

    void setFabCradleMargin(float f) {
        this.fabMargin = f;
    }

    float getFabCradleRoundedCornerRadius() {
        return this.roundedCornerRadius;
    }

    void setFabCradleRoundedCornerRadius(float f) {
        this.roundedCornerRadius = f;
    }
}
