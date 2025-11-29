package p063c.p120j.p121a.p168b.p170m;

import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;

/* renamed from: c.j.a.b.m.f */
/* loaded from: classes.dex */
public class C2589f extends Property<ImageView, Matrix> {

    /* renamed from: a */
    private final Matrix f11767a = new Matrix();

    public C2589f() {
        super(Matrix.class, "imageMatrixProperty");
    }

    @Override // android.util.Property
    /* renamed from: a */
    public Matrix get(ImageView imageView) {
        this.f11767a.set(imageView.getImageMatrix());
        return this.f11767a;
    }

    @Override // android.util.Property
    /* renamed from: b */
    public void set(ImageView imageView, Matrix matrix) {
        imageView.setImageMatrix(matrix);
    }
}
