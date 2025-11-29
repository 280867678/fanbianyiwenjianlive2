package androidx.recyclerview.widget;

import androidx.recyclerview.widget.TileList;

/* renamed from: androidx.recyclerview.widget.ae */
/* loaded from: classes.dex */
interface ThreadUtil<T> {

    /* compiled from: ThreadUtil.java */
    /* renamed from: androidx.recyclerview.widget.ae$a */
    /* loaded from: classes.dex */
    public interface AbstractC0846a<T> {
        /* renamed from: a */
        void mo32006a(int i);

        /* renamed from: a */
        void mo32005a(int i, int i2);

        /* renamed from: a */
        void mo32004a(int i, int i2, int i3, int i4, int i5);

        /* renamed from: a */
        void mo32003a(TileList.C0848a<T> aVar);
    }

    /* compiled from: ThreadUtil.java */
    /* renamed from: androidx.recyclerview.widget.ae$b */
    /* loaded from: classes.dex */
    public interface AbstractC0847b<T> {
        /* renamed from: a */
        void mo32011a(int i, int i2);

        /* renamed from: a */
        void mo32010a(int i, TileList.C0848a<T> aVar);

        /* renamed from: b */
        void mo32008b(int i, int i2);
    }

    /* renamed from: a */
    AbstractC0846a<T> mo32013a(AbstractC0846a<T> aVar);

    /* renamed from: a */
    AbstractC0847b<T> mo32012a(AbstractC0847b<T> bVar);
}
