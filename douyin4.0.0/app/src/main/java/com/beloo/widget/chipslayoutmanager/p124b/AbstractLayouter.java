package com.beloo.widget.chipslayoutmanager.p124b;

import android.graphics.Rect;
import android.util.Pair;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.IBorder;
import com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage;
import com.beloo.widget.chipslayoutmanager.p123a.IChildGravityResolver;
import com.beloo.widget.chipslayoutmanager.p123a.IGravityModifiersFactory;
import com.beloo.widget.chipslayoutmanager.p123a.IRowStrategy;
import com.beloo.widget.chipslayoutmanager.p124b.p125a.ILayoutRowBreaker;
import com.beloo.widget.chipslayoutmanager.p124b.p126b.IFinishingCriteria;
import com.beloo.widget.chipslayoutmanager.p124b.p127c.IPlacer;
import com.beloo.widget.chipslayoutmanager.p128c.AssertionUtils;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.a */
/* loaded from: classes.dex */
public abstract class AbstractLayouter implements ILayouter, IBorder {

    /* renamed from: b */
    int f11771b;

    /* renamed from: c */
    int f11772c;

    /* renamed from: d */
    int f11773d;

    /* renamed from: e */
    int f11774e;

    /* renamed from: f */
    private int f11775f;

    /* renamed from: g */
    private int f11776g;

    /* renamed from: h */
    private int f11777h;

    /* renamed from: j */
    private int f11779j;

    /* renamed from: k */
    private boolean f11780k;
    @NonNull

    /* renamed from: l */
    private ChipsLayoutManager f11781l;
    @NonNull

    /* renamed from: m */
    private IViewCacheStorage f11782m;
    @NonNull

    /* renamed from: n */
    private IBorder f11783n;
    @NonNull

    /* renamed from: o */
    private IChildGravityResolver f11784o;
    @NonNull

    /* renamed from: p */
    private IFinishingCriteria f11785p;
    @NonNull

    /* renamed from: q */
    private IPlacer f11786q;
    @NonNull

    /* renamed from: r */
    private ILayoutRowBreaker f11787r;
    @NonNull

    /* renamed from: s */
    private IRowStrategy f11788s;

    /* renamed from: t */
    private Set<ILayouterListener> f11789t;
    @NonNull

    /* renamed from: u */
    private IGravityModifiersFactory f11790u;
    @NonNull

    /* renamed from: v */
    private AbstractPositionIterator f11791v;

    /* renamed from: a */
    List<Pair<Rect, View>> f11770a = new LinkedList();

    /* renamed from: i */
    private int f11778i = 0;

    /* renamed from: C */
    public abstract int mo32071C();

    /* renamed from: b */
    abstract Rect mo32069b(View view);

    /* renamed from: c */
    abstract boolean mo32068c(View view);

    /* renamed from: d */
    abstract void mo32067d(View view);

    /* renamed from: m */
    abstract boolean mo32066m();

    /* renamed from: n */
    abstract void mo32065n();

    /* renamed from: o */
    abstract void mo32064o();

    /* renamed from: t */
    public abstract int mo32063t();

