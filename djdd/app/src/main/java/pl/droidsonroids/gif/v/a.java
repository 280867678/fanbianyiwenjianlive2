package pl.droidsonroids.gif.v;

import a.b.a.q;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: CornerRadiusTransform.java */
/* loaded from: classes.dex */
public class a implements b {

    /* renamed from: a  reason: collision with root package name */
    private float f13229a;

    /* renamed from: b  reason: collision with root package name */
    private Shader f13230b;

    /* renamed from: c  reason: collision with root package name */
    private final RectF f13231c = new RectF();

    public a(@q(from = 0.0d) float f2) {
        a(f2);
    }

    public void a(@q(from = 0.0d) float f2) {
        float max = Math.max((float) CropImageView.DEFAULT_ASPECT_RATIO, f2);
        if (max != this.f13229a) {
            this.f13229a = max;
            this.f13230b = null;
        }
    }

    @q(from = 0.0d)
    public float a() {
        return this.f13229a;
    }

    @Override // pl.droidsonroids.gif.v.b
    public void a(Rect rect) {
        this.f13231c.set(rect);
        this.f13230b = null;
    }

    @Override // pl.droidsonroids.gif.v.b
    public void a(Canvas canvas, Paint paint, Bitmap bitmap) {
        if (this.f13229a == CropImageView.DEFAULT_ASPECT_RATIO) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f13231c, paint);
            return;
        }
        if (this.f13230b == null) {
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f13230b = new BitmapShader(bitmap, tileMode, tileMode);
            Matrix matrix = new Matrix();
            RectF rectF = this.f13231c;
            matrix.setTranslate(rectF.left, rectF.top);
            matrix.preScale(this.f13231c.width() / bitmap.getWidth(), this.f13231c.height() / bitmap.getHeight());
            this.f13230b.setLocalMatrix(matrix);
        }
        paint.setShader(this.f13230b);
        RectF rectF2 = this.f13231c;
        float f2 = this.f13229a;
        canvas.drawRoundRect(rectF2, f2, f2, paint);
    }
}
