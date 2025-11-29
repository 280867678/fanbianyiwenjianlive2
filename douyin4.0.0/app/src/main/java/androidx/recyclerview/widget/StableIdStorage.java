package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.p013b.LongSparseArray;

/* renamed from: androidx.recyclerview.widget.ag */
/* loaded from: classes.dex */
interface StableIdStorage {

    /* compiled from: StableIdStorage.java */
    /* renamed from: androidx.recyclerview.widget.ag$d */
    /* loaded from: classes.dex */
    public interface AbstractC0980d {
        /* renamed from: a */
        long mo36379a(long j);
    }

    @NonNull
    /* renamed from: a */
    AbstractC0980d mo36380a();

    /* compiled from: StableIdStorage.java */
    /* renamed from: androidx.recyclerview.widget.ag$b */
    /* loaded from: classes.dex */
    public static class C0976b implements StableIdStorage {

        /* renamed from: a */
        private final AbstractC0980d f7667a = new AbstractC0980d() { // from class: androidx.recyclerview.widget.ag.b.1
            @Override // androidx.recyclerview.widget.StableIdStorage.AbstractC0980d
            /* renamed from: a */
            public long mo36379a(long j) {
                return -1L;
            }
        };

        @Override // androidx.recyclerview.widget.StableIdStorage
        @NonNull
        /* renamed from: a */
        public AbstractC0980d mo36380a() {
            return this.f7667a;
        }
    }

    /* compiled from: StableIdStorage.java */
    /* renamed from: androidx.recyclerview.widget.ag$c */
    /* loaded from: classes.dex */
    public static class C0978c implements StableIdStorage {

        /* renamed from: a */
        private final AbstractC0980d f7669a = new AbstractC0980d() { // from class: androidx.recyclerview.widget.ag.c.1
            @Override // androidx.recyclerview.widget.StableIdStorage.AbstractC0980d
            /* renamed from: a */
            public long mo36379a(long j) {
                return j;
            }
        };

        @Override // androidx.recyclerview.widget.StableIdStorage
        @NonNull
        /* renamed from: a */
        public AbstractC0980d mo36380a() {
            return this.f7669a;
        }
    }

    /* compiled from: StableIdStorage.java */
    /* renamed from: androidx.recyclerview.widget.ag$a */
    /* loaded from: classes.dex */
    public static class C0974a implements StableIdStorage {

        /* renamed from: a */
        long f7664a = 0;

        /* renamed from: b */
        long m36381b() {
            long j = this.f7664a;
            this.f7664a = 1 + j;
            return j;
        }

        @Override // androidx.recyclerview.widget.StableIdStorage
        @NonNull
        /* renamed from: a */
        public AbstractC0980d mo36380a() {
            return new C0975a();
        }

        /* compiled from: StableIdStorage.java */
        /* renamed from: androidx.recyclerview.widget.ag$a$a */
        /* loaded from: classes.dex */
        class C0975a implements AbstractC0980d {

            /* renamed from: b */
            private final LongSparseArray<Long> f7666b = new LongSparseArray<>();

            C0975a() {
            }

            @Override // androidx.recyclerview.widget.StableIdStorage.AbstractC0980d
            /* renamed from: a */
            public long mo36379a(long j) {
                Long a = this.f7666b.m42264a(j);
                if (a == null) {
                    a = Long.valueOf(C0974a.this.m36381b());
                    this.f7666b.m42248d(j, a);
                }
                return a.longValue();
            }
        }
    }
}
