package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import b.b.f;

/* compiled from: StableIdStorage.java */
/* loaded from: classes.dex */
interface g0 {

    /* compiled from: StableIdStorage.java */
    /* loaded from: classes.dex */
    public static class a implements g0 {

        /* renamed from: a  reason: collision with root package name */
        long f1662a = 0;

        /* compiled from: StableIdStorage.java */
        /* renamed from: androidx.recyclerview.widget.g0$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0050a implements d {

            /* renamed from: a  reason: collision with root package name */
            private final f<Long> f1663a = new f<>();

            C0050a() {
            }

            @Override // androidx.recyclerview.widget.g0.d
            public long a(long j) {
                Long c2 = this.f1663a.c(j);
                if (c2 == null) {
                    c2 = Long.valueOf(a.this.b());
                    this.f1663a.c(j, c2);
                }
                return c2.longValue();
            }
        }

        @Override // androidx.recyclerview.widget.g0
        @NonNull
        public d a() {
            return new C0050a();
        }

        long b() {
            long j = this.f1662a;
            this.f1662a = 1 + j;
            return j;
        }
    }

    /* compiled from: StableIdStorage.java */
    /* loaded from: classes.dex */
    public static class b implements g0 {

        /* renamed from: a  reason: collision with root package name */
        private final d f1665a = new a();

        /* compiled from: StableIdStorage.java */
        /* loaded from: classes.dex */
        class a implements d {
            a() {
            }

            @Override // androidx.recyclerview.widget.g0.d
            public long a(long j) {
                return -1L;
            }
        }

        @Override // androidx.recyclerview.widget.g0
        @NonNull
        public d a() {
            return this.f1665a;
        }
    }

    /* compiled from: StableIdStorage.java */
    /* loaded from: classes.dex */
    public static class c implements g0 {

        /* renamed from: a  reason: collision with root package name */
        private final d f1667a = new a();

        /* compiled from: StableIdStorage.java */
        /* loaded from: classes.dex */
        class a implements d {
            a() {
            }

            @Override // androidx.recyclerview.widget.g0.d
            public long a(long j) {
                return j;
            }
        }

        @Override // androidx.recyclerview.widget.g0
        @NonNull
        public d a() {
            return this.f1667a;
        }
    }

    /* compiled from: StableIdStorage.java */
    /* loaded from: classes.dex */
    public interface d {
        long a(long j);
    }

    @NonNull
    d a();
}
