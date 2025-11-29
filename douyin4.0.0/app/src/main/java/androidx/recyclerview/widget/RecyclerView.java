package androidx.recyclerview.widget;

import android.animation.LayoutTransition;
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
import androidx.annotation.AbstractC0059Px;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.p032h.Preconditions;
import androidx.core.p033os.TraceCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.ScrollingView;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.core.view.p034a.AccessibilityEventCompat;
import androidx.core.view.p034a.AccessibilityNodeInfoCompat;
import androidx.core.widget.EdgeEffectCompat;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.C0911R;
import androidx.recyclerview.widget.AdapterHelper;
import androidx.recyclerview.widget.ChildHelper;
import androidx.recyclerview.widget.GapWorker;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;
import androidx.recyclerview.widget.ViewBoundsCheck;
import androidx.recyclerview.widget.ViewInfoStore;
import com.alipay.sdk.util.C1705g;
import com.google.android.exoplayer2.extractor.p188ts.TsExtractor;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements ScrollingView, NestedScrollingChild2, NestedScrollingChild3 {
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
    private static final int[] NESTED_SCROLLING_ATTRS = {16843830};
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
    public static final int UNDEFINED_DURATION = Integer.MIN_VALUE;
    static final boolean VERBOSE_TRACING = false;
    public static final int VERTICAL = 1;
    static final Interpolator sQuinticInterpolator;
    RecyclerViewAccessibilityDelegate mAccessibilityDelegate;
    private final AccessibilityManager mAccessibilityManager;
    Adapter mAdapter;
    AdapterHelper mAdapterHelper;
    boolean mAdapterUpdateDuringMeasure;
    private EdgeEffect mBottomGlow;
    private AbstractC0935c mChildDrawingOrderCallback;
    ChildHelper mChildHelper;
    boolean mClipToPadding;
    boolean mDataSetHasChangedAfterLayout;
    boolean mDispatchItemsChangedEvent;
    private int mDispatchScrollCounter;
    private int mEatenAccessibilityChangeFlags;
    @NonNull
    private EdgeEffectFactory mEdgeEffectFactory;
    boolean mEnableFastScroller;
    @VisibleForTesting
    boolean mFirstLayoutComplete;
    GapWorker mGapWorker;
    boolean mHasFixedSize;
    private boolean mIgnoreMotionEventTillDown;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private int mInterceptRequestLayoutDepth;
    private AbstractC0945i mInterceptingOnItemTouchListener;
    boolean mIsAttached;
    ItemAnimator mItemAnimator;
    private ItemAnimator.AbstractC0930b mItemAnimatorListener;
    private Runnable mItemAnimatorRunner;
    final ArrayList<AbstractC0937e> mItemDecorations;
    boolean mItemsAddedOrRemoved;
    boolean mItemsChanged;
    private int mLastTouchX;
    private int mLastTouchY;
    @VisibleForTesting
    AbstractC0938f mLayout;
    private int mLayoutOrScrollCounter;
    boolean mLayoutSuppressed;
    boolean mLayoutWasDefered;
    private EdgeEffect mLeftGlow;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private final int[] mMinMaxLayoutPositions;
    private final int[] mNestedOffsets;
    private final C0951n mObserver;
    private List<AbstractC0943g> mOnChildAttachStateListeners;
    private AbstractC0944h mOnFlingListener;
    private final ArrayList<AbstractC0945i> mOnItemTouchListeners;
    @VisibleForTesting
    final List<AbstractC0959t> mPendingAccessibilityImportanceChange;
    SavedState mPendingSavedState;
    boolean mPostedAnimatorRunner;
    GapWorker.C1027a mPrefetchRegistry;
    private boolean mPreserveFocusAfterLayout;
    final C0949l mRecycler;
    AbstractC0950m mRecyclerListener;
    final int[] mReusableIntPair;
    private EdgeEffect mRightGlow;
    private float mScaledHorizontalScrollFactor;
    private float mScaledVerticalScrollFactor;
    private AbstractC0946j mScrollListener;
    private List<AbstractC0946j> mScrollListeners;
    private final int[] mScrollOffset;
    private int mScrollPointerId;
    private int mScrollState;
    private NestedScrollingChildHelper mScrollingChildHelper;
    final C0956q mState;
    final Rect mTempRect;
    private final Rect mTempRect2;
    final RectF mTempRectF;
    private EdgeEffect mTopGlow;
    private int mTouchSlop;
    final Runnable mUpdateChildViewsRunnable;
    private VelocityTracker mVelocityTracker;
    final RunnableC0958s mViewFlinger;
    private final ViewInfoStore.AbstractC0985b mViewInfoProcessCallback;
    final ViewInfoStore mViewInfoStore;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface Orientation {
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$c */
    /* loaded from: classes.dex */
    public interface AbstractC0935c {
        /* renamed from: a */
        int mo26785a(int i, int i2);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$g */
    /* loaded from: classes.dex */
    public interface AbstractC0943g {
        void onChildViewAttachedToWindow(@NonNull View view);

        void onChildViewDetachedFromWindow(@NonNull View view);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$h */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0944h {
        public abstract boolean onFling(int i, int i2);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$i */
    /* loaded from: classes.dex */
    public interface AbstractC0945i {
        /* renamed from: a */
        void mo8831a(boolean z);

        /* renamed from: a */
        boolean mo8832a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent);

        /* renamed from: b */
        void mo8829b(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$j */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0946j {
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
        }

        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$m */
    /* loaded from: classes.dex */
    public interface AbstractC0950m {
        /* renamed from: a */
        void m36656a(@NonNull AbstractC0959t tVar);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$o */
    /* loaded from: classes.dex */
    public static class C0952o implements AbstractC0945i {
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0945i
        /* renamed from: a */
        public void mo8831a(boolean z) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0945i
        /* renamed from: a */
        public boolean mo8832a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0945i
        /* renamed from: b */
        public void mo8829b(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$r */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0957r {
        @Nullable
        /* renamed from: a */
        public abstract View m36626a(@NonNull C0949l lVar, int i, int i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public void onChildAttachedToWindow(@NonNull View view) {
    }

    public void onChildDetachedFromWindow(@NonNull View view) {
    }

    public void onScrollStateChanged(int i) {
    }

    public void onScrolled(@AbstractC0059Px int i, @AbstractC0059Px int i2) {
    }

    static {
        FORCE_INVALIDATE_DISPLAY_LIST = Build.VERSION.SDK_INT == 18 || Build.VERSION.SDK_INT == 19 || Build.VERSION.SDK_INT == 20;
        ALLOW_SIZE_IN_UNSPECIFIED_SPEC = Build.VERSION.SDK_INT >= 23;
        POST_UPDATES_ON_ANIMATION = Build.VERSION.SDK_INT >= 16;
        ALLOW_THREAD_GAP_WORK = Build.VERSION.SDK_INT >= 21;
        FORCE_ABS_FOCUS_SEARCH_DIRECTION = Build.VERSION.SDK_INT <= 15;
        IGNORE_DETACHED_FOCUSED_CHILD = Build.VERSION.SDK_INT <= 15;
        LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = new Class[]{Context.class, AttributeSet.class, Integer.TYPE, Integer.TYPE};
        sQuinticInterpolator = new Interpolator() { // from class: androidx.recyclerview.widget.RecyclerView.3
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        };
    }

    public RecyclerView(@NonNull Context context) {
        this(context, null);
    }

    public RecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C0911R.attr.recyclerViewStyle);
    }

    public RecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mObserver = new C0951n();
        this.mRecycler = new C0949l();
        this.mViewInfoStore = new ViewInfoStore();
        this.mUpdateChildViewsRunnable = new Runnable() { // from class: androidx.recyclerview.widget.RecyclerView.1
            @Override // java.lang.Runnable
            public void run() {
                if (RecyclerView.this.mFirstLayoutComplete && !RecyclerView.this.isLayoutRequested()) {
                    if (!RecyclerView.this.mIsAttached) {
                        RecyclerView.this.requestLayout();
                    } else if (RecyclerView.this.mLayoutSuppressed) {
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
        this.mEdgeEffectFactory = new EdgeEffectFactory();
        this.mItemAnimator = new DefaultItemAnimator();
        this.mScrollState = 0;
        this.mScrollPointerId = -1;
        this.mScaledHorizontalScrollFactor = Float.MIN_VALUE;
        this.mScaledVerticalScrollFactor = Float.MIN_VALUE;
        boolean z = true;
        this.mPreserveFocusAfterLayout = true;
        this.mViewFlinger = new RunnableC0958s();
        this.mPrefetchRegistry = ALLOW_THREAD_GAP_WORK ? new GapWorker.C1027a() : null;
        this.mState = new C0956q();
        this.mItemsAddedOrRemoved = false;
        this.mItemsChanged = false;
        this.mItemAnimatorListener = new C0936d();
        this.mPostedAnimatorRunner = false;
        this.mMinMaxLayoutPositions = new int[2];
        this.mScrollOffset = new int[2];
        this.mNestedOffsets = new int[2];
        this.mReusableIntPair = new int[2];
        this.mPendingAccessibilityImportanceChange = new ArrayList();
        this.mItemAnimatorRunner = new Runnable() { // from class: androidx.recyclerview.widget.RecyclerView.2
            @Override // java.lang.Runnable
            public void run() {
                if (RecyclerView.this.mItemAnimator != null) {
                    RecyclerView.this.mItemAnimator.mo36260a();
                }
                RecyclerView.this.mPostedAnimatorRunner = false;
            }
        };
        this.mViewInfoProcessCallback = new ViewInfoStore.AbstractC0985b() { // from class: androidx.recyclerview.widget.RecyclerView.4
            @Override // androidx.recyclerview.widget.ViewInfoStore.AbstractC0985b
            /* renamed from: a */
            public void mo36349a(AbstractC0959t tVar, @NonNull ItemAnimator.C0931c cVar, @Nullable ItemAnimator.C0931c cVar2) {
                RecyclerView.this.mRecycler.m36670c(tVar);
                RecyclerView.this.animateDisappearance(tVar, cVar, cVar2);
            }

            @Override // androidx.recyclerview.widget.ViewInfoStore.AbstractC0985b
            /* renamed from: b */
            public void mo36348b(AbstractC0959t tVar, ItemAnimator.C0931c cVar, ItemAnimator.C0931c cVar2) {
                RecyclerView.this.animateAppearance(tVar, cVar, cVar2);
            }

            @Override // androidx.recyclerview.widget.ViewInfoStore.AbstractC0985b
            /* renamed from: c */
            public void mo36347c(AbstractC0959t tVar, @NonNull ItemAnimator.C0931c cVar, @NonNull ItemAnimator.C0931c cVar2) {
                tVar.setIsRecyclable(false);
                if (RecyclerView.this.mDataSetHasChangedAfterLayout) {
                    if (RecyclerView.this.mItemAnimator.mo36440a(tVar, tVar, cVar, cVar2)) {
                        RecyclerView.this.postAnimationRunner();
                    }
                } else if (RecyclerView.this.mItemAnimator.mo36435c(tVar, cVar, cVar2)) {
                    RecyclerView.this.postAnimationRunner();
                }
            }

            @Override // androidx.recyclerview.widget.ViewInfoStore.AbstractC0985b
            /* renamed from: a */
            public void mo36350a(AbstractC0959t tVar) {
                RecyclerView.this.mLayout.removeAndRecycleView(tVar.itemView, RecyclerView.this.mRecycler);
            }
        };
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mScaledHorizontalScrollFactor = ViewConfigurationCompat.m38612a(viewConfiguration, context);
        this.mScaledVerticalScrollFactor = ViewConfigurationCompat.m38610b(viewConfiguration, context);
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.mItemAnimator.m36752a(this.mItemAnimatorListener);
        initAdapterManager();
        initChildrenHelper();
        initAutofill();
        if (ViewCompat.m38975i(this) == 0) {
            ViewCompat.m38990e((View) this, 1);
        }
        this.mAccessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new RecyclerViewAccessibilityDelegate(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0911R.styleable.RecyclerView, i, 0);
        ViewCompat.m39072a(this, context, C0911R.styleable.RecyclerView, attributeSet, obtainStyledAttributes, i, 0);
        String string = obtainStyledAttributes.getString(C0911R.styleable.RecyclerView_layoutManager);
        if (obtainStyledAttributes.getInt(C0911R.styleable.RecyclerView_android_descendantFocusability, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.mClipToPadding = obtainStyledAttributes.getBoolean(C0911R.styleable.RecyclerView_android_clipToPadding, true);
        this.mEnableFastScroller = obtainStyledAttributes.getBoolean(C0911R.styleable.RecyclerView_fastScrollEnabled, false);
        if (this.mEnableFastScroller) {
            initFastScroller((StateListDrawable) obtainStyledAttributes.getDrawable(C0911R.styleable.RecyclerView_fastScrollVerticalThumbDrawable), obtainStyledAttributes.getDrawable(C0911R.styleable.RecyclerView_fastScrollVerticalTrackDrawable), (StateListDrawable) obtainStyledAttributes.getDrawable(C0911R.styleable.RecyclerView_fastScrollHorizontalThumbDrawable), obtainStyledAttributes.getDrawable(C0911R.styleable.RecyclerView_fastScrollHorizontalTrackDrawable));
        }
        obtainStyledAttributes.recycle();
        createLayoutManager(context, string, attributeSet, i, 0);
        if (Build.VERSION.SDK_INT >= 21) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, NESTED_SCROLLING_ATTRS, i, 0);
            ViewCompat.m39072a(this, context, NESTED_SCROLLING_ATTRS, attributeSet, obtainStyledAttributes2, i, 0);
            z = obtainStyledAttributes2.getBoolean(0, true);
            obtainStyledAttributes2.recycle();
        }
        setNestedScrollingEnabled(z);
    }

    String exceptionLabel() {
        return " " + super.toString() + ", adapter:" + this.mAdapter + ", layout:" + this.mLayout + ", context:" + getContext();
    }

    @SuppressLint({"InlinedApi"})
    private void initAutofill() {
        if (ViewCompat.m39014b(this) == 0) {
            ViewCompat.m38995d((View) this, 8);
        }
    }

    @Nullable
    public RecyclerViewAccessibilityDelegate getCompatAccessibilityDelegate() {
        return this.mAccessibilityDelegate;
    }

    public void setAccessibilityDelegateCompat(@Nullable RecyclerViewAccessibilityDelegate aaVar) {
        this.mAccessibilityDelegate = aaVar;
        ViewCompat.m39058a(this, this.mAccessibilityDelegate);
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
                    Class<? extends U> asSubclass = Class.forName(fullClassName, false, classLoader).asSubclass(AbstractC0938f.class);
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
                    setLayoutManager((AbstractC0938f) constructor.newInstance(objArr));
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
        this.mChildHelper = new ChildHelper(new ChildHelper.AbstractC1002b() { // from class: androidx.recyclerview.widget.RecyclerView.5
            @Override // androidx.recyclerview.widget.ChildHelper.AbstractC1002b
            /* renamed from: a */
            public int mo36271a() {
                return RecyclerView.this.getChildCount();
            }

            @Override // androidx.recyclerview.widget.ChildHelper.AbstractC1002b
            /* renamed from: a */
            public void mo36268a(View view, int i) {
                RecyclerView.this.addView(view, i);
                RecyclerView.this.dispatchChildAttached(view);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.AbstractC1002b
            /* renamed from: a */
            public int mo36269a(View view) {
                return RecyclerView.this.indexOfChild(view);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.AbstractC1002b
            /* renamed from: a */
            public void mo36270a(int i) {
                View childAt = RecyclerView.this.getChildAt(i);
                if (childAt != null) {
                    RecyclerView.this.dispatchChildDetached(childAt);
                    childAt.clearAnimation();
                }
                RecyclerView.this.removeViewAt(i);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.AbstractC1002b
            /* renamed from: b */
            public View mo36265b(int i) {
                return RecyclerView.this.getChildAt(i);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.AbstractC1002b
            /* renamed from: b */
            public void mo36266b() {
                int a = mo36271a();
                for (int i = 0; i < a; i++) {
                    View b = mo36265b(i);
                    RecyclerView.this.dispatchChildDetached(b);
                    b.clearAnimation();
                }
                RecyclerView.this.removeAllViews();
            }

            @Override // androidx.recyclerview.widget.ChildHelper.AbstractC1002b
            /* renamed from: b */
            public AbstractC0959t mo36264b(View view) {
                return RecyclerView.getChildViewHolderInt(view);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.AbstractC1002b
            /* renamed from: a */
            public void mo36267a(View view, int i, ViewGroup.LayoutParams layoutParams) {
                AbstractC0959t childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
                if (childViewHolderInt != null) {
                    if (childViewHolderInt.isTmpDetached() || childViewHolderInt.shouldIgnore()) {
                        childViewHolderInt.clearTmpDetachFlag();
                    } else {
                        throw new IllegalArgumentException("Called attach on a child which is not detached: " + childViewHolderInt + RecyclerView.this.exceptionLabel());
                    }
                }
                RecyclerView.this.attachViewToParent(view, i, layoutParams);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.AbstractC1002b
            /* renamed from: c */
            public void mo36263c(int i) {
                AbstractC0959t childViewHolderInt;
                View b = mo36265b(i);
                if (!(b == null || (childViewHolderInt = RecyclerView.getChildViewHolderInt(b)) == null)) {
                    if (!childViewHolderInt.isTmpDetached() || childViewHolderInt.shouldIgnore()) {
                        childViewHolderInt.addFlags(256);
                    } else {
                        throw new IllegalArgumentException("called detach on an already detached child " + childViewHolderInt + RecyclerView.this.exceptionLabel());
                    }
                }
                RecyclerView.this.detachViewFromParent(i);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.AbstractC1002b
            /* renamed from: c */
            public void mo36262c(View view) {
                AbstractC0959t childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
                if (childViewHolderInt != null) {
                    childViewHolderInt.onEnteredHiddenState(RecyclerView.this);
                }
            }

            @Override // androidx.recyclerview.widget.ChildHelper.AbstractC1002b
            /* renamed from: d */
            public void mo36261d(View view) {
                AbstractC0959t childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
                if (childViewHolderInt != null) {
                    childViewHolderInt.onLeftHiddenState(RecyclerView.this);
                }
            }
        });
    }

    void initAdapterManager() {
        this.mAdapterHelper = new AdapterHelper(new AdapterHelper.AbstractC0967a() { // from class: androidx.recyclerview.widget.RecyclerView.6
            @Override // androidx.recyclerview.widget.AdapterHelper.AbstractC0967a
            /* renamed from: a */
            public AbstractC0959t mo36457a(int i) {
                AbstractC0959t findViewHolderForPosition = RecyclerView.this.findViewHolderForPosition(i, true);
                if (findViewHolderForPosition != null && !RecyclerView.this.mChildHelper.m36288c(findViewHolderForPosition.itemView)) {
                    return findViewHolderForPosition;
                }
                return null;
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.AbstractC0967a
            /* renamed from: a */
            public void mo36456a(int i, int i2) {
                RecyclerView.this.offsetPositionRecordsForRemove(i, i2, true);
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.mItemsAddedOrRemoved = true;
                recyclerView.mState.f7498f += i2;
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.AbstractC0967a
            /* renamed from: b */
            public void mo36453b(int i, int i2) {
                RecyclerView.this.offsetPositionRecordsForRemove(i, i2, false);
                RecyclerView.this.mItemsAddedOrRemoved = true;
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.AbstractC0967a
            /* renamed from: a */
            public void mo36455a(int i, int i2, Object obj) {
                RecyclerView.this.viewRangeUpdate(i, i2, obj);
                RecyclerView.this.mItemsChanged = true;
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.AbstractC0967a
            /* renamed from: a */
            public void mo36454a(AdapterHelper.C0968b bVar) {
                m36756c(bVar);
            }

            /* renamed from: c */
            void m36756c(AdapterHelper.C0968b bVar) {
                int i = bVar.f7632f;
                if (i == 4) {
                    RecyclerView.this.mLayout.onItemsUpdated(RecyclerView.this, bVar.f7633g, bVar.f7635i, bVar.f7634h);
                } else if (i != 8) {
                    switch (i) {
                        case 1:
                            RecyclerView.this.mLayout.onItemsAdded(RecyclerView.this, bVar.f7633g, bVar.f7635i);
                            return;
                        case 2:
                            RecyclerView.this.mLayout.onItemsRemoved(RecyclerView.this, bVar.f7633g, bVar.f7635i);
                            return;
                        default:
                            return;
                    }
                } else {
                    RecyclerView.this.mLayout.onItemsMoved(RecyclerView.this, bVar.f7633g, bVar.f7635i, 1);
                }
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.AbstractC0967a
            /* renamed from: b */
            public void mo36452b(AdapterHelper.C0968b bVar) {
                m36756c(bVar);
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.AbstractC0967a
            /* renamed from: c */
            public void mo36451c(int i, int i2) {
                RecyclerView.this.offsetPositionRecordsForInsert(i, i2);
                RecyclerView.this.mItemsAddedOrRemoved = true;
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.AbstractC0967a
            /* renamed from: d */
            public void mo36450d(int i, int i2) {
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

    public void swapAdapter(@Nullable Adapter adapter, boolean z) {
        setLayoutFrozen(false);
        setAdapterInternal(adapter, true, z);
        processDataSetCompletelyChanged(true);
        requestLayout();
    }

    public void setAdapter(@Nullable Adapter adapter) {
        setLayoutFrozen(false);
        setAdapterInternal(adapter, false, true);
        processDataSetCompletelyChanged(false);
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void removeAndRecycleViews() {
        ItemAnimator itemAnimator = this.mItemAnimator;
        if (itemAnimator != null) {
            itemAnimator.mo36245d();
        }
        AbstractC0938f fVar = this.mLayout;
        if (fVar != null) {
            fVar.removeAndRecycleAllViews(this.mRecycler);
            this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
        }
        this.mRecycler.m36696a();
    }

    private void setAdapterInternal(@Nullable Adapter adapter, boolean z, boolean z2) {
        Adapter adapter2 = this.mAdapter;
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(this.mObserver);
            this.mAdapter.onDetachedFromRecyclerView(this);
        }
        if (!z || z2) {
            removeAndRecycleViews();
        }
        this.mAdapterHelper.m36482a();
        Adapter adapter3 = this.mAdapter;
        this.mAdapter = adapter;
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.mObserver);
            adapter.onAttachedToRecyclerView(this);
        }
        AbstractC0938f fVar = this.mLayout;
        if (fVar != null) {
            fVar.onAdapterChanged(adapter3, this.mAdapter);
        }
        this.mRecycler.m36686a(adapter3, this.mAdapter, z);
        this.mState.f7501i = true;
    }

    @Nullable
    public Adapter getAdapter() {
        return this.mAdapter;
    }

    public void setRecyclerListener(@Nullable AbstractC0950m mVar) {
        this.mRecyclerListener = mVar;
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC0938f fVar = this.mLayout;
        if (fVar != null) {
            return fVar.getBaseline();
        }
        return super.getBaseline();
    }

    public void addOnChildAttachStateChangeListener(@NonNull AbstractC0943g gVar) {
        if (this.mOnChildAttachStateListeners == null) {
            this.mOnChildAttachStateListeners = new ArrayList();
        }
        this.mOnChildAttachStateListeners.add(gVar);
    }

    public void removeOnChildAttachStateChangeListener(@NonNull AbstractC0943g gVar) {
        List<AbstractC0943g> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            list.remove(gVar);
        }
    }

    public void clearOnChildAttachStateChangeListeners() {
        List<AbstractC0943g> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            list.clear();
        }
    }

    public void setLayoutManager(@Nullable AbstractC0938f fVar) {
        if (fVar != this.mLayout) {
            stopScroll();
            if (this.mLayout != null) {
                ItemAnimator itemAnimator = this.mItemAnimator;
                if (itemAnimator != null) {
                    itemAnimator.mo36245d();
                }
                this.mLayout.removeAndRecycleAllViews(this.mRecycler);
                this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
                this.mRecycler.m36696a();
                if (this.mIsAttached) {
                    this.mLayout.dispatchDetachedFromWindow(this, this.mRecycler);
                }
                this.mLayout.setRecyclerView(null);
                this.mLayout = null;
            } else {
                this.mRecycler.m36696a();
            }
            this.mChildHelper.m36299a();
            this.mLayout = fVar;
            if (fVar != null) {
                if (fVar.mRecyclerView == null) {
                    this.mLayout.setRecyclerView(this);
                    if (this.mIsAttached) {
                        this.mLayout.dispatchAttachedToWindow(this);
                    }
                } else {
                    throw new IllegalArgumentException("LayoutManager " + fVar + " is already attached to a RecyclerView:" + fVar.mRecyclerView.exceptionLabel());
                }
            }
            this.mRecycler.m36680b();
            requestLayout();
        }
    }

    public void setOnFlingListener(@Nullable AbstractC0944h hVar) {
        this.mOnFlingListener = hVar;
    }

    @Nullable
    public AbstractC0944h getOnFlingListener() {
        return this.mOnFlingListener;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.mPendingSavedState;
        if (savedState2 != null) {
            savedState.m36724a(savedState2);
        } else {
            AbstractC0938f fVar = this.mLayout;
            if (fVar != null) {
                savedState.f7459a = fVar.onSaveInstanceState();
            } else {
                savedState.f7459a = null;
            }
        }
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        this.mPendingSavedState = (SavedState) parcelable;
        super.onRestoreInstanceState(this.mPendingSavedState.getSuperState());
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    private void addAnimatingView(AbstractC0959t tVar) {
        View view = tVar.itemView;
        boolean z = view.getParent() == this;
        this.mRecycler.m36670c(getChildViewHolder(view));
        if (tVar.isTmpDetached()) {
            this.mChildHelper.m36296a(view, -1, view.getLayoutParams(), true);
        } else if (!z) {
            this.mChildHelper.m36294a(view, true);
        } else {
            this.mChildHelper.m36286d(view);
        }
    }

    boolean removeAnimatingView(View view) {
        startInterceptRequestLayout();
        boolean f = this.mChildHelper.m36282f(view);
        if (f) {
            AbstractC0959t childViewHolderInt = getChildViewHolderInt(view);
            this.mRecycler.m36670c(childViewHolderInt);
            this.mRecycler.m36675b(childViewHolderInt);
        }
        stopInterceptRequestLayout(!f);
        return f;
    }

    @Nullable
    public AbstractC0938f getLayoutManager() {
        return this.mLayout;
    }

    @NonNull
    public C0947k getRecycledViewPool() {
        return this.mRecycler.m36660g();
    }

    public void setRecycledViewPool(@Nullable C0947k kVar) {
        this.mRecycler.m36685a(kVar);
    }

    public void setViewCacheExtension(@Nullable AbstractC0957r rVar) {
        this.mRecycler.m36684a(rVar);
    }

    public void setItemViewCacheSize(int i) {
        this.mRecycler.m36695a(i);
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

    public void addItemDecoration(@NonNull AbstractC0937e eVar, int i) {
        AbstractC0938f fVar = this.mLayout;
        if (fVar != null) {
            fVar.assertNotInLayoutOrScroll("Cannot add item decoration during a scroll  or layout");
        }
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i < 0) {
            this.mItemDecorations.add(eVar);
        } else {
            this.mItemDecorations.add(i, eVar);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void addItemDecoration(@NonNull AbstractC0937e eVar) {
        addItemDecoration(eVar, -1);
    }

    @NonNull
    public AbstractC0937e getItemDecorationAt(int i) {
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

    public void removeItemDecoration(@NonNull AbstractC0937e eVar) {
        AbstractC0938f fVar = this.mLayout;
        if (fVar != null) {
            fVar.assertNotInLayoutOrScroll("Cannot remove item decoration during a scroll  or layout");
        }
        this.mItemDecorations.remove(eVar);
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void setChildDrawingOrderCallback(@Nullable AbstractC0935c cVar) {
        if (cVar != this.mChildDrawingOrderCallback) {
            this.mChildDrawingOrderCallback = cVar;
            setChildrenDrawingOrderEnabled(this.mChildDrawingOrderCallback != null);
        }
    }

    @Deprecated
    public void setOnScrollListener(@Nullable AbstractC0946j jVar) {
        this.mScrollListener = jVar;
    }

    public void addOnScrollListener(@NonNull AbstractC0946j jVar) {
        if (this.mScrollListeners == null) {
            this.mScrollListeners = new ArrayList();
        }
        this.mScrollListeners.add(jVar);
    }

    public void removeOnScrollListener(@NonNull AbstractC0946j jVar) {
        List<AbstractC0946j> list = this.mScrollListeners;
        if (list != null) {
            list.remove(jVar);
        }
    }

    public void clearOnScrollListeners() {
        List<AbstractC0946j> list = this.mScrollListeners;
        if (list != null) {
            list.clear();
        }
    }

    public void scrollToPosition(int i) {
        if (!this.mLayoutSuppressed) {
            stopScroll();
            AbstractC0938f fVar = this.mLayout;
            if (fVar == null) {
                Log.e(TAG, "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
                return;
            }
            fVar.scrollToPosition(i);
            awakenScrollBars();
        }
    }

    void jumpToPositionForSmoothScroller(int i) {
        if (this.mLayout != null) {
            setScrollState(2);
            this.mLayout.scrollToPosition(i);
            awakenScrollBars();
        }
    }

    public void smoothScrollToPosition(int i) {
        if (!this.mLayoutSuppressed) {
            AbstractC0938f fVar = this.mLayout;
            if (fVar == null) {
                Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            } else {
                fVar.smoothScrollToPosition(this, this.mState, i);
            }
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        Log.w(TAG, "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        AbstractC0938f fVar = this.mLayout;
        if (fVar == null) {
            Log.e(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.mLayoutSuppressed) {
            boolean canScrollHorizontally = fVar.canScrollHorizontally();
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

    void scrollStep(int i, int i2, @Nullable int[] iArr) {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        TraceCompat.m39257a(TRACE_SCROLL_TAG);
        fillRemainingScrollValues(this.mState);
        int scrollHorizontallyBy = i != 0 ? this.mLayout.scrollHorizontallyBy(i, this.mRecycler, this.mState) : 0;
        int scrollVerticallyBy = i2 != 0 ? this.mLayout.scrollVerticallyBy(i2, this.mRecycler, this.mState) : 0;
        TraceCompat.m39255b();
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
            TraceCompat.m39257a(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
            dispatchLayout();
            TraceCompat.m39255b();
        } else if (this.mAdapterHelper.m36466d()) {
            if (this.mAdapterHelper.m36481a(4) && !this.mAdapterHelper.m36481a(11)) {
                TraceCompat.m39257a(TRACE_HANDLE_ADAPTER_UPDATES_TAG);
                startInterceptRequestLayout();
                onEnterLayoutOrScroll();
                this.mAdapterHelper.m36474b();
                if (!this.mLayoutWasDefered) {
                    if (hasUpdatedView()) {
                        dispatchLayout();
                    } else {
                        this.mAdapterHelper.m36470c();
                    }
                }
                stopInterceptRequestLayout(true);
                onExitLayoutOrScroll();
                TraceCompat.m39255b();
            } else if (this.mAdapterHelper.m36466d()) {
                TraceCompat.m39257a(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
                dispatchLayout();
                TraceCompat.m39255b();
            }
        }
    }

    private boolean hasUpdatedView() {
        int b = this.mChildHelper.m36293b();
        for (int i = 0; i < b; i++) {
            AbstractC0959t childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m36292b(i));
            if (!(childViewHolderInt == null || childViewHolderInt.shouldIgnore() || !childViewHolderInt.isUpdated())) {
                return true;
            }
        }
        return false;
    }

    boolean scrollByInternal(int i, int i2, MotionEvent motionEvent) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        consumePendingUpdateOperations();
        if (this.mAdapter != null) {
            int[] iArr = this.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            scrollStep(i, i2, iArr);
            int[] iArr2 = this.mReusableIntPair;
            int i8 = iArr2[0];
            int i9 = iArr2[1];
            i4 = i - i8;
            i3 = i2 - i9;
            i5 = i9;
            i6 = i8;
        } else {
            i6 = 0;
            i5 = 0;
            i4 = 0;
            i3 = 0;
        }
        if (!this.mItemDecorations.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.mReusableIntPair;
        iArr3[0] = 0;
        iArr3[1] = 0;
        dispatchNestedScroll(i6, i5, i4, i3, this.mScrollOffset, 0, iArr3);
        int[] iArr4 = this.mReusableIntPair;
        int i10 = i4 - iArr4[0];
        int i11 = i3 - iArr4[1];
        boolean z = (iArr4[0] == 0 && iArr4[1] == 0) ? false : true;
        int i12 = this.mLastTouchX;
        int[] iArr5 = this.mScrollOffset;
        this.mLastTouchX = i12 - iArr5[0];
        this.mLastTouchY -= iArr5[1];
        int[] iArr6 = this.mNestedOffsets;
        iArr6[0] = iArr6[0] + iArr5[0];
        iArr6[1] = iArr6[1] + iArr5[1];
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !MotionEventCompat.m38346e(motionEvent, 8194)) {
                pullGlows(motionEvent.getX(), i10, motionEvent.getY(), i11);
            }
            considerReleasingGlowsOnScroll(i, i2);
            i7 = i6;
        } else {
            i7 = i6;
        }
        if (!(i7 == 0 && i5 == 0)) {
            dispatchOnScrolled(i7, i5);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z && i7 == 0 && i5 == 0) ? false : true;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollOffset() {
        AbstractC0938f fVar = this.mLayout;
        if (fVar != null && fVar.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollOffset(this.mState);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollExtent() {
        AbstractC0938f fVar = this.mLayout;
        if (fVar != null && fVar.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollExtent(this.mState);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollRange() {
        AbstractC0938f fVar = this.mLayout;
        if (fVar != null && fVar.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollRange(this.mState);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollOffset() {
        AbstractC0938f fVar = this.mLayout;
        if (fVar != null && fVar.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollOffset(this.mState);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollExtent() {
        AbstractC0938f fVar = this.mLayout;
        if (fVar != null && fVar.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollExtent(this.mState);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollRange() {
        AbstractC0938f fVar = this.mLayout;
        if (fVar != null && fVar.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollRange(this.mState);
        }
        return 0;
    }

    void startInterceptRequestLayout() {
        this.mInterceptRequestLayoutDepth++;
        if (this.mInterceptRequestLayoutDepth == 1 && !this.mLayoutSuppressed) {
            this.mLayoutWasDefered = false;
        }
    }

    void stopInterceptRequestLayout(boolean z) {
        if (this.mInterceptRequestLayoutDepth < 1) {
            this.mInterceptRequestLayoutDepth = 1;
        }
        if (!z && !this.mLayoutSuppressed) {
            this.mLayoutWasDefered = false;
        }
        if (this.mInterceptRequestLayoutDepth == 1) {
            if (z && this.mLayoutWasDefered && !this.mLayoutSuppressed && this.mLayout != null && this.mAdapter != null) {
                dispatchLayout();
            }
            if (!this.mLayoutSuppressed) {
                this.mLayoutWasDefered = false;
            }
        }
        this.mInterceptRequestLayoutDepth--;
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if (z != this.mLayoutSuppressed) {
            assertNotInLayoutOrScroll("Do not suppressLayout in layout or scroll");
            if (!z) {
                this.mLayoutSuppressed = false;
                if (!(!this.mLayoutWasDefered || this.mLayout == null || this.mAdapter == null)) {
                    requestLayout();
                }
                this.mLayoutWasDefered = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.mLayoutSuppressed = true;
            this.mIgnoreMotionEventTillDown = true;
            stopScroll();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.mLayoutSuppressed;
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    @Deprecated
    public boolean isLayoutFrozen() {
        return isLayoutSuppressed();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (Build.VERSION.SDK_INT < 18) {
            if (layoutTransition == null) {
                suppressLayout(false);
                return;
            } else if (layoutTransition.getAnimator(0) == null && layoutTransition.getAnimator(1) == null && layoutTransition.getAnimator(2) == null && layoutTransition.getAnimator(3) == null && layoutTransition.getAnimator(4) == null) {
                suppressLayout(true);
                return;
            }
        }
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
            return;
        }
        throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
    }

    public void smoothScrollBy(@AbstractC0059Px int i, @AbstractC0059Px int i2) {
        smoothScrollBy(i, i2, null);
    }

    public void smoothScrollBy(@AbstractC0059Px int i, @AbstractC0059Px int i2, @Nullable Interpolator interpolator) {
        smoothScrollBy(i, i2, interpolator, Integer.MIN_VALUE);
    }

    public void smoothScrollBy(@AbstractC0059Px int i, @AbstractC0059Px int i2, @Nullable Interpolator interpolator, int i3) {
        smoothScrollBy(i, i2, interpolator, i3, false);
    }

    void smoothScrollBy(@AbstractC0059Px int i, @AbstractC0059Px int i2, @Nullable Interpolator interpolator, int i3, boolean z) {
        AbstractC0938f fVar = this.mLayout;
        if (fVar == null) {
            Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.mLayoutSuppressed) {
            int i4 = 0;
            if (!fVar.canScrollHorizontally()) {
                i = 0;
            }
            if (!this.mLayout.canScrollVertically()) {
                i2 = 0;
            }
            if (i != 0 || i2 != 0) {
                if (i3 == Integer.MIN_VALUE || i3 > 0) {
                    if (z) {
                        if (i != 0) {
                            i4 = 1;
                        }
                        if (i2 != 0) {
                            i4 |= 2;
                        }
                        startNestedScroll(i4, 1);
                    }
                    this.mViewFlinger.m36621a(i, i2, i3, interpolator);
                    return;
                }
                scrollBy(i, i2);
            }
        }
    }

    public boolean fling(int i, int i2) {
        AbstractC0938f fVar = this.mLayout;
        int i3 = 0;
        if (fVar == null) {
            Log.e(TAG, "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        } else if (this.mLayoutSuppressed) {
            return false;
        } else {
            boolean canScrollHorizontally = fVar.canScrollHorizontally();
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
                AbstractC0944h hVar = this.mOnFlingListener;
                if (hVar != null && hVar.onFling(i, i2)) {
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
                    this.mViewFlinger.m36623a(max, Math.max(-i5, Math.min(i2, i5)));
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
        this.mViewFlinger.m36620b();
        AbstractC0938f fVar = this.mLayout;
        if (fVar != null) {
            fVar.stopSmoothScroller();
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
            EdgeEffectCompat.m38182a(this.mLeftGlow, (-f2) / getWidth(), 1.0f - (f3 / getHeight()));
            z = true;
        } else if (f2 > 0.0f) {
            ensureRightGlow();
            EdgeEffectCompat.m38182a(this.mRightGlow, f2 / getWidth(), f3 / getHeight());
            z = true;
        } else {
            z = false;
        }
        if (f4 < 0.0f) {
            ensureTopGlow();
            EdgeEffectCompat.m38182a(this.mTopGlow, (-f4) / getHeight(), f / getWidth());
        } else if (f4 > 0.0f) {
            ensureBottomGlow();
            EdgeEffectCompat.m38182a(this.mBottomGlow, f4 / getHeight(), 1.0f - (f / getWidth()));
        }
        if (z || f2 != 0.0f || f4 != 0.0f) {
            ViewCompat.m38979h(this);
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
            ViewCompat.m38979h(this);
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
            ViewCompat.m38979h(this);
        }
    }

    void absorbGlows(int i, int i2) {
        if (i < 0) {
            ensureLeftGlow();
            if (this.mLeftGlow.isFinished()) {
                this.mLeftGlow.onAbsorb(-i);
            }
        } else if (i > 0) {
            ensureRightGlow();
            if (this.mRightGlow.isFinished()) {
                this.mRightGlow.onAbsorb(i);
            }
        }
        if (i2 < 0) {
            ensureTopGlow();
            if (this.mTopGlow.isFinished()) {
                this.mTopGlow.onAbsorb(-i2);
            }
        } else if (i2 > 0) {
            ensureBottomGlow();
            if (this.mBottomGlow.isFinished()) {
                this.mBottomGlow.onAbsorb(i2);
            }
        }
        if (i != 0 || i2 != 0) {
            ViewCompat.m38979h(this);
        }
    }

    void ensureLeftGlow() {
        if (this.mLeftGlow == null) {
            this.mLeftGlow = this.mEdgeEffectFactory.m36755a(this, 0);
            if (this.mClipToPadding) {
                this.mLeftGlow.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            } else {
                this.mLeftGlow.setSize(getMeasuredHeight(), getMeasuredWidth());
            }
        }
    }

    void ensureRightGlow() {
        if (this.mRightGlow == null) {
            this.mRightGlow = this.mEdgeEffectFactory.m36755a(this, 2);
            if (this.mClipToPadding) {
                this.mRightGlow.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            } else {
                this.mRightGlow.setSize(getMeasuredHeight(), getMeasuredWidth());
            }
        }
    }

    void ensureTopGlow() {
        if (this.mTopGlow == null) {
            this.mTopGlow = this.mEdgeEffectFactory.m36755a(this, 1);
            if (this.mClipToPadding) {
                this.mTopGlow.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            } else {
                this.mTopGlow.setSize(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    void ensureBottomGlow() {
        if (this.mBottomGlow == null) {
            this.mBottomGlow = this.mEdgeEffectFactory.m36755a(this, 3);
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

    public void setEdgeEffectFactory(@NonNull EdgeEffectFactory edgeEffectFactory) {
        Preconditions.m39339a(edgeEffectFactory);
        this.mEdgeEffectFactory = edgeEffectFactory;
        invalidateGlows();
    }

    @NonNull
    public EdgeEffectFactory getEdgeEffectFactory() {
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
        boolean z2 = this.mAdapter != null && this.mLayout != null && !isComputingLayout() && !this.mLayoutSuppressed;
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
                int i2 = i == 2 ? TsExtractor.f16806n : 33;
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

    private void requestChildOnScreen(@NonNull View view, @Nullable View view2) {
        View view3 = view2 != null ? view2 : view;
        this.mTempRect.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof LayoutParams) {
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            if (!layoutParams2.f7457f) {
                Rect rect = layoutParams2.f7456e;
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
        AbstractC0938f fVar = this.mLayout;
        if (fVar == null || !fVar.onAddFocusables(this, arrayList, i, i2)) {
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
            androidx.recyclerview.widget.RecyclerView$f r1 = r4.mLayout
            if (r1 == 0) goto L_0x001e
            r1.dispatchAttachedToWindow(r4)
        L_0x001e:
            r4.mPostedAnimatorRunner = r0
            boolean r0 = androidx.recyclerview.widget.RecyclerView.ALLOW_THREAD_GAP_WORK
            if (r0 == 0) goto L_0x0069
            java.lang.ThreadLocal<androidx.recyclerview.widget.l> r0 = androidx.recyclerview.widget.GapWorker.f7919a
            java.lang.Object r0 = r0.get()
            androidx.recyclerview.widget.l r0 = (androidx.recyclerview.widget.GapWorker) r0
            r4.mGapWorker = r0
            androidx.recyclerview.widget.l r0 = r4.mGapWorker
            if (r0 != 0) goto L_0x0064
            androidx.recyclerview.widget.l r0 = new androidx.recyclerview.widget.l
            r0.<init>()
            r4.mGapWorker = r0
            android.view.Display r0 = androidx.core.view.ViewCompat.m39028an(r4)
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
            androidx.recyclerview.widget.l r1 = r4.mGapWorker
            r2 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r2 = r2 / r0
            long r2 = (long) r2
            r1.f7923d = r2
            java.lang.ThreadLocal<androidx.recyclerview.widget.l> r0 = androidx.recyclerview.widget.GapWorker.f7919a
            androidx.recyclerview.widget.l r1 = r4.mGapWorker
            r0.set(r1)
        L_0x0064:
            androidx.recyclerview.widget.l r0 = r4.mGapWorker
            r0.m36181a(r4)
        L_0x0069:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        GapWorker lVar;
        super.onDetachedFromWindow();
        ItemAnimator itemAnimator = this.mItemAnimator;
        if (itemAnimator != null) {
            itemAnimator.mo36245d();
        }
        stopScroll();
        this.mIsAttached = false;
        AbstractC0938f fVar = this.mLayout;
        if (fVar != null) {
            fVar.dispatchDetachedFromWindow(this, this.mRecycler);
        }
        this.mPendingAccessibilityImportanceChange.clear();
        removeCallbacks(this.mItemAnimatorRunner);
        this.mViewInfoStore.m36363b();
        if (ALLOW_THREAD_GAP_WORK && (lVar = this.mGapWorker) != null) {
            lVar.m36174b(this);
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

    public void addOnItemTouchListener(@NonNull AbstractC0945i iVar) {
        this.mOnItemTouchListeners.add(iVar);
    }

    public void removeOnItemTouchListener(@NonNull AbstractC0945i iVar) {
        this.mOnItemTouchListeners.remove(iVar);
        if (this.mInterceptingOnItemTouchListener == iVar) {
            this.mInterceptingOnItemTouchListener = null;
        }
    }

    private boolean dispatchToOnItemTouchListeners(MotionEvent motionEvent) {
        AbstractC0945i iVar = this.mInterceptingOnItemTouchListener;
        if (iVar != null) {
            iVar.mo8829b(this, motionEvent);
            int action = motionEvent.getAction();
            if (action == 3 || action == 1) {
                this.mInterceptingOnItemTouchListener = null;
            }
            return true;
        } else if (motionEvent.getAction() == 0) {
            return false;
        } else {
            return findInterceptingOnItemTouchListener(motionEvent);
        }
    }

    private boolean findInterceptingOnItemTouchListener(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.mOnItemTouchListeners.size();
        for (int i = 0; i < size; i++) {
            AbstractC0945i iVar = this.mOnItemTouchListeners.get(i);
            if (iVar.mo8832a(this, motionEvent) && action != 3) {
                this.mInterceptingOnItemTouchListener = iVar;
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.mLayoutSuppressed) {
            return false;
        }
        this.mInterceptingOnItemTouchListener = null;
        if (findInterceptingOnItemTouchListener(motionEvent)) {
            cancelScroll();
            return true;
        }
        AbstractC0938f fVar = this.mLayout;
        if (fVar == null) {
            return false;
        }
        boolean canScrollHorizontally = fVar.canScrollHorizontally();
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
                    stopNestedScroll(1);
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
                cancelScroll();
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
            this.mOnItemTouchListeners.get(i).mo8831a(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        boolean z;
        boolean z2 = false;
        if (this.mLayoutSuppressed || this.mIgnoreMotionEventTillDown) {
            return false;
        }
        if (dispatchToOnItemTouchListeners(motionEvent)) {
            cancelScroll();
            return true;
        }
        AbstractC0938f fVar = this.mLayout;
        if (fVar == null) {
            return false;
        }
        boolean canScrollHorizontally = fVar.canScrollHorizontally();
        boolean canScrollVertically = this.mLayout.canScrollVertically();
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.mNestedOffsets;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.mNestedOffsets;
        obtain.offsetLocation(iArr2[0], iArr2[1]);
        switch (actionMasked) {
            case 0:
                this.mScrollPointerId = motionEvent.getPointerId(0);
                int x = (int) (motionEvent.getX() + 0.5f);
                this.mLastTouchX = x;
                this.mInitialTouchX = x;
                int y = (int) (motionEvent.getY() + 0.5f);
                this.mLastTouchY = y;
                this.mInitialTouchY = y;
                int i2 = canScrollHorizontally ? 1 : 0;
                if (canScrollVertically) {
                    i2 |= 2;
                }
                startNestedScroll(i2, 0);
                break;
            case 1:
                this.mVelocityTracker.addMovement(obtain);
                this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaxFlingVelocity);
                float f = canScrollHorizontally ? -this.mVelocityTracker.getXVelocity(this.mScrollPointerId) : 0.0f;
                float f2 = canScrollVertically ? -this.mVelocityTracker.getYVelocity(this.mScrollPointerId) : 0.0f;
                if ((f == 0.0f && f2 == 0.0f) || !fling((int) f, (int) f2)) {
                    setScrollState(0);
                }
                resetScroll();
                z2 = true;
                break;
            case 2:
                int findPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
                if (findPointerIndex >= 0) {
                    int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                    int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                    int i3 = this.mLastTouchX - x2;
                    int i4 = this.mLastTouchY - y2;
                    if (this.mScrollState != 1) {
                        if (canScrollHorizontally) {
                            if (i3 > 0) {
                                i3 = Math.max(0, i3 - this.mTouchSlop);
                            } else {
                                i3 = Math.min(0, i3 + this.mTouchSlop);
                            }
                            z = i3 != 0;
                        } else {
                            z = false;
                        }
                        if (canScrollVertically) {
                            if (i4 > 0) {
                                i4 = Math.max(0, i4 - this.mTouchSlop);
                            } else {
                                i4 = Math.min(0, i4 + this.mTouchSlop);
                            }
                            if (i4 != 0) {
                                z = true;
                            }
                        }
                        if (z) {
                            setScrollState(1);
                        }
                    } else {
                        i3 = i3;
                        i4 = i4;
                    }
                    if (this.mScrollState == 1) {
                        int[] iArr3 = this.mReusableIntPair;
                        iArr3[0] = 0;
                        iArr3[1] = 0;
                        if (dispatchNestedPreScroll(canScrollHorizontally ? i3 : 0, canScrollVertically ? i4 : 0, this.mReusableIntPair, this.mScrollOffset, 0)) {
                            int[] iArr4 = this.mReusableIntPair;
                            i3 -= iArr4[0];
                            i = i4 - iArr4[1];
                            int[] iArr5 = this.mNestedOffsets;
                            int i5 = iArr5[0];
                            int[] iArr6 = this.mScrollOffset;
                            iArr5[0] = i5 + iArr6[0];
                            iArr5[1] = iArr5[1] + iArr6[1];
                            getParent().requestDisallowInterceptTouchEvent(true);
                        } else {
                            i = i4;
                        }
                        int[] iArr7 = this.mScrollOffset;
                        this.mLastTouchX = x2 - iArr7[0];
                        this.mLastTouchY = y2 - iArr7[1];
                        if (scrollByInternal(canScrollHorizontally ? i3 : 0, canScrollVertically ? i : 0, motionEvent)) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        if (!(this.mGapWorker == null || (i3 == 0 && i == 0))) {
                            this.mGapWorker.m36179a(this, i3, i);
                            break;
                        }
                    }
                } else {
                    Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                break;
            case 3:
                cancelScroll();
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
        if (!z2) {
            this.mVelocityTracker.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    private void resetScroll() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        stopNestedScroll(0);
        releaseGlows();
    }

    private void cancelScroll() {
        resetScroll();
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
        if (this.mLayout != null && !this.mLayoutSuppressed && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f2 = this.mLayout.canScrollVertically() ? -motionEvent.getAxisValue(9) : 0.0f;
                f = this.mLayout.canScrollHorizontally() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        AbstractC0938f fVar = this.mLayout;
        if (fVar == null) {
            defaultOnMeasure(i, i2);
            return;
        }
        boolean z = false;
        if (fVar.isAutoMeasureEnabled()) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.mLayout.onMeasure(this.mRecycler, this.mState, i, i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            if (!z && this.mAdapter != null) {
                if (this.mState.f7499g == 1) {
                    dispatchLayoutStep1();
                }
                this.mLayout.setMeasureSpecs(i, i2);
                this.mState.f7504l = true;
                dispatchLayoutStep2();
                this.mLayout.setMeasuredDimensionFromChildren(i, i2);
                if (this.mLayout.shouldMeasureTwice()) {
                    this.mLayout.setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                    this.mState.f7504l = true;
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
                if (this.mState.f7506n) {
                    this.mState.f7502j = true;
                } else {
                    this.mAdapterHelper.m36462e();
                    this.mState.f7502j = false;
                }
                this.mAdapterUpdateDuringMeasure = false;
                stopInterceptRequestLayout(false);
            } else if (this.mState.f7506n) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            Adapter adapter = this.mAdapter;
            if (adapter != null) {
                this.mState.f7500h = adapter.getItemCount();
            } else {
                this.mState.f7500h = 0;
            }
            startInterceptRequestLayout();
            this.mLayout.onMeasure(this.mRecycler, this.mState, i, i2);
            stopInterceptRequestLayout(false);
            this.mState.f7502j = false;
        }
    }

    void defaultOnMeasure(int i, int i2) {
        setMeasuredDimension(AbstractC0938f.chooseSize(i, getPaddingLeft() + getPaddingRight(), ViewCompat.m39114D(this)), AbstractC0938f.chooseSize(i2, getPaddingTop() + getPaddingBottom(), ViewCompat.m39113E(this)));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 || i2 != i4) {
            invalidateGlows();
        }
    }

    public void setItemAnimator(@Nullable ItemAnimator itemAnimator) {
        ItemAnimator itemAnimator2 = this.mItemAnimator;
        if (itemAnimator2 != null) {
            itemAnimator2.mo36245d();
            this.mItemAnimator.m36752a((ItemAnimator.AbstractC0930b) null);
        }
        this.mItemAnimator = itemAnimator;
        ItemAnimator itemAnimator3 = this.mItemAnimator;
        if (itemAnimator3 != null) {
            itemAnimator3.m36752a(this.mItemAnimatorListener);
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
            AccessibilityEventCompat.m38898b(obtain, i);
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
        int c = accessibilityEvent != null ? AccessibilityEventCompat.m38897c(accessibilityEvent) : 0;
        if (c == 0) {
            c = 0;
        }
        this.mEatenAccessibilityChangeFlags = c | this.mEatenAccessibilityChangeFlags;
        return true;
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!shouldDeferAccessibilityEvent(accessibilityEvent)) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        }
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Nullable
    public ItemAnimator getItemAnimator() {
        return this.mItemAnimator;
    }

    void postAnimationRunner() {
        if (!this.mPostedAnimatorRunner && this.mIsAttached) {
            ViewCompat.m39051a(this, this.mItemAnimatorRunner);
            this.mPostedAnimatorRunner = true;
        }
    }

    private boolean predictiveItemAnimationsEnabled() {
        return this.mItemAnimator != null && this.mLayout.supportsPredictiveItemAnimations();
    }

    private void processAdapterUpdatesAndSetAnimationFlags() {
        if (this.mDataSetHasChangedAfterLayout) {
            this.mAdapterHelper.m36482a();
            if (this.mDispatchItemsChangedEvent) {
                this.mLayout.onItemsChanged(this);
            }
        }
        if (predictiveItemAnimationsEnabled()) {
            this.mAdapterHelper.m36474b();
        } else {
            this.mAdapterHelper.m36462e();
        }
        boolean z = false;
        boolean z2 = this.mItemsAddedOrRemoved || this.mItemsChanged;
        this.mState.f7505m = this.mFirstLayoutComplete && this.mItemAnimator != null && (this.mDataSetHasChangedAfterLayout || z2 || this.mLayout.mRequestedSimpleAnimations) && (!this.mDataSetHasChangedAfterLayout || this.mAdapter.hasStableIds());
        C0956q qVar = this.mState;
        if (qVar.f7505m && z2 && !this.mDataSetHasChangedAfterLayout && predictiveItemAnimationsEnabled()) {
            z = true;
        }
        qVar.f7506n = z;
    }

    void dispatchLayout() {
        if (this.mAdapter == null) {
            Log.e(TAG, "No adapter attached; skipping layout");
        } else if (this.mLayout == null) {
            Log.e(TAG, "No layout manager attached; skipping layout");
        } else {
            C0956q qVar = this.mState;
            qVar.f7504l = false;
            if (qVar.f7499g == 1) {
                dispatchLayoutStep1();
                this.mLayout.setExactMeasureSpecsFrom(this);
                dispatchLayoutStep2();
            } else if (!this.mAdapterHelper.m36460f() && this.mLayout.getWidth() == getWidth() && this.mLayout.getHeight() == getHeight()) {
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
        AbstractC0959t tVar = null;
        View focusedChild = (!this.mPreserveFocusAfterLayout || !hasFocus() || this.mAdapter == null) ? null : getFocusedChild();
        if (focusedChild != null) {
            tVar = findContainingViewHolder(focusedChild);
        }
        if (tVar == null) {
            resetFocusInfo();
            return;
        }
        this.mState.f7508p = this.mAdapter.hasStableIds() ? tVar.getItemId() : -1L;
        C0956q qVar = this.mState;
        if (this.mDataSetHasChangedAfterLayout) {
            i = -1;
        } else {
            i = tVar.isRemoved() ? tVar.mOldPosition : tVar.getAbsoluteAdapterPosition();
        }
        qVar.f7507o = i;
        this.mState.f7509q = getDeepestFocusedViewWithId(tVar.itemView);
    }

    private void resetFocusInfo() {
        C0956q qVar = this.mState;
        qVar.f7508p = -1L;
        qVar.f7507o = -1;
        qVar.f7509q = -1;
    }

    @Nullable
    private View findNextViewToFocus() {
        AbstractC0959t findViewHolderForAdapterPosition;
        int i = this.mState.f7507o != -1 ? this.mState.f7507o : 0;
        int h = this.mState.m36629h();
        for (int i2 = i; i2 < h; i2++) {
            AbstractC0959t findViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i2);
            if (findViewHolderForAdapterPosition2 == null) {
                break;
            } else if (findViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                return findViewHolderForAdapterPosition2.itemView;
            }
        }
        int min = Math.min(h, i);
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
                        if (!this.mChildHelper.m36288c(focusedChild)) {
                            return;
                        }
                    } else if (this.mChildHelper.m36293b() == 0) {
                        requestFocus();
                        return;
                    }
                }
                View view2 = null;
                AbstractC0959t findViewHolderForItemId = (this.mState.f7508p == -1 || !this.mAdapter.hasStableIds()) ? null : findViewHolderForItemId(this.mState.f7508p);
                if (findViewHolderForItemId != null && !this.mChildHelper.m36288c(findViewHolderForItemId.itemView) && findViewHolderForItemId.itemView.hasFocusable()) {
                    view2 = findViewHolderForItemId.itemView;
                } else if (this.mChildHelper.m36293b() > 0) {
                    view2 = findNextViewToFocus();
                }
                if (view2 != null) {
                    if (this.mState.f7509q == -1 || (view = view2.findViewById(this.mState.f7509q)) == null || !view.isFocusable()) {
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

    final void fillRemainingScrollValues(C0956q qVar) {
        if (getScrollState() == 2) {
            OverScroller overScroller = this.mViewFlinger.f7513a;
            qVar.f7510r = overScroller.getFinalX() - overScroller.getCurrX();
            qVar.f7511s = overScroller.getFinalY() - overScroller.getCurrY();
            return;
        }
        qVar.f7510r = 0;
        qVar.f7511s = 0;
    }

    private void dispatchLayoutStep1() {
        boolean z = true;
        this.mState.m36640a(1);
        fillRemainingScrollValues(this.mState);
        this.mState.f7504l = false;
        startInterceptRequestLayout();
        this.mViewInfoStore.m36370a();
        onEnterLayoutOrScroll();
        processAdapterUpdatesAndSetAnimationFlags();
        saveFocusInfo();
        C0956q qVar = this.mState;
        if (!qVar.f7505m || !this.mItemsChanged) {
            z = false;
        }
        qVar.f7503k = z;
        this.mItemsChanged = false;
        this.mItemsAddedOrRemoved = false;
        C0956q qVar2 = this.mState;
        qVar2.f7502j = qVar2.f7506n;
        this.mState.f7500h = this.mAdapter.getItemCount();
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        if (this.mState.f7505m) {
            int b = this.mChildHelper.m36293b();
            for (int i = 0; i < b; i++) {
                AbstractC0959t childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m36292b(i));
                if (!childViewHolderInt.shouldIgnore() && (!childViewHolderInt.isInvalid() || this.mAdapter.hasStableIds())) {
                    this.mViewInfoStore.m36365a(childViewHolderInt, this.mItemAnimator.m36750a(this.mState, childViewHolderInt, ItemAnimator.m36745e(childViewHolderInt), childViewHolderInt.getUnmodifiedPayloads()));
                    if (this.mState.f7503k && childViewHolderInt.isUpdated() && !childViewHolderInt.isRemoved() && !childViewHolderInt.shouldIgnore() && !childViewHolderInt.isInvalid()) {
                        this.mViewInfoStore.m36368a(getChangedHolderKey(childViewHolderInt), childViewHolderInt);
                    }
                }
            }
        }
        if (this.mState.f7506n) {
            saveOldPositions();
            boolean z2 = this.mState.f7501i;
            C0956q qVar3 = this.mState;
            qVar3.f7501i = false;
            this.mLayout.onLayoutChildren(this.mRecycler, qVar3);
            this.mState.f7501i = z2;
            for (int i2 = 0; i2 < this.mChildHelper.m36293b(); i2++) {
                AbstractC0959t childViewHolderInt2 = getChildViewHolderInt(this.mChildHelper.m36292b(i2));
                if (!childViewHolderInt2.shouldIgnore() && !this.mViewInfoStore.m36358d(childViewHolderInt2)) {
                    int e = ItemAnimator.m36745e(childViewHolderInt2);
                    boolean hasAnyOfTheFlags = childViewHolderInt2.hasAnyOfTheFlags(8192);
                    if (!hasAnyOfTheFlags) {
                        e |= 4096;
                    }
                    ItemAnimator.C0931c a = this.mItemAnimator.m36750a(this.mState, childViewHolderInt2, e, childViewHolderInt2.getUnmodifiedPayloads());
                    if (hasAnyOfTheFlags) {
                        recordAnimationInfoIfBouncedHiddenView(childViewHolderInt2, a);
                    } else {
                        this.mViewInfoStore.m36361b(childViewHolderInt2, a);
                    }
                }
            }
            clearOldPositions();
        } else {
            clearOldPositions();
        }
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        this.mState.f7499g = 2;
    }

    private void dispatchLayoutStep2() {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        this.mState.m36640a(6);
        this.mAdapterHelper.m36462e();
        this.mState.f7500h = this.mAdapter.getItemCount();
        this.mState.f7498f = 0;
        if (this.mPendingSavedState != null && this.mAdapter.canRestoreState()) {
            if (this.mPendingSavedState.f7459a != null) {
                this.mLayout.onRestoreInstanceState(this.mPendingSavedState.f7459a);
            }
            this.mPendingSavedState = null;
        }
        C0956q qVar = this.mState;
        qVar.f7502j = false;
        this.mLayout.onLayoutChildren(this.mRecycler, qVar);
        C0956q qVar2 = this.mState;
        qVar2.f7501i = false;
        qVar2.f7505m = qVar2.f7505m && this.mItemAnimator != null;
        this.mState.f7499g = 4;
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
    }

    private void dispatchLayoutStep3() {
        this.mState.m36640a(4);
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        C0956q qVar = this.mState;
        qVar.f7499g = 1;
        if (qVar.f7505m) {
            for (int b = this.mChildHelper.m36293b() - 1; b >= 0; b--) {
                AbstractC0959t childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m36292b(b));
                if (!childViewHolderInt.shouldIgnore()) {
                    long changedHolderKey = getChangedHolderKey(childViewHolderInt);
                    ItemAnimator.C0931c a = this.mItemAnimator.m36751a(this.mState, childViewHolderInt);
                    AbstractC0959t a2 = this.mViewInfoStore.m36369a(changedHolderKey);
                    if (a2 == null || a2.shouldIgnore()) {
                        this.mViewInfoStore.m36359c(childViewHolderInt, a);
                    } else {
                        boolean a3 = this.mViewInfoStore.m36367a(a2);
                        boolean a4 = this.mViewInfoStore.m36367a(childViewHolderInt);
                        if (!a3 || a2 != childViewHolderInt) {
                            ItemAnimator.C0931c b2 = this.mViewInfoStore.m36362b(a2);
                            this.mViewInfoStore.m36359c(childViewHolderInt, a);
                            ItemAnimator.C0931c c = this.mViewInfoStore.m36360c(childViewHolderInt);
                            if (b2 == null) {
                                handleMissingPreInfoForChangeError(changedHolderKey, childViewHolderInt, a2);
                            } else {
                                animateChange(a2, childViewHolderInt, b2, c, a3, a4);
                            }
                        } else {
                            this.mViewInfoStore.m36359c(childViewHolderInt, a);
                        }
                    }
                }
            }
            this.mViewInfoStore.m36364a(this.mViewInfoProcessCallback);
        }
        this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
        C0956q qVar2 = this.mState;
        qVar2.f7497e = qVar2.f7500h;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        C0956q qVar3 = this.mState;
        qVar3.f7505m = false;
        qVar3.f7506n = false;
        this.mLayout.mRequestedSimpleAnimations = false;
        if (this.mRecycler.f7476b != null) {
            this.mRecycler.f7476b.clear();
        }
        if (this.mLayout.mPrefetchMaxObservedInInitialPrefetch) {
            AbstractC0938f fVar = this.mLayout;
            fVar.mPrefetchMaxCountObserved = 0;
            fVar.mPrefetchMaxObservedInInitialPrefetch = false;
            this.mRecycler.m36680b();
        }
        this.mLayout.onLayoutCompleted(this.mState);
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        this.mViewInfoStore.m36370a();
        int[] iArr = this.mMinMaxLayoutPositions;
        if (didChildRangeChange(iArr[0], iArr[1])) {
            dispatchOnScrolled(0, 0);
        }
        recoverFocusFromState();
        resetFocusInfo();
    }

    private void handleMissingPreInfoForChangeError(long j, AbstractC0959t tVar, AbstractC0959t tVar2) {
        int b = this.mChildHelper.m36293b();
        for (int i = 0; i < b; i++) {
            AbstractC0959t childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m36292b(i));
            if (childViewHolderInt != tVar && getChangedHolderKey(childViewHolderInt) == j) {
                Adapter adapter = this.mAdapter;
                if (adapter == null || !adapter.hasStableIds()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + childViewHolderInt + " \n View Holder 2:" + tVar + exceptionLabel());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + childViewHolderInt + " \n View Holder 2:" + tVar + exceptionLabel());
            }
        }
        Log.e(TAG, "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + tVar2 + " cannot be found but it is necessary for " + tVar + exceptionLabel());
    }

    void recordAnimationInfoIfBouncedHiddenView(AbstractC0959t tVar, ItemAnimator.C0931c cVar) {
        tVar.setFlags(0, 8192);
        if (this.mState.f7503k && tVar.isUpdated() && !tVar.isRemoved() && !tVar.shouldIgnore()) {
            this.mViewInfoStore.m36368a(getChangedHolderKey(tVar), tVar);
        }
        this.mViewInfoStore.m36365a(tVar, cVar);
    }

    private void findMinMaxChildLayoutPositions(int[] iArr) {
        int b = this.mChildHelper.m36293b();
        if (b == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < b; i3++) {
            AbstractC0959t childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m36292b(i3));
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
        AbstractC0959t childViewHolderInt = getChildViewHolderInt(view);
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

    long getChangedHolderKey(AbstractC0959t tVar) {
        return this.mAdapter.hasStableIds() ? tVar.getItemId() : tVar.mPosition;
    }

    void animateAppearance(@NonNull AbstractC0959t tVar, @Nullable ItemAnimator.C0931c cVar, @NonNull ItemAnimator.C0931c cVar2) {
        tVar.setIsRecyclable(false);
        if (this.mItemAnimator.mo36437b(tVar, cVar, cVar2)) {
            postAnimationRunner();
        }
    }

    void animateDisappearance(@NonNull AbstractC0959t tVar, @NonNull ItemAnimator.C0931c cVar, @Nullable ItemAnimator.C0931c cVar2) {
        addAnimatingView(tVar);
        tVar.setIsRecyclable(false);
        if (this.mItemAnimator.mo36441a(tVar, cVar, cVar2)) {
            postAnimationRunner();
        }
    }

    private void animateChange(@NonNull AbstractC0959t tVar, @NonNull AbstractC0959t tVar2, @NonNull ItemAnimator.C0931c cVar, @NonNull ItemAnimator.C0931c cVar2, boolean z, boolean z2) {
        tVar.setIsRecyclable(false);
        if (z) {
            addAnimatingView(tVar);
        }
        if (tVar != tVar2) {
            if (z2) {
                addAnimatingView(tVar2);
            }
            tVar.mShadowedHolder = tVar2;
            addAnimatingView(tVar);
            this.mRecycler.m36670c(tVar);
            tVar2.setIsRecyclable(false);
            tVar2.mShadowingHolder = tVar;
        }
        if (this.mItemAnimator.mo36440a(tVar, tVar2, cVar, cVar2)) {
            postAnimationRunner();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        TraceCompat.m39257a(TRACE_ON_LAYOUT_TAG);
        dispatchLayout();
        TraceCompat.m39255b();
        this.mFirstLayoutComplete = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.mInterceptRequestLayoutDepth != 0 || this.mLayoutSuppressed) {
            this.mLayoutWasDefered = true;
        } else {
            super.requestLayout();
        }
    }

    void markItemDecorInsetsDirty() {
        int c = this.mChildHelper.m36290c();
        for (int i = 0; i < c; i++) {
            ((LayoutParams) this.mChildHelper.m36287d(i).getLayoutParams()).f7457f = true;
        }
        this.mRecycler.m36657j();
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
        if (!z2 && this.mItemAnimator != null && this.mItemDecorations.size() > 0 && this.mItemAnimator.mo36251b()) {
            z2 = true;
        }
        if (z2) {
            ViewCompat.m38979h(this);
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
        return (layoutParams instanceof LayoutParams) && this.mLayout.checkLayoutParams((LayoutParams) layoutParams);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC0938f fVar = this.mLayout;
        if (fVar != null) {
            return fVar.generateDefaultLayoutParams();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC0938f fVar = this.mLayout;
        if (fVar != null) {
            return fVar.generateLayoutParams(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC0938f fVar = this.mLayout;
        if (fVar != null) {
            return fVar.generateLayoutParams(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    public boolean isAnimating() {
        ItemAnimator itemAnimator = this.mItemAnimator;
        return itemAnimator != null && itemAnimator.mo36251b();
    }

    void saveOldPositions() {
        int c = this.mChildHelper.m36290c();
        for (int i = 0; i < c; i++) {
            AbstractC0959t childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m36287d(i));
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.saveOldPosition();
            }
        }
    }

    void clearOldPositions() {
        int c = this.mChildHelper.m36290c();
        for (int i = 0; i < c; i++) {
            AbstractC0959t childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m36287d(i));
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.clearOldPosition();
            }
        }
        this.mRecycler.m36658i();
    }

    void offsetPositionRecordsForMove(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int c = this.mChildHelper.m36290c();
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
            AbstractC0959t childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m36287d(i6));
            if (childViewHolderInt != null && childViewHolderInt.mPosition >= i5 && childViewHolderInt.mPosition <= i4) {
                if (childViewHolderInt.mPosition == i) {
                    childViewHolderInt.offsetPosition(i2 - i, false);
                } else {
                    childViewHolderInt.offsetPosition(i3, false);
                }
                this.mState.f7501i = true;
            }
        }
        this.mRecycler.m36694a(i, i2);
        requestLayout();
    }

    void offsetPositionRecordsForInsert(int i, int i2) {
        int c = this.mChildHelper.m36290c();
        for (int i3 = 0; i3 < c; i3++) {
            AbstractC0959t childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m36287d(i3));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.mPosition >= i) {
                childViewHolderInt.offsetPosition(i2, false);
                this.mState.f7501i = true;
            }
        }
        this.mRecycler.m36678b(i, i2);
        requestLayout();
    }

    void offsetPositionRecordsForRemove(int i, int i2, boolean z) {
        int i3 = i + i2;
        int c = this.mChildHelper.m36290c();
        for (int i4 = 0; i4 < c; i4++) {
            AbstractC0959t childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m36287d(i4));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                if (childViewHolderInt.mPosition >= i3) {
                    childViewHolderInt.offsetPosition(-i2, z);
                    this.mState.f7501i = true;
                } else if (childViewHolderInt.mPosition >= i) {
                    childViewHolderInt.flagRemovedAndOffsetPosition(i - 1, -i2, z);
                    this.mState.f7501i = true;
                }
            }
        }
        this.mRecycler.m36693a(i, i2, z);
        requestLayout();
    }

    void viewRangeUpdate(int i, int i2, Object obj) {
        int c = this.mChildHelper.m36290c();
        int i3 = i + i2;
        for (int i4 = 0; i4 < c; i4++) {
            View d = this.mChildHelper.m36287d(i4);
            AbstractC0959t childViewHolderInt = getChildViewHolderInt(d);
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.mPosition >= i && childViewHolderInt.mPosition < i3) {
                childViewHolderInt.addFlags(2);
                childViewHolderInt.addChangePayload(obj);
                ((LayoutParams) d.getLayoutParams()).f7457f = true;
            }
        }
        this.mRecycler.m36672c(i, i2);
    }

    boolean canReuseUpdatedViewHolder(AbstractC0959t tVar) {
        ItemAnimator itemAnimator = this.mItemAnimator;
        return itemAnimator == null || itemAnimator.mo36256a(tVar, tVar.getUnmodifiedPayloads());
    }

    void processDataSetCompletelyChanged(boolean z) {
        this.mDispatchItemsChangedEvent = z | this.mDispatchItemsChangedEvent;
        this.mDataSetHasChangedAfterLayout = true;
        markKnownViewsInvalid();
    }

    void markKnownViewsInvalid() {
        int c = this.mChildHelper.m36290c();
        for (int i = 0; i < c; i++) {
            AbstractC0959t childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m36287d(i));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.addFlags(6);
            }
        }
        markItemDecorInsetsDirty();
        this.mRecycler.m36659h();
    }

    public void invalidateItemDecorations() {
        if (this.mItemDecorations.size() != 0) {
            AbstractC0938f fVar = this.mLayout;
            if (fVar != null) {
                fVar.assertNotInLayoutOrScroll("Cannot invalidate item decorations during a scroll or layout");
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

    public AbstractC0959t getChildViewHolder(@NonNull View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return getChildViewHolderInt(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:?, code lost:
        return r3;
     */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View findContainingItemView(@androidx.annotation.NonNull android.view.View r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.findContainingItemView(android.view.View):android.view.View");
    }

    @Nullable
    public AbstractC0959t findContainingViewHolder(@NonNull View view) {
        View findContainingItemView = findContainingItemView(view);
        if (findContainingItemView == null) {
            return null;
        }
        return getChildViewHolder(findContainingItemView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static AbstractC0959t getChildViewHolderInt(View view) {
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).f7455d;
    }

    @Deprecated
    public int getChildPosition(@NonNull View view) {
        return getChildAdapterPosition(view);
    }

    public int getChildAdapterPosition(@NonNull View view) {
        AbstractC0959t childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getAbsoluteAdapterPosition();
        }
        return -1;
    }

    public int getChildLayoutPosition(@NonNull View view) {
        AbstractC0959t childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getLayoutPosition();
        }
        return -1;
    }

    public long getChildItemId(@NonNull View view) {
        AbstractC0959t childViewHolderInt;
        Adapter adapter = this.mAdapter;
        if (adapter == null || !adapter.hasStableIds() || (childViewHolderInt = getChildViewHolderInt(view)) == null) {
            return -1L;
        }
        return childViewHolderInt.getItemId();
    }

    @Nullable
    @Deprecated
    public AbstractC0959t findViewHolderForPosition(int i) {
        return findViewHolderForPosition(i, false);
    }

    @Nullable
    public AbstractC0959t findViewHolderForLayoutPosition(int i) {
        return findViewHolderForPosition(i, false);
    }

    @Nullable
    public AbstractC0959t findViewHolderForAdapterPosition(int i) {
        AbstractC0959t tVar = null;
        if (this.mDataSetHasChangedAfterLayout) {
            return null;
        }
        int c = this.mChildHelper.m36290c();
        for (int i2 = 0; i2 < c; i2++) {
            AbstractC0959t childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m36287d(i2));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && getAdapterPositionInRecyclerView(childViewHolderInt) == i) {
                if (!this.mChildHelper.m36288c(childViewHolderInt.itemView)) {
                    return childViewHolderInt;
                }
                tVar = childViewHolderInt;
            }
        }
        return tVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036 A[SYNTHETIC] */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    androidx.recyclerview.widget.RecyclerView.AbstractC0959t findViewHolderForPosition(int r6, boolean r7) {
        /*
            r5 = this;
            androidx.recyclerview.widget.g r0 = r5.mChildHelper
            int r0 = r0.m36290c()
            r1 = 0
            r2 = 0
        L_0x0008:
            if (r2 >= r0) goto L_0x003a
            androidx.recyclerview.widget.g r3 = r5.mChildHelper
            android.view.View r3 = r3.m36287d(r2)
            androidx.recyclerview.widget.RecyclerView$t r3 = getChildViewHolderInt(r3)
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
            androidx.recyclerview.widget.g r1 = r5.mChildHelper
            android.view.View r4 = r3.itemView
            boolean r1 = r1.m36288c(r4)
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.findViewHolderForPosition(int, boolean):androidx.recyclerview.widget.RecyclerView$t");
    }

    public AbstractC0959t findViewHolderForItemId(long j) {
        Adapter adapter = this.mAdapter;
        AbstractC0959t tVar = null;
        if (adapter == null || !adapter.hasStableIds()) {
            return null;
        }
        int c = this.mChildHelper.m36290c();
        for (int i = 0; i < c; i++) {
            AbstractC0959t childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m36287d(i));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && childViewHolderInt.getItemId() == j) {
                if (!this.mChildHelper.m36288c(childViewHolderInt.itemView)) {
                    return childViewHolderInt;
                }
                tVar = childViewHolderInt;
            }
        }
        return tVar;
    }

    @Nullable
    public View findChildViewUnder(float f, float f2) {
        for (int b = this.mChildHelper.m36293b() - 1; b >= 0; b--) {
            View b2 = this.mChildHelper.m36292b(b);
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

    public void offsetChildrenVertical(@AbstractC0059Px int i) {
        int b = this.mChildHelper.m36293b();
        for (int i2 = 0; i2 < b; i2++) {
            this.mChildHelper.m36292b(i2).offsetTopAndBottom(i);
        }
    }

    public void offsetChildrenHorizontal(@AbstractC0059Px int i) {
        int b = this.mChildHelper.m36293b();
        for (int i2 = 0; i2 < b; i2++) {
            this.mChildHelper.m36292b(i2).offsetLeftAndRight(i);
        }
    }

    public void getDecoratedBoundsWithMargins(@NonNull View view, @NonNull Rect rect) {
        getDecoratedBoundsWithMarginsInt(view, rect);
    }

    static void getDecoratedBoundsWithMarginsInt(View view, Rect rect) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect2 = layoutParams.f7456e;
        rect.set((view.getLeft() - rect2.left) - layoutParams.leftMargin, (view.getTop() - rect2.top) - layoutParams.topMargin, view.getRight() + rect2.right + layoutParams.rightMargin, view.getBottom() + rect2.bottom + layoutParams.bottomMargin);
    }

    Rect getItemDecorInsetsForChild(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (!layoutParams.f7457f) {
            return layoutParams.f7456e;
        }
        if (this.mState.m36637b() && (layoutParams.m36730f() || layoutParams.m36732d())) {
            return layoutParams.f7456e;
        }
        Rect rect = layoutParams.f7456e;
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
        layoutParams.f7457f = false;
        return rect;
    }

    void dispatchOnScrolled(int i, int i2) {
        this.mDispatchScrollCounter++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        onScrolled(i, i2);
        AbstractC0946j jVar = this.mScrollListener;
        if (jVar != null) {
            jVar.onScrolled(this, i, i2);
        }
        List<AbstractC0946j> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrolled(this, i, i2);
            }
        }
        this.mDispatchScrollCounter--;
    }

    void dispatchOnScrollStateChanged(int i) {
        AbstractC0938f fVar = this.mLayout;
        if (fVar != null) {
            fVar.onScrollStateChanged(i);
        }
        onScrollStateChanged(i);
        AbstractC0946j jVar = this.mScrollListener;
        if (jVar != null) {
            jVar.onScrollStateChanged(this, i);
        }
        List<AbstractC0946j> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrollStateChanged(this, i);
            }
        }
    }

    public boolean hasPendingAdapterUpdates() {
        return !this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout || this.mAdapterHelper.m36466d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.RecyclerView$s */
    /* loaded from: classes.dex */
    public class RunnableC0958s implements Runnable {

        /* renamed from: a */
        OverScroller f7513a;

        /* renamed from: d */
        private int f7516d;

        /* renamed from: e */
        private int f7517e;

        /* renamed from: b */
        Interpolator f7514b = RecyclerView.sQuinticInterpolator;

        /* renamed from: f */
        private boolean f7518f = false;

        /* renamed from: g */
        private boolean f7519g = false;

        RunnableC0958s() {
            this.f7513a = new OverScroller(RecyclerView.this.getContext(), RecyclerView.sQuinticInterpolator);
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            if (RecyclerView.this.mLayout == null) {
                m36620b();
                return;
            }
            this.f7519g = false;
            this.f7518f = true;
            RecyclerView.this.consumePendingUpdateOperations();
            OverScroller overScroller = this.f7513a;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i3 = currX - this.f7516d;
                int i4 = currY - this.f7517e;
                this.f7516d = currX;
                this.f7517e = currY;
                RecyclerView.this.mReusableIntPair[0] = 0;
                RecyclerView.this.mReusableIntPair[1] = 0;
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.dispatchNestedPreScroll(i3, i4, recyclerView.mReusableIntPair, null, 1)) {
                    i3 -= RecyclerView.this.mReusableIntPair[0];
                    i4 -= RecyclerView.this.mReusableIntPair[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.considerReleasingGlowsOnScroll(i3, i4);
                }
                if (RecyclerView.this.mAdapter != null) {
                    RecyclerView.this.mReusableIntPair[0] = 0;
                    RecyclerView.this.mReusableIntPair[1] = 0;
                    RecyclerView recyclerView2 = RecyclerView.this;
                    recyclerView2.scrollStep(i3, i4, recyclerView2.mReusableIntPair);
                    i2 = RecyclerView.this.mReusableIntPair[0];
                    i = RecyclerView.this.mReusableIntPair[1];
                    i3 -= i2;
                    i4 -= i;
                    AbstractC0953p pVar = RecyclerView.this.mLayout.mSmoothScroller;
                    if (pVar != null && !pVar.isPendingInitialRun() && pVar.isRunning()) {
                        int h = RecyclerView.this.mState.m36629h();
                        if (h == 0) {
                            pVar.stop();
                        } else if (pVar.getTargetPosition() >= h) {
                            pVar.setTargetPosition(h - 1);
                            pVar.onAnimation(i2, i);
                        } else {
                            pVar.onAnimation(i2, i);
                        }
                    }
                } else {
                    i2 = 0;
                    i = 0;
                }
                if (!RecyclerView.this.mItemDecorations.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView.this.mReusableIntPair[0] = 0;
                RecyclerView.this.mReusableIntPair[1] = 0;
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.dispatchNestedScroll(i2, i, i3, i4, null, 1, recyclerView3.mReusableIntPair);
                int i5 = i3 - RecyclerView.this.mReusableIntPair[0];
                int i6 = i4 - RecyclerView.this.mReusableIntPair[1];
                if (!(i2 == 0 && i == 0)) {
                    RecyclerView.this.dispatchOnScrolled(i2, i);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i5 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i6 != 0));
                AbstractC0953p pVar2 = RecyclerView.this.mLayout.mSmoothScroller;
                if ((pVar2 != null && pVar2.isPendingInitialRun()) || !z) {
                    m36625a();
                    if (RecyclerView.this.mGapWorker != null) {
                        RecyclerView.this.mGapWorker.m36179a(RecyclerView.this, i2, i);
                    }
                } else {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        int i7 = i5 < 0 ? -currVelocity : i5 > 0 ? currVelocity : 0;
                        if (i6 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i6 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.absorbGlows(i7, currVelocity);
                    }
                    if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                        RecyclerView.this.mPrefetchRegistry.m36172a();
                    }
                }
            }
            AbstractC0953p pVar3 = RecyclerView.this.mLayout.mSmoothScroller;
            if (pVar3 != null && pVar3.isPendingInitialRun()) {
                pVar3.onAnimation(0, 0);
            }
            this.f7518f = false;
            if (this.f7519g) {
                m36619c();
                return;
            }
            RecyclerView.this.setScrollState(0);
            RecyclerView.this.stopNestedScroll(1);
        }

        /* renamed from: a */
        void m36625a() {
            if (this.f7518f) {
                this.f7519g = true;
            } else {
                m36619c();
            }
        }

        /* renamed from: c */
        private void m36619c() {
            RecyclerView.this.removeCallbacks(this);
            ViewCompat.m39051a(RecyclerView.this, this);
        }

        /* renamed from: a */
        public void m36623a(int i, int i2) {
            RecyclerView.this.setScrollState(2);
            this.f7517e = 0;
            this.f7516d = 0;
            if (this.f7514b != RecyclerView.sQuinticInterpolator) {
                this.f7514b = RecyclerView.sQuinticInterpolator;
                this.f7513a = new OverScroller(RecyclerView.this.getContext(), RecyclerView.sQuinticInterpolator);
            }
            this.f7513a.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            m36625a();
        }

        /* renamed from: a */
        public void m36621a(int i, int i2, int i3, @Nullable Interpolator interpolator) {
            int a = i3 == Integer.MIN_VALUE ? m36622a(i, i2, 0, 0) : i3;
            if (interpolator == null) {
                interpolator = RecyclerView.sQuinticInterpolator;
            }
            if (this.f7514b != interpolator) {
                this.f7514b = interpolator;
                this.f7513a = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f7517e = 0;
            this.f7516d = 0;
            RecyclerView.this.setScrollState(2);
            this.f7513a.startScroll(0, 0, i, i2, a);
            if (Build.VERSION.SDK_INT < 23) {
                this.f7513a.computeScrollOffset();
            }
            m36625a();
        }

        /* renamed from: a */
        private float m36624a(float f) {
            return (float) Math.sin((f - 0.5f) * 0.47123894f);
        }

        /* renamed from: a */
        private int m36622a(int i, int i2, int i3, int i4) {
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
            float a = f2 + (m36624a(Math.min(1.0f, (sqrt2 * 1.0f) / f)) * f2);
            if (sqrt > 0) {
                i5 = Math.round(Math.abs(a / sqrt) * 1000.0f) * 4;
            } else {
                if (!z) {
                    abs = abs2;
                }
                i5 = (int) (((abs / f) + 1.0f) * 300.0f);
            }
            return Math.min(i5, 2000);
        }

        /* renamed from: b */
        public void m36620b() {
            RecyclerView.this.removeCallbacks(this);
            this.f7513a.abortAnimation();
        }
    }

    void repositionShadowingViews() {
        int b = this.mChildHelper.m36293b();
        for (int i = 0; i < b; i++) {
            View b2 = this.mChildHelper.m36292b(i);
            AbstractC0959t childViewHolder = getChildViewHolder(b2);
            if (!(childViewHolder == null || childViewHolder.mShadowingHolder == null)) {
                View view = childViewHolder.mShadowingHolder.itemView;
                int left = b2.getLeft();
                int top2 = b2.getTop();
                if (left != view.getLeft() || top2 != view.getTop()) {
                    view.layout(left, top2, view.getWidth() + left, view.getHeight() + top2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.recyclerview.widget.RecyclerView$n */
    /* loaded from: classes.dex */
    public class C0951n extends AbstractC0934b {
        C0951n() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0934b
        public void onChanged() {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            RecyclerView.this.mState.f7501i = true;
            RecyclerView.this.processDataSetCompletelyChanged(true);
            if (!RecyclerView.this.mAdapterHelper.m36466d()) {
                RecyclerView.this.requestLayout();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0934b
        public void onItemRangeChanged(int i, int i2, Object obj) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.m36478a(i, i2, obj)) {
                m36655a();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0934b
        public void onItemRangeInserted(int i, int i2) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.m36472b(i, i2)) {
                m36655a();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0934b
        public void onItemRangeRemoved(int i, int i2) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.m36468c(i, i2)) {
                m36655a();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0934b
        public void onItemRangeMoved(int i, int i2, int i3) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.m36479a(i, i2, i3)) {
                m36655a();
            }
        }

        /* renamed from: a */
        void m36655a() {
            if (!RecyclerView.POST_UPDATES_ON_ANIMATION || !RecyclerView.this.mHasFixedSize || !RecyclerView.this.mIsAttached) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.mAdapterUpdateDuringMeasure = true;
                recyclerView.requestLayout();
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            ViewCompat.m39051a(recyclerView2, recyclerView2.mUpdateChildViewsRunnable);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0934b
        public void onStateRestorationPolicyChanged() {
            Adapter adapter;
            if (RecyclerView.this.mPendingSavedState != null && (adapter = RecyclerView.this.mAdapter) != null && adapter.canRestoreState()) {
                RecyclerView.this.requestLayout();
            }
        }
    }

    /* loaded from: classes.dex */
    public static class EdgeEffectFactory {

        /* renamed from: a */
        public static final int f7435a = 0;

        /* renamed from: b */
        public static final int f7436b = 1;

        /* renamed from: c */
        public static final int f7437c = 2;

        /* renamed from: d */
        public static final int f7438d = 3;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface EdgeDirection {
        }

        @NonNull
        /* renamed from: a */
        protected EdgeEffect m36755a(@NonNull RecyclerView recyclerView, int i) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$k */
    /* loaded from: classes.dex */
    public static class C0947k {

        /* renamed from: b */
        private static final int f7467b = 5;

        /* renamed from: a */
        SparseArray<C0948a> f7468a = new SparseArray<>();

        /* renamed from: c */
        private int f7469c = 0;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.recyclerview.widget.RecyclerView$k$a */
        /* loaded from: classes.dex */
        public static class C0948a {

            /* renamed from: a */
            final ArrayList<AbstractC0959t> f7470a = new ArrayList<>();

            /* renamed from: b */
            int f7471b = 5;

            /* renamed from: c */
            long f7472c = 0;

            /* renamed from: d */
            long f7473d = 0;

            C0948a() {
            }
        }

        /* renamed from: a */
        public void m36711a() {
            for (int i = 0; i < this.f7468a.size(); i++) {
                this.f7468a.valueAt(i).f7470a.clear();
            }
        }

        /* renamed from: a */
        public void m36709a(int i, int i2) {
            C0948a c = m36698c(i);
            c.f7471b = i2;
            ArrayList<AbstractC0959t> arrayList = c.f7470a;
            while (arrayList.size() > i2) {
                arrayList.remove(arrayList.size() - 1);
            }
        }

        /* renamed from: a */
        public int m36710a(int i) {
            return m36698c(i).f7470a.size();
        }

        @Nullable
        /* renamed from: b */
        public AbstractC0959t m36702b(int i) {
            C0948a aVar = this.f7468a.get(i);
            if (aVar == null || aVar.f7470a.isEmpty()) {
                return null;
            }
            ArrayList<AbstractC0959t> arrayList = aVar.f7470a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).isAttachedToTransitionOverlay()) {
                    return arrayList.remove(size);
                }
            }
            return null;
        }

        /* renamed from: b */
        int m36703b() {
            int i = 0;
            for (int i2 = 0; i2 < this.f7468a.size(); i2++) {
                ArrayList<AbstractC0959t> arrayList = this.f7468a.valueAt(i2).f7470a;
                if (arrayList != null) {
                    i += arrayList.size();
                }
            }
            return i;
        }

        /* renamed from: a */
        public void m36704a(AbstractC0959t tVar) {
            int itemViewType = tVar.getItemViewType();
            ArrayList<AbstractC0959t> arrayList = m36698c(itemViewType).f7470a;
            if (this.f7468a.get(itemViewType).f7471b > arrayList.size()) {
                tVar.resetInternal();
                arrayList.add(tVar);
            }
        }

        /* renamed from: a */
        long m36706a(long j, long j2) {
            return j == 0 ? j2 : ((j / 4) * 3) + (j2 / 4);
        }

        /* renamed from: a */
        void m36708a(int i, long j) {
            C0948a c = m36698c(i);
            c.f7472c = m36706a(c.f7472c, j);
        }

        /* renamed from: b */
        void m36701b(int i, long j) {
            C0948a c = m36698c(i);
            c.f7473d = m36706a(c.f7473d, j);
        }

        /* renamed from: a */
        boolean m36707a(int i, long j, long j2) {
            long j3 = m36698c(i).f7472c;
            return j3 == 0 || j + j3 < j2;
        }

        /* renamed from: b */
        boolean m36700b(int i, long j, long j2) {
            long j3 = m36698c(i).f7473d;
            return j3 == 0 || j + j3 < j2;
        }

        /* renamed from: c */
        void m36699c() {
            this.f7469c++;
        }

        /* renamed from: d */
        void m36697d() {
            this.f7469c--;
        }

        /* renamed from: a */
        void m36705a(Adapter adapter, Adapter adapter2, boolean z) {
            if (adapter != null) {
                m36697d();
            }
            if (!z && this.f7469c == 0) {
                m36711a();
            }
            if (adapter2 != null) {
                m36699c();
            }
        }

        /* renamed from: c */
        private C0948a m36698c(int i) {
            C0948a aVar = this.f7468a.get(i);
            if (aVar != null) {
                return aVar;
            }
            C0948a aVar2 = new C0948a();
            this.f7468a.put(i, aVar2);
            return aVar2;
        }
    }

    @Nullable
    static RecyclerView findNestedRecyclerView(@NonNull View view) {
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

    static void clearNestedRecyclerViewIfNotNested(@NonNull AbstractC0959t tVar) {
        if (tVar.mNestedRecyclerView != null) {
            RecyclerView recyclerView = tVar.mNestedRecyclerView.get();
            while (recyclerView != null) {
                if (recyclerView != tVar.itemView) {
                    ViewParent parent = recyclerView.getParent();
                    recyclerView = parent instanceof View ? (View) parent : null;
                } else {
                    return;
                }
            }
            tVar.mNestedRecyclerView = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getNanoTime() {
        if (ALLOW_THREAD_GAP_WORK) {
            return System.nanoTime();
        }
        return 0L;
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$l */
    /* loaded from: classes.dex */
    public final class C0949l {

        /* renamed from: f */
        static final int f7474f = 2;

        /* renamed from: e */
        C0947k f7479e;

        /* renamed from: j */
        private AbstractC0957r f7483j;

        /* renamed from: a */
        final ArrayList<AbstractC0959t> f7475a = new ArrayList<>();

        /* renamed from: b */
        ArrayList<AbstractC0959t> f7476b = null;

        /* renamed from: c */
        final ArrayList<AbstractC0959t> f7477c = new ArrayList<>();

        /* renamed from: h */
        private final List<AbstractC0959t> f7481h = Collections.unmodifiableList(this.f7475a);

        /* renamed from: i */
        private int f7482i = 2;

        /* renamed from: d */
        int f7478d = 2;

        public C0949l() {
        }

        /* renamed from: a */
        public void m36696a() {
            this.f7475a.clear();
            m36669d();
        }

        /* renamed from: a */
        public void m36695a(int i) {
            this.f7482i = i;
            m36680b();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public void m36680b() {
            this.f7478d = this.f7482i + (RecyclerView.this.mLayout != null ? RecyclerView.this.mLayout.mPrefetchMaxCountObserved : 0);
            for (int size = this.f7477c.size() - 1; size >= 0 && this.f7477c.size() > this.f7478d; size--) {
                m36668d(size);
            }
        }

        @NonNull
        /* renamed from: c */
        public List<AbstractC0959t> m36674c() {
            return this.f7481h;
        }

        /* renamed from: a */
        boolean m36683a(AbstractC0959t tVar) {
            if (tVar.isRemoved()) {
                return RecyclerView.this.mState.m36637b();
            }
            if (tVar.mPosition < 0 || tVar.mPosition >= RecyclerView.this.mAdapter.getItemCount()) {
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + tVar + RecyclerView.this.exceptionLabel());
            } else if (RecyclerView.this.mState.m36637b() || RecyclerView.this.mAdapter.getItemViewType(tVar.mPosition) == tVar.getItemViewType()) {
                return !RecyclerView.this.mAdapter.hasStableIds() || tVar.getItemId() == RecyclerView.this.mAdapter.getItemId(tVar.mPosition);
            } else {
                return false;
            }
        }

        /* renamed from: a */
        private boolean m36682a(@NonNull AbstractC0959t tVar, int i, int i2, long j) {
            tVar.mBindingAdapter = null;
            tVar.mOwnerRecyclerView = RecyclerView.this;
            int itemViewType = tVar.getItemViewType();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j != Long.MAX_VALUE && !this.f7479e.m36700b(itemViewType, nanoTime, j)) {
                return false;
            }
            RecyclerView.this.mAdapter.bindViewHolder(tVar, i);
            this.f7479e.m36701b(tVar.getItemViewType(), RecyclerView.this.getNanoTime() - nanoTime);
            m36664e(tVar);
            if (!RecyclerView.this.mState.m36637b()) {
                return true;
            }
            tVar.mPreLayoutPosition = i2;
            return true;
        }

        /* renamed from: a */
        public void m36688a(@NonNull View view, int i) {
            LayoutParams layoutParams;
            AbstractC0959t childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                int b = RecyclerView.this.mAdapterHelper.m36473b(i);
                if (b < 0 || b >= RecyclerView.this.mAdapter.getItemCount()) {
                    throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + b + ").state:" + RecyclerView.this.mState.m36629h() + RecyclerView.this.exceptionLabel());
                }
                m36682a(childViewHolderInt, b, i, Long.MAX_VALUE);
                ViewGroup.LayoutParams layoutParams2 = childViewHolderInt.itemView.getLayoutParams();
                if (layoutParams2 == null) {
                    layoutParams = (LayoutParams) RecyclerView.this.generateDefaultLayoutParams();
                    childViewHolderInt.itemView.setLayoutParams(layoutParams);
                } else if (!RecyclerView.this.checkLayoutParams(layoutParams2)) {
                    layoutParams = (LayoutParams) RecyclerView.this.generateLayoutParams(layoutParams2);
                    childViewHolderInt.itemView.setLayoutParams(layoutParams);
                } else {
                    layoutParams = (LayoutParams) layoutParams2;
                }
                boolean z = true;
                layoutParams.f7457f = true;
                layoutParams.f7455d = childViewHolderInt;
                if (childViewHolderInt.itemView.getParent() != null) {
                    z = false;
                }
                layoutParams.f7458g = z;
                return;
            }
            throw new IllegalArgumentException("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter" + RecyclerView.this.exceptionLabel());
        }

        /* renamed from: b */
        public int m36679b(int i) {
            if (i >= 0 && i < RecyclerView.this.mState.m36629h()) {
                return !RecyclerView.this.mState.m36637b() ? i : RecyclerView.this.mAdapterHelper.m36473b(i);
            }
            throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + RecyclerView.this.mState.m36629h() + RecyclerView.this.exceptionLabel());
        }

        @NonNull
        /* renamed from: c */
        public View m36673c(int i) {
            return m36692a(i, false);
        }

        /* renamed from: a */
        View m36692a(int i, boolean z) {
            return m36691a(i, z, Long.MAX_VALUE).itemView;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Removed duplicated region for block: B:96:0x0207  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x0215  */
        @androidx.annotation.Nullable
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public androidx.recyclerview.widget.RecyclerView.AbstractC0959t m36691a(int r17, boolean r18, long r19) {
            /*
                Method dump skipped, instructions count: 624
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.C0949l.m36691a(int, boolean, long):androidx.recyclerview.widget.RecyclerView$t");
        }

        /* renamed from: e */
        private void m36664e(AbstractC0959t tVar) {
            if (RecyclerView.this.isAccessibilityEnabled()) {
                View view = tVar.itemView;
                if (ViewCompat.m38975i(view) == 0) {
                    ViewCompat.m38990e(view, 1);
                }
                if (RecyclerView.this.mAccessibilityDelegate != null) {
                    AccessibilityDelegateCompat b = RecyclerView.this.mAccessibilityDelegate.m36447b();
                    if (b instanceof RecyclerViewAccessibilityDelegate.C0969a) {
                        ((RecyclerViewAccessibilityDelegate.C0969a) b).m36446a(view);
                    }
                    ViewCompat.m39058a(view, b);
                }
            }
        }

        /* renamed from: f */
        private void m36661f(AbstractC0959t tVar) {
            if (tVar.itemView instanceof ViewGroup) {
                m36687a((ViewGroup) tVar.itemView, false);
            }
        }

        /* renamed from: a */
        private void m36687a(ViewGroup viewGroup, boolean z) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    m36687a((ViewGroup) childAt, true);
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
        public void m36689a(@NonNull View view) {
            AbstractC0959t childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (childViewHolderInt.isScrap()) {
                childViewHolderInt.unScrap();
            } else if (childViewHolderInt.wasReturnedFromScrap()) {
                childViewHolderInt.clearReturnedFromScrapFlag();
            }
            m36675b(childViewHolderInt);
            if (RecyclerView.this.mItemAnimator != null && !childViewHolderInt.isRecyclable()) {
                RecyclerView.this.mItemAnimator.mo36244d(childViewHolderInt);
            }
        }

        /* renamed from: d */
        void m36669d() {
            for (int size = this.f7477c.size() - 1; size >= 0; size--) {
                m36668d(size);
            }
            this.f7477c.clear();
            if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                RecyclerView.this.mPrefetchRegistry.m36172a();
            }
        }

        /* renamed from: d */
        void m36668d(int i) {
            m36681a(this.f7477c.get(i), true);
            this.f7477c.remove(i);
        }

        /* renamed from: b */
        void m36675b(AbstractC0959t tVar) {
            boolean z;
            boolean z2 = false;
            if (tVar.isScrap() || tVar.itemView.getParent() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(tVar.isScrap());
                sb.append(" isAttached:");
                if (tVar.itemView.getParent() != null) {
                    z2 = true;
                }
                sb.append(z2);
                sb.append(RecyclerView.this.exceptionLabel());
                throw new IllegalArgumentException(sb.toString());
            } else if (tVar.isTmpDetached()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + tVar + RecyclerView.this.exceptionLabel());
            } else if (!tVar.shouldIgnore()) {
                boolean doesTransientStatePreventRecycling = tVar.doesTransientStatePreventRecycling();
                if ((RecyclerView.this.mAdapter != null && doesTransientStatePreventRecycling && RecyclerView.this.mAdapter.onFailedToRecycleView(tVar)) || tVar.isRecyclable()) {
                    if (this.f7478d <= 0 || tVar.hasAnyOfTheFlags(526)) {
                        z = false;
                    } else {
                        int size = this.f7477c.size();
                        if (size >= this.f7478d && size > 0) {
                            m36668d(0);
                            size--;
                        }
                        if (RecyclerView.ALLOW_THREAD_GAP_WORK && size > 0 && !RecyclerView.this.mPrefetchRegistry.m36171a(tVar.mPosition)) {
                            int i = size - 1;
                            while (i >= 0) {
                                if (!RecyclerView.this.mPrefetchRegistry.m36171a(this.f7477c.get(i).mPosition)) {
                                    break;
                                }
                                i--;
                            }
                            size = i + 1;
                        }
                        this.f7477c.add(size, tVar);
                        z = true;
                    }
                    if (!z) {
                        m36681a(tVar, true);
                        z2 = true;
                    }
                } else {
                    z = false;
                }
                RecyclerView.this.mViewInfoStore.m36355g(tVar);
                if (!z && !z2 && doesTransientStatePreventRecycling) {
                    tVar.mBindingAdapter = null;
                    tVar.mOwnerRecyclerView = null;
                }
            } else {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.exceptionLabel());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m36681a(@NonNull AbstractC0959t tVar, boolean z) {
            RecyclerView.clearNestedRecyclerViewIfNotNested(tVar);
            View view = tVar.itemView;
            if (RecyclerView.this.mAccessibilityDelegate != null) {
                AccessibilityDelegateCompat b = RecyclerView.this.mAccessibilityDelegate.m36447b();
                ViewCompat.m39058a(view, b instanceof RecyclerViewAccessibilityDelegate.C0969a ? ((RecyclerViewAccessibilityDelegate.C0969a) b).m36445b(view) : null);
            }
            if (z) {
                m36667d(tVar);
            }
            tVar.mBindingAdapter = null;
            tVar.mOwnerRecyclerView = null;
            m36660g().m36704a(tVar);
        }

        /* renamed from: b */
        void m36676b(View view) {
            AbstractC0959t childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            childViewHolderInt.mScrapContainer = null;
            childViewHolderInt.mInChangeScrap = false;
            childViewHolderInt.clearReturnedFromScrapFlag();
            m36675b(childViewHolderInt);
        }

        /* renamed from: c */
        void m36671c(View view) {
            AbstractC0959t childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (!childViewHolderInt.hasAnyOfTheFlags(12) && childViewHolderInt.isUpdated() && !RecyclerView.this.canReuseUpdatedViewHolder(childViewHolderInt)) {
                if (this.f7476b == null) {
                    this.f7476b = new ArrayList<>();
                }
                childViewHolderInt.setScrapContainer(this, true);
                this.f7476b.add(childViewHolderInt);
            } else if (!childViewHolderInt.isInvalid() || childViewHolderInt.isRemoved() || RecyclerView.this.mAdapter.hasStableIds()) {
                childViewHolderInt.setScrapContainer(this, false);
                this.f7475a.add(childViewHolderInt);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.exceptionLabel());
            }
        }

        /* renamed from: c */
        void m36670c(AbstractC0959t tVar) {
            if (tVar.mInChangeScrap) {
                this.f7476b.remove(tVar);
            } else {
                this.f7475a.remove(tVar);
            }
            tVar.mScrapContainer = null;
            tVar.mInChangeScrap = false;
            tVar.clearReturnedFromScrapFlag();
        }

        /* renamed from: e */
        int m36666e() {
            return this.f7475a.size();
        }

        /* renamed from: e */
        View m36665e(int i) {
            return this.f7475a.get(i).itemView;
        }

        /* renamed from: f */
        void m36663f() {
            this.f7475a.clear();
            ArrayList<AbstractC0959t> arrayList = this.f7476b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        /* renamed from: f */
        AbstractC0959t m36662f(int i) {
            int size;
            int b;
            ArrayList<AbstractC0959t> arrayList = this.f7476b;
            if (arrayList == null || (size = arrayList.size()) == 0) {
                return null;
            }
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC0959t tVar = this.f7476b.get(i2);
                if (!tVar.wasReturnedFromScrap() && tVar.getLayoutPosition() == i) {
                    tVar.addFlags(32);
                    return tVar;
                }
            }
            if (RecyclerView.this.mAdapter.hasStableIds() && (b = RecyclerView.this.mAdapterHelper.m36473b(i)) > 0 && b < RecyclerView.this.mAdapter.getItemCount()) {
                long itemId = RecyclerView.this.mAdapter.getItemId(b);
                for (int i3 = 0; i3 < size; i3++) {
                    AbstractC0959t tVar2 = this.f7476b.get(i3);
                    if (!tVar2.wasReturnedFromScrap() && tVar2.getItemId() == itemId) {
                        tVar2.addFlags(32);
                        return tVar2;
                    }
                }
            }
            return null;
        }

        /* renamed from: b */
        AbstractC0959t m36677b(int i, boolean z) {
            View c;
            int size = this.f7475a.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC0959t tVar = this.f7475a.get(i2);
                if (!tVar.wasReturnedFromScrap() && tVar.getLayoutPosition() == i && !tVar.isInvalid() && (RecyclerView.this.mState.f7502j || !tVar.isRemoved())) {
                    tVar.addFlags(32);
                    return tVar;
                }
            }
            if (z || (c = RecyclerView.this.mChildHelper.m36289c(i)) == null) {
                int size2 = this.f7477c.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    AbstractC0959t tVar2 = this.f7477c.get(i3);
                    if (!tVar2.isInvalid() && tVar2.getLayoutPosition() == i && !tVar2.isAttachedToTransitionOverlay()) {
                        if (!z) {
                            this.f7477c.remove(i3);
                        }
                        return tVar2;
                    }
                }
                return null;
            }
            AbstractC0959t childViewHolderInt = RecyclerView.getChildViewHolderInt(c);
            RecyclerView.this.mChildHelper.m36284e(c);
            int b = RecyclerView.this.mChildHelper.m36291b(c);
            if (b != -1) {
                RecyclerView.this.mChildHelper.m36285e(b);
                m36671c(c);
                childViewHolderInt.addFlags(8224);
                return childViewHolderInt;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + childViewHolderInt + RecyclerView.this.exceptionLabel());
        }

        /* renamed from: a */
        AbstractC0959t m36690a(long j, int i, boolean z) {
            for (int size = this.f7475a.size() - 1; size >= 0; size--) {
                AbstractC0959t tVar = this.f7475a.get(size);
                if (tVar.getItemId() == j && !tVar.wasReturnedFromScrap()) {
                    if (i == tVar.getItemViewType()) {
                        tVar.addFlags(32);
                        if (tVar.isRemoved() && !RecyclerView.this.mState.m36637b()) {
                            tVar.setFlags(2, 14);
                        }
                        return tVar;
                    } else if (!z) {
                        this.f7475a.remove(size);
                        RecyclerView.this.removeDetachedView(tVar.itemView, false);
                        m36676b(tVar.itemView);
                    }
                }
            }
            int size2 = this.f7477c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                AbstractC0959t tVar2 = this.f7477c.get(size2);
                if (tVar2.getItemId() == j && !tVar2.isAttachedToTransitionOverlay()) {
                    if (i == tVar2.getItemViewType()) {
                        if (!z) {
                            this.f7477c.remove(size2);
                        }
                        return tVar2;
                    } else if (!z) {
                        m36668d(size2);
                        return null;
                    }
                }
            }
        }

        /* renamed from: d */
        void m36667d(@NonNull AbstractC0959t tVar) {
            if (RecyclerView.this.mRecyclerListener != null) {
                RecyclerView.this.mRecyclerListener.m36656a(tVar);
            }
            if (RecyclerView.this.mAdapter != null) {
                RecyclerView.this.mAdapter.onViewRecycled(tVar);
            }
            if (RecyclerView.this.mState != null) {
                RecyclerView.this.mViewInfoStore.m36355g(tVar);
            }
        }

        /* renamed from: a */
        void m36686a(Adapter adapter, Adapter adapter2, boolean z) {
            m36696a();
            m36660g().m36705a(adapter, adapter2, z);
        }

        /* renamed from: a */
        void m36694a(int i, int i2) {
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
            int size = this.f7477c.size();
            for (int i6 = 0; i6 < size; i6++) {
                AbstractC0959t tVar = this.f7477c.get(i6);
                if (tVar != null && tVar.mPosition >= i5 && tVar.mPosition <= i4) {
                    if (tVar.mPosition == i) {
                        tVar.offsetPosition(i2 - i, false);
                    } else {
                        tVar.offsetPosition(i3, false);
                    }
                }
            }
        }

        /* renamed from: b */
        void m36678b(int i, int i2) {
            int size = this.f7477c.size();
            for (int i3 = 0; i3 < size; i3++) {
                AbstractC0959t tVar = this.f7477c.get(i3);
                if (tVar != null && tVar.mPosition >= i) {
                    tVar.offsetPosition(i2, true);
                }
            }
        }

        /* renamed from: a */
        void m36693a(int i, int i2, boolean z) {
            int i3 = i + i2;
            for (int size = this.f7477c.size() - 1; size >= 0; size--) {
                AbstractC0959t tVar = this.f7477c.get(size);
                if (tVar != null) {
                    if (tVar.mPosition >= i3) {
                        tVar.offsetPosition(-i2, z);
                    } else if (tVar.mPosition >= i) {
                        tVar.addFlags(8);
                        m36668d(size);
                    }
                }
            }
        }

        /* renamed from: a */
        void m36684a(AbstractC0957r rVar) {
            this.f7483j = rVar;
        }

        /* renamed from: a */
        void m36685a(C0947k kVar) {
            C0947k kVar2 = this.f7479e;
            if (kVar2 != null) {
                kVar2.m36697d();
            }
            this.f7479e = kVar;
            if (this.f7479e != null && RecyclerView.this.getAdapter() != null) {
                this.f7479e.m36699c();
            }
        }

        /* renamed from: g */
        C0947k m36660g() {
            if (this.f7479e == null) {
                this.f7479e = new C0947k();
            }
            return this.f7479e;
        }

        /* renamed from: c */
        void m36672c(int i, int i2) {
            int i3;
            int i4 = i2 + i;
            for (int size = this.f7477c.size() - 1; size >= 0; size--) {
                AbstractC0959t tVar = this.f7477c.get(size);
                if (tVar != null && (i3 = tVar.mPosition) >= i && i3 < i4) {
                    tVar.addFlags(2);
                    m36668d(size);
                }
            }
        }

        /* renamed from: h */
        void m36659h() {
            int size = this.f7477c.size();
            for (int i = 0; i < size; i++) {
                AbstractC0959t tVar = this.f7477c.get(i);
                if (tVar != null) {
                    tVar.addFlags(6);
                    tVar.addChangePayload(null);
                }
            }
            if (RecyclerView.this.mAdapter == null || !RecyclerView.this.mAdapter.hasStableIds()) {
                m36669d();
            }
        }

        /* renamed from: i */
        void m36658i() {
            int size = this.f7477c.size();
            for (int i = 0; i < size; i++) {
                this.f7477c.get(i).clearOldPosition();
            }
            int size2 = this.f7475a.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.f7475a.get(i2).clearOldPosition();
            }
            ArrayList<AbstractC0959t> arrayList = this.f7476b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    this.f7476b.get(i3).clearOldPosition();
                }
            }
        }

        /* renamed from: j */
        void m36657j() {
            int size = this.f7477c.size();
            for (int i = 0; i < size; i++) {
                LayoutParams layoutParams = (LayoutParams) this.f7477c.get(i).itemView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.f7457f = true;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class Adapter<VH extends AbstractC0959t> {
        private final C0933a mObservable = new C0933a();
        private boolean mHasStableIds = false;
        private StateRestorationPolicy mStateRestorationPolicy = StateRestorationPolicy.ALLOW;

        /* loaded from: classes.dex */
        public enum StateRestorationPolicy {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        public int findRelativeAdapterPositionIn(@NonNull Adapter<? extends AbstractC0959t> adapter, @NonNull AbstractC0959t tVar, int i) {
            if (adapter == this) {
                return i;
            }
            return -1;
        }

        public abstract int getItemCount();

        public long getItemId(int i) {
            return -1L;
        }

        public int getItemViewType(int i) {
            return 0;
        }

        public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        }

        public abstract void onBindViewHolder(@NonNull VH vh, int i);

        @NonNull
        public abstract VH onCreateViewHolder(@NonNull ViewGroup viewGroup, int i);

        public void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        }

        public boolean onFailedToRecycleView(@NonNull VH vh) {
            return false;
        }

        public void onViewAttachedToWindow(@NonNull VH vh) {
        }

        public void onViewDetachedFromWindow(@NonNull VH vh) {
        }

        public void onViewRecycled(@NonNull VH vh) {
        }

        public void onBindViewHolder(@NonNull VH vh, int i, @NonNull List<Object> list) {
            onBindViewHolder(vh, i);
        }

        @NonNull
        public final VH createViewHolder(@NonNull ViewGroup viewGroup, int i) {
            try {
                TraceCompat.m39257a(RecyclerView.TRACE_CREATE_VIEW_TAG);
                VH onCreateViewHolder = onCreateViewHolder(viewGroup, i);
                if (onCreateViewHolder.itemView.getParent() == null) {
                    onCreateViewHolder.mItemViewType = i;
                    return onCreateViewHolder;
                }
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            } finally {
                TraceCompat.m39255b();
            }
        }

        public final void bindViewHolder(@NonNull VH vh, int i) {
            boolean z = vh.mBindingAdapter == null;
            if (z) {
                vh.mPosition = i;
                if (hasStableIds()) {
                    vh.mItemId = getItemId(i);
                }
                vh.setFlags(1, 519);
                TraceCompat.m39257a(RecyclerView.TRACE_BIND_VIEW_TAG);
            }
            vh.mBindingAdapter = this;
            onBindViewHolder(vh, i, vh.getUnmodifiedPayloads());
            if (z) {
                vh.clearPayload();
                ViewGroup.LayoutParams layoutParams = vh.itemView.getLayoutParams();
                if (layoutParams instanceof LayoutParams) {
                    ((LayoutParams) layoutParams).f7457f = true;
                }
                TraceCompat.m39255b();
            }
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
            return this.mObservable.m36720a();
        }

        public void registerAdapterDataObserver(@NonNull AbstractC0934b bVar) {
            this.mObservable.registerObserver(bVar);
        }

        public void unregisterAdapterDataObserver(@NonNull AbstractC0934b bVar) {
            this.mObservable.unregisterObserver(bVar);
        }

        public final void notifyDataSetChanged() {
            this.mObservable.m36717b();
        }

        public final void notifyItemChanged(int i) {
            this.mObservable.m36719a(i, 1);
        }

        public final void notifyItemChanged(int i, @Nullable Object obj) {
            this.mObservable.m36718a(i, 1, obj);
        }

        public final void notifyItemRangeChanged(int i, int i2) {
            this.mObservable.m36719a(i, i2);
        }

        public final void notifyItemRangeChanged(int i, int i2, @Nullable Object obj) {
            this.mObservable.m36718a(i, i2, obj);
        }

        public final void notifyItemInserted(int i) {
            this.mObservable.m36716b(i, 1);
        }

        public final void notifyItemMoved(int i, int i2) {
            this.mObservable.m36713d(i, i2);
        }

        public final void notifyItemRangeInserted(int i, int i2) {
            this.mObservable.m36716b(i, i2);
        }

        public final void notifyItemRemoved(int i) {
            this.mObservable.m36714c(i, 1);
        }

        public final void notifyItemRangeRemoved(int i, int i2) {
            this.mObservable.m36714c(i, i2);
        }

        public void setStateRestorationPolicy(@NonNull StateRestorationPolicy stateRestorationPolicy) {
            this.mStateRestorationPolicy = stateRestorationPolicy;
            this.mObservable.m36715c();
        }

        @NonNull
        public final StateRestorationPolicy getStateRestorationPolicy() {
            return this.mStateRestorationPolicy;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean canRestoreState() {
            switch (this.mStateRestorationPolicy) {
                case PREVENT:
                    return false;
                case PREVENT_WHEN_EMPTY:
                    return getItemCount() > 0;
                default:
                    return true;
            }
        }
    }

    void dispatchChildDetached(View view) {
        AbstractC0959t childViewHolderInt = getChildViewHolderInt(view);
        onChildDetachedFromWindow(view);
        Adapter adapter = this.mAdapter;
        if (!(adapter == null || childViewHolderInt == null)) {
            adapter.onViewDetachedFromWindow(childViewHolderInt);
        }
        List<AbstractC0943g> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).onChildViewDetachedFromWindow(view);
            }
        }
    }

    void dispatchChildAttached(View view) {
        AbstractC0959t childViewHolderInt = getChildViewHolderInt(view);
        onChildAttachedToWindow(view);
        Adapter adapter = this.mAdapter;
        if (!(adapter == null || childViewHolderInt == null)) {
            adapter.onViewAttachedToWindow(childViewHolderInt);
        }
        List<AbstractC0943g> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).onChildViewAttachedToWindow(view);
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0938f {
        ChildHelper mChildHelper;
        private int mHeight;
        private int mHeightMode;
        int mPrefetchMaxCountObserved;
        boolean mPrefetchMaxObservedInInitialPrefetch;
        RecyclerView mRecyclerView;
        @Nullable
        AbstractC0953p mSmoothScroller;
        private int mWidth;
        private int mWidthMode;
        private final ViewBoundsCheck.AbstractC0966b mHorizontalBoundCheckCallback = new ViewBoundsCheck.AbstractC0966b() { // from class: androidx.recyclerview.widget.RecyclerView.f.1
            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0966b
            /* renamed from: a */
            public View mo36486a(int i) {
                return AbstractC0938f.this.getChildAt(i);
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0966b
            /* renamed from: a */
            public int mo36487a() {
                return AbstractC0938f.this.getPaddingLeft();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0966b
            /* renamed from: b */
            public int mo36484b() {
                return AbstractC0938f.this.getWidth() - AbstractC0938f.this.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0966b
            /* renamed from: a */
            public int mo36485a(View view) {
                return AbstractC0938f.this.getDecoratedLeft(view) - ((LayoutParams) view.getLayoutParams()).leftMargin;
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0966b
            /* renamed from: b */
            public int mo36483b(View view) {
                return AbstractC0938f.this.getDecoratedRight(view) + ((LayoutParams) view.getLayoutParams()).rightMargin;
            }
        };
        private final ViewBoundsCheck.AbstractC0966b mVerticalBoundCheckCallback = new ViewBoundsCheck.AbstractC0966b() { // from class: androidx.recyclerview.widget.RecyclerView.f.2
            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0966b
            /* renamed from: a */
            public View mo36486a(int i) {
                return AbstractC0938f.this.getChildAt(i);
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0966b
            /* renamed from: a */
            public int mo36487a() {
                return AbstractC0938f.this.getPaddingTop();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0966b
            /* renamed from: b */
            public int mo36484b() {
                return AbstractC0938f.this.getHeight() - AbstractC0938f.this.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0966b
            /* renamed from: a */
            public int mo36485a(View view) {
                return AbstractC0938f.this.getDecoratedTop(view) - ((LayoutParams) view.getLayoutParams()).topMargin;
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0966b
            /* renamed from: b */
            public int mo36483b(View view) {
                return AbstractC0938f.this.getDecoratedBottom(view) + ((LayoutParams) view.getLayoutParams()).bottomMargin;
            }
        };
        ViewBoundsCheck mHorizontalBoundCheck = new ViewBoundsCheck(this.mHorizontalBoundCheckCallback);
        ViewBoundsCheck mVerticalBoundCheck = new ViewBoundsCheck(this.mVerticalBoundCheckCallback);
        boolean mRequestedSimpleAnimations = false;
        boolean mIsAttachedToWindow = false;
        boolean mAutoMeasure = false;
        private boolean mMeasurementCacheEnabled = true;
        private boolean mItemPrefetchEnabled = true;

        /* renamed from: androidx.recyclerview.widget.RecyclerView$f$a */
        /* loaded from: classes.dex */
        public interface AbstractC0941a {
            /* renamed from: b */
            void mo36168b(int i, int i2);
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$f$b */
        /* loaded from: classes.dex */
        public static class C0942b {

            /* renamed from: a */
            public int f7463a;

            /* renamed from: b */
            public int f7464b;

            /* renamed from: c */
            public boolean f7465c;

            /* renamed from: d */
            public boolean f7466d;
        }

        public boolean canScrollHorizontally() {
            return false;
        }

        public boolean canScrollVertically() {
            return false;
        }

        public boolean checkLayoutParams(LayoutParams layoutParams) {
            return layoutParams != null;
        }

        public void collectAdjacentPrefetchPositions(int i, int i2, C0956q qVar, AbstractC0941a aVar) {
        }

        public void collectInitialPrefetchPositions(int i, AbstractC0941a aVar) {
        }

        public int computeHorizontalScrollExtent(@NonNull C0956q qVar) {
            return 0;
        }

        public int computeHorizontalScrollOffset(@NonNull C0956q qVar) {
            return 0;
        }

        public int computeHorizontalScrollRange(@NonNull C0956q qVar) {
            return 0;
        }

        public int computeVerticalScrollExtent(@NonNull C0956q qVar) {
            return 0;
        }

        public int computeVerticalScrollOffset(@NonNull C0956q qVar) {
            return 0;
        }

        public int computeVerticalScrollRange(@NonNull C0956q qVar) {
            return 0;
        }

        public abstract LayoutParams generateDefaultLayoutParams();

        public int getBaseline() {
            return -1;
        }

        public int getColumnCountForAccessibility(@NonNull C0949l lVar, @NonNull C0956q qVar) {
            return -1;
        }

        public int getRowCountForAccessibility(@NonNull C0949l lVar, @NonNull C0956q qVar) {
            return -1;
        }

        public int getSelectionModeForAccessibility(@NonNull C0949l lVar, @NonNull C0956q qVar) {
            return 0;
        }

        public boolean isLayoutHierarchical(@NonNull C0949l lVar, @NonNull C0956q qVar) {
            return false;
        }

        public void onAdapterChanged(@Nullable Adapter adapter, @Nullable Adapter adapter2) {
        }

        public boolean onAddFocusables(@NonNull RecyclerView recyclerView, @NonNull ArrayList<View> arrayList, int i, int i2) {
            return false;
        }

        @CallSuper
        public void onAttachedToWindow(RecyclerView recyclerView) {
        }

        @Deprecated
        public void onDetachedFromWindow(RecyclerView recyclerView) {
        }

        @Nullable
        public View onFocusSearchFailed(@NonNull View view, int i, @NonNull C0949l lVar, @NonNull C0956q qVar) {
            return null;
        }

        public void onInitializeAccessibilityNodeInfoForItem(@NonNull C0949l lVar, @NonNull C0956q qVar, @NonNull View view, @NonNull AccessibilityNodeInfoCompat dVar) {
        }

        @Nullable
        public View onInterceptFocusSearch(@NonNull View view, int i) {
            return null;
        }

        public void onItemsAdded(@NonNull RecyclerView recyclerView, int i, int i2) {
        }

        public void onItemsChanged(@NonNull RecyclerView recyclerView) {
        }

        public void onItemsMoved(@NonNull RecyclerView recyclerView, int i, int i2, int i3) {
        }

        public void onItemsRemoved(@NonNull RecyclerView recyclerView, int i, int i2) {
        }

        public void onItemsUpdated(@NonNull RecyclerView recyclerView, int i, int i2) {
        }

        public void onLayoutCompleted(C0956q qVar) {
        }

        public void onRestoreInstanceState(Parcelable parcelable) {
        }

        @Nullable
        public Parcelable onSaveInstanceState() {
            return null;
        }

        public void onScrollStateChanged(int i) {
        }

        public boolean performAccessibilityActionForItem(@NonNull C0949l lVar, @NonNull C0956q qVar, @NonNull View view, int i, @Nullable Bundle bundle) {
            return false;
        }

        public int scrollHorizontallyBy(int i, C0949l lVar, C0956q qVar) {
            return 0;
        }

        public void scrollToPosition(int i) {
        }

        public int scrollVerticallyBy(int i, C0949l lVar, C0956q qVar) {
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
            this.mWidthMode = 1073741824;
            this.mHeightMode = 1073741824;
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
            int i3 = Integer.MAX_VALUE;
            int i4 = Integer.MAX_VALUE;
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
                    recyclerView.mRecycler.m36680b();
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

        void dispatchDetachedFromWindow(RecyclerView recyclerView, C0949l lVar) {
            this.mIsAttachedToWindow = false;
            onDetachedFromWindow(recyclerView, lVar);
        }

        public boolean isAttachedToWindow() {
            return this.mIsAttachedToWindow;
        }

        public void postOnAnimation(Runnable runnable) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                ViewCompat.m39051a(recyclerView, runnable);
            }
        }

        public boolean removeCallbacks(Runnable runnable) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        @CallSuper
        public void onDetachedFromWindow(RecyclerView recyclerView, C0949l lVar) {
            onDetachedFromWindow(recyclerView);
        }

        public boolean getClipToPadding() {
            RecyclerView recyclerView = this.mRecyclerView;
            return recyclerView != null && recyclerView.mClipToPadding;
        }

        public void onLayoutChildren(C0949l lVar, C0956q qVar) {
            Log.e(RecyclerView.TAG, "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof LayoutParams) {
                return new LayoutParams((LayoutParams) layoutParams);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            }
            return new LayoutParams(layoutParams);
        }

        public LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
            return new LayoutParams(context, attributeSet);
        }

        public void smoothScrollToPosition(RecyclerView recyclerView, C0956q qVar, int i) {
            Log.e(RecyclerView.TAG, "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public void startSmoothScroll(AbstractC0953p pVar) {
            AbstractC0953p pVar2 = this.mSmoothScroller;
            if (!(pVar2 == null || pVar == pVar2 || !pVar2.isRunning())) {
                this.mSmoothScroller.stop();
            }
            this.mSmoothScroller = pVar;
            this.mSmoothScroller.start(this.mRecyclerView, this);
        }

        public boolean isSmoothScrolling() {
            AbstractC0953p pVar = this.mSmoothScroller;
            return pVar != null && pVar.isRunning();
        }

        public int getLayoutDirection() {
            return ViewCompat.m38953p(this.mRecyclerView);
        }

        public void endAnimation(View view) {
            if (this.mRecyclerView.mItemAnimator != null) {
                this.mRecyclerView.mItemAnimator.mo36244d(RecyclerView.getChildViewHolderInt(view));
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
            AbstractC0959t childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (z || childViewHolderInt.isRemoved()) {
                this.mRecyclerView.mViewInfoStore.m36357e(childViewHolderInt);
            } else {
                this.mRecyclerView.mViewInfoStore.m36356f(childViewHolderInt);
            }
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (childViewHolderInt.wasReturnedFromScrap() || childViewHolderInt.isScrap()) {
                if (childViewHolderInt.isScrap()) {
                    childViewHolderInt.unScrap();
                } else {
                    childViewHolderInt.clearReturnedFromScrapFlag();
                }
                this.mChildHelper.m36296a(view, i, view.getLayoutParams(), false);
            } else if (view.getParent() == this.mRecyclerView) {
                int b = this.mChildHelper.m36291b(view);
                if (i == -1) {
                    i = this.mChildHelper.m36293b();
                }
                if (b == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.mRecyclerView.indexOfChild(view) + this.mRecyclerView.exceptionLabel());
                } else if (b != i) {
                    this.mRecyclerView.mLayout.moveView(b, i);
                }
            } else {
                this.mChildHelper.m36295a(view, i, false);
                layoutParams.f7457f = true;
                AbstractC0953p pVar = this.mSmoothScroller;
                if (pVar != null && pVar.isRunning()) {
                    this.mSmoothScroller.onChildAttachedToWindow(view);
                }
            }
            if (layoutParams.f7458g) {
                childViewHolderInt.itemView.invalidate();
                layoutParams.f7458g = false;
            }
        }

        public void removeView(View view) {
            this.mChildHelper.m36297a(view);
        }

        public void removeViewAt(int i) {
            if (getChildAt(i) != null) {
                this.mChildHelper.m36298a(i);
            }
        }

        public void removeAllViews() {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                this.mChildHelper.m36298a(childCount);
            }
        }

        public int getPosition(@NonNull View view) {
            return ((LayoutParams) view.getLayoutParams()).m36728h();
        }

        public int getItemViewType(@NonNull View view) {
            return RecyclerView.getChildViewHolderInt(view).getItemViewType();
        }

        @Nullable
        public View findContainingItemView(@NonNull View view) {
            View findContainingItemView;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || (findContainingItemView = recyclerView.findContainingItemView(view)) == null || this.mChildHelper.m36288c(findContainingItemView)) {
                return null;
            }
            return findContainingItemView;
        }

        @Nullable
        public View findViewByPosition(int i) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                AbstractC0959t childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt);
                if (childViewHolderInt != null && childViewHolderInt.getLayoutPosition() == i && !childViewHolderInt.shouldIgnore() && (this.mRecyclerView.mState.m36637b() || !childViewHolderInt.isRemoved())) {
                    return childAt;
                }
            }
            return null;
        }

        public void detachView(@NonNull View view) {
            int b = this.mChildHelper.m36291b(view);
            if (b >= 0) {
                detachViewInternal(b, view);
            }
        }

        public void detachViewAt(int i) {
            detachViewInternal(i, getChildAt(i));
        }

        private void detachViewInternal(int i, @NonNull View view) {
            this.mChildHelper.m36285e(i);
        }

        public void attachView(@NonNull View view, int i, LayoutParams layoutParams) {
            AbstractC0959t childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt.isRemoved()) {
                this.mRecyclerView.mViewInfoStore.m36357e(childViewHolderInt);
            } else {
                this.mRecyclerView.mViewInfoStore.m36356f(childViewHolderInt);
            }
            this.mChildHelper.m36296a(view, i, layoutParams, childViewHolderInt.isRemoved());
        }

        public void attachView(@NonNull View view, int i) {
            attachView(view, i, (LayoutParams) view.getLayoutParams());
        }

        public void attachView(@NonNull View view) {
            attachView(view, -1);
        }

        public void removeDetachedView(@NonNull View view) {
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

        public void detachAndScrapView(@NonNull View view, @NonNull C0949l lVar) {
            scrapOrRecycleView(lVar, this.mChildHelper.m36291b(view), view);
        }

        public void detachAndScrapViewAt(int i, @NonNull C0949l lVar) {
            scrapOrRecycleView(lVar, i, getChildAt(i));
        }

        public void removeAndRecycleView(@NonNull View view, @NonNull C0949l lVar) {
            removeView(view);
            lVar.m36689a(view);
        }

        public void removeAndRecycleViewAt(int i, @NonNull C0949l lVar) {
            View childAt = getChildAt(i);
            removeViewAt(i);
            lVar.m36689a(childAt);
        }

        public int getChildCount() {
            ChildHelper gVar = this.mChildHelper;
            if (gVar != null) {
                return gVar.m36293b();
            }
            return 0;
        }

        @Nullable
        public View getChildAt(int i) {
            ChildHelper gVar = this.mChildHelper;
            if (gVar != null) {
                return gVar.m36292b(i);
            }
            return null;
        }

        public int getWidthMode() {
            return this.mWidthMode;
        }

        public int getHeightMode() {
            return this.mHeightMode;
        }

        @AbstractC0059Px
        public int getWidth() {
            return this.mWidth;
        }

        @AbstractC0059Px
        public int getHeight() {
            return this.mHeight;
        }

        @AbstractC0059Px
        public int getPaddingLeft() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        @AbstractC0059Px
        public int getPaddingTop() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        @AbstractC0059Px
        public int getPaddingRight() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        @AbstractC0059Px
        public int getPaddingBottom() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        @AbstractC0059Px
        public int getPaddingStart() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return ViewCompat.m38941w(recyclerView);
            }
            return 0;
        }

        @AbstractC0059Px
        public int getPaddingEnd() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return ViewCompat.m38940x(recyclerView);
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

        @Nullable
        public View getFocusedChild() {
            View focusedChild;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.mChildHelper.m36288c(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public int getItemCount() {
            RecyclerView recyclerView = this.mRecyclerView;
            Adapter adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.getItemCount();
            }
            return 0;
        }

        public void offsetChildrenHorizontal(@AbstractC0059Px int i) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.offsetChildrenHorizontal(i);
            }
        }

        public void offsetChildrenVertical(@AbstractC0059Px int i) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.offsetChildrenVertical(i);
            }
        }

        public void ignoreView(@NonNull View view) {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.mRecyclerView;
            if (parent != recyclerView || recyclerView.indexOfChild(view) == -1) {
                throw new IllegalArgumentException("View should be fully attached to be ignored" + this.mRecyclerView.exceptionLabel());
            }
            AbstractC0959t childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            childViewHolderInt.addFlags(128);
            this.mRecyclerView.mViewInfoStore.m36355g(childViewHolderInt);
        }

        public void stopIgnoringView(@NonNull View view) {
            AbstractC0959t childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            childViewHolderInt.stopIgnoring();
            childViewHolderInt.resetInternal();
            childViewHolderInt.addFlags(4);
        }

        public void detachAndScrapAttachedViews(@NonNull C0949l lVar) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                scrapOrRecycleView(lVar, childCount, getChildAt(childCount));
            }
        }

        private void scrapOrRecycleView(C0949l lVar, int i, View view) {
            AbstractC0959t childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (!childViewHolderInt.shouldIgnore()) {
                if (!childViewHolderInt.isInvalid() || childViewHolderInt.isRemoved() || this.mRecyclerView.mAdapter.hasStableIds()) {
                    detachViewAt(i);
                    lVar.m36671c(view);
                    this.mRecyclerView.mViewInfoStore.m36354h(childViewHolderInt);
                    return;
                }
                removeViewAt(i);
                lVar.m36675b(childViewHolderInt);
            }
        }

        void removeAndRecycleScrapInt(C0949l lVar) {
            int e = lVar.m36666e();
            for (int i = e - 1; i >= 0; i--) {
                View e2 = lVar.m36665e(i);
                AbstractC0959t childViewHolderInt = RecyclerView.getChildViewHolderInt(e2);
                if (!childViewHolderInt.shouldIgnore()) {
                    childViewHolderInt.setIsRecyclable(false);
                    if (childViewHolderInt.isTmpDetached()) {
                        this.mRecyclerView.removeDetachedView(e2, false);
                    }
                    if (this.mRecyclerView.mItemAnimator != null) {
                        this.mRecyclerView.mItemAnimator.mo36244d(childViewHolderInt);
                    }
                    childViewHolderInt.setIsRecyclable(true);
                    lVar.m36676b(e2);
                }
            }
            lVar.m36663f();
            if (e > 0) {
                this.mRecyclerView.invalidate();
            }
        }

        public void measureChild(@NonNull View view, int i, int i2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect itemDecorInsetsForChild = this.mRecyclerView.getItemDecorInsetsForChild(view);
            int i3 = i + itemDecorInsetsForChild.left + itemDecorInsetsForChild.right;
            int i4 = i2 + itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom;
            int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + i3, layoutParams.width, canScrollHorizontally());
            int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + i4, layoutParams.height, canScrollVertically());
            if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, layoutParams)) {
                view.measure(childMeasureSpec, childMeasureSpec2);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean shouldReMeasureChild(View view, int i, int i2, LayoutParams layoutParams) {
            return !this.mMeasurementCacheEnabled || !isMeasurementUpToDate(view.getMeasuredWidth(), i, layoutParams.width) || !isMeasurementUpToDate(view.getMeasuredHeight(), i2, layoutParams.height);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean shouldMeasureChild(View view, int i, int i2, LayoutParams layoutParams) {
            return view.isLayoutRequested() || !this.mMeasurementCacheEnabled || !isMeasurementUpToDate(view.getWidth(), i, layoutParams.width) || !isMeasurementUpToDate(view.getHeight(), i2, layoutParams.height);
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

        public void measureChildWithMargins(@NonNull View view, int i, int i2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect itemDecorInsetsForChild = this.mRecyclerView.getItemDecorInsetsForChild(view);
            int i3 = i + itemDecorInsetsForChild.left + itemDecorInsetsForChild.right;
            int i4 = i2 + itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom;
            int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin + i3, layoutParams.width, canScrollHorizontally());
            int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + layoutParams.topMargin + layoutParams.bottomMargin + i4, layoutParams.height, canScrollVertically());
            if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, layoutParams)) {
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
                    i5 = 1073741824;
                } else {
                    max = 0;
                }
            } else if (i3 >= 0) {
                max = i3;
                i5 = 1073741824;
            } else if (i3 == -1) {
                i5 = 1073741824;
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
                    i2 = 1073741824;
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
                i2 = 1073741824;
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

        public int getDecoratedMeasuredWidth(@NonNull View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).f7456e;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public int getDecoratedMeasuredHeight(@NonNull View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).f7456e;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public void layoutDecorated(@NonNull View view, int i, int i2, int i3, int i4) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).f7456e;
            view.layout(i + rect.left, i2 + rect.top, i3 - rect.right, i4 - rect.bottom);
        }

        public void layoutDecoratedWithMargins(@NonNull View view, int i, int i2, int i3, int i4) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect rect = layoutParams.f7456e;
            view.layout(i + rect.left + layoutParams.leftMargin, i2 + rect.top + layoutParams.topMargin, (i3 - rect.right) - layoutParams.rightMargin, (i4 - rect.bottom) - layoutParams.bottomMargin);
        }

        public void getTransformedBoundingBox(@NonNull View view, boolean z, @NonNull Rect rect) {
            Matrix matrix;
            if (z) {
                Rect rect2 = ((LayoutParams) view.getLayoutParams()).f7456e;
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

        public void getDecoratedBoundsWithMargins(@NonNull View view, @NonNull Rect rect) {
            RecyclerView.getDecoratedBoundsWithMarginsInt(view, rect);
        }

        public int getDecoratedLeft(@NonNull View view) {
            return view.getLeft() - getLeftDecorationWidth(view);
        }

        public int getDecoratedTop(@NonNull View view) {
            return view.getTop() - getTopDecorationHeight(view);
        }

        public int getDecoratedRight(@NonNull View view) {
            return view.getRight() + getRightDecorationWidth(view);
        }

        public int getDecoratedBottom(@NonNull View view) {
            return view.getBottom() + getBottomDecorationHeight(view);
        }

        public void calculateItemDecorationsForChild(@NonNull View view, @NonNull Rect rect) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.getItemDecorInsetsForChild(view));
            }
        }

        public int getTopDecorationHeight(@NonNull View view) {
            return ((LayoutParams) view.getLayoutParams()).f7456e.top;
        }

        public int getBottomDecorationHeight(@NonNull View view) {
            return ((LayoutParams) view.getLayoutParams()).f7456e.bottom;
        }

        public int getLeftDecorationWidth(@NonNull View view) {
            return ((LayoutParams) view.getLayoutParams()).f7456e.left;
        }

        public int getRightDecorationWidth(@NonNull View view) {
            return ((LayoutParams) view.getLayoutParams()).f7456e.right;
        }

        private int[] getChildRectangleOnScreenScrollAmount(View view, Rect rect) {
            int[] iArr = new int[2];
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top2 = (view.getTop() + rect.top) - view.getScrollY();
            int width2 = rect.width() + left;
            int height2 = rect.height() + top2;
            int i = left - paddingLeft;
            int min = Math.min(0, i);
            int i2 = top2 - paddingTop;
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

        public boolean requestChildRectangleOnScreen(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z) {
            return requestChildRectangleOnScreen(recyclerView, view, rect, z, false);
        }

        public boolean requestChildRectangleOnScreen(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z, boolean z2) {
            int[] childRectangleOnScreenScrollAmount = getChildRectangleOnScreenScrollAmount(view, rect);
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

        public boolean isViewPartiallyVisible(@NonNull View view, boolean z, boolean z2) {
            boolean z3 = this.mHorizontalBoundCheck.m36493a(view, 24579) && this.mVerticalBoundCheck.m36493a(view, 24579);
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
        public boolean onRequestChildFocus(@NonNull RecyclerView recyclerView, @NonNull View view, @Nullable View view2) {
            return isSmoothScrolling() || recyclerView.isComputingLayout();
        }

        public boolean onRequestChildFocus(@NonNull RecyclerView recyclerView, @NonNull C0956q qVar, @NonNull View view, @Nullable View view2) {
            return onRequestChildFocus(recyclerView, view, view2);
        }

        public void onItemsUpdated(@NonNull RecyclerView recyclerView, int i, int i2, @Nullable Object obj) {
            onItemsUpdated(recyclerView, i, i2);
        }

        public void onMeasure(@NonNull C0949l lVar, @NonNull C0956q qVar, int i, int i2) {
            this.mRecyclerView.defaultOnMeasure(i, i2);
        }

        public void setMeasuredDimension(int i, int i2) {
            this.mRecyclerView.setMeasuredDimension(i, i2);
        }

        @AbstractC0059Px
        public int getMinimumWidth() {
            return ViewCompat.m39114D(this.mRecyclerView);
        }

        @AbstractC0059Px
        public int getMinimumHeight() {
            return ViewCompat.m39113E(this.mRecyclerView);
        }

        void stopSmoothScroller() {
            AbstractC0953p pVar = this.mSmoothScroller;
            if (pVar != null) {
                pVar.stop();
            }
        }

        void onSmoothScrollerStopped(AbstractC0953p pVar) {
            if (this.mSmoothScroller == pVar) {
                this.mSmoothScroller = null;
            }
        }

        public void removeAndRecycleAllViews(@NonNull C0949l lVar) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                if (!RecyclerView.getChildViewHolderInt(getChildAt(childCount)).shouldIgnore()) {
                    removeAndRecycleViewAt(childCount, lVar);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfoCompat dVar) {
            onInitializeAccessibilityNodeInfo(this.mRecyclerView.mRecycler, this.mRecyclerView.mState, dVar);
        }

        public void onInitializeAccessibilityNodeInfo(@NonNull C0949l lVar, @NonNull C0956q qVar, @NonNull AccessibilityNodeInfoCompat dVar) {
            if (this.mRecyclerView.canScrollVertically(-1) || this.mRecyclerView.canScrollHorizontally(-1)) {
                dVar.m38808d(8192);
                dVar.m38759l(true);
            }
            if (this.mRecyclerView.canScrollVertically(1) || this.mRecyclerView.canScrollHorizontally(1)) {
                dVar.m38808d(4096);
                dVar.m38759l(true);
            }
            dVar.m38821b(AccessibilityNodeInfoCompat.C0598b.m38727a(getRowCountForAccessibility(lVar, qVar), getColumnCountForAccessibility(lVar, qVar), isLayoutHierarchical(lVar, qVar), getSelectionModeForAccessibility(lVar, qVar)));
        }

        public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
            onInitializeAccessibilityEvent(this.mRecyclerView.mRecycler, this.mRecyclerView.mState, accessibilityEvent);
        }

        public void onInitializeAccessibilityEvent(@NonNull C0949l lVar, @NonNull C0956q qVar, @NonNull AccessibilityEvent accessibilityEvent) {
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
        public void onInitializeAccessibilityNodeInfoForItem(View view, AccessibilityNodeInfoCompat dVar) {
            AbstractC0959t childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && !this.mChildHelper.m36288c(childViewHolderInt.itemView)) {
                onInitializeAccessibilityNodeInfoForItem(this.mRecyclerView.mRecycler, this.mRecyclerView.mState, view, dVar);
            }
        }

        public void requestSimpleAnimationsInNextLayout() {
            this.mRequestedSimpleAnimations = true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean performAccessibilityAction(int i, @Nullable Bundle bundle) {
            return performAccessibilityAction(this.mRecyclerView.mRecycler, this.mRecyclerView.mState, i, bundle);
        }

        public boolean performAccessibilityAction(@NonNull C0949l lVar, @NonNull C0956q qVar, int i, @Nullable Bundle bundle) {
            int i2;
            int i3;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null) {
                return false;
            }
            if (i == 4096) {
                int height = recyclerView.canScrollVertically(1) ? (getHeight() - getPaddingTop()) - getPaddingBottom() : 0;
                if (this.mRecyclerView.canScrollHorizontally(1)) {
                    i3 = (getWidth() - getPaddingLeft()) - getPaddingRight();
                    i2 = height;
                } else {
                    i2 = height;
                    i3 = 0;
                }
            } else if (i != 8192) {
                i3 = 0;
                i2 = 0;
            } else {
                int i4 = recyclerView.canScrollVertically(-1) ? -((getHeight() - getPaddingTop()) - getPaddingBottom()) : 0;
                if (this.mRecyclerView.canScrollHorizontally(-1)) {
                    i3 = -((getWidth() - getPaddingLeft()) - getPaddingRight());
                    i2 = i4;
                } else {
                    i2 = i4;
                    i3 = 0;
                }
            }
            if (i2 == 0 && i3 == 0) {
                return false;
            }
            this.mRecyclerView.smoothScrollBy(i3, i2, null, Integer.MIN_VALUE, true);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean performAccessibilityActionForItem(@NonNull View view, int i, @Nullable Bundle bundle) {
            return performAccessibilityActionForItem(this.mRecyclerView.mRecycler, this.mRecyclerView.mState, view, i, bundle);
        }

        public static C0942b getProperties(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
            C0942b bVar = new C0942b();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0911R.styleable.RecyclerView, i, i2);
            bVar.f7463a = obtainStyledAttributes.getInt(C0911R.styleable.RecyclerView_android_orientation, 1);
            bVar.f7464b = obtainStyledAttributes.getInt(C0911R.styleable.RecyclerView_spanCount, 1);
            bVar.f7465c = obtainStyledAttributes.getBoolean(C0911R.styleable.RecyclerView_reverseLayout, false);
            bVar.f7466d = obtainStyledAttributes.getBoolean(C0911R.styleable.RecyclerView_stackFromEnd, false);
            obtainStyledAttributes.recycle();
            return bVar;
        }

        void setExactMeasureSpecsFrom(RecyclerView recyclerView) {
            setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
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

    /* renamed from: androidx.recyclerview.widget.RecyclerView$e */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0937e {
        @Deprecated
        public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView) {
        }

        @Deprecated
        public void onDrawOver(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView) {
        }

        public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull C0956q qVar) {
            onDraw(canvas, recyclerView);
        }

        public void onDrawOver(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull C0956q qVar) {
            onDrawOver(canvas, recyclerView);
        }

        @Deprecated
        public void getItemOffsets(@NonNull Rect rect, int i, @NonNull RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull C0956q qVar) {
            getItemOffsets(rect, ((LayoutParams) view.getLayoutParams()).m36728h(), recyclerView);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$t */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0959t {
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
        static final int FLAG_TMP_DETACHED = 256;
        static final int FLAG_UPDATE = 2;
        private static final List<Object> FULLUPDATE_PAYLOADS = Collections.emptyList();
        static final int PENDING_ACCESSIBILITY_STATE_NOT_SET = -1;
        @NonNull
        public final View itemView;
        Adapter<? extends AbstractC0959t> mBindingAdapter;
        int mFlags;
        WeakReference<RecyclerView> mNestedRecyclerView;
        RecyclerView mOwnerRecyclerView;
        int mPosition = -1;
        int mOldPosition = -1;
        long mItemId = -1;
        int mItemViewType = -1;
        int mPreLayoutPosition = -1;
        AbstractC0959t mShadowedHolder = null;
        AbstractC0959t mShadowingHolder = null;
        List<Object> mPayloads = null;
        List<Object> mUnmodifiedPayloads = null;
        private int mIsRecyclableCount = 0;
        C0949l mScrapContainer = null;
        boolean mInChangeScrap = false;
        private int mWasImportantForAccessibilityBeforeHidden = 0;
        @VisibleForTesting
        int mPendingAccessibilityState = -1;

        public AbstractC0959t(@NonNull View view) {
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
                ((LayoutParams) this.itemView.getLayoutParams()).f7457f = true;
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

        @Deprecated
        public final int getAdapterPosition() {
            return getBindingAdapterPosition();
        }

        public final int getBindingAdapterPosition() {
            RecyclerView recyclerView;
            Adapter adapter;
            int adapterPositionInRecyclerView;
            if (this.mBindingAdapter == null || (recyclerView = this.mOwnerRecyclerView) == null || (adapter = recyclerView.getAdapter()) == null || (adapterPositionInRecyclerView = this.mOwnerRecyclerView.getAdapterPositionInRecyclerView(this)) == -1) {
                return -1;
            }
            return adapter.findRelativeAdapterPositionIn(this.mBindingAdapter, this, adapterPositionInRecyclerView);
        }

        public final int getAbsoluteAdapterPosition() {
            RecyclerView recyclerView = this.mOwnerRecyclerView;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.getAdapterPositionInRecyclerView(this);
        }

        @Nullable
        public final Adapter<? extends AbstractC0959t> getBindingAdapter() {
            return this.mBindingAdapter;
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
            this.mScrapContainer.m36670c(this);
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

        void setScrapContainer(C0949l lVar, boolean z) {
            this.mScrapContainer = lVar;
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

        boolean isAttachedToTransitionOverlay() {
            return (this.itemView.getParent() == null || this.itemView.getParent() == this.mOwnerRecyclerView) ? false : true;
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
                this.mWasImportantForAccessibilityBeforeHidden = ViewCompat.m38975i(this.itemView);
            }
            recyclerView.setChildImportantForAccessibilityInternal(this, 4);
        }

        void onLeftHiddenState(RecyclerView recyclerView) {
            recyclerView.setChildImportantForAccessibilityInternal(this, this.mWasImportantForAccessibilityBeforeHidden);
            this.mWasImportantForAccessibilityBeforeHidden = 0;
        }

        public String toString() {
            String simpleName = getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName();
            StringBuilder sb = new StringBuilder(simpleName + "{" + Integer.toHexString(hashCode()) + " position=" + this.mPosition + " id=" + this.mItemId + ", oldPos=" + this.mOldPosition + ", pLpos:" + this.mPreLayoutPosition);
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
            sb.append(C1705g.f11538d);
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
            return (this.mFlags & 16) == 0 && !ViewCompat.m38983g(this.itemView);
        }

        boolean shouldBeKeptAsChild() {
            return (this.mFlags & 16) != 0;
        }

        boolean doesTransientStatePreventRecycling() {
            return (this.mFlags & 16) == 0 && ViewCompat.m38983g(this.itemView);
        }

        boolean isUpdated() {
            return (this.mFlags & 2) != 0;
        }
    }

    @VisibleForTesting
    boolean setChildImportantForAccessibilityInternal(AbstractC0959t tVar, int i) {
        if (isComputingLayout()) {
            tVar.mPendingAccessibilityState = i;
            this.mPendingAccessibilityImportanceChange.add(tVar);
            return false;
        }
        ViewCompat.m38990e(tVar.itemView, i);
        return true;
    }

    void dispatchPendingImportantForAccessibilityChanges() {
        int i;
        for (int size = this.mPendingAccessibilityImportanceChange.size() - 1; size >= 0; size--) {
            AbstractC0959t tVar = this.mPendingAccessibilityImportanceChange.get(size);
            if (tVar.itemView.getParent() == this && !tVar.shouldIgnore() && (i = tVar.mPendingAccessibilityState) != -1) {
                ViewCompat.m38990e(tVar.itemView, i);
                tVar.mPendingAccessibilityState = -1;
            }
        }
        this.mPendingAccessibilityImportanceChange.clear();
    }

    int getAdapterPositionInRecyclerView(AbstractC0959t tVar) {
        if (tVar.hasAnyOfTheFlags(524) || !tVar.isBound()) {
            return -1;
        }
        return this.mAdapterHelper.m36469c(tVar.mPosition);
    }

    @VisibleForTesting
    void initFastScroller(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + exceptionLabel());
        }
        Resources resources = getContext().getResources();
        new FastScroller(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(C0911R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(C0911R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(C0911R.dimen.fastscroll_margin));
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        getScrollingChildHelper().m38332a(z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().m38344a();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean startNestedScroll(int i) {
        return getScrollingChildHelper().m38330b(i);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean startNestedScroll(int i, int i2) {
        return getScrollingChildHelper().m38340a(i, i2);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        getScrollingChildHelper().m38328c();
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public void stopNestedScroll(int i) {
        getScrollingChildHelper().m38327c(i);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m38331b();
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean hasNestedScrollingParent(int i) {
        return getScrollingChildHelper().m38341a(i);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().m38339a(i, i2, i3, i4, iArr);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return getScrollingChildHelper().m38338a(i, i2, i3, i4, iArr, i5);
    }

    @Override // androidx.core.view.NestedScrollingChild3
    public final void dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5, @NonNull int[] iArr2) {
        getScrollingChildHelper().m38337a(i, i2, i3, i4, iArr, i5, iArr2);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m38336a(i, i2, iArr, iArr2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return getScrollingChildHelper().m38335a(i, i2, iArr, iArr2, i3);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().m38342a(f, f2, z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().m38343a(f, f2);
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: d */
        AbstractC0959t f7455d;

        /* renamed from: e */
        final Rect f7456e = new Rect();

        /* renamed from: f */
        boolean f7457f = true;

        /* renamed from: g */
        boolean f7458g = false;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.LayoutParams) layoutParams);
        }

        /* renamed from: c */
        public boolean m36733c() {
            return this.f7455d.needsUpdate();
        }

        /* renamed from: d */
        public boolean m36732d() {
            return this.f7455d.isInvalid();
        }

        /* renamed from: e */
        public boolean m36731e() {
            return this.f7455d.isRemoved();
        }

        /* renamed from: f */
        public boolean m36730f() {
            return this.f7455d.isUpdated();
        }

        @Deprecated
        /* renamed from: g */
        public int m36729g() {
            return this.f7455d.getPosition();
        }

        /* renamed from: h */
        public int m36728h() {
            return this.f7455d.getLayoutPosition();
        }

        @Deprecated
        /* renamed from: i */
        public int m36727i() {
            return this.f7455d.getBindingAdapterPosition();
        }

        /* renamed from: j */
        public int m36726j() {
            return this.f7455d.getAbsoluteAdapterPosition();
        }

        /* renamed from: k */
        public int m36725k() {
            return this.f7455d.getBindingAdapterPosition();
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0934b {
        public void onChanged() {
        }

        public void onItemRangeChanged(int i, int i2) {
        }

        public void onItemRangeInserted(int i, int i2) {
        }

        public void onItemRangeMoved(int i, int i2, int i3) {
        }

        public void onItemRangeRemoved(int i, int i2) {
        }

        public void onStateRestorationPolicyChanged() {
        }

        public void onItemRangeChanged(int i, int i2, @Nullable Object obj) {
            onItemRangeChanged(i, i2);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$p */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0953p {
        private AbstractC0938f mLayoutManager;
        private boolean mPendingInitialRun;
        private RecyclerView mRecyclerView;
        private boolean mRunning;
        private boolean mStarted;
        private View mTargetView;
        private int mTargetPosition = -1;
        private final C0954a mRecyclingAction = new C0954a(0, 0);

        /* renamed from: androidx.recyclerview.widget.RecyclerView$p$b */
        /* loaded from: classes.dex */
        public interface AbstractC0955b {
            @Nullable
            PointF computeScrollVectorForPosition(int i);
        }

        protected abstract void onSeekTargetStep(@AbstractC0059Px int i, @AbstractC0059Px int i2, @NonNull C0956q qVar, @NonNull C0954a aVar);

        protected abstract void onStart();

        protected abstract void onStop();

        protected abstract void onTargetFound(@NonNull View view, @NonNull C0956q qVar, @NonNull C0954a aVar);

        void start(RecyclerView recyclerView, AbstractC0938f fVar) {
            recyclerView.mViewFlinger.m36620b();
            if (this.mStarted) {
                Log.w(RecyclerView.TAG, "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.mRecyclerView = recyclerView;
            this.mLayoutManager = fVar;
            if (this.mTargetPosition != -1) {
                this.mRecyclerView.mState.f7496d = this.mTargetPosition;
                this.mRunning = true;
                this.mPendingInitialRun = true;
                this.mTargetView = findViewByPosition(getTargetPosition());
                onStart();
                this.mRecyclerView.mViewFlinger.m36625a();
                this.mStarted = true;
                return;
            }
            throw new IllegalArgumentException("Invalid target position");
        }

        public void setTargetPosition(int i) {
            this.mTargetPosition = i;
        }

        @Nullable
        public PointF computeScrollVectorForPosition(int i) {
            AbstractC0938f layoutManager = getLayoutManager();
            if (layoutManager instanceof AbstractC0955b) {
                return ((AbstractC0955b) layoutManager).computeScrollVectorForPosition(i);
            }
            Log.w(RecyclerView.TAG, "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + AbstractC0955b.class.getCanonicalName());
            return null;
        }

        @Nullable
        public AbstractC0938f getLayoutManager() {
            return this.mLayoutManager;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public final void stop() {
            if (this.mRunning) {
                this.mRunning = false;
                onStop();
                this.mRecyclerView.mState.f7496d = -1;
                this.mTargetView = null;
                this.mTargetPosition = -1;
                this.mPendingInitialRun = false;
                this.mLayoutManager.onSmoothScrollerStopped(this);
                this.mLayoutManager = null;
                this.mRecyclerView = null;
            }
        }

        public boolean isPendingInitialRun() {
            return this.mPendingInitialRun;
        }

        public boolean isRunning() {
            return this.mRunning;
        }

        public int getTargetPosition() {
            return this.mTargetPosition;
        }

        void onAnimation(int i, int i2) {
            PointF computeScrollVectorForPosition;
            RecyclerView recyclerView = this.mRecyclerView;
            if (this.mTargetPosition == -1 || recyclerView == null) {
                stop();
            }
            if (!(!this.mPendingInitialRun || this.mTargetView != null || this.mLayoutManager == null || (computeScrollVectorForPosition = computeScrollVectorForPosition(this.mTargetPosition)) == null || (computeScrollVectorForPosition.x == 0.0f && computeScrollVectorForPosition.y == 0.0f))) {
                recyclerView.scrollStep((int) Math.signum(computeScrollVectorForPosition.x), (int) Math.signum(computeScrollVectorForPosition.y), null);
            }
            this.mPendingInitialRun = false;
            View view = this.mTargetView;
            if (view != null) {
                if (getChildPosition(view) == this.mTargetPosition) {
                    onTargetFound(this.mTargetView, recyclerView.mState, this.mRecyclingAction);
                    this.mRecyclingAction.m36650a(recyclerView);
                    stop();
                } else {
                    Log.e(RecyclerView.TAG, "Passed over target position while smooth scrolling.");
                    this.mTargetView = null;
                }
            }
            if (this.mRunning) {
                onSeekTargetStep(i, i2, recyclerView.mState, this.mRecyclingAction);
                boolean a = this.mRecyclingAction.m36654a();
                this.mRecyclingAction.m36650a(recyclerView);
                if (a && this.mRunning) {
                    this.mPendingInitialRun = true;
                    recyclerView.mViewFlinger.m36625a();
                }
            }
        }

        public int getChildPosition(View view) {
            return this.mRecyclerView.getChildLayoutPosition(view);
        }

        public int getChildCount() {
            return this.mRecyclerView.mLayout.getChildCount();
        }

        public View findViewByPosition(int i) {
            return this.mRecyclerView.mLayout.findViewByPosition(i);
        }

        @Deprecated
        public void instantScrollToPosition(int i) {
            this.mRecyclerView.scrollToPosition(i);
        }

        protected void onChildAttachedToWindow(View view) {
            if (getChildPosition(view) == getTargetPosition()) {
                this.mTargetView = view;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void normalize(@NonNull PointF pointF) {
            float sqrt = (float) Math.sqrt((pointF.x * pointF.x) + (pointF.y * pointF.y));
            pointF.x /= sqrt;
            pointF.y /= sqrt;
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$p$a */
        /* loaded from: classes.dex */
        public static class C0954a {

            /* renamed from: a */
            public static final int f7485a = Integer.MIN_VALUE;

            /* renamed from: b */
            private int f7486b;

            /* renamed from: c */
            private int f7487c;

            /* renamed from: d */
            private int f7488d;

            /* renamed from: e */
            private int f7489e;

            /* renamed from: f */
            private Interpolator f7490f;

            /* renamed from: g */
            private boolean f7491g;

            /* renamed from: h */
            private int f7492h;

            public C0954a(@AbstractC0059Px int i, @AbstractC0059Px int i2) {
                this(i, i2, Integer.MIN_VALUE, null);
            }

            public C0954a(@AbstractC0059Px int i, @AbstractC0059Px int i2, int i3) {
                this(i, i2, i3, null);
            }

            public C0954a(@AbstractC0059Px int i, @AbstractC0059Px int i2, int i3, @Nullable Interpolator interpolator) {
                this.f7489e = -1;
                this.f7491g = false;
                this.f7492h = 0;
                this.f7486b = i;
                this.f7487c = i2;
                this.f7488d = i3;
                this.f7490f = interpolator;
            }

            /* renamed from: a */
            public void m36653a(int i) {
                this.f7489e = i;
            }

            /* renamed from: a */
            boolean m36654a() {
                return this.f7489e >= 0;
            }

            /* renamed from: a */
            void m36650a(RecyclerView recyclerView) {
                int i = this.f7489e;
                if (i >= 0) {
                    this.f7489e = -1;
                    recyclerView.jumpToPositionForSmoothScroller(i);
                    this.f7491g = false;
                } else if (this.f7491g) {
                    m36642f();
                    recyclerView.mViewFlinger.m36621a(this.f7486b, this.f7487c, this.f7488d, this.f7490f);
                    this.f7492h++;
                    if (this.f7492h > 10) {
                        Log.e(RecyclerView.TAG, "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f7491g = false;
                } else {
                    this.f7492h = 0;
                }
            }

            /* renamed from: f */
            private void m36642f() {
                if (this.f7490f != null && this.f7488d < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                } else if (this.f7488d < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            @AbstractC0059Px
            /* renamed from: b */
            public int m36649b() {
                return this.f7486b;
            }

            /* renamed from: b */
            public void m36648b(@AbstractC0059Px int i) {
                this.f7491g = true;
                this.f7486b = i;
            }

            @AbstractC0059Px
            /* renamed from: c */
            public int m36647c() {
                return this.f7487c;
            }

            /* renamed from: c */
            public void m36646c(@AbstractC0059Px int i) {
                this.f7491g = true;
                this.f7487c = i;
            }

            /* renamed from: d */
            public int m36645d() {
                return this.f7488d;
            }

            /* renamed from: d */
            public void m36644d(int i) {
                this.f7491g = true;
                this.f7488d = i;
            }

            @Nullable
            /* renamed from: e */
            public Interpolator m36643e() {
                return this.f7490f;
            }

            /* renamed from: a */
            public void m36651a(@Nullable Interpolator interpolator) {
                this.f7491g = true;
                this.f7490f = interpolator;
            }

            /* renamed from: a */
            public void m36652a(@AbstractC0059Px int i, @AbstractC0059Px int i2, int i3, @Nullable Interpolator interpolator) {
                this.f7486b = i;
                this.f7487c = i2;
                this.f7488d = i3;
                this.f7490f = interpolator;
                this.f7491g = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.RecyclerView$a */
    /* loaded from: classes.dex */
    public static class C0933a extends Observable<AbstractC0934b> {
        C0933a() {
        }

        /* renamed from: a */
        public boolean m36720a() {
            return !this.mObservers.isEmpty();
        }

        /* renamed from: b */
        public void m36717b() {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0934b) this.mObservers.get(size)).onChanged();
            }
        }

        /* renamed from: c */
        public void m36715c() {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0934b) this.mObservers.get(size)).onStateRestorationPolicyChanged();
            }
        }

        /* renamed from: a */
        public void m36719a(int i, int i2) {
            m36718a(i, i2, null);
        }

        /* renamed from: a */
        public void m36718a(int i, int i2, @Nullable Object obj) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0934b) this.mObservers.get(size)).onItemRangeChanged(i, i2, obj);
            }
        }

        /* renamed from: b */
        public void m36716b(int i, int i2) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0934b) this.mObservers.get(size)).onItemRangeInserted(i, i2);
            }
        }

        /* renamed from: c */
        public void m36714c(int i, int i2) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0934b) this.mObservers.get(size)).onItemRangeRemoved(i, i2);
            }
        }

        /* renamed from: d */
        public void m36713d(int i, int i2) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0934b) this.mObservers.get(size)).onItemRangeMoved(i, i2, 1);
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.recyclerview.widget.RecyclerView.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        Parcelable f7459a;

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f7459a = parcel.readParcelable(classLoader == null ? AbstractC0938f.class.getClassLoader() : classLoader);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.f7459a, 0);
        }

        /* renamed from: a */
        void m36724a(SavedState savedState) {
            this.f7459a = savedState.f7459a;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$q */
    /* loaded from: classes.dex */
    public static class C0956q {

        /* renamed from: a */
        static final int f7493a = 1;

        /* renamed from: b */
        static final int f7494b = 2;

        /* renamed from: c */
        static final int f7495c = 4;

        /* renamed from: d */
        int f7496d = -1;

        /* renamed from: e */
        int f7497e = 0;

        /* renamed from: f */
        int f7498f = 0;

        /* renamed from: g */
        int f7499g = 1;

        /* renamed from: h */
        int f7500h = 0;

        /* renamed from: i */
        boolean f7501i = false;

        /* renamed from: j */
        boolean f7502j = false;

        /* renamed from: k */
        boolean f7503k = false;

        /* renamed from: l */
        boolean f7504l = false;

        /* renamed from: m */
        boolean f7505m = false;

        /* renamed from: n */
        boolean f7506n = false;

        /* renamed from: o */
        int f7507o;

        /* renamed from: p */
        long f7508p;

        /* renamed from: q */
        int f7509q;

        /* renamed from: r */
        int f7510r;

        /* renamed from: s */
        int f7511s;

        /* renamed from: t */
        private SparseArray<Object> f7512t;

        /* renamed from: a */
        void m36640a(int i) {
            if ((this.f7499g & i) == 0) {
                throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.f7499g));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m36638a(Adapter adapter) {
            this.f7499g = 1;
            this.f7500h = adapter.getItemCount();
            this.f7502j = false;
            this.f7503k = false;
            this.f7504l = false;
        }

        /* renamed from: a */
        public boolean m36641a() {
            return this.f7504l;
        }

        /* renamed from: b */
        public boolean m36637b() {
            return this.f7502j;
        }

        /* renamed from: c */
        public boolean m36635c() {
            return this.f7506n;
        }

        /* renamed from: d */
        public boolean m36633d() {
            return this.f7505m;
        }

        /* renamed from: b */
        public void m36636b(int i) {
            SparseArray<Object> sparseArray = this.f7512t;
            if (sparseArray != null) {
                sparseArray.remove(i);
            }
        }

        /* renamed from: c */
        public <T> T m36634c(int i) {
            SparseArray<Object> sparseArray = this.f7512t;
            if (sparseArray == null) {
                return null;
            }
            return (T) sparseArray.get(i);
        }

        /* renamed from: a */
        public void m36639a(int i, Object obj) {
            if (this.f7512t == null) {
                this.f7512t = new SparseArray<>();
            }
            this.f7512t.put(i, obj);
        }

        /* renamed from: e */
        public int m36632e() {
            return this.f7496d;
        }

        /* renamed from: f */
        public boolean m36631f() {
            return this.f7496d != -1;
        }

        /* renamed from: g */
        public boolean m36630g() {
            return this.f7501i;
        }

        /* renamed from: h */
        public int m36629h() {
            if (this.f7502j) {
                return this.f7497e - this.f7498f;
            }
            return this.f7500h;
        }

        /* renamed from: i */
        public int m36628i() {
            return this.f7510r;
        }

        /* renamed from: j */
        public int m36627j() {
            return this.f7511s;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f7496d + ", mData=" + this.f7512t + ", mItemCount=" + this.f7500h + ", mIsMeasuring=" + this.f7504l + ", mPreviousLayoutItemCount=" + this.f7497e + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f7498f + ", mStructureChanged=" + this.f7501i + ", mInPreLayout=" + this.f7502j + ", mRunSimpleAnimations=" + this.f7505m + ", mRunPredictiveAnimations=" + this.f7506n + '}';
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$d */
    /* loaded from: classes.dex */
    private class C0936d implements ItemAnimator.AbstractC0930b {
        C0936d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator.AbstractC0930b
        /* renamed from: a */
        public void mo36712a(AbstractC0959t tVar) {
            tVar.setIsRecyclable(true);
            if (tVar.mShadowedHolder != null && tVar.mShadowingHolder == null) {
                tVar.mShadowedHolder = null;
            }
            tVar.mShadowingHolder = null;
            if (!tVar.shouldBeKeptAsChild() && !RecyclerView.this.removeAnimatingView(tVar.itemView) && tVar.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(tVar.itemView, false);
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class ItemAnimator {

        /* renamed from: h */
        public static final int f7439h = 2;

        /* renamed from: i */
        public static final int f7440i = 8;

        /* renamed from: j */
        public static final int f7441j = 4;

        /* renamed from: k */
        public static final int f7442k = 2048;

        /* renamed from: l */
        public static final int f7443l = 4096;

        /* renamed from: a */
        private AbstractC0930b f7444a = null;

        /* renamed from: b */
        private ArrayList<AbstractC0929a> f7445b = new ArrayList<>();

        /* renamed from: c */
        private long f7446c = 120;

        /* renamed from: d */
        private long f7447d = 120;

        /* renamed from: e */
        private long f7448e = 250;

        /* renamed from: f */
        private long f7449f = 250;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface AdapterChanges {
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$ItemAnimator$a */
        /* loaded from: classes.dex */
        public interface AbstractC0929a {
            /* renamed from: a */
            void mo32081a();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.recyclerview.widget.RecyclerView$ItemAnimator$b */
        /* loaded from: classes.dex */
        public interface AbstractC0930b {
            /* renamed from: a */
            void mo36712a(@NonNull AbstractC0959t tVar);
        }

        /* renamed from: a */
        public abstract void mo36260a();

        /* renamed from: a */
        public abstract boolean mo36441a(@NonNull AbstractC0959t tVar, @NonNull C0931c cVar, @Nullable C0931c cVar2);

        /* renamed from: a */
        public abstract boolean mo36440a(@NonNull AbstractC0959t tVar, @NonNull AbstractC0959t tVar2, @NonNull C0931c cVar, @NonNull C0931c cVar2);

        /* renamed from: b */
        public abstract boolean mo36251b();

        /* renamed from: b */
        public abstract boolean mo36437b(@NonNull AbstractC0959t tVar, @Nullable C0931c cVar, @NonNull C0931c cVar2);

        /* renamed from: c */
        public abstract boolean mo36435c(@NonNull AbstractC0959t tVar, @NonNull C0931c cVar, @NonNull C0931c cVar2);

        /* renamed from: d */
        public abstract void mo36245d();

        /* renamed from: d */
        public abstract void mo36244d(@NonNull AbstractC0959t tVar);

        /* renamed from: g */
        public void m36741g(@NonNull AbstractC0959t tVar) {
        }

        /* renamed from: i */
        public void m36737i(@NonNull AbstractC0959t tVar) {
        }

        /* renamed from: j */
        public boolean mo36432j(@NonNull AbstractC0959t tVar) {
            return true;
        }

        /* renamed from: e */
        public long m36746e() {
            return this.f7448e;
        }

        /* renamed from: a */
        public void m36754a(long j) {
            this.f7448e = j;
        }

        /* renamed from: f */
        public long m36744f() {
            return this.f7446c;
        }

        /* renamed from: b */
        public void m36749b(long j) {
            this.f7446c = j;
        }

        /* renamed from: g */
        public long m36742g() {
            return this.f7447d;
        }

        /* renamed from: c */
        public void m36748c(long j) {
            this.f7447d = j;
        }

        /* renamed from: h */
        public long m36740h() {
            return this.f7449f;
        }

        /* renamed from: d */
        public void m36747d(long j) {
            this.f7449f = j;
        }

        /* renamed from: a */
        void m36752a(AbstractC0930b bVar) {
            this.f7444a = bVar;
        }

        @NonNull
        /* renamed from: a */
        public C0931c m36750a(@NonNull C0956q qVar, @NonNull AbstractC0959t tVar, int i, @NonNull List<Object> list) {
            return m36736j().m36735a(tVar);
        }

        @NonNull
        /* renamed from: a */
        public C0931c m36751a(@NonNull C0956q qVar, @NonNull AbstractC0959t tVar) {
            return m36736j().m36735a(tVar);
        }

        /* renamed from: e */
        static int m36745e(AbstractC0959t tVar) {
            int i = tVar.mFlags & 14;
            if (tVar.isInvalid()) {
                return 4;
            }
            if ((i & 4) != 0) {
                return i;
            }
            int oldPosition = tVar.getOldPosition();
            int absoluteAdapterPosition = tVar.getAbsoluteAdapterPosition();
            return (oldPosition == -1 || absoluteAdapterPosition == -1 || oldPosition == absoluteAdapterPosition) ? i : i | 2048;
        }

        /* renamed from: f */
        public final void m36743f(@NonNull AbstractC0959t tVar) {
            m36741g(tVar);
            AbstractC0930b bVar = this.f7444a;
            if (bVar != null) {
                bVar.mo36712a(tVar);
            }
        }

        /* renamed from: h */
        public final void m36739h(@NonNull AbstractC0959t tVar) {
            m36737i(tVar);
        }

        /* renamed from: a */
        public final boolean m36753a(@Nullable AbstractC0929a aVar) {
            boolean b = mo36251b();
            if (aVar != null) {
                if (!b) {
                    aVar.mo32081a();
                } else {
                    this.f7445b.add(aVar);
                }
            }
            return b;
        }

        /* renamed from: a */
        public boolean mo36256a(@NonNull AbstractC0959t tVar, @NonNull List<Object> list) {
            return mo36432j(tVar);
        }

        /* renamed from: i */
        public final void m36738i() {
            int size = this.f7445b.size();
            for (int i = 0; i < size; i++) {
                this.f7445b.get(i).mo32081a();
            }
            this.f7445b.clear();
        }

        @NonNull
        /* renamed from: j */
        public C0931c m36736j() {
            return new C0931c();
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$ItemAnimator$c */
        /* loaded from: classes.dex */
        public static class C0931c {

            /* renamed from: a */
            public int f7450a;

            /* renamed from: b */
            public int f7451b;

            /* renamed from: c */
            public int f7452c;

            /* renamed from: d */
            public int f7453d;

            /* renamed from: e */
            public int f7454e;

            @NonNull
            /* renamed from: a */
            public C0931c m36735a(@NonNull AbstractC0959t tVar) {
                return m36734a(tVar, 0);
            }

            @NonNull
            /* renamed from: a */
            public C0931c m36734a(@NonNull AbstractC0959t tVar, int i) {
                View view = tVar.itemView;
                this.f7450a = view.getLeft();
                this.f7451b = view.getTop();
                this.f7452c = view.getRight();
                this.f7453d = view.getBottom();
                return this;
            }
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        AbstractC0935c cVar = this.mChildDrawingOrderCallback;
        if (cVar == null) {
            return super.getChildDrawingOrder(i, i2);
        }
        return cVar.mo26785a(i, i2);
    }

    private NestedScrollingChildHelper getScrollingChildHelper() {
        if (this.mScrollingChildHelper == null) {
            this.mScrollingChildHelper = new NestedScrollingChildHelper(this);
        }
        return this.mScrollingChildHelper;
    }
}
