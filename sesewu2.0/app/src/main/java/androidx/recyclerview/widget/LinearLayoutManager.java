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
import androidx.recyclerview.widget.RecyclerView;
import com.umeng.analytics.pro.CoreProtocolImpl;
import java.util.List;
import java.util.Objects;
import tencent.p148e1.C1685a;
import tencent.p180f1.AbstractC1819p;
import tencent.p180f1.GapWorker;
import tencent.p180f1.LinearSmoothScroller;
import tencent.p583s1.outline;

/* loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.AbstractC0169o implements RecyclerView.AbstractC0186z.AbstractC0188b {
    public static final boolean DEBUG = false;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = Integer.MIN_VALUE;
    private static final float MAX_SCROLL_FACTOR = 0.33333334f;
    private static final String TAG = "LinearLayoutManager";
    public static final int VERTICAL = 1;
    public final C0143a mAnchorInfo;
    private int mInitialPrefetchItemCount;
    private boolean mLastStackFromEnd;
    private final C0144b mLayoutChunkResult;
    private C0145c mLayoutState;
    public int mOrientation;
    public AbstractC1819p mOrientationHelper;
    public C0146d mPendingSavedState;
    public int mPendingScrollPosition;
    public int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private int[] mReusableIntPair;
    private boolean mReverseLayout;
    public boolean mShouldReverseLayout;
    private boolean mSmoothScrollbarEnabled;
    private boolean mStackFromEnd;

    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$a */
    /* loaded from: classes.dex */
    public static class C0143a {

        /* renamed from: a */
        public AbstractC1819p f986a;

        /* renamed from: b */
        public int f987b;

        /* renamed from: c */
        public int f988c;

        /* renamed from: d */
        public boolean f989d;

        /* renamed from: e */
        public boolean f990e;

        public C0143a() {
            m12252d();
        }

        /* renamed from: a */
        public void m12255a() {
            int i;
            if (this.f989d) {
                i = this.f986a.mo8783g();
            } else {
                i = this.f986a.mo8779k();
            }
            this.f988c = i;
        }

        /* renamed from: b */
        public void m12254b(View view, int i) {
            if (this.f989d) {
                this.f988c = this.f986a.m8777m() + this.f986a.mo8788b(view);
            } else {
                this.f988c = this.f986a.mo8785e(view);
            }
            this.f987b = i;
        }

        /* renamed from: c */
        public void m12253c(View view, int i) {
            int m = this.f986a.m8777m();
            if (m >= 0) {
                m12254b(view, i);
                return;
            }
            this.f987b = i;
            if (this.f989d) {
                int g = (this.f986a.mo8783g() - m) - this.f986a.mo8788b(view);
                this.f988c = this.f986a.mo8783g() - g;
                if (g > 0) {
                    int c = this.f988c - this.f986a.mo8787c(view);
                    int k = this.f986a.mo8779k();
                    int min = c - (Math.min(this.f986a.mo8785e(view) - k, 0) + k);
                    if (min < 0) {
                        this.f988c = Math.min(g, -min) + this.f988c;
                        return;
                    }
                    return;
                }
                return;
            }
            int e = this.f986a.mo8785e(view);
            int k2 = e - this.f986a.mo8779k();
            this.f988c = e;
            if (k2 > 0) {
                int g2 = (this.f986a.mo8783g() - Math.min(0, (this.f986a.mo8783g() - m) - this.f986a.mo8788b(view))) - (this.f986a.mo8787c(view) + e);
                if (g2 < 0) {
                    this.f988c -= Math.min(k2, -g2);
                }
            }
        }

        /* renamed from: d */
        public void m12252d() {
            this.f987b = -1;
            this.f988c = Integer.MIN_VALUE;
            this.f989d = false;
            this.f990e = false;
        }

        public String toString() {
            StringBuilder T = outline.m3646T("AnchorInfo{mPosition=");
            T.append(this.f987b);
            T.append(", mCoordinate=");
            T.append(this.f988c);
            T.append(", mLayoutFromEnd=");
            T.append(this.f989d);
            T.append(", mValid=");
            T.append(this.f990e);
            T.append('}');
            return T.toString();
        }
    }

    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$b */
    /* loaded from: classes.dex */
    public static class C0144b {

        /* renamed from: a */
        public int f991a;

        /* renamed from: b */
        public boolean f992b;

        /* renamed from: c */
        public boolean f993c;

        /* renamed from: d */
        public boolean f994d;
    }

    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$c */
    /* loaded from: classes.dex */
    public static class C0145c {

        /* renamed from: b */
        public int f996b;

        /* renamed from: c */
        public int f997c;

        /* renamed from: d */
        public int f998d;

        /* renamed from: e */
        public int f999e;

        /* renamed from: f */
        public int f1000f;

        /* renamed from: g */
        public int f1001g;

        /* renamed from: j */
        public int f1004j;

        /* renamed from: l */
        public boolean f1006l;

        /* renamed from: a */
        public boolean f995a = true;

        /* renamed from: h */
        public int f1002h = 0;

        /* renamed from: i */
        public int f1003i = 0;

        /* renamed from: k */
        public List<RecyclerView.AbstractC0155d0> f1005k = null;

        /* renamed from: a */
        public void m12251a(View view) {
            int a;
            int size = this.f1005k.size();
            View view2 = null;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = this.f1005k.get(i2).itemView;
                RecyclerView.C0174p pVar = (RecyclerView.C0174p) view3.getLayoutParams();
                if (view3 != view && !pVar.m12221c() && (a = (pVar.m12223a() - this.f998d) * this.f999e) >= 0 && a < i) {
                    view2 = view3;
                    if (a == 0) {
                        break;
                    }
                    i = a;
                }
            }
            if (view2 == null) {
                this.f998d = -1;
            } else {
                this.f998d = ((RecyclerView.C0174p) view2.getLayoutParams()).m12223a();
            }
        }

        /* renamed from: b */
        public boolean m12250b(RecyclerView.C0149a0 a0Var) {
            int i = this.f998d;
            return i >= 0 && i < a0Var.m12246b();
        }

        /* renamed from: c */
        public View m12249c(RecyclerView.C0181v vVar) {
            List<RecyclerView.AbstractC0155d0> list = this.f1005k;
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    View view = this.f1005k.get(i).itemView;
                    RecyclerView.C0174p pVar = (RecyclerView.C0174p) view.getLayoutParams();
                    if (!pVar.m12221c() && this.f998d == pVar.m12223a()) {
                        m12251a(view);
                        return view;
                    }
                }
                return null;
            }
            View view2 = vVar.m12208k(this.f998d, false, RecyclerView.FOREVER_NS).itemView;
            this.f998d += this.f999e;
            return view2;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$d */
    /* loaded from: classes.dex */
    public static class C0146d implements Parcelable {
        public static final Parcelable.Creator<C0146d> CREATOR = new C0147a();

        /* renamed from: a */
        public int f1007a;

        /* renamed from: b */
        public int f1008b;

        /* renamed from: c */
        public boolean f1009c;

        /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$d$a */
        /* loaded from: classes.dex */
        public static class C0147a implements Parcelable.Creator<C0146d> {
            @Override // android.os.Parcelable.Creator
            public C0146d createFromParcel(Parcel parcel) {
                return new C0146d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public C0146d[] newArray(int i) {
                return new C0146d[i];
            }
        }

        public C0146d() {
        }

        /* renamed from: a */
        public boolean m12248a() {
            return this.f1007a >= 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f1007a);
            parcel.writeInt(this.f1008b);
            parcel.writeInt(this.f1009c ? 1 : 0);
        }

        public C0146d(Parcel parcel) {
            this.f1007a = parcel.readInt();
            this.f1008b = parcel.readInt();
            this.f1009c = parcel.readInt() != 1 ? false : true;
        }

        public C0146d(C0146d dVar) {
            this.f1007a = dVar.f1007a;
            this.f1008b = dVar.f1008b;
            this.f1009c = dVar.f1009c;
        }
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    private int computeScrollExtent(RecyclerView.C0149a0 a0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return C1685a.m8975a(a0Var, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    private int computeScrollOffset(RecyclerView.C0149a0 a0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return C1685a.m8974b(a0Var, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    private int computeScrollRange(RecyclerView.C0149a0 a0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return C1685a.m8973c(a0Var, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    private View findFirstPartiallyOrCompletelyInvisibleChild() {
        return findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount());
    }

    private View findFirstReferenceChild(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var) {
        return findReferenceChild(vVar, a0Var, 0, getChildCount(), a0Var.m12246b());
    }

    private View findLastPartiallyOrCompletelyInvisibleChild() {
        return findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1);
    }

    private View findLastReferenceChild(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var) {
        return findReferenceChild(vVar, a0Var, getChildCount() - 1, -1, a0Var.m12246b());
    }

    private View findPartiallyOrCompletelyInvisibleChildClosestToEnd() {
        return this.mShouldReverseLayout ? findFirstPartiallyOrCompletelyInvisibleChild() : findLastPartiallyOrCompletelyInvisibleChild();
    }

    private View findPartiallyOrCompletelyInvisibleChildClosestToStart() {
        return this.mShouldReverseLayout ? findLastPartiallyOrCompletelyInvisibleChild() : findFirstPartiallyOrCompletelyInvisibleChild();
    }

    private View findReferenceChildClosestToEnd(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var) {
        return this.mShouldReverseLayout ? findFirstReferenceChild(vVar, a0Var) : findLastReferenceChild(vVar, a0Var);
    }

    private View findReferenceChildClosestToStart(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var) {
        return this.mShouldReverseLayout ? findLastReferenceChild(vVar, a0Var) : findFirstReferenceChild(vVar, a0Var);
    }

    private int fixLayoutEndGap(int i, RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var, boolean z) {
        int g;
        int g2 = this.mOrientationHelper.mo8783g() - i;
        if (g2 <= 0) {
            return 0;
        }
        int i2 = -scrollBy(-g2, vVar, a0Var);
        int i3 = i + i2;
        if (!z || (g = this.mOrientationHelper.mo8783g() - i3) <= 0) {
            return i2;
        }
        this.mOrientationHelper.mo8774p(g);
        return g + i2;
    }

    private int fixLayoutStartGap(int i, RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var, boolean z) {
        int k;
        int k2 = i - this.mOrientationHelper.mo8779k();
        if (k2 <= 0) {
            return 0;
        }
        int i2 = -scrollBy(k2, vVar, a0Var);
        int i3 = i + i2;
        if (!z || (k = i3 - this.mOrientationHelper.mo8779k()) <= 0) {
            return i2;
        }
        this.mOrientationHelper.mo8774p(-k);
        return i2 - k;
    }

    private View getChildClosestToEnd() {
        return getChildAt(this.mShouldReverseLayout ? 0 : getChildCount() - 1);
    }

    private View getChildClosestToStart() {
        return getChildAt(this.mShouldReverseLayout ? getChildCount() - 1 : 0);
    }

    private void layoutForPredictiveAnimations(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var, int i, int i2) {
        if (a0Var.f1020k && getChildCount() != 0 && !a0Var.f1016g && supportsPredictiveItemAnimations()) {
            List<RecyclerView.AbstractC0155d0> list = vVar.f1055d;
            int size = list.size();
            int position = getPosition(getChildAt(0));
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                RecyclerView.AbstractC0155d0 d0Var = list.get(i5);
                if (!d0Var.isRemoved()) {
                    boolean z = true;
                    if ((d0Var.getLayoutPosition() < position) != this.mShouldReverseLayout) {
                        z = true;
                    }
                    if (z) {
                        i3 += this.mOrientationHelper.mo8787c(d0Var.itemView);
                    } else {
                        i4 += this.mOrientationHelper.mo8787c(d0Var.itemView);
                    }
                }
            }
            this.mLayoutState.f1005k = list;
            if (i3 > 0) {
                updateLayoutStateToFillStart(getPosition(getChildClosestToStart()), i);
                C0145c cVar = this.mLayoutState;
                cVar.f1002h = i3;
                cVar.f997c = 0;
                cVar.m12251a(null);
                fill(vVar, this.mLayoutState, a0Var, false);
            }
            if (i4 > 0) {
                updateLayoutStateToFillEnd(getPosition(getChildClosestToEnd()), i2);
                C0145c cVar2 = this.mLayoutState;
                cVar2.f1002h = i4;
                cVar2.f997c = 0;
                cVar2.m12251a(null);
                fill(vVar, this.mLayoutState, a0Var, false);
            }
            this.mLayoutState.f1005k = null;
        }
    }

    private void logChildren() {
        Log.d(TAG, "internal representation of views on the screen");
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            StringBuilder T = outline.m3646T("item ");
            T.append(getPosition(childAt));
            T.append(", coord:");
            T.append(this.mOrientationHelper.mo8785e(childAt));
            Log.d(TAG, T.toString());
        }
        Log.d(TAG, "==============");
    }

    private void recycleByLayoutState(RecyclerView.C0181v vVar, C0145c cVar) {
        if (cVar.f995a && !cVar.f1006l) {
            int i = cVar.f1001g;
            int i2 = cVar.f1003i;
            if (cVar.f1000f == -1) {
                recycleViewsFromEnd(vVar, i, i2);
            } else {
                recycleViewsFromStart(vVar, i, i2);
            }
        }
    }

    private void recycleChildren(RecyclerView.C0181v vVar, int i, int i2) {
        if (i != i2) {
            if (i2 > i) {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    removeAndRecycleViewAt(i3, vVar);
                }
                return;
            }
            while (i > i2) {
                removeAndRecycleViewAt(i, vVar);
                i--;
            }
        }
    }

    private void recycleViewsFromEnd(RecyclerView.C0181v vVar, int i, int i2) {
        int childCount = getChildCount();
        if (i >= 0) {
            int f = (this.mOrientationHelper.mo8784f() - i) + i2;
            if (this.mShouldReverseLayout) {
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = getChildAt(i3);
                    if (this.mOrientationHelper.mo8785e(childAt) < f || this.mOrientationHelper.mo8775o(childAt) < f) {
                        recycleChildren(vVar, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = childCount - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View childAt2 = getChildAt(i5);
                if (this.mOrientationHelper.mo8785e(childAt2) < f || this.mOrientationHelper.mo8775o(childAt2) < f) {
                    recycleChildren(vVar, i4, i5);
                    return;
                }
            }
        }
    }

    private void recycleViewsFromStart(RecyclerView.C0181v vVar, int i, int i2) {
        if (i >= 0) {
            int i3 = i - i2;
            int childCount = getChildCount();
            if (this.mShouldReverseLayout) {
                int i4 = childCount - 1;
                for (int i5 = i4; i5 >= 0; i5--) {
                    View childAt = getChildAt(i5);
                    if (this.mOrientationHelper.mo8788b(childAt) > i3 || this.mOrientationHelper.mo8776n(childAt) > i3) {
                        recycleChildren(vVar, i4, i5);
                        return;
                    }
                }
                return;
            }
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt2 = getChildAt(i6);
                if (this.mOrientationHelper.mo8788b(childAt2) > i3 || this.mOrientationHelper.mo8776n(childAt2) > i3) {
                    recycleChildren(vVar, 0, i6);
                    return;
                }
            }
        }
    }

    private void resolveShouldLayoutReverse() {
        if (this.mOrientation == 1 || !isLayoutRTL()) {
            this.mShouldReverseLayout = this.mReverseLayout;
        } else {
            this.mShouldReverseLayout = !this.mReverseLayout;
        }
    }

    private boolean updateAnchorFromChildren(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var, C0143a aVar) {
        View view;
        int i;
        boolean z = false;
        if (getChildCount() == 0) {
            return false;
        }
        View focusedChild = getFocusedChild();
        if (focusedChild != null) {
            Objects.requireNonNull(aVar);
            RecyclerView.C0174p pVar = (RecyclerView.C0174p) focusedChild.getLayoutParams();
            if (!pVar.m12221c() && pVar.m12223a() >= 0 && pVar.m12223a() < a0Var.m12246b()) {
                aVar.m12253c(focusedChild, getPosition(focusedChild));
                return true;
            }
        }
        if (this.mLastStackFromEnd != this.mStackFromEnd) {
            return false;
        }
        if (aVar.f989d) {
            view = findReferenceChildClosestToEnd(vVar, a0Var);
        } else {
            view = findReferenceChildClosestToStart(vVar, a0Var);
        }
        if (view == null) {
            return false;
        }
        aVar.m12254b(view, getPosition(view));
        if (!a0Var.f1016g && supportsPredictiveItemAnimations()) {
            if (this.mOrientationHelper.mo8785e(view) >= this.mOrientationHelper.mo8783g() || this.mOrientationHelper.mo8788b(view) < this.mOrientationHelper.mo8779k()) {
                z = true;
            }
            if (z) {
                if (aVar.f989d) {
                    i = this.mOrientationHelper.mo8783g();
                } else {
                    i = this.mOrientationHelper.mo8779k();
                }
                aVar.f988c = i;
            }
        }
        return true;
    }

    private boolean updateAnchorFromPendingData(RecyclerView.C0149a0 a0Var, C0143a aVar) {
        int i;
        int i2;
        boolean z = false;
        if (!a0Var.f1016g && (i = this.mPendingScrollPosition) != -1) {
            if (i < 0 || i >= a0Var.m12246b()) {
                this.mPendingScrollPosition = -1;
                this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
            } else {
                aVar.f987b = this.mPendingScrollPosition;
                C0146d dVar = this.mPendingSavedState;
                if (dVar != null && dVar.m12248a()) {
                    boolean z2 = this.mPendingSavedState.f1009c;
                    aVar.f989d = z2;
                    if (z2) {
                        aVar.f988c = this.mOrientationHelper.mo8783g() - this.mPendingSavedState.f1008b;
                    } else {
                        aVar.f988c = this.mOrientationHelper.mo8779k() + this.mPendingSavedState.f1008b;
                    }
                    return true;
                } else if (this.mPendingScrollPositionOffset == Integer.MIN_VALUE) {
                    View findViewByPosition = findViewByPosition(this.mPendingScrollPosition);
                    if (findViewByPosition == null) {
                        if (getChildCount() > 0) {
                            if ((this.mPendingScrollPosition < getPosition(getChildAt(0))) == this.mShouldReverseLayout) {
                                z = true;
                            }
                            aVar.f989d = z;
                        }
                        aVar.m12255a();
                    } else if (this.mOrientationHelper.mo8787c(findViewByPosition) > this.mOrientationHelper.mo8778l()) {
                        aVar.m12255a();
                        return true;
                    } else if (this.mOrientationHelper.mo8785e(findViewByPosition) - this.mOrientationHelper.mo8779k() < 0) {
                        aVar.f988c = this.mOrientationHelper.mo8779k();
                        aVar.f989d = false;
                        return true;
                    } else if (this.mOrientationHelper.mo8783g() - this.mOrientationHelper.mo8788b(findViewByPosition) < 0) {
                        aVar.f988c = this.mOrientationHelper.mo8783g();
                        aVar.f989d = true;
                        return true;
                    } else {
                        if (aVar.f989d) {
                            i2 = this.mOrientationHelper.m8777m() + this.mOrientationHelper.mo8788b(findViewByPosition);
                        } else {
                            i2 = this.mOrientationHelper.mo8785e(findViewByPosition);
                        }
                        aVar.f988c = i2;
                    }
                    return true;
                } else {
                    boolean z3 = this.mShouldReverseLayout;
                    aVar.f989d = z3;
                    if (z3) {
                        aVar.f988c = this.mOrientationHelper.mo8783g() - this.mPendingScrollPositionOffset;
                    } else {
                        aVar.f988c = this.mOrientationHelper.mo8779k() + this.mPendingScrollPositionOffset;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private void updateAnchorInfoForLayout(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var, C0143a aVar) {
        if (!updateAnchorFromPendingData(a0Var, aVar) && !updateAnchorFromChildren(vVar, a0Var, aVar)) {
            aVar.m12255a();
            aVar.f987b = this.mStackFromEnd ? a0Var.m12246b() - 1 : 0;
        }
    }

    private void updateLayoutState(int i, int i2, boolean z, RecyclerView.C0149a0 a0Var) {
        int i3;
        this.mLayoutState.f1006l = resolveIsInfinite();
        this.mLayoutState.f1000f = i;
        int[] iArr = this.mReusableIntPair;
        boolean z2 = false;
        iArr[0] = 0;
        int i4 = 1;
        iArr[1] = 0;
        calculateExtraLayoutSpace(a0Var, iArr);
        int max = Math.max(0, this.mReusableIntPair[0]);
        int max2 = Math.max(0, this.mReusableIntPair[1]);
        if (i == 1) {
            z2 = true;
        }
        C0145c cVar = this.mLayoutState;
        int i5 = z2 ? max2 : max;
        cVar.f1002h = i5;
        if (!z2) {
            max = max2;
        }
        cVar.f1003i = max;
        if (z2) {
            cVar.f1002h = this.mOrientationHelper.mo8782h() + i5;
            View childClosestToEnd = getChildClosestToEnd();
            C0145c cVar2 = this.mLayoutState;
            if (this.mShouldReverseLayout) {
                i4 = -1;
            }
            cVar2.f999e = i4;
            int position = getPosition(childClosestToEnd);
            C0145c cVar3 = this.mLayoutState;
            cVar2.f998d = position + cVar3.f999e;
            cVar3.f996b = this.mOrientationHelper.mo8788b(childClosestToEnd);
            i3 = this.mOrientationHelper.mo8788b(childClosestToEnd) - this.mOrientationHelper.mo8783g();
        } else {
            View childClosestToStart = getChildClosestToStart();
            C0145c cVar4 = this.mLayoutState;
            cVar4.f1002h = this.mOrientationHelper.mo8779k() + cVar4.f1002h;
            C0145c cVar5 = this.mLayoutState;
            if (!this.mShouldReverseLayout) {
                i4 = -1;
            }
            cVar5.f999e = i4;
            int position2 = getPosition(childClosestToStart);
            C0145c cVar6 = this.mLayoutState;
            cVar5.f998d = position2 + cVar6.f999e;
            cVar6.f996b = this.mOrientationHelper.mo8785e(childClosestToStart);
            i3 = (-this.mOrientationHelper.mo8785e(childClosestToStart)) + this.mOrientationHelper.mo8779k();
        }
        C0145c cVar7 = this.mLayoutState;
        cVar7.f997c = i2;
        if (z) {
            cVar7.f997c = i2 - i3;
        }
        cVar7.f1001g = i3;
    }

    private void updateLayoutStateToFillEnd(C0143a aVar) {
        updateLayoutStateToFillEnd(aVar.f987b, aVar.f988c);
    }

    private void updateLayoutStateToFillStart(C0143a aVar) {
        updateLayoutStateToFillStart(aVar.f987b, aVar.f988c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void assertNotInLayoutOrScroll(String str) {
        if (this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public void calculateExtraLayoutSpace(RecyclerView.C0149a0 a0Var, int[] iArr) {
        int i;
        int extraLayoutSpace = getExtraLayoutSpace(a0Var);
        if (this.mLayoutState.f1000f == -1) {
            i = 0;
        } else {
            i = extraLayoutSpace;
            extraLayoutSpace = 0;
        }
        iArr[0] = extraLayoutSpace;
        iArr[1] = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public boolean canScrollHorizontally() {
        return this.mOrientation == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public boolean canScrollVertically() {
        return this.mOrientation == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.C0149a0 a0Var, RecyclerView.AbstractC0169o.AbstractC0172c cVar) {
        if (this.mOrientation != 0) {
            i = i2;
        }
        if (getChildCount() != 0 && i != 0) {
            ensureLayoutState();
            updateLayoutState(i > 0 ? 1 : -1, Math.abs(i), true, a0Var);
            collectPrefetchPositionsForLayoutState(a0Var, this.mLayoutState, cVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void collectInitialPrefetchPositions(int i, RecyclerView.AbstractC0169o.AbstractC0172c cVar) {
        boolean z;
        int i2;
        C0146d dVar = this.mPendingSavedState;
        int i3 = -1;
        if (dVar == null || !dVar.m12248a()) {
            resolveShouldLayoutReverse();
            z = this.mShouldReverseLayout;
            i2 = this.mPendingScrollPosition;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            C0146d dVar2 = this.mPendingSavedState;
            z = dVar2.f1009c;
            i2 = dVar2.f1007a;
        }
        if (!z) {
            i3 = 1;
        }
        for (int i4 = 0; i4 < this.mInitialPrefetchItemCount && i2 >= 0 && i2 < i; i4++) {
            ((GapWorker.C1815b) cVar).m8792a(i2, 0);
            i2 += i3;
        }
    }

    public void collectPrefetchPositionsForLayoutState(RecyclerView.C0149a0 a0Var, C0145c cVar, RecyclerView.AbstractC0169o.AbstractC0172c cVar2) {
        int i = cVar.f998d;
        if (i >= 0 && i < a0Var.m12246b()) {
            ((GapWorker.C1815b) cVar2).m8792a(i, Math.max(0, cVar.f1001g));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int computeHorizontalScrollExtent(RecyclerView.C0149a0 a0Var) {
        return computeScrollExtent(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int computeHorizontalScrollOffset(RecyclerView.C0149a0 a0Var) {
        return computeScrollOffset(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int computeHorizontalScrollRange(RecyclerView.C0149a0 a0Var) {
        return computeScrollRange(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0186z.AbstractC0188b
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

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int computeVerticalScrollExtent(RecyclerView.C0149a0 a0Var) {
        return computeScrollExtent(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int computeVerticalScrollOffset(RecyclerView.C0149a0 a0Var) {
        return computeScrollOffset(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int computeVerticalScrollRange(RecyclerView.C0149a0 a0Var) {
        return computeScrollRange(a0Var);
    }

    public int convertFocusDirectionToLayoutDirection(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.mOrientation == 1) ? 1 : Integer.MIN_VALUE : this.mOrientation == 0 ? 1 : Integer.MIN_VALUE : this.mOrientation == 1 ? -1 : Integer.MIN_VALUE : this.mOrientation == 0 ? -1 : Integer.MIN_VALUE : (this.mOrientation != 1 && isLayoutRTL()) ? -1 : 1 : (this.mOrientation != 1 && isLayoutRTL()) ? 1 : -1;
    }

    public C0145c createLayoutState() {
        return new C0145c();
    }

    public void ensureLayoutState() {
        if (this.mLayoutState == null) {
            this.mLayoutState = createLayoutState();
        }
    }

    public int fill(RecyclerView.C0181v vVar, C0145c cVar, RecyclerView.C0149a0 a0Var, boolean z) {
        int i = cVar.f997c;
        int i2 = cVar.f1001g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                cVar.f1001g = i2 + i;
            }
            recycleByLayoutState(vVar, cVar);
        }
        int i3 = cVar.f997c + cVar.f1002h;
        C0144b bVar = this.mLayoutChunkResult;
        while (true) {
            if ((!cVar.f1006l && i3 <= 0) || !cVar.m12250b(a0Var)) {
                break;
            }
            bVar.f991a = 0;
            bVar.f992b = false;
            bVar.f993c = false;
            bVar.f994d = false;
            layoutChunk(vVar, a0Var, cVar, bVar);
            if (!bVar.f992b) {
                int i4 = cVar.f996b;
                int i5 = bVar.f991a;
                cVar.f996b = (cVar.f1000f * i5) + i4;
                if (!bVar.f993c || cVar.f1005k != null || !a0Var.f1016g) {
                    cVar.f997c -= i5;
                    i3 -= i5;
                }
                int i6 = cVar.f1001g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    cVar.f1001g = i7;
                    int i8 = cVar.f997c;
                    if (i8 < 0) {
                        cVar.f1001g = i7 + i8;
                    }
                    recycleByLayoutState(vVar, cVar);
                }
                if (z && bVar.f994d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - cVar.f997c;
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), true, false);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public View findFirstVisibleChildClosestToEnd(boolean z, boolean z2) {
        if (this.mShouldReverseLayout) {
            return findOneVisibleChild(0, getChildCount(), z, z2);
        }
        return findOneVisibleChild(getChildCount() - 1, -1, z, z2);
    }

    public View findFirstVisibleChildClosestToStart(boolean z, boolean z2) {
        if (this.mShouldReverseLayout) {
            return findOneVisibleChild(getChildCount() - 1, -1, z, z2);
        }
        return findOneVisibleChild(0, getChildCount(), z, z2);
    }

    public int findFirstVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), false, true);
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

    public int findLastVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, false, true);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public View findOnePartiallyOrCompletelyInvisibleChild(int i, int i2) {
        int i3;
        int i4;
        ensureLayoutState();
        if ((i2 > i ? (char) 1 : i2 < i ? (char) 65535 : (char) 0) == 0) {
            return getChildAt(i);
        }
        if (this.mOrientationHelper.mo8785e(getChildAt(i)) < this.mOrientationHelper.mo8779k()) {
            i4 = 16644;
            i3 = 16388;
        } else {
            i4 = 4161;
            i3 = CoreProtocolImpl.C0635a.f3779a;
        }
        if (this.mOrientation == 0) {
            return this.mHorizontalBoundCheck.m8767a(i, i2, i4, i3);
        }
        return this.mVerticalBoundCheck.m8767a(i, i2, i4, i3);
    }

    public View findOneVisibleChild(int i, int i2, boolean z, boolean z2) {
        ensureLayoutState();
        int i3 = 320;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        if (this.mOrientation == 0) {
            return this.mHorizontalBoundCheck.m8767a(i, i2, i4, i3);
        }
        return this.mVerticalBoundCheck.m8767a(i, i2, i4, i3);
    }

    public View findReferenceChild(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var, int i, int i2, int i3) {
        ensureLayoutState();
        int k = this.mOrientationHelper.mo8779k();
        int g = this.mOrientationHelper.mo8783g();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View childAt = getChildAt(i);
            int position = getPosition(childAt);
            if (position >= 0 && position < i3) {
                if (((RecyclerView.C0174p) childAt.getLayoutParams()).m12221c()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else if (this.mOrientationHelper.mo8785e(childAt) < g && this.mOrientationHelper.mo8788b(childAt) >= k) {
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

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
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

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public RecyclerView.C0174p generateDefaultLayoutParams() {
        return new RecyclerView.C0174p(-2, -2);
    }

    @Deprecated
    public int getExtraLayoutSpace(RecyclerView.C0149a0 a0Var) {
        if (a0Var.f1010a != -1) {
            return this.mOrientationHelper.mo8778l();
        }
        return 0;
    }

    public int getInitialPrefetchItemCount() {
        return this.mInitialPrefetchItemCount;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    public boolean getReverseLayout() {
        return this.mReverseLayout;
    }

    public boolean getStackFromEnd() {
        return this.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    public boolean isSmoothScrollbarEnabled() {
        return this.mSmoothScrollbarEnabled;
    }

    public void layoutChunk(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var, C0145c cVar, C0144b bVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        View c = cVar.m12249c(vVar);
        if (c == null) {
            bVar.f992b = true;
            return;
        }
        RecyclerView.C0174p pVar = (RecyclerView.C0174p) c.getLayoutParams();
        if (cVar.f1005k == null) {
            if (this.mShouldReverseLayout == (cVar.f1000f == -1)) {
                addView(c);
            } else {
                addView(c, 0);
            }
        } else {
            if (this.mShouldReverseLayout == (cVar.f1000f == -1)) {
                addDisappearingView(c);
            } else {
                addDisappearingView(c, 0);
            }
        }
        measureChildWithMargins(c, 0, 0);
        bVar.f991a = this.mOrientationHelper.mo8787c(c);
        if (this.mOrientation == 1) {
            if (isLayoutRTL()) {
                i5 = getWidth() - getPaddingRight();
                i4 = i5 - this.mOrientationHelper.mo8786d(c);
            } else {
                i4 = getPaddingLeft();
                i5 = this.mOrientationHelper.mo8786d(c) + i4;
            }
            if (cVar.f1000f == -1) {
                int i6 = cVar.f996b;
                i3 = i6 - bVar.f991a;
                i = i6;
                i2 = i5;
            } else {
                int i7 = cVar.f996b;
                i = bVar.f991a + i7;
                i3 = i7;
                i2 = i5;
            }
        } else {
            int paddingTop = getPaddingTop();
            int d = this.mOrientationHelper.mo8786d(c) + paddingTop;
            if (cVar.f1000f == -1) {
                int i8 = cVar.f996b;
                i4 = i8 - bVar.f991a;
                i2 = i8;
                i3 = paddingTop;
                i = d;
            } else {
                int i9 = cVar.f996b;
                i2 = bVar.f991a + i9;
                i3 = paddingTop;
                i = d;
                i4 = i9;
            }
        }
        layoutDecoratedWithMargins(c, i4, i3, i2, i);
        if (pVar.m12221c() || pVar.m12222b()) {
            bVar.f993c = true;
        }
        bVar.f994d = c.hasFocusable();
    }

    public void onAnchorReady(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var, C0143a aVar, int i) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.C0181v vVar) {
        super.onDetachedFromWindow(recyclerView, vVar);
        if (this.mRecycleChildrenOnDetach) {
            removeAndRecycleAllViews(vVar);
            vVar.m12217b();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public View onFocusSearchFailed(View view, int i, RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var) {
        int convertFocusDirectionToLayoutDirection;
        View view2;
        View view3;
        resolveShouldLayoutReverse();
        if (getChildCount() == 0 || (convertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i)) == Integer.MIN_VALUE) {
            return null;
        }
        ensureLayoutState();
        updateLayoutState(convertFocusDirectionToLayoutDirection, (int) (this.mOrientationHelper.mo8778l() * MAX_SCROLL_FACTOR), false, a0Var);
        C0145c cVar = this.mLayoutState;
        cVar.f1001g = Integer.MIN_VALUE;
        cVar.f995a = false;
        fill(vVar, cVar, a0Var, true);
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

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(findFirstVisibleItemPosition());
            accessibilityEvent.setToIndex(findLastVisibleItemPosition());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onLayoutChildren(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        View findViewByPosition;
        int i7;
        int i8;
        int i9 = -1;
        if (!(this.mPendingSavedState == null && this.mPendingScrollPosition == -1) && a0Var.m12246b() == 0) {
            removeAndRecycleAllViews(vVar);
            return;
        }
        C0146d dVar = this.mPendingSavedState;
        if (dVar != null && dVar.m12248a()) {
            this.mPendingScrollPosition = this.mPendingSavedState.f1007a;
        }
        ensureLayoutState();
        this.mLayoutState.f995a = false;
        resolveShouldLayoutReverse();
        View focusedChild = getFocusedChild();
        C0143a aVar = this.mAnchorInfo;
        if (!aVar.f990e || this.mPendingScrollPosition != -1 || this.mPendingSavedState != null) {
            aVar.m12252d();
            C0143a aVar2 = this.mAnchorInfo;
            aVar2.f989d = this.mShouldReverseLayout ^ this.mStackFromEnd;
            updateAnchorInfoForLayout(vVar, a0Var, aVar2);
            this.mAnchorInfo.f990e = true;
        } else if (focusedChild != null && (this.mOrientationHelper.mo8785e(focusedChild) >= this.mOrientationHelper.mo8783g() || this.mOrientationHelper.mo8788b(focusedChild) <= this.mOrientationHelper.mo8779k())) {
            this.mAnchorInfo.m12253c(focusedChild, getPosition(focusedChild));
        }
        C0145c cVar = this.mLayoutState;
        cVar.f1000f = cVar.f1004j >= 0 ? 1 : -1;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(a0Var, iArr);
        int k = this.mOrientationHelper.mo8779k() + Math.max(0, this.mReusableIntPair[0]);
        int h = this.mOrientationHelper.mo8782h() + Math.max(0, this.mReusableIntPair[1]);
        if (!(!a0Var.f1016g || (i6 = this.mPendingScrollPosition) == -1 || this.mPendingScrollPositionOffset == Integer.MIN_VALUE || (findViewByPosition = findViewByPosition(i6)) == null)) {
            if (this.mShouldReverseLayout) {
                i7 = this.mOrientationHelper.mo8783g() - this.mOrientationHelper.mo8788b(findViewByPosition);
                i8 = this.mPendingScrollPositionOffset;
            } else {
                i8 = this.mOrientationHelper.mo8785e(findViewByPosition) - this.mOrientationHelper.mo8779k();
                i7 = this.mPendingScrollPositionOffset;
            }
            int i10 = i7 - i8;
            if (i10 > 0) {
                k += i10;
            } else {
                h -= i10;
            }
        }
        C0143a aVar3 = this.mAnchorInfo;
        if (!aVar3.f989d ? !this.mShouldReverseLayout : this.mShouldReverseLayout) {
            i9 = 1;
        }
        onAnchorReady(vVar, a0Var, aVar3, i9);
        detachAndScrapAttachedViews(vVar);
        this.mLayoutState.f1006l = resolveIsInfinite();
        Objects.requireNonNull(this.mLayoutState);
        this.mLayoutState.f1003i = 0;
        C0143a aVar4 = this.mAnchorInfo;
        if (aVar4.f989d) {
            updateLayoutStateToFillStart(aVar4);
            C0145c cVar2 = this.mLayoutState;
            cVar2.f1002h = k;
            fill(vVar, cVar2, a0Var, false);
            C0145c cVar3 = this.mLayoutState;
            i2 = cVar3.f996b;
            int i11 = cVar3.f998d;
            int i12 = cVar3.f997c;
            if (i12 > 0) {
                h += i12;
            }
            updateLayoutStateToFillEnd(this.mAnchorInfo);
            C0145c cVar4 = this.mLayoutState;
            cVar4.f1002h = h;
            cVar4.f998d += cVar4.f999e;
            fill(vVar, cVar4, a0Var, false);
            C0145c cVar5 = this.mLayoutState;
            i = cVar5.f996b;
            int i13 = cVar5.f997c;
            if (i13 > 0) {
                updateLayoutStateToFillStart(i11, i2);
                C0145c cVar6 = this.mLayoutState;
                cVar6.f1002h = i13;
                fill(vVar, cVar6, a0Var, false);
                i2 = this.mLayoutState.f996b;
            }
        } else {
            updateLayoutStateToFillEnd(aVar4);
            C0145c cVar7 = this.mLayoutState;
            cVar7.f1002h = h;
            fill(vVar, cVar7, a0Var, false);
            C0145c cVar8 = this.mLayoutState;
            i = cVar8.f996b;
            int i14 = cVar8.f998d;
            int i15 = cVar8.f997c;
            if (i15 > 0) {
                k += i15;
            }
            updateLayoutStateToFillStart(this.mAnchorInfo);
            C0145c cVar9 = this.mLayoutState;
            cVar9.f1002h = k;
            cVar9.f998d += cVar9.f999e;
            fill(vVar, cVar9, a0Var, false);
            C0145c cVar10 = this.mLayoutState;
            i2 = cVar10.f996b;
            int i16 = cVar10.f997c;
            if (i16 > 0) {
                updateLayoutStateToFillEnd(i14, i);
                C0145c cVar11 = this.mLayoutState;
                cVar11.f1002h = i16;
                fill(vVar, cVar11, a0Var, false);
                i = this.mLayoutState.f996b;
            }
        }
        if (getChildCount() > 0) {
            if (this.mShouldReverseLayout ^ this.mStackFromEnd) {
                int fixLayoutEndGap = fixLayoutEndGap(i, vVar, a0Var, true);
                i4 = i2 + fixLayoutEndGap;
                i3 = i + fixLayoutEndGap;
                i5 = fixLayoutStartGap(i4, vVar, a0Var, false);
            } else {
                int fixLayoutStartGap = fixLayoutStartGap(i2, vVar, a0Var, true);
                i4 = i2 + fixLayoutStartGap;
                i3 = i + fixLayoutStartGap;
                i5 = fixLayoutEndGap(i3, vVar, a0Var, false);
            }
            i2 = i4 + i5;
            i = i3 + i5;
        }
        layoutForPredictiveAnimations(vVar, a0Var, i2, i);
        if (!a0Var.f1016g) {
            AbstractC1819p pVar = this.mOrientationHelper;
            pVar.f8720b = pVar.mo8778l();
        } else {
            this.mAnchorInfo.m12252d();
        }
        this.mLastStackFromEnd = this.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onLayoutCompleted(RecyclerView.C0149a0 a0Var) {
        super.onLayoutCompleted(a0Var);
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mAnchorInfo.m12252d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof C0146d) {
            this.mPendingSavedState = (C0146d) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public Parcelable onSaveInstanceState() {
        C0146d dVar = this.mPendingSavedState;
        if (dVar != null) {
            return new C0146d(dVar);
        }
        C0146d dVar2 = new C0146d();
        if (getChildCount() > 0) {
            ensureLayoutState();
            boolean z = this.mLastStackFromEnd ^ this.mShouldReverseLayout;
            dVar2.f1009c = z;
            if (z) {
                View childClosestToEnd = getChildClosestToEnd();
                dVar2.f1008b = this.mOrientationHelper.mo8783g() - this.mOrientationHelper.mo8788b(childClosestToEnd);
                dVar2.f1007a = getPosition(childClosestToEnd);
            } else {
                View childClosestToStart = getChildClosestToStart();
                dVar2.f1007a = getPosition(childClosestToStart);
                dVar2.f1008b = this.mOrientationHelper.mo8785e(childClosestToStart) - this.mOrientationHelper.mo8779k();
            }
        } else {
            dVar2.f1007a = -1;
        }
        return dVar2;
    }

    public void prepareForDrop(View view, View view2, int i, int i2) {
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        resolveShouldLayoutReverse();
        int position = getPosition(view);
        int position2 = getPosition(view2);
        boolean z = position < position2 ? true : true;
        if (this.mShouldReverseLayout) {
            if (z) {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.mo8783g() - (this.mOrientationHelper.mo8787c(view) + this.mOrientationHelper.mo8785e(view2)));
            } else {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.mo8783g() - this.mOrientationHelper.mo8788b(view2));
            }
        } else if (z) {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.mo8785e(view2));
        } else {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.mo8788b(view2) - this.mOrientationHelper.mo8787c(view));
        }
    }

    public boolean resolveIsInfinite() {
        return this.mOrientationHelper.mo8781i() == 0 && this.mOrientationHelper.mo8784f() == 0;
    }

    public int scrollBy(int i, RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        ensureLayoutState();
        this.mLayoutState.f995a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        updateLayoutState(i2, abs, true, a0Var);
        C0145c cVar = this.mLayoutState;
        int fill = fill(vVar, cVar, a0Var, false) + cVar.f1001g;
        if (fill < 0) {
            return 0;
        }
        if (abs > fill) {
            i = i2 * fill;
        }
        this.mOrientationHelper.mo8774p(-i);
        this.mLayoutState.f1004j = i;
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int scrollHorizontallyBy(int i, RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var) {
        if (this.mOrientation == 1) {
            return 0;
        }
        return scrollBy(i, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void scrollToPosition(int i) {
        this.mPendingScrollPosition = i;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        C0146d dVar = this.mPendingSavedState;
        if (dVar != null) {
            dVar.f1007a = -1;
        }
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i, int i2) {
        this.mPendingScrollPosition = i;
        this.mPendingScrollPositionOffset = i2;
        C0146d dVar = this.mPendingSavedState;
        if (dVar != null) {
            dVar.f1007a = -1;
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int scrollVerticallyBy(int i, RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var) {
        if (this.mOrientation == 0) {
            return 0;
        }
        return scrollBy(i, vVar, a0Var);
    }

    public void setInitialPrefetchItemCount(int i) {
        this.mInitialPrefetchItemCount = i;
    }

    public void setOrientation(int i) {
        if (i == 0 || i == 1) {
            assertNotInLayoutOrScroll(null);
            if (i != this.mOrientation || this.mOrientationHelper == null) {
                AbstractC1819p a = AbstractC1819p.m8789a(this, i);
                this.mOrientationHelper = a;
                this.mAnchorInfo.f986a = a;
                this.mOrientation = i;
                requestLayout();
                return;
            }
            return;
        }
        throw new IllegalArgumentException(outline.m3595w("invalid orientation:", i));
    }

    public void setRecycleChildrenOnDetach(boolean z) {
        this.mRecycleChildrenOnDetach = z;
    }

    public void setReverseLayout(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (z != this.mReverseLayout) {
            this.mReverseLayout = z;
            requestLayout();
        }
    }

    public void setSmoothScrollbarEnabled(boolean z) {
        this.mSmoothScrollbarEnabled = z;
    }

    public void setStackFromEnd(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (this.mStackFromEnd != z) {
            this.mStackFromEnd = z;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public boolean shouldMeasureTwice() {
        return (getHeightMode() == 1073741824 || getWidthMode() == 1073741824 || !hasFlexibleChildInBothOrientations()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C0149a0 a0Var, int i) {
        LinearSmoothScroller lVar = new LinearSmoothScroller(recyclerView.getContext());
        lVar.setTargetPosition(i);
        startSmoothScroll(lVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && this.mLastStackFromEnd == this.mStackFromEnd;
    }

    public void validateChildOrder() {
        StringBuilder T = outline.m3646T("validating child count ");
        T.append(getChildCount());
        Log.d(TAG, T.toString());
        boolean z = true;
        if (getChildCount() >= 1) {
            int position = getPosition(getChildAt(0));
            int e = this.mOrientationHelper.mo8785e(getChildAt(0));
            if (this.mShouldReverseLayout) {
                for (int i = 1; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    int position2 = getPosition(childAt);
                    int e2 = this.mOrientationHelper.mo8785e(childAt);
                    if (position2 < position) {
                        logChildren();
                        StringBuilder T2 = outline.m3646T("detected invalid position. loc invalid? ");
                        if (e2 >= e) {
                            z = false;
                        }
                        T2.append(z);
                        throw new RuntimeException(T2.toString());
                    } else if (e2 > e) {
                        logChildren();
                        throw new RuntimeException("detected invalid location");
                    }
                }
                return;
            }
            for (int i2 = 1; i2 < getChildCount(); i2++) {
                View childAt2 = getChildAt(i2);
                int position3 = getPosition(childAt2);
                int e3 = this.mOrientationHelper.mo8785e(childAt2);
                if (position3 < position) {
                    logChildren();
                    StringBuilder T3 = outline.m3646T("detected invalid position. loc invalid? ");
                    if (e3 >= e) {
                        z = false;
                    }
                    T3.append(z);
                    throw new RuntimeException(T3.toString());
                } else if (e3 < e) {
                    logChildren();
                    throw new RuntimeException("detected invalid location");
                }
            }
        }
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
        this.mAnchorInfo = new C0143a();
        this.mLayoutChunkResult = new C0144b();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        setOrientation(i);
        setReverseLayout(z);
    }

    private void updateLayoutStateToFillEnd(int i, int i2) {
        this.mLayoutState.f997c = this.mOrientationHelper.mo8783g() - i2;
        C0145c cVar = this.mLayoutState;
        cVar.f999e = this.mShouldReverseLayout ? -1 : 1;
        cVar.f998d = i;
        cVar.f1000f = 1;
        cVar.f996b = i2;
        cVar.f1001g = Integer.MIN_VALUE;
    }

    private void updateLayoutStateToFillStart(int i, int i2) {
        this.mLayoutState.f997c = i2 - this.mOrientationHelper.mo8779k();
        C0145c cVar = this.mLayoutState;
        cVar.f998d = i;
        cVar.f999e = this.mShouldReverseLayout ? 1 : -1;
        cVar.f1000f = -1;
        cVar.f996b = i2;
        cVar.f1001g = Integer.MIN_VALUE;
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
        this.mAnchorInfo = new C0143a();
        this.mLayoutChunkResult = new C0144b();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        RecyclerView.AbstractC0169o.C0173d properties = RecyclerView.AbstractC0169o.getProperties(context, attributeSet, i, i2);
        setOrientation(properties.f1038a);
        setReverseLayout(properties.f1040c);
        setStackFromEnd(properties.f1041d);
    }
}
