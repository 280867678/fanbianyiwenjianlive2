package com.beloo.widget.chipslayoutmanager;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.c;
import com.beloo.widget.chipslayoutmanager.l;
import com.beloo.widget.chipslayoutmanager.o.n;
import com.beloo.widget.chipslayoutmanager.p.c0;
import com.beloo.widget.chipslayoutmanager.p.e0.e;
import com.beloo.widget.chipslayoutmanager.p.e0.i;
import com.beloo.widget.chipslayoutmanager.p.f0.r;
import com.beloo.widget.chipslayoutmanager.p.g;
import com.beloo.widget.chipslayoutmanager.p.h;
import com.beloo.widget.chipslayoutmanager.p.k;
import com.beloo.widget.chipslayoutmanager.p.m;
import com.beloo.widget.chipslayoutmanager.p.t;
import com.beloo.widget.chipslayoutmanager.p.v;
import com.beloo.widget.chipslayoutmanager.q.d.d;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public class ChipsLayoutManager extends RecyclerView.m implements f, k, l.a {
    public static final int B = 1;
    public static final int C = 2;
    public static final int D = 1;
    public static final int E = 2;
    public static final int F = 4;
    public static final int G = 5;
    public static final int H = 6;
    private static final String I = "ChipsLayoutManager";
    private static final int J = 10;
    private static final int K = 5;
    private static final float L = 2.0f;
    private boolean A;

    /* renamed from: a  reason: collision with root package name */
    private g f3229a;

    /* renamed from: b  reason: collision with root package name */
    private g f3230b;
    private n e;
    private boolean k;
    private int s;
    private AnchorViewState t;
    private m u;
    private com.beloo.widget.chipslayoutmanager.anchor.c w;
    private j x;

    /* renamed from: c  reason: collision with root package name */
    private com.beloo.widget.chipslayoutmanager.b f3231c = new com.beloo.widget.chipslayoutmanager.b(this);

    /* renamed from: d  reason: collision with root package name */
    private SparseArray<View> f3232d = new SparseArray<>();
    private boolean f = true;
    private Integer g = null;
    private i h = new e();
    @Orientation
    private int i = 1;
    private int j = 1;
    private boolean l = false;
    @Nullable
    private Integer n = null;
    private SparseArray<View> o = new SparseArray<>();
    private ParcelableContainer p = new ParcelableContainer();
    private boolean r = false;
    private com.beloo.widget.chipslayoutmanager.p.g0.g y = new com.beloo.widget.chipslayoutmanager.p.g0.g(this);
    private com.beloo.widget.chipslayoutmanager.q.e.b z = new com.beloo.widget.chipslayoutmanager.q.e.a();
    private com.beloo.widget.chipslayoutmanager.q.d.c q = new com.beloo.widget.chipslayoutmanager.q.d.g().a(this.o);
    private com.beloo.widget.chipslayoutmanager.cache.a m = new com.beloo.widget.chipslayoutmanager.cache.b(this).a();
    private k v = new v(this);

    /* loaded from: classes.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        private Integer f3233a;

        public b a(int i) {
            this.f3233a = Integer.valueOf(i);
            return this;
        }

        public b b(@IntRange(from = 1) int i) {
            if (i >= 1) {
                ChipsLayoutManager.this.g = Integer.valueOf(i);
                return this;
            }
            throw new IllegalArgumentException("maxViewsInRow should be positive, but is = " + i);
        }

        public b c(@Orientation int i) {
            if (i != 1 && i != 2) {
                return this;
            }
            ChipsLayoutManager.this.i = i;
            return this;
        }

        public c d(int i) {
            ChipsLayoutManager.this.j = i;
            return (c) this;
        }

        private b() {
        }

        public b a(@NonNull n nVar) {
            com.beloo.widget.chipslayoutmanager.q.a.a(nVar, "gravity resolver couldn't be null");
            ChipsLayoutManager.this.e = nVar;
            return this;
        }

        public b a(boolean z) {
            ChipsLayoutManager.this.a(z);
            return this;
        }

        public b a(@NonNull i iVar) {
            com.beloo.widget.chipslayoutmanager.q.a.a(iVar, "breaker couldn't be null");
            ChipsLayoutManager.this.h = iVar;
            return this;
        }

        public ChipsLayoutManager a() {
            if (ChipsLayoutManager.this.e == null) {
                Integer num = this.f3233a;
                if (num != null) {
                    ChipsLayoutManager.this.e = new com.beloo.widget.chipslayoutmanager.o.k(num.intValue());
                } else {
                    ChipsLayoutManager.this.e = new com.beloo.widget.chipslayoutmanager.o.b();
                }
            }
            ChipsLayoutManager chipsLayoutManager = ChipsLayoutManager.this;
            chipsLayoutManager.u = chipsLayoutManager.i == 1 ? new c0(ChipsLayoutManager.this) : new com.beloo.widget.chipslayoutmanager.p.e(ChipsLayoutManager.this);
            ChipsLayoutManager chipsLayoutManager2 = ChipsLayoutManager.this;
            chipsLayoutManager2.f3229a = chipsLayoutManager2.u.j();
            ChipsLayoutManager chipsLayoutManager3 = ChipsLayoutManager.this;
            chipsLayoutManager3.w = chipsLayoutManager3.u.a();
            ChipsLayoutManager chipsLayoutManager4 = ChipsLayoutManager.this;
            chipsLayoutManager4.x = chipsLayoutManager4.u.c();
            ChipsLayoutManager chipsLayoutManager5 = ChipsLayoutManager.this;
            chipsLayoutManager5.t = chipsLayoutManager5.w.a();
            ChipsLayoutManager chipsLayoutManager6 = ChipsLayoutManager.this;
            chipsLayoutManager6.f3230b = new com.beloo.widget.chipslayoutmanager.c(chipsLayoutManager6.f3229a, ChipsLayoutManager.this.f3231c, ChipsLayoutManager.this.u);
            return ChipsLayoutManager.this;
        }
    }

    /* loaded from: classes.dex */
    public class c extends b {
        public c() {
            super();
        }

        public b b(boolean z) {
            ChipsLayoutManager.this.k = z;
            return this;
        }
    }

    @VisibleForTesting
    ChipsLayoutManager(Context context) {
        this.s = context.getResources().getConfiguration().orientation;
        setAutoMeasureEnabled(true);
    }

    private void n() {
        this.f3232d.clear();
        Iterator<View> it = this.f3231c.iterator();
        while (it.hasNext()) {
            View next = it.next();
            this.f3232d.put(getPosition(next), next);
        }
    }

    private void o() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            this.o.put(getPosition(childAt), childAt);
        }
    }

    private void p() {
        this.n = 0;
        this.m.d();
        r();
    }

    private void q() {
        if (this.n != null && getChildCount() > 0) {
            int position = getPosition(getChildAt(0));
            if (position < this.n.intValue() || (this.n.intValue() == 0 && this.n.intValue() == position)) {
                d.a("normalization", "position = " + this.n + " top view position = " + position);
                String str = I;
                StringBuilder sb = new StringBuilder();
                sb.append("cache purged from position ");
                sb.append(position);
                d.a(str, sb.toString());
                this.m.f(position);
                this.n = null;
                r();
            }
        }
    }

    private void r() {
        com.beloo.widget.chipslayoutmanager.q.b.a(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean canScrollHorizontally() {
        return this.x.b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean canScrollVertically() {
        return this.x.a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int computeHorizontalScrollExtent(RecyclerView.x xVar) {
        return this.x.e(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int computeHorizontalScrollOffset(RecyclerView.x xVar) {
        return this.x.d(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int computeHorizontalScrollRange(RecyclerView.x xVar) {
        return this.x.f(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int computeVerticalScrollExtent(RecyclerView.x xVar) {
        return this.x.c(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int computeVerticalScrollOffset(RecyclerView.x xVar) {
        return this.x.b(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int computeVerticalScrollRange(RecyclerView.x xVar) {
        return this.x.a(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void detachAndScrapAttachedViews(RecyclerView.s sVar) {
        super.detachAndScrapAttachedViews(sVar);
        this.f3232d.clear();
    }

    @Override // com.beloo.widget.chipslayoutmanager.h
    public int findFirstCompletelyVisibleItemPosition() {
        Iterator<View> it = this.f3231c.iterator();
        while (it.hasNext()) {
            View next = it.next();
            Rect c2 = this.f3229a.c(next);
            if (this.f3229a.b(c2) && this.f3229a.a(c2)) {
                return getPosition(next);
            }
        }
        return -1;
    }

    @Override // com.beloo.widget.chipslayoutmanager.h
    public int findFirstVisibleItemPosition() {
        if (getChildCount() == 0) {
            return -1;
        }
        return this.f3229a.g().intValue();
    }

    @Override // com.beloo.widget.chipslayoutmanager.h
    public int findLastCompletelyVisibleItemPosition() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.f3229a.b(this.f3229a.c(childAt)) && this.f3229a.a(childAt)) {
                return getPosition(childAt);
            }
        }
        return -1;
    }

    @Override // com.beloo.widget.chipslayoutmanager.h
    public int findLastVisibleItemPosition() {
        if (getChildCount() == 0) {
            return -1;
        }
        return this.f3229a.m().intValue();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public g g() {
        return this.f3229a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int getItemCount() {
        return super.getItemCount() + this.f3230b.b();
    }

    public n h() {
        return this.e;
    }

    public int i() {
        Iterator<View> it = this.f3231c.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (this.f3229a.b(it.next())) {
                i++;
            }
        }
        return i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.k
    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    @Override // com.beloo.widget.chipslayoutmanager.i
    public boolean isSmoothScrollbarEnabled() {
        return this.l;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public com.beloo.widget.chipslayoutmanager.cache.a j() {
        return this.m;
    }

    public d k() {
        return new d(this, this.u, this);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean l() {
        return this.k;
    }

    public n m() {
        return new n(this, this.u, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        if (adapter != null && this.v.c()) {
            try {
                this.v.a(false);
                adapter.unregisterAdapterDataObserver((RecyclerView.i) this.v);
            } catch (IllegalStateException unused) {
            }
        }
        if (adapter2 != null) {
            this.v.a(true);
            adapter2.registerAdapterDataObserver((RecyclerView.i) this.v);
        }
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        d.a("onItemsAdded", "starts from = " + i + ", item count = " + i2, 1);
        super.onItemsAdded(recyclerView, i, i2);
        b(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsChanged(RecyclerView recyclerView) {
        d.a("onItemsChanged", "", 1);
        super.onItemsChanged(recyclerView);
        this.m.d();
        b(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        d.a("onItemsMoved", String.format(Locale.US, "from = %d, to = %d, itemCount = %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)), 1);
        super.onItemsMoved(recyclerView, i, i2, i3);
        b(Math.min(i, i2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        d.a("onItemsRemoved", "starts from = " + i + ", item count = " + i2, 1);
        super.onItemsRemoved(recyclerView, i, i2);
        b(i);
        this.v.a(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
        d.a("onItemsUpdated", "starts from = " + i + ", item count = " + i2, 1);
        super.onItemsUpdated(recyclerView, i, i2);
        b(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onLayoutChildren(RecyclerView.s sVar, RecyclerView.x xVar) {
        this.z.a(sVar, xVar);
        String str = I;
        d.a(str, "onLayoutChildren. State =" + xVar);
        if (getItemCount() == 0) {
            detachAndScrapAttachedViews(sVar);
            return;
        }
        d.b("onLayoutChildren", "isPreLayout = " + xVar.h(), 4);
        if (isLayoutRTL() != this.r) {
            this.r = isLayoutRTL();
            detachAndScrapAttachedViews(sVar);
        }
        a(sVar);
        if (xVar.h()) {
            int a2 = this.f3230b.a(sVar);
            d.a("LayoutManager", "height =" + getHeight(), 4);
            d.a("onDeletingHeightCalc", "additional height  = " + a2, 4);
            this.t = this.w.b();
            this.w.a(this.t);
            String str2 = I;
            d.e(str2, "anchor state in pre-layout = " + this.t);
            detachAndScrapAttachedViews(sVar);
            com.beloo.widget.chipslayoutmanager.p.f0.a k = this.u.k();
            k.b(5);
            k.a(a2);
            t a3 = this.u.a(k, this.y.b());
            this.q.a(this.t);
            a(sVar, a3.a(this.t), a3.b(this.t));
            this.A = true;
        } else {
            detachAndScrapAttachedViews(sVar);
            this.m.f(this.t.b().intValue());
            if (this.n != null && this.t.b().intValue() <= this.n.intValue()) {
                this.n = null;
            }
            com.beloo.widget.chipslayoutmanager.p.f0.a k2 = this.u.k();
            k2.b(5);
            t a4 = this.u.a(k2, this.y.b());
            h a5 = a4.a(this.t);
            h b2 = a4.b(this.t);
            a(sVar, a5, b2);
            if (this.x.a(sVar, null)) {
                d.a(I, "normalize gaps");
                this.t = this.w.b();
                r();
            }
            if (this.A) {
                b(sVar, a5, b2);
            }
            this.A = false;
        }
        this.f3230b.a();
        if (!xVar.g()) {
            this.v.b();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onRestoreInstanceState(Parcelable parcelable) {
        this.p = (ParcelableContainer) parcelable;
        this.t = this.p.a();
        if (this.s != this.p.b()) {
            int intValue = this.t.b().intValue();
            this.t = this.w.a();
            this.t.a(Integer.valueOf(intValue));
        }
        this.m.a(this.p.b(this.s));
        this.n = this.p.a(this.s);
        String str = I;
        d.a(str, "RESTORE. last cache position before cleanup = " + this.m.a());
        Integer num = this.n;
        if (num != null) {
            this.m.f(num.intValue());
        }
        this.m.f(this.t.b().intValue());
        String str2 = I;
        d.a(str2, "RESTORE. anchor position =" + this.t.b());
        String str3 = I;
        d.a(str3, "RESTORE. layoutOrientation = " + this.s + " normalizationPos = " + this.n);
        String str4 = I;
        StringBuilder sb = new StringBuilder();
        sb.append("RESTORE. last cache position = ");
        sb.append(this.m.a());
        d.a(str4, sb.toString());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public Parcelable onSaveInstanceState() {
        this.p.a(this.t);
        this.p.a(this.s, this.m.c());
        this.p.c(this.s);
        String str = I;
        d.a(str, "STORE. last cache position =" + this.m.a());
        Integer num = this.n;
        if (num == null) {
            num = this.m.a();
        }
        String str2 = I;
        d.a(str2, "STORE. layoutOrientation = " + this.s + " normalizationPos = " + num);
        this.p.a(this.s, num);
        return this.p;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int scrollHorizontallyBy(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        return this.x.b(i, sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void scrollToPosition(int i) {
        if (i >= getItemCount() || i < 0) {
            d.b("span layout manager", "Cannot scroll to " + i + ", item count " + getItemCount());
            return;
        }
        Integer a2 = this.m.a();
        Integer num = this.n;
        if (num == null) {
            num = a2;
        }
        this.n = num;
        if (a2 != null && i < a2.intValue()) {
            i = this.m.c(i);
        }
        this.t = this.w.a();
        this.t.a(Integer.valueOf(i));
        super.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int scrollVerticallyBy(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        return this.x.a(i, sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void setMeasuredDimension(int i, int i2) {
        this.v.a(i, i2);
        String str = I;
        d.c(str, "measured dimension = " + i2);
        super.setMeasuredDimension(this.v.d(), this.v.a());
    }

    @Override // com.beloo.widget.chipslayoutmanager.i
    public void setSmoothScrollbarEnabled(boolean z) {
        this.l = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.x xVar, int i) {
        if (i >= getItemCount() || i < 0) {
            d.b("span layout manager", "Cannot scroll to " + i + ", item count " + getItemCount());
            return;
        }
        RecyclerView.w a2 = this.x.a(recyclerView.getContext(), i, 150, this.t);
        a2.setTargetPosition(i);
        startSmoothScroll(a2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean supportsPredictiveItemAnimations() {
        return true;
    }

    @Override // com.beloo.widget.chipslayoutmanager.f
    public Integer c() {
        return this.g;
    }

    @Override // com.beloo.widget.chipslayoutmanager.f
    public int d() {
        return this.j;
    }

    @Override // com.beloo.widget.chipslayoutmanager.f
    public i e() {
        return this.h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public AnchorViewState f() {
        return this.t;
    }

    @Override // com.beloo.widget.chipslayoutmanager.f, com.beloo.widget.chipslayoutmanager.i
    public boolean b() {
        return this.f;
    }

    private void b(RecyclerView.s sVar, @NonNull h hVar, h hVar2) {
        t a2 = this.u.a(new r(), this.y.a());
        c.a b2 = this.f3230b.b(sVar);
        if (b2.c() > 0) {
            d.a("disappearing views", "count = " + b2.c());
            d.a("fill disappearing views", "");
            h b3 = a2.b(hVar2);
            for (int i = 0; i < b2.b().size(); i++) {
                b3.d(sVar.d(b2.b().keyAt(i)));
            }
            b3.o();
            h a3 = a2.a(hVar);
            for (int i2 = 0; i2 < b2.a().size(); i2++) {
                a3.d(sVar.d(b2.a().keyAt(i2)));
            }
            a3.o();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        onItemsUpdated(recyclerView, i, i2);
    }

    public static b a(Context context) {
        if (context != null) {
            return new c();
        }
        throw new IllegalArgumentException("you have passed null context to builder");
    }

    @Override // com.beloo.widget.chipslayoutmanager.f, com.beloo.widget.chipslayoutmanager.i
    public void a(boolean z) {
        this.f = z;
    }

    @Override // com.beloo.widget.chipslayoutmanager.f
    public void a(@IntRange(from = 1) Integer num) {
        if (num.intValue() >= 1) {
            this.g = num;
            p();
            return;
        }
        throw new IllegalArgumentException("maxViewsInRow should be positive, but is = " + num);
    }

    private void b(int i) {
        String str = I;
        d.a(str, "cache purged from position " + i);
        this.m.f(i);
        int c2 = this.m.c(i);
        Integer num = this.n;
        if (num != null) {
            c2 = Math.min(num.intValue(), c2);
        }
        this.n = Integer.valueOf(c2);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @VisibleForTesting
    void a(com.beloo.widget.chipslayoutmanager.q.e.b bVar) {
        this.z = bVar;
    }

    @Nullable
    View a(int i) {
        return this.f3232d.get(i);
    }

    @Override // com.beloo.widget.chipslayoutmanager.f, com.beloo.widget.chipslayoutmanager.k
    @Orientation
    public int a() {
        return this.i;
    }

    private void a(RecyclerView.s sVar, h hVar, h hVar2) {
        int intValue = this.t.b().intValue();
        o();
        for (int i = 0; i < this.o.size(); i++) {
            detachView(this.o.valueAt(i));
        }
        int i2 = intValue - 1;
        this.q.b(i2);
        if (this.t.a() != null) {
            a(sVar, hVar, i2);
        }
        this.q.b(intValue);
        a(sVar, hVar2, intValue);
        this.q.a();
        for (int i3 = 0; i3 < this.o.size(); i3++) {
            removeAndRecycleView(this.o.valueAt(i3), sVar);
            this.q.a(i3);
        }
        this.f3229a.l();
        n();
        this.o.clear();
        this.q.c();
    }

    private void a(RecyclerView.s sVar, h hVar, int i) {
        if (i >= 0) {
            com.beloo.widget.chipslayoutmanager.p.b p = hVar.p();
            p.a(i);
            while (true) {
                if (!p.hasNext()) {
                    break;
                }
                int intValue = p.next().intValue();
                View view = this.o.get(intValue);
                if (view == null) {
                    try {
                        View d2 = sVar.d(intValue);
                        this.q.d();
                        if (!hVar.d(d2)) {
                            sVar.b(d2);
                            this.q.e();
                            break;
                        }
                    } catch (IndexOutOfBoundsException unused) {
                    }
                } else if (!hVar.e(view)) {
                    break;
                } else {
                    this.o.remove(intValue);
                }
            }
            this.q.b();
            hVar.o();
        }
    }

    private void a(RecyclerView.s sVar) {
        Integer num = this.g;
        sVar.f((int) ((num == null ? 10 : num.intValue()) * L));
    }

    @Override // com.beloo.widget.chipslayoutmanager.l.a
    public void a(j jVar, RecyclerView.s sVar, RecyclerView.x xVar) {
        q();
        this.t = this.w.b();
        com.beloo.widget.chipslayoutmanager.p.f0.a k = this.u.k();
        k.b(1);
        t a2 = this.u.a(k, this.y.b());
        a(sVar, a2.a(this.t), a2.b(this.t));
    }
}
