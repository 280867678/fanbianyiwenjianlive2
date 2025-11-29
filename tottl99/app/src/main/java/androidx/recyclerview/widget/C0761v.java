package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import p006b.p020d.C0913d;
import p006b.p020d.C0921g;
import p006b.p028g.p037k.AbstractC1060e;
import p006b.p028g.p037k.C1061f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.recyclerview.widget.v */
/* loaded from: classes.dex */
public class C0761v {

    /* renamed from: a */
    final C0921g<RecyclerView.AbstractC0658d0, C0762a> f3869a = new C0921g<>();

    /* renamed from: b */
    final C0913d<RecyclerView.AbstractC0658d0> f3870b = new C0913d<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.v$a */
    /* loaded from: classes.dex */
    public static class C0762a {

        /* renamed from: a */
        static AbstractC1060e<C0762a> f3871a = new C1061f(20);

        /* renamed from: b */
        int f3872b;

        /* renamed from: c */
        RecyclerView.AbstractC0668m.C0671c f3873c;

        /* renamed from: d */
        RecyclerView.AbstractC0668m.C0671c f3874d;

        private C0762a() {
        }

        /* renamed from: a */
        static void m4458a() {
            do {
            } while (f3871a.mo5915b() != null);
        }

        /* renamed from: b */
        static C0762a m4459b() {
            C0762a mo5915b = f3871a.mo5915b();
            return mo5915b == null ? new C0762a() : mo5915b;
        }

