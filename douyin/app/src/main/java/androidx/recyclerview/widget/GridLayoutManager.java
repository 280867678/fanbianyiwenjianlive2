package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.o0.d;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    private static final boolean j = false;
    private static final String k = "GridLayoutManager";
    public static final int l = -1;

    /* renamed from: c  reason: collision with root package name */
    int[] f1516c;

    /* renamed from: d  reason: collision with root package name */
    View[] f1517d;
    private boolean i;

    /* renamed from: a  reason: collision with root package name */
    boolean f1514a = false;

    /* renamed from: b  reason: collision with root package name */
    int f1515b = -1;
    final SparseIntArray e = new SparseIntArray();
    final SparseIntArray f = new SparseIntArray();
    b g = new a();
    final Rect h = new Rect();

    /* loaded from: classes.dex */
    public static final class a extends b {
        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int a(int i) {
            return 1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int d(int i, int i2) {
            return i % i2;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class b {

        /* renamed from: a  reason: collision with root package name */
        final SparseIntArray f1518a = new SparseIntArray();

        /* renamed from: b  reason: collision with root package name */
        final SparseIntArray f1519b = new SparseIntArray();

        /* renamed from: c  reason: collision with root package name */
        private boolean f1520c = false;

        /* renamed from: d  reason: collision with root package name */
        private boolean f1521d = false;

        public abstract int a(int i);

        public void a(boolean z) {
            if (!z) {
                this.f1519b.clear();
            }
            this.f1521d = z;
        }

        public void b(boolean z) {
            if (!z) {
                this.f1519b.clear();
            }
            this.f1520c = z;
        }

        public boolean c() {
            return this.f1521d;
        }

        public boolean d() {
            return this.f1520c;
        }

        public int c(int i, int i2) {
            int i3;
            int i4;
            int i5;
            int a2;
            if (!this.f1521d || (a2 = a(this.f1519b, i)) == -1) {
                i5 = 0;
                i4 = 0;
                i3 = 0;
            } else {
                i4 = this.f1519b.get(a2);
                i3 = a2 + 1;
                i5 = a(a2) + b(a2, i2);
                if (i5 == i2) {
                    i4++;
                    i5 = 0;
                }
            }
            int a3 = a(i);
            while (i3 < i) {
                int a4 = a(i3);
                i5 += a4;
                if (i5 == i2) {
                    i4++;
                    i5 = 0;
                } else if (i5 > i2) {
                    i4++;
                    i5 = a4;
                }
                i3++;
            }
            return i5 + a3 > i2 ? i4 + 1 : i4;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x002b -> B:17:0x0030). Please submit an issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002d -> B:17:0x0030). Please submit an issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x002f -> B:17:0x0030). Please submit an issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int d(int r6, int r7) {
            /*
                r5 = this;
                int r0 = r5.a(r6)
                r1 = 0
                if (r0 != r7) goto L_0x0008
                return r1
            L_0x0008:
                boolean r2 = r5.f1520c
                if (r2 == 0) goto L_0x0020
                android.util.SparseIntArray r2 = r5.f1518a
                int r2 = a(r2, r6)
                if (r2 < 0) goto L_0x0020
                android.util.SparseIntArray r3 = r5.f1518a
                int r3 = r3.get(r2)
                int r4 = r5.a(r2)
                int r3 = r3 + r4
                goto L_0x0030
            L_0x0020:
                r2 = 0
                r3 = 0
            L_0x0022:
                if (r2 >= r6) goto L_0x0033
                int r4 = r5.a(r2)
                int r3 = r3 + r4
                if (r3 != r7) goto L_0x002d
                r3 = 0
                goto L_0x0030
            L_0x002d:
                if (r3 <= r7) goto L_0x0030
                r3 = r4
            L_0x0030:
                int r2 = r2 + 1
                goto L_0x0022
            L_0x0033:
                int r0 = r0 + r3
                if (r0 > r7) goto L_0x0037
                return r3
            L_0x0037:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.b.d(int, int):int");
        }

        public void a() {
            this.f1519b.clear();
        }

        public void b() {
            this.f1518a.clear();
        }

        int a(int i, int i2) {
            if (!this.f1521d) {
                return c(i, i2);
            }
            int i3 = this.f1519b.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int c2 = c(i, i2);
            this.f1519b.put(i, c2);
            return c2;
        }

        int b(int i, int i2) {
            if (!this.f1520c) {
                return d(i, i2);
            }
            int i3 = this.f1518a.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int d2 = d(i, i2);
            this.f1518a.put(i, d2);
            return d2;
        }

        static int a(SparseIntArray sparseIntArray, int i) {
            int size = sparseIntArray.size() - 1;
            int i2 = 0;
            while (i2 <= size) {
                int i3 = (i2 + size) >>> 1;
                if (sparseIntArray.keyAt(i3) < i) {
                    i2 = i3 + 1;
                } else {
                    size = i3 - 1;
                }
            }
            int i4 = i2 - 1;
            if (i4 < 0 || i4 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i4);
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        a(RecyclerView.m.getProperties(context, attributeSet, i, i2).f1565b);
    }

    private void b(int i) {
        this.f1516c = a(this.f1516c, this.f1515b, i);
    }

    private int c(RecyclerView.s sVar, RecyclerView.x xVar, int i) {
        if (!xVar.h()) {
            return this.g.a(i);
        }
        int i2 = this.e.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int a2 = sVar.a(i);
        if (a2 != -1) {
            return this.g.a(a2);
        }
        Log.w(k, "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    private void i() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i).getLayoutParams();
            int d2 = layoutParams.d();
            this.e.put(d2, layoutParams.k());
            this.f.put(d2, layoutParams.j());
        }
    }

    private void j() {
        this.e.clear();
        this.f.clear();
    }

    private void k() {
        View[] viewArr = this.f1517d;
        if (viewArr == null || viewArr.length != this.f1515b) {
            this.f1517d = new View[this.f1515b];
        }
    }

    private void l() {
        int i;
        int i2;
        if (getOrientation() == 1) {
            i2 = getWidth() - getPaddingRight();
            i = getPaddingLeft();
        } else {
            i2 = getHeight() - getPaddingBottom();
            i = getPaddingTop();
        }
        b(i2 - i);
    }

    public void a(b bVar) {
        this.g = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void collectPrefetchPositionsForLayoutState(RecyclerView.x xVar, LinearLayoutManager.c cVar, RecyclerView.m.c cVar2) {
        int i = this.f1515b;
        for (int i2 = 0; i2 < this.f1515b && cVar.a(xVar) && i > 0; i2++) {
            int i3 = cVar.f1533d;
            cVar2.a(i3, Math.max(0, cVar.g));
            i -= this.g.a(i3);
            cVar.f1533d += cVar.e;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int computeHorizontalScrollOffset(RecyclerView.x xVar) {
        if (this.i) {
            return a(xVar);
        }
        return super.computeHorizontalScrollOffset(xVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int computeHorizontalScrollRange(RecyclerView.x xVar) {
        if (this.i) {
            return b(xVar);
        }
        return super.computeHorizontalScrollRange(xVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int computeVerticalScrollOffset(RecyclerView.x xVar) {
        if (this.i) {
            return a(xVar);
        }
        return super.computeVerticalScrollOffset(xVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int computeVerticalScrollRange(RecyclerView.x xVar) {
        if (this.i) {
            return b(xVar);
        }
        return super.computeVerticalScrollRange(xVar);
    }

    public int f() {
        return this.f1515b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    View findReferenceChild(RecyclerView.s sVar, RecyclerView.x xVar, int i, int i2, int i3) {
        ensureLayoutState();
        int g = this.mOrientationHelper.g();
        int b2 = this.mOrientationHelper.b();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View childAt = getChildAt(i);
            int position = getPosition(childAt);
            if (position >= 0 && position < i3 && b(sVar, xVar, position) == 0) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).g()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else if (this.mOrientationHelper.d(childAt) < b2 && this.mOrientationHelper.a(childAt) >= g) {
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

    public b g() {
        return this.g;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        if (this.mOrientation == 0) {
            return new LayoutParams(-2, -1);
        }
        return new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int getColumnCountForAccessibility(RecyclerView.s sVar, RecyclerView.x xVar) {
        if (this.mOrientation == 1) {
            return this.f1515b;
        }
        if (xVar.b() < 1) {
            return 0;
        }
        return a(sVar, xVar, xVar.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int getRowCountForAccessibility(RecyclerView.s sVar, RecyclerView.x xVar) {
        if (this.mOrientation == 0) {
            return this.f1515b;
        }
        if (xVar.b() < 1) {
            return 0;
        }
        return a(sVar, xVar, xVar.b() - 1) + 1;
    }

    public boolean h() {
        return this.i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a0, code lost:
        r22.f1527b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a2, code lost:
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void layoutChunk(androidx.recyclerview.widget.RecyclerView.s r19, androidx.recyclerview.widget.RecyclerView.x r20, androidx.recyclerview.widget.LinearLayoutManager.c r21, androidx.recyclerview.widget.LinearLayoutManager.b r22) {
        /*
            Method dump skipped, instructions count: 572
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.layoutChunk(androidx.recyclerview.widget.RecyclerView$s, androidx.recyclerview.widget.RecyclerView$x, androidx.recyclerview.widget.LinearLayoutManager$c, androidx.recyclerview.widget.LinearLayoutManager$b):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void onAnchorReady(RecyclerView.s sVar, RecyclerView.x xVar, LinearLayoutManager.a aVar, int i) {
        super.onAnchorReady(sVar, xVar, aVar, i);
        l();
        if (xVar.b() > 0 && !xVar.h()) {
            a(sVar, xVar, aVar, i);
        }
        k();
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d7, code lost:
        if (r13 == (r2 > r8)) goto L_0x00cd;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f7, code lost:
        if (r13 == r11) goto L_0x00b7;
     */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0105  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View onFocusSearchFailed(android.view.View r24, int r25, androidx.recyclerview.widget.RecyclerView.s r26, androidx.recyclerview.widget.RecyclerView.x r27) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.RecyclerView$s, androidx.recyclerview.widget.RecyclerView$x):android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.s sVar, RecyclerView.x xVar, View view, d dVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, dVar);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        int a2 = a(sVar, xVar, layoutParams2.d());
        if (this.mOrientation == 0) {
            dVar.b(d.c.a(layoutParams2.j(), layoutParams2.k(), a2, 1, false, false));
        } else {
            dVar.b(d.c.a(a2, 1, layoutParams2.j(), layoutParams2.k(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        this.g.b();
        this.g.a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsChanged(RecyclerView recyclerView) {
        this.g.b();
        this.g.a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        this.g.b();
        this.g.a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        this.g.b();
        this.g.a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.g.b();
        this.g.a();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public void onLayoutChildren(RecyclerView.s sVar, RecyclerView.x xVar) {
        if (xVar.h()) {
            i();
        }
        super.onLayoutChildren(sVar, xVar);
        j();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public void onLayoutCompleted(RecyclerView.x xVar) {
        super.onLayoutCompleted(xVar);
        this.f1514a = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int scrollHorizontallyBy(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        l();
        k();
        return super.scrollHorizontallyBy(i, sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int scrollVerticallyBy(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        l();
        k();
        return super.scrollVerticallyBy(i, sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void setMeasuredDimension(Rect rect, int i, int i2) {
        int i3;
        int i4;
        if (this.f1516c == null) {
            super.setMeasuredDimension(rect, i, i2);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.mOrientation == 1) {
            i4 = RecyclerView.m.chooseSize(i2, rect.height() + paddingTop, getMinimumHeight());
            int[] iArr = this.f1516c;
            i3 = RecyclerView.m.chooseSize(i, iArr[iArr.length - 1] + paddingLeft, getMinimumWidth());
        } else {
            i3 = RecyclerView.m.chooseSize(i, rect.width() + paddingLeft, getMinimumWidth());
            int[] iArr2 = this.f1516c;
            i4 = RecyclerView.m.chooseSize(i2, iArr2[iArr2.length - 1] + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(i3, i4);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setStackFromEnd(boolean z) {
        if (!z) {
            super.setStackFromEnd(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.f1514a;
    }

    static int[] a(int[] iArr, int i, int i2) {
        int i3;
        if (!(iArr != null && iArr.length == i + 1 && iArr[iArr.length - 1] == i2)) {
            iArr = new int[i + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i2 / i;
        int i6 = i2 % i;
        int i7 = 0;
        for (int i8 = 1; i8 <= i; i8++) {
            i4 += i6;
            if (i4 <= 0 || i - i4 >= i6) {
                i3 = i5;
            } else {
                i3 = i5 + 1;
                i4 -= i;
            }
            i7 += i3;
            iArr[i8] = i7;
        }
        return iArr;
    }

    private int b(RecyclerView.s sVar, RecyclerView.x xVar, int i) {
        if (!xVar.h()) {
            return this.g.b(i, this.f1515b);
        }
        int i2 = this.f.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int a2 = sVar.a(i);
        if (a2 != -1) {
            return this.g.b(a2, this.f1515b);
        }
        Log.w(k, "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams {
        public static final int g = -1;
        int e = -1;
        int f = 0;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public int j() {
            return this.e;
        }

        public int k() {
            return this.f;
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

    int a(int i, int i2) {
        if (this.mOrientation != 1 || !isLayoutRTL()) {
            int[] iArr = this.f1516c;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.f1516c;
        int i3 = this.f1515b;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    public void b(boolean z) {
        this.i = z;
    }

    private int b(RecyclerView.x xVar) {
        if (!(getChildCount() == 0 || xVar.b() == 0)) {
            ensureLayoutState();
            View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled(), true);
            View findFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled(), true);
            if (!(findFirstVisibleChildClosestToStart == null || findFirstVisibleChildClosestToEnd == null)) {
                if (!isSmoothScrollbarEnabled()) {
                    return this.g.a(xVar.b() - 1, this.f1515b) + 1;
                }
                int a2 = this.mOrientationHelper.a(findFirstVisibleChildClosestToEnd) - this.mOrientationHelper.d(findFirstVisibleChildClosestToStart);
                int a3 = this.g.a(getPosition(findFirstVisibleChildClosestToStart), this.f1515b);
                return (int) ((a2 / ((this.g.a(getPosition(findFirstVisibleChildClosestToEnd), this.f1515b) - a3) + 1)) * (this.g.a(xVar.b() - 1, this.f1515b) + 1));
            }
        }
        return 0;
    }

    public GridLayoutManager(Context context, int i) {
        super(context);
        a(i);
    }

    private void a(RecyclerView.s sVar, RecyclerView.x xVar, LinearLayoutManager.a aVar, int i) {
        boolean z = i == 1;
        int b2 = b(sVar, xVar, aVar.f1523b);
        if (z) {
            while (b2 > 0) {
                int i2 = aVar.f1523b;
                if (i2 > 0) {
                    aVar.f1523b = i2 - 1;
                    b2 = b(sVar, xVar, aVar.f1523b);
                } else {
                    return;
                }
            }
            return;
        }
        int b3 = xVar.b() - 1;
        int i3 = aVar.f1523b;
        while (i3 < b3) {
            int i4 = i3 + 1;
            int b4 = b(sVar, xVar, i4);
            if (b4 <= b2) {
                break;
            }
            i3 = i4;
            b2 = b4;
        }
        aVar.f1523b = i3;
    }

    public GridLayoutManager(Context context, int i, int i2, boolean z) {
        super(context, i2, z);
        a(i);
    }

    private int a(RecyclerView.s sVar, RecyclerView.x xVar, int i) {
        if (!xVar.h()) {
            return this.g.a(i, this.f1515b);
        }
        int a2 = sVar.a(i);
        if (a2 != -1) {
            return this.g.a(a2, this.f1515b);
        }
        Log.w(k, "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    private void a(View view, int i, boolean z) {
        int i2;
        int i3;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect = layoutParams.f1554b;
        int i4 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        int i5 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        int a2 = a(layoutParams.e, layoutParams.f);
        if (this.mOrientation == 1) {
            i2 = RecyclerView.m.getChildMeasureSpec(a2, i, i5, ((ViewGroup.MarginLayoutParams) layoutParams).width, false);
            i3 = RecyclerView.m.getChildMeasureSpec(this.mOrientationHelper.h(), getHeightMode(), i4, ((ViewGroup.MarginLayoutParams) layoutParams).height, true);
        } else {
            i3 = RecyclerView.m.getChildMeasureSpec(a2, i, i4, ((ViewGroup.MarginLayoutParams) layoutParams).height, false);
            i2 = RecyclerView.m.getChildMeasureSpec(this.mOrientationHelper.h(), getWidthMode(), i5, ((ViewGroup.MarginLayoutParams) layoutParams).width, true);
        }
        a(view, i2, i3, z);
    }

    private void a(float f, int i) {
        b(Math.max(Math.round(f * this.f1515b), i));
    }

    private void a(View view, int i, int i2, boolean z) {
        boolean z2;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (z) {
            z2 = shouldReMeasureChild(view, i, i2, layoutParams);
        } else {
            z2 = shouldMeasureChild(view, i, i2, layoutParams);
        }
        if (z2) {
            view.measure(i, i2);
        }
    }

    private void a(RecyclerView.s sVar, RecyclerView.x xVar, int i, boolean z) {
        int i2;
        int i3;
        int i4 = 0;
        int i5 = -1;
        if (z) {
            i5 = i;
            i3 = 0;
            i2 = 1;
        } else {
            i3 = i - 1;
            i2 = -1;
        }
        while (i3 != i5) {
            View view = this.f1517d[i3];
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            layoutParams.f = c(sVar, xVar, getPosition(view));
            layoutParams.e = i4;
            i4 += layoutParams.f;
            i3 += i2;
        }
    }

    public void a(int i) {
        if (i != this.f1515b) {
            this.f1514a = true;
            if (i >= 1) {
                this.f1515b = i;
                this.g.b();
                requestLayout();
                return;
            }
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i);
        }
    }

    private int a(RecyclerView.x xVar) {
        int i;
        if (!(getChildCount() == 0 || xVar.b() == 0)) {
            ensureLayoutState();
            boolean isSmoothScrollbarEnabled = isSmoothScrollbarEnabled();
            View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled, true);
            View findFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled, true);
            if (!(findFirstVisibleChildClosestToStart == null || findFirstVisibleChildClosestToEnd == null)) {
                int a2 = this.g.a(getPosition(findFirstVisibleChildClosestToStart), this.f1515b);
                int a3 = this.g.a(getPosition(findFirstVisibleChildClosestToEnd), this.f1515b);
                int min = Math.min(a2, a3);
                int max = Math.max(a2, a3);
                int a4 = this.g.a(xVar.b() - 1, this.f1515b) + 1;
                if (this.mShouldReverseLayout) {
                    i = Math.max(0, (a4 - max) - 1);
                } else {
                    i = Math.max(0, min);
                }
                if (!isSmoothScrollbarEnabled) {
                    return i;
                }
                return Math.round((i * (Math.abs(this.mOrientationHelper.a(findFirstVisibleChildClosestToEnd) - this.mOrientationHelper.d(findFirstVisibleChildClosestToStart)) / ((this.g.a(getPosition(findFirstVisibleChildClosestToEnd), this.f1515b) - this.g.a(getPosition(findFirstVisibleChildClosestToStart), this.f1515b)) + 1))) + (this.mOrientationHelper.g() - this.mOrientationHelper.d(findFirstVisibleChildClosestToStart)));
            }
        }
        return 0;
    }
}
