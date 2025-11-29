package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.Transition.TransitionListenerAdapter;
import com.transitionseverywhere.utils.AnimatorUtils;
import com.transitionseverywhere.utils.PointFProperty;
import com.transitionseverywhere.utils.RectEvaluator;
import com.transitionseverywhere.utils.ViewGroupUtils;
import com.transitionseverywhere.utils.ViewOverlayUtils;
import com.transitionseverywhere.utils.ViewUtils;
import java.util.Map;

@TargetApi(14)
public class ChangeBounds extends Transition {
    private static final PointFProperty<View> BOTTOM_RIGHT_ONLY_PROPERTY;
    private static final PointFProperty<ViewBounds> BOTTOM_RIGHT_PROPERTY;
    private static final PointFProperty<Drawable> DRAWABLE_ORIGIN_PROPERTY;
    private static final String LOG_TAG = "ChangeBounds";
    private static final PointFProperty<View> POSITION_PROPERTY;
    private static final String PROPNAME_BOUNDS = "android:changeBounds:bounds";
    private static final String PROPNAME_CLIP = "android:changeBounds:clip";
    private static final String PROPNAME_PARENT = "android:changeBounds:parent";
    private static final String PROPNAME_WINDOW_X = "android:changeBounds:windowX";
    private static final String PROPNAME_WINDOW_Y = "android:changeBounds:windowY";
    private static final PointFProperty<View> TOP_LEFT_ONLY_PROPERTY;
    private static final PointFProperty<ViewBounds> TOP_LEFT_PROPERTY;
    private static RectEvaluator sRectEvaluator;
    private static final String[] sTransitionProperties = new String[]{PROPNAME_BOUNDS, PROPNAME_CLIP, PROPNAME_PARENT, PROPNAME_WINDOW_X, PROPNAME_WINDOW_Y};
    boolean mReparent;
    boolean mResizeClip;
    int[] tempLocation;

    private static class ViewBounds extends AnimatorListenerAdapter {
        private int mBottom;
        private boolean mIsBottomRightSet;
        private boolean mIsTopLeftSet;
        private int mLeft;
        private int mRight;
        private int mTop;
        private View mView;

        public ViewBounds(View view) {
            this.mView = view;
        }

        public void setTopLeft(PointF pointF) {
            this.mLeft = Math.round(pointF.x);
            this.mTop = Math.round(pointF.y);
            this.mIsTopLeftSet = true;
            if (this.mIsBottomRightSet != null) {
                setLeftTopRightBottom();
            }
        }

        public void setBottomRight(PointF pointF) {
            this.mRight = Math.round(pointF.x);
            this.mBottom = Math.round(pointF.y);
            this.mIsBottomRightSet = true;
            if (this.mIsTopLeftSet != null) {
                setLeftTopRightBottom();
            }
        }

        private void setLeftTopRightBottom() {
            ViewUtils.setLeftTopRightBottom(this.mView, this.mLeft, this.mTop, this.mRight, this.mBottom);
            this.mIsTopLeftSet = false;
            this.mIsBottomRightSet = false;
        }
    }

