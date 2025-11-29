package androidx.camera.view;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.TextureView;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.camera.core.MeteringPointFactory;

/* loaded from: classes.dex */
public class TextureViewMeteringPointFactory extends MeteringPointFactory {
    private final TextureView mTextureView;

    public TextureViewMeteringPointFactory(@NonNull TextureView textureView) {
        this.mTextureView = textureView;
    }

    @Override // androidx.camera.core.MeteringPointFactory
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected PointF convertPoint(float f, float f2) {
        Matrix matrix = new Matrix();
        this.mTextureView.getTransform(matrix);
        Matrix matrix2 = new Matrix();
        matrix.invert(matrix2);
        float[] fArr = {f, f2};
        matrix2.mapPoints(fArr);
        float[] fArr2 = new float[16];
        this.mTextureView.getSurfaceTexture().getTransformMatrix(fArr2);
        Matrix glMatrixToGraphicsMatrix = glMatrixToGraphicsMatrix(fArr2);
        float[] fArr3 = {fArr[0] / this.mTextureView.getWidth(), (this.mTextureView.getHeight() - fArr[1]) / this.mTextureView.getHeight()};
        glMatrixToGraphicsMatrix.mapPoints(fArr3);
        return new PointF(fArr3[0], fArr3[1]);
    }

    private Matrix glMatrixToGraphicsMatrix(float[] fArr) {
        float[] fArr2 = {fArr[0], fArr[4], fArr[12], fArr[1], fArr[5], fArr[13], fArr[3], fArr[7], fArr[15]};
        Matrix matrix = new Matrix();
        matrix.setValues(fArr2);
        return matrix;
    }
}
