package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: Transformations.java */
/* loaded from: classes.dex */
public class r {

    /* compiled from: Transformations.java */
    /* loaded from: classes.dex */
    static class a implements o<X> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f1402a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b.a.a.d.a f1403b;

        a(l lVar, b.a.a.d.a aVar) {
            this.f1402a = lVar;
            this.f1403b = aVar;
        }

        @Override // androidx.lifecycle.o
        public void a(@Nullable X x) {
            this.f1402a.b((l) this.f1403b.a(x));
        }
    }

    /* compiled from: Transformations.java */
    /* loaded from: classes.dex */
    static class b implements o<X> {

        /* renamed from: a  reason: collision with root package name */
        LiveData<Y> f1404a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b.a.a.d.a f1405b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ l f1406c;

        /* compiled from: Transformations.java */
        /* loaded from: classes.dex */
        class a implements o<Y> {
            a() {
            }

            @Override // androidx.lifecycle.o
            public void a(@Nullable Y y) {
                b.this.f1406c.b((l) y);
            }
        }

        b(b.a.a.d.a aVar, l lVar) {
            this.f1405b = aVar;
            this.f1406c = lVar;
        }

        @Override // androidx.lifecycle.o
        public void a(@Nullable X x) {
            LiveData<Y> liveData = (LiveData) this.f1405b.a(x);
            Object obj = this.f1404a;
            if (obj != liveData) {
                if (obj != null) {
                    this.f1406c.a((LiveData) obj);
                }
                this.f1404a = liveData;
                Object obj2 = this.f1404a;
                if (obj2 != null) {
                    this.f1406c.a((LiveData) obj2, (o) new a());
                }
            }
        }
    }

    /* compiled from: Transformations.java */
    /* loaded from: classes.dex */
    static class c implements o<X> {

        /* renamed from: a  reason: collision with root package name */
        boolean f1408a = true;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ l f1409b;

        c(l lVar) {
            this.f1409b = lVar;
        }

        @Override // androidx.lifecycle.o
        public void a(X x) {
            T a2 = this.f1409b.a();
            if (this.f1408a || ((a2 == 0 && x != 0) || (a2 != 0 && !a2.equals(x)))) {
                this.f1408a = false;
                this.f1409b.b((l) x);
            }
        }
    }

    private r() {
    }

    @NonNull
    @MainThread
    public static <X, Y> LiveData<Y> a(@NonNull LiveData<X> liveData, @NonNull b.a.a.d.a<X, Y> aVar) {
        l lVar = new l();
        lVar.a(liveData, new a(lVar, aVar));
        return lVar;
    }

    @NonNull
    @MainThread
    public static <X, Y> LiveData<Y> b(@NonNull LiveData<X> liveData, @NonNull b.a.a.d.a<X, LiveData<Y>> aVar) {
        l lVar = new l();
        lVar.a(liveData, new b(aVar, lVar));
        return lVar;
    }

    @NonNull
    @MainThread
    public static <X> LiveData<X> a(@NonNull LiveData<X> liveData) {
        l lVar = new l();
        lVar.a(liveData, new c(lVar));
        return lVar;
    }
}
