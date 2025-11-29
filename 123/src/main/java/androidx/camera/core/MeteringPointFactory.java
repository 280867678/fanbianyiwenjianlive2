package androidx.camera.core;

import android.graphics.PointF;
import android.util.Rational;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;

public abstract class MeteringPointFactory {
    @Nullable
    private Rational mSurfaceAspectRatio;

    public static float getDefaultPointSize() {
        return 0.15f;
    }

    @NonNull
    @RestrictTo({Scope.LIBRARY_GROUP})
    protected abstract PointF convertPoint(float f, float f2);

    @RestrictTo({Scope.LIBRARY_GROUP})
    public MeteringPointFactory() {
        this(null);
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public MeteringPointFactory(@Nullable Rational rational) {
        this.mSurfaceAspectRatio = rational;
    }

    @NonNull
    public final MeteringPoint createPoint(float f, float f2) {
        return createPoint(f, f2, getDefaultPointSize());
    }

    @NonNull
    public final MeteringPoint createPoint(float f, float f2, float f3) {
        f = convertPoint(f, f2);
        return new MeteringPoint(f.x, f.y, f3, this.mSurfaceAspectRatio);
    }
}
