package master.flame.danmaku.danmaku.model;

import java.util.Collection;
import java.util.Comparator;
import master.flame.danmaku.danmaku.p519c.C19863a;

/* renamed from: master.flame.danmaku.danmaku.model.m */
/* loaded from: classes.dex */
public interface AbstractC19903m {

    /* renamed from: a */
    public static final int f60917a = 0;

    /* renamed from: b */
    public static final int f60918b = 1;

    /* renamed from: c */
    public static final int f60919c = 2;

    /* renamed from: d */
    public static final int f60920d = 4;

    /* renamed from: master.flame.danmaku.danmaku.model.m$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC19905b<Progress, Result> {

        /* renamed from: j */
        public static final int f60922j = 0;

        /* renamed from: k */
        public static final int f60923k = 1;

        /* renamed from: l */
        public static final int f60924l = 2;

        /* renamed from: m */
        public static final int f60925m = 3;

        /* renamed from: a */
        public abstract int mo8721a(Progress progress);

        /* renamed from: b */
        public Result mo8862b() {
            return null;
        }

        /* renamed from: c */
        public void mo8861c() {
        }

        /* renamed from: d */
        public void mo8860d() {
        }
    }

    /* renamed from: master.flame.danmaku.danmaku.model.m$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC19906c<Progress> extends AbstractC19905b<Progress, Void> {
    }

    /* renamed from: a */
    int mo8878a();

    /* renamed from: a */
    AbstractC19903m mo8877a(long j, long j2);

    /* renamed from: a */
    void mo8875a(AbstractC19905b<? super AbstractC19894d, ?> bVar);

    /* renamed from: a */
    void mo8874a(boolean z);

    /* renamed from: a */
    boolean mo8876a(AbstractC19894d dVar);

    /* renamed from: b */
    AbstractC19903m mo8872b(long j, long j2);

    /* renamed from: b */
    void mo8873b();

    /* renamed from: b */
    void mo8870b(AbstractC19905b<? super AbstractC19894d, ?> bVar);

    /* renamed from: b */
    boolean mo8871b(AbstractC19894d dVar);

    /* renamed from: c */
    AbstractC19894d mo8869c();

    /* renamed from: c */
    boolean mo8868c(AbstractC19894d dVar);

    /* renamed from: d */
    AbstractC19894d mo8867d();

    /* renamed from: e */
    boolean mo8866e();

    /* renamed from: f */
    Collection<AbstractC19894d> mo8865f();

    /* renamed from: g */
    Object mo8864g();

    /* renamed from: master.flame.danmaku.danmaku.model.m$a */
    /* loaded from: classes.dex */
    public static class C19904a implements Comparator<AbstractC19894d> {

        /* renamed from: a */
        protected boolean f60921a;

        public C19904a(boolean z) {
            m8863a(z);
        }

        /* renamed from: a */
        public void m8863a(boolean z) {
            this.f60921a = z;
        }

        /* renamed from: a */
        public int compare(AbstractC19894d dVar, AbstractC19894d dVar2) {
            if (!this.f60921a || !C19863a.m9108a(dVar, dVar2)) {
                return C19863a.m9103b(dVar, dVar2);
            }
            return 0;
        }
    }

    /* renamed from: master.flame.danmaku.danmaku.model.m$d */
    /* loaded from: classes.dex */
    public static class C19907d extends C19904a {
        public C19907d(boolean z) {
            super(z);
        }

        @Override // master.flame.danmaku.danmaku.model.AbstractC19903m.C19904a
        /* renamed from: a */
        public int compare(AbstractC19894d dVar, AbstractC19894d dVar2) {
            return super.compare(dVar, dVar2);
        }
    }

    /* renamed from: master.flame.danmaku.danmaku.model.m$e */
    /* loaded from: classes.dex */
    public static class C19908e extends C19904a {
        public C19908e(boolean z) {
            super(z);
        }

        @Override // master.flame.danmaku.danmaku.model.AbstractC19903m.C19904a
        /* renamed from: a */
        public int compare(AbstractC19894d dVar, AbstractC19894d dVar2) {
            if (!this.f60921a || !C19863a.m9108a(dVar, dVar2)) {
                return Float.compare(dVar.mo8815l(), dVar2.mo8815l());
            }
            return 0;
        }
    }

    /* renamed from: master.flame.danmaku.danmaku.model.m$f */
    /* loaded from: classes.dex */
    public static class C19909f extends C19904a {
        public C19909f(boolean z) {
            super(z);
        }

        @Override // master.flame.danmaku.danmaku.model.AbstractC19903m.C19904a
        /* renamed from: a */
        public int compare(AbstractC19894d dVar, AbstractC19894d dVar2) {
            if (!this.f60921a || !C19863a.m9108a(dVar, dVar2)) {
                return Float.compare(dVar2.mo8815l(), dVar.mo8815l());
            }
            return 0;
        }
    }
}
