package com.shencoder.pagergridlayoutmanager;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.CallSuper;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.util.C1794qr;
import com.google.android.exoplayer2.util.C1830rr;
import com.google.android.exoplayer2.util.C1867sr;

/* loaded from: classes3.dex */
public class PagerGridLayoutManager extends RecyclerView.LayoutManager implements RecyclerView.SmoothScroller.ScrollVectorProvider {
    public static boolean OooOoo0;
    public C1867sr OooO0Oo;
    @IntRange(from = 1)
    public int OooO0o;
    @IntRange(from = 1)
    public int OooO0oO;
    public int OooO0oo;
    public int OooOO0O;
    public int OooOO0o;
    public int OooOOO;
    public int OooOOO0;
    public RecyclerView OooOOoo;
    @Nullable
    public OooO0o OooOo00;
    public RecyclerView.OnItemTouchListener OooOoOO;
    public int OooO0o0 = 0;
    public int OooO = -1;
    public int OooOO0 = -1;
    public final OooO0OO OooOOOO = new OooO0OO();
    public final OooO0O0 OooOOOo = new OooO0O0();
    public final Rect OooOOo0 = new Rect();
    public final Rect OooOOo = new Rect();
    public int OooOo0 = 0;
    public int OooOo0O = 0;
    public boolean OooOo0o = true;
    public float OooOo = 70.0f;
    public int OooOoO0 = 200;
    public final RecyclerView.OnChildAttachStateChangeListener OooOoO = new OooO00o(this);

    /* loaded from: classes3.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams {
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

        public LayoutParams(RecyclerView.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* loaded from: classes3.dex */
    public static class OooO implements Runnable {
        public final int OooO0Oo;
        @NonNull
        public final RecyclerView OooO0o;
        @NonNull
        public final PagerGridLayoutManager OooO0o0;

        public OooO(int i, @NonNull PagerGridLayoutManager pagerGridLayoutManager, @NonNull RecyclerView recyclerView) {
            this.OooO0Oo = i;
            this.OooO0o0 = pagerGridLayoutManager;
            this.OooO0o = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1830rr rrVar = new C1830rr(this.OooO0o, this.OooO0o0);
            rrVar.setTargetPosition(this.OooO0Oo);
            this.OooO0o0.startSmoothScroll(rrVar);
        }
    }

