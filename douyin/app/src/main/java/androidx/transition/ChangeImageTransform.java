package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.transition.v;
import java.util.Map;

/* loaded from: classes.dex */
public class ChangeImageTransform extends Transition {
    private static final String k1 = "android:changeImageTransform:matrix";
    private static final String l1 = "android:changeImageTransform:bounds";
    private static final String[] m1 = {k1, l1};
    private static final TypeEvaluator<Matrix> n1 = new a();
    private static final Property<ImageView, Matrix> o1 = new b(Matrix.class, "animatedTransform");

    /* loaded from: classes.dex */
    static class a implements TypeEvaluator<Matrix> {
        a() {
        }

        /* renamed from: a */
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            return null;
        }
    }

    /* loaded from: classes.dex */
    static class b extends Property<ImageView, Matrix> {
        b(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Matrix get(ImageView imageView) {
            return null;
        }

        /* renamed from: a */
        public void set(ImageView imageView, Matrix matrix) {
            i.a(imageView, matrix);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f1966a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f1966a[ImageView.ScaleType.FIT_XY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1966a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public ChangeImageTransform() {
    }

    private static Matrix b(ImageView imageView) {
        int i = c.f1966a[imageView.getScaleType().ordinal()];
        if (i == 1) {
            return d(imageView);
        }
        if (i != 2) {
            return new Matrix(imageView.getImageMatrix());
        }
        return a(imageView);
    }

    private void d(w wVar) {
        View view = wVar.f2070b;
        if ((view instanceof ImageView) && view.getVisibility() == 0) {
            ImageView imageView = (ImageView) view;
            if (imageView.getDrawable() != null) {
                Map<String, Object> map = wVar.f2069a;
                map.put(l1, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
                map.put(k1, b(imageView));
            }
        }
    }

    @Override // androidx.transition.Transition
    public void a(@NonNull w wVar) {
        d(wVar);
    }

    @Override // androidx.transition.Transition
    public void c(@NonNull w wVar) {
        d(wVar);
    }

    @Override // androidx.transition.Transition
    public String[] p() {
        return m1;
    }

    public ChangeImageTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private ObjectAnimator c(ImageView imageView) {
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) o1, (TypeEvaluator) n1, (Object[]) new Matrix[]{null, null});
    }

    @Override // androidx.transition.Transition
    public Animator a(@NonNull ViewGroup viewGroup, w wVar, w wVar2) {
        ObjectAnimator objectAnimator;
        if (!(wVar == null || wVar2 == null)) {
            Rect rect = (Rect) wVar.f2069a.get(l1);
            Rect rect2 = (Rect) wVar2.f2069a.get(l1);
            if (!(rect == null || rect2 == null)) {
                Matrix matrix = (Matrix) wVar.f2069a.get(k1);
                Matrix matrix2 = (Matrix) wVar2.f2069a.get(k1);
                boolean z = (matrix == null && matrix2 == null) || (matrix != null && matrix.equals(matrix2));
                if (rect.equals(rect2) && z) {
                    return null;
                }
                ImageView imageView = (ImageView) wVar2.f2070b;
                Drawable drawable = imageView.getDrawable();
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                i.a(imageView);
                if (intrinsicWidth == 0 || intrinsicHeight == 0) {
                    objectAnimator = c(imageView);
                } else {
                    if (matrix == null) {
                        matrix = j.f2009a;
                    }
                    if (matrix2 == null) {
                        matrix2 = j.f2009a;
                    }
                    o1.set(imageView, matrix);
                    objectAnimator = a(imageView, matrix, matrix2);
                }
                i.a(imageView, objectAnimator);
                return objectAnimator;
            }
        }
        return null;
    }

    private static Matrix d(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        Matrix matrix = new Matrix();
        matrix.postScale(imageView.getWidth() / drawable.getIntrinsicWidth(), imageView.getHeight() / drawable.getIntrinsicHeight());
        return matrix;
    }

    private ObjectAnimator a(ImageView imageView, Matrix matrix, Matrix matrix2) {
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) o1, (TypeEvaluator) new v.a(), (Object[]) new Matrix[]{matrix, matrix2});
    }

    private static Matrix a(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        float width = imageView.getWidth();
        float f = intrinsicWidth;
        int intrinsicHeight = drawable.getIntrinsicHeight();
        float height = imageView.getHeight();
        float f2 = intrinsicHeight;
        float max = Math.max(width / f, height / f2);
        int round = Math.round((width - (f * max)) / 2.0f);
        int round2 = Math.round((height - (f2 * max)) / 2.0f);
        Matrix matrix = new Matrix();
        matrix.postScale(max, max);
        matrix.postTranslate(round, round2);
        return matrix;
    }
}
