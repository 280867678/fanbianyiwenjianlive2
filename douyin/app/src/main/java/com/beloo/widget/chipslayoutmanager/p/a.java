package com.beloo.widget.chipslayoutmanager.p;

import android.graphics.Rect;
import android.util.Pair;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.e;
import com.beloo.widget.chipslayoutmanager.o.n;
import com.beloo.widget.chipslayoutmanager.o.q;
import com.beloo.widget.chipslayoutmanager.p.e0.h;
import com.beloo.widget.chipslayoutmanager.p.f0.p;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/* compiled from: AbstractLayouter.java */
/* loaded from: classes.dex */
public abstract class a implements h, e {

    /* renamed from: a  reason: collision with root package name */
    private int f3276a;

    /* renamed from: b  reason: collision with root package name */
    private int f3277b;

    /* renamed from: c  reason: collision with root package name */
    private int f3278c;
    int e;
    int f;
    int g;
    int h;
    private int j;
    private boolean k;
    @NonNull
    private ChipsLayoutManager l;
    @NonNull
    private com.beloo.widget.chipslayoutmanager.cache.a m;
    @NonNull
    private e n;
    @NonNull
    private n o;
    @NonNull
    private p p;
    @NonNull
    private com.beloo.widget.chipslayoutmanager.p.g0.e q;
    @NonNull
    private h r;
    @NonNull
    private q s;
    private Set<j> t;
    @NonNull
    private com.beloo.widget.chipslayoutmanager.o.p u;
    @NonNull
    private b v;

    /* renamed from: d  reason: collision with root package name */
    List<Pair<Rect, View>> f3279d = new LinkedList();
    private int i = 0;

    /* compiled from: AbstractLayouter.java */
    /* renamed from: com.beloo.widget.chipslayoutmanager.p.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0122a {

        /* renamed from: a  reason: collision with root package name */
        private ChipsLayoutManager f3280a;

        /* renamed from: b  reason: collision with root package name */
        private com.beloo.widget.chipslayoutmanager.cache.a f3281b;

        /* renamed from: c  reason: collision with root package name */
        private e f3282c;

        /* renamed from: d  reason: collision with root package name */
        private n f3283d;
        private p e;
        private com.beloo.widget.chipslayoutmanager.p.g0.e f;
        private h g;
        private Rect h;
        private HashSet<j> i = new HashSet<>();
        private com.beloo.widget.chipslayoutmanager.o.p j;
        private q k;
        private b l;

        @NonNull
        protected abstract a b();

        @NonNull
        public AbstractC0122a a(@NonNull Rect rect) {
            this.h = rect;
            return this;
        }

