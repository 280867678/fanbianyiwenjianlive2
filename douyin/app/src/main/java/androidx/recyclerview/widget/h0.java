package androidx.recyclerview.widget;

import androidx.recyclerview.widget.i0;

/* compiled from: ThreadUtil.java */
/* loaded from: classes.dex */
interface h0<T> {

    /* compiled from: ThreadUtil.java */
    /* loaded from: classes.dex */
    public interface a<T> {
        void a(int i);

        void a(int i, int i2);

        void a(int i, int i2, int i3, int i4, int i5);

        void a(i0.a<T> aVar);
    }

    /* compiled from: ThreadUtil.java */
    /* loaded from: classes.dex */
    public interface b<T> {
        void a(int i, int i2);

        void a(int i, i0.a<T> aVar);

        void b(int i, int i2);
    }

    a<T> a(a<T> aVar);

    b<T> a(b<T> bVar);
}
