package com.mhlw.library.slide;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.seven.movie.commonres.R$styleable;
import com.seven.movie.commonres.widget.floatView.WidgetExtensionsKt;
import com.seven.movie.commonres.widget.floatView.slide.RefreshPresenter;
import com.seven.movie.commonres.widget.floatView.slide.SlideChildTypeKt;
import com.seven.movie.commonres.widget.floatView.slide.SlideGesture;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u0015\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u00012\u00020\u00012\u00020\u0002:\u0002\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\bH\u0002J\u0010\u0010,\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\bH\u0002J\u001a\u0010-\u001a\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010\u000f2\u0006\u0010/\u001a\u00020\bH\u0002J\b\u00100\u001a\u00020\u001dH\u0002J\b\u00101\u001a\u00020\u001dH\u0002J\u001a\u00102\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\b2\b\b\u0002\u00103\u001a\u00020\u000bH\u0002J\u001a\u00104\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\b2\b\b\u0002\u00103\u001a\u00020\u000bH\u0002J\u0012\u00105\u001a\u00020\u001d2\b\b\u0002\u00106\u001a\u00020\u000bH\u0002J)\u00107\u001a\u00020\u001d2!\u00108\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b9\u0012\b\b:\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u001d0\u001cJ)\u0010;\u001a\u00020\u001d2!\u00108\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b9\u0012\b\b:\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u001d0\u001cJ)\u0010<\u001a\u00020\u001d2!\u00108\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b9\u0012\b\b:\u0012\u0004\b\b(=\u0012\u0004\u0012\u00020\u001d0\u001cJ)\u0010>\u001a\u00020\u001d2!\u00108\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b9\u0012\b\b:\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u001d0\u001cJ\u0017\u0010?\u001a\u00020\u001d2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010AJ\u000e\u0010B\u001a\u00020\u001d2\u0006\u0010C\u001a\u00020\u000bJ\u0006\u0010D\u001a\u00020\u001dJ\u001e\u0010E\u001a\u00020\u00182\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010/\u001a\u00020\bH\u0002J\u000f\u0010F\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010GJ\u000f\u0010H\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010GJ\u000f\u0010I\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010GJ\n\u0010J\u001a\u0004\u0018\u00010\u0016H\u0002J\n\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0002J\n\u0010K\u001a\u0004\u0018\u00010\u000fH\u0002J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\u0010\u0010L\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020\u000fH\u0002J\u0006\u0010N\u001a\u00020\u000bJ\b\u0010O\u001a\u00020\u000bH\u0002J\b\u0010P\u001a\u00020\u001dH\u0014J0\u0010Q\u001a\u00020\u001d2\u0006\u0010R\u001a\u00020\u000b2\u0006\u0010S\u001a\u00020\b2\u0006\u0010+\u001a\u00020\b2\u0006\u0010T\u001a\u00020\b2\u0006\u0010U\u001a\u00020\bH\u0014J(\u0010V\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020)2\u0006\u0010X\u001a\u00020)2\u0006\u0010Y\u001a\u00020\u000bH\u0016J \u0010Z\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020)2\u0006\u0010X\u001a\u00020)H\u0016J0\u0010[\u001a\u00020\u001d2\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010\\\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b2\u0006\u0010Y\u001a\u00020]2\u0006\u0010^\u001a\u00020\bH\u0016J8\u0010_\u001a\u00020\u001d2\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010`\u001a\u00020\b2\u0006\u0010a\u001a\u00020\b2\u0006\u0010b\u001a\u00020\b2\u0006\u0010c\u001a\u00020\b2\u0006\u0010^\u001a\u00020\bH\u0016J(\u0010d\u001a\u00020\u001d2\u0006\u0010e\u001a\u00020\u000f2\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010f\u001a\u00020\b2\u0006\u0010^\u001a\u00020\bH\u0016J\u0010\u0010g\u001a\u00020\b2\u0006\u0010/\u001a\u00020\bH\u0002J\u0010\u0010h\u001a\u00020\b2\u0006\u0010/\u001a\u00020\bH\u0002J(\u0010i\u001a\u00020\u001d2\u0006\u0010j\u001a\u00020\b2\u0006\u0010k\u001a\u00020\b2\u0006\u0010l\u001a\u00020\b2\u0006\u0010m\u001a\u00020\bH\u0014J(\u0010n\u001a\u00020\u000b2\u0006\u0010e\u001a\u00020\u000f2\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010f\u001a\u00020\b2\u0006\u0010^\u001a\u00020\bH\u0016J\u0018\u0010o\u001a\u00020\u001d2\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010^\u001a\u00020\bH\u0016J\u0006\u0010p\u001a\u00020\u001dJ\u0006\u0010q\u001a\u00020\u001dJ\n\u0010r\u001a\u0004\u0018\u00010\u000fH\u0002J\u001c\u0010s\u001a\u00020\u001d2\u0006\u0010t\u001a\u00020\b2\f\u0010u\u001a\b\u0012\u0004\u0012\u00020\u001d0vJ>\u0010w\u001a\u00020\u001d26\u00108\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b9\u0012\b\b:\u0012\u0004\b\b(y\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b9\u0012\b\b:\u0012\u0004\b\b(z\u0012\u0004\u0012\u00020\u001d0xJ\u000e\u0010{\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020\bJ\b\u0010|\u001a\u00020\u001dH\u0002J\u0006\u0010}\u001a\u00020\u001dJ\n\u0010~\u001a\u0004\u0018\u00010\u000fH\u0002J\b\u0010\u001a\u00020\u001dH\u0002J\t\u0010\u0001\u001a\u00020\u001dH\u0002J\"\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020\u00182\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\bH\u0002J\t\u0010\u0001\u001a\u00020\u001dH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0001"}, d2 = {"Lcom/mhlw/library/slide/SlideLayout;", "Landroid/widget/FrameLayout;", "Landroidx/core/view/NestedScrollingParent2;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "disableLayout", "", "disableSliderRefresh", "handlingNonTouchChildRef", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "handlingScrollType", "headerAnimator", "Landroid/animation/ValueAnimator;", "headerTarget", "headerTop", "headerVisibleRange", "Lkotlin/ranges/IntRange;", "lastGesture", "Lcom/seven/movie/commonres/widget/floatView/slide/SlideGesture;", "nestedHelper", "Landroidx/core/view/NestedScrollingParentHelper;", "onHeaderUpdateListener", "Lkotlin/Function1;", "", "onHeaderVisibleRangeChangeListener", "onSliderExpandChangeListener", "onSliderOffsetChangeListener", "overlapDistance", "refreshPresenter", "Lcom/seven/movie/commonres/widget/floatView/slide/RefreshPresenter;", "sliderAnimator", "sliderExpand", "sliderOffsetHeaderWhenRefresh", "sliderTop", "sliderVelocityY", "", "animateHeader", "top", "animateSlider", "canRefreshBySlider", "targetView", "dy", "cancelHeaderAnimator", "cancelSliderAnimator", "changeHeaderTop", "disableCheck", "changeSliderTop", "dispatchHeaderVisibleRangeChange", "force", "doOnHeaderUpdate", "listener", "Lkotlin/ParameterName;", "name", "doOnHeaderVisibleRangeChange", "doOnSliderExpandChange", "expand", "doOnSliderOffsetChange", "expandHeader", "offset", "(Ljava/lang/Integer;)V", "expandSlider", "slideMode", "finishRefresh", "getGesture", "headerHeight", "()Ljava/lang/Integer;", "headerMeasureHeight", "headerMinHeight", "headerRange", "headerView", "isNotExpandSliderScrolling", "target", "isSliderCollapsed", "isSliderExpanded", "onDetachedFromWindow", "onLayout", "changed", "left", "right", "bottom", "onNestedFling", "velocityX", "velocityY", "consumed", "onNestedPreFling", "onNestedPreScroll", "dx", "", "type", "onNestedScroll", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "onNestedScrollAccepted", "child", "axes", "onScrollHeader", "onScrollSlider", "onSizeChanged", "w", "h", "oldw", "oldh", "onStartNestedScroll", "onStopNestedScroll", "quickReturn", "refresh", "refreshView", "scrollAroundSlider", "distance", "onEndListener", "Lkotlin/Function0;", "setOnRefreshListener", "Lkotlin/Function2;", "byPull", "isSliderExpand", "setRefreshOffset", "settleSlider", "slideExpandSlider", "sliderView", "stopNonTouchScrollingChild", "syncSliderWithHeader", "tryStopNonTouchNestedScroll", "gesture", "updateHeaderSliderForRefresh", "Companion", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SlideLayout extends FrameLayout implements NestedScrollingParent2 {
    public static final SlideLayout$Companion Companion = new SlideLayout$Companion(null);
    private static final int FLING_SLOP = 50;
    private static final int NESTED_SCROLL_TYPE_NON_TOUCH = 2;
    private static final int NESTED_SCROLL_TYPE_TOUCH = 1;
    private static final long SLIDER_DURATION = 400;
    private static final Interpolator SLIDER_INTERPOLATOR = PathInterpolatorCompat.create(0.28f, 0.73f, 0.31f, 0.98f);
    private HashMap _$_findViewCache;
    private boolean disableLayout;
    private boolean disableSliderRefresh;
    private WeakReference<View> handlingNonTouchChildRef;
    private int handlingScrollType;
    private ValueAnimator headerAnimator;
    private View headerTarget;
    private int headerTop;
    private IntRange headerVisibleRange;
    private SlideGesture lastGesture;
    private NestedScrollingParentHelper nestedHelper;
    private Function1<? super Integer, Unit> onHeaderUpdateListener;
    private Function1<? super IntRange, Unit> onHeaderVisibleRangeChangeListener;
    private Function1<? super Boolean, Unit> onSliderExpandChangeListener;
    private Function1<? super Integer, Unit> onSliderOffsetChangeListener;
    private int overlapDistance;
    private final RefreshPresenter refreshPresenter;
    private ValueAnimator sliderAnimator;
    private boolean sliderExpand;
    private int sliderOffsetHeaderWhenRefresh;
    private int sliderTop;
    private float sliderVelocityY;

    @JvmOverloads
    public SlideLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public SlideLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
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

    public /* synthetic */ SlideLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != null) {
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        this(context, attributeSet, i);
    }

    @JvmOverloads
    public SlideLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, i);
        this.nestedHelper = new NestedScrollingParentHelper(this);
        this.refreshPresenter = new RefreshPresenter(new SlideLayout$refreshPresenter$1(this), new SlideLayout$refreshPresenter$2(this));
        context = R$styleable.WidgetSlideLayout;
        Intrinsics.checkNotNullExpressionValue(context, "R.styleable.WidgetSlideLayout");
        WidgetExtensionsKt.useAttrs(this, attributeSet, context, new Function1<TypedArray, Unit>() {
            public final void invoke(@NotNull TypedArray typedArray) {
                Intrinsics.checkNotNullParameter(typedArray, "$receiver");
                this.overlapDistance = typedArray.getDimensionPixelSize(R$styleable.WidgetSlideLayout_widget_slide_overlay_distance, 0);
                this.disableSliderRefresh = typedArray.getBoolean(R$styleable.WidgetSlideLayout_widget_disable_slider_refresh, false);
            }
        });
    }

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.refreshPresenter.onContainerHeightReady(i2);
    }

    private final View headerTarget() {
        View view = this.headerTarget;
        if (view != null) {
            return view;
        }
        view = SlideChildTypeKt.findChildTypeHeader(this);
        this.headerTarget = view;
        return view;
    }

    private final View headerView() {
        return getChildAt(0);
    }

    private final View sliderView() {
        return getChildAt(1);
    }

    private final View refreshView() {
        return getChildAt(2);
    }

    private final boolean canRefreshBySlider(View view, int i) {
        if (this.disableSliderRefresh || view == null) {
            return false;
        }
        view = (SlideChildTypeKt.isSlideChildTypeSlider(view) && view.canScrollVertically(-1) == null) ? true : null;
        if (view != 1 || isSliderExpanded() == null || i >= 0) {
            return false;
        }
        return true;
    }

    private final boolean isSliderExpanded() {
        int i = this.sliderTop;
        Integer headerMinHeight = headerMinHeight();
        return i == (headerMinHeight != null ? headerMinHeight.intValue() : 0);
    }

    private final Integer headerMinHeight() {
        View headerView = headerView();
        return headerView != null ? Integer.valueOf(headerView.getMinimumHeight()) : null;
    }

    private final Integer headerHeight() {
        View headerView = headerView();
        return headerView != null ? Integer.valueOf(RangesKt.coerceAtLeast(headerView.getHeight() - this.overlapDistance, headerView.getMinimumHeight())) : null;
    }

    private final IntRange headerRange() {
        if (headerView() == null) {
            return null;
        }
        Integer headerMinHeight = headerMinHeight();
        Intrinsics.checkNotNull(headerMinHeight);
        int intValue = headerMinHeight.intValue();
        Integer headerHeight = headerHeight();
        Intrinsics.checkNotNull(headerHeight);
        int intValue2 = headerHeight.intValue();
        if (intValue2 < intValue) {
            return null;
        }
        return new IntRange(intValue, intValue2);
    }

    private final Integer headerMeasureHeight() {
        View headerView = headerView();
        if (headerView == null) {
            return null;
        }
        headerView.measure(MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
        return Integer.valueOf(RangesKt.coerceAtLeast(headerView.getMeasuredHeight() - this.overlapDistance, headerView.getMinimumHeight()));
    }

    private final IntRange headerVisibleRange() {
        View headerView = headerView();
        if (headerView == null) {
            return null;
        }
        int top = headerView.getTop();
        Integer headerMinHeight = headerMinHeight();
        Intrinsics.checkNotNull(headerMinHeight);
        top += headerMinHeight.intValue();
        int top2 = headerView.getTop();
        headerMinHeight = headerHeight();
        Intrinsics.checkNotNull(headerMinHeight);
        return new IntRange(top, top2 + headerMinHeight.intValue());
    }

    static /* synthetic */ SlideGesture getGesture$default(SlideLayout slideLayout, View view, int i, int i2, Object obj) {
        if ((i2 & 1) != null) {
            view = null;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return slideLayout.getGesture(view, i);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.seven.movie.commonres.widget.floatView.slide.SlideGesture getGesture(android.view.View r7, int r8) {
        /*
        r6 = this;
        r0 = r6.refreshPresenter;
        r0 = r0.isVisible();
        r1 = 0;
        r2 = 1;
        if (r0 == 0) goto L_0x000e;
    L_0x000a:
        r7 = com.seven.movie.commonres.widget.floatView.slide.SlideGesture.REFRESH;
        goto L_0x008b;
    L_0x000e:
        r0 = r6.headerTop;
        if (r0 >= 0) goto L_0x0020;
    L_0x0012:
        r7 = r6.canRefreshBySlider(r7, r8);
        if (r7 == 0) goto L_0x001c;
    L_0x0018:
        r7 = com.seven.movie.commonres.widget.floatView.slide.SlideGesture.REFRESH;
        goto L_0x008b;
    L_0x001c:
        r7 = com.seven.movie.commonres.widget.floatView.slide.SlideGesture.SCROLL;
        goto L_0x008b;
    L_0x0020:
        r0 = r6.sliderTop;
        r3 = r6.headerHeight();
        if (r3 == 0) goto L_0x002d;
    L_0x0028:
        r3 = r3.intValue();
        goto L_0x002e;
    L_0x002d:
        r3 = 0;
    L_0x002e:
        if (r0 >= r3) goto L_0x003c;
    L_0x0030:
        r7 = r6.canRefreshBySlider(r7, r8);
        if (r7 == 0) goto L_0x0039;
    L_0x0036:
        r7 = com.seven.movie.commonres.widget.floatView.slide.SlideGesture.REFRESH;
        goto L_0x008b;
    L_0x0039:
        r7 = com.seven.movie.commonres.widget.floatView.slide.SlideGesture.SLIDE;
        goto L_0x008b;
    L_0x003c:
        r0 = 0;
        if (r8 >= 0) goto L_0x0041;
    L_0x003f:
        r8 = 1;
        goto L_0x0042;
    L_0x0041:
        r8 = 0;
    L_0x0042:
        r3 = r6.headerTarget();
        r4 = -1;
        if (r3 == 0) goto L_0x006d;
    L_0x0049:
        r5 = r3.canScrollVertically(r2);
        r3 = r3.canScrollVertically(r4);
        if (r5 != 0) goto L_0x006d;
    L_0x0053:
        if (r7 == 0) goto L_0x0061;
    L_0x0055:
        r5 = com.seven.movie.commonres.widget.floatView.slide.SlideChildTypeKt.isSlideChildTypeHeader(r7);
        if (r5 != r2) goto L_0x0061;
    L_0x005b:
        if (r3 == 0) goto L_0x0061;
    L_0x005d:
        if (r8 == 0) goto L_0x0061;
    L_0x005f:
        r5 = 1;
        goto L_0x0062;
    L_0x0061:
        r5 = 0;
    L_0x0062:
        if (r5 != 0) goto L_0x006d;
    L_0x0064:
        if (r3 != 0) goto L_0x006b;
    L_0x0066:
        if (r8 == 0) goto L_0x006b;
    L_0x0068:
        r0 = com.seven.movie.commonres.widget.floatView.slide.SlideGesture.REFRESH;
        goto L_0x006d;
    L_0x006b:
        r0 = com.seven.movie.commonres.widget.floatView.slide.SlideGesture.SCROLL;
    L_0x006d:
        if (r0 == 0) goto L_0x0071;
    L_0x006f:
        r7 = r0;
        goto L_0x008b;
    L_0x0071:
        if (r7 == 0) goto L_0x0089;
    L_0x0073:
        r0 = com.seven.movie.commonres.widget.floatView.slide.SlideChildTypeKt.isSlideChildTypeHeader(r7);
        if (r0 == 0) goto L_0x0081;
    L_0x0079:
        r7 = r7.canScrollVertically(r4);
        if (r7 != 0) goto L_0x0081;
    L_0x007f:
        r7 = 1;
        goto L_0x0082;
    L_0x0081:
        r7 = 0;
    L_0x0082:
        if (r7 != r2) goto L_0x0089;
    L_0x0084:
        if (r8 == 0) goto L_0x0089;
    L_0x0086:
        r7 = com.seven.movie.commonres.widget.floatView.slide.SlideGesture.REFRESH;
        goto L_0x008b;
    L_0x0089:
        r7 = com.seven.movie.commonres.widget.floatView.slide.SlideGesture.SLIDE;
    L_0x008b:
        r8 = r6.lastGesture;
        if (r8 == r7) goto L_0x00e3;
    L_0x008f:
        if (r8 != 0) goto L_0x0092;
    L_0x0091:
        goto L_0x00ad;
    L_0x0092:
        r0 = com.mhlw.library.slide.SlideLayout$WhenMappings.$EnumSwitchMapping$0;
        r8 = r8.ordinal();
        r8 = r0[r8];
        if (r8 == r2) goto L_0x00ab;
    L_0x009c:
        r0 = 2;
        if (r8 == r0) goto L_0x00a7;
    L_0x009f:
        r0 = 3;
        if (r8 == r0) goto L_0x00a3;
    L_0x00a2:
        goto L_0x00ad;
    L_0x00a3:
        r6.cancelSliderAnimator();
        goto L_0x00ad;
    L_0x00a7:
        r6.cancelHeaderAnimator();
        goto L_0x00ad;
    L_0x00ab:
        r6.sliderOffsetHeaderWhenRefresh = r1;
    L_0x00ad:
        r8 = com.seven.movie.commonres.widget.floatView.slide.SlideGesture.REFRESH;
        if (r7 != r8) goto L_0x00b3;
    L_0x00b1:
        r8 = 1;
        goto L_0x00b4;
    L_0x00b3:
        r8 = 0;
    L_0x00b4:
        if (r8 == 0) goto L_0x00cf;
    L_0x00b6:
        r0 = r6.isSliderExpanded();
        if (r0 != 0) goto L_0x00c8;
    L_0x00bc:
        r0 = r6.headerTarget();
        if (r0 == 0) goto L_0x00cf;
    L_0x00c2:
        r0 = r0.canScrollVertically(r2);
        if (r0 != 0) goto L_0x00cf;
    L_0x00c8:
        r0 = r6.sliderTop;
        r3 = r6.headerTop;
        r0 = r0 - r3;
        r6.sliderOffsetHeaderWhenRefresh = r0;
    L_0x00cf:
        r0 = r6.headerView();
        if (r0 == 0) goto L_0x00e1;
    L_0x00d5:
        r3 = r6.isSliderExpanded();
        if (r3 == 0) goto L_0x00de;
    L_0x00db:
        if (r8 == 0) goto L_0x00de;
    L_0x00dd:
        r1 = 1;
    L_0x00de:
        androidx.core.view.ViewKt.setInvisible(r0, r1);
    L_0x00e1:
        r6.lastGesture = r7;
    L_0x00e3:
        return r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mhlw.library.slide.SlideLayout.getGesture(android.view.View, int):com.seven.movie.commonres.widget.floatView.slide.SlideGesture");
    }

    static /* synthetic */ void changeHeaderTop$default(SlideLayout slideLayout, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        slideLayout.changeHeaderTop(i, z);
    }

    private final void changeHeaderTop(int i, boolean z) {
        if (this.headerTop != i) {
            this.headerTop = i;
            i = this.onHeaderUpdateListener;
            if (i != 0) {
                Unit unit = (Unit) i.invoke(Integer.valueOf(this.headerTop));
            }
            dispatchHeaderVisibleRangeChange$default(this, false, 1, null);
        }
        i = headerView();
        if (i != 0) {
            i.offsetTopAndBottom(this.headerTop - i.getTop());
            if (!z) {
                i = this.sliderTop;
                z = headerVisibleRange();
                Intrinsics.checkNotNull(z);
                boolean coerceIn = RangesKt.coerceIn(i, z);
                if (coerceIn != this.sliderTop) {
                    changeSliderTop$default(this, coerceIn, false, true, null);
                }
            }
        }
    }

    static /* synthetic */ void changeSliderTop$default(SlideLayout slideLayout, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        slideLayout.changeSliderTop(i, z);
    }

    private final void changeSliderTop(int i, boolean z) {
        ClosedRange headerVisibleRange = headerVisibleRange();
        if (headerVisibleRange != null) {
            boolean coerceIn;
            if (!z) {
                coerceIn = RangesKt.coerceIn(i, headerVisibleRange);
            }
            if (this.sliderTop != coerceIn) {
                Unit unit;
                this.sliderTop = coerceIn;
                z = this.onSliderOffsetChangeListener;
                if (z) {
                    unit = (Unit) z.invoke(Integer.valueOf(coerceIn));
                }
                dispatchHeaderVisibleRangeChange$default(this, 0, true, null);
                coerceIn = isSliderExpanded();
                if (this.sliderExpand != coerceIn) {
                    this.sliderExpand = coerceIn;
                    i = this.onSliderExpandChangeListener;
                    if (i != 0) {
                        unit = (Unit) i.invoke(Boolean.valueOf(this.sliderExpand));
                    }
                }
            }
            i = sliderView();
            if (i != 0) {
                i.offsetTopAndBottom(this.sliderTop - i.getTop());
                i.getViewTreeObserver().dispatchOnGlobalLayout();
            }
        }
    }

    private final void updateHeaderSliderForRefresh() {
        int intValue;
        int height = this.headerTop + this.refreshPresenter.getHeight();
        Number valueOf = Integer.valueOf(this.sliderOffsetHeaderWhenRefresh);
        if ((valueOf.intValue() > 0 ? 1 : null) == null) {
            valueOf = null;
        }
        if (valueOf != null) {
            intValue = valueOf.intValue() + height;
        } else {
            intValue = this.sliderTop;
        }
        View headerView = headerView();
        if (headerView != null) {
            headerView.offsetTopAndBottom(height - headerView.getTop());
        }
        View sliderView = sliderView();
        if (sliderView != null) {
            sliderView.offsetTopAndBottom(intValue - sliderView.getTop());
        }
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer headerHeight = headerHeight();
        super.onLayout(z, i, i2, i3, i4);
        this.refreshPresenter.onLayout();
        if (this.lastGesture == SlideGesture.REFRESH) {
            updateHeaderSliderForRefresh();
        } else if (!this.disableLayout) {
            changeHeaderTop$default(this, this.headerTop, false, 2, null);
            z = headerHeight();
            if (this.lastGesture != SlideGesture.SCROLL || (Intrinsics.areEqual(headerHeight, z) ^ 1) == 0) {
                z = false;
            }
            changeSliderTop$default(this, z ? z.intValue() : this.sliderTop, false, 2, null);
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.refreshPresenter.onDetach();
        cancelHeaderAnimator();
        cancelSliderAnimator();
    }

    public boolean onStartNestedScroll(@NotNull View view, @NotNull View view2, int i, int i2) {
        Intrinsics.checkNotNullParameter(view, "child");
        Intrinsics.checkNotNullParameter(view2, "target");
        int i3 = SlideLayout$WhenMappings.$EnumSwitchMapping$1[getGesture$default(this, view2, 0, 2, null).ordinal()];
        if (i3 == 1) {
            this.refreshPresenter.onStartScroll();
        } else if (i3 == 2) {
            cancelHeaderAnimator();
        } else if (i3 == 3) {
            if (SlideChildTypeKt.isSlideChildTypeBar(view2) || isNotExpandSliderScrolling(view2) != null) {
                cancelSliderAnimator();
            }
        }
        this.sliderVelocityY = null;
        if ((i & 2) > null) {
            return true;
        }
        return false;
    }

    public void onNestedScrollAccepted(@NotNull View view, @NotNull View view2, int i, int i2) {
        Intrinsics.checkNotNullParameter(view, "child");
        Intrinsics.checkNotNullParameter(view2, "target");
        this.nestedHelper.onNestedScrollAccepted(view, view2, i, i2);
        if (i2 == 0) {
            this.handlingScrollType = 1;
        } else if (i2 == 1) {
            this.handlingScrollType |= 2;
        }
        stopNonTouchScrollingChild();
        if (i2 == 1) {
            this.handlingNonTouchChildRef = new WeakReference(view2);
        }
    }

    public void onStopNestedScroll(@NotNull View view, int i) {
        Intrinsics.checkNotNullParameter(view, "target");
        this.nestedHelper.onStopNestedScroll(view, i);
        Object obj = 1;
        if (i == 0) {
            this.handlingScrollType &= -2;
        } else if (i == 1) {
            this.handlingScrollType &= -3;
        }
        if (this.handlingScrollType == 0) {
            int i2 = SlideLayout$WhenMappings.$EnumSwitchMapping$2[getGesture$default(this, view, 0, 2, null).ordinal()];
            if (i2 == 1) {
                this.refreshPresenter.onStopScroll();
            } else if (i2 == 2) {
                if (Math.abs(this.sliderVelocityY) > ((float) 50)) {
                    IntProgression headerRange = headerRange();
                    if (headerRange != null) {
                        animateSlider(this.sliderVelocityY > ((float) null) ? headerRange.getFirst() : headerRange.getLast());
                    }
                } else {
                    settleSlider();
                }
            }
        }
        WeakReference weakReference = this.handlingNonTouchChildRef;
        if (weakReference != null) {
            View view2 = (View) weakReference.get();
            if (view2 != null) {
                if (i != 1 || Intrinsics.areEqual(view2, view) == null) {
                    obj = null;
                }
                if (obj == null) {
                    view2 = null;
                }
                if (view2 != null) {
                    this.handlingNonTouchChildRef = null;
                }
            }
        }
    }

    public void onNestedPreScroll(@NotNull View view, int i, int i2, @NotNull int[] iArr, int i3) {
        Intrinsics.checkNotNullParameter(view, "target");
        Intrinsics.checkNotNullParameter(iArr, "consumed");
        i = getGesture(view, i2);
        while (i2 != 0) {
            int i4 = SlideLayout$WhenMappings.$EnumSwitchMapping$3[i.ordinal()];
            int i5 = 0;
            if (i4 == 1) {
                i5 = this.refreshPresenter.onScroll(i2, i3);
            } else if (i4 == 2) {
                Object obj = (i2 <= 0 || !SlideChildTypeKt.isSlideChildTypeSlider(view)) ? null : 1;
                Object obj2 = (i2 >= 0 || !SlideChildTypeKt.isSlideChildTypeHeader(view)) ? null : 1;
                if (!(obj == null && obj2 == null)) {
                    i5 = onScrollHeader(i2);
                }
            } else if (i4 == 3) {
                if (isNotExpandSliderScrolling(view) && i3 == 0) {
                    i5 = onScrollSlider(i2);
                }
            }
            i2 -= i5;
            iArr[1] = iArr[1] + i5;
            SlideGesture gesture = getGesture(view, i2);
            if (gesture != i) {
                i = gesture;
            } else {
                return;
            }
        }
    }

    public void onNestedScroll(@NotNull View view, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(view, "target");
        i = getGesture(view, i4);
        if (i5 != 1 || tryStopNonTouchNestedScroll(i, view, i4) == 0) {
            while (i4 != 0) {
                i3 = 0;
                int i6 = SlideLayout$WhenMappings.$EnumSwitchMapping$4[i.ordinal()];
                if (i6 == 1) {
                    i3 = this.refreshPresenter.onScroll(i4, i5);
                } else if (i6 == 2) {
                    i3 = onScrollHeader(i4);
                } else if (i6 == 3) {
                    if ((SlideChildTypeKt.isSlideChildTypeBar(view) || SlideChildTypeKt.isSlideChildTypeSlider(view)) && i5 == 0) {
                        i3 = onScrollSlider(i4);
                    }
                }
                i4 -= i3;
                i3 = getGesture(view, i4);
                if (i3 == i) {
                    break;
                }
                i = i3;
            }
        }
    }

    public boolean onNestedFling(@NotNull View view, float f, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(view, "target");
        if (getGesture$default(this, view, 0, true, null) != SlideGesture.SLIDE || SlideChildTypeKt.isSlideChildTypeSlider(view) == null) {
            return false;
        }
        this.sliderVelocityY = f2;
        return true;
    }

    public boolean onNestedPreFling(@NotNull View view, float f, float f2) {
        Intrinsics.checkNotNullParameter(view, "target");
        if (getGesture$default(this, view, 0, 2, null) != SlideGesture.SLIDE || (!SlideChildTypeKt.isSlideChildTypeBar(view) && isNotExpandSliderScrolling(view) == null)) {
            return false;
        }
        this.sliderVelocityY = f2;
        return true;
    }

    private final void stopNonTouchScrollingChild() {
        WeakReference weakReference = this.handlingNonTouchChildRef;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (view != null) {
                ViewCompat.stopNestedScroll(view, 1);
                this.handlingNonTouchChildRef = null;
            }
        }
    }

    private final boolean isNotExpandSliderScrolling(View view) {
        return (SlideChildTypeKt.isSlideChildTypeSlider(view) == null || isSliderExpanded() != null) ? null : true;
    }

    private final int onScrollHeader(int i) {
        View headerView = headerView();
        if (headerView != null) {
            Integer headerHeight = headerHeight();
            Intrinsics.checkNotNull(headerHeight);
            if ((headerHeight.intValue() > 0 ? 1 : null) == null) {
                headerView = null;
            }
            if (headerView != null) {
                int top = headerView.getTop() - i;
                i = headerHeight();
                Intrinsics.checkNotNull(i);
                i = i.intValue();
                Integer headerMinHeight = headerMinHeight();
                Intrinsics.checkNotNull(headerMinHeight);
                i = RangesKt.coerceIn(top, -(i - headerMinHeight.intValue()), 0);
                int top2 = headerView.getTop() - i;
                changeHeaderTop$default(this, i, false, 2, null);
                syncSliderWithHeader();
                return top2;
            }
        }
        return 0;
    }

    private final int onScrollSlider(int i) {
        ClosedRange headerRange = headerRange();
        if (headerRange == null) {
            return 0;
        }
        if ((headerRange.getLast() > 0 ? 1 : null) == null) {
            headerRange = null;
        }
        if (headerRange == null) {
            return 0;
        }
        View sliderView = sliderView();
        if (sliderView == null) {
            return 0;
        }
        i = RangesKt.coerceIn(sliderView.getTop() - i, headerRange);
        int top = sliderView.getTop() - i;
        changeSliderTop$default(this, i, false, 2, null);
        return top;
    }

    private final void settleSlider() {
        IntProgression headerRange = headerRange();
        if (headerRange != null) {
            Object obj = 1;
            if ((headerRange.getLast() > 0 ? 1 : null) == null) {
                headerRange = null;
            }
            if (headerRange != null) {
                if (this.sliderTop >= headerRange.getLast() / 2) {
                    obj = null;
                }
                animateSlider(obj != null ? headerRange.getFirst() : headerRange.getLast());
            }
        }
    }

    private final void animateSlider(int i) {
        View sliderView = sliderView();
        if (sliderView != null && i != sliderView.getTop()) {
            cancelSliderAnimator();
            ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{sliderView.getTop(), i});
            ofInt.addUpdateListener(new SlideLayout$animateSlider$$inlined$also$lambda$1(this, i));
            ofInt.setInterpolator(SLIDER_INTERPOLATOR);
            Intrinsics.checkNotNullExpressionValue(ofInt, "this");
            ofInt.setDuration(SLIDER_DURATION);
            ofInt.start();
            i = Unit.INSTANCE;
            this.sliderAnimator = ofInt;
        }
    }

    private final void cancelSliderAnimator() {
        Animator animator = this.sliderAnimator;
        if (animator != null) {
            WidgetExtensionsKt.cancel(animator, true);
            this.sliderAnimator = null;
        }
    }

    private final void syncSliderWithHeader() {
        View headerView = headerView();
        if (headerView != null) {
            changeSliderTop$default(this, headerView.getBottom(), false, 2, null);
        }
    }

    private final void animateHeader(int i) {
        View headerView = headerView();
        if (headerView != null && i != headerView.getTop()) {
            cancelHeaderAnimator();
            ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{headerView.getTop(), i});
            ofInt.addUpdateListener(new SlideLayout$animateHeader$$inlined$also$lambda$1(this, i));
            ofInt.setInterpolator(SLIDER_INTERPOLATOR);
            Intrinsics.checkNotNullExpressionValue(ofInt, "this");
            ofInt.setDuration(SLIDER_DURATION);
            ofInt.start();
            i = Unit.INSTANCE;
            this.sliderAnimator = ofInt;
        }
    }

    private final void cancelHeaderAnimator() {
        Animator animator = this.headerAnimator;
        if (animator != null) {
            WidgetExtensionsKt.cancel(animator, true);
            this.headerAnimator = null;
        }
    }

    static /* synthetic */ void dispatchHeaderVisibleRangeChange$default(SlideLayout slideLayout, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        slideLayout.dispatchHeaderVisibleRangeChange(z);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void dispatchHeaderVisibleRangeChange(boolean r7) {
        /*
        r6 = this;
        r0 = r6.headerHeight();
        if (r0 == 0) goto L_0x0054;
    L_0x0006:
        r0 = r0.intValue();
        r1 = r6.headerTop;
        r2 = 0;
        if (r1 >= 0) goto L_0x0011;
    L_0x000f:
        r1 = -r1;
        goto L_0x0012;
    L_0x0011:
        r1 = 0;
    L_0x0012:
        r3 = r6.sliderTop;
        r4 = r6.headerTop;
        r3 = r3 - r4;
        r0 = kotlin.ranges.RangesKt.coerceAtMost(r3, r0);
        if (r1 >= 0) goto L_0x001e;
    L_0x001d:
        goto L_0x0054;
    L_0x001e:
        if (r0 <= r1) goto L_0x0054;
    L_0x0020:
        r3 = r6.headerVisibleRange;
        r4 = 1;
        if (r3 == 0) goto L_0x003e;
    L_0x0025:
        r5 = r3.getStart();
        r5 = r5.intValue();
        if (r5 != r1) goto L_0x003b;
    L_0x002f:
        r3 = r3.getEndInclusive();
        r3 = r3.intValue();
        if (r3 != r0) goto L_0x003b;
    L_0x0039:
        r3 = 1;
        goto L_0x003c;
    L_0x003b:
        r3 = 0;
    L_0x003c:
        if (r3 == r4) goto L_0x003f;
    L_0x003e:
        r2 = 1;
    L_0x003f:
        if (r7 != 0) goto L_0x0043;
    L_0x0041:
        if (r2 == 0) goto L_0x0054;
    L_0x0043:
        r7 = new kotlin.ranges.IntRange;
        r7.<init>(r1, r0);
        r6.headerVisibleRange = r7;
        r0 = r6.onHeaderVisibleRangeChangeListener;
        if (r0 == 0) goto L_0x0054;
    L_0x004e:
        r7 = r0.invoke(r7);
        r7 = (kotlin.Unit) r7;
    L_0x0054:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mhlw.library.slide.SlideLayout.dispatchHeaderVisibleRangeChange(boolean):void");
    }

    private final boolean tryStopNonTouchNestedScroll(SlideGesture slideGesture, View view, int i) {
        slideGesture = SlideLayout$WhenMappings.$EnumSwitchMapping$5[slideGesture.ordinal()];
        boolean z = false;
        if (slideGesture != 1) {
            if (slideGesture != 2) {
                if (slideGesture != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (i < 0) {
                if (this.headerTop >= null) {
                }
            } else if (i > 0 && headerView() != null) {
                slideGesture = this.headerTop;
                i = headerHeight();
                Intrinsics.checkNotNull(i);
                i = i.intValue();
                Integer headerMinHeight = headerMinHeight();
                Intrinsics.checkNotNull(headerMinHeight);
                if (slideGesture <= (-(i - headerMinHeight.intValue()))) {
                }
            }
            z = true;
        } else {
            z = this.refreshPresenter.canStopNonTouch(i);
        }
        if (z) {
            ViewCompat.stopNestedScroll(view, 1);
        }
        return z;
    }

    public final void setOnRefreshListener(@NotNull Function2<? super Boolean, ? super Boolean, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "listener");
        this.refreshPresenter.setOnRefreshListener(new SlideLayout$setOnRefreshListener$1(this, function2));
    }

    public final void finishRefresh() {
        this.refreshPresenter.finishRefresh();
    }

    public final void refresh() {
        this.refreshPresenter.refresh();
    }

    public final void doOnHeaderUpdate(@NotNull Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "listener");
        this.onHeaderUpdateListener = function1;
        function1.invoke(Integer.valueOf(this.headerTop));
    }

    public final void doOnSliderExpandChange(@NotNull Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "listener");
        this.onSliderExpandChangeListener = function1;
        function1.invoke(Boolean.valueOf(this.sliderExpand));
    }

    public final void doOnSliderOffsetChange(@NotNull Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "listener");
        this.onSliderOffsetChangeListener = function1;
    }

    public final void quickReturn() {
        stopNonTouchScrollingChild();
        int i = SlideLayout$WhenMappings.$EnumSwitchMapping$6[getGesture$default(this, null, 0, 3, null).ordinal()];
        if (i == 1) {
            animateHeader(0);
        } else if (i == 2) {
            Number headerHeight = headerHeight();
            if (headerHeight != null) {
                animateSlider(headerHeight.intValue());
            }
        }
    }

    public final void scrollAroundSlider(int i, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "onEndListener");
        cancelSliderAnimator();
        View sliderView = sliderView();
        if (sliderView != null) {
            int top = sliderView.getTop();
            Animator ofInt = ValueAnimator.ofInt(new int[]{top, top - i, top});
            ofInt.addUpdateListener(new SlideLayout$scrollAroundSlider$$inlined$also$lambda$1(this, i, function0));
            ofInt.addListener(new SlideLayout$scrollAroundSlider$$inlined$also$lambda$2(this, i, function0));
            Function0 slideLayout$scrollAroundSlider$$inlined$also$lambda$3 = new SlideLayout$scrollAroundSlider$$inlined$also$lambda$3(this, i, function0);
            ofInt.addListener(new SlideLayout$$special$$inlined$doOnEnd$1(slideLayout$scrollAroundSlider$$inlined$also$lambda$3));
            ofInt.addListener(new SlideLayout$$special$$inlined$doOnCancel$1(slideLayout$scrollAroundSlider$$inlined$also$lambda$3));
            Intrinsics.checkNotNullExpressionValue(ofInt, "this");
            ofInt.setInterpolator(SLIDER_INTERPOLATOR);
            ofInt.setDuration(1000);
            ofInt.start();
            i = Unit.INSTANCE;
            this.sliderAnimator = ofInt;
        }
    }

    public static /* synthetic */ void expandHeader$default(SlideLayout slideLayout, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        slideLayout.expandHeader(num);
    }

    public final void expandHeader(@Nullable Integer num) {
        Number headerMeasureHeight = headerMeasureHeight();
        if (headerMeasureHeight != null) {
            int intValue = headerMeasureHeight.intValue();
            if (num != null) {
                num = num.intValue();
                changeHeaderTop(-num, true);
                intValue -= num;
            }
            changeSliderTop(intValue, true);
        }
    }

    public final void expandSlider(boolean z) {
        Number headerMinHeight = headerMinHeight();
        if (headerMinHeight != null) {
            int intValue = headerMinHeight.intValue();
            Number headerMeasureHeight = headerMeasureHeight();
            if (headerMeasureHeight != null) {
                int intValue2 = headerMeasureHeight.intValue();
                if (!z) {
                    changeHeaderTop(intValue - intValue2, true);
                }
                changeSliderTop(intValue, true);
            }
        }
    }

    public final void slideExpandSlider() {
        if (isSliderCollapsed()) {
            Number headerMinHeight = headerMinHeight();
            if (headerMinHeight != null) {
                animateSlider(headerMinHeight.intValue());
            }
        }
    }

    public final boolean isSliderCollapsed() {
        if (getGesture$default(this, null, 0, 3, null) != SlideGesture.SLIDE) {
            return false;
        }
        Integer headerHeight = headerHeight();
        int i = this.sliderTop;
        if (headerHeight == null) {
            return false;
        }
        return headerHeight.intValue() == i;
    }

    public final void doOnHeaderVisibleRangeChange(@NotNull Function1<? super IntRange, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "listener");
        this.onHeaderVisibleRangeChangeListener = function1;
        dispatchHeaderVisibleRangeChange(true);
    }

    public final void setRefreshOffset(int i) {
        this.refreshPresenter.setOffset(i);
    }
}
