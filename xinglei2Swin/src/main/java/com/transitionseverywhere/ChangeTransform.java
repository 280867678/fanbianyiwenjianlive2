package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Matrix;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.Transition.TransitionListenerAdapter;
import com.transitionseverywhere.utils.MatrixUtils;
import com.transitionseverywhere.utils.MatrixUtils.MatrixEvaluator;
import com.transitionseverywhere.utils.ViewUtils;
import java.util.Map;

@TargetApi(21)
public class ChangeTransform extends Transition {
    private static final Property<View, Matrix> ANIMATION_MATRIX_PROPERTY;
    private static final String PROPNAME_INTERMEDIATE_MATRIX = "android:changeTransform:intermediateMatrix";
    private static final String PROPNAME_INTERMEDIATE_PARENT_MATRIX = "android:changeTransform:intermediateParentMatrix";
    private static final String PROPNAME_MATRIX = "android:changeTransform:matrix";
    private static final String PROPNAME_PARENT = "android:changeTransform:parent";
    private static final String PROPNAME_PARENT_MATRIX = "android:changeTransform:parentMatrix";
    private static final String PROPNAME_TRANSFORMS = "android:changeTransform:transforms";
    private static final String TAG = "ChangeTransform";
    private static final String[] sTransitionProperties = new String[]{PROPNAME_MATRIX, PROPNAME_TRANSFORMS, PROPNAME_PARENT_MATRIX};
    private boolean mReparent = true;
    private Matrix mTempMatrix = new Matrix();
    private boolean mUseOverlay = true;

    private static class GhostListener extends TransitionListenerAdapter {
        private Matrix mEndMatrix;
        private View mGhostView;
        private View mView;

        public GhostListener(View view, View view2, Matrix matrix) {
            this.mView = view;
            this.mGhostView = view2;
            this.mEndMatrix = matrix;
        }

        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
            ViewUtils.removeGhostView(this.mView);
            this.mView.setTag(R.id.transitionTransform, null);
            this.mView.setTag(R.id.parentMatrix, null);
        }

        public void onTransitionPause(Transition transition) {
            this.mGhostView.setVisibility(4);
        }

