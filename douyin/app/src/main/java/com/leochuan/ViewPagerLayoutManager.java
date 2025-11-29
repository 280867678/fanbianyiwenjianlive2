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
    public static final int A = 1;
    private static final int B = -1;
    private static final int C = 0;
    private static final int D = 1;
    protected static final int E = Integer.MAX_VALUE;
    public static final int y = -1;
    public static final int z = 0;

    /* renamed from: a  reason: collision with root package name */
    private SparseArray<View> f7787a;

    /* renamed from: b  reason: collision with root package name */
    protected int f7788b;

    /* renamed from: c  reason: collision with root package name */
    protected int f7789c;

    /* renamed from: d  reason: collision with root package name */
    int f7790d;
    protected int e;
    protected int f;
    protected float g;
    protected d h;
    private boolean i;
    private boolean j;
    private boolean k;
    private int l;
    private SavedState m;
    protected float n;
    a o;
    private boolean p;
    private boolean q;
    private boolean r;
    private int s;
    private int t;
    private int u;
    private Interpolator v;
    private int w;
    private View x;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int o0;
        float p0;
        boolean q0;

        /* loaded from: classes2.dex */
        static class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.o0);
            parcel.writeFloat(this.p0);
            parcel.writeInt(this.q0 ? 1 : 0);
        }

        SavedState(Parcel parcel) {
            this.o0 = parcel.readInt();
            this.p0 = parcel.readFloat();
            this.q0 = parcel.readInt() != 1 ? false : true;
        }

        public SavedState(SavedState savedState) {
            this.o0 = savedState.o0;
            this.p0 = savedState.p0;
            this.q0 = savedState.q0;
        }
    }

    /* loaded from: classes2.dex */
    public interface a {
        void onPageScrollStateChanged(int i);

        void onPageSelected(int i);
    }

    public ViewPagerLayoutManager(Context context) {
        this(context, 0, false);
    }

    private void b(View view) {
        view.setRotation(0.0f);
        view.setRotationY(0.0f);
        view.setRotationX(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setAlpha(1.0f);
    }

    private int d(int i) {
        if (this.f7790d == 1) {
            if (i == 33) {
                return !this.j ? 1 : 0;
            }
            if (i == 130) {
                return this.j ? 1 : 0;
            }
            return -1;
        } else if (i == 17) {
            return !this.j ? 1 : 0;
        } else {
            if (i == 66) {
                return this.j ? 1 : 0;
            }
            return -1;
        }
    }

    private float e(int i) {
        return i * (this.j ? -this.n : this.n);
    }

    private void resolveShouldLayoutReverse() {
        if (this.f7790d == 1 || !isLayoutRTL()) {
            this.j = this.i;
        } else {
            this.j = !this.i;
        }
    }

    private int scrollBy(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        ensureLayoutState();
        float f = i;
        float h = f / h();
        if (Math.abs(h) < 1.0E-8f) {
            return 0;
        }
        float f2 = this.g + h;
        if (!this.q && f2 < n()) {
            i = (int) (f - ((f2 - n()) * h()));
        } else if (!this.q && f2 > l()) {
            i = (int) ((l() - this.g) * h());
        }
        this.g += i / h();
        a(sVar);
        return i;
    }

    private int u() {
        if (getChildCount() == 0) {
            return 0;
        }
        if (!this.k) {
            return 1;
        }
        return (int) this.n;
    }

    private int v() {
        if (getChildCount() == 0) {
            return 0;
        }
        if (!this.k) {
            return !this.j ? f() : (getItemCount() - f()) - 1;
        }
        float x = x();
        return !this.j ? (int) x : (int) (((getItemCount() - 1) * this.n) + x);
    }

    private int w() {
        if (getChildCount() == 0) {
            return 0;
        }
        if (!this.k) {
            return getItemCount();
        }
        return (int) (getItemCount() * this.n);
    }

    private float x() {
        if (this.j) {
            if (!this.q) {
                return this.g;
            }
            float f = this.g;
            if (f <= 0.0f) {
                return f % (this.n * getItemCount());
            }
            float f2 = this.n;
            return (getItemCount() * (-f2)) + (this.g % (f2 * getItemCount()));
        } else if (!this.q) {
            return this.g;
        } else {
            float f3 = this.g;
            if (f3 >= 0.0f) {
                return f3 % (this.n * getItemCount());
            }
            float f4 = this.n;
            return (getItemCount() * f4) + (this.g % (f4 * getItemCount()));
        }
    }

    private boolean y() {
        return this.u != -1;
    }

    public void a(Interpolator interpolator) {
        this.v = interpolator;
    }

    public void c(int i) {
        assertNotInLayoutOrScroll(null);
        if (this.u != i) {
            this.u = i;
            removeAllViews();
        }
    }

    protected abstract void c(View view, float f);

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public boolean canScrollHorizontally() {
        return this.f7790d == 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public boolean canScrollVertically() {
        return this.f7790d == 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int computeHorizontalScrollExtent(RecyclerView.x xVar) {
        return u();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int computeHorizontalScrollOffset(RecyclerView.x xVar) {
        return v();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int computeHorizontalScrollRange(RecyclerView.x xVar) {
        return w();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int computeVerticalScrollExtent(RecyclerView.x xVar) {
        return u();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int computeVerticalScrollOffset(RecyclerView.x xVar) {
        return v();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int computeVerticalScrollRange(RecyclerView.x xVar) {
        return w();
    }

    protected float d(View view, float f) {
        return 0.0f;
    }

    void ensureLayoutState() {
        if (this.h == null) {
            this.h = d.a(this, this.f7790d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int f() {
        /*
            r4 = this;
            int r0 = r4.getItemCount()
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            int r0 = r4.g()
            boolean r2 = r4.q
            if (r2 != 0) goto L_0x0015
            int r0 = java.lang.Math.abs(r0)
            return r0
        L_0x0015:
            boolean r2 = r4.j
            if (r2 != 0) goto L_0x002c
            if (r0 < 0) goto L_0x0021
            int r2 = r4.getItemCount()
            int r0 = r0 % r2
            goto L_0x0040
        L_0x0021:
            int r2 = r4.getItemCount()
            int r3 = r4.getItemCount()
            int r0 = r0 % r3
            int r2 = r2 + r0
            goto L_0x0038
        L_0x002c:
            if (r0 <= 0) goto L_0x003a
            int r2 = r4.getItemCount()
            int r3 = r4.getItemCount()
            int r0 = r0 % r3
            int r2 = r2 - r0
        L_0x0038:
            r0 = r2
            goto L_0x0040
        L_0x003a:
            int r0 = -r0
            int r2 = r4.getItemCount()
            int r0 = r0 % r2
        L_0x0040:
            int r2 = r4.getItemCount()
            if (r0 != r2) goto L_0x0047
            r0 = 0
        L_0x0047:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.leochuan.ViewPagerLayoutManager.f():int");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public View findViewByPosition(int i) {
        int itemCount = getItemCount();
        if (itemCount == 0) {
            return null;
        }
        for (int i2 = 0; i2 < this.f7787a.size(); i2++) {
            int keyAt = this.f7787a.keyAt(i2);
            if (keyAt < 0) {
                int i3 = keyAt % itemCount;
                if (i3 == 0) {
                    i3 = -itemCount;
                }
                if (i3 + itemCount == i) {
                    return this.f7787a.valueAt(i2);
                }
            } else if (i == keyAt % itemCount) {
                return this.f7787a.valueAt(i2);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g() {
        float f = this.n;
        if (f == 0.0f) {
            return 0;
        }
        return Math.round(this.g / f);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int getOrientation() {
        return this.f7790d;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public boolean getRecycleChildrenOnDetach() {
        return this.p;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public boolean getReverseLayout() {
        return this.i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public float h() {
        return 1.0f;
    }

    public int i() {
        int i = this.w;
        return i == Integer.MAX_VALUE ? (this.h.i() - this.f7789c) / 2 : i;
    }

    public boolean j() {
        return this.r;
    }

    public boolean k() {
        return this.q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float l() {
        if (!this.j) {
            return (getItemCount() - 1) * this.n;
        }
        return 0.0f;
    }

    public int m() {
        return this.u;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float n() {
        if (!this.j) {
            return 0.0f;
        }
        return (-(getItemCount() - 1)) * this.n;
    }

    public int o() {
        float f;
        float h;
        if (this.q) {
            f = (g() * this.n) - this.g;
            h = h();
        } else {
            f = (f() * (!this.j ? this.n : -this.n)) - this.g;
            h = h();
        }
        return (int) (f * h);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
        this.g = 0.0f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean onAddFocusables(RecyclerView recyclerView, ArrayList<View> arrayList, int i, int i2) {
        int f = f();
        View findViewByPosition = findViewByPosition(f);
        if (findViewByPosition == null) {
            return true;
        }
        if (recyclerView.hasFocus()) {
            int d2 = d(i);
            if (d2 != -1) {
                f.a(recyclerView, this, d2 == 1 ? f - 1 : f + 1);
            }
        } else {
            findViewByPosition.addFocusables(arrayList, i, i2);
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.s sVar) {
        super.onDetachedFromWindow(recyclerView, sVar);
        if (this.p) {
            removeAndRecycleAllViews(sVar);
            sVar.a();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public View onFocusSearchFailed(View view, int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        return null;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public void onLayoutChildren(RecyclerView.s sVar, RecyclerView.x xVar) {
        if (xVar.b() == 0) {
            removeAndRecycleAllViews(sVar);
            this.g = 0.0f;
            return;
        }
        ensureLayoutState();
        resolveShouldLayoutReverse();
        View a2 = a(sVar, xVar, 0);
        if (a2 == null) {
            removeAndRecycleAllViews(sVar);
            this.g = 0.0f;
            return;
        }
        measureChildWithMargins(a2, 0, 0);
        this.f7788b = this.h.b(a2);
        this.f7789c = this.h.c(a2);
        this.e = (this.h.g() - this.f7788b) / 2;
        if (this.w == Integer.MAX_VALUE) {
            this.f = (this.h.i() - this.f7789c) / 2;
        } else {
            this.f = (this.h.i() - this.f7789c) - this.w;
        }
        this.n = s();
        t();
        if (this.n == 0.0f) {
            this.s = 1;
            this.t = 1;
        } else {
            this.s = ((int) Math.abs(r() / this.n)) + 1;
            this.t = ((int) Math.abs(q() / this.n)) + 1;
        }
        SavedState savedState = this.m;
        if (savedState != null) {
            this.j = savedState.q0;
            this.l = savedState.o0;
            this.g = savedState.p0;
        }
        int i = this.l;
        if (i != -1) {
            this.g = i * (this.j ? -this.n : this.n);
        }
        a(sVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public void onLayoutCompleted(RecyclerView.x xVar) {
        super.onLayoutCompleted(xVar);
        this.m = null;
        this.l = -1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.m = new SavedState((SavedState) parcelable);
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public Parcelable onSaveInstanceState() {
        SavedState savedState = this.m;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        savedState2.o0 = this.l;
        savedState2.p0 = this.g;
        savedState2.q0 = this.j;
        return savedState2;
    }

    public boolean p() {
        return this.k;
    }

    protected float q() {
        return this.h.g() - this.e;
    }

    protected float r() {
        return ((-this.f7788b) - this.h.f()) - this.e;
    }

    protected abstract float s();

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int scrollHorizontallyBy(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (this.f7790d == 1) {
            return 0;
        }
        return scrollBy(i, sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public void scrollToPosition(int i) {
        if (this.q || (i >= 0 && i < getItemCount())) {
            this.l = i;
            this.g = i * (this.j ? -this.n : this.n);
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int scrollVerticallyBy(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (this.f7790d == 0) {
            return 0;
        }
        return scrollBy(i, sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setOrientation(int i) {
        if (i == 0 || i == 1) {
            assertNotInLayoutOrScroll(null);
            if (i != this.f7790d) {
                this.f7790d = i;
                this.h = null;
                this.w = Integer.MAX_VALUE;
                removeAllViews();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("invalid orientation:" + i);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setRecycleChildrenOnDetach(boolean z2) {
        this.p = z2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setReverseLayout(boolean z2) {
        assertNotInLayoutOrScroll(null);
        if (z2 != this.i) {
            this.i = z2;
            removeAllViews();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setSmoothScrollbarEnabled(boolean z2) {
        this.k = z2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.x xVar, int i) {
        int i2;
        int i3;
        if (this.q) {
            int f = f();
            int itemCount = getItemCount();
            if (i < f) {
                int i4 = f - i;
                int i5 = (itemCount - f) + i;
                i3 = i4 < i5 ? f - i4 : f + i5;
            } else {
                int i6 = i - f;
                int i7 = (itemCount + f) - i;
                i3 = i6 < i7 ? f + i6 : f - i7;
            }
            i2 = a(i3);
        } else {
            i2 = a(i);
        }
        if (this.f7790d == 1) {
            recyclerView.smoothScrollBy(0, i2, this.v);
        } else {
            recyclerView.smoothScrollBy(i2, 0, this.v);
        }
    }

    protected void t() {
    }

    public ViewPagerLayoutManager(Context context, int i, boolean z2) {
        super(context);
        this.f7787a = new SparseArray<>();
        this.i = false;
        this.j = false;
        this.k = true;
        this.l = -1;
        this.m = null;
        this.q = false;
        this.u = -1;
        this.w = Integer.MAX_VALUE;
        setOrientation(i);
        setReverseLayout(z2);
        setAutoMeasureEnabled(true);
        setItemPrefetchEnabled(false);
    }

    private View a(RecyclerView.s sVar, RecyclerView.x xVar, int i) {
        if (i >= xVar.b() || i < 0) {
            return null;
        }
        try {
            return sVar.d(i);
        } catch (Exception unused) {
            return a(sVar, xVar, i + 1);
        }
    }

    private void e(View view, float f) {
        int a2 = a(view, f);
        int b2 = b(view, f);
        if (this.f7790d == 1) {
            int i = this.f;
            int i2 = this.e;
            layoutDecorated(view, i + a2, i2 + b2, i + a2 + this.f7789c, i2 + b2 + this.f7788b);
        } else {
            int i3 = this.e;
            int i4 = this.f;
            layoutDecorated(view, i3 + a2, i4 + b2, i3 + a2 + this.f7788b, i4 + b2 + this.f7789c);
        }
        c(view, f);
    }

    private void a(RecyclerView.s sVar) {
        int i;
        int i2;
        detachAndScrapAttachedViews(sVar);
        this.f7787a.clear();
        int itemCount = getItemCount();
        if (itemCount != 0) {
            int g = this.j ? -g() : g();
            int i3 = g - this.s;
            int i4 = this.t + g;
            if (y()) {
                if (this.u % 2 == 0) {
                    i2 = this.u / 2;
                    i3 = (g - i2) + 1;
                } else {
                    i2 = (this.u - 1) / 2;
                    i3 = g - i2;
                }
                i4 = i2 + g + 1;
            }
            if (!this.q) {
                if (i3 < 0) {
                    if (y()) {
                        i4 = this.u;
                    }
                    i3 = 0;
                }
                if (i4 > itemCount) {
                    i4 = itemCount;
                }
            }
            float f = Float.MIN_VALUE;
            while (i3 < i4) {
                if (y() || !a(e(i3) - this.g)) {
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
                    View d2 = sVar.d(i);
                    measureChildWithMargins(d2, 0, 0);
                    b(d2);
                    float e = e(i3) - this.g;
                    e(d2, e);
                    float d3 = this.r ? d(d2, e) : i;
                    if (d3 > f) {
                        addView(d2);
                    } else {
                        addView(d2, 0);
                    }
                    if (i3 == g) {
                        this.x = d2;
                    }
                    this.f7787a.put(i3, d2);
                    f = d3;
                }
                i3++;
            }
            this.x.requestFocus();
        }
    }

    public void c(boolean z2) {
        assertNotInLayoutOrScroll(null);
        if (z2 != this.q) {
            this.q = z2;
            requestLayout();
        }
    }

    protected int b(View view, float f) {
        if (this.f7790d == 1) {
            return (int) f;
        }
        return 0;
    }

    public void b(int i) {
        assertNotInLayoutOrScroll(null);
        if (this.w != i) {
            this.w = i;
            removeAllViews();
        }
    }

    public void b(boolean z2) {
        assertNotInLayoutOrScroll(null);
        if (this.r != z2) {
            this.r = z2;
            requestLayout();
        }
    }

    private boolean a(float f) {
        return f > q() || f < r();
    }

    protected int a(View view, float f) {
        if (this.f7790d == 1) {
            return 0;
        }
        return (int) f;
    }

    public int a(View view) {
        for (int i = 0; i < this.f7787a.size(); i++) {
            int keyAt = this.f7787a.keyAt(i);
            if (this.f7787a.get(keyAt) == view) {
                return keyAt;
            }
        }
        return -1;
    }

    public int a(int i) {
        float f;
        float h;
        if (this.q) {
            f = ((g() + (!this.j ? i - g() : (-g()) - i)) * this.n) - this.g;
            h = h();
        } else {
            f = (i * (!this.j ? this.n : -this.n)) - this.g;
            h = h();
        }
        return (int) (f * h);
    }

    public void a(a aVar) {
        this.o = aVar;
    }
}
