package android.support.p036v7.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.support.p025v4.p029c.TraceCompat;
import android.support.p025v4.p033f.Preconditions;
import android.support.p025v4.view.AbsSavedState;
import android.support.p025v4.view.AccessibilityDelegateCompat;
import android.support.p025v4.view.NestedScrollingChild2;
import android.support.p025v4.view.NestedScrollingChildHelper;
import android.support.p025v4.view.ScrollingView;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.view.ViewConfigurationCompat;
import android.support.p025v4.view.p034a.AccessibilityEventCompat;
import android.support.p025v4.view.p034a.AccessibilityNodeInfoCompat;
import android.support.p025v4.widget.EdgeEffectCompat;
import android.support.p036v7.p043e.C0589a;
import android.support.p036v7.widget.AdapterHelper;
import android.support.p036v7.widget.ChildHelper;
import android.support.p036v7.widget.GapWorker;
import android.support.p036v7.widget.ViewBoundsCheck;
import android.support.p036v7.widget.ViewInfoStore;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import com.zhihu.matisse.filter.Filter;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: android.support.v7.widget.RecyclerView */
/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements NestedScrollingChild2, ScrollingView {
    static final boolean ALLOW_SIZE_IN_UNSPECIFIED_SPEC;
    static final boolean ALLOW_THREAD_GAP_WORK;
    static final boolean DEBUG = false;
    static final int DEFAULT_ORIENTATION = 1;
    static final boolean DISPATCH_TEMP_DETACH = false;
    private static final boolean FORCE_ABS_FOCUS_SEARCH_DIRECTION;
    static final boolean FORCE_INVALIDATE_DISPLAY_LIST;
    static final long FOREVER_NS = Long.MAX_VALUE;
    public static final int HORIZONTAL = 0;
    private static final boolean IGNORE_DETACHED_FOCUSED_CHILD;
    private static final int INVALID_POINTER = -1;
    public static final int INVALID_TYPE = -1;
    private static final Class<?>[] LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE;
    static final int MAX_SCROLL_DURATION = 2000;
    public static final long NO_ID = -1;
    public static final int NO_POSITION = -1;
    static final boolean POST_UPDATES_ON_ANIMATION;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    static final String TAG = "RecyclerView";
    public static final int TOUCH_SLOP_DEFAULT = 0;
    public static final int TOUCH_SLOP_PAGING = 1;
    static final String TRACE_BIND_VIEW_TAG = "RV OnBindView";
    static final String TRACE_CREATE_VIEW_TAG = "RV CreateView";
    private static final String TRACE_HANDLE_ADAPTER_UPDATES_TAG = "RV PartialInvalidate";
    static final String TRACE_NESTED_PREFETCH_TAG = "RV Nested Prefetch";
    private static final String TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG = "RV FullInvalidate";
    private static final String TRACE_ON_LAYOUT_TAG = "RV OnLayout";
    static final String TRACE_PREFETCH_TAG = "RV Prefetch";
    static final String TRACE_SCROLL_TAG = "RV Scroll";
    static final boolean VERBOSE_TRACING = false;
    public static final int VERTICAL = 1;
    static final Interpolator sQuinticInterpolator;
    RecyclerViewAccessibilityDelegate mAccessibilityDelegate;
    private final AccessibilityManager mAccessibilityManager;
    private AbstractC0666m mActiveOnItemTouchListener;
    AbstractC0647a mAdapter;
    AdapterHelper mAdapterHelper;
    boolean mAdapterUpdateDuringMeasure;
    private EdgeEffect mBottomGlow;
    private AbstractC0650d mChildDrawingOrderCallback;
    ChildHelper mChildHelper;
    boolean mClipToPadding;
    boolean mDataSetHasChangedAfterLayout;
    boolean mDispatchItemsChangedEvent;
    private int mDispatchScrollCounter;
    private int mEatenAccessibilityChangeFlags;
    private C0651e mEdgeEffectFactory;
    boolean mEnableFastScroller;
    boolean mFirstLayoutComplete;
    GapWorker mGapWorker;
    boolean mHasFixedSize;
    private boolean mIgnoreMotionEventTillDown;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private int mInterceptRequestLayoutDepth;
    boolean mIsAttached;
    AbstractC0652f mItemAnimator;
    private AbstractC0652f.AbstractC0654b mItemAnimatorListener;
    private Runnable mItemAnimatorRunner;
    final ArrayList<AbstractC0657h> mItemDecorations;
    boolean mItemsAddedOrRemoved;
    boolean mItemsChanged;
    private int mLastTouchX;
    private int mLastTouchY;
    AbstractC0658i mLayout;
    boolean mLayoutFrozen;
    private int mLayoutOrScrollCounter;
    boolean mLayoutWasDefered;
    private EdgeEffect mLeftGlow;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private final int[] mMinMaxLayoutPositions;
    private final int[] mNestedOffsets;
    private final C0672r mObserver;
    private List<AbstractC0664k> mOnChildAttachStateListeners;
    private AbstractC0665l mOnFlingListener;
    private final ArrayList<AbstractC0666m> mOnItemTouchListeners;
    final List<AbstractC0681x> mPendingAccessibilityImportanceChange;
    private C0673s mPendingSavedState;
    boolean mPostedAnimatorRunner;
    GapWorker.C0743a mPrefetchRegistry;
    private boolean mPreserveFocusAfterLayout;
    final C0670p mRecycler;
    AbstractC0671q mRecyclerListener;
    private EdgeEffect mRightGlow;
    private float mScaledHorizontalScrollFactor;
    private float mScaledVerticalScrollFactor;
    final int[] mScrollConsumed;
    private AbstractC0667n mScrollListener;
    private List<AbstractC0667n> mScrollListeners;
    private final int[] mScrollOffset;
    private int mScrollPointerId;
    private int mScrollState;
    final int[] mScrollStepConsumed;
    private NestedScrollingChildHelper mScrollingChildHelper;
    final C0678u mState;
    final Rect mTempRect;
    private final Rect mTempRect2;
    final RectF mTempRectF;
    private EdgeEffect mTopGlow;
    private int mTouchSlop;
    final Runnable mUpdateChildViewsRunnable;
    private VelocityTracker mVelocityTracker;
    final RunnableC0680w mViewFlinger;
    private final ViewInfoStore.AbstractC0775b mViewInfoProcessCallback;
    final ViewInfoStore mViewInfoStore;
    private static final int[] NESTED_SCROLLING_ATTRS = {16843830};
    private static final int[] CLIP_TO_PADDING_ATTR = {16842987};

    /* renamed from: android.support.v7.widget.RecyclerView$d */
    /* loaded from: classes.dex */
    public interface AbstractC0650d {
        /* renamed from: a */
        int m22760a(int i, int i2);
    }

    /* renamed from: android.support.v7.widget.RecyclerView$k */
    /* loaded from: classes.dex */
    public interface AbstractC0664k {
        /* renamed from: a */
        void mo3509a(View view);

        /* renamed from: b */
        void mo3508b(View view);
    }

    /* renamed from: android.support.v7.widget.RecyclerView$l */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0665l {
        /* renamed from: a */
        public abstract boolean mo3554a(int i, int i2);
    }

    /* renamed from: android.support.v7.widget.RecyclerView$m */
    /* loaded from: classes.dex */
    public interface AbstractC0666m {
        boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent);

        void onRequestDisallowInterceptTouchEvent(boolean z);

        void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent);
    }

    /* renamed from: android.support.v7.widget.RecyclerView$n */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0667n {
        /* renamed from: a */
        public void mo3541a(RecyclerView recyclerView, int i) {
        }

        /* renamed from: a */
        public void mo3540a(RecyclerView recyclerView, int i, int i2) {
        }
    }

    /* renamed from: android.support.v7.widget.RecyclerView$q */
    /* loaded from: classes.dex */
    public interface AbstractC0671q {
        /* renamed from: a */
        void m22686a(AbstractC0681x xVar);
    }

    /* renamed from: android.support.v7.widget.RecyclerView$v */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0679v {
        /* renamed from: a */
        public abstract View m22651a(C0670p pVar, int i, int i2);
    }

    public void onChildAttachedToWindow(View view) {
    }

    public void onChildDetachedFromWindow(View view) {
    }

    public void onScrollStateChanged(int i) {
    }

    public void onScrolled(int i, int i2) {
    }

    static {
        FORCE_INVALIDATE_DISPLAY_LIST = Build.VERSION.SDK_INT == 18 || Build.VERSION.SDK_INT == 19 || Build.VERSION.SDK_INT == 20;
        ALLOW_SIZE_IN_UNSPECIFIED_SPEC = Build.VERSION.SDK_INT >= 23;
        POST_UPDATES_ON_ANIMATION = Build.VERSION.SDK_INT >= 16;
        ALLOW_THREAD_GAP_WORK = Build.VERSION.SDK_INT >= 21;
        FORCE_ABS_FOCUS_SEARCH_DIRECTION = Build.VERSION.SDK_INT <= 15;
        IGNORE_DETACHED_FOCUSED_CHILD = Build.VERSION.SDK_INT <= 15;
        LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = new Class[]{Context.class, AttributeSet.class, Integer.TYPE, Integer.TYPE};
        sQuinticInterpolator = new Interpolator() { // from class: android.support.v7.widget.RecyclerView.3
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        };
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mObserver = new C0672r();
        this.mRecycler = new C0670p();
        this.mViewInfoStore = new ViewInfoStore();
        this.mUpdateChildViewsRunnable = new Runnable() { // from class: android.support.v7.widget.RecyclerView.1
            @Override // java.lang.Runnable
            public void run() {
                if (RecyclerView.this.mFirstLayoutComplete && !RecyclerView.this.isLayoutRequested()) {
                    if (!RecyclerView.this.mIsAttached) {
                        RecyclerView.this.requestLayout();
                    } else if (RecyclerView.this.mLayoutFrozen) {
                        RecyclerView.this.mLayoutWasDefered = true;
                    } else {
                        RecyclerView.this.consumePendingUpdateOperations();
                    }
                }
            }
        };
        this.mTempRect = new Rect();
        this.mTempRect2 = new Rect();
        this.mTempRectF = new RectF();
        this.mItemDecorations = new ArrayList<>();
        this.mOnItemTouchListeners = new ArrayList<>();
        this.mInterceptRequestLayoutDepth = 0;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        this.mLayoutOrScrollCounter = 0;
        this.mDispatchScrollCounter = 0;
        this.mEdgeEffectFactory = new C0651e();
        this.mItemAnimator = new DefaultItemAnimator();
        this.mScrollState = 0;
        this.mScrollPointerId = -1;
        this.mScaledHorizontalScrollFactor = Float.MIN_VALUE;
        this.mScaledVerticalScrollFactor = Float.MIN_VALUE;
        boolean z = true;
        this.mPreserveFocusAfterLayout = true;
        this.mViewFlinger = new RunnableC0680w();
        this.mPrefetchRegistry = ALLOW_THREAD_GAP_WORK ? new GapWorker.C0743a() : null;
        this.mState = new C0678u();
        this.mItemsAddedOrRemoved = false;
        this.mItemsChanged = false;
        this.mItemAnimatorListener = new C0656g();
        this.mPostedAnimatorRunner = false;
        this.mMinMaxLayoutPositions = new int[2];
        this.mScrollOffset = new int[2];
        this.mScrollConsumed = new int[2];
        this.mNestedOffsets = new int[2];
        this.mScrollStepConsumed = new int[2];
        this.mPendingAccessibilityImportanceChange = new ArrayList();
        this.mItemAnimatorRunner = new Runnable() { // from class: android.support.v7.widget.RecyclerView.2
            @Override // java.lang.Runnable
            public void run() {
                if (RecyclerView.this.mItemAnimator != null) {
                    RecyclerView.this.mItemAnimator.mo3220a();
                }
                RecyclerView.this.mPostedAnimatorRunner = false;
            }
        };
        this.mViewInfoProcessCallback = new ViewInfoStore.AbstractC0775b() { // from class: android.support.v7.widget.RecyclerView.4
            @Override // android.support.p036v7.widget.ViewInfoStore.AbstractC0775b
            /* renamed from: a */
            public void mo21896a(AbstractC0681x xVar, AbstractC0652f.C0655c cVar, AbstractC0652f.C0655c cVar2) {
                RecyclerView.this.mRecycler.m22701c(xVar);
                RecyclerView.this.animateDisappearance(xVar, cVar, cVar2);
            }

            @Override // android.support.p036v7.widget.ViewInfoStore.AbstractC0775b
            /* renamed from: b */
            public void mo21895b(AbstractC0681x xVar, AbstractC0652f.C0655c cVar, AbstractC0652f.C0655c cVar2) {
                RecyclerView.this.animateAppearance(xVar, cVar, cVar2);
            }

            @Override // android.support.p036v7.widget.ViewInfoStore.AbstractC0775b
            /* renamed from: c */
            public void mo21894c(AbstractC0681x xVar, AbstractC0652f.C0655c cVar, AbstractC0652f.C0655c cVar2) {
                xVar.setIsRecyclable(false);
                if (RecyclerView.this.mDataSetHasChangedAfterLayout) {
                    if (RecyclerView.this.mItemAnimator.mo22077a(xVar, xVar, cVar, cVar2)) {
                        RecyclerView.this.postAnimationRunner();
                    }
                } else if (RecyclerView.this.mItemAnimator.mo22073c(xVar, cVar, cVar2)) {
                    RecyclerView.this.postAnimationRunner();
                }
            }

            @Override // android.support.p036v7.widget.ViewInfoStore.AbstractC0775b
            /* renamed from: a */
            public void mo21897a(AbstractC0681x xVar) {
                RecyclerView.this.mLayout.removeAndRecycleView(xVar.itemView, RecyclerView.this.mRecycler);
            }
        };
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, CLIP_TO_PADDING_ATTR, i, 0);
            this.mClipToPadding = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
        } else {
            this.mClipToPadding = true;
        }
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mScaledHorizontalScrollFactor = ViewConfigurationCompat.m23638a(viewConfiguration, context);
        this.mScaledVerticalScrollFactor = ViewConfigurationCompat.m23637b(viewConfiguration, context);
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.mItemAnimator.m22757a(this.mItemAnimatorListener);
        initAdapterManager();
        initChildrenHelper();
        initAutofill();
        if (ViewCompat.m23673e(this) == 0) {
            ViewCompat.m23676c(this, 1);
        }
        this.mAccessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new RecyclerViewAccessibilityDelegate(this));
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C0589a.C0591b.RecyclerView, i, 0);
            String string = obtainStyledAttributes2.getString(C0589a.C0591b.RecyclerView_layoutManager);
            if (obtainStyledAttributes2.getInt(C0589a.C0591b.RecyclerView_android_descendantFocusability, -1) == -1) {
                setDescendantFocusability(NTLMConstants.FLAG_TARGET_TYPE_SHARE);
            }
            this.mEnableFastScroller = obtainStyledAttributes2.getBoolean(C0589a.C0591b.RecyclerView_fastScrollEnabled, false);
            if (this.mEnableFastScroller) {
                initFastScroller((StateListDrawable) obtainStyledAttributes2.getDrawable(C0589a.C0591b.RecyclerView_fastScrollVerticalThumbDrawable), obtainStyledAttributes2.getDrawable(C0589a.C0591b.RecyclerView_fastScrollVerticalTrackDrawable), (StateListDrawable) obtainStyledAttributes2.getDrawable(C0589a.C0591b.RecyclerView_fastScrollHorizontalThumbDrawable), obtainStyledAttributes2.getDrawable(C0589a.C0591b.RecyclerView_fastScrollHorizontalTrackDrawable));
            }
            obtainStyledAttributes2.recycle();
            createLayoutManager(context, string, attributeSet, i, 0);
            if (Build.VERSION.SDK_INT >= 21) {
                TypedArray obtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, NESTED_SCROLLING_ATTRS, i, 0);
                boolean z2 = obtainStyledAttributes3.getBoolean(0, true);
                obtainStyledAttributes3.recycle();
                z = z2;
            }
        } else {
            setDescendantFocusability(NTLMConstants.FLAG_TARGET_TYPE_SHARE);
        }
        setNestedScrollingEnabled(z);
    }

    String exceptionLabel() {
        return " " + super.toString() + ", adapter:" + this.mAdapter + ", layout:" + this.mLayout + ", context:" + getContext();
    }

    @SuppressLint({"InlinedApi"})
    private void initAutofill() {
        if (ViewCompat.m23701a(this) == 0) {
            ViewCompat.m23681b(this, 8);
        }
    }

    public RecyclerViewAccessibilityDelegate getCompatAccessibilityDelegate() {
        return this.mAccessibilityDelegate;
    }

    public void setAccessibilityDelegateCompat(RecyclerViewAccessibilityDelegate bbVar) {
        this.mAccessibilityDelegate = bbVar;
        ViewCompat.m23690a(this, this.mAccessibilityDelegate);
    }

    private void createLayoutManager(Context context, String str, AttributeSet attributeSet, int i, int i2) {
        ClassLoader classLoader;
        Constructor constructor;
        if (str != null) {
            String trim = str.trim();
            if (!trim.isEmpty()) {
                String fullClassName = getFullClassName(context, trim);
                try {
                    if (isInEditMode()) {
                        classLoader = getClass().getClassLoader();
                    } else {
                        classLoader = context.getClassLoader();
                    }
                    Class<? extends U> asSubclass = classLoader.loadClass(fullClassName).asSubclass(AbstractC0658i.class);
                    Object[] objArr = null;
                    try {
                        constructor = asSubclass.getConstructor(LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE);
                        objArr = new Object[]{context, attributeSet, Integer.valueOf(i), Integer.valueOf(i2)};
                    } catch (NoSuchMethodException e) {
                        try {
                            constructor = asSubclass.getConstructor(new Class[0]);
                        } catch (NoSuchMethodException e2) {
                            e2.initCause(e);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + fullClassName, e2);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((AbstractC0658i) constructor.newInstance(objArr));
                } catch (ClassCastException e3) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + fullClassName, e3);
                } catch (ClassNotFoundException e4) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + fullClassName, e4);
                } catch (IllegalAccessException e5) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + fullClassName, e5);
                } catch (InstantiationException e6) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + fullClassName, e6);
                } catch (InvocationTargetException e7) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + fullClassName, e7);
                }
            }
        }
    }

    private String getFullClassName(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        } else if (str.contains(".")) {
            return str;
        } else {
            return RecyclerView.class.getPackage().getName() + '.' + str;
        }
    }

    private void initChildrenHelper() {
        this.mChildHelper = new ChildHelper(new ChildHelper.AbstractC0722b() { // from class: android.support.v7.widget.RecyclerView.5
            @Override // android.support.p036v7.widget.ChildHelper.AbstractC0722b
            /* renamed from: a */
            public int mo22338a() {
                return RecyclerView.this.getChildCount();
            }

            @Override // android.support.p036v7.widget.ChildHelper.AbstractC0722b
            /* renamed from: a */
            public void mo22335a(View view, int i) {
                RecyclerView.this.addView(view, i);
                RecyclerView.this.dispatchChildAttached(view);
            }

            @Override // android.support.p036v7.widget.ChildHelper.AbstractC0722b
            /* renamed from: a */
            public int mo22336a(View view) {
                return RecyclerView.this.indexOfChild(view);
            }

            @Override // android.support.p036v7.widget.ChildHelper.AbstractC0722b
            /* renamed from: a */
            public void mo22337a(int i) {
                View childAt = RecyclerView.this.getChildAt(i);
                if (childAt != null) {
                    RecyclerView.this.dispatchChildDetached(childAt);
                    childAt.clearAnimation();
                }
                RecyclerView.this.removeViewAt(i);
            }

            @Override // android.support.p036v7.widget.ChildHelper.AbstractC0722b
            /* renamed from: b */
            public View mo22332b(int i) {
                return RecyclerView.this.getChildAt(i);
            }

            @Override // android.support.p036v7.widget.ChildHelper.AbstractC0722b
            /* renamed from: b */
            public void mo22333b() {
                int a = mo22338a();
                for (int i = 0; i < a; i++) {
                    View b = mo22332b(i);
                    RecyclerView.this.dispatchChildDetached(b);
                    b.clearAnimation();
                }
                RecyclerView.this.removeAllViews();
            }

            @Override // android.support.p036v7.widget.ChildHelper.AbstractC0722b
            /* renamed from: b */
            public AbstractC0681x mo22331b(View view) {
                return RecyclerView.getChildViewHolderInt(view);
            }

            @Override // android.support.p036v7.widget.ChildHelper.AbstractC0722b
            /* renamed from: a */
            public void mo22334a(View view, int i, ViewGroup.LayoutParams layoutParams) {
                AbstractC0681x childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
                if (childViewHolderInt != null) {
                    if (childViewHolderInt.isTmpDetached() || childViewHolderInt.shouldIgnore()) {
                        childViewHolderInt.clearTmpDetachFlag();
                    } else {
                        throw new IllegalArgumentException("Called attach on a child which is not detached: " + childViewHolderInt + RecyclerView.this.exceptionLabel());
                    }
                }
                RecyclerView.this.attachViewToParent(view, i, layoutParams);
            }

            @Override // android.support.p036v7.widget.ChildHelper.AbstractC0722b
            /* renamed from: c */
            public void mo22330c(int i) {
                AbstractC0681x childViewHolderInt;
                View b = mo22332b(i);
                if (!(b == null || (childViewHolderInt = RecyclerView.getChildViewHolderInt(b)) == null)) {
                    if (!childViewHolderInt.isTmpDetached() || childViewHolderInt.shouldIgnore()) {
                        childViewHolderInt.addFlags(256);
                    } else {
                        throw new IllegalArgumentException("called detach on an already detached child " + childViewHolderInt + RecyclerView.this.exceptionLabel());
                    }
                }
                RecyclerView.this.detachViewFromParent(i);
            }

            @Override // android.support.p036v7.widget.ChildHelper.AbstractC0722b
            /* renamed from: c */
            public void mo22329c(View view) {
                AbstractC0681x childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
                if (childViewHolderInt != null) {
                    childViewHolderInt.onEnteredHiddenState(RecyclerView.this);
                }
            }

            @Override // android.support.p036v7.widget.ChildHelper.AbstractC0722b
            /* renamed from: d */
            public void mo22328d(View view) {
                AbstractC0681x childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
                if (childViewHolderInt != null) {
                    childViewHolderInt.onLeftHiddenState(RecyclerView.this);
                }
            }
        });
    }

    void initAdapterManager() {
        this.mAdapterHelper = new AdapterHelper(new AdapterHelper.AbstractC0789a() { // from class: android.support.v7.widget.RecyclerView.6
            @Override // android.support.p036v7.widget.AdapterHelper.AbstractC0789a
            /* renamed from: a */
            public AbstractC0681x mo21808a(int i) {
                AbstractC0681x findViewHolderForPosition = RecyclerView.this.findViewHolderForPosition(i, true);
                if (findViewHolderForPosition != null && !RecyclerView.this.mChildHelper.m22355c(findViewHolderForPosition.itemView)) {
                    return findViewHolderForPosition;
                }
                return null;
            }

            @Override // android.support.p036v7.widget.AdapterHelper.AbstractC0789a
            /* renamed from: a */
            public void mo21807a(int i, int i2) {
                RecyclerView.this.offsetPositionRecordsForRemove(i, i2, true);
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.mItemsAddedOrRemoved = true;
                recyclerView.mState.f3557c += i2;
            }

            @Override // android.support.p036v7.widget.AdapterHelper.AbstractC0789a
            /* renamed from: b */
            public void mo21804b(int i, int i2) {
                RecyclerView.this.offsetPositionRecordsForRemove(i, i2, false);
                RecyclerView.this.mItemsAddedOrRemoved = true;
            }

            @Override // android.support.p036v7.widget.AdapterHelper.AbstractC0789a
            /* renamed from: a */
            public void mo21806a(int i, int i2, Object obj) {
                RecyclerView.this.viewRangeUpdate(i, i2, obj);
                RecyclerView.this.mItemsChanged = true;
            }

            @Override // android.support.p036v7.widget.AdapterHelper.AbstractC0789a
            /* renamed from: a */
            public void mo21805a(AdapterHelper.C0790b bVar) {
                m22769c(bVar);
            }

            /* renamed from: c */
            void m22769c(AdapterHelper.C0790b bVar) {
                int i = bVar.f4253a;
                if (i == 4) {
                    RecyclerView.this.mLayout.onItemsUpdated(RecyclerView.this, bVar.f4254b, bVar.f4256d, bVar.f4255c);
                } else if (i != 8) {
                    switch (i) {
                        case 1:
                            RecyclerView.this.mLayout.onItemsAdded(RecyclerView.this, bVar.f4254b, bVar.f4256d);
                            return;
                        case 2:
                            RecyclerView.this.mLayout.onItemsRemoved(RecyclerView.this, bVar.f4254b, bVar.f4256d);
                            return;
                        default:
                            return;
                    }
                } else {
                    RecyclerView.this.mLayout.onItemsMoved(RecyclerView.this, bVar.f4254b, bVar.f4256d, 1);
                }
            }

            @Override // android.support.p036v7.widget.AdapterHelper.AbstractC0789a
            /* renamed from: b */
            public void mo21803b(AdapterHelper.C0790b bVar) {
                m22769c(bVar);
            }

            @Override // android.support.p036v7.widget.AdapterHelper.AbstractC0789a
            /* renamed from: c */
            public void mo21802c(int i, int i2) {
                RecyclerView.this.offsetPositionRecordsForInsert(i, i2);
                RecyclerView.this.mItemsAddedOrRemoved = true;
            }

            @Override // android.support.p036v7.widget.AdapterHelper.AbstractC0789a
            /* renamed from: d */
            public void mo21801d(int i, int i2) {
                RecyclerView.this.offsetPositionRecordsForMove(i, i2);
                RecyclerView.this.mItemsAddedOrRemoved = true;
            }
        });
    }

    public void setHasFixedSize(boolean z) {
        this.mHasFixedSize = z;
    }

    public boolean hasFixedSize() {
        return this.mHasFixedSize;
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.mClipToPadding) {
            invalidateGlows();
        }
        this.mClipToPadding = z;
        super.setClipToPadding(z);
        if (this.mFirstLayoutComplete) {
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.mClipToPadding;
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        switch (i) {
            case 0:
                break;
            case 1:
                this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
                return;
            default:
                Log.w(TAG, "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
                break;
        }
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
    }

    public void swapAdapter(AbstractC0647a aVar, boolean z) {
        setLayoutFrozen(false);
        setAdapterInternal(aVar, true, z);
        processDataSetCompletelyChanged(true);
        requestLayout();
    }

    public void setAdapter(AbstractC0647a aVar) {
        setLayoutFrozen(false);
        setAdapterInternal(aVar, false, true);
        processDataSetCompletelyChanged(false);
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void removeAndRecycleViews() {
        AbstractC0652f fVar = this.mItemAnimator;
        if (fVar != null) {
            fVar.mo3199d();
        }
        AbstractC0658i iVar = this.mLayout;
        if (iVar != null) {
            iVar.removeAndRecycleAllViews(this.mRecycler);
            this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
        }
        this.mRecycler.m22725a();
    }

    private void setAdapterInternal(AbstractC0647a aVar, boolean z, boolean z2) {
        AbstractC0647a aVar2 = this.mAdapter;
        if (aVar2 != null) {
            aVar2.unregisterAdapterDataObserver(this.mObserver);
            this.mAdapter.onDetachedFromRecyclerView(this);
        }
        if (!z || z2) {
            removeAndRecycleViews();
        }
        this.mAdapterHelper.m21834a();
        AbstractC0647a aVar3 = this.mAdapter;
        this.mAdapter = aVar;
        if (aVar != null) {
            aVar.registerAdapterDataObserver(this.mObserver);
            aVar.onAttachedToRecyclerView(this);
        }
        AbstractC0658i iVar = this.mLayout;
        if (iVar != null) {
            iVar.onAdapterChanged(aVar3, this.mAdapter);
        }
        this.mRecycler.m22718a(aVar3, this.mAdapter, z);
        this.mState.f3560f = true;
    }

    public AbstractC0647a getAdapter() {
        return this.mAdapter;
    }

    public void setRecyclerListener(AbstractC0671q qVar) {
        this.mRecyclerListener = qVar;
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC0658i iVar = this.mLayout;
        if (iVar != null) {
            return iVar.getBaseline();
        }
        return super.getBaseline();
    }

    public void addOnChildAttachStateChangeListener(AbstractC0664k kVar) {
        if (this.mOnChildAttachStateListeners == null) {
            this.mOnChildAttachStateListeners = new ArrayList();
        }
        this.mOnChildAttachStateListeners.add(kVar);
    }

    public void removeOnChildAttachStateChangeListener(AbstractC0664k kVar) {
        List<AbstractC0664k> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            list.remove(kVar);
        }
    }

    public void clearOnChildAttachStateChangeListeners() {
        List<AbstractC0664k> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            list.clear();
        }
    }

    public void setLayoutManager(AbstractC0658i iVar) {
        if (iVar != this.mLayout) {
            stopScroll();
            if (this.mLayout != null) {
                AbstractC0652f fVar = this.mItemAnimator;
                if (fVar != null) {
                    fVar.mo3199d();
                }
                this.mLayout.removeAndRecycleAllViews(this.mRecycler);
                this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
                this.mRecycler.m22725a();
                if (this.mIsAttached) {
                    this.mLayout.dispatchDetachedFromWindow(this, this.mRecycler);
                }
                this.mLayout.setRecyclerView(null);
                this.mLayout = null;
            } else {
                this.mRecycler.m22725a();
            }
            this.mChildHelper.m22366a();
            this.mLayout = iVar;
            if (iVar != null) {
                if (iVar.mRecyclerView == null) {
                    this.mLayout.setRecyclerView(this);
                    if (this.mIsAttached) {
                        this.mLayout.dispatchAttachedToWindow(this);
                    }
                } else {
                    throw new IllegalArgumentException("LayoutManager " + iVar + " is already attached to a RecyclerView:" + iVar.mRecyclerView.exceptionLabel());
                }
            }
            this.mRecycler.m22710b();
            requestLayout();
        }
    }

    public void setOnFlingListener(AbstractC0665l lVar) {
        this.mOnFlingListener = lVar;
    }

    public AbstractC0665l getOnFlingListener() {
        return this.mOnFlingListener;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0673s sVar = new C0673s(super.onSaveInstanceState());
        C0673s sVar2 = this.mPendingSavedState;
        if (sVar2 != null) {
            sVar.m22680a(sVar2);
        } else {
            AbstractC0658i iVar = this.mLayout;
            if (iVar != null) {
                sVar.f3539a = iVar.onSaveInstanceState();
            } else {
                sVar.f3539a = null;
            }
        }
        return sVar;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0673s)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        this.mPendingSavedState = (C0673s) parcelable;
        super.onRestoreInstanceState(this.mPendingSavedState.m23825a());
        if (this.mLayout != null && this.mPendingSavedState.f3539a != null) {
            this.mLayout.onRestoreInstanceState(this.mPendingSavedState.f3539a);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    private void addAnimatingView(AbstractC0681x xVar) {
        View view = xVar.itemView;
        boolean z = view.getParent() == this;
        this.mRecycler.m22701c(getChildViewHolder(view));
        if (xVar.isTmpDetached()) {
            this.mChildHelper.m22363a(view, -1, view.getLayoutParams(), true);
        } else if (!z) {
            this.mChildHelper.m22361a(view, true);
        } else {
            this.mChildHelper.m22353d(view);
        }
    }

    boolean removeAnimatingView(View view) {
        startInterceptRequestLayout();
        boolean f = this.mChildHelper.m22349f(view);
        if (f) {
            AbstractC0681x childViewHolderInt = getChildViewHolderInt(view);
            this.mRecycler.m22701c(childViewHolderInt);
            this.mRecycler.m22706b(childViewHolderInt);
        }
        stopInterceptRequestLayout(!f);
        return f;
    }

    public AbstractC0658i getLayoutManager() {
        return this.mLayout;
    }

    public C0668o getRecycledViewPool() {
        return this.mRecycler.m22690g();
    }

    public void setRecycledViewPool(C0668o oVar) {
        this.mRecycler.m22717a(oVar);
    }

    public void setViewCacheExtension(AbstractC0679v vVar) {
        this.mRecycler.m22716a(vVar);
    }

    public void setItemViewCacheSize(int i) {
        this.mRecycler.m22724a(i);
    }

    public int getScrollState() {
        return this.mScrollState;
    }

    void setScrollState(int i) {
        if (i != this.mScrollState) {
            this.mScrollState = i;
            if (i != 2) {
                stopScrollersInternal();
            }
            dispatchOnScrollStateChanged(i);
        }
    }

    public void addItemDecoration(AbstractC0657h hVar, int i) {
        AbstractC0658i iVar = this.mLayout;
        if (iVar != null) {
            iVar.assertNotInLayoutOrScroll("Cannot add item decoration during a scroll  or layout");
        }
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i < 0) {
            this.mItemDecorations.add(hVar);
        } else {
            this.mItemDecorations.add(i, hVar);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void addItemDecoration(AbstractC0657h hVar) {
        addItemDecoration(hVar, -1);
    }

    public AbstractC0657h getItemDecorationAt(int i) {
        int itemDecorationCount = getItemDecorationCount();
        if (i >= 0 && i < itemDecorationCount) {
            return this.mItemDecorations.get(i);
        }
        throw new IndexOutOfBoundsException(i + " is an invalid index for size " + itemDecorationCount);
    }

    public int getItemDecorationCount() {
        return this.mItemDecorations.size();
    }

    public void removeItemDecorationAt(int i) {
        int itemDecorationCount = getItemDecorationCount();
        if (i < 0 || i >= itemDecorationCount) {
            throw new IndexOutOfBoundsException(i + " is an invalid index for size " + itemDecorationCount);
        }
        removeItemDecoration(getItemDecorationAt(i));
    }

    public void removeItemDecoration(AbstractC0657h hVar) {
        AbstractC0658i iVar = this.mLayout;
        if (iVar != null) {
            iVar.assertNotInLayoutOrScroll("Cannot remove item decoration during a scroll  or layout");
        }
        this.mItemDecorations.remove(hVar);
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void setChildDrawingOrderCallback(AbstractC0650d dVar) {
        if (dVar != this.mChildDrawingOrderCallback) {
            this.mChildDrawingOrderCallback = dVar;
            setChildrenDrawingOrderEnabled(this.mChildDrawingOrderCallback != null);
        }
    }

    @Deprecated
    public void setOnScrollListener(AbstractC0667n nVar) {
        this.mScrollListener = nVar;
    }

    public void addOnScrollListener(AbstractC0667n nVar) {
        if (this.mScrollListeners == null) {
            this.mScrollListeners = new ArrayList();
        }
        this.mScrollListeners.add(nVar);
    }

    public void removeOnScrollListener(AbstractC0667n nVar) {
        List<AbstractC0667n> list = this.mScrollListeners;
        if (list != null) {
            list.remove(nVar);
        }
    }

    public void clearOnScrollListeners() {
        List<AbstractC0667n> list = this.mScrollListeners;
        if (list != null) {
            list.clear();
        }
    }

    public void scrollToPosition(int i) {
        if (!this.mLayoutFrozen) {
            stopScroll();
            AbstractC0658i iVar = this.mLayout;
            if (iVar == null) {
                Log.e(TAG, "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
                return;
            }
            iVar.scrollToPosition(i);
            awakenScrollBars();
        }
    }

    void jumpToPositionForSmoothScroller(int i) {
        AbstractC0658i iVar = this.mLayout;
        if (iVar != null) {
            iVar.scrollToPosition(i);
            awakenScrollBars();
        }
    }

    public void smoothScrollToPosition(int i) {
        if (!this.mLayoutFrozen) {
            AbstractC0658i iVar = this.mLayout;
            if (iVar == null) {
                Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            } else {
                iVar.smoothScrollToPosition(this, this.mState, i);
            }
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        Log.w(TAG, "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        AbstractC0658i iVar = this.mLayout;
        if (iVar == null) {
            Log.e(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.mLayoutFrozen) {
            boolean canScrollHorizontally = iVar.canScrollHorizontally();
            boolean canScrollVertically = this.mLayout.canScrollVertically();
            if (canScrollHorizontally || canScrollVertically) {
                if (!canScrollHorizontally) {
                    i = 0;
                }
                if (!canScrollVertically) {
                    i2 = 0;
                }
                scrollByInternal(i, i2, null);
            }
        }
    }

    void scrollStep(int i, int i2, int[] iArr) {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        TraceCompat.m24471a(TRACE_SCROLL_TAG);
        fillRemainingScrollValues(this.mState);
        int scrollHorizontallyBy = i != 0 ? this.mLayout.scrollHorizontallyBy(i, this.mRecycler, this.mState) : 0;
        int scrollVerticallyBy = i2 != 0 ? this.mLayout.scrollVerticallyBy(i2, this.mRecycler, this.mState) : 0;
        TraceCompat.m24472a();
        repositionShadowingViews();
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        if (iArr != null) {
            iArr[0] = scrollHorizontallyBy;
            iArr[1] = scrollVerticallyBy;
        }
    }

    void consumePendingUpdateOperations() {
        if (!this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout) {
            TraceCompat.m24471a(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
            dispatchLayout();
            TraceCompat.m24472a();
        } else if (this.mAdapterHelper.m21817d()) {
            if (this.mAdapterHelper.m21833a(4) && !this.mAdapterHelper.m21833a(11)) {
                TraceCompat.m24471a(TRACE_HANDLE_ADAPTER_UPDATES_TAG);
                startInterceptRequestLayout();
                onEnterLayoutOrScroll();
                this.mAdapterHelper.m21825b();
                if (!this.mLayoutWasDefered) {
                    if (hasUpdatedView()) {
                        dispatchLayout();
                    } else {
                        this.mAdapterHelper.m21821c();
                    }
                }
                stopInterceptRequestLayout(true);
                onExitLayoutOrScroll();
                TraceCompat.m24472a();
            } else if (this.mAdapterHelper.m21817d()) {
                TraceCompat.m24471a(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
                dispatchLayout();
                TraceCompat.m24472a();
            }
        }
    }

    private boolean hasUpdatedView() {
        int b = this.mChildHelper.m22360b();
        for (int i = 0; i < b; i++) {
            AbstractC0681x childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22359b(i));
            if (!(childViewHolderInt == null || childViewHolderInt.shouldIgnore() || !childViewHolderInt.isUpdated())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x009b, code lost:
        if (r0 != 0) goto L_0x00a0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    boolean scrollByInternal(int r19, int r20, android.view.MotionEvent r21) {
        /*
            r18 = this;
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            r18.consumePendingUpdateOperations()
            android.support.v7.widget.RecyclerView$a r0 = r7.mAdapter
            r11 = 1
            r12 = 0
            if (r0 == 0) goto L_0x0025
            int[] r0 = r7.mScrollStepConsumed
            r7.scrollStep(r8, r9, r0)
            int[] r0 = r7.mScrollStepConsumed
            r1 = r0[r12]
            r0 = r0[r11]
            int r2 = r8 - r1
            int r3 = r9 - r0
            r6 = r0
            r15 = r1
            r13 = r2
            r14 = r3
            goto L_0x0029
        L_0x0025:
            r6 = 0
            r13 = 0
            r14 = 0
            r15 = 0
        L_0x0029:
            java.util.ArrayList<android.support.v7.widget.RecyclerView$h> r0 = r7.mItemDecorations
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x0034
            r18.invalidate()
        L_0x0034:
            int[] r5 = r7.mScrollOffset
            r16 = 0
            r0 = r18
            r1 = r15
            r2 = r6
            r3 = r13
            r4 = r14
            r17 = r6
            r6 = r16
            boolean r0 = r0.dispatchNestedScroll(r1, r2, r3, r4, r5, r6)
            if (r0 == 0) goto L_0x0076
            int r0 = r7.mLastTouchX
            int[] r1 = r7.mScrollOffset
            r2 = r1[r12]
            int r0 = r0 - r2
            r7.mLastTouchX = r0
            int r0 = r7.mLastTouchY
            r2 = r1[r11]
            int r0 = r0 - r2
            r7.mLastTouchY = r0
            if (r10 == 0) goto L_0x0063
            r0 = r1[r12]
            float r0 = (float) r0
            r1 = r1[r11]
            float r1 = (float) r1
            r10.offsetLocation(r0, r1)
        L_0x0063:
            int[] r0 = r7.mNestedOffsets
            r1 = r0[r12]
            int[] r2 = r7.mScrollOffset
            r3 = r2[r12]
            int r1 = r1 + r3
            r0[r12] = r1
            r1 = r0[r11]
            r2 = r2[r11]
            int r1 = r1 + r2
            r0[r11] = r1
            goto L_0x0097
        L_0x0076:
            int r0 = r18.getOverScrollMode()
            r1 = 2
            if (r0 == r1) goto L_0x0097
            if (r10 == 0) goto L_0x0094
            r0 = 8194(0x2002, float:1.1482E-41)
            boolean r0 = android.support.p025v4.view.MotionEventCompat.m23732a(r10, r0)
            if (r0 != 0) goto L_0x0094
            float r0 = r21.getX()
            float r1 = (float) r13
            float r2 = r21.getY()
            float r3 = (float) r14
            r7.pullGlows(r0, r1, r2, r3)
        L_0x0094:
            r18.considerReleasingGlowsOnScroll(r19, r20)
        L_0x0097:
            if (r15 != 0) goto L_0x009e
            r0 = r17
            if (r0 == 0) goto L_0x00a3
            goto L_0x00a0
        L_0x009e:
            r0 = r17
        L_0x00a0:
            r7.dispatchOnScrolled(r15, r0)
        L_0x00a3:
            boolean r1 = r18.awakenScrollBars()
            if (r1 != 0) goto L_0x00ac
            r18.invalidate()
        L_0x00ac:
            if (r15 != 0) goto L_0x00b0
            if (r0 == 0) goto L_0x00b1
        L_0x00b0:
            r12 = 1
        L_0x00b1:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.widget.RecyclerView.scrollByInternal(int, int, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        AbstractC0658i iVar = this.mLayout;
        if (iVar != null && iVar.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollOffset(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        AbstractC0658i iVar = this.mLayout;
        if (iVar != null && iVar.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollExtent(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        AbstractC0658i iVar = this.mLayout;
        if (iVar != null && iVar.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollRange(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        AbstractC0658i iVar = this.mLayout;
        if (iVar != null && iVar.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollOffset(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        AbstractC0658i iVar = this.mLayout;
        if (iVar != null && iVar.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollExtent(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        AbstractC0658i iVar = this.mLayout;
        if (iVar != null && iVar.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollRange(this.mState);
        }
        return 0;
    }

    void startInterceptRequestLayout() {
        this.mInterceptRequestLayoutDepth++;
        if (this.mInterceptRequestLayoutDepth == 1 && !this.mLayoutFrozen) {
            this.mLayoutWasDefered = false;
        }
    }

    void stopInterceptRequestLayout(boolean z) {
        if (this.mInterceptRequestLayoutDepth < 1) {
            this.mInterceptRequestLayoutDepth = 1;
        }
        if (!z && !this.mLayoutFrozen) {
            this.mLayoutWasDefered = false;
        }
        if (this.mInterceptRequestLayoutDepth == 1) {
            if (z && this.mLayoutWasDefered && !this.mLayoutFrozen && this.mLayout != null && this.mAdapter != null) {
                dispatchLayout();
            }
            if (!this.mLayoutFrozen) {
                this.mLayoutWasDefered = false;
            }
        }
        this.mInterceptRequestLayoutDepth--;
    }

    public void setLayoutFrozen(boolean z) {
        if (z != this.mLayoutFrozen) {
            assertNotInLayoutOrScroll("Do not setLayoutFrozen in layout or scroll");
            if (!z) {
                this.mLayoutFrozen = false;
                if (!(!this.mLayoutWasDefered || this.mLayout == null || this.mAdapter == null)) {
                    requestLayout();
                }
                this.mLayoutWasDefered = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.mLayoutFrozen = true;
            this.mIgnoreMotionEventTillDown = true;
            stopScroll();
        }
    }

    public boolean isLayoutFrozen() {
        return this.mLayoutFrozen;
    }

    public void smoothScrollBy(int i, int i2) {
        smoothScrollBy(i, i2, null);
    }

    public void smoothScrollBy(int i, int i2, Interpolator interpolator) {
        AbstractC0658i iVar = this.mLayout;
        if (iVar == null) {
            Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.mLayoutFrozen) {
            if (!iVar.canScrollHorizontally()) {
                i = 0;
            }
            if (!this.mLayout.canScrollVertically()) {
                i2 = 0;
            }
            if (i != 0 || i2 != 0) {
                this.mViewFlinger.m22644a(i, i2, interpolator);
            }
        }
    }

    public boolean fling(int i, int i2) {
        AbstractC0658i iVar = this.mLayout;
        int i3 = 0;
        if (iVar == null) {
            Log.e(TAG, "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        } else if (this.mLayoutFrozen) {
            return false;
        } else {
            boolean canScrollHorizontally = iVar.canScrollHorizontally();
            boolean canScrollVertically = this.mLayout.canScrollVertically();
            if (!canScrollHorizontally || Math.abs(i) < this.mMinFlingVelocity) {
                i = 0;
            }
            if (!canScrollVertically || Math.abs(i2) < this.mMinFlingVelocity) {
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return false;
            }
            float f = i;
            float f2 = i2;
            if (!dispatchNestedPreFling(f, f2)) {
                boolean z = canScrollHorizontally || canScrollVertically;
                dispatchNestedFling(f, f2, z);
                AbstractC0665l lVar = this.mOnFlingListener;
                if (lVar != null && lVar.mo3554a(i, i2)) {
                    return true;
                }
                if (z) {
                    if (canScrollHorizontally) {
                        i3 = 1;
                    }
                    if (canScrollVertically) {
                        i3 |= 2;
                    }
                    startNestedScroll(i3, 1);
                    int i4 = this.mMaxFlingVelocity;
                    int max = Math.max(-i4, Math.min(i, i4));
                    int i5 = this.mMaxFlingVelocity;
                    this.mViewFlinger.m22648a(max, Math.max(-i5, Math.min(i2, i5)));
                    return true;
                }
            }
            return false;
        }
    }

    public void stopScroll() {
        setScrollState(0);
        stopScrollersInternal();
    }

    private void stopScrollersInternal() {
        this.mViewFlinger.m22643b();
        AbstractC0658i iVar = this.mLayout;
        if (iVar != null) {
            iVar.stopSmoothScroller();
        }
    }

    public int getMinFlingVelocity() {
        return this.mMinFlingVelocity;
    }

    public int getMaxFlingVelocity() {
        return this.mMaxFlingVelocity;
    }

    private void pullGlows(float f, float f2, float f3, float f4) {
        boolean z = true;
        if (f2 < 0.0f) {
            ensureLeftGlow();
            EdgeEffectCompat.m23481a(this.mLeftGlow, (-f2) / getWidth(), 1.0f - (f3 / getHeight()));
            z = true;
        } else if (f2 > 0.0f) {
            ensureRightGlow();
            EdgeEffectCompat.m23481a(this.mRightGlow, f2 / getWidth(), f3 / getHeight());
            z = true;
        } else {
            z = false;
        }
        if (f4 < 0.0f) {
            ensureTopGlow();
            EdgeEffectCompat.m23481a(this.mTopGlow, (-f4) / getHeight(), f / getWidth());
        } else if (f4 > 0.0f) {
            ensureBottomGlow();
            EdgeEffectCompat.m23481a(this.mBottomGlow, f4 / getHeight(), 1.0f - (f / getWidth()));
        }
        if (z || f2 != 0.0f || f4 != 0.0f) {
            ViewCompat.m23675d(this);
        }
    }

    private void releaseGlows() {
        boolean z;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = this.mLeftGlow.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.mTopGlow;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mRightGlow;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z |= this.mBottomGlow.isFinished();
        }
        if (z) {
            ViewCompat.m23675d(this);
        }
    }

    void considerReleasingGlowsOnScroll(int i, int i2) {
        boolean z;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            z = false;
        } else {
            this.mLeftGlow.onRelease();
            z = this.mLeftGlow.isFinished();
        }
        EdgeEffect edgeEffect2 = this.mRightGlow;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.mRightGlow.onRelease();
            z |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.mTopGlow.onRelease();
            z |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.mBottomGlow.onRelease();
            z |= this.mBottomGlow.isFinished();
        }
        if (z) {
            ViewCompat.m23675d(this);
        }
    }

    void absorbGlows(int i, int i2) {
        if (i < 0) {
            ensureLeftGlow();
            this.mLeftGlow.onAbsorb(-i);
        } else if (i > 0) {
            ensureRightGlow();
            this.mRightGlow.onAbsorb(i);
        }
        if (i2 < 0) {
            ensureTopGlow();
            this.mTopGlow.onAbsorb(-i2);
        } else if (i2 > 0) {
            ensureBottomGlow();
            this.mBottomGlow.onAbsorb(i2);
        }
        if (i != 0 || i2 != 0) {
            ViewCompat.m23675d(this);
        }
    }

    void ensureLeftGlow() {
        if (this.mLeftGlow == null) {
            this.mLeftGlow = this.mEdgeEffectFactory.m22759a(this, 0);
            if (this.mClipToPadding) {
                this.mLeftGlow.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            } else {
                this.mLeftGlow.setSize(getMeasuredHeight(), getMeasuredWidth());
            }
        }
    }

    void ensureRightGlow() {
        if (this.mRightGlow == null) {
            this.mRightGlow = this.mEdgeEffectFactory.m22759a(this, 2);
            if (this.mClipToPadding) {
                this.mRightGlow.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            } else {
                this.mRightGlow.setSize(getMeasuredHeight(), getMeasuredWidth());
            }
        }
    }

    void ensureTopGlow() {
        if (this.mTopGlow == null) {
            this.mTopGlow = this.mEdgeEffectFactory.m22759a(this, 1);
            if (this.mClipToPadding) {
                this.mTopGlow.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            } else {
                this.mTopGlow.setSize(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    void ensureBottomGlow() {
        if (this.mBottomGlow == null) {
            this.mBottomGlow = this.mEdgeEffectFactory.m22759a(this, 3);
            if (this.mClipToPadding) {
                this.mBottomGlow.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            } else {
                this.mBottomGlow.setSize(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    void invalidateGlows() {
        this.mBottomGlow = null;
        this.mTopGlow = null;
        this.mRightGlow = null;
        this.mLeftGlow = null;
    }

    public void setEdgeEffectFactory(C0651e eVar) {
        Preconditions.m24265a(eVar);
        this.mEdgeEffectFactory = eVar;
        invalidateGlows();
    }

    public C0651e getEdgeEffectFactory() {
        return this.mEdgeEffectFactory;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i) {
        View view2;
        boolean z;
        View onInterceptFocusSearch = this.mLayout.onInterceptFocusSearch(view, i);
        if (onInterceptFocusSearch != null) {
            return onInterceptFocusSearch;
        }
        boolean z2 = this.mAdapter != null && this.mLayout != null && !isComputingLayout() && !this.mLayoutFrozen;
        FocusFinder instance = FocusFinder.getInstance();
        if (!z2 || !(i == 2 || i == 1)) {
            View findNextFocus = instance.findNextFocus(this, view, i);
            if (findNextFocus != null || !z2) {
                view2 = findNextFocus;
            } else {
                consumePendingUpdateOperations();
                if (findContainingItemView(view) == null) {
                    return null;
                }
                startInterceptRequestLayout();
                view2 = this.mLayout.onFocusSearchFailed(view, i, this.mRecycler, this.mState);
                stopInterceptRequestLayout(false);
            }
        } else {
            if (this.mLayout.canScrollVertically()) {
                int i2 = i == 2 ? 130 : 33;
                z = instance.findNextFocus(this, view, i2) == null;
                if (FORCE_ABS_FOCUS_SEARCH_DIRECTION) {
                    i = i2;
                }
            } else {
                z = false;
            }
            if (!z && this.mLayout.canScrollHorizontally()) {
                int i3 = (this.mLayout.getLayoutDirection() == 1) ^ (i == 2) ? 66 : 17;
                z = instance.findNextFocus(this, view, i3) == null;
                if (FORCE_ABS_FOCUS_SEARCH_DIRECTION) {
                    i = i3;
                }
            }
            if (z) {
                consumePendingUpdateOperations();
                if (findContainingItemView(view) == null) {
                    return null;
                }
                startInterceptRequestLayout();
                this.mLayout.onFocusSearchFailed(view, i, this.mRecycler, this.mState);
                stopInterceptRequestLayout(false);
            }
            view2 = instance.findNextFocus(this, view, i);
        }
        if (view2 == null || view2.hasFocusable()) {
            return isPreferredNextFocus(view, view2, i) ? view2 : super.focusSearch(view, i);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i);
        }
        requestChildOnScreen(view2, null);
        return view;
    }

    private boolean isPreferredNextFocus(View view, View view2, int i) {
        int i2;
        if (view2 == null || view2 == this || findContainingItemView(view2) == null) {
            return false;
        }
        if (view == null || findContainingItemView(view) == null) {
            return true;
        }
        this.mTempRect.set(0, 0, view.getWidth(), view.getHeight());
        this.mTempRect2.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.mTempRect);
        offsetDescendantRectToMyCoords(view2, this.mTempRect2);
        char c = 65535;
        int i3 = this.mLayout.getLayoutDirection() == 1 ? -1 : 1;
        if ((this.mTempRect.left < this.mTempRect2.left || this.mTempRect.right <= this.mTempRect2.left) && this.mTempRect.right < this.mTempRect2.right) {
            i2 = 1;
        } else {
            i2 = ((this.mTempRect.right > this.mTempRect2.right || this.mTempRect.left >= this.mTempRect2.right) && this.mTempRect.left > this.mTempRect2.left) ? -1 : 0;
        }
        if ((this.mTempRect.top < this.mTempRect2.top || this.mTempRect.bottom <= this.mTempRect2.top) && this.mTempRect.bottom < this.mTempRect2.bottom) {
            c = 1;
        } else if ((this.mTempRect.bottom <= this.mTempRect2.bottom && this.mTempRect.top < this.mTempRect2.bottom) || this.mTempRect.top <= this.mTempRect2.top) {
            c = 0;
        }
        if (i == 17) {
            return i2 < 0;
        }
        if (i == 33) {
            return c < 0;
        }
        if (i == 66) {
            return i2 > 0;
        }
        if (i == 130) {
            return c > 0;
        }
        switch (i) {
            case 1:
                return c < 0 || (c == 0 && i2 * i3 <= 0);
            case 2:
                return c > 0 || (c == 0 && i2 * i3 >= 0);
            default:
                throw new IllegalArgumentException("Invalid direction: " + i + exceptionLabel());
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.mLayout.onRequestChildFocus(this, this.mState, view, view2) && view2 != null) {
            requestChildOnScreen(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    private void requestChildOnScreen(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.mTempRect.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C0663j) {
            C0663j jVar = (C0663j) layoutParams;
            if (!jVar.f3521e) {
                Rect rect = jVar.f3520d;
                this.mTempRect.left -= rect.left;
                this.mTempRect.right += rect.right;
                this.mTempRect.top -= rect.top;
                this.mTempRect.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.mTempRect);
            offsetRectIntoDescendantCoords(view, this.mTempRect);
        }
        this.mLayout.requestChildRectangleOnScreen(this, view, this.mTempRect, !this.mFirstLayoutComplete, view2 == null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.mLayout.requestChildRectangleOnScreen(this, view, rect, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        AbstractC0658i iVar = this.mLayout;
        if (iVar == null || !iVar.onAddFocusables(this, arrayList, i, i2)) {
            super.addFocusables(arrayList, i, i2);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (isComputingLayout()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
        if (r0 >= 30.0f) goto L_0x0054;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAttachedToWindow() {
        /*
            r4 = this;
            super.onAttachedToWindow()
            r0 = 0
            r4.mLayoutOrScrollCounter = r0
            r1 = 1
            r4.mIsAttached = r1
            boolean r2 = r4.mFirstLayoutComplete
            if (r2 == 0) goto L_0x0014
            boolean r2 = r4.isLayoutRequested()
            if (r2 != 0) goto L_0x0014
            goto L_0x0015
        L_0x0014:
            r1 = 0
        L_0x0015:
            r4.mFirstLayoutComplete = r1
            android.support.v7.widget.RecyclerView$i r1 = r4.mLayout
            if (r1 == 0) goto L_0x001e
            r1.dispatchAttachedToWindow(r4)
        L_0x001e:
            r4.mPostedAnimatorRunner = r0
            boolean r0 = android.support.p036v7.widget.RecyclerView.ALLOW_THREAD_GAP_WORK
            if (r0 == 0) goto L_0x0069
            java.lang.ThreadLocal<android.support.v7.widget.aq> r0 = android.support.p036v7.widget.GapWorker.f3917a
            java.lang.Object r0 = r0.get()
            android.support.v7.widget.aq r0 = (android.support.p036v7.widget.GapWorker) r0
            r4.mGapWorker = r0
            android.support.v7.widget.aq r0 = r4.mGapWorker
            if (r0 != 0) goto L_0x0064
            android.support.v7.widget.aq r0 = new android.support.v7.widget.aq
            r0.<init>()
            r4.mGapWorker = r0
            android.view.Display r0 = android.support.p025v4.view.ViewCompat.m23704B(r4)
            r1 = 1114636288(0x42700000, float:60.0)
            boolean r2 = r4.isInEditMode()
            if (r2 != 0) goto L_0x0052
            if (r0 == 0) goto L_0x0052
            float r0 = r0.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L_0x0052
            goto L_0x0054
        L_0x0052:
            r0 = 1114636288(0x42700000, float:60.0)
        L_0x0054:
            android.support.v7.widget.aq r1 = r4.mGapWorker
            r2 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r2 = r2 / r0
            long r2 = (long) r2
            r1.f3921d = r2
            java.lang.ThreadLocal<android.support.v7.widget.aq> r0 = android.support.p036v7.widget.GapWorker.f3917a
            android.support.v7.widget.aq r1 = r4.mGapWorker
            r0.set(r1)
        L_0x0064:
            android.support.v7.widget.aq r0 = r4.mGapWorker
            r0.m22258a(r4)
        L_0x0069:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.widget.RecyclerView.onAttachedToWindow():void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        GapWorker aqVar;
        super.onDetachedFromWindow();
        AbstractC0652f fVar = this.mItemAnimator;
        if (fVar != null) {
            fVar.mo3199d();
        }
        stopScroll();
        this.mIsAttached = false;
        AbstractC0658i iVar = this.mLayout;
        if (iVar != null) {
            iVar.dispatchDetachedFromWindow(this, this.mRecycler);
        }
        this.mPendingAccessibilityImportanceChange.clear();
        removeCallbacks(this.mItemAnimatorRunner);
        this.mViewInfoStore.m21910b();
        if (ALLOW_THREAD_GAP_WORK && (aqVar = this.mGapWorker) != null) {
            aqVar.m22251b(this);
            this.mGapWorker = null;
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.mIsAttached;
    }

    void assertInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            return;
        }
        if (str == null) {
            throw new IllegalStateException("Cannot call this method unless RecyclerView is computing a layout or scrolling" + exceptionLabel());
        }
        throw new IllegalStateException(str + exceptionLabel());
    }

    void assertNotInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            if (str == null) {
                throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + exceptionLabel());
            }
            throw new IllegalStateException(str);
        } else if (this.mDispatchScrollCounter > 0) {
            Log.w(TAG, "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + exceptionLabel()));
        }
    }

    public void addOnItemTouchListener(AbstractC0666m mVar) {
        this.mOnItemTouchListeners.add(mVar);
    }

    public void removeOnItemTouchListener(AbstractC0666m mVar) {
        this.mOnItemTouchListeners.remove(mVar);
        if (this.mActiveOnItemTouchListener == mVar) {
            this.mActiveOnItemTouchListener = null;
        }
    }

    private boolean dispatchOnItemTouchIntercept(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 3 || action == 0) {
            this.mActiveOnItemTouchListener = null;
        }
        int size = this.mOnItemTouchListeners.size();
        for (int i = 0; i < size; i++) {
            AbstractC0666m mVar = this.mOnItemTouchListeners.get(i);
            if (mVar.onInterceptTouchEvent(this, motionEvent) && action != 3) {
                this.mActiveOnItemTouchListener = mVar;
                return true;
            }
        }
        return false;
    }

    private boolean dispatchOnItemTouch(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        AbstractC0666m mVar = this.mActiveOnItemTouchListener;
        if (mVar != null) {
            if (action == 0) {
                this.mActiveOnItemTouchListener = null;
            } else {
                mVar.onTouchEvent(this, motionEvent);
                if (action == 3 || action == 1) {
                    this.mActiveOnItemTouchListener = null;
                }
                return true;
            }
        }
        if (action != 0) {
            int size = this.mOnItemTouchListeners.size();
            for (int i = 0; i < size; i++) {
                AbstractC0666m mVar2 = this.mOnItemTouchListeners.get(i);
                if (mVar2.onInterceptTouchEvent(this, motionEvent)) {
                    this.mActiveOnItemTouchListener = mVar2;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.mLayoutFrozen) {
            return false;
        }
        if (dispatchOnItemTouchIntercept(motionEvent)) {
            cancelTouch();
            return true;
        }
        AbstractC0658i iVar = this.mLayout;
        if (iVar == null) {
            return false;
        }
        boolean canScrollHorizontally = iVar.canScrollHorizontally();
        boolean canScrollVertically = this.mLayout.canScrollVertically();
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        switch (actionMasked) {
            case 0:
                if (this.mIgnoreMotionEventTillDown) {
                    this.mIgnoreMotionEventTillDown = false;
                }
                this.mScrollPointerId = motionEvent.getPointerId(0);
                int x = (int) (motionEvent.getX() + 0.5f);
                this.mLastTouchX = x;
                this.mInitialTouchX = x;
                int y = (int) (motionEvent.getY() + 0.5f);
                this.mLastTouchY = y;
                this.mInitialTouchY = y;
                if (this.mScrollState == 2) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    setScrollState(1);
                }
                int[] iArr = this.mNestedOffsets;
                iArr[1] = 0;
                iArr[0] = 0;
                int i = canScrollHorizontally ? 1 : 0;
                if (canScrollVertically) {
                    i |= 2;
                }
                startNestedScroll(i, 0);
                break;
            case 1:
                this.mVelocityTracker.clear();
                stopNestedScroll(0);
                break;
            case 2:
                int findPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
                if (findPointerIndex >= 0) {
                    int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                    int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                    if (this.mScrollState != 1) {
                        int i2 = x2 - this.mInitialTouchX;
                        int i3 = y2 - this.mInitialTouchY;
                        if (!canScrollHorizontally || Math.abs(i2) <= this.mTouchSlop) {
                            z = false;
                        } else {
                            this.mLastTouchX = x2;
                            z = true;
                        }
                        if (canScrollVertically && Math.abs(i3) > this.mTouchSlop) {
                            this.mLastTouchY = y2;
                            z = true;
                        }
                        if (z) {
                            setScrollState(1);
                            break;
                        }
                    }
                } else {
                    Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                break;
            case 3:
                cancelTouch();
                break;
            case 5:
                this.mScrollPointerId = motionEvent.getPointerId(actionIndex);
                int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.mLastTouchX = x3;
                this.mInitialTouchX = x3;
                int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.mLastTouchY = y3;
                this.mInitialTouchY = y3;
                break;
            case 6:
                onPointerUp(motionEvent);
                break;
        }
        return this.mScrollState == 1;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.mOnItemTouchListeners.size();
        for (int i = 0; i < size; i++) {
            this.mOnItemTouchListeners.get(i).onRequestDisallowInterceptTouchEvent(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    private void resetTouch() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        stopNestedScroll(0);
        releaseGlows();
    }

    private void cancelTouch() {
        resetTouch();
        setScrollState(0);
    }

    private void onPointerUp(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mScrollPointerId) {
            int i = actionIndex == 0 ? 1 : 0;
            this.mScrollPointerId = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.mLastTouchX = x;
            this.mInitialTouchX = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.mLastTouchY = y;
            this.mInitialTouchY = y;
        }
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        float f2;
        if (this.mLayout != null && !this.mLayoutFrozen && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f2 = this.mLayout.canScrollVertically() ? -motionEvent.getAxisValue(9) : 0.0f;
                f = this.mLayout.canScrollHorizontally() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & NTLMConstants.FLAG_UNIDENTIFIED_6) != 0) {
                float axisValue = motionEvent.getAxisValue(26);
                if (this.mLayout.canScrollVertically()) {
                    f2 = -axisValue;
                    f = 0.0f;
                } else if (this.mLayout.canScrollHorizontally()) {
                    f = axisValue;
                    f2 = 0.0f;
                } else {
                    f2 = 0.0f;
                    f = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f = 0.0f;
            }
            if (!(f2 == 0.0f && f == 0.0f)) {
                scrollByInternal((int) (f * this.mScaledHorizontalScrollFactor), (int) (f2 * this.mScaledVerticalScrollFactor), motionEvent);
            }
        }
        return false;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        AbstractC0658i iVar = this.mLayout;
        if (iVar == null) {
            defaultOnMeasure(i, i2);
            return;
        }
        boolean z = false;
        if (iVar.isAutoMeasureEnabled()) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.mLayout.onMeasure(this.mRecycler, this.mState, i, i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            if (!z && this.mAdapter != null) {
                if (this.mState.f3558d == 1) {
                    dispatchLayoutStep1();
                }
                this.mLayout.setMeasureSpecs(i, i2);
                this.mState.f3563i = true;
                dispatchLayoutStep2();
                this.mLayout.setMeasuredDimensionFromChildren(i, i2);
                if (this.mLayout.shouldMeasureTwice()) {
                    this.mLayout.setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE));
                    this.mState.f3563i = true;
                    dispatchLayoutStep2();
                    this.mLayout.setMeasuredDimensionFromChildren(i, i2);
                }
            }
        } else if (this.mHasFixedSize) {
            this.mLayout.onMeasure(this.mRecycler, this.mState, i, i2);
        } else {
            if (this.mAdapterUpdateDuringMeasure) {
                startInterceptRequestLayout();
                onEnterLayoutOrScroll();
                processAdapterUpdatesAndSetAnimationFlags();
                onExitLayoutOrScroll();
                if (this.mState.f3565k) {
                    this.mState.f3561g = true;
                } else {
                    this.mAdapterHelper.m21813e();
                    this.mState.f3561g = false;
                }
                this.mAdapterUpdateDuringMeasure = false;
                stopInterceptRequestLayout(false);
            } else if (this.mState.f3565k) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            AbstractC0647a aVar = this.mAdapter;
            if (aVar != null) {
                this.mState.f3559e = aVar.getItemCount();
            } else {
                this.mState.f3559e = 0;
            }
            startInterceptRequestLayout();
            this.mLayout.onMeasure(this.mRecycler, this.mState, i, i2);
            stopInterceptRequestLayout(false);
            this.mState.f3561g = false;
        }
    }

    void defaultOnMeasure(int i, int i2) {
        setMeasuredDimension(AbstractC0658i.chooseSize(i, getPaddingLeft() + getPaddingRight(), ViewCompat.m23665i(this)), AbstractC0658i.chooseSize(i2, getPaddingTop() + getPaddingBottom(), ViewCompat.m23664j(this)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 || i2 != i4) {
            invalidateGlows();
        }
    }

    public void setItemAnimator(AbstractC0652f fVar) {
        AbstractC0652f fVar2 = this.mItemAnimator;
        if (fVar2 != null) {
            fVar2.mo3199d();
            this.mItemAnimator.m22757a((AbstractC0652f.AbstractC0654b) null);
        }
        this.mItemAnimator = fVar;
        AbstractC0652f fVar3 = this.mItemAnimator;
        if (fVar3 != null) {
            fVar3.m22757a(this.mItemAnimatorListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onEnterLayoutOrScroll() {
        this.mLayoutOrScrollCounter++;
    }

    void onExitLayoutOrScroll() {
        onExitLayoutOrScroll(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onExitLayoutOrScroll(boolean z) {
        this.mLayoutOrScrollCounter--;
        if (this.mLayoutOrScrollCounter < 1) {
            this.mLayoutOrScrollCounter = 0;
            if (z) {
                dispatchContentChangedIfNecessary();
                dispatchPendingImportantForAccessibilityChanges();
            }
        }
    }

    boolean isAccessibilityEnabled() {
        AccessibilityManager accessibilityManager = this.mAccessibilityManager;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    private void dispatchContentChangedIfNecessary() {
        int i = this.mEatenAccessibilityChangeFlags;
        this.mEatenAccessibilityChangeFlags = 0;
        if (i != 0 && isAccessibilityEnabled()) {
            AccessibilityEvent obtain = AccessibilityEvent.obtain();
            obtain.setEventType(2048);
            AccessibilityEventCompat.m23820a(obtain, i);
            sendAccessibilityEventUnchecked(obtain);
        }
    }

    public boolean isComputingLayout() {
        return this.mLayoutOrScrollCounter > 0;
    }

    boolean shouldDeferAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (!isComputingLayout()) {
            return false;
        }
        int b = accessibilityEvent != null ? AccessibilityEventCompat.m23819b(accessibilityEvent) : 0;
        if (b == 0) {
            b = 0;
        }
        this.mEatenAccessibilityChangeFlags = b | this.mEatenAccessibilityChangeFlags;
        return true;
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!shouldDeferAccessibilityEvent(accessibilityEvent)) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        }
    }

    public AbstractC0652f getItemAnimator() {
        return this.mItemAnimator;
    }

    void postAnimationRunner() {
        if (!this.mPostedAnimatorRunner && this.mIsAttached) {
            ViewCompat.m23686a(this, this.mItemAnimatorRunner);
            this.mPostedAnimatorRunner = true;
        }
    }

    private boolean predictiveItemAnimationsEnabled() {
        return this.mItemAnimator != null && this.mLayout.supportsPredictiveItemAnimations();
    }

    private void processAdapterUpdatesAndSetAnimationFlags() {
        if (this.mDataSetHasChangedAfterLayout) {
            this.mAdapterHelper.m21834a();
            if (this.mDispatchItemsChangedEvent) {
                this.mLayout.onItemsChanged(this);
            }
        }
        if (predictiveItemAnimationsEnabled()) {
            this.mAdapterHelper.m21825b();
        } else {
            this.mAdapterHelper.m21813e();
        }
        boolean z = false;
        boolean z2 = this.mItemsAddedOrRemoved || this.mItemsChanged;
        this.mState.f3564j = this.mFirstLayoutComplete && this.mItemAnimator != null && (this.mDataSetHasChangedAfterLayout || z2 || this.mLayout.mRequestedSimpleAnimations) && (!this.mDataSetHasChangedAfterLayout || this.mAdapter.hasStableIds());
        C0678u uVar = this.mState;
        if (uVar.f3564j && z2 && !this.mDataSetHasChangedAfterLayout && predictiveItemAnimationsEnabled()) {
            z = true;
        }
        uVar.f3565k = z;
    }

    void dispatchLayout() {
        if (this.mAdapter == null) {
            Log.e(TAG, "No adapter attached; skipping layout");
        } else if (this.mLayout == null) {
            Log.e(TAG, "No layout manager attached; skipping layout");
        } else {
            C0678u uVar = this.mState;
            uVar.f3563i = false;
            if (uVar.f3558d == 1) {
                dispatchLayoutStep1();
                this.mLayout.setExactMeasureSpecsFrom(this);
                dispatchLayoutStep2();
            } else if (!this.mAdapterHelper.m21811f() && this.mLayout.getWidth() == getWidth() && this.mLayout.getHeight() == getHeight()) {
                this.mLayout.setExactMeasureSpecsFrom(this);
            } else {
                this.mLayout.setExactMeasureSpecsFrom(this);
                dispatchLayoutStep2();
            }
            dispatchLayoutStep3();
        }
    }

    private void saveFocusInfo() {
        int i;
        AbstractC0681x xVar = null;
        View focusedChild = (!this.mPreserveFocusAfterLayout || !hasFocus() || this.mAdapter == null) ? null : getFocusedChild();
        if (focusedChild != null) {
            xVar = findContainingViewHolder(focusedChild);
        }
        if (xVar == null) {
            resetFocusInfo();
            return;
        }
        this.mState.f3567m = this.mAdapter.hasStableIds() ? xVar.getItemId() : -1L;
        C0678u uVar = this.mState;
        if (this.mDataSetHasChangedAfterLayout) {
            i = -1;
        } else {
            i = xVar.isRemoved() ? xVar.mOldPosition : xVar.getAdapterPosition();
        }
        uVar.f3566l = i;
        this.mState.f3568n = getDeepestFocusedViewWithId(xVar.itemView);
    }

    private void resetFocusInfo() {
        C0678u uVar = this.mState;
        uVar.f3567m = -1L;
        uVar.f3566l = -1;
        uVar.f3568n = -1;
    }

    private View findNextViewToFocus() {
        AbstractC0681x findViewHolderForAdapterPosition;
        int i = this.mState.f3566l != -1 ? this.mState.f3566l : 0;
        int e = this.mState.m22652e();
        for (int i2 = i; i2 < e; i2++) {
            AbstractC0681x findViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i2);
            if (findViewHolderForAdapterPosition2 == null) {
                break;
            } else if (findViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                return findViewHolderForAdapterPosition2.itemView;
            }
        }
        int min = Math.min(e, i);
        while (true) {
            min--;
            if (min < 0 || (findViewHolderForAdapterPosition = findViewHolderForAdapterPosition(min)) == null) {
                return null;
            }
            if (findViewHolderForAdapterPosition.itemView.hasFocusable()) {
                return findViewHolderForAdapterPosition.itemView;
            }
        }
    }

    private void recoverFocusFromState() {
        View view;
        if (this.mPreserveFocusAfterLayout && this.mAdapter != null && hasFocus() && getDescendantFocusability() != 393216) {
            if (getDescendantFocusability() != 131072 || !isFocused()) {
                if (!isFocused()) {
                    View focusedChild = getFocusedChild();
                    if (!IGNORE_DETACHED_FOCUSED_CHILD || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                        if (!this.mChildHelper.m22355c(focusedChild)) {
                            return;
                        }
                    } else if (this.mChildHelper.m22360b() == 0) {
                        requestFocus();
                        return;
                    }
                }
                View view2 = null;
                AbstractC0681x findViewHolderForItemId = (this.mState.f3567m == -1 || !this.mAdapter.hasStableIds()) ? null : findViewHolderForItemId(this.mState.f3567m);
                if (findViewHolderForItemId != null && !this.mChildHelper.m22355c(findViewHolderForItemId.itemView) && findViewHolderForItemId.itemView.hasFocusable()) {
                    view2 = findViewHolderForItemId.itemView;
                } else if (this.mChildHelper.m22360b() > 0) {
                    view2 = findNextViewToFocus();
                }
                if (view2 != null) {
                    if (this.mState.f3568n == -1 || (view = view2.findViewById(this.mState.f3568n)) == null || !view.isFocusable()) {
                        view = view2;
                    }
                    view.requestFocus();
                }
            }
        }
    }

    private int getDeepestFocusedViewWithId(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    final void fillRemainingScrollValues(C0678u uVar) {
        if (getScrollState() == 2) {
            OverScroller overScroller = this.mViewFlinger.f3572a;
            uVar.f3569o = overScroller.getFinalX() - overScroller.getCurrX();
            uVar.f3570p = overScroller.getFinalY() - overScroller.getCurrY();
            return;
        }
        uVar.f3569o = 0;
        uVar.f3570p = 0;
    }

    private void dispatchLayoutStep1() {
        boolean z = true;
        this.mState.m22657a(1);
        fillRemainingScrollValues(this.mState);
        this.mState.f3563i = false;
        startInterceptRequestLayout();
        this.mViewInfoStore.m21917a();
        onEnterLayoutOrScroll();
        processAdapterUpdatesAndSetAnimationFlags();
        saveFocusInfo();
        C0678u uVar = this.mState;
        if (!uVar.f3564j || !this.mItemsChanged) {
            z = false;
        }
        uVar.f3562h = z;
        this.mItemsChanged = false;
        this.mItemsAddedOrRemoved = false;
        C0678u uVar2 = this.mState;
        uVar2.f3561g = uVar2.f3565k;
        this.mState.f3559e = this.mAdapter.getItemCount();
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        if (this.mState.f3564j) {
            int b = this.mChildHelper.m22360b();
            for (int i = 0; i < b; i++) {
                AbstractC0681x childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22359b(i));
                if (!childViewHolderInt.shouldIgnore() && (!childViewHolderInt.isInvalid() || this.mAdapter.hasStableIds())) {
                    this.mViewInfoStore.m21912a(childViewHolderInt, this.mItemAnimator.m22755a(this.mState, childViewHolderInt, AbstractC0652f.m22753e(childViewHolderInt), childViewHolderInt.getUnmodifiedPayloads()));
                    if (this.mState.f3562h && childViewHolderInt.isUpdated() && !childViewHolderInt.isRemoved() && !childViewHolderInt.shouldIgnore() && !childViewHolderInt.isInvalid()) {
                        this.mViewInfoStore.m21915a(getChangedHolderKey(childViewHolderInt), childViewHolderInt);
                    }
                }
            }
        }
        if (this.mState.f3565k) {
            saveOldPositions();
            boolean z2 = this.mState.f3560f;
            C0678u uVar3 = this.mState;
            uVar3.f3560f = false;
            this.mLayout.onLayoutChildren(this.mRecycler, uVar3);
            this.mState.f3560f = z2;
            for (int i2 = 0; i2 < this.mChildHelper.m22360b(); i2++) {
                AbstractC0681x childViewHolderInt2 = getChildViewHolderInt(this.mChildHelper.m22359b(i2));
                if (!childViewHolderInt2.shouldIgnore() && !this.mViewInfoStore.m21905d(childViewHolderInt2)) {
                    int e = AbstractC0652f.m22753e(childViewHolderInt2);
                    boolean hasAnyOfTheFlags = childViewHolderInt2.hasAnyOfTheFlags(8192);
                    if (!hasAnyOfTheFlags) {
                        e |= 4096;
                    }
                    AbstractC0652f.C0655c a = this.mItemAnimator.m22755a(this.mState, childViewHolderInt2, e, childViewHolderInt2.getUnmodifiedPayloads());
                    if (hasAnyOfTheFlags) {
                        recordAnimationInfoIfBouncedHiddenView(childViewHolderInt2, a);
                    } else {
                        this.mViewInfoStore.m21908b(childViewHolderInt2, a);
                    }
                }
            }
            clearOldPositions();
        } else {
            clearOldPositions();
        }
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        this.mState.f3558d = 2;
    }

    private void dispatchLayoutStep2() {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        this.mState.m22657a(6);
        this.mAdapterHelper.m21813e();
        this.mState.f3559e = this.mAdapter.getItemCount();
        C0678u uVar = this.mState;
        uVar.f3557c = 0;
        uVar.f3561g = false;
        this.mLayout.onLayoutChildren(this.mRecycler, uVar);
        C0678u uVar2 = this.mState;
        uVar2.f3560f = false;
        this.mPendingSavedState = null;
        uVar2.f3564j = uVar2.f3564j && this.mItemAnimator != null;
        this.mState.f3558d = 4;
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
    }

    private void dispatchLayoutStep3() {
        this.mState.m22657a(4);
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        C0678u uVar = this.mState;
        uVar.f3558d = 1;
        if (uVar.f3564j) {
            for (int b = this.mChildHelper.m22360b() - 1; b >= 0; b--) {
                AbstractC0681x childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22359b(b));
                if (!childViewHolderInt.shouldIgnore()) {
                    long changedHolderKey = getChangedHolderKey(childViewHolderInt);
                    AbstractC0652f.C0655c a = this.mItemAnimator.m22756a(this.mState, childViewHolderInt);
                    AbstractC0681x a2 = this.mViewInfoStore.m21916a(changedHolderKey);
                    if (a2 == null || a2.shouldIgnore()) {
                        this.mViewInfoStore.m21906c(childViewHolderInt, a);
                    } else {
                        boolean a3 = this.mViewInfoStore.m21914a(a2);
                        boolean a4 = this.mViewInfoStore.m21914a(childViewHolderInt);
                        if (!a3 || a2 != childViewHolderInt) {
                            AbstractC0652f.C0655c b2 = this.mViewInfoStore.m21909b(a2);
                            this.mViewInfoStore.m21906c(childViewHolderInt, a);
                            AbstractC0652f.C0655c c = this.mViewInfoStore.m21907c(childViewHolderInt);
                            if (b2 == null) {
                                handleMissingPreInfoForChangeError(changedHolderKey, childViewHolderInt, a2);
                            } else {
                                animateChange(a2, childViewHolderInt, b2, c, a3, a4);
                            }
                        } else {
                            this.mViewInfoStore.m21906c(childViewHolderInt, a);
                        }
                    }
                }
            }
            this.mViewInfoStore.m21911a(this.mViewInfoProcessCallback);
        }
        this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
        C0678u uVar2 = this.mState;
        uVar2.f3556b = uVar2.f3559e;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        C0678u uVar3 = this.mState;
        uVar3.f3564j = false;
        uVar3.f3565k = false;
        this.mLayout.mRequestedSimpleAnimations = false;
        if (this.mRecycler.f3530b != null) {
            this.mRecycler.f3530b.clear();
        }
        if (this.mLayout.mPrefetchMaxObservedInInitialPrefetch) {
            AbstractC0658i iVar = this.mLayout;
            iVar.mPrefetchMaxCountObserved = 0;
            iVar.mPrefetchMaxObservedInInitialPrefetch = false;
            this.mRecycler.m22710b();
        }
        this.mLayout.onLayoutCompleted(this.mState);
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        this.mViewInfoStore.m21917a();
        int[] iArr = this.mMinMaxLayoutPositions;
        if (didChildRangeChange(iArr[0], iArr[1])) {
            dispatchOnScrolled(0, 0);
        }
        recoverFocusFromState();
        resetFocusInfo();
    }

    private void handleMissingPreInfoForChangeError(long j, AbstractC0681x xVar, AbstractC0681x xVar2) {
        int b = this.mChildHelper.m22360b();
        for (int i = 0; i < b; i++) {
            AbstractC0681x childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22359b(i));
            if (childViewHolderInt != xVar && getChangedHolderKey(childViewHolderInt) == j) {
                AbstractC0647a aVar = this.mAdapter;
                if (aVar == null || !aVar.hasStableIds()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + childViewHolderInt + " \n View Holder 2:" + xVar + exceptionLabel());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + childViewHolderInt + " \n View Holder 2:" + xVar + exceptionLabel());
            }
        }
        Log.e(TAG, "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + xVar2 + " cannot be found but it is necessary for " + xVar + exceptionLabel());
    }

    void recordAnimationInfoIfBouncedHiddenView(AbstractC0681x xVar, AbstractC0652f.C0655c cVar) {
        xVar.setFlags(0, 8192);
        if (this.mState.f3562h && xVar.isUpdated() && !xVar.isRemoved() && !xVar.shouldIgnore()) {
            this.mViewInfoStore.m21915a(getChangedHolderKey(xVar), xVar);
        }
        this.mViewInfoStore.m21912a(xVar, cVar);
    }

    private void findMinMaxChildLayoutPositions(int[] iArr) {
        int b = this.mChildHelper.m22360b();
        if (b == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Filter.MAX;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < b; i3++) {
            AbstractC0681x childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22359b(i3));
            if (!childViewHolderInt.shouldIgnore()) {
                int layoutPosition = childViewHolderInt.getLayoutPosition();
                if (layoutPosition < i) {
                    i = layoutPosition;
                }
                if (layoutPosition > i2) {
                    i2 = layoutPosition;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    private boolean didChildRangeChange(int i, int i2) {
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        int[] iArr = this.mMinMaxLayoutPositions;
        return (iArr[0] == i && iArr[1] == i2) ? false : true;
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z) {
        AbstractC0681x childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (childViewHolderInt.isTmpDetached()) {
                childViewHolderInt.clearTmpDetachFlag();
            } else if (!childViewHolderInt.shouldIgnore()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + childViewHolderInt + exceptionLabel());
            }
        }
        view.clearAnimation();
        dispatchChildDetached(view);
        super.removeDetachedView(view, z);
    }

    long getChangedHolderKey(AbstractC0681x xVar) {
        return this.mAdapter.hasStableIds() ? xVar.getItemId() : xVar.mPosition;
    }

    void animateAppearance(AbstractC0681x xVar, AbstractC0652f.C0655c cVar, AbstractC0652f.C0655c cVar2) {
        xVar.setIsRecyclable(false);
        if (this.mItemAnimator.mo22075b(xVar, cVar, cVar2)) {
            postAnimationRunner();
        }
    }

    void animateDisappearance(AbstractC0681x xVar, AbstractC0652f.C0655c cVar, AbstractC0652f.C0655c cVar2) {
        addAnimatingView(xVar);
        xVar.setIsRecyclable(false);
        if (this.mItemAnimator.mo22078a(xVar, cVar, cVar2)) {
            postAnimationRunner();
        }
    }

    private void animateChange(AbstractC0681x xVar, AbstractC0681x xVar2, AbstractC0652f.C0655c cVar, AbstractC0652f.C0655c cVar2, boolean z, boolean z2) {
        xVar.setIsRecyclable(false);
        if (z) {
            addAnimatingView(xVar);
        }
        if (xVar != xVar2) {
            if (z2) {
                addAnimatingView(xVar2);
            }
            xVar.mShadowedHolder = xVar2;
            addAnimatingView(xVar);
            this.mRecycler.m22701c(xVar);
            xVar2.setIsRecyclable(false);
            xVar2.mShadowingHolder = xVar;
        }
        if (this.mItemAnimator.mo22077a(xVar, xVar2, cVar, cVar2)) {
            postAnimationRunner();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        TraceCompat.m24471a(TRACE_ON_LAYOUT_TAG);
        dispatchLayout();
        TraceCompat.m24472a();
        this.mFirstLayoutComplete = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.mInterceptRequestLayoutDepth != 0 || this.mLayoutFrozen) {
            this.mLayoutWasDefered = true;
        } else {
            super.requestLayout();
        }
    }

    void markItemDecorInsetsDirty() {
        int c = this.mChildHelper.m22357c();
        for (int i = 0; i < c; i++) {
            ((C0663j) this.mChildHelper.m22354d(i).getLayoutParams()).f3521e = true;
        }
        this.mRecycler.m22687j();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        boolean z2;
        super.draw(canvas);
        int size = this.mItemDecorations.size();
        boolean z3 = false;
        for (int i = 0; i < size; i++) {
            this.mItemDecorations.get(i).onDrawOver(canvas, this, this.mState);
        }
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.mClipToPadding ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.mLeftGlow;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.mClipToPadding) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.mTopGlow;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.mRightGlow;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.mClipToPadding ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.mRightGlow;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.mBottomGlow;
        if (edgeEffect7 == null || edgeEffect7.isFinished()) {
            z2 = z;
        } else {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.mClipToPadding) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.mBottomGlow;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z3 = true;
            }
            z2 = z3 | z;
            canvas.restoreToCount(save4);
        }
        if (!z2 && this.mItemAnimator != null && this.mItemDecorations.size() > 0 && this.mItemAnimator.mo3207b()) {
            z2 = true;
        }
        if (z2) {
            ViewCompat.m23675d(this);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.mItemDecorations.size();
        for (int i = 0; i < size; i++) {
            this.mItemDecorations.get(i).onDraw(canvas, this, this.mState);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0663j) && this.mLayout.checkLayoutParams((C0663j) layoutParams);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC0658i iVar = this.mLayout;
        if (iVar != null) {
            return iVar.generateDefaultLayoutParams();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC0658i iVar = this.mLayout;
        if (iVar != null) {
            return iVar.generateLayoutParams(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC0658i iVar = this.mLayout;
        if (iVar != null) {
            return iVar.generateLayoutParams(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    public boolean isAnimating() {
        AbstractC0652f fVar = this.mItemAnimator;
        return fVar != null && fVar.mo3207b();
    }

    void saveOldPositions() {
        int c = this.mChildHelper.m22357c();
        for (int i = 0; i < c; i++) {
            AbstractC0681x childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22354d(i));
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.saveOldPosition();
            }
        }
    }

    void clearOldPositions() {
        int c = this.mChildHelper.m22357c();
        for (int i = 0; i < c; i++) {
            AbstractC0681x childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22354d(i));
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.clearOldPosition();
            }
        }
        this.mRecycler.m22688i();
    }

    void offsetPositionRecordsForMove(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int c = this.mChildHelper.m22357c();
        if (i < i2) {
            i5 = i;
            i4 = i2;
            i3 = -1;
        } else {
            i4 = i;
            i5 = i2;
            i3 = 1;
        }
        for (int i6 = 0; i6 < c; i6++) {
            AbstractC0681x childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22354d(i6));
            if (childViewHolderInt != null && childViewHolderInt.mPosition >= i5 && childViewHolderInt.mPosition <= i4) {
                if (childViewHolderInt.mPosition == i) {
                    childViewHolderInt.offsetPosition(i2 - i, false);
                } else {
                    childViewHolderInt.offsetPosition(i3, false);
                }
                this.mState.f3560f = true;
            }
        }
        this.mRecycler.m22723a(i, i2);
        requestLayout();
    }

    void offsetPositionRecordsForInsert(int i, int i2) {
        int c = this.mChildHelper.m22357c();
        for (int i3 = 0; i3 < c; i3++) {
            AbstractC0681x childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22354d(i3));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.mPosition >= i) {
                childViewHolderInt.offsetPosition(i2, false);
                this.mState.f3560f = true;
            }
        }
        this.mRecycler.m22708b(i, i2);
        requestLayout();
    }

    void offsetPositionRecordsForRemove(int i, int i2, boolean z) {
        int i3 = i + i2;
        int c = this.mChildHelper.m22357c();
        for (int i4 = 0; i4 < c; i4++) {
            AbstractC0681x childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22354d(i4));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                if (childViewHolderInt.mPosition >= i3) {
                    childViewHolderInt.offsetPosition(-i2, z);
                    this.mState.f3560f = true;
                } else if (childViewHolderInt.mPosition >= i) {
                    childViewHolderInt.flagRemovedAndOffsetPosition(i - 1, -i2, z);
                    this.mState.f3560f = true;
                }
            }
        }
        this.mRecycler.m22722a(i, i2, z);
        requestLayout();
    }

    void viewRangeUpdate(int i, int i2, Object obj) {
        int c = this.mChildHelper.m22357c();
        int i3 = i + i2;
        for (int i4 = 0; i4 < c; i4++) {
            View d = this.mChildHelper.m22354d(i4);
            AbstractC0681x childViewHolderInt = getChildViewHolderInt(d);
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.mPosition >= i && childViewHolderInt.mPosition < i3) {
                childViewHolderInt.addFlags(2);
                childViewHolderInt.addChangePayload(obj);
                ((C0663j) d.getLayoutParams()).f3521e = true;
            }
        }
        this.mRecycler.m22702c(i, i2);
    }

    boolean canReuseUpdatedViewHolder(AbstractC0681x xVar) {
        AbstractC0652f fVar = this.mItemAnimator;
        return fVar == null || fVar.mo3216a(xVar, xVar.getUnmodifiedPayloads());
    }

    void processDataSetCompletelyChanged(boolean z) {
        this.mDispatchItemsChangedEvent = z | this.mDispatchItemsChangedEvent;
        this.mDataSetHasChangedAfterLayout = true;
        markKnownViewsInvalid();
    }

    void markKnownViewsInvalid() {
        int c = this.mChildHelper.m22357c();
        for (int i = 0; i < c; i++) {
            AbstractC0681x childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22354d(i));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.addFlags(6);
            }
        }
        markItemDecorInsetsDirty();
        this.mRecycler.m22689h();
    }

    public void invalidateItemDecorations() {
        if (this.mItemDecorations.size() != 0) {
            AbstractC0658i iVar = this.mLayout;
            if (iVar != null) {
                iVar.assertNotInLayoutOrScroll("Cannot invalidate item decorations during a scroll or layout");
            }
            markItemDecorInsetsDirty();
            requestLayout();
        }
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.mPreserveFocusAfterLayout;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.mPreserveFocusAfterLayout = z;
    }

    public AbstractC0681x getChildViewHolder(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return getChildViewHolderInt(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:?, code lost:
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View findContainingItemView(android.view.View r3) {
        /*
            r2 = this;
            android.view.ViewParent r0 = r3.getParent()
        L_0x0004:
            if (r0 == 0) goto L_0x0014
            if (r0 == r2) goto L_0x0014
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L_0x0014
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            android.view.ViewParent r0 = r3.getParent()
            goto L_0x0004
        L_0x0014:
            if (r0 != r2) goto L_0x0017
            goto L_0x0018
        L_0x0017:
            r3 = 0
        L_0x0018:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.widget.RecyclerView.findContainingItemView(android.view.View):android.view.View");
    }

    public AbstractC0681x findContainingViewHolder(View view) {
        View findContainingItemView = findContainingItemView(view);
        if (findContainingItemView == null) {
            return null;
        }
        return getChildViewHolder(findContainingItemView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static AbstractC0681x getChildViewHolderInt(View view) {
        if (view == null) {
            return null;
        }
        return ((C0663j) view.getLayoutParams()).f3519c;
    }

    @Deprecated
    public int getChildPosition(View view) {
        return getChildAdapterPosition(view);
    }

    public int getChildAdapterPosition(View view) {
        AbstractC0681x childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getAdapterPosition();
        }
        return -1;
    }

    public int getChildLayoutPosition(View view) {
        AbstractC0681x childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getLayoutPosition();
        }
        return -1;
    }

    public long getChildItemId(View view) {
        AbstractC0681x childViewHolderInt;
        AbstractC0647a aVar = this.mAdapter;
        if (aVar == null || !aVar.hasStableIds() || (childViewHolderInt = getChildViewHolderInt(view)) == null) {
            return -1L;
        }
        return childViewHolderInt.getItemId();
    }

    @Deprecated
    public AbstractC0681x findViewHolderForPosition(int i) {
        return findViewHolderForPosition(i, false);
    }

    public AbstractC0681x findViewHolderForLayoutPosition(int i) {
        return findViewHolderForPosition(i, false);
    }

    public AbstractC0681x findViewHolderForAdapterPosition(int i) {
        AbstractC0681x xVar = null;
        if (this.mDataSetHasChangedAfterLayout) {
            return null;
        }
        int c = this.mChildHelper.m22357c();
        for (int i2 = 0; i2 < c; i2++) {
            AbstractC0681x childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22354d(i2));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && getAdapterPositionFor(childViewHolderInt) == i) {
                if (!this.mChildHelper.m22355c(childViewHolderInt.itemView)) {
                    return childViewHolderInt;
                }
                xVar = childViewHolderInt;
            }
        }
        return xVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    android.support.p036v7.widget.RecyclerView.AbstractC0681x findViewHolderForPosition(int r6, boolean r7) {
        /*
            r5 = this;
            android.support.v7.widget.ag r0 = r5.mChildHelper
            int r0 = r0.m22357c()
            r1 = 0
            r2 = 0
        L_0x0008:
            if (r2 >= r0) goto L_0x003a
            android.support.v7.widget.ag r3 = r5.mChildHelper
            android.view.View r3 = r3.m22354d(r2)
            android.support.v7.widget.RecyclerView$x r3 = getChildViewHolderInt(r3)
            if (r3 == 0) goto L_0x0037
            boolean r4 = r3.isRemoved()
            if (r4 != 0) goto L_0x0037
            if (r7 == 0) goto L_0x0023
            int r4 = r3.mPosition
            if (r4 == r6) goto L_0x002a
            goto L_0x0037
        L_0x0023:
            int r4 = r3.getLayoutPosition()
            if (r4 == r6) goto L_0x002a
            goto L_0x0037
        L_0x002a:
            android.support.v7.widget.ag r1 = r5.mChildHelper
            android.view.View r4 = r3.itemView
            boolean r1 = r1.m22355c(r4)
            if (r1 == 0) goto L_0x0036
            r1 = r3
            goto L_0x0037
        L_0x0036:
            return r3
        L_0x0037:
            int r2 = r2 + 1
            goto L_0x0008
        L_0x003a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.widget.RecyclerView.findViewHolderForPosition(int, boolean):android.support.v7.widget.RecyclerView$x");
    }

    public AbstractC0681x findViewHolderForItemId(long j) {
        AbstractC0647a aVar = this.mAdapter;
        AbstractC0681x xVar = null;
        if (aVar == null || !aVar.hasStableIds()) {
            return null;
        }
        int c = this.mChildHelper.m22357c();
        for (int i = 0; i < c; i++) {
            AbstractC0681x childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22354d(i));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && childViewHolderInt.getItemId() == j) {
                if (!this.mChildHelper.m22355c(childViewHolderInt.itemView)) {
                    return childViewHolderInt;
                }
                xVar = childViewHolderInt;
            }
        }
        return xVar;
    }

    public View findChildViewUnder(float f, float f2) {
        for (int b = this.mChildHelper.m22360b() - 1; b >= 0; b--) {
            View b2 = this.mChildHelper.m22359b(b);
            float translationX = b2.getTranslationX();
            float translationY = b2.getTranslationY();
            if (f >= b2.getLeft() + translationX && f <= b2.getRight() + translationX && f2 >= b2.getTop() + translationY && f2 <= b2.getBottom() + translationY) {
                return b2;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public void offsetChildrenVertical(int i) {
        int b = this.mChildHelper.m22360b();
        for (int i2 = 0; i2 < b; i2++) {
            this.mChildHelper.m22359b(i2).offsetTopAndBottom(i);
        }
    }

    public void offsetChildrenHorizontal(int i) {
        int b = this.mChildHelper.m22360b();
        for (int i2 = 0; i2 < b; i2++) {
            this.mChildHelper.m22359b(i2).offsetLeftAndRight(i);
        }
    }

    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        getDecoratedBoundsWithMarginsInt(view, rect);
    }

    static void getDecoratedBoundsWithMarginsInt(View view, Rect rect) {
        C0663j jVar = (C0663j) view.getLayoutParams();
        Rect rect2 = jVar.f3520d;
        rect.set((view.getLeft() - rect2.left) - jVar.leftMargin, (view.getTop() - rect2.top) - jVar.topMargin, view.getRight() + rect2.right + jVar.rightMargin, view.getBottom() + rect2.bottom + jVar.bottomMargin);
    }

    Rect getItemDecorInsetsForChild(View view) {
        C0663j jVar = (C0663j) view.getLayoutParams();
        if (!jVar.f3521e) {
            return jVar.f3520d;
        }
        if (this.mState.m22658a() && (jVar.m22739e() || jVar.m22741c())) {
            return jVar.f3520d;
        }
        Rect rect = jVar.f3520d;
        rect.set(0, 0, 0, 0);
        int size = this.mItemDecorations.size();
        for (int i = 0; i < size; i++) {
            this.mTempRect.set(0, 0, 0, 0);
            this.mItemDecorations.get(i).getItemOffsets(this.mTempRect, view, this, this.mState);
            rect.left += this.mTempRect.left;
            rect.top += this.mTempRect.top;
            rect.right += this.mTempRect.right;
            rect.bottom += this.mTempRect.bottom;
        }
        jVar.f3521e = false;
        return rect;
    }

    void dispatchOnScrolled(int i, int i2) {
        this.mDispatchScrollCounter++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX, scrollY);
        onScrolled(i, i2);
        AbstractC0667n nVar = this.mScrollListener;
        if (nVar != null) {
            nVar.mo3540a(this, i, i2);
        }
        List<AbstractC0667n> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).mo3540a(this, i, i2);
            }
        }
        this.mDispatchScrollCounter--;
    }

    void dispatchOnScrollStateChanged(int i) {
        AbstractC0658i iVar = this.mLayout;
        if (iVar != null) {
            iVar.onScrollStateChanged(i);
        }
        onScrollStateChanged(i);
        AbstractC0667n nVar = this.mScrollListener;
        if (nVar != null) {
            nVar.mo3541a(this, i);
        }
        List<AbstractC0667n> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).mo3541a(this, i);
            }
        }
    }

    public boolean hasPendingAdapterUpdates() {
        return !this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout || this.mAdapterHelper.m21817d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.v7.widget.RecyclerView$w */
    /* loaded from: classes.dex */
    public class RunnableC0680w implements Runnable {

        /* renamed from: a */
        OverScroller f3572a;

        /* renamed from: d */
        private int f3575d;

        /* renamed from: e */
        private int f3576e;

        /* renamed from: b */
        Interpolator f3573b = RecyclerView.sQuinticInterpolator;

        /* renamed from: f */
        private boolean f3577f = false;

        /* renamed from: g */
        private boolean f3578g = false;

        RunnableC0680w() {
            this.f3572a = new OverScroller(RecyclerView.this.getContext(), RecyclerView.sQuinticInterpolator);
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            int i3;
            int i4;
            if (RecyclerView.this.mLayout == null) {
                m22643b();
                return;
            }
            m22640c();
            RecyclerView.this.consumePendingUpdateOperations();
            OverScroller overScroller = this.f3572a;
            AbstractC0675t tVar = RecyclerView.this.mLayout.mSmoothScroller;
            if (overScroller.computeScrollOffset()) {
                int[] iArr = RecyclerView.this.mScrollConsumed;
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i5 = currX - this.f3575d;
                int i6 = currY - this.f3576e;
                this.f3575d = currX;
                this.f3576e = currY;
                if (RecyclerView.this.dispatchNestedPreScroll(i5, i6, iArr, null, 1)) {
                    i5 -= iArr[0];
                    i6 -= iArr[1];
                }
                if (RecyclerView.this.mAdapter != null) {
                    RecyclerView recyclerView = RecyclerView.this;
                    recyclerView.scrollStep(i5, i6, recyclerView.mScrollStepConsumed);
                    i4 = RecyclerView.this.mScrollStepConsumed[0];
                    i3 = RecyclerView.this.mScrollStepConsumed[1];
                    i2 = i5 - i4;
                    i = i6 - i3;
                    if (tVar != null && !tVar.m22667g() && tVar.m22666h()) {
                        int e = RecyclerView.this.mState.m22652e();
                        if (e == 0) {
                            tVar.m22668f();
                        } else if (tVar.m22665i() >= e) {
                            tVar.m22671c(e - 1);
                            tVar.m22676a(i5 - i2, i6 - i);
                        } else {
                            tVar.m22676a(i5 - i2, i6 - i);
                        }
                    }
                } else {
                    i4 = 0;
                    i3 = 0;
                    i2 = 0;
                    i = 0;
                }
                if (!RecyclerView.this.mItemDecorations.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.considerReleasingGlowsOnScroll(i5, i6);
                }
                if (!RecyclerView.this.dispatchNestedScroll(i4, i3, i2, i, null, 1) && !(i2 == 0 && i == 0)) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    int i7 = i2 != currX ? i2 < 0 ? -currVelocity : i2 > 0 ? currVelocity : 0 : 0;
                    if (i == currY) {
                        currVelocity = 0;
                    } else if (i < 0) {
                        currVelocity = -currVelocity;
                    } else if (i <= 0) {
                        currVelocity = 0;
                    }
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        RecyclerView.this.absorbGlows(i7, currVelocity);
                    }
                    if ((i7 != 0 || i2 == currX || overScroller.getFinalX() == 0) && (currVelocity != 0 || i == currY || overScroller.getFinalY() == 0)) {
                        overScroller.abortAnimation();
                    }
                }
                if (!(i4 == 0 && i3 == 0)) {
                    RecyclerView.this.dispatchOnScrolled(i4, i3);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z = (i5 == 0 && i6 == 0) || (i5 != 0 && RecyclerView.this.mLayout.canScrollHorizontally() && i4 == i5) || (i6 != 0 && RecyclerView.this.mLayout.canScrollVertically() && i3 == i6);
                if (overScroller.isFinished() || (!z && !RecyclerView.this.hasNestedScrollingParent(1))) {
                    RecyclerView.this.setScrollState(0);
                    if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                        RecyclerView.this.mPrefetchRegistry.m22249a();
                    }
                    RecyclerView.this.stopNestedScroll(1);
                } else {
                    m22650a();
                    if (RecyclerView.this.mGapWorker != null) {
                        RecyclerView.this.mGapWorker.m22256a(RecyclerView.this, i5, i6);
                    }
                }
            }
            if (tVar != null) {
                if (tVar.m22667g()) {
                    tVar.m22676a(0, 0);
                }
                if (!this.f3578g) {
                    tVar.m22668f();
                }
            }
            m22639d();
        }

        /* renamed from: c */
        private void m22640c() {
            this.f3578g = false;
            this.f3577f = true;
        }

        /* renamed from: d */
        private void m22639d() {
            this.f3577f = false;
            if (this.f3578g) {
                m22650a();
            }
        }

        /* renamed from: a */
        void m22650a() {
            if (this.f3577f) {
                this.f3578g = true;
                return;
            }
            RecyclerView.this.removeCallbacks(this);
            ViewCompat.m23686a(RecyclerView.this, this);
        }

        /* renamed from: a */
        public void m22648a(int i, int i2) {
            RecyclerView.this.setScrollState(2);
            this.f3576e = 0;
            this.f3575d = 0;
            this.f3572a.fling(0, 0, i, i2, Integer.MIN_VALUE, Filter.MAX, Integer.MIN_VALUE, Filter.MAX);
            m22650a();
        }

        /* renamed from: b */
        public void m22642b(int i, int i2) {
            m22646a(i, i2, 0, 0);
        }

        /* renamed from: a */
        public void m22646a(int i, int i2, int i3, int i4) {
            m22647a(i, i2, m22641b(i, i2, i3, i4));
        }

        /* renamed from: a */
        private float m22649a(float f) {
            return (float) Math.sin((f - 0.5f) * 0.47123894f);
        }

        /* renamed from: b */
        private int m22641b(int i, int i2, int i3, int i4) {
            int i5;
            int abs = Math.abs(i);
            int abs2 = Math.abs(i2);
            boolean z = abs > abs2;
            int sqrt = (int) Math.sqrt((i3 * i3) + (i4 * i4));
            int sqrt2 = (int) Math.sqrt((i * i) + (i2 * i2));
            int width = z ? RecyclerView.this.getWidth() : RecyclerView.this.getHeight();
            int i6 = width / 2;
            float f = width;
            float f2 = i6;
            float a = f2 + (m22649a(Math.min(1.0f, (sqrt2 * 1.0f) / f)) * f2);
            if (sqrt > 0) {
                i5 = Math.round(Math.abs(a / sqrt) * 1000.0f) * 4;
            } else {
                if (!z) {
                    abs = abs2;
                }
                i5 = (int) (((abs / f) + 1.0f) * 300.0f);
            }
            return Math.min(i5, (int) RecyclerView.MAX_SCROLL_DURATION);
        }

        /* renamed from: a */
        public void m22647a(int i, int i2, int i3) {
            m22645a(i, i2, i3, RecyclerView.sQuinticInterpolator);
        }

        /* renamed from: a */
        public void m22644a(int i, int i2, Interpolator interpolator) {
            int b = m22641b(i, i2, 0, 0);
            if (interpolator == null) {
                interpolator = RecyclerView.sQuinticInterpolator;
            }
            m22645a(i, i2, b, interpolator);
        }

        /* renamed from: a */
        public void m22645a(int i, int i2, int i3, Interpolator interpolator) {
            if (this.f3573b != interpolator) {
                this.f3573b = interpolator;
                this.f3572a = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            RecyclerView.this.setScrollState(2);
            this.f3576e = 0;
            this.f3575d = 0;
            this.f3572a.startScroll(0, 0, i, i2, i3);
            if (Build.VERSION.SDK_INT < 23) {
                this.f3572a.computeScrollOffset();
            }
            m22650a();
        }

        /* renamed from: b */
        public void m22643b() {
            RecyclerView.this.removeCallbacks(this);
            this.f3572a.abortAnimation();
        }
    }

    void repositionShadowingViews() {
        int b = this.mChildHelper.m22360b();
        for (int i = 0; i < b; i++) {
            View b2 = this.mChildHelper.m22359b(i);
            AbstractC0681x childViewHolder = getChildViewHolder(b2);
            if (!(childViewHolder == null || childViewHolder.mShadowingHolder == null)) {
                View view = childViewHolder.mShadowingHolder.itemView;
                int left = b2.getLeft();
                int top = b2.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.v7.widget.RecyclerView$r */
    /* loaded from: classes.dex */
    public class C0672r extends AbstractC0649c {
        C0672r() {
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0649c
        /* renamed from: a */
        public void mo4156a() {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            RecyclerView.this.mState.f3560f = true;
            RecyclerView.this.processDataSetCompletelyChanged(true);
            if (!RecyclerView.this.mAdapterHelper.m21817d()) {
                RecyclerView.this.requestLayout();
            }
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0649c
        /* renamed from: a */
        public void mo22684a(int i, int i2, Object obj) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.m21829a(i, i2, obj)) {
                m22683b();
            }
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0649c
        /* renamed from: b */
        public void mo22682b(int i, int i2) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.m21823b(i, i2)) {
                m22683b();
            }
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0649c
        /* renamed from: c */
        public void mo22681c(int i, int i2) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.m21819c(i, i2)) {
                m22683b();
            }
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0649c
        /* renamed from: a */
        public void mo22685a(int i, int i2, int i3) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.m21831a(i, i2, i3)) {
                m22683b();
            }
        }

        /* renamed from: b */
        void m22683b() {
            if (!RecyclerView.POST_UPDATES_ON_ANIMATION || !RecyclerView.this.mHasFixedSize || !RecyclerView.this.mIsAttached) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.mAdapterUpdateDuringMeasure = true;
                recyclerView.requestLayout();
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            ViewCompat.m23686a(recyclerView2, recyclerView2.mUpdateChildViewsRunnable);
        }
    }

    /* renamed from: android.support.v7.widget.RecyclerView$e */
    /* loaded from: classes.dex */
    public static class C0651e {
        /* renamed from: a */
        protected EdgeEffect m22759a(RecyclerView recyclerView, int i) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* renamed from: android.support.v7.widget.RecyclerView$o */
    /* loaded from: classes.dex */
    public static class C0668o {

        /* renamed from: a */
        SparseArray<C0669a> f3523a = new SparseArray<>();

        /* renamed from: b */
        private int f3524b = 0;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: android.support.v7.widget.RecyclerView$o$a */
        /* loaded from: classes.dex */
        public static class C0669a {

            /* renamed from: a */
            final ArrayList<AbstractC0681x> f3525a = new ArrayList<>();

            /* renamed from: b */
            int f3526b = 5;

            /* renamed from: c */
            long f3527c = 0;

            /* renamed from: d */
            long f3528d = 0;

            C0669a() {
            }
        }

        /* renamed from: a */
        public void m22737a() {
            for (int i = 0; i < this.f3523a.size(); i++) {
                this.f3523a.valueAt(i).f3525a.clear();
            }
        }

        /* renamed from: a */
        public AbstractC0681x m22736a(int i) {
            C0669a aVar = this.f3523a.get(i);
            if (aVar == null || aVar.f3525a.isEmpty()) {
                return null;
            }
            ArrayList<AbstractC0681x> arrayList = aVar.f3525a;
            return arrayList.remove(arrayList.size() - 1);
        }

        /* renamed from: a */
        public void m22731a(AbstractC0681x xVar) {
            int itemViewType = xVar.getItemViewType();
            ArrayList<AbstractC0681x> arrayList = m22729b(itemViewType).f3525a;
            if (this.f3523a.get(itemViewType).f3526b > arrayList.size()) {
                xVar.resetInternal();
                arrayList.add(xVar);
            }
        }

        /* renamed from: a */
        long m22733a(long j, long j2) {
            return j == 0 ? j2 : ((j / 4) * 3) + (j2 / 4);
        }

        /* renamed from: a */
        void m22735a(int i, long j) {
            C0669a b = m22729b(i);
            b.f3527c = m22733a(b.f3527c, j);
        }

        /* renamed from: b */
        void m22728b(int i, long j) {
            C0669a b = m22729b(i);
            b.f3528d = m22733a(b.f3528d, j);
        }

        /* renamed from: a */
        boolean m22734a(int i, long j, long j2) {
            long j3 = m22729b(i).f3527c;
            return j3 == 0 || j + j3 < j2;
        }

        /* renamed from: b */
        boolean m22727b(int i, long j, long j2) {
            long j3 = m22729b(i).f3528d;
            return j3 == 0 || j + j3 < j2;
        }

        /* renamed from: b */
        void m22730b() {
            this.f3524b++;
        }

        /* renamed from: c */
        void m22726c() {
            this.f3524b--;
        }

        /* renamed from: a */
        void m22732a(AbstractC0647a aVar, AbstractC0647a aVar2, boolean z) {
            if (aVar != null) {
                m22726c();
            }
            if (!z && this.f3524b == 0) {
                m22737a();
            }
            if (aVar2 != null) {
                m22730b();
            }
        }

        /* renamed from: b */
        private C0669a m22729b(int i) {
            C0669a aVar = this.f3523a.get(i);
            if (aVar != null) {
                return aVar;
            }
            C0669a aVar2 = new C0669a();
            this.f3523a.put(i, aVar2);
            return aVar2;
        }
    }

    static RecyclerView findNestedRecyclerView(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView findNestedRecyclerView = findNestedRecyclerView(viewGroup.getChildAt(i));
            if (findNestedRecyclerView != null) {
                return findNestedRecyclerView;
            }
        }
        return null;
    }

    static void clearNestedRecyclerViewIfNotNested(AbstractC0681x xVar) {
        if (xVar.mNestedRecyclerView != null) {
            RecyclerView recyclerView = xVar.mNestedRecyclerView.get();
            while (recyclerView != null) {
                if (recyclerView != xVar.itemView) {
                    ViewParent parent = recyclerView.getParent();
                    recyclerView = parent instanceof View ? (View) parent : null;
                } else {
                    return;
                }
            }
            xVar.mNestedRecyclerView = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getNanoTime() {
        if (ALLOW_THREAD_GAP_WORK) {
            return System.nanoTime();
        }
        return 0L;
    }

    /* renamed from: android.support.v7.widget.RecyclerView$p */
    /* loaded from: classes.dex */
    public final class C0670p {

        /* renamed from: e */
        C0668o f3533e;

        /* renamed from: i */
        private AbstractC0679v f3537i;

        /* renamed from: a */
        final ArrayList<AbstractC0681x> f3529a = new ArrayList<>();

        /* renamed from: b */
        ArrayList<AbstractC0681x> f3530b = null;

        /* renamed from: c */
        final ArrayList<AbstractC0681x> f3531c = new ArrayList<>();

        /* renamed from: g */
        private final List<AbstractC0681x> f3535g = Collections.unmodifiableList(this.f3529a);

        /* renamed from: h */
        private int f3536h = 2;

        /* renamed from: d */
        int f3532d = 2;

        public C0670p() {
        }

        /* renamed from: a */
        public void m22725a() {
            this.f3529a.clear();
            m22699d();
        }

        /* renamed from: a */
        public void m22724a(int i) {
            this.f3536h = i;
            m22710b();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public void m22710b() {
            this.f3532d = this.f3536h + (RecyclerView.this.mLayout != null ? RecyclerView.this.mLayout.mPrefetchMaxCountObserved : 0);
            for (int size = this.f3531c.size() - 1; size >= 0 && this.f3531c.size() > this.f3532d; size--) {
                m22698d(size);
            }
        }

        /* renamed from: c */
        public List<AbstractC0681x> m22704c() {
            return this.f3535g;
        }

        /* renamed from: a */
        boolean m22715a(AbstractC0681x xVar) {
            if (xVar.isRemoved()) {
                return RecyclerView.this.mState.m22658a();
            }
            if (xVar.mPosition < 0 || xVar.mPosition >= RecyclerView.this.mAdapter.getItemCount()) {
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + xVar + RecyclerView.this.exceptionLabel());
            } else if (RecyclerView.this.mState.m22658a() || RecyclerView.this.mAdapter.getItemViewType(xVar.mPosition) == xVar.getItemViewType()) {
                return !RecyclerView.this.mAdapter.hasStableIds() || xVar.getItemId() == RecyclerView.this.mAdapter.getItemId(xVar.mPosition);
            } else {
                return false;
            }
        }

        /* renamed from: a */
        private boolean m22714a(AbstractC0681x xVar, int i, int i2, long j) {
            xVar.mOwnerRecyclerView = RecyclerView.this;
            int itemViewType = xVar.getItemViewType();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j != RecyclerView.FOREVER_NS && !this.f3533e.m22727b(itemViewType, nanoTime, j)) {
                return false;
            }
            RecyclerView.this.mAdapter.bindViewHolder(xVar, i);
            this.f3533e.m22728b(xVar.getItemViewType(), RecyclerView.this.getNanoTime() - nanoTime);
            m22694e(xVar);
            if (!RecyclerView.this.mState.m22658a()) {
                return true;
            }
            xVar.mPreLayoutPosition = i2;
            return true;
        }

        /* renamed from: b */
        public int m22709b(int i) {
            if (i >= 0 && i < RecyclerView.this.mState.m22652e()) {
                return !RecyclerView.this.mState.m22658a() ? i : RecyclerView.this.mAdapterHelper.m21824b(i);
            }
            throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + RecyclerView.this.mState.m22652e() + RecyclerView.this.exceptionLabel());
        }

        /* renamed from: c */
        public View m22703c(int i) {
            return m22721a(i, false);
        }

        /* renamed from: a */
        View m22721a(int i, boolean z) {
            return m22720a(i, z, RecyclerView.FOREVER_NS).itemView;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Removed duplicated region for block: B:96:0x020c  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x021a  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public android.support.p036v7.widget.RecyclerView.AbstractC0681x m22720a(int r17, boolean r18, long r19) {
            /*
                Method dump skipped, instructions count: 629
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.widget.RecyclerView.C0670p.m22720a(int, boolean, long):android.support.v7.widget.RecyclerView$x");
        }

        /* renamed from: e */
        private void m22694e(AbstractC0681x xVar) {
            if (RecyclerView.this.isAccessibilityEnabled()) {
                View view = xVar.itemView;
                if (ViewCompat.m23673e(view) == 0) {
                    ViewCompat.m23676c(view, 1);
                }
                if (!ViewCompat.m23682b(view)) {
                    xVar.addFlags(16384);
                    ViewCompat.m23690a(view, RecyclerView.this.mAccessibilityDelegate.m22128c());
                }
            }
        }

        /* renamed from: f */
        private void m22691f(AbstractC0681x xVar) {
            if (xVar.itemView instanceof ViewGroup) {
                m22711a((ViewGroup) xVar.itemView, false);
            }
        }

        /* renamed from: a */
        private void m22711a(ViewGroup viewGroup, boolean z) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    m22711a((ViewGroup) childAt, true);
                }
            }
            if (z) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                    return;
                }
                int visibility = viewGroup.getVisibility();
                viewGroup.setVisibility(4);
                viewGroup.setVisibility(visibility);
            }
        }

        /* renamed from: a */
        public void m22712a(View view) {
            AbstractC0681x childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (childViewHolderInt.isScrap()) {
                childViewHolderInt.unScrap();
            } else if (childViewHolderInt.wasReturnedFromScrap()) {
                childViewHolderInt.clearReturnedFromScrapFlag();
            }
            m22706b(childViewHolderInt);
        }

        /* renamed from: d */
        void m22699d() {
            for (int size = this.f3531c.size() - 1; size >= 0; size--) {
                m22698d(size);
            }
            this.f3531c.clear();
            if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                RecyclerView.this.mPrefetchRegistry.m22249a();
            }
        }

        /* renamed from: d */
        void m22698d(int i) {
            m22713a(this.f3531c.get(i), true);
            this.f3531c.remove(i);
        }

        /* renamed from: b */
        void m22706b(AbstractC0681x xVar) {
            boolean z;
            boolean z2 = false;
            if (xVar.isScrap() || xVar.itemView.getParent() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(xVar.isScrap());
                sb.append(" isAttached:");
                if (xVar.itemView.getParent() != null) {
                    z2 = true;
                }
                sb.append(z2);
                sb.append(RecyclerView.this.exceptionLabel());
                throw new IllegalArgumentException(sb.toString());
            } else if (xVar.isTmpDetached()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + xVar + RecyclerView.this.exceptionLabel());
            } else if (!xVar.shouldIgnore()) {
                boolean doesTransientStatePreventRecycling = xVar.doesTransientStatePreventRecycling();
                if ((RecyclerView.this.mAdapter != null && doesTransientStatePreventRecycling && RecyclerView.this.mAdapter.onFailedToRecycleView(xVar)) || xVar.isRecyclable()) {
                    if (this.f3532d <= 0 || xVar.hasAnyOfTheFlags(526)) {
                        z = false;
                    } else {
                        int size = this.f3531c.size();
                        if (size >= this.f3532d && size > 0) {
                            m22698d(0);
                            size--;
                        }
                        if (RecyclerView.ALLOW_THREAD_GAP_WORK && size > 0 && !RecyclerView.this.mPrefetchRegistry.m22248a(xVar.mPosition)) {
                            int i = size - 1;
                            while (i >= 0) {
                                if (!RecyclerView.this.mPrefetchRegistry.m22248a(this.f3531c.get(i).mPosition)) {
                                    break;
                                }
                                i--;
                            }
                            size = i + 1;
                        }
                        this.f3531c.add(size, xVar);
                        z = true;
                    }
                    if (!z) {
                        m22713a(xVar, true);
                        z2 = true;
                    }
                } else {
                    z = false;
                }
                RecyclerView.this.mViewInfoStore.m21902g(xVar);
                if (!z && !z2 && doesTransientStatePreventRecycling) {
                    xVar.mOwnerRecyclerView = null;
                }
            } else {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.exceptionLabel());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m22713a(AbstractC0681x xVar, boolean z) {
            RecyclerView.clearNestedRecyclerViewIfNotNested(xVar);
            if (xVar.hasAnyOfTheFlags(16384)) {
                xVar.setFlags(0, 16384);
                ViewCompat.m23690a(xVar.itemView, (AccessibilityDelegateCompat) null);
            }
            if (z) {
                m22697d(xVar);
            }
            xVar.mOwnerRecyclerView = null;
            m22690g().m22731a(xVar);
        }

        /* renamed from: b */
        void m22705b(View view) {
            AbstractC0681x childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            childViewHolderInt.mScrapContainer = null;
            childViewHolderInt.mInChangeScrap = false;
            childViewHolderInt.clearReturnedFromScrapFlag();
            m22706b(childViewHolderInt);
        }

        /* renamed from: c */
        void m22700c(View view) {
            AbstractC0681x childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (!childViewHolderInt.hasAnyOfTheFlags(12) && childViewHolderInt.isUpdated() && !RecyclerView.this.canReuseUpdatedViewHolder(childViewHolderInt)) {
                if (this.f3530b == null) {
                    this.f3530b = new ArrayList<>();
                }
                childViewHolderInt.setScrapContainer(this, true);
                this.f3530b.add(childViewHolderInt);
            } else if (!childViewHolderInt.isInvalid() || childViewHolderInt.isRemoved() || RecyclerView.this.mAdapter.hasStableIds()) {
                childViewHolderInt.setScrapContainer(this, false);
                this.f3529a.add(childViewHolderInt);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.exceptionLabel());
            }
        }

        /* renamed from: c */
        void m22701c(AbstractC0681x xVar) {
            if (xVar.mInChangeScrap) {
                this.f3530b.remove(xVar);
            } else {
                this.f3529a.remove(xVar);
            }
            xVar.mScrapContainer = null;
            xVar.mInChangeScrap = false;
            xVar.clearReturnedFromScrapFlag();
        }

        /* renamed from: e */
        int m22696e() {
            return this.f3529a.size();
        }

        /* renamed from: e */
        View m22695e(int i) {
            return this.f3529a.get(i).itemView;
        }

        /* renamed from: f */
        void m22693f() {
            this.f3529a.clear();
            ArrayList<AbstractC0681x> arrayList = this.f3530b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        /* renamed from: f */
        AbstractC0681x m22692f(int i) {
            int size;
            int b;
            ArrayList<AbstractC0681x> arrayList = this.f3530b;
            if (arrayList == null || (size = arrayList.size()) == 0) {
                return null;
            }
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC0681x xVar = this.f3530b.get(i2);
                if (!xVar.wasReturnedFromScrap() && xVar.getLayoutPosition() == i) {
                    xVar.addFlags(32);
                    return xVar;
                }
            }
            if (RecyclerView.this.mAdapter.hasStableIds() && (b = RecyclerView.this.mAdapterHelper.m21824b(i)) > 0 && b < RecyclerView.this.mAdapter.getItemCount()) {
                long itemId = RecyclerView.this.mAdapter.getItemId(b);
                for (int i3 = 0; i3 < size; i3++) {
                    AbstractC0681x xVar2 = this.f3530b.get(i3);
                    if (!xVar2.wasReturnedFromScrap() && xVar2.getItemId() == itemId) {
                        xVar2.addFlags(32);
                        return xVar2;
                    }
                }
            }
            return null;
        }

        /* renamed from: b */
        AbstractC0681x m22707b(int i, boolean z) {
            View c;
            int size = this.f3529a.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC0681x xVar = this.f3529a.get(i2);
                if (!xVar.wasReturnedFromScrap() && xVar.getLayoutPosition() == i && !xVar.isInvalid() && (RecyclerView.this.mState.f3561g || !xVar.isRemoved())) {
                    xVar.addFlags(32);
                    return xVar;
                }
            }
            if (z || (c = RecyclerView.this.mChildHelper.m22356c(i)) == null) {
                int size2 = this.f3531c.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    AbstractC0681x xVar2 = this.f3531c.get(i3);
                    if (!xVar2.isInvalid() && xVar2.getLayoutPosition() == i) {
                        if (!z) {
                            this.f3531c.remove(i3);
                        }
                        return xVar2;
                    }
                }
                return null;
            }
            AbstractC0681x childViewHolderInt = RecyclerView.getChildViewHolderInt(c);
            RecyclerView.this.mChildHelper.m22351e(c);
            int b = RecyclerView.this.mChildHelper.m22358b(c);
            if (b != -1) {
                RecyclerView.this.mChildHelper.m22352e(b);
                m22700c(c);
                childViewHolderInt.addFlags(8224);
                return childViewHolderInt;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + childViewHolderInt + RecyclerView.this.exceptionLabel());
        }

        /* renamed from: a */
        AbstractC0681x m22719a(long j, int i, boolean z) {
            for (int size = this.f3529a.size() - 1; size >= 0; size--) {
                AbstractC0681x xVar = this.f3529a.get(size);
                if (xVar.getItemId() == j && !xVar.wasReturnedFromScrap()) {
                    if (i == xVar.getItemViewType()) {
                        xVar.addFlags(32);
                        if (xVar.isRemoved() && !RecyclerView.this.mState.m22658a()) {
                            xVar.setFlags(2, 14);
                        }
                        return xVar;
                    } else if (!z) {
                        this.f3529a.remove(size);
                        RecyclerView.this.removeDetachedView(xVar.itemView, false);
                        m22705b(xVar.itemView);
                    }
                }
            }
            int size2 = this.f3531c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                AbstractC0681x xVar2 = this.f3531c.get(size2);
                if (xVar2.getItemId() == j) {
                    if (i == xVar2.getItemViewType()) {
                        if (!z) {
                            this.f3531c.remove(size2);
                        }
                        return xVar2;
                    } else if (!z) {
                        m22698d(size2);
                        return null;
                    }
                }
            }
        }

        /* renamed from: d */
        void m22697d(AbstractC0681x xVar) {
            if (RecyclerView.this.mRecyclerListener != null) {
                RecyclerView.this.mRecyclerListener.m22686a(xVar);
            }
            if (RecyclerView.this.mAdapter != null) {
                RecyclerView.this.mAdapter.onViewRecycled(xVar);
            }
            if (RecyclerView.this.mState != null) {
                RecyclerView.this.mViewInfoStore.m21902g(xVar);
            }
        }

        /* renamed from: a */
        void m22718a(AbstractC0647a aVar, AbstractC0647a aVar2, boolean z) {
            m22725a();
            m22690g().m22732a(aVar, aVar2, z);
        }

        /* renamed from: a */
        void m22723a(int i, int i2) {
            int i3;
            int i4;
            int i5;
            if (i < i2) {
                i5 = i;
                i4 = i2;
                i3 = -1;
            } else {
                i4 = i;
                i5 = i2;
                i3 = 1;
            }
            int size = this.f3531c.size();
            for (int i6 = 0; i6 < size; i6++) {
                AbstractC0681x xVar = this.f3531c.get(i6);
                if (xVar != null && xVar.mPosition >= i5 && xVar.mPosition <= i4) {
                    if (xVar.mPosition == i) {
                        xVar.offsetPosition(i2 - i, false);
                    } else {
                        xVar.offsetPosition(i3, false);
                    }
                }
            }
        }

        /* renamed from: b */
        void m22708b(int i, int i2) {
            int size = this.f3531c.size();
            for (int i3 = 0; i3 < size; i3++) {
                AbstractC0681x xVar = this.f3531c.get(i3);
                if (xVar != null && xVar.mPosition >= i) {
                    xVar.offsetPosition(i2, true);
                }
            }
        }

        /* renamed from: a */
        void m22722a(int i, int i2, boolean z) {
            int i3 = i + i2;
            for (int size = this.f3531c.size() - 1; size >= 0; size--) {
                AbstractC0681x xVar = this.f3531c.get(size);
                if (xVar != null) {
                    if (xVar.mPosition >= i3) {
                        xVar.offsetPosition(-i2, z);
                    } else if (xVar.mPosition >= i) {
                        xVar.addFlags(8);
                        m22698d(size);
                    }
                }
            }
        }

        /* renamed from: a */
        void m22716a(AbstractC0679v vVar) {
            this.f3537i = vVar;
        }

        /* renamed from: a */
        void m22717a(C0668o oVar) {
            C0668o oVar2 = this.f3533e;
            if (oVar2 != null) {
                oVar2.m22726c();
            }
            this.f3533e = oVar;
            if (this.f3533e != null && RecyclerView.this.getAdapter() != null) {
                this.f3533e.m22730b();
            }
        }

        /* renamed from: g */
        C0668o m22690g() {
            if (this.f3533e == null) {
                this.f3533e = new C0668o();
            }
            return this.f3533e;
        }

        /* renamed from: c */
        void m22702c(int i, int i2) {
            int i3;
            int i4 = i2 + i;
            for (int size = this.f3531c.size() - 1; size >= 0; size--) {
                AbstractC0681x xVar = this.f3531c.get(size);
                if (xVar != null && (i3 = xVar.mPosition) >= i && i3 < i4) {
                    xVar.addFlags(2);
                    m22698d(size);
                }
            }
        }

        /* renamed from: h */
        void m22689h() {
            int size = this.f3531c.size();
            for (int i = 0; i < size; i++) {
                AbstractC0681x xVar = this.f3531c.get(i);
                if (xVar != null) {
                    xVar.addFlags(6);
                    xVar.addChangePayload(null);
                }
            }
            if (RecyclerView.this.mAdapter == null || !RecyclerView.this.mAdapter.hasStableIds()) {
                m22699d();
            }
        }

        /* renamed from: i */
        void m22688i() {
            int size = this.f3531c.size();
            for (int i = 0; i < size; i++) {
                this.f3531c.get(i).clearOldPosition();
            }
            int size2 = this.f3529a.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.f3529a.get(i2).clearOldPosition();
            }
            ArrayList<AbstractC0681x> arrayList = this.f3530b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    this.f3530b.get(i3).clearOldPosition();
                }
            }
        }

        /* renamed from: j */
        void m22687j() {
            int size = this.f3531c.size();
            for (int i = 0; i < size; i++) {
                C0663j jVar = (C0663j) this.f3531c.get(i).itemView.getLayoutParams();
                if (jVar != null) {
                    jVar.f3521e = true;
                }
            }
        }
    }

    /* renamed from: android.support.v7.widget.RecyclerView$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0647a<VH extends AbstractC0681x> {
        private final C0648b mObservable = new C0648b();
        private boolean mHasStableIds = false;

        public abstract int getItemCount();

        public long getItemId(int i) {
            return -1L;
        }

        public int getItemViewType(int i) {
            return 0;
        }

        public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        }

        public abstract void onBindViewHolder(VH vh, int i);

        public abstract VH onCreateViewHolder(ViewGroup viewGroup, int i);

        public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        }

        public boolean onFailedToRecycleView(VH vh) {
            return false;
        }

        public void onViewAttachedToWindow(VH vh) {
        }

        public void onViewDetachedFromWindow(VH vh) {
        }

        public void onViewRecycled(VH vh) {
        }

        public void onBindViewHolder(VH vh, int i, List<Object> list) {
            onBindViewHolder(vh, i);
        }

        public final VH createViewHolder(ViewGroup viewGroup, int i) {
            try {
                TraceCompat.m24471a(RecyclerView.TRACE_CREATE_VIEW_TAG);
                VH onCreateViewHolder = onCreateViewHolder(viewGroup, i);
                if (onCreateViewHolder.itemView.getParent() == null) {
                    onCreateViewHolder.mItemViewType = i;
                    return onCreateViewHolder;
                }
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            } finally {
                TraceCompat.m24472a();
            }
        }

        public final void bindViewHolder(VH vh, int i) {
            vh.mPosition = i;
            if (hasStableIds()) {
                vh.mItemId = getItemId(i);
            }
            vh.setFlags(1, 519);
            TraceCompat.m24471a(RecyclerView.TRACE_BIND_VIEW_TAG);
            onBindViewHolder(vh, i, vh.getUnmodifiedPayloads());
            vh.clearPayload();
            ViewGroup.LayoutParams layoutParams = vh.itemView.getLayoutParams();
            if (layoutParams instanceof C0663j) {
                ((C0663j) layoutParams).f3521e = true;
            }
            TraceCompat.m24472a();
        }

        public void setHasStableIds(boolean z) {
            if (!hasObservers()) {
                this.mHasStableIds = z;
                return;
            }
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }

        public final boolean hasStableIds() {
            return this.mHasStableIds;
        }

        public final boolean hasObservers() {
            return this.mObservable.m22768a();
        }

        public void registerAdapterDataObserver(AbstractC0649c cVar) {
            this.mObservable.registerObserver(cVar);
        }

        public void unregisterAdapterDataObserver(AbstractC0649c cVar) {
            this.mObservable.unregisterObserver(cVar);
        }

        public final void notifyDataSetChanged() {
            this.mObservable.m22765b();
        }

        public final void notifyItemChanged(int i) {
            this.mObservable.m22767a(i, 1);
        }

        public final void notifyItemChanged(int i, Object obj) {
            this.mObservable.m22766a(i, 1, obj);
        }

        public final void notifyItemRangeChanged(int i, int i2) {
            this.mObservable.m22767a(i, i2);
        }

        public final void notifyItemRangeChanged(int i, int i2, Object obj) {
            this.mObservable.m22766a(i, i2, obj);
        }

        public final void notifyItemInserted(int i) {
            this.mObservable.m22764b(i, 1);
        }

        public final void notifyItemMoved(int i, int i2) {
            this.mObservable.m22762d(i, i2);
        }

        public final void notifyItemRangeInserted(int i, int i2) {
            this.mObservable.m22764b(i, i2);
        }

        public final void notifyItemRemoved(int i) {
            this.mObservable.m22763c(i, 1);
        }

        public final void notifyItemRangeRemoved(int i, int i2) {
            this.mObservable.m22763c(i, i2);
        }
    }

    void dispatchChildDetached(View view) {
        AbstractC0681x childViewHolderInt = getChildViewHolderInt(view);
        onChildDetachedFromWindow(view);
        AbstractC0647a aVar = this.mAdapter;
        if (!(aVar == null || childViewHolderInt == null)) {
            aVar.onViewDetachedFromWindow(childViewHolderInt);
        }
        List<AbstractC0664k> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).mo3508b(view);
            }
        }
    }

    void dispatchChildAttached(View view) {
        AbstractC0681x childViewHolderInt = getChildViewHolderInt(view);
        onChildAttachedToWindow(view);
        AbstractC0647a aVar = this.mAdapter;
        if (!(aVar == null || childViewHolderInt == null)) {
            aVar.onViewAttachedToWindow(childViewHolderInt);
        }
        List<AbstractC0664k> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).mo3509a(view);
            }
        }
    }

    /* renamed from: android.support.v7.widget.RecyclerView$i */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0658i {
        ChildHelper mChildHelper;
        private int mHeight;
        private int mHeightMode;
        int mPrefetchMaxCountObserved;
        boolean mPrefetchMaxObservedInInitialPrefetch;
        RecyclerView mRecyclerView;
        AbstractC0675t mSmoothScroller;
        private int mWidth;
        private int mWidthMode;
        private final ViewBoundsCheck.AbstractC0773b mHorizontalBoundCheckCallback = new ViewBoundsCheck.AbstractC0773b() { // from class: android.support.v7.widget.RecyclerView.i.1
            @Override // android.support.p036v7.widget.ViewBoundsCheck.AbstractC0773b
            /* renamed from: a */
            public View mo21921a(int i) {
                return AbstractC0658i.this.getChildAt(i);
            }

            @Override // android.support.p036v7.widget.ViewBoundsCheck.AbstractC0773b
            /* renamed from: a */
            public int mo21922a() {
                return AbstractC0658i.this.getPaddingLeft();
            }

            @Override // android.support.p036v7.widget.ViewBoundsCheck.AbstractC0773b
            /* renamed from: b */
            public int mo21919b() {
                return AbstractC0658i.this.getWidth() - AbstractC0658i.this.getPaddingRight();
            }

            @Override // android.support.p036v7.widget.ViewBoundsCheck.AbstractC0773b
            /* renamed from: a */
            public int mo21920a(View view) {
                return AbstractC0658i.this.getDecoratedLeft(view) - ((C0663j) view.getLayoutParams()).leftMargin;
            }

            @Override // android.support.p036v7.widget.ViewBoundsCheck.AbstractC0773b
            /* renamed from: b */
            public int mo21918b(View view) {
                return AbstractC0658i.this.getDecoratedRight(view) + ((C0663j) view.getLayoutParams()).rightMargin;
            }
        };
        private final ViewBoundsCheck.AbstractC0773b mVerticalBoundCheckCallback = new ViewBoundsCheck.AbstractC0773b() { // from class: android.support.v7.widget.RecyclerView.i.2
            @Override // android.support.p036v7.widget.ViewBoundsCheck.AbstractC0773b
            /* renamed from: a */
            public View mo21921a(int i) {
                return AbstractC0658i.this.getChildAt(i);
            }

            @Override // android.support.p036v7.widget.ViewBoundsCheck.AbstractC0773b
            /* renamed from: a */
            public int mo21922a() {
                return AbstractC0658i.this.getPaddingTop();
            }

            @Override // android.support.p036v7.widget.ViewBoundsCheck.AbstractC0773b
            /* renamed from: b */
            public int mo21919b() {
                return AbstractC0658i.this.getHeight() - AbstractC0658i.this.getPaddingBottom();
            }

            @Override // android.support.p036v7.widget.ViewBoundsCheck.AbstractC0773b
            /* renamed from: a */
            public int mo21920a(View view) {
                return AbstractC0658i.this.getDecoratedTop(view) - ((C0663j) view.getLayoutParams()).topMargin;
            }

            @Override // android.support.p036v7.widget.ViewBoundsCheck.AbstractC0773b
            /* renamed from: b */
            public int mo21918b(View view) {
                return AbstractC0658i.this.getDecoratedBottom(view) + ((C0663j) view.getLayoutParams()).bottomMargin;
            }
        };
        ViewBoundsCheck mHorizontalBoundCheck = new ViewBoundsCheck(this.mHorizontalBoundCheckCallback);
        ViewBoundsCheck mVerticalBoundCheck = new ViewBoundsCheck(this.mVerticalBoundCheckCallback);
        boolean mRequestedSimpleAnimations = false;
        boolean mIsAttachedToWindow = false;
        boolean mAutoMeasure = false;
        private boolean mMeasurementCacheEnabled = true;
        private boolean mItemPrefetchEnabled = true;

        /* renamed from: android.support.v7.widget.RecyclerView$i$a */
        /* loaded from: classes.dex */
        public interface AbstractC0661a {
            /* renamed from: b */
            void mo22245b(int i, int i2);
        }

        /* renamed from: android.support.v7.widget.RecyclerView$i$b */
        /* loaded from: classes.dex */
        public static class C0662b {

            /* renamed from: a */
            public int f3515a;

            /* renamed from: b */
            public int f3516b;

            /* renamed from: c */
            public boolean f3517c;

            /* renamed from: d */
            public boolean f3518d;
        }

        public boolean canScrollHorizontally() {
            return false;
        }

        public boolean canScrollVertically() {
            return false;
        }

        public boolean checkLayoutParams(C0663j jVar) {
            return jVar != null;
        }

        public void collectAdjacentPrefetchPositions(int i, int i2, C0678u uVar, AbstractC0661a aVar) {
        }

        public void collectInitialPrefetchPositions(int i, AbstractC0661a aVar) {
        }

        public int computeHorizontalScrollExtent(C0678u uVar) {
            return 0;
        }

        public int computeHorizontalScrollOffset(C0678u uVar) {
            return 0;
        }

        public int computeHorizontalScrollRange(C0678u uVar) {
            return 0;
        }

        public int computeVerticalScrollExtent(C0678u uVar) {
            return 0;
        }

        public int computeVerticalScrollOffset(C0678u uVar) {
            return 0;
        }

        public int computeVerticalScrollRange(C0678u uVar) {
            return 0;
        }

        public abstract C0663j generateDefaultLayoutParams();

        public int getBaseline() {
            return -1;
        }

        public int getSelectionModeForAccessibility(C0670p pVar, C0678u uVar) {
            return 0;
        }

        public boolean isLayoutHierarchical(C0670p pVar, C0678u uVar) {
            return false;
        }

        public void onAdapterChanged(AbstractC0647a aVar, AbstractC0647a aVar2) {
        }

        public boolean onAddFocusables(RecyclerView recyclerView, ArrayList<View> arrayList, int i, int i2) {
            return false;
        }

        public void onAttachedToWindow(RecyclerView recyclerView) {
        }

        @Deprecated
        public void onDetachedFromWindow(RecyclerView recyclerView) {
        }

        public View onFocusSearchFailed(View view, int i, C0670p pVar, C0678u uVar) {
            return null;
        }

        public View onInterceptFocusSearch(View view, int i) {
            return null;
        }

        public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        }

        public void onItemsChanged(RecyclerView recyclerView) {
        }

        public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        }

        public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        }

        public void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
        }

        public void onLayoutCompleted(C0678u uVar) {
        }

        public void onRestoreInstanceState(Parcelable parcelable) {
        }

        public Parcelable onSaveInstanceState() {
            return null;
        }

        public void onScrollStateChanged(int i) {
        }

        public boolean performAccessibilityActionForItem(C0670p pVar, C0678u uVar, View view, int i, Bundle bundle) {
            return false;
        }

        public int scrollHorizontallyBy(int i, C0670p pVar, C0678u uVar) {
            return 0;
        }

        public void scrollToPosition(int i) {
        }

        public int scrollVerticallyBy(int i, C0670p pVar, C0678u uVar) {
            return 0;
        }

        boolean shouldMeasureTwice() {
            return false;
        }

        public boolean supportsPredictiveItemAnimations() {
            return false;
        }

        void setRecyclerView(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.mRecyclerView = null;
                this.mChildHelper = null;
                this.mWidth = 0;
                this.mHeight = 0;
            } else {
                this.mRecyclerView = recyclerView;
                this.mChildHelper = recyclerView.mChildHelper;
                this.mWidth = recyclerView.getWidth();
                this.mHeight = recyclerView.getHeight();
            }
            this.mWidthMode = NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE;
            this.mHeightMode = NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE;
        }

        void setMeasureSpecs(int i, int i2) {
            this.mWidth = View.MeasureSpec.getSize(i);
            this.mWidthMode = View.MeasureSpec.getMode(i);
            if (this.mWidthMode == 0 && !RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
                this.mWidth = 0;
            }
            this.mHeight = View.MeasureSpec.getSize(i2);
            this.mHeightMode = View.MeasureSpec.getMode(i2);
            if (this.mHeightMode == 0 && !RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
                this.mHeight = 0;
            }
        }

        void setMeasuredDimensionFromChildren(int i, int i2) {
            int childCount = getChildCount();
            if (childCount == 0) {
                this.mRecyclerView.defaultOnMeasure(i, i2);
                return;
            }
            int i3 = Filter.MAX;
            int i4 = Filter.MAX;
            int i5 = Integer.MIN_VALUE;
            int i6 = Integer.MIN_VALUE;
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                Rect rect = this.mRecyclerView.mTempRect;
                getDecoratedBoundsWithMargins(childAt, rect);
                if (rect.left < i3) {
                    i3 = rect.left;
                }
                if (rect.right > i5) {
                    i5 = rect.right;
                }
                if (rect.top < i4) {
                    i4 = rect.top;
                }
                if (rect.bottom > i6) {
                    i6 = rect.bottom;
                }
            }
            this.mRecyclerView.mTempRect.set(i3, i4, i5, i6);
            setMeasuredDimension(this.mRecyclerView.mTempRect, i, i2);
        }

        public void setMeasuredDimension(Rect rect, int i, int i2) {
            setMeasuredDimension(chooseSize(i, rect.width() + getPaddingLeft() + getPaddingRight(), getMinimumWidth()), chooseSize(i2, rect.height() + getPaddingTop() + getPaddingBottom(), getMinimumHeight()));
        }

        public void requestLayout() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public void assertInLayoutOrScroll(String str) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.assertInLayoutOrScroll(str);
            }
        }

        public static int chooseSize(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i2, i3) : size;
            }
            return Math.min(size, Math.max(i2, i3));
        }

        public void assertNotInLayoutOrScroll(String str) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.assertNotInLayoutOrScroll(str);
            }
        }

        @Deprecated
        public void setAutoMeasureEnabled(boolean z) {
            this.mAutoMeasure = z;
        }

        public boolean isAutoMeasureEnabled() {
            return this.mAutoMeasure;
        }

        public final void setItemPrefetchEnabled(boolean z) {
            if (z != this.mItemPrefetchEnabled) {
                this.mItemPrefetchEnabled = z;
                this.mPrefetchMaxCountObserved = 0;
                RecyclerView recyclerView = this.mRecyclerView;
                if (recyclerView != null) {
                    recyclerView.mRecycler.m22710b();
                }
            }
        }

        public final boolean isItemPrefetchEnabled() {
            return this.mItemPrefetchEnabled;
        }

        void dispatchAttachedToWindow(RecyclerView recyclerView) {
            this.mIsAttachedToWindow = true;
            onAttachedToWindow(recyclerView);
        }

        void dispatchDetachedFromWindow(RecyclerView recyclerView, C0670p pVar) {
            this.mIsAttachedToWindow = false;
            onDetachedFromWindow(recyclerView, pVar);
        }

        public boolean isAttachedToWindow() {
            return this.mIsAttachedToWindow;
        }

        public void postOnAnimation(Runnable runnable) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                ViewCompat.m23686a(recyclerView, runnable);
            }
        }

        public boolean removeCallbacks(Runnable runnable) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public void onDetachedFromWindow(RecyclerView recyclerView, C0670p pVar) {
            onDetachedFromWindow(recyclerView);
        }

        public boolean getClipToPadding() {
            RecyclerView recyclerView = this.mRecyclerView;
            return recyclerView != null && recyclerView.mClipToPadding;
        }

        public void onLayoutChildren(C0670p pVar, C0678u uVar) {
            Log.e(RecyclerView.TAG, "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public C0663j generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof C0663j) {
                return new C0663j((C0663j) layoutParams);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                return new C0663j((ViewGroup.MarginLayoutParams) layoutParams);
            }
            return new C0663j(layoutParams);
        }

        public C0663j generateLayoutParams(Context context, AttributeSet attributeSet) {
            return new C0663j(context, attributeSet);
        }

        public void smoothScrollToPosition(RecyclerView recyclerView, C0678u uVar, int i) {
            Log.e(RecyclerView.TAG, "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public void startSmoothScroll(AbstractC0675t tVar) {
            AbstractC0675t tVar2 = this.mSmoothScroller;
            if (!(tVar2 == null || tVar == tVar2 || !tVar2.m22666h())) {
                this.mSmoothScroller.m22668f();
            }
            this.mSmoothScroller = tVar;
            this.mSmoothScroller.m22674a(this.mRecyclerView, this);
        }

        public boolean isSmoothScrolling() {
            AbstractC0675t tVar = this.mSmoothScroller;
            return tVar != null && tVar.m22666h();
        }

        public int getLayoutDirection() {
            return ViewCompat.m23671f(this.mRecyclerView);
        }

        public void endAnimation(View view) {
            if (this.mRecyclerView.mItemAnimator != null) {
                this.mRecyclerView.mItemAnimator.mo3198d(RecyclerView.getChildViewHolderInt(view));
            }
        }

        public void addDisappearingView(View view) {
            addDisappearingView(view, -1);
        }

        public void addDisappearingView(View view, int i) {
            addViewInt(view, i, true);
        }

        public void addView(View view) {
            addView(view, -1);
        }

        public void addView(View view, int i) {
            addViewInt(view, i, false);
        }

        private void addViewInt(View view, int i, boolean z) {
            AbstractC0681x childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (z || childViewHolderInt.isRemoved()) {
                this.mRecyclerView.mViewInfoStore.m21904e(childViewHolderInt);
            } else {
                this.mRecyclerView.mViewInfoStore.m21903f(childViewHolderInt);
            }
            C0663j jVar = (C0663j) view.getLayoutParams();
            if (childViewHolderInt.wasReturnedFromScrap() || childViewHolderInt.isScrap()) {
                if (childViewHolderInt.isScrap()) {
                    childViewHolderInt.unScrap();
                } else {
                    childViewHolderInt.clearReturnedFromScrapFlag();
                }
                this.mChildHelper.m22363a(view, i, view.getLayoutParams(), false);
            } else if (view.getParent() == this.mRecyclerView) {
                int b = this.mChildHelper.m22358b(view);
                if (i == -1) {
                    i = this.mChildHelper.m22360b();
                }
                if (b == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.mRecyclerView.indexOfChild(view) + this.mRecyclerView.exceptionLabel());
                } else if (b != i) {
                    this.mRecyclerView.mLayout.moveView(b, i);
                }
            } else {
                this.mChildHelper.m22362a(view, i, false);
                jVar.f3521e = true;
                AbstractC0675t tVar = this.mSmoothScroller;
                if (tVar != null && tVar.m22666h()) {
                    this.mSmoothScroller.m22672b(view);
                }
            }
            if (jVar.f3522f) {
                childViewHolderInt.itemView.invalidate();
                jVar.f3522f = false;
            }
        }

        public void removeView(View view) {
            this.mChildHelper.m22364a(view);
        }

        public void removeViewAt(int i) {
            if (getChildAt(i) != null) {
                this.mChildHelper.m22365a(i);
            }
        }

        public void removeAllViews() {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                this.mChildHelper.m22365a(childCount);
            }
        }

        public int getPosition(View view) {
            return ((C0663j) view.getLayoutParams()).m22738f();
        }

        public int getItemViewType(View view) {
            return RecyclerView.getChildViewHolderInt(view).getItemViewType();
        }

        public View findContainingItemView(View view) {
            View findContainingItemView;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || (findContainingItemView = recyclerView.findContainingItemView(view)) == null || this.mChildHelper.m22355c(findContainingItemView)) {
                return null;
            }
            return findContainingItemView;
        }

        public View findViewByPosition(int i) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                AbstractC0681x childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt);
                if (childViewHolderInt != null && childViewHolderInt.getLayoutPosition() == i && !childViewHolderInt.shouldIgnore() && (this.mRecyclerView.mState.m22658a() || !childViewHolderInt.isRemoved())) {
                    return childAt;
                }
            }
            return null;
        }

        public void detachView(View view) {
            int b = this.mChildHelper.m22358b(view);
            if (b >= 0) {
                detachViewInternal(b, view);
            }
        }

        public void detachViewAt(int i) {
            detachViewInternal(i, getChildAt(i));
        }

        private void detachViewInternal(int i, View view) {
            this.mChildHelper.m22352e(i);
        }

        public void attachView(View view, int i, C0663j jVar) {
            AbstractC0681x childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt.isRemoved()) {
                this.mRecyclerView.mViewInfoStore.m21904e(childViewHolderInt);
            } else {
                this.mRecyclerView.mViewInfoStore.m21903f(childViewHolderInt);
            }
            this.mChildHelper.m22363a(view, i, jVar, childViewHolderInt.isRemoved());
        }

        public void attachView(View view, int i) {
            attachView(view, i, (C0663j) view.getLayoutParams());
        }

        public void attachView(View view) {
            attachView(view, -1);
        }

        public void removeDetachedView(View view) {
            this.mRecyclerView.removeDetachedView(view, false);
        }

        public void moveView(int i, int i2) {
            View childAt = getChildAt(i);
            if (childAt != null) {
                detachViewAt(i);
                attachView(childAt, i2);
                return;
            }
            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i + this.mRecyclerView.toString());
        }

        public void detachAndScrapView(View view, C0670p pVar) {
            scrapOrRecycleView(pVar, this.mChildHelper.m22358b(view), view);
        }

        public void detachAndScrapViewAt(int i, C0670p pVar) {
            scrapOrRecycleView(pVar, i, getChildAt(i));
        }

        public void removeAndRecycleView(View view, C0670p pVar) {
            removeView(view);
            pVar.m22712a(view);
        }

        public void removeAndRecycleViewAt(int i, C0670p pVar) {
            View childAt = getChildAt(i);
            removeViewAt(i);
            pVar.m22712a(childAt);
        }

        public int getChildCount() {
            ChildHelper agVar = this.mChildHelper;
            if (agVar != null) {
                return agVar.m22360b();
            }
            return 0;
        }

        public View getChildAt(int i) {
            ChildHelper agVar = this.mChildHelper;
            if (agVar != null) {
                return agVar.m22359b(i);
            }
            return null;
        }

        public int getWidthMode() {
            return this.mWidthMode;
        }

        public int getHeightMode() {
            return this.mHeightMode;
        }

        public int getWidth() {
            return this.mWidth;
        }

        public int getHeight() {
            return this.mHeight;
        }

        public int getPaddingLeft() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public int getPaddingTop() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int getPaddingRight() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public int getPaddingBottom() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public int getPaddingStart() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return ViewCompat.m23669g(recyclerView);
            }
            return 0;
        }

        public int getPaddingEnd() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return ViewCompat.m23667h(recyclerView);
            }
            return 0;
        }

        public boolean isFocused() {
            RecyclerView recyclerView = this.mRecyclerView;
            return recyclerView != null && recyclerView.isFocused();
        }

        public boolean hasFocus() {
            RecyclerView recyclerView = this.mRecyclerView;
            return recyclerView != null && recyclerView.hasFocus();
        }

        public View getFocusedChild() {
            View focusedChild;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.mChildHelper.m22355c(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public int getItemCount() {
            RecyclerView recyclerView = this.mRecyclerView;
            AbstractC0647a adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.getItemCount();
            }
            return 0;
        }

        public void offsetChildrenHorizontal(int i) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.offsetChildrenHorizontal(i);
            }
        }

        public void offsetChildrenVertical(int i) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.offsetChildrenVertical(i);
            }
        }

        public void ignoreView(View view) {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.mRecyclerView;
            if (parent != recyclerView || recyclerView.indexOfChild(view) == -1) {
                throw new IllegalArgumentException("View should be fully attached to be ignored" + this.mRecyclerView.exceptionLabel());
            }
            AbstractC0681x childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            childViewHolderInt.addFlags(128);
            this.mRecyclerView.mViewInfoStore.m21902g(childViewHolderInt);
        }

        public void stopIgnoringView(View view) {
            AbstractC0681x childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            childViewHolderInt.stopIgnoring();
            childViewHolderInt.resetInternal();
            childViewHolderInt.addFlags(4);
        }

        public void detachAndScrapAttachedViews(C0670p pVar) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                scrapOrRecycleView(pVar, childCount, getChildAt(childCount));
            }
        }

        private void scrapOrRecycleView(C0670p pVar, int i, View view) {
            AbstractC0681x childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (!childViewHolderInt.shouldIgnore()) {
                if (!childViewHolderInt.isInvalid() || childViewHolderInt.isRemoved() || this.mRecyclerView.mAdapter.hasStableIds()) {
                    detachViewAt(i);
                    pVar.m22700c(view);
                    this.mRecyclerView.mViewInfoStore.m21901h(childViewHolderInt);
                    return;
                }
                removeViewAt(i);
                pVar.m22706b(childViewHolderInt);
            }
        }

        void removeAndRecycleScrapInt(C0670p pVar) {
            int e = pVar.m22696e();
            for (int i = e - 1; i >= 0; i--) {
                View e2 = pVar.m22695e(i);
                AbstractC0681x childViewHolderInt = RecyclerView.getChildViewHolderInt(e2);
                if (!childViewHolderInt.shouldIgnore()) {
                    childViewHolderInt.setIsRecyclable(false);
                    if (childViewHolderInt.isTmpDetached()) {
                        this.mRecyclerView.removeDetachedView(e2, false);
                    }
                    if (this.mRecyclerView.mItemAnimator != null) {
                        this.mRecyclerView.mItemAnimator.mo3198d(childViewHolderInt);
                    }
                    childViewHolderInt.setIsRecyclable(true);
                    pVar.m22705b(e2);
                }
            }
            pVar.m22693f();
            if (e > 0) {
                this.mRecyclerView.invalidate();
            }
        }

        public void measureChild(View view, int i, int i2) {
            C0663j jVar = (C0663j) view.getLayoutParams();
            Rect itemDecorInsetsForChild = this.mRecyclerView.getItemDecorInsetsForChild(view);
            int i3 = i + itemDecorInsetsForChild.left + itemDecorInsetsForChild.right;
            int i4 = i2 + itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom;
            int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + i3, jVar.width, canScrollHorizontally());
            int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + i4, jVar.height, canScrollVertically());
            if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, jVar)) {
                view.measure(childMeasureSpec, childMeasureSpec2);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean shouldReMeasureChild(View view, int i, int i2, C0663j jVar) {
            return !this.mMeasurementCacheEnabled || !isMeasurementUpToDate(view.getMeasuredWidth(), i, jVar.width) || !isMeasurementUpToDate(view.getMeasuredHeight(), i2, jVar.height);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean shouldMeasureChild(View view, int i, int i2, C0663j jVar) {
            return view.isLayoutRequested() || !this.mMeasurementCacheEnabled || !isMeasurementUpToDate(view.getWidth(), i, jVar.width) || !isMeasurementUpToDate(view.getHeight(), i2, jVar.height);
        }

        public boolean isMeasurementCacheEnabled() {
            return this.mMeasurementCacheEnabled;
        }

        public void setMeasurementCacheEnabled(boolean z) {
            this.mMeasurementCacheEnabled = z;
        }

        private static boolean isMeasurementUpToDate(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 > 0 && i != i3) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i;
            }
            return true;
        }

        public void measureChildWithMargins(View view, int i, int i2) {
            C0663j jVar = (C0663j) view.getLayoutParams();
            Rect itemDecorInsetsForChild = this.mRecyclerView.getItemDecorInsetsForChild(view);
            int i3 = i + itemDecorInsetsForChild.left + itemDecorInsetsForChild.right;
            int i4 = i2 + itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom;
            int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + jVar.leftMargin + jVar.rightMargin + i3, jVar.width, canScrollHorizontally());
            int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + jVar.topMargin + jVar.bottomMargin + i4, jVar.height, canScrollVertically());
            if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, jVar)) {
                view.measure(childMeasureSpec, childMeasureSpec2);
            }
        }

        @Deprecated
        public static int getChildMeasureSpec(int i, int i2, int i3, boolean z) {
            int i4 = i - i2;
            int i5 = 0;
            int max = Math.max(0, i4);
            if (z) {
                if (i3 >= 0) {
                    max = i3;
                    i5 = NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE;
                } else {
                    max = 0;
                }
            } else if (i3 >= 0) {
                max = i3;
                i5 = NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE;
            } else if (i3 == -1) {
                i5 = NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE;
            } else if (i3 == -2) {
                i5 = Integer.MIN_VALUE;
            } else {
                max = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(max, i5);
        }

        public static int getChildMeasureSpec(int i, int i2, int i3, int i4, boolean z) {
            int i5 = i - i3;
            i2 = 0;
            int max = Math.max(0, i5);
            if (z) {
                if (i4 >= 0) {
                    max = i4;
                    i2 = NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE;
                } else if (i4 == -1) {
                    if (i2 != Integer.MIN_VALUE) {
                        if (i2 == 0) {
                            i2 = 0;
                            max = 0;
                        } else if (i2 != 1073741824) {
                            i2 = 0;
                            max = 0;
                        }
                    }
                    max = max;
                } else {
                    if (i4 == -2) {
                        max = 0;
                    }
                    max = 0;
                }
            } else if (i4 >= 0) {
                max = i4;
                i2 = NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE;
            } else if (i4 == -1) {
                i2 = i2;
            } else {
                if (i4 == -2) {
                    if (i2 == Integer.MIN_VALUE || i2 == 1073741824) {
                        i2 = Integer.MIN_VALUE;
                    }
                }
                max = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(max, i2);
        }

        public int getDecoratedMeasuredWidth(View view) {
            Rect rect = ((C0663j) view.getLayoutParams()).f3520d;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public int getDecoratedMeasuredHeight(View view) {
            Rect rect = ((C0663j) view.getLayoutParams()).f3520d;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public void layoutDecorated(View view, int i, int i2, int i3, int i4) {
            Rect rect = ((C0663j) view.getLayoutParams()).f3520d;
            view.layout(i + rect.left, i2 + rect.top, i3 - rect.right, i4 - rect.bottom);
        }

        public void layoutDecoratedWithMargins(View view, int i, int i2, int i3, int i4) {
            C0663j jVar = (C0663j) view.getLayoutParams();
            Rect rect = jVar.f3520d;
            view.layout(i + rect.left + jVar.leftMargin, i2 + rect.top + jVar.topMargin, (i3 - rect.right) - jVar.rightMargin, (i4 - rect.bottom) - jVar.bottomMargin);
        }

        public void getTransformedBoundingBox(View view, boolean z, Rect rect) {
            Matrix matrix;
            if (z) {
                Rect rect2 = ((C0663j) view.getLayoutParams()).f3520d;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (!(this.mRecyclerView == null || (matrix = view.getMatrix()) == null || matrix.isIdentity())) {
                RectF rectF = this.mRecyclerView.mTempRectF;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public void getDecoratedBoundsWithMargins(View view, Rect rect) {
            RecyclerView.getDecoratedBoundsWithMarginsInt(view, rect);
        }

        public int getDecoratedLeft(View view) {
            return view.getLeft() - getLeftDecorationWidth(view);
        }

        public int getDecoratedTop(View view) {
            return view.getTop() - getTopDecorationHeight(view);
        }

        public int getDecoratedRight(View view) {
            return view.getRight() + getRightDecorationWidth(view);
        }

        public int getDecoratedBottom(View view) {
            return view.getBottom() + getBottomDecorationHeight(view);
        }

        public void calculateItemDecorationsForChild(View view, Rect rect) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.getItemDecorInsetsForChild(view));
            }
        }

        public int getTopDecorationHeight(View view) {
            return ((C0663j) view.getLayoutParams()).f3520d.top;
        }

        public int getBottomDecorationHeight(View view) {
            return ((C0663j) view.getLayoutParams()).f3520d.bottom;
        }

        public int getLeftDecorationWidth(View view) {
            return ((C0663j) view.getLayoutParams()).f3520d.left;
        }

        public int getRightDecorationWidth(View view) {
            return ((C0663j) view.getLayoutParams()).f3520d.right;
        }

        private int[] getChildRectangleOnScreenScrollAmount(RecyclerView recyclerView, View view, Rect rect, boolean z) {
            int[] iArr = new int[2];
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int width2 = rect.width() + left;
            int height2 = rect.height() + top;
            int i = left - paddingLeft;
            int min = Math.min(0, i);
            int i2 = top - paddingTop;
            int min2 = Math.min(0, i2);
            int i3 = width2 - width;
            int max = Math.max(0, i3);
            int max2 = Math.max(0, height2 - height);
            if (getLayoutDirection() != 1) {
                max = min != 0 ? min : Math.min(i, max);
            } else if (max == 0) {
                max = Math.max(min, i3);
            }
            if (min2 == 0) {
                min2 = Math.min(i2, max2);
            }
            iArr[0] = max;
            iArr[1] = min2;
            return iArr;
        }

        public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z) {
            return requestChildRectangleOnScreen(recyclerView, view, rect, z, false);
        }

        public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            int[] childRectangleOnScreenScrollAmount = getChildRectangleOnScreenScrollAmount(recyclerView, view, rect, z);
            int i = childRectangleOnScreenScrollAmount[0];
            int i2 = childRectangleOnScreenScrollAmount[1];
            if ((z2 && !isFocusedChildVisibleAfterScrolling(recyclerView, i, i2)) || (i == 0 && i2 == 0)) {
                return false;
            }
            if (z) {
                recyclerView.scrollBy(i, i2);
            } else {
                recyclerView.smoothScrollBy(i, i2);
            }
            return true;
        }

        public boolean isViewPartiallyVisible(View view, boolean z, boolean z2) {
            boolean z3 = this.mHorizontalBoundCheck.m21928a(view, 24579) && this.mVerticalBoundCheck.m21928a(view, 24579);
            return z ? z3 : !z3;
        }

        private boolean isFocusedChildVisibleAfterScrolling(RecyclerView recyclerView, int i, int i2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            Rect rect = this.mRecyclerView.mTempRect;
            getDecoratedBoundsWithMargins(focusedChild, rect);
            return rect.left - i < width && rect.right - i > paddingLeft && rect.top - i2 < height && rect.bottom - i2 > paddingTop;
        }

        @Deprecated
        public boolean onRequestChildFocus(RecyclerView recyclerView, View view, View view2) {
            return isSmoothScrolling() || recyclerView.isComputingLayout();
        }

        public boolean onRequestChildFocus(RecyclerView recyclerView, C0678u uVar, View view, View view2) {
            return onRequestChildFocus(recyclerView, view, view2);
        }

        public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
            onItemsUpdated(recyclerView, i, i2);
        }

        public void onMeasure(C0670p pVar, C0678u uVar, int i, int i2) {
            this.mRecyclerView.defaultOnMeasure(i, i2);
        }

        public void setMeasuredDimension(int i, int i2) {
            this.mRecyclerView.setMeasuredDimension(i, i2);
        }

        public int getMinimumWidth() {
            return ViewCompat.m23665i(this.mRecyclerView);
        }

        public int getMinimumHeight() {
            return ViewCompat.m23664j(this.mRecyclerView);
        }

        void stopSmoothScroller() {
            AbstractC0675t tVar = this.mSmoothScroller;
            if (tVar != null) {
                tVar.m22668f();
            }
        }

        void onSmoothScrollerStopped(AbstractC0675t tVar) {
            if (this.mSmoothScroller == tVar) {
                this.mSmoothScroller = null;
            }
        }

        public void removeAndRecycleAllViews(C0670p pVar) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                if (!RecyclerView.getChildViewHolderInt(getChildAt(childCount)).shouldIgnore()) {
                    removeAndRecycleViewAt(childCount, pVar);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfoCompat cVar) {
            onInitializeAccessibilityNodeInfo(this.mRecyclerView.mRecycler, this.mRecyclerView.mState, cVar);
        }

        public void onInitializeAccessibilityNodeInfo(C0670p pVar, C0678u uVar, AccessibilityNodeInfoCompat cVar) {
            if (this.mRecyclerView.canScrollVertically(-1) || this.mRecyclerView.canScrollHorizontally(-1)) {
                cVar.m23814a(8192);
                cVar.m23801c(true);
            }
            if (this.mRecyclerView.canScrollVertically(1) || this.mRecyclerView.canScrollHorizontally(1)) {
                cVar.m23814a(4096);
                cVar.m23801c(true);
            }
            cVar.m23809a(AccessibilityNodeInfoCompat.C0478a.m23785a(getRowCountForAccessibility(pVar, uVar), getColumnCountForAccessibility(pVar, uVar), isLayoutHierarchical(pVar, uVar), getSelectionModeForAccessibility(pVar, uVar)));
        }

        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            onInitializeAccessibilityEvent(this.mRecyclerView.mRecycler, this.mRecyclerView.mState, accessibilityEvent);
        }

        public void onInitializeAccessibilityEvent(C0670p pVar, C0678u uVar, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null && accessibilityEvent != null) {
                boolean z = true;
                if (!recyclerView.canScrollVertically(1) && !this.mRecyclerView.canScrollVertically(-1) && !this.mRecyclerView.canScrollHorizontally(-1) && !this.mRecyclerView.canScrollHorizontally(1)) {
                    z = false;
                }
                accessibilityEvent.setScrollable(z);
                if (this.mRecyclerView.mAdapter != null) {
                    accessibilityEvent.setItemCount(this.mRecyclerView.mAdapter.getItemCount());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void onInitializeAccessibilityNodeInfoForItem(View view, AccessibilityNodeInfoCompat cVar) {
            AbstractC0681x childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && !this.mChildHelper.m22355c(childViewHolderInt.itemView)) {
                onInitializeAccessibilityNodeInfoForItem(this.mRecyclerView.mRecycler, this.mRecyclerView.mState, view, cVar);
            }
        }

        public void onInitializeAccessibilityNodeInfoForItem(C0670p pVar, C0678u uVar, View view, AccessibilityNodeInfoCompat cVar) {
            cVar.m23804b(AccessibilityNodeInfoCompat.C0479b.m23784a(canScrollVertically() ? getPosition(view) : 0, 1, canScrollHorizontally() ? getPosition(view) : 0, 1, false, false));
        }

        public void requestSimpleAnimationsInNextLayout() {
            this.mRequestedSimpleAnimations = true;
        }

        public int getRowCountForAccessibility(C0670p pVar, C0678u uVar) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || recyclerView.mAdapter == null || !canScrollVertically()) {
                return 1;
            }
            return this.mRecyclerView.mAdapter.getItemCount();
        }

        public int getColumnCountForAccessibility(C0670p pVar, C0678u uVar) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || recyclerView.mAdapter == null || !canScrollHorizontally()) {
                return 1;
            }
            return this.mRecyclerView.mAdapter.getItemCount();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean performAccessibilityAction(int i, Bundle bundle) {
            return performAccessibilityAction(this.mRecyclerView.mRecycler, this.mRecyclerView.mState, i, bundle);
        }

        public boolean performAccessibilityAction(C0670p pVar, C0678u uVar, int i, Bundle bundle) {
            int i2;
            int i3;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null) {
                return false;
            }
            if (i == 4096) {
                i3 = recyclerView.canScrollVertically(1) ? (getHeight() - getPaddingTop()) - getPaddingBottom() : 0;
                i2 = this.mRecyclerView.canScrollHorizontally(1) ? (getWidth() - getPaddingLeft()) - getPaddingRight() : 0;
            } else if (i != 8192) {
                i3 = 0;
                i2 = 0;
            } else {
                i3 = recyclerView.canScrollVertically(-1) ? -((getHeight() - getPaddingTop()) - getPaddingBottom()) : 0;
                i2 = this.mRecyclerView.canScrollHorizontally(-1) ? -((getWidth() - getPaddingLeft()) - getPaddingRight()) : 0;
            }
            if (i3 == 0 && i2 == 0) {
                return false;
            }
            this.mRecyclerView.smoothScrollBy(i2, i3);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean performAccessibilityActionForItem(View view, int i, Bundle bundle) {
            return performAccessibilityActionForItem(this.mRecyclerView.mRecycler, this.mRecyclerView.mState, view, i, bundle);
        }

        public static C0662b getProperties(Context context, AttributeSet attributeSet, int i, int i2) {
            C0662b bVar = new C0662b();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0589a.C0591b.RecyclerView, i, i2);
            bVar.f3515a = obtainStyledAttributes.getInt(C0589a.C0591b.RecyclerView_android_orientation, 1);
            bVar.f3516b = obtainStyledAttributes.getInt(C0589a.C0591b.RecyclerView_spanCount, 1);
            bVar.f3517c = obtainStyledAttributes.getBoolean(C0589a.C0591b.RecyclerView_reverseLayout, false);
            bVar.f3518d = obtainStyledAttributes.getBoolean(C0589a.C0591b.RecyclerView_stackFromEnd, false);
            obtainStyledAttributes.recycle();
            return bVar;
        }

        void setExactMeasureSpecsFrom(RecyclerView recyclerView) {
            setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean hasFlexibleChildInBothOrientations() {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                ViewGroup.LayoutParams layoutParams = getChildAt(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: android.support.v7.widget.RecyclerView$h */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0657h {
        @Deprecated
        public void onDraw(Canvas canvas, RecyclerView recyclerView) {
        }

        @Deprecated
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView) {
        }

        public void onDraw(Canvas canvas, RecyclerView recyclerView, C0678u uVar) {
            onDraw(canvas, recyclerView);
        }

        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, C0678u uVar) {
            onDrawOver(canvas, recyclerView);
        }

        @Deprecated
        public void getItemOffsets(Rect rect, int i, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, C0678u uVar) {
            getItemOffsets(rect, ((C0663j) view.getLayoutParams()).m22738f(), recyclerView);
        }
    }

    /* renamed from: android.support.v7.widget.RecyclerView$x */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0681x {
        static final int FLAG_ADAPTER_FULLUPDATE = 1024;
        static final int FLAG_ADAPTER_POSITION_UNKNOWN = 512;
        static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        static final int FLAG_BOUNCED_FROM_HIDDEN_LIST = 8192;
        static final int FLAG_BOUND = 1;
        static final int FLAG_IGNORE = 128;
        static final int FLAG_INVALID = 4;
        static final int FLAG_MOVED = 2048;
        static final int FLAG_NOT_RECYCLABLE = 16;
        static final int FLAG_REMOVED = 8;
        static final int FLAG_RETURNED_FROM_SCRAP = 32;
        static final int FLAG_SET_A11Y_ITEM_DELEGATE = 16384;
        static final int FLAG_TMP_DETACHED = 256;
        static final int FLAG_UPDATE = 2;
        private static final List<Object> FULLUPDATE_PAYLOADS = Collections.emptyList();
        static final int PENDING_ACCESSIBILITY_STATE_NOT_SET = -1;
        public final View itemView;
        int mFlags;
        WeakReference<RecyclerView> mNestedRecyclerView;
        RecyclerView mOwnerRecyclerView;
        int mPosition = -1;
        int mOldPosition = -1;
        long mItemId = -1;
        int mItemViewType = -1;
        int mPreLayoutPosition = -1;
        AbstractC0681x mShadowedHolder = null;
        AbstractC0681x mShadowingHolder = null;
        List<Object> mPayloads = null;
        List<Object> mUnmodifiedPayloads = null;
        private int mIsRecyclableCount = 0;
        C0670p mScrapContainer = null;
        boolean mInChangeScrap = false;
        private int mWasImportantForAccessibilityBeforeHidden = 0;
        int mPendingAccessibilityState = -1;

        public AbstractC0681x(View view) {
            if (view != null) {
                this.itemView = view;
                return;
            }
            throw new IllegalArgumentException("itemView may not be null");
        }

        void flagRemovedAndOffsetPosition(int i, int i2, boolean z) {
            addFlags(8);
            offsetPosition(i2, z);
            this.mPosition = i;
        }

        void offsetPosition(int i, boolean z) {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
            if (this.mPreLayoutPosition == -1) {
                this.mPreLayoutPosition = this.mPosition;
            }
            if (z) {
                this.mPreLayoutPosition += i;
            }
            this.mPosition += i;
            if (this.itemView.getLayoutParams() != null) {
                ((C0663j) this.itemView.getLayoutParams()).f3521e = true;
            }
        }

        void clearOldPosition() {
            this.mOldPosition = -1;
            this.mPreLayoutPosition = -1;
        }

        void saveOldPosition() {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean shouldIgnore() {
            return (this.mFlags & 128) != 0;
        }

        @Deprecated
        public final int getPosition() {
            int i = this.mPreLayoutPosition;
            return i == -1 ? this.mPosition : i;
        }

        public final int getLayoutPosition() {
            int i = this.mPreLayoutPosition;
            return i == -1 ? this.mPosition : i;
        }

        public final int getAdapterPosition() {
            RecyclerView recyclerView = this.mOwnerRecyclerView;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.getAdapterPositionFor(this);
        }

        public final int getOldPosition() {
            return this.mOldPosition;
        }

        public final long getItemId() {
            return this.mItemId;
        }

        public final int getItemViewType() {
            return this.mItemViewType;
        }

        boolean isScrap() {
            return this.mScrapContainer != null;
        }

        void unScrap() {
            this.mScrapContainer.m22701c(this);
        }

        boolean wasReturnedFromScrap() {
            return (this.mFlags & 32) != 0;
        }

        void clearReturnedFromScrapFlag() {
            this.mFlags &= -33;
        }

        void clearTmpDetachFlag() {
            this.mFlags &= -257;
        }

        void stopIgnoring() {
            this.mFlags &= -129;
        }

        void setScrapContainer(C0670p pVar, boolean z) {
            this.mScrapContainer = pVar;
            this.mInChangeScrap = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean isInvalid() {
            return (this.mFlags & 4) != 0;
        }

        boolean needsUpdate() {
            return (this.mFlags & 2) != 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean isBound() {
            return (this.mFlags & 1) != 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean isRemoved() {
            return (this.mFlags & 8) != 0;
        }

        boolean hasAnyOfTheFlags(int i) {
            return (i & this.mFlags) != 0;
        }

        boolean isTmpDetached() {
            return (this.mFlags & 256) != 0;
        }

        boolean isAdapterPositionUnknown() {
            return (this.mFlags & 512) != 0 || isInvalid();
        }

        void setFlags(int i, int i2) {
            this.mFlags = (i & i2) | (this.mFlags & (~i2));
        }

        void addFlags(int i) {
            this.mFlags = i | this.mFlags;
        }

        void addChangePayload(Object obj) {
            if (obj == null) {
                addFlags(1024);
            } else if ((1024 & this.mFlags) == 0) {
                createPayloadsIfNeeded();
                this.mPayloads.add(obj);
            }
        }

        private void createPayloadsIfNeeded() {
            if (this.mPayloads == null) {
                this.mPayloads = new ArrayList();
                this.mUnmodifiedPayloads = Collections.unmodifiableList(this.mPayloads);
            }
        }

        void clearPayload() {
            List<Object> list = this.mPayloads;
            if (list != null) {
                list.clear();
            }
            this.mFlags &= -1025;
        }

        List<Object> getUnmodifiedPayloads() {
            if ((this.mFlags & 1024) != 0) {
                return FULLUPDATE_PAYLOADS;
            }
            List<Object> list = this.mPayloads;
            if (list == null || list.size() == 0) {
                return FULLUPDATE_PAYLOADS;
            }
            return this.mUnmodifiedPayloads;
        }

        void resetInternal() {
            this.mFlags = 0;
            this.mPosition = -1;
            this.mOldPosition = -1;
            this.mItemId = -1L;
            this.mPreLayoutPosition = -1;
            this.mIsRecyclableCount = 0;
            this.mShadowedHolder = null;
            this.mShadowingHolder = null;
            clearPayload();
            this.mWasImportantForAccessibilityBeforeHidden = 0;
            this.mPendingAccessibilityState = -1;
            RecyclerView.clearNestedRecyclerViewIfNotNested(this);
        }

        void onEnteredHiddenState(RecyclerView recyclerView) {
            int i = this.mPendingAccessibilityState;
            if (i != -1) {
                this.mWasImportantForAccessibilityBeforeHidden = i;
            } else {
                this.mWasImportantForAccessibilityBeforeHidden = ViewCompat.m23673e(this.itemView);
            }
            recyclerView.setChildImportantForAccessibilityInternal(this, 4);
        }

        void onLeftHiddenState(RecyclerView recyclerView) {
            recyclerView.setChildImportantForAccessibilityInternal(this, this.mWasImportantForAccessibilityBeforeHidden);
            this.mWasImportantForAccessibilityBeforeHidden = 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ViewHolder{" + Integer.toHexString(hashCode()) + " position=" + this.mPosition + " id=" + this.mItemId + ", oldPos=" + this.mOldPosition + ", pLpos:" + this.mPreLayoutPosition);
            if (isScrap()) {
                sb.append(" scrap ");
                sb.append(this.mInChangeScrap ? "[changeScrap]" : "[attachedScrap]");
            }
            if (isInvalid()) {
                sb.append(" invalid");
            }
            if (!isBound()) {
                sb.append(" unbound");
            }
            if (needsUpdate()) {
                sb.append(" update");
            }
            if (isRemoved()) {
                sb.append(" removed");
            }
            if (shouldIgnore()) {
                sb.append(" ignored");
            }
            if (isTmpDetached()) {
                sb.append(" tmpDetached");
            }
            if (!isRecyclable()) {
                sb.append(" not recyclable(" + this.mIsRecyclableCount + ")");
            }
            if (isAdapterPositionUnknown()) {
                sb.append(" undefined adapter position");
            }
            if (this.itemView.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        public final void setIsRecyclable(boolean z) {
            this.mIsRecyclableCount = z ? this.mIsRecyclableCount - 1 : this.mIsRecyclableCount + 1;
            int i = this.mIsRecyclableCount;
            if (i < 0) {
                this.mIsRecyclableCount = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            } else if (!z && i == 1) {
                this.mFlags |= 16;
            } else if (z && this.mIsRecyclableCount == 0) {
                this.mFlags &= -17;
            }
        }

        public final boolean isRecyclable() {
            return (this.mFlags & 16) == 0 && !ViewCompat.m23677c(this.itemView);
        }

        boolean shouldBeKeptAsChild() {
            return (this.mFlags & 16) != 0;
        }

        boolean doesTransientStatePreventRecycling() {
            return (this.mFlags & 16) == 0 && ViewCompat.m23677c(this.itemView);
        }

        boolean isUpdated() {
            return (this.mFlags & 2) != 0;
        }
    }

    boolean setChildImportantForAccessibilityInternal(AbstractC0681x xVar, int i) {
        if (isComputingLayout()) {
            xVar.mPendingAccessibilityState = i;
            this.mPendingAccessibilityImportanceChange.add(xVar);
            return false;
        }
        ViewCompat.m23676c(xVar.itemView, i);
        return true;
    }

    void dispatchPendingImportantForAccessibilityChanges() {
        int i;
        for (int size = this.mPendingAccessibilityImportanceChange.size() - 1; size >= 0; size--) {
            AbstractC0681x xVar = this.mPendingAccessibilityImportanceChange.get(size);
            if (xVar.itemView.getParent() == this && !xVar.shouldIgnore() && (i = xVar.mPendingAccessibilityState) != -1) {
                ViewCompat.m23676c(xVar.itemView, i);
                xVar.mPendingAccessibilityState = -1;
            }
        }
        this.mPendingAccessibilityImportanceChange.clear();
    }

    int getAdapterPositionFor(AbstractC0681x xVar) {
        if (xVar.hasAnyOfTheFlags(524) || !xVar.isBound()) {
            return -1;
        }
        return this.mAdapterHelper.m21820c(xVar.mPosition);
    }

    void initFastScroller(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + exceptionLabel());
        }
        Resources resources = getContext().getResources();
        new FastScroller(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(C0589a.C0590a.fastscroll_default_thickness), resources.getDimensionPixelSize(C0589a.C0590a.fastscroll_minimum_range), resources.getDimensionPixelOffset(C0589a.C0590a.fastscroll_margin));
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        getScrollingChildHelper().m23720a(z);
    }

    @Override // android.view.View, android.support.p025v4.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().m23730a();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return getScrollingChildHelper().m23718b(i);
    }

    public boolean startNestedScroll(int i, int i2) {
        return getScrollingChildHelper().m23726a(i, i2);
    }

    @Override // android.view.View, android.support.p025v4.view.NestedScrollingChild
    public void stopNestedScroll() {
        getScrollingChildHelper().m23717c();
    }

    @Override // android.support.p025v4.view.NestedScrollingChild2
    public void stopNestedScroll(int i) {
        getScrollingChildHelper().m23716c(i);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m23719b();
    }

    public boolean hasNestedScrollingParent(int i) {
        return getScrollingChildHelper().m23727a(i);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().m23725a(i, i2, i3, i4, iArr);
    }

    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return getScrollingChildHelper().m23724a(i, i2, i3, i4, iArr, i5);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m23723a(i, i2, iArr, iArr2);
    }

    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return getScrollingChildHelper().m23722a(i, i2, iArr, iArr2, i3);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().m23728a(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().m23729a(f, f2);
    }

    /* renamed from: android.support.v7.widget.RecyclerView$j */
    /* loaded from: classes.dex */
    public static class C0663j extends ViewGroup.MarginLayoutParams {

        /* renamed from: c */
        AbstractC0681x f3519c;

        /* renamed from: d */
        final Rect f3520d = new Rect();

        /* renamed from: e */
        boolean f3521e = true;

        /* renamed from: f */
        boolean f3522f = false;

        public C0663j(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0663j(int i, int i2) {
            super(i, i2);
        }

        public C0663j(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public C0663j(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C0663j(C0663j jVar) {
            super((ViewGroup.LayoutParams) jVar);
        }

        /* renamed from: c */
        public boolean m22741c() {
            return this.f3519c.isInvalid();
        }

        /* renamed from: d */
        public boolean m22740d() {
            return this.f3519c.isRemoved();
        }

        /* renamed from: e */
        public boolean m22739e() {
            return this.f3519c.isUpdated();
        }

        /* renamed from: f */
        public int m22738f() {
            return this.f3519c.getLayoutPosition();
        }
    }

    /* renamed from: android.support.v7.widget.RecyclerView$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0649c {
        /* renamed from: a */
        public void mo4156a() {
        }

        /* renamed from: a */
        public void m22761a(int i, int i2) {
        }

        /* renamed from: a */
        public void mo22685a(int i, int i2, int i3) {
        }

        /* renamed from: b */
        public void mo22682b(int i, int i2) {
        }

        /* renamed from: c */
        public void mo22681c(int i, int i2) {
        }

        /* renamed from: a */
        public void mo22684a(int i, int i2, Object obj) {
            m22761a(i, i2);
        }
    }

    /* renamed from: android.support.v7.widget.RecyclerView$t */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0675t {

        /* renamed from: b */
        private RecyclerView f3541b;

        /* renamed from: c */
        private AbstractC0658i f3542c;

        /* renamed from: d */
        private boolean f3543d;

        /* renamed from: e */
        private boolean f3544e;

        /* renamed from: f */
        private View f3545f;

        /* renamed from: h */
        private boolean f3547h;

        /* renamed from: a */
        private int f3540a = -1;

        /* renamed from: g */
        private final C0676a f3546g = new C0676a(0, 0);

        /* renamed from: android.support.v7.widget.RecyclerView$t$b */
        /* loaded from: classes.dex */
        public interface AbstractC0677b {
            PointF computeScrollVectorForPosition(int i);
        }

        /* renamed from: a */
        protected abstract void mo22220a();

        /* renamed from: a */
        protected abstract void mo22217a(int i, int i2, C0678u uVar, C0676a aVar);

        /* renamed from: a */
        protected abstract void mo3538a(View view, C0678u uVar, C0676a aVar);

        /* renamed from: b */
        protected abstract void mo22214b();

        /* renamed from: a */
        void m22674a(RecyclerView recyclerView, AbstractC0658i iVar) {
            if (this.f3547h) {
                Log.w(RecyclerView.TAG, "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f3541b = recyclerView;
            this.f3542c = iVar;
            if (this.f3540a != -1) {
                this.f3541b.mState.f3555a = this.f3540a;
                this.f3544e = true;
                this.f3543d = true;
                this.f3545f = m22669e(m22665i());
                mo22220a();
                this.f3541b.mViewFlinger.m22650a();
                this.f3547h = true;
                return;
            }
            throw new IllegalArgumentException("Invalid target position");
        }

        /* renamed from: c */
        public void m22671c(int i) {
            this.f3540a = i;
        }

        /* renamed from: d */
        public PointF mo3627d(int i) {
            AbstractC0658i e = m22670e();
            if (e instanceof AbstractC0677b) {
                return ((AbstractC0677b) e).computeScrollVectorForPosition(i);
            }
            Log.w(RecyclerView.TAG, "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + AbstractC0677b.class.getCanonicalName());
            return null;
        }

        /* renamed from: e */
        public AbstractC0658i m22670e() {
            return this.f3542c;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: f */
        public final void m22668f() {
            if (this.f3544e) {
                this.f3544e = false;
                mo22214b();
                this.f3541b.mState.f3555a = -1;
                this.f3545f = null;
                this.f3540a = -1;
                this.f3543d = false;
                this.f3542c.onSmoothScrollerStopped(this);
                this.f3542c = null;
                this.f3541b = null;
            }
        }

        /* renamed from: g */
        public boolean m22667g() {
            return this.f3543d;
        }

        /* renamed from: h */
        public boolean m22666h() {
            return this.f3544e;
        }

        /* renamed from: i */
        public int m22665i() {
            return this.f3540a;
        }

        /* renamed from: a */
        void m22676a(int i, int i2) {
            PointF d;
            RecyclerView recyclerView = this.f3541b;
            if (!this.f3544e || this.f3540a == -1 || recyclerView == null) {
                m22668f();
            }
            if (!(!this.f3543d || this.f3545f != null || this.f3542c == null || (d = mo3627d(this.f3540a)) == null || (d.x == 0.0f && d.y == 0.0f))) {
                recyclerView.scrollStep((int) Math.signum(d.x), (int) Math.signum(d.y), null);
            }
            this.f3543d = false;
            View view = this.f3545f;
            if (view != null) {
                if (m22673a(view) == this.f3540a) {
                    mo3538a(this.f3545f, recyclerView.mState, this.f3546g);
                    this.f3546g.m22660a(recyclerView);
                    m22668f();
                } else {
                    Log.e(RecyclerView.TAG, "Passed over target position while smooth scrolling.");
                    this.f3545f = null;
                }
            }
            if (this.f3544e) {
                mo22217a(i, i2, recyclerView.mState, this.f3546g);
                boolean a = this.f3546g.m22663a();
                this.f3546g.m22660a(recyclerView);
                if (!a) {
                    return;
                }
                if (this.f3544e) {
                    this.f3543d = true;
                    recyclerView.mViewFlinger.m22650a();
                    return;
                }
                m22668f();
            }
        }

        /* renamed from: a */
        public int m22673a(View view) {
            return this.f3541b.getChildLayoutPosition(view);
        }

        /* renamed from: j */
        public int m22664j() {
            return this.f3541b.mLayout.getChildCount();
        }

        /* renamed from: e */
        public View m22669e(int i) {
            return this.f3541b.mLayout.findViewByPosition(i);
        }

        /* renamed from: b */
        protected void m22672b(View view) {
            if (m22673a(view) == m22665i()) {
                this.f3545f = view;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void m22675a(PointF pointF) {
            float sqrt = (float) Math.sqrt((pointF.x * pointF.x) + (pointF.y * pointF.y));
            pointF.x /= sqrt;
            pointF.y /= sqrt;
        }

        /* renamed from: android.support.v7.widget.RecyclerView$t$a */
        /* loaded from: classes.dex */
        public static class C0676a {

            /* renamed from: a */
            private int f3548a;

            /* renamed from: b */
            private int f3549b;

            /* renamed from: c */
            private int f3550c;

            /* renamed from: d */
            private int f3551d;

            /* renamed from: e */
            private Interpolator f3552e;

            /* renamed from: f */
            private boolean f3553f;

            /* renamed from: g */
            private int f3554g;

            public C0676a(int i, int i2) {
                this(i, i2, Integer.MIN_VALUE, null);
            }

            public C0676a(int i, int i2, int i3, Interpolator interpolator) {
                this.f3551d = -1;
                this.f3553f = false;
                this.f3554g = 0;
                this.f3548a = i;
                this.f3549b = i2;
                this.f3550c = i3;
                this.f3552e = interpolator;
            }

            /* renamed from: a */
            public void m22662a(int i) {
                this.f3551d = i;
            }

            /* renamed from: a */
            boolean m22663a() {
                return this.f3551d >= 0;
            }

            /* renamed from: a */
            void m22660a(RecyclerView recyclerView) {
                int i = this.f3551d;
                if (i >= 0) {
                    this.f3551d = -1;
                    recyclerView.jumpToPositionForSmoothScroller(i);
                    this.f3553f = false;
                } else if (this.f3553f) {
                    m22659b();
                    if (this.f3552e != null) {
                        recyclerView.mViewFlinger.m22645a(this.f3548a, this.f3549b, this.f3550c, this.f3552e);
                    } else if (this.f3550c == Integer.MIN_VALUE) {
                        recyclerView.mViewFlinger.m22642b(this.f3548a, this.f3549b);
                    } else {
                        recyclerView.mViewFlinger.m22647a(this.f3548a, this.f3549b, this.f3550c);
                    }
                    this.f3554g++;
                    if (this.f3554g > 10) {
                        Log.e(RecyclerView.TAG, "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f3553f = false;
                } else {
                    this.f3554g = 0;
                }
            }

            /* renamed from: b */
            private void m22659b() {
                if (this.f3552e != null && this.f3550c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                } else if (this.f3550c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            /* renamed from: a */
            public void m22661a(int i, int i2, int i3, Interpolator interpolator) {
                this.f3548a = i;
                this.f3549b = i2;
                this.f3550c = i3;
                this.f3552e = interpolator;
                this.f3553f = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.v7.widget.RecyclerView$b */
    /* loaded from: classes.dex */
    public static class C0648b extends Observable<AbstractC0649c> {
        C0648b() {
        }

        /* renamed from: a */
        public boolean m22768a() {
            return !this.mObservers.isEmpty();
        }

        /* renamed from: b */
        public void m22765b() {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0649c) this.mObservers.get(size)).mo4156a();
            }
        }

        /* renamed from: a */
        public void m22767a(int i, int i2) {
            m22766a(i, i2, null);
        }

        /* renamed from: a */
        public void m22766a(int i, int i2, Object obj) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0649c) this.mObservers.get(size)).mo22684a(i, i2, obj);
            }
        }

        /* renamed from: b */
        public void m22764b(int i, int i2) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0649c) this.mObservers.get(size)).mo22682b(i, i2);
            }
        }

        /* renamed from: c */
        public void m22763c(int i, int i2) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0649c) this.mObservers.get(size)).mo22681c(i, i2);
            }
        }

        /* renamed from: d */
        public void m22762d(int i, int i2) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0649c) this.mObservers.get(size)).mo22685a(i, i2, 1);
            }
        }
    }

    /* renamed from: android.support.v7.widget.RecyclerView$s */
    /* loaded from: classes.dex */
    public static class C0673s extends AbsSavedState {
        public static final Parcelable.Creator<C0673s> CREATOR = new Parcelable.ClassLoaderCreator<C0673s>() { // from class: android.support.v7.widget.RecyclerView.s.1
            /* renamed from: a */
            public C0673s createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0673s(parcel, classLoader);
            }

            /* renamed from: a */
            public C0673s createFromParcel(Parcel parcel) {
                return new C0673s(parcel, null);
            }

            /* renamed from: a */
            public C0673s[] newArray(int i) {
                return new C0673s[i];
            }
        };

        /* renamed from: a */
        Parcelable f3539a;

        C0673s(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3539a = parcel.readParcelable(classLoader == null ? AbstractC0658i.class.getClassLoader() : classLoader);
        }

        C0673s(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.support.p025v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.f3539a, 0);
        }

        /* renamed from: a */
        void m22680a(C0673s sVar) {
            this.f3539a = sVar.f3539a;
        }
    }

    /* renamed from: android.support.v7.widget.RecyclerView$u */
    /* loaded from: classes.dex */
    public static class C0678u {

        /* renamed from: a */
        int f3555a = -1;

        /* renamed from: b */
        int f3556b = 0;

        /* renamed from: c */
        int f3557c = 0;

        /* renamed from: d */
        int f3558d = 1;

        /* renamed from: e */
        int f3559e = 0;

        /* renamed from: f */
        boolean f3560f = false;

        /* renamed from: g */
        boolean f3561g = false;

        /* renamed from: h */
        boolean f3562h = false;

        /* renamed from: i */
        boolean f3563i = false;

        /* renamed from: j */
        boolean f3564j = false;

        /* renamed from: k */
        boolean f3565k = false;

        /* renamed from: l */
        int f3566l;

        /* renamed from: m */
        long f3567m;

        /* renamed from: n */
        int f3568n;

        /* renamed from: o */
        int f3569o;

        /* renamed from: p */
        int f3570p;

        /* renamed from: q */
        private SparseArray<Object> f3571q;

        /* renamed from: a */
        void m22657a(int i) {
            if ((this.f3558d & i) == 0) {
                throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.f3558d));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m22656a(AbstractC0647a aVar) {
            this.f3558d = 1;
            this.f3559e = aVar.getItemCount();
            this.f3561g = false;
            this.f3562h = false;
            this.f3563i = false;
        }

        /* renamed from: a */
        public boolean m22658a() {
            return this.f3561g;
        }

        /* renamed from: b */
        public boolean m22655b() {
            return this.f3565k;
        }

        /* renamed from: c */
        public int m22654c() {
            return this.f3555a;
        }

        /* renamed from: d */
        public boolean m22653d() {
            return this.f3555a != -1;
        }

        /* renamed from: e */
        public int m22652e() {
            return this.f3561g ? this.f3556b - this.f3557c : this.f3559e;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f3555a + ", mData=" + this.f3571q + ", mItemCount=" + this.f3559e + ", mIsMeasuring=" + this.f3563i + ", mPreviousLayoutItemCount=" + this.f3556b + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f3557c + ", mStructureChanged=" + this.f3560f + ", mInPreLayout=" + this.f3561g + ", mRunSimpleAnimations=" + this.f3564j + ", mRunPredictiveAnimations=" + this.f3565k + '}';
        }
    }

    /* renamed from: android.support.v7.widget.RecyclerView$g */
    /* loaded from: classes.dex */
    private class C0656g implements AbstractC0652f.AbstractC0654b {
        C0656g() {
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0652f.AbstractC0654b
        /* renamed from: a */
        public void mo22742a(AbstractC0681x xVar) {
            xVar.setIsRecyclable(true);
            if (xVar.mShadowedHolder != null && xVar.mShadowingHolder == null) {
                xVar.mShadowedHolder = null;
            }
            xVar.mShadowingHolder = null;
            if (!xVar.shouldBeKeptAsChild() && !RecyclerView.this.removeAnimatingView(xVar.itemView) && xVar.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(xVar.itemView, false);
            }
        }
    }

    /* renamed from: android.support.v7.widget.RecyclerView$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0652f {

        /* renamed from: a */
        private AbstractC0654b f3502a = null;

        /* renamed from: b */
        private ArrayList<AbstractC0653a> f3503b = new ArrayList<>();

        /* renamed from: c */
        private long f3504c = 120;

        /* renamed from: d */
        private long f3505d = 120;

        /* renamed from: e */
        private long f3506e = 250;

        /* renamed from: f */
        private long f3507f = 250;

        /* renamed from: android.support.v7.widget.RecyclerView$f$a */
        /* loaded from: classes.dex */
        public interface AbstractC0653a {
            /* renamed from: a */
            void m22745a();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: android.support.v7.widget.RecyclerView$f$b */
        /* loaded from: classes.dex */
        public interface AbstractC0654b {
            /* renamed from: a */
            void mo22742a(AbstractC0681x xVar);
        }

        /* renamed from: a */
        public abstract void mo3220a();

        /* renamed from: a */
        public abstract boolean mo22078a(AbstractC0681x xVar, C0655c cVar, C0655c cVar2);

        /* renamed from: a */
        public abstract boolean mo22077a(AbstractC0681x xVar, AbstractC0681x xVar2, C0655c cVar, C0655c cVar2);

        /* renamed from: b */
        public abstract boolean mo3207b();

        /* renamed from: b */
        public abstract boolean mo22075b(AbstractC0681x xVar, C0655c cVar, C0655c cVar2);

        /* renamed from: c */
        public abstract boolean mo22073c(AbstractC0681x xVar, C0655c cVar, C0655c cVar2);

        /* renamed from: d */
        public abstract void mo3199d();

        /* renamed from: d */
        public abstract void mo3198d(AbstractC0681x xVar);

        /* renamed from: g */
        public void m22749g(AbstractC0681x xVar) {
        }

        /* renamed from: h */
        public boolean mo22070h(AbstractC0681x xVar) {
            return true;
        }

        /* renamed from: e */
        public long m22754e() {
            return this.f3506e;
        }

        /* renamed from: f */
        public long m22752f() {
            return this.f3504c;
        }

        /* renamed from: g */
        public long m22750g() {
            return this.f3505d;
        }

        /* renamed from: h */
        public long m22748h() {
            return this.f3507f;
        }

        /* renamed from: a */
        public void m22758a(long j) {
            this.f3507f = j;
        }

        /* renamed from: a */
        void m22757a(AbstractC0654b bVar) {
            this.f3502a = bVar;
        }

        /* renamed from: a */
        public C0655c m22755a(C0678u uVar, AbstractC0681x xVar, int i, List<Object> list) {
            return m22746j().m22744a(xVar);
        }

        /* renamed from: a */
        public C0655c m22756a(C0678u uVar, AbstractC0681x xVar) {
            return m22746j().m22744a(xVar);
        }

        /* renamed from: e */
        static int m22753e(AbstractC0681x xVar) {
            int i = xVar.mFlags & 14;
            if (xVar.isInvalid()) {
                return 4;
            }
            if ((i & 4) != 0) {
                return i;
            }
            int oldPosition = xVar.getOldPosition();
            int adapterPosition = xVar.getAdapterPosition();
            return (oldPosition == -1 || adapterPosition == -1 || oldPosition == adapterPosition) ? i : i | 2048;
        }

        /* renamed from: f */
        public final void m22751f(AbstractC0681x xVar) {
            m22749g(xVar);
            AbstractC0654b bVar = this.f3502a;
            if (bVar != null) {
                bVar.mo22742a(xVar);
            }
        }

        /* renamed from: a */
        public boolean mo3216a(AbstractC0681x xVar, List<Object> list) {
            return mo22070h(xVar);
        }

        /* renamed from: i */
        public final void m22747i() {
            int size = this.f3503b.size();
            for (int i = 0; i < size; i++) {
                this.f3503b.get(i).m22745a();
            }
            this.f3503b.clear();
        }

        /* renamed from: j */
        public C0655c m22746j() {
            return new C0655c();
        }

        /* renamed from: android.support.v7.widget.RecyclerView$f$c */
        /* loaded from: classes.dex */
        public static class C0655c {

            /* renamed from: a */
            public int f3508a;

            /* renamed from: b */
            public int f3509b;

            /* renamed from: c */
            public int f3510c;

            /* renamed from: d */
            public int f3511d;

            /* renamed from: a */
            public C0655c m22744a(AbstractC0681x xVar) {
                return m22743a(xVar, 0);
            }

            /* renamed from: a */
            public C0655c m22743a(AbstractC0681x xVar, int i) {
                View view = xVar.itemView;
                this.f3508a = view.getLeft();
                this.f3509b = view.getTop();
                this.f3510c = view.getRight();
                this.f3511d = view.getBottom();
                return this;
            }
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        AbstractC0650d dVar = this.mChildDrawingOrderCallback;
        if (dVar == null) {
            return super.getChildDrawingOrder(i, i2);
        }
        return dVar.m22760a(i, i2);
    }

    private NestedScrollingChildHelper getScrollingChildHelper() {
        if (this.mScrollingChildHelper == null) {
            this.mScrollingChildHelper = new NestedScrollingChildHelper(this);
        }
        return this.mScrollingChildHelper;
    }
}
