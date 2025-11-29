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
import androidx.transition.TransitionUtils;
import java.util.Map;

/* loaded from: classes.dex */
public class ChangeImageTransform extends Transition {

    /* renamed from: a */
    private static final String f7181a = "android:changeImageTransform:matrix";

    /* renamed from: b */
    private static final String f7182b = "android:changeImageTransform:bounds";

    /* renamed from: o */
    private static final String[] f7183o = {f7181a, f7182b};

    /* renamed from: p */
    private static final TypeEvaluator<Matrix> f7184p = new TypeEvaluator<Matrix>() { // from class: androidx.transition.ChangeImageTransform.1
        /* renamed from: a */
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            return null;
        }
    };

    /* renamed from: q */
    private static final Property<ImageView, Matrix> f7185q = new Property<ImageView, Matrix>(Matrix.class, "animatedTransform") { // from class: androidx.transition.ChangeImageTransform.2
        /* renamed from: a */
        public Matrix get(ImageView imageView) {
            return null;
        }

        /* renamed from: a */
        public void set(ImageView imageView, Matrix matrix) {
            ImageViewUtils.m31442a(imageView, matrix);
        }
    };

    public ChangeImageTransform() {
    }

    public ChangeImageTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: d */
    private void m31692d(TransitionValues xVar) {
        View view = xVar.f7500b;
        if ((view instanceof ImageView) && view.getVisibility() == 0) {
            ImageView imageView = (ImageView) view;
            if (imageView.getDrawable() != null) {
                Map<String, Object> map = xVar.f7499a;
                map.put(f7182b, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
                map.put(f7181a, m31695b(imageView));
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo14640a(@NonNull TransitionValues xVar) {
        m31692d(xVar);
    }

    @Override // androidx.transition.Transition
    /* renamed from: b */
    public void mo14639b(@NonNull TransitionValues xVar) {
        m31692d(xVar);
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public String[] mo31554a() {
        return f7183o;
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public Animator mo14641a(@NonNull ViewGroup viewGroup, TransitionValues xVar, TransitionValues xVar2) {
        ObjectAnimator objectAnimator;
        if (xVar == null || xVar2 == null) {
            return null;
        }
        Rect rect = (Rect) xVar.f7499a.get(f7182b);
        Rect rect2 = (Rect) xVar2.f7499a.get(f7182b);
        if (rect == null || rect2 == null) {
            return null;
        }
        Matrix matrix = (Matrix) xVar.f7499a.get(f7181a);
        Matrix matrix2 = (Matrix) xVar2.f7499a.get(f7181a);
        boolean z = (matrix == null && matrix2 == null) || (matrix != null && matrix.equals(matrix2));
        if (rect.equals(rect2) && z) {
            return null;
        }
        ImageView imageView = (ImageView) xVar2.f7500b;
        Drawable drawable = imageView.getDrawable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        ImageViewUtils.m31444a(imageView);
        if (intrinsicWidth == 0 || intrinsicHeight == 0) {
            objectAnimator = m31697a(imageView);
        } else {
            if (matrix == null) {
                matrix = MatrixUtils.f7428a;
            }
            if (matrix2 == null) {
                matrix2 = MatrixUtils.f7428a;
            }
            f7185q.set(imageView, matrix);
            objectAnimator = m31696a(imageView, matrix, matrix2);
        }
        ImageViewUtils.m31443a(imageView, objectAnimator);
        return objectAnimator;
    }

    /* renamed from: a */
    private ObjectAnimator m31697a(ImageView imageView) {
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) f7185q, (TypeEvaluator) f7184p, (Object[]) new Matrix[]{null, null});
    }

    /* renamed from: a */
    private ObjectAnimator m31696a(ImageView imageView, Matrix matrix, Matrix matrix2) {
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) f7185q, (TypeEvaluator) new TransitionUtils.C1037a(), (Object[]) new Matrix[]{matrix, matrix2});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.transition.ChangeImageTransform$3 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C09753 {

        /* renamed from: a */
        static final /* synthetic */ int[] f7186a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f7186a[ImageView.ScaleType.FIT_XY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7186a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: b */
    private static Matrix m31695b(ImageView imageView) {
        switch (C09753.f7186a[imageView.getScaleType().ordinal()]) {
            case 1:
                return m31694c(imageView);
            case 2:
                return m31693d(imageView);
            default:
                return new Matrix(imageView.getImageMatrix());
        }
    }

    /* renamed from: c */
    private static Matrix m31694c(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        Matrix matrix = new Matrix();
        matrix.postScale(imageView.getWidth() / drawable.getIntrinsicWidth(), imageView.getHeight() / drawable.getIntrinsicHeight());
        return matrix;
    }

    /* renamed from: d */
    private static Matrix m31693d(ImageView imageView) {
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
