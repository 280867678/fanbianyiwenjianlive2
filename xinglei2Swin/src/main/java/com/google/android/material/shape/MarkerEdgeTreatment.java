package com.google.android.material.shape;

import androidx.annotation.NonNull;

public final class MarkerEdgeTreatment extends EdgeTreatment {
    private final float radius;

    boolean forceIntersection() {
        return true;
    }

    public MarkerEdgeTreatment(float f) {
        this.radius = f - 0.001f;
    }

    public void getEdgePath(float f, float f2, float f3, @NonNull ShapePath shapePath) {
        double d = (double) this.radius;
        double sqrt = Math.sqrt(2.0d);
        Double.isNaN(d);
        f = (float) ((d * sqrt) / 2.0d);
        f3 = (float) Math.sqrt(Math.pow((double) this.radius, 2.0d) - Math.pow((double) f, 2.0d));
        float f4 = f2 - f;
        sqrt = (double) this.radius;
        double sqrt2 = Math.sqrt(2.0d);
        Double.isNaN(sqrt);
        sqrt *= sqrt2;
        sqrt2 = (double) this.radius;
        Double.isNaN(sqrt2);
        shapePath.reset(f4, ((float) (-(sqrt - sqrt2))) + f3);
        d = (double) this.radius;
        sqrt = Math.sqrt(2.0d);
        Double.isNaN(d);
        d *= sqrt;
        sqrt = (double) this.radius;
        Double.isNaN(sqrt);
        shapePath.lineTo(f2, (float) (-(d - sqrt)));
        f2 += f;
        d = (double) this.radius;
        double sqrt3 = Math.sqrt(2.0d);
        Double.isNaN(d);
        d *= sqrt3;
        sqrt3 = (double) this.radius;
        Double.isNaN(sqrt3);
        shapePath.lineTo(f2, ((float) (-(d - sqrt3))) + f3);
    }
}
