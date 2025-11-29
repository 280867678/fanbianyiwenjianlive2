package com.google.android.exoplayer2.util;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.sr */
/* loaded from: classes3.dex */
public class C1867sr extends SnapHelper {
    public RecyclerView OooO00o;
    public final List<View> OooO0O0 = new ArrayList(2);

    public final void OooO(PagerGridLayoutManager pagerGridLayoutManager, boolean z) {
        if (!this.OooO0O0.isEmpty()) {
            this.OooO0O0.clear();
        }
        int childCount = pagerGridLayoutManager.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = pagerGridLayoutManager.getChildAt(i);
            if (childAt != null) {
                if (pagerGridLayoutManager.getPosition(childAt) % pagerGridLayoutManager.OooOOO() == (z ? 0 : pagerGridLayoutManager.OooOOO() - 1)) {
                    this.OooO0O0.add(childAt);
                }
            }
        }
    }

    public final int OooO00o(PagerGridLayoutManager pagerGridLayoutManager, Rect rect) {
        if (!pagerGridLayoutManager.canScrollHorizontally()) {
            return 0;
        }
        return OooO0Oo(pagerGridLayoutManager) - rect.left;
    }

    public final int OooO0O0(PagerGridLayoutManager pagerGridLayoutManager, Rect rect) {
        if (!pagerGridLayoutManager.canScrollVertically()) {
            return 0;
        }
        return OooO0Oo(pagerGridLayoutManager) - rect.top;
    }

    public final int OooO0OO(RecyclerView.LayoutManager layoutManager) {
        return OooO0o0(layoutManager) + (OooO0o(layoutManager) / 2);
    }

    public final int OooO0Oo(RecyclerView.LayoutManager layoutManager) {
        int i;
        int i2;
        if (layoutManager.canScrollHorizontally()) {
            i2 = layoutManager.getWidth();
            i = layoutManager.getPaddingRight();
        } else {
            i2 = layoutManager.getHeight();
            i = layoutManager.getPaddingBottom();
        }
        return i2 - i;
    }

    public final int OooO0o(RecyclerView.LayoutManager layoutManager) {
        int i;
        int i2;
        if (layoutManager.canScrollHorizontally()) {
            i2 = layoutManager.getWidth() - layoutManager.getPaddingStart();
            i = layoutManager.getPaddingEnd();
        } else {
            i2 = layoutManager.getHeight() - layoutManager.getPaddingTop();
            i = layoutManager.getPaddingBottom();
        }
        return i2 - i;
    }

    public final int OooO0o0(RecyclerView.LayoutManager layoutManager) {
        return layoutManager.canScrollHorizontally() ? layoutManager.getPaddingStart() : layoutManager.getPaddingTop();
    }

    public final int OooO0oO(RecyclerView.LayoutManager layoutManager, View view) {
        int decoratedBottom;
        int i;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (layoutManager.canScrollHorizontally()) {
            decoratedBottom = layoutManager.getDecoratedRight(view);
            i = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        } else {
            decoratedBottom = layoutManager.getDecoratedBottom(view);
            i = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        return decoratedBottom - i;
    }

    public final int OooO0oo(RecyclerView.LayoutManager layoutManager, View view) {
        int decoratedTop;
        int i;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (layoutManager.canScrollHorizontally()) {
            decoratedTop = layoutManager.getDecoratedLeft(view);
            i = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        } else {
            decoratedTop = layoutManager.getDecoratedTop(view);
            i = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        }
        return decoratedTop - i;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public void attachToRecyclerView(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        super.attachToRecyclerView(recyclerView);
        this.OooO00o = recyclerView;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    @Nullable
    public int[] calculateDistanceToFinalSnap(@NonNull RecyclerView.LayoutManager layoutManager, @NonNull View view) {
        int i;
        int i2;
        int[] iArr = new int[2];
        int position = layoutManager.getPosition(view);
        if (layoutManager instanceof PagerGridLayoutManager) {
            PagerGridLayoutManager pagerGridLayoutManager = (PagerGridLayoutManager) layoutManager;
            int OooO0OO = OooO0OO(pagerGridLayoutManager);
            int OooO0oo = OooO0oo(pagerGridLayoutManager, view);
            Rect rect = new Rect();
            layoutManager.getDecoratedBoundsWithMargins(view, rect);
            if (OooO0oo <= OooO0OO) {
                Rect OooOo00 = pagerGridLayoutManager.OooOo00();
                i = C1830rr.OooO00o(pagerGridLayoutManager, OooOo00, rect);
                i2 = C1830rr.OooO0OO(pagerGridLayoutManager, OooOo00, rect);
            } else {
                i = -OooO00o(pagerGridLayoutManager, rect);
                i2 = -OooO0O0(pagerGridLayoutManager, rect);
            }
            iArr[0] = i;
            iArr[1] = i2;
            if (iArr[0] == 0 && iArr[1] == 0) {
                pagerGridLayoutManager.OooO00o(position);
            }
            if (PagerGridLayoutManager.OooOoo0) {
                String str = "calculateDistanceToFinalSnap-targetView: " + position + ",snapDistance: " + Arrays.toString(iArr);
            }
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    @Nullable
    public RecyclerView.SmoothScroller createScroller(@NonNull RecyclerView.LayoutManager layoutManager) {
        RecyclerView recyclerView;
        if ((layoutManager instanceof PagerGridLayoutManager) && (recyclerView = this.OooO00o) != null) {
            return new C1830rr(recyclerView, (PagerGridLayoutManager) layoutManager);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    @Nullable
    public View findSnapView(RecyclerView.LayoutManager layoutManager) {
        View view;
        View view2 = null;
        if (layoutManager instanceof PagerGridLayoutManager) {
            PagerGridLayoutManager pagerGridLayoutManager = (PagerGridLayoutManager) layoutManager;
            OooO(pagerGridLayoutManager, true);
            int size = this.OooO0O0.size();
            if (size != 1) {
                if (size == 2) {
                    int OooO0OO = OooO0OO(pagerGridLayoutManager);
                    View view3 = this.OooO0O0.get(0);
                    View view4 = this.OooO0O0.get(1);
                    pagerGridLayoutManager.getDecoratedBoundsWithMargins(view4, new Rect());
                    if (OooO0oo(pagerGridLayoutManager, view4) <= OooO0OO) {
                        view3 = view4;
                    }
                    view2 = view3;
                } else if (size == 3) {
                    view = this.OooO0O0.get(1);
                } else if (PagerGridLayoutManager.OooOoo0) {
                    String str = "findSnapView-snapList.size: " + this.OooO0O0.size();
                }
                this.OooO0O0.clear();
            } else {
                view = this.OooO0O0.get(0);
            }
            view2 = view;
            this.OooO0O0.clear();
        }
        if (PagerGridLayoutManager.OooOoo0) {
            StringBuilder sb = new StringBuilder();
            sb.append("findSnapView: position:");
            sb.append(view2 != null ? layoutManager.getPosition(view2) : -1);
            sb.toString();
        }
        return view2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d0, code lost:
        if (r4 >= 0) goto L48;
     */
    @Override // androidx.recyclerview.widget.SnapHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int findTargetSnapPosition(androidx.recyclerview.widget.RecyclerView.LayoutManager r9, int r10, int r11) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.C1867sr.findTargetSnapPosition(androidx.recyclerview.widget.RecyclerView$LayoutManager, int, int):int");
    }

    public final boolean isForwardFling(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        if (layoutManager.canScrollHorizontally()) {
            if (i > 0) {
                return true;
            }
        } else if (i2 > 0) {
            return true;
        }
        return false;
    }
}
