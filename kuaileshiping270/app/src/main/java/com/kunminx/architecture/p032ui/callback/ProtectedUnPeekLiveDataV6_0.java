package com.kunminx.architecture.p032ui.callback;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Deprecated
/* renamed from: com.kunminx.architecture.ui.callback.ProtectedUnPeekLiveDataV6_0 */
/* loaded from: classes6.dex */
public class ProtectedUnPeekLiveDataV6_0<T> extends LiveData<T> {
    public boolean OooO00o;
    public final ConcurrentHashMap<Observer<? super T>, Boolean> OooO0O0 = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Observer<? super T>, Observer<? super T>> OooO0OO = new ConcurrentHashMap<>();

    /* renamed from: com.kunminx.architecture.ui.callback.ProtectedUnPeekLiveDataV6_0$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o implements Observer<T> {
        public final Observer<? super T> OooO00o;

        public OooO00o(Observer<? super T> observer) {
            this.OooO00o = observer;
        }

        public Observer<? super T> OooO00o() {
            return this.OooO00o;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(T t) {
            if (ProtectedUnPeekLiveDataV6_0.this.OooO0O0.get(this.OooO00o) != null && ((Boolean) ProtectedUnPeekLiveDataV6_0.this.OooO0O0.get(this.OooO00o)).booleanValue()) {
                ProtectedUnPeekLiveDataV6_0.this.OooO0O0.put(this.OooO00o, Boolean.FALSE);
                if (t != null || ProtectedUnPeekLiveDataV6_0.this.OooO00o) {
                    this.OooO00o.onChanged(t);
                }
            }
        }
    }

    public final Observer<? super T> OooO0O0(Observer<? super T> observer) {
        if (this.OooO0O0.containsKey(observer)) {
            return null;
        }
        this.OooO0O0.put(observer, Boolean.FALSE);
        OooO00o oooO00o = new OooO00o(observer);
        this.OooO0OO.put(observer, oooO00o);
        return oooO00o;
    }

    @Override // androidx.lifecycle.LiveData
    public void observe(@NonNull LifecycleOwner lifecycleOwner, @NonNull Observer<? super T> observer) {
        Observer<? super T> OooO0O0 = OooO0O0(observer);
        if (OooO0O0 != null) {
            super.observe(lifecycleOwner, OooO0O0);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void observeForever(@NonNull Observer<? super T> observer) {
        Observer<? super T> OooO0O0 = OooO0O0(observer);
        if (OooO0O0 != null) {
            super.observeForever(OooO0O0);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void removeObserver(@NonNull Observer<? super T> observer) {
        Observer<? super T> observer2;
        if (observer instanceof OooO00o) {
            observer2 = ((OooO00o) observer).OooO00o();
        } else {
            Observer<? super T> observer3 = this.OooO0OO.get(observer);
            if (observer3 == null) {
                observer = null;
            }
            observer2 = observer;
            observer = observer3;
        }
        if (observer != null && observer2 != null) {
            this.OooO0OO.remove(observer2);
            this.OooO0O0.remove(observer2);
            super.removeObserver(observer);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void setValue(T t) {
        if (t != null || this.OooO00o) {
            for (Map.Entry<Observer<? super T>, Boolean> entry : this.OooO0O0.entrySet()) {
                entry.setValue(Boolean.TRUE);
            }
            super.setValue(t);
        }
    }
}
