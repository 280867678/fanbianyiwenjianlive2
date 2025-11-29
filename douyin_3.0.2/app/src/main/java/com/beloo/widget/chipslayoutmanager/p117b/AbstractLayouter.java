package com.beloo.widget.chipslayoutmanager.p117b;

import android.graphics.Rect;
import android.util.Pair;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.IBorder;
import com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage;
import com.beloo.widget.chipslayoutmanager.p116a.IChildGravityResolver;
import com.beloo.widget.chipslayoutmanager.p116a.IGravityModifiersFactory;
import com.beloo.widget.chipslayoutmanager.p116a.IRowStrategy;
import com.beloo.widget.chipslayoutmanager.p117b.p118a.ILayoutRowBreaker;
import com.beloo.widget.chipslayoutmanager.p117b.p119b.IFinishingCriteria;
import com.beloo.widget.chipslayoutmanager.p117b.p120c.IPlacer;
import com.beloo.widget.chipslayoutmanager.p121c.AssertionUtils;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.a */
/* loaded from: classes.dex */
public abstract class AbstractLayouter implements ILayouter, IBorder {

    /* renamed from: b */
    int f10241b;

    /* renamed from: c */
    int f10242c;

    /* renamed from: d */
    int f10243d;

    /* renamed from: e */
    int f10244e;

    /* renamed from: f */
    private int f10245f;

    /* renamed from: g */
    private int f10246g;

    /* renamed from: h */
    private int f10247h;

    /* renamed from: j */
    private int f10249j;

    /* renamed from: k */
    private boolean f10250k;
    @NonNull

    /* renamed from: l */
    private ChipsLayoutManager f10251l;
    @NonNull

    /* renamed from: m */
    private IViewCacheStorage f10252m;
    @NonNull

    /* renamed from: n */
    private IBorder f10253n;
    @NonNull

    /* renamed from: o */
    private IChildGravityResolver f10254o;
    @NonNull

    /* renamed from: p */
    private IFinishingCriteria f10255p;
    @NonNull

    /* renamed from: q */
    private IPlacer f10256q;
    @NonNull

    /* renamed from: r */
    private ILayoutRowBreaker f10257r;
    @NonNull

    /* renamed from: s */
    private IRowStrategy f10258s;

    /* renamed from: t */
    private Set<ILayouterListener> f10259t;
    @NonNull

    /* renamed from: u */
    private IGravityModifiersFactory f10260u;
    @NonNull

    /* renamed from: v */
    private AbstractPositionIterator f10261v;

    /* renamed from: a */
    List<Pair<Rect, View>> f10240a = new LinkedList();

    /* renamed from: i */
    private int f10248i = 0;

    /* renamed from: C */
    public abstract int mo28222C();

    /* renamed from: b */
    abstract Rect mo28220b(View view);

    /* renamed from: c */
    abstract boolean mo28219c(View view);

    /* renamed from: d */
    abstract void mo28218d(View view);

    /* renamed from: m */
    abstract boolean mo28217m();

    /* renamed from: n */
    abstract void mo28216n();

    /* renamed from: o */
    abstract void mo28215o();

    /* renamed from: t */
    public abstract int mo28214t();

