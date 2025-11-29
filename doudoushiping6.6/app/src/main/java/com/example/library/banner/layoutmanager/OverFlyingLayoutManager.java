package com.example.library.banner.layoutmanager;

import android.content.Context;
import android.graphics.PointF;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.p022v7.widget.LinearSmoothScroller;
import android.support.p022v7.widget.OrientationHelper;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;

/* loaded from: classes2.dex */
public class OverFlyingLayoutManager extends RecyclerView.LayoutManager implements RecyclerView.SmoothScroller.ScrollVectorProvider {

    /* renamed from: a */
    public static final int f13491a = -1;

    /* renamed from: b */
    public static final int f13492b = 0;

    /* renamed from: c */
    public static final int f13493c = 1;

    /* renamed from: d */
    protected int f13494d;

    /* renamed from: e */
    protected int f13495e;

    /* renamed from: f */
    int f13496f;

    /* renamed from: g */
    protected int f13497g;

    /* renamed from: h */
    protected int f13498h;

    /* renamed from: i */
    protected float f13499i;

    /* renamed from: j */
    protected OrientationHelper f13500j;

    /* renamed from: k */
    protected float f13501k;

    /* renamed from: l */
    AbstractC4641a f13502l;

    /* renamed from: m */
    private float f13503m;

    /* renamed from: n */
    private float f13504n;

    /* renamed from: o */
    private int f13505o;

    /* renamed from: p */
    private boolean f13506p;

    /* renamed from: q */
    private boolean f13507q;

    /* renamed from: r */
    private boolean f13508r;

    /* renamed from: s */
    private int f13509s;

    /* renamed from: t */
    private SavedState f13510t;

    /* renamed from: u */
    private boolean f13511u;

    /* renamed from: v */
    private boolean f13512v;

    /* renamed from: w */
    private boolean f13513w;

    /* renamed from: x */
    private int f13514x;

    /* renamed from: y */
    private int f13515y;

    /* renamed from: z */
    private int f13516z;

    /* renamed from: com.example.library.banner.layoutmanager.OverFlyingLayoutManager$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4641a {
        /* renamed from: a */
        void m55192a(int i);

