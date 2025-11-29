package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import tencent.p180f1.GapWorker;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p583s1.outline;

/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: c */
    public int[] f976c;

    /* renamed from: d */
    public View[] f977d;

    /* renamed from: a */
    public boolean f974a = false;

    /* renamed from: b */
    public int f975b = -1;

    /* renamed from: e */
    public final SparseIntArray f978e = new SparseIntArray();

    /* renamed from: f */
    public final SparseIntArray f979f = new SparseIntArray();

    /* renamed from: g */
    public AbstractC0142c f980g = new C0140a();

    /* renamed from: h */
    public final Rect f981h = new Rect();

    /* renamed from: androidx.recyclerview.widget.GridLayoutManager$a */
    /* loaded from: classes.dex */
    public static final class C0140a extends AbstractC0142c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0142c
        /* renamed from: b */
        public int mo12256b(int i, int i2) {
            return i % i2;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0142c
        /* renamed from: c */
        public int mo8734c(int i) {
            return 1;
        }
    }

    /* renamed from: androidx.recyclerview.widget.GridLayoutManager$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0142c {

        /* renamed from: a */
        public final SparseIntArray f984a = new SparseIntArray();

        /* renamed from: b */
        public final SparseIntArray f985b = new SparseIntArray();

        /* renamed from: a */
        public int m12257a(int i, int i2) {
            int c = mo8734c(i);
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                int c2 = mo8734c(i5);
                i3 += c2;
                if (i3 == i2) {
                    i4++;
                    i3 = 0;
                } else if (i3 > i2) {
                    i4++;
                    i3 = c2;
                }
            }
            return i3 + c > i2 ? i4 + 1 : i4;
        }

        /* renamed from: b */
        public int mo12256b(int i, int i2) {
            int c = mo8734c(i);
            if (c == i2) {
                return 0;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < i; i4++) {
                int c2 = mo8734c(i4);
                i3 += c2;
                if (i3 == i2) {
                    i3 = 0;
                } else if (i3 > i2) {
                    i3 = c2;
                }
            }
            if (c + i3 <= i2) {
                return i3;
            }
            return 0;
        }

        /* renamed from: c */
        public abstract int mo8734c(int i);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m12259i(RecyclerView.AbstractC0169o.getProperties(context, attributeSet, i, i2).f1039b);
    }

    /* renamed from: a */
    public final void m12267a(int i) {
        int i2;
        int[] iArr = this.f976c;
        int i3 = this.f975b;
        if (!(iArr != null && iArr.length == i3 + 1 && iArr[iArr.length - 1] == i)) {
            iArr = new int[i3 + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i / i3;
        int i6 = i % i3;
        int i7 = 0;
        for (int i8 = 1; i8 <= i3; i8++) {
            i4 += i6;
            if (i4 <= 0 || i3 - i4 >= i6) {
                i2 = i5;
            } else {
                i2 = i5 + 1;
                i4 -= i3;
            }
            i7 += i2;
            iArr[i8] = i7;
        }
        this.f976c = iArr;
    }

    /* renamed from: b */
    public final void m12266b() {
        View[] viewArr = this.f977d;
        if (viewArr == null || viewArr.length != this.f975b) {
            this.f977d = new View[this.f975b];
        }
    }

    /* renamed from: c */
    public int m12265c(int i, int i2) {
        if (this.mOrientation != 1 || !isLayoutRTL()) {
            int[] iArr = this.f976c;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.f976c;
        int i3 = this.f975b;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public boolean checkLayoutParams(RecyclerView.C0174p pVar) {
        return pVar instanceof C0141b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void collectPrefetchPositionsForLayoutState(RecyclerView.C0149a0 a0Var, LinearLayoutManager.C0145c cVar, RecyclerView.AbstractC0169o.AbstractC0172c cVar2) {
        int i = this.f975b;
        for (int i2 = 0; i2 < this.f975b && cVar.m12250b(a0Var) && i > 0; i2++) {
            int i3 = cVar.f998d;
            ((GapWorker.C1815b) cVar2).m8792a(i3, Math.max(0, cVar.f1001g));
            i -= this.f980g.mo8734c(i3);
            cVar.f998d += cVar.f999e;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int computeHorizontalScrollOffset(RecyclerView.C0149a0 a0Var) {
        return super.computeHorizontalScrollOffset(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int computeHorizontalScrollRange(RecyclerView.C0149a0 a0Var) {
        return super.computeHorizontalScrollRange(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int computeVerticalScrollOffset(RecyclerView.C0149a0 a0Var) {
        return super.computeVerticalScrollOffset(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int computeVerticalScrollRange(RecyclerView.C0149a0 a0Var) {
        return super.computeVerticalScrollRange(a0Var);
    }

    /* renamed from: d */
    public final int m12264d(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var, int i) {
        if (!a0Var.f1016g) {
            return this.f980g.m12257a(i, this.f975b);
        }
        int c = vVar.m12216c(i);
        if (c != -1) {
            return this.f980g.m12257a(c, this.f975b);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    /* renamed from: e */
    public final int m12263e(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var, int i) {
        if (!a0Var.f1016g) {
            return this.f980g.mo12256b(i, this.f975b);
        }
        int i2 = this.f979f.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int c = vVar.m12216c(i);
        if (c != -1) {
            return this.f980g.mo12256b(c, this.f975b);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    /* renamed from: f */
    public final int m12262f(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var, int i) {
        if (!a0Var.f1016g) {
            return this.f980g.mo8734c(i);
        }
        int i2 = this.f978e.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int c = vVar.m12216c(i);
        if (c != -1) {
            return this.f980g.mo8734c(c);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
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
            if (position >= 0 && position < i3 && m12263e(vVar, a0Var, position) == 0) {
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

    /* renamed from: g */
    public final void m12261g(View view, int i, boolean z) {
        int i2;
        int i3;
        C0141b bVar = (C0141b) view.getLayoutParams();
        Rect rect = bVar.f1043b;
        int i4 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i5 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int c = m12265c(bVar.f982e, bVar.f983f);
        if (this.mOrientation == 1) {
            i2 = RecyclerView.AbstractC0169o.getChildMeasureSpec(c, i, i5, ((ViewGroup.MarginLayoutParams) bVar).width, false);
            i3 = RecyclerView.AbstractC0169o.getChildMeasureSpec(this.mOrientationHelper.mo8778l(), getHeightMode(), i4, ((ViewGroup.MarginLayoutParams) bVar).height, true);
        } else {
            i3 = RecyclerView.AbstractC0169o.getChildMeasureSpec(c, i, i4, ((ViewGroup.MarginLayoutParams) bVar).height, false);
            i2 = RecyclerView.AbstractC0169o.getChildMeasureSpec(this.mOrientationHelper.mo8778l(), getWidthMode(), i5, ((ViewGroup.MarginLayoutParams) bVar).width, true);
        }
        m12260h(view, i2, i3, z);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public RecyclerView.C0174p generateDefaultLayoutParams() {
        if (this.mOrientation == 0) {
            return new C0141b(-2, -1);
        }
        return new C0141b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public RecyclerView.C0174p generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new C0141b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int getColumnCountForAccessibility(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var) {
        if (this.mOrientation == 1) {
            return this.f975b;
        }
        if (a0Var.m12246b() < 1) {
            return 0;
        }
        return m12264d(vVar, a0Var, a0Var.m12246b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int getRowCountForAccessibility(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var) {
        if (this.mOrientation == 0) {
            return this.f975b;
        }
        if (a0Var.m12246b() < 1) {
            return 0;
        }
        return m12264d(vVar, a0Var, a0Var.m12246b() - 1) + 1;
    }

    /* renamed from: h */
    public final void m12260h(View view, int i, int i2, boolean z) {
        boolean z2;
        RecyclerView.C0174p pVar = (RecyclerView.C0174p) view.getLayoutParams();
        if (z) {
            z2 = shouldReMeasureChild(view, i, i2, pVar);
        } else {
            z2 = shouldMeasureChild(view, i, i2, pVar);
        }
        if (z2) {
            view.measure(i, i2);
        }
    }

    /* renamed from: i */
    public void m12259i(int i) {
        if (i != this.f975b) {
            this.f974a = true;
            if (i >= 1) {
                this.f975b = i;
                this.f980g.f984a.clear();
                requestLayout();
                return;
            }
            throw new IllegalArgumentException(outline.m3595w("Span count should be at least 1. Provided ", i));
        }
    }

    /* renamed from: j */
    public final void m12258j() {
        int i;
        int i2;
        if (getOrientation() == 1) {
            i2 = getWidth() - getPaddingRight();
            i = getPaddingLeft();
        } else {
            i2 = getHeight() - getPaddingBottom();
            i = getPaddingTop();
        }
        m12267a(i2 - i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0096, code lost:
        r21.f992b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0098, code lost:
        return;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void layoutChunk(androidx.recyclerview.widget.RecyclerView.C0181v r18, androidx.recyclerview.widget.RecyclerView.C0149a0 r19, androidx.recyclerview.widget.LinearLayoutManager.C0145c r20, androidx.recyclerview.widget.LinearLayoutManager.C0144b r21) {
        /*
            Method dump skipped, instructions count: 605
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.layoutChunk(androidx.recyclerview.widget.RecyclerView$v, androidx.recyclerview.widget.RecyclerView$a0, androidx.recyclerview.widget.LinearLayoutManager$c, androidx.recyclerview.widget.LinearLayoutManager$b):void");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void onAnchorReady(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var, LinearLayoutManager.C0143a aVar, int i) {
        super.onAnchorReady(vVar, a0Var, aVar, i);
        m12258j();
        if (a0Var.m12246b() > 0 && !a0Var.f1016g) {
            boolean z = i == 1;
            int e = m12263e(vVar, a0Var, aVar.f987b);
            if (z) {
                while (e > 0) {
                    int i2 = aVar.f987b;
                    if (i2 <= 0) {
                        break;
                    }
                    int i3 = i2 - 1;
                    aVar.f987b = i3;
                    e = m12263e(vVar, a0Var, i3);
                }
            } else {
                int b = a0Var.m12246b() - 1;
                int i4 = aVar.f987b;
                while (i4 < b) {
                    int i5 = i4 + 1;
                    int e2 = m12263e(vVar, a0Var, i5);
                    if (e2 <= e) {
                        break;
                    }
                    i4 = i5;
                    e = e2;
                }
                aVar.f987b = i4;
            }
        }
        m12266b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d6, code lost:
        if (r13 == (r2 > r15)) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f6, code lost:
        if (r13 == r11) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0107  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View onFocusSearchFailed(android.view.View r24, int r25, androidx.recyclerview.widget.RecyclerView.C0181v r26, androidx.recyclerview.widget.RecyclerView.C0149a0 r27) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.RecyclerView$v, androidx.recyclerview.widget.RecyclerView$a0):android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var, View view, AccessibilityNodeInfoCompat bVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C0141b)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, bVar);
            return;
        }
        C0141b bVar2 = (C0141b) layoutParams;
        int d = m12264d(vVar, a0Var, bVar2.m12223a());
        if (this.mOrientation == 0) {
            bVar.m5040t(AccessibilityNodeInfoCompat.C4259c.m5035a(bVar2.f982e, bVar2.f983f, d, 1, false, false));
        } else {
            bVar.m5040t(AccessibilityNodeInfoCompat.C4259c.m5035a(d, 1, bVar2.f982e, bVar2.f983f, false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        this.f980g.f984a.clear();
        this.f980g.f985b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f980g.f984a.clear();
        this.f980g.f985b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        this.f980g.f984a.clear();
        this.f980g.f985b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        this.f980g.f984a.clear();
        this.f980g.f985b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.f980g.f984a.clear();
        this.f980g.f985b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onLayoutChildren(RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var) {
        if (a0Var.f1016g) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                C0141b bVar = (C0141b) getChildAt(i).getLayoutParams();
                int a = bVar.m12223a();
                this.f978e.put(a, bVar.f983f);
                this.f979f.put(a, bVar.f982e);
            }
        }
        super.onLayoutChildren(vVar, a0Var);
        this.f978e.clear();
        this.f979f.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void onLayoutCompleted(RecyclerView.C0149a0 a0Var) {
        super.onLayoutCompleted(a0Var);
        this.f974a = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int scrollHorizontallyBy(int i, RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var) {
        m12258j();
        m12266b();
        return super.scrollHorizontallyBy(i, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public int scrollVerticallyBy(int i, RecyclerView.C0181v vVar, RecyclerView.C0149a0 a0Var) {
        m12258j();
        m12266b();
        return super.scrollVerticallyBy(i, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public void setMeasuredDimension(Rect rect, int i, int i2) {
        int i3;
        int i4;
        if (this.f976c == null) {
            super.setMeasuredDimension(rect, i, i2);
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.mOrientation == 1) {
            i4 = RecyclerView.AbstractC0169o.chooseSize(i2, rect.height() + paddingBottom, getMinimumHeight());
            int[] iArr = this.f976c;
            i3 = RecyclerView.AbstractC0169o.chooseSize(i, iArr[iArr.length - 1] + paddingRight, getMinimumWidth());
        } else {
            i3 = RecyclerView.AbstractC0169o.chooseSize(i, rect.width() + paddingRight, getMinimumWidth());
            int[] iArr2 = this.f976c;
            i4 = RecyclerView.AbstractC0169o.chooseSize(i2, iArr2[iArr2.length - 1] + paddingBottom, getMinimumHeight());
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

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.f974a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0169o
    public RecyclerView.C0174p generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C0141b((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C0141b(layoutParams);
    }

    /* renamed from: androidx.recyclerview.widget.GridLayoutManager$b */
    /* loaded from: classes.dex */
    public static class C0141b extends RecyclerView.C0174p {

        /* renamed from: e */
        public int f982e = -1;

        /* renamed from: f */
        public int f983f = 0;

        public C0141b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0141b(int i, int i2) {
            super(i, i2);
        }

        public C0141b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public C0141b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public GridLayoutManager(Context context, int i) {
        super(context);
        m12259i(i);
    }

    public GridLayoutManager(Context context, int i, int i2, boolean z) {
        super(context, i2, z);
        m12259i(i);
    }
}
