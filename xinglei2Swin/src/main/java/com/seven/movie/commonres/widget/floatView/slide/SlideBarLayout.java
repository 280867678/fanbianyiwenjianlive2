package com.seven.movie.commonres.widget.floatView.slide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.core.app.NotificationCompat;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonres.widget.floatView.WidgetExtensionsKt;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0019\u0018\u00002\u00020\u00012\u00020\u0002:\u0001KB%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ \u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u000fH\u0016J\u0018\u0010'\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$H\u0016J4\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010\u00152\b\u0010+\u001a\u0004\u0018\u00010\u00152\u0006\u0010,\u001a\u00020\bH\u0016J:\u0010-\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020\b2\u0006\u00101\u001a\u00020\b2\b\u0010+\u001a\u0004\u0018\u00010\u00152\u0006\u0010,\u001a\u00020\bH\u0016J\b\u00102\u001a\u000203H\u0002J \u00104\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\b2\u0006\u00106\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0002J\u0010\u00107\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\bH\u0016J\u0018\u00108\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020\u001aH\u0002J\b\u0010;\u001a\u000203H\u0002J\b\u0010<\u001a\u000203H\u0002J\b\u0010=\u001a\u000203H\u0002J\u0010\u0010>\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020\u001aH\u0016J\b\u0010@\u001a\u000203H\u0002J\u0010\u0010A\u001a\u0002032\u0006\u0010B\u001a\u00020\u001aH\u0002J\u0010\u0010C\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u001aH\u0017J\b\u0010D\u001a\u000203H\u0002J\u0010\u0010E\u001a\u0002032\u0006\u0010*\u001a\u00020\bH\u0002J\u0014\u0010F\u001a\u0002032\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u0018\u0010H\u001a\u00020\u000f2\u0006\u0010I\u001a\u00020\b2\u0006\u0010,\u001a\u00020\bH\u0016J\u0010\u0010J\u001a\u0002032\u0006\u0010,\u001a\u00020\bH\u0016R\u000e\u0010\n\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u000e¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lcom/seven/movie/commonres/widget/floatView/slide/SlideBarLayout;", "Landroid/widget/FrameLayout;", "Landroidx/core/view/NestedScrollingChild2;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "activePointerId", "flingRunnable", "Ljava/lang/Runnable;", "interceptFunc", "Lkotlin/Function0;", "", "isDragging", "lastY", "nestedHelper", "Landroidx/core/view/NestedScrollingChildHelper;", "nestedOffsets", "", "scrollOffsets", "scroller", "Landroid/widget/OverScroller;", "touchDownEv", "Landroid/view/MotionEvent;", "touchSlop", "getTouchSlop", "()I", "touchSlop$delegate", "Lkotlin/Lazy;", "velocityTracker", "Landroid/view/VelocityTracker;", "dispatchNestedFling", "velocityX", "", "velocityY", "consumed", "dispatchNestedPreFling", "dispatchNestedPreScroll", "dx", "dy", "offsetInWindow", "type", "dispatchNestedScroll", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "ensureVelocityTracker", "", "fling", "minOffset", "maxOffset", "hasNestedScrollingParent", "isClick", "down", "up", "onDragDetected", "onDragFinish", "onFlingFinished", "onInterceptTouchEvent", "ev", "onTouchCancel", "onTouchDown", "event", "onTouchEvent", "recycleVelocityTracker", "scrollByFling", "setInterceptFunc", "func", "startNestedScroll", "axes", "stopNestedScroll", "FlingRunnable", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SlideBarLayout extends FrameLayout implements NestedScrollingChild2 {
    private HashMap _$_findViewCache;
    private int activePointerId;
    private Runnable flingRunnable;
    private Function0<Boolean> interceptFunc;
    private boolean isDragging;
    private int lastY;
    private final NestedScrollingChildHelper nestedHelper;
    private final int[] nestedOffsets;
    private final int[] scrollOffsets;
    private OverScroller scroller;
    private MotionEvent touchDownEv;
    private final Lazy touchSlop$delegate;
    private VelocityTracker velocityTracker;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/seven/movie/commonres/widget/floatView/slide/SlideBarLayout$FlingRunnable;", "Ljava/lang/Runnable;", "layout", "Lcom/seven/movie/commonres/widget/floatView/slide/SlideBarLayout;", "scroller", "Landroid/widget/OverScroller;", "(Lcom/seven/movie/commonres/widget/floatView/slide/SlideBarLayout;Landroid/widget/OverScroller;)V", "lastY", "", "run", "", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public static final class FlingRunnable implements Runnable {
        private int lastY = this.scroller.getStartY();
        private final SlideBarLayout layout;
        private final OverScroller scroller;

        public FlingRunnable(@NotNull SlideBarLayout slideBarLayout, @NotNull OverScroller overScroller) {
            Intrinsics.checkNotNullParameter(slideBarLayout, TtmlNode.TAG_LAYOUT);
            Intrinsics.checkNotNullParameter(overScroller, "scroller");
            this.layout = slideBarLayout;
            this.scroller = overScroller;
        }

        public void run() {
            if (this.scroller.computeScrollOffset()) {
                int currY = this.scroller.getCurrY();
                int i = this.lastY - currY;
                this.lastY = currY;
                this.layout.scrollByFling(i);
                ViewCompat.postOnAnimation(this.layout, this);
                return;
            }
            this.layout.onFlingFinished();
        }
    }

    @JvmOverloads
    public SlideBarLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public SlideBarLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    private final int getTouchSlop() {
        return ((Number) this.touchSlop$delegate.getValue()).intValue();
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public /* synthetic */ SlideBarLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != null) {
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        this(context, attributeSet, i);
    }

    @JvmOverloads
    public SlideBarLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, i);
        this.nestedHelper = new NestedScrollingChildHelper(this);
        SlideChildTypeKt.configSlideChildTypeBar(this);
        this.nestedHelper.setNestedScrollingEnabled(1);
        this.activePointerId = -1;
        this.nestedOffsets = new int[2];
        this.scrollOffsets = new int[2];
        this.touchSlop$delegate = LazyKt.lazy(new SlideBarLayout$touchSlop$2(context));
    }

    public boolean startNestedScroll(int i, int i2) {
        return this.nestedHelper.startNestedScroll(i, i2);
    }

    public void stopNestedScroll(int i) {
        this.nestedHelper.stopNestedScroll(i);
    }

    public boolean hasNestedScrollingParent(int i) {
        return this.nestedHelper.hasNestedScrollingParent(i);
    }

    public boolean dispatchNestedPreScroll(int i, int i2, @Nullable int[] iArr, @Nullable int[] iArr2, int i3) {
        return this.nestedHelper.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
    }

    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5) {
        return this.nestedHelper.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }

    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.nestedHelper.dispatchNestedFling(f, f2, z);
    }

    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.nestedHelper.dispatchNestedPreFling(f, f2);
    }

    public final void setInterceptFunc(@NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "func");
        this.interceptFunc = function0;
    }

    public boolean onInterceptTouchEvent(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "ev");
        Function0 function0 = this.interceptFunc;
        if (function0 != null && ((Boolean) function0.invoke()).booleanValue()) {
            return true;
        }
        if (motionEvent.getAction() == 2 && this.isDragging) {
            return true;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    actionMasked = this.activePointerId;
                    if (actionMasked != -1) {
                        actionMasked = motionEvent.findPointerIndex(actionMasked);
                        if (actionMasked != -1) {
                            actionMasked = (int) motionEvent.getY(actionMasked);
                            if (Math.abs(actionMasked - this.lastY) > getTouchSlop()) {
                                onDragDetected();
                                this.lastY = actionMasked;
                            }
                        }
                    }
                } else if (actionMasked != 3) {
                }
            }
            onTouchCancel();
        } else {
            ArraysKt.fill$default(this.nestedOffsets, 0, 0, 0, 6, null);
            onTouchDown(motionEvent);
        }
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return this.isDragging;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        SlideBarLayout slideBarLayout = this;
        MotionEvent motionEvent2 = motionEvent;
        Intrinsics.checkNotNullParameter(motionEvent2, NotificationCompat.CATEGORY_EVENT);
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
        if (motionEvent.getActionMasked() == 0) {
            ArraysKt.fill$default(slideBarLayout.nestedOffsets, 0, 0, 0, 6, null);
        }
        int[] iArr = slideBarLayout.nestedOffsets;
        obtain.offsetLocation((float) iArr[0], (float) iArr[1]);
        iArr = slideBarLayout.nestedOffsets;
        obtain2.offsetLocation((float) iArr[0], (float) iArr[1]);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            onTouchDown(motionEvent);
        } else if (actionMasked == 1) {
            motionEvent2 = slideBarLayout.touchDownEv;
            if (motionEvent2 != null) {
                Intrinsics.checkNotNullExpressionValue(obtain2, "clickCheckEv");
                if (isClick(motionEvent2, obtain2)) {
                    performClick();
                    onTouchCancel();
                }
            }
            velocityTracker = slideBarLayout.velocityTracker;
            if (velocityTracker != null) {
                velocityTracker.addMovement(obtain);
                velocityTracker.computeCurrentVelocity(1000);
                float yVelocity = velocityTracker.getYVelocity(slideBarLayout.activePointerId);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                r1 = WidgetExtensionsKt.dip(context, 1000);
                fling(-r1, r1, yVelocity);
            }
            onTouchCancel();
        } else if (actionMasked == 2) {
            r1 = motionEvent2.findPointerIndex(slideBarLayout.activePointerId);
            if (r1 == -1) {
                return false;
            }
            int y = (int) motionEvent2.getY(r1);
            int i = slideBarLayout.lastY - y;
            if (!slideBarLayout.isDragging && Math.abs(i) > getTouchSlop()) {
                onDragDetected();
                i = i > 0 ? i - getTouchSlop() : i + getTouchSlop();
            }
            int i2 = i;
            if (slideBarLayout.isDragging) {
                ArraysKt.fill$default(slideBarLayout.scrollOffsets, 0, 0, 0, 6, null);
                dispatchNestedScroll(0, 0, 0, i2, slideBarLayout.scrollOffsets, 0);
                int[] iArr2 = slideBarLayout.nestedOffsets;
                r1 = iArr2[0];
                iArr = slideBarLayout.scrollOffsets;
                iArr2[0] = r1 + iArr[0];
                iArr2[1] = iArr2[1] + iArr[1];
                obtain.offsetLocation((float) iArr[0], (float) iArr[1]);
                slideBarLayout.lastY = y - slideBarLayout.scrollOffsets[1];
            }
        } else if (actionMasked == 3) {
            onTouchCancel();
        }
        velocityTracker = slideBarLayout.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    private final void onTouchDown(MotionEvent motionEvent) {
        onDragFinish();
        this.lastY = (int) motionEvent.getY();
        this.activePointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        ensureVelocityTracker();
        this.touchDownEv = motionEvent;
    }

    private final boolean isClick(MotionEvent motionEvent, MotionEvent motionEvent2) {
        double d = (double) 2;
        return (((float) Math.pow((double) Math.abs(motionEvent.getX() - motionEvent2.getX()), d)) + ((float) Math.pow((double) Math.abs(motionEvent.getY() - motionEvent2.getY()), d)) >= ((float) Math.pow((double) ((float) getTouchSlop()), d)) || motionEvent2.getEventTime() - motionEvent.getEventTime() >= ((long) 200)) ? null : true;
    }

    private final void onDragFinish() {
        if (this.isDragging) {
            this.isDragging = false;
            stopNestedScroll(0);
        }
    }

    private final void onTouchCancel() {
        onDragFinish();
        this.activePointerId = -1;
        recycleVelocityTracker();
        this.touchDownEv = null;
    }

    private final void ensureVelocityTracker() {
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
    }

    private final void recycleVelocityTracker() {
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.velocityTracker = null;
        }
    }

    private final void onDragDetected() {
        if (!this.isDragging) {
            this.isDragging = true;
            startNestedScroll(2, 0);
        }
    }

    private final boolean fling(int i, int i2, float f) {
        Runnable runnable = this.flingRunnable;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.flingRunnable = null;
        }
        OverScroller overScroller = this.scroller;
        if (overScroller == null) {
            overScroller = new OverScroller(getContext());
        }
        overScroller.fling(0, 0, 0, MathKt.roundToInt(f), 0, 0, i, i2);
        if (overScroller.computeScrollOffset() != 0) {
            startNestedScroll(2, 1);
            if (dispatchNestedPreFling(0, -f) != 0) {
                onFlingFinished();
                return true;
            }
            this.flingRunnable = new FlingRunnable(this, overScroller);
            ViewCompat.postOnAnimation(this, this.flingRunnable);
            return true;
        }
        onFlingFinished();
        return false;
    }

    private final void scrollByFling(int i) {
        dispatchNestedScroll(0, 0, 0, i, null, 1);
    }

    private final void onFlingFinished() {
        stopNestedScroll(1);
    }
}
