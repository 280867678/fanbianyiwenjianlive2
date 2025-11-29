package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.Map;
import java.util.WeakHashMap;
import p006b.p028g.p038l.C1065a;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.C1098c;
import p006b.p028g.p038l.p039f0.C1103d;

/* renamed from: androidx.recyclerview.widget.q */
/* loaded from: classes.dex */
public class C0752q extends C1065a {

    /* renamed from: d */
    final RecyclerView f3852d;

    /* renamed from: e */
    private final C0753a f3853e;

    /* renamed from: androidx.recyclerview.widget.q$a */
    /* loaded from: classes.dex */
    public static class C0753a extends C1065a {

        /* renamed from: d */
        final C0752q f3854d;

        /* renamed from: e */
        private Map<View, C1065a> f3855e = new WeakHashMap();

        public C0753a(C0752q c0752q) {
            this.f3854d = c0752q;
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: a */
        public boolean mo2928a(View view, AccessibilityEvent accessibilityEvent) {
            C1065a c1065a = this.f3855e.get(view);
            return c1065a != null ? c1065a.mo2928a(view, accessibilityEvent) : super.mo2928a(view, accessibilityEvent);
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: b */
        public C1103d mo4554b(View view) {
            C1065a c1065a = this.f3855e.get(view);
            return c1065a != null ? c1065a.mo4554b(view) : super.mo4554b(view);
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: f */
        public void mo2822f(View view, AccessibilityEvent accessibilityEvent) {
            C1065a c1065a = this.f3855e.get(view);
            if (c1065a != null) {
                c1065a.mo2822f(view, accessibilityEvent);
            } else {
                super.mo2822f(view, accessibilityEvent);
            }
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: g */
        public void mo2823g(View view, C1098c c1098c) {
            if (!this.f3854d.mo4553o() && this.f3854d.f3852d.getLayoutManager() != null) {
                this.f3854d.f3852d.getLayoutManager().mo3963X0(view, c1098c);
                C1065a c1065a = this.f3855e.get(view);
                if (c1065a != null) {
                    c1065a.mo2823g(view, c1098c);
                    return;
                }
            }
            super.mo2823g(view, c1098c);
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: h */
        public void mo4555h(View view, AccessibilityEvent accessibilityEvent) {
            C1065a c1065a = this.f3855e.get(view);
            if (c1065a != null) {
                c1065a.mo4555h(view, accessibilityEvent);
            } else {
                super.mo4555h(view, accessibilityEvent);
            }
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: i */
        public boolean mo2929i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            C1065a c1065a = this.f3855e.get(viewGroup);
            return c1065a != null ? c1065a.mo2929i(viewGroup, view, accessibilityEvent) : super.mo2929i(viewGroup, view, accessibilityEvent);
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: j */
        public boolean mo2824j(View view, int i, Bundle bundle) {
            if (this.f3854d.mo4553o() || this.f3854d.f3852d.getLayoutManager() == null) {
                return super.mo2824j(view, i, bundle);
            }
            C1065a c1065a = this.f3855e.get(view);
            if (c1065a != null) {
                if (c1065a.mo2824j(view, i, bundle)) {
                    return true;
                }
            } else if (super.mo2824j(view, i, bundle)) {
                return true;
            }
            return this.f3854d.f3852d.getLayoutManager().mo4000r1(view, i, bundle);
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: l */
        public void mo4556l(View view, int i) {
            C1065a c1065a = this.f3855e.get(view);
            if (c1065a != null) {
                c1065a.mo4556l(view, i);
            } else {
                super.mo4556l(view, i);
            }
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: m */
        public void mo4557m(View view, AccessibilityEvent accessibilityEvent) {
            C1065a c1065a = this.f3855e.get(view);
            if (c1065a != null) {
                c1065a.mo4557m(view, accessibilityEvent);
            } else {
                super.mo4557m(view, accessibilityEvent);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: n */
        public C1065a mo4558n(View view) {
            return this.f3855e.remove(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: o */
        public void mo4559o(View view) {
            C1065a m6314l = C1132w.m6314l(view);
            if (m6314l == null || m6314l == this) {
                return;
            }
            this.f3855e.put(view, m6314l);
        }
    }

    public C0752q(RecyclerView recyclerView) {
        this.f3852d = recyclerView;
        C1065a mo4552n = mo4552n();
        this.f3853e = (mo4552n == null || !(mo4552n instanceof C0753a)) ? new C0753a(this) : (C0753a) mo4552n;
    }

    @Override // p006b.p028g.p038l.C1065a
    /* renamed from: f */
    public void mo2822f(View view, AccessibilityEvent accessibilityEvent) {
        super.mo2822f(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || mo4553o()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() == null) {
            return;
        }
        recyclerView.getLayoutManager().mo3701T0(accessibilityEvent);
    }

    @Override // p006b.p028g.p038l.C1065a
    /* renamed from: g */
    public void mo2823g(View view, C1098c c1098c) {
        super.mo2823g(view, c1098c);
        if (mo4553o() || this.f3852d.getLayoutManager() == null) {
            return;
        }
        this.f3852d.getLayoutManager().mo3959V0(c1098c);
    }

    @Override // p006b.p028g.p038l.C1065a
    /* renamed from: j */
    public boolean mo2824j(View view, int i, Bundle bundle) {
        if (super.mo2824j(view, i, bundle)) {
            return true;
        }
        if (!mo4553o() && this.f3852d.getLayoutManager() != null) {
            return this.f3852d.getLayoutManager().mo3997p1(i, bundle);
        }
        return false;
    }

    /* renamed from: n */
    public C1065a mo4552n() {
        return this.f3853e;
    }

    /* renamed from: o */
    boolean mo4553o() {
        return this.f3852d.mo3867p0();
    }
}
