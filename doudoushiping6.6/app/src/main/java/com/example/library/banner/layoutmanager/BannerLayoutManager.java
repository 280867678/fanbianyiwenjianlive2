package com.example.library.banner.layoutmanager;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.p022v7.widget.OrientationHelper;
import android.support.p022v7.widget.RecyclerView;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class BannerLayoutManager extends RecyclerView.LayoutManager {

    /* renamed from: a */
    public static final int f13447a = -1;

    /* renamed from: b */
    public static final int f13448b = 0;

    /* renamed from: c */
    public static final int f13449c = 1;

    /* renamed from: d */
    protected static final int f13450d = Integer.MAX_VALUE;

    /* renamed from: n */
    private static final int f13451n = -1;

    /* renamed from: o */
    private static final int f13452o = 0;

    /* renamed from: p */
    private static final int f13453p = 1;

    /* renamed from: A */
    private int f13454A;

    /* renamed from: B */
    private int f13455B;

    /* renamed from: C */
    private Interpolator f13456C;

    /* renamed from: D */
    private int f13457D;

    /* renamed from: E */
    private View f13458E;

    /* renamed from: F */
    private int f13459F;

    /* renamed from: G */
    private float f13460G;

    /* renamed from: H */
    private float f13461H;

    /* renamed from: e */
    protected int f13462e;

    /* renamed from: f */
    protected int f13463f;

    /* renamed from: g */
    int f13464g;

    /* renamed from: h */
    protected int f13465h;

    /* renamed from: i */
    protected int f13466i;

    /* renamed from: j */
    protected float f13467j;

    /* renamed from: k */
    protected OrientationHelper f13468k;

    /* renamed from: l */
    protected float f13469l;

    /* renamed from: m */
    AbstractC4638a f13470m;

    /* renamed from: q */
    private SparseArray<View> f13471q;

    /* renamed from: r */
    private boolean f13472r;

    /* renamed from: s */
    private boolean f13473s;

    /* renamed from: t */
    private boolean f13474t;

    /* renamed from: u */
    private int f13475u;

    /* renamed from: v */
    private SavedState f13476v;

    /* renamed from: w */
    private boolean f13477w;

    /* renamed from: x */
    private boolean f13478x;

    /* renamed from: y */
    private boolean f13479y;

    /* renamed from: z */
    private int f13480z;

    /* renamed from: com.example.library.banner.layoutmanager.BannerLayoutManager$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4638a {
        /* renamed from: a */
        void m55255a(int i);

        /* renamed from: b */
        void m55254b(int i);
    }

    /* renamed from: b */
    protected float m55296b(View view, float f) {
        return 0.0f;
    }

    /* renamed from: i */
    protected void m55275i() {
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public float m55308a() {
        float f = this.f13461H;
        if (f == 0.0f) {
            return Float.MAX_VALUE;
        }
        return 1.0f / f;
    }

    /* renamed from: b */
    protected float m55299b() {
        return (this.f13462e * (((this.f13460G - 1.0f) / 2.0f) + 1.0f)) + this.f13459F;
    }

    /* renamed from: a */
    public void m55306a(int i) {
        this.f13459F = i;
    }

    /* renamed from: a */
    public void m55307a(float f) {
        this.f13460G = f;
    }

    /* renamed from: b */
    public void m55298b(float f) {
        assertNotInLayoutOrScroll(null);
        if (this.f13461H != f) {
            this.f13461H = f;
        }
    }

    /* renamed from: a */
    protected void m55302a(View view, float f) {
        float c = m55293c(f + this.f13465h);
        view.setScaleX(c);
        view.setScaleY(c);
    }

    /* renamed from: c */
    private float m55293c(float f) {
        float abs = Math.abs(f - ((this.f13468k.getTotalSpace() - this.f13462e) / 2.0f));
        int i = this.f13462e;
        float f2 = 0.0f;
        if (i - abs > 0.0f) {
            f2 = i - abs;
        }
        return (((this.f13460G - 1.0f) / this.f13462e) * f2) + 1.0f;
    }

    public BannerLayoutManager(Context context) {
        this(context, 0, false);
    }

    public BannerLayoutManager(Context context, int i) {
        this(context, i, false);
    }

    public BannerLayoutManager(Context context, int i, boolean z) {
        this.f13471q = new SparseArray<>();
        this.f13472r = false;
        this.f13473s = false;
        this.f13474t = true;
        this.f13475u = -1;
        this.f13476v = null;
        this.f13478x = true;
        this.f13455B = -1;
        this.f13457D = Integer.MAX_VALUE;
        this.f13459F = 20;
        this.f13460G = 1.2f;
        this.f13461H = 1.0f;
        m55281e(true);
        m55292c(3);
        m55297b(i);
        m55295b(z);
        setAutoMeasureEnabled(true);
        setItemPrefetchEnabled(false);
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    /* renamed from: c */
    public boolean m55294c() {
        return this.f13477w;
    }

    /* renamed from: a */
    public void m55300a(boolean z) {
        this.f13477w = z;
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        if (this.f13477w) {
            removeAndRecycleAllViews(recycler);
            recycler.clear();
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        SavedState savedState = this.f13476v;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        savedState2.f13481a = this.f13475u;
        savedState2.f13482b = this.f13467j;
        savedState2.f13483c = this.f13473s;
        return savedState2;
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f13476v = new SavedState((SavedState) parcelable);
            requestLayout();
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return this.f13464g == 0;
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return this.f13464g == 1;
    }

    /* renamed from: d */
    public int m55289d() {
        return this.f13464g;
    }

    /* renamed from: b */
    public void m55297b(int i) {
        if (i == 0 || i == 1) {
            assertNotInLayoutOrScroll(null);
            if (i != this.f13464g) {
                this.f13464g = i;
                this.f13468k = null;
                this.f13457D = Integer.MAX_VALUE;
                removeAllViews();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("invalid orientation:" + i);
    }

    /* renamed from: e */
    public int m55284e() {
        return this.f13455B;
    }

    /* renamed from: c */
    public void m55292c(int i) {
        assertNotInLayoutOrScroll(null);
        if (this.f13455B != i) {
            this.f13455B = i;
            removeAllViews();
        }
    }

    /* renamed from: t */
    private void m55264t() {
        if (this.f13464g == 0 && getLayoutDirection() == 1) {
            this.f13472r = !this.f13472r;
        }
    }

    /* renamed from: f */
    public boolean m55280f() {
        return this.f13472r;
    }

    /* renamed from: b */
    public void m55295b(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (z != this.f13472r) {
            this.f13472r = z;
            removeAllViews();
        }
    }

    /* renamed from: a */
    public void m55301a(Interpolator interpolator) {
        this.f13456C = interpolator;
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        int d = m55287d(i);
        if (this.f13464g == 1) {
            recyclerView.smoothScrollBy(0, d, this.f13456C);
        } else {
            recyclerView.smoothScrollBy(d, 0, this.f13456C);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        float f;
        float f2;
        if (this.f13478x || (i >= 0 && i < getItemCount())) {
            this.f13475u = i;
            if (this.f13473s) {
                f = i;
                f2 = -this.f13469l;
            } else {
                f = i;
                f2 = this.f13469l;
            }
            this.f13467j = f * f2;
            requestLayout();
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        float f;
        float f2;
        if (state.getItemCount() == 0) {
            removeAndRecycleAllViews(recycler);
            this.f13467j = 0.0f;
            return;
        }
        m55276h();
        m55264t();
        View viewForPosition = recycler.getViewForPosition(0);
        measureChildWithMargins(viewForPosition, 0, 0);
        this.f13462e = this.f13468k.getDecoratedMeasurement(viewForPosition);
        this.f13463f = this.f13468k.getDecoratedMeasurementInOther(viewForPosition);
        this.f13465h = (this.f13468k.getTotalSpace() - this.f13462e) / 2;
        if (this.f13457D == Integer.MAX_VALUE) {
            this.f13466i = (m55278g() - this.f13463f) / 2;
        } else {
            this.f13466i = (m55278g() - this.f13463f) - this.f13457D;
        }
        this.f13469l = m55299b();
        m55275i();
        this.f13480z = ((int) Math.abs(m55271m() / this.f13469l)) + 1;
        this.f13454A = ((int) Math.abs(m55272l() / this.f13469l)) + 1;
        SavedState savedState = this.f13476v;
        if (savedState != null) {
            this.f13473s = savedState.f13483c;
            this.f13475u = this.f13476v.f13481a;
            this.f13467j = this.f13476v.f13482b;
        }
        int i = this.f13475u;
        if (i != -1) {
            if (this.f13473s) {
                f = i;
                f2 = -this.f13469l;
            } else {
                f = i;
                f2 = this.f13469l;
            }
            this.f13467j = f * f2;
        }
        detachAndScrapAttachedViews(recycler);
        m55304a(recycler);
    }

    /* renamed from: g */
    public int m55278g() {
        int width;
        int paddingRight;
        if (this.f13464g == 0) {
            width = getHeight() - getPaddingTop();
            paddingRight = getPaddingBottom();
        } else {
            width = getWidth() - getPaddingLeft();
            paddingRight = getPaddingRight();
        }
        return width - paddingRight;
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.f13476v = null;
        this.f13475u = -1;
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public boolean onAddFocusables(RecyclerView recyclerView, ArrayList<View> arrayList, int i, int i2) {
        int n = m55270n();
        View findViewByPosition = findViewByPosition(n);
        if (findViewByPosition == null) {
            return true;
        }
        if (recyclerView.hasFocus()) {
            int f = m55279f(i);
            if (f != -1) {
                recyclerView.smoothScrollToPosition(f == 1 ? n - 1 : n + 1);
            }
        } else {
            findViewByPosition.addFocusables(arrayList, i, i2);
        }
        return true;
    }

    /* renamed from: f */
    private int m55279f(int i) {
        if (this.f13464g == 1) {
            if (i == 33) {
                return !this.f13473s ? 1 : 0;
            }
            if (i == 130) {
                return this.f13473s ? 1 : 0;
            }
            return -1;
        } else if (i == 17) {
            return !this.f13473s ? 1 : 0;
        } else {
            if (i == 66) {
                return this.f13473s ? 1 : 0;
            }
            return -1;
        }
    }

    /* renamed from: h */
    void m55276h() {
        if (this.f13468k == null) {
            this.f13468k = OrientationHelper.createOrientationHelper(this, this.f13464g);
        }
    }

    /* renamed from: g */
    private float m55277g(int i) {
        float f;
        float f2;
        if (this.f13473s) {
            f = i;
            f2 = -this.f13469l;
        } else {
            f = i;
            f2 = this.f13469l;
        }
        return f * f2;
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
        this.f13467j = 0.0f;
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        return m55263u();
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return m55263u();
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.State state) {
        return m55262v();
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return m55262v();
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        return m55261w();
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return m55261w();
    }

    /* renamed from: u */
    private int m55263u() {
        if (getChildCount() == 0) {
            return 0;
        }
        if (!this.f13474t) {
            return !this.f13473s ? m55270n() : (getItemCount() - m55270n()) - 1;
        }
        float z = m55258z();
        return !this.f13473s ? (int) z : (int) (((getItemCount() - 1) * this.f13469l) + z);
    }

    /* renamed from: v */
    private int m55262v() {
        if (getChildCount() == 0) {
            return 0;
        }
        if (!this.f13474t) {
            return 1;
        }
        return (int) this.f13469l;
    }

    /* renamed from: w */
    private int m55261w() {
        if (getChildCount() == 0) {
            return 0;
        }
        if (!this.f13474t) {
            return getItemCount();
        }
        return (int) (getItemCount() * this.f13469l);
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.f13464g == 1) {
            return 0;
        }
        return m55305a(i, recycler, state);
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.f13464g == 0) {
            return 0;
        }
        return m55305a(i, recycler, state);
    }

    /* renamed from: a */
    private int m55305a(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        m55276h();
        float f = i;
        float a = f / m55308a();
        if (Math.abs(a) < 1.0E-8f) {
            return 0;
        }
        float f2 = this.f13467j + a;
        if (!this.f13478x && f2 < m55273k()) {
            i = (int) (f - ((f2 - m55273k()) * m55308a()));
        } else if (!this.f13478x && f2 > m55274j()) {
            i = (int) ((m55274j() - this.f13467j) * m55308a());
        }
        this.f13467j += i / m55308a();
        m55304a(recycler);
        return i;
    }

    /* renamed from: a */
    private void m55304a(RecyclerView.Recycler recycler) {
        int i;
        int i2;
        detachAndScrapAttachedViews(recycler);
        this.f13471q.clear();
        int itemCount = getItemCount();
        if (itemCount != 0) {
            int y = this.f13473s ? -m55259y() : m55259y();
            int i3 = y - this.f13480z;
            int i4 = this.f13454A + y;
            if (m55260x()) {
                if (this.f13455B % 2 == 0) {
                    i2 = this.f13455B / 2;
                    i3 = (y - i2) + 1;
                } else {
                    i2 = (this.f13455B - 1) / 2;
                    i3 = y - i2;
                }
                i4 = i2 + y + 1;
            }
            if (!this.f13478x) {
                if (i3 < 0) {
                    if (m55260x()) {
                        i4 = this.f13455B;
                    }
                    i3 = 0;
                }
                if (i4 > itemCount) {
                    i4 = itemCount;
                }
            }
            float f = Float.MIN_VALUE;
            while (i3 < i4) {
                if (m55260x() || !m55288d(m55277g(i3) - this.f13467j)) {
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
                    m55303a(viewForPosition);
                    float g = m55277g(i3) - this.f13467j;
                    m55282e(viewForPosition, g);
                    float b = this.f13479y ? m55296b(viewForPosition, g) : i;
                    if (b > f) {
                        addView(viewForPosition);
                    } else {
                        addView(viewForPosition, 0);
                    }
                    if (i3 == y) {
                        this.f13458E = viewForPosition;
                    }
                    this.f13471q.put(i3, viewForPosition);
                    f = b;
                }
                i3++;
            }
            this.f13458E.requestFocus();
        }
    }

    /* renamed from: x */
    private boolean m55260x() {
        return this.f13455B != -1;
    }

    /* renamed from: d */
    private boolean m55288d(float f) {
        return f > m55272l() || f < m55271m();
    }

    /* renamed from: a */
    private void m55303a(View view) {
        view.setRotation(0.0f);
        view.setRotationY(0.0f);
        view.setRotationX(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setAlpha(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public float m55274j() {
        if (!this.f13473s) {
            return (getItemCount() - 1) * this.f13469l;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public float m55273k() {
        if (!this.f13473s) {
            return 0.0f;
        }
        return (-(getItemCount() - 1)) * this.f13469l;
    }

    /* renamed from: e */
    private void m55282e(View view, float f) {
        int c = m55291c(view, f);
        int d = m55286d(view, f);
        if (this.f13464g == 1) {
            int i = this.f13466i;
            int i2 = this.f13465h;
            layoutDecorated(view, i + c, i2 + d, i + c + this.f13463f, i2 + d + this.f13462e);
        } else {
            int i3 = this.f13465h;
            int i4 = this.f13466i;
            layoutDecorated(view, i3 + c, i4 + d, i3 + c + this.f13462e, i4 + d + this.f13463f);
        }
        m55302a(view, f);
    }

    /* renamed from: c */
    protected int m55291c(View view, float f) {
        if (this.f13464g == 1) {
            return 0;
        }
        return (int) f;
    }

    /* renamed from: d */
    protected int m55286d(View view, float f) {
        if (this.f13464g == 1) {
            return (int) f;
        }
        return 0;
    }

    /* renamed from: l */
    protected float m55272l() {
        return this.f13468k.getTotalSpace() - this.f13465h;
    }

    /* renamed from: m */
    protected float m55271m() {
        return ((-this.f13462e) - this.f13468k.getStartAfterPadding()) - this.f13465h;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m55270n() {
        /*
            r4 = this;
            int r0 = r4.getItemCount()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            int r0 = r4.m55259y()
            boolean r2 = r4.f13478x
            if (r2 != 0) goto L15
            int r0 = java.lang.Math.abs(r0)
            return r0
        L15:
            boolean r2 = r4.f13473s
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
        throw new UnsupportedOperationException("Method not decompiled: com.example.library.banner.layoutmanager.BannerLayoutManager.m55270n():int");
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public View findViewByPosition(int i) {
        int itemCount = getItemCount();
        if (itemCount == 0) {
            return null;
        }
        for (int i2 = 0; i2 < this.f13471q.size(); i2++) {
            int keyAt = this.f13471q.keyAt(i2);
            if (keyAt < 0) {
                int i3 = keyAt % itemCount;
                if (i3 == 0) {
                    i3 = -itemCount;
                }
                if (i3 + itemCount == i) {
                    return this.f13471q.valueAt(i2);
                }
            } else if (i == keyAt % itemCount) {
                return this.f13471q.valueAt(i2);
            }
        }
        return null;
    }

    /* renamed from: y */
    private int m55259y() {
        return Math.round(this.f13467j / this.f13469l);
    }

    /* renamed from: z */
    private float m55258z() {
        if (this.f13473s) {
            if (!this.f13478x) {
                return this.f13467j;
            }
            float f = this.f13467j;
            if (f <= 0.0f) {
                return f % (this.f13469l * getItemCount());
            }
            float f2 = this.f13469l;
            return (getItemCount() * (-f2)) + (this.f13467j % (f2 * getItemCount()));
        } else if (!this.f13478x) {
            return this.f13467j;
        } else {
            float f3 = this.f13467j;
            if (f3 >= 0.0f) {
                return f3 % (this.f13469l * getItemCount());
            }
            float f4 = this.f13469l;
            return (getItemCount() * f4) + (this.f13467j % (f4 * getItemCount()));
        }
    }

    /* renamed from: o */
    public int m55269o() {
        float n;
        float a;
        if (this.f13478x) {
            n = (m55259y() * this.f13469l) - this.f13467j;
            a = m55308a();
        } else {
            n = (m55270n() * (!this.f13473s ? this.f13469l : -this.f13469l)) - this.f13467j;
            a = m55308a();
        }
        return (int) (n * a);
    }

    /* renamed from: d */
    public int m55287d(int i) {
        float f;
        float a;
        if (this.f13478x) {
            f = ((m55259y() + (!this.f13473s ? i - m55270n() : m55270n() - i)) * this.f13469l) - this.f13467j;
            a = m55308a();
        } else {
            f = (i * (!this.f13473s ? this.f13469l : -this.f13469l)) - this.f13467j;
            a = m55308a();
        }
        return (int) (f * a);
    }

    public void setOnPageChangeListener(AbstractC4638a aVar) {
        this.f13470m = aVar;
    }

    /* renamed from: c */
    public void m55290c(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (z != this.f13478x) {
            this.f13478x = z;
            requestLayout();
        }
    }

    /* renamed from: p */
    public boolean m55268p() {
        return this.f13478x;
    }

    /* renamed from: q */
    public int m55267q() {
        int i = this.f13457D;
        return i == Integer.MAX_VALUE ? (m55278g() - this.f13463f) / 2 : i;
    }

    /* renamed from: e */
    public void m55283e(int i) {
        assertNotInLayoutOrScroll(null);
        if (this.f13457D != i) {
            this.f13457D = i;
            removeAllViews();
        }
    }

    /* renamed from: d */
    public void m55285d(boolean z) {
        this.f13474t = z;
    }

    /* renamed from: e */
    public void m55281e(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (this.f13479y != z) {
            this.f13479y = z;
            requestLayout();
        }
    }

    /* renamed from: r */
    public boolean m55266r() {
        return this.f13479y;
    }

    /* renamed from: s */
    public boolean m55265s() {
        return this.f13474t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.example.library.banner.layoutmanager.BannerLayoutManager.SavedState.1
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
        int f13481a;

        /* renamed from: b */
        float f13482b;

        /* renamed from: c */
        boolean f13483c;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f13481a = parcel.readInt();
            this.f13482b = parcel.readFloat();
            this.f13483c = parcel.readInt() != 1 ? false : true;
        }

        public SavedState(SavedState savedState) {
            this.f13481a = savedState.f13481a;
            this.f13482b = savedState.f13482b;
            this.f13483c = savedState.f13483c;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f13481a);
            parcel.writeFloat(this.f13482b);
            parcel.writeInt(this.f13483c ? 1 : 0);
        }
    }
}
