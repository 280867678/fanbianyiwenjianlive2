package p063c.p118i.p119a.p166b.p168m;

import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;

/* renamed from: c.i.a.b.m.f */
/* loaded from: classes.dex */
public class C2565f extends Property<ImageView, Matrix> {

    /* renamed from: a */
    private final Matrix f11739a = new Matrix();

    public C2565f() {
        super(Matrix.class, "imageMatrixProperty");
    }

    @Override // android.util.Property
    /* renamed from: a */
    public Matrix get(ImageView imageView) {
        this.f11739a.set(imageView.getImageMatrix());
        return this.f11739a;
    }

    @Override // android.util.Property
    /* renamed from: b */
    public void set(ImageView imageView, Matrix matrix) {
        imageView.setImageMatrix(matrix);
    }
}