        /* renamed from: b */
        void m55191b(int i);
    }

    /* renamed from: l */
    protected void m55209l() {
    }

    /* renamed from: o */
    protected float m55206o() {
        return 1.0f;
    }

    /* renamed from: a */
    public float m55244a() {
        return this.f13503m;
    }

    /* renamed from: a */
    public void m55243a(float f) {
        this.f13503m = f;
    }

    /* renamed from: b */
    public float m55236b() {
        return this.f13504n;
    }

    /* renamed from: b */
    public void m55235b(float f) {
        this.f13504n = f;
    }

    /* renamed from: c */
    public int m55230c() {
        return this.f13505o;
    }

    /* renamed from: a */
    public void m55242a(int i) {
        this.f13505o = i;
    }

    /* renamed from: d */
    protected float m55225d() {
        return this.f13494d - this.f13505o;
    }

    /* renamed from: a */
    protected void m55238a(View view, float f) {
        float d = m55224d(this.f13497g + f);
        view.setScaleX(d);
        view.setScaleY(d);
        if (Build.VERSION.SDK_INT >= 21) {
            view.setElevation(0.0f);
        }
        float c = m55229c(f);
        if (m55216f() == 0) {
            view.setRotationY(c);
        } else {
            view.setRotationX(-c);
        }
    }

    /* renamed from: c */
    private float m55229c(float f) {
        return ((-this.f13504n) / this.f13501k) * f;
    }

    /* renamed from: d */
    private float m55224d(float f) {
        return (((this.f13503m - 1.0f) * Math.abs(f - ((this.f13500j.getTotalSpace() - this.f13494d) / 2.0f))) / (this.f13500j.getTotalSpace() / 2.0f)) + 1.0f;
    }

    /* renamed from: b */
    protected float m55232b(View view, float f) {
        return view.getScaleX() * 5.0f;
    }

    public OverFlyingLayoutManager(Context context) {
        this(0, false);
    }

    public OverFlyingLayoutManager(int i, boolean z) {
        this.f13503m = 0.75f;
        this.f13504n = 8.0f;
        this.f13505o = 385;
        this.f13506p = true;
        this.f13507q = false;
        this.f13508r = true;
        this.f13509s = -1;
        this.f13510t = null;
        this.f13513w = false;
        this.f13516z = -1;
        m55234b(i);
        m55226c(z);
        setAutoMeasureEnabled(true);
        m55215f(true);
        m55231b(true);
    }

    public OverFlyingLayoutManager(float f, int i, int i2) {
        this(i2, false);
        this.f13503m = f;
        this.f13505o = i;
        this.f13496f = i2;
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    /* renamed from: e */
    public boolean m55220e() {
        return this.f13511u;
    }

    /* renamed from: a */
    public void m55237a(boolean z) {
        this.f13511u = z;
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        if (this.f13511u) {
            removeAndRecycleAllViews(recycler);
            recycler.clear();
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        SavedState savedState = this.f13510t;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        savedState2.f13517a = this.f13509s;
        savedState2.f13518b = this.f13499i;
        savedState2.f13519c = this.f13507q;
        return savedState2;
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
        if (parcelable instanceof SavedState) {
            this.f13510t = new SavedState((SavedState) parcelable);
            requestLayout();
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return this.f13496f == 0;
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return this.f13496f == 1;
    }

    /* renamed from: f */
    public int m55216f() {
        return this.f13496f;
    }

    /* renamed from: b */
    public void m55234b(int i) {
        if (i == 0 || i == 1) {
            assertNotInLayoutOrScroll(null);
            if (i != this.f13496f) {
                this.f13496f = i;
                this.f13500j = null;
                removeAllViews();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("invalid orientation:" + i);
    }

    /* renamed from: g */
    public int m55214g() {
        return this.f13516z;
    }

    /* renamed from: c */
    public void m55228c(int i) {
        assertNotInLayoutOrScroll(null);
        if (this.f13516z != i) {
            this.f13516z = i;
            removeAllViews();
        }
    }

    /* renamed from: h */
    public boolean m55213h() {
        return this.f13513w;
    }

    /* renamed from: b */
    public void m55231b(boolean z) {
        this.f13513w = z;
    }

    /* renamed from: u */
    private void m55200u() {
        if (this.f13496f == 0 && getLayoutDirection() == 1) {
            this.f13507q = !this.f13507q;
        }
    }

    /* renamed from: i */
    public boolean m55212i() {
        return this.f13507q;
    }

    /* renamed from: c */
    public void m55226c(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (z != this.f13507q) {
            this.f13507q = z;
            removeAllViews();
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    @Override // android.support.p022v7.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF computeScrollVectorForPosition(int i) {
        if (getChildCount() == 0) {
            return null;
        }
        boolean z = false;
        if (i < getPosition(getChildAt(0))) {
            z = true;
        }
        float o = (z == (this.f13507q ^ true) ? -1.0f : 1.0f) / m55206o();
        if (this.f13496f == 0) {
            return new PointF(o, 0.0f);
        }
        return new PointF(0.0f, o);
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        float f;
        float f2;
        if (state.getItemCount() == 0) {
            removeAndRecycleAllViews(recycler);
            this.f13499i = 0.0f;
            return;
        }
        m55210k();
        m55200u();
        View viewForPosition = recycler.getViewForPosition(0);
        measureChildWithMargins(viewForPosition, 0, 0);
        this.f13494d = this.f13500j.getDecoratedMeasurement(viewForPosition);
        this.f13495e = this.f13500j.getDecoratedMeasurementInOther(viewForPosition);
        this.f13497g = (this.f13500j.getTotalSpace() - this.f13494d) / 2;
        this.f13498h = (m55211j() - this.f13495e) / 2;
        this.f13501k = m55225d();
        m55209l();
        this.f13514x = ((int) Math.abs(m55207n() / this.f13501k)) + 1;
        this.f13515y = ((int) Math.abs(m55208m() / this.f13501k)) + 1;
        SavedState savedState = this.f13510t;
        if (savedState != null) {
            this.f13507q = savedState.f13519c;
            this.f13509s = this.f13510t.f13517a;
            this.f13499i = this.f13510t.f13518b;
        }
        int i = this.f13509s;
        if (i != -1) {
            if (this.f13507q) {
                f = i;
                f2 = -this.f13501k;
            } else {
                f = i;
                f2 = this.f13501k;
            }
            this.f13499i = f * f2;
        }
        detachAndScrapAttachedViews(recycler);
        m55240a(recycler);
    }

    /* renamed from: j */
    public int m55211j() {
        int width;
        int paddingRight;
        if (this.f13496f == 0) {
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
        this.f13510t = null;
        this.f13509s = -1;
    }

    /* renamed from: k */
    void m55210k() {
        if (this.f13500j == null) {
            this.f13500j = OrientationHelper.createOrientationHelper(this, this.f13496f);
        }
    }

    /* renamed from: d */
    private float m55223d(int i) {
        float f;
        float f2;
        if (this.f13507q) {
            f = i;
            f2 = -this.f13501k;
        } else {
            f = i;
            f2 = this.f13501k;
        }
        return f * f2;
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
        this.f13499i = 0.0f;
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        float f;
        float f2;
        this.f13509s = i;
        if (this.f13507q) {
            f = i;
            f2 = -this.f13501k;
        } else {
            f = i;
            f2 = this.f13501k;
        }
        this.f13499i = f * f2;
        requestLayout();
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        return m55199v();
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return m55199v();
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.State state) {
        return m55198w();
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return m55198w();
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        return m55197x();
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return m55197x();
    }

    /* renamed from: v */
    private int m55199v() {
        if (getChildCount() == 0) {
            return 0;
        }
        if (!this.f13508r) {
            return !this.f13507q ? m55205p() : (getItemCount() - m55205p()) - 1;
        }
        float C = m55245C();
        return !this.f13507q ? (int) C : (int) (((getItemCount() - 1) * this.f13501k) + C);
    }

    /* renamed from: w */
    private int m55198w() {
        if (getChildCount() == 0) {
            return 0;
        }
        if (!this.f13508r) {
            return 1;
        }
        return (int) this.f13501k;
    }

    /* renamed from: x */
    private int m55197x() {
        if (getChildCount() == 0) {
            return 0;
        }
        if (!this.f13508r) {
            return getItemCount();
        }
        return (int) (getItemCount() * this.f13501k);
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.f13496f == 1) {
            return 0;
        }
        return m55241a(i, recycler, state);
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.f13496f == 0) {
            return 0;
        }
        return m55241a(i, recycler, state);
    }

    /* renamed from: a */
    private int m55241a(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        float f;
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        m55210k();
        float f2 = i;
        float o = f2 / m55206o();
        if (Math.abs(o) < 1.0E-8f) {
            return 0;
        }
        float f3 = this.f13499i + o;
        if (!this.f13506p && f3 < m55247A()) {
            i = (int) (f2 - ((f3 - m55247A()) * m55206o()));
        } else if (!this.f13506p && f3 > m55195z()) {
            i = (int) ((m55195z() - this.f13499i) * m55206o());
        }
        if (this.f13513w) {
            f = (int) (i / m55206o());
        } else {
            f = i / m55206o();
        }
        this.f13499i += f;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            m55218e(childAt, m55239a(childAt) - f);
        }
        m55240a(recycler);
        return i;
    }

    /* renamed from: a */
    private void m55240a(RecyclerView.Recycler recycler) {
        int i;
        int i2;
        detachAndScrapAttachedViews(recycler);
        int B = this.f13507q ? -m55246B() : m55246B();
        int i3 = B - this.f13514x;
        int i4 = this.f13515y + B;
        if (m55196y()) {
            if (this.f13516z % 2 == 0) {
                i2 = this.f13516z / 2;
                i3 = (B - i2) + 1;
            } else {
                i2 = (this.f13516z - 1) / 2;
                i3 = B - i2;
            }
            i4 = 1 + B + i2;
        }
        int itemCount = getItemCount();
        if (!this.f13506p) {
            if (i3 < 0) {
                if (m55196y()) {
                    i4 = this.f13516z;
                }
                i3 = 0;
            }
            if (i4 > itemCount) {
                i4 = itemCount;
            }
        }
        float f = Float.MIN_VALUE;
        while (i3 < i4) {
            if (m55196y() || !m55219e(m55223d(i3) - this.f13499i)) {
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
                m55233b(viewForPosition);
                float d = m55223d(i3) - this.f13499i;
                m55218e(viewForPosition, d);
                float b = this.f13512v ? m55232b(viewForPosition, d) : i;
                if (b > f) {
                    addView(viewForPosition);
                } else {
                    addView(viewForPosition, 0);
                }
                f = b;
            }
            i3++;
        }
    }

    /* renamed from: y */
    private boolean m55196y() {
        return this.f13516z != -1;
    }

    /* renamed from: e */
    private boolean m55219e(float f) {
        return f > m55208m() || f < m55207n();
    }

    /* renamed from: b */
    private void m55233b(View view) {
        view.setRotation(0.0f);
        view.setRotationY(0.0f);
        view.setRotationX(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setAlpha(1.0f);
    }

    /* renamed from: z */
    private float m55195z() {
        if (!this.f13507q) {
            return (getItemCount() - 1) * this.f13501k;
        }
        return 0.0f;
    }

    /* renamed from: A */
    private float m55247A() {
        if (!this.f13507q) {
            return 0.0f;
        }
        return (-(getItemCount() - 1)) * this.f13501k;
    }

    /* renamed from: e */
    private void m55218e(View view, float f) {
        int c = m55227c(view, f);
        int d = m55222d(view, f);
        if (this.f13496f == 1) {
            int i = this.f13498h;
            int i2 = this.f13497g;
            layoutDecorated(view, i + c, i2 + d, i + c + this.f13495e, i2 + d + this.f13494d);
        } else {
            int i3 = this.f13497g;
            int i4 = this.f13498h;
            layoutDecorated(view, i3 + c, i4 + d, i3 + c + this.f13494d, i4 + d + this.f13495e);
        }
        m55238a(view, f);
    }

    /* renamed from: c */
    protected int m55227c(View view, float f) {
        if (this.f13496f == 1) {
            return 0;
        }
        return (int) f;
    }

    /* renamed from: d */
    protected int m55222d(View view, float f) {
        if (this.f13496f == 1) {
            return (int) f;
        }
        return 0;
    }

    /* renamed from: m */
    protected float m55208m() {
        return this.f13500j.getTotalSpace() - this.f13497g;
    }

    /* renamed from: n */
    protected float m55207n() {
        return ((-this.f13494d) - this.f13500j.getStartAfterPadding()) - this.f13497g;
    }

    /* renamed from: a */
    protected float m55239a(View view) {
        int left;
        int i;
        if (this.f13496f == 1) {
            left = view.getTop();
            i = this.f13497g;
        } else {
            left = view.getLeft();
            i = this.f13497g;
        }
        return left - i;
    }

    /* renamed from: p */
    public int m55205p() {
        int B = m55246B();
        if (!this.f13506p) {
            return Math.abs(B);
        }
        if (!this.f13507q) {
            if (B >= 0) {
                return B % getItemCount();
            }
            return (B % getItemCount()) + getItemCount();
        } else if (B > 0) {
            return getItemCount() - (B % getItemCount());
        } else {
            return (-B) % getItemCount();
        }
    }

    /* renamed from: B */
    private int m55246B() {
        return Math.round(this.f13499i / this.f13501k);
    }

    /* renamed from: C */
    private float m55245C() {
        if (this.f13507q) {
            if (!this.f13506p) {
                return this.f13499i;
            }
            float f = this.f13499i;
            if (f <= 0.0f) {
                return f % (this.f13501k * getItemCount());
            }
            float f2 = this.f13501k;
            return (getItemCount() * (-f2)) + (this.f13499i % (f2 * getItemCount()));
        } else if (!this.f13506p) {
            return this.f13499i;
        } else {
            float f3 = this.f13499i;
            if (f3 >= 0.0f) {
                return f3 % (this.f13501k * getItemCount());
            }
            float f4 = this.f13501k;
            return (getItemCount() * f4) + (this.f13499i % (f4 * getItemCount()));
        }
    }

    /* renamed from: q */
    public int m55204q() {
        float p;
        float o;
        if (this.f13506p) {
            p = (m55246B() * this.f13501k) - this.f13499i;
            o = m55206o();
        } else {
            p = (m55205p() * (!this.f13507q ? this.f13501k : -this.f13501k)) - this.f13499i;
            o = m55206o();
        }
        return (int) (p * o);
    }

    public void setOnPageChangeListener(AbstractC4641a aVar) {
        this.f13502l = aVar;
    }

    /* renamed from: d */
    public void m55221d(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (z != this.f13506p) {
            this.f13506p = z;
            requestLayout();
        }
    }

    /* renamed from: r */
    public boolean m55203r() {
        return this.f13506p;
    }

    /* renamed from: e */
    public void m55217e(boolean z) {
        this.f13508r = z;
    }

    /* renamed from: f */
    public void m55215f(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (this.f13512v != z) {
            this.f13512v = z;
            requestLayout();
        }
    }

    /* renamed from: s */
    public boolean m55202s() {
        return this.f13512v;
    }

    /* renamed from: t */
    public boolean m55201t() {
        return this.f13508r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.example.library.banner.layoutmanager.OverFlyingLayoutManager.SavedState.1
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
        int f13517a;

        /* renamed from: b */
        float f13518b;

        /* renamed from: c */
        boolean f13519c;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f13517a = parcel.readInt();
            this.f13518b = parcel.readFloat();
            this.f13519c = parcel.readInt() != 1 ? false : true;
        }

        public SavedState(SavedState savedState) {
            this.f13517a = savedState.f13517a;
            this.f13518b = savedState.f13518b;
            this.f13519c = savedState.f13519c;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f13517a);
            parcel.writeFloat(this.f13518b);
            parcel.writeInt(this.f13519c ? 1 : 0);
        }
    }
}
