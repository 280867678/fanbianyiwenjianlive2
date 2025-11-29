package androidx.lifecycle;

import androidx.annotation.Nullable;
import androidx.arch.core.util.Function;

/* loaded from: classes.dex */
public class Transformations {

    /* renamed from: androidx.lifecycle.Transformations$1 */
    /* loaded from: classes.dex */
    public final class C04591 implements Observer<X> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f4673a;

        /* renamed from: b */
        public final /* synthetic */ Function f4674b;

        @Override // androidx.lifecycle.Observer
        /* renamed from: a */
        public void mo38158a(@Nullable X x) {
            this.f4673a.mo38162b((MediatorLiveData) this.f4674b.apply(x));
        }
    }

    /* renamed from: androidx.lifecycle.Transformations$2 */
    /* loaded from: classes.dex */
    public final class C04602 implements Observer<X> {

        /* renamed from: a */
        public LiveData<Y> f4675a;

        /* renamed from: b */
        public final /* synthetic */ Function f4676b;

        /* renamed from: c */
        public final /* synthetic */ MediatorLiveData f4677c;

        @Override // androidx.lifecycle.Observer
        /* renamed from: a */
        public void mo38158a(@Nullable X x) {
            LiveData<Y> liveData = (LiveData) this.f4676b.apply(x);
            Object obj = this.f4675a;
            if (obj != liveData) {
                if (obj != null) {
                    this.f4677c.m38209a((LiveData) obj);
                }
                this.f4675a = liveData;
                Object obj2 = this.f4675a;
                if (obj2 != null) {
                    this.f4677c.m38208a((LiveData) obj2, (Observer) new Observer<Y>() { // from class: androidx.lifecycle.Transformations.2.1
                        @Override // androidx.lifecycle.Observer
                        /* renamed from: a */
                        public void mo38158a(@Nullable Y y) {
                            C04602.this.f4677c.mo38162b((MediatorLiveData) y);
                        }
                    });
                }
            }
        }
    }
}
