package androidx.recyclerview.widget;

import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ViewTypeStorage.java */
/* loaded from: classes.dex */
interface k0 {

    /* compiled from: ViewTypeStorage.java */
    /* loaded from: classes.dex */
    public interface c {
        int a(int i);

        int b(int i);

        void b();
    }

    @NonNull
    c a(@NonNull w wVar);

    @NonNull
    w a(int i);

    /* compiled from: ViewTypeStorage.java */
    /* loaded from: classes.dex */
    public static class a implements k0 {

        /* renamed from: a  reason: collision with root package name */
        SparseArray<w> f1721a = new SparseArray<>();

        /* renamed from: b  reason: collision with root package name */
        int f1722b = 0;

        @Override // androidx.recyclerview.widget.k0
        @NonNull
        public w a(int i) {
            w wVar = this.f1721a.get(i);
            if (wVar != null) {
                return wVar;
            }
            throw new IllegalArgumentException("Cannot find the wrapper for global view type " + i);
        }

        int b(w wVar) {
            int i = this.f1722b;
            this.f1722b = i + 1;
            this.f1721a.put(i, wVar);
            return i;
        }

        void c(@NonNull w wVar) {
            for (int size = this.f1721a.size() - 1; size >= 0; size--) {
                if (this.f1721a.valueAt(size) == wVar) {
                    this.f1721a.removeAt(size);
                }
            }
        }

        @Override // androidx.recyclerview.widget.k0
        @NonNull
        public c a(@NonNull w wVar) {
            return new C0053a(wVar);
        }

        /* compiled from: ViewTypeStorage.java */
        /* renamed from: androidx.recyclerview.widget.k0$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0053a implements c {

            /* renamed from: a  reason: collision with root package name */
            private SparseIntArray f1723a = new SparseIntArray(1);

            /* renamed from: b  reason: collision with root package name */
            private SparseIntArray f1724b = new SparseIntArray(1);

            /* renamed from: c  reason: collision with root package name */
            final w f1725c;

            C0053a(w wVar) {
                this.f1725c = wVar;
            }

            @Override // androidx.recyclerview.widget.k0.c
            public int a(int i) {
                int indexOfKey = this.f1724b.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return this.f1724b.valueAt(indexOfKey);
                }
                throw new IllegalStateException("requested global type " + i + " does not belong to the adapter:" + this.f1725c.f1781c);
            }

            @Override // androidx.recyclerview.widget.k0.c
            public int b(int i) {
                int indexOfKey = this.f1723a.indexOfKey(i);
                if (indexOfKey > -1) {
                    return this.f1723a.valueAt(indexOfKey);
                }
                int b2 = a.this.b(this.f1725c);
                this.f1723a.put(i, b2);
                this.f1724b.put(b2, i);
                return b2;
            }

            @Override // androidx.recyclerview.widget.k0.c
            public void b() {
                a.this.c(this.f1725c);
            }
        }
    }

    /* compiled from: ViewTypeStorage.java */
    /* loaded from: classes.dex */
    public static class b implements k0 {

        /* renamed from: a  reason: collision with root package name */
        SparseArray<List<w>> f1727a = new SparseArray<>();

        @Override // androidx.recyclerview.widget.k0
        @NonNull
        public w a(int i) {
            List<w> list = this.f1727a.get(i);
            if (list != null && !list.isEmpty()) {
                return list.get(0);
            }
            throw new IllegalArgumentException("Cannot find the wrapper for global view type " + i);
        }

        void b(@NonNull w wVar) {
            for (int size = this.f1727a.size() - 1; size >= 0; size--) {
                List<w> valueAt = this.f1727a.valueAt(size);
                if (valueAt.remove(wVar) && valueAt.isEmpty()) {
                    this.f1727a.removeAt(size);
                }
            }
        }

        /* compiled from: ViewTypeStorage.java */
        /* loaded from: classes.dex */
        class a implements c {

            /* renamed from: a  reason: collision with root package name */
            final w f1728a;

            a(w wVar) {
                this.f1728a = wVar;
            }

            @Override // androidx.recyclerview.widget.k0.c
            public int a(int i) {
                return i;
            }

            @Override // androidx.recyclerview.widget.k0.c
            public int b(int i) {
                List<w> list = b.this.f1727a.get(i);
                if (list == null) {
                    list = new ArrayList<>();
                    b.this.f1727a.put(i, list);
                }
                if (!list.contains(this.f1728a)) {
                    list.add(this.f1728a);
                }
                return i;
            }

            @Override // androidx.recyclerview.widget.k0.c
            public void b() {
                b.this.b(this.f1728a);
            }
        }

        @Override // androidx.recyclerview.widget.k0
        @NonNull
        public c a(@NonNull w wVar) {
            return new a(wVar);
        }
    }
}
