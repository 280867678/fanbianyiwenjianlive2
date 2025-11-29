package android.support.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.transition.C0616ag;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.Map;

/* loaded from: classes3.dex */
public class ChangeImageTransform extends Transition {

    /* renamed from: a */
    private static final String f2399a = "android:changeImageTransform:matrix";

    /* renamed from: b */
    private static final String f2400b = "android:changeImageTransform:bounds";

    /* renamed from: n */
    private static final String[] f2401n = {f2399a, f2400b};

    /* renamed from: o */
    private static final TypeEvaluator<Matrix> f2402o = new TypeEvaluator<Matrix>() { // from class: android.support.transition.ChangeImageTransform.1
        /* renamed from: a */
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            return null;
        }
    };

    /* renamed from: p */
    private static final Property<ImageView, Matrix> f2403p = new Property<ImageView, Matrix>(Matrix.class, "animatedTransform") { // from class: android.support.transition.ChangeImageTransform.2
        /* renamed from: a */
        public Matrix get(ImageView imageView) {
            return null;
        }

        /* renamed from: a */
        public void set(ImageView imageView, Matrix matrix) {
            C0658j.m70554a(imageView, matrix);
        }
    };

    public ChangeImageTransform() {
    }

    public ChangeImageTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: d */
    private void m70845d(C0618ah ahVar) {
        View view = ahVar.f2643b;
        if ((view instanceof ImageView) && view.getVisibility() == 0) {
            ImageView imageView = (ImageView) view;
            if (imageView.getDrawable() != null) {
                Map<String, Object> map = ahVar.f2642a;
                map.put(f2400b, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
                map.put(f2399a, m70847b(imageView));
            }
        }
    }

    @Override // android.support.transition.Transition
    /* renamed from: a */
    public void mo70680a(@AbstractC0208af C0618ah ahVar) {
        m70845d(ahVar);
    }

    @Override // android.support.transition.Transition
    /* renamed from: b */
    public void mo70675b(@AbstractC0208af C0618ah ahVar) {
        m70845d(ahVar);
    }

    @Override // android.support.transition.Transition
    /* renamed from: a */
    public String[] mo70681a() {
        return f2401n;
    }

    @Override // android.support.transition.Transition
    /* renamed from: a */
    public Animator mo70677a(@AbstractC0208af ViewGroup viewGroup, C0618ah ahVar, C0618ah ahVar2) {
        ObjectAnimator objectAnimator;
        if (!(ahVar == null || ahVar2 == null)) {
            Rect rect = (Rect) ahVar.f2642a.get(f2400b);
            Rect rect2 = (Rect) ahVar2.f2642a.get(f2400b);
            if (!(rect == null || rect2 == null)) {
                Matrix matrix = (Matrix) ahVar.f2642a.get(f2399a);
                Matrix matrix2 = (Matrix) ahVar2.f2642a.get(f2399a);
                boolean z = (matrix == null && matrix2 == null) || (matrix != null && matrix.equals(matrix2));
                if (rect.equals(rect2) && z) {
                    return null;
                }
                ImageView imageView = (ImageView) ahVar2.f2643b;
                Drawable drawable = imageView.getDrawable();
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                C0658j.m70556a(imageView);
                if (intrinsicWidth == 0 || intrinsicHeight == 0) {
                    objectAnimator = m70849a(imageView);
                } else {
                    if (matrix == null) {
                        matrix = C0663n.f2717a;
                    }
                    if (matrix2 == null) {
                        matrix2 = C0663n.f2717a;
                    }
                    f2403p.set(imageView, matrix);
                    objectAnimator = m70848a(imageView, matrix, matrix2);
                }
                C0658j.m70555a(imageView, objectAnimator);
                return objectAnimator;
            }
        }
        return null;
    }

    /* renamed from: a */
    private ObjectAnimator m70849a(ImageView imageView) {
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) f2403p, (TypeEvaluator) f2402o, (Object[]) new Matrix[]{null, null});
    }

    /* renamed from: a */
    private ObjectAnimator m70848a(ImageView imageView, Matrix matrix, Matrix matrix2) {
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) f2403p, (TypeEvaluator) new C0616ag.C0617a(), (Object[]) new Matrix[]{matrix, matrix2});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.transition.ChangeImageTransform$3 */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class C05533 {

        /* renamed from: a */
        static final /* synthetic */ int[] f2404a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f2404a[ImageView.ScaleType.FIT_XY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2404a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: b */
    private static Matrix m70847b(ImageView imageView) {
        int i = C05533.f2404a[imageView.getScaleType().ordinal()];
        if (i == 1) {
            return m70846c(imageView);
        }
        if (i != 2) {
            return new Matrix(imageView.getImageMatrix());
        }
        return m70844d(imageView);
    }

    /* renamed from: c */
    private static Matrix m70846c(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        Matrix matrix = new Matrix();
        matrix.postScale(imageView.getWidth() / drawable.getIntrinsicWidth(), imageView.getHeight() / drawable.getIntrinsicHeight());
        return matrix;
    }

    /* renamed from: d */
    private static Matrix m70844d(ImageView imageView) {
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