    /* renamed from: u */
    public abstract int mo32062u();

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractLayouter(AbstractC1773a aVar) {
        this.f11789t = new HashSet();
        this.f11781l = aVar.f11792a;
        this.f11782m = aVar.f11793b;
        this.f11783n = aVar.f11794c;
        this.f11784o = aVar.f11795d;
        this.f11785p = aVar.f11796e;
        this.f11786q = aVar.f11797f;
        this.f11772c = aVar.f11799h.top;
        this.f11771b = aVar.f11799h.bottom;
        this.f11773d = aVar.f11799h.right;
        this.f11774e = aVar.f11799h.left;
        this.f11789t = aVar.f11800i;
        this.f11787r = aVar.f11798g;
        this.f11790u = aVar.f11801j;
        this.f11788s = aVar.f11802k;
        this.f11791v = aVar.f11803l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32220a(@NonNull IFinishingCriteria pVar) {
        this.f11785p = pVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouter
    /* renamed from: e */
    public AbstractPositionIterator mo32144e() {
        return this.f11791v;
    }

    /* renamed from: f */
    public boolean m32218f() {
        return this.f11780k;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouter
    /* renamed from: g */
    public List<Item> mo32142g() {
        LinkedList linkedList = new LinkedList();
        LinkedList<Pair> linkedList2 = new LinkedList(this.f11770a);
        if (mo32066m()) {
            Collections.reverse(linkedList2);
        }
        for (Pair pair : linkedList2) {
            linkedList.add(new Item((Rect) pair.first, this.f11781l.getPosition((View) pair.second)));
        }
        return linkedList;
    }

    /* renamed from: h */
    public final int m32216h() {
        return this.f11777h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public final IViewCacheStorage m32215i() {
        return this.f11782m;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouter
    /* renamed from: a */
    public void mo32146a(ILayouterListener jVar) {
        if (jVar != null) {
            this.f11789t.add(jVar);
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouter
    /* renamed from: b */
    public void mo32145b(ILayouterListener jVar) {
        this.f11789t.remove(jVar);
    }

    /* renamed from: D */
    private void m32222D() {
        for (ILayouterListener jVar : this.f11789t) {
            jVar.mo32135a(this);
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouter
    /* renamed from: j */
    public final int mo32141j() {
        return this.f11779j;
    }

    /* renamed from: f */
    private void m32217f(View view) {
        this.f11776g = this.f11781l.getDecoratedMeasuredHeight(view);
        this.f11775f = this.f11781l.getDecoratedMeasuredWidth(view);
        this.f11777h = this.f11781l.getPosition(view);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouter
    @CallSuper
    /* renamed from: a */
    public final boolean mo32147a(View view) {
        this.f11781l.measureChildWithMargins(view, 0, 0);
        m32217f(view);
        if (m32213l()) {
            this.f11780k = true;
            mo32140p();
        }
        if (m32214k()) {
            return false;
        }
        this.f11778i++;
        this.f11770a.add(new Pair<>(mo32069b(view), view));
        return true;
    }

    /* renamed from: k */
    public final boolean m32214k() {
        return this.f11785p.mo32172a(this);
    }

    /* renamed from: l */
    public final boolean m32213l() {
        return this.f11787r.mo32179a(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32219a(@NonNull IPlacer eVar) {
        this.f11786q = eVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouter
    @CallSuper
    /* renamed from: e */
    public final boolean mo32143e(View view) {
        m32217f(view);
        if (mo32068c(view)) {
            m32222D();
            this.f11778i = 0;
        }
        mo32067d(view);
        if (m32214k()) {
            return false;
        }
        this.f11778i++;
        this.f11781l.attachView(view);
        return true;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouter
    /* renamed from: p */
    public final void mo32140p() {
        mo32065n();
        if (this.f11770a.size() > 0) {
            this.f11788s.mo32242a(this, mo32142g());
        }
        for (Pair<Rect, View> pair : this.f11770a) {
            View view = (View) pair.second;
            Rect a = m32221a(view, (Rect) pair.first);
            this.f11786q.mo32166a(view);
            this.f11781l.layoutDecorated(view, a.left, a.top, a.right, a.bottom);
        }
        mo32064o();
        m32222D();
        this.f11779j = this.f11778i;
        this.f11778i = 0;
        this.f11770a.clear();
        this.f11780k = false;
    }

    /* renamed from: a */
    private Rect m32221a(View view, Rect rect) {
        return this.f11790u.mo32245a(this.f11784o.mo32246a(m32212q().getPosition(view))).mo32243a(mo32063t(), mo32062u(), rect);
    }

    @NonNull
    /* renamed from: q */
    public ChipsLayoutManager m32212q() {
        return this.f11781l;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouter
    /* renamed from: r */
    public int mo32139r() {
        return this.f11778i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouter
    /* renamed from: s */
    public int mo32138s() {
        return this.f11772c;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouter
    /* renamed from: v */
    public Rect mo32137v() {
        return new Rect(mo31994c(), mo32138s(), mo31996a(), mo32136w());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouter
    /* renamed from: w */
    public int mo32136w() {
        return this.f11771b;
    }

    /* renamed from: x */
    final Rect m32211x() {
        return new Rect(this.f11774e, this.f11772c, this.f11773d, this.f11771b);
    }

    /* renamed from: y */
    public final int m32210y() {
        return this.f11774e;
    }

    /* renamed from: z */
    public final int m32209z() {
        return this.f11773d;
    }

    /* renamed from: A */
    public final int m32224A() {
        return this.f11775f;
    }

    /* renamed from: B */
    public final int m32223B() {
        return this.f11776g;
    }

    /* compiled from: AbstractLayouter.java */
    /* renamed from: com.beloo.widget.chipslayoutmanager.b.a$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1773a {

        /* renamed from: a */
        private ChipsLayoutManager f11792a;

        /* renamed from: b */
        private IViewCacheStorage f11793b;

        /* renamed from: c */
        private IBorder f11794c;

        /* renamed from: d */
        private IChildGravityResolver f11795d;

        /* renamed from: e */
        private IFinishingCriteria f11796e;

        /* renamed from: f */
        private IPlacer f11797f;

        /* renamed from: g */
        private ILayoutRowBreaker f11798g;

        /* renamed from: h */
        private Rect f11799h;

        /* renamed from: i */
        private HashSet<ILayouterListener> f11800i = new HashSet<>();

        /* renamed from: j */
        private IGravityModifiersFactory f11801j;

        /* renamed from: k */
        private IRowStrategy f11802k;

        /* renamed from: l */
        private AbstractPositionIterator f11803l;

        @NonNull
        /* renamed from: a */
        protected abstract AbstractLayouter mo32061a();

        @NonNull
        /* renamed from: a */
        public AbstractC1773a m32208a(@NonNull Rect rect) {
            this.f11799h = rect;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public final AbstractC1773a m32207a(@NonNull ChipsLayoutManager chipsLayoutManager) {
            this.f11792a = chipsLayoutManager;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: a */
        public final AbstractC1773a m32197a(@NonNull IViewCacheStorage aVar) {
            this.f11793b = aVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: a */
        public AbstractC1773a m32204a(IRowStrategy qVar) {
            this.f11802k = qVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: a */
        public final AbstractC1773a m32196a(@NonNull IBorder eVar) {
            this.f11794c = eVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: a */
        public final AbstractC1773a m32205a(@NonNull IGravityModifiersFactory pVar) {
            this.f11801j = pVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: a */
        public final AbstractC1773a m32206a(@NonNull IChildGravityResolver nVar) {
            this.f11795d = nVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: a */
        public final AbstractC1773a m32201a(@NonNull IFinishingCriteria pVar) {
            this.f11796e = pVar;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public final AbstractC1773a m32199a(@NonNull IPlacer eVar) {
            this.f11797f = eVar;
            return this;
        }

        @NonNull
        /* renamed from: a */
        final AbstractC1773a m32198a(@Nullable ILayouterListener jVar) {
            if (jVar != null) {
                this.f11800i.add(jVar);
            }
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: a */
        public final AbstractC1773a m32202a(@NonNull ILayoutRowBreaker hVar) {
            AssertionUtils.m32055a(hVar, "breaker shouldn't be null");
            this.f11798g = hVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: a */
        public final AbstractC1773a m32195a(@NonNull List<ILayouterListener> list) {
            this.f11800i.addAll(list);
            return this;
        }

        @NonNull
        /* renamed from: a */
        public AbstractC1773a m32200a(AbstractPositionIterator bVar) {
            this.f11803l = bVar;
            return this;
        }

        /* renamed from: b */
        public final AbstractLayouter m32194b() {
            if (this.f11792a == null) {
                throw new IllegalStateException("layoutManager can't be null, call #layoutManager()");
            } else if (this.f11798g == null) {
                throw new IllegalStateException("breaker can't be null, call #breaker()");
            } else if (this.f11794c == null) {
                throw new IllegalStateException("border can't be null, call #border()");
            } else if (this.f11793b == null) {
                throw new IllegalStateException("cacheStorage can't be null, call #cacheStorage()");
            } else if (this.f11802k == null) {
                throw new IllegalStateException("rowStrategy can't be null, call #rowStrategy()");
            } else if (this.f11799h == null) {
                throw new IllegalStateException("offsetRect can't be null, call #offsetRect()");
            } else if (this.f11796e == null) {
                throw new IllegalStateException("finishingCriteria can't be null, call #finishingCriteria()");
            } else if (this.f11797f == null) {
                throw new IllegalStateException("placer can't be null, call #placer()");
            } else if (this.f11801j == null) {
                throw new IllegalStateException("gravityModifiersFactory can't be null, call #gravityModifiersFactory()");
            } else if (this.f11795d == null) {
                throw new IllegalStateException("childGravityResolver can't be null, call #childGravityResolver()");
            } else if (this.f11803l != null) {
                return mo32061a();
            } else {
                throw new IllegalStateException("positionIterator can't be null, call #positionIterator()");
            }
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.IBorder
    /* renamed from: a */
    public final int mo31996a() {
        return this.f11783n.mo31996a();
    }

    @Override // com.beloo.widget.chipslayoutmanager.IBorder
    /* renamed from: b */
    public final int mo31995b() {
        return this.f11783n.mo31995b();
    }

    @Override // com.beloo.widget.chipslayoutmanager.IBorder
    /* renamed from: c */
    public final int mo31994c() {
        return this.f11783n.mo31994c();
    }

    @Override // com.beloo.widget.chipslayoutmanager.IBorder
    /* renamed from: d */
    public final int mo31993d() {
        return this.f11783n.mo31993d();
    }
}
