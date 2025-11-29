package com.leochuan;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public abstract class ViewPagerLayoutManager extends LinearLayoutManager {

    /* renamed from: a */
    private static final int f26969a = -1;

    /* renamed from: b */
    private static final int f26970b = 0;

    /* renamed from: c */
    private static final int f26971c = 1;

    /* renamed from: h */
    public static final int f26972h = -1;

    /* renamed from: i */
    public static final int f26973i = 0;

    /* renamed from: j */
    public static final int f26974j = 1;

    /* renamed from: k */
    protected static final int f26975k = Integer.MAX_VALUE;

    /* renamed from: A */
    private int f26976A;

    /* renamed from: B */
    private int f26977B;

    /* renamed from: C */
    private Interpolator f26978C;

    /* renamed from: D */
    private int f26979D;

    /* renamed from: E */
    private View f26980E;

    /* renamed from: d */
    private SparseArray<View> f26981d;

    /* renamed from: e */
    private boolean f26982e;

    /* renamed from: f */
    private boolean f26983f;

    /* renamed from: g */
    private boolean f26984g;

    /* renamed from: l */
    protected int f26985l;

    /* renamed from: m */
    protected int f26986m;

    /* renamed from: n */
    int f26987n;

    /* renamed from: o */
    protected int f26988o;

    /* renamed from: p */
    protected int f26989p;

    /* renamed from: q */
    protected float f26990q;

    /* renamed from: r */
    protected AbstractC4747d f26991r;

    /* renamed from: s */
    protected float f26992s;

    /* renamed from: t */
    AbstractC4743a f26993t;

    /* renamed from: u */
    private int f26994u;

    /* renamed from: v */
    private SavedState f26995v;

    /* renamed from: w */
    private boolean f26996w;

    /* renamed from: x */
    private boolean f26997x;

    /* renamed from: y */
    private boolean f26998y;

    /* renamed from: z */
    private int f26999z;

    /* renamed from: com.leochuan.ViewPagerLayoutManager$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4743a {
        /* renamed from: a */
        void m14243a(int i);

        /* renamed from: b */
        void m14242b(int i);
    }

    /* renamed from: a */
    protected abstract void mo14281a(View view, float f);

    /* renamed from: b */
    protected float mo14273b(View view, float f) {
        return 0.0f;
    }

    /* renamed from: d */
    protected abstract float mo14269d();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public float mo14266e() {
        return 1.0f;
    }

    /* renamed from: k */
    protected void mo14258k() {
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public View onFocusSearchFailed(View view, int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        return null;
    }

    public ViewPagerLayoutManager(Context context) {
        this(context, 0, false);
    }

    public ViewPagerLayoutManager(Context context, int i, boolean z) {
        super(context);
        this.f26981d = new SparseArray<>();
        this.f26982e = false;
        this.f26983f = false;
        this.f26984g = true;
        this.f26994u = -1;
        this.f26995v = null;
        this.f26997x = false;
        this.f26977B = -1;
        this.f26979D = Integer.MAX_VALUE;
        setOrientation(i);
        setReverseLayout(z);
        setAutoMeasureEnabled(true);
        setItemPrefetchEnabled(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public boolean getRecycleChildrenOnDetach() {
        return this.f26996w;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setRecycleChildrenOnDetach(boolean z) {
        this.f26996w = z;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.C0949l lVar) {
        super.onDetachedFromWindow(recyclerView, lVar);
        if (this.f26996w) {
            removeAndRecycleAllViews(lVar);
            lVar.m36696a();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public Parcelable onSaveInstanceState() {
        SavedState savedState = this.f26995v;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        savedState2.f27000a = this.f26994u;
        savedState2.f27001b = this.f26990q;
        savedState2.f27002c = this.f26983f;
        return savedState2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f26995v = new SavedState((SavedState) parcelable);
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public boolean canScrollHorizontally() {
        return this.f26987n == 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public boolean canScrollVertically() {
        return this.f26987n == 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int getOrientation() {
        return this.f26987n;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setOrientation(int i) {
        if (i == 0 || i == 1) {
            assertNotInLayoutOrScroll(null);
            if (i != this.f26987n) {
                this.f26987n = i;
                this.f26991r = null;
                this.f26979D = Integer.MAX_VALUE;
                removeAllViews();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("invalid orientation:" + i);
    }

    /* renamed from: o */
    public int m14255o() {
        return this.f26977B;
    }

    /* renamed from: g */
    public void m14262g(int i) {
        assertNotInLayoutOrScroll(null);
        if (this.f26977B != i) {
            this.f26977B = i;
            removeAllViews();
        }
    }

    /* renamed from: a */
    private void m14286a() {
        if (this.f26987n == 1 || !isLayoutRTL()) {
            this.f26983f = this.f26982e;
        } else {
            this.f26983f = !this.f26982e;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public boolean getReverseLayout() {
        return this.f26982e;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setReverseLayout(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (z != this.f26982e) {
            this.f26982e = z;
            removeAllViews();
        }
    }

    /* renamed from: a */
    public void m14280a(Interpolator interpolator) {
        this.f26978C = interpolator;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C0956q qVar, int i) {
        int i2;
        int i3;
        if (this.f26997x) {
            int r = m14252r();
            int itemCount = getItemCount();
            if (i < r) {
                int i4 = r - i;
                int i5 = (itemCount - r) + i;
                i3 = i4 < i5 ? r - i4 : r + i5;
            } else {
                int i6 = i - r;
                int i7 = (itemCount + r) - i;
                i3 = i6 < i7 ? r + i6 : r - i7;
            }
            i2 = m14260h(i3);
        } else {
            i2 = m14260h(i);
        }
        if (this.f26987n == 1) {
            recyclerView.smoothScrollBy(0, i2, this.f26978C);
        } else {
            recyclerView.smoothScrollBy(i2, 0, this.f26978C);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onLayoutChildren(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        float f;
        float f2;
        if (qVar.m36629h() == 0) {
            removeAndRecycleAllViews(lVar);
            this.f26990q = 0.0f;
            return;
        }
        ensureLayoutState();
        m14286a();
        View a = m14278a(lVar, qVar, 0);
        if (a == null) {
            removeAndRecycleAllViews(lVar);
            this.f26990q = 0.0f;
            return;
        }
        measureChildWithMargins(a, 0, 0);
        this.f26985l = this.f26991r.mo14213e(a);
        this.f26986m = this.f26991r.mo14211f(a);
        this.f26988o = (this.f26991r.mo14212f() - this.f26985l) / 2;
        if (this.f26979D == Integer.MAX_VALUE) {
            this.f26989p = (this.f26991r.mo14210g() - this.f26986m) / 2;
        } else {
            this.f26989p = (this.f26991r.mo14210g() - this.f26986m) - this.f26979D;
        }
        this.f26992s = mo14269d();
        mo14258k();
        if (this.f26992s == 0.0f) {
            this.f26999z = 1;
            this.f26976A = 1;
        } else {
            this.f26999z = ((int) Math.abs(mo14256m() / this.f26992s)) + 1;
            this.f26976A = ((int) Math.abs(mo14257l() / this.f26992s)) + 1;
        }
        SavedState savedState = this.f26995v;
        if (savedState != null) {
            this.f26983f = savedState.f27002c;
            this.f26994u = this.f26995v.f27000a;
            this.f26990q = this.f26995v.f27001b;
        }
        int i = this.f26994u;
        if (i != -1) {
            if (this.f26983f) {
                f = i;
                f2 = -this.f26992s;
            } else {
                f = i;
                f2 = this.f26992s;
            }
            this.f26990q = f * f2;
        }
        m14279a(lVar);
    }

    /* renamed from: a */
    private View m14278a(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar, int i) {
        if (i >= qVar.m36629h() || i < 0) {
            return null;
        }
        try {
            return lVar.m36673c(i);
        } catch (Exception unused) {
            return m14278a(lVar, qVar, i + 1);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onLayoutCompleted(RecyclerView.C0956q qVar) {
        super.onLayoutCompleted(qVar);
        this.f26995v = null;
        this.f26994u = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public boolean onAddFocusables(RecyclerView recyclerView, ArrayList<View> arrayList, int i, int i2) {
        int r = m14252r();
        View findViewByPosition = findViewByPosition(r);
        if (findViewByPosition == null) {
            return true;
        }
        if (recyclerView.hasFocus()) {
            int a = m14284a(i);
            if (a != -1) {
                ScrollHelper.m14205a(recyclerView, this, a == 1 ? r - 1 : r + 1);
            }
        } else {
            findViewByPosition.addFocusables(arrayList, i, i2);
        }
        return true;
    }

    /* renamed from: a */
    private int m14284a(int i) {
        if (this.f26987n == 1) {
            if (i == 33) {
                return !this.f26983f ? 1 : 0;
            }
            if (i == 130) {
                return this.f26983f ? 1 : 0;
            }
            return -1;
        } else if (i == 17) {
            return !this.f26983f ? 1 : 0;
        } else {
            if (i == 66) {
                return this.f26983f ? 1 : 0;
            }
            return -1;
        }
    }

    void ensureLayoutState() {
        if (this.f26991r == null) {
            this.f26991r = AbstractC4747d.m14223a(this, this.f26987n);
        }
    }

    /* renamed from: b */
    private float m14275b(int i) {
        float f;
        float f2;
        if (this.f26983f) {
            f = i;
            f2 = -this.f26992s;
        } else {
            f = i;
            f2 = this.f26992s;
        }
        return f * f2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
        this.f26990q = 0.0f;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void scrollToPosition(int i) {
        float f;
        float f2;
        if (this.f26997x || (i >= 0 && i < getItemCount())) {
            this.f26994u = i;
            if (this.f26983f) {
                f = i;
                f2 = -this.f26992s;
            } else {
                f = i;
                f2 = this.f26992s;
            }
            this.f26990q = f * f2;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int computeHorizontalScrollOffset(RecyclerView.C0956q qVar) {
        return m14276b();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int computeVerticalScrollOffset(RecyclerView.C0956q qVar) {
        return m14276b();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int computeHorizontalScrollExtent(RecyclerView.C0956q qVar) {
        return m14272c();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int computeVerticalScrollExtent(RecyclerView.C0956q qVar) {
        return m14272c();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int computeHorizontalScrollRange(RecyclerView.C0956q qVar) {
        return m14264f();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int computeVerticalScrollRange(RecyclerView.C0956q qVar) {
        return m14264f();
    }

    /* renamed from: b */
    private int m14276b() {
        if (getChildCount() == 0) {
            return 0;
        }
        if (!this.f26984g) {
            return !this.f26983f ? m14252r() : (getItemCount() - m14252r()) - 1;
        }
        float h = m14261h();
        return !this.f26983f ? (int) h : (int) (((getItemCount() - 1) * this.f26992s) + h);
    }

    /* renamed from: c */
    private int m14272c() {
        if (getChildCount() == 0) {
            return 0;
        }
        if (!this.f26984g) {
            return 1;
        }
        return (int) this.f26992s;
    }

    /* renamed from: f */
    private int m14264f() {
        if (getChildCount() == 0) {
            return 0;
        }
        if (!this.f26984g) {
            return getItemCount();
        }
        return (int) (getItemCount() * this.f26992s);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int scrollHorizontallyBy(int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        if (this.f26987n == 1) {
            return 0;
        }
        return m14283a(i, lVar, qVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int scrollVerticallyBy(int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        if (this.f26987n == 0) {
            return 0;
        }
        return m14283a(i, lVar, qVar);
    }

    /* renamed from: a */
    private int m14283a(int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        ensureLayoutState();
        float f = i;
        float e = f / mo14266e();
        if (Math.abs(e) < 1.0E-8f) {
            return 0;
        }
        float f2 = this.f26990q + e;
        if (!this.f26997x && f2 < m14253q()) {
            i = (int) (f - ((f2 - m14253q()) * mo14266e()));
        } else if (!this.f26997x && f2 > m14254p()) {
            i = (int) ((m14254p() - this.f26990q) * mo14266e());
        }
        this.f26990q += i / mo14266e();
        m14279a(lVar);
        return i;
    }

    /* renamed from: a */
    private void m14279a(RecyclerView.C0949l lVar) {
        int i;
        detachAndScrapAttachedViews(lVar);
        this.f26981d.clear();
        int itemCount = getItemCount();
        if (itemCount != 0) {
            int s = this.f26983f ? -m14251s() : m14251s();
            int i2 = s - this.f26999z;
            int i3 = this.f26976A + s;
            if (m14263g()) {
                if (this.f26977B % 2 == 0) {
                    int i4 = this.f26977B / 2;
                    i2 = (s - i4) + 1;
                    i3 = i4 + s + 1;
                } else {
                    int i5 = (this.f26977B - 1) / 2;
                    i2 = s - i5;
                    i3 = i5 + s + 1;
                }
            }
            if (!this.f26997x) {
                if (i2 < 0) {
                    if (m14263g()) {
                        i3 = this.f26977B;
                    }
                    i2 = 0;
                }
                if (i3 > itemCount) {
                    i3 = itemCount;
                }
            }
            float f = Float.MIN_VALUE;
            while (i2 < i3) {
                if (m14263g() || !m14285a(m14275b(i2) - this.f26990q)) {
                    if (i2 >= itemCount) {
                        i = i2 % itemCount;
                    } else if (i2 < 0) {
                        int i6 = (-i2) % itemCount;
                        if (i6 == 0) {
                            i6 = itemCount;
                        }
                        i = itemCount - i6;
                    } else {
                        i = i2;
                    }
                    View c = lVar.m36673c(i);
                    measureChildWithMargins(c, 0, 0);
                    m14274b(c);
                    float b = m14275b(i2) - this.f26990q;
                    m14265e(c, b);
                    float b2 = this.f26998y ? mo14273b(c, b) : i;
                    if (b2 > f) {
                        addView(c);
                    } else {
                        addView(c, 0);
                    }
                    if (i2 == s) {
                        this.f26980E = c;
                    }
                    this.f26981d.put(i2, c);
                    f = b2;
                }
                i2++;
            }
            this.f26980E.requestFocus();
        }
    }

    /* renamed from: g */
    private boolean m14263g() {
        return this.f26977B != -1;
    }

    /* renamed from: a */
    private boolean m14285a(float f) {
        return f > mo14257l() || f < mo14256m();
    }

    /* renamed from: b */
    private void m14274b(View view) {
        view.setRotation(0.0f);
        view.setRotationY(0.0f);
        view.setRotationX(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setAlpha(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public float m14254p() {
        if (!this.f26983f) {
            return (getItemCount() - 1) * this.f26992s;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public float m14253q() {
        if (!this.f26983f) {
            return 0.0f;
        }
        return (-(getItemCount() - 1)) * this.f26992s;
    }

    /* renamed from: e */
    private void m14265e(View view, float f) {
        int c = mo14271c(view, f);
        int d = mo14268d(view, f);
        if (this.f26987n == 1) {
            int i = this.f26989p;
            int i2 = this.f26988o;
            layoutDecorated(view, i + c, i2 + d, i + c + this.f26986m, i2 + d + this.f26985l);
        } else {
            int i3 = this.f26988o;
            int i4 = this.f26989p;
            layoutDecorated(view, i3 + c, i4 + d, i3 + c + this.f26985l, i4 + d + this.f26986m);
        }
        mo14281a(view, f);
    }

    /* renamed from: c */
    protected int mo14271c(View view, float f) {
        if (this.f26987n == 1) {
            return 0;
        }
        return (int) f;
    }

    /* renamed from: d */
    protected int mo14268d(View view, float f) {
        if (this.f26987n == 1) {
            return (int) f;
        }
        return 0;
    }

    /* renamed from: l */
    protected float mo14257l() {
        return this.f26991r.mo14212f() - this.f26988o;
    }

    /* renamed from: m */
    protected float mo14256m() {
        return ((-this.f26985l) - this.f26991r.mo14218c()) - this.f26988o;
    }

    /* renamed from: r */
    public int m14252r() {
        int i;
        if (getItemCount() == 0) {
            return 0;
        }
        int s = m14251s();
        if (!this.f26997x) {
            return Math.abs(s);
        }
        if (!this.f26983f) {
            if (s >= 0) {
                i = s % getItemCount();
            } else {
                i = getItemCount() + (s % getItemCount());
            }
        } else if (s > 0) {
            i = getItemCount() - (s % getItemCount());
        } else {
            i = (-s) % getItemCount();
        }
        if (i == getItemCount()) {
            return 0;
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public View findViewByPosition(int i) {
        int itemCount = getItemCount();
        if (itemCount == 0) {
            return null;
        }
        for (int i2 = 0; i2 < this.f26981d.size(); i2++) {
            int keyAt = this.f26981d.keyAt(i2);
            if (keyAt < 0) {
                int i3 = keyAt % itemCount;
                if (i3 == 0) {
                    i3 = -itemCount;
                }
                if (i3 + itemCount == i) {
                    return this.f26981d.valueAt(i2);
                }
            } else if (i == keyAt % itemCount) {
                return this.f26981d.valueAt(i2);
            }
        }
        return null;
    }

    /* renamed from: a */
    public int m14282a(View view) {
        for (int i = 0; i < this.f26981d.size(); i++) {
            int keyAt = this.f26981d.keyAt(i);
            if (this.f26981d.get(keyAt) == view) {
                return keyAt;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public int m14251s() {
        float f = this.f26992s;
        if (f == 0.0f) {
            return 0;
        }
        return Math.round(this.f26990q / f);
    }

    /* renamed from: h */
    private float m14261h() {
        if (this.f26983f) {
            if (!this.f26997x) {
                return this.f26990q;
            }
            float f = this.f26990q;
            if (f <= 0.0f) {
                return f % (this.f26992s * getItemCount());
            }
            float f2 = this.f26992s;
            return (getItemCount() * (-f2)) + (this.f26990q % (f2 * getItemCount()));
        } else if (!this.f26997x) {
            return this.f26990q;
        } else {
            float f3 = this.f26990q;
            if (f3 >= 0.0f) {
                return f3 % (this.f26992s * getItemCount());
            }
            float f4 = this.f26992s;
            return (getItemCount() * f4) + (this.f26990q % (f4 * getItemCount()));
        }
    }

    /* renamed from: t */
    public int m14250t() {
        if (this.f26997x) {
            return (int) (((m14251s() * this.f26992s) - this.f26990q) * mo14266e());
        }
        return (int) (((m14252r() * (!this.f26983f ? this.f26992s : -this.f26992s)) - this.f26990q) * mo14266e());
    }

    /* renamed from: h */
    public int m14260h(int i) {
        if (this.f26997x) {
            return (int) ((((m14251s() + (!this.f26983f ? i - m14251s() : (-m14251s()) - i)) * this.f26992s) - this.f26990q) * mo14266e());
        }
        return (int) (((i * (!this.f26983f ? this.f26992s : -this.f26992s)) - this.f26990q) * mo14266e());
    }

    /* renamed from: a */
    public void m14277a(AbstractC4743a aVar) {
        this.f26993t = aVar;
    }

    /* renamed from: c */
    public void m14270c(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (z != this.f26997x) {
            this.f26997x = z;
            requestLayout();
        }
    }

    /* renamed from: u */
    public boolean m14249u() {
        return this.f26997x;
    }

    /* renamed from: v */
    public int m14248v() {
        int i = this.f26979D;
        return i == Integer.MAX_VALUE ? (this.f26991r.mo14210g() - this.f26986m) / 2 : i;
    }

    /* renamed from: i */
    public void m14259i(int i) {
        assertNotInLayoutOrScroll(null);
        if (this.f26979D != i) {
            this.f26979D = i;
            removeAllViews();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setSmoothScrollbarEnabled(boolean z) {
        this.f26984g = z;
    }

    /* renamed from: d */
    public void m14267d(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (this.f26998y != z) {
            this.f26998y = z;
            requestLayout();
        }
    }

    /* renamed from: w */
    public boolean m14247w() {
        return this.f26998y;
    }

    /* renamed from: x */
    public boolean m14246x() {
        return this.f26984g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.leochuan.ViewPagerLayoutManager.SavedState.1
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
        int f27000a;

        /* renamed from: b */
        float f27001b;

        /* renamed from: c */
        boolean f27002c;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f27000a = parcel.readInt();
            this.f27001b = parcel.readFloat();
            this.f27002c = parcel.readInt() != 1 ? false : true;
        }

        public SavedState(SavedState savedState) {
            this.f27000a = savedState.f27000a;
            this.f27001b = savedState.f27001b;
            this.f27002c = savedState.f27002c;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f27000a);
            parcel.writeFloat(this.f27001b);
            parcel.writeInt(this.f27002c ? 1 : 0);
        }
    }
}
