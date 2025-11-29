package android.support.p036v7.widget;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.p036v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.autonavi.amap.mapcore.tools.GlMapUtil;
import com.zhihu.matisse.filter.Filter;
import java.util.List;

/* renamed from: android.support.v7.widget.LinearLayoutManager */
/* loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.AbstractC0658i implements RecyclerView.AbstractC0675t.AbstractC0677b {
    static final boolean DEBUG = false;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = Integer.MIN_VALUE;
    private static final float MAX_SCROLL_FACTOR = 0.33333334f;
    private static final String TAG = "LinearLayoutManager";
    public static final int VERTICAL = 1;
    final C0636a mAnchorInfo;
    private int mInitialPrefetchItemCount;
    private boolean mLastStackFromEnd;
    private final C0637b mLayoutChunkResult;
    private C0638c mLayoutState;
    int mOrientation;
    OrientationHelper mOrientationHelper;
    C0639d mPendingSavedState;
    int mPendingScrollPosition;
    int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private boolean mReverseLayout;
    boolean mShouldReverseLayout;
    private boolean mSmoothScrollbarEnabled;
    private boolean mStackFromEnd;

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onAnchorReady(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar, C0636a aVar, int i) {
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    public LinearLayoutManager(Context context, int i, boolean z) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new C0636a();
        this.mLayoutChunkResult = new C0637b();
        this.mInitialPrefetchItemCount = 2;
        setOrientation(i);
        setReverseLayout(z);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new C0636a();
        this.mLayoutChunkResult = new C0637b();
        this.mInitialPrefetchItemCount = 2;
        RecyclerView.AbstractC0658i.C0662b properties = getProperties(context, attributeSet, i, i2);
        setOrientation(properties.f3515a);
        setReverseLayout(properties.f3517c);
        setStackFromEnd(properties.f3518d);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public RecyclerView.C0663j generateDefaultLayoutParams() {
        return new RecyclerView.C0663j(-2, -2);
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    public void setRecycleChildrenOnDetach(boolean z) {
        this.mRecycleChildrenOnDetach = z;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.C0670p pVar) {
        super.onDetachedFromWindow(recyclerView, pVar);
        if (this.mRecycleChildrenOnDetach) {
            removeAndRecycleAllViews(pVar);
            pVar.m22725a();
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(findFirstVisibleItemPosition());
            accessibilityEvent.setToIndex(findLastVisibleItemPosition());
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public Parcelable onSaveInstanceState() {
        C0639d dVar = this.mPendingSavedState;
        if (dVar != null) {
            return new C0639d(dVar);
        }
        C0639d dVar2 = new C0639d();
        if (getChildCount() > 0) {
            ensureLayoutState();
            boolean z = this.mLastStackFromEnd ^ this.mShouldReverseLayout;
            dVar2.f3496c = z;
            if (z) {
                View childClosestToEnd = getChildClosestToEnd();
                dVar2.f3495b = this.mOrientationHelper.mo22144d() - this.mOrientationHelper.mo22147b(childClosestToEnd);
                dVar2.f3494a = getPosition(childClosestToEnd);
            } else {
                View childClosestToStart = getChildClosestToStart();
                dVar2.f3494a = getPosition(childClosestToStart);
                dVar2.f3495b = this.mOrientationHelper.mo22148a(childClosestToStart) - this.mOrientationHelper.mo22146c();
            }
        } else {
            dVar2.m22772b();
        }
        return dVar2;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof C0639d) {
            this.mPendingSavedState = (C0639d) parcelable;
            requestLayout();
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public boolean canScrollHorizontally() {
        return this.mOrientation == 0;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public boolean canScrollVertically() {
        return this.mOrientation == 1;
    }

    public void setStackFromEnd(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (this.mStackFromEnd != z) {
            this.mStackFromEnd = z;
            requestLayout();
        }
    }

    public boolean getStackFromEnd() {
        return this.mStackFromEnd;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public void setOrientation(int i) {
        if (i == 0 || i == 1) {
            assertNotInLayoutOrScroll(null);
            if (i != this.mOrientation || this.mOrientationHelper == null) {
                this.mOrientationHelper = OrientationHelper.m22152a(this, i);
                this.mAnchorInfo.f3473a = this.mOrientationHelper;
                this.mOrientation = i;
                requestLayout();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("invalid orientation:" + i);
    }

    private void resolveShouldLayoutReverse() {
        if (this.mOrientation == 1 || !isLayoutRTL()) {
            this.mShouldReverseLayout = this.mReverseLayout;
        } else {
            this.mShouldReverseLayout = !this.mReverseLayout;
        }
    }

    public boolean getReverseLayout() {
        return this.mReverseLayout;
    }

    public void setReverseLayout(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (z != this.mReverseLayout) {
            this.mReverseLayout = z;
            requestLayout();
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public View findViewByPosition(int i) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        int position = i - getPosition(getChildAt(0));
        if (position >= 0 && position < childCount) {
            View childAt = getChildAt(position);
            if (getPosition(childAt) == i) {
                return childAt;
            }
        }
        return super.findViewByPosition(i);
    }

    protected int getExtraLayoutSpace(RecyclerView.C0678u uVar) {
        if (uVar.m22653d()) {
            return this.mOrientationHelper.mo22140f();
        }
        return 0;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C0678u uVar, int i) {
        LinearSmoothScroller atVar = new LinearSmoothScroller(recyclerView.getContext());
        atVar.m22671c(i);
        startSmoothScroll(atVar);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0675t.AbstractC0677b
    public PointF computeScrollVectorForPosition(int i) {
        if (getChildCount() == 0) {
            return null;
        }
        boolean z = false;
        int i2 = 1;
        if (i < getPosition(getChildAt(0))) {
            z = true;
        }
        if (z != this.mShouldReverseLayout) {
            i2 = -1;
        }
        if (this.mOrientation == 0) {
            return new PointF(i2, 0.0f);
        }
        return new PointF(0.0f, i2);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onLayoutChildren(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        int i;
        int i2;
        int i3;
        int i4;
        View findViewByPosition;
        int i5;
        int i6 = -1;
        if (!(this.mPendingSavedState == null && this.mPendingScrollPosition == -1) && uVar.m22652e() == 0) {
            removeAndRecycleAllViews(pVar);
            return;
        }
        C0639d dVar = this.mPendingSavedState;
        if (dVar != null && dVar.m22773a()) {
            this.mPendingScrollPosition = this.mPendingSavedState.f3494a;
        }
        ensureLayoutState();
        this.mLayoutState.f3482a = false;
        resolveShouldLayoutReverse();
        View focusedChild = getFocusedChild();
        if (!this.mAnchorInfo.f3477e || this.mPendingScrollPosition != -1 || this.mPendingSavedState != null) {
            this.mAnchorInfo.m22785a();
            C0636a aVar = this.mAnchorInfo;
            aVar.f3476d = this.mShouldReverseLayout ^ this.mStackFromEnd;
            updateAnchorInfoForLayout(pVar, uVar, aVar);
            this.mAnchorInfo.f3477e = true;
        } else if (focusedChild != null && (this.mOrientationHelper.mo22148a(focusedChild) >= this.mOrientationHelper.mo22144d() || this.mOrientationHelper.mo22147b(focusedChild) <= this.mOrientationHelper.mo22146c())) {
            this.mAnchorInfo.m22784a(focusedChild, getPosition(focusedChild));
        }
        int extraLayoutSpace = getExtraLayoutSpace(uVar);
        if (this.mLayoutState.f3491j >= 0) {
            i = extraLayoutSpace;
            extraLayoutSpace = 0;
        } else {
            i = 0;
        }
        int c = extraLayoutSpace + this.mOrientationHelper.mo22146c();
        int g = i + this.mOrientationHelper.mo22138g();
        if (!(!uVar.m22658a() || (i4 = this.mPendingScrollPosition) == -1 || this.mPendingScrollPositionOffset == Integer.MIN_VALUE || (findViewByPosition = findViewByPosition(i4)) == null)) {
            if (this.mShouldReverseLayout) {
                i5 = (this.mOrientationHelper.mo22144d() - this.mOrientationHelper.mo22147b(findViewByPosition)) - this.mPendingScrollPositionOffset;
            } else {
                i5 = this.mPendingScrollPositionOffset - (this.mOrientationHelper.mo22148a(findViewByPosition) - this.mOrientationHelper.mo22146c());
            }
            if (i5 > 0) {
                c += i5;
            } else {
                g -= i5;
            }
        }
        if (this.mAnchorInfo.f3476d) {
            if (this.mShouldReverseLayout) {
                i6 = 1;
            }
        } else if (!this.mShouldReverseLayout) {
            i6 = 1;
        }
        onAnchorReady(pVar, uVar, this.mAnchorInfo, i6);
        detachAndScrapAttachedViews(pVar);
        this.mLayoutState.f3493l = resolveIsInfinite();
        this.mLayoutState.f3490i = uVar.m22658a();
        if (this.mAnchorInfo.f3476d) {
            updateLayoutStateToFillStart(this.mAnchorInfo);
            C0638c cVar = this.mLayoutState;
            cVar.f3489h = c;
            fill(pVar, cVar, uVar, false);
            i3 = this.mLayoutState.f3483b;
            int i7 = this.mLayoutState.f3485d;
            if (this.mLayoutState.f3484c > 0) {
                g += this.mLayoutState.f3484c;
            }
            updateLayoutStateToFillEnd(this.mAnchorInfo);
            C0638c cVar2 = this.mLayoutState;
            cVar2.f3489h = g;
            cVar2.f3485d += this.mLayoutState.f3486e;
            fill(pVar, this.mLayoutState, uVar, false);
            i2 = this.mLayoutState.f3483b;
            if (this.mLayoutState.f3484c > 0) {
                int i8 = this.mLayoutState.f3484c;
                updateLayoutStateToFillStart(i7, i3);
                C0638c cVar3 = this.mLayoutState;
                cVar3.f3489h = i8;
                fill(pVar, cVar3, uVar, false);
                i3 = this.mLayoutState.f3483b;
            }
        } else {
            updateLayoutStateToFillEnd(this.mAnchorInfo);
            C0638c cVar4 = this.mLayoutState;
            cVar4.f3489h = g;
            fill(pVar, cVar4, uVar, false);
            i2 = this.mLayoutState.f3483b;
            int i9 = this.mLayoutState.f3485d;
            if (this.mLayoutState.f3484c > 0) {
                c += this.mLayoutState.f3484c;
            }
            updateLayoutStateToFillStart(this.mAnchorInfo);
            C0638c cVar5 = this.mLayoutState;
            cVar5.f3489h = c;
            cVar5.f3485d += this.mLayoutState.f3486e;
            fill(pVar, this.mLayoutState, uVar, false);
            i3 = this.mLayoutState.f3483b;
            if (this.mLayoutState.f3484c > 0) {
                int i10 = this.mLayoutState.f3484c;
                updateLayoutStateToFillEnd(i9, i2);
                C0638c cVar6 = this.mLayoutState;
                cVar6.f3489h = i10;
                fill(pVar, cVar6, uVar, false);
                i2 = this.mLayoutState.f3483b;
            }
        }
        if (getChildCount() > 0) {
            if (this.mShouldReverseLayout ^ this.mStackFromEnd) {
                int fixLayoutEndGap = fixLayoutEndGap(i2, pVar, uVar, true);
                int i11 = i3 + fixLayoutEndGap;
                int i12 = i2 + fixLayoutEndGap;
                int fixLayoutStartGap = fixLayoutStartGap(i11, pVar, uVar, false);
                i3 = i11 + fixLayoutStartGap;
                i2 = i12 + fixLayoutStartGap;
            } else {
                int fixLayoutStartGap2 = fixLayoutStartGap(i3, pVar, uVar, true);
                int i13 = i3 + fixLayoutStartGap2;
                int i14 = i2 + fixLayoutStartGap2;
                int fixLayoutEndGap2 = fixLayoutEndGap(i14, pVar, uVar, false);
                i3 = i13 + fixLayoutEndGap2;
                i2 = i14 + fixLayoutEndGap2;
            }
        }
        layoutForPredictiveAnimations(pVar, uVar, i3, i2);
        if (!uVar.m22658a()) {
            this.mOrientationHelper.m22154a();
        } else {
            this.mAnchorInfo.m22785a();
        }
        this.mLastStackFromEnd = this.mStackFromEnd;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onLayoutCompleted(RecyclerView.C0678u uVar) {
        super.onLayoutCompleted(uVar);
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mAnchorInfo.m22785a();
    }

    private void layoutForPredictiveAnimations(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar, int i, int i2) {
        if (uVar.m22655b() && getChildCount() != 0 && !uVar.m22658a() && supportsPredictiveItemAnimations()) {
            List<RecyclerView.AbstractC0681x> c = pVar.m22704c();
            int size = c.size();
            int position = getPosition(getChildAt(0));
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                RecyclerView.AbstractC0681x xVar = c.get(i5);
                if (!xVar.isRemoved()) {
                    char c2 = 1;
                    if ((xVar.getLayoutPosition() < position) != this.mShouldReverseLayout) {
                        c2 = 65535;
                    }
                    if (c2 == 65535) {
                        i3 += this.mOrientationHelper.mo22141e(xVar.itemView);
                    } else {
                        i4 += this.mOrientationHelper.mo22141e(xVar.itemView);
                    }
                }
            }
            this.mLayoutState.f3492k = c;
            if (i3 > 0) {
                updateLayoutStateToFillStart(getPosition(getChildClosestToStart()), i);
                C0638c cVar = this.mLayoutState;
                cVar.f3489h = i3;
                cVar.f3484c = 0;
                cVar.m22779a();
                fill(pVar, this.mLayoutState, uVar, false);
            }
            if (i4 > 0) {
                updateLayoutStateToFillEnd(getPosition(getChildClosestToEnd()), i2);
                C0638c cVar2 = this.mLayoutState;
                cVar2.f3489h = i4;
                cVar2.f3484c = 0;
                cVar2.m22779a();
                fill(pVar, this.mLayoutState, uVar, false);
            }
            this.mLayoutState.f3492k = null;
        }
    }

    private void updateAnchorInfoForLayout(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar, C0636a aVar) {
        if (!updateAnchorFromPendingData(uVar, aVar) && !updateAnchorFromChildren(pVar, uVar, aVar)) {
            aVar.m22782b();
            aVar.f3474b = this.mStackFromEnd ? uVar.m22652e() - 1 : 0;
        }
    }

    private boolean updateAnchorFromChildren(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar, C0636a aVar) {
        View view;
        int i;
        boolean z = false;
        if (getChildCount() == 0) {
            return false;
        }
        View focusedChild = getFocusedChild();
        if (focusedChild != null && aVar.m22783a(focusedChild, uVar)) {
            aVar.m22784a(focusedChild, getPosition(focusedChild));
            return true;
        } else if (this.mLastStackFromEnd != this.mStackFromEnd) {
            return false;
        } else {
            if (aVar.f3476d) {
                view = findReferenceChildClosestToEnd(pVar, uVar);
            } else {
                view = findReferenceChildClosestToStart(pVar, uVar);
            }
            if (view == null) {
                return false;
            }
            aVar.m22781b(view, getPosition(view));
            if (!uVar.m22658a() && supportsPredictiveItemAnimations()) {
                if (this.mOrientationHelper.mo22148a(view) >= this.mOrientationHelper.mo22144d() || this.mOrientationHelper.mo22147b(view) < this.mOrientationHelper.mo22146c()) {
                    z = true;
                }
                if (z) {
                    if (aVar.f3476d) {
                        i = this.mOrientationHelper.mo22144d();
                    } else {
                        i = this.mOrientationHelper.mo22146c();
                    }
                    aVar.f3475c = i;
                }
            }
            return true;
        }
    }

    private boolean updateAnchorFromPendingData(RecyclerView.C0678u uVar, C0636a aVar) {
        int i;
        int i2;
        boolean z = false;
        if (uVar.m22658a() || (i = this.mPendingScrollPosition) == -1) {
            return false;
        }
        if (i < 0 || i >= uVar.m22652e()) {
            this.mPendingScrollPosition = -1;
            this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
            return false;
        }
        aVar.f3474b = this.mPendingScrollPosition;
        C0639d dVar = this.mPendingSavedState;
        if (dVar != null && dVar.m22773a()) {
            aVar.f3476d = this.mPendingSavedState.f3496c;
            if (aVar.f3476d) {
                aVar.f3475c = this.mOrientationHelper.mo22144d() - this.mPendingSavedState.f3495b;
            } else {
                aVar.f3475c = this.mOrientationHelper.mo22146c() + this.mPendingSavedState.f3495b;
            }
            return true;
        } else if (this.mPendingScrollPositionOffset == Integer.MIN_VALUE) {
            View findViewByPosition = findViewByPosition(this.mPendingScrollPosition);
            if (findViewByPosition == null) {
                if (getChildCount() > 0) {
                    if ((this.mPendingScrollPosition < getPosition(getChildAt(0))) == this.mShouldReverseLayout) {
                        z = true;
                    }
                    aVar.f3476d = z;
                }
                aVar.m22782b();
            } else if (this.mOrientationHelper.mo22141e(findViewByPosition) > this.mOrientationHelper.mo22140f()) {
                aVar.m22782b();
                return true;
            } else if (this.mOrientationHelper.mo22148a(findViewByPosition) - this.mOrientationHelper.mo22146c() < 0) {
                aVar.f3475c = this.mOrientationHelper.mo22146c();
                aVar.f3476d = false;
                return true;
            } else if (this.mOrientationHelper.mo22144d() - this.mOrientationHelper.mo22147b(findViewByPosition) < 0) {
                aVar.f3475c = this.mOrientationHelper.mo22144d();
                aVar.f3476d = true;
                return true;
            } else {
                if (aVar.f3476d) {
                    i2 = this.mOrientationHelper.mo22147b(findViewByPosition) + this.mOrientationHelper.m22151b();
                } else {
                    i2 = this.mOrientationHelper.mo22148a(findViewByPosition);
                }
                aVar.f3475c = i2;
            }
            return true;
        } else {
            boolean z2 = this.mShouldReverseLayout;
            aVar.f3476d = z2;
            if (z2) {
                aVar.f3475c = this.mOrientationHelper.mo22144d() - this.mPendingScrollPositionOffset;
            } else {
                aVar.f3475c = this.mOrientationHelper.mo22146c() + this.mPendingScrollPositionOffset;
            }
            return true;
        }
    }

    private int fixLayoutEndGap(int i, RecyclerView.C0670p pVar, RecyclerView.C0678u uVar, boolean z) {
        int d;
        int d2 = this.mOrientationHelper.mo22144d() - i;
        if (d2 <= 0) {
            return 0;
        }
        int i2 = -scrollBy(-d2, pVar, uVar);
        int i3 = i + i2;
        if (!z || (d = this.mOrientationHelper.mo22144d() - i3) <= 0) {
            return i2;
        }
        this.mOrientationHelper.mo22149a(d);
        return d + i2;
    }

    private int fixLayoutStartGap(int i, RecyclerView.C0670p pVar, RecyclerView.C0678u uVar, boolean z) {
        int c;
        int c2 = i - this.mOrientationHelper.mo22146c();
        if (c2 <= 0) {
            return 0;
        }
        int i2 = -scrollBy(c2, pVar, uVar);
        int i3 = i + i2;
        if (!z || (c = i3 - this.mOrientationHelper.mo22146c()) <= 0) {
            return i2;
        }
        this.mOrientationHelper.mo22149a(-c);
        return i2 - c;
    }

    private void updateLayoutStateToFillEnd(C0636a aVar) {
        updateLayoutStateToFillEnd(aVar.f3474b, aVar.f3475c);
    }

    private void updateLayoutStateToFillEnd(int i, int i2) {
        this.mLayoutState.f3484c = this.mOrientationHelper.mo22144d() - i2;
        this.mLayoutState.f3486e = this.mShouldReverseLayout ? -1 : 1;
        C0638c cVar = this.mLayoutState;
        cVar.f3485d = i;
        cVar.f3487f = 1;
        cVar.f3483b = i2;
        cVar.f3488g = Integer.MIN_VALUE;
    }

    private void updateLayoutStateToFillStart(C0636a aVar) {
        updateLayoutStateToFillStart(aVar.f3474b, aVar.f3475c);
    }

    private void updateLayoutStateToFillStart(int i, int i2) {
        this.mLayoutState.f3484c = i2 - this.mOrientationHelper.mo22146c();
        C0638c cVar = this.mLayoutState;
        cVar.f3485d = i;
        cVar.f3486e = this.mShouldReverseLayout ? 1 : -1;
        C0638c cVar2 = this.mLayoutState;
        cVar2.f3487f = -1;
        cVar2.f3483b = i2;
        cVar2.f3488g = Integer.MIN_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void ensureLayoutState() {
        if (this.mLayoutState == null) {
            this.mLayoutState = createLayoutState();
        }
    }

    C0638c createLayoutState() {
        return new C0638c();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void scrollToPosition(int i) {
        this.mPendingScrollPosition = i;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        C0639d dVar = this.mPendingSavedState;
        if (dVar != null) {
            dVar.m22772b();
        }
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i, int i2) {
        this.mPendingScrollPosition = i;
        this.mPendingScrollPositionOffset = i2;
        C0639d dVar = this.mPendingSavedState;
        if (dVar != null) {
            dVar.m22772b();
        }
        requestLayout();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int scrollHorizontallyBy(int i, RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        if (this.mOrientation == 1) {
            return 0;
        }
        return scrollBy(i, pVar, uVar);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int scrollVerticallyBy(int i, RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        if (this.mOrientation == 0) {
            return 0;
        }
        return scrollBy(i, pVar, uVar);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int computeHorizontalScrollOffset(RecyclerView.C0678u uVar) {
        return computeScrollOffset(uVar);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int computeVerticalScrollOffset(RecyclerView.C0678u uVar) {
        return computeScrollOffset(uVar);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int computeHorizontalScrollExtent(RecyclerView.C0678u uVar) {
        return computeScrollExtent(uVar);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int computeVerticalScrollExtent(RecyclerView.C0678u uVar) {
        return computeScrollExtent(uVar);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int computeHorizontalScrollRange(RecyclerView.C0678u uVar) {
        return computeScrollRange(uVar);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int computeVerticalScrollRange(RecyclerView.C0678u uVar) {
        return computeScrollRange(uVar);
    }

    private int computeScrollOffset(RecyclerView.C0678u uVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return ScrollbarHelper.m22089a(uVar, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    private int computeScrollExtent(RecyclerView.C0678u uVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return ScrollbarHelper.m22090a(uVar, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    private int computeScrollRange(RecyclerView.C0678u uVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return ScrollbarHelper.m22088b(uVar, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    public void setSmoothScrollbarEnabled(boolean z) {
        this.mSmoothScrollbarEnabled = z;
    }

    public boolean isSmoothScrollbarEnabled() {
        return this.mSmoothScrollbarEnabled;
    }

    private void updateLayoutState(int i, int i2, boolean z, RecyclerView.C0678u uVar) {
        int i3;
        this.mLayoutState.f3493l = resolveIsInfinite();
        this.mLayoutState.f3489h = getExtraLayoutSpace(uVar);
        C0638c cVar = this.mLayoutState;
        cVar.f3487f = i;
        int i4 = -1;
        if (i == 1) {
            cVar.f3489h += this.mOrientationHelper.mo22138g();
            View childClosestToEnd = getChildClosestToEnd();
            C0638c cVar2 = this.mLayoutState;
            if (!this.mShouldReverseLayout) {
                i4 = 1;
            }
            cVar2.f3486e = i4;
            this.mLayoutState.f3485d = getPosition(childClosestToEnd) + this.mLayoutState.f3486e;
            this.mLayoutState.f3483b = this.mOrientationHelper.mo22147b(childClosestToEnd);
            i3 = this.mOrientationHelper.mo22147b(childClosestToEnd) - this.mOrientationHelper.mo22144d();
        } else {
            View childClosestToStart = getChildClosestToStart();
            this.mLayoutState.f3489h += this.mOrientationHelper.mo22146c();
            C0638c cVar3 = this.mLayoutState;
            if (this.mShouldReverseLayout) {
                i4 = 1;
            }
            cVar3.f3486e = i4;
            this.mLayoutState.f3485d = getPosition(childClosestToStart) + this.mLayoutState.f3486e;
            this.mLayoutState.f3483b = this.mOrientationHelper.mo22148a(childClosestToStart);
            i3 = (-this.mOrientationHelper.mo22148a(childClosestToStart)) + this.mOrientationHelper.mo22146c();
        }
        C0638c cVar4 = this.mLayoutState;
        cVar4.f3484c = i2;
        if (z) {
            cVar4.f3484c -= i3;
        }
        this.mLayoutState.f3488g = i3;
    }

    boolean resolveIsInfinite() {
        return this.mOrientationHelper.mo22137h() == 0 && this.mOrientationHelper.mo22142e() == 0;
    }

    void collectPrefetchPositionsForLayoutState(RecyclerView.C0678u uVar, C0638c cVar, RecyclerView.AbstractC0658i.AbstractC0661a aVar) {
        int i = cVar.f3485d;
        if (i >= 0 && i < uVar.m22652e()) {
            aVar.mo22245b(i, Math.max(0, cVar.f3488g));
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void collectInitialPrefetchPositions(int i, RecyclerView.AbstractC0658i.AbstractC0661a aVar) {
        int i2;
        boolean z;
        C0639d dVar = this.mPendingSavedState;
        int i3 = -1;
        if (dVar == null || !dVar.m22773a()) {
            resolveShouldLayoutReverse();
            z = this.mShouldReverseLayout;
            i2 = this.mPendingScrollPosition;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            z = this.mPendingSavedState.f3496c;
            i2 = this.mPendingSavedState.f3494a;
        }
        if (!z) {
            i3 = 1;
        }
        for (int i4 = 0; i4 < this.mInitialPrefetchItemCount && i2 >= 0 && i2 < i; i4++) {
            aVar.mo22245b(i2, 0);
            i2 += i3;
        }
    }

    public void setInitialPrefetchItemCount(int i) {
        this.mInitialPrefetchItemCount = i;
    }

    public int getInitialPrefetchItemCount() {
        return this.mInitialPrefetchItemCount;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.C0678u uVar, RecyclerView.AbstractC0658i.AbstractC0661a aVar) {
        if (this.mOrientation != 0) {
            i = i2;
        }
        if (getChildCount() != 0 && i != 0) {
            ensureLayoutState();
            updateLayoutState(i > 0 ? 1 : -1, Math.abs(i), true, uVar);
            collectPrefetchPositionsForLayoutState(uVar, this.mLayoutState, aVar);
        }
    }

    int scrollBy(int i, RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        this.mLayoutState.f3482a = true;
        ensureLayoutState();
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        updateLayoutState(i2, abs, true, uVar);
        int fill = this.mLayoutState.f3488g + fill(pVar, this.mLayoutState, uVar, false);
        if (fill < 0) {
            return 0;
        }
        if (abs > fill) {
            i = i2 * fill;
        }
        this.mOrientationHelper.mo22149a(-i);
        this.mLayoutState.f3491j = i;
        return i;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void assertNotInLayoutOrScroll(String str) {
        if (this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    private void recycleChildren(RecyclerView.C0670p pVar, int i, int i2) {
        if (i != i2) {
            if (i2 > i) {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    removeAndRecycleViewAt(i3, pVar);
                }
                return;
            }
            while (i > i2) {
                removeAndRecycleViewAt(i, pVar);
                i--;
            }
        }
    }

    private void recycleViewsFromStart(RecyclerView.C0670p pVar, int i) {
        if (i >= 0) {
            int childCount = getChildCount();
            if (this.mShouldReverseLayout) {
                int i2 = childCount - 1;
                for (int i3 = i2; i3 >= 0; i3--) {
                    View childAt = getChildAt(i3);
                    if (this.mOrientationHelper.mo22147b(childAt) > i || this.mOrientationHelper.mo22145c(childAt) > i) {
                        recycleChildren(pVar, i2, i3);
                        return;
                    }
                }
                return;
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt2 = getChildAt(i4);
                if (this.mOrientationHelper.mo22147b(childAt2) > i || this.mOrientationHelper.mo22145c(childAt2) > i) {
                    recycleChildren(pVar, 0, i4);
                    return;
                }
            }
        }
    }

    private void recycleViewsFromEnd(RecyclerView.C0670p pVar, int i) {
        int childCount = getChildCount();
        if (i >= 0) {
            int e = this.mOrientationHelper.mo22142e() - i;
            if (this.mShouldReverseLayout) {
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    if (this.mOrientationHelper.mo22148a(childAt) < e || this.mOrientationHelper.mo22143d(childAt) < e) {
                        recycleChildren(pVar, 0, i2);
                        return;
                    }
                }
                return;
            }
            int i3 = childCount - 1;
            for (int i4 = i3; i4 >= 0; i4--) {
                View childAt2 = getChildAt(i4);
                if (this.mOrientationHelper.mo22148a(childAt2) < e || this.mOrientationHelper.mo22143d(childAt2) < e) {
                    recycleChildren(pVar, i3, i4);
                    return;
                }
            }
        }
    }

    private void recycleByLayoutState(RecyclerView.C0670p pVar, C0638c cVar) {
        if (cVar.f3482a && !cVar.f3493l) {
            if (cVar.f3487f == -1) {
                recycleViewsFromEnd(pVar, cVar.f3488g);
            } else {
                recycleViewsFromStart(pVar, cVar.f3488g);
            }
        }
    }

    int fill(RecyclerView.C0670p pVar, C0638c cVar, RecyclerView.C0678u uVar, boolean z) {
        int i = cVar.f3484c;
        if (cVar.f3488g != Integer.MIN_VALUE) {
            if (cVar.f3484c < 0) {
                cVar.f3488g += cVar.f3484c;
            }
            recycleByLayoutState(pVar, cVar);
        }
        int i2 = cVar.f3484c + cVar.f3489h;
        C0637b bVar = this.mLayoutChunkResult;
        while (true) {
            if ((!cVar.f3493l && i2 <= 0) || !cVar.m22777a(uVar)) {
                break;
            }
            bVar.m22780a();
            layoutChunk(pVar, uVar, cVar, bVar);
            if (!bVar.f3479b) {
                cVar.f3483b += bVar.f3478a * cVar.f3487f;
                if (!bVar.f3480c || this.mLayoutState.f3492k != null || !uVar.m22658a()) {
                    cVar.f3484c -= bVar.f3478a;
                    i2 -= bVar.f3478a;
                }
                if (cVar.f3488g != Integer.MIN_VALUE) {
                    cVar.f3488g += bVar.f3478a;
                    if (cVar.f3484c < 0) {
                        cVar.f3488g += cVar.f3484c;
                    }
                    recycleByLayoutState(pVar, cVar);
                }
                if (z && bVar.f3481d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - cVar.f3484c;
    }

    void layoutChunk(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar, C0638c cVar, C0637b bVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        View a = cVar.m22778a(pVar);
        if (a == null) {
            bVar.f3479b = true;
            return;
        }
        RecyclerView.C0663j jVar = (RecyclerView.C0663j) a.getLayoutParams();
        if (cVar.f3492k == null) {
            if (this.mShouldReverseLayout == (cVar.f3487f == -1)) {
                addView(a);
            } else {
                addView(a, 0);
            }
        } else {
            if (this.mShouldReverseLayout == (cVar.f3487f == -1)) {
                addDisappearingView(a);
            } else {
                addDisappearingView(a, 0);
            }
        }
        measureChildWithMargins(a, 0, 0);
        bVar.f3478a = this.mOrientationHelper.mo22141e(a);
        if (this.mOrientation == 1) {
            if (isLayoutRTL()) {
                i5 = getWidth() - getPaddingRight();
                i4 = i5 - this.mOrientationHelper.mo22139f(a);
            } else {
                i4 = getPaddingLeft();
                i5 = this.mOrientationHelper.mo22139f(a) + i4;
            }
            if (cVar.f3487f == -1) {
                int i6 = cVar.f3483b;
                i3 = cVar.f3483b - bVar.f3478a;
                i2 = i5;
                i = i6;
            } else {
                int i7 = cVar.f3483b;
                i = cVar.f3483b + bVar.f3478a;
                i2 = i5;
                i3 = i7;
            }
        } else {
            int paddingTop = getPaddingTop();
            int f = this.mOrientationHelper.mo22139f(a) + paddingTop;
            if (cVar.f3487f == -1) {
                int i8 = cVar.f3483b;
                i4 = cVar.f3483b - bVar.f3478a;
                i3 = paddingTop;
                i2 = i8;
                i = f;
            } else {
                int i9 = cVar.f3483b;
                i2 = cVar.f3483b + bVar.f3478a;
                i3 = paddingTop;
                i = f;
                i4 = i9;
            }
        }
        layoutDecoratedWithMargins(a, i4, i3, i2, i);
        if (jVar.m22740d() || jVar.m22739e()) {
            bVar.f3480c = true;
        }
        bVar.f3481d = a.hasFocusable();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    boolean shouldMeasureTwice() {
        return (getHeightMode() == 1073741824 || getWidthMode() == 1073741824 || !hasFlexibleChildInBothOrientations()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int convertFocusDirectionToLayoutDirection(int i) {
        if (i == 17) {
            return this.mOrientation == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.mOrientation == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 66) {
            return this.mOrientation == 0 ? 1 : Integer.MIN_VALUE;
        }
        if (i == 130) {
            return this.mOrientation == 1 ? 1 : Integer.MIN_VALUE;
        }
        switch (i) {
            case 1:
                return (this.mOrientation != 1 && isLayoutRTL()) ? 1 : -1;
            case 2:
                return (this.mOrientation != 1 && isLayoutRTL()) ? -1 : 1;
            default:
                return Integer.MIN_VALUE;
        }
    }

    private View getChildClosestToStart() {
        return getChildAt(this.mShouldReverseLayout ? getChildCount() - 1 : 0);
    }

    private View getChildClosestToEnd() {
        return getChildAt(this.mShouldReverseLayout ? 0 : getChildCount() - 1);
    }

    private View findFirstVisibleChildClosestToStart(boolean z, boolean z2) {
        if (this.mShouldReverseLayout) {
            return findOneVisibleChild(getChildCount() - 1, -1, z, z2);
        }
        return findOneVisibleChild(0, getChildCount(), z, z2);
    }

    private View findFirstVisibleChildClosestToEnd(boolean z, boolean z2) {
        if (this.mShouldReverseLayout) {
            return findOneVisibleChild(0, getChildCount(), z, z2);
        }
        return findOneVisibleChild(getChildCount() - 1, -1, z, z2);
    }

    private View findReferenceChildClosestToEnd(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        return this.mShouldReverseLayout ? findFirstReferenceChild(pVar, uVar) : findLastReferenceChild(pVar, uVar);
    }

    private View findReferenceChildClosestToStart(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        return this.mShouldReverseLayout ? findLastReferenceChild(pVar, uVar) : findFirstReferenceChild(pVar, uVar);
    }

    private View findFirstReferenceChild(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        return findReferenceChild(pVar, uVar, 0, getChildCount(), uVar.m22652e());
    }

    private View findLastReferenceChild(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        return findReferenceChild(pVar, uVar, getChildCount() - 1, -1, uVar.m22652e());
    }

    View findReferenceChild(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar, int i, int i2, int i3) {
        ensureLayoutState();
        int c = this.mOrientationHelper.mo22146c();
        int d = this.mOrientationHelper.mo22144d();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View childAt = getChildAt(i);
            int position = getPosition(childAt);
            if (position >= 0 && position < i3) {
                if (((RecyclerView.C0663j) childAt.getLayoutParams()).m22740d()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else if (this.mOrientationHelper.mo22148a(childAt) < d && this.mOrientationHelper.mo22147b(childAt) >= c) {
                    return childAt;
                } else {
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    private View findPartiallyOrCompletelyInvisibleChildClosestToEnd(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        return this.mShouldReverseLayout ? findFirstPartiallyOrCompletelyInvisibleChild(pVar, uVar) : findLastPartiallyOrCompletelyInvisibleChild(pVar, uVar);
    }

    private View findPartiallyOrCompletelyInvisibleChildClosestToStart(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        return this.mShouldReverseLayout ? findLastPartiallyOrCompletelyInvisibleChild(pVar, uVar) : findFirstPartiallyOrCompletelyInvisibleChild(pVar, uVar);
    }

    private View findFirstPartiallyOrCompletelyInvisibleChild(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        return findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount());
    }

    private View findLastPartiallyOrCompletelyInvisibleChild(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        return findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1);
    }

    public int findFirstVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), false, true);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), true, false);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findLastVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, false, true);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, true, false);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    View findOneVisibleChild(int i, int i2, boolean z, boolean z2) {
        ensureLayoutState();
        int i3 = GlMapUtil.DEVICE_DISPLAY_DPI_HIGH;
        int i4 = z ? 24579 : GlMapUtil.DEVICE_DISPLAY_DPI_HIGH;
        if (!z2) {
            i3 = 0;
        }
        if (this.mOrientation == 0) {
            return this.mHorizontalBoundCheck.m21929a(i, i2, i4, i3);
        }
        return this.mVerticalBoundCheck.m21929a(i, i2, i4, i3);
    }

    View findOnePartiallyOrCompletelyInvisibleChild(int i, int i2) {
        int i3;
        int i4;
        ensureLayoutState();
        if ((i2 > i ? (char) 1 : i2 < i ? (char) 65535 : (char) 0) == 0) {
            return getChildAt(i);
        }
        if (this.mOrientationHelper.mo22148a(getChildAt(i)) < this.mOrientationHelper.mo22146c()) {
            i4 = 16644;
            i3 = 16388;
        } else {
            i4 = 4161;
            i3 = 4097;
        }
        if (this.mOrientation == 0) {
            return this.mHorizontalBoundCheck.m21929a(i, i2, i4, i3);
        }
        return this.mVerticalBoundCheck.m21929a(i, i2, i4, i3);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public View onFocusSearchFailed(View view, int i, RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        int convertFocusDirectionToLayoutDirection;
        View view2;
        View view3;
        resolveShouldLayoutReverse();
        if (getChildCount() == 0 || (convertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i)) == Integer.MIN_VALUE) {
            return null;
        }
        ensureLayoutState();
        ensureLayoutState();
        updateLayoutState(convertFocusDirectionToLayoutDirection, (int) (this.mOrientationHelper.mo22140f() * MAX_SCROLL_FACTOR), false, uVar);
        C0638c cVar = this.mLayoutState;
        cVar.f3488g = Integer.MIN_VALUE;
        cVar.f3482a = false;
        fill(pVar, cVar, uVar, true);
        if (convertFocusDirectionToLayoutDirection == -1) {
            view2 = findPartiallyOrCompletelyInvisibleChildClosestToStart(pVar, uVar);
        } else {
            view2 = findPartiallyOrCompletelyInvisibleChildClosestToEnd(pVar, uVar);
        }
        if (convertFocusDirectionToLayoutDirection == -1) {
            view3 = getChildClosestToStart();
        } else {
            view3 = getChildClosestToEnd();
        }
        if (!view3.hasFocusable()) {
            return view2;
        }
        if (view2 == null) {
            return null;
        }
        return view3;
    }

    private void logChildren() {
        Log.d(TAG, "internal representation of views on the screen");
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            Log.d(TAG, "item " + getPosition(childAt) + ", coord:" + this.mOrientationHelper.mo22148a(childAt));
        }
        Log.d(TAG, "==============");
    }

    void validateChildOrder() {
        Log.d(TAG, "validating child count " + getChildCount());
        if (getChildCount() >= 1) {
            boolean z = false;
            int position = getPosition(getChildAt(0));
            int a = this.mOrientationHelper.mo22148a(getChildAt(0));
            if (this.mShouldReverseLayout) {
                for (int i = 1; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    int position2 = getPosition(childAt);
                    int a2 = this.mOrientationHelper.mo22148a(childAt);
                    if (position2 < position) {
                        logChildren();
                        StringBuilder sb = new StringBuilder();
                        sb.append("detected invalid position. loc invalid? ");
                        if (a2 < a) {
                            z = true;
                        }
                        sb.append(z);
                        throw new RuntimeException(sb.toString());
                    } else if (a2 > a) {
                        logChildren();
                        throw new RuntimeException("detected invalid location");
                    }
                }
                return;
            }
            for (int i2 = 1; i2 < getChildCount(); i2++) {
                View childAt2 = getChildAt(i2);
                int position3 = getPosition(childAt2);
                int a3 = this.mOrientationHelper.mo22148a(childAt2);
                if (position3 < position) {
                    logChildren();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("detected invalid position. loc invalid? ");
                    if (a3 < a) {
                        z = true;
                    }
                    sb2.append(z);
                    throw new RuntimeException(sb2.toString());
                } else if (a3 < a) {
                    logChildren();
                    throw new RuntimeException("detected invalid location");
                }
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && this.mLastStackFromEnd == this.mStackFromEnd;
    }

    public void prepareForDrop(View view, View view2, int i, int i2) {
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        resolveShouldLayoutReverse();
        int position = getPosition(view);
        int position2 = getPosition(view2);
        char c = position < position2 ? (char) 1 : (char) 65535;
        if (this.mShouldReverseLayout) {
            if (c == 1) {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.mo22144d() - (this.mOrientationHelper.mo22148a(view2) + this.mOrientationHelper.mo22141e(view)));
            } else {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.mo22144d() - this.mOrientationHelper.mo22147b(view2));
            }
        } else if (c == 65535) {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.mo22148a(view2));
        } else {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.mo22147b(view2) - this.mOrientationHelper.mo22141e(view));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.v7.widget.LinearLayoutManager$c */
    /* loaded from: classes.dex */
    public static class C0638c {

        /* renamed from: b */
        int f3483b;

        /* renamed from: c */
        int f3484c;

        /* renamed from: d */
        int f3485d;

        /* renamed from: e */
        int f3486e;

        /* renamed from: f */
        int f3487f;

        /* renamed from: g */
        int f3488g;

        /* renamed from: j */
        int f3491j;

        /* renamed from: l */
        boolean f3493l;

        /* renamed from: a */
        boolean f3482a = true;

        /* renamed from: h */
        int f3489h = 0;

        /* renamed from: i */
        boolean f3490i = false;

        /* renamed from: k */
        List<RecyclerView.AbstractC0681x> f3492k = null;

        C0638c() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public boolean m22777a(RecyclerView.C0678u uVar) {
            int i = this.f3485d;
            return i >= 0 && i < uVar.m22652e();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public View m22778a(RecyclerView.C0670p pVar) {
            if (this.f3492k != null) {
                return m22775b();
            }
            View c = pVar.m22703c(this.f3485d);
            this.f3485d += this.f3486e;
            return c;
        }

        /* renamed from: b */
        private View m22775b() {
            int size = this.f3492k.size();
            for (int i = 0; i < size; i++) {
                View view = this.f3492k.get(i).itemView;
                RecyclerView.C0663j jVar = (RecyclerView.C0663j) view.getLayoutParams();
                if (!jVar.m22740d() && this.f3485d == jVar.m22738f()) {
                    m22776a(view);
                    return view;
                }
            }
            return null;
        }

        /* renamed from: a */
        public void m22779a() {
            m22776a((View) null);
        }

        /* renamed from: a */
        public void m22776a(View view) {
            View b = m22774b(view);
            if (b == null) {
                this.f3485d = -1;
            } else {
                this.f3485d = ((RecyclerView.C0663j) b.getLayoutParams()).m22738f();
            }
        }

        /* renamed from: b */
        public View m22774b(View view) {
            int f;
            int size = this.f3492k.size();
            View view2 = null;
            int i = Filter.MAX;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = this.f3492k.get(i2).itemView;
                RecyclerView.C0663j jVar = (RecyclerView.C0663j) view3.getLayoutParams();
                if (view3 != view && !jVar.m22740d() && (f = (jVar.m22738f() - this.f3485d) * this.f3486e) >= 0 && f < i) {
                    if (f == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i = f;
                }
            }
            return view2;
        }
    }

    /* renamed from: android.support.v7.widget.LinearLayoutManager$d */
    /* loaded from: classes.dex */
    public static class C0639d implements Parcelable {
        public static final Parcelable.Creator<C0639d> CREATOR = new Parcelable.Creator<C0639d>() { // from class: android.support.v7.widget.LinearLayoutManager.d.1
            /* renamed from: a */
            public C0639d createFromParcel(Parcel parcel) {
                return new C0639d(parcel);
            }

            /* renamed from: a */
            public C0639d[] newArray(int i) {
                return new C0639d[i];
            }
        };

        /* renamed from: a */
        int f3494a;

        /* renamed from: b */
        int f3495b;

        /* renamed from: c */
        boolean f3496c;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public C0639d() {
        }

        C0639d(Parcel parcel) {
            this.f3494a = parcel.readInt();
            this.f3495b = parcel.readInt();
            this.f3496c = parcel.readInt() != 1 ? false : true;
        }

        public C0639d(C0639d dVar) {
            this.f3494a = dVar.f3494a;
            this.f3495b = dVar.f3495b;
            this.f3496c = dVar.f3496c;
        }

        /* renamed from: a */
        boolean m22773a() {
            return this.f3494a >= 0;
        }

        /* renamed from: b */
        void m22772b() {
            this.f3494a = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f3494a);
            parcel.writeInt(this.f3495b);
            parcel.writeInt(this.f3496c ? 1 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.v7.widget.LinearLayoutManager$a */
    /* loaded from: classes.dex */
    public static class C0636a {

        /* renamed from: a */
        OrientationHelper f3473a;

        /* renamed from: b */
        int f3474b;

        /* renamed from: c */
        int f3475c;

        /* renamed from: d */
        boolean f3476d;

        /* renamed from: e */
        boolean f3477e;

        C0636a() {
            m22785a();
        }

        /* renamed from: a */
        void m22785a() {
            this.f3474b = -1;
            this.f3475c = Integer.MIN_VALUE;
            this.f3476d = false;
            this.f3477e = false;
        }

        /* renamed from: b */
        void m22782b() {
            int i;
            if (this.f3476d) {
                i = this.f3473a.mo22144d();
            } else {
                i = this.f3473a.mo22146c();
            }
            this.f3475c = i;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f3474b + ", mCoordinate=" + this.f3475c + ", mLayoutFromEnd=" + this.f3476d + ", mValid=" + this.f3477e + '}';
        }

        /* renamed from: a */
        boolean m22783a(View view, RecyclerView.C0678u uVar) {
            RecyclerView.C0663j jVar = (RecyclerView.C0663j) view.getLayoutParams();
            return !jVar.m22740d() && jVar.m22738f() >= 0 && jVar.m22738f() < uVar.m22652e();
        }

        /* renamed from: a */
        public void m22784a(View view, int i) {
            int b = this.f3473a.m22151b();
            if (b >= 0) {
                m22781b(view, i);
                return;
            }
            this.f3474b = i;
            if (this.f3476d) {
                int d = (this.f3473a.mo22144d() - b) - this.f3473a.mo22147b(view);
                this.f3475c = this.f3473a.mo22144d() - d;
                if (d > 0) {
                    int e = this.f3475c - this.f3473a.mo22141e(view);
                    int c = this.f3473a.mo22146c();
                    int min = e - (c + Math.min(this.f3473a.mo22148a(view) - c, 0));
                    if (min < 0) {
                        this.f3475c += Math.min(d, -min);
                        return;
                    }
                    return;
                }
                return;
            }
            int a = this.f3473a.mo22148a(view);
            int c2 = a - this.f3473a.mo22146c();
            this.f3475c = a;
            if (c2 > 0) {
                int d2 = (this.f3473a.mo22144d() - Math.min(0, (this.f3473a.mo22144d() - b) - this.f3473a.mo22147b(view))) - (a + this.f3473a.mo22141e(view));
                if (d2 < 0) {
                    this.f3475c -= Math.min(c2, -d2);
                }
            }
        }

        /* renamed from: b */
        public void m22781b(View view, int i) {
            if (this.f3476d) {
                this.f3475c = this.f3473a.mo22147b(view) + this.f3473a.m22151b();
            } else {
                this.f3475c = this.f3473a.mo22148a(view);
            }
            this.f3474b = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: android.support.v7.widget.LinearLayoutManager$b */
    /* loaded from: classes.dex */
    public static class C0637b {

        /* renamed from: a */
        public int f3478a;

        /* renamed from: b */
        public boolean f3479b;

        /* renamed from: c */
        public boolean f3480c;

        /* renamed from: d */
        public boolean f3481d;

        protected C0637b() {
        }

        /* renamed from: a */
        void m22780a() {
            this.f3478a = 0;
            this.f3479b = false;
            this.f3480c = false;
            this.f3481d = false;
        }
    }
}
