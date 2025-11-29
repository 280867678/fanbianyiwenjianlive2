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
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0019\u0018\u00002\u00020\u00012\u00020\u0002:\u0001KB%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ \u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u000fH\u0016J\u0018\u0010'\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$H\u0016J4\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010\u00152\b\u0010+\u001a\u0004\u0018\u00010\u00152\u0006\u0010,\u001a\u00020\bH\u0016J:\u0010-\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020\b2\u0006\u00101\u001a\u00020\b2\b\u0010+\u001a\u0004\u0018\u00010\u00152\u0006\u0010,\u001a\u00020\bH\u0016J\b\u00102\u001a\u000203H\u0002J \u00104\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\b2\u0006\u00106\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0002J\u0010\u00107\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\bH\u0016J\u0018\u00108\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020\u001aH\u0002J\b\u0010;\u001a\u000203H\u0002J\b\u0010<\u001a\u000203H\u0002J\b\u0010=\u001a\u000203H\u0002J\u0010\u0010>\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020\u001aH\u0016J\b\u0010@\u001a\u000203H\u0002J\u0010\u0010A\u001a\u0002032\u0006\u0010B\u001a\u00020\u001aH\u0002J\u0010\u0010C\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u001aH\u0017J\b\u0010D\u001a\u000203H\u0002J\u0010\u0010E\u001a\u0002032\u0006\u0010*\u001a\u00020\bH\u0002J\u0014\u0010F\u001a\u0002032\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u0018\u0010H\u001a\u00020\u000f2\u0006\u0010I\u001a\u00020\b2\u0006\u0010,\u001a\u00020\bH\u0016J\u0010\u0010J\u001a\u0002032\u0006\u0010,\u001a\u00020\bH\u0016R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lcom/seven/movie/commonres/widget/floatView/slide/SlideBarLayout;", "Landroid/widget/FrameLayout;", "Landroidx/core/view/NestedScrollingChild2;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "activePointerId", "flingRunnable", "Ljava/lang/Runnable;", "interceptFunc", "Lkotlin/Function0;", "", "isDragging", "lastY", "nestedHelper", "Landroidx/core/view/NestedScrollingChildHelper;", "nestedOffsets", "", "scrollOffsets", "scroller", "Landroid/widget/OverScroller;", "touchDownEv", "Landroid/view/MotionEvent;", "touchSlop", "getTouchSlop", "()I", "touchSlop$delegate", "Lkotlin/Lazy;", "velocityTracker", "Landroid/view/VelocityTracker;", "dispatchNestedFling", "velocityX", "", "velocityY", "consumed", "dispatchNestedPreFling", "dispatchNestedPreScroll", "dx", "dy", "offsetInWindow", "type", "dispatchNestedScroll", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "ensureVelocityTracker", "", "fling", "minOffset", "maxOffset", "hasNestedScrollingParent", "isClick", "down", "up", "onDragDetected", "onDragFinish", "onFlingFinished", "onInterceptTouchEvent", "ev", "onTouchCancel", "onTouchDown", NotificationCompat.CATEGORY_EVENT, "onTouchEvent", "recycleVelocityTracker", "scrollByFling", "setInterceptFunc", "func", "startNestedScroll", "axes", "stopNestedScroll", "FlingRunnable", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes10.dex */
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public /* synthetic */ SlideBarLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SlideBarLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(context, "context");
        this.nestedHelper = new NestedScrollingChildHelper(this);
        SlideChildTypeKt.configSlideChildTypeBar(this);
        this.nestedHelper.setNestedScrollingEnabled(true);
        this.activePointerId = -1;
        this.nestedOffsets = new int[2];
        this.scrollOffsets = new int[2];
        lazy = LazyKt__LazyJVMKt.lazy(new SlideBarLayout$touchSlop$2(context));
        this.touchSlop$delegate = lazy;
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean startNestedScroll(int i, int i2) {
        return this.nestedHelper.startNestedScroll(i, i2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public void stopNestedScroll(int i) {
        this.nestedHelper.stopNestedScroll(i);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean hasNestedScrollingParent(int i) {
        return this.nestedHelper.hasNestedScrollingParent(i);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedPreScroll(int i, int i2, @Nullable int[] iArr, @Nullable int[] iArr2, int i3) {
        return this.nestedHelper.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5) {
        return this.nestedHelper.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.nestedHelper.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.nestedHelper.dispatchNestedPreFling(f, f2);
    }

    public final void setInterceptFunc(@NotNull Function0<Boolean> func) {
        Intrinsics.checkNotNullParameter(func, "func");
        this.interceptFunc = func;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
        if (r0 != 3) goto L_0x0066;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(@org.jetbrains.annotations.NotNull android.view.MotionEvent r10) {
        /*
            r9 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r9.interceptFunc
            r1 = 1
            if (r0 == 0) goto L_0x0017
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r1) goto L_0x0017
            return r1
        L_0x0017:
            int r0 = r10.getAction()
            r2 = 2
            if (r0 != r2) goto L_0x0023
            boolean r0 = r9.isDragging
            if (r0 == 0) goto L_0x0023
            return r1
        L_0x0023:
            int r0 = r10.getActionMasked()
            if (r0 == 0) goto L_0x0059
            if (r0 == r1) goto L_0x0055
            if (r0 == r2) goto L_0x0031
            r1 = 3
            if (r0 == r1) goto L_0x0055
            goto L_0x0066
        L_0x0031:
            int r0 = r9.activePointerId
            r1 = -1
            if (r0 == r1) goto L_0x0066
            int r0 = r10.findPointerIndex(r0)
            if (r0 == r1) goto L_0x0066
            float r0 = r10.getY(r0)
            int r0 = (int) r0
            int r1 = r9.lastY
            int r1 = r0 - r1
            int r1 = java.lang.Math.abs(r1)
            int r2 = r9.getTouchSlop()
            if (r1 <= r2) goto L_0x0066
            r9.onDragDetected()
            r9.lastY = r0
            goto L_0x0066
        L_0x0055:
            r9.onTouchCancel()
            goto L_0x0066
        L_0x0059:
            int[] r3 = r9.nestedOffsets
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 6
            r8 = 0
            kotlin.collections.ArraysKt.fill$default(r3, r4, r5, r6, r7, r8)
            r9.onTouchDown(r10)
        L_0x0066:
            android.view.VelocityTracker r0 = r9.velocityTracker
            if (r0 == 0) goto L_0x006d
            r0.addMovement(r10)
        L_0x006d:
            boolean r10 = r9.isDragging
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.widget.floatView.slide.SlideBarLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        MotionEvent obtain = MotionEvent.obtain(event);
        MotionEvent clickCheckEv = MotionEvent.obtain(event);
        if (event.getActionMasked() == 0) {
            ArraysKt___ArraysJvmKt.fill$default(this.nestedOffsets, 0, 0, 0, 6, (Object) null);
        }
        int[] iArr = this.nestedOffsets;
        obtain.offsetLocation(iArr[0], iArr[1]);
        int[] iArr2 = this.nestedOffsets;
        clickCheckEv.offsetLocation(iArr2[0], iArr2[1]);
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            onTouchDown(event);
        } else if (actionMasked == 1) {
            MotionEvent motionEvent = this.touchDownEv;
            if (motionEvent != null) {
                Intrinsics.checkNotNullExpressionValue(clickCheckEv, "clickCheckEv");
                if (isClick(motionEvent, clickCheckEv)) {
                    performClick();
                    onTouchCancel();
                }
            }
            VelocityTracker velocityTracker = this.velocityTracker;
            if (velocityTracker != null) {
                velocityTracker.addMovement(obtain);
                velocityTracker.computeCurrentVelocity(1000);
                float yVelocity = velocityTracker.getYVelocity(this.activePointerId);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                int dip = WidgetExtensionsKt.dip(context, 1000);
                fling(-dip, dip, yVelocity);
            }
            onTouchCancel();
        } else if (actionMasked == 2) {
            int findPointerIndex = event.findPointerIndex(this.activePointerId);
            if (findPointerIndex == -1) {
                return false;
            }
            int y = (int) event.getY(findPointerIndex);
            int i = this.lastY - y;
            if (!this.isDragging && Math.abs(i) > getTouchSlop()) {
                onDragDetected();
                i = i > 0 ? i - getTouchSlop() : i + getTouchSlop();
            }
            if (this.isDragging) {
                ArraysKt___ArraysJvmKt.fill$default(this.scrollOffsets, 0, 0, 0, 6, (Object) null);
                dispatchNestedScroll(0, 0, 0, i, this.scrollOffsets, 0);
                int[] iArr3 = this.nestedOffsets;
                int i2 = iArr3[0];
                int[] iArr4 = this.scrollOffsets;
                iArr3[0] = i2 + iArr4[0];
                iArr3[1] = iArr3[1] + iArr4[1];
                obtain.offsetLocation(iArr4[0], iArr4[1]);
                this.lastY = y - this.scrollOffsets[1];
            }
        } else if (actionMasked == 3) {
            onTouchCancel();
        }
        VelocityTracker velocityTracker2 = this.velocityTracker;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(obtain);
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
        double d = 2;
        return ((float) Math.pow((double) Math.abs(motionEvent.getX() - motionEvent2.getX()), d)) + ((float) Math.pow((double) Math.abs(motionEvent.getY() - motionEvent2.getY()), d)) < ((float) Math.pow((double) ((float) getTouchSlop()), d)) && motionEvent2.getEventTime() - motionEvent.getEventTime() < ((long) 200);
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
        int roundToInt;
        Runnable runnable = this.flingRunnable;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.flingRunnable = null;
        }
        OverScroller overScroller = this.scroller;
        if (overScroller == null) {
            overScroller = new OverScroller(getContext());
        }
        roundToInt = MathKt__MathJVMKt.roundToInt(f);
        overScroller.fling(0, 0, 0, roundToInt, 0, 0, i, i2);
        if (overScroller.computeScrollOffset()) {
            startNestedScroll(2, 1);
            if (dispatchNestedPreFling(0.0f, -f)) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void scrollByFling(int i) {
        dispatchNestedScroll(0, 0, 0, i, null, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFlingFinished() {
        stopNestedScroll(1);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/seven/movie/commonres/widget/floatView/slide/SlideBarLayout$FlingRunnable;", "Ljava/lang/Runnable;", TtmlNode.TAG_LAYOUT, "Lcom/seven/movie/commonres/widget/floatView/slide/SlideBarLayout;", "scroller", "Landroid/widget/OverScroller;", "(Lcom/seven/movie/commonres/widget/floatView/slide/SlideBarLayout;Landroid/widget/OverScroller;)V", "lastY", "", "run", "", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static final class FlingRunnable implements Runnable {
        private int lastY;
        private final SlideBarLayout layout;
        private final OverScroller scroller;

        public FlingRunnable(@NotNull SlideBarLayout layout, @NotNull OverScroller scroller) {
            Intrinsics.checkNotNullParameter(layout, "layout");
            Intrinsics.checkNotNullParameter(scroller, "scroller");
            this.layout = layout;
            this.scroller = scroller;
            this.lastY = this.scroller.getStartY();
        }

        @Override // java.lang.Runnable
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
}
