package androidx.core.app;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.core.app.s */
/* loaded from: classes.dex */
public abstract class SharedElementCallback {

    /* renamed from: b */
    private static final int f4617b = 1048576;

    /* renamed from: c */
    private static final String f4618c = "sharedElement:snapshot:bitmap";

    /* renamed from: d */
    private static final String f4619d = "sharedElement:snapshot:imageScaleType";

    /* renamed from: e */
    private static final String f4620e = "sharedElement:snapshot:imageMatrix";

    /* renamed from: a */
    private Matrix f4621a;

    /* compiled from: SharedElementCallback.java */
    /* renamed from: androidx.core.app.s$a */
    /* loaded from: classes.dex */
    public interface AbstractC0500a {
        /* renamed from: a */
        void mo39794a();
    }

    /* renamed from: a */
    public void m39799a(List<View> list) {
    }

    /* renamed from: a */
    public void m39797a(List<String> list, List<View> list2, List<View> list3) {
    }

    /* renamed from: a */
    public void m39796a(List<String> list, Map<String, View> map) {
    }

    /* renamed from: b */
    public void m39795b(List<String> list, List<View> list2, List<View> list3) {
    }

    /* renamed from: a */
    public Parcelable m39800a(View view, Matrix matrix, RectF rectF) {
        Bitmap a;
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            Drawable drawable = imageView.getDrawable();
            Drawable background = imageView.getBackground();
            if (!(drawable == null || background != null || (a = m39801a(drawable)) == null)) {
                Bundle bundle = new Bundle();
                bundle.putParcelable(f4618c, a);
                bundle.putString(f4619d, imageView.getScaleType().toString());
                if (imageView.getScaleType() == ImageView.ScaleType.MATRIX) {
                    float[] fArr = new float[9];
                    imageView.getImageMatrix().getValues(fArr);
                    bundle.putFloatArray(f4620e, fArr);
                }
                return bundle;
            }
        }
        int round = Math.round(rectF.width());
        int round2 = Math.round(rectF.height());
        if (round <= 0 || round2 <= 0) {
            return null;
        }
        float min = Math.min(1.0f, 1048576.0f / (round * round2));
        int i = (int) (round * min);
        int i2 = (int) (round2 * min);
        if (this.f4621a == null) {
            this.f4621a = new Matrix();
        }
        this.f4621a.set(matrix);
        this.f4621a.postTranslate(-rectF.left, -rectF.top);
        this.f4621a.postScale(min, min);
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.concat(this.f4621a);
        view.draw(canvas);
        return createBitmap;
    }

    /* renamed from: a */
    private static Bitmap m39801a(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return null;
        }
        float min = Math.min(1.0f, 1048576.0f / (intrinsicWidth * intrinsicHeight));
        if ((drawable instanceof BitmapDrawable) && min == 1.0f) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int i = (int) (intrinsicWidth * min);
        int i2 = (int) (intrinsicHeight * min);
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Rect bounds = drawable.getBounds();
        int i3 = bounds.left;
        int i4 = bounds.top;
        int i5 = bounds.right;
        int i6 = bounds.bottom;
        drawable.setBounds(0, 0, i, i2);
        drawable.draw(canvas);
        drawable.setBounds(i3, i4, i5, i6);
        return createBitmap;
    }

    /* renamed from: a */
    public View m39802a(Context context, Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            Bitmap bitmap = (Bitmap) bundle.getParcelable(f4618c);
            if (bitmap == null) {
                return null;
            }
            ImageView imageView = new ImageView(context);
            imageView.setImageBitmap(bitmap);
            imageView.setScaleType(ImageView.ScaleType.valueOf(bundle.getString(f4619d)));
            if (imageView.getScaleType() != ImageView.ScaleType.MATRIX) {
                return imageView;
            }
            float[] floatArray = bundle.getFloatArray(f4620e);
            Matrix matrix = new Matrix();
            matrix.setValues(floatArray);
            imageView.setImageMatrix(matrix);
            return imageView;
        } else if (!(parcelable instanceof Bitmap)) {
            return null;
        } else {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageBitmap((Bitmap) parcelable);
            return imageView2;
        }
    }

    /* renamed from: a */
    public void m39798a(List<String> list, List<View> list2, AbstractC0500a aVar) {
        aVar.mo39794a();
    }
}
