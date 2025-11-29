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
    private static final int f7492a = 1048576;

    /* renamed from: b */
    private static final boolean f7493b;

    /* renamed from: c */
    private static final boolean f7494c;

    /* renamed from: d */
    private static final boolean f7495d;

    static {
        boolean z = true;
        f7493b = Build.VERSION.SDK_INT >= 19;
        f7494c = Build.VERSION.SDK_INT >= 18;
        if (Build.VERSION.SDK_INT < 28) {
            z = false;
        }
        f7495d = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static View m31391a(ViewGroup viewGroup, View view, View view2) {
        Matrix matrix = new Matrix();
        matrix.setTranslate(-view2.getScrollX(), -view2.getScrollY());
        C1014aj.m31508a(view, matrix);
        C1014aj.m31506b(viewGroup, matrix);
        RectF rectF = new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        matrix.mapRect(rectF);
        int round = Math.round(rectF.left);
        int round2 = Math.round(rectF.top);
        int round3 = Math.round(rectF.right);
        int round4 = Math.round(rectF.bottom);
        ImageView imageView = new ImageView(view.getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        Bitmap a = m31392a(view, matrix, rectF, viewGroup);
        if (a != null) {
            imageView.setImageBitmap(a);
        }
        imageView.measure(View.MeasureSpec.makeMeasureSpec(round3 - round, 1073741824), View.MeasureSpec.makeMeasureSpec(round4 - round2, 1073741824));
        imageView.layout(round, round2, round3, round4);
        return imageView;
    }

    /* renamed from: a */
    private static Bitmap m31392a(View view, Matrix matrix, RectF rectF, ViewGroup viewGroup) {
        boolean z;
        boolean z2;
        ViewGroup viewGroup2;
        int i = 0;
        if (f7493b) {
            z2 = !view.isAttachedToWindow();
            z = viewGroup == null ? false : viewGroup.isAttachedToWindow();
        } else {
            z2 = false;
            z = false;
        }
        Bitmap bitmap = null;
        if (!f7494c || !z2) {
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
            if (f7495d) {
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
        if (f7494c && z2) {
            viewGroup.getOverlay().remove(view);
            viewGroup2.addView(view, i);
        }
        return bitmap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Animator m31393a(Animator animator, Animator animator2) {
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
    static class C1037a implements TypeEvaluator<Matrix> {

        /* renamed from: a */
        final float[] f7496a = new float[9];

        /* renamed from: b */
        final float[] f7497b = new float[9];

        /* renamed from: c */
        final Matrix f7498c = new Matrix();

        /* renamed from: a */
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            matrix.getValues(this.f7496a);
            matrix2.getValues(this.f7497b);
            for (int i = 0; i < 9; i++) {
                float[] fArr = this.f7497b;
                float f2 = fArr[i];
                float[] fArr2 = this.f7496a;
                fArr[i] = fArr2[i] + ((f2 - fArr2[i]) * f);
            }
            this.f7498c.setValues(this.f7497b);
            return this.f7498c;
        }
    }

    private TransitionUtils() {
    }
}
