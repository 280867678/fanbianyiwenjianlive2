package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import p006b.p020d.C0931d;
import p006b.p020d.C0939g;
import p006b.p028g.p037k.AbstractC1078e;
import p006b.p028g.p037k.C1079f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.recyclerview.widget.v */
/* loaded from: classes.dex */
public class C0778v {

    /* renamed from: a */
    final C0939g<RecyclerView.AbstractC0675d0, C0779a> f3875a = new C0939g<>();

    /* renamed from: b */
    final C0931d<RecyclerView.AbstractC0675d0> f3876b = new C0931d<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.v$a */
    /* loaded from: classes.dex */
    public static class C0779a {

        /* renamed from: a */
        static AbstractC1078e<C0779a> f3877a = new C1079f(20);

        /* renamed from: b */
        int f3878b;

        /* renamed from: c */
        RecyclerView.AbstractC0685m.C0688c f3879c;

        /* renamed from: d */
        RecyclerView.AbstractC0685m.C0688c f3880d;

        private C0779a() {
        }

        /* renamed from: a */
        static void m23054a() {
            do {
            } while (f3877a.mo12927b() != null);
        }

        /* renamed from: b */
        static C0779a m23053b() {
            C0779a mo12927b = f3877a.mo12927b();
            return mo12927b == null ? new C0779a() : mo12927b;
        }

