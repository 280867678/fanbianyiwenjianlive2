package com.kunminx.architecture.p032ui.callback;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Deprecated
/* renamed from: com.kunminx.architecture.ui.callback.ProtectedUnPeekLiveDataV6_1 */
/* loaded from: classes6.dex */
public class ProtectedUnPeekLiveDataV6_1<T> extends LiveData<T> {
    public boolean OooO00o;
    public final ConcurrentHashMap<Observer<? super T>, ProtectedUnPeekLiveDataV6_1<T>.OooO00o> OooO0O0 = new ConcurrentHashMap<>();

    /* renamed from: com.kunminx.architecture.ui.callback.ProtectedUnPeekLiveDataV6_1$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o implements Observer<T> {
        public final Observer<? super T> OooO00o;
        public boolean OooO0O0;

        public OooO00o(Observer<? super T> observer) {
            this.OooO00o = observer;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(T t) {
            if (this.OooO0O0) {
                this.OooO0O0 = false;
                if (t != null || ProtectedUnPeekLiveDataV6_1.this.OooO00o) {
                    this.OooO00o.onChanged(t);
                }
            }
        }
    }

    public final Observer<? super T> OooO00o(Observer<? super T> observer) {
        if (this.OooO0O0.containsKey(observer)) {
            return null;
        }
        ProtectedUnPeekLiveDataV6_1<T>.OooO00o oooO00o = new OooO00o(observer);
        this.OooO0O0.put(observer, oooO00o);
        return oooO00o;
    }

    @Override // androidx.lifecycle.LiveData
    public void observe(@NonNull LifecycleOwner lifecycleOwner, @NonNull Observer<? super T> observer) {
        Observer<? super T> OooO00o2 = OooO00o(observer);
        if (OooO00o2 != null) {
            super.observe(lifecycleOwner, OooO00o2);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void observeForever(@NonNull Observer<? super T> observer) {
        Observer<? super T> OooO00o2 = OooO00o(observer);
        if (OooO00o2 != null) {
            super.observeForever(OooO00o2);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void removeObserver(@NonNull Observer<? super T> observer) {
        Observer<? super T> observer2;
        if (observer instanceof OooO00o) {
            observer2 = ((OooO00o) observer).OooO00o;
        } else {
            ProtectedUnPeekLiveDataV6_1<T>.OooO00o oooO00o = this.OooO0O0.get(observer);
            if (oooO00o == null) {
                observer = null;
            }
            observer2 = observer;
            observer = oooO00o;
        }
        if (observer != null && observer2 != null) {
            this.OooO0O0.remove(observer2);
            super.removeObserver(observer);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void setValue(T t) {
        if (t != null || this.OooO00o) {
            for (Map.Entry<Observer<? super T>, ProtectedUnPeekLiveDataV6_1<T>.OooO00o> entry : this.OooO0O0.entrySet()) {
                entry.getValue().OooO0O0 = true;
            }
            super.setValue(t);
        }
    }
}