    static {
        if (VERSION.SDK_INT >= 14) {
            DRAWABLE_ORIGIN_PROPERTY = new PointFProperty<Drawable>() {
                private Rect mBounds = new Rect();

                public void set(Drawable drawable, PointF pointF) {
                    drawable.copyBounds(this.mBounds);
                    this.mBounds.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
                    drawable.setBounds(this.mBounds);
                }

                public PointF get(Drawable drawable) {
                    drawable.copyBounds(this.mBounds);
                    Rect rect = this.mBounds;
                    return new PointF((float) rect.left, (float) rect.top);
                }
            };
            TOP_LEFT_PROPERTY = new PointFProperty<ViewBounds>() {
                public void set(ViewBounds viewBounds, PointF pointF) {
                    viewBounds.setTopLeft(pointF);
                }
            };
            BOTTOM_RIGHT_PROPERTY = new PointFProperty<ViewBounds>() {
                public void set(ViewBounds viewBounds, PointF pointF) {
                    viewBounds.setBottomRight(pointF);
                }
            };
            BOTTOM_RIGHT_ONLY_PROPERTY = new PointFProperty<View>() {
                public void set(View view, PointF pointF) {
                    ViewUtils.setLeftTopRightBottom(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
                }
            };
            TOP_LEFT_ONLY_PROPERTY = new PointFProperty<View>() {
                public void set(View view, PointF pointF) {
                    ViewUtils.setLeftTopRightBottom(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
                }
            };
            POSITION_PROPERTY = new PointFProperty<View>() {
                public void set(View view, PointF pointF) {
                    int round = Math.round(pointF.x);
                    pointF = Math.round(pointF.y);
                    ViewUtils.setLeftTopRightBottom(view, round, pointF, view.getWidth() + round, view.getHeight() + pointF);
                }
            };
            return;
        }
        DRAWABLE_ORIGIN_PROPERTY = null;
        TOP_LEFT_PROPERTY = null;
        BOTTOM_RIGHT_PROPERTY = null;
        BOTTOM_RIGHT_ONLY_PROPERTY = null;
        TOP_LEFT_ONLY_PROPERTY = null;
        POSITION_PROPERTY = null;
    }

    public ChangeBounds() {
        this.tempLocation = new int[2];
        this.mResizeClip = false;
        this.mReparent = false;
    }

    public ChangeBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.tempLocation = new int[2];
        this.mResizeClip = false;
        this.mReparent = false;
        context = context.obtainStyledAttributes(attributeSet, R.styleable.ChangeBounds);
        attributeSet = context.getBoolean(R.styleable.ChangeBounds_resizeClip, false);
        context.recycle();
        setResizeClip(attributeSet);
    }

    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    public void setResizeClip(boolean z) {
        this.mResizeClip = z;
    }

    public boolean getResizeClip() {
        return this.mResizeClip;
    }

    public void setReparent(boolean z) {
        this.mReparent = z;
    }

    private void captureValues(TransitionValues transitionValues) {
        View view = transitionValues.view;
        if (ViewUtils.isLaidOut(view, false) || view.getWidth() != 0 || view.getHeight() != 0) {
            transitionValues.values.put(PROPNAME_BOUNDS, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            transitionValues.values.put(PROPNAME_PARENT, transitionValues.view.getParent());
            if (this.mReparent) {
                transitionValues.view.getLocationInWindow(this.tempLocation);
                transitionValues.values.put(PROPNAME_WINDOW_X, Integer.valueOf(this.tempLocation[0]));
                transitionValues.values.put(PROPNAME_WINDOW_Y, Integer.valueOf(this.tempLocation[1]));
            }
            if (this.mResizeClip) {
                transitionValues.values.put(PROPNAME_CLIP, ViewUtils.getClipBounds(view));
            }
        }
    }

    public void captureStartValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    public void captureEndValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    private boolean parentMatches(View view, View view2) {
        if (!this.mReparent) {
            return true;
        }
        TransitionValues matchedTransitionValues = getMatchedTransitionValues(view, true);
        if (matchedTransitionValues == null) {
            if (view == view2) {
                return true;
            }
        } else if (view2 == matchedTransitionValues.view) {
            return true;
        }
        return false;
    }

    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        ChangeBounds changeBounds;
        ChangeBounds changeBounds2 = this;
        ViewGroup viewGroup2 = viewGroup;
        TransitionValues transitionValues3 = transitionValues;
        TransitionValues transitionValues4 = transitionValues2;
        if (transitionValues3 != null) {
            if (transitionValues4 != null) {
                if (sRectEvaluator == null) {
                    sRectEvaluator = new RectEvaluator();
                }
                Map map = transitionValues3.values;
                Map map2 = transitionValues4.values;
                String str = PROPNAME_PARENT;
                ViewGroup viewGroup3 = (ViewGroup) map.get(str);
                ViewGroup viewGroup4 = (ViewGroup) map2.get(str);
                if (viewGroup3 != null) {
                    if (viewGroup4 != null) {
                        View view = transitionValues4.view;
                        int i;
                        int i2;
                        Map map3;
                        String str2;
                        int i3;
                        View view2;
                        final int i4;
                        int i5;
                        if (parentMatches(viewGroup3, viewGroup4)) {
                            Map map4 = transitionValues3.values;
                            String str3 = PROPNAME_BOUNDS;
                            Rect rect = (Rect) map4.get(str3);
                            Rect rect2 = (Rect) transitionValues4.values.get(str3);
                            int i6 = rect.left;
                            int i7 = rect2.left;
                            int i8 = rect.top;
                            int i9 = rect2.top;
                            int i10 = rect.right;
                            int i11 = rect2.right;
                            int i12 = rect.bottom;
                            int i13 = rect2.bottom;
                            int i14 = i10 - i6;
                            i = i12 - i8;
                            int i15 = i11 - i7;
                            i2 = i13 - i9;
                            map3 = transitionValues3.values;
                            View view3 = view;
                            str2 = PROPNAME_CLIP;
                            Rect rect3 = (Rect) map3.get(str2);
                            Rect rect4 = (Rect) transitionValues4.values.get(str2);
                            if ((i14 == 0 || i == 0) && (i15 == 0 || i2 == 0)) {
                                i3 = 0;
                            } else {
                                if (i6 == i7) {
                                    if (i8 == i9) {
                                        i3 = 0;
                                        if (!(i10 == i11 && i12 == i13)) {
                                            i3++;
                                        }
                                    }
                                }
                                i3 = 1;
                                i3++;
                            }
                            if (!(rect3 == null || rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
                                i3++;
                            }
                            if (i3 > 0) {
                                View view4;
                                Animator mergeAnimators;
                                boolean z;
                                final ViewGroup viewGroup5;
                                int i16 = i13;
                                if (changeBounds2.mResizeClip) {
                                    if (rect3 != null || rect4 != null) {
                                        Animator animator;
                                        Animator ofObject;
                                        final View view5;
                                        final Rect rect5;
                                        view2 = view3;
                                        ViewUtils.setLeftTopRightBottom(view2, i6, i8, Math.max(i14, i15) + i6, Math.max(i, i2) + i8);
                                        if (i6 == i7) {
                                            if (i8 == i9) {
                                                i3 = i14;
                                                i12 = i11;
                                                transitionValues = i9;
                                                transitionValues2 = i7;
                                                animator = null;
                                                if (rect3 != null) {
                                                    i6 = 0;
                                                    rect3 = new Rect(0, 0, i3, i);
                                                } else {
                                                    i6 = 0;
                                                }
                                                if (rect3.equals(rect4 != null ? new Rect(i6, i6, i15, i2) : rect4)) {
                                                    ViewUtils.setClipBounds(view2, rect3);
                                                    ofObject = ObjectAnimator.ofObject(view2, ChangeClipBounds.VIEW_CLIP_BOUNDS, sRectEvaluator, new Rect[]{rect3, r1});
                                                    i14 = i12;
                                                    view5 = view2;
                                                    rect5 = rect4;
                                                    view = view2;
                                                    i13 = transitionValues2;
                                                    i2 = transitionValues;
                                                    i15 = i14;
                                                    view4 = view;
                                                    i4 = i16;
                                                    ofObject.addListener(new AnimatorListenerAdapter() {
                                                        private boolean mIsCanceled;

                                                        public void onAnimationCancel(Animator animator) {
                                                            this.mIsCanceled = true;
                                                        }

                                                        public void onAnimationEnd(Animator animator) {
                                                            if (this.mIsCanceled == null) {
                                                                ViewUtils.setClipBounds(view5, rect5);
                                                                ViewUtils.setLeftTopRightBottom(view5, i13, i2, i15, i4);
                                                            }
                                                        }
                                                    });
                                                } else {
                                                    view4 = view2;
                                                    ofObject = null;
                                                }
                                                mergeAnimators = TransitionUtils.mergeAnimators(animator, ofObject);
                                                view2 = view4;
                                                z = true;
                                                if (view2.getParent() instanceof ViewGroup) {
                                                    viewGroup5 = (ViewGroup) view2.getParent();
                                                    ViewGroupUtils.suppressLayout(viewGroup5, z);
                                                    addListener(new TransitionListenerAdapter() {
                                                        boolean mCanceled = null;

                                                        public void onTransitionCancel(Transition transition) {
                                                            ViewGroupUtils.suppressLayout(viewGroup5, false);
                                                            this.mCanceled = true;
                                                        }

                                                        public void onTransitionEnd(Transition transition) {
                                                            if (this.mCanceled == null) {
                                                                ViewGroupUtils.suppressLayout(viewGroup5, false);
                                                            }
                                                        }

                                                        public void onTransitionPause(Transition transition) {
                                                            ViewGroupUtils.suppressLayout(viewGroup5, false);
                                                        }

                                                        public void onTransitionResume(Transition transition) {
                                                            ViewGroupUtils.suppressLayout(viewGroup5, true);
                                                        }
                                                    });
                                                } else {
                                                    changeBounds = this;
                                                }
                                                return mergeAnimators;
                                            }
                                        }
                                        float f = (float) i6;
                                        float f2 = (float) i7;
                                        float f3 = (float) i8;
                                        i3 = i14;
                                        float f4 = f;
                                        i12 = i11;
                                        transitionValues = i9;
                                        transitionValues2 = i7;
                                        animator = AnimatorUtils.ofPointF(view2, POSITION_PROPERTY, getPathMotion(), f4, f3, f2, (float) i9);
                                        if (rect3 != null) {
                                            i6 = 0;
                                        } else {
                                            i6 = 0;
                                            rect3 = new Rect(0, 0, i3, i);
                                        }
                                        if (rect4 != null) {
                                        }
                                        if (rect3.equals(rect4 != null ? new Rect(i6, i6, i15, i2) : rect4)) {
                                            view4 = view2;
                                            ofObject = null;
                                        } else {
                                            ViewUtils.setClipBounds(view2, rect3);
                                            ofObject = ObjectAnimator.ofObject(view2, ChangeClipBounds.VIEW_CLIP_BOUNDS, sRectEvaluator, new Rect[]{rect3, r1});
                                            i14 = i12;
                                            view5 = view2;
                                            rect5 = rect4;
                                            view = view2;
                                            i13 = transitionValues2;
                                            i2 = transitionValues;
                                            i15 = i14;
                                            view4 = view;
                                            i4 = i16;
                                            ofObject.addListener(/* anonymous class already generated */);
                                        }
                                        mergeAnimators = TransitionUtils.mergeAnimators(animator, ofObject);
                                        view2 = view4;
                                        z = true;
                                        if (view2.getParent() instanceof ViewGroup) {
                                            changeBounds = this;
                                        } else {
                                            viewGroup5 = (ViewGroup) view2.getParent();
                                            ViewGroupUtils.suppressLayout(viewGroup5, z);
                                            addListener(/* anonymous class already generated */);
                                        }
                                        return mergeAnimators;
                                    }
                                }
                                i5 = i14;
                                i14 = i11;
                                transitionValues = i9;
                                transitionValues2 = i7;
                                view4 = view3;
                                i11 = i16;
                                ViewUtils.setLeftTopRightBottom(view4, i6, i8, i10, i12);
                                if (i3 != 2) {
                                    i = transitionValues;
                                    i3 = transitionValues2;
                                    view2 = view4;
                                    z = true;
                                    if (i6 == i3) {
                                        if (i8 == i) {
                                            mergeAnimators = AnimatorUtils.ofPointF(view2, BOTTOM_RIGHT_ONLY_PROPERTY, getPathMotion(), (float) i10, (float) i12, (float) i14, (float) i11);
                                        }
                                    }
                                    mergeAnimators = AnimatorUtils.ofPointF(view2, TOP_LEFT_ONLY_PROPERTY, getPathMotion(), (float) i6, (float) i8, (float) i3, (float) i);
                                } else if (i5 == i15 && i == i2) {
                                    view2 = view4;
                                    z = true;
                                    mergeAnimators = AnimatorUtils.ofPointF(view4, POSITION_PROPERTY, getPathMotion(), (float) i6, (float) i8, (float) transitionValues2, (float) transitionValues);
                                } else {
                                    i = transitionValues;
                                    i3 = transitionValues2;
                                    view2 = view4;
                                    z = true;
                                    AnimatorListener viewBounds = new ViewBounds(view2);
                                    Animator ofPointF = AnimatorUtils.ofPointF(viewBounds, TOP_LEFT_PROPERTY, getPathMotion(), (float) i6, (float) i8, (float) i3, (float) i);
                                    Animator ofPointF2 = AnimatorUtils.ofPointF(viewBounds, BOTTOM_RIGHT_PROPERTY, getPathMotion(), (float) i10, (float) i12, (float) i14, (float) i11);
                                    Animator animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(new Animator[]{ofPointF, ofPointF2});
                                    animatorSet.addListener(viewBounds);
                                    mergeAnimators = animatorSet;
                                }
                                if (view2.getParent() instanceof ViewGroup) {
                                    viewGroup5 = (ViewGroup) view2.getParent();
                                    ViewGroupUtils.suppressLayout(viewGroup5, z);
                                    addListener(/* anonymous class already generated */);
                                } else {
                                    changeBounds = this;
                                }
                                return mergeAnimators;
                            }
                            changeBounds = changeBounds2;
                        } else {
                            view2 = view;
                            viewGroup2.getLocationInWindow(changeBounds2.tempLocation);
                            Map map5 = transitionValues3.values;
                            str2 = PROPNAME_WINDOW_X;
                            i = ((Integer) map5.get(str2)).intValue() - changeBounds2.tempLocation[0];
                            map3 = transitionValues3.values;
                            String str4 = PROPNAME_WINDOW_Y;
                            i5 = ((Integer) map3.get(str4)).intValue() - changeBounds2.tempLocation[1];
                            i4 = ((Integer) transitionValues4.values.get(str2)).intValue() - changeBounds2.tempLocation[0];
                            i3 = ((Integer) transitionValues4.values.get(str4)).intValue() - changeBounds2.tempLocation[1];
                            if (i == i4) {
                                if (i5 != i3) {
                                }
                            }
                            i2 = view2.getWidth();
                            int height = view2.getHeight();
                            Bitmap createBitmap = Bitmap.createBitmap(i2, height, Config.ARGB_8888);
                            view2.draw(new Canvas(createBitmap));
                            Drawable bitmapDrawable = new BitmapDrawable(viewGroup.getContext().getResources(), createBitmap);
                            bitmapDrawable.setBounds(i, i5, i2 + i, height + i5);
                            Animator ofPointF3 = AnimatorUtils.ofPointF(bitmapDrawable, DRAWABLE_ORIGIN_PROPERTY, getPathMotion(), (float) i, (float) i5, (float) i4, (float) i3);
                            if (ofPointF3 != null) {
                                final float alpha = view2.getAlpha();
                                view2.setAlpha(0.0f);
                                ViewOverlayUtils.addOverlay(viewGroup2, bitmapDrawable);
                                viewGroup2 = viewGroup;
                                final Drawable drawable = bitmapDrawable;
                                ofPointF3.addListener(new AnimatorListenerAdapter() {
                                    public void onAnimationEnd(Animator animator) {
                                        ViewOverlayUtils.removeOverlay(viewGroup2, drawable);
                                        view2.setAlpha(alpha);
                                    }
                                });
                            }
                            return ofPointF3;
                        }
                        return null;
                    }
                }
                changeBounds = changeBounds2;
                return null;
            }
        }
        changeBounds = changeBounds2;
        return null;
    }
}
