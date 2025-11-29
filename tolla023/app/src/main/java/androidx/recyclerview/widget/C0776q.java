package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.Map;
import java.util.WeakHashMap;
import p006b.p028g.p038l.C1091a;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.C1124c;
import p006b.p028g.p038l.p039f0.C1129d;

/* renamed from: androidx.recyclerview.widget.q */
/* loaded from: classes.dex */
public class C0776q extends C1091a {

    /* renamed from: d */
    final RecyclerView f3903d;

    /* renamed from: e */
    private final C0777a f3904e;

    /* renamed from: androidx.recyclerview.widget.q$a */
    /* loaded from: classes.dex */
    public static class C0777a extends C1091a {

        /* renamed from: d */
        final C0776q f3905d;

        /* renamed from: e */
        private Map<View, C1091a> f3906e = new WeakHashMap();

        public C0777a(C0776q c0776q) {
            this.f3905d = c0776q;
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: a */
        public boolean mo22888a(View view, AccessibilityEvent accessibilityEvent) {
            C1091a c1091a = this.f3906e.get(view);
            return c1091a != null ? c1091a.mo22888a(view, accessibilityEvent) : super.mo22888a(view, accessibilityEvent);
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: b */
        public C1129d mo22473b(View view) {
            C1091a c1091a = this.f3906e.get(view);
            return c1091a != null ? c1091a.mo22473b(view) : super.mo22473b(view);
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: f */
        public void mo10394f(View view, AccessibilityEvent accessibilityEvent) {
            C1091a c1091a = this.f3906e.get(view);
            if (c1091a != null) {
                c1091a.mo10394f(view, accessibilityEvent);
            } else {
                super.mo10394f(view, accessibilityEvent);
            }
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: g */
        public void mo9474g(View view, C1124c c1124c) {
            if (!this.f3905d.m24126o() && this.f3905d.f3903d.getLayoutManager() != null) {
                this.f3905d.f3903d.getLayoutManager().m24664X0(view, c1124c);
                C1091a c1091a = this.f3906e.get(view);
                if (c1091a != null) {
                    c1091a.mo9474g(view, c1124c);
                    return;
                }
            }
            super.mo9474g(view, c1124c);
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: h */
        public void mo9600h(View view, AccessibilityEvent accessibilityEvent) {
            C1091a c1091a = this.f3906e.get(view);
            if (c1091a != null) {
                c1091a.mo9600h(view, accessibilityEvent);
            } else {
                super.mo9600h(view, accessibilityEvent);
            }
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: i */
        public boolean mo22884i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            C1091a c1091a = this.f3906e.get(viewGroup);
            return c1091a != null ? c1091a.mo22884i(viewGroup, view, accessibilityEvent) : super.mo22884i(viewGroup, view, accessibilityEvent);
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: j */
        public boolean mo9902j(View view, int i, Bundle bundle) {
            if (this.f3905d.m24126o() || this.f3905d.f3903d.getLayoutManager() == null) {
                return super.mo9902j(view, i, bundle);
            }
            C1091a c1091a = this.f3906e.get(view);
            if (c1091a != null) {
                if (c1091a.mo9902j(view, i, bundle)) {
                    return true;
                }
            } else if (super.mo9902j(view, i, bundle)) {
                return true;
            }
            return this.f3905d.f3903d.getLayoutManager().m24631r1(view, i, bundle);
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: l */
        public void mo22882l(View view, int i) {
            C1091a c1091a = this.f3906e.get(view);
            if (c1091a != null) {
                c1091a.mo22882l(view, i);
            } else {
                super.mo22882l(view, i);
            }
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: m */
        public void mo22881m(View view, AccessibilityEvent accessibilityEvent) {
            C1091a c1091a = this.f3906e.get(view);
            if (c1091a != null) {
                c1091a.mo22881m(view, accessibilityEvent);
            } else {
                super.mo22881m(view, accessibilityEvent);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: n */
        public C1091a m24125n(View view) {
            return this.f3906e.remove(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: o */
        public void m24124o(View view) {
            C1091a m22579l = C1158w.m22579l(view);
            if (m22579l == null || m22579l == this) {
                return;
            }
            this.f3906e.put(view, m22579l);
        }
    }

    public C0776q(RecyclerView recyclerView) {
        this.f3903d = recyclerView;
        C1091a m24127n = m24127n();
        this.f3904e = (m24127n == null || !(m24127n instanceof C0777a)) ? new C0777a(this) : (C0777a) m24127n;
    }

    @Override // p006b.p028g.p038l.C1091a
    /* renamed from: f */
    public void mo10394f(View view, AccessibilityEvent accessibilityEvent) {
        super.mo10394f(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || m24126o()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() == null) {
            return;
        }
        recyclerView.getLayoutManager().mo24463T0(accessibilityEvent);
    }

    @Override // p006b.p028g.p038l.C1091a
    /* renamed from: g */
    public void mo9474g(View view, C1124c c1124c) {
        super.mo9474g(view, c1124c);
        if (m24126o() || this.f3903d.getLayoutManager() == null) {
            return;
        }
        this.f3903d.getLayoutManager().m24668V0(c1124c);
    }

    @Override // p006b.p028g.p038l.C1091a
    /* renamed from: j */
    public boolean mo9902j(View view, int i, Bundle bundle) {
        if (super.mo9902j(view, i, bundle)) {
            return true;
        }
        if (!m24126o() && this.f3903d.getLayoutManager() != null) {
            return this.f3903d.getLayoutManager().m24635p1(i, bundle);
        }
        return false;
    }

    /* renamed from: n */
    public C1091a m24127n() {
        return this.f3904e;
    }

    /* renamed from: o */
    boolean m24126o() {
        return this.f3903d.m24742p0();
    }
}
