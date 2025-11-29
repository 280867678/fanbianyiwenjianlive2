package e.t.a.h.f.k.n.a.a.a.b.a;

import java.util.Comparator;

/* compiled from: IDanmakus.java */
/* loaded from: classes2.dex */
public interface l {

    /* compiled from: IDanmakus.java */
    /* loaded from: classes2.dex */
    public static class a implements Comparator<e.t.a.h.f.k.n.a.a.a.b.a.d> {

        /* renamed from: b  reason: collision with root package name */
        public boolean f13371b;

        public a(boolean z) {
            a(z);
        }

        public void a(boolean z) {
            this.f13371b = z;
        }

        public int a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, e.t.a.h.f.k.n.a.a.a.b.a.d dVar2) {
            if (!this.f13371b || !e.t.a.h.f.k.n.a.a.a.b.d.a.b(dVar, dVar2)) {
                return e.t.a.h.f.k.n.a.a.a.b.d.a.a(dVar, dVar2);
            }
            return 0;
        }
    }

    /* compiled from: IDanmakus.java */
    /* loaded from: classes2.dex */
    public static abstract class b<Progress, Result> {
        public abstract int a(Progress progress);

        public void a() {
        }

        public void b() {
        }
    }

    /* compiled from: IDanmakus.java */
    /* loaded from: classes2.dex */
    public static abstract class c<Progress> extends b<Progress, Void> {
    }

    /* compiled from: IDanmakus.java */
    /* loaded from: classes2.dex */
    public static class d extends a {
        public d(boolean z) {
            super(z);
        }

        @Override // e.t.a.h.f.k.n.a.a.a.b.a.l.a
        /* renamed from: a */
        public int compare(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, e.t.a.h.f.k.n.a.a.a.b.a.d dVar2) {
            return super.a(dVar, dVar2);
        }
    }

    /* compiled from: IDanmakus.java */
    /* loaded from: classes2.dex */
    public static class e extends a {
        public e(boolean z) {
            super(z);
        }

        @Override // e.t.a.h.f.k.n.a.a.a.b.a.l.a
        /* renamed from: a */
        public int compare(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, e.t.a.h.f.k.n.a.a.a.b.a.d dVar2) {
            if (!this.f13371b || !e.t.a.h.f.k.n.a.a.a.b.d.a.b(dVar, dVar2)) {
                return Float.compare(dVar.j(), dVar2.j());
            }
            return 0;
        }
    }

    /* compiled from: IDanmakus.java */
    /* loaded from: classes2.dex */
    public static class f extends a {
        public f(boolean z) {
            super(z);
        }

        @Override // e.t.a.h.f.k.n.a.a.a.b.a.l.a
        /* renamed from: a */
        public int compare(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, e.t.a.h.f.k.n.a.a.a.b.a.d dVar2) {
            if (!this.f13371b || !e.t.a.h.f.k.n.a.a.a.b.d.a.b(dVar, dVar2)) {
                return Float.compare(dVar2.j(), dVar.j());
            }
            return 0;
        }
    }

    e.t.a.h.f.k.n.a.a.a.b.a.d a();

    l a(long j, long j2);

    void a(b<? super e.t.a.h.f.k.n.a.a.a.b.a.d, ?> bVar);

    boolean a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar);

    l b(long j, long j2);

    Object b();

    void b(b<? super e.t.a.h.f.k.n.a.a.a.b.a.d, ?> bVar);

    boolean b(e.t.a.h.f.k.n.a.a.a.b.a.d dVar);

    e.t.a.h.f.k.n.a.a.a.b.a.d c();

    boolean c(e.t.a.h.f.k.n.a.a.a.b.a.d dVar);

    void clear();

    boolean isEmpty();

    int size();
}
