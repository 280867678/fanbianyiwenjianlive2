package com.slzhibo.library.ui.view.widget.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.p001v4.view.ViewCompat;
import android.support.p004v7.widget.LinearSmoothScroller;
import android.support.p004v7.widget.OrientationHelper;
import android.support.p004v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import p067e.slzhibo.library.ui.view.widget.flexbox.FlexContainer;
import p067e.slzhibo.library.ui.view.widget.flexbox.FlexLine;
import p067e.slzhibo.library.ui.view.widget.flexbox.FlexboxHelper;

/* renamed from: com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayoutManager */
/* loaded from: classes2.dex */
public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements FlexContainer, RecyclerView.SmoothScroller.ScrollVectorProvider {

    /* renamed from: B */
    public static final Rect f8573B = new Rect();

    /* renamed from: A */
    public FlexboxHelper.C5889b f8574A;

    /* renamed from: b */
    public int f8575b;

    /* renamed from: c */
    public int f8576c;

    /* renamed from: d */
    public int f8577d;

    /* renamed from: e */
    public int f8578e;

    /* renamed from: f */
    public int f8579f;

    /* renamed from: g */
    public boolean f8580g;

    /* renamed from: h */
    public boolean f8581h;

    /* renamed from: i */
    public List<FlexLine> f8582i;

    /* renamed from: j */
    public final FlexboxHelper f8583j;

    /* renamed from: k */
    public RecyclerView.Recycler f8584k;

    /* renamed from: l */
    public RecyclerView.State f8585l;

    /* renamed from: m */
    public C2895c f8586m;

    /* renamed from: n */
    public C2894b f8587n;

    /* renamed from: o */
    public OrientationHelper f8588o;

    /* renamed from: p */
    public OrientationHelper f8589p;

    /* renamed from: q */
    public SavedState f8590q;

    /* renamed from: r */
    public int f8591r;

    /* renamed from: s */
    public int f8592s;

    /* renamed from: t */
    public int f8593t;

    /* renamed from: u */
    public int f8594u;

    /* renamed from: v */
    public boolean f8595v;

    /* renamed from: w */
    public SparseArray<View> f8596w;

    /* renamed from: x */
    public final Context f8597x;

    /* renamed from: y */
    public View f8598y;

    /* renamed from: z */
    public int f8599z;

    /* renamed from: com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayoutManager$SavedState */
    /* loaded from: classes2.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C2892a();

        /* renamed from: b */
        public int f8609b;

        /* renamed from: c */
        public int f8610c;

        /* renamed from: com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayoutManager$SavedState$a */
        /* loaded from: classes2.dex */
        public static class C2892a implements Parcelable.Creator<SavedState> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* renamed from: n */
        public final void m13954n() {
            this.f8609b = -1;
        }

        public String toString() {
            return "SavedState{mAnchorPosition=" + this.f8609b + ", mAnchorOffset=" + this.f8610c + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f8609b);
            parcel.writeInt(this.f8610c);
        }

        public SavedState() {
        }

        /* renamed from: a */
        public final boolean m13961a(int i) {
            int i2 = this.f8609b;
            return i2 >= 0 && i2 < i;
        }

        public SavedState(Parcel parcel) {
            this.f8609b = parcel.readInt();
            this.f8610c = parcel.readInt();
        }

        public SavedState(SavedState savedState) {
            this.f8609b = savedState.f8609b;
            this.f8610c = savedState.f8610c;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayoutManager$b */
    /* loaded from: classes2.dex */
    public class C2894b {

        /* renamed from: a */
        public int f8611a;

        /* renamed from: b */
        public int f8612b;

        /* renamed from: c */
        public int f8613c;

        /* renamed from: d */
        public int f8614d;

        /* renamed from: e */
        public boolean f8615e;

        /* renamed from: f */
        public boolean f8616f;

        /* renamed from: g */
        public boolean f8617g;

        public C2894b() {
            this.f8614d = 0;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f8611a + ", mFlexLinePosition=" + this.f8612b + ", mCoordinate=" + this.f8613c + ", mPerpendicularCoordinate=" + this.f8614d + ", mLayoutFromEnd=" + this.f8615e + ", mValid=" + this.f8616f + ", mAssignedFromSavedState=" + this.f8617g + '}';
        }

        /* renamed from: b */
        public final void m13947b() {
            this.f8611a = -1;
            this.f8612b = -1;
            this.f8613c = Integer.MIN_VALUE;
            boolean z = false;
            this.f8616f = false;
            this.f8617g = false;
            if (FlexboxLayoutManager.this.mo2216a()) {
                if (FlexboxLayoutManager.this.f8576c == 0) {
                    if (FlexboxLayoutManager.this.f8575b == 1) {
                        z = true;
                    }
                    this.f8615e = z;
                    return;
                }
                if (FlexboxLayoutManager.this.f8576c == 2) {
                    z = true;
                }
                this.f8615e = z;
            } else if (FlexboxLayoutManager.this.f8576c == 0) {
                if (FlexboxLayoutManager.this.f8575b == 3) {
                    z = true;
                }
                this.f8615e = z;
            } else {
                if (FlexboxLayoutManager.this.f8576c == 2) {
                    z = true;
                }
                this.f8615e = z;
            }
        }

        /* renamed from: a */
        public final void m13953a() {
            if (FlexboxLayoutManager.this.mo2216a() || !FlexboxLayoutManager.this.f8580g) {
                this.f8613c = this.f8615e ? FlexboxLayoutManager.this.f8588o.getEndAfterPadding() : FlexboxLayoutManager.this.f8588o.getStartAfterPadding();
            } else {
                this.f8613c = this.f8615e ? FlexboxLayoutManager.this.f8588o.getEndAfterPadding() : FlexboxLayoutManager.this.getWidth() - FlexboxLayoutManager.this.f8588o.getStartAfterPadding();
            }
        }

        /* renamed from: a */
        public final void m13952a(View view) {
            if (FlexboxLayoutManager.this.mo2216a() || !FlexboxLayoutManager.this.f8580g) {
                if (this.f8615e) {
                    this.f8613c = FlexboxLayoutManager.this.f8588o.getDecoratedEnd(view) + FlexboxLayoutManager.this.f8588o.getTotalSpaceChange();
                } else {
                    this.f8613c = FlexboxLayoutManager.this.f8588o.getDecoratedStart(view);
                }
            } else if (this.f8615e) {
                this.f8613c = FlexboxLayoutManager.this.f8588o.getDecoratedStart(view) + FlexboxLayoutManager.this.f8588o.getTotalSpaceChange();
            } else {
                this.f8613c = FlexboxLayoutManager.this.f8588o.getDecoratedEnd(view);
            }
            this.f8611a = FlexboxLayoutManager.this.getPosition(view);
            int i = 0;
            this.f8617g = false;
            int[] iArr = FlexboxLayoutManager.this.f8583j.f19608c;
            int i2 = this.f8611a;
            if (i2 == -1) {
                i2 = 0;
            }
            int i3 = iArr[i2];
            if (i3 != -1) {
                i = i3;
            }
            this.f8612b = i;
            if (FlexboxLayoutManager.this.f8582i.size() > this.f8612b) {
                this.f8611a = ((FlexLine) FlexboxLayoutManager.this.f8582i.get(this.f8612b)).f19604o;
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayoutManager$c */
    /* loaded from: classes2.dex */
    public static class C2895c {

        /* renamed from: a */
        public int f8619a;

        /* renamed from: b */
        public boolean f8620b;

        /* renamed from: c */
        public int f8621c;

        /* renamed from: d */
        public int f8622d;

        /* renamed from: e */
        public int f8623e;

        /* renamed from: f */
        public int f8624f;

        /* renamed from: g */
        public int f8625g;

        /* renamed from: h */
        public int f8626h;

        /* renamed from: i */
        public int f8627i;

        /* renamed from: j */
        public boolean f8628j;

        public C2895c() {
            this.f8626h = 1;
            this.f8627i = 1;
        }

        /* renamed from: e */
        public static /* synthetic */ int m13922e(C2895c cVar) {
            int i = cVar.f8621c;
            cVar.f8621c = i + 1;
            return i;
        }

        /* renamed from: f */
        public static /* synthetic */ int m13920f(C2895c cVar) {
            int i = cVar.f8621c;
            cVar.f8621c = i - 1;
            return i;
        }

        public String toString() {
            return "LayoutState{mAvailable=" + this.f8619a + ", mFlexLinePosition=" + this.f8621c + ", mPosition=" + this.f8622d + ", mOffset=" + this.f8623e + ", mScrollingOffset=" + this.f8624f + ", mLastScrollDelta=" + this.f8625g + ", mItemDirection=" + this.f8626h + ", mLayoutDirection=" + this.f8627i + '}';
        }

        /* renamed from: a */
        public final boolean m13934a(RecyclerView.State state, List<FlexLine> list) {
            int i;
            int i2 = this.f8622d;
            return i2 >= 0 && i2 < state.getItemCount() && (i = this.f8621c) >= 0 && i < list.size();
        }
    }

    public FlexboxLayoutManager(Context context) {
        this(context, 0, 1);
    }

    public static boolean isMeasurementUpToDate(int i, int i2, int i3) {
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

    private boolean shouldMeasureChild(View view, int i, int i2, RecyclerView.LayoutParams layoutParams) {
        return view.isLayoutRequested() || !isMeasurementCacheEnabled() || !isMeasurementUpToDate(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) layoutParams).width) || !isMeasurementUpToDate(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    /* renamed from: a */
    public void mo2209a(FlexLine bVar) {
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return !mo2216a() || getWidth() > this.f8598y.getWidth();
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return mo2216a() || getHeight() > this.f8598y.getHeight();
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        computeScrollOffset(state);
        return computeScrollOffset(state);
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    public final int computeScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        m13999c();
        View c = m13998c(itemCount);
        View d = m13991d(itemCount);
        if (state.getItemCount() == 0 || c == null || d == null) {
            return 0;
        }
        return Math.min(this.f8588o.getTotalSpace(), this.f8588o.getDecoratedEnd(d) - this.f8588o.getDecoratedStart(c));
    }

    public final int computeScrollOffset(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View c = m13998c(itemCount);
        View d = m13991d(itemCount);
        if (!(state.getItemCount() == 0 || c == null || d == null)) {
            int position = getPosition(c);
            int position2 = getPosition(d);
            int abs = Math.abs(this.f8588o.getDecoratedEnd(d) - this.f8588o.getDecoratedStart(c));
            int[] iArr = this.f8583j.f19608c;
            int i = iArr[position];
            if (!(i == 0 || i == -1)) {
                return Math.round((i * (abs / ((iArr[position2] - i) + 1))) + (this.f8588o.getStartAfterPadding() - this.f8588o.getDecoratedStart(c)));
            }
        }
        return 0;
    }

    public final int computeScrollRange(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View c = m13998c(itemCount);
        View d = m13991d(itemCount);
        if (state.getItemCount() == 0 || c == null || d == null) {
            return 0;
        }
        int findFirstVisibleItemPosition = findFirstVisibleItemPosition();
        return (int) ((Math.abs(this.f8588o.getDecoratedEnd(d) - this.f8588o.getDecoratedStart(c)) / ((findLastVisibleItemPosition() - findFirstVisibleItemPosition) + 1)) * state.getItemCount());
    }

    @Override // android.support.p004v7.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF computeScrollVectorForPosition(int i) {
        if (getChildCount() == 0) {
            return null;
        }
        int i2 = i < getPosition(getChildAt(0)) ? -1 : 1;
        if (mo2216a()) {
            return new PointF(0.0f, i2);
        }
        return new PointF(i2, 0.0f);
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    public final void ensureLayoutState() {
        if (this.f8586m == null) {
            this.f8586m = new C2895c();
        }
    }

    public int findFirstVisibleItemPosition() {
        View a = m14020a(0, getChildCount(), false);
        if (a == null) {
            return -1;
        }
        return getPosition(a);
    }

    public int findLastVisibleItemPosition() {
        View a = m14020a(getChildCount() - 1, -1, false);
        if (a == null) {
            return -1;
        }
        return getPosition(a);
    }

    public final int fixLayoutEndGap(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int i2;
        int endAfterPadding;
        if (!mo2216a() && this.f8580g) {
            int startAfterPadding = i - this.f8588o.getStartAfterPadding();
            if (startAfterPadding <= 0) {
                return 0;
            }
            i2 = m14019a(startAfterPadding, recycler, state);
        } else {
            int endAfterPadding2 = this.f8588o.getEndAfterPadding() - i;
            if (endAfterPadding2 <= 0) {
                return 0;
            }
            i2 = -m14019a(-endAfterPadding2, recycler, state);
        }
        int i3 = i + i2;
        if (!z || (endAfterPadding = this.f8588o.getEndAfterPadding() - i3) <= 0) {
            return i2;
        }
        this.f8588o.offsetChildren(endAfterPadding);
        return endAfterPadding + i2;
    }

    public final int fixLayoutStartGap(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int i2;
        int startAfterPadding;
        if (mo2216a() || !this.f8580g) {
            int startAfterPadding2 = i - this.f8588o.getStartAfterPadding();
            if (startAfterPadding2 <= 0) {
                return 0;
            }
            i2 = -m14019a(startAfterPadding2, recycler, state);
        } else {
            int endAfterPadding = this.f8588o.getEndAfterPadding() - i;
            if (endAfterPadding <= 0) {
                return 0;
            }
            i2 = m14019a(-endAfterPadding, recycler, state);
        }
        int i3 = i + i2;
        if (!z || (startAfterPadding = i3 - this.f8588o.getStartAfterPadding()) <= 0) {
            return i2;
        }
        this.f8588o.offsetChildren(-startAfterPadding);
        return i2 - startAfterPadding;
    }

    /* renamed from: g */
    public void m13980g(int i) {
        int i2 = this.f8578e;
        if (i2 != i) {
            if (i2 == 4 || i == 4) {
                removeAllViews();
                m14008b();
            }
            this.f8578e = i;
            requestLayout();
        }
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    public int getAlignContent() {
        return 5;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    public int getAlignItems() {
        return this.f8578e;
    }

    public final View getChildClosestToStart() {
        return getChildAt(0);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    public int getFlexDirection() {
        return this.f8575b;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    public int getFlexItemCount() {
        return this.f8585l.getItemCount();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    public List<FlexLine> getFlexLinesInternal() {
        return this.f8582i;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    public int getFlexWrap() {
        return this.f8576c;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    public int getLargestMainSize() {
        if (this.f8582i.size() == 0) {
            return 0;
        }
        int i = Integer.MIN_VALUE;
        int size = this.f8582i.size();
        for (int i2 = 0; i2 < size; i2++) {
            i = Math.max(i, this.f8582i.get(i2).f19594e);
        }
        return i;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    public int getMaxLine() {
        return this.f8579f;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    public int getSumOfCrossSize() {
        int size = this.f8582i.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += this.f8582i.get(i2).f19596g;
        }
        return i;
    }

    /* renamed from: h */
    public void m13979h(int i) {
        if (this.f8575b != i) {
            removeAllViews();
            this.f8575b = i;
            this.f8588o = null;
            this.f8589p = null;
            m14008b();
            requestLayout();
        }
    }

    /* renamed from: i */
    public void m13978i(int i) {
        if (i != 2) {
            int i2 = this.f8576c;
            if (i2 != i) {
                if (i2 == 0 || i == 0) {
                    removeAllViews();
                    m14008b();
                }
                this.f8576c = i;
                this.f8588o = null;
                this.f8589p = null;
                requestLayout();
                return;
            }
            return;
        }
        throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
    }

    /* renamed from: j */
    public void m13977j(int i) {
        if (this.f8577d != i) {
            this.f8577d = i;
            requestLayout();
        }
    }

    /* renamed from: k */
    public final void m13976k(int i) {
        int findFirstVisibleItemPosition = findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = findLastVisibleItemPosition();
        if (i < findLastVisibleItemPosition) {
            int childCount = getChildCount();
            this.f8583j.m2159d(childCount);
            this.f8583j.m2155e(childCount);
            this.f8583j.m2163c(childCount);
            if (i < this.f8583j.f19608c.length) {
                this.f8599z = i;
                View childClosestToStart = getChildClosestToStart();
                if (childClosestToStart != null) {
                    if (findFirstVisibleItemPosition > i || i > findLastVisibleItemPosition) {
                        this.f8591r = getPosition(childClosestToStart);
                        if (mo2216a() || !this.f8580g) {
                            this.f8592s = this.f8588o.getDecoratedStart(childClosestToStart) - this.f8588o.getStartAfterPadding();
                        } else {
                            this.f8592s = this.f8588o.getDecoratedEnd(childClosestToStart) + this.f8588o.getEndPadding();
                        }
                    }
                }
            }
        }
    }

    /* renamed from: l */
    public final void m13975l(int i) {
        int i2;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int width = getWidth();
        int height = getHeight();
        boolean z = true;
        if (mo2216a()) {
            int i3 = this.f8593t;
            if (i3 == Integer.MIN_VALUE || i3 == width) {
                z = false;
            }
            i2 = this.f8586m.f8620b ? this.f8597x.getResources().getDisplayMetrics().heightPixels : this.f8586m.f8619a;
        } else {
            int i4 = this.f8594u;
            if (i4 == Integer.MIN_VALUE || i4 == height) {
                z = false;
            }
            if (this.f8586m.f8620b) {
                i2 = this.f8597x.getResources().getDisplayMetrics().widthPixels;
            } else {
                i2 = this.f8586m.f8619a;
            }
        }
        this.f8593t = width;
        this.f8594u = height;
        if (this.f8599z != -1 || (this.f8591r == -1 && !z)) {
            int i5 = this.f8599z;
            int min = i5 != -1 ? Math.min(i5, this.f8587n.f8611a) : this.f8587n.f8611a;
            this.f8574A.m2151a();
            if (mo2216a()) {
                if (this.f8582i.size() > 0) {
                    this.f8583j.m2180a(this.f8582i, min);
                    this.f8583j.m2182a(this.f8574A, makeMeasureSpec, makeMeasureSpec2, i2, min, this.f8587n.f8611a, this.f8582i);
                } else {
                    this.f8583j.m2163c(i);
                    this.f8583j.m2181a(this.f8574A, makeMeasureSpec, makeMeasureSpec2, i2, 0, this.f8582i);
                }
            } else if (this.f8582i.size() > 0) {
                this.f8583j.m2180a(this.f8582i, min);
                this.f8583j.m2182a(this.f8574A, makeMeasureSpec2, makeMeasureSpec, i2, min, this.f8587n.f8611a, this.f8582i);
            } else {
                this.f8583j.m2163c(i);
                this.f8583j.m2161c(this.f8574A, makeMeasureSpec, makeMeasureSpec2, i2, 0, this.f8582i);
            }
            this.f8582i = this.f8574A.f19611a;
            this.f8583j.m2174b(makeMeasureSpec, makeMeasureSpec2, min);
            this.f8583j.m2153f(min);
        } else if (!this.f8587n.f8615e) {
            this.f8582i.clear();
            this.f8574A.m2151a();
            if (mo2216a()) {
                this.f8583j.m2165b(this.f8574A, makeMeasureSpec, makeMeasureSpec2, i2, this.f8587n.f8611a, this.f8582i);
            } else {
                this.f8583j.m2157d(this.f8574A, makeMeasureSpec, makeMeasureSpec2, i2, this.f8587n.f8611a, this.f8582i);
            }
            this.f8582i = this.f8574A.f19611a;
            this.f8583j.m2200a(makeMeasureSpec, makeMeasureSpec2);
            this.f8583j.m2202a();
            C2894b bVar = this.f8587n;
            bVar.f8612b = this.f8583j.f19608c[bVar.f8611a];
            this.f8586m.f8621c = this.f8587n.f8612b;
        }
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f8598y = (View) recyclerView.getParent();
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        if (this.f8595v) {
            removeAndRecycleAllViews(recycler);
            recycler.clear();
        }
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        super.onItemsAdded(recyclerView, i, i2);
        m13976k(i);
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        super.onItemsMoved(recyclerView, i, i2, i3);
        m13976k(Math.min(i, i2));
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        super.onItemsRemoved(recyclerView, i, i2);
        m13976k(i);
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.onItemsUpdated(recyclerView, i, i2, obj);
        m13976k(i);
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i;
        int i2;
        this.f8584k = recycler;
        this.f8585l = state;
        int itemCount = state.getItemCount();
        if (itemCount != 0 || !state.isPreLayout()) {
            m13981g();
            m13999c();
            ensureLayoutState();
            this.f8583j.m2159d(itemCount);
            this.f8583j.m2155e(itemCount);
            this.f8583j.m2163c(itemCount);
            this.f8586m.f8628j = false;
            SavedState savedState = this.f8590q;
            if (savedState != null && savedState.m13961a(itemCount)) {
                this.f8591r = this.f8590q.f8609b;
            }
            if (!(this.f8587n.f8616f && this.f8591r == -1 && this.f8590q == null)) {
                this.f8587n.m13947b();
                m14006b(state, this.f8587n);
                this.f8587n.f8616f = true;
            }
            detachAndScrapAttachedViews(recycler);
            if (this.f8587n.f8615e) {
                m14002b(this.f8587n, false, true);
            } else {
                m14011a(this.f8587n, false, true);
            }
            m13975l(itemCount);
            if (this.f8587n.f8615e) {
                m14018a(recycler, state, this.f8586m);
                i2 = this.f8586m.f8623e;
                m14011a(this.f8587n, true, false);
                m14018a(recycler, state, this.f8586m);
                i = this.f8586m.f8623e;
            } else {
                m14018a(recycler, state, this.f8586m);
                i = this.f8586m.f8623e;
                m14002b(this.f8587n, true, false);
                m14018a(recycler, state, this.f8586m);
                i2 = this.f8586m.f8623e;
            }
            if (getChildCount() <= 0) {
                return;
            }
            if (this.f8587n.f8615e) {
                fixLayoutStartGap(i2 + fixLayoutEndGap(i, recycler, state, true), recycler, state, false);
            } else {
                fixLayoutEndGap(i + fixLayoutStartGap(i2, recycler, state, true), recycler, state, false);
            }
        }
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.f8590q = null;
        this.f8591r = -1;
        this.f8592s = Integer.MIN_VALUE;
        this.f8599z = -1;
        this.f8587n.m13947b();
        this.f8596w.clear();
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f8590q = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        SavedState savedState = this.f8590q;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        if (getChildCount() > 0) {
            View childClosestToStart = getChildClosestToStart();
            savedState2.f8609b = getPosition(childClosestToStart);
            savedState2.f8610c = this.f8588o.getDecoratedStart(childClosestToStart) - this.f8588o.getStartAfterPadding();
        } else {
            savedState2.m13954n();
        }
        return savedState2;
    }

    public final void recycleChildren(RecyclerView.Recycler recycler, int i, int i2) {
        while (i2 >= i) {
            removeAndRecycleViewAt(i2, recycler);
            i2--;
        }
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (!mo2216a()) {
            int a = m14019a(i, recycler, state);
            this.f8596w.clear();
            return a;
        }
        int f = m13983f(i);
        this.f8587n.f8614d += f;
        this.f8589p.offsetChildren(-f);
        return f;
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        this.f8591r = i;
        this.f8592s = Integer.MIN_VALUE;
        SavedState savedState = this.f8590q;
        if (savedState != null) {
            savedState.m13954n();
        }
        requestLayout();
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (mo2216a()) {
            int a = m14019a(i, recycler, state);
            this.f8596w.clear();
            return a;
        }
        int f = m13983f(i);
        this.f8587n.f8614d += f;
        this.f8589p.offsetChildren(-f);
        return f;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    public void setFlexLines(List<FlexLine> list) {
        this.f8582i = list;
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    public FlexboxLayoutManager(Context context, int i, int i2) {
        this.f8579f = -1;
        this.f8582i = new ArrayList();
        this.f8583j = new FlexboxHelper(this);
        this.f8587n = new C2894b();
        this.f8591r = -1;
        this.f8592s = Integer.MIN_VALUE;
        this.f8593t = Integer.MIN_VALUE;
        this.f8594u = Integer.MIN_VALUE;
        this.f8596w = new SparseArray<>();
        this.f8599z = -1;
        this.f8574A = new FlexboxHelper.C5889b();
        m13979h(i);
        m13978i(i2);
        m13980g(4);
        setAutoMeasureEnabled(true);
        this.f8597x = context;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    /* renamed from: a */
    public int mo2211a(View view, int i, int i2) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (mo2216a()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return topDecorationHeight + bottomDecorationHeight;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    /* renamed from: b */
    public View mo2208b(int i) {
        View view = this.f8596w.get(i);
        return view != null ? view : this.f8584k.getViewForPosition(i);
    }

    /* renamed from: c */
    public final View m13998c(int i) {
        View c = m13997c(0, getChildCount(), i);
        if (c == null) {
            return null;
        }
        int i2 = this.f8583j.f19608c[getPosition(c)];
        if (i2 == -1) {
            return null;
        }
        return m14013a(c, this.f8582i.get(i2));
    }

    /* renamed from: d */
    public List<FlexLine> m13992d() {
        ArrayList arrayList = new ArrayList(this.f8582i.size());
        int size = this.f8582i.size();
        for (int i = 0; i < size; i++) {
            FlexLine bVar = this.f8582i.get(i);
            if (bVar.m2204b() != 0) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public boolean m13988e() {
        return this.f8580g;
    }

    /* renamed from: f */
    public final void m13984f() {
        int i;
        if (mo2216a()) {
            i = getHeightMode();
        } else {
            i = getWidthMode();
        }
        this.f8586m.f8620b = i == 0 || i == Integer.MIN_VALUE;
    }

    /* renamed from: e */
    public final int m13986e(View view) {
        return getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
        super.onItemsUpdated(recyclerView, i, i2);
        m13976k(i);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    /* renamed from: b */
    public int mo2207b(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), i2, i3, canScrollVertically());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    /* renamed from: a */
    public int mo2212a(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (mo2216a()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return leftDecorationWidth + rightDecorationWidth;
    }

    /* renamed from: e */
    public int m13987e(int i) {
        return this.f8583j.f19608c[i];
    }

    /* renamed from: f */
    public final int m13983f(int i) {
        int i2;
        boolean z = false;
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        m13999c();
        boolean a = mo2216a();
        View view = this.f8598y;
        int width = a ? view.getWidth() : view.getHeight();
        int width2 = a ? getWidth() : getHeight();
        if (getLayoutDirection() == 1) {
            z = true;
        }
        if (z) {
            int abs = Math.abs(i);
            if (i < 0) {
                i2 = Math.min((width2 + this.f8587n.f8614d) - width, abs);
            } else if (this.f8587n.f8614d + i <= 0) {
                return i;
            } else {
                i2 = this.f8587n.f8614d;
            }
        } else if (i > 0) {
            return Math.min((width2 - this.f8587n.f8614d) - width, i);
        } else {
            if (this.f8587n.f8614d + i >= 0) {
                return i;
            }
            i2 = this.f8587n.f8614d;
        }
        return -i2;
    }

    /* renamed from: g */
    public final void m13981g() {
        int layoutDirection = getLayoutDirection();
        int i = this.f8575b;
        boolean z = false;
        if (i == 0) {
            this.f8580g = layoutDirection == 1;
            if (this.f8576c == 2) {
                z = true;
            }
            this.f8581h = z;
        } else if (i == 1) {
            this.f8580g = layoutDirection != 1;
            if (this.f8576c == 2) {
                z = true;
            }
            this.f8581h = z;
        } else if (i == 2) {
            this.f8580g = layoutDirection == 1;
            if (this.f8576c == 2) {
                this.f8580g = !this.f8580g;
            }
            this.f8581h = false;
        } else if (i != 3) {
            this.f8580g = false;
            this.f8581h = false;
        } else {
            if (layoutDirection == 1) {
                z = true;
            }
            this.f8580g = z;
            if (this.f8576c == 2) {
                this.f8580g = !this.f8580g;
            }
            this.f8581h = true;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayoutManager$LayoutParams */
    /* loaded from: classes2.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new C2891a();

        /* renamed from: b */
        public float f8600b;

        /* renamed from: c */
        public float f8601c;

        /* renamed from: d */
        public int f8602d;

        /* renamed from: e */
        public float f8603e;

        /* renamed from: f */
        public int f8604f;

        /* renamed from: g */
        public int f8605g;

        /* renamed from: h */
        public int f8606h;

        /* renamed from: i */
        public int f8607i;

        /* renamed from: j */
        public boolean f8608j;

        /* renamed from: com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayoutManager$LayoutParams$a */
        /* loaded from: classes2.dex */
        public static class C2891a implements Parcelable.Creator<LayoutParams> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LayoutParams[] newArray(int i) {
                return new LayoutParams[i];
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f8600b = 0.0f;
            this.f8601c = 1.0f;
            this.f8602d = -1;
            this.f8603e = -1.0f;
            this.f8606h = ViewCompat.MEASURED_SIZE_MASK;
            this.f8607i = ViewCompat.MEASURED_SIZE_MASK;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: a */
        public int mo13974a() {
            return this.f8602d;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: b */
        public float mo13973b() {
            return this.f8601c;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: c */
        public int mo13972c() {
            return this.f8604f;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: d */
        public int mo13971d() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: e */
        public int mo13970e() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: f */
        public int mo13969f() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: g */
        public float mo13968g() {
            return this.f8600b;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        public int getOrder() {
            return 1;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: h */
        public float mo13967h() {
            return this.f8603e;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: i */
        public int mo13966i() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: j */
        public int mo13965j() {
            return this.f8605g;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: k */
        public boolean mo13964k() {
            return this.f8608j;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: l */
        public int mo13963l() {
            return this.f8607i;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: m */
        public int mo13962m() {
            return this.f8606h;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeFloat(this.f8600b);
            parcel.writeFloat(this.f8601c);
            parcel.writeInt(this.f8602d);
            parcel.writeFloat(this.f8603e);
            parcel.writeInt(this.f8604f);
            parcel.writeInt(this.f8605g);
            parcel.writeInt(this.f8606h);
            parcel.writeInt(this.f8607i);
            parcel.writeByte(this.f8608j ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f8600b = 0.0f;
            this.f8601c = 1.0f;
            this.f8602d = -1;
            this.f8603e = -1.0f;
            this.f8606h = ViewCompat.MEASURED_SIZE_MASK;
            this.f8607i = ViewCompat.MEASURED_SIZE_MASK;
        }

        public LayoutParams(Parcel parcel) {
            super(-2, -2);
            this.f8600b = 0.0f;
            this.f8601c = 1.0f;
            this.f8602d = -1;
            this.f8603e = -1.0f;
            this.f8606h = ViewCompat.MEASURED_SIZE_MASK;
            this.f8607i = ViewCompat.MEASURED_SIZE_MASK;
            this.f8600b = parcel.readFloat();
            this.f8601c = parcel.readFloat();
            this.f8602d = parcel.readInt();
            this.f8603e = parcel.readFloat();
            this.f8604f = parcel.readInt();
            this.f8605g = parcel.readInt();
            this.f8606h = parcel.readInt();
            this.f8607i = parcel.readInt();
            this.f8608j = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    /* renamed from: b */
    public final void m14006b(RecyclerView.State state, C2894b bVar) {
        if (!m14015a(state, bVar, this.f8590q) && !m14016a(state, bVar)) {
            bVar.m13953a();
            bVar.f8611a = 0;
            bVar.f8612b = 0;
        }
    }

    /* renamed from: c */
    public final View m13997c(int i, int i2, int i3) {
        m13999c();
        ensureLayoutState();
        int startAfterPadding = this.f8588o.getStartAfterPadding();
        int endAfterPadding = this.f8588o.getEndAfterPadding();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View childAt = getChildAt(i);
            int position = getPosition(childAt);
            if (position >= 0 && position < i3) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else if (this.f8588o.getDecoratedStart(childAt) >= startAfterPadding && this.f8588o.getDecoratedEnd(childAt) <= endAfterPadding) {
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

    /* renamed from: d */
    public final View m13991d(int i) {
        View c = m13997c(getChildCount() - 1, -1, i);
        if (c == null) {
            return null;
        }
        return m14003b(c, this.f8582i.get(this.f8583j.f19608c[getPosition(c)]));
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    /* renamed from: a */
    public void mo2210a(View view, int i, int i2, FlexLine bVar) {
        calculateItemDecorationsForChild(view, f8573B);
        if (mo2216a()) {
            int leftDecorationWidth = getLeftDecorationWidth(view) + getRightDecorationWidth(view);
            bVar.f19594e += leftDecorationWidth;
            bVar.f19595f += leftDecorationWidth;
            return;
        }
        int topDecorationHeight = getTopDecorationHeight(view) + getBottomDecorationHeight(view);
        bVar.f19594e += topDecorationHeight;
        bVar.f19595f += topDecorationHeight;
    }

    /* renamed from: b */
    public final boolean m14004b(View view, int i) {
        return (mo2216a() || !this.f8580g) ? this.f8588o.getDecoratedEnd(view) <= i : this.f8588o.getEnd() - this.f8588o.getDecoratedStart(view) <= i;
    }

    /* renamed from: d */
    public final int m13990d(View view) {
        return getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    /* renamed from: a */
    public View mo2215a(int i) {
        return mo2208b(i);
    }

    /* renamed from: b */
    public final void m14007b(RecyclerView.Recycler recycler, C2895c cVar) {
        if (cVar.f8624f >= 0) {
            this.f8588o.getEnd();
            int unused = cVar.f8624f;
            int childCount = getChildCount();
            if (childCount != 0) {
                int i = childCount - 1;
                int i2 = this.f8583j.f19608c[getPosition(getChildAt(i))];
                if (i2 != -1) {
                    FlexLine bVar = this.f8582i.get(i2);
                    int i3 = childCount;
                    int i4 = i;
                    while (i4 >= 0) {
                        View childAt = getChildAt(i4);
                        if (!m14014a(childAt, cVar.f8624f)) {
                            break;
                        }
                        if (bVar.f19604o == getPosition(childAt)) {
                            if (i2 <= 0) {
                                break;
                            }
                            i2 += cVar.f8627i;
                            bVar = this.f8582i.get(i2);
                            i3 = i4;
                        }
                        i4--;
                    }
                    i4 = i3;
                    recycleChildren(recycler, i4, i);
                }
            }
        }
    }

    /* renamed from: c */
    public final void m13996c(RecyclerView.Recycler recycler, C2895c cVar) {
        int childCount;
        if (cVar.f8624f >= 0 && (childCount = getChildCount()) != 0) {
            int i = this.f8583j.f19608c[getPosition(getChildAt(0))];
            if (i != -1) {
                FlexLine bVar = this.f8582i.get(i);
                int i2 = i;
                int i3 = 0;
                int i4 = -1;
                while (i3 < childCount) {
                    View childAt = getChildAt(i3);
                    if (!m14004b(childAt, cVar.f8624f)) {
                        break;
                    }
                    if (bVar.f19605p == getPosition(childAt)) {
                        if (i2 >= this.f8582i.size() - 1) {
                            break;
                        }
                        i2 += cVar.f8627i;
                        bVar = this.f8582i.get(i2);
                        i4 = i3;
                    }
                    i3++;
                }
                i3 = i4;
                recycleChildren(recycler, 0, i3);
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    /* renamed from: a */
    public int mo2214a(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), i2, i3, canScrollHorizontally());
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f8579f = -1;
        this.f8582i = new ArrayList();
        this.f8583j = new FlexboxHelper(this);
        this.f8587n = new C2894b();
        this.f8591r = -1;
        this.f8592s = Integer.MIN_VALUE;
        this.f8593t = Integer.MIN_VALUE;
        this.f8594u = Integer.MIN_VALUE;
        this.f8596w = new SparseArray<>();
        this.f8599z = -1;
        this.f8574A = new FlexboxHelper.C5889b();
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i, i2);
        int i3 = properties.orientation;
        if (i3 != 0) {
            if (i3 == 1) {
                if (properties.reverseLayout) {
                    m13979h(3);
                } else {
                    m13979h(2);
                }
            }
        } else if (properties.reverseLayout) {
            m13979h(1);
        } else {
            m13979h(0);
        }
        m13978i(1);
        m13980g(4);
        setAutoMeasureEnabled(true);
        this.f8597x = context;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    /* renamed from: a */
    public void mo2213a(int i, View view) {
        this.f8596w.put(i, view);
    }

    /* renamed from: a */
    public final boolean m14015a(RecyclerView.State state, C2894b bVar, SavedState savedState) {
        int i;
        int i2;
        boolean z = false;
        if (!state.isPreLayout() && (i = this.f8591r) != -1) {
            if (i < 0 || i >= state.getItemCount()) {
                this.f8591r = -1;
                this.f8592s = Integer.MIN_VALUE;
            } else {
                bVar.f8611a = this.f8591r;
                bVar.f8612b = this.f8583j.f19608c[bVar.f8611a];
                SavedState savedState2 = this.f8590q;
                if (savedState2 != null && savedState2.m13961a(state.getItemCount())) {
                    bVar.f8613c = this.f8588o.getStartAfterPadding() + savedState.f8610c;
                    bVar.f8617g = true;
                    bVar.f8612b = -1;
                    return true;
                } else if (this.f8592s == Integer.MIN_VALUE) {
                    View findViewByPosition = findViewByPosition(this.f8591r);
                    if (findViewByPosition == null) {
                        if (getChildCount() > 0) {
                            if (this.f8591r < getPosition(getChildAt(0))) {
                                z = true;
                            }
                            bVar.f8615e = z;
                        }
                        bVar.m13953a();
                    } else if (this.f8588o.getDecoratedMeasurement(findViewByPosition) > this.f8588o.getTotalSpace()) {
                        bVar.m13953a();
                        return true;
                    } else if (this.f8588o.getDecoratedStart(findViewByPosition) - this.f8588o.getStartAfterPadding() < 0) {
                        bVar.f8613c = this.f8588o.getStartAfterPadding();
                        bVar.f8615e = false;
                        return true;
                    } else if (this.f8588o.getEndAfterPadding() - this.f8588o.getDecoratedEnd(findViewByPosition) < 0) {
                        bVar.f8613c = this.f8588o.getEndAfterPadding();
                        bVar.f8615e = true;
                        return true;
                    } else {
                        if (bVar.f8615e) {
                            i2 = this.f8588o.getDecoratedEnd(findViewByPosition) + this.f8588o.getTotalSpaceChange();
                        } else {
                            i2 = this.f8588o.getDecoratedStart(findViewByPosition);
                        }
                        bVar.f8613c = i2;
                    }
                    return true;
                } else {
                    if (mo2216a() || !this.f8580g) {
                        bVar.f8613c = this.f8588o.getStartAfterPadding() + this.f8592s;
                    } else {
                        bVar.f8613c = this.f8592s - this.f8588o.getEndPadding();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d1  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m14000b(FlexLine bVar, C2895c cVar) {
        float f;
        float f2;
        float f3;
        int b;
        int i;
        LayoutParams layoutParams;
        int i2;
        int i3;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int width = getWidth();
        int i4 = cVar.f8623e;
        if (cVar.f8627i == -1) {
            i4 -= bVar.f19596g;
        }
        int i5 = cVar.f8622d;
        int i6 = this.f8577d;
        int i7 = 1;
        if (i6 != 0) {
            if (i6 == 1) {
                int i8 = bVar.f19594e;
                f3 = (width - i8) + paddingRight;
                f2 = i8 - paddingLeft;
                f = 0.0f;
            } else if (i6 == 2) {
                int i9 = bVar.f19594e;
                f3 = paddingLeft + ((width - i9) / 2.0f);
                f2 = (width - paddingRight) - ((width - i9) / 2.0f);
            } else if (i6 == 3) {
                f3 = paddingLeft;
                f = (width - bVar.f19594e) / (bVar.f19597h != 1 ? i2 - 1 : 1.0f);
                f2 = width - paddingRight;
            } else if (i6 == 4) {
                int i10 = bVar.f19597h;
                f = i10 != 0 ? (width - bVar.f19594e) / i10 : 0.0f;
                float f4 = f / 2.0f;
                f3 = paddingLeft + f4;
                f2 = (width - paddingRight) - f4;
            } else if (i6 == 5) {
                f = bVar.f19597h != 0 ? (width - bVar.f19594e) / (i3 + 1) : 0.0f;
                f3 = paddingLeft + f;
                f2 = (width - paddingRight) - f;
            } else {
                throw new IllegalStateException("Invalid justifyContent is set: " + this.f8577d);
            }
            float f5 = f3 - this.f8587n.f8614d;
            float f6 = f2 - this.f8587n.f8614d;
            float max = Math.max(f, 0.0f);
            int i11 = 0;
            b = bVar.m2204b();
            i = i5;
            while (i < i5 + b) {
                View b2 = mo2208b(i);
                if (b2 != null) {
                    if (cVar.f8627i == i7) {
                        calculateItemDecorationsForChild(b2, f8573B);
                        addView(b2);
                    } else {
                        calculateItemDecorationsForChild(b2, f8573B);
                        addView(b2, i11);
                        i11++;
                    }
                    FlexboxHelper cVar2 = this.f8583j;
                    long j = cVar2.f19609d[i];
                    int b3 = cVar2.m2171b(j);
                    int a = this.f8583j.m2193a(j);
                    LayoutParams layoutParams2 = (LayoutParams) b2.getLayoutParams();
                    if (shouldMeasureChild(b2, b3, a, layoutParams2)) {
                        b2.measure(b3, a);
                    }
                    float leftDecorationWidth = f5 + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + getLeftDecorationWidth(b2);
                    float rightDecorationWidth = f6 - (((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + getRightDecorationWidth(b2));
                    int topDecorationHeight = i4 + getTopDecorationHeight(b2);
                    if (this.f8580g) {
                        layoutParams = layoutParams2;
                        this.f8583j.m2187a(b2, bVar, Math.round(rightDecorationWidth) - b2.getMeasuredWidth(), topDecorationHeight, Math.round(rightDecorationWidth), topDecorationHeight + b2.getMeasuredHeight());
                    } else {
                        layoutParams = layoutParams2;
                        this.f8583j.m2187a(b2, bVar, Math.round(leftDecorationWidth), topDecorationHeight, Math.round(leftDecorationWidth) + b2.getMeasuredWidth(), topDecorationHeight + b2.getMeasuredHeight());
                    }
                    f5 = leftDecorationWidth + b2.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + getRightDecorationWidth(b2) + max;
                    f6 = rightDecorationWidth - (((b2.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) + getLeftDecorationWidth(b2)) + max);
                }
                i++;
                i7 = 1;
            }
            cVar.f8621c += this.f8586m.f8627i;
            return bVar.m2206a();
        }
        f3 = paddingLeft;
        f2 = width - paddingRight;
        f = 0.0f;
        float f52 = f3 - this.f8587n.f8614d;
        float f62 = f2 - this.f8587n.f8614d;
        float max2 = Math.max(f, 0.0f);
        int i112 = 0;
        b = bVar.m2204b();
        i = i5;
        while (i < i5 + b) {
        }
        cVar.f8621c += this.f8586m.f8627i;
        return bVar.m2206a();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d7  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m13993c(FlexLine bVar, C2895c cVar) {
        float f;
        float f2;
        float f3;
        int b;
        int i;
        int i2;
        LayoutParams layoutParams;
        View view;
        int i3;
        int i4;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i5 = cVar.f8623e;
        int i6 = cVar.f8623e;
        if (cVar.f8627i == -1) {
            int i7 = bVar.f19596g;
            i5 -= i7;
            i6 += i7;
        }
        int i8 = cVar.f8622d;
        int i9 = this.f8577d;
        if (i9 != 0) {
            if (i9 == 1) {
                int i10 = bVar.f19594e;
                f3 = (height - i10) + paddingBottom;
                f2 = i10 - paddingTop;
                f = 0.0f;
            } else if (i9 == 2) {
                int i11 = bVar.f19594e;
                f3 = paddingTop + ((height - i11) / 2.0f);
                f2 = (height - paddingBottom) - ((height - i11) / 2.0f);
            } else if (i9 == 3) {
                f3 = paddingTop;
                f = (height - bVar.f19594e) / (bVar.f19597h != 1 ? i3 - 1 : 1.0f);
                f2 = height - paddingBottom;
            } else if (i9 == 4) {
                int i12 = bVar.f19597h;
                f = i12 != 0 ? (height - bVar.f19594e) / i12 : 0.0f;
                float f4 = f / 2.0f;
                f3 = paddingTop + f4;
                f2 = (height - paddingBottom) - f4;
            } else if (i9 == 5) {
                f = bVar.f19597h != 0 ? (height - bVar.f19594e) / (i4 + 1) : 0.0f;
                f3 = paddingTop + f;
                f2 = (height - paddingBottom) - f;
            } else {
                throw new IllegalStateException("Invalid justifyContent is set: " + this.f8577d);
            }
            float f5 = f3 - this.f8587n.f8614d;
            float f6 = f2 - this.f8587n.f8614d;
            float max = Math.max(f, 0.0f);
            int i13 = 0;
            b = bVar.m2204b();
            i = i8;
            while (i < i8 + b) {
                View b2 = mo2208b(i);
                if (b2 == null) {
                    i2 = i;
                    max = max;
                } else {
                    FlexboxHelper cVar2 = this.f8583j;
                    max = max;
                    long j = cVar2.f19609d[i];
                    int b3 = cVar2.m2171b(j);
                    int a = this.f8583j.m2193a(j);
                    if (shouldMeasureChild(b2, b3, a, (LayoutParams) b2.getLayoutParams())) {
                        b2.measure(b3, a);
                    }
                    float topDecorationHeight = f5 + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + getTopDecorationHeight(b2);
                    float bottomDecorationHeight = f6 - (((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + getBottomDecorationHeight(b2));
                    if (cVar.f8627i == 1) {
                        calculateItemDecorationsForChild(b2, f8573B);
                        addView(b2);
                    } else {
                        calculateItemDecorationsForChild(b2, f8573B);
                        addView(b2, i13);
                        i13++;
                    }
                    int leftDecorationWidth = i5 + getLeftDecorationWidth(b2);
                    int rightDecorationWidth = i6 - getRightDecorationWidth(b2);
                    boolean z = this.f8580g;
                    if (!z) {
                        view = b2;
                        i2 = i;
                        if (this.f8581h) {
                            this.f8583j.m2186a(view, bVar, z, leftDecorationWidth, Math.round(bottomDecorationHeight) - view.getMeasuredHeight(), leftDecorationWidth + view.getMeasuredWidth(), Math.round(bottomDecorationHeight));
                        } else {
                            this.f8583j.m2186a(view, bVar, z, leftDecorationWidth, Math.round(topDecorationHeight), leftDecorationWidth + view.getMeasuredWidth(), Math.round(topDecorationHeight) + view.getMeasuredHeight());
                        }
                    } else if (this.f8581h) {
                        view = b2;
                        i2 = i;
                        this.f8583j.m2186a(b2, bVar, z, rightDecorationWidth - b2.getMeasuredWidth(), Math.round(bottomDecorationHeight) - b2.getMeasuredHeight(), rightDecorationWidth, Math.round(bottomDecorationHeight));
                    } else {
                        view = b2;
                        i2 = i;
                        this.f8583j.m2186a(view, bVar, z, rightDecorationWidth - view.getMeasuredWidth(), Math.round(topDecorationHeight), rightDecorationWidth, Math.round(topDecorationHeight) + view.getMeasuredHeight());
                    }
                    f5 = topDecorationHeight + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + getBottomDecorationHeight(view) + max;
                    f6 = bottomDecorationHeight - (((view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) + getTopDecorationHeight(view)) + max);
                }
                i = i2 + 1;
            }
            cVar.f8621c += this.f8586m.f8627i;
            return bVar.m2206a();
        }
        f3 = paddingTop;
        f2 = height - paddingBottom;
        f = 0.0f;
        float f52 = f3 - this.f8587n.f8614d;
        float f62 = f2 - this.f8587n.f8614d;
        float max2 = Math.max(f, 0.0f);
        int i132 = 0;
        b = bVar.m2204b();
        i = i8;
        while (i < i8 + b) {
        }
        cVar.f8621c += this.f8586m.f8627i;
        return bVar.m2206a();
    }

    /* renamed from: a */
    public final boolean m14016a(RecyclerView.State state, C2894b bVar) {
        View view;
        int i;
        boolean z = false;
        if (getChildCount() == 0) {
            return false;
        }
        if (bVar.f8615e) {
            view = m13991d(state.getItemCount());
        } else {
            view = m13998c(state.getItemCount());
        }
        if (view == null) {
            return false;
        }
        bVar.m13952a(view);
        if (!state.isPreLayout() && supportsPredictiveItemAnimations()) {
            if (this.f8588o.getDecoratedStart(view) >= this.f8588o.getEndAfterPadding() || this.f8588o.getDecoratedEnd(view) < this.f8588o.getStartAfterPadding()) {
                z = true;
            }
            if (z) {
                if (bVar.f8615e) {
                    i = this.f8588o.getEndAfterPadding();
                } else {
                    i = this.f8588o.getStartAfterPadding();
                }
                bVar.f8613c = i;
            }
        }
        return true;
    }

    /* renamed from: a */
    public final int m14018a(RecyclerView.Recycler recycler, RecyclerView.State state, C2895c cVar) {
        if (cVar.f8624f != Integer.MIN_VALUE) {
            if (cVar.f8619a < 0) {
                cVar.f8624f += cVar.f8619a;
            }
            m14017a(recycler, cVar);
        }
        int i = cVar.f8619a;
        int i2 = cVar.f8619a;
        int i3 = 0;
        boolean a = mo2216a();
        while (true) {
            if ((i2 > 0 || this.f8586m.f8620b) && cVar.m13934a(state, this.f8582i)) {
                FlexLine bVar = this.f8582i.get(cVar.f8621c);
                cVar.f8622d = bVar.f19604o;
                i3 += m14009a(bVar, cVar);
                if (a || !this.f8580g) {
                    cVar.f8623e += bVar.m2206a() * cVar.f8627i;
                } else {
                    cVar.f8623e -= bVar.m2206a() * cVar.f8627i;
                }
                i2 -= bVar.m2206a();
            }
        }
        cVar.f8619a -= i3;
        if (cVar.f8624f != Integer.MIN_VALUE) {
            cVar.f8624f += i3;
            if (cVar.f8619a < 0) {
                cVar.f8624f += cVar.f8619a;
            }
            m14017a(recycler, cVar);
        }
        return i - cVar.f8619a;
    }

    /* renamed from: b */
    public final void m14002b(C2894b bVar, boolean z, boolean z2) {
        if (z2) {
            m13984f();
        } else {
            this.f8586m.f8620b = false;
        }
        if (mo2216a() || !this.f8580g) {
            this.f8586m.f8619a = bVar.f8613c - this.f8588o.getStartAfterPadding();
        } else {
            this.f8586m.f8619a = (this.f8598y.getWidth() - bVar.f8613c) - this.f8588o.getStartAfterPadding();
        }
        this.f8586m.f8622d = bVar.f8611a;
        this.f8586m.f8626h = 1;
        this.f8586m.f8627i = -1;
        this.f8586m.f8623e = bVar.f8613c;
        this.f8586m.f8624f = Integer.MIN_VALUE;
        this.f8586m.f8621c = bVar.f8612b;
        if (z && bVar.f8612b > 0 && this.f8582i.size() > bVar.f8612b) {
            C2895c.m13920f(this.f8586m);
            this.f8586m.f8622d -= this.f8582i.get(bVar.f8612b).m2204b();
        }
    }

    /* renamed from: c */
    public final void m13999c() {
        if (this.f8588o == null) {
            if (mo2216a()) {
                if (this.f8576c == 0) {
                    this.f8588o = OrientationHelper.createHorizontalHelper(this);
                    this.f8589p = OrientationHelper.createVerticalHelper(this);
                    return;
                }
                this.f8588o = OrientationHelper.createVerticalHelper(this);
                this.f8589p = OrientationHelper.createHorizontalHelper(this);
            } else if (this.f8576c == 0) {
                this.f8588o = OrientationHelper.createVerticalHelper(this);
                this.f8589p = OrientationHelper.createHorizontalHelper(this);
            } else {
                this.f8588o = OrientationHelper.createHorizontalHelper(this);
                this.f8589p = OrientationHelper.createVerticalHelper(this);
            }
        }
    }

    /* renamed from: a */
    public final void m14017a(RecyclerView.Recycler recycler, C2895c cVar) {
        if (cVar.f8628j) {
            if (cVar.f8627i == -1) {
                m14007b(recycler, cVar);
            } else {
                m13996c(recycler, cVar);
            }
        }
    }

    /* renamed from: b */
    public final View m14003b(View view, FlexLine bVar) {
        boolean a = mo2216a();
        int childCount = (getChildCount() - bVar.f19597h) - 1;
        for (int childCount2 = getChildCount() - 2; childCount2 > childCount; childCount2--) {
            View childAt = getChildAt(childCount2);
            if (!(childAt == null || childAt.getVisibility() == 8)) {
                if (!this.f8580g || a) {
                    if (this.f8588o.getDecoratedEnd(view) >= this.f8588o.getDecoratedEnd(childAt)) {
                    }
                    view = childAt;
                } else {
                    if (this.f8588o.getDecoratedStart(view) <= this.f8588o.getDecoratedStart(childAt)) {
                    }
                    view = childAt;
                }
            }
        }
        return view;
    }

    /* renamed from: a */
    public final boolean m14014a(View view, int i) {
        return (mo2216a() || !this.f8580g) ? this.f8588o.getDecoratedStart(view) >= this.f8588o.getEnd() - i : this.f8588o.getDecoratedEnd(view) <= i;
    }

    /* renamed from: c */
    public final int m13995c(View view) {
        return getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
    }

    /* renamed from: a */
    public final int m14009a(FlexLine bVar, C2895c cVar) {
        if (mo2216a()) {
            return m14000b(bVar, cVar);
        }
        return m13993c(bVar, cVar);
    }

    /* renamed from: b */
    public final void m14008b() {
        this.f8582i.clear();
        this.f8587n.m13947b();
        this.f8587n.f8614d = 0;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    /* renamed from: a */
    public boolean mo2216a() {
        int i = this.f8575b;
        return i == 0 || i == 1;
    }

    /* renamed from: a */
    public final void m14011a(C2894b bVar, boolean z, boolean z2) {
        if (z2) {
            m13984f();
        } else {
            this.f8586m.f8620b = false;
        }
        if (mo2216a() || !this.f8580g) {
            this.f8586m.f8619a = this.f8588o.getEndAfterPadding() - bVar.f8613c;
        } else {
            this.f8586m.f8619a = bVar.f8613c - getPaddingRight();
        }
        this.f8586m.f8622d = bVar.f8611a;
        this.f8586m.f8626h = 1;
        this.f8586m.f8627i = 1;
        this.f8586m.f8623e = bVar.f8613c;
        this.f8586m.f8624f = Integer.MIN_VALUE;
        this.f8586m.f8621c = bVar.f8612b;
        if (z && this.f8582i.size() > 1 && bVar.f8612b >= 0 && bVar.f8612b < this.f8582i.size() - 1) {
            C2895c.m13922e(this.f8586m);
            this.f8586m.f8622d += this.f8582i.get(bVar.f8612b).m2204b();
        }
    }

    /* renamed from: b */
    public final int m14005b(View view) {
        return getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    /* renamed from: a */
    public final int m14019a(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        m13999c();
        int i2 = 1;
        this.f8586m.f8628j = true;
        boolean z = !mo2216a() && this.f8580g;
        if (!z ? i <= 0 : i >= 0) {
            i2 = -1;
        }
        int abs = Math.abs(i);
        m14021a(i2, abs);
        int a = this.f8586m.f8624f + m14018a(recycler, state, this.f8586m);
        if (a < 0) {
            return 0;
        }
        if (z) {
            if (abs > a) {
                i = (-i2) * a;
            }
        } else if (abs > a) {
            i = i2 * a;
        }
        this.f8588o.offsetChildren(-i);
        this.f8586m.f8625g = i;
        return i;
    }

    /* renamed from: a */
    public final void m14021a(int i, int i2) {
        this.f8586m.f8627i = i;
        boolean a = mo2216a();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int i3 = 0;
        boolean z = !a && this.f8580g;
        if (i == 1) {
            View childAt = getChildAt(getChildCount() - 1);
            this.f8586m.f8623e = this.f8588o.getDecoratedEnd(childAt);
            int position = getPosition(childAt);
            View b = m14003b(childAt, this.f8582i.get(this.f8583j.f19608c[position]));
            this.f8586m.f8626h = 1;
            C2895c cVar = this.f8586m;
            cVar.f8622d = position + cVar.f8626h;
            if (this.f8583j.f19608c.length <= this.f8586m.f8622d) {
                this.f8586m.f8621c = -1;
            } else {
                C2895c cVar2 = this.f8586m;
                cVar2.f8621c = this.f8583j.f19608c[cVar2.f8622d];
            }
            if (z) {
                this.f8586m.f8623e = this.f8588o.getDecoratedStart(b);
                this.f8586m.f8624f = (-this.f8588o.getDecoratedStart(b)) + this.f8588o.getStartAfterPadding();
                C2895c cVar3 = this.f8586m;
                if (cVar3.f8624f >= 0) {
                    i3 = this.f8586m.f8624f;
                }
                cVar3.f8624f = i3;
            } else {
                this.f8586m.f8623e = this.f8588o.getDecoratedEnd(b);
                this.f8586m.f8624f = this.f8588o.getDecoratedEnd(b) - this.f8588o.getEndAfterPadding();
            }
            if ((this.f8586m.f8621c == -1 || this.f8586m.f8621c > this.f8582i.size() - 1) && this.f8586m.f8622d <= getFlexItemCount()) {
                int i4 = i2 - this.f8586m.f8624f;
                this.f8574A.m2151a();
                if (i4 > 0) {
                    if (a) {
                        this.f8583j.m2181a(this.f8574A, makeMeasureSpec, makeMeasureSpec2, i4, this.f8586m.f8622d, this.f8582i);
                    } else {
                        this.f8583j.m2161c(this.f8574A, makeMeasureSpec, makeMeasureSpec2, i4, this.f8586m.f8622d, this.f8582i);
                    }
                    this.f8583j.m2174b(makeMeasureSpec, makeMeasureSpec2, this.f8586m.f8622d);
                    this.f8583j.m2153f(this.f8586m.f8622d);
                }
            }
        } else {
            View childAt2 = getChildAt(0);
            this.f8586m.f8623e = this.f8588o.getDecoratedStart(childAt2);
            int position2 = getPosition(childAt2);
            View a2 = m14013a(childAt2, this.f8582i.get(this.f8583j.f19608c[position2]));
            this.f8586m.f8626h = 1;
            int i5 = this.f8583j.f19608c[position2];
            if (i5 == -1) {
                i5 = 0;
            }
            if (i5 > 0) {
                this.f8586m.f8622d = position2 - this.f8582i.get(i5 - 1).m2204b();
            } else {
                this.f8586m.f8622d = -1;
            }
            this.f8586m.f8621c = i5 > 0 ? i5 - 1 : 0;
            if (z) {
                this.f8586m.f8623e = this.f8588o.getDecoratedEnd(a2);
                this.f8586m.f8624f = this.f8588o.getDecoratedEnd(a2) - this.f8588o.getEndAfterPadding();
                C2895c cVar4 = this.f8586m;
                if (cVar4.f8624f >= 0) {
                    i3 = this.f8586m.f8624f;
                }
                cVar4.f8624f = i3;
            } else {
                this.f8586m.f8623e = this.f8588o.getDecoratedStart(a2);
                this.f8586m.f8624f = (-this.f8588o.getDecoratedStart(a2)) + this.f8588o.getStartAfterPadding();
            }
        }
        C2895c cVar5 = this.f8586m;
        cVar5.f8619a = i2 - cVar5.f8624f;
    }

    /* renamed from: a */
    public final View m14013a(View view, FlexLine bVar) {
        boolean a = mo2216a();
        int i = bVar.f19597h;
        for (int i2 = 1; i2 < i; i2++) {
            View childAt = getChildAt(i2);
            if (!(childAt == null || childAt.getVisibility() == 8)) {
                if (!this.f8580g || a) {
                    if (this.f8588o.getDecoratedStart(view) <= this.f8588o.getDecoratedStart(childAt)) {
                    }
                    view = childAt;
                } else {
                    if (this.f8588o.getDecoratedEnd(view) >= this.f8588o.getDecoratedEnd(childAt)) {
                    }
                    view = childAt;
                }
            }
        }
        return view;
    }

    /* renamed from: a */
    public final boolean m14012a(View view, boolean z) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        int c = m13995c(view);
        int e = m13986e(view);
        int d = m13990d(view);
        int b = m14005b(view);
        return z ? (paddingLeft <= c && width >= d) && (paddingTop <= e && height >= b) : (c >= width || d >= paddingLeft) && (e >= height || b >= paddingTop);
    }

    /* renamed from: a */
    public final View m14020a(int i, int i2, boolean z) {
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View childAt = getChildAt(i);
            if (m14012a(childAt, z)) {
                return childAt;
            }
            i += i3;
        }
        return null;
    }
}
