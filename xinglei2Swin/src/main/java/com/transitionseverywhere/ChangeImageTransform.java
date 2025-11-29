package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import com.transitionseverywhere.utils.MatrixUtils;
import com.transitionseverywhere.utils.MatrixUtils.MatrixEvaluator;
import com.transitionseverywhere.utils.MatrixUtils.NullMatrixEvaluator;
import java.util.Map;

@TargetApi(14)
public class ChangeImageTransform extends Transition {
    private static final Property<ImageView, Matrix> ANIMATED_TRANSFORM_PROPERTY;
    private static final String PROPNAME_BOUNDS = "android:changeImageTransform:bounds";
    private static final String PROPNAME_MATRIX = "android:changeImageTransform:matrix";
    private static final String TAG = "ChangeImageTransform";
    private static final String[] sTransitionProperties = new String[]{PROPNAME_MATRIX, PROPNAME_BOUNDS};

    static {
        if (VERSION.SDK_INT >= 14) {
            ANIMATED_TRANSFORM_PROPERTY = new Property<ImageView, Matrix>(Matrix.class, "animatedTransform") {
                public Matrix get(ImageView imageView) {
                    return null;
                }

                public void set(ImageView imageView, Matrix matrix) {
                    MatrixUtils.animateTransform(imageView, matrix);
                }
            };
        } else {
            ANIMATED_TRANSFORM_PROPERTY = null;
        }
    }

    public ChangeImageTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void captureValues(TransitionValues transitionValues) {
        View view = transitionValues.view;
        if (view instanceof ImageView) {
            if (view.getVisibility() == 0) {
                ImageView imageView = (ImageView) view;
                Drawable drawable = imageView.getDrawable();
                if (drawable != null) {
                    Matrix imageMatrix;
                    Object matrix;
                    transitionValues = transitionValues.values;
                    Rect rect = new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                    transitionValues.put(PROPNAME_BOUNDS, rect);
                    if (imageView.getScaleType() == ScaleType.FIT_XY) {
                        imageMatrix = imageView.getImageMatrix();
                        if (imageMatrix.isIdentity()) {
                            int intrinsicWidth = drawable.getIntrinsicWidth();
                            int intrinsicHeight = drawable.getIntrinsicHeight();
                            if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                                imageMatrix = null;
                            } else {
                                float width = ((float) rect.width()) / ((float) intrinsicWidth);
                                float height = ((float) rect.height()) / ((float) intrinsicHeight);
                                matrix = new Matrix();
                                matrix.setScale(width, height);
                            }
                        } else {
                            matrix = new Matrix(imageMatrix);
                        }
                        transitionValues.put(PROPNAME_MATRIX, matrix);
                    } else {
                        imageMatrix = new Matrix(imageView.getImageMatrix());
                    }
                    matrix = imageMatrix;
                    transitionValues.put(PROPNAME_MATRIX, matrix);
                }
            }
        }
    }

    public void captureStartValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    public void captureEndValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        viewGroup = null;
        if (transitionValues != null) {
            if (transitionValues2 != null) {
                Map map = transitionValues.values;
                String str = PROPNAME_BOUNDS;
                Rect rect = (Rect) map.get(str);
                Rect rect2 = (Rect) transitionValues2.values.get(str);
                if (rect != null) {
                    if (rect2 != null) {
                        transitionValues = transitionValues.values;
                        String str2 = PROPNAME_MATRIX;
                        transitionValues = (Matrix) transitionValues.get(str2);
                        Matrix matrix = (Matrix) transitionValues2.values.get(str2);
                        Object obj = (!(transitionValues == null && matrix == null) && (transitionValues == null || !transitionValues.equals(matrix))) ? null : 1;
                        if (rect.equals(rect2) && obj != null) {
                            return null;
                        }
                        ImageView imageView = (ImageView) transitionValues2.view;
                        transitionValues2 = imageView.getDrawable();
                        int intrinsicWidth = transitionValues2.getIntrinsicWidth();
                        transitionValues2 = transitionValues2.getIntrinsicHeight();
                        if (intrinsicWidth != 0) {
                            if (transitionValues2 != null) {
                                if (transitionValues == null) {
                                    transitionValues = MatrixUtils.IDENTITY_MATRIX;
                                }
                                if (matrix == null) {
                                    matrix = MatrixUtils.IDENTITY_MATRIX;
                                }
                                MatrixUtils.animateTransform(imageView, transitionValues);
                                viewGroup = createMatrixAnimator(imageView, new MatrixEvaluator(), transitionValues, matrix);
                            }
                        }
                        transitionValues = new NullMatrixEvaluator();
                        transitionValues2 = MatrixUtils.IDENTITY_MATRIX;
                        viewGroup = createMatrixAnimator(imageView, transitionValues, transitionValues2, transitionValues2);
                    }
                }
            }
        }
        return viewGroup;
    }

    private ObjectAnimator createMatrixAnimator(ImageView imageView, TypeEvaluator<Matrix> typeEvaluator, Matrix matrix, Matrix matrix2) {
        return ObjectAnimator.ofObject(imageView, ANIMATED_TRANSFORM_PROPERTY, typeEvaluator, new Matrix[]{matrix, matrix2});
    }
}
