package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.Transition.TransitionListener;
import com.transitionseverywhere.utils.ViewGroupUtils;
import com.transitionseverywhere.utils.ViewUtils;
import java.util.Map;

@TargetApi(14)
public abstract class Visibility extends Transition {
    public static final int MODE_IN = 1;
    public static final int MODE_OUT = 2;
    private static final String PROPNAME_PARENT = "android:visibility:parent";
    protected static final String PROPNAME_SCREEN_LOCATION = "android:visibility:screenLocation";
    static final String PROPNAME_VISIBILITY = "android:visibility:visibility";
    private static final String[] sTransitionProperties = new String[]{PROPNAME_VISIBILITY, PROPNAME_PARENT};
    private int mForcedEndVisibility = -1;
    private int mForcedStartVisibility = -1;
    private int mMode = 3;

    private static class DisappearListener extends AnimatorListenerAdapter implements TransitionListener {
        boolean mCanceled = false;
        private final int mFinalVisibility;
        private boolean mFinalVisibilitySet;
        private final boolean mIsForcedVisibility;
        private boolean mLayoutSuppressed;
        private final ViewGroup mParent;
        private final View mView;

        public void onTransitionCancel(Transition transition) {
        }

        public void onTransitionStart(Transition transition) {
        }

        public DisappearListener(View view, int i, boolean z) {
            this.mView = view;
            this.mIsForcedVisibility = z;
            this.mFinalVisibility = i;
            this.mParent = (ViewGroup) view.getParent();
            suppressLayout(true);
        }

        public void onAnimationPause(Animator animator) {
            if (this.mCanceled == null && this.mIsForcedVisibility == null) {
                ViewUtils.setTransitionVisibility(this.mView, this.mFinalVisibility);
            }
        }

        public void onAnimationResume(Animator animator) {
            if (this.mCanceled == null && this.mIsForcedVisibility == null) {
                ViewUtils.setTransitionVisibility(this.mView, 0);
            }
        }

        public void onAnimationCancel(Animator animator) {
            this.mCanceled = true;
        }

        public void onAnimationEnd(Animator animator) {
            hideViewWhenNotCanceled();
        }

        public void onTransitionEnd(Transition transition) {
            hideViewWhenNotCanceled();
        }

        public void onTransitionPause(Transition transition) {
            suppressLayout(null);
        }

        public void onTransitionResume(Transition transition) {
            suppressLayout(true);
        }

        private void hideViewWhenNotCanceled() {
            if (!this.mCanceled) {
                if (this.mIsForcedVisibility) {
                    View view = this.mView;
                    view.setTag(R.id.transitionAlpha, Float.valueOf(view.getAlpha()));
                    this.mView.setAlpha(0.0f);
                } else if (!this.mFinalVisibilitySet) {
                    ViewUtils.setTransitionVisibility(this.mView, this.mFinalVisibility);
                    ViewGroup viewGroup = this.mParent;
                    if (viewGroup != null) {
                        viewGroup.invalidate();
                    }
                    this.mFinalVisibilitySet = true;
                }
            }
            suppressLayout(false);
        }

        private void suppressLayout(boolean z) {
            if (this.mLayoutSuppressed != z) {
                ViewGroup viewGroup = this.mParent;
                if (viewGroup != null && !this.mIsForcedVisibility) {
                    this.mLayoutSuppressed = z;
                    ViewGroupUtils.suppressLayout(viewGroup, z);
                }
            }
        }
    }

    private static class VisibilityInfo {
        ViewGroup endParent;
        int endVisibility;
        boolean fadeIn;
        ViewGroup startParent;
        int startVisibility;
        boolean visibilityChange;

        private VisibilityInfo() {
        }
    }

