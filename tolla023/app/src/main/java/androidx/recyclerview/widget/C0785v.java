package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import p006b.p020d.C0939d;
import p006b.p020d.C0947g;
import p006b.p028g.p037k.AbstractC1086e;
import p006b.p028g.p037k.C1087f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.recyclerview.widget.v */
/* loaded from: classes.dex */
public class C0785v {

    /* renamed from: a */
    final C0947g<RecyclerView.AbstractC0675d0, C0786a> f3920a = new C0947g<>();

    /* renamed from: b */
    final C0939d<RecyclerView.AbstractC0675d0> f3921b = new C0939d<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.v$a */
    /* loaded from: classes.dex */
    public static class C0786a {

        /* renamed from: a */
        static AbstractC1086e<C0786a> f3922a = new C1087f(20);

        /* renamed from: b */
        int f3923b;

        /* renamed from: c */
        RecyclerView.AbstractC0685m.C0688c f3924c;

        /* renamed from: d */
        RecyclerView.AbstractC0685m.C0688c f3925d;

        private C0786a() {
        }

        /* renamed from: a */
        static void m24056a() {
            do {
            } while (f3922a.mo13838b() != null);
        }

        /* renamed from: b */
        static C0786a m24055b() {
            C0786a mo13838b = f3922a.mo13838b();
            return mo13838b == null ? new C0786a() : mo13838b;
        }

