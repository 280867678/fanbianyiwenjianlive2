package com.one.cucumber.widget.rank;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.Interpolator;
import com.zhihu.matisse.internal.p455a.C17393g;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public abstract class ViewPagerLayoutManager extends LinearLayoutManager {

    /* renamed from: a */
    public static final int f37971a = -1;

    /* renamed from: b */
    public static final int f37972b = 0;

    /* renamed from: c */
    public static final int f37973c = 1;

    /* renamed from: d */
    protected static final int f37974d = Integer.MAX_VALUE;

    /* renamed from: o */
    private static final int f37975o = -1;

    /* renamed from: p */
    private static final int f37976p = 0;

    /* renamed from: q */
    private static final int f37977q = 1;

    /* renamed from: A */
    private boolean f37978A;

    /* renamed from: B */
    private int f37979B;

    /* renamed from: C */
    private int f37980C;

    /* renamed from: D */
    private int f37981D;

    /* renamed from: E */
    private Interpolator f37982E;

    /* renamed from: F */
    private int f37983F;

    /* renamed from: G */
    private AbstractC11102b f37984G;

    /* renamed from: e */
    protected int f37985e;

    /* renamed from: f */
    protected int f37986f;

    /* renamed from: g */
    int f37987g;

    /* renamed from: h */
    protected int f37988h;

    /* renamed from: i */
    protected int f37989i;

    /* renamed from: j */
    protected float f37990j;

    /* renamed from: k */
    protected AbstractC11103a f37991k;

    /* renamed from: l */
    protected float f37992l;

    /* renamed from: m */
    AbstractC11101a f37993m;

    /* renamed from: n */
    protected View f37994n;

    /* renamed from: r */
    private final Context f37995r;

    /* renamed from: s */
    private SparseArray<View> f37996s;

    /* renamed from: t */
    private boolean f37997t;

    /* renamed from: u */
    private boolean f37998u;

    /* renamed from: v */
    private boolean f37999v;

    /* renamed from: w */
    private int f38000w;

    /* renamed from: x */
    private SavedState f38001x;

    /* renamed from: y */
    private boolean f38002y;

    /* renamed from: z */
    private boolean f38003z;

    /* renamed from: com.one.cucumber.widget.rank.ViewPagerLayoutManager$a */
    /* loaded from: classes4.dex */
    public interface AbstractC11101a {
        /* renamed from: a */
        void m34642a(int i);

        /* renamed from: b */
        void m34641b(int i);
    }

    /* renamed from: com.one.cucumber.widget.rank.ViewPagerLayoutManager$b */
    /* loaded from: classes4.dex */
    public interface AbstractC11102b {
        void onScroll(int i, float f);
    }

    /* renamed from: a */
    protected abstract void mo34679a(View view, float f);

    /* renamed from: b */
    protected float mo34672b(View view, float f) {
        return 0.0f;
    }

    /* renamed from: d */
    protected abstract float mo34667d();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public float mo34663e() {
        return 1.0f;
    }

    /* renamed from: k */
    protected void m34656k() {
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return null;
    }

    public ViewPagerLayoutManager(Context context) {
        this(context, 0, false);
    }

    public ViewPagerLayoutManager(Context context, int i, boolean z) {
        super(context);
        this.f37996s = new SparseArray<>();
        this.f37997t = false;
        this.f37998u = false;
        this.f37999v = true;
        this.f38000w = -1;
        this.f38001x = null;
        this.f38003z = false;
        this.f37981D = -1;
        this.f37983F = Integer.MAX_VALUE;
        this.f37995r = context;
        setOrientation(i);
        setReverseLayout(z);
        setAutoMeasureEnabled(true);
        setItemPrefetchEnabled(false);
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager
    public boolean getRecycleChildrenOnDetach() {
        return this.f38002y;
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager
    public void setRecycleChildrenOnDetach(boolean z) {
        this.f38002y = z;
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        if (this.f38002y) {
            removeAndRecycleAllViews(recycler);
            recycler.clear();
        }
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        SavedState savedState = this.f38001x;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        savedState2.f38004a = this.f38000w;
        savedState2.f38005b = this.f37990j;
        savedState2.f38006c = this.f37998u;
        return savedState2;
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f38001x = new SavedState((SavedState) parcelable);
            requestLayout();
        }
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return this.f37987g == 0;
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return this.f37987g == 1;
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager
    public int getOrientation() {
        return this.f37987g;
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager
    public void setOrientation(int i) {
        if (i == 0 || i == 1) {
            assertNotInLayoutOrScroll(null);
            if (i != this.f37987g) {
                this.f37987g = i;
                this.f37991k = null;
                this.f37983F = Integer.MAX_VALUE;
                removeAllViews();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("invalid orientation:" + i);
    }

    /* renamed from: j */
    public int m34657j() {
        return this.f37981D;
    }

    /* renamed from: b */
    public void m34674b(int i) {
        assertNotInLayoutOrScroll(null);
        if (this.f37981D != i) {
            this.f37981D = i;
            removeAllViews();
        }
    }

    /* renamed from: a */
    private void m34686a() {
        if (this.f37987g == 1 || !isLayoutRTL()) {
            this.f37998u = this.f37997t;
        } else {
            this.f37998u = !this.f37997t;
        }
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager
    public boolean getReverseLayout() {
        return this.f37997t;
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager
    public void setReverseLayout(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (z != this.f37997t) {
            this.f37997t = z;
            removeAllViews();
        }
    }

    /* renamed from: a */
    public void m34678a(Interpolator interpolator) {
        this.f37982E = interpolator;
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        int i2;
        int i3;
        if (this.f38003z) {
            int p = m34651p();
            int itemCount = getItemCount();
            if (i < p) {
                int i4 = p - i;
                int i5 = (itemCount - p) + i;
                i3 = i4 < i5 ? p - i4 : p + i5;
            } else {
                int i6 = i - p;
                int i7 = (itemCount + p) - i;
                i3 = i6 < i7 ? p + i6 : p - i7;
            }
            i2 = m34670c(i3);
        } else {
            i2 = m34670c(i);
        }
        if (this.f37987g == 1) {
            recyclerView.smoothScrollBy(0, i2, this.f37982E);
        } else {
            recyclerView.smoothScrollBy(i2, 0, this.f37982E);
        }
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        float f;
        float f2;
        if (state.getItemCount() == 0) {
            removeAndRecycleAllViews(recycler);
            this.f37990j = 0.0f;
            return;
        }
        ensureLayoutState();
        m34686a();
        View a = m34681a(recycler, state, 0);
        if (a == null) {
            removeAndRecycleAllViews(recycler);
            this.f37990j = 0.0f;
            return;
        }
        measureChildWithMargins(a, 0, 0);
        this.f37985e = this.f37991k.mo34628e(a);
        this.f37986f = this.f37991k.mo34626f(a);
        this.f37988h = (int) C17393g.m18468a(this.f37995r, 10.0f);
        if (this.f37983F == Integer.MAX_VALUE) {
            this.f37989i = (this.f37991k.mo34625g() - this.f37986f) / 2;
        } else {
            this.f37989i = (this.f37991k.mo34625g() - this.f37986f) - this.f37983F;
        }
        this.f37992l = mo34667d();
        m34656k();
        if (this.f37992l == 0.0f) {
            this.f37979B = 1;
            this.f37980C = 1;
        } else {
            this.f37979B = ((int) Math.abs(m34652o() / this.f37992l)) + 1;
            this.f37980C = ((int) Math.abs(m34653n() / this.f37992l)) + 1;
        }
        SavedState savedState = this.f38001x;
        if (savedState != null) {
            this.f37998u = savedState.f38006c;
            this.f38000w = this.f38001x.f38004a;
            this.f37990j = this.f38001x.f38005b;
        }
        int i = this.f38000w;
        if (i != -1) {
            if (this.f37998u) {
                f = i;
                f2 = -this.f37992l;
            } else {
                f = i;
                f2 = this.f37992l;
            }
            this.f37990j = f * f2;
        }
        m34682a(recycler);
    }

    /* renamed from: a */
    private View m34681a(RecyclerView.Recycler recycler, RecyclerView.State state, int i) {
        if (i >= state.getItemCount() || i < 0) {
            return null;
        }
        try {
            return recycler.getViewForPosition(i);
        } catch (Exception unused) {
            return m34681a(recycler, state, i + 1);
        }
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.f38001x = null;
        this.f38000w = -1;
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public boolean onAddFocusables(RecyclerView recyclerView, ArrayList<View> arrayList, int i, int i2) {
        int p = m34651p();
        View findViewByPosition = findViewByPosition(p);
        if (findViewByPosition == null) {
            return true;
        }
        if (recyclerView.hasFocus()) {
            int a = m34684a(i);
            if (a != -1) {
                C11106b.m34620a(recyclerView, this, a == 1 ? p - 1 : p + 1);
            }
        } else {
            findViewByPosition.addFocusables(arrayList, i, i2);
        }
        return true;
    }

    /* renamed from: a */
    private int m34684a(int i) {
        if (this.f37987g == 1) {
            if (i == 33) {
                return !this.f37998u ? 1 : 0;
            }
            if (i == 130) {
                return this.f37998u ? 1 : 0;
            }
            return -1;
        } else if (i == 17) {
            return !this.f37998u ? 1 : 0;
        } else {
            if (i == 66) {
                return this.f37998u ? 1 : 0;
            }
            return -1;
        }
    }

    void ensureLayoutState() {
        if (this.f37991k == null) {
            this.f37991k = AbstractC11103a.m34638a(this, this.f37987g);
        }
    }

    /* renamed from: e */
    private float m34662e(int i) {
        float f;
        float f2;
        if (this.f37998u) {
            f = i;
            f2 = -this.f37992l;
        } else {
            f = i;
            f2 = this.f37992l;
        }
        return f * f2;
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
        this.f37990j = 0.0f;
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        float f;
        float f2;
        if (this.f38003z || (i >= 0 && i < getItemCount())) {
            this.f38000w = i;
            if (this.f37998u) {
                f = i;
                f2 = -this.f37992l;
            } else {
                f = i;
                f2 = this.f37992l;
            }
            this.f37990j = f * f2;
            requestLayout();
        }
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        return m34676b();
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return m34676b();
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.State state) {
        return m34671c();
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return m34671c();
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        return m34660f();
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return m34660f();
    }

    /* renamed from: b */
    private int m34676b() {
        if (getChildCount() == 0) {
            return 0;
        }
        if (!this.f37999v) {
            return !this.f37998u ? m34651p() : (getItemCount() - m34651p()) - 1;
        }
        float h = m34658h();
        return !this.f37998u ? (int) h : (int) (((getItemCount() - 1) * this.f37992l) + h);
    }

    /* renamed from: c */
    private int m34671c() {
        if (getChildCount() == 0) {
            return 0;
        }
        if (!this.f37999v) {
            return 1;
        }
        return (int) this.f37992l;
    }

    /* renamed from: f */
    private int m34660f() {
        if (getChildCount() == 0) {
            return 0;
        }
        if (!this.f37999v) {
            return getItemCount();
        }
        return (int) (getItemCount() * this.f37992l);
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.f37987g == 1) {
            return 0;
        }
        return m34683a(i, recycler, state);
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.f37987g == 0) {
            return 0;
        }
        return m34683a(i, recycler, state);
    }

    /* renamed from: a */
    private int m34683a(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        ensureLayoutState();
        float f = i;
        float e = f / mo34663e();
        if (Math.abs(e) < 1.0E-8f) {
            return 0;
        }
        float f2 = this.f37990j + e;
        if (!this.f38003z && f2 < m34654m()) {
            i = (int) (f - ((f2 - m34654m()) * mo34663e()));
        } else if (!this.f38003z && f2 > m34655l()) {
            i = (int) ((m34655l() - this.f37990j) * mo34663e());
        }
        this.f37990j += i / mo34663e();
        m34682a(recycler);
        return i;
    }

    /* renamed from: a */
    private void m34682a(RecyclerView.Recycler recycler) {
        int i;
        int i2;
        detachAndScrapAttachedViews(recycler);
        this.f37996s.clear();
        int itemCount = getItemCount();
        if (itemCount != 0) {
            int q = this.f37998u ? -m34650q() : m34650q();
            int i3 = q - this.f37979B;
            int i4 = this.f37980C + q;
            if (m34659g()) {
                if (this.f37981D % 2 == 0) {
                    i2 = this.f37981D / 2;
                    i3 = (q - i2) + 1;
                } else {
                    i2 = (this.f37981D - 1) / 2;
                    i3 = q - i2;
                }
                i4 = i2 + q + 1;
            }
            if (!this.f38003z) {
                if (i3 < 0) {
                    if (m34659g()) {
                        i4 = this.f37981D;
                    }
                    i3 = 0;
                }
                if (i4 > itemCount) {
                    i4 = itemCount;
                }
            }
            float f = Float.MIN_VALUE;
            while (i3 < i4) {
                if (m34659g() || !m34675b(m34662e(i3) - this.f37990j)) {
                    if (i3 >= itemCount) {
                        i = i3 % itemCount;
                    } else if (i3 < 0) {
                        int i5 = (-i3) % itemCount;
                        if (i5 == 0) {
                            i5 = itemCount;
                        }
                        i = itemCount - i5;
                    } else {
                        i = i3;
                    }
                    View viewForPosition = recycler.getViewForPosition(i);
                    measureChildWithMargins(viewForPosition, 0, 0);
                    m34673b(viewForPosition);
                    float e = m34662e(i3) - this.f37990j;
                    m34661e(viewForPosition, e);
                    float b = this.f37978A ? mo34672b(viewForPosition, e) : i;
                    if (b > f) {
                        addView(viewForPosition);
                    } else {
                        addView(viewForPosition, 0);
                    }
                    if (i3 == q) {
                        AbstractC11102b bVar = this.f37984G;
                        if (bVar != null) {
                            bVar.onScroll(m34651p(), m34685a(e));
                        }
                        this.f37994n = viewForPosition;
                    }
                    this.f37996s.put(i3, viewForPosition);
                    f = b;
                }
                i3++;
            }
            View view = this.f37994n;
            if (view != null) {
                view.requestFocus();
            }
        }
    }

    /* renamed from: a */
    public void m34677a(AbstractC11102b bVar) {
        this.f37984G = bVar;
    }

    /* renamed from: a */
    private float m34685a(float f) {
        float abs = Math.abs(f);
        float f2 = this.f37992l;
        float f3 = (((-1.0f) / f2) * abs) + 1.0f;
        if (abs >= f2) {
            return 0.0f;
        }
        return f3;
    }

    /* renamed from: g */
    private boolean m34659g() {
        return this.f37981D != -1;
    }

    /* renamed from: b */
    private boolean m34675b(float f) {
        return f > m34653n() || f < m34652o();
    }

    /* renamed from: b */
    private void m34673b(View view) {
        view.setRotation(0.0f);
        view.setRotationY(0.0f);
        view.setRotationX(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setAlpha(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public float m34655l() {
        if (!this.f37998u) {
            return (getItemCount() - 1) * this.f37992l;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public float m34654m() {
        if (!this.f37998u) {
            return 0.0f;
        }
        return (-(getItemCount() - 1)) * this.f37992l;
    }

    /* renamed from: e */
    private void m34661e(View view, float f) {
        int c = m34669c(view, f);
        int d = m34665d(view, f);
        if (this.f37987g == 1) {
            int i = this.f37989i;
            int i2 = this.f37988h;
            layoutDecorated(view, i + c, i2 + d, i + c + this.f37986f, i2 + d + this.f37985e);
        } else {
            int i3 = this.f37988h;
            int i4 = this.f37989i;
            layoutDecorated(view, i3 + c, i4 + d, i3 + c + this.f37985e, i4 + d + this.f37986f);
        }
        mo34679a(view, f);
    }

    /* renamed from: c */
    protected int m34669c(View view, float f) {
        if (this.f37987g == 1) {
            return 0;
        }
        return (int) f;
    }

    /* renamed from: d */
    protected int m34665d(View view, float f) {
        if (this.f37987g == 1) {
            return (int) f;
        }
        return 0;
    }

    /* renamed from: n */
    protected float m34653n() {
        return this.f37991k.mo34627f() - this.f37988h;
    }

    /* renamed from: o */
    protected float m34652o() {
        return ((-this.f37985e) - this.f37991k.mo34633c()) - this.f37988h;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m34651p() {
        /*
            r4 = this;
            int r0 = r4.getItemCount()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            int r0 = r4.m34650q()
            boolean r2 = r4.f38003z
            if (r2 != 0) goto L15
            int r0 = java.lang.Math.abs(r0)
            return r0
        L15:
            boolean r2 = r4.f37998u
            if (r2 != 0) goto L2c
            if (r0 < 0) goto L21
            int r2 = r4.getItemCount()
            int r0 = r0 % r2
            goto L40
        L21:
            int r2 = r4.getItemCount()
            int r3 = r4.getItemCount()
            int r0 = r0 % r3
            int r2 = r2 + r0
            goto L38
        L2c:
            if (r0 <= 0) goto L3a
            int r2 = r4.getItemCount()
            int r3 = r4.getItemCount()
            int r0 = r0 % r3
            int r2 = r2 - r0
        L38:
            r0 = r2
            goto L40
        L3a:
            int r0 = -r0
            int r2 = r4.getItemCount()
            int r0 = r0 % r2
        L40:
            int r2 = r4.getItemCount()
            if (r0 != r2) goto L47
            r0 = 0
        L47:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.widget.rank.ViewPagerLayoutManager.m34651p():int");
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public View findViewByPosition(int i) {
        int itemCount = getItemCount();
        if (itemCount == 0) {
            return null;
        }
        for (int i2 = 0; i2 < this.f37996s.size(); i2++) {
            int keyAt = this.f37996s.keyAt(i2);
            if (keyAt < 0) {
                int i3 = keyAt % itemCount;
                if (i3 == 0) {
                    i3 = -itemCount;
                }
                if (i3 + itemCount == i) {
                    return this.f37996s.valueAt(i2);
                }
            } else if (i == keyAt % itemCount) {
                return this.f37996s.valueAt(i2);
            }
        }
        return null;
    }

    /* renamed from: a */
    public int m34680a(View view) {
        for (int i = 0; i < this.f37996s.size(); i++) {
            int keyAt = this.f37996s.keyAt(i);
            if (this.f37996s.get(keyAt) == view) {
                return keyAt;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public int m34650q() {
        float f = this.f37992l;
        if (f == 0.0f) {
            return 0;
        }
        return Math.round(this.f37990j / f);
    }

    /* renamed from: h */
    private float m34658h() {
        if (this.f37998u) {
            if (!this.f38003z) {
                return this.f37990j;
            }
            float f = this.f37990j;
            if (f <= 0.0f) {
                return f % (this.f37992l * getItemCount());
            }
            float f2 = this.f37992l;
            return (getItemCount() * (-f2)) + (this.f37990j % (f2 * getItemCount()));
        } else if (!this.f38003z) {
            return this.f37990j;
        } else {
            float f3 = this.f37990j;
            if (f3 >= 0.0f) {
                return f3 % (this.f37992l * getItemCount());
            }
            float f4 = this.f37992l;
            return (getItemCount() * f4) + (this.f37990j % (f4 * getItemCount()));
        }
    }

    /* renamed from: r */
    public int m34649r() {
        float p;
        float e;
        if (this.f38003z) {
            p = (m34650q() * this.f37992l) - this.f37990j;
            e = mo34663e();
        } else {
            p = (m34651p() * (!this.f37998u ? this.f37992l : -this.f37992l)) - this.f37990j;
            e = mo34663e();
        }
        return (int) (p * e);
    }

    /* renamed from: c */
    public int m34670c(int i) {
        float f;
        float e;
        if (this.f38003z) {
            f = ((m34650q() + (!this.f37998u ? i - m34650q() : (-m34650q()) - i)) * this.f37992l) - this.f37990j;
            e = mo34663e();
        } else {
            f = (i * (!this.f37998u ? this.f37992l : -this.f37992l)) - this.f37990j;
            e = mo34663e();
        }
        return (int) (f * e);
    }

    public void setOnPageChangeListener(AbstractC11101a aVar) {
        this.f37993m = aVar;
    }

    /* renamed from: c */
    public void m34668c(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (z != this.f38003z) {
            this.f38003z = z;
            requestLayout();
        }
    }

    /* renamed from: s */
    public boolean m34648s() {
        return this.f38003z;
    }

    /* renamed from: t */
    public int m34647t() {
        int i = this.f37983F;
        return i == Integer.MAX_VALUE ? (this.f37991k.mo34625g() - this.f37986f) / 2 : i;
    }

    /* renamed from: d */
    public void m34666d(int i) {
        assertNotInLayoutOrScroll(null);
        if (this.f37983F != i) {
            this.f37983F = i;
            removeAllViews();
        }
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager
    public void setSmoothScrollbarEnabled(boolean z) {
        this.f37999v = z;
    }

    /* renamed from: d */
    public void m34664d(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (this.f37978A != z) {
            this.f37978A = z;
            requestLayout();
        }
    }

    /* renamed from: u */
    public boolean m34646u() {
        return this.f37978A;
    }

    /* renamed from: v */
    public boolean m34645v() {
        return this.f37999v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.one.cucumber.widget.rank.ViewPagerLayoutManager.SavedState.1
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
        int f38004a;

        /* renamed from: b */
        float f38005b;

        /* renamed from: c */
        boolean f38006c;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f38004a = parcel.readInt();
            this.f38005b = parcel.readFloat();
            this.f38006c = parcel.readInt() != 1 ? false : true;
        }

        public SavedState(SavedState savedState) {
            this.f38004a = savedState.f38004a;
            this.f38005b = savedState.f38005b;
            this.f38006c = savedState.f38006c;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f38004a);
            parcel.writeFloat(this.f38005b);
            parcel.writeInt(this.f38006c ? 1 : 0);
        }
    }
}
