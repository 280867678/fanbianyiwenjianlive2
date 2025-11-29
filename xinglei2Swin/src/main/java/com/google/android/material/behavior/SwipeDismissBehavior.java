package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.core.view.accessibility.AccessibilityViewCommand.CommandArguments;
import androidx.customview.widget.ViewDragHelper;
import androidx.customview.widget.ViewDragHelper.Callback;

public class SwipeDismissBehavior<V extends View> extends Behavior<V> {
    private static final float DEFAULT_ALPHA_END_DISTANCE = 0.5f;
    private static final float DEFAULT_ALPHA_START_DISTANCE = 0.0f;
    private static final float DEFAULT_DRAG_DISMISS_THRESHOLD = 0.5f;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SETTLING = 2;
    public static final int SWIPE_DIRECTION_ANY = 2;
    public static final int SWIPE_DIRECTION_END_TO_START = 1;
    public static final int SWIPE_DIRECTION_START_TO_END = 0;
    float alphaEndSwipeDistance = 0.5f;
    float alphaStartSwipeDistance = 0.0f;
    private final Callback dragCallback = new Callback() {
        private static final int INVALID_POINTER_ID = -1;
        private int activePointerId = -1;
        private int originalCapturedViewLeft;

        public boolean tryCaptureView(View view, int i) {
            int i2 = this.activePointerId;
            return ((i2 == -1 || i2 == i) && SwipeDismissBehavior.this.canSwipeDismissView(view) != null) ? true : null;
        }

        public void onViewCaptured(@NonNull View view, int i) {
            this.activePointerId = i;
            this.originalCapturedViewLeft = view.getLeft();
            view = view.getParent();
            if (view != null) {
                view.requestDisallowInterceptTouchEvent(1);
            }
        }

        public void onViewDragStateChanged(int i) {
            SwipeDismissBehavior$OnDismissListener swipeDismissBehavior$OnDismissListener = SwipeDismissBehavior.this.listener;
            if (swipeDismissBehavior$OnDismissListener != null) {
                swipeDismissBehavior$OnDismissListener.onDragStateChanged(i);
            }
        }

        public void onViewReleased(@NonNull View view, float f, float f2) {
            int i;
            this.activePointerId = -1;
            f2 = view.getWidth();
            if (shouldDismiss(view, f) != null) {
                int left = view.getLeft();
                i = this.originalCapturedViewLeft;
                i = left < i ? i - f2 : i + f2;
                f = Float.MIN_VALUE;
            } else {
                i = this.originalCapturedViewLeft;
                f = 0.0f;
            }
            if (SwipeDismissBehavior.this.viewDragHelper.settleCapturedViewAt(i, view.getTop()) != null) {
                ViewCompat.postOnAnimation(view, new SwipeDismissBehavior$SettleRunnable(SwipeDismissBehavior.this, view, f));
            } else if (f != null) {
                f = SwipeDismissBehavior.this.listener;
                if (f != null) {
                    f.onDismiss(view);
                }
            }
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private boolean shouldDismiss(@androidx.annotation.NonNull android.view.View r6, float r7) {
            /*
            r5 = this;
            r0 = 0;
            r1 = 0;
            r2 = 1;
            r3 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1));
            if (r3 == 0) goto L_0x0036;
        L_0x0007:
            r6 = androidx.core.view.ViewCompat.getLayoutDirection(r6);
            if (r6 != r2) goto L_0x000f;
        L_0x000d:
            r6 = 1;
            goto L_0x0010;
        L_0x000f:
            r6 = 0;
        L_0x0010:
            r3 = com.google.android.material.behavior.SwipeDismissBehavior.this;
            r3 = r3.swipeDirection;
            r4 = 2;
            if (r3 != r4) goto L_0x0018;
        L_0x0017:
            return r2;
        L_0x0018:
            if (r3 != 0) goto L_0x0027;
        L_0x001a:
            if (r6 == 0) goto L_0x0021;
        L_0x001c:
            r6 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1));
            if (r6 >= 0) goto L_0x0026;
        L_0x0020:
            goto L_0x0025;
        L_0x0021:
            r6 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1));
            if (r6 <= 0) goto L_0x0026;
        L_0x0025:
            r1 = 1;
        L_0x0026:
            return r1;
        L_0x0027:
            if (r3 != r2) goto L_0x0035;
        L_0x0029:
            if (r6 == 0) goto L_0x0030;
        L_0x002b:
            r6 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1));
            if (r6 <= 0) goto L_0x0035;
        L_0x002f:
            goto L_0x0034;
        L_0x0030:
            r6 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1));
            if (r6 >= 0) goto L_0x0035;
        L_0x0034:
            r1 = 1;
        L_0x0035:
            return r1;
        L_0x0036:
            r7 = r6.getLeft();
            r0 = r5.originalCapturedViewLeft;
            r7 = r7 - r0;
            r6 = r6.getWidth();
            r6 = (float) r6;
            r0 = com.google.android.material.behavior.SwipeDismissBehavior.this;
            r0 = r0.dragDismissThreshold;
            r6 = r6 * r0;
            r6 = java.lang.Math.round(r6);
            r7 = java.lang.Math.abs(r7);
            if (r7 < r6) goto L_0x0053;
        L_0x0052:
            r1 = 1;
        L_0x0053:
            return r1;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.behavior.SwipeDismissBehavior.1.shouldDismiss(android.view.View, float):boolean");
        }

        public int getViewHorizontalDragRange(@NonNull View view) {
            return view.getWidth();
        }

        public int clampViewPositionHorizontal(@NonNull View view, int i, int i2) {
            int width;
            i2 = ViewCompat.getLayoutDirection(view) == 1 ? 1 : 0;
            int i3 = SwipeDismissBehavior.this.swipeDirection;
            if (i3 != 0) {
                if (i3 != 1) {
                    i2 = this.originalCapturedViewLeft - view.getWidth();
                    width = view.getWidth() + this.originalCapturedViewLeft;
                } else if (i2 != 0) {
                    i2 = this.originalCapturedViewLeft;
                    view = view.getWidth();
                } else {
                    i2 = this.originalCapturedViewLeft - view.getWidth();
                    width = this.originalCapturedViewLeft;
                }
                return SwipeDismissBehavior.clamp(i2, i, width);
            } else if (i2 != 0) {
                i2 = this.originalCapturedViewLeft - view.getWidth();
                width = this.originalCapturedViewLeft;
                return SwipeDismissBehavior.clamp(i2, i, width);
            } else {
                i2 = this.originalCapturedViewLeft;
                view = view.getWidth();
            }
            width = view + i2;
            return SwipeDismissBehavior.clamp(i2, i, width);
        }

        public int clampViewPositionVertical(@NonNull View view, int i, int i2) {
            return view.getTop();
        }

        public void onViewPositionChanged(@NonNull View view, int i, int i2, int i3, int i4) {
            i2 = ((float) this.originalCapturedViewLeft) + (((float) view.getWidth()) * SwipeDismissBehavior.this.alphaStartSwipeDistance);
            i3 = ((float) this.originalCapturedViewLeft) + (((float) view.getWidth()) * SwipeDismissBehavior.this.alphaEndSwipeDistance);
            i = (float) i;
            if (i <= i2) {
                view.setAlpha(1.0f);
            } else if (i >= i3) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.clamp(0.0f, 1065353216 - SwipeDismissBehavior.fraction(i2, i3, i), 1.0f));
            }
        }
    };
    float dragDismissThreshold = 0.5f;
    private boolean interceptingEvents;
    SwipeDismissBehavior$OnDismissListener listener;
    private float sensitivity = 0.0f;
    private boolean sensitivitySet;
    int swipeDirection = 2;
    ViewDragHelper viewDragHelper;

    static float fraction(float f, float f2, float f3) {
        return (f3 - f) / (f2 - f);
    }

    public boolean canSwipeDismissView(@NonNull View view) {
        return true;
    }

    public void setListener(@Nullable SwipeDismissBehavior$OnDismissListener swipeDismissBehavior$OnDismissListener) {
        this.listener = swipeDismissBehavior$OnDismissListener;
    }

    @VisibleForTesting
    @Nullable
    public SwipeDismissBehavior$OnDismissListener getListener() {
        return this.listener;
    }

    public void setSwipeDirection(int i) {
        this.swipeDirection = i;
    }

    public void setDragDismissDistance(float f) {
        this.dragDismissThreshold = clamp(0.0f, f, 1.0f);
    }

    public void setStartAlphaSwipeDistance(float f) {
        this.alphaStartSwipeDistance = clamp(0.0f, f, 1.0f);
    }

    public void setEndAlphaSwipeDistance(float f) {
        this.alphaEndSwipeDistance = clamp(0.0f, f, 1.0f);
    }

    public void setSensitivity(float f) {
        this.sensitivity = f;
        this.sensitivitySet = true;
    }

    public boolean onLayoutChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, int i) {
        coordinatorLayout = super.onLayoutChild(coordinatorLayout, v, i);
        if (ViewCompat.getImportantForAccessibility(v) == 0) {
            ViewCompat.setImportantForAccessibility(v, 1);
            updateAccessibilityActions(v);
        }
        return coordinatorLayout;
    }

    public boolean onInterceptTouchEvent(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull MotionEvent motionEvent) {
        boolean z = this.interceptingEvents;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.interceptingEvents = coordinatorLayout.isPointInChildBounds(v, (int) motionEvent.getX(), (int) motionEvent.getY());
            z = this.interceptingEvents;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.interceptingEvents = false;
        }
        if (!z) {
            return false;
        }
        ensureViewDragHelper(coordinatorLayout);
        return this.viewDragHelper.shouldInterceptTouchEvent(motionEvent);
    }

    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        coordinatorLayout = this.viewDragHelper;
        if (coordinatorLayout == null) {
            return null;
        }
        coordinatorLayout.processTouchEvent(motionEvent);
        return true;
    }

    private void ensureViewDragHelper(ViewGroup viewGroup) {
        if (this.viewDragHelper == null) {
            if (this.sensitivitySet) {
                viewGroup = ViewDragHelper.create(viewGroup, this.sensitivity, this.dragCallback);
            } else {
                viewGroup = ViewDragHelper.create(viewGroup, this.dragCallback);
            }
            this.viewDragHelper = viewGroup;
        }
    }

    private void updateAccessibilityActions(View view) {
        ViewCompat.removeAccessibilityAction(view, 1048576);
        if (canSwipeDismissView(view)) {
            ViewCompat.replaceAccessibilityAction(view, AccessibilityActionCompat.ACTION_DISMISS, null, new AccessibilityViewCommand() {
                public boolean perform(@NonNull View view, @Nullable CommandArguments commandArguments) {
                    boolean z = false;
                    if (SwipeDismissBehavior.this.canSwipeDismissView(view) == null) {
                        return false;
                    }
                    commandArguments = ViewCompat.getLayoutDirection(view) == 1 ? true : null;
                    if ((SwipeDismissBehavior.this.swipeDirection == 0 && commandArguments != null) || (SwipeDismissBehavior.this.swipeDirection == 1 && commandArguments == null)) {
                        z = true;
                    }
                    commandArguments = view.getWidth();
                    if (z) {
                        commandArguments = -commandArguments;
                    }
                    ViewCompat.offsetLeftAndRight(view, commandArguments);
                    view.setAlpha(null);
                    commandArguments = SwipeDismissBehavior.this.listener;
                    if (commandArguments != null) {
                        commandArguments.onDismiss(view);
                    }
                    return true;
                }
            });
        }
    }

    static float clamp(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    static int clamp(int i, int i2, int i3) {
        return Math.min(Math.max(i, i2), i3);
    }

    public int getDragState() {
        ViewDragHelper viewDragHelper = this.viewDragHelper;
        return viewDragHelper != null ? viewDragHelper.getViewDragState() : 0;
    }
}