        /* renamed from: c */
        static void m24054c(C0786a c0786a) {
            c0786a.f3923b = 0;
            c0786a.f3924c = null;
            c0786a.f3925d = null;
            f3922a.mo13839a(c0786a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.v$b */
    /* loaded from: classes.dex */
    public interface AbstractC0787b {
        /* renamed from: a */
        void mo24053a(RecyclerView.AbstractC0675d0 abstractC0675d0);

        /* renamed from: b */
        void mo24052b(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0685m.C0688c c0688c, RecyclerView.AbstractC0685m.C0688c c0688c2);

        /* renamed from: c */
        void mo24051c(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0685m.C0688c c0688c, RecyclerView.AbstractC0685m.C0688c c0688c2);

        /* renamed from: d */
        void mo24050d(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0685m.C0688c c0688c, RecyclerView.AbstractC0685m.C0688c c0688c2);
    }

    /* renamed from: l */
    private RecyclerView.AbstractC0685m.C0688c m24062l(RecyclerView.AbstractC0675d0 abstractC0675d0, int i) {
        C0786a m23572m;
        RecyclerView.AbstractC0685m.C0688c c0688c;
        int m23576f = this.f3920a.m23576f(abstractC0675d0);
        if (m23576f >= 0 && (m23572m = this.f3920a.m23572m(m23576f)) != null) {
            int i2 = m23572m.f3923b;
            if ((i2 & i) != 0) {
                int i3 = (~i) & i2;
                m23572m.f3923b = i3;
                if (i == 4) {
                    c0688c = m23572m.f3924c;
                } else if (i != 8) {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                } else {
                    c0688c = m23572m.f3925d;
                }
                if ((i3 & 12) == 0) {
                    this.f3920a.mo13899k(m23576f);
                    C0786a.m24054c(m23572m);
                }
                return c0688c;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24073a(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0685m.C0688c c0688c) {
        C0786a c0786a = this.f3920a.get(abstractC0675d0);
        if (c0786a == null) {
            c0786a = C0786a.m24055b();
            this.f3920a.put(abstractC0675d0, c0786a);
        }
        c0786a.f3923b |= 2;
        c0786a.f3924c = c0688c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m24072b(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        C0786a c0786a = this.f3920a.get(abstractC0675d0);
        if (c0786a == null) {
            c0786a = C0786a.m24055b();
            this.f3920a.put(abstractC0675d0, c0786a);
        }
        c0786a.f3923b |= 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m24071c(long j, RecyclerView.AbstractC0675d0 abstractC0675d0) {
        this.f3921b.m23613i(j, abstractC0675d0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m24070d(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0685m.C0688c c0688c) {
        C0786a c0786a = this.f3920a.get(abstractC0675d0);
        if (c0786a == null) {
            c0786a = C0786a.m24055b();
            this.f3920a.put(abstractC0675d0, c0786a);
        }
        c0786a.f3925d = c0688c;
        c0786a.f3923b |= 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m24069e(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0685m.C0688c c0688c) {
        C0786a c0786a = this.f3920a.get(abstractC0675d0);
        if (c0786a == null) {
            c0786a = C0786a.m24055b();
            this.f3920a.put(abstractC0675d0, c0786a);
        }
        c0786a.f3924c = c0688c;
        c0786a.f3923b |= 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m24068f() {
        this.f3920a.clear();
        this.f3921b.m23620b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public RecyclerView.AbstractC0675d0 m24067g(long j) {
        return this.f3921b.m23617e(j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public boolean m24066h(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        C0786a c0786a = this.f3920a.get(abstractC0675d0);
        return (c0786a == null || (c0786a.f3923b & 1) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public boolean m24065i(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        C0786a c0786a = this.f3920a.get(abstractC0675d0);
        return (c0786a == null || (c0786a.f3923b & 4) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void m24064j() {
        C0786a.m24056a();
    }

    /* renamed from: k */
    public void m24063k(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        m24058p(abstractC0675d0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public RecyclerView.AbstractC0685m.C0688c m24061m(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        return m24062l(abstractC0675d0, 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public RecyclerView.AbstractC0685m.C0688c m24060n(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        return m24062l(abstractC0675d0, 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public void m24059o(AbstractC0787b abstractC0787b) {
        RecyclerView.AbstractC0685m.C0688c c0688c;
        RecyclerView.AbstractC0685m.C0688c c0688c2;
        for (int size = this.f3920a.size() - 1; size >= 0; size--) {
            RecyclerView.AbstractC0675d0 m23573i = this.f3920a.m23573i(size);
            C0786a mo13899k = this.f3920a.mo13899k(size);
            int i = mo13899k.f3923b;
            if ((i & 3) != 3) {
                if ((i & 1) != 0) {
                    c0688c = mo13899k.f3924c;
                    if (c0688c != null) {
                        c0688c2 = mo13899k.f3925d;
                    }
                } else {
                    if ((i & 14) != 14) {
                        if ((i & 12) == 12) {
                            abstractC0787b.mo24050d(m23573i, mo13899k.f3924c, mo13899k.f3925d);
                        } else if ((i & 4) != 0) {
                            c0688c = mo13899k.f3924c;
                            c0688c2 = null;
                        } else if ((i & 8) == 0) {
                        }
                        C0786a.m24054c(mo13899k);
                    }
                    abstractC0787b.mo24052b(m23573i, mo13899k.f3924c, mo13899k.f3925d);
                    C0786a.m24054c(mo13899k);
                }
                abstractC0787b.mo24051c(m23573i, c0688c, c0688c2);
                C0786a.m24054c(mo13899k);
            }
            abstractC0787b.mo24053a(m23573i);
            C0786a.m24054c(mo13899k);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public void m24058p(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        C0786a c0786a = this.f3920a.get(abstractC0675d0);
        if (c0786a == null) {
            return;
        }
        c0786a.f3923b &= -2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public void m24057q(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        int m23610l = this.f3921b.m23610l() - 1;
        while (true) {
            if (m23610l < 0) {
                break;
            } else if (abstractC0675d0 == this.f3921b.m23609m(m23610l)) {
                this.f3921b.m23611k(m23610l);
                break;
            } else {
                m23610l--;
            }
        }
        C0786a remove = this.f3920a.remove(abstractC0675d0);
        if (remove != null) {
            C0786a.m24054c(remove);
        }
    }
}
