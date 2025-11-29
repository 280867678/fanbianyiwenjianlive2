package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: K */
    public int[] f5106K;

    /* renamed from: L */
    public View[] f5107L;

    /* renamed from: Q */
    public boolean f5112Q;

    /* renamed from: I */
    public boolean f5104I = false;

    /* renamed from: J */
    public int f5105J = -1;

    /* renamed from: M */
    public final SparseIntArray f5108M = new SparseIntArray();

    /* renamed from: N */
    public final SparseIntArray f5109N = new SparseIntArray();

    /* renamed from: O */
    public SpanSizeLookup f5110O = new DefaultSpanSizeLookup();

    /* renamed from: P */
    public final Rect f5111P = new Rect();

    /* loaded from: classes.dex */
    public static final class DefaultSpanSizeLookup extends SpanSizeLookup {
        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        /* renamed from: a */
        public int mo31934a(int i) {
            return 1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        /* renamed from: d */
        public int mo37783d(int i, int i2) {
            return i % i2;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class SpanSizeLookup {

        /* renamed from: a */
        public final SparseIntArray f5115a = new SparseIntArray();

        /* renamed from: b */
        public final SparseIntArray f5116b = new SparseIntArray();

        /* renamed from: c */
        public boolean f5117c = false;

        /* renamed from: d */
        public boolean f5118d = false;

        /* renamed from: a */
        public abstract int mo31934a(int i);

        /* renamed from: a */
        public void m37789a() {
            this.f5116b.clear();
        }

        /* renamed from: b */
        public void m37786b() {
            this.f5115a.clear();
        }

        /* renamed from: c */
        public int m37784c(int i, int i2) {
            int i3;
            int i4;
            int i5;
            int a;
            if (!this.f5118d || (a = m37787a(this.f5116b, i)) == -1) {
                i5 = 0;
                i4 = 0;
                i3 = 0;
            } else {
                i4 = this.f5116b.get(a);
                i3 = a + 1;
                i5 = mo31934a(a) + m37785b(a, i2);
                if (i5 == i2) {
                    i4++;
                    i5 = 0;
                }
            }
            int a2 = mo31934a(i);
            while (i3 < i) {
                int a3 = mo31934a(i3);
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

        /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x002b -> B:17:0x0030). Please submit an issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002d -> B:17:0x0030). Please submit an issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x002f -> B:17:0x0030). Please submit an issue!!! */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int mo37783d(int r6, int r7) {
            /*
                r5 = this;
                int r0 = r5.mo31934a(r6)
                r1 = 0
                if (r0 != r7) goto L8
                return r1
            L8:
                boolean r2 = r5.f5117c
                if (r2 == 0) goto L20
                android.util.SparseIntArray r2 = r5.f5115a
                int r2 = m37787a(r2, r6)
                if (r2 < 0) goto L20
                android.util.SparseIntArray r3 = r5.f5115a
                int r3 = r3.get(r2)
                int r4 = r5.mo31934a(r2)
                int r3 = r3 + r4
                goto L30
            L20:
                r2 = 0
                r3 = 0
            L22:
                if (r2 >= r6) goto L33
                int r4 = r5.mo31934a(r2)
                int r3 = r3 + r4
                if (r3 != r7) goto L2d
                r3 = 0
                goto L30
            L2d:
                if (r3 <= r7) goto L30
                r3 = r4
            L30:
                int r2 = r2 + 1
                goto L22
            L33:
                int r0 = r0 + r3
                if (r0 > r7) goto L37
                return r3
            L37:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup.mo37783d(int, int):int");
        }

        /* renamed from: a */
        public int m37788a(int i, int i2) {
            if (!this.f5118d) {
                return m37784c(i, i2);
            }
            int i3 = this.f5116b.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int c = m37784c(i, i2);
            this.f5116b.put(i, c);
            return c;
        }

        /* renamed from: b */
        public int m37785b(int i, int i2) {
            if (!this.f5117c) {
                return mo37783d(i, i2);
            }
            int i3 = this.f5115a.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int d = mo37783d(i, i2);
            this.f5115a.put(i, d);
            return d;
        }

        /* renamed from: a */
        public static int m37787a(SparseIntArray sparseIntArray, int i) {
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
        m37793m(RecyclerView.LayoutManager.m37379a(context, attributeSet, i, i2).f5374b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: D */
    public boolean mo37142D() {
        return this.f5186D == null && !this.f5104I;
    }

    /* renamed from: V */
    public final void m37812V() {
        int e = m37324e();
        for (int i = 0; i < e; i++) {
            LayoutParams layoutParams = (LayoutParams) m37330d(i).getLayoutParams();
            int a = layoutParams.m37289a();
            this.f5108M.put(a, layoutParams.m37790f());
            this.f5109N.put(a, layoutParams.m37791e());
        }
    }

    /* renamed from: W */
    public final void m37811W() {
        this.f5108M.clear();
        this.f5109N.clear();
    }

    /* renamed from: X */
    public final void m37810X() {
        View[] viewArr = this.f5107L;
        if (viewArr == null || viewArr.length != this.f5105J) {
            this.f5107L = new View[this.f5105J];
        }
    }

    /* renamed from: Y */
    public int m37809Y() {
        return this.f5105J;
    }

    /* renamed from: Z */
    public SpanSizeLookup m37808Z() {
        return this.f5110O;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public int mo37110a(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.f5191s == 1) {
            return this.f5105J;
        }
        if (state.m37206a() < 1) {
            return 0;
        }
        return m37804a(recycler, state, state.m37206a() - 1) + 1;
    }

    /* renamed from: aa */
    public final void m37801aa() {
        int i;
        int i2;
        if (m37711Q() == 1) {
            i2 = m37297r() - m37299p();
            i = m37301o();
        } else {
            i2 = m37316h() - m37303n();
            i = m37298q();
        }
        m37795l(i2 - i);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: b */
    public void mo37685b(boolean z) {
        if (!z) {
            super.mo37685b(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: c */
    public void mo37081c(RecyclerView recyclerView, int i, int i2) {
        this.f5110O.m37786b();
        this.f5110O.m37789a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: d */
    public void mo37077d(RecyclerView recyclerView) {
        this.f5110O.m37786b();
        this.f5110O.m37789a();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: e */
    public void mo31595e(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (state.m37201d()) {
            m37812V();
        }
        super.mo31595e(recycler, state);
        m37811W();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: f */
    public int mo37072f(RecyclerView.State state) {
        if (this.f5112Q) {
            return m37792m(state);
        }
        return super.mo37072f(state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g */
    public void mo37070g(RecyclerView.State state) {
        super.mo37070g(state);
        this.f5104I = false;
    }

    /* renamed from: i */
    public int m37796i(int i, int i2) {
        if (this.f5191s != 1 || !m37710R()) {
            int[] iArr = this.f5106K;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.f5106K;
        int i3 = this.f5105J;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    /* renamed from: l */
    public final void m37795l(int i) {
        this.f5106K = m37802a(this.f5106K, this.f5105J, i);
    }

    /* renamed from: m */
    public void m37793m(int i) {
        if (i != this.f5105J) {
            this.f5104I = true;
            if (i >= 1) {
                this.f5105J = i;
                this.f5110O.m37786b();
                m37291z();
                return;
            }
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i);
        }
    }

    /* renamed from: l */
    public final int m37794l(RecyclerView.State state) {
        int i;
        if (!(m37324e() == 0 || state.m37206a() == 0)) {
            m37722F();
            boolean S = m37709S();
            View b = m37684b(!S, true);
            View a = m37691a(!S, true);
            if (!(b == null || a == null)) {
                int a2 = this.f5110O.m37788a(m37306l(b), this.f5105J);
                int a3 = this.f5110O.m37788a(m37306l(a), this.f5105J);
                int min = Math.min(a2, a3);
                int max = Math.max(a2, a3);
                int a4 = this.f5110O.m37788a(state.m37206a() - 1, this.f5105J) + 1;
                if (this.f5196x) {
                    i = Math.max(0, (a4 - max) - 1);
                } else {
                    i = Math.max(0, min);
                }
                if (!S) {
                    return i;
                }
                return Math.round((i * (Math.abs(this.f5193u.mo37609a(a) - this.f5193u.mo37603d(b)) / ((this.f5110O.m37788a(m37306l(a), this.f5105J) - this.f5110O.m37788a(m37306l(b), this.f5105J)) + 1))) + (this.f5193u.mo37600f() - this.f5193u.mo37603d(b)));
            }
        }
        return 0;
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* renamed from: e */
        public int f5113e = -1;

        /* renamed from: f */
        public int f5114f = 0;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* renamed from: e */
        public int m37791e() {
            return this.f5113e;
        }

        /* renamed from: f */
        public int m37790f() {
            return this.f5114f;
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
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: b */
    public int mo37094b(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.f5191s == 0) {
            return this.f5105J;
        }
        if (state.m37206a() < 1) {
            return 0;
        }
        return m37804a(recycler, state, state.m37206a() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: c */
    public RecyclerView.LayoutParams mo37087c() {
        if (this.f5191s == 0) {
            return new LayoutParams(-2, -1);
        }
        return new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public void mo37109a(RecyclerView.Recycler recycler, RecyclerView.State state, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            super.m37369a(view, accessibilityNodeInfoCompat);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        int a = m37804a(recycler, state, layoutParams2.m37289a());
        if (this.f5191s == 0) {
            accessibilityNodeInfoCompat.m39408b(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m39342a(layoutParams2.m37791e(), layoutParams2.m37790f(), a, 1, false, false));
        } else {
            accessibilityNodeInfoCompat.m39408b(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m39342a(a, 1, layoutParams2.m37791e(), layoutParams2.m37790f(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: e */
    public int mo37074e(RecyclerView.State state) {
        if (this.f5112Q) {
            return m37794l(state);
        }
        return super.mo37074e(state);
    }

    /* renamed from: c */
    public final int m37797c(RecyclerView.Recycler recycler, RecyclerView.State state, int i) {
        if (!state.m37201d()) {
            return this.f5110O.mo31934a(i);
        }
        int i2 = this.f5108M.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int a = recycler.m37272a(i);
        if (a != -1) {
            return this.f5110O.mo31934a(a);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: b */
    public void mo37090b(RecyclerView recyclerView, int i, int i2) {
        this.f5110O.m37786b();
        this.f5110O.m37789a();
    }

    /* renamed from: m */
    public final int m37792m(RecyclerView.State state) {
        if (!(m37324e() == 0 || state.m37206a() == 0)) {
            m37722F();
            View b = m37684b(!m37709S(), true);
            View a = m37691a(!m37709S(), true);
            if (!(b == null || a == null)) {
                if (!m37709S()) {
                    return this.f5110O.m37788a(state.m37206a() - 1, this.f5105J) + 1;
                }
                return (int) (((this.f5193u.mo37609a(a) - this.f5193u.mo37603d(b)) / ((this.f5110O.m37788a(m37306l(a), this.f5105J) - this.f5110O.m37788a(m37306l(b), this.f5105J)) + 1)) * (this.f5110O.m37788a(state.m37206a() - 1, this.f5105J) + 1));
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: b */
    public int mo31596b(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        m37801aa();
        m37810X();
        return super.mo31596b(i, recycler, state);
    }

    public GridLayoutManager(Context context, int i) {
        super(context);
        m37793m(i);
    }

    /* renamed from: b */
    public final void m37798b(RecyclerView.Recycler recycler, RecyclerView.State state, LinearLayoutManager.AnchorInfo anchorInfo, int i) {
        boolean z = i == 1;
        int b = m37799b(recycler, state, anchorInfo.f5200b);
        if (z) {
            while (b > 0) {
                int i2 = anchorInfo.f5200b;
                if (i2 > 0) {
                    anchorInfo.f5200b = i2 - 1;
                    b = m37799b(recycler, state, anchorInfo.f5200b);
                } else {
                    return;
                }
            }
            return;
        }
        int a = state.m37206a() - 1;
        int i3 = anchorInfo.f5200b;
        while (i3 < a) {
            int i4 = i3 + 1;
            int b2 = m37799b(recycler, state, i4);
            if (b2 <= b) {
                break;
            }
            i3 = i4;
            b = b2;
        }
        anchorInfo.f5200b = i3;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: c */
    public int mo37083c(RecyclerView.State state) {
        if (this.f5112Q) {
            return m37792m(state);
        }
        return super.mo37083c(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public void mo37104a(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.f5110O.m37786b();
        this.f5110O.m37789a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public void mo37105a(RecyclerView recyclerView, int i, int i2, int i3) {
        this.f5110O.m37786b();
        this.f5110O.m37789a();
    }

    public GridLayoutManager(Context context, int i, int i2, boolean z) {
        super(context, i2, z);
        m37793m(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public RecyclerView.LayoutParams mo37124a(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public RecyclerView.LayoutParams mo37117a(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    /* renamed from: b */
    public final int m37799b(RecyclerView.Recycler recycler, RecyclerView.State state, int i) {
        if (!state.m37201d()) {
            return this.f5110O.m37785b(i, this.f5105J);
        }
        int i2 = this.f5109N.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int a = recycler.m37272a(i);
        if (a != -1) {
            return this.f5110O.m37785b(a, this.f5105J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public boolean mo37114a(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* renamed from: a */
    public void m37805a(SpanSizeLookup spanSizeLookup) {
        this.f5110O = spanSizeLookup;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public void mo37123a(Rect rect, int i, int i2) {
        int i3;
        int i4;
        if (this.f5106K == null) {
            super.mo37123a(rect, i, i2);
        }
        int o = m37301o() + m37299p();
        int q = m37298q() + m37303n();
        if (this.f5191s == 1) {
            i4 = RecyclerView.LayoutManager.m37385a(i2, rect.height() + q, m37307l());
            int[] iArr = this.f5106K;
            i3 = RecyclerView.LayoutManager.m37385a(i, iArr[iArr.length - 1] + o, m37305m());
        } else {
            i3 = RecyclerView.LayoutManager.m37385a(i, rect.width() + o, m37305m());
            int[] iArr2 = this.f5106K;
            i4 = RecyclerView.LayoutManager.m37385a(i2, iArr2[iArr2.length - 1] + q, m37307l());
        }
        m37338c(i3, i4);
    }

    /* renamed from: b */
    public final void m37800b(View view, int i, boolean z) {
        int i2;
        int i3;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect = layoutParams.f5378b;
        int i4 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        int i5 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        int i6 = m37796i(layoutParams.f5113e, layoutParams.f5114f);
        if (this.f5191s == 1) {
            i2 = RecyclerView.LayoutManager.m37384a(i6, i, i5, ((ViewGroup.MarginLayoutParams) layoutParams).width, false);
            i3 = RecyclerView.LayoutManager.m37384a(this.f5193u.mo37598g(), m37313i(), i4, ((ViewGroup.MarginLayoutParams) layoutParams).height, true);
        } else {
            i3 = RecyclerView.LayoutManager.m37384a(i6, i, i4, ((ViewGroup.MarginLayoutParams) layoutParams).height, false);
            i2 = RecyclerView.LayoutManager.m37384a(this.f5193u.mo37598g(), m37296s(), i5, ((ViewGroup.MarginLayoutParams) layoutParams).width, true);
        }
        m37806a(view, i2, i3, z);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: b */
    public int mo37092b(RecyclerView.State state) {
        if (this.f5112Q) {
            return m37794l(state);
        }
        return super.mo37092b(state);
    }

    /* renamed from: a */
    public static int[] m37802a(int[] iArr, int i, int i2) {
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

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: a */
    public void mo37696a(RecyclerView.Recycler recycler, RecyclerView.State state, LinearLayoutManager.AnchorInfo anchorInfo, int i) {
        super.mo37696a(recycler, state, anchorInfo, i);
        m37801aa();
        if (state.m37206a() > 0 && !state.m37201d()) {
            m37798b(recycler, state, anchorInfo, i);
        }
        m37810X();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    public int mo31597a(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        m37801aa();
        m37810X();
        return super.mo31597a(i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: a */
    public View mo37698a(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2, int i3) {
        m37722F();
        int f = this.f5193u.mo37600f();
        int b = this.f5193u.mo37608b();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View d = m37330d(i);
            int l = m37306l(d);
            if (l >= 0 && l < i3 && m37799b(recycler, state, l) == 0) {
                if (((RecyclerView.LayoutParams) d.getLayoutParams()).m37287c()) {
                    if (view2 == null) {
                        view2 = d;
                    }
                } else if (this.f5193u.mo37603d(d) < b && this.f5193u.mo37609a(d) >= f) {
                    return d;
                } else {
                    if (view == null) {
                        view = d;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    /* renamed from: a */
    public final int m37804a(RecyclerView.Recycler recycler, RecyclerView.State state, int i) {
        if (!state.m37201d()) {
            return this.f5110O.m37788a(i, this.f5105J);
        }
        int a = recycler.m37272a(i);
        if (a != -1) {
            return this.f5110O.m37788a(a, this.f5105J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: a */
    public void mo37693a(RecyclerView.State state, LinearLayoutManager.LayoutState layoutState, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        int i = this.f5105J;
        for (int i2 = 0; i2 < this.f5105J && layoutState.m37658a(state) && i > 0; i2++) {
            int i3 = layoutState.f5211d;
            layoutPrefetchRegistry.mo37290a(i3, Math.max(0, layoutState.f5214g));
            i -= this.f5110O.mo31934a(i3);
            layoutState.f5211d += layoutState.f5212e;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a0, code lost:
        r22.f5205b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a2, code lost:
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v28 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo37695a(androidx.recyclerview.widget.RecyclerView.Recycler r19, androidx.recyclerview.widget.RecyclerView.State r20, androidx.recyclerview.widget.LinearLayoutManager.LayoutState r21, androidx.recyclerview.widget.LinearLayoutManager.LayoutChunkResult r22) {
        /*
            Method dump skipped, instructions count: 572
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.mo37695a(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State, androidx.recyclerview.widget.LinearLayoutManager$LayoutState, androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult):void");
    }

    /* renamed from: a */
    public final void m37807a(float f, int i) {
        m37795l(Math.max(Math.round(f * this.f5105J), i));
    }

    /* renamed from: a */
    public final void m37806a(View view, int i, int i2, boolean z) {
        boolean z2;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (z) {
            z2 = m37344b(view, i, i2, layoutParams);
        } else {
            z2 = m37374a(view, i, i2, layoutParams);
        }
        if (z2) {
            view.measure(i, i2);
        }
    }

    /* renamed from: a */
    public final void m37803a(RecyclerView.Recycler recycler, RecyclerView.State state, int i, boolean z) {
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
            View view = this.f5107L[i3];
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            layoutParams.f5114f = m37797c(recycler, state, m37306l(view));
            layoutParams.f5113e = i4;
            i4 += layoutParams.f5114f;
            i3 += i2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d7, code lost:
        if (r13 == (r2 > r8)) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00f7, code lost:
        if (r13 == r11) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0105  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View mo37120a(android.view.View r24, int r25, androidx.recyclerview.widget.RecyclerView.Recycler r26, androidx.recyclerview.widget.RecyclerView.State r27) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.mo37120a(android.view.View, int, androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):android.view.View");
    }
}
