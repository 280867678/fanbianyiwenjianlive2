package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.p022v7.widget.LinearSmoothScroller;
import android.support.p022v7.widget.OrientationHelper;
import android.support.p022v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.flexbox.C6903i;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements RecyclerView.SmoothScroller.ScrollVectorProvider, AbstractC6899e {

    /* renamed from: c */
    private static final String f22871c = "FlexboxLayoutManager";

    /* renamed from: e */
    private static final boolean f22873e = false;

    /* renamed from: A */
    private SparseArray<View> f22874A;

    /* renamed from: B */
    private final Context f22875B;

    /* renamed from: C */
    private View f22876C;

    /* renamed from: D */
    private int f22877D;

    /* renamed from: E */
    private C6903i.C6905a f22878E;

    /* renamed from: f */
    private int f22879f;

    /* renamed from: g */
    private int f22880g;

    /* renamed from: h */
    private int f22881h;

    /* renamed from: i */
    private int f22882i;

    /* renamed from: j */
    private int f22883j;

    /* renamed from: k */
    private boolean f22884k;

    /* renamed from: l */
    private boolean f22885l;

    /* renamed from: m */
    private List<C6901g> f22886m;

    /* renamed from: n */
    private final C6903i f22887n;

    /* renamed from: o */
    private RecyclerView.Recycler f22888o;

    /* renamed from: p */
    private RecyclerView.State f22889p;

    /* renamed from: q */
    private C6892b f22890q;

    /* renamed from: r */
    private C6891a f22891r;

    /* renamed from: s */
    private OrientationHelper f22892s;

    /* renamed from: t */
    private OrientationHelper f22893t;

    /* renamed from: u */
    private SavedState f22894u;

    /* renamed from: v */
    private int f22895v;

    /* renamed from: w */
    private int f22896w;

    /* renamed from: x */
    private int f22897x;

    /* renamed from: y */
    private int f22898y;

    /* renamed from: z */
    private boolean f22899z;

    /* renamed from: b */
    static final /* synthetic */ boolean f22870b = !FlexboxLayoutManager.class.desiredAssertionStatus();

    /* renamed from: d */
    private static final Rect f22872d = new Rect();

    @Override // com.google.android.flexbox.AbstractC6899e
    /* renamed from: a */
    public void mo47164a(C6901g gVar) {
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public int getAlignContent() {
        return 5;
    }

    public FlexboxLayoutManager(Context context) {
        this(context, 0, 1);
    }

    public FlexboxLayoutManager(Context context, int i) {
        this(context, i, 1);
    }

    public FlexboxLayoutManager(Context context, int i, int i2) {
        this.f22883j = -1;
        this.f22886m = new ArrayList();
        this.f22887n = new C6903i(this);
        this.f22891r = new C6891a();
        this.f22895v = -1;
        this.f22896w = Integer.MIN_VALUE;
        this.f22897x = Integer.MIN_VALUE;
        this.f22898y = Integer.MIN_VALUE;
        this.f22874A = new SparseArray<>();
        this.f22877D = -1;
        this.f22878E = new C6903i.C6905a();
        setFlexDirection(i);
        setFlexWrap(i2);
        setAlignItems(4);
        setAutoMeasureEnabled(true);
        this.f22875B = context;
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f22883j = -1;
        this.f22886m = new ArrayList();
        this.f22887n = new C6903i(this);
        this.f22891r = new C6891a();
        this.f22895v = -1;
        this.f22896w = Integer.MIN_VALUE;
        this.f22897x = Integer.MIN_VALUE;
        this.f22898y = Integer.MIN_VALUE;
        this.f22874A = new SparseArray<>();
        this.f22877D = -1;
        this.f22878E = new C6903i.C6905a();
        RecyclerView.LayoutManager.Properties properties = getProperties(context, attributeSet, i, i2);
        int i3 = properties.orientation;
        if (i3 != 0) {
            if (i3 == 1) {
                if (properties.reverseLayout) {
                    setFlexDirection(3);
                } else {
                    setFlexDirection(2);
                }
            }
        } else if (properties.reverseLayout) {
            setFlexDirection(1);
        } else {
            setFlexDirection(0);
        }
        setFlexWrap(1);
        setAlignItems(4);
        setAutoMeasureEnabled(true);
        this.f22875B = context;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public int getFlexDirection() {
        return this.f22879f;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public void setFlexDirection(int i) {
        if (this.f22879f != i) {
            removeAllViews();
            this.f22879f = i;
            this.f22892s = null;
            this.f22893t = null;
            m47254m();
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public int getFlexWrap() {
        return this.f22880g;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public void setFlexWrap(int i) {
        if (i != 2) {
            int i2 = this.f22880g;
            if (i2 != i) {
                if (i2 == 0 || i == 0) {
                    removeAllViews();
                    m47254m();
                }
                this.f22880g = i;
                this.f22892s = null;
                this.f22893t = null;
                requestLayout();
                return;
            }
            return;
        }
        throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public int getJustifyContent() {
        return this.f22881h;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public void setJustifyContent(int i) {
        if (this.f22881h != i) {
            this.f22881h = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public int getAlignItems() {
        return this.f22882i;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public void setAlignItems(int i) {
        int i2 = this.f22882i;
        if (i2 != i) {
            if (i2 == 4 || i == 4) {
                removeAllViews();
                m47254m();
            }
            this.f22882i = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public void setAlignContent(int i) {
        throw new UnsupportedOperationException("Setting the alignContent in the FlexboxLayoutManager is not supported. Use FlexboxLayout if you need to use this attribute.");
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public int getMaxLine() {
        return this.f22883j;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public void setMaxLine(int i) {
        if (this.f22883j != i) {
            this.f22883j = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public List<C6901g> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f22886m.size());
        int size = this.f22886m.size();
        for (int i = 0; i < size; i++) {
            C6901g gVar = this.f22886m.get(i);
            if (gVar.m47158c() != 0) {
                arrayList.add(gVar);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    /* renamed from: a */
    public int mo47166a(View view, int i, int i2) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (mo47171a()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return topDecorationHeight + bottomDecorationHeight;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    /* renamed from: a */
    public int mo47167a(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (mo47171a()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return leftDecorationWidth + rightDecorationWidth;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    /* renamed from: a */
    public void mo47165a(View view, int i, int i2, C6901g gVar) {
        calculateItemDecorationsForChild(view, f22872d);
        if (mo47171a()) {
            int leftDecorationWidth = getLeftDecorationWidth(view) + getRightDecorationWidth(view);
            gVar.f22966e += leftDecorationWidth;
            gVar.f22967f += leftDecorationWidth;
            return;
        }
        int topDecorationHeight = getTopDecorationHeight(view) + getBottomDecorationHeight(view);
        gVar.f22966e += topDecorationHeight;
        gVar.f22967f += topDecorationHeight;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public int getFlexItemCount() {
        return this.f22889p.getItemCount();
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    /* renamed from: a */
    public View mo47170a(int i) {
        View view = this.f22874A.get(i);
        return view != null ? view : this.f22888o.getViewForPosition(i);
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    /* renamed from: b */
    public View mo47163b(int i) {
        return mo47170a(i);
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    /* renamed from: a */
    public int mo47169a(int i, int i2, int i3) {
        return getChildMeasureSpec(getWidth(), getWidthMode(), i2, i3, canScrollHorizontally());
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    /* renamed from: b */
    public int mo47162b(int i, int i2, int i3) {
        return getChildMeasureSpec(getHeight(), getHeightMode(), i2, i3, canScrollVertically());
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public int getLargestMainSize() {
        if (this.f22886m.size() == 0) {
            return 0;
        }
        int i = Integer.MIN_VALUE;
        int size = this.f22886m.size();
        for (int i2 = 0; i2 < size; i2++) {
            i = Math.max(i, this.f22886m.get(i2).f22966e);
        }
        return i;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public int getSumOfCrossSize() {
        int size = this.f22886m.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += this.f22886m.get(i2).f22968g;
        }
        return i;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public void setFlexLines(List<C6901g> list) {
        this.f22886m = list;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public List<C6901g> getFlexLinesInternal() {
        return this.f22886m;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    /* renamed from: a */
    public void mo47168a(int i, View view) {
        this.f22874A.put(i, view);
    }

    @Override // android.support.p022v7.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF computeScrollVectorForPosition(int i) {
        if (getChildCount() == 0) {
            return null;
        }
        int i2 = i < getPosition(getChildAt(0)) ? -1 : 1;
        if (mo47171a()) {
            return new PointF(0.0f, i2);
        }
        return new PointF(i2, 0.0f);
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        SavedState savedState = this.f22894u;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        if (getChildCount() > 0) {
            View i = m47258i();
            savedState2.f22909a = getPosition(i);
            savedState2.f22910b = this.f22892s.getDecoratedStart(i) - this.f22892s.getStartAfterPadding();
        } else {
            savedState2.m47223a();
        }
        return savedState2;
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f22894u = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        super.onItemsAdded(recyclerView, i, i2);
        m47273d(i);
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.onItemsUpdated(recyclerView, i, i2, obj);
        m47273d(i);
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
        super.onItemsUpdated(recyclerView, i, i2);
        m47273d(i);
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        super.onItemsRemoved(recyclerView, i, i2);
        m47273d(i);
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        super.onItemsMoved(recyclerView, i, i2, i3);
        m47273d(Math.min(i, i2));
    }

    /* renamed from: d */
    private void m47273d(int i) {
        int d = m47274d();
        int f = m47265f();
        if (i < f) {
            int childCount = getChildCount();
            this.f22887n.m47114c(childCount);
            this.f22887n.m47127b(childCount);
            this.f22887n.m47110d(childCount);
            if (!f22870b && this.f22887n.f22984a == null) {
                throw new AssertionError();
            } else if (i < this.f22887n.f22984a.length) {
                this.f22877D = i;
                View i2 = m47258i();
                if (i2 != null) {
                    if (d > i || i > f) {
                        this.f22895v = getPosition(i2);
                        if (mo47171a() || !this.f22884k) {
                            this.f22896w = this.f22892s.getDecoratedStart(i2) - this.f22892s.getStartAfterPadding();
                        } else {
                            this.f22896w = this.f22892s.getDecoratedEnd(i2) + this.f22892s.getEndPadding();
                        }
                    }
                }
            }
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i;
        int i2;
        this.f22888o = recycler;
        this.f22889p = state;
        int itemCount = state.getItemCount();
        if (itemCount != 0 || !state.isPreLayout()) {
            m47260h();
            m47256k();
            m47255l();
            this.f22887n.m47114c(itemCount);
            this.f22887n.m47127b(itemCount);
            this.f22887n.m47110d(itemCount);
            this.f22890q.f22933n = false;
            SavedState savedState = this.f22894u;
            if (savedState != null && savedState.m47222a(itemCount)) {
                this.f22895v = this.f22894u.f22909a;
            }
            if (!(this.f22891r.f22918h && this.f22895v == -1 && this.f22894u == null)) {
                this.f22891r.m47213a();
                m47303a(state, this.f22891r);
                this.f22891r.f22918h = true;
            }
            detachAndScrapAttachedViews(recycler);
            if (this.f22891r.f22917g) {
                m47285b(this.f22891r, false, true);
            } else {
                m47297a(this.f22891r, false, true);
            }
            m47268e(itemCount);
            if (this.f22891r.f22917g) {
                m47306a(recycler, state, this.f22890q);
                i2 = this.f22890q.f22928i;
                m47297a(this.f22891r, true, false);
                m47306a(recycler, state, this.f22890q);
                i = this.f22890q.f22928i;
            } else {
                m47306a(recycler, state, this.f22890q);
                i = this.f22890q.f22928i;
                m47285b(this.f22891r, true, false);
                m47306a(recycler, state, this.f22890q);
                i2 = this.f22890q.f22928i;
            }
            if (getChildCount() <= 0) {
                return;
            }
            if (this.f22891r.f22917g) {
                m47308a(i2 + m47292b(i, recycler, state, true), recycler, state, false);
            } else {
                m47292b(i + m47308a(i2, recycler, state, true), recycler, state, false);
            }
        }
    }

    /* renamed from: a */
    private int m47308a(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int i2;
        int startAfterPadding;
        if (mo47171a() || !this.f22884k) {
            int startAfterPadding2 = i - this.f22892s.getStartAfterPadding();
            if (startAfterPadding2 <= 0) {
                return 0;
            }
            i2 = -m47309a(startAfterPadding2, recycler, state);
        } else {
            int endAfterPadding = this.f22892s.getEndAfterPadding() - i;
            if (endAfterPadding <= 0) {
                return 0;
            }
            i2 = m47309a(-endAfterPadding, recycler, state);
        }
        int i3 = i + i2;
        if (!z || (startAfterPadding = i3 - this.f22892s.getStartAfterPadding()) <= 0) {
            return i2;
        }
        this.f22892s.offsetChildren(-startAfterPadding);
        return i2 - startAfterPadding;
    }

    /* renamed from: b */
    private int m47292b(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int i2;
        int endAfterPadding;
        if (!mo47171a() && this.f22884k) {
            int startAfterPadding = i - this.f22892s.getStartAfterPadding();
            if (startAfterPadding <= 0) {
                return 0;
            }
            i2 = m47309a(startAfterPadding, recycler, state);
        } else {
            int endAfterPadding2 = this.f22892s.getEndAfterPadding() - i;
            if (endAfterPadding2 <= 0) {
                return 0;
            }
            i2 = -m47309a(-endAfterPadding2, recycler, state);
        }
        int i3 = i + i2;
        if (!z || (endAfterPadding = this.f22892s.getEndAfterPadding() - i3) <= 0) {
            return i2;
        }
        this.f22892s.offsetChildren(endAfterPadding);
        return endAfterPadding + i2;
    }

    /* renamed from: e */
    private void m47268e(int i) {
        int i2;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int width = getWidth();
        int height = getHeight();
        boolean z = true;
        if (mo47171a()) {
            int i3 = this.f22897x;
            if (i3 == Integer.MIN_VALUE || i3 == width) {
                z = false;
            }
            i2 = this.f22890q.f22925f ? this.f22875B.getResources().getDisplayMetrics().heightPixels : this.f22890q.f22924e;
        } else {
            int i4 = this.f22898y;
            if (i4 == Integer.MIN_VALUE || i4 == height) {
                z = false;
            }
            if (this.f22890q.f22925f) {
                i2 = this.f22875B.getResources().getDisplayMetrics().widthPixels;
            } else {
                i2 = this.f22890q.f22924e;
            }
        }
        int i5 = i2;
        this.f22897x = width;
        this.f22898y = height;
        if (this.f22877D != -1 || (this.f22895v == -1 && !z)) {
            int i6 = this.f22877D;
            int min = i6 != -1 ? Math.min(i6, this.f22891r.f22913c) : this.f22891r.f22913c;
            this.f22878E.m47102a();
            if (mo47171a()) {
                if (this.f22886m.size() > 0) {
                    this.f22887n.m47131a(this.f22886m, min);
                    this.f22887n.m47133a(this.f22878E, makeMeasureSpec, makeMeasureSpec2, i5, min, this.f22891r.f22913c, this.f22886m);
                } else {
                    this.f22887n.m47110d(i);
                    this.f22887n.m47132a(this.f22878E, makeMeasureSpec, makeMeasureSpec2, i5, 0, this.f22886m);
                }
            } else if (this.f22886m.size() > 0) {
                this.f22887n.m47131a(this.f22886m, min);
                this.f22887n.m47133a(this.f22878E, makeMeasureSpec2, makeMeasureSpec, i5, min, this.f22891r.f22913c, this.f22886m);
            } else {
                this.f22887n.m47110d(i);
                this.f22887n.m47112c(this.f22878E, makeMeasureSpec, makeMeasureSpec2, i5, 0, this.f22886m);
            }
            this.f22886m = this.f22878E.f22989a;
            this.f22887n.m47150a(makeMeasureSpec, makeMeasureSpec2, min);
            this.f22887n.m47152a(min);
        } else if (!this.f22891r.f22917g) {
            this.f22886m.clear();
            if (f22870b || this.f22887n.f22984a != null) {
                this.f22878E.m47102a();
                if (mo47171a()) {
                    this.f22887n.m47116b(this.f22878E, makeMeasureSpec, makeMeasureSpec2, i5, this.f22891r.f22913c, this.f22886m);
                } else {
                    this.f22887n.m47108d(this.f22878E, makeMeasureSpec, makeMeasureSpec2, i5, this.f22891r.f22913c, this.f22886m);
                }
                this.f22886m = this.f22878E.f22989a;
                this.f22887n.m47151a(makeMeasureSpec, makeMeasureSpec2);
                this.f22887n.m47153a();
                this.f22891r.f22914d = this.f22887n.f22984a[this.f22891r.f22913c];
                this.f22890q.f22926g = this.f22891r.f22914d;
                return;
            }
            throw new AssertionError();
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.f22894u = null;
        this.f22895v = -1;
        this.f22896w = Integer.MIN_VALUE;
        this.f22877D = -1;
        this.f22891r.m47213a();
        this.f22874A.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m47293b() {
        return this.f22884k;
    }

    /* renamed from: h */
    private void m47260h() {
        int layoutDirection = getLayoutDirection();
        int i = this.f22879f;
        boolean z = false;
        if (i == 0) {
            this.f22884k = layoutDirection == 1;
            if (this.f22880g == 2) {
                z = true;
            }
            this.f22885l = z;
        } else if (i == 1) {
            this.f22884k = layoutDirection != 1;
            if (this.f22880g == 2) {
                z = true;
            }
            this.f22885l = z;
        } else if (i == 2) {
            this.f22884k = layoutDirection == 1;
            if (this.f22880g == 2) {
                this.f22884k = !this.f22884k;
            }
            this.f22885l = false;
        } else if (i != 3) {
            this.f22884k = false;
            this.f22885l = false;
        } else {
            if (layoutDirection == 1) {
                z = true;
            }
            this.f22884k = z;
            if (this.f22880g == 2) {
                this.f22884k = !this.f22884k;
            }
            this.f22885l = true;
        }
    }

    /* renamed from: a */
    private void m47303a(RecyclerView.State state, C6891a aVar) {
        if (!m47302a(state, aVar, this.f22894u) && !m47289b(state, aVar)) {
            aVar.m47207b();
            aVar.f22913c = 0;
            aVar.f22914d = 0;
        }
    }

    /* renamed from: a */
    private boolean m47302a(RecyclerView.State state, C6891a aVar, SavedState savedState) {
        int i;
        int i2;
        if (f22870b || this.f22887n.f22984a != null) {
            boolean z = false;
            if (!state.isPreLayout() && (i = this.f22895v) != -1) {
                if (i < 0 || i >= state.getItemCount()) {
                    this.f22895v = -1;
                    this.f22896w = Integer.MIN_VALUE;
                } else {
                    aVar.f22913c = this.f22895v;
                    aVar.f22914d = this.f22887n.f22984a[aVar.f22913c];
                    SavedState savedState2 = this.f22894u;
                    if (savedState2 != null && savedState2.m47222a(state.getItemCount())) {
                        aVar.f22915e = this.f22892s.getStartAfterPadding() + savedState.f22910b;
                        aVar.f22919i = true;
                        aVar.f22914d = -1;
                        return true;
                    } else if (this.f22896w == Integer.MIN_VALUE) {
                        View findViewByPosition = findViewByPosition(this.f22895v);
                        if (findViewByPosition == null) {
                            if (getChildCount() > 0) {
                                if (this.f22895v < getPosition(getChildAt(0))) {
                                    z = true;
                                }
                                aVar.f22917g = z;
                            }
                            aVar.m47207b();
                        } else if (this.f22892s.getDecoratedMeasurement(findViewByPosition) > this.f22892s.getTotalSpace()) {
                            aVar.m47207b();
                            return true;
                        } else if (this.f22892s.getDecoratedStart(findViewByPosition) - this.f22892s.getStartAfterPadding() < 0) {
                            aVar.f22915e = this.f22892s.getStartAfterPadding();
                            aVar.f22917g = false;
                            return true;
                        } else if (this.f22892s.getEndAfterPadding() - this.f22892s.getDecoratedEnd(findViewByPosition) < 0) {
                            aVar.f22915e = this.f22892s.getEndAfterPadding();
                            aVar.f22917g = true;
                            return true;
                        } else {
                            if (aVar.f22917g) {
                                i2 = this.f22892s.getDecoratedEnd(findViewByPosition) + this.f22892s.getTotalSpaceChange();
                            } else {
                                i2 = this.f22892s.getDecoratedStart(findViewByPosition);
                            }
                            aVar.f22915e = i2;
                        }
                        return true;
                    } else {
                        if (mo47171a() || !this.f22884k) {
                            aVar.f22915e = this.f22892s.getStartAfterPadding() + this.f22896w;
                        } else {
                            aVar.f22915e = this.f22896w - this.f22892s.getEndPadding();
                        }
                        return true;
                    }
                }
            }
            return false;
        }
        throw new AssertionError();
    }

    /* renamed from: b */
    private boolean m47289b(RecyclerView.State state, C6891a aVar) {
        View view;
        int i;
        boolean z = false;
        if (getChildCount() == 0) {
            return false;
        }
        if (aVar.f22917g) {
            view = m47261g(state.getItemCount());
        } else {
            view = m47264f(state.getItemCount());
        }
        if (view == null) {
            return false;
        }
        aVar.m47212a(view);
        if (!state.isPreLayout() && supportsPredictiveItemAnimations()) {
            if (this.f22892s.getDecoratedStart(view) >= this.f22892s.getEndAfterPadding() || this.f22892s.getDecoratedEnd(view) < this.f22892s.getStartAfterPadding()) {
                z = true;
            }
            if (z) {
                if (aVar.f22917g) {
                    i = this.f22892s.getEndAfterPadding();
                } else {
                    i = this.f22892s.getStartAfterPadding();
                }
                aVar.f22915e = i;
            }
        }
        return true;
    }

    /* renamed from: f */
    private View m47264f(int i) {
        if (f22870b || this.f22887n.f22984a != null) {
            View c = m47280c(0, getChildCount(), i);
            if (c == null) {
                return null;
            }
            int i2 = this.f22887n.f22984a[getPosition(c)];
            if (i2 == -1) {
                return null;
            }
            return m47299a(c, this.f22886m.get(i2));
        }
        throw new AssertionError();
    }

    /* renamed from: g */
    private View m47261g(int i) {
        if (f22870b || this.f22887n.f22984a != null) {
            View c = m47280c(getChildCount() - 1, -1, i);
            if (c == null) {
                return null;
            }
            return m47286b(c, this.f22886m.get(this.f22887n.f22984a[getPosition(c)]));
        }
        throw new AssertionError();
    }

    /* renamed from: c */
    private View m47280c(int i, int i2, int i3) {
        m47256k();
        m47255l();
        int startAfterPadding = this.f22892s.getStartAfterPadding();
        int endAfterPadding = this.f22892s.getEndAfterPadding();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View childAt = getChildAt(i);
            int position = getPosition(childAt);
            if (position >= 0 && position < i3) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else if (this.f22892s.getDecoratedStart(childAt) >= startAfterPadding && this.f22892s.getDecoratedEnd(childAt) <= endAfterPadding) {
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

    /* renamed from: i */
    private View m47258i() {
        return getChildAt(0);
    }

    /* renamed from: a */
    private int m47306a(RecyclerView.Recycler recycler, RecyclerView.State state, C6892b bVar) {
        if (bVar.f22929j != Integer.MIN_VALUE) {
            if (bVar.f22924e < 0) {
                bVar.f22929j += bVar.f22924e;
            }
            m47305a(recycler, bVar);
        }
        int i = bVar.f22924e;
        int i2 = bVar.f22924e;
        int i3 = 0;
        boolean a = mo47171a();
        while (true) {
            if ((i2 > 0 || this.f22890q.f22925f) && bVar.m47194a(state, this.f22886m)) {
                C6901g gVar = this.f22886m.get(bVar.f22926g);
                bVar.f22927h = gVar.f22976o;
                i3 += m47295a(gVar, bVar);
                if (a || !this.f22884k) {
                    bVar.f22928i += gVar.m47159b() * bVar.f22932m;
                } else {
                    bVar.f22928i -= gVar.m47159b() * bVar.f22932m;
                }
                i2 -= gVar.m47159b();
            }
        }
        bVar.f22924e -= i3;
        if (bVar.f22929j != Integer.MIN_VALUE) {
            bVar.f22929j += i3;
            if (bVar.f22924e < 0) {
                bVar.f22929j += bVar.f22924e;
            }
            m47305a(recycler, bVar);
        }
        return i - bVar.f22924e;
    }

    /* renamed from: a */
    private void m47305a(RecyclerView.Recycler recycler, C6892b bVar) {
        if (bVar.f22933n) {
            if (bVar.f22932m == -1) {
                m47279c(recycler, bVar);
            } else {
                m47291b(recycler, bVar);
            }
        }
    }

    /* renamed from: b */
    private void m47291b(RecyclerView.Recycler recycler, C6892b bVar) {
        if (bVar.f22929j >= 0) {
            if (f22870b || this.f22887n.f22984a != null) {
                int childCount = getChildCount();
                if (childCount != 0) {
                    int i = this.f22887n.f22984a[getPosition(getChildAt(0))];
                    if (i != -1) {
                        C6901g gVar = this.f22886m.get(i);
                        int i2 = i;
                        int i3 = 0;
                        int i4 = -1;
                        while (i3 < childCount) {
                            View childAt = getChildAt(i3);
                            if (!m47301a(childAt, bVar.f22929j)) {
                                break;
                            }
                            if (gVar.f22977p == getPosition(childAt)) {
                                if (i2 >= this.f22886m.size() - 1) {
                                    break;
                                }
                                i2 += bVar.f22932m;
                                gVar = this.f22886m.get(i2);
                                i4 = i3;
                            }
                            i3++;
                        }
                        i3 = i4;
                        m47307a(recycler, 0, i3);
                        return;
                    }
                    return;
                }
                return;
            }
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    private boolean m47301a(View view, int i) {
        return (mo47171a() || !this.f22884k) ? this.f22892s.getDecoratedEnd(view) <= i : this.f22892s.getEnd() - this.f22892s.getDecoratedStart(view) <= i;
    }

    /* renamed from: c */
    private void m47279c(RecyclerView.Recycler recycler, C6892b bVar) {
        if (bVar.f22929j >= 0) {
            if (f22870b || this.f22887n.f22984a != null) {
                this.f22892s.getEnd();
                int unused = bVar.f22929j;
                int childCount = getChildCount();
                if (childCount != 0) {
                    int i = childCount - 1;
                    int i2 = this.f22887n.f22984a[getPosition(getChildAt(i))];
                    if (i2 != -1) {
                        C6901g gVar = this.f22886m.get(i2);
                        int i3 = childCount;
                        int i4 = i;
                        while (i4 >= 0) {
                            View childAt = getChildAt(i4);
                            if (!m47287b(childAt, bVar.f22929j)) {
                                break;
                            }
                            if (gVar.f22976o == getPosition(childAt)) {
                                if (i2 <= 0) {
                                    break;
                                }
                                i2 += bVar.f22932m;
                                gVar = this.f22886m.get(i2);
                                i3 = i4;
                            }
                            i4--;
                        }
                        i4 = i3;
                        m47307a(recycler, i4, i);
                        return;
                    }
                    return;
                }
                return;
            }
            throw new AssertionError();
        }
    }

    /* renamed from: b */
    private boolean m47287b(View view, int i) {
        return (mo47171a() || !this.f22884k) ? this.f22892s.getDecoratedStart(view) >= this.f22892s.getEnd() - i : this.f22892s.getDecoratedEnd(view) <= i;
    }

    /* renamed from: a */
    private void m47307a(RecyclerView.Recycler recycler, int i, int i2) {
        while (i2 >= i) {
            removeAndRecycleViewAt(i2, recycler);
            i2--;
        }
    }

    /* renamed from: a */
    private int m47295a(C6901g gVar, C6892b bVar) {
        if (mo47171a()) {
            return m47283b(gVar, bVar);
        }
        return m47275c(gVar, bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00eb  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int m47283b(com.google.android.flexbox.C6901g r22, com.google.android.flexbox.FlexboxLayoutManager.C6892b r23) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.m47283b(com.google.android.flexbox.g, com.google.android.flexbox.FlexboxLayoutManager$b):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00f3  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int m47275c(com.google.android.flexbox.C6901g r26, com.google.android.flexbox.FlexboxLayoutManager.C6892b r27) {
        /*
            Method dump skipped, instructions count: 571
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.m47275c(com.google.android.flexbox.g, com.google.android.flexbox.FlexboxLayoutManager$b):int");
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    /* renamed from: a */
    public boolean mo47171a() {
        int i = this.f22879f;
        return i == 0 || i == 1;
    }

    /* renamed from: a */
    private void m47297a(C6891a aVar, boolean z, boolean z2) {
        if (z2) {
            m47257j();
        } else {
            this.f22890q.f22925f = false;
        }
        if (mo47171a() || !this.f22884k) {
            this.f22890q.f22924e = this.f22892s.getEndAfterPadding() - aVar.f22915e;
        } else {
            this.f22890q.f22924e = aVar.f22915e - getPaddingRight();
        }
        this.f22890q.f22927h = aVar.f22913c;
        this.f22890q.f22931l = 1;
        this.f22890q.f22932m = 1;
        this.f22890q.f22928i = aVar.f22915e;
        this.f22890q.f22929j = Integer.MIN_VALUE;
        this.f22890q.f22926g = aVar.f22914d;
        if (z && this.f22886m.size() > 1 && aVar.f22914d >= 0 && aVar.f22914d < this.f22886m.size() - 1) {
            C6892b.m47174i(this.f22890q);
            this.f22890q.f22927h += this.f22886m.get(aVar.f22914d).m47158c();
        }
    }

    /* renamed from: b */
    private void m47285b(C6891a aVar, boolean z, boolean z2) {
        if (z2) {
            m47257j();
        } else {
            this.f22890q.f22925f = false;
        }
        if (mo47171a() || !this.f22884k) {
            this.f22890q.f22924e = aVar.f22915e - this.f22892s.getStartAfterPadding();
        } else {
            this.f22890q.f22924e = (this.f22876C.getWidth() - aVar.f22915e) - this.f22892s.getStartAfterPadding();
        }
        this.f22890q.f22927h = aVar.f22913c;
        this.f22890q.f22931l = 1;
        this.f22890q.f22932m = -1;
        this.f22890q.f22928i = aVar.f22915e;
        this.f22890q.f22929j = Integer.MIN_VALUE;
        this.f22890q.f22926g = aVar.f22914d;
        if (z && aVar.f22914d > 0 && this.f22886m.size() > aVar.f22914d) {
            C6892b.m47173j(this.f22890q);
            this.f22890q.f22927h -= this.f22886m.get(aVar.f22914d).m47158c();
        }
    }

    /* renamed from: j */
    private void m47257j() {
        int i;
        if (mo47171a()) {
            i = getHeightMode();
        } else {
            i = getWidthMode();
        }
        this.f22890q.f22925f = i == 0 || i == Integer.MIN_VALUE;
    }

    /* renamed from: k */
    private void m47256k() {
        if (this.f22892s == null) {
            if (mo47171a()) {
                if (this.f22880g == 0) {
                    this.f22892s = OrientationHelper.createHorizontalHelper(this);
                    this.f22893t = OrientationHelper.createVerticalHelper(this);
                    return;
                }
                this.f22892s = OrientationHelper.createVerticalHelper(this);
                this.f22893t = OrientationHelper.createHorizontalHelper(this);
            } else if (this.f22880g == 0) {
                this.f22892s = OrientationHelper.createVerticalHelper(this);
                this.f22893t = OrientationHelper.createHorizontalHelper(this);
            } else {
                this.f22892s = OrientationHelper.createHorizontalHelper(this);
                this.f22893t = OrientationHelper.createVerticalHelper(this);
            }
        }
    }

    /* renamed from: l */
    private void m47255l() {
        if (this.f22890q == null) {
            this.f22890q = new C6892b();
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        this.f22895v = i;
        this.f22896w = Integer.MIN_VALUE;
        SavedState savedState = this.f22894u;
        if (savedState != null) {
            savedState.m47223a();
        }
        requestLayout();
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    /* renamed from: c */
    public boolean m47282c() {
        return this.f22899z;
    }

    /* renamed from: a */
    public void m47294a(boolean z) {
        this.f22899z = z;
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f22876C = (View) recyclerView.getParent();
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        if (this.f22899z) {
            removeAndRecycleAllViews(recycler);
            recycler.clear();
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return !mo47171a() || getWidth() > this.f22876C.getWidth();
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return mo47171a() || getHeight() > this.f22876C.getHeight();
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (!mo47171a()) {
            int a = m47309a(i, recycler, state);
            this.f22874A.clear();
            return a;
        }
        int h = m47259h(i);
        this.f22891r.f22916f += h;
        this.f22893t.offsetChildren(-h);
        return h;
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (mo47171a()) {
            int a = m47309a(i, recycler, state);
            this.f22874A.clear();
            return a;
        }
        int h = m47259h(i);
        this.f22891r.f22916f += h;
        this.f22893t.offsetChildren(-h);
        return h;
    }

    /* renamed from: a */
    private int m47309a(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        m47256k();
        int i2 = 1;
        this.f22890q.f22933n = true;
        boolean z = !mo47171a() && this.f22884k;
        if (!z ? i <= 0 : i >= 0) {
            i2 = -1;
        }
        int abs = Math.abs(i);
        m47311a(i2, abs);
        int a = this.f22890q.f22929j + m47306a(recycler, state, this.f22890q);
        if (a < 0) {
            return 0;
        }
        if (z) {
            if (abs > a) {
                i = (-i2) * a;
            }
        } else if (abs > a) {
            i = i2 * a;
        }
        this.f22892s.offsetChildren(-i);
        this.f22890q.f22930k = i;
        return i;
    }

    /* renamed from: h */
    private int m47259h(int i) {
        int i2;
        boolean z = false;
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        m47256k();
        boolean a = mo47171a();
        int width = a ? this.f22876C.getWidth() : this.f22876C.getHeight();
        int width2 = a ? getWidth() : getHeight();
        if (getLayoutDirection() == 1) {
            z = true;
        }
        if (z) {
            int abs = Math.abs(i);
            if (i < 0) {
                i2 = Math.min((width2 + this.f22891r.f22916f) - width, abs);
            } else if (this.f22891r.f22916f + i <= 0) {
                return i;
            } else {
                i2 = this.f22891r.f22916f;
            }
        } else if (i > 0) {
            return Math.min((width2 - this.f22891r.f22916f) - width, i);
        } else {
            if (this.f22891r.f22916f + i >= 0) {
                return i;
            }
            i2 = this.f22891r.f22916f;
        }
        return -i2;
    }

    /* renamed from: a */
    private void m47311a(int i, int i2) {
        if (f22870b || this.f22887n.f22984a != null) {
            this.f22890q.f22932m = i;
            boolean a = mo47171a();
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
            int i3 = 0;
            boolean z = !a && this.f22884k;
            if (i == 1) {
                View childAt = getChildAt(getChildCount() - 1);
                this.f22890q.f22928i = this.f22892s.getDecoratedEnd(childAt);
                int position = getPosition(childAt);
                View b = m47286b(childAt, this.f22886m.get(this.f22887n.f22984a[position]));
                this.f22890q.f22931l = 1;
                C6892b bVar = this.f22890q;
                bVar.f22927h = position + bVar.f22931l;
                if (this.f22887n.f22984a.length <= this.f22890q.f22927h) {
                    this.f22890q.f22926g = -1;
                } else {
                    this.f22890q.f22926g = this.f22887n.f22984a[this.f22890q.f22927h];
                }
                if (z) {
                    this.f22890q.f22928i = this.f22892s.getDecoratedStart(b);
                    this.f22890q.f22929j = (-this.f22892s.getDecoratedStart(b)) + this.f22892s.getStartAfterPadding();
                    C6892b bVar2 = this.f22890q;
                    if (bVar2.f22929j >= 0) {
                        i3 = this.f22890q.f22929j;
                    }
                    bVar2.f22929j = i3;
                } else {
                    this.f22890q.f22928i = this.f22892s.getDecoratedEnd(b);
                    this.f22890q.f22929j = this.f22892s.getDecoratedEnd(b) - this.f22892s.getEndAfterPadding();
                }
                if ((this.f22890q.f22926g == -1 || this.f22890q.f22926g > this.f22886m.size() - 1) && this.f22890q.f22927h <= getFlexItemCount()) {
                    int i4 = i2 - this.f22890q.f22929j;
                    this.f22878E.m47102a();
                    if (i4 > 0) {
                        if (a) {
                            this.f22887n.m47132a(this.f22878E, makeMeasureSpec, makeMeasureSpec2, i4, this.f22890q.f22927h, this.f22886m);
                        } else {
                            this.f22887n.m47112c(this.f22878E, makeMeasureSpec, makeMeasureSpec2, i4, this.f22890q.f22927h, this.f22886m);
                        }
                        this.f22887n.m47150a(makeMeasureSpec, makeMeasureSpec2, this.f22890q.f22927h);
                        this.f22887n.m47152a(this.f22890q.f22927h);
                    }
                }
            } else {
                View childAt2 = getChildAt(0);
                this.f22890q.f22928i = this.f22892s.getDecoratedStart(childAt2);
                int position2 = getPosition(childAt2);
                View a2 = m47299a(childAt2, this.f22886m.get(this.f22887n.f22984a[position2]));
                this.f22890q.f22931l = 1;
                int i5 = this.f22887n.f22984a[position2];
                if (i5 == -1) {
                    i5 = 0;
                }
                if (i5 > 0) {
                    this.f22890q.f22927h = position2 - this.f22886m.get(i5 - 1).m47158c();
                } else {
                    this.f22890q.f22927h = -1;
                }
                this.f22890q.f22926g = i5 > 0 ? i5 - 1 : 0;
                if (z) {
                    this.f22890q.f22928i = this.f22892s.getDecoratedEnd(a2);
                    this.f22890q.f22929j = this.f22892s.getDecoratedEnd(a2) - this.f22892s.getEndAfterPadding();
                    C6892b bVar3 = this.f22890q;
                    if (bVar3.f22929j >= 0) {
                        i3 = this.f22890q.f22929j;
                    }
                    bVar3.f22929j = i3;
                } else {
                    this.f22890q.f22928i = this.f22892s.getDecoratedStart(a2);
                    this.f22890q.f22929j = (-this.f22892s.getDecoratedStart(a2)) + this.f22892s.getStartAfterPadding();
                }
            }
            C6892b bVar4 = this.f22890q;
            bVar4.f22924e = i2 - bVar4.f22929j;
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    private View m47299a(View view, C6901g gVar) {
        boolean a = mo47171a();
        int i = gVar.f22969h;
        for (int i2 = 1; i2 < i; i2++) {
            View childAt = getChildAt(i2);
            if (!(childAt == null || childAt.getVisibility() == 8)) {
                if (!this.f22884k || a) {
                    if (this.f22892s.getDecoratedStart(view) <= this.f22892s.getDecoratedStart(childAt)) {
                    }
                    view = childAt;
                } else {
                    if (this.f22892s.getDecoratedEnd(view) >= this.f22892s.getDecoratedEnd(childAt)) {
                    }
                    view = childAt;
                }
            }
        }
        return view;
    }

    /* renamed from: b */
    private View m47286b(View view, C6901g gVar) {
        boolean a = mo47171a();
        int childCount = (getChildCount() - gVar.f22969h) - 1;
        for (int childCount2 = getChildCount() - 2; childCount2 > childCount; childCount2--) {
            View childAt = getChildAt(childCount2);
            if (!(childAt == null || childAt.getVisibility() == 8)) {
                if (!this.f22884k || a) {
                    if (this.f22892s.getDecoratedEnd(view) >= this.f22892s.getDecoratedEnd(childAt)) {
                    }
                    view = childAt;
                } else {
                    if (this.f22892s.getDecoratedStart(view) <= this.f22892s.getDecoratedStart(childAt)) {
                    }
                    view = childAt;
                }
            }
        }
        return view;
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.State state) {
        return m47304a(state);
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return m47304a(state);
    }

    /* renamed from: a */
    private int m47304a(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        m47256k();
        View f = m47264f(itemCount);
        View g = m47261g(itemCount);
        if (state.getItemCount() == 0 || f == null || g == null) {
            return 0;
        }
        return Math.min(this.f22892s.getTotalSpace(), this.f22892s.getDecoratedEnd(g) - this.f22892s.getDecoratedStart(f));
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        m47290b(state);
        return m47290b(state);
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return m47290b(state);
    }

    /* renamed from: b */
    private int m47290b(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View f = m47264f(itemCount);
        View g = m47261g(itemCount);
        if (!(state.getItemCount() == 0 || f == null || g == null)) {
            if (f22870b || this.f22887n.f22984a != null) {
                int position = getPosition(f);
                int position2 = getPosition(g);
                int abs = Math.abs(this.f22892s.getDecoratedEnd(g) - this.f22892s.getDecoratedStart(f));
                int i = this.f22887n.f22984a[position];
                if (!(i == 0 || i == -1)) {
                    return Math.round((i * (abs / ((this.f22887n.f22984a[position2] - i) + 1))) + (this.f22892s.getStartAfterPadding() - this.f22892s.getDecoratedStart(f)));
                }
            } else {
                throw new AssertionError();
            }
        }
        return 0;
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        return m47278c(state);
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return m47278c(state);
    }

    /* renamed from: c */
    private int m47278c(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View f = m47264f(itemCount);
        View g = m47261g(itemCount);
        if (state.getItemCount() == 0 || f == null || g == null) {
            return 0;
        }
        if (f22870b || this.f22887n.f22984a != null) {
            int d = m47274d();
            return (int) ((Math.abs(this.f22892s.getDecoratedEnd(g) - this.f22892s.getDecoratedStart(f)) / ((m47265f() - d) + 1)) * state.getItemCount());
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    private boolean m47300a(View view, int i, int i2, RecyclerView.LayoutParams layoutParams) {
        return view.isLayoutRequested() || !isMeasurementCacheEnabled() || !m47272d(view.getWidth(), i, layoutParams.width) || !m47272d(view.getHeight(), i2, layoutParams.height);
    }

    /* renamed from: d */
    private static boolean m47272d(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    /* renamed from: m */
    private void m47254m() {
        this.f22886m.clear();
        this.f22891r.m47213a();
        this.f22891r.f22916f = 0;
    }

    /* renamed from: b */
    private int m47288b(View view) {
        return getDecoratedLeft(view) - ((RecyclerView.LayoutParams) view.getLayoutParams()).leftMargin;
    }

    /* renamed from: c */
    private int m47277c(View view) {
        return getDecoratedRight(view) + ((RecyclerView.LayoutParams) view.getLayoutParams()).rightMargin;
    }

    /* renamed from: d */
    private int m47271d(View view) {
        return getDecoratedTop(view) - ((RecyclerView.LayoutParams) view.getLayoutParams()).topMargin;
    }

    /* renamed from: e */
    private int m47267e(View view) {
        return getDecoratedBottom(view) + ((RecyclerView.LayoutParams) view.getLayoutParams()).bottomMargin;
    }

    /* renamed from: a */
    private boolean m47298a(View view, boolean z) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        int b = m47288b(view);
        int d = m47271d(view);
        int c = m47277c(view);
        int e = m47267e(view);
        return z ? (paddingLeft <= b && width >= c) && (paddingTop <= d && height >= e) : (b >= width || c >= paddingLeft) && (d >= height || e >= paddingTop);
    }

    /* renamed from: d */
    public int m47274d() {
        View a = m47310a(0, getChildCount(), false);
        if (a == null) {
            return -1;
        }
        return getPosition(a);
    }

    /* renamed from: e */
    public int m47269e() {
        View a = m47310a(0, getChildCount(), true);
        if (a == null) {
            return -1;
        }
        return getPosition(a);
    }

    /* renamed from: f */
    public int m47265f() {
        View a = m47310a(getChildCount() - 1, -1, false);
        if (a == null) {
            return -1;
        }
        return getPosition(a);
    }

    /* renamed from: g */
    public int m47262g() {
        View a = m47310a(getChildCount() - 1, -1, true);
        if (a == null) {
            return -1;
        }
        return getPosition(a);
    }

    /* renamed from: a */
    private View m47310a(int i, int i2, boolean z) {
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View childAt = getChildAt(i);
            if (m47298a(childAt, z)) {
                return childAt;
            }
            i += i3;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m47281c(int i) {
        if (f22870b || this.f22887n.f22984a != null) {
            return this.f22887n.f22984a[i];
        }
        throw new AssertionError();
    }

    /* loaded from: classes4.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new Parcelable.Creator<LayoutParams>() { // from class: com.google.android.flexbox.FlexboxLayoutManager.LayoutParams.1
            /* renamed from: a */
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            /* renamed from: a */
            public LayoutParams[] newArray(int i) {
                return new LayoutParams[i];
            }
        };

        /* renamed from: f */
        private float f22900f;

        /* renamed from: g */
        private float f22901g;

        /* renamed from: h */
        private int f22902h;

        /* renamed from: i */
        private float f22903i;

        /* renamed from: j */
        private int f22904j;

        /* renamed from: k */
        private int f22905k;

        /* renamed from: l */
        private int f22906l;

        /* renamed from: m */
        private int f22907m;

        /* renamed from: n */
        private boolean f22908n;

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: c */
        public int mo47246c() {
            return 1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: a */
        public int mo47253a() {
            return this.width;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: a */
        public void mo47251a(int i) {
            this.width = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: b */
        public int mo47249b() {
            return this.height;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: b */
        public void mo47247b(int i) {
            this.height = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: d */
        public float mo47243d() {
            return this.f22900f;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: a */
        public void mo47252a(float f) {
            this.f22900f = f;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: e */
        public float mo47241e() {
            return this.f22901g;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: b */
        public void mo47248b(float f) {
            this.f22901g = f;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: f */
        public int mo47239f() {
            return this.f22902h;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: d */
        public void mo47242d(int i) {
            this.f22902h = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: g */
        public int mo47237g() {
            return this.f22904j;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: e */
        public void mo47240e(int i) {
            this.f22904j = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: h */
        public int mo47235h() {
            return this.f22905k;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: f */
        public void mo47238f(int i) {
            this.f22905k = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: i */
        public int mo47233i() {
            return this.f22906l;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: g */
        public void mo47236g(int i) {
            this.f22906l = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: j */
        public int mo47232j() {
            return this.f22907m;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: h */
        public void mo47234h(int i) {
            this.f22907m = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: k */
        public boolean mo47231k() {
            return this.f22908n;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: a */
        public void mo47250a(boolean z) {
            this.f22908n = z;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: l */
        public float mo47230l() {
            return this.f22903i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: c */
        public void mo47245c(float f) {
            this.f22903i = f;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: m */
        public int mo47229m() {
            return this.leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: n */
        public int mo47228n() {
            return this.topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: o */
        public int mo47227o() {
            return this.rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: p */
        public int mo47226p() {
            return this.bottomMargin;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f22900f = 0.0f;
            this.f22901g = 1.0f;
            this.f22902h = -1;
            this.f22903i = -1.0f;
            this.f22906l = 16777215;
            this.f22907m = 16777215;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f22900f = 0.0f;
            this.f22901g = 1.0f;
            this.f22902h = -1;
            this.f22903i = -1.0f;
            this.f22906l = 16777215;
            this.f22907m = 16777215;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f22900f = 0.0f;
            this.f22901g = 1.0f;
            this.f22902h = -1;
            this.f22903i = -1.0f;
            this.f22906l = 16777215;
            this.f22907m = 16777215;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f22900f = 0.0f;
            this.f22901g = 1.0f;
            this.f22902h = -1;
            this.f22903i = -1.0f;
            this.f22906l = 16777215;
            this.f22907m = 16777215;
        }

        public LayoutParams(RecyclerView.LayoutParams layoutParams) {
            super(layoutParams);
            this.f22900f = 0.0f;
            this.f22901g = 1.0f;
            this.f22902h = -1;
            this.f22903i = -1.0f;
            this.f22906l = 16777215;
            this.f22907m = 16777215;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((RecyclerView.LayoutParams) layoutParams);
            this.f22900f = 0.0f;
            this.f22901g = 1.0f;
            this.f22902h = -1;
            this.f22903i = -1.0f;
            this.f22906l = 16777215;
            this.f22907m = 16777215;
            this.f22900f = layoutParams.f22900f;
            this.f22901g = layoutParams.f22901g;
            this.f22902h = layoutParams.f22902h;
            this.f22903i = layoutParams.f22903i;
            this.f22904j = layoutParams.f22904j;
            this.f22905k = layoutParams.f22905k;
            this.f22906l = layoutParams.f22906l;
            this.f22907m = layoutParams.f22907m;
            this.f22908n = layoutParams.f22908n;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: c */
        public void mo47244c(int i) {
            throw new UnsupportedOperationException("Setting the order in the FlexboxLayoutManager is not supported. Use FlexboxLayout if you need to reorder using the attribute.");
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeFloat(this.f22900f);
            parcel.writeFloat(this.f22901g);
            parcel.writeInt(this.f22902h);
            parcel.writeFloat(this.f22903i);
            parcel.writeInt(this.f22904j);
            parcel.writeInt(this.f22905k);
            parcel.writeInt(this.f22906l);
            parcel.writeInt(this.f22907m);
            parcel.writeByte(this.f22908n ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.bottomMargin);
            parcel.writeInt(this.leftMargin);
            parcel.writeInt(this.rightMargin);
            parcel.writeInt(this.topMargin);
            parcel.writeInt(this.height);
            parcel.writeInt(this.width);
        }

        protected LayoutParams(Parcel parcel) {
            super(-2, -2);
            this.f22900f = 0.0f;
            this.f22901g = 1.0f;
            this.f22902h = -1;
            this.f22903i = -1.0f;
            this.f22906l = 16777215;
            this.f22907m = 16777215;
            this.f22900f = parcel.readFloat();
            this.f22901g = parcel.readFloat();
            this.f22902h = parcel.readInt();
            this.f22903i = parcel.readFloat();
            this.f22904j = parcel.readInt();
            this.f22905k = parcel.readInt();
            this.f22906l = parcel.readInt();
            this.f22907m = parcel.readInt();
            this.f22908n = parcel.readByte() != 0;
            this.bottomMargin = parcel.readInt();
            this.leftMargin = parcel.readInt();
            this.rightMargin = parcel.readInt();
            this.topMargin = parcel.readInt();
            this.height = parcel.readInt();
            this.width = parcel.readInt();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$a */
    /* loaded from: classes4.dex */
    public class C6891a {

        /* renamed from: a */
        static final /* synthetic */ boolean f22911a = !FlexboxLayoutManager.class.desiredAssertionStatus();

        /* renamed from: c */
        private int f22913c;

        /* renamed from: d */
        private int f22914d;

        /* renamed from: e */
        private int f22915e;

        /* renamed from: f */
        private int f22916f;

        /* renamed from: g */
        private boolean f22917g;

        /* renamed from: h */
        private boolean f22918h;

        /* renamed from: i */
        private boolean f22919i;

        private C6891a() {
            this.f22916f = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m47213a() {
            this.f22913c = -1;
            this.f22914d = -1;
            this.f22915e = Integer.MIN_VALUE;
            boolean z = false;
            this.f22918h = false;
            this.f22919i = false;
            if (FlexboxLayoutManager.this.mo47171a()) {
                if (FlexboxLayoutManager.this.f22880g == 0) {
                    if (FlexboxLayoutManager.this.f22879f == 1) {
                        z = true;
                    }
                    this.f22917g = z;
                    return;
                }
                if (FlexboxLayoutManager.this.f22880g == 2) {
                    z = true;
                }
                this.f22917g = z;
            } else if (FlexboxLayoutManager.this.f22880g == 0) {
                if (FlexboxLayoutManager.this.f22879f == 3) {
                    z = true;
                }
                this.f22917g = z;
            } else {
                if (FlexboxLayoutManager.this.f22880g == 2) {
                    z = true;
                }
                this.f22917g = z;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m47207b() {
            if (FlexboxLayoutManager.this.mo47171a() || !FlexboxLayoutManager.this.f22884k) {
                this.f22915e = this.f22917g ? FlexboxLayoutManager.this.f22892s.getEndAfterPadding() : FlexboxLayoutManager.this.f22892s.getStartAfterPadding();
            } else {
                this.f22915e = this.f22917g ? FlexboxLayoutManager.this.f22892s.getEndAfterPadding() : FlexboxLayoutManager.this.getWidth() - FlexboxLayoutManager.this.f22892s.getStartAfterPadding();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m47212a(View view) {
            if (FlexboxLayoutManager.this.mo47171a() || !FlexboxLayoutManager.this.f22884k) {
                if (this.f22917g) {
                    this.f22915e = FlexboxLayoutManager.this.f22892s.getDecoratedEnd(view) + FlexboxLayoutManager.this.f22892s.getTotalSpaceChange();
                } else {
                    this.f22915e = FlexboxLayoutManager.this.f22892s.getDecoratedStart(view);
                }
            } else if (this.f22917g) {
                this.f22915e = FlexboxLayoutManager.this.f22892s.getDecoratedStart(view) + FlexboxLayoutManager.this.f22892s.getTotalSpaceChange();
            } else {
                this.f22915e = FlexboxLayoutManager.this.f22892s.getDecoratedEnd(view);
            }
            this.f22913c = FlexboxLayoutManager.this.getPosition(view);
            int i = 0;
            this.f22919i = false;
            if (f22911a || FlexboxLayoutManager.this.f22887n.f22984a != null) {
                int[] iArr = FlexboxLayoutManager.this.f22887n.f22984a;
                int i2 = this.f22913c;
                if (i2 == -1) {
                    i2 = 0;
                }
                int i3 = iArr[i2];
                if (i3 != -1) {
                    i = i3;
                }
                this.f22914d = i;
                if (FlexboxLayoutManager.this.f22886m.size() > this.f22914d) {
                    this.f22913c = ((C6901g) FlexboxLayoutManager.this.f22886m.get(this.f22914d)).f22976o;
                    return;
                }
                return;
            }
            throw new AssertionError();
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f22913c + ", mFlexLinePosition=" + this.f22914d + ", mCoordinate=" + this.f22915e + ", mPerpendicularCoordinate=" + this.f22916f + ", mLayoutFromEnd=" + this.f22917g + ", mValid=" + this.f22918h + ", mAssignedFromSavedState=" + this.f22919i + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$b */
    /* loaded from: classes4.dex */
    public static class C6892b {

        /* renamed from: a */
        private static final int f22920a = Integer.MIN_VALUE;

        /* renamed from: b */
        private static final int f22921b = -1;

        /* renamed from: c */
        private static final int f22922c = 1;

        /* renamed from: d */
        private static final int f22923d = 1;

        /* renamed from: e */
        private int f22924e;

        /* renamed from: f */
        private boolean f22925f;

        /* renamed from: g */
        private int f22926g;

        /* renamed from: h */
        private int f22927h;

        /* renamed from: i */
        private int f22928i;

        /* renamed from: j */
        private int f22929j;

        /* renamed from: k */
        private int f22930k;

        /* renamed from: l */
        private int f22931l;

        /* renamed from: m */
        private int f22932m;

        /* renamed from: n */
        private boolean f22933n;

        private C6892b() {
            this.f22931l = 1;
            this.f22932m = 1;
        }

        /* renamed from: i */
        static /* synthetic */ int m47174i(C6892b bVar) {
            int i = bVar.f22926g;
            bVar.f22926g = i + 1;
            return i;
        }

        /* renamed from: j */
        static /* synthetic */ int m47173j(C6892b bVar) {
            int i = bVar.f22926g;
            bVar.f22926g = i - 1;
            return i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m47194a(RecyclerView.State state, List<C6901g> list) {
            int i;
            int i2 = this.f22927h;
            return i2 >= 0 && i2 < state.getItemCount() && (i = this.f22926g) >= 0 && i < list.size();
        }

        public String toString() {
            return "LayoutState{mAvailable=" + this.f22924e + ", mFlexLinePosition=" + this.f22926g + ", mPosition=" + this.f22927h + ", mOffset=" + this.f22928i + ", mScrollingOffset=" + this.f22929j + ", mLastScrollDelta=" + this.f22930k + ", mItemDirection=" + this.f22931l + ", mLayoutDirection=" + this.f22932m + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.google.android.flexbox.FlexboxLayoutManager.SavedState.1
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
        private int f22909a;

        /* renamed from: b */
        private int f22910b;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f22909a);
            parcel.writeInt(this.f22910b);
        }

        SavedState() {
        }

        private SavedState(Parcel parcel) {
            this.f22909a = parcel.readInt();
            this.f22910b = parcel.readInt();
        }

        private SavedState(SavedState savedState) {
            this.f22909a = savedState.f22909a;
            this.f22910b = savedState.f22910b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m47223a() {
            this.f22909a = -1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m47222a(int i) {
            int i2 = this.f22909a;
            return i2 >= 0 && i2 < i;
        }

        public String toString() {
            return "SavedState{mAnchorPosition=" + this.f22909a + ", mAnchorOffset=" + this.f22910b + '}';
        }
    }
}
