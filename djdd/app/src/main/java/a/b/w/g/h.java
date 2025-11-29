package a.b.w.g;

import a.b.w.g.i;

/* compiled from: ThreadUtil.java */
/* loaded from: classes.dex */
interface h<T> {

    /* compiled from: ThreadUtil.java */
    /* loaded from: classes.dex */
    public interface a<T> {
        void a(int i2);

        void a(int i2, int i3);

        void a(int i2, int i3, int i4, int i5, int i6);

        void a(i.a<T> aVar);
    }

    /* compiled from: ThreadUtil.java */
    /* loaded from: classes.dex */
    public interface b<T> {
        void a(int i2, int i3);

        void a(int i2, i.a<T> aVar);

        void b(int i2, int i3);
    }

    a<T> a(a<T> aVar);

    b<T> a(b<T> bVar);
}
