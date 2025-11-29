package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TypeEvaluator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

/* renamed from: androidx.transition.w */
/* loaded from: classes.dex */
class TransitionUtils {

    /* renamed from: a */
    private static final int f8878a = 1048576;

    /* renamed from: b */
    private static final boolean f8879b;

    /* renamed from: c */
    private static final boolean f8880c;

    /* renamed from: d */
    private static final boolean f8881d;

    static {
        boolean z = true;
        f8879b = Build.VERSION.SDK_INT >= 19;
        f8880c = Build.VERSION.SDK_INT >= 18;
        if (Build.VERSION.SDK_INT < 28) {
            z = false;
        }
        f8881d = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static View m35377a(ViewGroup viewGroup, View view, View view2) {
        Matrix matrix = new Matrix();
        matrix.setTranslate(-view2.getScrollX(), -view2.getScrollY());
        C1175aj.m35494a(view, matrix);
        C1175aj.m35492b(viewGroup, matrix);
        RectF rectF = new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        matrix.mapRect(rectF);
        int round = Math.round(rectF.left);
        int round2 = Math.round(rectF.top);
        int round3 = Math.round(rectF.right);
        int round4 = Math.round(rectF.bottom);
        ImageView imageView = new ImageView(view.getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        Bitmap a = m35378a(view, matrix, rectF, viewGroup);
        if (a != null) {
            imageView.setImageBitmap(a);
        }
        imageView.measure(View.MeasureSpec.makeMeasureSpec(round3 - round, 1073741824), View.MeasureSpec.makeMeasureSpec(round4 - round2, 1073741824));
        imageView.layout(round, round2, round3, round4);
        return imageView;
    }

    /* renamed from: a */
    private static Bitmap m35378a(View view, Matrix matrix, RectF rectF, ViewGroup viewGroup) {
        boolean z;
        boolean z2;
        ViewGroup viewGroup2;
        int i = 0;
        if (f8879b) {
            z2 = !view.isAttachedToWindow();
            z = viewGroup == null ? false : viewGroup.isAttachedToWindow();
        } else {
            z2 = false;
            z = false;
        }
        Bitmap bitmap = null;
        if (!f8880c || !z2) {
            viewGroup2 = null;
        } else if (!z) {
            return null;
        } else {
            ViewGroup viewGroup3 = (ViewGroup) view.getParent();
            int indexOfChild = viewGroup3.indexOfChild(view);
            viewGroup.getOverlay().add(view);
            viewGroup2 = viewGroup3;
            i = indexOfChild;
        }
        int round = Math.round(rectF.width());
        int round2 = Math.round(rectF.height());
        if (round > 0 && round2 > 0) {
            float min = Math.min(1.0f, 1048576.0f / (round * round2));
            int round3 = Math.round(round * min);
            int round4 = Math.round(round2 * min);
            matrix.postTranslate(-rectF.left, -rectF.top);
            matrix.postScale(min, min);
            if (f8881d) {
                Picture picture = new Picture();
                Canvas beginRecording = picture.beginRecording(round3, round4);
                beginRecording.concat(matrix);
                view.draw(beginRecording);
                picture.endRecording();
                bitmap = Bitmap.createBitmap(picture);
            } else {
                bitmap = Bitmap.createBitmap(round3, round4, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmap);
                canvas.concat(matrix);
                view.draw(canvas);
            }
        }
        if (f8880c && z2) {
            viewGroup.getOverlay().remove(view);
            viewGroup2.addView(view, i);
        }
        return bitmap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Animator m35379a(Animator animator, Animator animator2) {
        if (animator == null) {
            return animator2;
        }
        if (animator2 == null) {
            return animator;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(animator, animator2);
        return animatorSet;
    }

    /* compiled from: TransitionUtils.java */
    /* renamed from: androidx.transition.w$a */
    /* loaded from: classes.dex */
    static class C1198a implements TypeEvaluator<Matrix> {

        /* renamed from: a */
        final float[] f8882a = new float[9];

        /* renamed from: b */
        final float[] f8883b = new float[9];

        /* renamed from: c */
        final Matrix f8884c = new Matrix();

        /* renamed from: a */
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            matrix.getValues(this.f8882a);
            matrix2.getValues(this.f8883b);
            for (int i = 0; i < 9; i++) {
                float[] fArr = this.f8883b;
                float f2 = fArr[i];
                float[] fArr2 = this.f8882a;
                fArr[i] = fArr2[i] + ((f2 - fArr2[i]) * f);
            }
            this.f8884c.setValues(this.f8883b);
            return this.f8884c;
        }
    }

    private TransitionUtils() {
    }
}
