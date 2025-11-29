package com.slzhibo.library.ui.view.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.View.BaseSavedState;
import android.view.View.MeasureSpec;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.core.os.ParcelableCompat;
import androidx.core.os.ParcelableCompatCreatorCallbacks;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.VelocityTrackerCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat;
import androidx.core.widget.EdgeEffectCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import androidx.viewpager.widget.ViewPager.PageTransformer;
import com.alipay.sdk.util.i;
import com.slzhibo.library.ui.view.custom.LYControlWindowView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class VerticalViewPager extends ViewGroup {
    private static final int CLOSE_ENOUGH = 2;
    private static final Comparator<ItemInfo> COMPARATOR = new Comparator<ItemInfo>() {
        public int compare(ItemInfo itemInfo, ItemInfo itemInfo2) {
            return itemInfo.position - itemInfo2.position;
        }
    };
    private static final boolean DEBUG = false;
    private static final int DEFAULT_GUTTER_SIZE = 16;
    private static final int DEFAULT_OFFSCREEN_PAGES = 1;
    private static final int DRAW_ORDER_DEFAULT = 0;
    private static final int DRAW_ORDER_FORWARD = 1;
    private static final int DRAW_ORDER_REVERSE = 2;
    private static final int INVALID_POINTER = -1;
    private static final int[] LAYOUT_ATTRS = new int[]{16842931};
    private static final int MAX_SETTLE_DURATION = 600;
    private static final int MIN_DISTANCE_FOR_FLING = 25;
    private static final int MIN_FLING_VELOCITY = 400;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    private static final String TAG = "ViewPager";
    private static final boolean USE_CACHE = false;
    private static final Interpolator sInterpolator = new Interpolator() {
        public float getInterpolation(float f) {
            f -= 1.0f;
            return ((((f * f) * f) * f) * f) + 1.0f;
        }
    };
    private static final ViewPositionComparator sPositionComparator = new ViewPositionComparator();
    int[] location;
    private int mActivePointerId;
    private PagerAdapter mAdapter;
    private OnAdapterChangeListener mAdapterChangeListener;
    private EdgeEffectCompat mBottomEdge;
    private boolean mCalledSuper;
    private int mChildHeightMeasureSpec;
    private int mChildWidthMeasureSpec;
    private int mCloseEnough;
    private int mCurItem;
    private int mDecorChildCount;
    private int mDefaultGutterSize;
    private int mDrawingOrder;
    private ArrayList<View> mDrawingOrderedChildren;
    private final Runnable mEndScrollRunnable;
    private int mExpectedAdapterCount;
    private long mFakeDragBeginTime;
    private boolean mFakeDragging;
    private boolean mFirstLayout;
    private float mFirstOffset;
    private int mFlingDistance;
    private int mGutterSize;
    private boolean mIgnoreGutter;
    private boolean mInLayout;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private OnPageChangeListener mInternalPageChangeListener;
    private boolean mIsBeingDragged;
    private boolean mIsUnableToDrag;
    private final ArrayList<ItemInfo> mItems;
    private float mLastMotionX;
    private float mLastMotionY;
    private float mLastOffset;
    private int mLeftPageBounds;
    private Drawable mMarginDrawable;
    private int mMaximumVelocity;
    private int mMinimumVelocity;
    private boolean mNeedCalculatePageOffsets;
    private PagerObserver mObserver;
    private int mOffscreenPageLimit;
    private OnPageChangeListener mOnPageChangeListener;
    private int mPageMargin;
    private PageTransformer mPageTransformer;
    private boolean mPopulatePending;
    private Parcelable mRestoredAdapterState;
    private ClassLoader mRestoredClassLoader;
    private int mRestoredCurItem;
    private int mRightPageBounds;
    private int mScrollState;
    private Scroller mScroller;
    private boolean mScrollingCacheEnabled;
    private Method mSetChildrenDrawingOrderEnabled;
    private final ItemInfo mTempItem;
    private final Rect mTempRect;
    private EdgeEffectCompat mTopEdge;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;

    interface Decor {
    }

    static class ItemInfo {
        float heightFactor;
        Object object;
        float offset;
        int position;
        boolean scrolling;

        ItemInfo() {
        }
    }

    public static class LayoutParams extends android.view.ViewGroup.LayoutParams {
        int childIndex;
        public int gravity;
        float heightFactor = 0.0f;
        public boolean isDecor;
        boolean needsMeasure;
        int position;

        public LayoutParams() {
            super(-1, -1);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            context = context.obtainStyledAttributes(attributeSet, VerticalViewPager.LAYOUT_ATTRS);
            this.gravity = context.getInteger(null, 48);
            context.recycle();
        }
    }

    class MyAccessibilityDelegate extends AccessibilityDelegateCompat {
        MyAccessibilityDelegate() {
        }

        @SuppressLint({"WrongConstant"})
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            view = AccessibilityRecordCompat.obtain();
            view.setScrollable(canScroll());
            if (accessibilityEvent.getEventType() == 4096 && VerticalViewPager.this.mAdapter != null) {
                view.setItemCount(VerticalViewPager.this.mAdapter.getCount());
                view.setFromIndex(VerticalViewPager.this.mCurItem);
                view.setToIndex(VerticalViewPager.this.mCurItem);
            }
        }

        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setClassName(ViewPager.class.getName());
            accessibilityNodeInfoCompat.setScrollable(canScroll());
            if (VerticalViewPager.this.internalCanScrollVertically(1) != null) {
                accessibilityNodeInfoCompat.addAction(4096);
            }
            if (VerticalViewPager.this.internalCanScrollVertically(-1) != null) {
                accessibilityNodeInfoCompat.addAction(8192);
            }
        }

        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle) != null) {
                return true;
            }
            if (i != 4096) {
                if (i != 8192 || VerticalViewPager.this.internalCanScrollVertically(-1) == null) {
                    return false;
                }
                view = VerticalViewPager.this;
                view.setCurrentItem(view.mCurItem - 1);
                return true;
            } else if (VerticalViewPager.this.internalCanScrollVertically(1) == null) {
                return false;
            } else {
                view = VerticalViewPager.this;
                view.setCurrentItem(view.mCurItem + 1);
                return true;
            }
        }

        private boolean canScroll() {
            return VerticalViewPager.this.mAdapter != null && VerticalViewPager.this.mAdapter.getCount() > 1;
        }
    }

    interface OnAdapterChangeListener {
        void onAdapterChanged(PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2);
    }

    private class PagerObserver extends DataSetObserver {
        private PagerObserver() {
        }

        public void onChanged() {
            VerticalViewPager.this.dataSetChanged();
        }

        public void onInvalidated() {
            VerticalViewPager.this.dataSetChanged();
        }
    }

    public static class SavedState extends BaseSavedState {
        public static final Creator<SavedState> CREATOR = ParcelableCompat.newCreator(new ParcelableCompatCreatorCallbacks<SavedState>() {
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        });
        Parcelable adapterState;
        ClassLoader loader;
        int position;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.position);
            parcel.writeParcelable(this.adapterState, i);
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("FragmentPager.SavedState{");
            stringBuilder.append(Integer.toHexString(System.identityHashCode(this)));
            stringBuilder.append(" position=");
            stringBuilder.append(this.position);
            stringBuilder.append(i.d);
            return stringBuilder.toString();
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel);
            if (classLoader == null) {
                classLoader = SavedState.class.getClassLoader();
            }
            this.position = parcel.readInt();
            this.adapterState = parcel.readParcelable(classLoader);
            this.loader = classLoader;
        }
    }

    static class ViewPositionComparator implements Comparator<View> {
        ViewPositionComparator() {
        }

        public int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            boolean z = layoutParams.isDecor;
            if (z == layoutParams2.isDecor) {
                return layoutParams.position - layoutParams2.position;
            }
            return z ? true : -1;
        }
    }

    public VerticalViewPager(Context context) {
        super(context);
        this.mItems = new ArrayList();
        this.mTempItem = new ItemInfo();
        this.mTempRect = new Rect();
        this.mRestoredCurItem = -1;
        this.mRestoredAdapterState = null;
        this.mRestoredClassLoader = null;
        this.mFirstOffset = -3.4028235E38f;
        this.mLastOffset = Float.MAX_VALUE;
        this.mOffscreenPageLimit = 1;
        this.mActivePointerId = -1;
        this.mFirstLayout = true;
        this.mNeedCalculatePageOffsets = false;
        this.mEndScrollRunnable = new Runnable() {
            public void run() {
                VerticalViewPager.this.setScrollState(0);
                VerticalViewPager.this.populate();
            }
        };
        this.mScrollState = 0;
        this.location = new int[2];
        initViewPager();
    }

    public VerticalViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mItems = new ArrayList();
        this.mTempItem = new ItemInfo();
        this.mTempRect = new Rect();
        this.mRestoredCurItem = -1;
        this.mRestoredAdapterState = null;
        this.mRestoredClassLoader = null;
        this.mFirstOffset = -3.4028235E38f;
        this.mLastOffset = Float.MAX_VALUE;
        this.mOffscreenPageLimit = 1;
        this.mActivePointerId = -1;
        this.mFirstLayout = true;
        this.mNeedCalculatePageOffsets = false;
        this.mEndScrollRunnable = /* anonymous class already generated */;
        this.mScrollState = 0;
        this.location = new int[2];
        initViewPager();
    }

    void initViewPager() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.mScroller = new Scroller(context, sInterpolator);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.mTouchSlop = ViewConfigurationCompat.getScaledPagingTouchSlop(viewConfiguration);
        this.mMinimumVelocity = (int) (400.0f * f);
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mTopEdge = new EdgeEffectCompat(context);
        this.mBottomEdge = new EdgeEffectCompat(context);
        this.mFlingDistance = (int) (25.0f * f);
        this.mCloseEnough = (int) (2.0f * f);
        this.mDefaultGutterSize = (int) (f * 16.0f);
        ViewCompat.setAccessibilityDelegate(this, new MyAccessibilityDelegate());
        if (ViewCompat.getImportantForAccessibility(this) == 0) {
            ViewCompat.setImportantForAccessibility(this, 1);
        }
    }

    protected void onDetachedFromWindow() {
        removeCallbacks(this.mEndScrollRunnable);
        super.onDetachedFromWindow();
    }

    private void setScrollState(int i) {
        if (this.mScrollState != i) {
            this.mScrollState = i;
            if (this.mPageTransformer != null) {
                enableLayers(i != 0);
            }
            OnPageChangeListener onPageChangeListener = this.mOnPageChangeListener;
            if (onPageChangeListener != null) {
                onPageChangeListener.onPageScrollStateChanged(i);
            }
        }
    }

    public void setAdapter(PagerAdapter pagerAdapter) {
        PagerAdapter pagerAdapter2 = this.mAdapter;
        if (pagerAdapter2 != null) {
            pagerAdapter2.unregisterDataSetObserver(this.mObserver);
            this.mAdapter.startUpdate(this);
            for (int i = 0; i < this.mItems.size(); i++) {
                ItemInfo itemInfo = (ItemInfo) this.mItems.get(i);
                this.mAdapter.destroyItem(this, itemInfo.position, itemInfo.object);
            }
            this.mAdapter.finishUpdate(this);
            this.mItems.clear();
            removeNonDecorViews();
            this.mCurItem = 0;
            scrollTo(0, 0);
        }
        pagerAdapter2 = this.mAdapter;
        this.mAdapter = pagerAdapter;
        this.mExpectedAdapterCount = 0;
        if (this.mAdapter != null) {
            if (this.mObserver == null) {
                this.mObserver = new PagerObserver();
            }
            this.mAdapter.registerDataSetObserver(this.mObserver);
            this.mPopulatePending = false;
            boolean z = this.mFirstLayout;
            this.mFirstLayout = true;
            this.mExpectedAdapterCount = this.mAdapter.getCount();
            if (this.mRestoredCurItem >= 0) {
                this.mAdapter.restoreState(this.mRestoredAdapterState, this.mRestoredClassLoader);
                setCurrentItemInternal(this.mRestoredCurItem, false, true);
                this.mRestoredCurItem = -1;
                this.mRestoredAdapterState = null;
                this.mRestoredClassLoader = null;
            } else if (z) {
                requestLayout();
            } else {
                populate();
            }
        }
        OnAdapterChangeListener onAdapterChangeListener = this.mAdapterChangeListener;
        if (onAdapterChangeListener != null && pagerAdapter2 != pagerAdapter) {
            onAdapterChangeListener.onAdapterChanged(pagerAdapter2, pagerAdapter);
        }
    }

    private void removeNonDecorViews() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((LayoutParams) getChildAt(i).getLayoutParams()).isDecor) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    public PagerAdapter getAdapter() {
        return this.mAdapter;
    }

    void setOnAdapterChangeListener(OnAdapterChangeListener onAdapterChangeListener) {
        this.mAdapterChangeListener = onAdapterChangeListener;
    }

    private int getClientHeight() {
        return (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
    }

    public void setCurrentItem(int i) {
        this.mPopulatePending = false;
        setCurrentItemInternal(i, this.mFirstLayout ^ 1, false);
    }

    public void setCurrentItem(int i, boolean z) {
        this.mPopulatePending = false;
        setCurrentItemInternal(i, z, false);
    }

    public int getCurrentItem() {
        return this.mCurItem;
    }

    void setCurrentItemInternal(int i, boolean z, boolean z2) {
        setCurrentItemInternal(i, z, z2, 0);
    }

    void setCurrentItemInternal(int i, boolean z, boolean z2, int i2) {
        PagerAdapter pagerAdapter = this.mAdapter;
        if (pagerAdapter != null) {
            if (pagerAdapter.getCount() > 0) {
                if (!z2 && this.mCurItem == i && this.mItems.size()) {
                    setScrollingCacheEnabled(false);
                    return;
                }
                z2 = true;
                if (i < 0) {
                    i = 0;
                } else if (i >= this.mAdapter.getCount()) {
                    i = this.mAdapter.getCount() - 1;
                }
                int i3 = this.mOffscreenPageLimit;
                int i4 = this.mCurItem;
                if (i > i4 + i3 || i < i4 - i3) {
                    for (i3 = 0; i3 < this.mItems.size(); i3++) {
                        ((ItemInfo) this.mItems.get(i3)).scrolling = true;
                    }
                }
                if (this.mCurItem == i) {
                    z2 = false;
                }
                if (this.mFirstLayout) {
                    this.mCurItem = i;
                    if (z2) {
                        z = this.mOnPageChangeListener;
                        if (z) {
                            z.onPageSelected(i);
                        }
                    }
                    if (z2) {
                        z = this.mInternalPageChangeListener;
                        if (z) {
                            z.onPageSelected(i);
                        }
                    }
                    requestLayout();
                } else {
                    populate(i);
                    scrollToItem(i, z, i2, z2);
                }
                return;
            }
        }
        setScrollingCacheEnabled(false);
    }

    private void scrollToItem(int i, boolean z, int i2, boolean z2) {
        ItemInfo infoForPosition = infoForPosition(i);
        int clientHeight = infoForPosition != null ? (int) (((float) getClientHeight()) * Math.max(this.mFirstOffset, Math.min(infoForPosition.offset, this.mLastOffset))) : 0;
        if (z) {
            smoothScrollTo(0, clientHeight, i2);
            if (z2) {
                z = this.mOnPageChangeListener;
                if (z) {
                    z.onPageSelected(i);
                }
            }
            if (z2) {
                z = this.mInternalPageChangeListener;
                if (z) {
                    z.onPageSelected(i);
                    return;
                }
                return;
            }
            return;
        }
        if (z2) {
            z = this.mOnPageChangeListener;
            if (z) {
                z.onPageSelected(i);
            }
        }
        if (z2) {
            z = this.mInternalPageChangeListener;
            if (z) {
                z.onPageSelected(i);
            }
        }
        completeScroll(false);
        scrollTo(0, clientHeight);
        pageScrolled(clientHeight);
    }

    public void setOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        this.mOnPageChangeListener = onPageChangeListener;
    }

    public void setPageTransformer(boolean z, PageTransformer pageTransformer) {
        if (VERSION.SDK_INT >= 11) {
            int i = 1;
            boolean z2 = pageTransformer != null;
            Object obj = z2 != (this.mPageTransformer != null) ? 1 : null;
            this.mPageTransformer = pageTransformer;
            setChildrenDrawingOrderEnabledCompat(z2);
            if (z2) {
                if (z) {
                    i = 2;
                }
                this.mDrawingOrder = i;
            } else {
                this.mDrawingOrder = 0;
            }
            if (obj != null) {
                populate();
            }
        }
    }

    void setChildrenDrawingOrderEnabledCompat(boolean z) {
        if (VERSION.SDK_INT >= 7) {
            Method method = this.mSetChildrenDrawingOrderEnabled;
            String str = TAG;
            if (method == null) {
                try {
                    this.mSetChildrenDrawingOrderEnabled = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", new Class[]{Boolean.TYPE});
                } catch (Throwable e) {
                    Log.e(str, "Can't find setChildrenDrawingOrderEnabled", e);
                }
            }
            try {
                this.mSetChildrenDrawingOrderEnabled.invoke(this, new Object[]{Boolean.valueOf(z)});
            } catch (boolean z2) {
                Log.e(str, "Error changing children drawing order", z2);
            }
        }
    }

    protected int getChildDrawingOrder(int i, int i2) {
        if (this.mDrawingOrder == 2) {
            i2 = (i - 1) - i2;
        }
        return ((LayoutParams) ((View) this.mDrawingOrderedChildren.get(i2)).getLayoutParams()).childIndex;
    }

    OnPageChangeListener setInternalPageChangeListener(OnPageChangeListener onPageChangeListener) {
        OnPageChangeListener onPageChangeListener2 = this.mInternalPageChangeListener;
        this.mInternalPageChangeListener = onPageChangeListener;
        return onPageChangeListener2;
    }

    public int getOffscreenPageLimit() {
        return this.mOffscreenPageLimit;
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Requested offscreen page limit ");
            stringBuilder.append(i);
            stringBuilder.append(" too small; defaulting to ");
            stringBuilder.append(1);
            Log.w(TAG, stringBuilder.toString());
            i = 1;
        }
        if (i != this.mOffscreenPageLimit) {
            this.mOffscreenPageLimit = i;
            populate();
        }
    }

    public void setPageMargin(int i) {
        int i2 = this.mPageMargin;
        this.mPageMargin = i;
        int height = getHeight();
        recomputeScrollPosition(height, height, i, i2);
        requestLayout();
    }

    public int getPageMargin() {
        return this.mPageMargin;
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.mMarginDrawable = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null ? true : null);
        invalidate();
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }

    protected boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable)) {
            if (drawable != this.mMarginDrawable) {
                return null;
            }
        }
        return true;
    }

    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.mMarginDrawable;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    float distanceInfluenceForSnapDuration(float f) {
        double d = (double) (f - 0.5f);
        Double.isNaN(d);
        return (float) Math.sin((double) ((float) (d * 0.4712389167638204d)));
    }

    void smoothScrollTo(int i, int i2) {
        smoothScrollTo(i, i2, 0);
    }

    void smoothScrollTo(int i, int i2, int i3) {
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int i4 = i - scrollX;
        int i5 = i2 - scrollY;
        if (i4 == 0 && i5 == 0) {
            completeScroll(false);
            populate();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(1);
        setScrollState(2);
        i = getClientHeight();
        i2 = i / 2;
        i = (float) i;
        i2 = (float) i2;
        i2 += distanceInfluenceForSnapDuration(Math.min(1.0f, (((float) Math.abs(i4)) * 1.0f) / i)) * i2;
        i3 = Math.abs(i3);
        if (i3 > 0) {
            i = Math.round(Math.abs(i2 / ((float) i3)) * 1148846080) * 4;
        } else {
            i = (int) (((((float) Math.abs(i4)) / ((i * this.mAdapter.getPageWidth(this.mCurItem)) + ((float) this.mPageMargin))) + 1065353216) * 1120403456);
        }
        this.mScroller.startScroll(scrollX, scrollY, i4, i5, Math.min(i, 600));
        ViewCompat.postInvalidateOnAnimation(this);
    }

    ItemInfo addNewItem(int i, int i2) {
        ItemInfo itemInfo = new ItemInfo();
        itemInfo.position = i;
        itemInfo.object = this.mAdapter.instantiateItem(this, i);
        itemInfo.heightFactor = this.mAdapter.getPageWidth(i);
        if (i2 >= 0) {
            if (i2 < this.mItems.size()) {
                this.mItems.add(i2, itemInfo);
                return itemInfo;
            }
        }
        this.mItems.add(itemInfo);
        return itemInfo;
    }

    void dataSetChanged() {
        int count = this.mAdapter.getCount();
        this.mExpectedAdapterCount = count;
        Object obj = (this.mItems.size() >= (this.mOffscreenPageLimit * 2) + 1 || this.mItems.size() >= count) ? null : 1;
        Object obj2 = obj;
        int i = this.mCurItem;
        int i2 = 0;
        Object obj3 = null;
        while (i2 < this.mItems.size()) {
            ItemInfo itemInfo = (ItemInfo) this.mItems.get(i2);
            int itemPosition = this.mAdapter.getItemPosition(itemInfo.object);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.mItems.remove(i2);
                    i2--;
                    if (obj3 == null) {
                        this.mAdapter.startUpdate(this);
                        obj3 = 1;
                    }
                    this.mAdapter.destroyItem(this, itemInfo.position, itemInfo.object);
                    int i3 = this.mCurItem;
                    if (i3 == itemInfo.position) {
                        i = Math.max(0, Math.min(i3, count - 1));
                    }
                } else {
                    int i4 = itemInfo.position;
                    if (i4 != itemPosition) {
                        if (i4 == this.mCurItem) {
                            i = itemPosition;
                        }
                        itemInfo.position = itemPosition;
                    }
                }
                obj2 = 1;
            }
            i2++;
        }
        if (obj3 != null) {
            this.mAdapter.finishUpdate(this);
        }
        Collections.sort(this.mItems, COMPARATOR);
        if (obj2 != null) {
            count = getChildCount();
            for (i2 = 0; i2 < count; i2++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i2).getLayoutParams();
                if (!layoutParams.isDecor) {
                    layoutParams.heightFactor = 0.0f;
                }
            }
            setCurrentItemInternal(i, false, true);
            requestLayout();
        }
    }

    void populate() {
        populate(this.mCurItem);
    }

    void populate(int r18) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r17 = this;
        r0 = r17;
        r1 = r18;
        r2 = r0.mCurItem;
        if (r2 == r1) goto L_0x0018;
    L_0x0008:
        if (r2 >= r1) goto L_0x000d;
    L_0x000a:
        r2 = 130; // 0x82 float:1.82E-43 double:6.4E-322;
        goto L_0x000f;
    L_0x000d:
        r2 = 33;
    L_0x000f:
        r4 = r0.mCurItem;
        r4 = r0.infoForPosition(r4);
        r0.mCurItem = r1;
        goto L_0x001a;
    L_0x0018:
        r2 = 2;
        r4 = 0;
    L_0x001a:
        r1 = r0.mAdapter;
        if (r1 != 0) goto L_0x0022;
    L_0x001e:
        r17.sortChildDrawingOrder();
        return;
    L_0x0022:
        r1 = r0.mPopulatePending;
        if (r1 == 0) goto L_0x002a;
    L_0x0026:
        r17.sortChildDrawingOrder();
        return;
    L_0x002a:
        r1 = r17.getWindowToken();
        if (r1 != 0) goto L_0x0031;
    L_0x0030:
        return;
    L_0x0031:
        r1 = r0.mAdapter;
        r1.startUpdate(r0);
        r1 = r0.mOffscreenPageLimit;
        r5 = r0.mCurItem;
        r5 = r5 - r1;
        r6 = 0;
        r5 = java.lang.Math.max(r6, r5);
        r7 = r0.mAdapter;
        r7 = r7.getCount();
        r8 = r7 + -1;
        r9 = r0.mCurItem;
        r9 = r9 + r1;
        r1 = java.lang.Math.min(r8, r9);
        r8 = r0.mExpectedAdapterCount;
        if (r7 != r8) goto L_0x021f;
    L_0x0053:
        r8 = 0;
    L_0x0054:
        r9 = r0.mItems;
        r9 = r9.size();
        if (r8 >= r9) goto L_0x0070;
    L_0x005c:
        r9 = r0.mItems;
        r9 = r9.get(r8);
        r9 = (com.slzhibo.library.ui.view.widget.VerticalViewPager.ItemInfo) r9;
        r10 = r9.position;
        r11 = r0.mCurItem;
        if (r10 < r11) goto L_0x006d;
    L_0x006a:
        if (r10 != r11) goto L_0x0070;
    L_0x006c:
        goto L_0x0071;
    L_0x006d:
        r8 = r8 + 1;
        goto L_0x0054;
    L_0x0070:
        r9 = 0;
    L_0x0071:
        if (r9 != 0) goto L_0x007b;
    L_0x0073:
        if (r7 <= 0) goto L_0x007b;
    L_0x0075:
        r9 = r0.mCurItem;
        r9 = r0.addNewItem(r9, r8);
    L_0x007b:
        if (r9 == 0) goto L_0x019d;
    L_0x007d:
        r11 = r8 + -1;
        if (r11 < 0) goto L_0x008a;
    L_0x0081:
        r12 = r0.mItems;
        r12 = r12.get(r11);
        r12 = (com.slzhibo.library.ui.view.widget.VerticalViewPager.ItemInfo) r12;
        goto L_0x008b;
    L_0x008a:
        r12 = 0;
    L_0x008b:
        r13 = r17.getClientHeight();
        r14 = 1073741824; // 0x40000000 float:2.0 double:5.304989477E-315;
        if (r13 > 0) goto L_0x0095;
    L_0x0093:
        r3 = 0;
        goto L_0x00a1;
    L_0x0095:
        r15 = r9.heightFactor;
        r15 = r14 - r15;
        r3 = r17.getPaddingLeft();
        r3 = (float) r3;
        r6 = (float) r13;
        r3 = r3 / r6;
        r3 = r3 + r15;
    L_0x00a1:
        r6 = r0.mCurItem;
        r6 = r6 + -1;
        r15 = r11;
        r11 = r8;
        r8 = 0;
    L_0x00a8:
        if (r6 < 0) goto L_0x0107;
    L_0x00aa:
        r16 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1));
        if (r16 < 0) goto L_0x00d6;
    L_0x00ae:
        if (r6 >= r5) goto L_0x00d6;
    L_0x00b0:
        if (r12 != 0) goto L_0x00b3;
    L_0x00b2:
        goto L_0x0107;
    L_0x00b3:
        r10 = r12.position;
        if (r6 != r10) goto L_0x0104;
    L_0x00b7:
        r10 = r12.scrolling;
        if (r10 != 0) goto L_0x0104;
    L_0x00bb:
        r10 = r0.mItems;
        r10.remove(r15);
        r10 = r0.mAdapter;
        r12 = r12.object;
        r10.destroyItem(r0, r6, r12);
        r15 = r15 + -1;
        r11 = r11 + -1;
        if (r15 < 0) goto L_0x0102;
    L_0x00cd:
        r10 = r0.mItems;
        r10 = r10.get(r15);
        r10 = (com.slzhibo.library.ui.view.widget.VerticalViewPager.ItemInfo) r10;
        goto L_0x0103;
    L_0x00d6:
        if (r12 == 0) goto L_0x00ec;
    L_0x00d8:
        r10 = r12.position;
        if (r6 != r10) goto L_0x00ec;
    L_0x00dc:
        r10 = r12.heightFactor;
        r8 = r8 + r10;
        r15 = r15 + -1;
        if (r15 < 0) goto L_0x0102;
    L_0x00e3:
        r10 = r0.mItems;
        r10 = r10.get(r15);
        r10 = (com.slzhibo.library.ui.view.widget.VerticalViewPager.ItemInfo) r10;
        goto L_0x0103;
    L_0x00ec:
        r10 = r15 + 1;
        r10 = r0.addNewItem(r6, r10);
        r10 = r10.heightFactor;
        r8 = r8 + r10;
        r11 = r11 + 1;
        if (r15 < 0) goto L_0x0102;
    L_0x00f9:
        r10 = r0.mItems;
        r10 = r10.get(r15);
        r10 = (com.slzhibo.library.ui.view.widget.VerticalViewPager.ItemInfo) r10;
        goto L_0x0103;
    L_0x0102:
        r10 = 0;
    L_0x0103:
        r12 = r10;
    L_0x0104:
        r6 = r6 + -1;
        goto L_0x00a8;
    L_0x0107:
        r3 = r9.heightFactor;
        r5 = r11 + 1;
        r6 = (r3 > r14 ? 1 : (r3 == r14 ? 0 : -1));
        if (r6 >= 0) goto L_0x019a;
    L_0x010f:
        r6 = r0.mItems;
        r6 = r6.size();
        if (r5 >= r6) goto L_0x0120;
    L_0x0117:
        r6 = r0.mItems;
        r6 = r6.get(r5);
        r6 = (com.slzhibo.library.ui.view.widget.VerticalViewPager.ItemInfo) r6;
        goto L_0x0121;
    L_0x0120:
        r6 = 0;
    L_0x0121:
        if (r13 > 0) goto L_0x0125;
    L_0x0123:
        r10 = 0;
        goto L_0x012e;
    L_0x0125:
        r8 = r17.getPaddingRight();
        r8 = (float) r8;
        r10 = (float) r13;
        r8 = r8 / r10;
        r10 = r8 + r14;
    L_0x012e:
        r8 = r0.mCurItem;
    L_0x0130:
        r8 = r8 + 1;
        if (r8 >= r7) goto L_0x019a;
    L_0x0134:
        r12 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1));
        if (r12 < 0) goto L_0x0164;
    L_0x0138:
        if (r8 <= r1) goto L_0x0164;
    L_0x013a:
        if (r6 != 0) goto L_0x013d;
    L_0x013c:
        goto L_0x019a;
    L_0x013d:
        r12 = r6.position;
        if (r8 != r12) goto L_0x0199;
    L_0x0141:
        r12 = r6.scrolling;
        if (r12 != 0) goto L_0x0199;
    L_0x0145:
        r12 = r0.mItems;
        r12.remove(r5);
        r12 = r0.mAdapter;
        r6 = r6.object;
        r12.destroyItem(r0, r8, r6);
        r6 = r0.mItems;
        r6 = r6.size();
        if (r5 >= r6) goto L_0x0162;
    L_0x0159:
        r6 = r0.mItems;
        r6 = r6.get(r5);
        r6 = (com.slzhibo.library.ui.view.widget.VerticalViewPager.ItemInfo) r6;
        goto L_0x0199;
    L_0x0162:
        r6 = 0;
        goto L_0x0199;
    L_0x0164:
        if (r6 == 0) goto L_0x0180;
    L_0x0166:
        r12 = r6.position;
        if (r8 != r12) goto L_0x0180;
    L_0x016a:
        r6 = r6.heightFactor;
        r3 = r3 + r6;
        r5 = r5 + 1;
        r6 = r0.mItems;
        r6 = r6.size();
        if (r5 >= r6) goto L_0x0162;
    L_0x0177:
        r6 = r0.mItems;
        r6 = r6.get(r5);
        r6 = (com.slzhibo.library.ui.view.widget.VerticalViewPager.ItemInfo) r6;
        goto L_0x0199;
    L_0x0180:
        r6 = r0.addNewItem(r8, r5);
        r5 = r5 + 1;
        r6 = r6.heightFactor;
        r3 = r3 + r6;
        r6 = r0.mItems;
        r6 = r6.size();
        if (r5 >= r6) goto L_0x0162;
    L_0x0191:
        r6 = r0.mItems;
        r6 = r6.get(r5);
        r6 = (com.slzhibo.library.ui.view.widget.VerticalViewPager.ItemInfo) r6;
    L_0x0199:
        goto L_0x0130;
    L_0x019a:
        r0.calculatePageOffsets(r9, r11, r4);
    L_0x019d:
        r1 = r0.mAdapter;
        r3 = r0.mCurItem;
        if (r9 == 0) goto L_0x01a6;
    L_0x01a3:
        r4 = r9.object;
        goto L_0x01a7;
    L_0x01a6:
        r4 = 0;
    L_0x01a7:
        r1.setPrimaryItem(r0, r3, r4);
        r1 = r0.mAdapter;
        r1.finishUpdate(r0);
        r1 = r17.getChildCount();
        r3 = 0;
    L_0x01b4:
        if (r3 >= r1) goto L_0x01e0;
    L_0x01b6:
        r4 = r0.getChildAt(r3);
        r5 = r4.getLayoutParams();
        r5 = (com.slzhibo.library.ui.view.widget.VerticalViewPager.LayoutParams) r5;
        r5.childIndex = r3;
        r6 = r5.isDecor;
        if (r6 != 0) goto L_0x01dc;
    L_0x01c6:
        r6 = r5.heightFactor;
        r7 = 0;
        r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1));
        if (r6 != 0) goto L_0x01dd;
    L_0x01cd:
        r4 = r0.infoForChild(r4);
        if (r4 == 0) goto L_0x01dd;
    L_0x01d3:
        r6 = r4.heightFactor;
        r5.heightFactor = r6;
        r4 = r4.position;
        r5.position = r4;
        goto L_0x01dd;
    L_0x01dc:
        r7 = 0;
    L_0x01dd:
        r3 = r3 + 1;
        goto L_0x01b4;
    L_0x01e0:
        r17.sortChildDrawingOrder();
        r1 = r17.hasFocus();
        if (r1 == 0) goto L_0x021e;
    L_0x01e9:
        r1 = r17.findFocus();
        if (r1 == 0) goto L_0x01f4;
    L_0x01ef:
        r3 = r0.infoForAnyChild(r1);
        goto L_0x01f5;
    L_0x01f4:
        r3 = 0;
    L_0x01f5:
        if (r3 == 0) goto L_0x01fd;
    L_0x01f7:
        r1 = r3.position;
        r3 = r0.mCurItem;
        if (r1 == r3) goto L_0x021e;
    L_0x01fd:
        r1 = 0;
    L_0x01fe:
        r3 = r17.getChildCount();
        if (r1 >= r3) goto L_0x021e;
    L_0x0204:
        r3 = r0.getChildAt(r1);
        r4 = r0.infoForChild(r3);
        if (r4 == 0) goto L_0x021b;
    L_0x020e:
        r4 = r4.position;
        r5 = r0.mCurItem;
        if (r4 != r5) goto L_0x021b;
    L_0x0214:
        r3 = r3.requestFocus(r2);
        if (r3 == 0) goto L_0x021b;
    L_0x021a:
        goto L_0x021e;
    L_0x021b:
        r1 = r1 + 1;
        goto L_0x01fe;
    L_0x021e:
        return;
    L_0x021f:
        r1 = r17.getResources();	 Catch:{ NotFoundException -> 0x022c }
        r2 = r17.getId();	 Catch:{ NotFoundException -> 0x022c }
        r1 = r1.getResourceName(r2);	 Catch:{ NotFoundException -> 0x022c }
        goto L_0x0234;
    L_0x022c:
        r1 = r17.getId();
        r1 = java.lang.Integer.toHexString(r1);
    L_0x0234:
        r2 = new java.lang.IllegalStateException;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: ";
        r3.append(r4);
        r4 = r0.mExpectedAdapterCount;
        r3.append(r4);
        r4 = ", found: ";
        r3.append(r4);
        r3.append(r7);
        r4 = " Pager id: ";
        r3.append(r4);
        r3.append(r1);
        r1 = " Pager class: ";
        r3.append(r1);
        r1 = r17.getClass();
        r3.append(r1);
        r1 = " Problematic adapter: ";
        r3.append(r1);
        r1 = r0.mAdapter;
        r1 = r1.getClass();
        r3.append(r1);
        r1 = r3.toString();
        r2.<init>(r1);
        goto L_0x0278;
    L_0x0277:
        throw r2;
    L_0x0278:
        goto L_0x0277;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.VerticalViewPager.populate(int):void");
    }

    private void sortChildDrawingOrder() {
        if (this.mDrawingOrder != 0) {
            ArrayList arrayList = this.mDrawingOrderedChildren;
            if (arrayList == null) {
                this.mDrawingOrderedChildren = new ArrayList();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.mDrawingOrderedChildren.add(getChildAt(i));
            }
            Collections.sort(this.mDrawingOrderedChildren, sPositionComparator);
        }
    }

    private void calculatePageOffsets(ItemInfo itemInfo, int i, ItemInfo itemInfo2) {
        int i2;
        int count = this.mAdapter.getCount();
        int clientHeight = getClientHeight();
        float f = clientHeight > 0 ? ((float) this.mPageMargin) / ((float) clientHeight) : 0.0f;
        if (itemInfo2 != null) {
            int i3 = itemInfo2.position;
            i2 = itemInfo.position;
            ItemInfo itemInfo3;
            if (i3 < i2) {
                float f2 = (itemInfo2.offset + itemInfo2.heightFactor) + f;
                i3++;
                itemInfo2 = null;
                while (i3 <= itemInfo.position && itemInfo2 < this.mItems.size()) {
                    itemInfo3 = (ItemInfo) this.mItems.get(itemInfo2);
                    while (i3 > itemInfo3.position && itemInfo2 < this.mItems.size() - 1) {
                        itemInfo2++;
                        itemInfo3 = (ItemInfo) this.mItems.get(itemInfo2);
                    }
                    while (i3 < itemInfo3.position) {
                        f2 += this.mAdapter.getPageWidth(i3) + f;
                        i3++;
                    }
                    itemInfo3.offset = f2;
                    f2 += itemInfo3.heightFactor + f;
                    i3++;
                }
            } else if (i3 > i2) {
                i2 = this.mItems.size() - 1;
                itemInfo2 = itemInfo2.offset;
                i3--;
                while (i3 >= itemInfo.position && i2 >= 0) {
                    itemInfo3 = (ItemInfo) this.mItems.get(i2);
                    while (i3 < itemInfo3.position && i2 > 0) {
                        i2--;
                        itemInfo3 = (ItemInfo) this.mItems.get(i2);
                    }
                    while (i3 > itemInfo3.position) {
                        itemInfo2 -= this.mAdapter.getPageWidth(i3) + f;
                        i3--;
                    }
                    itemInfo2 -= itemInfo3.heightFactor + f;
                    itemInfo3.offset = itemInfo2;
                    i3--;
                }
            }
        }
        itemInfo2 = this.mItems.size();
        float f3 = itemInfo.offset;
        i2 = itemInfo.position;
        int i4 = i2 - 1;
        this.mFirstOffset = i2 == 0 ? f3 : -3.4028235E38f;
        count--;
        this.mLastOffset = itemInfo.position == count ? (itemInfo.offset + itemInfo.heightFactor) - 1.0f : Float.MAX_VALUE;
        i2 = i - 1;
        while (i2 >= 0) {
            ItemInfo itemInfo4 = (ItemInfo) this.mItems.get(i2);
            while (true) {
                int i5 = itemInfo4.position;
                if (i4 <= i5) {
                    break;
                }
                f3 -= this.mAdapter.getPageWidth(i4) + f;
                i4--;
            }
            f3 -= itemInfo4.heightFactor + f;
            itemInfo4.offset = f3;
            if (i5 == 0) {
                this.mFirstOffset = f3;
            }
            i2--;
            i4--;
        }
        f3 = (itemInfo.offset + itemInfo.heightFactor) + f;
        itemInfo = itemInfo.position + 1;
        i++;
        while (i < itemInfo2) {
            ItemInfo itemInfo5 = (ItemInfo) this.mItems.get(i);
            while (true) {
                i4 = itemInfo5.position;
                if (itemInfo >= i4) {
                    break;
                }
                f3 += this.mAdapter.getPageWidth(itemInfo) + f;
                itemInfo++;
            }
            if (i4 == count) {
                this.mLastOffset = (itemInfo5.heightFactor + f3) - 1.0f;
            }
            itemInfo5.offset = f3;
            f3 += itemInfo5.heightFactor + f;
            i++;
            itemInfo++;
        }
        this.mNeedCalculatePageOffsets = false;
    }

    public Parcelable onSaveInstanceState() {
        Parcelable savedState = new SavedState(super.onSaveInstanceState());
        savedState.position = this.mCurItem;
        PagerAdapter pagerAdapter = this.mAdapter;
        if (pagerAdapter != null) {
            savedState.adapterState = pagerAdapter.saveState();
        }
        return savedState;
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            super.onRestoreInstanceState(savedState.getSuperState());
            PagerAdapter pagerAdapter = this.mAdapter;
            if (pagerAdapter != null) {
                pagerAdapter.restoreState(savedState.adapterState, savedState.loader);
                setCurrentItemInternal(savedState.position, false, true);
            } else {
                this.mRestoredCurItem = savedState.position;
                this.mRestoredAdapterState = savedState.adapterState;
                this.mRestoredClassLoader = savedState.loader;
            }
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    public void addView(View view, int i, android.view.ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        layoutParams2.isDecor |= view instanceof Decor;
        if (this.mInLayout) {
            if (layoutParams2 != null) {
                if (layoutParams2.isDecor) {
                    throw new IllegalStateException("Cannot add pager decor view during layout");
                }
            }
            layoutParams2.needsMeasure = true;
            addViewInLayout(view, i, layoutParams);
            return;
        }
        super.addView(view, i, layoutParams);
    }

    public void removeView(View view) {
        if (this.mInLayout) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    ItemInfo infoForChild(View view) {
        for (int i = 0; i < this.mItems.size(); i++) {
            ItemInfo itemInfo = (ItemInfo) this.mItems.get(i);
            if (this.mAdapter.isViewFromObject(view, itemInfo.object)) {
                return itemInfo;
            }
        }
        return null;
    }

    ItemInfo infoForAnyChild(View view) {
        while (true) {
            View parent = view.getParent();
            if (parent == this) {
                return infoForChild(view);
            }
            if (parent == null) {
                break;
            } else if ((parent instanceof View) == null) {
                break;
            } else {
                view = parent;
            }
        }
        return null;
    }

    ItemInfo infoForPosition(int i) {
        for (int i2 = 0; i2 < this.mItems.size(); i2++) {
            ItemInfo itemInfo = (ItemInfo) this.mItems.get(i2);
            if (itemInfo.position == i) {
                return itemInfo;
            }
        }
        return 0;
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mFirstLayout = true;
    }

    protected void onMeasure(int i, int i2) {
        int i3 = 0;
        setMeasuredDimension(ViewGroup.getDefaultSize(0, i), ViewGroup.getDefaultSize(0, i2));
        i = getMeasuredHeight();
        this.mGutterSize = Math.min(i / 10, this.mDefaultGutterSize);
        i2 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        i = (i - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i4 = i;
        i = 0;
        while (true) {
            boolean z = true;
            int i5 = 1073741824;
            if (i >= childCount) {
                break;
            }
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams != null && layoutParams.isDecor) {
                    Object obj;
                    int i6;
                    int i7;
                    int i8;
                    int i9 = layoutParams.gravity;
                    int i10 = i9 & 7;
                    i9 &= 112;
                    if (i9 != 48) {
                        if (i9 != 80) {
                            obj = null;
                            if (i10 != 3) {
                                if (i10 == 5) {
                                    z = false;
                                }
                            }
                            i10 = Integer.MIN_VALUE;
                            if (obj != null) {
                                i10 = 1073741824;
                            } else if (z) {
                                i6 = 1073741824;
                                i7 = layoutParams.width;
                                if (i7 == -2) {
                                    if (i7 == -1) {
                                        i7 = i2;
                                    }
                                    i10 = 1073741824;
                                } else {
                                    i7 = i2;
                                }
                                i8 = layoutParams.height;
                                if (i8 == -2) {
                                    i8 = i4;
                                    i5 = i6;
                                } else if (i8 == -1) {
                                    i8 = i4;
                                }
                                childAt.measure(MeasureSpec.makeMeasureSpec(i7, i10), MeasureSpec.makeMeasureSpec(i8, i5));
                                if (obj == null) {
                                    i4 -= childAt.getMeasuredHeight();
                                } else if (!z) {
                                    i2 -= childAt.getMeasuredWidth();
                                }
                            }
                            i6 = Integer.MIN_VALUE;
                            i7 = layoutParams.width;
                            if (i7 == -2) {
                                i7 = i2;
                            } else {
                                if (i7 == -1) {
                                    i7 = i2;
                                }
                                i10 = 1073741824;
                            }
                            i8 = layoutParams.height;
                            if (i8 == -2) {
                                i8 = i4;
                                i5 = i6;
                            } else if (i8 == -1) {
                                i8 = i4;
                            }
                            childAt.measure(MeasureSpec.makeMeasureSpec(i7, i10), MeasureSpec.makeMeasureSpec(i8, i5));
                            if (obj == null) {
                                i4 -= childAt.getMeasuredHeight();
                            } else if (!z) {
                                i2 -= childAt.getMeasuredWidth();
                            }
                        }
                    }
                    obj = 1;
                    if (i10 != 3) {
                        if (i10 == 5) {
                            z = false;
                        }
                    }
                    i10 = Integer.MIN_VALUE;
                    if (obj != null) {
                        i10 = 1073741824;
                    } else if (z) {
                        i6 = 1073741824;
                        i7 = layoutParams.width;
                        if (i7 == -2) {
                            if (i7 == -1) {
                                i7 = i2;
                            }
                            i10 = 1073741824;
                        } else {
                            i7 = i2;
                        }
                        i8 = layoutParams.height;
                        if (i8 == -2) {
                            i8 = i4;
                            i5 = i6;
                        } else if (i8 == -1) {
                            i8 = i4;
                        }
                        childAt.measure(MeasureSpec.makeMeasureSpec(i7, i10), MeasureSpec.makeMeasureSpec(i8, i5));
                        if (obj == null) {
                            i4 -= childAt.getMeasuredHeight();
                        } else if (!z) {
                            i2 -= childAt.getMeasuredWidth();
                        }
                    }
                    i6 = Integer.MIN_VALUE;
                    i7 = layoutParams.width;
                    if (i7 == -2) {
                        i7 = i2;
                    } else {
                        if (i7 == -1) {
                            i7 = i2;
                        }
                        i10 = 1073741824;
                    }
                    i8 = layoutParams.height;
                    if (i8 == -2) {
                        i8 = i4;
                        i5 = i6;
                    } else if (i8 == -1) {
                        i8 = i4;
                    }
                    childAt.measure(MeasureSpec.makeMeasureSpec(i7, i10), MeasureSpec.makeMeasureSpec(i8, i5));
                    if (obj == null) {
                        i4 -= childAt.getMeasuredHeight();
                    } else if (!z) {
                        i2 -= childAt.getMeasuredWidth();
                    }
                }
            }
            i++;
        }
        this.mChildWidthMeasureSpec = MeasureSpec.makeMeasureSpec(i2, 1073741824);
        this.mChildHeightMeasureSpec = MeasureSpec.makeMeasureSpec(i4, 1073741824);
        this.mInLayout = true;
        populate();
        this.mInLayout = false;
        i = getChildCount();
        while (i3 < i) {
            i2 = getChildAt(i3);
            if (i2.getVisibility() != 8) {
                LayoutParams layoutParams2 = (LayoutParams) i2.getLayoutParams();
                if (layoutParams2 == null || !layoutParams2.isDecor) {
                    i2.measure(this.mChildWidthMeasureSpec, MeasureSpec.makeMeasureSpec((int) (((float) i4) * layoutParams2.heightFactor), 1073741824));
                }
            }
            i3++;
        }
    }

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i2 != i4) {
            i = this.mPageMargin;
            recomputeScrollPosition(i2, i4, i, i);
        }
    }

    private void recomputeScrollPosition(int i, int i2, int i3, int i4) {
        if (i2 <= 0 || this.mItems.isEmpty()) {
            i2 = infoForPosition(this.mCurItem);
            i = (int) ((i2 != 0 ? Math.min(i2.offset, this.mLastOffset) : 0) * ((float) ((i - getPaddingTop()) - getPaddingBottom())));
            if (i != getScrollY()) {
                completeScroll(0);
                scrollTo(getScrollX(), i);
                return;
            }
            return;
        }
        int scrollY = (int) ((((float) getScrollY()) / ((float) (((i2 - getPaddingTop()) - getPaddingBottom()) + i4))) * ((float) (((i - getPaddingTop()) - getPaddingBottom()) + i3)));
        scrollTo(getScrollX(), scrollY);
        if (this.mScroller.isFinished() == 0) {
            this.mScroller.startScroll(0, scrollY, 0, (int) (infoForPosition(this.mCurItem).offset * ((float) i)), this.mScroller.getDuration() - this.mScroller.timePassed());
        }
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        ViewGroup viewGroup = this;
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollY = getScrollY();
        int i7 = paddingRight;
        int i8 = 0;
        paddingRight = paddingLeft;
        for (paddingLeft = 0; paddingLeft < childCount; paddingLeft++) {
            View childAt = getChildAt(paddingLeft);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.isDecor) {
                    int i9 = layoutParams.gravity;
                    int i10 = i9 & 7;
                    i9 &= 112;
                    if (i10 == 1) {
                        i10 = Math.max((i5 - childAt.getMeasuredWidth()) / 2, paddingRight);
                    } else if (i10 == 3) {
                        i10 = paddingRight;
                        paddingRight = childAt.getMeasuredWidth() + paddingRight;
                    } else if (i10 != 5) {
                        i10 = paddingRight;
                    } else {
                        i10 = (i5 - i7) - childAt.getMeasuredWidth();
                        i7 += childAt.getMeasuredWidth();
                    }
                    if (i9 == 16) {
                        i9 = Math.max((i6 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    } else if (i9 == 48) {
                        i9 = paddingTop;
                        paddingTop = childAt.getMeasuredHeight() + paddingTop;
                    } else if (i9 != 80) {
                        i9 = paddingTop;
                    } else {
                        i9 = (i6 - paddingBottom) - childAt.getMeasuredHeight();
                        paddingBottom += childAt.getMeasuredHeight();
                    }
                    i9 += scrollY;
                    childAt.layout(i10, i9, childAt.getMeasuredWidth() + i10, i9 + childAt.getMeasuredHeight());
                    i8++;
                }
            }
        }
        i6 = (i6 - paddingTop) - paddingBottom;
        for (paddingLeft = 0; paddingLeft < childCount; paddingLeft++) {
            View childAt2 = getChildAt(paddingLeft);
            if (childAt2.getVisibility() != 8) {
                LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                if (!layoutParams2.isDecor) {
                    ItemInfo infoForChild = infoForChild(childAt2);
                    if (infoForChild != null) {
                        float f = (float) i6;
                        int i11 = ((int) (infoForChild.offset * f)) + paddingTop;
                        if (layoutParams2.needsMeasure) {
                            layoutParams2.needsMeasure = false;
                            childAt2.measure(MeasureSpec.makeMeasureSpec((i5 - paddingRight) - i7, 1073741824), MeasureSpec.makeMeasureSpec((int) (f * layoutParams2.heightFactor), 1073741824));
                        }
                        childAt2.layout(paddingRight, i11, childAt2.getMeasuredWidth() + paddingRight, childAt2.getMeasuredHeight() + i11);
                    }
                }
            }
        }
        viewGroup.mLeftPageBounds = paddingRight;
        viewGroup.mRightPageBounds = i5 - i7;
        viewGroup.mDecorChildCount = i8;
        if (viewGroup.mFirstLayout) {
            z2 = false;
            scrollToItem(viewGroup.mCurItem, false, 0, false);
        } else {
            z2 = false;
        }
        viewGroup.mFirstLayout = z2;
    }

    public void computeScroll() {
        if (this.mScroller.isFinished() || !this.mScroller.computeScrollOffset()) {
            completeScroll(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.mScroller.getCurrX();
        int currY = this.mScroller.getCurrY();
        if (!(scrollX == currX && scrollY == currY)) {
            scrollTo(currX, currY);
            if (!pageScrolled(currY)) {
                this.mScroller.abortAnimation();
                scrollTo(currX, 0);
            }
        }
        ViewCompat.postInvalidateOnAnimation(this);
    }

    private boolean pageScrolled(int i) {
        String str = "onPageScrolled did not call superclass implementation";
        if (this.mItems.size() == 0) {
            this.mCalledSuper = false;
            onPageScrolled(0, 0, 0);
            if (this.mCalledSuper != 0) {
                return false;
            }
            throw new IllegalStateException(str);
        }
        ItemInfo infoForCurrentScrollPosition = infoForCurrentScrollPosition();
        int clientHeight = getClientHeight();
        int i2 = this.mPageMargin;
        int i3 = clientHeight + i2;
        float f = (float) clientHeight;
        float f2 = ((float) i2) / f;
        int i4 = infoForCurrentScrollPosition.position;
        i = ((((float) i) / f) - infoForCurrentScrollPosition.offset) / (infoForCurrentScrollPosition.heightFactor + f2);
        int i5 = (int) (((float) i3) * i);
        this.mCalledSuper = false;
        onPageScrolled(i4, i, i5);
        if (this.mCalledSuper != 0) {
            return true;
        }
        throw new IllegalStateException(str);
    }

    protected void onPageScrolled(int i, float f, int i2) {
        if (this.mDecorChildCount > 0) {
            int scrollY = getScrollY();
            int paddingTop = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            int height = getHeight();
            int childCount = getChildCount();
            int i3 = paddingBottom;
            paddingBottom = paddingTop;
            for (paddingTop = 0; paddingTop < childCount; paddingTop++) {
                View childAt = getChildAt(paddingTop);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.isDecor) {
                    int i4 = layoutParams.gravity & 112;
                    if (i4 != 16) {
                        if (i4 == 48) {
                            i4 = childAt.getHeight() + paddingBottom;
                        } else if (i4 != 80) {
                            i4 = paddingBottom;
                        } else {
                            i4 = (height - i3) - childAt.getMeasuredHeight();
                            i3 += childAt.getMeasuredHeight();
                        }
                        paddingBottom = (paddingBottom + scrollY) - childAt.getTop();
                        if (paddingBottom != 0) {
                            childAt.offsetTopAndBottom(paddingBottom);
                        }
                        paddingBottom = i4;
                    } else {
                        i4 = Math.max((height - childAt.getMeasuredHeight()) / 2, paddingBottom);
                    }
                    int i5 = i4;
                    i4 = paddingBottom;
                    paddingBottom = i5;
                    paddingBottom = (paddingBottom + scrollY) - childAt.getTop();
                    if (paddingBottom != 0) {
                        childAt.offsetTopAndBottom(paddingBottom);
                    }
                    paddingBottom = i4;
                }
            }
        }
        OnPageChangeListener onPageChangeListener = this.mOnPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(i, f, i2);
        }
        onPageChangeListener = this.mInternalPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(i, f, i2);
        }
        if (this.mPageTransformer != 0) {
            i = getScrollY();
            int childCount2 = getChildCount();
            for (int i6 = 0; i6 < childCount2; i6++) {
                i2 = getChildAt(i6);
                if (!((LayoutParams) i2.getLayoutParams()).isDecor) {
                    this.mPageTransformer.transformPage(i2, ((float) (i2.getTop() - i)) / ((float) getClientHeight()));
                }
            }
        }
        this.mCalledSuper = true;
    }

    private void completeScroll(boolean z) {
        Object obj = this.mScrollState == 2 ? 1 : null;
        if (obj != null) {
            setScrollingCacheEnabled(false);
            this.mScroller.abortAnimation();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.mScroller.getCurrX();
            int currY = this.mScroller.getCurrY();
            if (!(scrollX == currX && scrollY == currY)) {
                scrollTo(currX, currY);
            }
        }
        this.mPopulatePending = false;
        Object obj2 = obj;
        for (int i = 0; i < this.mItems.size(); i++) {
            ItemInfo itemInfo = (ItemInfo) this.mItems.get(i);
            if (itemInfo.scrolling) {
                itemInfo.scrolling = false;
                obj2 = 1;
            }
        }
        if (obj2 == null) {
            return;
        }
        if (z) {
            ViewCompat.postOnAnimation(this, this.mEndScrollRunnable);
        } else {
            this.mEndScrollRunnable.run();
        }
    }

    private boolean isGutterDrag(float f, float f2) {
        return (f < ((float) this.mGutterSize) && f2 > 0.0f) || (f > ((float) (getHeight() - this.mGutterSize)) && f2 < 0.0f);
    }

    private void enableLayers(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ViewCompat.setLayerType(getChildAt(i), z ? 2 : 0, null);
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        VerticalViewPager verticalViewPager = this;
        MotionEvent motionEvent2 = motionEvent;
        int action = motionEvent.getAction() & 255;
        if (action != 3) {
            if (action != 1) {
                if (action != 0) {
                    if (verticalViewPager.mIsBeingDragged) {
                        return true;
                    }
                    if (verticalViewPager.mIsUnableToDrag) {
                        return false;
                    }
                }
                if (action == 0) {
                    float x = motionEvent.getX();
                    verticalViewPager.mInitialMotionX = x;
                    verticalViewPager.mLastMotionX = x;
                    x = motionEvent.getY();
                    verticalViewPager.mInitialMotionY = x;
                    verticalViewPager.mLastMotionY = x;
                    verticalViewPager.mActivePointerId = MotionEventCompat.getPointerId(motionEvent2, 0);
                    verticalViewPager.mIsUnableToDrag = false;
                    verticalViewPager.mScroller.computeScrollOffset();
                    if (verticalViewPager.mScrollState != 2 || Math.abs(verticalViewPager.mScroller.getFinalY() - verticalViewPager.mScroller.getCurrY()) <= verticalViewPager.mCloseEnough) {
                        completeScroll(false);
                        verticalViewPager.mIsBeingDragged = false;
                    } else {
                        verticalViewPager.mScroller.abortAnimation();
                        verticalViewPager.mPopulatePending = false;
                        populate();
                        verticalViewPager.mIsBeingDragged = true;
                        requestParentDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                    }
                } else if (action == 2) {
                    action = verticalViewPager.mActivePointerId;
                    if (action != -1) {
                        action = MotionEventCompat.findPointerIndex(motionEvent2, action);
                        float y = MotionEventCompat.getY(motionEvent2, action);
                        float f = y - verticalViewPager.mLastMotionY;
                        float abs = Math.abs(f);
                        float x2 = MotionEventCompat.getX(motionEvent2, action);
                        float abs2 = Math.abs(x2 - verticalViewPager.mInitialMotionX);
                        if (f == 0.0f || isGutterDrag(verticalViewPager.mLastMotionY, f) || !canScroll(this, false, (int) f, (int) x2, (int) y)) {
                            if (abs > ((float) verticalViewPager.mTouchSlop) && abs * 0.5f > abs2) {
                                verticalViewPager.mIsBeingDragged = true;
                                requestParentDisallowInterceptTouchEvent(true);
                                setScrollState(1);
                                verticalViewPager.mLastMotionY = f > 0.0f ? verticalViewPager.mInitialMotionY + ((float) verticalViewPager.mTouchSlop) : verticalViewPager.mInitialMotionY - ((float) verticalViewPager.mTouchSlop);
                                verticalViewPager.mLastMotionX = x2;
                                setScrollingCacheEnabled(true);
                            } else if (abs2 > ((float) verticalViewPager.mTouchSlop)) {
                                verticalViewPager.mIsUnableToDrag = true;
                            }
                            if (verticalViewPager.mIsBeingDragged && performDrag(y)) {
                                ViewCompat.postInvalidateOnAnimation(this);
                            }
                        } else {
                            verticalViewPager.mLastMotionX = x2;
                            verticalViewPager.mLastMotionY = y;
                            verticalViewPager.mIsUnableToDrag = true;
                            return false;
                        }
                    }
                } else if (action == 6) {
                    onSecondaryPointerUp(motionEvent);
                }
                if (verticalViewPager.mVelocityTracker == null) {
                    verticalViewPager.mVelocityTracker = VelocityTracker.obtain();
                }
                verticalViewPager.mVelocityTracker.addMovement(motionEvent2);
                return verticalViewPager.mIsBeingDragged;
            }
        }
        verticalViewPager.mIsBeingDragged = false;
        verticalViewPager.mIsUnableToDrag = false;
        verticalViewPager.mActivePointerId = -1;
        VelocityTracker velocityTracker = verticalViewPager.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            verticalViewPager.mVelocityTracker = null;
        }
        return false;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mFakeDragging) {
            return true;
        }
        boolean z = false;
        if (motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) {
            return false;
        }
        PagerAdapter pagerAdapter = this.mAdapter;
        if (pagerAdapter != null) {
            if (pagerAdapter.getCount() != 0) {
                if (this.mVelocityTracker == null) {
                    this.mVelocityTracker = VelocityTracker.obtain();
                }
                this.mVelocityTracker.addMovement(motionEvent);
                int action = motionEvent.getAction() & 255;
                float x;
                if (action != 0) {
                    if (action != 1) {
                        if (action == 2) {
                            if (!this.mIsBeingDragged) {
                                action = MotionEventCompat.findPointerIndex(motionEvent, this.mActivePointerId);
                                float y = MotionEventCompat.getY(motionEvent, action);
                                float abs = Math.abs(y - this.mLastMotionY);
                                x = MotionEventCompat.getX(motionEvent, action);
                                float abs2 = Math.abs(x - this.mLastMotionX);
                                if (abs > ((float) this.mTouchSlop) && abs > abs2) {
                                    this.mIsBeingDragged = true;
                                    requestParentDisallowInterceptTouchEvent(true);
                                    abs = this.mInitialMotionY;
                                    this.mLastMotionY = y - abs > 0.0f ? abs + ((float) this.mTouchSlop) : abs - ((float) this.mTouchSlop);
                                    this.mLastMotionX = x;
                                    setScrollState(1);
                                    setScrollingCacheEnabled(true);
                                    ViewParent parent = getParent();
                                    if (parent != null) {
                                        parent.requestDisallowInterceptTouchEvent(true);
                                    }
                                }
                            }
                            if (this.mIsBeingDragged) {
                                z = false | performDrag(MotionEventCompat.getY(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.mActivePointerId)));
                            }
                        } else if (action != 3) {
                            if (action == 5) {
                                action = MotionEventCompat.getActionIndex(motionEvent);
                                this.mLastMotionY = MotionEventCompat.getY(motionEvent, action);
                                this.mActivePointerId = MotionEventCompat.getPointerId(motionEvent, action);
                            } else if (action == 6) {
                                onSecondaryPointerUp(motionEvent);
                                this.mLastMotionY = MotionEventCompat.getY(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.mActivePointerId));
                            }
                        } else if (this.mIsBeingDragged != null) {
                            scrollToItem(this.mCurItem, true, 0, false);
                            this.mActivePointerId = -1;
                            endDrag();
                            motionEvent = this.mTopEdge.onRelease();
                            action = this.mBottomEdge.onRelease();
                        }
                    } else if (this.mIsBeingDragged) {
                        VelocityTracker velocityTracker = this.mVelocityTracker;
                        velocityTracker.computeCurrentVelocity(1000, (float) this.mMaximumVelocity);
                        action = (int) VelocityTrackerCompat.getYVelocity(velocityTracker, this.mActivePointerId);
                        this.mPopulatePending = true;
                        int clientHeight = getClientHeight();
                        int scrollY = getScrollY();
                        ItemInfo infoForCurrentScrollPosition = infoForCurrentScrollPosition();
                        setCurrentItemInternal(determineTargetPage(infoForCurrentScrollPosition.position, ((((float) scrollY) / ((float) clientHeight)) - infoForCurrentScrollPosition.offset) / infoForCurrentScrollPosition.heightFactor, action, (int) (MotionEventCompat.getY(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.mActivePointerId)) - this.mInitialMotionY)), true, true, action);
                        this.mActivePointerId = -1;
                        endDrag();
                        motionEvent = this.mTopEdge.onRelease();
                        action = this.mBottomEdge.onRelease();
                    }
                    z = motionEvent | action;
                } else {
                    this.mScroller.abortAnimation();
                    this.mPopulatePending = false;
                    populate();
                    x = motionEvent.getX();
                    this.mInitialMotionX = x;
                    this.mLastMotionX = x;
                    x = motionEvent.getY();
                    this.mInitialMotionY = x;
                    this.mLastMotionY = x;
                    this.mActivePointerId = MotionEventCompat.getPointerId(motionEvent, 0);
                }
                if (z) {
                    ViewCompat.postInvalidateOnAnimation(this);
                }
                return true;
            }
        }
        return false;
    }

    private void requestParentDisallowInterceptTouchEvent(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    private boolean performDrag(float f) {
        Object obj;
        float f2 = this.mLastMotionY - f;
        this.mLastMotionY = f;
        f = ((float) getScrollY()) + f2;
        f2 = (float) getClientHeight();
        float f3 = this.mFirstOffset * f2;
        float f4 = this.mLastOffset * f2;
        boolean z = false;
        ItemInfo itemInfo = (ItemInfo) this.mItems.get(0);
        ArrayList arrayList = this.mItems;
        int i = 1;
        ItemInfo itemInfo2 = (ItemInfo) arrayList.get(arrayList.size() - 1);
        if (itemInfo.position != 0) {
            f3 = itemInfo.offset * f2;
            obj = null;
        } else {
            obj = 1;
        }
        if (itemInfo2.position != this.mAdapter.getCount() - 1) {
            f4 = itemInfo2.offset * f2;
            i = 0;
        }
        if (f < f3) {
            if (obj != null) {
                z = this.mTopEdge.onPull(Math.abs(f3 - f) / f2);
            }
            f = f3;
        } else if (f > f4) {
            if (i != 0) {
                z = this.mBottomEdge.onPull(Math.abs(f - f4) / f2);
            }
            f = f4;
        }
        int i2 = (int) f;
        this.mLastMotionX += f - ((float) i2);
        scrollTo(getScrollX(), i2);
        pageScrolled(i2);
        return z;
    }

    private ItemInfo infoForCurrentScrollPosition() {
        int clientHeight = getClientHeight();
        float scrollY = clientHeight > 0 ? ((float) getScrollY()) / ((float) clientHeight) : 0.0f;
        float f = clientHeight > 0 ? ((float) this.mPageMargin) / ((float) clientHeight) : 0.0f;
        ItemInfo itemInfo = null;
        int i = 0;
        Object obj = 1;
        int i2 = -1;
        float f2 = 0.0f;
        float f3 = 0.0f;
        while (i < this.mItems.size()) {
            ItemInfo itemInfo2 = (ItemInfo) this.mItems.get(i);
            if (obj == null) {
                i2++;
                if (itemInfo2.position != i2) {
                    itemInfo2 = this.mTempItem;
                    itemInfo2.offset = (f2 + f3) + f;
                    itemInfo2.position = i2;
                    itemInfo2.heightFactor = this.mAdapter.getPageWidth(itemInfo2.position);
                    i--;
                }
            }
            f2 = itemInfo2.offset;
            float f4 = (itemInfo2.heightFactor + f2) + f;
            if (obj == null) {
                if (scrollY < f2) {
                    return itemInfo;
                }
            }
            if (scrollY >= f4) {
                if (i != this.mItems.size() - 1) {
                    i2 = itemInfo2.position;
                    f3 = itemInfo2.heightFactor;
                    i++;
                    itemInfo = itemInfo2;
                    obj = null;
                }
            }
            return itemInfo2;
        }
        return itemInfo;
    }

    private int determineTargetPage(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.mFlingDistance || Math.abs(i2) <= this.mMinimumVelocity) {
            i = (int) ((((float) i) + f) + (i >= this.mCurItem ? 1053609165 : 1058642330));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.mItems.size() <= null) {
            return i;
        }
        ItemInfo itemInfo = (ItemInfo) this.mItems.get(0);
        i2 = this.mItems;
        return Math.max(itemInfo.position, Math.min(i, ((ItemInfo) i2.get(i2.size() - 1)).position));
    }

    public void draw(Canvas canvas) {
        super.draw(canvas);
        int overScrollMode = ViewCompat.getOverScrollMode(this);
        int i = 0;
        if (overScrollMode != 0) {
            if (overScrollMode == 1) {
                PagerAdapter pagerAdapter = this.mAdapter;
                if (pagerAdapter != null && pagerAdapter.getCount() > 1) {
                }
            }
            this.mTopEdge.finish();
            this.mBottomEdge.finish();
            if (i != 0) {
                ViewCompat.postInvalidateOnAnimation(this);
            }
        }
        if (!this.mTopEdge.isFinished()) {
            overScrollMode = canvas.save();
            int height = getHeight();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            canvas.translate((float) getPaddingLeft(), this.mFirstOffset * ((float) height));
            this.mTopEdge.setSize(width, height);
            i = 0 | this.mTopEdge.draw(canvas);
            canvas.restoreToCount(overScrollMode);
        }
        if (!this.mBottomEdge.isFinished()) {
            overScrollMode = canvas.save();
            height = getHeight();
            width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            canvas.rotate(180.0f);
            canvas.translate((float) ((-width) - getPaddingLeft()), (-(this.mLastOffset + 1.0f)) * ((float) height));
            this.mBottomEdge.setSize(width, height);
            i |= this.mBottomEdge.draw(canvas);
            canvas.restoreToCount(overScrollMode);
        }
        if (i != 0) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mPageMargin > 0 && r0.mMarginDrawable != null && r0.mItems.size() > 0 && r0.mAdapter != null) {
            int scrollY = getScrollY();
            int height = getHeight();
            float f = (float) height;
            float f2 = ((float) r0.mPageMargin) / f;
            int i = 0;
            ItemInfo itemInfo = (ItemInfo) r0.mItems.get(0);
            float f3 = itemInfo.offset;
            int size = r0.mItems.size();
            int i2 = itemInfo.position;
            int i3 = ((ItemInfo) r0.mItems.get(size - 1)).position;
            while (i2 < i3) {
                float f4;
                float f5;
                while (i2 > itemInfo.position && i < size) {
                    i++;
                    itemInfo = (ItemInfo) r0.mItems.get(i);
                }
                float f6;
                if (i2 == itemInfo.position) {
                    f3 = itemInfo.offset;
                    f6 = itemInfo.heightFactor;
                    f4 = (f3 + f6) * f;
                    f3 = (f3 + f6) + f2;
                } else {
                    f6 = r0.mAdapter.getPageWidth(i2);
                    f4 = (f3 + f6) * f;
                    f3 += f6 + f2;
                }
                int i4 = r0.mPageMargin;
                if (((float) i4) + f4 > ((float) scrollY)) {
                    f5 = f2;
                    r0.mMarginDrawable.setBounds(r0.mLeftPageBounds, (int) f4, r0.mRightPageBounds, (int) ((((float) i4) + f4) + 0.5f));
                    r0.mMarginDrawable.draw(canvas);
                } else {
                    Canvas canvas2 = canvas;
                    f5 = f2;
                }
                if (f4 <= ((float) (scrollY + height))) {
                    i2++;
                    f2 = f5;
                } else {
                    return;
                }
            }
        }
    }

    public boolean beginFakeDrag() {
        if (this.mIsBeingDragged) {
            return false;
        }
        this.mFakeDragging = true;
        setScrollState(1);
        this.mLastMotionY = 0.0f;
        this.mInitialMotionY = 0.0f;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
        this.mVelocityTracker.addMovement(obtain);
        obtain.recycle();
        this.mFakeDragBeginTime = uptimeMillis;
        return true;
    }

    public void endFakeDrag() {
        if (this.mFakeDragging) {
            VelocityTracker velocityTracker = this.mVelocityTracker;
            velocityTracker.computeCurrentVelocity(1000, (float) this.mMaximumVelocity);
            int yVelocity = (int) VelocityTrackerCompat.getYVelocity(velocityTracker, this.mActivePointerId);
            this.mPopulatePending = true;
            int clientHeight = getClientHeight();
            int scrollY = getScrollY();
            ItemInfo infoForCurrentScrollPosition = infoForCurrentScrollPosition();
            setCurrentItemInternal(determineTargetPage(infoForCurrentScrollPosition.position, ((((float) scrollY) / ((float) clientHeight)) - infoForCurrentScrollPosition.offset) / infoForCurrentScrollPosition.heightFactor, yVelocity, (int) (this.mLastMotionY - this.mInitialMotionY)), true, true, yVelocity);
            endDrag();
            this.mFakeDragging = false;
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    public void fakeDragBy(float f) {
        if (this.mFakeDragging) {
            this.mLastMotionY += f;
            float scrollY = ((float) getScrollY()) - f;
            f = (float) getClientHeight();
            float f2 = this.mFirstOffset * f;
            float f3 = this.mLastOffset * f;
            ItemInfo itemInfo = (ItemInfo) this.mItems.get(0);
            ArrayList arrayList = this.mItems;
            ItemInfo itemInfo2 = (ItemInfo) arrayList.get(arrayList.size() - 1);
            if (itemInfo.position != 0) {
                f2 = itemInfo.offset * f;
            }
            if (itemInfo2.position != this.mAdapter.getCount() - 1) {
                f3 = itemInfo2.offset * f;
            }
            if (scrollY < f2) {
                scrollY = f2;
            } else if (scrollY > f3) {
                scrollY = f3;
            }
            int i = (int) scrollY;
            this.mLastMotionY += scrollY - ((float) i);
            scrollTo(getScrollX(), i);
            pageScrolled(i);
            f = MotionEvent.obtain(this.mFakeDragBeginTime, SystemClock.uptimeMillis(), 2, 0.0f, this.mLastMotionY, 0);
            this.mVelocityTracker.addMovement(f);
            f.recycle();
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    public boolean isFakeDragging() {
        return this.mFakeDragging;
    }

    private void onSecondaryPointerUp(MotionEvent motionEvent) {
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.mActivePointerId) {
            actionIndex = actionIndex == 0 ? 1 : 0;
            this.mLastMotionY = MotionEventCompat.getY(motionEvent, actionIndex);
            this.mActivePointerId = MotionEventCompat.getPointerId(motionEvent, actionIndex);
            motionEvent = this.mVelocityTracker;
            if (motionEvent != null) {
                motionEvent.clear();
            }
        }
    }

    private void endDrag() {
        this.mIsBeingDragged = false;
        this.mIsUnableToDrag = false;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.mScrollingCacheEnabled != z) {
            this.mScrollingCacheEnabled = z;
        }
    }

    public boolean internalCanScrollVertically(int i) {
        boolean z = false;
        if (this.mAdapter == null) {
            return false;
        }
        int clientHeight = getClientHeight();
        int scrollY = getScrollY();
        if (i < 0) {
            if (scrollY > ((int) (((float) clientHeight) * this.mFirstOffset))) {
                z = true;
            }
            return z;
        }
        if (i > 0 && scrollY < ((int) (((float) clientHeight) * this.mLastOffset))) {
            z = true;
        }
        return z;
    }

    protected boolean canScroll(View view, boolean z, int i, int i2, int i3) {
        VerticalViewPager verticalViewPager = this;
        View view2 = view;
        int i4 = i2;
        int i5 = i3;
        boolean z2 = false;
        if (view2 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view2;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                int i6;
                int i7;
                View childAt = viewGroup.getChildAt(childCount);
                if ((childAt instanceof LYControlWindowView) && childAt.getVisibility() == 0) {
                    childAt.getLocationOnScreen(verticalViewPager.location);
                    int[] iArr = verticalViewPager.location;
                    i6 = iArr[0];
                    i7 = iArr[1];
                    int measuredWidth = childAt.getMeasuredWidth() + i6;
                    int measuredHeight = childAt.getMeasuredHeight() + i7;
                    if (i5 >= i7 && i5 <= measuredHeight && i4 >= i6 && i4 <= measuredWidth) {
                        return true;
                    }
                }
                i7 = i5 + scrollY;
                if (i7 >= childAt.getTop() && i7 < childAt.getBottom()) {
                    i6 = i4 + scrollX;
                    if (i6 >= childAt.getLeft() && i6 < childAt.getRight()) {
                        if (canScroll(childAt, true, i, i6 - childAt.getLeft(), i7 - childAt.getTop())) {
                            return true;
                        }
                    }
                }
            }
        }
        if (z && ViewCompat.canScrollVertically(view2, -i)) {
            z2 = true;
        }
        return z2;
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (executeKeyEvent(keyEvent) == null) {
                return null;
            }
        }
        return true;
    }

    public boolean executeKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                return arrowScroll(17);
            }
            if (keyCode == 22) {
                return arrowScroll(66);
            }
            if (keyCode == 61) {
                if (VERSION.SDK_INT >= 11) {
                    if (keyEvent.hasNoModifiers()) {
                        return arrowScroll(2);
                    }
                    if (keyEvent.hasModifiers(1) != null) {
                        return arrowScroll(1);
                    }
                }
            }
        }
        return null;
    }

    public boolean arrowScroll(int i) {
        View findFocus = findFocus();
        boolean z = false;
        View view = null;
        if (findFocus != this) {
            if (findFocus != null) {
                Object obj;
                for (VerticalViewPager parent = findFocus.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                    if (parent == this) {
                        obj = 1;
                        break;
                    }
                }
                obj = null;
                if (obj == null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(findFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = findFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        stringBuilder.append(" => ");
                        stringBuilder.append(parent2.getClass().getSimpleName());
                    }
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("arrowScroll tried to find focus based on non-child current focused view ");
                    stringBuilder2.append(stringBuilder.toString());
                    Log.e(TAG, stringBuilder2.toString());
                }
            }
            view = findFocus;
        }
        findFocus = FocusFinder.getInstance().findNextFocus(this, view, i);
        if (findFocus == null || findFocus == view) {
            if (i != 33) {
                if (i != 1) {
                    if (i == 130 || i == 2) {
                        z = pageDown();
                    }
                }
            }
            z = pageUp();
        } else {
            boolean requestFocus;
            int i2;
            int i3;
            if (i == 33) {
                i2 = getChildRectInPagerCoordinates(this.mTempRect, findFocus).top;
                i3 = getChildRectInPagerCoordinates(this.mTempRect, view).top;
                if (view == null || i2 < i3) {
                    requestFocus = findFocus.requestFocus();
                } else {
                    requestFocus = pageUp();
                }
            } else if (i == 130) {
                i2 = getChildRectInPagerCoordinates(this.mTempRect, findFocus).bottom;
                i3 = getChildRectInPagerCoordinates(this.mTempRect, view).bottom;
                if (view == null || i2 > i3) {
                    requestFocus = findFocus.requestFocus();
                } else {
                    requestFocus = pageDown();
                }
            }
            z = requestFocus;
        }
        if (z) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return z;
    }

    private Rect getChildRectInPagerCoordinates(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        view = view.getParent();
        while ((view instanceof ViewGroup) && view != this) {
            ViewGroup viewGroup = (ViewGroup) view;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            view = viewGroup.getParent();
        }
        return rect;
    }

    boolean pageUp() {
        int i = this.mCurItem;
        if (i <= 0) {
            return false;
        }
        setCurrentItem(i - 1, true);
        return true;
    }

    boolean pageDown() {
        PagerAdapter pagerAdapter = this.mAdapter;
        if (pagerAdapter == null || this.mCurItem >= pagerAdapter.getCount() - 1) {
            return false;
        }
        setCurrentItem(this.mCurItem + 1, true);
        return true;
    }

    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0) {
                    ItemInfo infoForChild = infoForChild(childAt);
                    if (infoForChild != null && infoForChild.position == this.mCurItem) {
                        childAt.addFocusables(arrayList, i, i2);
                    }
                }
            }
        }
        if ((descendantFocusability == 262144 && size != arrayList.size()) || isFocusable() == 0) {
            return;
        }
        if (!(((i2 & 1) == 1 && isInTouchMode() != 0 && isFocusableInTouchMode() == 0) || arrayList == null)) {
            arrayList.add(this);
        }
    }

    public void addTouchables(ArrayList<View> arrayList) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0) {
                ItemInfo infoForChild = infoForChild(childAt);
                if (infoForChild != null && infoForChild.position == this.mCurItem) {
                    childAt.addTouchables(arrayList);
                }
            }
        }
    }

    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int childCount = getChildCount();
        int i3 = -1;
        if ((i & 2) != 0) {
            i3 = childCount;
            childCount = 0;
            i2 = 1;
        } else {
            childCount--;
            i2 = -1;
        }
        while (childCount != i3) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() == 0) {
                ItemInfo infoForChild = infoForChild(childAt);
                if (infoForChild != null && infoForChild.position == this.mCurItem && childAt.requestFocus(i, rect)) {
                    return true;
                }
            }
            childCount += i2;
        }
        return false;
    }

    @SuppressLint({"WrongConstant"})
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0) {
                ItemInfo infoForChild = infoForChild(childAt);
                if (infoForChild != null && infoForChild.position == this.mCurItem && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                    return true;
                }
            }
        }
        return false;
    }

    protected android.view.ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    protected android.view.ViewGroup.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    protected boolean checkLayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        return (!(layoutParams instanceof LayoutParams) || super.checkLayoutParams(layoutParams) == null) ? null : true;
    }

    public android.view.ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }
}
