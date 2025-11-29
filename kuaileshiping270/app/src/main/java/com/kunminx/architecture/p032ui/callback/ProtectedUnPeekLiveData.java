package com.kunminx.architecture.p032ui.callback;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.kunminx.architecture.ui.callback.ProtectedUnPeekLiveData */
/* loaded from: classes6.dex */
public class ProtectedUnPeekLiveData<T> extends LiveData<T> {
    public final AtomicInteger OooO00o = new AtomicInteger(-1);
    public boolean OooO0O0;

    /* renamed from: com.kunminx.architecture.ui.callback.ProtectedUnPeekLiveData$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o implements Observer<T> {
        public final Observer<? super T> OooO00o;
        public int OooO0O0;

        public OooO00o(@NonNull Observer<? super T> observer, int i) {
            this.OooO0O0 = -1;
            this.OooO00o = observer;
            this.OooO0O0 = i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || OooO00o.class != obj.getClass()) {
                return false;
            }
            return Objects.equals(this.OooO00o, ((OooO00o) obj).OooO00o);
        }

        public int hashCode() {
            return Objects.hash(this.OooO00o);
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(T t) {
            if (ProtectedUnPeekLiveData.this.OooO00o.get() <= this.OooO0O0) {
                return;
            }
            if (t != null || ProtectedUnPeekLiveData.this.OooO0O0) {
                this.OooO00o.onChanged(t);
            }
        }
    }

    public final ProtectedUnPeekLiveData<T>.OooO00o OooO0O0(@NonNull Observer<? super T> observer, int i) {
        return new OooO00o(observer, i);
    }

    @Override // androidx.lifecycle.LiveData
    public void observe(@NonNull LifecycleOwner lifecycleOwner, @NonNull Observer<? super T> observer) {
        super.observe(lifecycleOwner, OooO0O0(observer, this.OooO00o.get()));
    }

    @Override // androidx.lifecycle.LiveData
    public void observeForever(@NonNull Observer<? super T> observer) {
        super.observeForever(OooO0O0(observer, this.OooO00o.get()));
    }

    @Override // androidx.lifecycle.LiveData
    public void removeObserver(@NonNull Observer<? super T> observer) {
        if (observer.getClass().isAssignableFrom(OooO00o.class)) {
            super.removeObserver(observer);
        } else {
            super.removeObserver(OooO0O0(observer, -1));
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void setValue(T t) {
        this.OooO00o.getAndIncrement();
        super.setValue(t);
    }
}
