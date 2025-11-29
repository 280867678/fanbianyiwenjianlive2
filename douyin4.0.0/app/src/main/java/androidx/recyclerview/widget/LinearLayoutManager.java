package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.AbstractC0938f implements RecyclerView.AbstractC0953p.AbstractC0955b, ItemTouchHelper.AbstractC1041e {
    static final boolean DEBUG = false;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = Integer.MIN_VALUE;
    private static final float MAX_SCROLL_FACTOR = 0.33333334f;
    private static final String TAG = "LinearLayoutManager";
    public static final int VERTICAL = 1;
    final C0918a mAnchorInfo;
    private int mInitialPrefetchItemCount;
    private boolean mLastStackFromEnd;
    private final C0919b mLayoutChunkResult;
    private C0920c mLayoutState;
    int mOrientation;
    OrientationHelper mOrientationHelper;
    SavedState mPendingSavedState;
    int mPendingScrollPosition;
    int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private int[] mReusableIntPair;
    private boolean mReverseLayout;
    boolean mShouldReverseLayout;
    private boolean mSmoothScrollbarEnabled;
    private boolean mStackFromEnd;

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onAnchorReady(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar, C0918a aVar, int i) {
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
        this.mAnchorInfo = new C0918a();
        this.mLayoutChunkResult = new C0919b();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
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
        this.mAnchorInfo = new C0918a();
        this.mLayoutChunkResult = new C0919b();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        RecyclerView.AbstractC0938f.C0942b properties = getProperties(context, attributeSet, i, i2);
        setOrientation(properties.f7463a);
        setReverseLayout(properties.f7465c);
        setStackFromEnd(properties.f7466d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    public void setRecycleChildrenOnDetach(boolean z) {
        this.mRecycleChildrenOnDetach = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.C0949l lVar) {
        super.onDetachedFromWindow(recyclerView, lVar);
        if (this.mRecycleChildrenOnDetach) {
            removeAndRecycleAllViews(lVar);
            lVar.m36696a();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(findFirstVisibleItemPosition());
            accessibilityEvent.setToIndex(findLastVisibleItemPosition());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public Parcelable onSaveInstanceState() {
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        if (getChildCount() > 0) {
            ensureLayoutState();
            boolean z = this.mLastStackFromEnd ^ this.mShouldReverseLayout;
            savedState2.f7390c = z;
            if (z) {
                View childClosestToEnd = getChildClosestToEnd();
                savedState2.f7389b = this.mOrientationHelper.mo36007e() - this.mOrientationHelper.mo36011b(childClosestToEnd);
                savedState2.f7388a = getPosition(childClosestToEnd);
            } else {
                View childClosestToStart = getChildClosestToStart();
                savedState2.f7388a = getPosition(childClosestToStart);
                savedState2.f7389b = this.mOrientationHelper.mo36013a(childClosestToStart) - this.mOrientationHelper.mo36009d();
            }
        } else {
            savedState2.m36780b();
        }
        return savedState2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.mPendingSavedState = (SavedState) parcelable;
            if (this.mPendingScrollPosition != -1) {
                this.mPendingSavedState.m36780b();
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public boolean canScrollHorizontally() {
        return this.mOrientation == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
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
                this.mOrientationHelper = OrientationHelper.m36018a(this, i);
                this.mAnchorInfo.f7391a = this.mOrientationHelper;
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

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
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

    @Deprecated
    protected int getExtraLayoutSpace(RecyclerView.C0956q qVar) {
        if (qVar.m36631f()) {
            return this.mOrientationHelper.mo36003g();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void calculateExtraLayoutSpace(@NonNull RecyclerView.C0956q qVar, @NonNull int[] iArr) {
        int i;
        int extraLayoutSpace = getExtraLayoutSpace(qVar);
        if (this.mLayoutState.f7412m == -1) {
            i = 0;
        } else {
            i = extraLayoutSpace;
            extraLayoutSpace = 0;
        }
        iArr[0] = extraLayoutSpace;
        iArr[1] = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C0956q qVar, int i) {
        LinearSmoothScroller qVar2 = new LinearSmoothScroller(recyclerView.getContext());
        qVar2.setTargetPosition(i);
        startSmoothScroll(qVar2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0953p.AbstractC0955b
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

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onLayoutChildren(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        int i;
        int i2;
        int i3;
        View findViewByPosition;
        int i4;
        int i5 = -1;
        if (!(this.mPendingSavedState == null && this.mPendingScrollPosition == -1) && qVar.m36629h() == 0) {
            removeAndRecycleAllViews(lVar);
            return;
        }
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null && savedState.m36781a()) {
            this.mPendingScrollPosition = this.mPendingSavedState.f7388a;
        }
        ensureLayoutState();
        this.mLayoutState.f7407h = false;
        resolveShouldLayoutReverse();
        View focusedChild = getFocusedChild();
        if (!this.mAnchorInfo.f7395e || this.mPendingScrollPosition != -1 || this.mPendingSavedState != null) {
            this.mAnchorInfo.m36777a();
            C0918a aVar = this.mAnchorInfo;
            aVar.f7394d = this.mShouldReverseLayout ^ this.mStackFromEnd;
            updateAnchorInfoForLayout(lVar, qVar, aVar);
            this.mAnchorInfo.f7395e = true;
        } else if (focusedChild != null && (this.mOrientationHelper.mo36013a(focusedChild) >= this.mOrientationHelper.mo36007e() || this.mOrientationHelper.mo36011b(focusedChild) <= this.mOrientationHelper.mo36009d())) {
            this.mAnchorInfo.m36776a(focusedChild, getPosition(focusedChild));
        }
        C0920c cVar = this.mLayoutState;
        cVar.f7412m = cVar.f7417r >= 0 ? 1 : -1;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(qVar, iArr);
        int max = Math.max(0, this.mReusableIntPair[0]) + this.mOrientationHelper.mo36009d();
        int max2 = Math.max(0, this.mReusableIntPair[1]) + this.mOrientationHelper.mo36002h();
        if (!(!qVar.m36637b() || (i3 = this.mPendingScrollPosition) == -1 || this.mPendingScrollPositionOffset == Integer.MIN_VALUE || (findViewByPosition = findViewByPosition(i3)) == null)) {
            if (this.mShouldReverseLayout) {
                i4 = (this.mOrientationHelper.mo36007e() - this.mOrientationHelper.mo36011b(findViewByPosition)) - this.mPendingScrollPositionOffset;
            } else {
                i4 = this.mPendingScrollPositionOffset - (this.mOrientationHelper.mo36013a(findViewByPosition) - this.mOrientationHelper.mo36009d());
            }
            if (i4 > 0) {
                max += i4;
            } else {
                max2 -= i4;
            }
        }
        if (this.mAnchorInfo.f7394d) {
            if (this.mShouldReverseLayout) {
                i5 = 1;
            }
        } else if (!this.mShouldReverseLayout) {
            i5 = 1;
        }
        onAnchorReady(lVar, qVar, this.mAnchorInfo, i5);
        detachAndScrapAttachedViews(lVar);
        this.mLayoutState.f7419t = resolveIsInfinite();
        this.mLayoutState.f7416q = qVar.m36637b();
        this.mLayoutState.f7415p = 0;
        if (this.mAnchorInfo.f7394d) {
            updateLayoutStateToFillStart(this.mAnchorInfo);
            C0920c cVar2 = this.mLayoutState;
            cVar2.f7414o = max;
            fill(lVar, cVar2, qVar, false);
            i2 = this.mLayoutState.f7408i;
            int i6 = this.mLayoutState.f7410k;
            if (this.mLayoutState.f7409j > 0) {
                max2 += this.mLayoutState.f7409j;
            }
            updateLayoutStateToFillEnd(this.mAnchorInfo);
            C0920c cVar3 = this.mLayoutState;
            cVar3.f7414o = max2;
            cVar3.f7410k += this.mLayoutState.f7411l;
            fill(lVar, this.mLayoutState, qVar, false);
            i = this.mLayoutState.f7408i;
            if (this.mLayoutState.f7409j > 0) {
                int i7 = this.mLayoutState.f7409j;
                updateLayoutStateToFillStart(i6, i2);
                C0920c cVar4 = this.mLayoutState;
                cVar4.f7414o = i7;
                fill(lVar, cVar4, qVar, false);
                i2 = this.mLayoutState.f7408i;
            }
        } else {
            updateLayoutStateToFillEnd(this.mAnchorInfo);
            C0920c cVar5 = this.mLayoutState;
            cVar5.f7414o = max2;
            fill(lVar, cVar5, qVar, false);
            i = this.mLayoutState.f7408i;
            int i8 = this.mLayoutState.f7410k;
            if (this.mLayoutState.f7409j > 0) {
                max += this.mLayoutState.f7409j;
            }
            updateLayoutStateToFillStart(this.mAnchorInfo);
            C0920c cVar6 = this.mLayoutState;
            cVar6.f7414o = max;
            cVar6.f7410k += this.mLayoutState.f7411l;
            fill(lVar, this.mLayoutState, qVar, false);
            i2 = this.mLayoutState.f7408i;
            if (this.mLayoutState.f7409j > 0) {
                int i9 = this.mLayoutState.f7409j;
                updateLayoutStateToFillEnd(i8, i);
                C0920c cVar7 = this.mLayoutState;
                cVar7.f7414o = i9;
                fill(lVar, cVar7, qVar, false);
                i = this.mLayoutState.f7408i;
            }
        }
        if (getChildCount() > 0) {
            if (this.mShouldReverseLayout ^ this.mStackFromEnd) {
                int fixLayoutEndGap = fixLayoutEndGap(i, lVar, qVar, true);
                int i10 = i2 + fixLayoutEndGap;
                int i11 = i + fixLayoutEndGap;
                int fixLayoutStartGap = fixLayoutStartGap(i10, lVar, qVar, false);
                i2 = i10 + fixLayoutStartGap;
                i = i11 + fixLayoutStartGap;
            } else {
                int fixLayoutStartGap2 = fixLayoutStartGap(i2, lVar, qVar, true);
                int i12 = i2 + fixLayoutStartGap2;
                int i13 = i + fixLayoutStartGap2;
                int fixLayoutEndGap2 = fixLayoutEndGap(i13, lVar, qVar, false);
                i2 = i12 + fixLayoutEndGap2;
                i = i13 + fixLayoutEndGap2;
            }
        }
        layoutForPredictiveAnimations(lVar, qVar, i2, i);
        if (!qVar.m36637b()) {
            this.mOrientationHelper.m36017b();
        } else {
            this.mAnchorInfo.m36777a();
        }
        this.mLastStackFromEnd = this.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onLayoutCompleted(RecyclerView.C0956q qVar) {
        super.onLayoutCompleted(qVar);
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mAnchorInfo.m36777a();
    }

    private void layoutForPredictiveAnimations(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar, int i, int i2) {
        if (qVar.m36635c() && getChildCount() != 0 && !qVar.m36637b() && supportsPredictiveItemAnimations()) {
            List<RecyclerView.AbstractC0959t> c = lVar.m36674c();
            int size = c.size();
            int position = getPosition(getChildAt(0));
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                RecyclerView.AbstractC0959t tVar = c.get(i5);
                if (!tVar.isRemoved()) {
                    char c2 = 1;
                    if ((tVar.getLayoutPosition() < position) != this.mShouldReverseLayout) {
                        c2 = 65535;
                    }
                    if (c2 == 65535) {
                        i3 += this.mOrientationHelper.mo36006e(tVar.itemView);
                    } else {
                        i4 += this.mOrientationHelper.mo36006e(tVar.itemView);
                    }
                }
            }
            this.mLayoutState.f7418s = c;
            if (i3 > 0) {
                updateLayoutStateToFillStart(getPosition(getChildClosestToStart()), i);
                C0920c cVar = this.mLayoutState;
                cVar.f7414o = i3;
                cVar.f7409j = 0;
                cVar.m36771a();
                fill(lVar, this.mLayoutState, qVar, false);
            }
            if (i4 > 0) {
                updateLayoutStateToFillEnd(getPosition(getChildClosestToEnd()), i2);
                C0920c cVar2 = this.mLayoutState;
                cVar2.f7414o = i4;
                cVar2.f7409j = 0;
                cVar2.m36771a();
                fill(lVar, this.mLayoutState, qVar, false);
            }
            this.mLayoutState.f7418s = null;
        }
    }

    private void updateAnchorInfoForLayout(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar, C0918a aVar) {
        if (!updateAnchorFromPendingData(qVar, aVar) && !updateAnchorFromChildren(lVar, qVar, aVar)) {
            aVar.m36774b();
            aVar.f7392b = this.mStackFromEnd ? qVar.m36629h() - 1 : 0;
        }
    }

    private boolean updateAnchorFromChildren(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar, C0918a aVar) {
        View view;
        boolean z = false;
        if (getChildCount() == 0) {
            return false;
        }
        View focusedChild = getFocusedChild();
        if (focusedChild != null && aVar.m36775a(focusedChild, qVar)) {
            aVar.m36776a(focusedChild, getPosition(focusedChild));
            return true;
        } else if (this.mLastStackFromEnd != this.mStackFromEnd) {
            return false;
        } else {
            if (aVar.f7394d) {
                view = findReferenceChildClosestToEnd(lVar, qVar);
            } else {
                view = findReferenceChildClosestToStart(lVar, qVar);
            }
            if (view == null) {
                return false;
            }
            aVar.m36773b(view, getPosition(view));
            if (!qVar.m36637b() && supportsPredictiveItemAnimations()) {
                int a = this.mOrientationHelper.mo36013a(view);
                int b = this.mOrientationHelper.mo36011b(view);
                int d = this.mOrientationHelper.mo36009d();
                int e = this.mOrientationHelper.mo36007e();
                if ((a >= e && b > e) || (b <= d && a < d)) {
                    z = true;
                }
                if (z) {
                    if (aVar.f7394d) {
                        d = e;
                    }
                    aVar.f7393c = d;
                }
            }
            return true;
        }
    }

    private boolean updateAnchorFromPendingData(RecyclerView.C0956q qVar, C0918a aVar) {
        int i;
        int i2;
        boolean z = false;
        if (qVar.m36637b() || (i = this.mPendingScrollPosition) == -1) {
            return false;
        }
        if (i < 0 || i >= qVar.m36629h()) {
            this.mPendingScrollPosition = -1;
            this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
            return false;
        }
        aVar.f7392b = this.mPendingScrollPosition;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null && savedState.m36781a()) {
            aVar.f7394d = this.mPendingSavedState.f7390c;
            if (aVar.f7394d) {
                aVar.f7393c = this.mOrientationHelper.mo36007e() - this.mPendingSavedState.f7389b;
            } else {
                aVar.f7393c = this.mOrientationHelper.mo36009d() + this.mPendingSavedState.f7389b;
            }
            return true;
        } else if (this.mPendingScrollPositionOffset == Integer.MIN_VALUE) {
            View findViewByPosition = findViewByPosition(this.mPendingScrollPosition);
            if (findViewByPosition == null) {
                if (getChildCount() > 0) {
                    if ((this.mPendingScrollPosition < getPosition(getChildAt(0))) == this.mShouldReverseLayout) {
                        z = true;
                    }
                    aVar.f7394d = z;
                }
                aVar.m36774b();
            } else if (this.mOrientationHelper.mo36006e(findViewByPosition) > this.mOrientationHelper.mo36003g()) {
                aVar.m36774b();
                return true;
            } else if (this.mOrientationHelper.mo36013a(findViewByPosition) - this.mOrientationHelper.mo36009d() < 0) {
                aVar.f7393c = this.mOrientationHelper.mo36009d();
                aVar.f7394d = false;
                return true;
            } else if (this.mOrientationHelper.mo36007e() - this.mOrientationHelper.mo36011b(findViewByPosition) < 0) {
                aVar.f7393c = this.mOrientationHelper.mo36007e();
                aVar.f7394d = true;
                return true;
            } else {
                if (aVar.f7394d) {
                    i2 = this.mOrientationHelper.mo36011b(findViewByPosition) + this.mOrientationHelper.m36015c();
                } else {
                    i2 = this.mOrientationHelper.mo36013a(findViewByPosition);
                }
                aVar.f7393c = i2;
            }
            return true;
        } else {
            boolean z2 = this.mShouldReverseLayout;
            aVar.f7394d = z2;
            if (z2) {
                aVar.f7393c = this.mOrientationHelper.mo36007e() - this.mPendingScrollPositionOffset;
            } else {
                aVar.f7393c = this.mOrientationHelper.mo36009d() + this.mPendingScrollPositionOffset;
            }
            return true;
        }
    }

    private int fixLayoutEndGap(int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar, boolean z) {
        int e;
        int e2 = this.mOrientationHelper.mo36007e() - i;
        if (e2 <= 0) {
            return 0;
        }
        int i2 = -scrollBy(-e2, lVar, qVar);
        int i3 = i + i2;
        if (!z || (e = this.mOrientationHelper.mo36007e() - i3) <= 0) {
            return i2;
        }
        this.mOrientationHelper.mo36014a(e);
        return e + i2;
    }

    private int fixLayoutStartGap(int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar, boolean z) {
        int d;
        int d2 = i - this.mOrientationHelper.mo36009d();
        if (d2 <= 0) {
            return 0;
        }
        int i2 = -scrollBy(d2, lVar, qVar);
        int i3 = i + i2;
        if (!z || (d = i3 - this.mOrientationHelper.mo36009d()) <= 0) {
            return i2;
        }
        this.mOrientationHelper.mo36014a(-d);
        return i2 - d;
    }

    private void updateLayoutStateToFillEnd(C0918a aVar) {
        updateLayoutStateToFillEnd(aVar.f7392b, aVar.f7393c);
    }

    private void updateLayoutStateToFillEnd(int i, int i2) {
        this.mLayoutState.f7409j = this.mOrientationHelper.mo36007e() - i2;
        this.mLayoutState.f7411l = this.mShouldReverseLayout ? -1 : 1;
        C0920c cVar = this.mLayoutState;
        cVar.f7410k = i;
        cVar.f7412m = 1;
        cVar.f7408i = i2;
        cVar.f7413n = Integer.MIN_VALUE;
    }

    private void updateLayoutStateToFillStart(C0918a aVar) {
        updateLayoutStateToFillStart(aVar.f7392b, aVar.f7393c);
    }

    private void updateLayoutStateToFillStart(int i, int i2) {
        this.mLayoutState.f7409j = i2 - this.mOrientationHelper.mo36009d();
        C0920c cVar = this.mLayoutState;
        cVar.f7410k = i;
        cVar.f7411l = this.mShouldReverseLayout ? 1 : -1;
        C0920c cVar2 = this.mLayoutState;
        cVar2.f7412m = -1;
        cVar2.f7408i = i2;
        cVar2.f7413n = Integer.MIN_VALUE;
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

    C0920c createLayoutState() {
        return new C0920c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void scrollToPosition(int i) {
        this.mPendingScrollPosition = i;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.m36780b();
        }
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i, int i2) {
        this.mPendingScrollPosition = i;
        this.mPendingScrollPositionOffset = i2;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.m36780b();
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int scrollHorizontallyBy(int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        if (this.mOrientation == 1) {
            return 0;
        }
        return scrollBy(i, lVar, qVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int scrollVerticallyBy(int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        if (this.mOrientation == 0) {
            return 0;
        }
        return scrollBy(i, lVar, qVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int computeHorizontalScrollOffset(RecyclerView.C0956q qVar) {
        return computeScrollOffset(qVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int computeVerticalScrollOffset(RecyclerView.C0956q qVar) {
        return computeScrollOffset(qVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int computeHorizontalScrollExtent(RecyclerView.C0956q qVar) {
        return computeScrollExtent(qVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int computeVerticalScrollExtent(RecyclerView.C0956q qVar) {
        return computeScrollExtent(qVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int computeHorizontalScrollRange(RecyclerView.C0956q qVar) {
        return computeScrollRange(qVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int computeVerticalScrollRange(RecyclerView.C0956q qVar) {
        return computeScrollRange(qVar);
    }

    private int computeScrollOffset(RecyclerView.C0956q qVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return ScrollbarHelper.m36443a(qVar, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    private int computeScrollExtent(RecyclerView.C0956q qVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return ScrollbarHelper.m36444a(qVar, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    private int computeScrollRange(RecyclerView.C0956q qVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return ScrollbarHelper.m36442b(qVar, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    public void setSmoothScrollbarEnabled(boolean z) {
        this.mSmoothScrollbarEnabled = z;
    }

    public boolean isSmoothScrollbarEnabled() {
        return this.mSmoothScrollbarEnabled;
    }

    private void updateLayoutState(int i, int i2, boolean z, RecyclerView.C0956q qVar) {
        int i3;
        this.mLayoutState.f7419t = resolveIsInfinite();
        this.mLayoutState.f7412m = i;
        int[] iArr = this.mReusableIntPair;
        boolean z2 = false;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(qVar, iArr);
        int max = Math.max(0, this.mReusableIntPair[0]);
        int max2 = Math.max(0, this.mReusableIntPair[1]);
        if (i == 1) {
            z2 = true;
        }
        this.mLayoutState.f7414o = z2 ? max2 : max;
        C0920c cVar = this.mLayoutState;
        if (!z2) {
            max = max2;
        }
        cVar.f7415p = max;
        int i4 = -1;
        if (z2) {
            this.mLayoutState.f7414o += this.mOrientationHelper.mo36002h();
            View childClosestToEnd = getChildClosestToEnd();
            C0920c cVar2 = this.mLayoutState;
            if (!this.mShouldReverseLayout) {
                i4 = 1;
            }
            cVar2.f7411l = i4;
            this.mLayoutState.f7410k = getPosition(childClosestToEnd) + this.mLayoutState.f7411l;
            this.mLayoutState.f7408i = this.mOrientationHelper.mo36011b(childClosestToEnd);
            i3 = this.mOrientationHelper.mo36011b(childClosestToEnd) - this.mOrientationHelper.mo36007e();
        } else {
            View childClosestToStart = getChildClosestToStart();
            this.mLayoutState.f7414o += this.mOrientationHelper.mo36009d();
            C0920c cVar3 = this.mLayoutState;
            if (this.mShouldReverseLayout) {
                i4 = 1;
            }
            cVar3.f7411l = i4;
            this.mLayoutState.f7410k = getPosition(childClosestToStart) + this.mLayoutState.f7411l;
            this.mLayoutState.f7408i = this.mOrientationHelper.mo36013a(childClosestToStart);
            i3 = (-this.mOrientationHelper.mo36013a(childClosestToStart)) + this.mOrientationHelper.mo36009d();
        }
        C0920c cVar4 = this.mLayoutState;
        cVar4.f7409j = i2;
        if (z) {
            cVar4.f7409j -= i3;
        }
        this.mLayoutState.f7413n = i3;
    }

    boolean resolveIsInfinite() {
        return this.mOrientationHelper.mo36001i() == 0 && this.mOrientationHelper.mo36005f() == 0;
    }

    void collectPrefetchPositionsForLayoutState(RecyclerView.C0956q qVar, C0920c cVar, RecyclerView.AbstractC0938f.AbstractC0941a aVar) {
        int i = cVar.f7410k;
        if (i >= 0 && i < qVar.m36629h()) {
            aVar.mo36168b(i, Math.max(0, cVar.f7413n));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void collectInitialPrefetchPositions(int i, RecyclerView.AbstractC0938f.AbstractC0941a aVar) {
        int i2;
        boolean z;
        SavedState savedState = this.mPendingSavedState;
        int i3 = -1;
        if (savedState == null || !savedState.m36781a()) {
            resolveShouldLayoutReverse();
            z = this.mShouldReverseLayout;
            i2 = this.mPendingScrollPosition;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            z = this.mPendingSavedState.f7390c;
            i2 = this.mPendingSavedState.f7388a;
        }
        if (!z) {
            i3 = 1;
        }
        for (int i4 = 0; i4 < this.mInitialPrefetchItemCount && i2 >= 0 && i2 < i; i4++) {
            aVar.mo36168b(i2, 0);
            i2 += i3;
        }
    }

    public void setInitialPrefetchItemCount(int i) {
        this.mInitialPrefetchItemCount = i;
    }

    public int getInitialPrefetchItemCount() {
        return this.mInitialPrefetchItemCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.C0956q qVar, RecyclerView.AbstractC0938f.AbstractC0941a aVar) {
        if (this.mOrientation != 0) {
            i = i2;
        }
        if (getChildCount() != 0 && i != 0) {
            ensureLayoutState();
            updateLayoutState(i > 0 ? 1 : -1, Math.abs(i), true, qVar);
            collectPrefetchPositionsForLayoutState(qVar, this.mLayoutState, aVar);
        }
    }

    int scrollBy(int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        ensureLayoutState();
        this.mLayoutState.f7407h = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        updateLayoutState(i2, abs, true, qVar);
        int fill = this.mLayoutState.f7413n + fill(lVar, this.mLayoutState, qVar, false);
        if (fill < 0) {
            return 0;
        }
        if (abs > fill) {
            i = i2 * fill;
        }
        this.mOrientationHelper.mo36014a(-i);
        this.mLayoutState.f7417r = i;
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void assertNotInLayoutOrScroll(String str) {
        if (this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    private void recycleChildren(RecyclerView.C0949l lVar, int i, int i2) {
        if (i != i2) {
            if (i2 > i) {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    removeAndRecycleViewAt(i3, lVar);
                }
                return;
            }
            while (i > i2) {
                removeAndRecycleViewAt(i, lVar);
                i--;
            }
        }
    }

    private void recycleViewsFromStart(RecyclerView.C0949l lVar, int i, int i2) {
        if (i >= 0) {
            int i3 = i - i2;
            int childCount = getChildCount();
            if (this.mShouldReverseLayout) {
                int i4 = childCount - 1;
                for (int i5 = i4; i5 >= 0; i5--) {
                    View childAt = getChildAt(i5);
                    if (this.mOrientationHelper.mo36011b(childAt) > i3 || this.mOrientationHelper.mo36010c(childAt) > i3) {
                        recycleChildren(lVar, i4, i5);
                        return;
                    }
                }
                return;
            }
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt2 = getChildAt(i6);
                if (this.mOrientationHelper.mo36011b(childAt2) > i3 || this.mOrientationHelper.mo36010c(childAt2) > i3) {
                    recycleChildren(lVar, 0, i6);
                    return;
                }
            }
        }
    }

    private void recycleViewsFromEnd(RecyclerView.C0949l lVar, int i, int i2) {
        int childCount = getChildCount();
        if (i >= 0) {
            int f = (this.mOrientationHelper.mo36005f() - i) + i2;
            if (this.mShouldReverseLayout) {
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = getChildAt(i3);
                    if (this.mOrientationHelper.mo36013a(childAt) < f || this.mOrientationHelper.mo36008d(childAt) < f) {
                        recycleChildren(lVar, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = childCount - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View childAt2 = getChildAt(i5);
                if (this.mOrientationHelper.mo36013a(childAt2) < f || this.mOrientationHelper.mo36008d(childAt2) < f) {
                    recycleChildren(lVar, i4, i5);
                    return;
                }
            }
        }
    }

    private void recycleByLayoutState(RecyclerView.C0949l lVar, C0920c cVar) {
        if (cVar.f7407h && !cVar.f7419t) {
            int i = cVar.f7413n;
            int i2 = cVar.f7415p;
            if (cVar.f7412m == -1) {
                recycleViewsFromEnd(lVar, i, i2);
            } else {
                recycleViewsFromStart(lVar, i, i2);
            }
        }
    }

    int fill(RecyclerView.C0949l lVar, C0920c cVar, RecyclerView.C0956q qVar, boolean z) {
        int i = cVar.f7409j;
        if (cVar.f7413n != Integer.MIN_VALUE) {
            if (cVar.f7409j < 0) {
                cVar.f7413n += cVar.f7409j;
            }
            recycleByLayoutState(lVar, cVar);
        }
        int i2 = cVar.f7409j + cVar.f7414o;
        C0919b bVar = this.mLayoutChunkResult;
        while (true) {
            if ((!cVar.f7419t && i2 <= 0) || !cVar.m36768a(qVar)) {
                break;
            }
            bVar.m36772a();
            layoutChunk(lVar, qVar, cVar, bVar);
            if (!bVar.f7397b) {
                cVar.f7408i += bVar.f7396a * cVar.f7412m;
                if (!bVar.f7398c || cVar.f7418s != null || !qVar.m36637b()) {
                    cVar.f7409j -= bVar.f7396a;
                    i2 -= bVar.f7396a;
                }
                if (cVar.f7413n != Integer.MIN_VALUE) {
                    cVar.f7413n += bVar.f7396a;
                    if (cVar.f7409j < 0) {
                        cVar.f7413n += cVar.f7409j;
                    }
                    recycleByLayoutState(lVar, cVar);
                }
                if (z && bVar.f7399d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - cVar.f7409j;
    }

    void layoutChunk(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar, C0920c cVar, C0919b bVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        View a = cVar.m36769a(lVar);
        if (a == null) {
            bVar.f7397b = true;
            return;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) a.getLayoutParams();
        if (cVar.f7418s == null) {
            if (this.mShouldReverseLayout == (cVar.f7412m == -1)) {
                addView(a);
            } else {
                addView(a, 0);
            }
        } else {
            if (this.mShouldReverseLayout == (cVar.f7412m == -1)) {
                addDisappearingView(a);
            } else {
                addDisappearingView(a, 0);
            }
        }
        measureChildWithMargins(a, 0, 0);
        bVar.f7396a = this.mOrientationHelper.mo36006e(a);
        if (this.mOrientation == 1) {
            if (isLayoutRTL()) {
                i5 = getWidth() - getPaddingRight();
                i4 = i5 - this.mOrientationHelper.mo36004f(a);
            } else {
                i4 = getPaddingLeft();
                i5 = this.mOrientationHelper.mo36004f(a) + i4;
            }
            if (cVar.f7412m == -1) {
                int i6 = cVar.f7408i;
                i3 = cVar.f7408i - bVar.f7396a;
                i2 = i5;
                i = i6;
            } else {
                int i7 = cVar.f7408i;
                i = cVar.f7408i + bVar.f7396a;
                i2 = i5;
                i3 = i7;
            }
        } else {
            int paddingTop = getPaddingTop();
            int f = this.mOrientationHelper.mo36004f(a) + paddingTop;
            if (cVar.f7412m == -1) {
                int i8 = cVar.f7408i;
                i4 = cVar.f7408i - bVar.f7396a;
                i3 = paddingTop;
                i2 = i8;
                i = f;
            } else {
                int i9 = cVar.f7408i;
                i2 = cVar.f7408i + bVar.f7396a;
                i3 = paddingTop;
                i = f;
                i4 = i9;
            }
        }
        layoutDecoratedWithMargins(a, i4, i3, i2, i);
        if (layoutParams.m36731e() || layoutParams.m36730f()) {
            bVar.f7398c = true;
        }
        bVar.f7399d = a.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public View findFirstVisibleChildClosestToStart(boolean z, boolean z2) {
        if (this.mShouldReverseLayout) {
            return findOneVisibleChild(getChildCount() - 1, -1, z, z2);
        }
        return findOneVisibleChild(0, getChildCount(), z, z2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View findFirstVisibleChildClosestToEnd(boolean z, boolean z2) {
        if (this.mShouldReverseLayout) {
            return findOneVisibleChild(0, getChildCount(), z, z2);
        }
        return findOneVisibleChild(getChildCount() - 1, -1, z, z2);
    }

    private View findReferenceChildClosestToEnd(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        return this.mShouldReverseLayout ? findFirstReferenceChild(lVar, qVar) : findLastReferenceChild(lVar, qVar);
    }

    private View findReferenceChildClosestToStart(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        return this.mShouldReverseLayout ? findLastReferenceChild(lVar, qVar) : findFirstReferenceChild(lVar, qVar);
    }

    private View findFirstReferenceChild(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        return findReferenceChild(lVar, qVar, 0, getChildCount(), qVar.m36629h());
    }

    private View findLastReferenceChild(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        return findReferenceChild(lVar, qVar, getChildCount() - 1, -1, qVar.m36629h());
    }

    View findReferenceChild(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar, int i, int i2, int i3) {
        ensureLayoutState();
        int d = this.mOrientationHelper.mo36009d();
        int e = this.mOrientationHelper.mo36007e();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View childAt = getChildAt(i);
            int position = getPosition(childAt);
            int a = this.mOrientationHelper.mo36013a(childAt);
            int b = this.mOrientationHelper.mo36011b(childAt);
            if (position >= 0 && position < i3) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).m36731e()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else if ((a < e || b <= e) && (b > d || a >= d)) {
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

    private View findPartiallyOrCompletelyInvisibleChildClosestToEnd() {
        return this.mShouldReverseLayout ? findFirstPartiallyOrCompletelyInvisibleChild() : findLastPartiallyOrCompletelyInvisibleChild();
    }

    private View findPartiallyOrCompletelyInvisibleChildClosestToStart() {
        return this.mShouldReverseLayout ? findLastPartiallyOrCompletelyInvisibleChild() : findFirstPartiallyOrCompletelyInvisibleChild();
    }

    private View findFirstPartiallyOrCompletelyInvisibleChild() {
        return findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount());
    }

    private View findLastPartiallyOrCompletelyInvisibleChild() {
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
        int i3 = 320;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        if (this.mOrientation == 0) {
            return this.mHorizontalBoundCheck.m36494a(i, i2, i4, i3);
        }
        return this.mVerticalBoundCheck.m36494a(i, i2, i4, i3);
    }

    View findOnePartiallyOrCompletelyInvisibleChild(int i, int i2) {
        int i3;
        int i4;
        ensureLayoutState();
        if ((i2 > i ? (char) 1 : i2 < i ? (char) 65535 : (char) 0) == 0) {
            return getChildAt(i);
        }
        if (this.mOrientationHelper.mo36013a(getChildAt(i)) < this.mOrientationHelper.mo36009d()) {
            i4 = 16644;
            i3 = 16388;
        } else {
            i4 = 4161;
            i3 = FragmentTransaction.f6584L;
        }
        if (this.mOrientation == 0) {
            return this.mHorizontalBoundCheck.m36494a(i, i2, i4, i3);
        }
        return this.mVerticalBoundCheck.m36494a(i, i2, i4, i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public View onFocusSearchFailed(View view, int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        int convertFocusDirectionToLayoutDirection;
        View view2;
        View view3;
        resolveShouldLayoutReverse();
        if (getChildCount() == 0 || (convertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i)) == Integer.MIN_VALUE) {
            return null;
        }
        ensureLayoutState();
        updateLayoutState(convertFocusDirectionToLayoutDirection, (int) (this.mOrientationHelper.mo36003g() * MAX_SCROLL_FACTOR), false, qVar);
        C0920c cVar = this.mLayoutState;
        cVar.f7413n = Integer.MIN_VALUE;
        cVar.f7407h = false;
        fill(lVar, cVar, qVar, true);
        if (convertFocusDirectionToLayoutDirection == -1) {
            view2 = findPartiallyOrCompletelyInvisibleChildClosestToStart();
        } else {
            view2 = findPartiallyOrCompletelyInvisibleChildClosestToEnd();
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
            Log.d(TAG, "item " + getPosition(childAt) + ", coord:" + this.mOrientationHelper.mo36013a(childAt));
        }
        Log.d(TAG, "==============");
    }

    void validateChildOrder() {
        Log.d(TAG, "validating child count " + getChildCount());
        if (getChildCount() >= 1) {
            boolean z = false;
            int position = getPosition(getChildAt(0));
            int a = this.mOrientationHelper.mo36013a(getChildAt(0));
            if (this.mShouldReverseLayout) {
                for (int i = 1; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    int position2 = getPosition(childAt);
                    int a2 = this.mOrientationHelper.mo36013a(childAt);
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
                int a3 = this.mOrientationHelper.mo36013a(childAt2);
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

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && this.mLastStackFromEnd == this.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.AbstractC1041e
    public void prepareForDrop(@NonNull View view, @NonNull View view2, int i, int i2) {
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        resolveShouldLayoutReverse();
        int position = getPosition(view);
        int position2 = getPosition(view2);
        char c = position < position2 ? (char) 1 : (char) 65535;
        if (this.mShouldReverseLayout) {
            if (c == 1) {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.mo36007e() - (this.mOrientationHelper.mo36013a(view2) + this.mOrientationHelper.mo36006e(view)));
            } else {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.mo36007e() - this.mOrientationHelper.mo36011b(view2));
            }
        } else if (c == 65535) {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.mo36013a(view2));
        } else {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.mo36011b(view2) - this.mOrientationHelper.mo36006e(view));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$c */
    /* loaded from: classes.dex */
    public static class C0920c {

        /* renamed from: a */
        static final String f7400a = "LLM#LayoutState";

        /* renamed from: b */
        static final int f7401b = -1;

        /* renamed from: c */
        static final int f7402c = 1;

        /* renamed from: d */
        static final int f7403d = Integer.MIN_VALUE;

        /* renamed from: e */
        static final int f7404e = -1;

        /* renamed from: f */
        static final int f7405f = 1;

        /* renamed from: g */
        static final int f7406g = Integer.MIN_VALUE;

        /* renamed from: i */
        int f7408i;

        /* renamed from: j */
        int f7409j;

        /* renamed from: k */
        int f7410k;

        /* renamed from: l */
        int f7411l;

        /* renamed from: m */
        int f7412m;

        /* renamed from: n */
        int f7413n;

        /* renamed from: r */
        int f7417r;

        /* renamed from: t */
        boolean f7419t;

        /* renamed from: h */
        boolean f7407h = true;

        /* renamed from: o */
        int f7414o = 0;

        /* renamed from: p */
        int f7415p = 0;

        /* renamed from: q */
        boolean f7416q = false;

        /* renamed from: s */
        List<RecyclerView.AbstractC0959t> f7418s = null;

        C0920c() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public boolean m36768a(RecyclerView.C0956q qVar) {
            int i = this.f7410k;
            return i >= 0 && i < qVar.m36629h();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public View m36769a(RecyclerView.C0949l lVar) {
            if (this.f7418s != null) {
                return m36765c();
            }
            View c = lVar.m36673c(this.f7410k);
            this.f7410k += this.f7411l;
            return c;
        }

        /* renamed from: c */
        private View m36765c() {
            int size = this.f7418s.size();
            for (int i = 0; i < size; i++) {
                View view = this.f7418s.get(i).itemView;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                if (!layoutParams.m36731e() && this.f7410k == layoutParams.m36728h()) {
                    m36770a(view);
                    return view;
                }
            }
            return null;
        }

        /* renamed from: a */
        public void m36771a() {
            m36770a((View) null);
        }

        /* renamed from: a */
        public void m36770a(View view) {
            View b = m36766b(view);
            if (b == null) {
                this.f7410k = -1;
            } else {
                this.f7410k = ((RecyclerView.LayoutParams) b.getLayoutParams()).m36728h();
            }
        }

        /* renamed from: b */
        public View m36766b(View view) {
            int h;
            int size = this.f7418s.size();
            View view2 = null;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = this.f7418s.get(i2).itemView;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view3.getLayoutParams();
                if (view3 != view && !layoutParams.m36731e() && (h = (layoutParams.m36728h() - this.f7410k) * this.f7411l) >= 0 && h < i) {
                    if (h == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i = h;
                }
            }
            return view2;
        }

        /* renamed from: b */
        void m36767b() {
            Log.d(f7400a, "avail:" + this.f7409j + ", ind:" + this.f7410k + ", dir:" + this.f7411l + ", offset:" + this.f7408i + ", layoutDir:" + this.f7412m);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.recyclerview.widget.LinearLayoutManager.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        int f7388a;

        /* renamed from: b */
        int f7389b;

        /* renamed from: c */
        boolean f7390c;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f7388a = parcel.readInt();
            this.f7389b = parcel.readInt();
            this.f7390c = parcel.readInt() != 1 ? false : true;
        }

        public SavedState(SavedState savedState) {
            this.f7388a = savedState.f7388a;
            this.f7389b = savedState.f7389b;
            this.f7390c = savedState.f7390c;
        }

        /* renamed from: a */
        boolean m36781a() {
            return this.f7388a >= 0;
        }

        /* renamed from: b */
        void m36780b() {
            this.f7388a = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f7388a);
            parcel.writeInt(this.f7389b);
            parcel.writeInt(this.f7390c ? 1 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$a */
    /* loaded from: classes.dex */
    public static class C0918a {

        /* renamed from: a */
        OrientationHelper f7391a;

        /* renamed from: b */
        int f7392b;

        /* renamed from: c */
        int f7393c;

        /* renamed from: d */
        boolean f7394d;

        /* renamed from: e */
        boolean f7395e;

        C0918a() {
            m36777a();
        }

        /* renamed from: a */
        void m36777a() {
            this.f7392b = -1;
            this.f7393c = Integer.MIN_VALUE;
            this.f7394d = false;
            this.f7395e = false;
        }

        /* renamed from: b */
        void m36774b() {
            int i;
            if (this.f7394d) {
                i = this.f7391a.mo36007e();
            } else {
                i = this.f7391a.mo36009d();
            }
            this.f7393c = i;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f7392b + ", mCoordinate=" + this.f7393c + ", mLayoutFromEnd=" + this.f7394d + ", mValid=" + this.f7395e + '}';
        }

        /* renamed from: a */
        boolean m36775a(View view, RecyclerView.C0956q qVar) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return !layoutParams.m36731e() && layoutParams.m36728h() >= 0 && layoutParams.m36728h() < qVar.m36629h();
        }

        /* renamed from: a */
        public void m36776a(View view, int i) {
            int c = this.f7391a.m36015c();
            if (c >= 0) {
                m36773b(view, i);
                return;
            }
            this.f7392b = i;
            if (this.f7394d) {
                int e = (this.f7391a.mo36007e() - c) - this.f7391a.mo36011b(view);
                this.f7393c = this.f7391a.mo36007e() - e;
                if (e > 0) {
                    int e2 = this.f7393c - this.f7391a.mo36006e(view);
                    int d = this.f7391a.mo36009d();
                    int min = e2 - (d + Math.min(this.f7391a.mo36013a(view) - d, 0));
                    if (min < 0) {
                        this.f7393c += Math.min(e, -min);
                        return;
                    }
                    return;
                }
                return;
            }
            int a = this.f7391a.mo36013a(view);
            int d2 = a - this.f7391a.mo36009d();
            this.f7393c = a;
            if (d2 > 0) {
                int e3 = (this.f7391a.mo36007e() - Math.min(0, (this.f7391a.mo36007e() - c) - this.f7391a.mo36011b(view))) - (a + this.f7391a.mo36006e(view));
                if (e3 < 0) {
                    this.f7393c -= Math.min(d2, -e3);
                }
            }
        }

        /* renamed from: b */
        public void m36773b(View view, int i) {
            if (this.f7394d) {
                this.f7393c = this.f7391a.mo36011b(view) + this.f7391a.m36015c();
            } else {
                this.f7393c = this.f7391a.mo36013a(view);
            }
            this.f7392b = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$b */
    /* loaded from: classes.dex */
    public static class C0919b {

        /* renamed from: a */
        public int f7396a;

        /* renamed from: b */
        public boolean f7397b;

        /* renamed from: c */
        public boolean f7398c;

        /* renamed from: d */
        public boolean f7399d;

        protected C0919b() {
        }

        /* renamed from: a */
        void m36772a() {
            this.f7396a = 0;
            this.f7397b = false;
            this.f7398c = false;
            this.f7399d = false;
        }
    }
}
