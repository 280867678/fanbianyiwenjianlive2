package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p004a.p005a.p008c.Function;

/* renamed from: androidx.lifecycle.v */
/* loaded from: classes.dex */
public class Transformations {
    private Transformations() {
    }

    @MainThread
    /* renamed from: a */
    public static <X, Y> LiveData<Y> m33425a(@NonNull LiveData<X> liveData, @NonNull final Function<X, Y> aVar) {
        final MediatorLiveData oVar = new MediatorLiveData();
        oVar.m33448a(liveData, new Observer<X>() { // from class: androidx.lifecycle.v.1
            @Override // androidx.lifecycle.Observer
            /* renamed from: a */
            public void mo30559a(@Nullable X x) {
                MediatorLiveData.this.mo33388b((MediatorLiveData) aVar.mo30645a(x));
            }
        });
        return oVar;
    }

    @MainThread
    /* renamed from: b */
    public static <X, Y> LiveData<Y> m33424b(@NonNull LiveData<X> liveData, @NonNull final Function<X, LiveData<Y>> aVar) {
        final MediatorLiveData oVar = new MediatorLiveData();
        oVar.m33448a(liveData, new Observer<X>() { // from class: androidx.lifecycle.v.2

            /* renamed from: a */
            LiveData<Y> f5573a;

            @Override // androidx.lifecycle.Observer
            /* renamed from: a */
            public void mo30559a(@Nullable X x) {
                LiveData<Y> liveData2 = (LiveData) Function.this.mo30645a(x);
                Object obj = this.f5573a;
                if (obj != liveData2) {
                    if (obj != null) {
                        oVar.m33449a((LiveData) obj);
                    }
                    this.f5573a = liveData2;
                    Object obj2 = this.f5573a;
                    if (obj2 != null) {
                        oVar.m33448a((LiveData) obj2, (Observer) new Observer<Y>() { // from class: androidx.lifecycle.v.2.1
                            @Override // androidx.lifecycle.Observer
                            /* renamed from: a */
                            public void mo30559a(@Nullable Y y) {
                                oVar.mo33388b((MediatorLiveData) y);
                            }
                        });
                    }
                }
            }
        });
        return oVar;
    }
}
