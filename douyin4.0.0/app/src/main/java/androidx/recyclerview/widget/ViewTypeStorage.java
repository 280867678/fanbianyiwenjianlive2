package androidx.recyclerview.widget;

import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.ak */
/* loaded from: classes.dex */
interface ViewTypeStorage {

    /* compiled from: ViewTypeStorage.java */
    /* renamed from: androidx.recyclerview.widget.ak$c */
    /* loaded from: classes.dex */
    public interface AbstractC0990c {
        /* renamed from: a */
        int mo36340a(int i);

        /* renamed from: a */
        void mo36341a();

        /* renamed from: b */
        int mo36339b(int i);
    }

    @NonNull
    /* renamed from: a */
    AbstractC0990c mo36343a(@NonNull NestedAdapterWrapper wVar);

    @NonNull
    /* renamed from: a */
    NestedAdapterWrapper mo36344a(int i);

    /* compiled from: ViewTypeStorage.java */
    /* renamed from: androidx.recyclerview.widget.ak$b */
    /* loaded from: classes.dex */
    public static class C0988b implements ViewTypeStorage {

        /* renamed from: a */
        SparseArray<List<NestedAdapterWrapper>> f7698a = new SparseArray<>();

        @Override // androidx.recyclerview.widget.ViewTypeStorage
        @NonNull
        /* renamed from: a */
        public NestedAdapterWrapper mo36344a(int i) {
            List<NestedAdapterWrapper> list = this.f7698a.get(i);
            if (list != null && !list.isEmpty()) {
                return list.get(0);
            }
            throw new IllegalArgumentException("Cannot find the wrapper for global view type " + i);
        }

        @Override // androidx.recyclerview.widget.ViewTypeStorage
        @NonNull
        /* renamed from: a */
        public AbstractC0990c mo36343a(@NonNull NestedAdapterWrapper wVar) {
            return new C0989a(wVar);
        }

        /* renamed from: b */
        void m36342b(@NonNull NestedAdapterWrapper wVar) {
            for (int size = this.f7698a.size() - 1; size >= 0; size--) {
                List<NestedAdapterWrapper> valueAt = this.f7698a.valueAt(size);
                if (valueAt.remove(wVar) && valueAt.isEmpty()) {
                    this.f7698a.removeAt(size);
                }
            }
        }

        /* compiled from: ViewTypeStorage.java */
        /* renamed from: androidx.recyclerview.widget.ak$b$a */
        /* loaded from: classes.dex */
        class C0989a implements AbstractC0990c {

            /* renamed from: a */
            final NestedAdapterWrapper f7699a;

            @Override // androidx.recyclerview.widget.ViewTypeStorage.AbstractC0990c
            /* renamed from: b */
            public int mo36339b(int i) {
                return i;
            }

            C0989a(NestedAdapterWrapper wVar) {
                this.f7699a = wVar;
            }

            @Override // androidx.recyclerview.widget.ViewTypeStorage.AbstractC0990c
            /* renamed from: a */
            public int mo36340a(int i) {
                List<NestedAdapterWrapper> list = C0988b.this.f7698a.get(i);
                if (list == null) {
                    list = new ArrayList<>();
                    C0988b.this.f7698a.put(i, list);
                }
                if (!list.contains(this.f7699a)) {
                    list.add(this.f7699a);
                }
                return i;
            }

            @Override // androidx.recyclerview.widget.ViewTypeStorage.AbstractC0990c
            /* renamed from: a */
            public void mo36341a() {
                C0988b.this.m36342b(this.f7699a);
            }
        }
    }

    /* compiled from: ViewTypeStorage.java */
    /* renamed from: androidx.recyclerview.widget.ak$a */
    /* loaded from: classes.dex */
    public static class C0986a implements ViewTypeStorage {

        /* renamed from: a */
        SparseArray<NestedAdapterWrapper> f7692a = new SparseArray<>();

        /* renamed from: b */
        int f7693b = 0;

        /* renamed from: b */
        int m36346b(NestedAdapterWrapper wVar) {
            int i = this.f7693b;
            this.f7693b = i + 1;
            this.f7692a.put(i, wVar);
            return i;
        }

        @Override // androidx.recyclerview.widget.ViewTypeStorage
        @NonNull
        /* renamed from: a */
        public NestedAdapterWrapper mo36344a(int i) {
            NestedAdapterWrapper wVar = this.f7692a.get(i);
            if (wVar != null) {
                return wVar;
            }
            throw new IllegalArgumentException("Cannot find the wrapper for global view type " + i);
        }

        @Override // androidx.recyclerview.widget.ViewTypeStorage
        @NonNull
        /* renamed from: a */
        public AbstractC0990c mo36343a(@NonNull NestedAdapterWrapper wVar) {
            return new C0987a(wVar);
        }

        /* renamed from: c */
        void m36345c(@NonNull NestedAdapterWrapper wVar) {
            for (int size = this.f7692a.size() - 1; size >= 0; size--) {
                if (this.f7692a.valueAt(size) == wVar) {
                    this.f7692a.removeAt(size);
                }
            }
        }

        /* compiled from: ViewTypeStorage.java */
        /* renamed from: androidx.recyclerview.widget.ak$a$a */
        /* loaded from: classes.dex */
        class C0987a implements AbstractC0990c {

            /* renamed from: a */
            final NestedAdapterWrapper f7694a;

            /* renamed from: c */
            private SparseIntArray f7696c = new SparseIntArray(1);

            /* renamed from: d */
            private SparseIntArray f7697d = new SparseIntArray(1);

            C0987a(NestedAdapterWrapper wVar) {
                this.f7694a = wVar;
            }

            @Override // androidx.recyclerview.widget.ViewTypeStorage.AbstractC0990c
            /* renamed from: a */
            public int mo36340a(int i) {
                int indexOfKey = this.f7696c.indexOfKey(i);
                if (indexOfKey > -1) {
                    return this.f7696c.valueAt(indexOfKey);
                }
                int b = C0986a.this.m36346b(this.f7694a);
                this.f7696c.put(i, b);
                this.f7697d.put(b, i);
                return b;
            }

            @Override // androidx.recyclerview.widget.ViewTypeStorage.AbstractC0990c
            /* renamed from: b */
            public int mo36339b(int i) {
                int indexOfKey = this.f7697d.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return this.f7697d.valueAt(indexOfKey);
                }
                throw new IllegalStateException("requested global type " + i + " does not belong to the adapter:" + this.f7694a.f8083a);
            }

            @Override // androidx.recyclerview.widget.ViewTypeStorage.AbstractC0990c
            /* renamed from: a */
            public void mo36341a() {
                C0986a.this.m36345c(this.f7694a);
            }
        }
    }
}
