package androidx.camera.view;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.TextureView;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.camera.core.MeteringPointFactory;

public class TextureViewMeteringPointFactory extends MeteringPointFactory {
    private final TextureView mTextureView;

    public TextureViewMeteringPointFactory(@NonNull TextureView textureView) {
        this.mTextureView = textureView;
    }

    @NonNull
    @RestrictTo({Scope.LIBRARY_GROUP})
    protected PointF convertPoint(float f, float f2) {
        Matrix matrix = new Matrix();
        this.mTextureView.getTransform(matrix);
        Matrix matrix2 = new Matrix();
        matrix.invert(matrix2);
        matrix2.mapPoints(new float[]{f, f2});
        f2 = new float[16];
        this.mTextureView.getSurfaceTexture().getTransformMatrix(f2);
        float[] fArr = new float[]{r2[0] / ((float) this.mTextureView.getWidth()), (((float) this.mTextureView.getHeight()) - r2[1]) / ((float) this.mTextureView.getHeight())};
        glMatrixToGraphicsMatrix(f2).mapPoints(fArr);
        return new PointF(fArr[0], fArr[1]);
    }

    private Matrix glMatrixToGraphicsMatrix(float[] fArr) {
        float[] fArr2 = new float[]{fArr[0], fArr[4], fArr[12], fArr[1], fArr[5], fArr[13], fArr[3], fArr[7], fArr[15]};
        fArr = new Matrix();
        fArr.setValues(fArr2);
        return fArr;
    }
}
