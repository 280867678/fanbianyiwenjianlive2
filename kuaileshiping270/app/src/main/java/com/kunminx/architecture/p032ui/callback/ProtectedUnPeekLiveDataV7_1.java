package com.kunminx.architecture.p032ui.callback;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

@Deprecated
/* renamed from: com.kunminx.architecture.ui.callback.ProtectedUnPeekLiveDataV7_1 */
/* loaded from: classes6.dex */
public class ProtectedUnPeekLiveDataV7_1<T> extends LiveData<T> {
    public final AtomicInteger OooO00o = new AtomicInteger(-1);
    public boolean OooO0O0;

    public final ProtectedUnPeekLiveDataV7_1<T>.OooO00o OooO0O0(@NonNull Observer<? super T> observer, int i) {
        return new OooO00o(this, observer, i, true);
    }

    public final ProtectedUnPeekLiveDataV7_1<T>.OooO00o OooO0OO(@NonNull Observer<? super T> observer, int i) {
        return new OooO00o(observer, i);
    }

    @Override // androidx.lifecycle.LiveData
    public void observe(@NonNull LifecycleOwner lifecycleOwner, @NonNull Observer<? super T> observer) {
        super.observe(lifecycleOwner, OooO0OO(observer, this.OooO00o.get()));
    }

    @Override // androidx.lifecycle.LiveData
    public void observeForever(@NonNull Observer<? super T> observer) {
        super.observeForever(OooO0O0(observer, this.OooO00o.get()));
    }

    @Override // androidx.lifecycle.LiveData
    public void removeObserver(@NonNull Observer<? super T> observer) {
        if (TextUtils.isEmpty(observer.toString())) {
            super.removeObserver(observer);
        } else {
            super.removeObserver(OooO0OO(observer, -1));
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void setValue(T t) {
        this.OooO00o.getAndIncrement();
        super.setValue(t);
    }

    /* renamed from: com.kunminx.architecture.ui.callback.ProtectedUnPeekLiveDataV7_1$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o implements Observer<T> {
        public final Observer<? super T> OooO00o;
        public int OooO0O0;
        public boolean OooO0OO;

        public OooO00o(@NonNull ProtectedUnPeekLiveDataV7_1 protectedUnPeekLiveDataV7_1, Observer<? super T> observer, int i, boolean z) {
            this(observer, i);
            this.OooO0OO = z;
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
            if (ProtectedUnPeekLiveDataV7_1.this.OooO00o.get() <= this.OooO0O0) {
                return;
            }
            if (t != null || ProtectedUnPeekLiveDataV7_1.this.OooO0O0) {
                this.OooO00o.onChanged(t);
            }
        }

        @NonNull
        public String toString() {
            return this.OooO0OO ? "IS_FOREVER" : "";
        }

        public OooO00o(@NonNull Observer<? super T> observer, int i) {
            this.OooO0O0 = -1;
            this.OooO00o = observer;
            this.OooO0O0 = i;
        }
    }
}
