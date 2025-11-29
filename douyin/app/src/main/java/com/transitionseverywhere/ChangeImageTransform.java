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
import com.transitionseverywhere.utils.e;
import java.util.Map;

@TargetApi(14)
/* loaded from: classes2.dex */
public class ChangeImageTransform extends Transition {
    private static final String k1 = "ChangeImageTransform";
    private static final String l1 = "android:changeImageTransform:matrix";
    private static final String m1 = "android:changeImageTransform:bounds";
    private static final String[] n1 = {l1, m1};
    private static final Property<ImageView, Matrix> o1;

    /* loaded from: classes2.dex */
    static class a extends Property<ImageView, Matrix> {
        a(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Matrix get(ImageView imageView) {
            return null;
        }

        /* renamed from: a */
        public void set(ImageView imageView, Matrix matrix) {
            e.a(imageView, matrix);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            o1 = new a(Matrix.class, "animatedTransform");
        } else {
            o1 = null;
        }
    }

    public ChangeImageTransform() {
    }

    private void d(n nVar) {
        ImageView imageView;
        Drawable drawable;
        Matrix matrix;
        View view = nVar.f9679a;
        if ((view instanceof ImageView) && view.getVisibility() == 0 && (drawable = (imageView = (ImageView) view).getDrawable()) != null) {
            Map<String, Object> map = nVar.f9680b;
            Rect rect = new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            map.put(m1, rect);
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
                map.put(l1, matrix);
            }
            matrix = new Matrix(imageView.getImageMatrix());
            map.put(l1, matrix);
        }
    }

    @Override // com.transitionseverywhere.Transition
    public void a(n nVar) {
        d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    public void c(n nVar) {
        d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    public String[] s() {
        return n1;
    }

    public ChangeImageTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.transitionseverywhere.Transition
    public Animator a(ViewGroup viewGroup, n nVar, n nVar2) {
        if (nVar == null || nVar2 == null) {
            return null;
        }
        Rect rect = (Rect) nVar.f9680b.get(m1);
        Rect rect2 = (Rect) nVar2.f9680b.get(m1);
        if (rect == null || rect2 == null) {
            return null;
        }
        Matrix matrix = (Matrix) nVar.f9680b.get(l1);
        Matrix matrix2 = (Matrix) nVar2.f9680b.get(l1);
        boolean z = (matrix == null && matrix2 == null) || (matrix != null && matrix.equals(matrix2));
        if (rect.equals(rect2) && z) {
            return null;
        }
        ImageView imageView = (ImageView) nVar2.f9679a;
        Drawable drawable = imageView.getDrawable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == 0 || intrinsicHeight == 0) {
            TypeEvaluator<Matrix> cVar = new e.c();
            Matrix matrix3 = e.f9692a;
            return a(imageView, cVar, matrix3, matrix3);
        }
        if (matrix == null) {
            matrix = e.f9692a;
        }
        if (matrix2 == null) {
            matrix2 = e.f9692a;
        }
        e.a(imageView, matrix);
        return a(imageView, new e.b(), matrix, matrix2);
    }

    private ObjectAnimator a(ImageView imageView, TypeEvaluator<Matrix> typeEvaluator, Matrix matrix, Matrix matrix2) {
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) o1, (TypeEvaluator) typeEvaluator, (Object[]) new Matrix[]{matrix, matrix2});
    }
}
