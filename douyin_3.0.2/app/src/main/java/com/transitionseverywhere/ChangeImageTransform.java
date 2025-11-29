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
import com.transitionseverywhere.utils.C5826e;
import java.util.Map;

@TargetApi(14)
/* loaded from: classes2.dex */
public class ChangeImageTransform extends Transition {

    /* renamed from: a */
    private static final String f30824a = "ChangeImageTransform";

    /* renamed from: b */
    private static final String f30825b = "android:changeImageTransform:matrix";

    /* renamed from: c */
    private static final String f30826c = "android:changeImageTransform:bounds";

    /* renamed from: d */
    private static final String[] f30827d = {f30825b, f30826c};

    /* renamed from: e */
    private static final Property<ImageView, Matrix> f30828e;

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f30828e = new Property<ImageView, Matrix>(Matrix.class, "animatedTransform") { // from class: com.transitionseverywhere.ChangeImageTransform.1
                /* renamed from: a */
                public Matrix get(ImageView imageView) {
                    return null;
                }

                /* renamed from: a */
                public void set(ImageView imageView, Matrix matrix) {
                    C5826e.m4541a(imageView, matrix);
                }
            };
        } else {
            f30828e = null;
        }
    }

    public ChangeImageTransform() {
    }

    public ChangeImageTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: d */
    private void m4832d(C5811n nVar) {
        ImageView imageView;
        Drawable drawable;
        Matrix matrix;
        View view = nVar.f31093a;
        if ((view instanceof ImageView) && view.getVisibility() == 0 && (drawable = (imageView = (ImageView) view).getDrawable()) != null) {
            Map<String, Object> map = nVar.f31094b;
            Rect rect = new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            map.put(f30826c, rect);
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
            map.put(f30825b, matrix);
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4638a(C5811n nVar) {
        m4832d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4637b(C5811n nVar) {
        m4832d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public String[] mo4678a() {
        return f30827d;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo4639a(ViewGroup viewGroup, C5811n nVar, C5811n nVar2) {
        if (nVar == null || nVar2 == null) {
            return null;
        }
        Rect rect = (Rect) nVar.f31094b.get(f30826c);
        Rect rect2 = (Rect) nVar2.f31094b.get(f30826c);
        if (rect == null || rect2 == null) {
            return null;
        }
        Matrix matrix = (Matrix) nVar.f31094b.get(f30825b);
        Matrix matrix2 = (Matrix) nVar2.f31094b.get(f30825b);
        boolean z = (matrix == null && matrix2 == null) || (matrix != null && matrix.equals(matrix2));
        if (rect.equals(rect2) && z) {
            return null;
        }
        ImageView imageView = (ImageView) nVar2.f31093a;
        Drawable drawable = imageView.getDrawable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == 0 || intrinsicHeight == 0) {
            return m4833a(imageView, new C5826e.C5829b(), C5826e.f31120a, C5826e.f31120a);
        }
        if (matrix == null) {
            matrix = C5826e.f31120a;
        }
        if (matrix2 == null) {
            matrix2 = C5826e.f31120a;
        }
        C5826e.m4541a(imageView, matrix);
        return m4833a(imageView, new C5826e.C5828a(), matrix, matrix2);
    }

    /* renamed from: a */
    private ObjectAnimator m4833a(ImageView imageView, TypeEvaluator<Matrix> typeEvaluator, Matrix matrix, Matrix matrix2) {
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) f30828e, (TypeEvaluator) typeEvaluator, (Object[]) new Matrix[]{matrix, matrix2});
    }
}
