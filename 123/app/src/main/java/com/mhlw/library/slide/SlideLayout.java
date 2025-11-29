package com.mhlw.library.slide;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewKt;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.alipay.sdk.widget.j;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonres.R;
import com.seven.movie.commonres.widget.floatView.WidgetExtensionsKt;
import com.seven.movie.commonres.widget.floatView.slide.RefreshPresenter;
import com.seven.movie.commonres.widget.floatView.slide.SlideChildTypeKt;
import com.seven.movie.commonres.widget.floatView.slide.SlideGesture;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.seamless.xhtml.XHTMLElement;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u0015\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u0084\u00012\u00020\u00012\u00020\u0002:\u0002\u0084\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\bH\u0002J\u0010\u0010,\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\bH\u0002J\u001a\u0010-\u001a\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010\u000f2\u0006\u0010/\u001a\u00020\bH\u0002J\b\u00100\u001a\u00020\u001dH\u0002J\b\u00101\u001a\u00020\u001dH\u0002J\u001a\u00102\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\b2\b\b\u0002\u00103\u001a\u00020\u000bH\u0002J\u001a\u00104\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\b2\b\b\u0002\u00103\u001a\u00020\u000bH\u0002J\u0012\u00105\u001a\u00020\u001d2\b\b\u0002\u00106\u001a\u00020\u000bH\u0002J)\u00107\u001a\u00020\u001d2!\u00108\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b9\u0012\b\b:\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u001d0\u001cJ)\u0010;\u001a\u00020\u001d2!\u00108\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b9\u0012\b\b:\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u001d0\u001cJ)\u0010<\u001a\u00020\u001d2!\u00108\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b9\u0012\b\b:\u0012\u0004\b\b(=\u0012\u0004\u0012\u00020\u001d0\u001cJ)\u0010>\u001a\u00020\u001d2!\u00108\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b9\u0012\b\b:\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u001d0\u001cJ\u0017\u0010?\u001a\u00020\u001d2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010AJ\u000e\u0010B\u001a\u00020\u001d2\u0006\u0010C\u001a\u00020\u000bJ\u0006\u0010D\u001a\u00020\u001dJ\u001e\u0010E\u001a\u00020\u00182\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010/\u001a\u00020\bH\u0002J\u000f\u0010F\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010GJ\u000f\u0010H\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010GJ\u000f\u0010I\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010GJ\n\u0010J\u001a\u0004\u0018\u00010\u0016H\u0002J\n\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0002J\n\u0010K\u001a\u0004\u0018\u00010\u000fH\u0002J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\u0010\u0010L\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020\u000fH\u0002J\u0006\u0010N\u001a\u00020\u000bJ\b\u0010O\u001a\u00020\u000bH\u0002J\b\u0010P\u001a\u00020\u001dH\u0014J0\u0010Q\u001a\u00020\u001d2\u0006\u0010R\u001a\u00020\u000b2\u0006\u0010S\u001a\u00020\b2\u0006\u0010+\u001a\u00020\b2\u0006\u0010T\u001a\u00020\b2\u0006\u0010U\u001a\u00020\bH\u0014J(\u0010V\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020)2\u0006\u0010X\u001a\u00020)2\u0006\u0010Y\u001a\u00020\u000bH\u0016J \u0010Z\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020)2\u0006\u0010X\u001a\u00020)H\u0016J0\u0010[\u001a\u00020\u001d2\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010\\\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b2\u0006\u0010Y\u001a\u00020]2\u0006\u0010^\u001a\u00020\bH\u0016J8\u0010_\u001a\u00020\u001d2\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010`\u001a\u00020\b2\u0006\u0010a\u001a\u00020\b2\u0006\u0010b\u001a\u00020\b2\u0006\u0010c\u001a\u00020\b2\u0006\u0010^\u001a\u00020\bH\u0016J(\u0010d\u001a\u00020\u001d2\u0006\u0010e\u001a\u00020\u000f2\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010f\u001a\u00020\b2\u0006\u0010^\u001a\u00020\bH\u0016J\u0010\u0010g\u001a\u00020\b2\u0006\u0010/\u001a\u00020\bH\u0002J\u0010\u0010h\u001a\u00020\b2\u0006\u0010/\u001a\u00020\bH\u0002J(\u0010i\u001a\u00020\u001d2\u0006\u0010j\u001a\u00020\b2\u0006\u0010k\u001a\u00020\b2\u0006\u0010l\u001a\u00020\b2\u0006\u0010m\u001a\u00020\bH\u0014J(\u0010n\u001a\u00020\u000b2\u0006\u0010e\u001a\u00020\u000f2\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010f\u001a\u00020\b2\u0006\u0010^\u001a\u00020\bH\u0016J\u0018\u0010o\u001a\u00020\u001d2\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010^\u001a\u00020\bH\u0016J\u0006\u0010p\u001a\u00020\u001dJ\u0006\u0010q\u001a\u00020\u001dJ\n\u0010r\u001a\u0004\u0018\u00010\u000fH\u0002J\u001c\u0010s\u001a\u00020\u001d2\u0006\u0010t\u001a\u00020\b2\f\u0010u\u001a\b\u0012\u0004\u0012\u00020\u001d0vJ>\u0010w\u001a\u00020\u001d26\u00108\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b9\u0012\b\b:\u0012\u0004\b\b(y\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b9\u0012\b\b:\u0012\u0004\b\b(z\u0012\u0004\u0012\u00020\u001d0xJ\u000e\u0010{\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020\bJ\b\u0010|\u001a\u00020\u001dH\u0002J\u0006\u0010}\u001a\u00020\u001dJ\n\u0010~\u001a\u0004\u0018\u00010\u000fH\u0002J\b\u0010\u007f\u001a\u00020\u001dH\u0002J\t\u0010\u0080\u0001\u001a\u00020\u001dH\u0002J\"\u0010\u0081\u0001\u001a\u00020\u000b2\u0007\u0010\u0082\u0001\u001a\u00020\u00182\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\bH\u0002J\t\u0010\u0083\u0001\u001a\u00020\u001dH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0085\u0001"}, d2 = {"Lcom/mhlw/library/slide/SlideLayout;", "Landroid/widget/FrameLayout;", "Landroidx/core/view/NestedScrollingParent2;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "disableLayout", "", "disableSliderRefresh", "handlingNonTouchChildRef", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "handlingScrollType", "headerAnimator", "Landroid/animation/ValueAnimator;", "headerTarget", "headerTop", "headerVisibleRange", "Lkotlin/ranges/IntRange;", "lastGesture", "Lcom/seven/movie/commonres/widget/floatView/slide/SlideGesture;", "nestedHelper", "Landroidx/core/view/NestedScrollingParentHelper;", "onHeaderUpdateListener", "Lkotlin/Function1;", "", "onHeaderVisibleRangeChangeListener", "onSliderExpandChangeListener", "onSliderOffsetChangeListener", "overlapDistance", "refreshPresenter", "Lcom/seven/movie/commonres/widget/floatView/slide/RefreshPresenter;", "sliderAnimator", "sliderExpand", "sliderOffsetHeaderWhenRefresh", "sliderTop", "sliderVelocityY", "", "animateHeader", "top", "animateSlider", "canRefreshBySlider", "targetView", "dy", "cancelHeaderAnimator", "cancelSliderAnimator", "changeHeaderTop", "disableCheck", "changeSliderTop", "dispatchHeaderVisibleRangeChange", "force", "doOnHeaderUpdate", "listener", "Lkotlin/ParameterName;", "name", "doOnHeaderVisibleRangeChange", "doOnSliderExpandChange", "expand", "doOnSliderOffsetChange", "expandHeader", "offset", "(Ljava/lang/Integer;)V", "expandSlider", "slideMode", "finishRefresh", "getGesture", "headerHeight", "()Ljava/lang/Integer;", "headerMeasureHeight", "headerMinHeight", "headerRange", "headerView", "isNotExpandSliderScrolling", "target", "isSliderCollapsed", "isSliderExpanded", "onDetachedFromWindow", "onLayout", "changed", TtmlNode.LEFT, TtmlNode.RIGHT, "bottom", "onNestedFling", "velocityX", "velocityY", "consumed", "onNestedPreFling", "onNestedPreScroll", "dx", "", "type", "onNestedScroll", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "onNestedScrollAccepted", "child", "axes", "onScrollHeader", "onScrollSlider", "onSizeChanged", "w", XHTMLElement.XPATH_PREFIX, "oldw", "oldh", "onStartNestedScroll", "onStopNestedScroll", "quickReturn", j.l, "refreshView", "scrollAroundSlider", "distance", "onEndListener", "Lkotlin/Function0;", "setOnRefreshListener", "Lkotlin/Function2;", "byPull", "isSliderExpand", "setRefreshOffset", "settleSlider", "slideExpandSlider", "sliderView", "stopNonTouchScrollingChild", "syncSliderWithHeader", "tryStopNonTouchNestedScroll", "gesture", "updateHeaderSliderForRefresh", "Companion", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class SlideLayout extends FrameLayout implements NestedScrollingParent2 {
    private static final int FLING_SLOP = 50;
    private static final int NESTED_SCROLL_TYPE_NON_TOUCH = 2;
    private static final int NESTED_SCROLL_TYPE_TOUCH = 1;
    private static final long SLIDER_DURATION = 400;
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
    public static final Companion Companion = new Companion(null);
    private static final Interpolator SLIDER_INTERPOLATOR = PathInterpolatorCompat.create(0.28f, 0.73f, 0.31f, 0.98f);

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    /* loaded from: classes7.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[SlideGesture.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = new int[SlideGesture.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$2 = new int[SlideGesture.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$3 = new int[SlideGesture.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$4 = new int[SlideGesture.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$5 = new int[SlideGesture.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$6 = new int[SlideGesture.values().length];

        static {
            $EnumSwitchMapping$0[SlideGesture.REFRESH.ordinal()] = 1;
            $EnumSwitchMapping$0[SlideGesture.SCROLL.ordinal()] = 2;
            $EnumSwitchMapping$0[SlideGesture.SLIDE.ordinal()] = 3;
            $EnumSwitchMapping$1[SlideGesture.REFRESH.ordinal()] = 1;
            $EnumSwitchMapping$1[SlideGesture.SCROLL.ordinal()] = 2;
            $EnumSwitchMapping$1[SlideGesture.SLIDE.ordinal()] = 3;
            $EnumSwitchMapping$2[SlideGesture.REFRESH.ordinal()] = 1;
            $EnumSwitchMapping$2[SlideGesture.SLIDE.ordinal()] = 2;
            $EnumSwitchMapping$3[SlideGesture.REFRESH.ordinal()] = 1;
            $EnumSwitchMapping$3[SlideGesture.SCROLL.ordinal()] = 2;
            $EnumSwitchMapping$3[SlideGesture.SLIDE.ordinal()] = 3;
            $EnumSwitchMapping$4[SlideGesture.REFRESH.ordinal()] = 1;
            $EnumSwitchMapping$4[SlideGesture.SCROLL.ordinal()] = 2;
            $EnumSwitchMapping$4[SlideGesture.SLIDE.ordinal()] = 3;
            $EnumSwitchMapping$5[SlideGesture.REFRESH.ordinal()] = 1;
            $EnumSwitchMapping$5[SlideGesture.SCROLL.ordinal()] = 2;
            $EnumSwitchMapping$5[SlideGesture.SLIDE.ordinal()] = 3;
            $EnumSwitchMapping$6[SlideGesture.SCROLL.ordinal()] = 1;
            $EnumSwitchMapping$6[SlideGesture.SLIDE.ordinal()] = 2;
        }
    }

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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroid/content/res/TypedArray;", "invoke"}, k = 3, mv = {1, 4, 0})
    /* renamed from: com.mhlw.library.slide.SlideLayout$1  reason: invalid class name */
    /* loaded from: classes8.dex */
    static final class AnonymousClass1 extends Lambda implements Function1<TypedArray, Unit> {
        AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
            invoke2(typedArray);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull TypedArray receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            SlideLayout.this.overlapDistance = receiver.getDimensionPixelSize(R.styleable.WidgetSlideLayout_widget_slide_overlay_distance, 0);
            SlideLayout.this.disableSliderRefresh = receiver.getBoolean(R.styleable.WidgetSlideLayout_widget_disable_slider_refresh, false);
        }
    }

    public /* synthetic */ SlideLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SlideLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.nestedHelper = new NestedScrollingParentHelper(this);
        this.refreshPresenter = new RefreshPresenter(new SlideLayout$refreshPresenter$1(this), new SlideLayout$refreshPresenter$2(this));
        int[] iArr = R.styleable.WidgetSlideLayout;
        Intrinsics.checkNotNullExpressionValue(iArr, "R.styleable.WidgetSlideLayout");
        WidgetExtensionsKt.useAttrs(this, attributeSet, iArr, new AnonymousClass1());
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.refreshPresenter.onContainerHeightReady(i2);
    }

    private final View headerTarget() {
        View view = this.headerTarget;
        if (view != null) {
            return view;
        }
        View findChildTypeHeader = SlideChildTypeKt.findChildTypeHeader(this);
        this.headerTarget = findChildTypeHeader;
        return findChildTypeHeader;
    }

    private final View headerView() {
        return getChildAt(0);
    }

    private final View sliderView() {
        return getChildAt(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View refreshView() {
        return getChildAt(2);
    }

    private final boolean canRefreshBySlider(View view, int i) {
        if (this.disableSliderRefresh || view == null) {
            return false;
        }
        return (SlideChildTypeKt.isSlideChildTypeSlider(view) && !view.canScrollVertically(-1)) && isSliderExpanded() && i < 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSliderExpanded() {
        int i = this.sliderTop;
        Integer headerMinHeight = headerMinHeight();
        return i == (headerMinHeight != null ? headerMinHeight.intValue() : 0);
    }

    private final Integer headerMinHeight() {
        View headerView = headerView();
        if (headerView != null) {
            return Integer.valueOf(headerView.getMinimumHeight());
        }
        return null;
    }

    private final Integer headerHeight() {
        int coerceAtLeast;
        View headerView = headerView();
        if (headerView == null) {
            return null;
        }
        coerceAtLeast = RangesKt___RangesKt.coerceAtLeast(headerView.getHeight() - this.overlapDistance, headerView.getMinimumHeight());
        return Integer.valueOf(coerceAtLeast);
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
        int coerceAtLeast;
        View headerView = headerView();
        if (headerView == null) {
            return null;
        }
        headerView.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
        coerceAtLeast = RangesKt___RangesKt.coerceAtLeast(headerView.getMeasuredHeight() - this.overlapDistance, headerView.getMinimumHeight());
        return Integer.valueOf(coerceAtLeast);
    }

    private final IntRange headerVisibleRange() {
        View headerView = headerView();
        if (headerView == null) {
            return null;
        }
        int top2 = headerView.getTop();
        Integer headerMinHeight = headerMinHeight();
        Intrinsics.checkNotNull(headerMinHeight);
        int intValue = top2 + headerMinHeight.intValue();
        int top3 = headerView.getTop();
        Integer headerHeight = headerHeight();
        Intrinsics.checkNotNull(headerHeight);
        return new IntRange(intValue, top3 + headerHeight.intValue());
    }

    static /* synthetic */ SlideGesture getGesture$default(SlideLayout slideLayout, View view, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            view = null;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return slideLayout.getGesture(view, i);
    }

    private final SlideGesture getGesture(View view, int i) {
        SlideGesture slideGesture;
        View headerTarget;
        boolean z = false;
        if (this.refreshPresenter.isVisible()) {
            slideGesture = SlideGesture.REFRESH;
        } else if (this.headerTop >= 0) {
            int i2 = this.sliderTop;
            Integer headerHeight = headerHeight();
            if (i2 >= (headerHeight != null ? headerHeight.intValue() : 0)) {
                SlideGesture slideGesture2 = null;
                boolean z2 = i < 0;
                View headerTarget2 = headerTarget();
                if (headerTarget2 != null) {
                    boolean canScrollVertically = headerTarget2.canScrollVertically(1);
                    boolean canScrollVertically2 = headerTarget2.canScrollVertically(-1);
                    if (!canScrollVertically) {
                        if (!(view != null && SlideChildTypeKt.isSlideChildTypeHeader(view) && canScrollVertically2 && z2)) {
                            if (canScrollVertically2 || !z2) {
                                slideGesture2 = SlideGesture.SCROLL;
                            } else {
                                slideGesture2 = SlideGesture.REFRESH;
                            }
                        }
                    }
                }
                if (slideGesture2 != null) {
                    slideGesture = slideGesture2;
                } else {
                    if (view != null) {
                        if ((SlideChildTypeKt.isSlideChildTypeHeader(view) && !view.canScrollVertically(-1)) && z2) {
                            slideGesture = SlideGesture.REFRESH;
                        }
                    }
                    slideGesture = SlideGesture.SLIDE;
                }
            } else if (canRefreshBySlider(view, i)) {
                slideGesture = SlideGesture.REFRESH;
            } else {
                slideGesture = SlideGesture.SLIDE;
            }
        } else if (canRefreshBySlider(view, i)) {
            slideGesture = SlideGesture.REFRESH;
        } else {
            slideGesture = SlideGesture.SCROLL;
        }
        SlideGesture slideGesture3 = this.lastGesture;
        if (slideGesture3 != slideGesture) {
            if (slideGesture3 != null) {
                int i3 = WhenMappings.$EnumSwitchMapping$0[slideGesture3.ordinal()];
                if (i3 == 1) {
                    this.sliderOffsetHeaderWhenRefresh = 0;
                } else if (i3 == 2) {
                    cancelHeaderAnimator();
                } else if (i3 == 3) {
                    cancelSliderAnimator();
                }
            }
            boolean z3 = slideGesture == SlideGesture.REFRESH;
            if (z3 && (isSliderExpanded() || ((headerTarget = headerTarget()) != null && !headerTarget.canScrollVertically(1)))) {
                this.sliderOffsetHeaderWhenRefresh = this.sliderTop - this.headerTop;
            }
            View headerView = headerView();
            if (headerView != null) {
                if (isSliderExpanded() && z3) {
                    z = true;
                }
                ViewKt.setInvisible(headerView, z);
            }
            this.lastGesture = slideGesture;
        }
        return slideGesture;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void changeHeaderTop$default(SlideLayout slideLayout, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        slideLayout.changeHeaderTop(i, z);
    }

    private final void changeHeaderTop(int i, boolean z) {
        int coerceIn;
        if (this.headerTop != i) {
            this.headerTop = i;
            Function1<? super Integer, Unit> function1 = this.onHeaderUpdateListener;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(this.headerTop));
            }
            dispatchHeaderVisibleRangeChange$default(this, false, 1, null);
        }
        View headerView = headerView();
        if (headerView != null) {
            headerView.offsetTopAndBottom(this.headerTop - headerView.getTop());
            if (!z) {
                int i2 = this.sliderTop;
                IntRange headerVisibleRange = headerVisibleRange();
                Intrinsics.checkNotNull(headerVisibleRange);
                coerceIn = RangesKt___RangesKt.coerceIn(i2, (ClosedRange<Integer>) headerVisibleRange);
                if (coerceIn != this.sliderTop) {
                    changeSliderTop$default(this, coerceIn, false, 2, null);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void changeSliderTop$default(SlideLayout slideLayout, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        slideLayout.changeSliderTop(i, z);
    }

    private final void changeSliderTop(int i, boolean z) {
        IntRange headerVisibleRange = headerVisibleRange();
        if (headerVisibleRange != null) {
            if (!z) {
                i = RangesKt___RangesKt.coerceIn(i, (ClosedRange<Integer>) headerVisibleRange);
            }
            if (this.sliderTop != i) {
                this.sliderTop = i;
                Function1<? super Integer, Unit> function1 = this.onSliderOffsetChangeListener;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(i));
                }
                dispatchHeaderVisibleRangeChange$default(this, false, 1, null);
                boolean isSliderExpanded = isSliderExpanded();
                if (this.sliderExpand != isSliderExpanded) {
                    this.sliderExpand = isSliderExpanded;
                    Function1<? super Boolean, Unit> function12 = this.onSliderExpandChangeListener;
                    if (function12 != null) {
                        function12.invoke(Boolean.valueOf(this.sliderExpand));
                    }
                }
            }
            View sliderView = sliderView();
            if (sliderView != null) {
                sliderView.offsetTopAndBottom(this.sliderTop - sliderView.getTop());
                sliderView.getViewTreeObserver().dispatchOnGlobalLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateHeaderSliderForRefresh() {
        int i;
        int height = this.headerTop + this.refreshPresenter.getHeight();
        Integer valueOf = Integer.valueOf(this.sliderOffsetHeaderWhenRefresh);
        if (!(valueOf.intValue() > 0)) {
            valueOf = null;
        }
        if (valueOf != null) {
            i = valueOf.intValue() + height;
        } else {
            i = this.sliderTop;
        }
        View headerView = headerView();
        if (headerView != null) {
            headerView.offsetTopAndBottom(height - headerView.getTop());
        }
        View sliderView = sliderView();
        if (sliderView != null) {
            sliderView.offsetTopAndBottom(i - sliderView.getTop());
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer headerHeight = headerHeight();
        super.onLayout(z, i, i2, i3, i4);
        this.refreshPresenter.onLayout();
        if (this.lastGesture == SlideGesture.REFRESH) {
            updateHeaderSliderForRefresh();
        } else if (!this.disableLayout) {
            changeHeaderTop$default(this, this.headerTop, false, 2, null);
            Integer headerHeight2 = headerHeight();
            if (this.lastGesture != SlideGesture.SCROLL || !(!Intrinsics.areEqual(headerHeight, headerHeight2))) {
                headerHeight2 = null;
            }
            changeSliderTop$default(this, headerHeight2 != null ? headerHeight2.intValue() : this.sliderTop, false, 2, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.refreshPresenter.onDetach();
        cancelHeaderAnimator();
        cancelSliderAnimator();
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean onStartNestedScroll(@NotNull View child, @NotNull View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        int i3 = WhenMappings.$EnumSwitchMapping$1[getGesture$default(this, target, 0, 2, null).ordinal()];
        if (i3 == 1) {
            this.refreshPresenter.onStartScroll();
        } else if (i3 == 2) {
            cancelHeaderAnimator();
        } else if (i3 == 3 && (SlideChildTypeKt.isSlideChildTypeBar(target) || isNotExpandSliderScrolling(target))) {
            cancelSliderAnimator();
        }
        this.sliderVelocityY = 0.0f;
        return (i & 2) > 0;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScrollAccepted(@NotNull View child, @NotNull View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        this.nestedHelper.onNestedScrollAccepted(child, target, i, i2);
        if (i2 == 0) {
            this.handlingScrollType = 1;
        } else if (i2 == 1) {
            this.handlingScrollType |= 2;
        }
        stopNonTouchScrollingChild();
        if (i2 == 1) {
            this.handlingNonTouchChildRef = new WeakReference<>(target);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onStopNestedScroll(@NotNull View target, int i) {
        View view;
        Intrinsics.checkNotNullParameter(target, "target");
        this.nestedHelper.onStopNestedScroll(target, i);
        boolean z = true;
        if (i == 0) {
            this.handlingScrollType &= -2;
        } else if (i == 1) {
            this.handlingScrollType &= -3;
        }
        if (this.handlingScrollType == 0) {
            int i2 = WhenMappings.$EnumSwitchMapping$2[getGesture$default(this, target, 0, 2, null).ordinal()];
            if (i2 == 1) {
                this.refreshPresenter.onStopScroll();
            } else if (i2 == 2) {
                if (Math.abs(this.sliderVelocityY) > 50) {
                    IntRange headerRange = headerRange();
                    if (headerRange != null) {
                        animateSlider(this.sliderVelocityY > ((float) 0) ? headerRange.getFirst() : headerRange.getLast());
                    }
                } else {
                    settleSlider();
                }
            }
        }
        WeakReference<View> weakReference = this.handlingNonTouchChildRef;
        if (weakReference != null && (view = weakReference.get()) != null) {
            if (i != 1 || !Intrinsics.areEqual(view, target)) {
                z = false;
            }
            if (!z) {
                view = null;
            }
            if (view != null) {
                this.handlingNonTouchChildRef = null;
            }
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedPreScroll(@NotNull View target, int i, int i2, @NotNull int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        SlideGesture gesture = getGesture(target, i2);
        while (i2 != 0) {
            int i4 = WhenMappings.$EnumSwitchMapping$3[gesture.ordinal()];
            int i5 = 0;
            if (i4 == 1) {
                i5 = this.refreshPresenter.onScroll(i2, i3);
            } else if (i4 == 2) {
                boolean z = i2 > 0 && SlideChildTypeKt.isSlideChildTypeSlider(target);
                boolean z2 = i2 < 0 && SlideChildTypeKt.isSlideChildTypeHeader(target);
                if (z || z2) {
                    i5 = onScrollHeader(i2);
                }
            } else if (i4 == 3 && isNotExpandSliderScrolling(target) && i3 == 0) {
                i5 = onScrollSlider(i2);
            }
            i2 -= i5;
            consumed[1] = consumed[1] + i5;
            SlideGesture gesture2 = getGesture(target, i2);
            if (gesture2 != gesture) {
                gesture = gesture2;
            } else {
                return;
            }
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScroll(@NotNull View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
        SlideGesture gesture = getGesture(target, i4);
        if (i5 != 1 || !tryStopNonTouchNestedScroll(gesture, target, i4)) {
            while (i4 != 0) {
                int i6 = 0;
                int i7 = WhenMappings.$EnumSwitchMapping$4[gesture.ordinal()];
                if (i7 == 1) {
                    i6 = this.refreshPresenter.onScroll(i4, i5);
                } else if (i7 == 2) {
                    i6 = onScrollHeader(i4);
                } else if (i7 == 3 && ((SlideChildTypeKt.isSlideChildTypeBar(target) || SlideChildTypeKt.isSlideChildTypeSlider(target)) && i5 == 0)) {
                    i6 = onScrollSlider(i4);
                }
                i4 -= i6;
                SlideGesture gesture2 = getGesture(target, i4);
                if (gesture2 != gesture) {
                    gesture = gesture2;
                } else {
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(@NotNull View target, float f, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (getGesture$default(this, target, 0, 2, null) != SlideGesture.SLIDE || !SlideChildTypeKt.isSlideChildTypeSlider(target)) {
            return false;
        }
        this.sliderVelocityY = f2;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(@NotNull View target, float f, float f2) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (getGesture$default(this, target, 0, 2, null) != SlideGesture.SLIDE || (!SlideChildTypeKt.isSlideChildTypeBar(target) && !isNotExpandSliderScrolling(target))) {
            return false;
        }
        this.sliderVelocityY = f2;
        return true;
    }

    private final void stopNonTouchScrollingChild() {
        View view;
        WeakReference<View> weakReference = this.handlingNonTouchChildRef;
        if (weakReference != null && (view = weakReference.get()) != null) {
            ViewCompat.stopNestedScroll(view, 1);
            this.handlingNonTouchChildRef = null;
        }
    }

    private final boolean isNotExpandSliderScrolling(View view) {
        return SlideChildTypeKt.isSlideChildTypeSlider(view) && !isSliderExpanded();
    }

    private final int onScrollHeader(int i) {
        int coerceIn;
        View headerView = headerView();
        if (headerView != null) {
            Integer headerHeight = headerHeight();
            Intrinsics.checkNotNull(headerHeight);
            if (!(headerHeight.intValue() > 0)) {
                headerView = null;
            }
            if (headerView != null) {
                int top2 = headerView.getTop() - i;
                Integer headerHeight2 = headerHeight();
                Intrinsics.checkNotNull(headerHeight2);
                int intValue = headerHeight2.intValue();
                Integer headerMinHeight = headerMinHeight();
                Intrinsics.checkNotNull(headerMinHeight);
                coerceIn = RangesKt___RangesKt.coerceIn(top2, -(intValue - headerMinHeight.intValue()), 0);
                int top3 = headerView.getTop() - coerceIn;
                changeHeaderTop$default(this, coerceIn, false, 2, null);
                syncSliderWithHeader();
                return top3;
            }
        }
        return 0;
    }

    private final int onScrollSlider(int i) {
        View sliderView;
        int coerceIn;
        IntRange headerRange = headerRange();
        if (headerRange == null) {
            return 0;
        }
        if (!(headerRange.getLast() > 0)) {
            headerRange = null;
        }
        if (headerRange == null || (sliderView = sliderView()) == null) {
            return 0;
        }
        coerceIn = RangesKt___RangesKt.coerceIn(sliderView.getTop() - i, (ClosedRange<Integer>) headerRange);
        int top2 = sliderView.getTop() - coerceIn;
        changeSliderTop$default(this, coerceIn, false, 2, null);
        return top2;
    }

    private final void settleSlider() {
        IntRange headerRange = headerRange();
        if (headerRange != null) {
            boolean z = true;
            if (!(headerRange.getLast() > 0)) {
                headerRange = null;
            }
            if (headerRange != null) {
                if (this.sliderTop >= headerRange.getLast() / 2) {
                    z = false;
                }
                animateSlider(z ? headerRange.getFirst() : headerRange.getLast());
            }
        }
    }

    private final void animateSlider(final int i) {
        View sliderView = sliderView();
        if (sliderView != null && i != sliderView.getTop()) {
            cancelSliderAnimator();
            ValueAnimator ofInt = ValueAnimator.ofInt(sliderView.getTop(), i);
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mhlw.library.slide.SlideLayout$animateSlider$$inlined$also$lambda$1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it2) {
                    Intrinsics.checkNotNullExpressionValue(it2, "it");
                    Object animatedValue = it2.getAnimatedValue();
                    if (animatedValue != null) {
                        SlideLayout.changeSliderTop$default(SlideLayout.this, ((Integer) animatedValue).intValue(), false, 2, null);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
            });
            ofInt.setInterpolator(SLIDER_INTERPOLATOR);
            Intrinsics.checkNotNullExpressionValue(ofInt, "this");
            ofInt.setDuration(SLIDER_DURATION);
            ofInt.start();
            Unit unit = Unit.INSTANCE;
            this.sliderAnimator = ofInt;
        }
    }

    private final void cancelSliderAnimator() {
        ValueAnimator valueAnimator = this.sliderAnimator;
        if (valueAnimator != null) {
            WidgetExtensionsKt.cancel(valueAnimator, true);
            this.sliderAnimator = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncSliderWithHeader() {
        View headerView = headerView();
        if (headerView != null) {
            changeSliderTop$default(this, headerView.getBottom(), false, 2, null);
        }
    }

    private final void animateHeader(final int i) {
        View headerView = headerView();
        if (headerView != null && i != headerView.getTop()) {
            cancelHeaderAnimator();
            ValueAnimator ofInt = ValueAnimator.ofInt(headerView.getTop(), i);
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mhlw.library.slide.SlideLayout$animateHeader$$inlined$also$lambda$1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it2) {
                    Intrinsics.checkNotNullExpressionValue(it2, "it");
                    Object animatedValue = it2.getAnimatedValue();
                    if (animatedValue != null) {
                        SlideLayout.changeHeaderTop$default(SlideLayout.this, ((Integer) animatedValue).intValue(), false, 2, null);
                        SlideLayout.this.syncSliderWithHeader();
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
            });
            ofInt.setInterpolator(SLIDER_INTERPOLATOR);
            Intrinsics.checkNotNullExpressionValue(ofInt, "this");
            ofInt.setDuration(SLIDER_DURATION);
            ofInt.start();
            Unit unit = Unit.INSTANCE;
            this.sliderAnimator = ofInt;
        }
    }

    private final void cancelHeaderAnimator() {
        ValueAnimator valueAnimator = this.headerAnimator;
        if (valueAnimator != null) {
            WidgetExtensionsKt.cancel(valueAnimator, true);
            this.headerAnimator = null;
        }
    }

    static /* synthetic */ void dispatchHeaderVisibleRangeChange$default(SlideLayout slideLayout, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        slideLayout.dispatchHeaderVisibleRangeChange(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
        if ((r3.getStart().intValue() == r1 && r3.getEndInclusive().intValue() == r0) != true) goto L_0x003e;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void dispatchHeaderVisibleRangeChange(boolean r7) {
        /*
            r6 = this;
            java.lang.Integer r0 = r6.headerHeight()
            if (r0 == 0) goto L_0x0054
            int r0 = r0.intValue()
            int r1 = r6.headerTop
            r2 = 0
            if (r1 >= 0) goto L_0x0011
            int r1 = -r1
            goto L_0x0012
        L_0x0011:
            r1 = 0
        L_0x0012:
            int r3 = r6.sliderTop
            int r4 = r6.headerTop
            int r3 = r3 - r4
            int r0 = kotlin.ranges.RangesKt.coerceAtMost(r3, r0)
            if (r1 >= 0) goto L_0x001e
            goto L_0x0054
        L_0x001e:
            if (r0 <= r1) goto L_0x0054
            kotlin.ranges.IntRange r3 = r6.headerVisibleRange
            r4 = 1
            if (r3 == 0) goto L_0x003e
            java.lang.Integer r5 = r3.getStart()
            int r5 = r5.intValue()
            if (r5 != r1) goto L_0x003b
            java.lang.Integer r3 = r3.getEndInclusive()
            int r3 = r3.intValue()
            if (r3 != r0) goto L_0x003b
            r3 = 1
            goto L_0x003c
        L_0x003b:
            r3 = 0
        L_0x003c:
            if (r3 == r4) goto L_0x003f
        L_0x003e:
            r2 = 1
        L_0x003f:
            if (r7 != 0) goto L_0x0043
            if (r2 == 0) goto L_0x0054
        L_0x0043:
            kotlin.ranges.IntRange r7 = new kotlin.ranges.IntRange
            r7.<init>(r1, r0)
            r6.headerVisibleRange = r7
            kotlin.jvm.functions.Function1<? super kotlin.ranges.IntRange, kotlin.Unit> r0 = r6.onHeaderVisibleRangeChangeListener
            if (r0 == 0) goto L_0x0054
            java.lang.Object r7 = r0.invoke(r7)
            kotlin.Unit r7 = (kotlin.Unit) r7
        L_0x0054:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mhlw.library.slide.SlideLayout.dispatchHeaderVisibleRangeChange(boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001e, code lost:
        if (r3.headerTop >= 0) goto L_0x0012;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0043, code lost:
        if (r4 <= (-(r6 - r2.intValue()))) goto L_0x0012;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean tryStopNonTouchNestedScroll(com.seven.movie.commonres.widget.floatView.slide.SlideGesture r4, android.view.View r5, int r6) {
        /*
            r3 = this;
            int[] r0 = com.mhlw.library.slide.SlideLayout.WhenMappings.$EnumSwitchMapping$5
            int r4 = r4.ordinal()
            r4 = r0[r4]
            r0 = 0
            r1 = 1
            if (r4 == r1) goto L_0x0046
            r2 = 2
            if (r4 == r2) goto L_0x001a
            r6 = 3
            if (r4 != r6) goto L_0x0014
        L_0x0012:
            r0 = 1
            goto L_0x004c
        L_0x0014:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L_0x001a:
            if (r6 >= 0) goto L_0x0021
            int r4 = r3.headerTop
            if (r4 < 0) goto L_0x004c
            goto L_0x0012
        L_0x0021:
            if (r6 <= 0) goto L_0x004c
            android.view.View r4 = r3.headerView()
            if (r4 == 0) goto L_0x004c
            int r4 = r3.headerTop
            java.lang.Integer r6 = r3.headerHeight()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            int r6 = r6.intValue()
            java.lang.Integer r2 = r3.headerMinHeight()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            int r2 = r2.intValue()
            int r6 = r6 - r2
            int r6 = -r6
            if (r4 > r6) goto L_0x004c
            goto L_0x0012
        L_0x0046:
            com.seven.movie.commonres.widget.floatView.slide.RefreshPresenter r4 = r3.refreshPresenter
            boolean r0 = r4.canStopNonTouch(r6)
        L_0x004c:
            if (r0 == 0) goto L_0x0051
            androidx.core.view.ViewCompat.stopNestedScroll(r5, r1)
        L_0x0051:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mhlw.library.slide.SlideLayout.tryStopNonTouchNestedScroll(com.seven.movie.commonres.widget.floatView.slide.SlideGesture, android.view.View, int):boolean");
    }

    public final void setOnRefreshListener(@NotNull Function2<? super Boolean, ? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.refreshPresenter.setOnRefreshListener(new SlideLayout$setOnRefreshListener$1(this, listener));
    }

    public final void finishRefresh() {
        this.refreshPresenter.finishRefresh();
    }

    public final void refresh() {
        this.refreshPresenter.refresh();
    }

    public final void doOnHeaderUpdate(@NotNull Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onHeaderUpdateListener = listener;
        listener.invoke(Integer.valueOf(this.headerTop));
    }

    public final void doOnSliderExpandChange(@NotNull Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onSliderExpandChangeListener = listener;
        listener.invoke(Boolean.valueOf(this.sliderExpand));
    }

    public final void doOnSliderOffsetChange(@NotNull Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onSliderOffsetChangeListener = listener;
    }

    public final void quickReturn() {
        Integer headerHeight;
        stopNonTouchScrollingChild();
        int i = WhenMappings.$EnumSwitchMapping$6[getGesture$default(this, null, 0, 3, null).ordinal()];
        if (i == 1) {
            animateHeader(0);
        } else if (i == 2 && (headerHeight = headerHeight()) != null) {
            animateSlider(headerHeight.intValue());
        }
    }

    public final void scrollAroundSlider(final int i, @NotNull final Function0<Unit> onEndListener) {
        Intrinsics.checkNotNullParameter(onEndListener, "onEndListener");
        cancelSliderAnimator();
        View sliderView = sliderView();
        if (sliderView != null) {
            int top2 = sliderView.getTop();
            ValueAnimator ofInt = ValueAnimator.ofInt(top2, top2 - i, top2);
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mhlw.library.slide.SlideLayout$scrollAroundSlider$$inlined$also$lambda$1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it2) {
                    Intrinsics.checkNotNullExpressionValue(it2, "it");
                    Object animatedValue = it2.getAnimatedValue();
                    if (animatedValue != null) {
                        SlideLayout.changeSliderTop$default(SlideLayout.this, ((Integer) animatedValue).intValue(), false, 2, null);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
            });
            ofInt.addListener(new Animator.AnimatorListener() { // from class: com.mhlw.library.slide.SlideLayout$scrollAroundSlider$$inlined$also$lambda$2
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(@NotNull Animator animator) {
                    Intrinsics.checkParameterIsNotNull(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(@NotNull Animator animator) {
                    Intrinsics.checkParameterIsNotNull(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(@NotNull Animator animator) {
                    Intrinsics.checkParameterIsNotNull(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(@NotNull Animator animator) {
                    Intrinsics.checkParameterIsNotNull(animator, "animator");
                    SlideLayout.this.disableLayout = true;
                }
            });
            final SlideLayout$scrollAroundSlider$$inlined$also$lambda$3 slideLayout$scrollAroundSlider$$inlined$also$lambda$3 = new SlideLayout$scrollAroundSlider$$inlined$also$lambda$3(this, i, onEndListener);
            ofInt.addListener(new Animator.AnimatorListener() { // from class: com.mhlw.library.slide.SlideLayout$$special$$inlined$doOnEnd$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(@NotNull Animator animator) {
                    Intrinsics.checkParameterIsNotNull(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(@NotNull Animator animator) {
                    Intrinsics.checkParameterIsNotNull(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(@NotNull Animator animator) {
                    Intrinsics.checkParameterIsNotNull(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(@NotNull Animator animator) {
                    Intrinsics.checkParameterIsNotNull(animator, "animator");
                    Function0.this.invoke();
                }
            });
            ofInt.addListener(new Animator.AnimatorListener() { // from class: com.mhlw.library.slide.SlideLayout$$special$$inlined$doOnCancel$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(@NotNull Animator animator) {
                    Intrinsics.checkParameterIsNotNull(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(@NotNull Animator animator) {
                    Intrinsics.checkParameterIsNotNull(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(@NotNull Animator animator) {
                    Intrinsics.checkParameterIsNotNull(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(@NotNull Animator animator) {
                    Intrinsics.checkParameterIsNotNull(animator, "animator");
                    Function0.this.invoke();
                }
            });
            Intrinsics.checkNotNullExpressionValue(ofInt, "this");
            ofInt.setInterpolator(SLIDER_INTERPOLATOR);
            ofInt.setDuration(1000L);
            ofInt.start();
            Unit unit = Unit.INSTANCE;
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
        Integer headerMeasureHeight = headerMeasureHeight();
        if (headerMeasureHeight != null) {
            int intValue = headerMeasureHeight.intValue();
            if (num != null) {
                int intValue2 = num.intValue();
                changeHeaderTop(-intValue2, true);
                intValue -= intValue2;
            }
            changeSliderTop(intValue, true);
        }
    }

    public final void expandSlider(boolean z) {
        Integer headerMinHeight = headerMinHeight();
        if (headerMinHeight != null) {
            int intValue = headerMinHeight.intValue();
            Integer headerMeasureHeight = headerMeasureHeight();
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
        Integer headerMinHeight;
        if (isSliderCollapsed() && (headerMinHeight = headerMinHeight()) != null) {
            animateSlider(headerMinHeight.intValue());
        }
    }

    public final boolean isSliderCollapsed() {
        if (getGesture$default(this, null, 0, 3, null) != SlideGesture.SLIDE) {
            return false;
        }
        Integer headerHeight = headerHeight();
        return headerHeight != null && headerHeight.intValue() == this.sliderTop;
    }

    public final void doOnHeaderVisibleRangeChange(@NotNull Function1<? super IntRange, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onHeaderVisibleRangeChangeListener = listener;
        dispatchHeaderVisibleRangeChange(true);
    }

    public final void setRefreshOffset(int i) {
        this.refreshPresenter.setOffset(i);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mhlw/library/slide/SlideLayout$Companion;", "", "()V", "FLING_SLOP", "", "NESTED_SCROLL_TYPE_NON_TOUCH", "NESTED_SCROLL_TYPE_TOUCH", "SLIDER_DURATION", "", "SLIDER_INTERPOLATOR", "Landroid/view/animation/Interpolator;", "kotlin.jvm.PlatformType", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