        public void onTransitionResume(Transition transition) {
            this.mGhostView.setVisibility(0);
        }
    }

    private static class Transforms {
        public final float rotationX;
        public final float rotationY;
        public final float rotationZ;
        public final float scaleX;
        public final float scaleY;
        public final float translationX;
        public final float translationY;
        public final float translationZ;

        public Transforms(View view) {
            this.translationX = view.getTranslationX();
            this.translationY = view.getTranslationY();
            this.translationZ = ViewUtils.getTranslationZ(view);
            this.scaleX = view.getScaleX();
            this.scaleY = view.getScaleY();
            this.rotationX = view.getRotationX();
            this.rotationY = view.getRotationY();
            this.rotationZ = view.getRotation();
        }

        public void restore(View view) {
            ChangeTransform.setTransforms(view, this.translationX, this.translationY, this.translationZ, this.scaleX, this.scaleY, this.rotationX, this.rotationY, this.rotationZ);
        }

        public boolean equals(Object obj) {
            boolean z = false;
            if (!(obj instanceof Transforms)) {
                return false;
            }
            Transforms transforms = (Transforms) obj;
            if (transforms.translationX == this.translationX && transforms.translationY == this.translationY && transforms.translationZ == this.translationZ && transforms.scaleX == this.scaleX && transforms.scaleY == this.scaleY && transforms.rotationX == this.rotationX && transforms.rotationY == this.rotationY && transforms.rotationZ == this.rotationZ) {
                z = true;
            }
            return z;
        }
    }

    static {
        if (VERSION.SDK_INT >= 14) {
            ANIMATION_MATRIX_PROPERTY = new Property<View, Matrix>(Matrix.class, "animationMatrix") {
                public Matrix get(View view) {
                    return null;
                }

                public void set(View view, Matrix matrix) {
                    ViewUtils.setAnimationMatrix(view, matrix);
                }
            };
        } else {
            ANIMATION_MATRIX_PROPERTY = null;
        }
    }

    public ChangeTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context = context.obtainStyledAttributes(attributeSet, R.styleable.ChangeTransform);
        this.mUseOverlay = context.getBoolean(R.styleable.ChangeTransform_reparentWithOverlay, true);
        this.mReparent = context.getBoolean(R.styleable.ChangeTransform_reparent, true);
        context.recycle();
    }

    public boolean getReparentWithOverlay() {
        return this.mUseOverlay;
    }

    public void setReparentWithOverlay(boolean z) {
        this.mUseOverlay = z;
    }

    public boolean getReparent() {
        return this.mReparent;
    }

    public void setReparent(boolean z) {
        this.mReparent = z;
    }

    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    private void captureValues(TransitionValues transitionValues) {
        if (VERSION.SDK_INT >= 21) {
            View view = transitionValues.view;
            if (view.getVisibility() != 8) {
                Object matrix;
                ViewGroup viewGroup;
                transitionValues.values.put(PROPNAME_PARENT, view.getParent());
                transitionValues.values.put(PROPNAME_TRANSFORMS, new Transforms(view));
                Matrix matrix2 = view.getMatrix();
                if (matrix2 != null) {
                    if (!matrix2.isIdentity()) {
                        matrix = new Matrix(matrix2);
                        transitionValues.values.put(PROPNAME_MATRIX, matrix);
                        if (this.mReparent) {
                            matrix2 = new Matrix();
                            viewGroup = (ViewGroup) view.getParent();
                            ViewUtils.transformMatrixToGlobal(viewGroup, matrix2);
                            matrix2.preTranslate((float) (-viewGroup.getScrollX()), (float) (-viewGroup.getScrollY()));
                            transitionValues.values.put(PROPNAME_PARENT_MATRIX, matrix2);
                            transitionValues.values.put(PROPNAME_INTERMEDIATE_MATRIX, view.getTag(R.id.transitionTransform));
                            transitionValues.values.put(PROPNAME_INTERMEDIATE_PARENT_MATRIX, view.getTag(R.id.parentMatrix));
                        }
                    }
                }
                matrix = null;
                transitionValues.values.put(PROPNAME_MATRIX, matrix);
                if (this.mReparent) {
                    matrix2 = new Matrix();
                    viewGroup = (ViewGroup) view.getParent();
                    ViewUtils.transformMatrixToGlobal(viewGroup, matrix2);
                    matrix2.preTranslate((float) (-viewGroup.getScrollX()), (float) (-viewGroup.getScrollY()));
                    transitionValues.values.put(PROPNAME_PARENT_MATRIX, matrix2);
                    transitionValues.values.put(PROPNAME_INTERMEDIATE_MATRIX, view.getTag(R.id.transitionTransform));
                    transitionValues.values.put(PROPNAME_INTERMEDIATE_PARENT_MATRIX, view.getTag(R.id.parentMatrix));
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

    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (!(transitionValues == null || transitionValues2 == null || VERSION.SDK_INT < 21)) {
            Map map = transitionValues.values;
            String str = PROPNAME_PARENT;
            if (map.containsKey(str)) {
                if (transitionValues2.values.containsKey(str)) {
                    boolean z = this.mReparent && !parentsMatch((ViewGroup) transitionValues.values.get(str), (ViewGroup) transitionValues2.values.get(str));
                    Matrix matrix = (Matrix) transitionValues.values.get(PROPNAME_INTERMEDIATE_MATRIX);
                    if (matrix != null) {
                        transitionValues.values.put(PROPNAME_MATRIX, matrix);
                    }
                    matrix = (Matrix) transitionValues.values.get(PROPNAME_INTERMEDIATE_PARENT_MATRIX);
                    if (matrix != null) {
                        transitionValues.values.put(PROPNAME_PARENT_MATRIX, matrix);
                    }
                    if (z) {
                        setMatricesForParent(transitionValues, transitionValues2);
                    }
                    Animator createTransformAnimator = createTransformAnimator(transitionValues, transitionValues2, z);
                    if (z && createTransformAnimator != null && this.mUseOverlay) {
                        createGhostView(viewGroup, transitionValues, transitionValues2);
                    }
                    return createTransformAnimator;
                }
            }
        }
        return null;
    }

    private ObjectAnimator createTransformAnimator(TransitionValues transitionValues, TransitionValues transitionValues2, boolean z) {
        transitionValues = transitionValues.values;
        String str = PROPNAME_MATRIX;
        transitionValues = (Matrix) transitionValues.get(str);
        Matrix matrix = (Matrix) transitionValues2.values.get(str);
        if (transitionValues == null) {
            transitionValues = MatrixUtils.IDENTITY_MATRIX;
        }
        if (matrix == null) {
            matrix = MatrixUtils.IDENTITY_MATRIX;
        }
        final Matrix matrix2 = matrix;
        if (transitionValues.equals(matrix2)) {
            return null;
        }
        final Transforms transforms = (Transforms) transitionValues2.values.get(PROPNAME_TRANSFORMS);
        final View view = transitionValues2.view;
        setIdentityTransforms(view);
        transitionValues = ObjectAnimator.ofObject(view, ANIMATION_MATRIX_PROPERTY, new MatrixEvaluator(), new Matrix[]{transitionValues, matrix2});
        final boolean z2 = z;
        TransitionValues anonymousClass2 = new AnimatorListenerAdapter() {
            private boolean mIsCanceled;
            private Matrix mTempMatrix = new Matrix();

            public void onAnimationCancel(Animator animator) {
                this.mIsCanceled = true;
            }

            public void onAnimationEnd(Animator animator) {
                if (this.mIsCanceled == null) {
                    if (z2 == null || ChangeTransform.this.mUseOverlay == null) {
                        view.setTag(R.id.transitionTransform, null);
                        view.setTag(R.id.parentMatrix, null);
                    } else {
                        setCurrentMatrix(matrix2);
                    }
                }
                ChangeTransform.ANIMATION_MATRIX_PROPERTY.set(view, null);
                transforms.restore(view);
            }

            public void onAnimationPause(Animator animator) {
                setCurrentMatrix((Matrix) ((ValueAnimator) animator).getAnimatedValue());
            }

            public void onAnimationResume(Animator animator) {
                ChangeTransform.setIdentityTransforms(view);
            }

            private void setCurrentMatrix(Matrix matrix) {
                this.mTempMatrix.set(matrix);
                view.setTag(R.id.transitionTransform, this.mTempMatrix);
                transforms.restore(view);
            }
        };
        transitionValues.addListener(anonymousClass2);
        transitionValues.addPauseListener(anonymousClass2);
        return transitionValues;
    }

    private boolean parentsMatch(ViewGroup viewGroup, ViewGroup viewGroup2) {
        if (isValidTarget(viewGroup)) {
            if (isValidTarget(viewGroup2)) {
                viewGroup = getMatchedTransitionValues(viewGroup, true);
                if (viewGroup == null || viewGroup2 != viewGroup.view) {
                    return false;
                }
                return true;
            }
        }
        if (viewGroup == viewGroup2) {
            return true;
        }
        return false;
    }

    private void createGhostView(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        View view = transitionValues2.view;
        Matrix matrix = (Matrix) transitionValues2.values.get(PROPNAME_PARENT_MATRIX);
        Matrix matrix2 = new Matrix(matrix);
        ViewUtils.transformMatrixToLocal(viewGroup, matrix2);
        Transition transition = this;
        while (true) {
            Transition transition2 = transition.mParent;
            if (transition2 == null) {
                break;
            }
            transition = transition2;
        }
        viewGroup = ViewUtils.addGhostView(view, viewGroup, matrix2);
        if (viewGroup != null) {
            transition.addListener(new GhostListener(view, viewGroup, matrix));
        }
        if (transitionValues.view != transitionValues2.view) {
            view.setAlpha(null);
        }
        view.setAlpha(1.0f);
    }

    private void setMatricesForParent(TransitionValues transitionValues, TransitionValues transitionValues2) {
        Map map = transitionValues2.values;
        String str = PROPNAME_PARENT_MATRIX;
        Matrix matrix = (Matrix) map.get(str);
        transitionValues2.view.setTag(R.id.parentMatrix, matrix);
        transitionValues2 = this.mTempMatrix;
        transitionValues2.reset();
        matrix.invert(transitionValues2);
        map = transitionValues.values;
        String str2 = PROPNAME_MATRIX;
        matrix = (Matrix) map.get(str2);
        if (matrix == null) {
            matrix = new Matrix();
            transitionValues.values.put(str2, matrix);
        }
        matrix.postConcat((Matrix) transitionValues.values.get(str));
        matrix.postConcat(transitionValues2);
    }

    private static void setIdentityTransforms(View view) {
        setTransforms(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    private static void setTransforms(View view, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        view.setTranslationX(f);
        view.setTranslationY(f2);
        ViewUtils.setTranslationZ(view, f3);
        view.setScaleX(f4);
        view.setScaleY(f5);
        view.setRotationX(f6);
        view.setRotationY(f7);
        view.setRotation(f8);
    }
}