    /* loaded from: classes3.dex */
    public class OooO00o implements RecyclerView.OnChildAttachStateChangeListener {
        public OooO00o(PagerGridLayoutManager pagerGridLayoutManager) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public void onChildViewAttachedToWindow(@NonNull View view) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) layoutParams).width != -1 || ((ViewGroup.MarginLayoutParams) layoutParams).height != -1) {
                throw new IllegalStateException("Item layout  must fill the whole PagerGridLayoutManager (use match_parent)");
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public void onChildViewDetachedFromWindow(@NonNull View view) {
        }
    }

    /* loaded from: classes3.dex */
    public static class OooO0O0 {
        public int OooO00o;
    }

    /* loaded from: classes3.dex */
    public static class OooO0OO {
        public int OooO;
        public int OooO00o;
        public boolean OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;
        public int OooO0o;
        public int OooO0o0;
        public Rect OooO0oO;
        public int OooO0oo;

        public boolean OooO00o(RecyclerView.State state) {
            int i = this.OooO0OO;
            return i >= 0 && i < state.getItemCount();
        }

        public View OooO0O0(RecyclerView.Recycler recycler) {
            View viewForPosition = recycler.getViewForPosition(this.OooO0OO);
            this.OooO0OO += this.OooO0Oo;
            return viewForPosition;
        }

        public void OooO0OO(int i, int i2, int i3, int i4) {
            if (this.OooO0oO == null) {
                this.OooO0oO = new Rect();
            }
            this.OooO0oO.set(i, i2, i3, i4);
        }
    }

    /* loaded from: classes3.dex */
    public interface OooO0o {
        void OooO00o(@IntRange(from = 0) int i);

        void OooO0O0(@IntRange(from = -1) int i, @IntRange(from = -1) int i2);
    }

    public PagerGridLayoutManager(@IntRange(from = 1) int i, @IntRange(from = 1) int i2, int i3) {
        this.OooO0o = Math.max(i, 1);
        this.OooO0oO = Math.max(i2, 1);
        setOrientation(i3);
    }

    public final Rect OooO() {
        return this.OooOOo;
    }

    public final void OooO00o(int i) {
        OooOooo(OooOOOO(i));
    }

    public final int OooO0O0(RecyclerView.Recycler recycler, RecyclerView.State state) {
        OooO0OO oooO0OO = this.OooOOOO;
        int i = oooO0OO.OooO00o;
        OooO0O0 oooO0O0 = this.OooOOOo;
        int i2 = i;
        while (i2 > 0 && oooO0OO.OooO00o(state)) {
            OooOoO0(recycler, state, oooO0OO, oooO0O0);
            int i3 = oooO0OO.OooO00o;
            int i4 = oooO0O0.OooO00o;
            oooO0OO.OooO00o = i3 - i4;
            i2 -= i4;
        }
        boolean z = true;
        if (oooO0OO.OooO0o0 != 1) {
            z = false;
        }
        while (oooO0OO.OooO00o(state)) {
            int i5 = oooO0OO.OooO0OO;
            if (z ? OooOo0o(i5) : OooOo(i5)) {
                break;
            }
            OooOoO0(recycler, state, oooO0OO, oooO0O0);
        }
        OooOoOO(recycler);
        return i - oooO0OO.OooO00o;
    }

    public final int OooO0OO(View view) {
        int i;
        int i2;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.OooO0o0 == 0) {
            i = getDecoratedRight(view);
            i2 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        } else {
            i = getDecoratedBottom(view);
            i2 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        return i + i2;
    }

    public final int OooO0Oo(View view) {
        int i;
        int i2;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.OooO0o0 == 0) {
            i = getDecoratedLeft(view);
            i2 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        } else {
            i = getDecoratedTop(view);
            i2 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        }
        return i - i2;
    }

    public final int OooO0o() {
        return Math.max(this.OooOo0, 0);
    }

    public final int OooO0o0() {
        return Math.max(this.OooOo0O, 0);
    }

    public final int OooO0oO() {
        return this.OooO0o0 == 0 ? OooOOo() : OooOOo0();
    }

    public final int OooO0oo() {
        int i;
        int i2;
        if (this.OooO0o0 == 0) {
            i2 = getWidth();
            i = getPaddingEnd();
        } else {
            i2 = getHeight();
            i = getPaddingBottom();
        }
        return i2 - i;
    }

    public final OooO0OO OooOO0() {
        return this.OooOOOO;
    }

    public final int OooOO0O() {
        return OooOOOO(getItemCount() - 1);
    }

    public final int OooOO0o() {
        return this.OooOoO0;
    }

    public final int OooOOO() {
        return this.OooO0oo;
    }

    public final float OooOOO0() {
        return this.OooOo;
    }

    public final int OooOOOO(int i) {
        return i / this.OooO0oo;
    }

    public final int OooOOOo(int i, boolean z) {
        if (z) {
            return i * this.OooO0oo;
        }
        int i2 = this.OooO0oo;
        return ((i * i2) + i2) - 1;
    }

    public final int OooOOo() {
        return (getWidth() - getPaddingStart()) - getPaddingEnd();
    }

    public final int OooOOo0() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    public final int OooOOoo() {
        return this.OooO0o0 == 0 ? getPaddingStart() : getPaddingTop();
    }

    public final boolean OooOo(int i) {
        if (this.OooO0o0 == 0) {
            int i2 = this.OooO0o;
            if (i % i2 != i2 - 1) {
                return false;
            }
        } else {
            int i3 = this.OooO0oO;
            if (i % i3 != i3 - 1) {
                return false;
            }
        }
        return true;
    }

    public final boolean OooOo0() {
        RecyclerView recyclerView = this.OooOOoo;
        return recyclerView == null || recyclerView.getScrollState() == 0;
    }

    public final Rect OooOo00() {
        return this.OooOOo0;
    }

    public final boolean OooOo0O(View view) {
        for (ViewParent parent = view.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            if (((ViewGroup) parent).shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    public final boolean OooOo0o(int i) {
        if (this.OooO0o0 == 0) {
            if (i % this.OooO0o == 0) {
                return true;
            }
        } else if (i % this.OooO0oO == 0) {
            return true;
        }
        return false;
    }

    public final void OooOoO(int i) {
        if (this.OooO0o0 == 0) {
            offsetChildrenHorizontal(i);
        } else {
            offsetChildrenVertical(i);
        }
    }

    public final void OooOoO0(RecyclerView.Recycler recycler, RecyclerView.State state, OooO0OO oooO0OO, OooO0O0 oooO0O0) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z = true;
        int i11 = 0;
        if (oooO0OO.OooO0o0 != 1) {
            z = false;
        }
        int i12 = oooO0OO.OooO0OO;
        View OooO0O02 = oooO0OO.OooO0O0(recycler);
        if (z) {
            addView(OooO0O02);
        } else {
            addView(OooO0O02, 0);
        }
        measureChildWithMargins(OooO0O02, this.OooOOO0, this.OooOOO);
        boolean OooOo0o = z ? OooOo0o(i12) : OooOo(i12);
        if (OooOo0o) {
            i11 = this.OooO0o0 == 0 ? this.OooOO0O : this.OooOO0o;
        }
        oooO0O0.OooO00o = i11;
        Rect rect = oooO0OO.OooO0oO;
        if (this.OooO0o0 != 0) {
            if (z) {
                if (OooOo0o) {
                    i7 = getPaddingLeft();
                    i6 = rect.bottom;
                } else {
                    i7 = rect.left + this.OooOO0O;
                    i6 = rect.top;
                }
                i5 = this.OooOO0O + i7;
                i8 = this.OooOO0o;
            } else if (OooOo0o) {
                int width = getWidth() - getPaddingRight();
                i4 = width - this.OooOO0O;
                int i13 = rect.top;
                i3 = i13 - this.OooOO0o;
                i2 = width;
                i = i13;
            } else {
                int i14 = rect.left;
                int i15 = this.OooOO0O;
                i7 = i14 - i15;
                i6 = rect.top;
                i5 = i15 + i7;
                i8 = this.OooOO0o;
            }
            i = i8 + i6;
            i4 = i7;
            i3 = i6;
            i2 = i5;
        } else if (z) {
            if (OooOo0o) {
                i7 = rect.left + this.OooOO0O;
                i6 = getPaddingTop();
            } else {
                i7 = rect.left;
                i6 = rect.bottom;
            }
            i5 = this.OooOO0O + i7;
            i8 = this.OooOO0o;
            i = i8 + i6;
            i4 = i7;
            i3 = i6;
            i2 = i5;
        } else {
            if (OooOo0o) {
                i10 = rect.left - this.OooOO0O;
                i9 = getHeight() - getPaddingBottom();
            } else {
                i10 = rect.left;
                i9 = rect.top;
            }
            i3 = i9 - this.OooOO0o;
            i2 = this.OooOO0O + i10;
            i4 = i10;
            i = i9;
        }
        oooO0OO.OooO0OO(i4, i3, i2, i);
        layoutDecoratedWithMargins(OooO0O02, i4, i3, i2, i);
    }

    public final void OooOoOO(RecyclerView.Recycler recycler) {
        OooO0OO oooO0OO = this.OooOOOO;
        if (oooO0OO.OooO0O0) {
            if (oooO0OO.OooO0o0 == -1) {
                OooOoo0(recycler);
            } else {
                OooOoo(recycler);
            }
        }
    }

    public final void OooOoo(RecyclerView.Recycler recycler) {
        int paddingStart = getPaddingStart();
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt != null && OooO0OO(childAt) <= paddingStart) {
                removeAndRecycleView(childAt, recycler);
            }
        }
    }

    public final void OooOoo0(RecyclerView.Recycler recycler) {
        int OooO0oo = OooO0oo();
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt != null && OooO0Oo(childAt) >= OooO0oo) {
                removeAndRecycleView(childAt, recycler);
            }
        }
    }

    public void OooOooO(@IntRange(from = 0) int i) {
        int min;
        if (OooOo0() && (min = Math.min(Math.max(i, 0), OooOO0O())) != this.OooOO0) {
            OooOooo(min);
            requestLayout();
        }
    }

    public final void OooOooo(int i) {
        int i2 = this.OooOO0;
        if (i2 != i) {
            this.OooOO0 = i;
            OooO0o oooO0o = this.OooOo00;
            if (oooO0o != null) {
                oooO0o.OooO0O0(i2, i);
            }
        }
    }

    public final void Oooo000(int i) {
        if (this.OooO != i) {
            this.OooO = i;
            OooO0o oooO0o = this.OooOo00;
            if (oooO0o != null) {
                oooO0o.OooO00o(i);
            }
        }
    }

    public void Oooo00O(@IntRange(from = 0) int i) {
        if (OooOo0()) {
            boolean z = false;
            int min = Math.min(Math.max(i, 0), OooOO0O());
            int i2 = this.OooOO0;
            if (min != i2) {
                if (min > i2) {
                    z = true;
                }
                if (Math.abs(min - i2) > 3) {
                    OooOooO(min > i2 ? min - 3 : min + 3);
                    RecyclerView recyclerView = this.OooOOoo;
                    if (recyclerView != null) {
                        recyclerView.post(new OooO(OooOOOo(min, z), this, this.OooOOoo));
                        return;
                    }
                    return;
                }
                C1830rr rrVar = new C1830rr(this.OooOOoo, this);
                rrVar.setTargetPosition(OooOOOo(min, z));
                startSmoothScroll(rrVar);
            }
        }
    }

    public final void Oooo00o(boolean z, int i, boolean z2, RecyclerView.State state) {
        int i2;
        View view;
        this.OooOOOO.OooO0Oo = z ? 1 : -1;
        if (z) {
            view = getChildClosestToEnd();
            i2 = OooO0OO(view) - OooO0oo();
        } else {
            view = getChildClosestToStart();
            i2 = (-OooO0Oo(view)) + OooOOoo();
        }
        getDecoratedBoundsWithMargins(view, this.OooOOOO.OooO0oO);
        OooO0OO oooO0OO = this.OooOOOO;
        int position = getPosition(view);
        OooO0OO oooO0OO2 = this.OooOOOO;
        oooO0OO.OooO0OO = position + oooO0OO2.OooO0Oo;
        oooO0OO2.OooO00o = i;
        if (z2) {
            oooO0OO2.OooO00o = i - i2;
        }
        this.OooOOOO.OooO0o = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return this.OooO0o0 == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return this.OooO0o0 == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(@NonNull RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(@NonNull RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(@NonNull RecyclerView.State state) {
        return computeScrollRange(state);
    }

    public final int computeScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0 || state.getItemCount() == 0) {
            return 0;
        }
        int OooO0oO = OooO0oO();
        if (OooOoo0) {
            String str = "computeScrollExtent: " + OooO0oO;
        }
        return OooO0oO;
    }

    public final int computeScrollOffset(RecyclerView.State state) {
        View childAt;
        if (getChildCount() == 0 || state.getItemCount() == 0 || (childAt = getChildAt(0)) == null) {
            return 0;
        }
        int round = Math.round(((getPosition(childAt) / (this.OooO0o0 == 0 ? this.OooO0oO : this.OooO0o)) * (OooO0oO() / (this.OooO0o0 == 0 ? this.OooO0oO : this.OooO0o))) + (OooOOoo() - OooO0Oo(childAt)));
        if (OooOoo0) {
            String str = "computeScrollOffset: " + round;
        }
        return round;
    }

    public final int computeScrollRange(RecyclerView.State state) {
        if (getChildCount() == 0 || state.getItemCount() == 0) {
            return 0;
        }
        int max = Math.max(this.OooO, 0) * OooO0oO();
        if (OooOoo0) {
            String str = "computeScrollRange: " + max;
        }
        return max;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    @Nullable
    public PointF computeScrollVectorForPosition(int i) {
        int i2;
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        while (true) {
            childCount--;
            if (childCount < 0) {
                i2 = -1;
                break;
            }
            View childAt = getChildAt(childCount);
            if (childAt != null) {
                i2 = getPosition(childAt);
                if (i2 % this.OooO0oo == 0) {
                    break;
                }
            }
        }
        if (i2 == -1) {
            return null;
        }
        if (OooOoo0) {
            String str = "computeScrollVectorForPosition-firstSnapPosition: " + i2 + ", targetPosition:" + i;
        }
        float f = i < i2 ? -1.0f : 1.0f;
        if (this.OooO0o0 == 0) {
            return new PointF(f, 0.0f);
        }
        return new PointF(0.0f, f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(@NonNull RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(@NonNull RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(@NonNull RecyclerView.State state) {
        return computeScrollRange(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @Nullable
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

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    public final View getChildClosestToEnd() {
        return getChildAt(getChildCount() - 1);
    }

    public final View getChildClosestToStart() {
        return getChildAt(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int getHeight() {
        return super.getHeight() - OooO0o0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int getWidth() {
        return super.getWidth() - OooO0o();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        boolean z = OooOoo0;
        if (OooOo0O(recyclerView) && this.OooOo0o) {
            C1794qr qrVar = new C1794qr(this, recyclerView);
            this.OooOoOO = qrVar;
            recyclerView.addOnItemTouchListener(qrVar);
        }
        recyclerView.addOnChildAttachStateChangeListener(this.OooOoO);
        C1867sr srVar = new C1867sr();
        this.OooO0Oo = srVar;
        srVar.attachToRecyclerView(recyclerView);
        this.OooOOoo = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @CallSuper
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        boolean z = OooOoo0;
        RecyclerView recyclerView2 = this.OooOOoo;
        if (recyclerView2 != null) {
            RecyclerView.OnItemTouchListener onItemTouchListener = this.OooOoOO;
            if (onItemTouchListener != null) {
                recyclerView2.removeOnItemTouchListener(onItemTouchListener);
            }
            this.OooOOoo.removeOnChildAttachStateChangeListener(this.OooOoO);
            this.OooOOoo = null;
        }
        this.OooO0Oo.attachToRecyclerView(null);
        this.OooO0Oo = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        if (OooOoo0) {
            String str = "onLayoutChildren: " + state.toString();
        }
        int itemCount = getItemCount();
        if (itemCount == 0) {
            removeAndRecycleAllViews(recycler);
            Oooo000(0);
            OooOooo(-1);
        } else if (!state.isPreLayout()) {
            int i6 = this.OooO0o * this.OooO0oO;
            this.OooO0oo = i6;
            int i7 = itemCount / i6;
            if (itemCount % i6 != 0) {
                i7++;
            }
            this.OooOOOO.OooO = 0;
            if (i7 > 1) {
                int i8 = itemCount % this.OooO0oo;
                if (i8 != 0) {
                    if (this.OooO0o0 == 0) {
                        int i9 = this.OooO0o;
                        int i10 = i8 / i9;
                        if (i8 % i9 != 0) {
                            i10++;
                        }
                        i5 = this.OooO0oO - i10;
                        i4 = this.OooOO0O;
                    } else {
                        int i11 = this.OooO0oO;
                        int i12 = i8 / i11;
                        if (i8 % i11 != 0) {
                            i12++;
                        }
                        i5 = this.OooO0o - i12;
                        i4 = this.OooOO0o;
                    }
                    i3 = i5 * i4;
                } else {
                    i3 = 0;
                }
                this.OooOOOO.OooO = i3;
            }
            int i13 = this.OooOO0;
            if (i13 == -1) {
                i13 = 0;
            } else {
                int OooOO0O = OooOO0O();
                if (i13 > OooOO0O) {
                    i13 = OooOO0O;
                }
            }
            OooO0OO oooO0OO = this.OooOOOO;
            oooO0OO.OooO0OO = this.OooO0oo * i13;
            oooO0OO.OooO0O0 = false;
            oooO0OO.OooO0Oo = 1;
            oooO0OO.OooO0o0 = 1;
            oooO0OO.OooO00o = OooO0oO();
            this.OooOOOO.OooO0o = Integer.MIN_VALUE;
            if (OooOoo0) {
                String str2 = "onLayoutChildren-pagerCount:" + i7 + ",mLayoutState.mAvailable: " + this.OooOOOO.OooO00o;
            }
            if (this.OooO0o0 == 0) {
                i2 = getHeight() - getPaddingBottom();
                i = getPaddingLeft();
            } else {
                i2 = getPaddingTop();
                i = getWidth() - getPaddingRight();
            }
            this.OooOOOO.OooO0OO(i - this.OooOO0O, i2 - this.OooOO0o, i, i2);
            this.OooOOo0.set(getPaddingStart(), getPaddingTop(), getPaddingStart() + this.OooOO0O, getPaddingTop() + this.OooOO0o);
            this.OooOOo.set((getWidth() - getPaddingEnd()) - this.OooOO0O, (getHeight() - getPaddingBottom()) - this.OooOO0o, getWidth() - getPaddingEnd(), getHeight() - getPaddingBottom());
            detachAndScrapAttachedViews(recycler);
            OooO0O0(recycler, state);
            if (OooOoo0) {
                String str3 = "onLayoutChildren: childCount:" + getChildCount() + ",recycler.scrapList.size:" + recycler.getScrapList().size() + ",mLayoutState.replenishDelta:" + this.OooOOOO.OooO;
            }
            Oooo000(i7);
            OooOooo(i13);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onMeasure(@NonNull RecyclerView.Recycler recycler, @NonNull RecyclerView.State state, int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode == 1073741824 && mode2 == 1073741824) {
            int size = View.MeasureSpec.getSize(i);
            int size2 = View.MeasureSpec.getSize(i2);
            int paddingStart = (size - getPaddingStart()) - getPaddingEnd();
            int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
            int i3 = this.OooO0oO;
            int i4 = 0;
            this.OooOO0O = i3 > 0 ? paddingStart / i3 : 0;
            int i5 = this.OooO0o;
            if (i5 > 0) {
                i4 = paddingTop / i5;
            }
            this.OooOO0o = i4;
            int i6 = this.OooOO0O;
            int i7 = paddingStart - (this.OooO0oO * i6);
            this.OooOo0 = i7;
            int i8 = paddingTop - (this.OooO0o * i4);
            this.OooOo0O = i8;
            this.OooOOO0 = (paddingStart - i7) - i6;
            this.OooOOO = (paddingTop - i8) - i4;
            if (OooOoo0) {
                String str = "onMeasure-originalWidthSize: " + size + ",originalHeightSize: " + size2 + ",diffWidth: " + this.OooOo0 + ",diffHeight: " + this.OooOo0O + ",mItemWidth: " + this.OooOO0O + ",mItemHeight: " + this.OooOO0o;
            }
            super.onMeasure(recycler, state, i, i2);
            return;
        }
        throw new IllegalStateException("RecyclerView's width and height must be exactly");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.OooO0o0 = savedState.OooO0Oo;
            this.OooO0o = savedState.OooO0o0;
            this.OooO0oO = savedState.OooO0o;
            OooOooo(savedState.OooO0oO);
            requestLayout();
            boolean z = OooOoo0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @Nullable
    public Parcelable onSaveInstanceState() {
        boolean z = OooOoo0;
        SavedState savedState = new SavedState();
        savedState.OooO0Oo = this.OooO0o0;
        savedState.OooO0o0 = this.OooO0o;
        savedState.OooO0o = this.OooO0oO;
        savedState.OooO0oO = this.OooOO0;
        return savedState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i) {
    }

    public final int scrollBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        boolean z = false;
        if (getChildCount() == 0 || i == 0 || this.OooO == 1) {
            return 0;
        }
        this.OooOOOO.OooO0O0 = true;
        int i2 = i > 0 ? 1 : -1;
        this.OooOOOO.OooO0o0 = i2;
        boolean z2 = i2 == 1;
        int abs = Math.abs(i);
        Oooo00o(z2, abs, true, state);
        int OooO0O02 = this.OooOOOO.OooO0o + OooO0O0(recycler, state);
        if (z2) {
            OooO0O02 += this.OooOOOO.OooO;
        }
        if (OooO0O02 < 0) {
            return 0;
        }
        if (abs > OooO0O02) {
            z = true;
        }
        int i3 = z ? i2 * OooO0O02 : i;
        OooOoO(-i3);
        this.OooOOOO.OooO0oo = i3;
        if (OooOoo0) {
            String str = "scrollBy: childCount:" + getChildCount() + ",recycler.scrapList.size:" + recycler.getScrapList().size() + ",delta:" + i + ",scrolled:" + i3;
        }
        return i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.OooO0o0 == 1) {
            return 0;
        }
        return scrollBy(i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        if (OooOo0()) {
            OooOooO(OooOOOO(i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.OooO0o0 == 0) {
            return 0;
        }
        return scrollBy(i, recycler, state);
    }

    public void setOrientation(int i) {
        if (OooOo0()) {
            if (i != 0 && i != 1) {
                throw new IllegalArgumentException("invalid orientation:" + i);
            } else if (i != this.OooO0o0) {
                this.OooO0o0 = i;
                requestLayout();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        if (OooOo0()) {
            Oooo00O(OooOOOO(i));
        }
    }

    /* loaded from: classes3.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new OooO00o();
        public int OooO0Oo;
        public int OooO0o;
        public int OooO0o0;
        public int OooO0oO;

        /* loaded from: classes3.dex */
        public class OooO00o implements Parcelable.Creator<SavedState> {
            /* renamed from: OooO00o */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* renamed from: OooO0O0 */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState() {
            this.OooO0oO = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "SavedState{mOrientation=" + this.OooO0Oo + ", mRows=" + this.OooO0o0 + ", mColumns=" + this.OooO0o + ", mCurrentPagerIndex=" + this.OooO0oO + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.OooO0Oo);
            parcel.writeInt(this.OooO0o0);
            parcel.writeInt(this.OooO0o);
            parcel.writeInt(this.OooO0oO);
        }

        public SavedState(Parcel parcel) {
            this.OooO0oO = -1;
            this.OooO0Oo = parcel.readInt();
            this.OooO0o0 = parcel.readInt();
            this.OooO0o = parcel.readInt();
            this.OooO0oO = parcel.readInt();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof RecyclerView.LayoutParams) {
            return new LayoutParams((RecyclerView.LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }
}
