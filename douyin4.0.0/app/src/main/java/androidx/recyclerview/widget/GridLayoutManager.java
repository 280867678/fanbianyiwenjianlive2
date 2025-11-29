package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.p034a.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: a */
    public static final int f7369a = -1;

    /* renamed from: j */
    private static final boolean f7370j = false;

    /* renamed from: k */
    private static final String f7371k = "GridLayoutManager";

    /* renamed from: d */
    int[] f7374d;

    /* renamed from: e */
    View[] f7375e;

    /* renamed from: l */
    private boolean f7380l;

    /* renamed from: b */
    boolean f7372b = false;

    /* renamed from: c */
    int f7373c = -1;

    /* renamed from: f */
    final SparseIntArray f7376f = new SparseIntArray();

    /* renamed from: g */
    final SparseIntArray f7377g = new SparseIntArray();

    /* renamed from: h */
    AbstractC0916b f7378h = new C0915a();

    /* renamed from: i */
    final Rect f7379i = new Rect();

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m36815a(getProperties(context, attributeSet, i, i2).f7464b);
    }

    public GridLayoutManager(Context context, int i) {
        super(context);
        m36815a(i);
    }

    public GridLayoutManager(Context context, int i, int i2, boolean z) {
        super(context, i2, z);
        m36815a(i);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setStackFromEnd(boolean z) {
        if (!z) {
            super.setStackFromEnd(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int getRowCountForAccessibility(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        if (this.mOrientation == 0) {
            return this.f7373c;
        }
        if (qVar.m36629h() < 1) {
            return 0;
        }
        return m36810a(lVar, qVar, qVar.m36629h() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int getColumnCountForAccessibility(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        if (this.mOrientation == 1) {
            return this.f7373c;
        }
        if (qVar.m36629h() < 1) {
            return 0;
        }
        return m36810a(lVar, qVar, qVar.m36629h() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar, View view, AccessibilityNodeInfoCompat dVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, dVar);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        int a = m36810a(lVar, qVar, layoutParams2.m36728h());
        if (this.mOrientation == 0) {
            dVar.m38812c(AccessibilityNodeInfoCompat.C0599c.m38721a(layoutParams2.m36794a(), layoutParams2.m36793b(), a, 1, false, false));
        } else {
            dVar.m38812c(AccessibilityNodeInfoCompat.C0599c.m38721a(a, 1, layoutParams2.m36794a(), layoutParams2.m36793b(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onLayoutChildren(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        if (qVar.m36637b()) {
            m36797e();
        }
        super.onLayoutChildren(lVar, qVar);
        m36798d();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onLayoutCompleted(RecyclerView.C0956q qVar) {
        super.onLayoutCompleted(qVar);
        this.f7372b = false;
    }

    /* renamed from: d */
    private void m36798d() {
        this.f7376f.clear();
        this.f7377g.clear();
    }

    /* renamed from: e */
    private void m36797e() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i).getLayoutParams();
            int h = layoutParams.m36728h();
            this.f7376f.put(h, layoutParams.m36793b());
            this.f7377g.put(h, layoutParams.m36794a());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        this.f7378h.m36792a();
        this.f7378h.m36788b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f7378h.m36792a();
        this.f7378h.m36788b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        this.f7378h.m36792a();
        this.f7378h.m36788b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.f7378h.m36792a();
        this.f7378h.m36788b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        this.f7378h.m36792a();
        this.f7378h.m36788b();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        if (this.mOrientation == 0) {
            return new LayoutParams(-2, -1);
        }
        return new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* renamed from: a */
    public void m36811a(AbstractC0916b bVar) {
        this.f7378h = bVar;
    }

    /* renamed from: a */
    public AbstractC0916b m36817a() {
        return this.f7378h;
    }

    /* renamed from: f */
    private void m36796f() {
        int i;
        if (getOrientation() == 1) {
            i = (getWidth() - getPaddingRight()) - getPaddingLeft();
        } else {
            i = (getHeight() - getPaddingBottom()) - getPaddingTop();
        }
        m36803b(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void setMeasuredDimension(Rect rect, int i, int i2) {
        int i3;
        int i4;
        if (this.f7374d == null) {
            super.setMeasuredDimension(rect, i, i2);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.mOrientation == 1) {
            i4 = chooseSize(i2, rect.height() + paddingTop, getMinimumHeight());
            int[] iArr = this.f7374d;
            i3 = chooseSize(i, iArr[iArr.length - 1] + paddingLeft, getMinimumWidth());
        } else {
            i3 = chooseSize(i, rect.width() + paddingLeft, getMinimumWidth());
            int[] iArr2 = this.f7374d;
            i4 = chooseSize(i2, iArr2[iArr2.length - 1] + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(i3, i4);
    }

    /* renamed from: b */
    private void m36803b(int i) {
        this.f7374d = m36805a(this.f7374d, this.f7373c, i);
    }

    /* renamed from: a */
    static int[] m36805a(int[] iArr, int i, int i2) {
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

    /* renamed from: a */
    int m36814a(int i, int i2) {
        if (this.mOrientation != 1 || !isLayoutRTL()) {
            int[] iArr = this.f7374d;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.f7374d;
        int i3 = this.f7373c;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void onAnchorReady(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar, LinearLayoutManager.C0918a aVar, int i) {
        super.onAnchorReady(lVar, qVar, aVar, i);
        m36796f();
        if (qVar.m36629h() > 0 && !qVar.m36637b()) {
            m36808a(lVar, qVar, aVar, i);
        }
        m36795g();
    }

    /* renamed from: g */
    private void m36795g() {
        View[] viewArr = this.f7375e;
        if (viewArr == null || viewArr.length != this.f7373c) {
            this.f7375e = new View[this.f7373c];
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int scrollHorizontallyBy(int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        m36796f();
        m36795g();
        return super.scrollHorizontallyBy(i, lVar, qVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int scrollVerticallyBy(int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        m36796f();
        m36795g();
        return super.scrollVerticallyBy(i, lVar, qVar);
    }

    /* renamed from: a */
    private void m36808a(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar, LinearLayoutManager.C0918a aVar, int i) {
        boolean z = i == 1;
        int b = m36802b(lVar, qVar, aVar.f7392b);
        if (z) {
            while (b > 0 && aVar.f7392b > 0) {
                aVar.f7392b--;
                b = m36802b(lVar, qVar, aVar.f7392b);
            }
            return;
        }
        int h = qVar.m36629h() - 1;
        int i2 = aVar.f7392b;
        while (i2 < h) {
            int i3 = i2 + 1;
            int b2 = m36802b(lVar, qVar, i3);
            if (b2 <= b) {
                break;
            }
            i2 = i3;
            b = b2;
        }
        aVar.f7392b = i2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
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
            if (position >= 0 && position < i3 && m36802b(lVar, qVar, position) == 0) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).m36731e()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else if (this.mOrientationHelper.mo36013a(childAt) < e && this.mOrientationHelper.mo36011b(childAt) >= d) {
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

    /* renamed from: a */
    private int m36810a(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar, int i) {
        if (!qVar.m36637b()) {
            return this.f7378h.m36784c(i, this.f7373c);
        }
        int b = lVar.m36679b(i);
        if (b != -1) {
            return this.f7378h.m36784c(b, this.f7373c);
        }
        Log.w(f7371k, "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    /* renamed from: b */
    private int m36802b(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar, int i) {
        if (!qVar.m36637b()) {
            return this.f7378h.m36787b(i, this.f7373c);
        }
        int i2 = this.f7377g.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int b = lVar.m36679b(i);
        if (b != -1) {
            return this.f7378h.m36787b(b, this.f7373c);
        }
        Log.w(f7371k, "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    /* renamed from: c */
    private int m36799c(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar, int i) {
        if (!qVar.m36637b()) {
            return this.f7378h.mo7704a(i);
        }
        int i2 = this.f7376f.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int b = lVar.m36679b(i);
        if (b != -1) {
            return this.f7378h.mo7704a(b);
        }
        Log.w(f7371k, "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void collectPrefetchPositionsForLayoutState(RecyclerView.C0956q qVar, LinearLayoutManager.C0920c cVar, RecyclerView.AbstractC0938f.AbstractC0941a aVar) {
        int i = this.f7373c;
        for (int i2 = 0; i2 < this.f7373c && cVar.m36768a(qVar) && i > 0; i2++) {
            int i3 = cVar.f7410k;
            aVar.mo36168b(i3, Math.max(0, cVar.f7413n));
            i -= this.f7378h.mo7704a(i3);
            cVar.f7410k += cVar.f7411l;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a3, code lost:
        r22.f7397b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a5, code lost:
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void layoutChunk(androidx.recyclerview.widget.RecyclerView.C0949l r19, androidx.recyclerview.widget.RecyclerView.C0956q r20, androidx.recyclerview.widget.LinearLayoutManager.C0920c r21, androidx.recyclerview.widget.LinearLayoutManager.C0919b r22) {
        /*
            Method dump skipped, instructions count: 577
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.layoutChunk(androidx.recyclerview.widget.RecyclerView$l, androidx.recyclerview.widget.RecyclerView$q, androidx.recyclerview.widget.LinearLayoutManager$c, androidx.recyclerview.widget.LinearLayoutManager$b):void");
    }

    /* renamed from: a */
    private void m36812a(View view, int i, boolean z) {
        int i2;
        int i3;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect = layoutParams.f7456e;
        int i4 = rect.top + rect.bottom + layoutParams.topMargin + layoutParams.bottomMargin;
        int i5 = rect.left + rect.right + layoutParams.leftMargin + layoutParams.rightMargin;
        int a = m36814a(layoutParams.f7382b, layoutParams.f7383c);
        if (this.mOrientation == 1) {
            i2 = getChildMeasureSpec(a, i, i5, layoutParams.width, false);
            i3 = getChildMeasureSpec(this.mOrientationHelper.mo36003g(), getHeightMode(), i4, layoutParams.height, true);
        } else {
            i3 = getChildMeasureSpec(a, i, i4, layoutParams.height, false);
            i2 = getChildMeasureSpec(this.mOrientationHelper.mo36003g(), getWidthMode(), i5, layoutParams.width, true);
        }
        m36813a(view, i2, i3, z);
    }

    /* renamed from: a */
    private void m36816a(float f, int i) {
        m36803b(Math.max(Math.round(f * this.f7373c), i));
    }

    /* renamed from: a */
    private void m36813a(View view, int i, int i2, boolean z) {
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

    /* renamed from: a */
    private void m36809a(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar, int i, boolean z) {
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
            View view = this.f7375e[i3];
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            layoutParams.f7383c = m36799c(lVar, qVar, getPosition(view));
            layoutParams.f7382b = i4;
            i4 += layoutParams.f7383c;
            i3 += i2;
        }
    }

    /* renamed from: b */
    public int m36804b() {
        return this.f7373c;
    }

    /* renamed from: a */
    public void m36815a(int i) {
        if (i != this.f7373c) {
            this.f7372b = true;
            if (i >= 1) {
                this.f7373c = i;
                this.f7378h.m36792a();
                requestLayout();
                return;
            }
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i);
        }
    }

    /* renamed from: androidx.recyclerview.widget.GridLayoutManager$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0916b {

        /* renamed from: a */
        final SparseIntArray f7384a = new SparseIntArray();

        /* renamed from: b */
        final SparseIntArray f7385b = new SparseIntArray();

        /* renamed from: c */
        private boolean f7386c = false;

        /* renamed from: d */
        private boolean f7387d = false;

        /* renamed from: a */
        public abstract int mo7704a(int i);

        /* renamed from: a */
        public void m36789a(boolean z) {
            if (!z) {
                this.f7385b.clear();
            }
            this.f7386c = z;
        }

        /* renamed from: b */
        public void m36786b(boolean z) {
            if (!z) {
                this.f7385b.clear();
            }
            this.f7387d = z;
        }

        /* renamed from: a */
        public void m36792a() {
            this.f7384a.clear();
        }

        /* renamed from: b */
        public void m36788b() {
            this.f7385b.clear();
        }

        /* renamed from: c */
        public boolean m36785c() {
            return this.f7386c;
        }

        /* renamed from: d */
        public boolean m36783d() {
            return this.f7387d;
        }

        /* renamed from: b */
        int m36787b(int i, int i2) {
            if (!this.f7386c) {
                return mo36791a(i, i2);
            }
            int i3 = this.f7384a.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int a = mo36791a(i, i2);
            this.f7384a.put(i, a);
            return a;
        }

        /* renamed from: c */
        int m36784c(int i, int i2) {
            if (!this.f7387d) {
                return m36782d(i, i2);
            }
            int i3 = this.f7385b.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int d = m36782d(i, i2);
            this.f7385b.put(i, d);
            return d;
        }

        /* renamed from: a */
        public int mo36791a(int i, int i2) {
            int i3;
            int i4;
            int a;
            int a2 = mo7704a(i);
            if (a2 == i2) {
                return 0;
            }
            if (!this.f7386c || (a = m36790a(this.f7384a, i)) < 0) {
                i4 = 0;
                i3 = 0;
            } else {
                i3 = this.f7384a.get(a) + mo7704a(a);
                i4 = a + 1;
            }
            while (i4 < i) {
                int a3 = mo7704a(i4);
                i3 += a3;
                if (i3 == i2) {
                    i3 = 0;
                } else if (i3 > i2) {
                    i3 = a3;
                }
                i4++;
            }
            if (a2 + i3 <= i2) {
                return i3;
            }
            return 0;
        }

        /* renamed from: a */
        static int m36790a(SparseIntArray sparseIntArray, int i) {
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

        /* renamed from: d */
        public int m36782d(int i, int i2) {
            int i3;
            int i4;
            int i5;
            int a;
            if (!this.f7387d || (a = m36790a(this.f7385b, i)) == -1) {
                i5 = 0;
                i4 = 0;
                i3 = 0;
            } else {
                i4 = this.f7385b.get(a);
                i3 = a + 1;
                i5 = mo7704a(a) + m36787b(a, i2);
                if (i5 == i2) {
                    i4++;
                    i5 = 0;
                }
            }
            int a2 = mo7704a(i);
            while (i3 < i) {
                int a3 = mo7704a(i3);
                i5 += a3;
                if (i5 == i2) {
                    i4++;
                    i5 = 0;
                } else if (i5 > i2) {
                    i4++;
                    i5 = a3;
                }
                i3++;
            }
            return i5 + a2 > i2 ? i4 + 1 : i4;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public View onFocusSearchFailed(View view, int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        int i2;
        int i3;
        int i4;
        View view2;
        boolean z;
        RecyclerView.C0949l lVar2 = lVar;
        RecyclerView.C0956q qVar2 = qVar;
        View findContainingItemView = findContainingItemView(view);
        View view3 = null;
        if (findContainingItemView == null) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) findContainingItemView.getLayoutParams();
        int i5 = layoutParams.f7382b;
        int i6 = layoutParams.f7382b + layoutParams.f7383c;
        if (super.onFocusSearchFailed(view, i, lVar, qVar) == null) {
            return null;
        }
        if ((convertFocusDirectionToLayoutDirection(i) == 1) != this.mShouldReverseLayout) {
            i4 = getChildCount() - 1;
            i3 = -1;
            i2 = -1;
        } else {
            i3 = getChildCount();
            i4 = 0;
            i2 = 1;
        }
        boolean z2 = this.mOrientation == 1 && isLayoutRTL();
        int a = m36810a(lVar2, qVar2, i4);
        View view4 = null;
        int i7 = -1;
        int i8 = 0;
        int i9 = 0;
        int i10 = -1;
        while (true) {
            if (i4 == i3) {
                view2 = view4;
                break;
            }
            int a2 = m36810a(lVar2, qVar2, i4);
            View childAt = getChildAt(i4);
            if (childAt == findContainingItemView) {
                view2 = view4;
                break;
            }
            if (!childAt.hasFocusable() || a2 == a) {
                LayoutParams layoutParams2 = (LayoutParams) childAt.getLayoutParams();
                int i11 = layoutParams2.f7382b;
                findContainingItemView = findContainingItemView;
                i3 = i3;
                int i12 = layoutParams2.f7382b + layoutParams2.f7383c;
                if (childAt.hasFocusable() && i11 == i5 && i12 == i6) {
                    return childAt;
                }
                if ((!childAt.hasFocusable() || view3 != null) && (childAt.hasFocusable() || view4 != null)) {
                    int min = Math.min(i12, i6) - Math.max(i11, i5);
                    if (!childAt.hasFocusable()) {
                        if (view3 == null) {
                            i7 = i7;
                            view4 = view4;
                            boolean z3 = false;
                            if (isViewPartiallyVisible(childAt, false, true)) {
                                i9 = i9;
                                if (min > i9) {
                                    i10 = i10;
                                    z = true;
                                } else if (min == i9) {
                                    i10 = i10;
                                    if (i11 > i10) {
                                        z3 = true;
                                    }
                                    if (z2 == z3) {
                                        z = true;
                                    }
                                } else {
                                    i10 = i10;
                                }
                            } else {
                                i9 = i9;
                                i10 = i10;
                            }
                        } else {
                            i7 = i7;
                            view4 = view4;
                            i9 = i9;
                            i10 = i10;
                        }
                        z = false;
                    } else if (min > i8) {
                        i7 = i7;
                        view4 = view4;
                        i9 = i9;
                        i10 = i10;
                        z = true;
                    } else {
                        if (min == i8) {
                            if (z2 == (i11 > i7)) {
                                i7 = i7;
                                view4 = view4;
                                i9 = i9;
                                i10 = i10;
                                z = true;
                            }
                        }
                        i7 = i7;
                        view4 = view4;
                        i9 = i9;
                        i10 = i10;
                        z = false;
                    }
                } else {
                    i7 = i7;
                    view4 = view4;
                    i9 = i9;
                    i10 = i10;
                    z = true;
                }
                if (z) {
                    if (childAt.hasFocusable()) {
                        int i13 = layoutParams2.f7382b;
                        i8 = Math.min(i12, i6) - Math.max(i11, i5);
                        view4 = view4;
                        i7 = i13;
                        i10 = i10;
                        view3 = childAt;
                    } else {
                        int i14 = layoutParams2.f7382b;
                        i9 = Math.min(i12, i6) - Math.max(i11, i5);
                        view4 = childAt;
                        i10 = i14;
                    }
                    i4 += i2;
                    lVar2 = lVar;
                    qVar2 = qVar;
                }
            } else if (view3 != null) {
                view2 = view4;
                break;
            } else {
                findContainingItemView = findContainingItemView;
                i7 = i7;
                view4 = view4;
                i3 = i3;
                i9 = i9;
                i10 = i10;
            }
            i4 += i2;
            lVar2 = lVar;
            qVar2 = qVar;
        }
        return view3 != null ? view3 : view2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.f7372b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int computeHorizontalScrollRange(RecyclerView.C0956q qVar) {
        if (this.f7380l) {
            return m36807a(qVar);
        }
        return super.computeHorizontalScrollRange(qVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int computeVerticalScrollRange(RecyclerView.C0956q qVar) {
        if (this.f7380l) {
            return m36807a(qVar);
        }
        return super.computeVerticalScrollRange(qVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int computeHorizontalScrollOffset(RecyclerView.C0956q qVar) {
        if (this.f7380l) {
            return m36801b(qVar);
        }
        return super.computeHorizontalScrollOffset(qVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int computeVerticalScrollOffset(RecyclerView.C0956q qVar) {
        if (this.f7380l) {
            return m36801b(qVar);
        }
        return super.computeVerticalScrollOffset(qVar);
    }

    /* renamed from: a */
    public void m36806a(boolean z) {
        this.f7380l = z;
    }

    /* renamed from: c */
    public boolean m36800c() {
        return this.f7380l;
    }

    /* renamed from: a */
    private int m36807a(RecyclerView.C0956q qVar) {
        if (getChildCount() == 0 || qVar.m36629h() == 0) {
            return 0;
        }
        ensureLayoutState();
        View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled(), true);
        View findFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled(), true);
        if (findFirstVisibleChildClosestToStart == null || findFirstVisibleChildClosestToEnd == null) {
            return 0;
        }
        if (!isSmoothScrollbarEnabled()) {
            return this.f7378h.m36784c(qVar.m36629h() - 1, this.f7373c) + 1;
        }
        int b = this.mOrientationHelper.mo36011b(findFirstVisibleChildClosestToEnd) - this.mOrientationHelper.mo36013a(findFirstVisibleChildClosestToStart);
        int c = this.f7378h.m36784c(getPosition(findFirstVisibleChildClosestToStart), this.f7373c);
        return (int) ((b / ((this.f7378h.m36784c(getPosition(findFirstVisibleChildClosestToEnd), this.f7373c) - c) + 1)) * (this.f7378h.m36784c(qVar.m36629h() - 1, this.f7373c) + 1));
    }

    /* renamed from: b */
    private int m36801b(RecyclerView.C0956q qVar) {
        int i;
        if (getChildCount() == 0 || qVar.m36629h() == 0) {
            return 0;
        }
        ensureLayoutState();
        boolean isSmoothScrollbarEnabled = isSmoothScrollbarEnabled();
        View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled, true);
        View findFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled, true);
        if (findFirstVisibleChildClosestToStart == null || findFirstVisibleChildClosestToEnd == null) {
            return 0;
        }
        int c = this.f7378h.m36784c(getPosition(findFirstVisibleChildClosestToStart), this.f7373c);
        int c2 = this.f7378h.m36784c(getPosition(findFirstVisibleChildClosestToEnd), this.f7373c);
        int min = Math.min(c, c2);
        int max = Math.max(c, c2);
        int c3 = this.f7378h.m36784c(qVar.m36629h() - 1, this.f7373c) + 1;
        if (this.mShouldReverseLayout) {
            i = Math.max(0, (c3 - max) - 1);
        } else {
            i = Math.max(0, min);
        }
        if (!isSmoothScrollbarEnabled) {
            return i;
        }
        return Math.round((i * (Math.abs(this.mOrientationHelper.mo36011b(findFirstVisibleChildClosestToEnd) - this.mOrientationHelper.mo36013a(findFirstVisibleChildClosestToStart)) / ((this.f7378h.m36784c(getPosition(findFirstVisibleChildClosestToEnd), this.f7373c) - this.f7378h.m36784c(getPosition(findFirstVisibleChildClosestToStart), this.f7373c)) + 1))) + (this.mOrientationHelper.mo36009d() - this.mOrientationHelper.mo36013a(findFirstVisibleChildClosestToStart)));
    }

    /* renamed from: androidx.recyclerview.widget.GridLayoutManager$a */
    /* loaded from: classes.dex */
    public static final class C0915a extends AbstractC0916b {
        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0916b
        /* renamed from: a */
        public int mo7704a(int i) {
            return 1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0916b
        /* renamed from: a */
        public int mo36791a(int i, int i2) {
            return i % i2;
        }
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* renamed from: a */
        public static final int f7381a = -1;

        /* renamed from: b */
        int f7382b = -1;

        /* renamed from: c */
        int f7383c = 0;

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

        /* renamed from: a */
        public int m36794a() {
            return this.f7382b;
        }

        /* renamed from: b */
        public int m36793b() {
            return this.f7383c;
        }
    }
}
