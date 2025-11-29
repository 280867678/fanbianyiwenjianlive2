package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.transitionseverywhere.utils.C6898e;
import java.util.Map;

@TargetApi(14)
/* loaded from: classes2.dex */
public class ChangeImageTransform extends Transition {

    /* renamed from: a */
    private static final String f34457a = "ChangeImageTransform";

    /* renamed from: b */
    private static final String f34458b = "android:changeImageTransform:matrix";

    /* renamed from: c */
    private static final String f34459c = "android:changeImageTransform:bounds";

    /* renamed from: d */
    private static final String[] f34460d = {f34458b, f34459c};

    /* renamed from: e */
    private static final Property<ImageView, Matrix> f34461e;

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f34461e = new Property<ImageView, Matrix>(Matrix.class, "animatedTransform") { // from class: com.transitionseverywhere.ChangeImageTransform.1
                /* renamed from: a */
                public Matrix get(ImageView imageView) {
                    return null;
                }

                /* renamed from: a */
                public void set(ImageView imageView, Matrix matrix) {
                    C6898e.m4457a(imageView, matrix);
                }
            };
        } else {
            f34461e = null;
        }
    }

    public ChangeImageTransform() {
    }

    public ChangeImageTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: d */
    private void m4748d(C6883n nVar) {
        ImageView imageView;
        Drawable drawable;
        Matrix matrix;
        View view = nVar.f34726a;
        if ((view instanceof ImageView) && view.getVisibility() == 0 && (drawable = (imageView = (ImageView) view).getDrawable()) != null) {
            Map<String, Object> map = nVar.f34727b;
            Rect rect = new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            map.put(f34459c, rect);
            if (imageView.getScaleType() == ImageView.ScaleType.FIT_XY) {
                Matrix imageMatrix = imageView.getImageMatrix();
                if (!imageMatrix.isIdentity()) {
                    matrix = new Matrix(imageMatrix);
                } else {
                    int intrinsicWidth = drawable.getIntrinsicWidth();
                    int intrinsicHeight = drawable.getIntrinsicHeight();
                    if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                        matrix = null;
                    } else {
                        float width = rect.width() / intrinsicWidth;
                        float height = rect.height() / intrinsicHeight;
                        matrix = new Matrix();
                        matrix.setScale(width, height);
                    }
                }
            } else {
                matrix = new Matrix(imageView.getImageMatrix());
            }
            map.put(f34458b, matrix);
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4554a(C6883n nVar) {
        m4748d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4553b(C6883n nVar) {
        m4748d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public String[] mo4594a() {
        return f34460d;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo4555a(ViewGroup viewGroup, C6883n nVar, C6883n nVar2) {
        if (nVar == null || nVar2 == null) {
            return null;
        }
        Rect rect = (Rect) nVar.f34727b.get(f34459c);
        Rect rect2 = (Rect) nVar2.f34727b.get(f34459c);
        if (rect == null || rect2 == null) {
            return null;
        }
        Matrix matrix = (Matrix) nVar.f34727b.get(f34458b);
        Matrix matrix2 = (Matrix) nVar2.f34727b.get(f34458b);
        boolean z = (matrix == null && matrix2 == null) || (matrix != null && matrix.equals(matrix2));
        if (rect.equals(rect2) && z) {
            return null;
        }
        ImageView imageView = (ImageView) nVar2.f34726a;
        Drawable drawable = imageView.getDrawable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == 0 || intrinsicHeight == 0) {
            return m4749a(imageView, new C6898e.C6901b(), C6898e.f34753a, C6898e.f34753a);
        }
        if (matrix == null) {
            matrix = C6898e.f34753a;
        }
        if (matrix2 == null) {
            matrix2 = C6898e.f34753a;
        }
        C6898e.m4457a(imageView, matrix);
        return m4749a(imageView, new C6898e.C6900a(), matrix, matrix2);
    }

    /* renamed from: a */
    private ObjectAnimator m4749a(ImageView imageView, TypeEvaluator<Matrix> typeEvaluator, Matrix matrix, Matrix matrix2) {
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) f34461e, (TypeEvaluator) typeEvaluator, (Object[]) new Matrix[]{matrix, matrix2});
    }
}
