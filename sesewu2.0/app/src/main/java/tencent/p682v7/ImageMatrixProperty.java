package tencent.p682v7;

import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;

/* renamed from: tencent.v7.f */
/* loaded from: classes.dex */
public class ImageMatrixProperty extends Property<ImageView, Matrix> {

    /* renamed from: a */
    public final Matrix f22489a = new Matrix();

    public ImageMatrixProperty() {
        super(Matrix.class, "imageMatrixProperty");
    }

    @Override // android.util.Property
    public Matrix get(ImageView imageView) {
        this.f22489a.set(imageView.getImageMatrix());
        return this.f22489a;
    }

    @Override // android.util.Property
    public void set(ImageView imageView, Matrix matrix) {
        imageView.setImageMatrix(matrix);
    }
}
