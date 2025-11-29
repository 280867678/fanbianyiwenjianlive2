package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p004a.p005a.p008c.Function;

/* renamed from: androidx.lifecycle.s */
/* loaded from: classes.dex */
public class Transformations {
    private Transformations() {
    }

    @NonNull
    @MainThread
    /* renamed from: a */
    public static <X, Y> LiveData<Y> m37117a(@NonNull LiveData<X> liveData, @NonNull final Function<X, Y> aVar) {
        final MediatorLiveData mVar = new MediatorLiveData();
        mVar.m37129a(liveData, new Observer<X>() { // from class: androidx.lifecycle.s.1
            @Override // androidx.lifecycle.Observer
            /* renamed from: a */
            public void mo8377a(@Nullable X x) {
                MediatorLiveData.this.mo37086b((MediatorLiveData) aVar.mo34461a(x));
            }
        });
        return mVar;
    }

    @NonNull
    @MainThread
    /* renamed from: b */
    public static <X, Y> LiveData<Y> m37116b(@NonNull LiveData<X> liveData, @NonNull final Function<X, LiveData<Y>> aVar) {
        final MediatorLiveData mVar = new MediatorLiveData();
        mVar.m37129a(liveData, new Observer<X>() { // from class: androidx.lifecycle.s.2

            /* renamed from: a */
            LiveData<Y> f7014a;

            @Override // androidx.lifecycle.Observer
            /* renamed from: a */
            public void mo8377a(@Nullable X x) {
                LiveData<Y> liveData2 = (LiveData) Function.this.mo34461a(x);
                Object obj = this.f7014a;
                if (obj != liveData2) {
                    if (obj != null) {
                        mVar.m37130a((LiveData) obj);
                    }
                    this.f7014a = liveData2;
                    Object obj2 = this.f7014a;
                    if (obj2 != null) {
                        mVar.m37129a((LiveData) obj2, (Observer) new Observer<Y>() { // from class: androidx.lifecycle.s.2.1
                            @Override // androidx.lifecycle.Observer
                            /* renamed from: a */
                            public void mo8377a(@Nullable Y y) {
                                mVar.mo37086b((MediatorLiveData) y);
                            }
                        });
                    }
                }
            }
        });
        return mVar;
    }

    @NonNull
    @MainThread
    /* renamed from: a */
    public static <X> LiveData<X> m37118a(@NonNull LiveData<X> liveData) {
        final MediatorLiveData mVar = new MediatorLiveData();
        mVar.m37129a(liveData, new Observer<X>() { // from class: androidx.lifecycle.s.3

            /* renamed from: a */
            boolean f7018a = true;

            @Override // androidx.lifecycle.Observer
            /* renamed from: a */
            public void mo8377a(X x) {
                T b = MediatorLiveData.this.m37194b();
                if (this.f7018a || ((b == 0 && x != 0) || (b != 0 && !b.equals(x)))) {
                    this.f7018a = false;
                    MediatorLiveData.this.mo37086b((MediatorLiveData) x);
                }
            }
        });
        return mVar;
    }
}