        /* renamed from: c */
        static void m4460c(C0762a c0762a) {
            c0762a.f3872b = 0;
            c0762a.f3873c = null;
            c0762a.f3874d = null;
            f3871a.mo5914a(c0762a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.v$b */
    /* loaded from: classes.dex */
    public interface AbstractC0763b {
        /* renamed from: a */
        void mo4041a(RecyclerView.AbstractC0658d0 abstractC0658d0);

        /* renamed from: b */
        void mo4042b(RecyclerView.AbstractC0658d0 abstractC0658d0, RecyclerView.AbstractC0668m.C0671c c0671c, RecyclerView.AbstractC0668m.C0671c c0671c2);

        /* renamed from: c */
        void mo4043c(RecyclerView.AbstractC0658d0 abstractC0658d0, RecyclerView.AbstractC0668m.C0671c c0671c, RecyclerView.AbstractC0668m.C0671c c0671c2);

        /* renamed from: d */
        void mo4044d(RecyclerView.AbstractC0658d0 abstractC0658d0, RecyclerView.AbstractC0668m.C0671c c0671c, RecyclerView.AbstractC0668m.C0671c c0671c2);
    }

    /* renamed from: l */
    private RecyclerView.AbstractC0668m.C0671c m4441l(RecyclerView.AbstractC0658d0 abstractC0658d0, int i) {
        C0762a mo5389m;
        RecyclerView.AbstractC0668m.C0671c c0671c;
        int mo5378f = this.f3869a.mo5378f(abstractC0658d0);
        if (mo5378f >= 0 && (mo5389m = this.f3869a.mo5389m(mo5378f)) != null) {
            int i2 = mo5389m.f3872b;
            if ((i2 & i) != 0) {
                int i3 = (~i) & i2;
                mo5389m.f3872b = i3;
                if (i == 4) {
                    c0671c = mo5389m.f3873c;
                } else if (i != 8) {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                } else {
                    c0671c = mo5389m.f3874d;
                }
                if ((i3 & 12) == 0) {
                    this.f3869a.mo5387k(mo5378f);
                    C0762a.m4460c(mo5389m);
                }
                return c0671c;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo4586a(RecyclerView.AbstractC0658d0 abstractC0658d0, RecyclerView.AbstractC0668m.C0671c c0671c) {
        C0762a c0762a = this.f3869a.get(abstractC0658d0);
        if (c0762a == null) {
            c0762a = C0762a.m4459b();
            this.f3869a.put(abstractC0658d0, c0762a);
        }
        c0762a.f3872b |= 2;
        c0762a.f3873c = c0671c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo4587b(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        C0762a c0762a = this.f3869a.get(abstractC0658d0);
        if (c0762a == null) {
            c0762a = C0762a.m4459b();
            this.f3869a.put(abstractC0658d0, c0762a);
        }
        c0762a.f3872b |= 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo4588c(long j, RecyclerView.AbstractC0658d0 abstractC0658d0) {
        this.f3870b.mo5297i(j, abstractC0658d0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo4589d(RecyclerView.AbstractC0658d0 abstractC0658d0, RecyclerView.AbstractC0668m.C0671c c0671c) {
        C0762a c0762a = this.f3869a.get(abstractC0658d0);
        if (c0762a == null) {
            c0762a = C0762a.m4459b();
            this.f3869a.put(abstractC0658d0, c0762a);
        }
        c0762a.f3874d = c0671c;
        c0762a.f3872b |= 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void mo4590e(RecyclerView.AbstractC0658d0 abstractC0658d0, RecyclerView.AbstractC0668m.C0671c c0671c) {
        C0762a c0762a = this.f3869a.get(abstractC0658d0);
        if (c0762a == null) {
            c0762a = C0762a.m4459b();
            this.f3869a.put(abstractC0658d0, c0762a);
        }
        c0762a.f3873c = c0671c;
        c0762a.f3872b |= 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void mo4591f() {
        this.f3869a.clear();
        this.f3870b.mo5290b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public RecyclerView.AbstractC0658d0 mo4592g(long j) {
        return this.f3870b.mo5293e(j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public boolean mo4593h(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        C0762a c0762a = this.f3869a.get(abstractC0658d0);
        return (c0762a == null || (c0762a.f3872b & 1) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public boolean mo4594i(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        C0762a c0762a = this.f3869a.get(abstractC0658d0);
        return (c0762a == null || (c0762a.f3872b & 4) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void mo4595j() {
        C0762a.m4458a();
    }

    /* renamed from: k */
    public void mo4596k(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        mo4600p(abstractC0658d0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public RecyclerView.AbstractC0668m.C0671c mo4597m(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        return m4441l(abstractC0658d0, 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public RecyclerView.AbstractC0668m.C0671c mo4598n(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        return m4441l(abstractC0658d0, 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public void mo4599o(AbstractC0763b abstractC0763b) {
        RecyclerView.AbstractC0668m.C0671c c0671c;
        RecyclerView.AbstractC0668m.C0671c c0671c2;
        for (int size = this.f3869a.size() - 1; size >= 0; size--) {
            RecyclerView.AbstractC0658d0 mo5384i = this.f3869a.mo5384i(size);
            C0762a mo5387k = this.f3869a.mo5387k(size);
            int i = mo5387k.f3872b;
            if ((i & 3) != 3) {
                if ((i & 1) != 0) {
                    c0671c = mo5387k.f3873c;
                    if (c0671c != null) {
                        c0671c2 = mo5387k.f3874d;
                    }
                } else {
                    if ((i & 14) != 14) {
                        if ((i & 12) == 12) {
                            abstractC0763b.mo4044d(mo5384i, mo5387k.f3873c, mo5387k.f3874d);
                        } else if ((i & 4) != 0) {
                            c0671c = mo5387k.f3873c;
                            c0671c2 = null;
                        } else if ((i & 8) == 0) {
                        }
                        C0762a.m4460c(mo5387k);
                    }
                    abstractC0763b.mo4042b(mo5384i, mo5387k.f3873c, mo5387k.f3874d);
                    C0762a.m4460c(mo5387k);
                }
                abstractC0763b.mo4043c(mo5384i, c0671c, c0671c2);
                C0762a.m4460c(mo5387k);
            }
            abstractC0763b.mo4041a(mo5384i);
            C0762a.m4460c(mo5387k);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public void mo4600p(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        C0762a c0762a = this.f3869a.get(abstractC0658d0);
        if (c0762a == null) {
            return;
        }
        c0762a.f3872b &= -2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public void mo4601q(RecyclerView.AbstractC0658d0 abstractC0658d0) {
        int mo5300m = this.f3870b.mo5300m() - 1;
        while (true) {
            if (mo5300m < 0) {
                break;
            } else if (abstractC0658d0 == this.f3870b.mo5301n(mo5300m)) {
                this.f3870b.mo5299k(mo5300m);
                break;
            } else {
                mo5300m--;
            }
        }
        C0762a remove = this.f3869a.remove(abstractC0658d0);
        if (remove != null) {
            C0762a.m4460c(remove);
        }
    }
}
