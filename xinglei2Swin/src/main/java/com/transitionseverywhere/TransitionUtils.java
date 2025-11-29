package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import com.transitionseverywhere.utils.ViewUtils;

@TargetApi(14)
public class TransitionUtils {
    private static int MAX_IMAGE_SIZE = 1048576;

    public static Animator mergeAnimators(Animator animator, Animator animator2) {
        if (animator == null) {
            return animator2;
        }
        if (animator2 == null) {
            return animator;
        }
        Animator animatorSet = new AnimatorSet();
        animatorSet.playTogether(new Animator[]{animator, animator2});
        return animatorSet;
    }

    public static Transition mergeTransitions(Transition... transitionArr) {
        int i = 0;
        int i2 = -1;
        for (int i3 = 0; i3 < transitionArr.length; i3++) {
            if (transitionArr[i3] != null) {
                i++;
                i2 = i3;
            }
        }
        if (i == 0) {
            return null;
        }
        if (i == 1) {
            return transitionArr[i2];
        }
        Transition transitionSet = new TransitionSet();
        for (int i4 = 0; i4 < transitionArr.length; i4++) {
            if (transitionArr[i4] != null) {
                transitionSet.addTransition(transitionArr[i4]);
            }
        }
        return transitionSet;
    }

    public static View copyViewImage(ViewGroup viewGroup, View view, View view2) {
        Matrix matrix = new Matrix();
        matrix.setTranslate((float) (-view2.getScrollX()), (float) (-view2.getScrollY()));
        ViewUtils.transformMatrixToGlobal(view, matrix);
        ViewUtils.transformMatrixToLocal(viewGroup, matrix);
        viewGroup = new RectF(0.0f, 0.0f, (float) view.getWidth(), (float) view.getHeight());
        matrix.mapRect(viewGroup);
        view2 = Math.round(viewGroup.left);
        int round = Math.round(viewGroup.top);
        int round2 = Math.round(viewGroup.right);
        int round3 = Math.round(viewGroup.bottom);
        View imageView = new ImageView(view.getContext());
        imageView.setScaleType(ScaleType.CENTER_CROP);
        viewGroup = createViewBitmap(view, matrix, viewGroup);
        if (viewGroup != null) {
            imageView.setImageBitmap(viewGroup);
        }
        imageView.measure(MeasureSpec.makeMeasureSpec(round2 - view2, 1073741824), MeasureSpec.makeMeasureSpec(round3 - round, 1073741824));
        imageView.layout(view2, round, round2, round3);
        return imageView;
    }

    public static Bitmap createDrawableBitmap(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth > 0) {
            if (intrinsicHeight > 0) {
                float min = Math.min(1.0f, ((float) MAX_IMAGE_SIZE) / ((float) (intrinsicWidth * intrinsicHeight)));
                if ((drawable instanceof BitmapDrawable) && min == 1.0f) {
                    return ((BitmapDrawable) drawable).getBitmap();
                }
                intrinsicWidth = (int) (((float) intrinsicWidth) * min);
                intrinsicHeight = (int) (((float) intrinsicHeight) * min);
                Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Rect bounds = drawable.getBounds();
                int i = bounds.left;
                int i2 = bounds.top;
                int i3 = bounds.right;
                int i4 = bounds.bottom;
                drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                drawable.draw(canvas);
                drawable.setBounds(i, i2, i3, i4);
                return createBitmap;
            }
        }
        return null;
    }

    public static android.graphics.Bitmap createViewBitmap(android.view.View r6, android.graphics.Matrix r7, android.graphics.RectF r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r8.width();
        r0 = java.lang.Math.round(r0);
        r1 = r8.height();
        r1 = java.lang.Math.round(r1);
        r2 = 0;
        if (r0 <= 0) goto L_0x0047;
    L_0x0013:
        if (r1 <= 0) goto L_0x0047;
    L_0x0015:
        r3 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        r4 = MAX_IMAGE_SIZE;
        r4 = (float) r4;
        r5 = r0 * r1;
        r5 = (float) r5;
        r4 = r4 / r5;
        r3 = java.lang.Math.min(r3, r4);
        r0 = (float) r0;
        r0 = r0 * r3;
        r0 = (int) r0;
        r1 = (float) r1;
        r1 = r1 * r3;
        r1 = (int) r1;
        r4 = r8.left;
        r4 = -r4;
        r8 = r8.top;
        r8 = -r8;
        r7.postTranslate(r4, r8);
        r7.postScale(r3, r3);
        r8 = android.graphics.Bitmap.Config.ARGB_8888;	 Catch:{ OutOfMemoryError -> 0x0047 }
        r2 = android.graphics.Bitmap.createBitmap(r0, r1, r8);	 Catch:{ OutOfMemoryError -> 0x0047 }
        r8 = new android.graphics.Canvas;	 Catch:{ OutOfMemoryError -> 0x0047 }
        r8.<init>(r2);	 Catch:{ OutOfMemoryError -> 0x0047 }
        r8.concat(r7);	 Catch:{ OutOfMemoryError -> 0x0047 }
        r6.draw(r8);	 Catch:{ OutOfMemoryError -> 0x0047 }
    L_0x0047:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.TransitionUtils.createViewBitmap(android.view.View, android.graphics.Matrix, android.graphics.RectF):android.graphics.Bitmap");
    }
}
