package androidx.viewpager.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.core.content.C0464b;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p006b.p028g.p038l.AbstractC1152q;
import p006b.p028g.p038l.C1091a;
import p006b.p028g.p038l.C1110e0;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.C1124c;
import p006b.p042i.p043a.AbstractC1179a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class ViewPager extends ViewGroup {
    private static final int CLOSE_ENOUGH = 2;
    private static final boolean DEBUG = false;
    private static final int DEFAULT_GUTTER_SIZE = 16;
    private static final int DEFAULT_OFFSCREEN_PAGES = 1;
    private static final int DRAW_ORDER_DEFAULT = 0;
    private static final int DRAW_ORDER_FORWARD = 1;
    private static final int DRAW_ORDER_REVERSE = 2;
    private static final int INVALID_POINTER = -1;
    private static final int MAX_SETTLE_DURATION = 600;
    private static final int MIN_DISTANCE_FOR_FLING = 25;
    private static final int MIN_FLING_VELOCITY = 400;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    private static final String TAG = "ViewPager";
    private static final boolean USE_CACHE = false;
    AbstractC0842a mAdapter;
    private List<AbstractC0834i> mAdapterChangeListeners;
    private int mBottomPageBounds;
    private boolean mCalledSuper;
    private int mChildHeightMeasureSpec;
    private int mChildWidthMeasureSpec;
    private int mCloseEnough;
    int mCurItem;
    private int mDecorChildCount;
    private int mDefaultGutterSize;
    private int mDrawingOrder;
    private ArrayList<View> mDrawingOrderedChildren;
    private int mExpectedAdapterCount;
    private long mFakeDragBeginTime;
    private boolean mFakeDragging;
    private int mFlingDistance;
    private int mGutterSize;
    private boolean mInLayout;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private AbstractC0835j mInternalPageChangeListener;
    private boolean mIsBeingDragged;
    private boolean mIsScrollStarted;
    private boolean mIsUnableToDrag;
    private float mLastMotionX;
    private float mLastMotionY;
    private EdgeEffect mLeftEdge;
    private Drawable mMarginDrawable;
    private int mMaximumVelocity;
    private int mMinimumVelocity;
    private C0837l mObserver;
    private AbstractC0835j mOnPageChangeListener;
    private List<AbstractC0835j> mOnPageChangeListeners;
    private int mPageMargin;
    private AbstractC0836k mPageTransformer;
    private int mPageTransformerLayerType;
    private boolean mPopulatePending;
    private EdgeEffect mRightEdge;
    private Scroller mScroller;
    private boolean mScrollingCacheEnabled;
    private int mTopPageBounds;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    static final int[] LAYOUT_ATTRS = {16842931};
    private static final Comparator<C0831f> COMPARATOR = new C0826a();
    private static final Interpolator sInterpolator = new animationInterpolatorC0827b();
    private static final C0841o sPositionComparator = new C0841o();
    private final ArrayList<C0831f> mItems = new ArrayList<>();
    private final C0831f mTempItem = new C0831f();
    private final Rect mTempRect = new Rect();
    private int mRestoredCurItem = -1;
    private Parcelable mRestoredAdapterState = null;
    private ClassLoader mRestoredClassLoader = null;
    private float mFirstOffset = -3.4028235E38f;
    private float mLastOffset = Float.MAX_VALUE;
    private int mOffscreenPageLimit = 1;
    private int mActivePointerId = -1;
    private boolean mFirstLayout = true;
    private boolean mNeedCalculatePageOffsets = false;
    private final Runnable mEndScrollRunnable = new RunnableC0828c();
    private int mScrollState = 0;

    /* renamed from: androidx.viewpager.widget.ViewPager$a */
    /* loaded from: classes.dex */
    static class C0826a implements Comparator<C0831f> {
        C0826a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C0831f c0831f, C0831f c0831f2) {
            return c0831f.f4114b - c0831f2.f4114b;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$b */
    /* loaded from: classes.dex */
    static class animationInterpolatorC0827b implements Interpolator {
        animationInterpolatorC0827b() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.viewpager.widget.ViewPager$c */
    /* loaded from: classes.dex */
    public class RunnableC0828c implements Runnable {
        RunnableC0828c() {
            ViewPager.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager.this.populate();
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$d */
    /* loaded from: classes.dex */
    public class C0829d implements AbstractC1152q {

        /* renamed from: a */
        private final Rect f4111a = new Rect();

        C0829d() {
            ViewPager.this = r1;
        }

        @Override // p006b.p028g.p038l.AbstractC1152q
        /* renamed from: a */
        public C1110e0 mo9903a(View view, C1110e0 c1110e0) {
            C1110e0 m22602Z = C1158w.m22602Z(view, c1110e0);
            if (m22602Z.m22829m()) {
                return m22602Z;
            }
            Rect rect = this.f4111a;
            rect.left = m22602Z.m22836f();
            rect.top = m22602Z.m22834h();
            rect.right = m22602Z.m22835g();
            rect.bottom = m22602Z.m22837e();
            int childCount = ViewPager.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                C1110e0 m22587h = C1158w.m22587h(ViewPager.this.getChildAt(i), m22602Z);
                rect.left = Math.min(m22587h.m22836f(), rect.left);
                rect.top = Math.min(m22587h.m22834h(), rect.top);
                rect.right = Math.min(m22587h.m22835g(), rect.right);
                rect.bottom = Math.min(m22587h.m22837e(), rect.bottom);
            }
            return m22602Z.m22828n(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    /* renamed from: androidx.viewpager.widget.ViewPager$e */
    /* loaded from: classes.dex */
    public @interface AbstractC0830e {
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$f */
    /* loaded from: classes.dex */
    public static class C0831f {

        /* renamed from: a */
        Object f4113a;

        /* renamed from: b */
        int f4114b;

        /* renamed from: c */
        boolean f4115c;

        /* renamed from: d */
        float f4116d;

        /* renamed from: e */
        float f4117e;

        C0831f() {
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$g */
    /* loaded from: classes.dex */
    public static class C0832g extends ViewGroup.LayoutParams {

        /* renamed from: a */
        public boolean f4118a;

        /* renamed from: b */
        public int f4119b;

        /* renamed from: c */
        float f4120c = 0.0f;

        /* renamed from: d */
        boolean f4121d;

        /* renamed from: e */
        int f4122e;

        /* renamed from: f */
        int f4123f;

        public C0832g() {
            super(-1, -1);
        }

        public C0832g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.LAYOUT_ATTRS);
            this.f4119b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$h */
    /* loaded from: classes.dex */
    public class C0833h extends C1091a {
        C0833h() {
            ViewPager.this = r1;
        }

        /* renamed from: n */
        private boolean m23891n() {
            AbstractC0842a abstractC0842a = ViewPager.this.mAdapter;
            return abstractC0842a != null && abstractC0842a.mo4974e() > 1;
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: f */
        public void mo10394f(View view, AccessibilityEvent accessibilityEvent) {
            AbstractC0842a abstractC0842a;
            super.mo10394f(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(m23891n());
            if (accessibilityEvent.getEventType() != 4096 || (abstractC0842a = ViewPager.this.mAdapter) == null) {
                return;
            }
            accessibilityEvent.setItemCount(abstractC0842a.mo4974e());
            accessibilityEvent.setFromIndex(ViewPager.this.mCurItem);
            accessibilityEvent.setToIndex(ViewPager.this.mCurItem);
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: g */
        public void mo9474g(View view, C1124c c1124c) {
            super.mo9474g(view, c1124c);
            c1124c.m22760c0(ViewPager.class.getName());
            c1124c.m22716y0(m23891n());
            if (ViewPager.this.canScrollHorizontally(1)) {
                c1124c.m22765a(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                c1124c.m22765a(8192);
            }
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: j */
        public boolean mo9902j(View view, int i, Bundle bundle) {
            ViewPager viewPager;
            int i2;
            if (super.mo9902j(view, i, bundle)) {
                return true;
            }
            if (i != 4096) {
                if (i != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                    return false;
                }
                viewPager = ViewPager.this;
                i2 = viewPager.mCurItem - 1;
            } else if (!ViewPager.this.canScrollHorizontally(1)) {
                return false;
            } else {
                viewPager = ViewPager.this;
                i2 = viewPager.mCurItem + 1;
            }
            viewPager.setCurrentItem(i2);
            return true;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$i */
    /* loaded from: classes.dex */
    public interface AbstractC0834i {
        /* renamed from: a */
        void mo9796a(ViewPager viewPager, AbstractC0842a abstractC0842a, AbstractC0842a abstractC0842a2);
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$j */
    /* loaded from: classes.dex */
    public interface AbstractC0835j {
        /* renamed from: b */
        void mo5002b(int i, float f, int i2);

        /* renamed from: c */
        void mo5001c(int i);

        /* renamed from: d */
        void mo5000d(int i);
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$k */
    /* loaded from: classes.dex */
    public interface AbstractC0836k {
        /* renamed from: a */
        void mo4964a(View view, float f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.viewpager.widget.ViewPager$l */
    /* loaded from: classes.dex */
    public class C0837l extends DataSetObserver {
        C0837l() {
            ViewPager.this = r1;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.dataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.dataSetChanged();
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$m */
    /* loaded from: classes.dex */
    public static class C0838m extends AbstractC1179a {
        public static final Parcelable.Creator<C0838m> CREATOR = new C0839a();

        /* renamed from: c */
        int f4126c;

        /* renamed from: d */
        Parcelable f4127d;

        /* renamed from: e */
        ClassLoader f4128e;

        /* renamed from: androidx.viewpager.widget.ViewPager$m$a */
        /* loaded from: classes.dex */
        static class C0839a implements Parcelable.ClassLoaderCreator<C0838m> {
            C0839a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0838m createFromParcel(Parcel parcel) {
                return new C0838m(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C0838m createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0838m(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C0838m[] newArray(int i) {
                return new C0838m[i];
            }
        }

        C0838m(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? C0838m.class.getClassLoader() : classLoader;
            this.f4126c = parcel.readInt();
            this.f4127d = parcel.readParcelable(classLoader);
            this.f4128e = classLoader;
        }

        public C0838m(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f4126c + "}";
        }

        @Override // p006b.p042i.p043a.AbstractC1179a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f4126c);
            parcel.writeParcelable(this.f4127d, i);
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$n */
    /* loaded from: classes.dex */
    public static class C0840n implements AbstractC0835j {
        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: b */
        public void mo5002b(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: c */
        public void mo5001c(int i) {
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$o */
    /* loaded from: classes.dex */
    public static class C0841o implements Comparator<View> {
        C0841o() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(View view, View view2) {
            C0832g c0832g = (C0832g) view.getLayoutParams();
            C0832g c0832g2 = (C0832g) view2.getLayoutParams();
            boolean z = c0832g.f4118a;
            return z != c0832g2.f4118a ? z ? 1 : -1 : c0832g.f4122e - c0832g2.f4122e;
        }
    }

    public ViewPager(Context context) {
        super(context);
        initViewPager();
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initViewPager();
    }

    private void calculatePageOffsets(C0831f c0831f, int i, C0831f c0831f2) {
        int i2;
        int i3;
        C0831f c0831f3;
        C0831f c0831f4;
        int mo4974e = this.mAdapter.mo4974e();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? this.mPageMargin / clientWidth : 0.0f;
        if (c0831f2 != null) {
            int i4 = c0831f2.f4114b;
            int i5 = c0831f.f4114b;
            if (i4 < i5) {
                float f2 = c0831f2.f4117e + c0831f2.f4116d + f;
                int i6 = i4 + 1;
                int i7 = 0;
                while (i6 <= c0831f.f4114b && i7 < this.mItems.size()) {
                    while (true) {
                        c0831f4 = this.mItems.get(i7);
                        if (i6 <= c0831f4.f4114b || i7 >= this.mItems.size() - 1) {
                            break;
                        }
                        i7++;
                    }
                    while (i6 < c0831f4.f4114b) {
                        f2 += this.mAdapter.m23883h(i6) + f;
                        i6++;
                    }
                    c0831f4.f4117e = f2;
                    f2 += c0831f4.f4116d + f;
                    i6++;
                }
            } else if (i4 > i5) {
                int size = this.mItems.size() - 1;
                float f3 = c0831f2.f4117e;
                while (true) {
                    i4--;
                    if (i4 < c0831f.f4114b || size < 0) {
                        break;
                    }
                    while (true) {
                        c0831f3 = this.mItems.get(size);
                        if (i4 >= c0831f3.f4114b || size <= 0) {
                            break;
                        }
                        size--;
                    }
                    while (i4 > c0831f3.f4114b) {
                        f3 -= this.mAdapter.m23883h(i4) + f;
                        i4--;
                    }
                    f3 -= c0831f3.f4116d + f;
                    c0831f3.f4117e = f3;
                }
            }
        }
        int size2 = this.mItems.size();
        float f4 = c0831f.f4117e;
        int i8 = c0831f.f4114b;
        int i9 = i8 - 1;
        this.mFirstOffset = i8 == 0 ? f4 : -3.4028235E38f;
        int i10 = mo4974e - 1;
        this.mLastOffset = i8 == i10 ? (c0831f.f4116d + f4) - 1.0f : Float.MAX_VALUE;
        int i11 = i - 1;
        while (i11 >= 0) {
            C0831f c0831f5 = this.mItems.get(i11);
            while (true) {
                i3 = c0831f5.f4114b;
                if (i9 <= i3) {
                    break;
                }
                f4 -= this.mAdapter.m23883h(i9) + f;
                i9--;
            }
            f4 -= c0831f5.f4116d + f;
            c0831f5.f4117e = f4;
            if (i3 == 0) {
                this.mFirstOffset = f4;
            }
            i11--;
            i9--;
        }
        float f5 = c0831f.f4117e + c0831f.f4116d + f;
        int i12 = c0831f.f4114b + 1;
        int i13 = i + 1;
        while (i13 < size2) {
            C0831f c0831f6 = this.mItems.get(i13);
            while (true) {
                i2 = c0831f6.f4114b;
                if (i12 >= i2) {
                    break;
                }
                f5 += this.mAdapter.m23883h(i12) + f;
                i12++;
            }
            if (i2 == i10) {
                this.mLastOffset = (c0831f6.f4116d + f5) - 1.0f;
            }
            c0831f6.f4117e = f5;
            f5 += c0831f6.f4116d + f;
            i13++;
            i12++;
        }
        this.mNeedCalculatePageOffsets = false;
    }

    private void completeScroll(boolean z) {
        boolean z2 = this.mScrollState == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.mScroller.isFinished()) {
                this.mScroller.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.mScroller.getCurrX();
                int currY = this.mScroller.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        pageScrolled(currX);
                    }
                }
            }
        }
        this.mPopulatePending = false;
        for (int i = 0; i < this.mItems.size(); i++) {
            C0831f c0831f = this.mItems.get(i);
            if (c0831f.f4115c) {
                c0831f.f4115c = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                C1158w.m22590f0(this, this.mEndScrollRunnable);
            } else {
                this.mEndScrollRunnable.run();
            }
        }
    }

    private int determineTargetPage(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.mFlingDistance || Math.abs(i2) <= this.mMinimumVelocity) {
            i += (int) (f + (i >= this.mCurItem ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.mItems.size() > 0) {
            ArrayList<C0831f> arrayList = this.mItems;
            return Math.max(this.mItems.get(0).f4114b, Math.min(i, arrayList.get(arrayList.size() - 1).f4114b));
        }
        return i;
    }

    private void dispatchOnPageScrolled(int i, float f, int i2) {
        AbstractC0835j abstractC0835j = this.mOnPageChangeListener;
        if (abstractC0835j != null) {
            abstractC0835j.mo5002b(i, f, i2);
        }
        List<AbstractC0835j> list = this.mOnPageChangeListeners;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                AbstractC0835j abstractC0835j2 = this.mOnPageChangeListeners.get(i3);
                if (abstractC0835j2 != null) {
                    abstractC0835j2.mo5002b(i, f, i2);
                }
            }
        }
        AbstractC0835j abstractC0835j3 = this.mInternalPageChangeListener;
        if (abstractC0835j3 != null) {
            abstractC0835j3.mo5002b(i, f, i2);
        }
    }

    private void dispatchOnPageSelected(int i) {
        AbstractC0835j abstractC0835j = this.mOnPageChangeListener;
        if (abstractC0835j != null) {
            abstractC0835j.mo5000d(i);
        }
        List<AbstractC0835j> list = this.mOnPageChangeListeners;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC0835j abstractC0835j2 = this.mOnPageChangeListeners.get(i2);
                if (abstractC0835j2 != null) {
                    abstractC0835j2.mo5000d(i);
                }
            }
        }
        AbstractC0835j abstractC0835j3 = this.mInternalPageChangeListener;
        if (abstractC0835j3 != null) {
            abstractC0835j3.mo5000d(i);
        }
    }

    private void dispatchOnScrollStateChanged(int i) {
        AbstractC0835j abstractC0835j = this.mOnPageChangeListener;
        if (abstractC0835j != null) {
            abstractC0835j.mo5001c(i);
        }
        List<AbstractC0835j> list = this.mOnPageChangeListeners;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC0835j abstractC0835j2 = this.mOnPageChangeListeners.get(i2);
                if (abstractC0835j2 != null) {
                    abstractC0835j2.mo5001c(i);
                }
            }
        }
        AbstractC0835j abstractC0835j3 = this.mInternalPageChangeListener;
        if (abstractC0835j3 != null) {
            abstractC0835j3.mo5001c(i);
        }
    }

    private void enableLayers(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setLayerType(z ? this.mPageTransformerLayerType : 0, null);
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
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private C0831f infoForCurrentScrollPosition() {
        int i;
        int clientWidth = getClientWidth();
        float f = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f2 = clientWidth > 0 ? this.mPageMargin / clientWidth : 0.0f;
        C0831f c0831f = null;
        float f3 = 0.0f;
        int i2 = -1;
        int i3 = 0;
        boolean z = true;
        while (i3 < this.mItems.size()) {
            C0831f c0831f2 = this.mItems.get(i3);
            if (!z && c0831f2.f4114b != (i = i2 + 1)) {
                c0831f2 = this.mTempItem;
                c0831f2.f4117e = f + f3 + f2;
                c0831f2.f4114b = i;
                c0831f2.f4116d = this.mAdapter.m23883h(i);
                i3--;
            }
            f = c0831f2.f4117e;
            float f4 = c0831f2.f4116d + f + f2;
            if (!z && scrollX < f) {
                return c0831f;
            }
            if (scrollX < f4 || i3 == this.mItems.size() - 1) {
                return c0831f2;
            }
            i2 = c0831f2.f4114b;
            f3 = c0831f2.f4116d;
            i3++;
            c0831f = c0831f2;
            z = false;
        }
        return c0831f;
    }

    private static boolean isDecorView(View view) {
        return view.getClass().getAnnotation(AbstractC0830e.class) != null;
    }

    private boolean isGutterDrag(float f, float f2) {
        return (f < ((float) this.mGutterSize) && f2 > 0.0f) || (f > ((float) (getWidth() - this.mGutterSize)) && f2 < 0.0f);
    }

    private void onSecondaryPointerUp(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mActivePointerId) {
            int i = actionIndex == 0 ? 1 : 0;
            this.mLastMotionX = motionEvent.getX(i);
            this.mActivePointerId = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker == null) {
                return;
            }
            velocityTracker.clear();
        }
    }

    private boolean pageScrolled(int i) {
        if (this.mItems.size() == 0) {
            if (this.mFirstLayout) {
                return false;
            }
            this.mCalledSuper = false;
            onPageScrolled(0, 0.0f, 0);
            if (!this.mCalledSuper) {
                throw new IllegalStateException("onPageScrolled did not call superclass implementation");
            }
            return false;
        }
        C0831f infoForCurrentScrollPosition = infoForCurrentScrollPosition();
        int clientWidth = getClientWidth();
        int i2 = this.mPageMargin;
        int i3 = clientWidth + i2;
        float f = clientWidth;
        int i4 = infoForCurrentScrollPosition.f4114b;
        float f2 = ((i / f) - infoForCurrentScrollPosition.f4117e) / (infoForCurrentScrollPosition.f4116d + (i2 / f));
        this.mCalledSuper = false;
        onPageScrolled(i4, f2, (int) (i3 * f2));
        if (!this.mCalledSuper) {
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        return true;
    }

    private boolean performDrag(float f) {
        boolean z;
        boolean z2;
        float f2 = this.mLastMotionX - f;
        this.mLastMotionX = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.mFirstOffset * clientWidth;
        float f4 = this.mLastOffset * clientWidth;
        boolean z3 = false;
        C0831f c0831f = this.mItems.get(0);
        ArrayList<C0831f> arrayList = this.mItems;
        C0831f c0831f2 = arrayList.get(arrayList.size() - 1);
        if (c0831f.f4114b != 0) {
            f3 = c0831f.f4117e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (c0831f2.f4114b != this.mAdapter.mo4974e() - 1) {
            f4 = c0831f2.f4117e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.mLeftEdge.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.mRightEdge.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.mLastMotionX += scrollX - i;
        scrollTo(i, getScrollY());
        pageScrolled(i);
        return z3;
    }

    private void recomputeScrollPosition(int i, int i2, int i3, int i4) {
        int min;
        if (i2 <= 0 || this.mItems.isEmpty()) {
            C0831f infoForPosition = infoForPosition(this.mCurItem);
            min = (int) ((infoForPosition != null ? Math.min(infoForPosition.f4117e, this.mLastOffset) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
            if (min == getScrollX()) {
                return;
            }
            completeScroll(false);
        } else if (!this.mScroller.isFinished()) {
            this.mScroller.setFinalX(getCurrentItem() * getClientWidth());
            return;
        } else {
            min = (int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3));
        }
        scrollTo(min, getScrollY());
    }

    private void removeNonDecorViews() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((C0832g) getChildAt(i).getLayoutParams()).f4118a) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    /* renamed from: requestParentDisallowInterceptTouchEvent */
    private void m23893x407985a9(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    private boolean resetTouch() {
        this.mActivePointerId = -1;
        endDrag();
        this.mLeftEdge.onRelease();
        this.mRightEdge.onRelease();
        return this.mLeftEdge.isFinished() || this.mRightEdge.isFinished();
    }

    private void scrollToItem(int i, boolean z, int i2, boolean z2) {
        C0831f infoForPosition = infoForPosition(i);
        int clientWidth = infoForPosition != null ? (int) (getClientWidth() * Math.max(this.mFirstOffset, Math.min(infoForPosition.f4117e, this.mLastOffset))) : 0;
        if (z) {
            smoothScrollTo(clientWidth, 0, i2);
            if (!z2) {
                return;
            }
            dispatchOnPageSelected(i);
            return;
        }
        if (z2) {
            dispatchOnPageSelected(i);
        }
        completeScroll(false);
        scrollTo(clientWidth, 0);
        pageScrolled(clientWidth);
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.mScrollingCacheEnabled != z) {
            this.mScrollingCacheEnabled = z;
        }
    }

    private void sortChildDrawingOrder() {
        if (this.mDrawingOrder != 0) {
            ArrayList<View> arrayList = this.mDrawingOrderedChildren;
            if (arrayList == null) {
                this.mDrawingOrderedChildren = new ArrayList<>();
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

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C0831f infoForChild;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (infoForChild = infoForChild(childAt)) != null && infoForChild.f4114b == this.mCurItem) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    C0831f addNewItem(int i, int i2) {
        C0831f c0831f = new C0831f();
        c0831f.f4114b = i;
        c0831f.f4113a = this.mAdapter.mo4972j(this, i);
        c0831f.f4116d = this.mAdapter.m23883h(i);
        if (i2 < 0 || i2 >= this.mItems.size()) {
            this.mItems.add(c0831f);
        } else {
            this.mItems.add(i2, c0831f);
        }
        return c0831f;
    }

    public void addOnAdapterChangeListener(AbstractC0834i abstractC0834i) {
        if (this.mAdapterChangeListeners == null) {
            this.mAdapterChangeListeners = new ArrayList();
        }
        this.mAdapterChangeListeners.add(abstractC0834i);
    }

    public void addOnPageChangeListener(AbstractC0835j abstractC0835j) {
        if (this.mOnPageChangeListeners == null) {
            this.mOnPageChangeListeners = new ArrayList();
        }
        this.mOnPageChangeListeners.add(abstractC0835j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        C0831f infoForChild;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (infoForChild = infoForChild(childAt)) != null && infoForChild.f4114b == this.mCurItem) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C0832g c0832g = (C0832g) layoutParams;
        boolean isDecorView = c0832g.f4118a | isDecorView(view);
        c0832g.f4118a = isDecorView;
        if (!this.mInLayout) {
            super.addView(view, i, layoutParams);
        } else if (isDecorView) {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        } else {
            c0832g.f4121d = true;
            addViewInLayout(view, i, layoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean arrowScroll(int i) {
        boolean z;
        View findNextFocus;
        boolean pageRight;
        View findFocus = findFocus();
        boolean z2 = false;
        if (findFocus != this) {
            if (findFocus != null) {
                ViewParent parent = findFocus.getParent();
                while (true) {
                    if (!(parent instanceof ViewGroup)) {
                        z = false;
                        break;
                    } else if (parent == this) {
                        z = true;
                        break;
                    } else {
                        parent = parent.getParent();
                    }
                }
                if (!z) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(findFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = findFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb.append(" => ");
                        sb.append(parent2.getClass().getSimpleName());
                    }
                    Log.e(TAG, "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                }
            }
            findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
            if (findNextFocus != null || findNextFocus == findFocus) {
                if (i != 17 || i == 1) {
                    z2 = pageLeft();
                } else if (i == 66 || i == 2) {
                    z2 = pageRight();
                }
            } else if (i == 17) {
                int i2 = getChildRectInPagerCoordinates(this.mTempRect, findNextFocus).left;
                int i3 = getChildRectInPagerCoordinates(this.mTempRect, findFocus).left;
                if (findFocus != null && i2 >= i3) {
                    pageRight = pageLeft();
                    z2 = pageRight;
                }
                pageRight = findNextFocus.requestFocus();
                z2 = pageRight;
            } else if (i == 66) {
                int i4 = getChildRectInPagerCoordinates(this.mTempRect, findNextFocus).left;
                int i5 = getChildRectInPagerCoordinates(this.mTempRect, findFocus).left;
                if (findFocus != null && i4 <= i5) {
                    pageRight = pageRight();
                    z2 = pageRight;
                }
                pageRight = findNextFocus.requestFocus();
                z2 = pageRight;
            }
            if (z2) {
                playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
            }
            return z2;
        }
        findFocus = null;
        findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
        if (findNextFocus != null) {
        }
        if (i != 17) {
        }
        z2 = pageLeft();
        if (z2) {
        }
        return z2;
    }

    public boolean beginFakeDrag() {
        if (this.mIsBeingDragged) {
            return false;
        }
        this.mFakeDragging = true;
        setScrollState(1);
        this.mLastMotionX = 0.0f;
        this.mInitialMotionX = 0.0f;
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

    protected boolean canScroll(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && canScroll(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.mAdapter == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.mFirstOffset)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.mLastOffset));
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0832g) && super.checkLayoutParams(layoutParams);
    }

    public void clearOnPageChangeListeners() {
        List<AbstractC0835j> list = this.mOnPageChangeListeners;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        this.mIsScrollStarted = true;
        if (this.mScroller.isFinished() || !this.mScroller.computeScrollOffset()) {
            completeScroll(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.mScroller.getCurrX();
        int currY = this.mScroller.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!pageScrolled(currX)) {
                this.mScroller.abortAnimation();
                scrollTo(0, currY);
            }
        }
        C1158w.m22594d0(this);
    }

    void dataSetChanged() {
        int mo4974e = this.mAdapter.mo4974e();
        this.mExpectedAdapterCount = mo4974e;
        boolean z = this.mItems.size() < (this.mOffscreenPageLimit * 2) + 1 && this.mItems.size() < mo4974e;
        int i = this.mCurItem;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < this.mItems.size()) {
            C0831f c0831f = this.mItems.get(i2);
            int mo4973f = this.mAdapter.mo4973f(c0831f.f4113a);
            if (mo4973f != -1) {
                if (mo4973f == -2) {
                    this.mItems.remove(i2);
                    i2--;
                    if (!z2) {
                        this.mAdapter.mo23873t(this);
                        z2 = true;
                    }
                    this.mAdapter.mo4975b(this, c0831f.f4114b, c0831f.f4113a);
                    int i3 = this.mCurItem;
                    if (i3 == c0831f.f4114b) {
                        i = Math.max(0, Math.min(i3, mo4974e - 1));
                    }
                } else {
                    int i4 = c0831f.f4114b;
                    if (i4 != mo4973f) {
                        if (i4 == this.mCurItem) {
                            i = mo4973f;
                        }
                        c0831f.f4114b = mo4973f;
                    }
                }
                z = true;
            }
            i2++;
        }
        if (z2) {
            this.mAdapter.mo23884d(this);
        }
        Collections.sort(this.mItems, COMPARATOR);
        if (z) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                C0832g c0832g = (C0832g) getChildAt(i5).getLayoutParams();
                if (!c0832g.f4118a) {
                    c0832g.f4120c = 0.0f;
                }
            }
            setCurrentItemInternal(i, false, true);
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || executeKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C0831f infoForChild;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (infoForChild = infoForChild(childAt)) != null && infoForChild.f4114b == this.mCurItem && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: distanceInfluenceForSnapDuration */
    float m23894x52ac447(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        AbstractC0842a abstractC0842a;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (abstractC0842a = this.mAdapter) != null && abstractC0842a.mo4974e() > 1)) {
            if (!this.mLeftEdge.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.mFirstOffset * width);
                this.mLeftEdge.setSize(height, width);
                z = false | this.mLeftEdge.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.mRightEdge.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.mLastOffset + 1.0f)) * width2);
                this.mRightEdge.setSize(height2, width2);
                z |= this.mRightEdge.draw(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.mLeftEdge.finish();
            this.mRightEdge.finish();
        }
        if (z) {
            C1158w.m22594d0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.mMarginDrawable;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public void endFakeDrag() {
        if (this.mFakeDragging) {
            if (this.mAdapter != null) {
                VelocityTracker velocityTracker = this.mVelocityTracker;
                velocityTracker.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.mMaximumVelocity);
                int xVelocity = (int) velocityTracker.getXVelocity(this.mActivePointerId);
                this.mPopulatePending = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                C0831f infoForCurrentScrollPosition = infoForCurrentScrollPosition();
                setCurrentItemInternal(determineTargetPage(infoForCurrentScrollPosition.f4114b, ((scrollX / clientWidth) - infoForCurrentScrollPosition.f4117e) / infoForCurrentScrollPosition.f4116d, xVelocity, (int) (this.mLastMotionX - this.mInitialMotionX)), true, true, xVelocity);
            }
            endDrag();
            this.mFakeDragging = false;
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    public boolean executeKeyEvent(KeyEvent keyEvent) {
        int i;
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 21) {
                if (keyCode != 22) {
                    if (keyCode == 61) {
                        if (keyEvent.hasNoModifiers()) {
                            return arrowScroll(2);
                        }
                        if (keyEvent.hasModifiers(1)) {
                            return arrowScroll(1);
                        }
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    return pageRight();
                } else {
                    i = 66;
                }
            } else if (keyEvent.hasModifiers(2)) {
                return pageLeft();
            } else {
                i = 17;
            }
            return arrowScroll(i);
        }
        return false;
    }

    public void fakeDragBy(float f) {
        ArrayList<C0831f> arrayList;
        if (this.mFakeDragging) {
            if (this.mAdapter == null) {
                return;
            }
            this.mLastMotionX += f;
            float scrollX = getScrollX() - f;
            float clientWidth = getClientWidth();
            float f2 = this.mFirstOffset * clientWidth;
            float f3 = this.mLastOffset * clientWidth;
            C0831f c0831f = this.mItems.get(0);
            C0831f c0831f2 = this.mItems.get(arrayList.size() - 1);
            if (c0831f.f4114b != 0) {
                f2 = c0831f.f4117e * clientWidth;
            }
            if (c0831f2.f4114b != this.mAdapter.mo4974e() - 1) {
                f3 = c0831f2.f4117e * clientWidth;
            }
            if (scrollX < f2) {
                scrollX = f2;
            } else if (scrollX > f3) {
                scrollX = f3;
            }
            int i = (int) scrollX;
            this.mLastMotionX += scrollX - i;
            scrollTo(i, getScrollY());
            pageScrolled(i);
            MotionEvent obtain = MotionEvent.obtain(this.mFakeDragBeginTime, SystemClock.uptimeMillis(), 2, this.mLastMotionX, 0.0f, 0);
            this.mVelocityTracker.addMovement(obtain);
            obtain.recycle();
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0832g();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0832g(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public AbstractC0842a getAdapter() {
        return this.mAdapter;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        if (this.mDrawingOrder == 2) {
            i2 = (i - 1) - i2;
        }
        return ((C0832g) this.mDrawingOrderedChildren.get(i2).getLayoutParams()).f4123f;
    }

    public int getCurrentItem() {
        return this.mCurItem;
    }

    public int getOffscreenPageLimit() {
        return this.mOffscreenPageLimit;
    }

    public int getPageMargin() {
        return this.mPageMargin;
    }

    C0831f infoForAnyChild(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent != this) {
                if (parent == null || !(parent instanceof View)) {
                    return null;
                }
                view = (View) parent;
            } else {
                return infoForChild(view);
            }
        }
    }

    C0831f infoForChild(View view) {
        for (int i = 0; i < this.mItems.size(); i++) {
            C0831f c0831f = this.mItems.get(i);
            if (this.mAdapter.mo4971k(view, c0831f.f4113a)) {
                return c0831f;
            }
        }
        return null;
    }

    C0831f infoForPosition(int i) {
        for (int i2 = 0; i2 < this.mItems.size(); i2++) {
            C0831f c0831f = this.mItems.get(i2);
            if (c0831f.f4114b == i) {
                return c0831f;
            }
        }
        return null;
    }

    void initViewPager() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.mScroller = new Scroller(context, sInterpolator);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        this.mMinimumVelocity = (int) (400.0f * f);
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mLeftEdge = new EdgeEffect(context);
        this.mRightEdge = new EdgeEffect(context);
        this.mFlingDistance = (int) (25.0f * f);
        this.mCloseEnough = (int) (2.0f * f);
        this.mDefaultGutterSize = (int) (f * 16.0f);
        C1158w.m22574n0(this, new C0833h());
        if (C1158w.m22551z(this) == 0) {
            C1158w.m22552y0(this, 1);
        }
        C1158w.m22643B0(this, new C0829d());
    }

    public boolean isFakeDragging() {
        return this.mFakeDragging;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mFirstLayout = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.mEndScrollRunnable);
        Scroller scroller = this.mScroller;
        if (scroller != null && !scroller.isFinished()) {
            this.mScroller.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        int i;
        float f;
        float f2;
        super.onDraw(canvas);
        if (this.mPageMargin <= 0 || this.mMarginDrawable == null || this.mItems.size() <= 0 || this.mAdapter == null) {
            return;
        }
        int scrollX = getScrollX();
        float width2 = getWidth();
        float f3 = this.mPageMargin / width2;
        int i2 = 0;
        C0831f c0831f = this.mItems.get(0);
        float f4 = c0831f.f4117e;
        int size = this.mItems.size();
        int i3 = c0831f.f4114b;
        int i4 = this.mItems.get(size - 1).f4114b;
        while (i3 < i4) {
            while (true) {
                i = c0831f.f4114b;
                if (i3 <= i || i2 >= size) {
                    break;
                }
                i2++;
                c0831f = this.mItems.get(i2);
            }
            if (i3 == i) {
                float f5 = c0831f.f4117e;
                float f6 = c0831f.f4116d;
                f = (f5 + f6) * width2;
                f4 = f5 + f6 + f3;
            } else {
                float m23883h = this.mAdapter.m23883h(i3);
                f = (f4 + m23883h) * width2;
                f4 += m23883h + f3;
            }
            if (this.mPageMargin + f > scrollX) {
                f2 = f3;
                this.mMarginDrawable.setBounds(Math.round(f), this.mTopPageBounds, Math.round(this.mPageMargin + f), this.mBottomPageBounds);
                this.mMarginDrawable.draw(canvas);
            } else {
                f2 = f3;
            }
            if (f > scrollX + width) {
                return;
            }
            i3++;
            f3 = f2;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            resetTouch();
            return false;
        }
        if (action != 0) {
            if (this.mIsBeingDragged) {
                return true;
            }
            if (this.mIsUnableToDrag) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.mInitialMotionX = x;
            this.mLastMotionX = x;
            float y = motionEvent.getY();
            this.mInitialMotionY = y;
            this.mLastMotionY = y;
            this.mActivePointerId = motionEvent.getPointerId(0);
            this.mIsUnableToDrag = false;
            this.mIsScrollStarted = true;
            this.mScroller.computeScrollOffset();
            if (this.mScrollState != 2 || Math.abs(this.mScroller.getFinalX() - this.mScroller.getCurrX()) <= this.mCloseEnough) {
                completeScroll(false);
                this.mIsBeingDragged = false;
            } else {
                this.mScroller.abortAnimation();
                this.mPopulatePending = false;
                populate();
                this.mIsBeingDragged = true;
                m23893x407985a9(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.mActivePointerId;
            if (i != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i);
                float x2 = motionEvent.getX(findPointerIndex);
                float f = x2 - this.mLastMotionX;
                float abs = Math.abs(f);
                float y2 = motionEvent.getY(findPointerIndex);
                float abs2 = Math.abs(y2 - this.mInitialMotionY);
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i2 != 0 && !isGutterDrag(this.mLastMotionX, f) && canScroll(this, false, (int) f, (int) x2, (int) y2)) {
                    this.mLastMotionX = x2;
                    this.mLastMotionY = y2;
                    this.mIsUnableToDrag = true;
                    return false;
                }
                int i3 = this.mTouchSlop;
                if (abs > i3 && abs * 0.5f > abs2) {
                    this.mIsBeingDragged = true;
                    m23893x407985a9(true);
                    setScrollState(1);
                    float f2 = this.mInitialMotionX;
                    float f3 = this.mTouchSlop;
                    this.mLastMotionX = i2 > 0 ? f2 + f3 : f2 - f3;
                    this.mLastMotionY = y2;
                    setScrollingCacheEnabled(true);
                } else if (abs2 > i3) {
                    this.mIsUnableToDrag = true;
                }
                if (this.mIsBeingDragged && performDrag(x2)) {
                    C1158w.m22594d0(this);
                }
            }
        } else if (action == 6) {
            onSecondaryPointerUp(motionEvent);
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        return this.mIsBeingDragged;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        C0831f infoForChild;
        int max;
        int i5;
        int max2;
        int i6;
        int childCount = getChildCount();
        int i7 = i3 - i;
        int i8 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                C0832g c0832g = (C0832g) childAt.getLayoutParams();
                if (c0832g.f4118a) {
                    int i11 = c0832g.f4119b;
                    int i12 = i11 & 7;
                    int i13 = i11 & 112;
                    if (i12 != 1) {
                        if (i12 == 3) {
                            i5 = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i12 != 5) {
                            i5 = paddingLeft;
                        } else {
                            max = (i7 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i13 == 16) {
                            if (i13 == 48) {
                                i6 = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i13 != 80) {
                                i6 = paddingTop;
                            } else {
                                max2 = (i8 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i14 = paddingLeft + scrollX;
                            childAt.layout(i14, paddingTop, childAt.getMeasuredWidth() + i14, paddingTop + childAt.getMeasuredHeight());
                            i9++;
                            paddingTop = i6;
                            paddingLeft = i5;
                        } else {
                            max2 = Math.max((i8 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i15 = max2;
                        i6 = paddingTop;
                        paddingTop = i15;
                        int i142 = paddingLeft + scrollX;
                        childAt.layout(i142, paddingTop, childAt.getMeasuredWidth() + i142, paddingTop + childAt.getMeasuredHeight());
                        i9++;
                        paddingTop = i6;
                        paddingLeft = i5;
                    } else {
                        max = Math.max((i7 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i16 = max;
                    i5 = paddingLeft;
                    paddingLeft = i16;
                    if (i13 == 16) {
                    }
                    int i152 = max2;
                    i6 = paddingTop;
                    paddingTop = i152;
                    int i1422 = paddingLeft + scrollX;
                    childAt.layout(i1422, paddingTop, childAt.getMeasuredWidth() + i1422, paddingTop + childAt.getMeasuredHeight());
                    i9++;
                    paddingTop = i6;
                    paddingLeft = i5;
                }
            }
        }
        int i17 = (i7 - paddingLeft) - paddingRight;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt2 = getChildAt(i18);
            if (childAt2.getVisibility() != 8) {
                C0832g c0832g2 = (C0832g) childAt2.getLayoutParams();
                if (!c0832g2.f4118a && (infoForChild = infoForChild(childAt2)) != null) {
                    float f = i17;
                    int i19 = ((int) (infoForChild.f4117e * f)) + paddingLeft;
                    if (c0832g2.f4121d) {
                        c0832g2.f4121d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f * c0832g2.f4120c), 1073741824), View.MeasureSpec.makeMeasureSpec((i8 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i19, paddingTop, childAt2.getMeasuredWidth() + i19, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.mTopPageBounds = paddingTop;
        this.mBottomPageBounds = i8 - paddingBottom;
        this.mDecorChildCount = i9;
        if (this.mFirstLayout) {
            z2 = false;
            scrollToItem(this.mCurItem, false, 0, false);
        } else {
            z2 = false;
        }
        this.mFirstLayout = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0089  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        C0832g c0832g;
        C0832g c0832g2;
        int i3;
        int i4;
        int i5;
        setMeasuredDimension(ViewGroup.getDefaultSize(0, i), ViewGroup.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.mGutterSize = Math.min(measuredWidth / 10, this.mDefaultGutterSize);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i6 = 0;
        while (true) {
            boolean z = true;
            int i7 = 1073741824;
            if (i6 >= childCount) {
                break;
            }
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8 && (c0832g2 = (C0832g) childAt.getLayoutParams()) != null && c0832g2.f4118a) {
                int i8 = c0832g2.f4119b;
                int i9 = i8 & 7;
                int i10 = i8 & 112;
                boolean z2 = i10 == 48 || i10 == 80;
                if (i9 != 3 && i9 != 5) {
                    z = false;
                }
                int i11 = Integer.MIN_VALUE;
                if (z2) {
                    i11 = 1073741824;
                } else if (z) {
                    i3 = 1073741824;
                    i4 = ((ViewGroup.LayoutParams) c0832g2).width;
                    if (i4 == -2) {
                        if (i4 == -1) {
                            i4 = paddingLeft;
                        }
                        i11 = 1073741824;
                    } else {
                        i4 = paddingLeft;
                    }
                    i5 = ((ViewGroup.LayoutParams) c0832g2).height;
                    if (i5 != -2) {
                        i5 = measuredHeight;
                        i7 = i3;
                    } else if (i5 == -1) {
                        i5 = measuredHeight;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i4, i11), View.MeasureSpec.makeMeasureSpec(i5, i7));
                    if (!z2) {
                        measuredHeight -= childAt.getMeasuredHeight();
                    } else if (z) {
                        paddingLeft -= childAt.getMeasuredWidth();
                    }
                }
                i3 = Integer.MIN_VALUE;
                i4 = ((ViewGroup.LayoutParams) c0832g2).width;
                if (i4 == -2) {
                }
                i5 = ((ViewGroup.LayoutParams) c0832g2).height;
                if (i5 != -2) {
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i4, i11), View.MeasureSpec.makeMeasureSpec(i5, i7));
                if (!z2) {
                }
            }
            i6++;
        }
        this.mChildWidthMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.mChildHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.mInLayout = true;
        populate();
        this.mInLayout = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((c0832g = (C0832g) childAt2.getLayoutParams()) == null || !c0832g.f4118a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * c0832g.f4120c), 1073741824), this.mChildHeightMeasureSpec);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onPageScrolled(int i, float f, int i2) {
        int max;
        int i3;
        int left;
        if (this.mDecorChildCount > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width = getWidth();
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                C0832g c0832g = (C0832g) childAt.getLayoutParams();
                if (c0832g.f4118a) {
                    int i5 = c0832g.f4119b & 7;
                    if (i5 != 1) {
                        if (i5 == 3) {
                            i3 = childAt.getWidth() + paddingLeft;
                        } else if (i5 != 5) {
                            i3 = paddingLeft;
                        } else {
                            max = (width - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = i3;
                    } else {
                        max = Math.max((width - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i6 = max;
                    i3 = paddingLeft;
                    paddingLeft = i6;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                    }
                    paddingLeft = i3;
                }
            }
        }
        dispatchOnPageScrolled(i, f, i2);
        if (this.mPageTransformer != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = getChildAt(i7);
                if (!((C0832g) childAt2.getLayoutParams()).f4118a) {
                    this.mPageTransformer.mo4964a(childAt2, (childAt2.getLeft() - scrollX2) / getClientWidth());
                }
            }
        }
        this.mCalledSuper = true;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C0831f infoForChild;
        int childCount = getChildCount();
        int i4 = -1;
        if ((i & 2) != 0) {
            i4 = childCount;
            i2 = 0;
            i3 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
        }
        while (i2 != i4) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (infoForChild = infoForChild(childAt)) != null && infoForChild.f4114b == this.mCurItem && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i3;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0838m)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0838m c0838m = (C0838m) parcelable;
        super.onRestoreInstanceState(c0838m.m22495n());
        AbstractC0842a abstractC0842a = this.mAdapter;
        if (abstractC0842a != null) {
            abstractC0842a.mo23879n(c0838m.f4127d, c0838m.f4128e);
            setCurrentItemInternal(c0838m.f4126c, false, true);
            return;
        }
        this.mRestoredCurItem = c0838m.f4126c;
        this.mRestoredAdapterState = c0838m.f4127d;
        this.mRestoredClassLoader = c0838m.f4128e;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0838m c0838m = new C0838m(super.onSaveInstanceState());
        c0838m.f4126c = this.mCurItem;
        AbstractC0842a abstractC0842a = this.mAdapter;
        if (abstractC0842a != null) {
            c0838m.f4127d = abstractC0842a.mo23878o();
        }
        return c0838m;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.mPageMargin;
            recomputeScrollPosition(i, i3, i5, i5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0151  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC0842a abstractC0842a;
        int pointerId;
        if (this.mFakeDragging) {
            return true;
        }
        boolean z = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (abstractC0842a = this.mAdapter) == null || abstractC0842a.mo4974e() == 0) {
            return false;
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (!this.mIsBeingDragged) {
                        int findPointerIndex = motionEvent.findPointerIndex(this.mActivePointerId);
                        if (findPointerIndex != -1) {
                            float x = motionEvent.getX(findPointerIndex);
                            float abs = Math.abs(x - this.mLastMotionX);
                            float y = motionEvent.getY(findPointerIndex);
                            float abs2 = Math.abs(y - this.mLastMotionY);
                            if (abs > this.mTouchSlop && abs > abs2) {
                                this.mIsBeingDragged = true;
                                m23893x407985a9(true);
                                float f = this.mInitialMotionX;
                                this.mLastMotionX = x - f > 0.0f ? f + this.mTouchSlop : f - this.mTouchSlop;
                                this.mLastMotionY = y;
                                setScrollState(1);
                                setScrollingCacheEnabled(true);
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                        z = resetTouch();
                    }
                    if (this.mIsBeingDragged) {
                        z = false | performDrag(motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId)));
                    }
                } else if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.mLastMotionX = motionEvent.getX(actionIndex);
                        pointerId = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        onSecondaryPointerUp(motionEvent);
                        this.mLastMotionX = motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId));
                    }
                } else if (this.mIsBeingDragged) {
                    scrollToItem(this.mCurItem, true, 0, false);
                    z = resetTouch();
                }
            } else if (this.mIsBeingDragged) {
                VelocityTracker velocityTracker = this.mVelocityTracker;
                velocityTracker.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.mMaximumVelocity);
                int xVelocity = (int) velocityTracker.getXVelocity(this.mActivePointerId);
                this.mPopulatePending = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                C0831f infoForCurrentScrollPosition = infoForCurrentScrollPosition();
                float f2 = clientWidth;
                setCurrentItemInternal(determineTargetPage(infoForCurrentScrollPosition.f4114b, ((scrollX / f2) - infoForCurrentScrollPosition.f4117e) / (infoForCurrentScrollPosition.f4116d + (this.mPageMargin / f2)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId)) - this.mInitialMotionX)), true, true, xVelocity);
                z = resetTouch();
            }
            if (z) {
                C1158w.m22594d0(this);
            }
            return true;
        }
        this.mScroller.abortAnimation();
        this.mPopulatePending = false;
        populate();
        float x2 = motionEvent.getX();
        this.mInitialMotionX = x2;
        this.mLastMotionX = x2;
        float y2 = motionEvent.getY();
        this.mInitialMotionY = y2;
        this.mLastMotionY = y2;
        pointerId = motionEvent.getPointerId(0);
        this.mActivePointerId = pointerId;
        if (z) {
        }
        return true;
    }

    boolean pageLeft() {
        int i = this.mCurItem;
        if (i > 0) {
            setCurrentItem(i - 1, true);
            return true;
        }
        return false;
    }

    boolean pageRight() {
        AbstractC0842a abstractC0842a = this.mAdapter;
        if (abstractC0842a == null || this.mCurItem >= abstractC0842a.mo4974e() - 1) {
            return false;
        }
        setCurrentItem(this.mCurItem + 1, true);
        return true;
    }

    void populate() {
        populate(this.mCurItem);
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x00ce, code lost:
        if (r10 >= 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x00dc, code lost:
        if (r10 >= 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0060, code lost:
        if (r9 == r10) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c0, code lost:
        if (r10 >= 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e7, code lost:
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00de, code lost:
        r5 = r17.mItems.get(r10);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void populate(int i) {
        C0831f c0831f;
        String hexString;
        C0831f c0831f2;
        C0831f infoForChild;
        C0831f c0831f3;
        int i2 = this.mCurItem;
        if (i2 != i) {
            c0831f = infoForPosition(i2);
            this.mCurItem = i;
        } else {
            c0831f = null;
        }
        if (this.mAdapter == null) {
            sortChildDrawingOrder();
        } else if (this.mPopulatePending) {
            sortChildDrawingOrder();
        } else if (getWindowToken() != null) {
            this.mAdapter.mo23873t(this);
            int i3 = this.mOffscreenPageLimit;
            int max = Math.max(0, this.mCurItem - i3);
            int mo4974e = this.mAdapter.mo4974e();
            int min = Math.min(mo4974e - 1, this.mCurItem + i3);
            if (mo4974e != this.mExpectedAdapterCount) {
                try {
                    hexString = getResources().getResourceName(getId());
                } catch (Resources.NotFoundException unused) {
                    hexString = Integer.toHexString(getId());
                }
                throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.mExpectedAdapterCount + ", found: " + mo4974e + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.mAdapter.getClass());
            }
            int i4 = 0;
            while (true) {
                if (i4 >= this.mItems.size()) {
                    break;
                }
                c0831f2 = this.mItems.get(i4);
                int i5 = c0831f2.f4114b;
                int i6 = this.mCurItem;
                if (i5 < i6) {
                    i4++;
                }
            }
            if (c0831f2 == null && mo4974e > 0) {
                c0831f2 = addNewItem(this.mCurItem, i4);
            }
            if (c0831f2 != null) {
                int i7 = i4 - 1;
                C0831f c0831f4 = i7 >= 0 ? this.mItems.get(i7) : null;
                int clientWidth = getClientWidth();
                float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - c0831f2.f4116d) + (getPaddingLeft() / clientWidth);
                float f = 0.0f;
                for (int i8 = this.mCurItem - 1; i8 >= 0; i8--) {
                    if (f < paddingLeft || i8 >= max) {
                        if (c0831f4 == null || i8 != c0831f4.f4114b) {
                            f += addNewItem(i8, i7 + 1).f4116d;
                            i4++;
                        } else {
                            f += c0831f4.f4116d;
                            i7--;
                        }
                    } else if (c0831f4 == null) {
                        break;
                    } else {
                        if (i8 == c0831f4.f4114b && !c0831f4.f4115c) {
                            this.mItems.remove(i7);
                            this.mAdapter.mo4975b(this, i8, c0831f4.f4113a);
                            i7--;
                            i4--;
                        }
                    }
                    c0831f4 = c0831f3;
                }
                float f2 = c0831f2.f4116d;
                int i9 = i4 + 1;
                if (f2 < 2.0f) {
                    C0831f c0831f5 = i9 < this.mItems.size() ? this.mItems.get(i9) : null;
                    float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                    int i10 = this.mCurItem;
                    while (true) {
                        i10++;
                        if (i10 >= mo4974e) {
                            break;
                        } else if (f2 < paddingRight || i10 <= min) {
                            if (c0831f5 == null || i10 != c0831f5.f4114b) {
                                C0831f addNewItem = addNewItem(i10, i9);
                                i9++;
                                f2 += addNewItem.f4116d;
                                c0831f5 = i9 < this.mItems.size() ? this.mItems.get(i9) : null;
                            } else {
                                f2 += c0831f5.f4116d;
                                i9++;
                                if (i9 < this.mItems.size()) {
                                }
                            }
                        } else if (c0831f5 == null) {
                            break;
                        } else if (i10 == c0831f5.f4114b && !c0831f5.f4115c) {
                            this.mItems.remove(i9);
                            this.mAdapter.mo4975b(this, i10, c0831f5.f4113a);
                            if (i9 < this.mItems.size()) {
                            }
                        }
                    }
                }
                calculatePageOffsets(c0831f2, i4, c0831f);
                this.mAdapter.mo23876q(this, this.mCurItem, c0831f2.f4113a);
            }
            this.mAdapter.mo23884d(this);
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                C0832g c0832g = (C0832g) childAt.getLayoutParams();
                c0832g.f4123f = i11;
                if (!c0832g.f4118a && c0832g.f4120c == 0.0f && (infoForChild = infoForChild(childAt)) != null) {
                    c0832g.f4120c = infoForChild.f4116d;
                    c0832g.f4122e = infoForChild.f4114b;
                }
            }
            sortChildDrawingOrder();
            if (!hasFocus()) {
                return;
            }
            View findFocus = findFocus();
            C0831f infoForAnyChild = findFocus != null ? infoForAnyChild(findFocus) : null;
            if (infoForAnyChild != null && infoForAnyChild.f4114b == this.mCurItem) {
                return;
            }
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt2 = getChildAt(i12);
                C0831f infoForChild2 = infoForChild(childAt2);
                if (infoForChild2 != null && infoForChild2.f4114b == this.mCurItem && childAt2.requestFocus(2)) {
                    return;
                }
            }
        }
    }

    public void removeOnAdapterChangeListener(AbstractC0834i abstractC0834i) {
        List<AbstractC0834i> list = this.mAdapterChangeListeners;
        if (list != null) {
            list.remove(abstractC0834i);
        }
    }

    public void removeOnPageChangeListener(AbstractC0835j abstractC0835j) {
        List<AbstractC0835j> list = this.mOnPageChangeListeners;
        if (list != null) {
            list.remove(abstractC0835j);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.mInLayout) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(AbstractC0842a abstractC0842a) {
        AbstractC0842a abstractC0842a2 = this.mAdapter;
        if (abstractC0842a2 != null) {
            abstractC0842a2.m23875r(null);
            this.mAdapter.mo23873t(this);
            for (int i = 0; i < this.mItems.size(); i++) {
                C0831f c0831f = this.mItems.get(i);
                this.mAdapter.mo4975b(this, c0831f.f4114b, c0831f.f4113a);
            }
            this.mAdapter.mo23884d(this);
            this.mItems.clear();
            removeNonDecorViews();
            this.mCurItem = 0;
            scrollTo(0, 0);
        }
        AbstractC0842a abstractC0842a3 = this.mAdapter;
        this.mAdapter = abstractC0842a;
        this.mExpectedAdapterCount = 0;
        if (abstractC0842a != null) {
            if (this.mObserver == null) {
                this.mObserver = new C0837l();
            }
            this.mAdapter.m23875r(this.mObserver);
            this.mPopulatePending = false;
            boolean z = this.mFirstLayout;
            this.mFirstLayout = true;
            this.mExpectedAdapterCount = this.mAdapter.mo4974e();
            if (this.mRestoredCurItem >= 0) {
                this.mAdapter.mo23879n(this.mRestoredAdapterState, this.mRestoredClassLoader);
                setCurrentItemInternal(this.mRestoredCurItem, false, true);
                this.mRestoredCurItem = -1;
                this.mRestoredAdapterState = null;
                this.mRestoredClassLoader = null;
            } else if (!z) {
                populate();
            } else {
                requestLayout();
            }
        }
        List<AbstractC0834i> list = this.mAdapterChangeListeners;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.mAdapterChangeListeners.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.mAdapterChangeListeners.get(i2).mo9796a(this, abstractC0842a3, abstractC0842a);
        }
    }

    public void setCurrentItem(int i) {
        this.mPopulatePending = false;
        setCurrentItemInternal(i, !this.mFirstLayout, false);
    }

    public void setCurrentItem(int i, boolean z) {
        this.mPopulatePending = false;
        setCurrentItemInternal(i, z, false);
    }

    void setCurrentItemInternal(int i, boolean z, boolean z2) {
        setCurrentItemInternal(i, z, z2, 0);
    }

    void setCurrentItemInternal(int i, boolean z, boolean z2, int i2) {
        AbstractC0842a abstractC0842a = this.mAdapter;
        boolean z3 = false;
        if (abstractC0842a == null || abstractC0842a.mo4974e() <= 0) {
            setScrollingCacheEnabled(false);
        } else if (z2 || this.mCurItem != i || this.mItems.size() == 0) {
            if (i < 0) {
                i = 0;
            } else if (i >= this.mAdapter.mo4974e()) {
                i = this.mAdapter.mo4974e() - 1;
            }
            int i3 = this.mOffscreenPageLimit;
            int i4 = this.mCurItem;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.mItems.size(); i5++) {
                    this.mItems.get(i5).f4115c = true;
                }
            }
            if (this.mCurItem != i) {
                z3 = true;
            }
            if (!this.mFirstLayout) {
                populate(i);
                scrollToItem(i, z, i2, z3);
                return;
            }
            this.mCurItem = i;
            if (z3) {
                dispatchOnPageSelected(i);
            }
            requestLayout();
        } else {
            setScrollingCacheEnabled(false);
        }
    }

    public AbstractC0835j setInternalPageChangeListener(AbstractC0835j abstractC0835j) {
        AbstractC0835j abstractC0835j2 = this.mInternalPageChangeListener;
        this.mInternalPageChangeListener = abstractC0835j;
        return abstractC0835j2;
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w(TAG, "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.mOffscreenPageLimit) {
            this.mOffscreenPageLimit = i;
            populate();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(AbstractC0835j abstractC0835j) {
        this.mOnPageChangeListener = abstractC0835j;
    }

    public void setPageMargin(int i) {
        int i2 = this.mPageMargin;
        this.mPageMargin = i;
        int width = getWidth();
        recomputeScrollPosition(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(C0464b.m25680d(getContext(), i));
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.mMarginDrawable = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setPageTransformer(boolean z, AbstractC0836k abstractC0836k) {
        setPageTransformer(z, abstractC0836k, 2);
    }

    public void setPageTransformer(boolean z, AbstractC0836k abstractC0836k, int i) {
        int i2 = 1;
        boolean z2 = abstractC0836k != null;
        boolean z3 = z2 != (this.mPageTransformer != null);
        this.mPageTransformer = abstractC0836k;
        setChildrenDrawingOrderEnabled(z2);
        if (z2) {
            if (z) {
                i2 = 2;
            }
            this.mDrawingOrder = i2;
            this.mPageTransformerLayerType = i;
        } else {
            this.mDrawingOrder = 0;
        }
        if (z3) {
            populate();
        }
    }

    void setScrollState(int i) {
        if (this.mScrollState == i) {
            return;
        }
        this.mScrollState = i;
        if (this.mPageTransformer != null) {
            enableLayers(i != 0);
        }
        dispatchOnScrollStateChanged(i);
    }

    void smoothScrollTo(int i, int i2) {
        smoothScrollTo(i, i2, 0);
    }

    void smoothScrollTo(int i, int i2, int i3) {
        int scrollX;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.mScroller;
        if (scroller != null && !scroller.isFinished()) {
            scrollX = this.mIsScrollStarted ? this.mScroller.getCurrX() : this.mScroller.getStartX();
            this.mScroller.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            scrollX = getScrollX();
        }
        int i4 = scrollX;
        int scrollY = getScrollY();
        int i5 = i - i4;
        int i6 = i2 - scrollY;
        if (i5 == 0 && i6 == 0) {
            completeScroll(false);
            populate();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i7 = clientWidth / 2;
        float f = clientWidth;
        float f2 = i7;
        float m23894x52ac447 = f2 + (m23894x52ac447(Math.min(1.0f, (Math.abs(i5) * 1.0f) / f)) * f2);
        int abs = Math.abs(i3);
        int min = Math.min(abs > 0 ? Math.round(Math.abs(m23894x52ac447 / abs) * 1000.0f) * 4 : (int) (((Math.abs(i5) / ((f * this.mAdapter.m23883h(this.mCurItem)) + this.mPageMargin)) + 1.0f) * 100.0f), 600);
        this.mIsScrollStarted = false;
        this.mScroller.startScroll(i4, scrollY, i5, i6, min);
        C1158w.m22594d0(this);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mMarginDrawable;
    }
}
