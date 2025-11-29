package defpackage;

import java.util.Comparator;

/* compiled from: IDanmakus.java */
/* renamed from: ov  reason: default package */
/* loaded from: classes2.dex */
public interface ov {

    /* compiled from: IDanmakus.java */
    /* renamed from: ov$a */
    /* loaded from: classes2.dex */
    public static class a implements Comparator<gv> {
        protected boolean a;

        public a(boolean z) {
            a(z);
        }

        public void a(boolean z) {
            this.a = z;
        }

        public int a(gv gvVar, gv gvVar2) {
            if (!this.a || !fw.b(gvVar, gvVar2)) {
                return fw.a(gvVar, gvVar2);
            }
            return 0;
        }
    }

    /* compiled from: IDanmakus.java */
    /* renamed from: ov$b */
    /* loaded from: classes2.dex */
    public static abstract class b<Progress, Result> {
        public abstract int a(Progress progress);

        public void a() {
        }

        public void b() {
        }
    }

    /* compiled from: IDanmakus.java */
    /* renamed from: ov$c */
    /* loaded from: classes2.dex */
    public static abstract class c<Progress> extends b<Progress, Void> {
    }

    /* compiled from: IDanmakus.java */
    /* renamed from: ov$d */
    /* loaded from: classes2.dex */
    public static class d extends a {
        public d(boolean z) {
            super(z);
        }

        @Override // defpackage.ov.a
        /* renamed from: a */
        public int compare(gv gvVar, gv gvVar2) {
            return super.a(gvVar, gvVar2);
        }
    }

    /* compiled from: IDanmakus.java */
    /* renamed from: ov$e */
    /* loaded from: classes2.dex */
    public static class e extends a {
        public e(boolean z) {
            super(z);
        }

        @Override // defpackage.ov.a
        /* renamed from: a */
        public int compare(gv gvVar, gv gvVar2) {
            if (!this.a || !fw.b(gvVar, gvVar2)) {
                return Float.compare(gvVar.j(), gvVar2.j());
            }
            return 0;
        }
    }

    /* compiled from: IDanmakus.java */
    /* renamed from: ov$f */
    /* loaded from: classes2.dex */
    public static class f extends a {
        public f(boolean z) {
            super(z);
        }

        @Override // defpackage.ov.a
        /* renamed from: a */
        public int compare(gv gvVar, gv gvVar2) {
            if (!this.a || !fw.b(gvVar, gvVar2)) {
                return Float.compare(gvVar2.j(), gvVar.j());
            }
            return 0;
        }
    }

    gv a();

    ov a(long j, long j2);

    void a(b<? super gv, ?> bVar);

    boolean a(gv gvVar);

    Object b();

    ov b(long j, long j2);

    void b(b<? super gv, ?> bVar);

    boolean b(gv gvVar);

    gv c();

    boolean c(gv gvVar);

    void clear();

    boolean isEmpty();

    int size();
}
