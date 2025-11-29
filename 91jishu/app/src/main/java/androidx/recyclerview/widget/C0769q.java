package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.Map;
import java.util.WeakHashMap;
import p006b.p028g.p038l.C1083a;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.C1116c;
import p006b.p028g.p038l.p039f0.C1121d;

/* renamed from: androidx.recyclerview.widget.q */
/* loaded from: classes.dex */
public class C0769q extends C1083a {

    /* renamed from: d */
    final RecyclerView f3858d;

    /* renamed from: e */
    private final C0770a f3859e;

    /* renamed from: androidx.recyclerview.widget.q$a */
    /* loaded from: classes.dex */
    public static class C0770a extends C1083a {

        /* renamed from: d */
        final C0769q f3860d;

        /* renamed from: e */
        private Map<View, C1083a> f3861e = new WeakHashMap();

        public C0770a(C0769q c0769q) {
            this.f3860d = c0769q;
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: a */
        public boolean mo21843a(View view, AccessibilityEvent accessibilityEvent) {
            C1083a c1083a = this.f3861e.get(view);
            return c1083a != null ? c1083a.mo21843a(view, accessibilityEvent) : super.mo21843a(view, accessibilityEvent);
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: b */
        public C1121d mo21428b(View view) {
            C1083a c1083a = this.f3861e.get(view);
            return c1083a != null ? c1083a.mo21428b(view) : super.mo21428b(view);
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: f */
        public void mo9484f(View view, AccessibilityEvent accessibilityEvent) {
            C1083a c1083a = this.f3861e.get(view);
            if (c1083a != null) {
                c1083a.mo9484f(view, accessibilityEvent);
            } else {
                super.mo9484f(view, accessibilityEvent);
            }
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: g */
        public void mo8564g(View view, C1116c c1116c) {
            if (!this.f3860d.m23124o() && this.f3860d.f3858d.getLayoutManager() != null) {
                this.f3860d.f3858d.getLayoutManager().m23630X0(view, c1116c);
                C1083a c1083a = this.f3861e.get(view);
                if (c1083a != null) {
                    c1083a.mo8564g(view, c1116c);
                    return;
                }
            }
            super.mo8564g(view, c1116c);
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: h */
        public void mo8690h(View view, AccessibilityEvent accessibilityEvent) {
            C1083a c1083a = this.f3861e.get(view);
            if (c1083a != null) {
                c1083a.mo8690h(view, accessibilityEvent);
            } else {
                super.mo8690h(view, accessibilityEvent);
            }
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: i */
        public boolean mo21839i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            C1083a c1083a = this.f3861e.get(viewGroup);
            return c1083a != null ? c1083a.mo21839i(viewGroup, view, accessibilityEvent) : super.mo21839i(viewGroup, view, accessibilityEvent);
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: j */
        public boolean mo8992j(View view, int i, Bundle bundle) {
            if (this.f3860d.m23124o() || this.f3860d.f3858d.getLayoutManager() == null) {
                return super.mo8992j(view, i, bundle);
            }
            C1083a c1083a = this.f3861e.get(view);
            if (c1083a != null) {
                if (c1083a.mo8992j(view, i, bundle)) {
                    return true;
                }
            } else if (super.mo8992j(view, i, bundle)) {
                return true;
            }
            return this.f3860d.f3858d.getLayoutManager().m23597r1(view, i, bundle);
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: l */
        public void mo21837l(View view, int i) {
            C1083a c1083a = this.f3861e.get(view);
            if (c1083a != null) {
                c1083a.mo21837l(view, i);
            } else {
                super.mo21837l(view, i);
            }
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: m */
        public void mo21836m(View view, AccessibilityEvent accessibilityEvent) {
            C1083a c1083a = this.f3861e.get(view);
            if (c1083a != null) {
                c1083a.mo21836m(view, accessibilityEvent);
            } else {
                super.mo21836m(view, accessibilityEvent);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: n */
        public C1083a m23123n(View view) {
            return this.f3861e.remove(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: o */
        public void m23122o(View view) {
            C1083a m21534l = C1150w.m21534l(view);
            if (m21534l == null || m21534l == this) {
                return;
            }
            this.f3861e.put(view, m21534l);
        }
    }

    public C0769q(RecyclerView recyclerView) {
        this.f3858d = recyclerView;
        C1083a m23125n = m23125n();
        this.f3859e = (m23125n == null || !(m23125n instanceof C0770a)) ? new C0770a(this) : (C0770a) m23125n;
    }

    @Override // p006b.p028g.p038l.C1083a
    /* renamed from: f */
    public void mo9484f(View view, AccessibilityEvent accessibilityEvent) {
        super.mo9484f(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || m23124o()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() == null) {
            return;
        }
        recyclerView.getLayoutManager().mo23429T0(accessibilityEvent);
    }

    @Override // p006b.p028g.p038l.C1083a
    /* renamed from: g */
    public void mo8564g(View view, C1116c c1116c) {
        super.mo8564g(view, c1116c);
        if (m23124o() || this.f3858d.getLayoutManager() == null) {
            return;
        }
        this.f3858d.getLayoutManager().m23634V0(c1116c);
    }

    @Override // p006b.p028g.p038l.C1083a
    /* renamed from: j */
    public boolean mo8992j(View view, int i, Bundle bundle) {
        if (super.mo8992j(view, i, bundle)) {
            return true;
        }
        if (!m23124o() && this.f3858d.getLayoutManager() != null) {
            return this.f3858d.getLayoutManager().m23601p1(i, bundle);
        }
        return false;
    }

    /* renamed from: n */
    public C1083a m23125n() {
        return this.f3859e;
    }

    /* renamed from: o */
    boolean m23124o() {
        return this.f3858d.m23708p0();
    }
}