        @NonNull
        public final AbstractC0122a a(@NonNull ChipsLayoutManager chipsLayoutManager) {
            this.f3280a = chipsLayoutManager;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        public final AbstractC0122a a(@NonNull com.beloo.widget.chipslayoutmanager.cache.a aVar) {
            this.f3281b = aVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        public AbstractC0122a a(q qVar) {
            this.k = qVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        public final AbstractC0122a a(@NonNull e eVar) {
            this.f3282c = eVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        public final AbstractC0122a a(@NonNull com.beloo.widget.chipslayoutmanager.o.p pVar) {
            this.j = pVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        public final AbstractC0122a a(@NonNull n nVar) {
            this.f3283d = nVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        public final AbstractC0122a a(@NonNull p pVar) {
            this.e = pVar;
            return this;
        }

        @NonNull
        public final AbstractC0122a a(@NonNull com.beloo.widget.chipslayoutmanager.p.g0.e eVar) {
            this.f = eVar;
            return this;
        }

        @NonNull
        final AbstractC0122a a(@Nullable j jVar) {
            if (jVar != null) {
                this.i.add(jVar);
            }
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        public final AbstractC0122a a(@NonNull h hVar) {
            com.beloo.widget.chipslayoutmanager.q.a.a(hVar, "breaker shouldn't be null");
            this.g = hVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        public final AbstractC0122a a(@NonNull List<j> list) {
            this.i.addAll(list);
            return this;
        }

        @NonNull
        public AbstractC0122a a(b bVar) {
            this.l = bVar;
            return this;
        }

        public final a a() {
            if (this.f3280a == null) {
                throw new IllegalStateException("layoutManager can't be null, call #layoutManager()");
            } else if (this.g == null) {
                throw new IllegalStateException("breaker can't be null, call #breaker()");
            } else if (this.f3282c == null) {
                throw new IllegalStateException("border can't be null, call #border()");
            } else if (this.f3281b == null) {
                throw new IllegalStateException("cacheStorage can't be null, call #cacheStorage()");
            } else if (this.k == null) {
                throw new IllegalStateException("rowStrategy can't be null, call #rowStrategy()");
            } else if (this.h == null) {
                throw new IllegalStateException("offsetRect can't be null, call #offsetRect()");
            } else if (this.e == null) {
                throw new IllegalStateException("finishingCriteria can't be null, call #finishingCriteria()");
            } else if (this.f == null) {
                throw new IllegalStateException("placer can't be null, call #placer()");
            } else if (this.j == null) {
                throw new IllegalStateException("gravityModifiersFactory can't be null, call #gravityModifiersFactory()");
            } else if (this.f3283d == null) {
                throw new IllegalStateException("childGravityResolver can't be null, call #childGravityResolver()");
            } else if (this.l != null) {
                return b();
            } else {
                throw new IllegalStateException("positionIterator can't be null, call #positionIterator()");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(AbstractC0122a aVar) {
        this.t = new HashSet();
        this.l = aVar.f3280a;
        this.m = aVar.f3281b;
        this.n = aVar.f3282c;
        this.o = aVar.f3283d;
        this.p = aVar.e;
        this.q = aVar.f;
        this.f = aVar.h.top;
        this.e = aVar.h.bottom;
        this.g = aVar.h.right;
        this.h = aVar.h.left;
        this.t = aVar.i;
        this.r = aVar.g;
        this.u = aVar.j;
        this.s = aVar.k;
        this.v = aVar.l;
    }

    private void M() {
        for (j jVar : this.t) {
            jVar.a(this);
        }
    }

    private void i(View view) {
        this.f3277b = this.l.getDecoratedMeasuredHeight(view);
        this.f3276a = this.l.getDecoratedMeasuredWidth(view);
        this.f3278c = this.l.getPosition(view);
    }

    public abstract int A();

    @NonNull
    public ChipsLayoutManager B() {
        return this.l;
    }

    final Rect C() {
        return new Rect(this.h, this.f, this.g, this.e);
    }

    public abstract int D();

    public abstract int E();

    public final int F() {
        return this.h;
    }

    public final int G() {
        return this.g;
    }

    public final boolean H() {
        return this.p.a(this);
    }

    abstract boolean I();

    public boolean J() {
        return this.k;
    }

    abstract void K();

    abstract void L();

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@NonNull p pVar) {
        this.p = pVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.h
    public void b(j jVar) {
        if (jVar != null) {
            this.t.add(jVar);
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.e
    public final int c() {
        return this.n.c();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.h
    @CallSuper
    public final boolean d(View view) {
        this.l.measureChildWithMargins(view, 0, 0);
        i(view);
        if (v()) {
            this.k = true;
            o();
        }
        if (H()) {
            return false;
        }
        this.i++;
        this.f3279d.add(new Pair<>(f(view), view));
        return true;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.h
    @CallSuper
    public final boolean e(View view) {
        i(view);
        if (g(view)) {
            M();
            this.i = 0;
        }
        h(view);
        if (H()) {
            return false;
        }
        this.i++;
        this.l.attachView(view);
        return true;
    }

    @Override // com.beloo.widget.chipslayoutmanager.e
    public final int f() {
        return this.n.f();
    }

    abstract Rect f(View view);

    abstract boolean g(View view);

    abstract void h(View view);

    @Override // com.beloo.widget.chipslayoutmanager.e
    public final int k() {
        return this.n.k();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.h
    public final int n() {
        return this.j;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.h
    public final void o() {
        L();
        if (this.f3279d.size() > 0) {
            this.s.a(this, u());
        }
        for (Pair<Rect, View> pair : this.f3279d) {
            View view = (View) pair.second;
            Rect a2 = a(view, (Rect) pair.first);
            this.q.a(view);
            this.l.layoutDecorated(view, a2.left, a2.top, a2.right, a2.bottom);
        }
        K();
        M();
        this.j = this.i;
        this.i = 0;
        this.f3279d.clear();
        this.k = false;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.h
    public b p() {
        return this.v;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.h
    public Rect q() {
        return new Rect(f(), t(), k(), r());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.h
    public int r() {
        return this.e;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.h
    public int s() {
        return this.i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.h
    public int t() {
        return this.f;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.h
    public List<o> u() {
        LinkedList linkedList = new LinkedList();
        LinkedList<Pair> linkedList2 = new LinkedList(this.f3279d);
        if (I()) {
            Collections.reverse(linkedList2);
        }
        for (Pair pair : linkedList2) {
            linkedList.add(new o((Rect) pair.first, this.l.getPosition((View) pair.second)));
        }
        return linkedList;
    }

    public final boolean v() {
        return this.r.a(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final com.beloo.widget.chipslayoutmanager.cache.a w() {
        return this.m;
    }

    public final int x() {
        return this.f3277b;
    }

    public final int y() {
        return this.f3278c;
    }

    public final int z() {
        return this.f3276a;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.h
    public void a(j jVar) {
        this.t.remove(jVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@NonNull com.beloo.widget.chipslayoutmanager.p.g0.e eVar) {
        this.q = eVar;
    }

    private Rect a(View view, Rect rect) {
        return this.u.a(this.o.a(B().getPosition(view))).a(E(), A(), rect);
    }

    @Override // com.beloo.widget.chipslayoutmanager.e
    public final int e() {
        return this.n.e();
    }
}