        /* renamed from: c */
        static void m23052c(C0779a c0779a) {
            c0779a.f3878b = 0;
            c0779a.f3879c = null;
            c0779a.f3880d = null;
            f3877a.mo12928a(c0779a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.v$b */
    /* loaded from: classes.dex */
    public interface AbstractC0780b {
        /* renamed from: a */
        void mo23051a(RecyclerView.AbstractC0675d0 abstractC0675d0);

        /* renamed from: b */
        void mo23050b(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0685m.C0688c c0688c, RecyclerView.AbstractC0685m.C0688c c0688c2);

        /* renamed from: c */
        void mo23049c(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0685m.C0688c c0688c, RecyclerView.AbstractC0685m.C0688c c0688c2);

        /* renamed from: d */
        void mo23048d(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0685m.C0688c c0688c, RecyclerView.AbstractC0685m.C0688c c0688c2);
    }

    /* renamed from: l */
    private RecyclerView.AbstractC0685m.C0688c m23060l(RecyclerView.AbstractC0675d0 abstractC0675d0, int i) {
        C0779a m22527m;
        RecyclerView.AbstractC0685m.C0688c c0688c;
        int m22531f = this.f3875a.m22531f(abstractC0675d0);
        if (m22531f >= 0 && (m22527m = this.f3875a.m22527m(m22531f)) != null) {
            int i2 = m22527m.f3878b;
            if ((i2 & i) != 0) {
                int i3 = (~i) & i2;
                m22527m.f3878b = i3;
                if (i == 4) {
                    c0688c = m22527m.f3879c;
                } else if (i != 8) {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                } else {
                    c0688c = m22527m.f3880d;
                }
                if ((i3 & 12) == 0) {
                    this.f3875a.mo12988k(m22531f);
                    C0779a.m23052c(m22527m);
                }
                return c0688c;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m23071a(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0685m.C0688c c0688c) {
        C0779a c0779a = this.f3875a.get(abstractC0675d0);
        if (c0779a == null) {
            c0779a = C0779a.m23053b();
            this.f3875a.put(abstractC0675d0, c0779a);
        }
        c0779a.f3878b |= 2;
        c0779a.f3879c = c0688c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m23070b(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        C0779a c0779a = this.f3875a.get(abstractC0675d0);
        if (c0779a == null) {
            c0779a = C0779a.m23053b();
            this.f3875a.put(abstractC0675d0, c0779a);
        }
        c0779a.f3878b |= 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m23069c(long j, RecyclerView.AbstractC0675d0 abstractC0675d0) {
        this.f3876b.m22568i(j, abstractC0675d0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m23068d(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0685m.C0688c c0688c) {
        C0779a c0779a = this.f3875a.get(abstractC0675d0);
        if (c0779a == null) {
            c0779a = C0779a.m23053b();
            this.f3875a.put(abstractC0675d0, c0779a);
        }
        c0779a.f3880d = c0688c;
        c0779a.f3878b |= 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m23067e(RecyclerView.AbstractC0675d0 abstractC0675d0, RecyclerView.AbstractC0685m.C0688c c0688c) {
        C0779a c0779a = this.f3875a.get(abstractC0675d0);
        if (c0779a == null) {
            c0779a = C0779a.m23053b();
            this.f3875a.put(abstractC0675d0, c0779a);
        }
        c0779a.f3879c = c0688c;
        c0779a.f3878b |= 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m23066f() {
        this.f3875a.clear();
        this.f3876b.m22575b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public RecyclerView.AbstractC0675d0 m23065g(long j) {
        return this.f3876b.m22572e(j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public boolean m23064h(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        C0779a c0779a = this.f3875a.get(abstractC0675d0);
        return (c0779a == null || (c0779a.f3878b & 1) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public boolean m23063i(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        C0779a c0779a = this.f3875a.get(abstractC0675d0);
        return (c0779a == null || (c0779a.f3878b & 4) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void m23062j() {
        C0779a.m23054a();
    }

    /* renamed from: k */
    public void m23061k(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        m23056p(abstractC0675d0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public RecyclerView.AbstractC0685m.C0688c m23059m(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        return m23060l(abstractC0675d0, 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public RecyclerView.AbstractC0685m.C0688c m23058n(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        return m23060l(abstractC0675d0, 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public void m23057o(AbstractC0780b abstractC0780b) {
        RecyclerView.AbstractC0685m.C0688c c0688c;
        RecyclerView.AbstractC0685m.C0688c c0688c2;
        for (int size = this.f3875a.size() - 1; size >= 0; size--) {
            RecyclerView.AbstractC0675d0 m22528i = this.f3875a.m22528i(size);
            C0779a mo12988k = this.f3875a.mo12988k(size);
            int i = mo12988k.f3878b;
            if ((i & 3) != 3) {
                if ((i & 1) != 0) {
                    c0688c = mo12988k.f3879c;
                    if (c0688c != null) {
                        c0688c2 = mo12988k.f3880d;
                    }
                } else {
                    if ((i & 14) != 14) {
                        if ((i & 12) == 12) {
                            abstractC0780b.mo23048d(m22528i, mo12988k.f3879c, mo12988k.f3880d);
                        } else if ((i & 4) != 0) {
                            c0688c = mo12988k.f3879c;
                            c0688c2 = null;
                        } else if ((i & 8) == 0) {
                        }
                        C0779a.m23052c(mo12988k);
                    }
                    abstractC0780b.mo23050b(m22528i, mo12988k.f3879c, mo12988k.f3880d);
                    C0779a.m23052c(mo12988k);
                }
                abstractC0780b.mo23049c(m22528i, c0688c, c0688c2);
                C0779a.m23052c(mo12988k);
            }
            abstractC0780b.mo23051a(m22528i);
            C0779a.m23052c(mo12988k);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public void m23056p(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        C0779a c0779a = this.f3875a.get(abstractC0675d0);
        if (c0779a == null) {
            return;
        }
        c0779a.f3878b &= -2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public void m23055q(RecyclerView.AbstractC0675d0 abstractC0675d0) {
        int m22565m = this.f3876b.m22565m() - 1;
        while (true) {
            if (m22565m < 0) {
                break;
            } else if (abstractC0675d0 == this.f3876b.m22564n(m22565m)) {
                this.f3876b.m22566k(m22565m);
                break;
            } else {
                m22565m--;
            }
        }
        C0779a remove = this.f3875a.remove(abstractC0675d0);
        if (remove != null) {
            C0779a.m23052c(remove);
        }
    }
}