    /* renamed from: u */
    public abstract int mo28213u();

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractLayouter(AbstractC1561a aVar) {
        this.f10259t = new HashSet();
        this.f10251l = aVar.f10262a;
        this.f10252m = aVar.f10263b;
        this.f10253n = aVar.f10264c;
        this.f10254o = aVar.f10265d;
        this.f10255p = aVar.f10266e;
        this.f10256q = aVar.f10267f;
        this.f10242c = aVar.f10269h.top;
        this.f10241b = aVar.f10269h.bottom;
        this.f10243d = aVar.f10269h.right;
        this.f10244e = aVar.f10269h.left;
        this.f10259t = aVar.f10270i;
        this.f10257r = aVar.f10268g;
        this.f10260u = aVar.f10271j;
        this.f10258s = aVar.f10272k;
        this.f10261v = aVar.f10273l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m28372a(@NonNull IFinishingCriteria pVar) {
        this.f10255p = pVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouter
    /* renamed from: e */
    public AbstractPositionIterator mo28296e() {
        return this.f10261v;
    }

    /* renamed from: f */
    public boolean m28370f() {
        return this.f10250k;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouter
    /* renamed from: g */
    public List<Item> mo28294g() {
        LinkedList linkedList = new LinkedList();
        LinkedList<Pair> linkedList2 = new LinkedList(this.f10240a);
        if (mo28217m()) {
            Collections.reverse(linkedList2);
        }
        for (Pair pair : linkedList2) {
            linkedList.add(new Item((Rect) pair.first, this.f10251l.m32746e((View) pair.second)));
        }
        return linkedList;
    }

    /* renamed from: h */
    public final int m28368h() {
        return this.f10247h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public final IViewCacheStorage m28367i() {
        return this.f10252m;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouter
    /* renamed from: a */
    public void mo28298a(ILayouterListener jVar) {
        if (jVar != null) {
            this.f10259t.add(jVar);
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouter
    /* renamed from: b */
    public void mo28297b(ILayouterListener jVar) {
        this.f10259t.remove(jVar);
    }

    /* renamed from: D */
    private void m28374D() {
        for (ILayouterListener jVar : this.f10259t) {
            jVar.mo28287a(this);
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouter
    /* renamed from: j */
    public final int mo28293j() {
        return this.f10249j;
    }

    /* renamed from: f */
    private void m28369f(View view) {
        this.f10246g = this.f10251l.m32727n(view);
        this.f10245f = this.f10251l.m32728m(view);
        this.f10247h = this.f10251l.m32746e(view);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouter
    @CallSuper
    /* renamed from: a */
    public final boolean mo28299a(View view) {
        this.f10251l.m32768b(view, 0, 0);
        m28369f(view);
        if (m28365l()) {
            this.f10250k = true;
            mo28292p();
        }
        if (m28366k()) {
            return false;
        }
        this.f10248i++;
        this.f10240a.add(new Pair<>(mo28220b(view), view));
        return true;
    }

    /* renamed from: k */
    public final boolean m28366k() {
        return this.f10255p.mo28324a(this);
    }

    /* renamed from: l */
    public final boolean m28365l() {
        return this.f10257r.mo28331a(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m28371a(@NonNull IPlacer eVar) {
        this.f10256q = eVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouter
    @CallSuper
    /* renamed from: e */
    public final boolean mo28295e(View view) {
        m28369f(view);
        if (mo28219c(view)) {
            m28374D();
            this.f10248i = 0;
        }
        mo28218d(view);
        if (m28366k()) {
            return false;
        }
        this.f10248i++;
        this.f10251l.m32733i(view);
        return true;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouter
    /* renamed from: p */
    public final void mo28292p() {
        mo28216n();
        if (this.f10240a.size() > 0) {
            this.f10258s.mo28394a(this, mo28294g());
        }
        for (Pair<Rect, View> pair : this.f10240a) {
            View view = (View) pair.second;
            Rect a = m28373a(view, (Rect) pair.first);
            this.f10256q.mo28318a(view);
            this.f10251l.m32795a(view, a.left, a.top, a.right, a.bottom);
        }
        mo28215o();
        m28374D();
        this.f10249j = this.f10248i;
        this.f10248i = 0;
        this.f10240a.clear();
        this.f10250k = false;
    }

    /* renamed from: a */
    private Rect m28373a(View view, Rect rect) {
        return this.f10260u.mo28397a(this.f10254o.mo28398a(m28364q().m32746e(view))).mo28395a(mo28214t(), mo28213u(), rect);
    }

    @NonNull
    /* renamed from: q */
    public ChipsLayoutManager m28364q() {
        return this.f10251l;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouter
    /* renamed from: r */
    public int mo28291r() {
        return this.f10248i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouter
    /* renamed from: s */
    public int mo28290s() {
        return this.f10242c;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouter
    /* renamed from: v */
    public Rect mo28289v() {
        return new Rect(mo28145c(), mo28290s(), mo28147a(), mo28288w());
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouter
    /* renamed from: w */
    public int mo28288w() {
        return this.f10241b;
    }

    /* renamed from: x */
    final Rect m28363x() {
        return new Rect(this.f10244e, this.f10242c, this.f10243d, this.f10241b);
    }

    /* renamed from: y */
    public final int m28362y() {
        return this.f10244e;
    }

    /* renamed from: z */
    public final int m28361z() {
        return this.f10243d;
    }

    /* renamed from: A */
    public final int m28376A() {
        return this.f10245f;
    }

    /* renamed from: B */
    public final int m28375B() {
        return this.f10246g;
    }

    /* compiled from: AbstractLayouter.java */
    /* renamed from: com.beloo.widget.chipslayoutmanager.b.a$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1561a {

        /* renamed from: a */
        private ChipsLayoutManager f10262a;

        /* renamed from: b */
        private IViewCacheStorage f10263b;

        /* renamed from: c */
        private IBorder f10264c;

        /* renamed from: d */
        private IChildGravityResolver f10265d;

        /* renamed from: e */
        private IFinishingCriteria f10266e;

        /* renamed from: f */
        private IPlacer f10267f;

        /* renamed from: g */
        private ILayoutRowBreaker f10268g;

        /* renamed from: h */
        private Rect f10269h;

        /* renamed from: i */
        private HashSet<ILayouterListener> f10270i = new HashSet<>();

        /* renamed from: j */
        private IGravityModifiersFactory f10271j;

        /* renamed from: k */
        private IRowStrategy f10272k;

        /* renamed from: l */
        private AbstractPositionIterator f10273l;

        @NonNull
        /* renamed from: a */
        protected abstract AbstractLayouter mo28212a();

        @NonNull
        /* renamed from: a */
        public AbstractC1561a m28360a(@NonNull Rect rect) {
            this.f10269h = rect;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public final AbstractC1561a m28359a(@NonNull ChipsLayoutManager chipsLayoutManager) {
            this.f10262a = chipsLayoutManager;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: a */
        public final AbstractC1561a m28349a(@NonNull IViewCacheStorage aVar) {
            this.f10263b = aVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: a */
        public AbstractC1561a m28356a(IRowStrategy qVar) {
            this.f10272k = qVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: a */
        public final AbstractC1561a m28348a(@NonNull IBorder eVar) {
            this.f10264c = eVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: a */
        public final AbstractC1561a m28357a(@NonNull IGravityModifiersFactory pVar) {
            this.f10271j = pVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: a */
        public final AbstractC1561a m28358a(@NonNull IChildGravityResolver nVar) {
            this.f10265d = nVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: a */
        public final AbstractC1561a m28353a(@NonNull IFinishingCriteria pVar) {
            this.f10266e = pVar;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public final AbstractC1561a m28351a(@NonNull IPlacer eVar) {
            this.f10267f = eVar;
            return this;
        }

        @NonNull
        /* renamed from: a */
        final AbstractC1561a m28350a(@Nullable ILayouterListener jVar) {
            if (jVar != null) {
                this.f10270i.add(jVar);
            }
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: a */
        public final AbstractC1561a m28354a(@NonNull ILayoutRowBreaker hVar) {
            AssertionUtils.m28206a(hVar, "breaker shouldn't be null");
            this.f10268g = hVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: a */
        public final AbstractC1561a m28347a(@NonNull List<ILayouterListener> list) {
            this.f10270i.addAll(list);
            return this;
        }

        @NonNull
        /* renamed from: a */
        public AbstractC1561a m28352a(AbstractPositionIterator bVar) {
            this.f10273l = bVar;
            return this;
        }

        /* renamed from: b */
        public final AbstractLayouter m28346b() {
            if (this.f10262a == null) {
                throw new IllegalStateException("layoutManager can't be null, call #layoutManager()");
            } else if (this.f10268g == null) {
                throw new IllegalStateException("breaker can't be null, call #breaker()");
            } else if (this.f10264c == null) {
                throw new IllegalStateException("border can't be null, call #border()");
            } else if (this.f10263b == null) {
                throw new IllegalStateException("cacheStorage can't be null, call #cacheStorage()");
            } else if (this.f10272k == null) {
                throw new IllegalStateException("rowStrategy can't be null, call #rowStrategy()");
            } else if (this.f10269h == null) {
                throw new IllegalStateException("offsetRect can't be null, call #offsetRect()");
            } else if (this.f10266e == null) {
                throw new IllegalStateException("finishingCriteria can't be null, call #finishingCriteria()");
            } else if (this.f10267f == null) {
                throw new IllegalStateException("placer can't be null, call #placer()");
            } else if (this.f10271j == null) {
                throw new IllegalStateException("gravityModifiersFactory can't be null, call #gravityModifiersFactory()");
            } else if (this.f10265d == null) {
                throw new IllegalStateException("childGravityResolver can't be null, call #childGravityResolver()");
            } else if (this.f10273l != null) {
                return mo28212a();
            } else {
                throw new IllegalStateException("positionIterator can't be null, call #positionIterator()");
            }
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.IBorder
    /* renamed from: a */
    public final int mo28147a() {
        return this.f10253n.mo28147a();
    }

    @Override // com.beloo.widget.chipslayoutmanager.IBorder
    /* renamed from: b */
    public final int mo28146b() {
        return this.f10253n.mo28146b();
    }

    @Override // com.beloo.widget.chipslayoutmanager.IBorder
    /* renamed from: c */
    public final int mo28145c() {
        return this.f10253n.mo28145c();
    }

    @Override // com.beloo.widget.chipslayoutmanager.IBorder
    /* renamed from: d */
    public final int mo28144d() {
        return this.f10253n.mo28144d();
    }
}
