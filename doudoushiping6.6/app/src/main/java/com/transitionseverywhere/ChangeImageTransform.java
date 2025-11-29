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
import com.transitionseverywhere.utils.C15907e;
import java.util.Map;

@TargetApi(14)
/* loaded from: classes5.dex */
public class ChangeImageTransform extends Transition {

    /* renamed from: a */
    private static final String f49128a = "ChangeImageTransform";

    /* renamed from: b */
    private static final String f49129b = "android:changeImageTransform:matrix";

    /* renamed from: c */
    private static final String f49130c = "android:changeImageTransform:bounds";

    /* renamed from: d */
    private static final String[] f49131d = {f49129b, f49130c};

    /* renamed from: e */
    private static final Property<ImageView, Matrix> f49132e;

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f49132e = new Property<ImageView, Matrix>(Matrix.class, "animatedTransform") { // from class: com.transitionseverywhere.ChangeImageTransform.1
                /* renamed from: a */
                public Matrix get(ImageView imageView) {
                    return null;
                }

                /* renamed from: a */
                public void set(ImageView imageView, Matrix matrix) {
                    C15907e.m24859a(imageView, matrix);
                }
            };
        } else {
            f49132e = null;
        }
    }

    public ChangeImageTransform() {
    }

    public ChangeImageTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: d */
    private void m25149d(C15891n nVar) {
        ImageView imageView;
        Drawable drawable;
        Matrix matrix;
        Matrix matrix2;
        View view = nVar.f49397a;
        if ((view instanceof ImageView) && view.getVisibility() == 0 && (drawable = (imageView = (ImageView) view).getDrawable()) != null) {
            Map<String, Object> map = nVar.f49398b;
            Rect rect = new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            map.put(f49130c, rect);
            if (imageView.getScaleType() == ImageView.ScaleType.FIT_XY) {
                Matrix imageMatrix = imageView.getImageMatrix();
                if (!imageMatrix.isIdentity()) {
                    matrix = new Matrix(imageMatrix);
                } else {
                    int intrinsicWidth = drawable.getIntrinsicWidth();
                    int intrinsicHeight = drawable.getIntrinsicHeight();
                    if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                        matrix2 = null;
                    } else {
                        float width = rect.width() / intrinsicWidth;
                        float height = rect.height() / intrinsicHeight;
                        matrix = new Matrix();
                        matrix.setScale(width, height);
                    }
                }
                map.put(f49129b, matrix);
            }
            matrix2 = new Matrix(imageView.getImageMatrix());
            matrix = matrix2;
            map.put(f49129b, matrix);
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo24956a(C15891n nVar) {
        m25149d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo24955b(C15891n nVar) {
        m25149d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public String[] mo24996a() {
        return f49131d;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo24957a(ViewGroup viewGroup, C15891n nVar, C15891n nVar2) {
        if (nVar == null || nVar2 == null) {
            return null;
        }
        Rect rect = (Rect) nVar.f49398b.get(f49130c);
        Rect rect2 = (Rect) nVar2.f49398b.get(f49130c);
        if (rect == null || rect2 == null) {
            return null;
        }
        Matrix matrix = (Matrix) nVar.f49398b.get(f49129b);
        Matrix matrix2 = (Matrix) nVar2.f49398b.get(f49129b);
        boolean z = (matrix == null && matrix2 == null) || (matrix != null && matrix.equals(matrix2));
        if (rect.equals(rect2) && z) {
            return null;
        }
        ImageView imageView = (ImageView) nVar2.f49397a;
        Drawable drawable = imageView.getDrawable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == 0 || intrinsicHeight == 0) {
            return m25150a(imageView, new C15907e.C15910b(), C15907e.f49424a, C15907e.f49424a);
        }
        if (matrix == null) {
            matrix = C15907e.f49424a;
        }
        if (matrix2 == null) {
            matrix2 = C15907e.f49424a;
        }
        C15907e.m24859a(imageView, matrix);
        return m25150a(imageView, new C15907e.C15909a(), matrix, matrix2);
    }

    /* renamed from: a */
    private ObjectAnimator m25150a(ImageView imageView, TypeEvaluator<Matrix> typeEvaluator, Matrix matrix, Matrix matrix2) {
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) f49132e, (TypeEvaluator) typeEvaluator, (Object[]) new Matrix[]{matrix, matrix2});
    }
}