    public Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return null;
    }

    public Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return null;
    }

    public Visibility(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context = context.obtainStyledAttributes(attributeSet, R.styleable.VisibilityTransition);
        attributeSet = context.getInt(R.styleable.VisibilityTransition_transitionVisibilityMode, 0);
        context.recycle();
        if (attributeSet != null) {
            setMode(attributeSet);
        }
    }

    public Visibility setMode(int i) {
        if ((i & -4) == 0) {
            this.mMode = i;
            return this;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    public int getMode() {
        return this.mMode;
    }

    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    private void captureValues(TransitionValues transitionValues, int i) {
        if (i == -1) {
            i = transitionValues.view.getVisibility();
        }
        transitionValues.values.put(PROPNAME_VISIBILITY, Integer.valueOf(i));
        transitionValues.values.put(PROPNAME_PARENT, transitionValues.view.getParent());
        i = new int[2];
        transitionValues.view.getLocationOnScreen(i);
        transitionValues.values.put(PROPNAME_SCREEN_LOCATION, i);
    }

    public void captureStartValues(TransitionValues transitionValues) {
        captureValues(transitionValues, this.mForcedStartVisibility);
    }

    public void captureEndValues(TransitionValues transitionValues) {
        captureValues(transitionValues, this.mForcedEndVisibility);
    }

    public void forceVisibility(int i, boolean z) {
        if (z) {
            this.mForcedStartVisibility = i;
        } else {
            this.mForcedEndVisibility = i;
        }
    }

    public boolean isVisible(TransitionValues transitionValues) {
        boolean z = false;
        if (transitionValues == null) {
            return false;
        }
        int intValue = ((Integer) transitionValues.values.get(PROPNAME_VISIBILITY)).intValue();
        View view = (View) transitionValues.values.get(PROPNAME_PARENT);
        if (intValue == 0 && view != null) {
            z = true;
        }
        return z;
    }

    private static VisibilityInfo getVisibilityChangeInfo(TransitionValues transitionValues, TransitionValues transitionValues2) {
        VisibilityInfo visibilityInfo = new VisibilityInfo();
        visibilityInfo.visibilityChange = false;
        visibilityInfo.fadeIn = false;
        String str = PROPNAME_PARENT;
        String str2 = PROPNAME_VISIBILITY;
        if (transitionValues == null || !transitionValues.values.containsKey(str2)) {
            visibilityInfo.startVisibility = -1;
            visibilityInfo.startParent = null;
        } else {
            visibilityInfo.startVisibility = ((Integer) transitionValues.values.get(str2)).intValue();
            visibilityInfo.startParent = (ViewGroup) transitionValues.values.get(str);
        }
        if (transitionValues2 == null || !transitionValues2.values.containsKey(str2)) {
            visibilityInfo.endVisibility = -1;
            visibilityInfo.endParent = null;
        } else {
            visibilityInfo.endVisibility = ((Integer) transitionValues2.values.get(str2)).intValue();
            visibilityInfo.endParent = (ViewGroup) transitionValues2.values.get(str);
        }
        if (transitionValues == null || transitionValues2 == null) {
            if (transitionValues == null && visibilityInfo.endVisibility == null) {
                visibilityInfo.fadeIn = true;
                visibilityInfo.visibilityChange = true;
            } else if (transitionValues2 == null && visibilityInfo.startVisibility == null) {
                visibilityInfo.fadeIn = false;
                visibilityInfo.visibilityChange = true;
            }
        } else if (visibilityInfo.startVisibility == visibilityInfo.endVisibility && visibilityInfo.startParent == visibilityInfo.endParent) {
            return visibilityInfo;
        } else {
            transitionValues = visibilityInfo.startVisibility;
            transitionValues2 = visibilityInfo.endVisibility;
            if (transitionValues == transitionValues2) {
                transitionValues = visibilityInfo.startParent;
                transitionValues2 = visibilityInfo.endParent;
                if (transitionValues != transitionValues2) {
                    if (transitionValues2 == null) {
                        visibilityInfo.fadeIn = false;
                        visibilityInfo.visibilityChange = true;
                    } else if (transitionValues == null) {
                        visibilityInfo.fadeIn = true;
                        visibilityInfo.visibilityChange = true;
                    }
                }
            } else if (transitionValues == null) {
                visibilityInfo.fadeIn = false;
                visibilityInfo.visibilityChange = true;
            } else if (transitionValues2 == null) {
                visibilityInfo.fadeIn = true;
                visibilityInfo.visibilityChange = true;
            }
        }
        return visibilityInfo;
    }

    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        VisibilityInfo visibilityChangeInfo = getVisibilityChangeInfo(transitionValues, transitionValues2);
        if (!visibilityChangeInfo.visibilityChange || (visibilityChangeInfo.startParent == null && visibilityChangeInfo.endParent == null)) {
            return null;
        }
        if (visibilityChangeInfo.fadeIn) {
            return onAppear(viewGroup, transitionValues, visibilityChangeInfo.startVisibility, transitionValues2, visibilityChangeInfo.endVisibility);
        }
        return onDisappear(viewGroup, transitionValues, visibilityChangeInfo.startVisibility, transitionValues2, visibilityChangeInfo.endVisibility);
    }

    public Animator onAppear(ViewGroup viewGroup, TransitionValues transitionValues, int i, TransitionValues transitionValues2, int i2) {
        if ((this.mMode & 1) == 1) {
            if (transitionValues2 != null) {
                i = 0;
                if (transitionValues == null) {
                    View view = (View) transitionValues2.view.getParent();
                    if (getVisibilityChangeInfo(getMatchedTransitionValues(view, false), getTransitionValues(view, false)).visibilityChange) {
                        return null;
                    }
                }
                if (!(this.mForcedStartVisibility == -1 && this.mForcedEndVisibility == -1)) {
                    i = 1;
                }
                if (i != 0) {
                    i = transitionValues2.view.getTag(R.id.transitionAlpha);
                    if ((i instanceof Float) != 0) {
                        transitionValues2.view.setAlpha(((Float) i).floatValue());
                        transitionValues2.view.setTag(R.id.transitionAlpha, null);
                    }
                }
                return onAppear(viewGroup, transitionValues2.view, transitionValues, transitionValues2);
            }
        }
        return null;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.animation.Animator onDisappear(final android.view.ViewGroup r8, com.transitionseverywhere.TransitionValues r9, int r10, com.transitionseverywhere.TransitionValues r11, int r12) {
        /*
        r7 = this;
        r10 = r7.mMode;
        r0 = 2;
        r10 = r10 & r0;
        r1 = 0;
        if (r10 == r0) goto L_0x0008;
    L_0x0007:
        return r1;
    L_0x0008:
        if (r9 == 0) goto L_0x000d;
    L_0x000a:
        r10 = r9.view;
        goto L_0x000e;
    L_0x000d:
        r10 = r1;
    L_0x000e:
        if (r11 == 0) goto L_0x0013;
    L_0x0010:
        r0 = r11.view;
        goto L_0x0014;
    L_0x0013:
        r0 = r1;
    L_0x0014:
        r2 = -1;
        r3 = 0;
        r4 = 1;
        if (r0 == 0) goto L_0x002a;
    L_0x0019:
        r5 = r0.getParent();
        if (r5 != 0) goto L_0x0020;
    L_0x001f:
        goto L_0x002a;
    L_0x0020:
        r5 = 4;
        if (r12 != r5) goto L_0x0024;
    L_0x0023:
        goto L_0x0026;
    L_0x0024:
        if (r10 != r0) goto L_0x0049;
    L_0x0026:
        r5 = r0;
        r0 = r1;
        goto L_0x0089;
    L_0x002a:
        if (r0 == 0) goto L_0x002e;
    L_0x002c:
        r5 = r1;
        goto L_0x0089;
    L_0x002e:
        if (r10 == 0) goto L_0x0087;
    L_0x0030:
        r0 = com.transitionseverywhere.R.id.overlay_view;
        r0 = r10.getTag(r0);
        if (r0 == 0) goto L_0x0043;
    L_0x0038:
        r0 = com.transitionseverywhere.R.id.overlay_view;
        r0 = r10.getTag(r0);
        r0 = (android.view.View) r0;
        r5 = r1;
        r6 = 1;
        goto L_0x008a;
    L_0x0043:
        r0 = r10.getParent();
        if (r0 != 0) goto L_0x004b;
    L_0x0049:
        r0 = r10;
        goto L_0x002c;
    L_0x004b:
        r0 = r10.getParent();
        r0 = r0 instanceof android.view.View;
        if (r0 == 0) goto L_0x0087;
    L_0x0053:
        r0 = r10.getParent();
        r0 = (android.view.View) r0;
        r5 = r7.getTransitionValues(r0, r4);
        r6 = r7.getMatchedTransitionValues(r0, r4);
        r5 = getVisibilityChangeInfo(r5, r6);
        r5 = r5.visibilityChange;
        if (r5 != 0) goto L_0x006e;
    L_0x0069:
        r0 = com.transitionseverywhere.TransitionUtils.copyViewImage(r8, r10, r0);
        goto L_0x002c;
    L_0x006e:
        r5 = r0.getParent();
        if (r5 != 0) goto L_0x0085;
    L_0x0074:
        r0 = r0.getId();
        if (r0 == r2) goto L_0x0085;
    L_0x007a:
        r0 = r8.findViewById(r0);
        if (r0 == 0) goto L_0x0085;
    L_0x0080:
        r0 = r7.mCanRemoveViews;
        if (r0 == 0) goto L_0x0085;
    L_0x0084:
        goto L_0x0049;
    L_0x0085:
        r0 = r1;
        goto L_0x002c;
    L_0x0087:
        r0 = r1;
        r5 = r0;
    L_0x0089:
        r6 = 0;
    L_0x008a:
        if (r0 == 0) goto L_0x00bb;
    L_0x008c:
        r12 = r9.values;
        r1 = "android:visibility:screenLocation";
        r12 = r12.get(r1);
        r12 = (int[]) r12;
        if (r6 != 0) goto L_0x009f;
    L_0x0098:
        r1 = r12[r3];
        r12 = r12[r4];
        com.transitionseverywhere.utils.ViewGroupOverlayUtils.addOverlay(r8, r0, r1, r12);
    L_0x009f:
        r9 = r7.onDisappear(r8, r0, r9, r11);
        if (r9 != 0) goto L_0x00a9;
    L_0x00a5:
        com.transitionseverywhere.utils.ViewGroupOverlayUtils.removeOverlay(r8, r0);
        goto L_0x00ba;
    L_0x00a9:
        if (r6 != 0) goto L_0x00ba;
    L_0x00ab:
        if (r10 == 0) goto L_0x00b2;
    L_0x00ad:
        r11 = com.transitionseverywhere.R.id.overlay_view;
        r10.setTag(r11, r0);
    L_0x00b2:
        r11 = new com.transitionseverywhere.Visibility$1;
        r11.<init>(r10, r8, r0);
        r7.addListener(r11);
    L_0x00ba:
        return r9;
    L_0x00bb:
        if (r5 == 0) goto L_0x00eb;
    L_0x00bd:
        r10 = r7.mForcedStartVisibility;
        if (r10 != r2) goto L_0x00c7;
    L_0x00c1:
        r10 = r7.mForcedEndVisibility;
        if (r10 == r2) goto L_0x00c6;
    L_0x00c5:
        goto L_0x00c7;
    L_0x00c6:
        r4 = 0;
    L_0x00c7:
        if (r4 != 0) goto L_0x00d0;
    L_0x00c9:
        r2 = r5.getVisibility();
        com.transitionseverywhere.utils.ViewUtils.setTransitionVisibility(r5, r3);
    L_0x00d0:
        r8 = r7.onDisappear(r8, r5, r9, r11);
        if (r8 == 0) goto L_0x00e5;
    L_0x00d6:
        r9 = new com.transitionseverywhere.Visibility$DisappearListener;
        r9.<init>(r5, r12, r4);
        r8.addListener(r9);
        com.transitionseverywhere.utils.AnimatorUtils.addPauseListener(r8, r9);
        r7.addListener(r9);
        goto L_0x00ea;
    L_0x00e5:
        if (r4 != 0) goto L_0x00ea;
    L_0x00e7:
        com.transitionseverywhere.utils.ViewUtils.setTransitionVisibility(r5, r2);
    L_0x00ea:
        return r8;
    L_0x00eb:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.Visibility.onDisappear(android.view.ViewGroup, com.transitionseverywhere.TransitionValues, int, com.transitionseverywhere.TransitionValues, int):android.animation.Animator");
    }

    public boolean isTransitionRequired(TransitionValues transitionValues, TransitionValues transitionValues2) {
        boolean z = false;
        if (transitionValues == null && transitionValues2 == null) {
            return false;
        }
        if (!(transitionValues == null || transitionValues2 == null)) {
            Map map = transitionValues2.values;
            String str = PROPNAME_VISIBILITY;
            if (map.containsKey(str) != transitionValues.values.containsKey(str)) {
                return false;
            }
        }
        transitionValues = getVisibilityChangeInfo(transitionValues, transitionValues2);
        if (transitionValues.visibilityChange != null && (transitionValues.startVisibility == null || transitionValues.endVisibility == null)) {
            z = true;
        }
        return z;
    }
}
