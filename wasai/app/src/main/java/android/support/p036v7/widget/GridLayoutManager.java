package android.support.p036v7.widget;

import android.content.Context;
import android.graphics.Rect;
import android.support.p025v4.view.p034a.AccessibilityNodeInfoCompat;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: android.support.v7.widget.GridLayoutManager */
/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: c */
    int[] f3463c;

    /* renamed from: d */
    View[] f3464d;

    /* renamed from: a */
    boolean f3461a = false;

    /* renamed from: b */
    int f3462b = -1;

    /* renamed from: e */
    final SparseIntArray f3465e = new SparseIntArray();

    /* renamed from: f */
    final SparseIntArray f3466f = new SparseIntArray();

    /* renamed from: g */
    AbstractC0635c f3467g = new C0633a();

    /* renamed from: h */
    final Rect f3468h = new Rect();

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m22809a(getProperties(context, attributeSet, i, i2).f3516b);
    }

    public GridLayoutManager(Context context, int i) {
        super(context);
        m22809a(i);
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager
    public void setStackFromEnd(boolean z) {
        if (!z) {
            super.setStackFromEnd(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int getRowCountForAccessibility(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        if (this.mOrientation == 0) {
            return this.f3462b;
        }
        if (uVar.m22652e() < 1) {
            return 0;
        }
        return m22806a(pVar, uVar, uVar.m22652e() - 1) + 1;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int getColumnCountForAccessibility(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        if (this.mOrientation == 1) {
            return this.f3462b;
        }
        if (uVar.m22652e() < 1) {
            return 0;
        }
        return m22806a(pVar, uVar, uVar.m22652e() - 1) + 1;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar, View view, AccessibilityNodeInfoCompat cVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C0634b)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, cVar);
            return;
        }
        C0634b bVar = (C0634b) layoutParams;
        int a = m22806a(pVar, uVar, bVar.m22738f());
        if (this.mOrientation == 0) {
            cVar.m23804b(AccessibilityNodeInfoCompat.C0479b.m23784a(bVar.m22792a(), bVar.m22791b(), a, 1, this.f3462b > 1 && bVar.m22791b() == this.f3462b, false));
        } else {
            cVar.m23804b(AccessibilityNodeInfoCompat.C0479b.m23784a(a, 1, bVar.m22792a(), bVar.m22791b(), this.f3462b > 1 && bVar.m22791b() == this.f3462b, false));
        }
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onLayoutChildren(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        if (uVar.m22658a()) {
            m22795d();
        }
        super.onLayoutChildren(pVar, uVar);
        m22797c();
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onLayoutCompleted(RecyclerView.C0678u uVar) {
        super.onLayoutCompleted(uVar);
        this.f3461a = false;
    }

    /* renamed from: c */
    private void m22797c() {
        this.f3465e.clear();
        this.f3466f.clear();
    }

    /* renamed from: d */
    private void m22795d() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            C0634b bVar = (C0634b) getChildAt(i).getLayoutParams();
            int f = bVar.m22738f();
            this.f3465e.put(f, bVar.m22791b());
            this.f3466f.put(f, bVar.m22792a());
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        this.f3467g.m22790a();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f3467g.m22790a();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        this.f3467g.m22790a();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.f3467g.m22790a();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        this.f3467g.m22790a();
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public RecyclerView.C0663j generateDefaultLayoutParams() {
        if (this.mOrientation == 0) {
            return new C0634b(-2, -1);
        }
        return new C0634b(-1, -2);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public RecyclerView.C0663j generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new C0634b(context, attributeSet);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public RecyclerView.C0663j generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C0634b((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C0634b(layoutParams);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public boolean checkLayoutParams(RecyclerView.C0663j jVar) {
        return jVar instanceof C0634b;
    }

    /* renamed from: a */
    public void m22807a(AbstractC0635c cVar) {
        this.f3467g = cVar;
    }

    /* renamed from: a */
    public AbstractC0635c m22811a() {
        return this.f3467g;
    }

    /* renamed from: e */
    private void m22794e() {
        int i;
        if (getOrientation() == 1) {
            i = (getWidth() - getPaddingRight()) - getPaddingLeft();
        } else {
            i = (getHeight() - getPaddingBottom()) - getPaddingTop();
        }
        m22799b(i);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void setMeasuredDimension(Rect rect, int i, int i2) {
        int i3;
        int i4;
        if (this.f3463c == null) {
            super.setMeasuredDimension(rect, i, i2);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.mOrientation == 1) {
            i4 = chooseSize(i2, rect.height() + paddingTop, getMinimumHeight());
            int[] iArr = this.f3463c;
            i3 = chooseSize(i, iArr[iArr.length - 1] + paddingLeft, getMinimumWidth());
        } else {
            i3 = chooseSize(i, rect.width() + paddingLeft, getMinimumWidth());
            int[] iArr2 = this.f3463c;
            i4 = chooseSize(i2, iArr2[iArr2.length - 1] + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(i3, i4);
    }

    /* renamed from: b */
    private void m22799b(int i) {
        this.f3463c = m22801a(this.f3463c, this.f3462b, i);
    }

    /* renamed from: a */
    static int[] m22801a(int[] iArr, int i, int i2) {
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
    int m22808a(int i, int i2) {
        if (this.mOrientation != 1 || !isLayoutRTL()) {
            int[] iArr = this.f3463c;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.f3463c;
        int i3 = this.f3462b;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.support.p036v7.widget.LinearLayoutManager
    public void onAnchorReady(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar, LinearLayoutManager.C0636a aVar, int i) {
        super.onAnchorReady(pVar, uVar, aVar, i);
        m22794e();
        if (uVar.m22652e() > 0 && !uVar.m22658a()) {
            m22804a(pVar, uVar, aVar, i);
        }
        m22793f();
    }

    /* renamed from: f */
    private void m22793f() {
        View[] viewArr = this.f3464d;
        if (viewArr == null || viewArr.length != this.f3462b) {
            this.f3464d = new View[this.f3462b];
        }
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int scrollHorizontallyBy(int i, RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        m22794e();
        m22793f();
        return super.scrollHorizontallyBy(i, pVar, uVar);
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int scrollVerticallyBy(int i, RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        m22794e();
        m22793f();
        return super.scrollVerticallyBy(i, pVar, uVar);
    }

    /* renamed from: a */
    private void m22804a(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar, LinearLayoutManager.C0636a aVar, int i) {
        boolean z = i == 1;
        int b = m22798b(pVar, uVar, aVar.f3474b);
        if (z) {
            while (b > 0 && aVar.f3474b > 0) {
                aVar.f3474b--;
                b = m22798b(pVar, uVar, aVar.f3474b);
            }
            return;
        }
        int e = uVar.m22652e() - 1;
        int i2 = aVar.f3474b;
        while (i2 < e) {
            int i3 = i2 + 1;
            int b2 = m22798b(pVar, uVar, i3);
            if (b2 <= b) {
                break;
            }
            i2 = i3;
            b = b2;
        }
        aVar.f3474b = i2;
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager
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
            if (position >= 0 && position < i3 && m22798b(pVar, uVar, position) == 0) {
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

    /* renamed from: a */
    private int m22806a(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar, int i) {
        if (!uVar.m22658a()) {
            return this.f3467g.m22786c(i, this.f3462b);
        }
        int b = pVar.m22709b(i);
        if (b != -1) {
            return this.f3467g.m22786c(b, this.f3462b);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    /* renamed from: b */
    private int m22798b(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar, int i) {
        if (!uVar.m22658a()) {
            return this.f3467g.m22787b(i, this.f3462b);
        }
        int i2 = this.f3466f.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int b = pVar.m22709b(i);
        if (b != -1) {
            return this.f3467g.m22787b(b, this.f3462b);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    /* renamed from: c */
    private int m22796c(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar, int i) {
        if (!uVar.m22658a()) {
            return this.f3467g.mo4150a(i);
        }
        int i2 = this.f3465e.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int b = pVar.m22709b(i);
        if (b != -1) {
            return this.f3467g.mo4150a(b);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager
    void collectPrefetchPositionsForLayoutState(RecyclerView.C0678u uVar, LinearLayoutManager.C0638c cVar, RecyclerView.AbstractC0658i.AbstractC0661a aVar) {
        int i = this.f3462b;
        for (int i2 = 0; i2 < this.f3462b && cVar.m22777a(uVar) && i > 0; i2++) {
            int i3 = cVar.f3485d;
            aVar.mo22245b(i3, Math.max(0, cVar.f3488g));
            i -= this.f3467g.mo4150a(i3);
            cVar.f3485d += cVar.f3486e;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a4, code lost:
        r22.f3479b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a6, code lost:
        return;
     */
    @Override // android.support.p036v7.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void layoutChunk(android.support.p036v7.widget.RecyclerView.C0670p r19, android.support.p036v7.widget.RecyclerView.C0678u r20, android.support.p036v7.widget.LinearLayoutManager.C0638c r21, android.support.p036v7.widget.LinearLayoutManager.C0637b r22) {
        /*
            Method dump skipped, instructions count: 587
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.widget.GridLayoutManager.layoutChunk(android.support.v7.widget.RecyclerView$p, android.support.v7.widget.RecyclerView$u, android.support.v7.widget.LinearLayoutManager$c, android.support.v7.widget.LinearLayoutManager$b):void");
    }

    /* renamed from: a */
    private void m22802a(View view, int i, boolean z) {
        int i2;
        int i3;
        C0634b bVar = (C0634b) view.getLayoutParams();
        Rect rect = bVar.f3520d;
        int i4 = rect.top + rect.bottom + bVar.topMargin + bVar.bottomMargin;
        int i5 = rect.left + rect.right + bVar.leftMargin + bVar.rightMargin;
        int a = m22808a(bVar.f3469a, bVar.f3470b);
        if (this.mOrientation == 1) {
            i2 = getChildMeasureSpec(a, i, i5, bVar.width, false);
            i3 = getChildMeasureSpec(this.mOrientationHelper.mo22140f(), getHeightMode(), i4, bVar.height, true);
        } else {
            i3 = getChildMeasureSpec(a, i, i4, bVar.height, false);
            i2 = getChildMeasureSpec(this.mOrientationHelper.mo22140f(), getWidthMode(), i5, bVar.width, true);
        }
        m22803a(view, i2, i3, z);
    }

    /* renamed from: a */
    private void m22810a(float f, int i) {
        m22799b(Math.max(Math.round(f * this.f3462b), i));
    }

    /* renamed from: a */
    private void m22803a(View view, int i, int i2, boolean z) {
        boolean z2;
        RecyclerView.C0663j jVar = (RecyclerView.C0663j) view.getLayoutParams();
        if (z) {
            z2 = shouldReMeasureChild(view, i, i2, jVar);
        } else {
            z2 = shouldMeasureChild(view, i, i2, jVar);
        }
        if (z2) {
            view.measure(i, i2);
        }
    }

    /* renamed from: a */
    private void m22805a(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar, int i, int i2, boolean z) {
        int i3;
        int i4;
        int i5 = 0;
        int i6 = -1;
        if (z) {
            i6 = i;
            i4 = 0;
            i3 = 1;
        } else {
            i4 = i - 1;
            i3 = -1;
        }
        while (i4 != i6) {
            View view = this.f3464d[i4];
            C0634b bVar = (C0634b) view.getLayoutParams();
            bVar.f3470b = m22796c(pVar, uVar, getPosition(view));
            bVar.f3469a = i5;
            i5 += bVar.f3470b;
            i4 += i3;
        }
    }

    /* renamed from: b */
    public int m22800b() {
        return this.f3462b;
    }

    /* renamed from: a */
    public void m22809a(int i) {
        if (i != this.f3462b) {
            this.f3461a = true;
            if (i >= 1) {
                this.f3462b = i;
                this.f3467g.m22790a();
                requestLayout();
                return;
            }
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i);
        }
    }

    /* renamed from: android.support.v7.widget.GridLayoutManager$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0635c {

        /* renamed from: a */
        final SparseIntArray f3471a = new SparseIntArray();

        /* renamed from: b */
        private boolean f3472b = false;

        /* renamed from: a */
        public abstract int mo4150a(int i);

        /* renamed from: a */
        public void m22790a() {
            this.f3471a.clear();
        }

        /* renamed from: b */
        int m22787b(int i, int i2) {
            if (!this.f3472b) {
                return mo22789a(i, i2);
            }
            int i3 = this.f3471a.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int a = mo22789a(i, i2);
            this.f3471a.put(i, a);
            return a;
        }

        /* renamed from: a */
        public int mo22789a(int i, int i2) {
            int i3;
            int i4;
            int b;
            int a = mo4150a(i);
            if (a == i2) {
                return 0;
            }
            if (!this.f3472b || this.f3471a.size() <= 0 || (b = m22788b(i)) < 0) {
                i4 = 0;
                i3 = 0;
            } else {
                i3 = this.f3471a.get(b) + mo4150a(b);
                i4 = b + 1;
            }
            while (i4 < i) {
                int a2 = mo4150a(i4);
                i3 += a2;
                if (i3 == i2) {
                    i3 = 0;
                } else if (i3 > i2) {
                    i3 = a2;
                }
                i4++;
            }
            if (a + i3 <= i2) {
                return i3;
            }
            return 0;
        }

        /* renamed from: b */
        int m22788b(int i) {
            int size = this.f3471a.size() - 1;
            int i2 = 0;
            while (i2 <= size) {
                int i3 = (i2 + size) >>> 1;
                if (this.f3471a.keyAt(i3) < i) {
                    i2 = i3 + 1;
                } else {
                    size = i3 - 1;
                }
            }
            int i4 = i2 - 1;
            if (i4 < 0 || i4 >= this.f3471a.size()) {
                return -1;
            }
            return this.f3471a.keyAt(i4);
        }

        /* renamed from: c */
        public int m22786c(int i, int i2) {
            int a = mo4150a(i);
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                int a2 = mo4150a(i5);
                i3 += a2;
                if (i3 == i2) {
                    i4++;
                    i3 = 0;
                } else if (i3 > i2) {
                    i4++;
                    i3 = a2;
                }
            }
            return i3 + a > i2 ? i4 + 1 : i4;
        }
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public View onFocusSearchFailed(View view, int i, RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        int i2;
        int i3;
        int i4;
        View view2;
        boolean z;
        RecyclerView.C0670p pVar2 = pVar;
        RecyclerView.C0678u uVar2 = uVar;
        View findContainingItemView = findContainingItemView(view);
        View view3 = null;
        if (findContainingItemView == null) {
            return null;
        }
        C0634b bVar = (C0634b) findContainingItemView.getLayoutParams();
        int i5 = bVar.f3469a;
        int i6 = bVar.f3469a + bVar.f3470b;
        if (super.onFocusSearchFailed(view, i, pVar, uVar) == null) {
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
        int a = m22806a(pVar2, uVar2, i4);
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
            int a2 = m22806a(pVar2, uVar2, i4);
            View childAt = getChildAt(i4);
            if (childAt == findContainingItemView) {
                view2 = view4;
                break;
            }
            if (!childAt.hasFocusable() || a2 == a) {
                C0634b bVar2 = (C0634b) childAt.getLayoutParams();
                int i11 = bVar2.f3469a;
                findContainingItemView = findContainingItemView;
                i3 = i3;
                int i12 = bVar2.f3469a + bVar2.f3470b;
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
                        int i13 = bVar2.f3469a;
                        i8 = Math.min(i12, i6) - Math.max(i11, i5);
                        view4 = view4;
                        i7 = i13;
                        i10 = i10;
                        view3 = childAt;
                    } else {
                        int i14 = bVar2.f3469a;
                        i9 = Math.min(i12, i6) - Math.max(i11, i5);
                        view4 = childAt;
                        i10 = i14;
                    }
                    i4 += i2;
                    pVar2 = pVar;
                    uVar2 = uVar;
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
            pVar2 = pVar;
            uVar2 = uVar;
        }
        return view3 != null ? view3 : view2;
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.f3461a;
    }

    /* renamed from: android.support.v7.widget.GridLayoutManager$a */
    /* loaded from: classes.dex */
    public static final class C0633a extends AbstractC0635c {
        @Override // android.support.p036v7.widget.GridLayoutManager.AbstractC0635c
        /* renamed from: a */
        public int mo4150a(int i) {
            return 1;
        }

        @Override // android.support.p036v7.widget.GridLayoutManager.AbstractC0635c
        /* renamed from: a */
        public int mo22789a(int i, int i2) {
            return i % i2;
        }
    }

    /* renamed from: android.support.v7.widget.GridLayoutManager$b */
    /* loaded from: classes.dex */
    public static class C0634b extends RecyclerView.C0663j {

        /* renamed from: a */
        int f3469a = -1;

        /* renamed from: b */
        int f3470b = 0;

        public C0634b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0634b(int i, int i2) {
            super(i, i2);
        }

        public C0634b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public C0634b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        /* renamed from: a */
        public int m22792a() {
            return this.f3469a;
        }

        /* renamed from: b */
        public int m22791b() {
            return this.f3470b;
        }
    }
}
