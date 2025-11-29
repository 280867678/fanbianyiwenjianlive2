package e.a.a.d.b;

import java.util.Collection;
import java.util.Comparator;

/* compiled from: IDanmakus.java */
/* loaded from: classes.dex */
public interface m {
    public static final int ST_BY_LIST = 4;
    public static final int ST_BY_TIME = 0;
    public static final int ST_BY_YPOS = 1;
    public static final int ST_BY_YPOS_DESC = 2;

    /* compiled from: IDanmakus.java */
    /* loaded from: classes.dex */
    public static class a implements Comparator<e.a.a.d.b.d> {

        /* renamed from: a  reason: collision with root package name */
        protected boolean f11231a;

        public a(boolean z) {
            a(z);
        }

        public void a(boolean z) {
            this.f11231a = z;
        }

        /* renamed from: a */
        public int compare(e.a.a.d.b.d dVar, e.a.a.d.b.d dVar2) {
            if (!this.f11231a || !e.a.a.d.e.a.b(dVar, dVar2)) {
                return e.a.a.d.e.a.a(dVar, dVar2);
            }
            return 0;
        }
    }

    /* compiled from: IDanmakus.java */
    /* loaded from: classes.dex */
    public static abstract class b<Progress, Result> {
        public static final int ACTION_BREAK = 1;
        public static final int ACTION_CONTINUE = 0;
        public static final int ACTION_REMOVE = 2;
        public static final int ACTION_REMOVE_AND_BREAK = 3;

        public abstract int a(Progress progress);

        public void a() {
        }

        public void b() {
        }

        public Result c() {
            return null;
        }
    }

    /* compiled from: IDanmakus.java */
    /* loaded from: classes.dex */
    public static abstract class c<Progress> extends b<Progress, Void> {
    }

    /* compiled from: IDanmakus.java */
    /* loaded from: classes.dex */
    public static class d extends a {
        public d(boolean z) {
            super(z);
        }

        @Override // e.a.a.d.b.m.a
        /* renamed from: a */
        public int compare(e.a.a.d.b.d dVar, e.a.a.d.b.d dVar2) {
            return super.compare(dVar, dVar2);
        }
    }

    /* compiled from: IDanmakus.java */
    /* loaded from: classes.dex */
    public static class e extends a {
        public e(boolean z) {
            super(z);
        }

        @Override // e.a.a.d.b.m.a
        /* renamed from: a */
        public int compare(e.a.a.d.b.d dVar, e.a.a.d.b.d dVar2) {
            if (!this.f11231a || !e.a.a.d.e.a.b(dVar, dVar2)) {
                return Float.compare(dVar.j(), dVar2.j());
            }
            return 0;
        }
    }

    /* compiled from: IDanmakus.java */
    /* loaded from: classes.dex */
    public static class f extends a {
        public f(boolean z) {
            super(z);
        }

        @Override // e.a.a.d.b.m.a
        /* renamed from: a */
        public int compare(e.a.a.d.b.d dVar, e.a.a.d.b.d dVar2) {
            if (!this.f11231a || !e.a.a.d.e.a.b(dVar, dVar2)) {
                return Float.compare(dVar2.j(), dVar.j());
            }
            return 0;
        }
    }

    e.a.a.d.b.d a();

    m a(long j2, long j3);

    void a(b<? super e.a.a.d.b.d, ?> bVar);

    void a(boolean z);

    boolean a(e.a.a.d.b.d dVar);

    m b(long j2, long j3);

    Object b();

    void b(b<? super e.a.a.d.b.d, ?> bVar);

    boolean b(e.a.a.d.b.d dVar);

    e.a.a.d.b.d c();

    boolean c(e.a.a.d.b.d dVar);

    void clear();

    Collection<e.a.a.d.b.d> d();

    boolean isEmpty();

    int size();
}
