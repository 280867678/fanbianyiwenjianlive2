package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior;
import androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.core.view.accessibility.AccessibilityViewCommand.CommandArguments;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper;
import androidx.customview.widget.ViewDragHelper.Callback;
import com.google.android.material.R;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class BottomSheetBehavior<V extends View> extends Behavior<V> {
    private static final int CORNER_ANIMATION_DURATION = 500;
    private static final int DEF_STYLE_RES = R.style.Widget_Design_BottomSheet_Modal;
    private static final float HIDE_FRICTION = 0.1f;
    private static final float HIDE_THRESHOLD = 0.5f;
    public static final int PEEK_HEIGHT_AUTO = -1;
    public static final int SAVE_ALL = -1;
    public static final int SAVE_FIT_TO_CONTENTS = 2;
    public static final int SAVE_HIDEABLE = 4;
    public static final int SAVE_NONE = 0;
    public static final int SAVE_PEEK_HEIGHT = 1;
    public static final int SAVE_SKIP_COLLAPSED = 8;
    private static final int SIGNIFICANT_VEL_THRESHOLD = 500;
    public static final int STATE_COLLAPSED = 4;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_EXPANDED = 3;
    public static final int STATE_HALF_EXPANDED = 6;
    public static final int STATE_HIDDEN = 5;
    public static final int STATE_SETTLING = 2;
    private static final String TAG = "BottomSheetBehavior";
    int activePointerId;
    @NonNull
    private final ArrayList<BottomSheetBehavior$BottomSheetCallback> callbacks = new ArrayList();
    int collapsedOffset;
    private final Callback dragCallback = new Callback() {
        public boolean tryCaptureView(@NonNull View view, int i) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i2 = bottomSheetBehavior.state;
            boolean z = true;
            if (i2 == 1 || bottomSheetBehavior.touchingScrollingChild) {
                return false;
            }
            if (i2 == 3 && bottomSheetBehavior.activePointerId == i) {
                i = bottomSheetBehavior.nestedScrollingChildRef;
                i = i != 0 ? (View) i.get() : 0;
                if (!(i == 0 || i.canScrollVertically(-1) == 0)) {
                    return false;
                }
            }
            i = BottomSheetBehavior.this.viewRef;
            if (i == 0 || i.get() != view) {
                z = false;
            }
            return z;
        }

        public void onViewPositionChanged(@NonNull View view, int i, int i2, int i3, int i4) {
            BottomSheetBehavior.this.dispatchOnSlide(i2);
        }

        public void onViewDragStateChanged(int i) {
            if (i == 1 && BottomSheetBehavior.this.draggable != 0) {
                BottomSheetBehavior.this.setStateInternal(1);
            }
        }

        private boolean releasedLow(@NonNull View view) {
            view = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return view > (bottomSheetBehavior.parentHeight + bottomSheetBehavior.getExpandedOffset()) / 2 ? true : null;
        }

        public void onViewReleased(@NonNull View view, float f, float f2) {
            int i = 4;
            int top;
            int i2;
            if (f2 >= 0.0f) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (!bottomSheetBehavior.hideable || !bottomSheetBehavior.shouldHide(view, f2)) {
                    if (f2 != 0.0f) {
                        if (Math.abs(f) <= Math.abs(f2)) {
                            if (BottomSheetBehavior.this.fitToContents != null) {
                                f = BottomSheetBehavior.this.collapsedOffset;
                            } else {
                                f = view.getTop();
                                if (Math.abs(f - BottomSheetBehavior.this.halfExpandedOffset) < Math.abs(f - BottomSheetBehavior.this.collapsedOffset)) {
                                    f = BottomSheetBehavior.this.halfExpandedOffset;
                                    i = 6;
                                } else {
                                    f = BottomSheetBehavior.this.collapsedOffset;
                                }
                            }
                            BottomSheetBehavior.this.startSettlingAnimation(view, i, f, true);
                        }
                    }
                    top = view.getTop();
                    if (BottomSheetBehavior.this.fitToContents == null) {
                        f2 = BottomSheetBehavior.this;
                        i2 = f2.halfExpandedOffset;
                        if (top < i2) {
                            if (top < Math.abs(top - f2.collapsedOffset)) {
                                f = BottomSheetBehavior.this.expandedOffset;
                            } else {
                                f = BottomSheetBehavior.this.halfExpandedOffset;
                            }
                        } else if (Math.abs(top - i2) < Math.abs(top - BottomSheetBehavior.this.collapsedOffset)) {
                            f = BottomSheetBehavior.this.halfExpandedOffset;
                        } else {
                            f = BottomSheetBehavior.this.collapsedOffset;
                            BottomSheetBehavior.this.startSettlingAnimation(view, i, f, true);
                        }
                        i = 6;
                        BottomSheetBehavior.this.startSettlingAnimation(view, i, f, true);
                    } else if (Math.abs(top - BottomSheetBehavior.this.fitToContentsOffset) < Math.abs(top - BottomSheetBehavior.this.collapsedOffset)) {
                        f = BottomSheetBehavior.this.fitToContentsOffset;
                    } else {
                        f = BottomSheetBehavior.this.collapsedOffset;
                        BottomSheetBehavior.this.startSettlingAnimation(view, i, f, true);
                    }
                } else if ((Math.abs(f) < Math.abs(f2) && f2 > 500.0f) || releasedLow(view) != null) {
                    f = BottomSheetBehavior.this.parentHeight;
                    i = 5;
                    BottomSheetBehavior.this.startSettlingAnimation(view, i, f, true);
                } else if (BottomSheetBehavior.this.fitToContents != null) {
                    f = BottomSheetBehavior.this.fitToContentsOffset;
                } else if (Math.abs(view.getTop() - BottomSheetBehavior.this.expandedOffset) < Math.abs(view.getTop() - BottomSheetBehavior.this.halfExpandedOffset)) {
                    f = BottomSheetBehavior.this.expandedOffset;
                } else {
                    f = BottomSheetBehavior.this.halfExpandedOffset;
                    i = 6;
                    BottomSheetBehavior.this.startSettlingAnimation(view, i, f, true);
                }
            } else if (BottomSheetBehavior.this.fitToContents != null) {
                f = BottomSheetBehavior.this.fitToContentsOffset;
            } else {
                top = view.getTop();
                f2 = BottomSheetBehavior.this;
                i2 = f2.halfExpandedOffset;
                if (top > i2) {
                    f = i2;
                    i = 6;
                    BottomSheetBehavior.this.startSettlingAnimation(view, i, f, true);
                }
                f = f2.expandedOffset;
            }
            i = 3;
            BottomSheetBehavior.this.startSettlingAnimation(view, i, f, true);
        }

        public int clampViewPositionVertical(@NonNull View view, int i, int i2) {
            view = BottomSheetBehavior.this.getExpandedOffset();
            i2 = BottomSheetBehavior.this;
            return MathUtils.clamp(i, view, i2.hideable ? i2.parentHeight : i2.collapsedOffset);
        }

        public int clampViewPositionHorizontal(@NonNull View view, int i, int i2) {
            return view.getLeft();
        }

        public int getViewVerticalDragRange(@NonNull View view) {
            view = BottomSheetBehavior.this;
            if (view.hideable) {
                return view.parentHeight;
            }
            return view.collapsedOffset;
        }
    };
    private boolean draggable = true;
    float elevation = -1.0f;
    int expandedOffset;
    private boolean fitToContents = true;
    int fitToContentsOffset;
    private boolean gestureInsetBottomIgnored;
    int halfExpandedOffset;
    float halfExpandedRatio = HIDE_THRESHOLD;
    boolean hideable;
    private boolean ignoreEvents;
    @Nullable
    private Map<View, Integer> importantForAccessibilityMap;
    private int initialY;
    @Nullable
    private ValueAnimator interpolatorAnimator;
    private boolean isShapeExpanded;
    private int lastNestedScrollDy;
    private MaterialShapeDrawable materialShapeDrawable;
    private float maximumVelocity;
    private boolean nestedScrolled;
    @Nullable
    WeakReference<View> nestedScrollingChildRef;
    int parentHeight;
    int parentWidth;
    private int peekHeight;
    private boolean peekHeightAuto;
    private int peekHeightMin;
    private int saveFlags = 0;
    private BottomSheetBehavior$SettleRunnable settleRunnable = null;
    private ShapeAppearanceModel shapeAppearanceModelDefault;
    private boolean shapeThemingEnabled;
    private boolean skipCollapsed;
    int state = 4;
    boolean touchingScrollingChild;
    private boolean updateImportantForAccessibilityOnSiblings = false;
    @Nullable
    private VelocityTracker velocityTracker;
    @Nullable
    ViewDragHelper viewDragHelper;
    @Nullable
    WeakReference<V> viewRef;

    protected static class SavedState extends AbsSavedState {
        public static final Creator<SavedState> CREATOR = new BottomSheetBehavior$SavedState$1();
        boolean fitToContents;
        boolean hideable;
        int peekHeight;
        boolean skipCollapsed;
        final int state;

        public SavedState(@NonNull Parcel parcel) {
            this(parcel, null);
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.state = parcel.readInt();
            this.peekHeight = parcel.readInt();
            boolean z = false;
            this.fitToContents = parcel.readInt() == 1 ? true : null;
            this.hideable = parcel.readInt() == 1 ? true : null;
            if (parcel.readInt() == 1) {
                z = true;
            }
            this.skipCollapsed = z;
        }

        public SavedState(Parcelable parcelable, @NonNull BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.state = bottomSheetBehavior.state;
            this.peekHeight = bottomSheetBehavior.peekHeight;
            this.fitToContents = bottomSheetBehavior.fitToContents;
            this.hideable = bottomSheetBehavior.hideable;
            this.skipCollapsed = bottomSheetBehavior.skipCollapsed;
        }

        @Deprecated
        public SavedState(Parcelable parcelable, int i) {
            super(parcelable);
            this.state = i;
        }

        public void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.state);
            parcel.writeInt(this.peekHeight);
            parcel.writeInt(this.fitToContents);
            parcel.writeInt(this.hideable);
            parcel.writeInt(this.skipCollapsed);
        }
    }

    public void onNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, int i3, int i4, int i5, @NonNull int[] iArr) {
    }

    public BottomSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.BottomSheetBehavior_Layout);
        this.shapeThemingEnabled = obtainStyledAttributes.hasValue(R.styleable.BottomSheetBehavior_Layout_shapeAppearance);
        boolean hasValue = obtainStyledAttributes.hasValue(R.styleable.BottomSheetBehavior_Layout_backgroundTint);
        if (hasValue) {
            createMaterialShapeDrawable(context, attributeSet, hasValue, MaterialResources.getColorStateList(context, obtainStyledAttributes, R.styleable.BottomSheetBehavior_Layout_backgroundTint));
        } else {
            createMaterialShapeDrawable(context, attributeSet, hasValue);
        }
        createShapeValueAnimator();
        if (VERSION.SDK_INT >= 21) {
            this.elevation = obtainStyledAttributes.getDimension(R.styleable.BottomSheetBehavior_Layout_android_elevation, -1.0f);
        }
        attributeSet = obtainStyledAttributes.peekValue(R.styleable.BottomSheetBehavior_Layout_behavior_peekHeight);
        if (attributeSet != null) {
            attributeSet = attributeSet.data;
            if (attributeSet == -1) {
                setPeekHeight(attributeSet);
                setHideable(obtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_hideable, false));
                setGestureInsetBottomIgnored(obtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false));
                setFitToContents(obtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_fitToContents, true));
                setSkipCollapsed(obtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
                setDraggable(obtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_draggable, true));
                setSaveFlags(obtainStyledAttributes.getInt(R.styleable.BottomSheetBehavior_Layout_behavior_saveFlags, 0));
                setHalfExpandedRatio(obtainStyledAttributes.getFloat(R.styleable.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, HIDE_THRESHOLD));
                attributeSet = obtainStyledAttributes.peekValue(R.styleable.BottomSheetBehavior_Layout_behavior_expandedOffset);
                if (attributeSet == null && attributeSet.type == 16) {
                    setExpandedOffset(attributeSet.data);
                } else {
                    setExpandedOffset(obtainStyledAttributes.getDimensionPixelOffset(R.styleable.BottomSheetBehavior_Layout_behavior_expandedOffset, 0));
                }
                obtainStyledAttributes.recycle();
                this.maximumVelocity = (float) ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            }
        }
        setPeekHeight(obtainStyledAttributes.getDimensionPixelSize(R.styleable.BottomSheetBehavior_Layout_behavior_peekHeight, -1));
        setHideable(obtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_hideable, false));
        setGestureInsetBottomIgnored(obtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false));
        setFitToContents(obtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_fitToContents, true));
        setSkipCollapsed(obtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
        setDraggable(obtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_draggable, true));
        setSaveFlags(obtainStyledAttributes.getInt(R.styleable.BottomSheetBehavior_Layout_behavior_saveFlags, 0));
        setHalfExpandedRatio(obtainStyledAttributes.getFloat(R.styleable.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, HIDE_THRESHOLD));
        attributeSet = obtainStyledAttributes.peekValue(R.styleable.BottomSheetBehavior_Layout_behavior_expandedOffset);
        if (attributeSet == null) {
        }
        setExpandedOffset(obtainStyledAttributes.getDimensionPixelOffset(R.styleable.BottomSheetBehavior_Layout_behavior_expandedOffset, 0));
        obtainStyledAttributes.recycle();
        this.maximumVelocity = (float) ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @NonNull
    public Parcelable onSaveInstanceState(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v), this);
    }

    public void onRestoreInstanceState(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, v, savedState.getSuperState());
        restoreOptionalState(savedState);
        coordinatorLayout = savedState.state;
        if (coordinatorLayout != 1) {
            if (coordinatorLayout != 2) {
                this.state = coordinatorLayout;
                return;
            }
        }
        this.state = 4;
    }

    public void onAttachedToLayoutParams(@NonNull LayoutParams layoutParams) {
        super.onAttachedToLayoutParams(layoutParams);
        this.viewRef = null;
        this.viewDragHelper = null;
    }

    public void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.viewRef = null;
        this.viewDragHelper = null;
    }

    public boolean onLayoutChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, int i) {
        if (ViewCompat.getFitsSystemWindows(coordinatorLayout) && !ViewCompat.getFitsSystemWindows(v)) {
            v.setFitsSystemWindows(true);
        }
        if (this.viewRef == null) {
            this.peekHeightMin = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            setSystemGestureInsets(coordinatorLayout);
            this.viewRef = new WeakReference(v);
            if (this.shapeThemingEnabled) {
                Drawable drawable = this.materialShapeDrawable;
                if (drawable != null) {
                    ViewCompat.setBackground(v, drawable);
                }
            }
            MaterialShapeDrawable materialShapeDrawable = this.materialShapeDrawable;
            if (materialShapeDrawable != null) {
                float f = this.elevation;
                if (f == -1.0f) {
                    f = ViewCompat.getElevation(v);
                }
                materialShapeDrawable.setElevation(f);
                this.isShapeExpanded = this.state == 3;
                this.materialShapeDrawable.setInterpolation(this.isShapeExpanded ? 0.0f : 1.0f);
            }
            updateAccessibilityActions();
            if (ViewCompat.getImportantForAccessibility(v) == 0) {
                ViewCompat.setImportantForAccessibility(v, 1);
            }
        }
        if (this.viewDragHelper == null) {
            this.viewDragHelper = ViewDragHelper.create(coordinatorLayout, this.dragCallback);
        }
        int top = v.getTop();
        coordinatorLayout.onLayoutChild(v, i);
        this.parentWidth = coordinatorLayout.getWidth();
        this.parentHeight = coordinatorLayout.getHeight();
        this.fitToContentsOffset = Math.max(0, this.parentHeight - v.getHeight());
        calculateHalfExpandedOffset();
        calculateCollapsedOffset();
        coordinatorLayout = this.state;
        if (coordinatorLayout == 3) {
            ViewCompat.offsetTopAndBottom(v, getExpandedOffset());
        } else if (coordinatorLayout == 6) {
            ViewCompat.offsetTopAndBottom(v, this.halfExpandedOffset);
        } else if (this.hideable == 0 || coordinatorLayout != 5) {
            coordinatorLayout = this.state;
            if (coordinatorLayout == 4) {
                ViewCompat.offsetTopAndBottom(v, this.collapsedOffset);
            } else if (coordinatorLayout == 1 || coordinatorLayout == 2) {
                ViewCompat.offsetTopAndBottom(v, top - v.getTop());
            }
        } else {
            ViewCompat.offsetTopAndBottom(v, this.parentHeight);
        }
        this.nestedScrollingChildRef = new WeakReference(findScrollingChild(v));
        return true;
    }

    public boolean onInterceptTouchEvent(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull MotionEvent motionEvent) {
        boolean z = false;
        if (v.isShown()) {
            if (this.draggable) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    reset();
                }
                if (this.velocityTracker == null) {
                    this.velocityTracker = VelocityTracker.obtain();
                }
                this.velocityTracker.addMovement(motionEvent);
                View view = null;
                if (actionMasked == 0) {
                    int x = (int) motionEvent.getX();
                    this.initialY = (int) motionEvent.getY();
                    if (this.state != 2) {
                        WeakReference weakReference = this.nestedScrollingChildRef;
                        View view2 = weakReference != null ? (View) weakReference.get() : null;
                        if (view2 != null && coordinatorLayout.isPointInChildBounds(view2, x, this.initialY)) {
                            this.activePointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                            this.touchingScrollingChild = true;
                        }
                    }
                    v = (this.activePointerId == -1 && coordinatorLayout.isPointInChildBounds(v, x, this.initialY) == null) ? true : null;
                    this.ignoreEvents = v;
                } else if (actionMasked == 1 || actionMasked == 3) {
                    this.touchingScrollingChild = false;
                    this.activePointerId = -1;
                    if (this.ignoreEvents != null) {
                        this.ignoreEvents = false;
                        return false;
                    }
                }
                if (this.ignoreEvents == null) {
                    v = this.viewDragHelper;
                    if (!(v == null || v.shouldInterceptTouchEvent(motionEvent) == null)) {
                        return true;
                    }
                }
                v = this.nestedScrollingChildRef;
                if (v != null) {
                    view = (View) v.get();
                }
                if (actionMasked == 2 && r3 != null && this.ignoreEvents == null && this.state != 1 && coordinatorLayout.isPointInChildBounds(r3, (int) motionEvent.getX(), (int) motionEvent.getY()) == null && this.viewDragHelper != null && Math.abs(((float) this.initialY) - motionEvent.getY()) > ((float) this.viewDragHelper.getTouchSlop())) {
                    z = true;
                }
                return z;
            }
        }
        this.ignoreEvents = true;
        return false;
    }

    public boolean onTouchEvent(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull MotionEvent motionEvent) {
        if (v.isShown() == null) {
            return null;
        }
        coordinatorLayout = motionEvent.getActionMasked();
        if (this.state == 1 && coordinatorLayout == null) {
            return true;
        }
        ViewDragHelper viewDragHelper = this.viewDragHelper;
        if (viewDragHelper != null) {
            viewDragHelper.processTouchEvent(motionEvent);
        }
        if (coordinatorLayout == null) {
            reset();
        }
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        this.velocityTracker.addMovement(motionEvent);
        if (coordinatorLayout == 2 && this.ignoreEvents == null && Math.abs(((float) this.initialY) - motionEvent.getY()) > ((float) this.viewDragHelper.getTouchSlop())) {
            this.viewDragHelper.captureChildView(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return this.ignoreEvents ^ 1;
    }

    public boolean onStartNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, @NonNull View view2, int i, int i2) {
        this.lastNestedScrollDy = 0;
        this.nestedScrolled = false;
        if ((i & 2) != null) {
            return true;
        }
        return false;
    }

    public void onNestedPreScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, @NonNull int[] iArr, int i3) {
        if (i3 != 1) {
            i = this.nestedScrollingChildRef;
            if (view == (i != 0 ? (View) i.get() : 0)) {
                i = v.getTop();
                i3 = i - i2;
                if (i2 > 0) {
                    if (i3 < getExpandedOffset()) {
                        iArr[1] = i - getExpandedOffset();
                        ViewCompat.offsetTopAndBottom(v, -iArr[1]);
                        setStateInternal(3);
                    } else if (this.draggable != null) {
                        iArr[1] = i2;
                        ViewCompat.offsetTopAndBottom(v, -i2);
                        setStateInternal(1);
                    } else {
                        return;
                    }
                } else if (i2 < 0 && view.canScrollVertically(-1) == null) {
                    view = this.collapsedOffset;
                    if (i3 > view) {
                        if (this.hideable == 0) {
                            iArr[1] = i - view;
                            ViewCompat.offsetTopAndBottom(v, -iArr[1]);
                            setStateInternal(4);
                        }
                    }
                    if (this.draggable != null) {
                        iArr[1] = i2;
                        ViewCompat.offsetTopAndBottom(v, -i2);
                        setStateInternal(1);
                    } else {
                        return;
                    }
                }
                dispatchOnSlide(v.getTop());
                this.lastNestedScrollDy = i2;
                this.nestedScrolled = true;
            }
        }
    }

    public void onStopNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i) {
        int i2 = 3;
        if (v.getTop() == getExpandedOffset()) {
            setStateInternal(3);
            return;
        }
        coordinatorLayout = this.nestedScrollingChildRef;
        if (coordinatorLayout != null && view == coordinatorLayout.get()) {
            if (this.nestedScrolled != null) {
                View top;
                if (this.lastNestedScrollDy > null) {
                    if (this.fitToContents != null) {
                        coordinatorLayout = this.fitToContentsOffset;
                    } else {
                        top = v.getTop();
                        view = this.halfExpandedOffset;
                        if (top > view) {
                            coordinatorLayout = view;
                        } else {
                            coordinatorLayout = this.expandedOffset;
                        }
                    }
                    startSettlingAnimation(v, i2, coordinatorLayout, false);
                    this.nestedScrolled = false;
                } else if (this.hideable == null || shouldHide(v, getYVelocity()) == null) {
                    if (this.lastNestedScrollDy == null) {
                        top = v.getTop();
                        if (!this.fitToContents) {
                            int i3 = this.halfExpandedOffset;
                            if (top < i3) {
                                if (top < Math.abs(top - this.collapsedOffset)) {
                                    coordinatorLayout = this.expandedOffset;
                                    startSettlingAnimation(v, i2, coordinatorLayout, false);
                                    this.nestedScrolled = false;
                                } else {
                                    coordinatorLayout = this.halfExpandedOffset;
                                }
                            } else if (Math.abs(top - i3) < Math.abs(top - this.collapsedOffset)) {
                                coordinatorLayout = this.halfExpandedOffset;
                            } else {
                                coordinatorLayout = this.collapsedOffset;
                            }
                        } else if (Math.abs(top - this.fitToContentsOffset) < Math.abs(top - this.collapsedOffset)) {
                            coordinatorLayout = this.fitToContentsOffset;
                            startSettlingAnimation(v, i2, coordinatorLayout, false);
                            this.nestedScrolled = false;
                        } else {
                            coordinatorLayout = this.collapsedOffset;
                        }
                    } else if (this.fitToContents != null) {
                        coordinatorLayout = this.collapsedOffset;
                    } else {
                        coordinatorLayout = v.getTop();
                        if (Math.abs(coordinatorLayout - this.halfExpandedOffset) < Math.abs(coordinatorLayout - this.collapsedOffset)) {
                            coordinatorLayout = this.halfExpandedOffset;
                        } else {
                            coordinatorLayout = this.collapsedOffset;
                        }
                    }
                    i2 = 4;
                    startSettlingAnimation(v, i2, coordinatorLayout, false);
                    this.nestedScrolled = false;
                } else {
                    coordinatorLayout = this.parentHeight;
                    i2 = 5;
                    startSettlingAnimation(v, i2, coordinatorLayout, false);
                    this.nestedScrolled = false;
                }
                i2 = 6;
                startSettlingAnimation(v, i2, coordinatorLayout, false);
                this.nestedScrolled = false;
            }
        }
    }

    public boolean onNestedPreFling(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, float f, float f2) {
        WeakReference weakReference = this.nestedScrollingChildRef;
        if (weakReference == null || view != weakReference.get()) {
            return false;
        }
        if (this.state == 3 && super.onNestedPreFling(coordinatorLayout, v, view, f, f2) == null) {
            return false;
        }
        return true;
    }

    public boolean isFitToContents() {
        return this.fitToContents;
    }

    public void setFitToContents(boolean z) {
        if (this.fitToContents != z) {
            this.fitToContents = z;
            if (this.viewRef) {
                calculateCollapsedOffset();
            }
            z = (this.fitToContents && this.state) ? true : this.state;
            setStateInternal(z);
            updateAccessibilityActions();
        }
    }

    public void setPeekHeight(int i) {
        setPeekHeight(i, false);
    }

    public final void setPeekHeight(int i, boolean z) {
        boolean z2 = true;
        if (i != -1) {
            if (!this.peekHeightAuto) {
                if (this.peekHeight != i) {
                }
            }
            this.peekHeightAuto = false;
            this.peekHeight = Math.max(0, i);
            if (!z2) {
            }
        } else if (this.peekHeightAuto == 0) {
            this.peekHeightAuto = true;
            if (!z2 && this.viewRef != 0) {
                calculateCollapsedOffset();
                if (this.state == 4) {
                    View view = (View) this.viewRef.get();
                    if (view == null) {
                        return;
                    }
                    if (z) {
                        settleToStatePendingLayout(this.state);
                        return;
                    } else {
                        view.requestLayout();
                        return;
                    }
                }
                return;
            }
        }
        z2 = false;
        if (!z2) {
        }
    }

    public int getPeekHeight() {
        return this.peekHeightAuto ? -1 : this.peekHeight;
    }

    public void setHalfExpandedRatio(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        if (f <= 0.0f || f >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.halfExpandedRatio = f;
        if (this.viewRef != null) {
            calculateHalfExpandedOffset();
        }
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getHalfExpandedRatio() {
        return this.halfExpandedRatio;
    }

    public void setExpandedOffset(int i) {
        if (i >= 0) {
            this.expandedOffset = i;
            return;
        }
        throw new IllegalArgumentException("offset must be greater than or equal to 0");
    }

    public int getExpandedOffset() {
        return this.fitToContents ? this.fitToContentsOffset : this.expandedOffset;
    }

    public void setHideable(boolean z) {
        if (this.hideable != z) {
            this.hideable = z;
            if (!z && this.state) {
                setState(true);
            }
            updateAccessibilityActions();
        }
    }

    public boolean isHideable() {
        return this.hideable;
    }

    public void setSkipCollapsed(boolean z) {
        this.skipCollapsed = z;
    }

    public boolean getSkipCollapsed() {
        return this.skipCollapsed;
    }

    public void setDraggable(boolean z) {
        this.draggable = z;
    }

    public boolean isDraggable() {
        return this.draggable;
    }

    public void setSaveFlags(int i) {
        this.saveFlags = i;
    }

    public int getSaveFlags() {
        return this.saveFlags;
    }

    @Deprecated
    public void setBottomSheetCallback(BottomSheetBehavior$BottomSheetCallback bottomSheetBehavior$BottomSheetCallback) {
        Log.w(TAG, "BottomSheetBehavior now supports multiple callbacks. `setBottomSheetCallback()` removes all existing callbacks, including ones set internally by library authors, which may result in unintended behavior. This may change in the future. Please use `addBottomSheetCallback()` and `removeBottomSheetCallback()` instead to set your own callbacks.");
        this.callbacks.clear();
        if (bottomSheetBehavior$BottomSheetCallback != null) {
            this.callbacks.add(bottomSheetBehavior$BottomSheetCallback);
        }
    }

    public void addBottomSheetCallback(@NonNull BottomSheetBehavior$BottomSheetCallback bottomSheetBehavior$BottomSheetCallback) {
        if (!this.callbacks.contains(bottomSheetBehavior$BottomSheetCallback)) {
            this.callbacks.add(bottomSheetBehavior$BottomSheetCallback);
        }
    }

    public void removeBottomSheetCallback(@NonNull BottomSheetBehavior$BottomSheetCallback bottomSheetBehavior$BottomSheetCallback) {
        this.callbacks.remove(bottomSheetBehavior$BottomSheetCallback);
    }

    public void setState(int i) {
        if (i != this.state) {
            if (this.viewRef == null) {
                if (i == 4 || i == 3 || i == 6 || (this.hideable && i == 5)) {
                    this.state = i;
                }
                return;
            }
            settleToStatePendingLayout(i);
        }
    }

    public void setGestureInsetBottomIgnored(boolean z) {
        this.gestureInsetBottomIgnored = z;
    }

    public boolean isGestureInsetBottomIgnored() {
        return this.gestureInsetBottomIgnored;
    }

    private void settleToStatePendingLayout(int i) {
        View view = (View) this.viewRef.get();
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent != null && parent.isLayoutRequested() && ViewCompat.isAttachedToWindow(view)) {
                view.post(new BottomSheetBehavior$1(this, view, i));
            } else {
                settleToState(view, i);
            }
        }
    }

    public int getState() {
        return this.state;
    }

    void setStateInternal(int i) {
        if (this.state != i) {
            this.state = i;
            WeakReference weakReference = this.viewRef;
            if (weakReference != null) {
                View view = (View) weakReference.get();
                if (view != null) {
                    int i2 = 0;
                    if (i == 3) {
                        updateImportantForAccessibility(true);
                    } else if (i == 6 || i == 5 || i == 4) {
                        updateImportantForAccessibility(false);
                    }
                    updateDrawableForTargetState(i);
                    while (i2 < this.callbacks.size()) {
                        ((BottomSheetBehavior$BottomSheetCallback) this.callbacks.get(i2)).onStateChanged(view, i);
                        i2++;
                    }
                    updateAccessibilityActions();
                }
            }
        }
    }

    private void updateDrawableForTargetState(int i) {
        if (i != 2) {
            boolean z = i == 3;
            if (this.isShapeExpanded != z) {
                this.isShapeExpanded = z;
                if (this.materialShapeDrawable != null) {
                    ValueAnimator valueAnimator = this.interpolatorAnimator;
                    if (valueAnimator != null) {
                        if (valueAnimator.isRunning()) {
                            this.interpolatorAnimator.reverse();
                        } else {
                            float f = 1.0f - (z ? 0 : 1065353216);
                            this.interpolatorAnimator.setFloatValues(new float[]{f, z ? 0 : 1065353216});
                            this.interpolatorAnimator.start();
                        }
                    }
                }
            }
        }
    }

    private int calculatePeekHeight() {
        if (this.peekHeightAuto) {
            return Math.max(this.peekHeightMin, this.parentHeight - ((this.parentWidth * 9) / 16));
        }
        return this.peekHeight;
    }

    private void calculateCollapsedOffset() {
        int calculatePeekHeight = calculatePeekHeight();
        if (this.fitToContents) {
            this.collapsedOffset = Math.max(this.parentHeight - calculatePeekHeight, this.fitToContentsOffset);
        } else {
            this.collapsedOffset = this.parentHeight - calculatePeekHeight;
        }
    }

    private void calculateHalfExpandedOffset() {
        this.halfExpandedOffset = (int) (((float) this.parentHeight) * (1.0f - this.halfExpandedRatio));
    }

    private void reset() {
        this.activePointerId = -1;
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.velocityTracker = null;
        }
    }

    private void restoreOptionalState(@NonNull SavedState savedState) {
        int i = this.saveFlags;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.peekHeight = savedState.peekHeight;
            }
            i = this.saveFlags;
            if (i == -1 || (i & 2) == 2) {
                this.fitToContents = savedState.fitToContents;
            }
            i = this.saveFlags;
            if (i == -1 || (i & 4) == 4) {
                this.hideable = savedState.hideable;
            }
            i = this.saveFlags;
            if (i == -1 || (i & 8) == 8) {
                this.skipCollapsed = savedState.skipCollapsed;
            }
        }
    }

    boolean shouldHide(@NonNull View view, float f) {
        boolean z = true;
        if (this.skipCollapsed) {
            return true;
        }
        if (view.getTop() < this.collapsedOffset) {
            return false;
        }
        if (Math.abs((((float) view.getTop()) + (f * 0.1f)) - ((float) this.collapsedOffset)) / ((float) calculatePeekHeight()) <= HIDE_THRESHOLD) {
            z = false;
        }
        return z;
    }

    @VisibleForTesting
    @Nullable
    View findScrollingChild(View view) {
        if (ViewCompat.isNestedScrollingEnabled(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View findScrollingChild = findScrollingChild(viewGroup.getChildAt(i));
                if (findScrollingChild != null) {
                    return findScrollingChild;
                }
            }
        }
        return null;
    }

    private void createMaterialShapeDrawable(@NonNull Context context, AttributeSet attributeSet, boolean z) {
        createMaterialShapeDrawable(context, attributeSet, z, null);
    }

    private void createMaterialShapeDrawable(@NonNull Context context, AttributeSet attributeSet, boolean z, @Nullable ColorStateList colorStateList) {
        if (this.shapeThemingEnabled) {
            this.shapeAppearanceModelDefault = ShapeAppearanceModel.builder(context, attributeSet, R.attr.bottomSheetStyle, DEF_STYLE_RES).build();
            this.materialShapeDrawable = new MaterialShapeDrawable(this.shapeAppearanceModelDefault);
            this.materialShapeDrawable.initializeElevationOverlay(context);
            if (!z || colorStateList == null) {
                attributeSet = new TypedValue();
                context.getTheme().resolveAttribute(true, attributeSet, true);
                this.materialShapeDrawable.setTint(attributeSet.data);
                return;
            }
            this.materialShapeDrawable.setFillColor(colorStateList);
        }
    }

    private void createShapeValueAnimator() {
        this.interpolatorAnimator = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.interpolatorAnimator.setDuration(500);
        this.interpolatorAnimator.addUpdateListener(new BottomSheetBehavior$2(this));
    }

    private void setSystemGestureInsets(@NonNull CoordinatorLayout coordinatorLayout) {
        if (VERSION.SDK_INT >= 29 && !isGestureInsetBottomIgnored()) {
            coordinatorLayout = coordinatorLayout.getRootWindowInsets();
            if (coordinatorLayout != null) {
                this.peekHeight += coordinatorLayout.getSystemGestureInsets().bottom;
            }
        }
    }

    private float getYVelocity() {
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.maximumVelocity);
        return this.velocityTracker.getYVelocity(this.activePointerId);
    }

    void settleToState(@NonNull View view, int i) {
        int i2;
        if (i == 4) {
            i2 = this.collapsedOffset;
        } else if (i == 6) {
            int i3 = this.halfExpandedOffset;
            if (this.fitToContents) {
                int i4 = this.fitToContentsOffset;
                if (i3 <= i4) {
                    i2 = i4;
                    i = 3;
                }
            }
            i2 = i3;
        } else if (i == 3) {
            i2 = getExpandedOffset();
        } else if (this.hideable && i == 5) {
            i2 = this.parentHeight;
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Illegal state argument: ");
            stringBuilder.append(i);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        startSettlingAnimation(view, i, i2, false);
    }

    void startSettlingAnimation(View view, int i, int i2, boolean z) {
        if (z) {
            i2 = this.viewDragHelper.settleCapturedViewAt(view.getLeft(), i2);
        } else {
            i2 = this.viewDragHelper.smoothSlideViewTo(view, view.getLeft(), i2);
        }
        if (i2 != 0) {
            setStateInternal(2);
            updateDrawableForTargetState(i);
            if (this.settleRunnable == 0) {
                this.settleRunnable = new BottomSheetBehavior$SettleRunnable(this, view, i);
            }
            if (BottomSheetBehavior$SettleRunnable.access$100(this.settleRunnable) == 0) {
                i2 = this.settleRunnable;
                i2.targetState = i;
                ViewCompat.postOnAnimation(view, i2);
                BottomSheetBehavior$SettleRunnable.access$102(this.settleRunnable, 1);
                return;
            }
            this.settleRunnable.targetState = i;
            return;
        }
        setStateInternal(i);
    }

    void dispatchOnSlide(int i) {
        View view = (View) this.viewRef.get();
        if (view != null && !this.callbacks.isEmpty()) {
            float expandedOffset;
            int i2 = this.collapsedOffset;
            if (i <= i2) {
                if (i2 != getExpandedOffset()) {
                    i2 = this.collapsedOffset;
                    i = (float) (i2 - i);
                    expandedOffset = (float) (i2 - getExpandedOffset());
                    i /= expandedOffset;
                    for (i2 = 0; i2 < this.callbacks.size(); i2++) {
                        ((BottomSheetBehavior$BottomSheetCallback) this.callbacks.get(i2)).onSlide(view, i);
                    }
                }
            }
            i2 = this.collapsedOffset;
            i = (float) (i2 - i);
            expandedOffset = (float) (this.parentHeight - i2);
            i /= expandedOffset;
            for (i2 = 0; i2 < this.callbacks.size(); i2++) {
                ((BottomSheetBehavior$BottomSheetCallback) this.callbacks.get(i2)).onSlide(view, i);
            }
        }
    }

    @VisibleForTesting
    int getPeekHeightMin() {
        return this.peekHeightMin;
    }

    @VisibleForTesting
    @RestrictTo({Scope.LIBRARY_GROUP})
    public void disableShapeAnimations() {
        this.interpolatorAnimator = null;
    }

    @NonNull
    public static <V extends View> BottomSheetBehavior<V> from(@NonNull V v) {
        v = v.getLayoutParams();
        if (v instanceof LayoutParams) {
            v = ((LayoutParams) v).getBehavior();
            if (v instanceof BottomSheetBehavior) {
                return (BottomSheetBehavior) v;
            }
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    public void setUpdateImportantForAccessibilityOnSiblings(boolean z) {
        this.updateImportantForAccessibilityOnSiblings = z;
    }

    private void updateImportantForAccessibility(boolean z) {
        WeakReference weakReference = this.viewRef;
        if (weakReference != null) {
            ViewParent parent = ((View) weakReference.get()).getParent();
            if (parent instanceof CoordinatorLayout) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
                int childCount = coordinatorLayout.getChildCount();
                if (VERSION.SDK_INT >= 16 && z) {
                    if (this.importantForAccessibilityMap == null) {
                        this.importantForAccessibilityMap = new HashMap(childCount);
                    } else {
                        return;
                    }
                }
                for (int i = 0; i < childCount; i++) {
                    View childAt = coordinatorLayout.getChildAt(i);
                    if (childAt != this.viewRef.get()) {
                        if (z) {
                            if (VERSION.SDK_INT >= 16) {
                                this.importantForAccessibilityMap.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                            }
                            if (this.updateImportantForAccessibilityOnSiblings) {
                                ViewCompat.setImportantForAccessibility(childAt, 4);
                            }
                        } else if (this.updateImportantForAccessibilityOnSiblings) {
                            Map map = this.importantForAccessibilityMap;
                            if (map != null && map.containsKey(childAt)) {
                                ViewCompat.setImportantForAccessibility(childAt, ((Integer) this.importantForAccessibilityMap.get(childAt)).intValue());
                            }
                        }
                    }
                }
                if (!z) {
                    this.importantForAccessibilityMap = false;
                }
            }
        }
    }

    private void updateAccessibilityActions() {
        WeakReference weakReference = this.viewRef;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (view != null) {
                ViewCompat.removeAccessibilityAction(view, 524288);
                ViewCompat.removeAccessibilityAction(view, 262144);
                ViewCompat.removeAccessibilityAction(view, 1048576);
                if (this.hideable && this.state != 5) {
                    addAccessibilityActionForState(view, AccessibilityActionCompat.ACTION_DISMISS, 5);
                }
                int i = this.state;
                int i2 = 6;
                if (i == 3) {
                    if (this.fitToContents) {
                        i2 = 4;
                    }
                    addAccessibilityActionForState(view, AccessibilityActionCompat.ACTION_COLLAPSE, i2);
                } else if (i == 4) {
                    if (this.fitToContents) {
                        i2 = 3;
                    }
                    addAccessibilityActionForState(view, AccessibilityActionCompat.ACTION_EXPAND, i2);
                } else if (i == 6) {
                    addAccessibilityActionForState(view, AccessibilityActionCompat.ACTION_COLLAPSE, 4);
                    addAccessibilityActionForState(view, AccessibilityActionCompat.ACTION_EXPAND, 3);
                }
            }
        }
    }

    private void addAccessibilityActionForState(V v, AccessibilityActionCompat accessibilityActionCompat, final int i) {
        ViewCompat.replaceAccessibilityAction(v, accessibilityActionCompat, 0, new AccessibilityViewCommand() {
            public boolean perform(@NonNull View view, @Nullable CommandArguments commandArguments) {
                BottomSheetBehavior.this.setState(i);
                return true;
            }
        });
    }
}
