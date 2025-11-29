package androidx.lifecycle;

import androidx.annotation.MainThread;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes3.dex */
public final class LiveDataKt {
    @MainThread
    public static final <T> Observer<T> observe(LiveData<T> liveData, LifecycleOwner lifecycleOwner, final AbstractC2015wv<? super T, C2122zs> wvVar) {
        C1907tw.OooO0o0(liveData, "$this$observe");
        C1907tw.OooO0o0(lifecycleOwner, "owner");
        C1907tw.OooO0o0(wvVar, "onChanged");
        Observer<T> liveDataKt$observe$wrappedObserver$1 = new Observer<T>() { // from class: androidx.lifecycle.LiveDataKt$observe$wrappedObserver$1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                AbstractC2015wv.this.invoke(t);
            }
        };
        liveData.observe(lifecycleOwner, liveDataKt$observe$wrappedObserver$1);
        return liveDataKt$observe$wrappedObserver$1;
    }
}
