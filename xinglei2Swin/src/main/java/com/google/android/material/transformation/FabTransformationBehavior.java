package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.animation.ArgbEvaluatorCompat;
import com.google.android.material.animation.ChildrenAlphaProperty;
import com.google.android.material.animation.DrawableAlphaProperty;
import com.google.android.material.animation.MotionTiming;
import com.google.android.material.animation.Positioning;
import com.google.android.material.circularreveal.CircularRevealCompat;
import com.google.android.material.circularreveal.CircularRevealHelper;
import com.google.android.material.circularreveal.CircularRevealWidget;
import com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealScrimColorProperty;
import com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.math.MathUtils;
import java.util.ArrayList;
import java.util.List;

@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {
    private float dependencyOriginalTranslationX;
    private float dependencyOriginalTranslationY;
    private final int[] tmpArray;
    private final Rect tmpRect;
    private final RectF tmpRectF1;
    private final RectF tmpRectF2;

    protected abstract FabTransformationBehavior$FabTransformationSpec onCreateMotionSpec(Context context, boolean z);

    public FabTransformationBehavior() {
        this.tmpRect = new Rect();
        this.tmpRectF1 = new RectF();
        this.tmpRectF2 = new RectF();
        this.tmpArray = new int[2];
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.tmpRect = new Rect();
        this.tmpRectF1 = new RectF();
        this.tmpRectF2 = new RectF();
        this.tmpArray = new int[2];
    }

    @CallSuper
    public boolean layoutDependsOn(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        } else if ((view2 instanceof FloatingActionButton) == null) {
            return false;
        } else {
            View expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
            if (expandedComponentIdHint == null || expandedComponentIdHint == view.getId()) {
                return true;
            }
            return false;
        }
    }

    @CallSuper
    public void onAttachedToLayoutParams(@NonNull LayoutParams layoutParams) {
        if (layoutParams.dodgeInsetEdges == 0) {
            layoutParams.dodgeInsetEdges = 80;
        }
    }

    @NonNull
    protected AnimatorSet onCreateExpandedStateChangeAnimation(@NonNull View view, @NonNull View view2, boolean z, boolean z2) {
        FabTransformationBehavior fabTransformationBehavior = this;
        boolean z3 = z;
        FabTransformationBehavior$FabTransformationSpec onCreateMotionSpec = onCreateMotionSpec(view2.getContext(), z3);
        if (z3) {
            fabTransformationBehavior.dependencyOriginalTranslationX = view.getTranslationX();
            fabTransformationBehavior.dependencyOriginalTranslationY = view.getTranslationY();
        }
        List arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
        if (VERSION.SDK_INT >= 21) {
            createElevationAnimation(view, view2, z, z2, onCreateMotionSpec, arrayList, arrayList2);
        }
        RectF rectF = fabTransformationBehavior.tmpRectF1;
        View view3 = view;
        View view4 = view2;
        boolean z4 = z;
        List list = arrayList;
        List list2 = arrayList2;
        createTranslationAnimation(view3, view4, z4, z2, onCreateMotionSpec, list, list2, rectF);
        float width = rectF.width();
        float height = rectF.height();
        createDependencyTranslationAnimation(view3, view4, z4, onCreateMotionSpec, arrayList);
        boolean z5 = z2;
        FabTransformationBehavior$FabTransformationSpec fabTransformationBehavior$FabTransformationSpec = onCreateMotionSpec;
        createIconFadeAnimation(view3, view4, z4, z5, fabTransformationBehavior$FabTransformationSpec, list, list2);
        createExpansionAnimation(view3, view4, z4, z5, fabTransformationBehavior$FabTransformationSpec, width, height, arrayList, arrayList2);
        list = arrayList;
        list2 = arrayList2;
        createColorAnimation(view3, view4, z4, z5, fabTransformationBehavior$FabTransformationSpec, list, list2);
        createChildrenFadeAnimation(view3, view4, z4, z5, fabTransformationBehavior$FabTransformationSpec, list, list2);
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSetCompat.playTogether(animatorSet, arrayList);
        animatorSet.addListener(new FabTransformationBehavior$1(this, z3, view2, view));
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            animatorSet.addListener((AnimatorListener) arrayList2.get(i));
        }
        return animatorSet;
    }

    @TargetApi(21)
    private void createElevationAnimation(View view, @NonNull View view2, boolean z, boolean z2, @NonNull FabTransformationBehavior$FabTransformationSpec fabTransformationBehavior$FabTransformationSpec, @NonNull List<Animator> list, List<AnimatorListener> list2) {
        list2 = ViewCompat.getElevation(view2) - ViewCompat.getElevation(view);
        if (z) {
            if (!z2) {
                view2.setTranslationZ(-list2);
            }
            view = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, new float[]{null});
        } else {
            view = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, new float[]{-list2});
        }
        fabTransformationBehavior$FabTransformationSpec.timings.getTiming("elevation").apply(view);
        list.add(view);
    }

    private void createDependencyTranslationAnimation(@NonNull View view, @NonNull View view2, boolean z, @NonNull FabTransformationBehavior$FabTransformationSpec fabTransformationBehavior$FabTransformationSpec, @NonNull List<Animator> list) {
        float calculateTranslationX = calculateTranslationX(view, view2, fabTransformationBehavior$FabTransformationSpec.positioning);
        view2 = calculateTranslationY(view, view2, fabTransformationBehavior$FabTransformationSpec.positioning);
        fabTransformationBehavior$FabTransformationSpec = calculateMotionTiming(calculateTranslationX, view2, z, fabTransformationBehavior$FabTransformationSpec);
        MotionTiming motionTiming = (MotionTiming) fabTransformationBehavior$FabTransformationSpec.first;
        MotionTiming motionTiming2 = (MotionTiming) fabTransformationBehavior$FabTransformationSpec.second;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        if (!z) {
            calculateTranslationX = this.dependencyOriginalTranslationX;
        }
        fArr[0] = calculateTranslationX;
        Animator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
        property = View.TRANSLATION_Y;
        float[] fArr2 = new float[1];
        if (!z) {
            view2 = this.dependencyOriginalTranslationY;
        }
        fArr2[0] = view2;
        view = ObjectAnimator.ofFloat(view, property, fArr2);
        motionTiming.apply(ofFloat);
        motionTiming2.apply(view);
        list.add(ofFloat);
        list.add(view);
    }

    private void createTranslationAnimation(@NonNull View view, @NonNull View view2, boolean z, boolean z2, @NonNull FabTransformationBehavior$FabTransformationSpec fabTransformationBehavior$FabTransformationSpec, @NonNull List<Animator> list, List<AnimatorListener> list2, @NonNull RectF rectF) {
        Animator ofFloat;
        Animator ofFloat2;
        View view3 = view;
        View view4 = view2;
        boolean z3 = z;
        FabTransformationBehavior$FabTransformationSpec fabTransformationBehavior$FabTransformationSpec2 = fabTransformationBehavior$FabTransformationSpec;
        List<Animator> list3 = list;
        float calculateTranslationX = calculateTranslationX(view3, view4, fabTransformationBehavior$FabTransformationSpec2.positioning);
        float calculateTranslationY = calculateTranslationY(view3, view4, fabTransformationBehavior$FabTransformationSpec2.positioning);
        Pair calculateMotionTiming = calculateMotionTiming(calculateTranslationX, calculateTranslationY, z3, fabTransformationBehavior$FabTransformationSpec2);
        MotionTiming motionTiming = (MotionTiming) calculateMotionTiming.first;
        MotionTiming motionTiming2 = (MotionTiming) calculateMotionTiming.second;
        if (z3) {
            if (!z2) {
                view4.setTranslationX(-calculateTranslationX);
                view4.setTranslationY(-calculateTranslationY);
            }
            ofFloat = ObjectAnimator.ofFloat(view4, View.TRANSLATION_X, new float[]{0.0f});
            ofFloat2 = ObjectAnimator.ofFloat(view4, View.TRANSLATION_Y, new float[]{0.0f});
            calculateChildVisibleBoundsAtEndOfExpansion(view2, fabTransformationBehavior$FabTransformationSpec, motionTiming, motionTiming2, -calculateTranslationX, -calculateTranslationY, 0.0f, 0.0f, rectF);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view4, View.TRANSLATION_X, new float[]{-calculateTranslationX});
            ofFloat2 = ObjectAnimator.ofFloat(view4, View.TRANSLATION_Y, new float[]{-calculateTranslationY});
        }
        motionTiming.apply(ofFloat);
        motionTiming2.apply(ofFloat2);
        list3.add(ofFloat);
        list3.add(ofFloat2);
    }

    private void createIconFadeAnimation(View view, View view2, boolean z, boolean z2, @NonNull FabTransformationBehavior$FabTransformationSpec fabTransformationBehavior$FabTransformationSpec, @NonNull List<Animator> list, @NonNull List<AnimatorListener> list2) {
        if (view2 instanceof CircularRevealWidget) {
            if (view instanceof ImageView) {
                CircularRevealWidget circularRevealWidget = (CircularRevealWidget) view2;
                view = ((ImageView) view).getDrawable();
                if (view != null) {
                    view.mutate();
                    if (z) {
                        if (!z2) {
                            view.setAlpha(255);
                        }
                        z = ObjectAnimator.ofInt(view, DrawableAlphaProperty.DRAWABLE_ALPHA_COMPAT, new int[]{null});
                    } else {
                        z = ObjectAnimator.ofInt(view, DrawableAlphaProperty.DRAWABLE_ALPHA_COMPAT, new int[]{255});
                    }
                    z.addUpdateListener(new FabTransformationBehavior$2(this, view2));
                    fabTransformationBehavior$FabTransformationSpec.timings.getTiming("iconFade").apply(z);
                    list.add(z);
                    list2.add(new FabTransformationBehavior$3(this, circularRevealWidget, view));
                }
            }
        }
    }

    private void createExpansionAnimation(@NonNull View view, View view2, boolean z, boolean z2, @NonNull FabTransformationBehavior$FabTransformationSpec fabTransformationBehavior$FabTransformationSpec, float f, float f2, @NonNull List<Animator> list, @NonNull List<AnimatorListener> list2) {
        FabTransformationBehavior fabTransformationBehavior = this;
        View view3 = view;
        View view4 = view2;
        FabTransformationBehavior$FabTransformationSpec fabTransformationBehavior$FabTransformationSpec2 = fabTransformationBehavior$FabTransformationSpec;
        if (view4 instanceof CircularRevealWidget) {
            Animator createCircularReveal;
            CircularRevealWidget circularRevealWidget = (CircularRevealWidget) view4;
            float calculateRevealCenterX = calculateRevealCenterX(view3, view4, fabTransformationBehavior$FabTransformationSpec2.positioning);
            float calculateRevealCenterY = calculateRevealCenterY(view3, view4, fabTransformationBehavior$FabTransformationSpec2.positioning);
            ((FloatingActionButton) view3).getContentRect(fabTransformationBehavior.tmpRect);
            float width = ((float) fabTransformationBehavior.tmpRect.width()) / 2.0f;
            MotionTiming timing = fabTransformationBehavior$FabTransformationSpec2.timings.getTiming("expansion");
            if (z) {
                if (!z2) {
                    circularRevealWidget.setRevealInfo(new CircularRevealWidget$RevealInfo(calculateRevealCenterX, calculateRevealCenterY, width));
                }
                if (z2) {
                    width = circularRevealWidget.getRevealInfo().radius;
                }
                createCircularReveal = CircularRevealCompat.createCircularReveal(circularRevealWidget, calculateRevealCenterX, calculateRevealCenterY, MathUtils.distanceToFurthestCorner(calculateRevealCenterX, calculateRevealCenterY, 0.0f, 0.0f, f, f2));
                createCircularReveal.addListener(new FabTransformationBehavior$4(fabTransformationBehavior, circularRevealWidget));
                createPreFillRadialExpansion(view2, timing.getDelay(), (int) calculateRevealCenterX, (int) calculateRevealCenterY, width, list);
            } else {
                float f3 = circularRevealWidget.getRevealInfo().radius;
                Animator createCircularReveal2 = CircularRevealCompat.createCircularReveal(circularRevealWidget, calculateRevealCenterX, calculateRevealCenterY, width);
                int i = (int) calculateRevealCenterX;
                int i2 = (int) calculateRevealCenterY;
                View view5 = view2;
                int i3 = i;
                createPreFillRadialExpansion(view5, timing.getDelay(), i, i2, f3, list);
                createPostFillRadialExpansion(view5, timing.getDelay(), timing.getDuration(), fabTransformationBehavior$FabTransformationSpec2.timings.getTotalDuration(), i3, i2, width, list);
                createCircularReveal = createCircularReveal2;
            }
            timing.apply(createCircularReveal);
            list.add(createCircularReveal);
            list2.add(CircularRevealCompat.createCircularRevealListener(circularRevealWidget));
        }
    }

    private void createColorAnimation(@NonNull View view, View view2, boolean z, boolean z2, @NonNull FabTransformationBehavior$FabTransformationSpec fabTransformationBehavior$FabTransformationSpec, @NonNull List<Animator> list, List<AnimatorListener> list2) {
        if ((view2 instanceof CircularRevealWidget) != null) {
            CircularRevealWidget circularRevealWidget = (CircularRevealWidget) view2;
            view = getBackgroundTint(view);
            list2 = 16777215 & view;
            if (z) {
                if (!z2) {
                    circularRevealWidget.setCircularRevealScrimColor(view);
                }
                view = ObjectAnimator.ofInt(circularRevealWidget, CircularRevealWidget$CircularRevealScrimColorProperty.CIRCULAR_REVEAL_SCRIM_COLOR, new int[]{list2});
            } else {
                view = ObjectAnimator.ofInt(circularRevealWidget, CircularRevealWidget$CircularRevealScrimColorProperty.CIRCULAR_REVEAL_SCRIM_COLOR, new int[]{view});
            }
            view.setEvaluator(ArgbEvaluatorCompat.getInstance());
            fabTransformationBehavior$FabTransformationSpec.timings.getTiming(TtmlNode.ATTR_TTS_COLOR).apply(view);
            list.add(view);
        }
    }

    private void createChildrenFadeAnimation(View view, View view2, boolean z, boolean z2, @NonNull FabTransformationBehavior$FabTransformationSpec fabTransformationBehavior$FabTransformationSpec, @NonNull List<Animator> list, List<AnimatorListener> list2) {
        if ((view2 instanceof ViewGroup) != null) {
            if ((view2 instanceof CircularRevealWidget) == null || CircularRevealHelper.STRATEGY != null) {
                view = calculateChildContentContainer(view2);
                if (view != null) {
                    if (z) {
                        if (!z2) {
                            ChildrenAlphaProperty.CHILDREN_ALPHA.set(view, Float.valueOf(0.0f));
                        }
                        view = ObjectAnimator.ofFloat(view, ChildrenAlphaProperty.CHILDREN_ALPHA, new float[]{true});
                    } else {
                        view = ObjectAnimator.ofFloat(view, ChildrenAlphaProperty.CHILDREN_ALPHA, new float[]{null});
                    }
                    fabTransformationBehavior$FabTransformationSpec.timings.getTiming("contentFade").apply(view);
                    list.add(view);
                }
            }
        }
    }

    @NonNull
    private Pair<MotionTiming, MotionTiming> calculateMotionTiming(float f, float f2, boolean z, @NonNull FabTransformationBehavior$FabTransformationSpec fabTransformationBehavior$FabTransformationSpec) {
        if (f != 0.0f) {
            if (f2 != 0.0f) {
                if ((!z || f2 >= 0.0f) && (z || f2 <= 0.0f)) {
                    f = fabTransformationBehavior$FabTransformationSpec.timings.getTiming("translationXCurveDownwards");
                    f2 = fabTransformationBehavior$FabTransformationSpec.timings.getTiming("translationYCurveDownwards");
                } else {
                    f = fabTransformationBehavior$FabTransformationSpec.timings.getTiming("translationXCurveUpwards");
                    f2 = fabTransformationBehavior$FabTransformationSpec.timings.getTiming("translationYCurveUpwards");
                }
                return new Pair(f, f2);
            }
        }
        f = fabTransformationBehavior$FabTransformationSpec.timings.getTiming("translationXLinear");
        f2 = fabTransformationBehavior$FabTransformationSpec.timings.getTiming("translationYLinear");
        return new Pair(f, f2);
    }

    private float calculateTranslationX(@NonNull View view, @NonNull View view2, @NonNull Positioning positioning) {
        RectF rectF = this.tmpRectF1;
        RectF rectF2 = this.tmpRectF2;
        calculateDependencyWindowBounds(view, rectF);
        calculateWindowBounds(view2, rectF2);
        view = positioning.gravity & 7;
        if (view == 1) {
            view = rectF2.centerX();
            view2 = rectF.centerX();
        } else if (view == 3) {
            view = rectF2.left;
            view2 = rectF.left;
        } else if (view != 5) {
            view = null;
            return view + positioning.xAdjustment;
        } else {
            view = rectF2.right;
            view2 = rectF.right;
        }
        view -= view2;
        return view + positioning.xAdjustment;
    }

    private float calculateTranslationY(@NonNull View view, @NonNull View view2, @NonNull Positioning positioning) {
        RectF rectF = this.tmpRectF1;
        RectF rectF2 = this.tmpRectF2;
        calculateDependencyWindowBounds(view, rectF);
        calculateWindowBounds(view2, rectF2);
        view = positioning.gravity & 112;
        if (view == 16) {
            view = rectF2.centerY();
            view2 = rectF.centerY();
        } else if (view == 48) {
            view = rectF2.top;
            view2 = rectF.top;
        } else if (view != 80) {
            view = null;
            return view + positioning.yAdjustment;
        } else {
            view = rectF2.bottom;
            view2 = rectF.bottom;
        }
        view -= view2;
        return view + positioning.yAdjustment;
    }

    private void calculateWindowBounds(@NonNull View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, (float) view.getWidth(), (float) view.getHeight());
        int[] iArr = this.tmpArray;
        view.getLocationInWindow(iArr);
        rectF.offsetTo((float) iArr[0], (float) iArr[1]);
        rectF.offset((float) ((int) (-view.getTranslationX())), (float) ((int) (-view.getTranslationY())));
    }

    private void calculateDependencyWindowBounds(@NonNull View view, @NonNull RectF rectF) {
        calculateWindowBounds(view, rectF);
        rectF.offset(this.dependencyOriginalTranslationX, this.dependencyOriginalTranslationY);
    }

    private float calculateRevealCenterX(@NonNull View view, @NonNull View view2, @NonNull Positioning positioning) {
        RectF rectF = this.tmpRectF1;
        RectF rectF2 = this.tmpRectF2;
        calculateDependencyWindowBounds(view, rectF);
        calculateWindowBounds(view2, rectF2);
        rectF2.offset(-calculateTranslationX(view, view2, positioning), null);
        return rectF.centerX() - rectF2.left;
    }

    private float calculateRevealCenterY(@NonNull View view, @NonNull View view2, @NonNull Positioning positioning) {
        RectF rectF = this.tmpRectF1;
        RectF rectF2 = this.tmpRectF2;
        calculateDependencyWindowBounds(view, rectF);
        calculateWindowBounds(view2, rectF2);
        rectF2.offset(null, -calculateTranslationY(view, view2, positioning));
        return rectF.centerY() - rectF2.top;
    }

    private void calculateChildVisibleBoundsAtEndOfExpansion(@NonNull View view, @NonNull FabTransformationBehavior$FabTransformationSpec fabTransformationBehavior$FabTransformationSpec, @NonNull MotionTiming motionTiming, @NonNull MotionTiming motionTiming2, float f, float f2, float f3, float f4, @NonNull RectF rectF) {
        motionTiming = calculateValueOfAnimationAtEndOfExpansion(fabTransformationBehavior$FabTransformationSpec, motionTiming, f, f3);
        fabTransformationBehavior$FabTransformationSpec = calculateValueOfAnimationAtEndOfExpansion(fabTransformationBehavior$FabTransformationSpec, motionTiming2, f2, f4);
        motionTiming2 = this.tmpRect;
        view.getWindowVisibleDisplayFrame(motionTiming2);
        f = this.tmpRectF1;
        f.set(motionTiming2);
        motionTiming2 = this.tmpRectF2;
        calculateWindowBounds(view, motionTiming2);
        motionTiming2.offset(motionTiming, fabTransformationBehavior$FabTransformationSpec);
        motionTiming2.intersect(f);
        rectF.set(motionTiming2);
    }

    private float calculateValueOfAnimationAtEndOfExpansion(@NonNull FabTransformationBehavior$FabTransformationSpec fabTransformationBehavior$FabTransformationSpec, @NonNull MotionTiming motionTiming, float f, float f2) {
        long delay = motionTiming.getDelay();
        long duration = motionTiming.getDuration();
        fabTransformationBehavior$FabTransformationSpec = fabTransformationBehavior$FabTransformationSpec.timings.getTiming("expansion");
        return AnimationUtils.lerp(f, f2, motionTiming.getInterpolator().getInterpolation(((float) (((fabTransformationBehavior$FabTransformationSpec.getDelay() + fabTransformationBehavior$FabTransformationSpec.getDuration()) + 17) - delay)) / ((float) duration)));
    }

    @Nullable
    private ViewGroup calculateChildContentContainer(@NonNull View view) {
        View findViewById = view.findViewById(R.id.mtrl_child_content_container);
        if (findViewById != null) {
            return toViewGroupOrNull(findViewById);
        }
        if (!(view instanceof TransformationChildLayout)) {
            if (!(view instanceof TransformationChildCard)) {
                return toViewGroupOrNull(view);
            }
        }
        return toViewGroupOrNull(((ViewGroup) view).getChildAt(0));
    }

    @Nullable
    private ViewGroup toViewGroupOrNull(View view) {
        return view instanceof ViewGroup ? (ViewGroup) view : null;
    }

    private int getBackgroundTint(@NonNull View view) {
        ColorStateList backgroundTintList = ViewCompat.getBackgroundTintList(view);
        return backgroundTintList != null ? backgroundTintList.getColorForState(view.getDrawableState(), backgroundTintList.getDefaultColor()) : null;
    }

    private void createPreFillRadialExpansion(View view, long j, int i, int i2, float f, @NonNull List<Animator> list) {
        if (VERSION.SDK_INT >= 21 && j > 0) {
            view = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
            view.setStartDelay(0);
            view.setDuration(j);
            list.add(view);
        }
    }

    private void createPostFillRadialExpansion(View view, long j, long j2, long j3, int i, int i2, float f, @NonNull List<Animator> list) {
        if (VERSION.SDK_INT >= 21) {
            j += j2;
            if (j < j3) {
                view = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
                view.setStartDelay(j);
                view.setDuration(j3 - j);
                list.add(view);
            }
        }
    }
}
