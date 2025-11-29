package p063c.p118i.p119a.p166b.p168m;

import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;

/* renamed from: c.i.a.b.m.f */
/* loaded from: classes.dex */
public class C2547f extends Property<ImageView, Matrix> {

    /* renamed from: a */
    private final Matrix f11733a = new Matrix();

    public C2547f() {
        super(Matrix.class, "imageMatrixProperty");
    }

    @Override // android.util.Property
    /* renamed from: a */
    public Matrix get(ImageView imageView) {
        this.f11733a.set(imageView.getImageMatrix());
        return this.f11733a;
    }

    @Override // android.util.Property
    /* renamed from: b */
    public void set(ImageView imageView, Matrix matrix) {
        imageView.setImageMatrix(matrix);
    }
}
